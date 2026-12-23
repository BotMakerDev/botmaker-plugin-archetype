# Changelog

All notable changes to `botmaker-plugin-archetype`.

The format follows [Keep a Changelog](https://keepachangelog.com/en/1.1.0/), and this module uses
[semantic versioning](https://semver.org/). `release.sh` refuses to cut a version with no section here.

## [0.15.2] — 2026-12-23

### Changed

- Built against botmaker-plugin-parent 0.10.1 (was 0.10.0).

## [0.15.1] — 2026-12-22

### Fixed

- The repository's pom is `com.github.BotMakerDev.botmaker-plugin-archetype:botmaker-plugin-archetype`, the
  coordinate JitPack serves it and its `template` zip under, so a local build and a JitPack build name it alike.

## [0.15.0] — 2026-12-21

### Added

- **`ExampleShowcase`**: the greeter's `showcase` step, `Greeting.to("World")` in the *Looks like* tab's slot;
  `DECLARE.md` says what the step is for.

### Changed

- **`DECLARE.md` meets the plugin engine** (plugin engine phase 10): a `CallSchema` for facts about a type's calls,
  and `botmaker plugin check` and `plugin fix` under *Check it*.

- **The library is plain Java** (plugin engine phase 4): `greeter` depends on nothing, the contract included.
  `ExampleApi` carries no annotation; the plugin's new `ExamplePalette` (`.palette(ExamplePalette.class)`) offers it
  and hides `internalHelper` by method reference. `@GreetValue`, a contract annotation, moved to `greeter-plugin`
  under the same name. `DECLARE.md`, the template README and the minimal template say so.

- **The example is two modules** (2026-12-19, the naming standard): `greeter`, the library a bot uses (`api`), and
  `greeter-plugin`, the plugin (`plugin` and its tests), each
  `com.github.BotMakerDev.botmaker-plugin-archetype:<module>`, under the repository's pom, which keeps the version
  and attaches the `template` zip. The zip holds all three poms; `botmaker plugin new` renames the modules after
  the new plugin (`<name>`, `<name>-plugin`).
- Built against botmaker-plugin-parent 0.10.0 (was 0.9.1).

## [0.14.1] — 2026-12-15

### Changed

- Built against botmaker-plugin-parent 0.9.1 (was 0.9.0).

## [0.14.0] — 2026-12-14

### Changed

- Nothing is woven (2026-12-14): the host reads a bot's `Greeting.to("x").times(3)` by calling its methods and edits
  it as written. A greeting your code builds with a link is no part of the factory, so the host refuses to write it;
  the example's test says so.
- `GreetingEditor` edits the greeting as the bot wrote it (2026-12-14): `ctx.expression(Greeting.class)`, then
  `made(Greeting::to, …)`, so a `.times(2)` or comment the bot wrote stays. `GreetingEditorTest` checks the edit
  with plugin-host's `Exprs`, which the pom declares at the parent's `test` scope. `DECLARE.md` quotes both.

- The example's `Greeting` has no `@Link` (2026-12-12): the parent's build records its calls, so any public method
  answering a `Greeting` is a link. `DECLARE.md` and the README say links are never declared.

- The example and the template pages keep no `starting-params/` copy: a parameter's value lives in `params/` alone.
- CI installs botmaker-bot-api before the contract, which depends on it.
- Built against botmaker-plugin-parent 0.9.0 (was 0.8.0).

## [0.13.0] — 2026-11-30

### Changed

- Built against botmaker-plugin-parent 0.8.0 (was 0.7.0).

## [0.12.0] — 2026-11-27

### Changed

- Built against botmaker-plugin-parent 0.7.0 (was 0.6.2).

## [0.11.2] — 2026-11-24

### Changed

- The example parameter is declared with `shown(description)`: the contract removed a parameter's visibility.
- Built against botmaker-plugin-parent 0.6.2 (was 0.6.1).

## [0.11.1] — 2026-11-22

### Changed

- Built against botmaker-plugin-parent 0.6.1 (was 0.6.0).

## [0.11.0] — 2026-11-21

### Changed

- Every file of this repository states its license and copyright by REUSE (`REUSE.toml`, `LICENSES/`), checked by
  the `reuse` workflow on each push. Its Java carries no SPDX header: a new plugin copies it, and it is the
  plugin author's.
- This repository is licensed under PolyForm Noncommercial 1.0.0, copyright LiQiyeDev: free for any noncommercial
  use, commercial use needs a license from LiQiyeDev. Releases up to v0.10.0 stay CC0 1.0. A new plugin's copy
  carries no licence: its author picks one.
- Built against botmaker-plugin-parent 0.6.0 (was 0.5.0).

## [0.10.0] — 2026-11-16

### Changed

- Built against botmaker-plugin-parent 0.5.0 (was 0.4.1).

## [0.9.1] — 2026-11-13

### Changed

- Built against botmaker-plugin-parent 0.4.1 (was 0.4.0).

## [0.9.0] — 2026-11-10

### Changed

- Built against botmaker-plugin-parent 0.4.0 (was 0.3.0).

## [0.8.0] — 2026-11-10

### Changed

- **`WELCOME` names no category** (2026-11-05): `.shown("Who the bot greets first", Param.Visibility.PUBLIC)`; the
  Parameters window lists it under its group, `Greetings`. `DECLARE.md` follows.

- **The example names its holder by enum** (2026-11-04): `GreetValue` has `enum Id implements ManagedId<Holder>`
  and `enum Holder { GREETINGS }`, and `ExampleValues` writes `.in(GreetValue.Holder.GREETINGS)`; `DECLARE.md`
  follows.

- **`WELCOME` is a method of the bot's `Greetings` group** (2026-11-04): Studio writes it in the bot's
  `params/<groupId>/<artifactId>/` folder, private to each computer, with a committed starting copy under
  `starting-params/`. `@GreetValue` targets methods (it targeted fields), and a bot reads the value as
  `new Greetings().welcome()`. `DECLARE.md`, the template README and the javadoc say so.

## [0.7.1] — 2026-11-01

### Changed

- **The example declares its type the short way** (2026-11-01): `Greeting` gains the factory `to(who)` and the
  `@Link` `times(n)`, and `ExampleTypes.GREETING` is `writtenAs(Greeting::to)`, its parts read by name and type.
  A bot writes `Greeting.to("world").times(3)`. `DECLARE.md` and the template README explain the name rules and
  the explicit `.with` fallback; `ExamplePluginTest` checks the factory and the link it finds.

## [0.7.0] — 2026-11-01

No source changes since v0.6.0; re-released for updated upstream pins.

### Added

- **A starter changelog, the default icon and a minimal variant in the template** (2026-10-28):
  `src/template/CHANGELOG.md` becomes a new plugin's `CHANGELOG.md`, `icon.png` (this example's own, copied into
  its jar by the parent) its icon, and `src/template/minimal/` what `botmaker plugin new --minimal` writes in place
  of `src/` and the README — a plugin class declaring nothing and its one test, compiled by `MinimalTemplateTest`.
- The template README and `DECLARE.md` say the classes are named after the plugin, where a bot's holders go
  (`plugins/<groupId>/<artifactId>/`), that the versions come from the parent, and how to use the lifecycle steps,
  the log, the changelog and the icon. The "plugin id" is gone from both.

### Changed

- **Each holder says what it gives** (contract 0.13.0): `ExampleTypes` implements `TypeHolder` and lists
  `GREETING` in `types()`, `ExampleValues` a `ValueHolder` listing `WELCOME`, and `ExampleEditors` an
  `EditorHolder` whose `editors()` lists `GREETEE` (the `ALL` list is gone); the plugin names all three by class.
  `ExamplePluginTest` runs the toolkit's `PluginTests.assertDeclared` (the pom names the class, a host can
  construct it and build every holder) and `assertListsEveryField`. `DECLARE.md` and the template README follow.
