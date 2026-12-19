# Declare a plugin in 10 minutes

You know Java and you have this project, which compiles and passes its tests as it stands. This page reads its
code in the order you need it. Every `java` block below is copied from the files it names, as `botmaker plugin new`
made them. Nothing checks them in your project, so they drift from your code as you rename and change it.

A plugin does up to three things: **a value type** a bot holds and Studio edits, **a palette block** a bot calls,
and **a managed value** the plugin keeps in the bot's own Java. Skip a level you do not need.

## The plugin class: wiring only

`plugin/ExamplePlugin.java`:

```java
public ExamplePlugin() {
    super(StudioPlugin.declare()
            .types(ExampleTypes.class)
            .palette(ExamplePalette.class)
            .values(ExampleValues.class)
            .editors(ExampleEditors.class)
            .showcase(ExampleShowcase.class));
}
```

- The class names no id and no name: the pom carries both. Studio knows the plugin by `pom.xml`'s
  `groupId:artifactId` and shows its `<name>`.
- Each step names a holder class. It implements the step's interface (`TypeHolder`, `PaletteHolder`,
  `ValueHolder`, `EditorHolder`), whose one method lists what the class gives. Your IDE's *Implement methods* writes it, and the
  compiler refuses a holder without it or one named on the wrong step.
- The list's order is the order the host uses: a picker offers types in it, and the first editor that matches
  wins, so narrowest first.
- Studio finds the class through the `botmaker.plugin` property in the plugin module's `pom.xml`, which Maven
  copies into the jar.
  If you rename or move `ExamplePlugin`, edit that property too. `ExamplePluginTest` fails until you do.

