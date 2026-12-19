# botmaker-plugin-archetype

The example **BotMaker Studio plugin**, and the project a new plugin starts as:

```bash
botmaker plugin new discord-notifier --owner somedev --plugin-name "Discord Notifier"
```

[`botmaker plugin new`](https://github.com/BotMakerDev/botmaker-cli) copies this plugin as it was when that
`botmaker` was released, and renames it: the package and its directories, the plugin's name, the pom's
coordinates (the plugin's identity, `com.github.<owner>:<artifact-id>`) and the class its `botmaker.plugin` property
names. It adds `jitpack.yml` and `.jitpack/`, the JitPack build the cli owns (this repository's own are its build,
not the template's). Every option has a default derived from the artifact id. Without the cli, copy this repository
at a tag and rename those by hand.

It was a `maven-archetype` (`mvn archetype:generate`) until 2026-10-19. It is a plain plugin now, so CI builds
and tests exactly the project a newcomer gets.

## What is in it

A plugin that **builds and passes its tests as it stands**, package `com.example.greetings`, named `Greeter`:

- two modules, as every plugin is laid out (2026-12-19): `greeter`, the library a bot uses (`api`), and
  `greeter-plugin`, the plugin Studio loads (`plugin`), under the repository's `pom.xml`, which holds the version.
- `greeter-plugin/pom.xml` with the scopes that are easy to get wrong: `botmaker-studio-api` `compile` (level 3
  marks the bot's code), `botmaker-plugin-toolkit` `compile`, `javafx-controls` `provided`.
- that pom's `botmaker.plugin` property, the only way Studio finds the plugin; its `groupId:artifactId` is the
  plugin's identity (the artifactId ends in `-plugin`) and its `<name>` what Studio shows.
- One of each thing a plugin does, labelled in the code as levels:
  1. a value type: `api/Greeting`, `plugin/types/ExampleTypes`, `plugin/editors/GreetingEditor`;
  2. a palette block: `api/ExampleApi`, with `api/Greetee` and `plugin/editors/ExampleEditors` for the one
     argument that needs an editor of its own;
  3. a managed value: `api/GreetValue` and `plugin/values/ExampleValues`, a `@Param` Studio writes into the bot.
- `plugin/ExamplePluginTest`: nine tests, including the contexts the editor must *decline*.

`src/template/README.md` is the README a new plugin gets; it walks through the same files.
`src/template/DECLARE.md`, "Declare a plugin in 10 minutes", is the one page to read first: it quotes the
example's code, and the build checks that the quotes still match.

## The versions it pins

The pom pins one version: its parent, `botmaker-plugin-parent`, which pins the contract, the toolkit and JavaFX
together. The parent's `-SNAPSHOT` on `main`, its released tag on a tag. A plugin made by a released `botmaker`
pins the parent released with it, and so the contract and toolkit a released Studio loads.

## Building

```bash
mvn install     # the plugin's jar and the `template` zip botmaker-cli bundles
```

It needs the parent beside it and the contract and toolkit at their `main` `-SNAPSHOT` in `~/.m2`: run
`mvn install` at the umbrella root first, or open this module in the umbrella in IntelliJ, where it is an ordinary Maven module.

Releases are cut from the umbrella only, with `--plugin-archetype <version>`.