- **The template README names the cli's plugin chores** (2026-10-27): `botmaker plugin declare` after renaming
  `ExamplePlugin`, `plugin upgrade` for the parent, and the `jitpack.yml` + `.jitpack/` the cli writes into every
  copy (the template zip carries neither; this repository's own are its build). The README's example names
  `--owner`, which replaced `--group`.
- **The example's pom names `botmaker-plugin-parent`** (2026-10-27), which pins the contract, the toolkit and
  JavaFX together, sets Java 25 and the compiler, and flattens the published pom keeping `<properties>`. The pom
  drops `botmaker.studioapi.version`, `botmaker.plugintoolkit.version`, the dependencies' versions and the
  surefire pin; a new plugin moves one version, the parent's. In the umbrella the parent is found by
  `relativePath`; CI installs it from source.
- The example is declared in its pom: `<botmaker.plugin>com.example.greetings.plugin.ExamplePlugin</botmaker.plugin>`
  replaces `META-INF/services/com.botmaker.plugin.api.StudioPlugin`, and `ExamplePlugin.ID`/`NAME` are gone
  (the pom's coordinate is the id, its `<name>` the name). `ExamplePluginTest` checks the property instead of
  the services file; `DECLARE.md` and the template README say so.

## [0.6.0] — 2026-10-28

### Added

- **A starter changelog, the default icon and a minimal variant in the template** (2026-10-28):
  `src/template/CHANGELOG.md` becomes a new plugin's `CHANGELOG.md`, `icon.png` (this example's own, copied into
  its jar by the parent) its icon, and `src/template/minimal/` what `botmaker plugin new --minimal` writes in place
  of `src/` and the README — a plugin class declaring nothing and its one test, compiled by `MinimalTemplateTest`.
- The template README and `DECLARE.md` say the classes are named after the plugin, where a bot's holders go
  (`plugins/<groupId>/<artifactId>/`), that the versions come from the parent, and how to use the lifecycle steps,
  the log, the changelog and the icon. The "plugin id" is gone from both.

### Changed

- **Each holder says what it gives** (contract 0.13.0): `ExampleTypes` implements `TypeHolder` and lists
  `GREETING` in `types()`, `ExampleValues` a `ValueHolder` listing `WELCOME`, and `ExampleEditors` an
  `EditorHolder` whose `editors()` lists `GREETEE` (the `ALL` list is gone); the plugin names all three by class.
  `ExamplePluginTest` runs the toolkit's `PluginTests.assertDeclared` (the pom names the class, a host can
  construct it and build every holder) and `assertListsEveryField`. `DECLARE.md` and the template README follow.
