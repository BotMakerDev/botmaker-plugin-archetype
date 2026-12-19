package com.example.greetings.api;

/**
 * <b>Level 2, a palette block.</b> The API this plugin offers a bot, and the class its palette entries are
 * read off.
 *
 * <p>Plain Java: the plugin's {@code ExamplePalette} offers this class, so every {@code public} method declared
 * here is offered in Studio's block palette, and takes one back out ({@link #internalHelper}). Nothing here names
 * Studio.
 *
 * <p>A bot only ever writes down the names in {@code api}, so treat this package as the version boundary —
 * you may add to it freely, and anything you remove breaks a bot that already spelled it. What a bot needs
 * but never names goes in {@code internal}; what only Studio needs goes in the plugin module, which is the only
 * one that may touch JavaFX or the toolkit.
 */
public final class ExampleApi {

    private ExampleApi() {
    }

    /**
     * Says hello. Replace this with the first thing your plugin actually does.
     *
     * <p>{@code who} is what {@code ExampleEditors}' slot editor draws. That editor is chosen by the
     * {@link Greetee} on the parameter rather than by the argument's type, which is the only way to tell this
     * {@code String} apart from every other {@code String} in a bot.
     */
    public static String greet(@Greetee String who) {
        return "Hello, " + who + "!";
    }

    /** Not offered in the palette: {@code ExamplePalette} hides it, so a public method stays public and stays out. */
    public static String internalHelper(String who) {
        return who == null ? "" : who.strip();
    }
}
