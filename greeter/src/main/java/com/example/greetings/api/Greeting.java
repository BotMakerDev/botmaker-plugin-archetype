package com.example.greetings.api;

/**
 * <b>Level 1, a value type:</b> a value this plugin owns, who to greet and how many times.
 *
 * <p>A bot holds one the way it holds any other value — as a parameter, a method of a {@code @Param} class,
 * which Studio's Parameters window draws with {@code GreetingEditor}:
 *
 * <pre>{@code
 * public Greeting welcome() {
 *     return Greeting.to("world").times(2);
 * }
 * }</pre>
 *
 * <p>That line is the whole of how a greeting is stored. It is Java in the bot's own source, so a rename
 * javac can see fails the build naming the file, and there is no id and no text format to keep stable.
 * What must stay stable is what the host reads back: the factory {@link #to} and the link {@link #times(int)}.
 * The link is not declared: the host reads a bot's chain by calling these methods, and an editor edits it call by
 * call, as the bot wrote it ({@code GreetingEditor}). Any public method answering a {@code Greeting} is a link.
 */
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