- **The template README names the cli's plugin chores** (2026-10-27): `botmaker plugin declare` after renaming
  `ExamplePlugin`, `plugin upgrade` for the parent, and the `jitpack.yml` + `.jitpack/` the cli writes into every
  copy (the template zip carries neither; this repository's own are its build). The README's example names
  `--owner`, which replaced `--group`.
- **The example's pom names `botmaker-plugin-parent`** (2026-10-27), which pins the contract, the toolkit and
  JavaFX together, sets Java 25 and the compiler, and flattens the published pom keeping `<properties>`. The pom
  drops `botmaker.studioapi.version`, `botmaker.plugintoolkit.version`, the dependencies' versions and the
  surefire pin; a new plugin moves one version, the parent's. In the umbrella the parent is found by
  `relativePath`; CI installs it from source.
- The example is declared in its pom: `<botmaker.plugin>com.example.greetings.plugin.ExamplePlugin</botmaker.plugin>`
  replaces `META-INF/services/com.botmaker.plugin.api.StudioPlugin`, and `ExamplePlugin.ID`/`NAME` are gone
  (the pom's coordinate is the id, its `<name>` the name). `ExamplePluginTest` checks the property instead of
  the services file; `DECLARE.md` and the template README say so.

## [0.5.0] — 2026-10-25

No source changes since v0.4.0; re-released for updated upstream pins.

### Added

- **`DECLARE.md`, "Declare a plugin in 10 minutes"** (2026-10-19): one page through the example in the order a
  newcomer needs it (the plugin class, then the three levels, then `@Fills` and `ValueContext.declared`). A new
  plugin gets it beside its README. Every `java` block in it is copied from the example's source, and
  `DeclareDocTest`, which the template leaves out, fails the build when the two drift apart.
- **The skeleton's tests check its services file names the plugin**, and say the line to write when it does not.
- **The skeleton does all three things a plugin does, labelled as levels** (2026-10-19): level 1 a value type
  (`Greeting`, `ExampleTypes`), level 2 a palette block (`ExampleApi`, `@Greetee`, `ExampleEditors`), and, new,
  level 3 a managed value: `api/GreetValue` (the plugin's `@ManagedMarker`) and `plugin/values/ExampleValues`,
  whose `WELCOME` is a `@Param` field Studio writes into the bot's `Greetings` class. `ExamplePlugin`'s Javadoc
  says the reading order; the generated project has 9 tests.

### Changed

- **`ExampleValues.WELCOME` is a `ManagedParam<Greeting>`**, typed by its shape for contract 0.11.0's sealed
  `ManagedValue`, and `DECLARE.md` level 3 has a table for picking a shape: a parameter, a method value or an open
  set, and the open set's four kinds.
- **This repository is the example plugin itself, no longer a `maven-archetype`** (2026-10-19). It compiles and
  its 9 tests run in CI, in package `com.example.greetings` with the name `Greeter`; `mvn package` also attaches a
  `template` zip, which `botmaker plugin new` (botmaker-cli) bundles, copies and renames: package and
  directories, plugin id and name, the pom's coordinates. A new plugin gets a `.gitignore` at last, the README's
  `##` headings survive, and the pom pins the contract and toolkit as `botmaker.studioapi.version` and
  `botmaker.plugintoolkit.version`, released tags on a tag like any module's pins.
- **`ExamplePlugin` names its holder classes**: `.types(ExampleTypes.class).values(ExampleValues.class)`;
  `ExampleTypes.ALL` is gone. This needs the contract's `types(Class)`, so this release rides a studio-api
  release carrying it (studio-api now forces this module).

### Removed

- **`mvn archetype:generate`.** Start a plugin with `botmaker plugin new <artifact-id>`, or copy this
  repository at a tag and rename it by hand.
- **The contract is `compile` in the generated pom**, no longer `provided`: the welcome parameter puts
  `@Param` and `@GreetValue` (a `@ManagedMarker`) in a bot's code. A plugin without level 3 may keep it
  `provided`.

## [0.4.0] — 2026-10-23

### Added

- **`DECLARE.md`, "Declare a plugin in 10 minutes"** (2026-10-19): one page through the example in the order a
  newcomer needs it (the plugin class, then the three levels, then `@Fills` and `ValueContext.declared`). A new
  plugin gets it beside its README. Every `java` block in it is copied from the example's source, and
  `DeclareDocTest`, which the template leaves out, fails the build when the two drift apart.
- **The skeleton's tests check its services file names the plugin**, and say the line to write when it does not.
- **The skeleton does all three things a plugin does, labelled as levels** (2026-10-19): level 1 a value type
  (`Greeting`, `ExampleTypes`), level 2 a palette block (`ExampleApi`, `@Greetee`, `ExampleEditors`), and, new,
  level 3 a managed value: `api/GreetValue` (the plugin's `@ManagedMarker`) and `plugin/values/ExampleValues`,
  whose `WELCOME` is a `@Param` field Studio writes into the bot's `Greetings` class. `ExamplePlugin`'s Javadoc
  says the reading order; the generated project has 9 tests.

### Changed

- **`ExampleValues.WELCOME` is a `ManagedParam<Greeting>`**, typed by its shape for contract 0.11.0's sealed
  `ManagedValue`, and `DECLARE.md` level 3 has a table for picking a shape: a parameter, a method value or an open
  set, and the open set's four kinds.
- **This repository is the example plugin itself, no longer a `maven-archetype`** (2026-10-19). It compiles and
  its 9 tests run in CI, in package `com.example.greetings` with the name `Greeter`; `mvn package` also attaches a
  `template` zip, which `botmaker plugin new` (botmaker-cli) bundles, copies and renames: package and
  directories, plugin id and name, the pom's coordinates. A new plugin gets a `.gitignore` at last, the README's
  `##` headings survive, and the pom pins the contract and toolkit as `botmaker.studioapi.version` and
  `botmaker.plugintoolkit.version`, released tags on a tag like any module's pins.
- **`ExamplePlugin` names its holder classes**: `.types(ExampleTypes.class).values(ExampleValues.class)`;
  `ExampleTypes.ALL` is gone. This needs the contract's `types(Class)`, so this release rides a studio-api
  release carrying it (studio-api now forces this module).

### Removed

- **`mvn archetype:generate`.** Start a plugin with `botmaker plugin new <artifact-id>`, or copy this
  repository at a tag and rename it by hand.
- **The contract is `compile` in the generated pom**, no longer `provided`: the welcome parameter puts
  `@Param` and `@GreetValue` (a `@ManagedMarker`) in a bot's code. A plugin without level 3 may keep it
  `provided`.

## [0.3.0] — 2026-10-18

No source changes since v0.2.4; re-released for updated upstream pins.

### Build

- **A generated plugin compiles against JavaFX 27** (2026-10-18), from 25.0.4, the contract's version.
- **JitPack builds with `.jitpack/build.sh`**, the umbrella's `tools/jitpack/build.sh`: Maven 3.9.9 and every
  dependency from Google's mirror of Maven Central first, with backoff and Maven's 429 retry, so Central's
  `429 Too Many Requests` no longer loses a tag. The statx shim comes with it.

## [0.2.4] — 2026-10-12

### Build

- **JitPack builds with `.jitpack/build.sh`**, the umbrella's `tools/jitpack/build.sh`: Maven 3.9.9 and every
  dependency from Google's mirror of Maven Central first, with backoff and Maven's 429 retry, so Central's
  `429 Too Many Requests` no longer loses a tag. The statx shim comes with it.

## [0.2.3] — 2026-10-12

No source changes since v0.2.2; re-released for updated upstream pins.

No source changes since v0.2.1; re-released for updated upstream pins.

No source changes since v0.2.0; re-released for updated upstream pins.

### Added

- The generated `README.md` has a new section, *When a managed value changes shape*: a release changes a value
  freely, and Studio's upgrade repairs a bot's old values like the rest of its code.

### Changed

- The generated plugin's Javadoc names `@ManagedMarker`, the contract's mark for a plugin's own managed-value
  annotation, instead of `@Managed`, which the contract deleted. That comment is the generated plugin's only
  change: it declares no managed value.

## [0.2.2] — 2026-10-10

No source changes since v0.2.1; re-released for updated upstream pins.

No source changes since v0.2.0; re-released for updated upstream pins.

### Changed

- The generated plugin's Javadoc names `@ManagedMarker`, the contract's mark for a plugin's own managed-value
  annotation, instead of `@Managed`, which the contract deleted. That comment is the generated plugin's only
  change: it declares no managed value.

## [0.2.1] — 2026-10-10

No source changes since v0.2.0; re-released for updated upstream pins.

### Changed

- The generated plugin's Javadoc names `@ManagedMarker`, the contract's mark for a plugin's own managed-value
  annotation, instead of `@Managed`, which the contract deleted. That comment is the generated plugin's only
  change: it declares no managed value.

## [0.2.0] — 2026-10-10

### Changed

- The generated plugin's Javadoc names `@ManagedMarker`, the contract's mark for a plugin's own managed-value
  annotation, instead of `@Managed`, which the contract deleted. That comment is the generated plugin's only
  change: it declares no managed value.

## [0.1.3] — 2026-10-06

### Changed

- The pom carries a real version, `-SNAPSHOT` on `main` and the release version on a tag, instead of the
  cosmetic `0.0.0-SNAPSHOT` (umbrella `docs/refactor/43-real-versions.md`).
- Published as `com.github.BotMakerDev:botmaker-plugin-archetype` (was `com.github.LiQiyeDev`), and a
  generated plugin's pom names the contract and the toolkit under `com.github.BotMakerDev`. Tags already
  built under the old groupId still resolve under it.
- The generated README has a *Try it in Studio* section: `mvn install`, pin the plugin in a bot, turn on
  the project's Dev mode, press Reload after each rebuild, and release before publishing the bot.

No source changes since v0.1.2; re-released for updated upstream pins.

### Changed

- `ExampleApi`'s `@Palette` drops `order`, which contract 0.4.0 deletes: offered classes are alphabetical.

## [0.1.2] — 2026-10-01

### Changed

- `ExampleApi`'s `@Palette` drops `order`, which contract 0.4.0 deletes: offered classes are alphabetical.

## [0.1.1] — 2026-09-29

### Changed

- **A generated plugin pins released versions, not `main-SNAPSHOT`.** `studioApiVersion` and
  `toolkitVersion` default to the newest contract and toolkit tags (`v0.3.0`, `v0.2.0` today), and the
  archetype's release writes the newest pair each time it is cut (`botmaker-cli`'s `ArchetypePin`). The tip
  of the contract's `main` is usually ahead of every released Studio, so a plugin generated at
  `main-SNAPSHOT` could be refused at load as *built for a newer Studio*. Checked: the skeleton generated
  at these tags builds from JitPack and passes its seven tests.

### Fixed

- **The archetype's integration test runs.** `src/test/resources/projects/basic` had no `goal.txt`, so
  `archetype:integration-test` skipped it with a warning and nothing checked that the descriptor generates a
  project. An empty `goal.txt` makes it generate and stop, as its comments always said it did.
- **Stale docs.** `Greeting`'s comment named `GreetingType` (it is `ExampleTypes.GREETING` since 0.1.0),
  `pluginName` pointed at *Manage Plugins* (Studio's window is *Plugins & Libraries*), and this changelog
  repeated earlier sections' text under later versions; each section now holds only its own entries.
- **Why IntelliJ does not show the module as Java** is written down: the skeleton's `.java` files are
  resources with `${package}` placeholders. README and `CLAUDE.md` say how to open the generated copy
  instead.

## [0.1.0] — 2026-09-29

### Changed

- **The skeleton's call-site editor is chosen by an annotation on the parameter**: `ExampleApi.greet(@Greetee
  String who)` and `SlotEditor.onParameter(Greetee.class).draw(() -> GreetingEditor::who)`, replacing
  `forCall(calls(ExampleApi.class, "greet"), 0, …)`.
- **The skeleton declares itself through the contract's steps and uses no toolkit base class.**
  `ExamplePlugin` is `StudioPlugin.id(ID).named(NAME).types(() -> ExampleTypes.ALL).editors(() ->
  ExampleEditors.ALL)` on `DeclaredPlugin`; `GreetingType` is `ExampleTypes.GREETING`,
  `PluginType.value(Greeting.class).fresh(…).editor(() -> GreetingEditor::of).writtenAsRecord()`; the call-site
  editor moved to `plugin/editors/ExampleEditors`.
- **The skeleton's `GreetingType` implements `EditableType`** (contract 0.3.0): a type its plugin draws says so,
  and `botmaker plugin validate` refuses a type nobody draws.

## [0.0.9] — 2026-09-26

### Changed

- **The example's call-site editor is `SlotEditor.forCall(SlotEditor.calls(ExampleApi.class, "greet"), 0,
  …)`** (contract 0.3.0), and its test builds slots from `TestContexts.method(ExampleApi.class, "greet")`
  rather than class and method names.

## [0.0.8] — 2026-09-23

### Changed

- **`ExamplePlugin` no longer overrides `buildCatalog()`.** The host finds every `@Palette` class in the
  plugin's jar, so `ExampleApi` is offered because it is annotated, and a new facade needs no line in the
  plugin class. `ExamplePluginTest` checks the annotations with `PaletteCatalog.of(ExampleApi.class)`.

- **The skeleton is laid out as the standard plugin package tree.** `api/` holds `ExampleApi` and
  `Greeting` (what a bot names), `plugin/` holds `ExamplePlugin` (wiring only), `plugin/types/GreetingType`
  and `plugin/editors/GreetingEditor`. The services file names `${package}.plugin.ExamplePlugin`. The rule
  the tree encodes — `plugin` → `internal` → `api`, and JavaFX or the toolkit only under `plugin` — is
  the umbrella's `docs/refactor/34-plugin-package-tree.md`, and the SDK is being moved onto the same tree.

- **The skeleton declares one type, and it is the documentation.** `buildValueTypes()`, the `GREETING`
  `ValueType` and its `Codecs.or(Codecs.of(…))` block are gone with the contract's value vocabulary. In their
  place are `Greeting` (a record a bot holds as a `@Param` field), `GreetingType` (one declaration: what a
  new one is and the components the host writes it as, through the toolkit's `AbstractPluginType`) and
  `GreetingEditor` (the widget, kept apart so a headless host can load the declaration without JavaFX).
  `ExamplePluginTest` asserts the round trip `build(components(v)) == v` where it asserted a codec's
  literal, and the call-site editor is `SlotEditor.forCall`. Still seven tests, still green unedited.

## [0.0.7] — 2026-09-21

### Changed

- **The generated plugin imports the contract's new packages.** `ExamplePlugin` and its test take
  `SlotEditor`, `SlotContext` and `ValueContext` from `com.botmaker.plugin.api.slot` now. A skeleton
  generated from an earlier archetype against `botmaker-studio-api` v0.1.6 will not compile — repoint the
  imports with the table in `botmaker-studio-api`'s changelog. The skeleton's shape is unchanged.

## [0.0.6] — 2026-09-21

No source changes since v0.0.5; re-released for updated upstream pins.

## [0.0.5] — 2026-09-19

No source changes since v0.0.4; re-released for updated upstream pins.

## [0.0.4] — 2026-09-18

No source changes since v0.0.3; re-released for updated upstream pins.

## [0.0.3] — 2026-09-16

### Fixed

- **The generated skeleton compiles again.** `ExamplePlugin`'s value codec passed `Source::string` where a
  codec's literal function must return a `String`; `Source.string` returns an `Expr` — a Java expression
  rather than merely text — so a freshly generated project failed with *incompatible types: bad return type
  in method reference*. The template calls `Source.string(text).source()` now. Everything this README claims
  is true again: the skeleton builds and passes seven tests unedited.

  It went unnoticed because nothing in the platform's own build ever generates a plugin — the only plugin
  that exists is compiled from the same reactor as the toolkit it uses, so it cannot be out of step with it.
  `botmaker-cli`'s `ArchetypeSkeletonTest` compiles this skeleton, loads it through `PluginLoader` and runs
  every `PluginValidator` check over it, so the next such drift fails a build instead of a stranger's first
  five minutes.

## [0.0.2] — 2026-09-02

### Changed

- **The generated skeleton targets Java 25 and JavaFX 25.0.4.** Its pom says `maven.compiler.release` rather
  than `source`/`target`, so a plugin author on a newer JDK compiles against 25's platform API rather than
  their own JDK's. A generated project needs a JDK 25 or newer.

## [0.0.1] — 2026-09-02

First release. `0.x` to match the platform the skeleton is generated against; the archetype itself pins
nothing and is forced by no other module's release, because what it ships is text.

### Added

- **The module** — the tenth BotMaker repository, and the first one aimed at somebody who does not work on
  BotMaker. Until now the only plugin was the SDK, written by hand inside the umbrella, which is exactly why
  the pom requirements were undocumented and untested.
- **A skeleton that builds and passes its tests with no edits** — a `pom.xml` with the three scopes that are
  easy to get wrong, the `META-INF/services` declaration, `ExampleApi` (one offered method and one
  `@Hidden`), `ExamplePlugin` (a palette, one registered `ValueType` with a codec, one slot editor chosen by
  the *call*) and `ExamplePluginTest` (seven tests, including the contexts the editor must **decline** —
  the half a plugin author never tests by hand).
- **The skeleton's codec writes its literal with `Source.string`** (2026-08-28), where it used to carry a
  private `quote(…)` escaping the backslash and the quote and nothing else. The example a beginner copies is
  the one they will copy into a real plugin, and a hand-rolled escaper is exactly the mistake the toolkit
  now owns: a pasted tab in a value becomes a compile error in somebody's bot.
- **Four required properties, each with a working default** — `pluginId`, `pluginName`, `studioApiVersion`,
  `toolkitVersion`. An archetype that stops to ask a question a beginner cannot answer is worse than one
  that guesses: a guess is visible in the generated files and can be edited.
- **`main-SNAPSHOT` as the default BotMaker version.** A real JitPack coordinate that never goes stale,
  rather than a released tag baked in here — which would owe an edit on every contract release and age
  silently between them. The generated README says to pin a tag before publishing.

### Deliberately absent

- **A `.gitignore` in the skeleton.** `archetype:jar` drops `**/.gitignore` through the archiver's default
  excludes, with no warning; every workaround ends with the generated project holding a file named something
  else. The generated README asks for one instead.
- **A second copy of the templates in the CLI.** `botmaker new` will shell to this archetype. The pom scopes
  are the thing that must not drift between two copies.
- **An integration test that builds what it generates.** That would resolve `main-SNAPSHOT` from the network
  inside `mvn install` at the umbrella root. The manual command is in `README.md` and runs against the local
  reactor.
