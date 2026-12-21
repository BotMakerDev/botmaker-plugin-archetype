# CLAUDE.md

Guidance for working in **botmaker-plugin-archetype**, the example plugin `botmaker plugin new` copies.

Read the umbrella `../CLAUDE.md` first, `../botmaker-studio-api/CLAUDE.md` for the contract the example
implements, `../botmaker-plugin-toolkit/CLAUDE.md` for the widgets it uses, and
`../docs/refactor/24-plugin-platform.md` for why any of it exists. `../docs/refactor/46-plugin-target.md` is the
plugin this example is meant to be.

## What this module is

**A plugin, and the single source of truth for what a new plugin looks like.** It was a `maven-archetype` of
Velocity templates until 2026-10-19; nothing built them, so the skeleton drifted from the toolkit twice before a
test caught it, Velocity ate every `##` heading, and the jar could not carry a `.gitignore`. Now:

- **Two modules, the naming standard** (2026-12-19, plan `2026-12-19-sdk-split.md` phase 6): `greeter` is the
  library (`api`, what a bot uses, no plugin type) and `greeter-plugin` the plugin (`plugin`, its tests), each
  `com.github.BotMakerDev.botmaker-plugin-archetype:<module>`, JitPack's coordinate for a module. The repository's
  pom is `com.github.BotMakerDev.botmaker-plugin-archetype:botmaker-plugin-archetype`, holds the version and attaches
  the `template` zip; its groupId is the one JitPack serves it under (2026-12-21: under `com.github.BotMakerDev` the
  cli's tag could not resolve the zip of v0.15.0, which stopped that release at the cli).
  Package `com.example.greetings`, name `Greeter` (the plugin pom's `<name>` and its palette label).
  The plugin pom's `botmaker.plugin` property names `ExamplePlugin`; its coordinate is the plugin's identity and
  its `<name>` what Studio shows (2026-10-27): the class names neither.
  `mvn verify` compiles it and runs its 16 tests (`GreetingEditorTest` reads Java, edits it by `Expr` and writes
  it back through plugin-host's `Exprs`, 2026-12-14); `PluginTests.assertDeclared` and `assertListsEveryField` (toolkit) are the
  host's load checks, run by the plugin's own build.
- The three poms are both this repository's build and the new plugin's. Regions are marked for the copy:
  `<!-- botmaker plugin new: coordinates -->` in each (replaced: the repository's coordinates and name; a module's
  parent, groupId, artifactId and name), `modules` in the repository's (the new module names), `library` in the
  plugin's (its dependency on the library) and `drop` in the repository's (removed: the assembly that zips the
  template). Everything outside them reaches every new plugin, so write it for a plugin author.
- `src/template/README.md`: the README a new plugin gets. `README.md` at the root is this repository's.
- `src/template/DECLARE.md`: "Declare a plugin in 10 minutes", the one page an outside author reads. Each
  ```` ```java ```` block is a verbatim quote of `src/main/java` (dedent allowed), checked by `DeclareDocTest`;
  ```` ```java sdk ```` quotes another project and is not checked. Edit the example, then the page. The copy
  renames its package and `Example…` class names as it does the sources'.
- `src/template/CHANGELOG.md`: a new plugin's starter changelog (`CHANGELOG.md` at the root is this repository's).
  `icon.png` at the root is this example's icon and every new plugin's default; the parent copies it into the jar.
- `src/template/minimal/`: what `plugin new --minimal` writes in place of both modules' `src/` and the README (a
  plugin class declaring nothing, its one test, an empty `api` package); `MinimalTemplateTest` compiles it.
- `src/assembly/template.xml`: the `template` zip (classifier `template`): the three poms, `greeter/src`,
  `greeter-plugin/src` without `DeclareDocTest` and `MinimalTemplateTest`, the template README, `DECLARE.md` and
  `CHANGELOG.md`, `icon.png`, `minimal/`, and `.gitignore` stored as `gitignore`.

`botmaker-cli` bundles the zip (`maven-dependency-plugin:copy` into its jar) and its `PluginTemplate` renames on
copy. **The copy finds what to rename by anchors this module keeps**; a template without one is refused:

| Anchor | Where | Renamed to |
|---|---|---|
| `com.example.greetings` | every `.java` and `.md`, the pom's `botmaker.plugin`, the source directories | the new package |
| `Example` before a capital (`ExampleTypes`) | every `.java` and `.md`, file names, the pom's `botmaker.plugin` | the plugin's class prefix (`DiscordNotifierTypes`) |
| `"Greeter"` (quoted) | `ExamplePalette`'s category label | the plugin name |
| the marked regions | the three poms | coordinates, modules, the library dependency; nothing |
| the folders `greeter`, `greeter-plugin` | the zip's paths | `<name>`, `<name>-plugin` (the artifactId less `-plugin`) |

So: never spell the package, the quoted id or the quoted name anywhere they should survive the rename, and keep
`api` free of `plugin` (the palette label is a literal for that reason). `PluginTemplateTest` in botmaker-cli
renames the bundled zip, compiles it, loads it and runs every validator check.

## The pins

One: the `<parent>`, `botmaker-plugin-parent` (2026-10-27), which pins the contract, the toolkit and JavaFX
together and flattens the published pom. The release moves its `<version>` like any pin: `main`'s `-SNAPSHOT`
here (found by `relativePath` in the umbrella), its released tag on a tag commit, which is what a released
`botmaker` hands to a new plugin. The parent forces this module (the contract and the toolkit force the parent);
this module forces the cli, which bundles it. The dependencies name no version and javafx no scope: the parent's
`dependencyManagement` says both.

## The scopes the example exists to get right

They are what a plugin author cannot guess, and each is wrong in a way that produces a confusing failure rather
than a compile error:

| dependency | scope | what a wrong scope does |
|---|---|---|
| `botmaker-studio-api` | `compile` | Level 3 puts `@Param` and `@GreetValue` (a `@ManagedMarker`) on a bot's own code, so the bot needs the contract, as the SDK's bots do. Harmless in Studio: `PluginLoader` is parent-first for the contract, and `pom-scopes` accepts both. A plugin that marks no bot code may make it `provided`. |
| `botmaker-plugin-toolkit` | `compile` | `provided` compiles fine and then `NoClassDefFoundError`s at load, because Studio does not have the toolkit. |
| `javafx-controls` | `provided` | `compile` puts a second JavaFX in a process that has one. |
| `botmaker-plugin-host`, `botmaker-java` | `test` (the parent pins only their versions) | `compile` ships the host's grammar and JDT inside the plugin, beside the host's own copy. |

## Building

```bash
mvn -pl botmaker-plugin-archetype -am install    # umbrella root: contract, toolkit, then this
mvn -pl botmaker-cli test -Dtest=PluginTemplateTest   # the renamed copy compiles, loads and validates
```

IntelliJ opens this module like any other in the umbrella; edit the example directly.

## Style

The example's comments are the deliverable. A plugin author reads them before any documentation, so every one
says which *mistake* it prevents: that renaming `ExamplePlugin` needs the pom's `botmaker.plugin` edited, that a type's
editor is delegated so a headless host can load its declaration, that a call-site predicate must decline a
Parameters row. That is the same rule the contract and the toolkit keep.

Published through JitPack. Releases are cut from the umbrella with `sluice --plugin-archetype <version>`.