The constructor builds nothing. A headless host (`botmaker plugin validate`, the registry's CI) constructs it with
no JavaFX, and the host builds each holder, through its constructor with no arguments, only when it needs it.
`PluginTests.assertDeclared` in `ExamplePluginTest` does what a host does, so a holder that cannot be built fails
`mvn verify`.

## Level 1: a value type

The value is plain Java in `api/`, which is what a bot compiles against. `api/Greeting.java`:

```java
public record Greeting(String who, int times) {

    /**
     * A greeting to {@code who}, once. The host reads its parameter by name: {@code who} is given by
     * {@link #who()}, so keep the two names equal.
     */
    public static Greeting to(String who) {
        return new Greeting(who, 1);
    }

    /**
     * This greeting, said {@code times} times: a link, because it is public and answers a {@code Greeting}. A
     * helper that answers one but is no link of a bot's chain belongs out of {@code api}, or private.
     */
    public Greeting times(int times) {
        return new Greeting(who, times);
    }
}
```

A bot writes one as `Greeting.to("world")`, or `Greeting.to("world").times(3)`. The link needs no mark: the host reads a
bot's chain by calling those methods, and edits it as the bot wrote it, call by call. Its one declaration,
`plugin/types/ExampleTypes.java`:

```java
public static final DeclaredCallType<Greeting> GREETING = PluginType.value(Greeting.class)
        .fresh(() -> Greeting.to("world"))
        .editor(() -> GreetingEditor::of)
        .writtenAs(Greeting::to);
```

Each step offers only what may come next, so the compiler walks you through a new type:

1. `fresh(…)`: what a new one starts as. Use `firstConstant()` for an enum.
2. `editor(…)`: how a person edits one. `preview(…)` may follow.
3. `writtenAs…`: how its Java is written. Use `writtenAs(Owner::factory)` for a factory call. Use
   `writtenAsRecord()` for a record's constructor, `writtenAsConstant()` for an enum and `writtenAsLiteral()`
   for text or a number.

`writtenAs(Greeting::to)` names no part, because the names say them:

- **Each factory parameter is read by the accessor of the same name and type.** `to(String who)` is read by
  `who()`. A `boolean` one may be read by `isX()`. The parent compiles with `-parameters`, which keeps the names.
- **Links are not declared.** Every public method answering a `Greeting` is a link, of any arity. An edit in
  Studio changes the bot's chain in place: comments and the calls it did not touch stay as written.
- **A name with no partner is refused when the class is first read.** That happens in `ExamplePluginTest`, before
  any bot sees it.

For a type that is not yours, such as a JDK class, there are no parameter names to read. The
same applies to a pair whose names differ. Name the accessors yourself then:
`writtenAs(LocalDate::of, LocalDate::getYear, …)`.
A class written by several factories is declared once per factory. The host writes a value with the one that
builds it back equal.

The host writes and reads the Java from those parts. Your plugin never parses or prints Java.

**The second arrow**, `() -> GreetingEditor::of`, is required. A method reference to a method that returns a
JavaFX `Node` loads JavaFX the moment it is evaluated. The arrow delays that until Studio draws, and a headless
host never does. A plain `GreetingEditor::of` does not compile.

The editor is handed the greeting as the bot wrote it, an `Expr`, never text. `plugin/editors/GreetingEditor.java`:

```java
public static Node of(ValueContext ctx) {
    Expr<Greeting> current = ctx.expression(Greeting.class);
    // set answers why a write was refused (it would not compile): say it, or the author sees nothing happen.
    return Fields.committing(who(current), "Who to greet",
            who -> ctx.set(renamed(current, who)).ifPresent(ctx.services()::status));
}
```

The edit itself is a plain method, so a plain test checks it:

```java
public static Expr<Greeting> renamed(Expr<Greeting> greeting, String who) {
    try {
        return greeting.made(Greeting::to, Expr.of(who));
    } catch (IllegalArgumentException startsWithNoFactory) {
        // A constant, a parameter, or Java the host keeps as written: nothing of it to keep, so a new greeting.
        return Expr.call(Greeting::to, Expr.of(who));
    }
}
```

`made` replaces the factory call and keeps every call after it, so `Greeting.to("world").times(2)` renamed is
`Greeting.to("Ann").times(2)`, comments and all. Edit the expression, not the object: `ctx.value(…)` gives the
greeting, which no longer knows the bot wrote `.times(2)` or named a parameter. `has`, `arg`, `set`, `add` and
`remove` read and change one call each, by method reference (`set(Greeting::times, Expr.of(3))`). Building an editor
never writes and never throws.

`GreetingEditorTest` reads the Java as Studio would, runs the edit and checks what is written back, with
`botmaker-plugin-host`'s `Exprs` at `test` scope (the parent pins it):

```java
String java = "Greeting.to(\"world\").times(2)";
Expr<Greeting> greeting = Exprs.read(Greeting.class, java);
assertEquals("Greeting.to(\"Ann\").times(2)", Exprs.write(GreetingEditor.renamed(greeting, "Ann"), java));
```

## Level 2: a palette block

`api/ExampleApi.java`, in the library, is plain Java:

```java
public static String greet(@Greetee String who) {
    return "Hello, " + who + "!";
}
```

The plugin's `plugin/ExamplePalette.java` offers it, and the plugin class names that holder with
`.palette(ExamplePalette.class)`. Every `public` method of an offered class is offered in Studio's block palette,
and `hidden` takes one back out, by method reference:

```java
return PaletteSteps.of()
        .offer(ExampleApi.class, Category.of("util", "Greeter"), "👋", "")
        .hidden((Ref.Of1<String, String>) ExampleApi::internalHelper,
                "a public method a bot never calls itself");
```

The same steps label a member (`label`), say which overload leads its name (`byDefault`), offer a member only in
`main` (`entryPoint`), and name a method whose result the bot holds but nobody edits (`fills`).

An argument of one of your types gets its type's editor. A `String` needs help, because every `String` looks
alike. `@Greetee` (in `api/`, `RUNTIME` retention) marks the parameter, and `plugin/editors/ExampleEditors.java`
claims it:

```java
public static final SlotEditor GREETEE = SlotEditor.onParameter(Greetee.class).draw(() -> GreetingEditor::who);

/** Every editor this plugin offers, narrowest match first: the host tries them in this order. */
@Override
public List<SlotEditor> editors() {
    return List.of(GREETEE);
}
```

## Level 3: a managed value

A value the plugin keeps in the bot's own Java, here a parameter. Studio writes the field when a bot adds the
plugin, and finds it again by its mark, never by its name. The mark is `api/GreetValue.java`, in
the plugin module, since it is a contract annotation and the library names none:

```java
@Documented
@ManagedMarker
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
public @interface GreetValue {

    Id value();

    /** Every value this plugin keeps in a bot. */
    enum Id implements ManagedId<Holder> {
        WELCOME
    }

    /** Every class of the bot's this plugin's values sit in. */
    enum Holder {
        GREETINGS
    }
}
```

`Holder` names the bot's classes your values sit in, one UPPER_SNAKE constant each: `GREETINGS` is the class
`Greetings`, `SCREEN_MAP` would be `ScreenMap`. Because `Id implements ManagedId<Holder>`, a declaration's `.in(…)`
takes only your own holders; any other spelling, or two constants naming classes that differ only by case, is
refused when the plugin declares the value.

The declaration is `plugin/values/ExampleValues.java`:

```java
public static final ManagedParam<Greeting> WELCOME = ManagedValue.param(GreetValue.Id.WELCOME)
        .in(GreetValue.Holder.GREETINGS)
        .startsAs(ExampleValues::welcome)
        .shown("Who the bot greets first")
        .because("This plugin reads this parameter. Change its value in the Runner or Project ▸ Parameters.");
```

The steps are, in order:

1. the mark's id;
2. the bot's group the parameter is a method of, a constant of your `Holder`;
3. its first value, as a method reference;
4. the line the Parameters window shows under it, and who sees it (the window lists it under its group, the class
   step 2 names);
5. the sentence a user reads when Studio keeps them from renaming or deleting it.

The bot reads the value as plain Java, `new Greetings().welcome()`. Studio writes the `@Param` class `Greetings`
in the bot's package `params.<your groupId>.<your artifactId>`, each made one package name: lower-cased, every
character a package name cannot hold made `_`. That folder is committed with the bot; a user's own values are kept
on their computer, outside it. This is why the contract is a `compile` dependency in
`pom.xml`: the bot's code carries `@GreetValue` and `@Param`.

A parameter is one of three shapes. Pick by who changes the value; each entry point ends in its own type:

| Who changes it | Entry point | You get |
|---|---|---|
| the user, in the Runner or Project ▸ Parameters | `ManagedValue.param` | `ManagedParam<T>` |
| your plugin's own window | `ManagedValue.method` | `ManagedMethod<T>` |
| your plugin's window, which adds, renames and removes members | `ManagedValue.openSet` | a `ManagedOpenSet<T>` |

An open set has four kinds, picked by its next step: `of` (constants), `ofEnum` (one enum), `ofEnumGroups`
(enums nested in one class) and `ofClasses` (nested classes). Type the field by what the steps return, so the
compiler offers only what that shape has.

## Four more you will meet

**A value the bot fills in.** Some values come from a run, such as the last match a search found: a bot holds
one, but nobody edits it. Declare none in `types`. Name the public static no-argument method in `api/` that
returns it in a `fills` step of your palette holder, and the host declares the type, writes a fresh one as that
call, and draws it as a pill. From the SDK's palette:

```java sdk
.fills(Vision::lastMatch, "Picture match")
```

**An editor that needs its own declaration.** An editor that edits a value part by part (a row of numbers for a
point) asks the host for the declaration it edits. It does not name the field that holds it. From the SDK:

```java sdk
return ctx.declared(type)
        .<Node>map(declared -> Editors.tuplePill(ctx, declared, spec, SdkScreenPicks.forSlot(ctx)))
        .orElseGet(() -> Pills.bare(Slots.sourceOr(ctx, spec.placeholder())));
```

`ctx.declared(…)` is empty on a host older than the method. The editor then shows the value read-only.

**Facts about a type's calls.** When two calls of a chain exclude each other, or one only means something after
another, say so once in a `CallSchema` constant, and edit through it: `set` takes off what the new call excludes
and puts it where `after` says. From the SDK:

```java sdk
public static final CallSchema<Button> BUTTONS = CallSchema.of(Button.class)
        .exclusive(GESTURE, HOLD)
        .exclusive(DRAGGED)
        .after(DRAG_TIME, DRAGGED)
        .clearedOn(GESTURE, DRAGGED)
        .clearedOn(HOLD, DRAGGED);
```

An editor then writes `BUTTONS.set(button, HOLD, Expr.of(hold))` or `BUTTONS.unset(button, drag)`.

**What the *Looks like* tab shows.** Studio's plugin window draws each of your types in a small bot it makes on your
computer, the showcase, which you never write or commit. The `showcase` step says what it holds: the value a type's
slot shows (`sample`), and, when your editors read the bot's own files, the constants, classes and resource files
they list (`constant`, `group`, `resources`). Each expression is built only when Studio writes the showcase:

```java
private static final Ref.Of1<String, Greeting> TO = Greeting::to;

@Override
public Showcase showcase() {
    return Showcase.of().sample(Greeting.class, services -> Expr.call(TO, Expr.of("World")));
}
```

## When a project opens, the log, the changelog and the icon

- **A project opening or closing.** `.onProjectOpened(MySession::open)` takes a method that receives the
  project's `StudioServices`; `.onProjectClosing(MySession::close)` one that takes nothing. They are steps like the
  others, so the plugin class stays a declaration.
- **The log.** `services.log().info(…)`, `.warn(…)` and `.error(…, e)` write lines Studio files under your
  plugin: *Plugins & Libraries ▸ Installed ▸ Log*. Studio also logs there what your steps throw.
- **The changelog.** `CHANGELOG.md` beside the pom, sections headed `## [1.2.0] — 2026-11-02`. The parent copies it
  into the jar, and Studio's upgrade dialog shows the sections a bot moves through.
- **The icon.** `icon.png` beside the pom, square, 64 px, shown beside the plugin's name. The parent copies it
  into the jar too; without one Studio shows a puzzle piece.

## Check it

```bash
mvn verify                              # the tests in plugin/ExamplePluginTest
botmaker plugin validate                # what a host checks on load: each type's round trip, headless
botmaker plugin check                   # what the plugin leaves out of the library: a factory with no shape, …
botmaker plugin fix                     # writes those gaps' glue; --point <kind> <type> <call>… a CallSchema fact
botmaker plugin run --project <bot>     # install, pin it in that project and open Studio
```

A `-SNAPSHOT` plugin loads only once you tick **Dev mode** in that project's *Project ▸ Plugins & Libraries*.

When a check fails, its message names the line to write. `README.md` covers dev mode, the dependency scopes and
what happens to a bot's values when your plugin changes.
