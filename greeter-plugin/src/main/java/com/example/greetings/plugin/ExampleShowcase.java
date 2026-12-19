package com.example.greetings.plugin;

import com.example.greetings.api.Greeting;
import com.botmaker.plugin.api.Showcase;
import com.botmaker.plugin.api.ShowcaseHolder;
import com.botmaker.plugin.api.value.Expr;
import com.botmaker.plugin.api.value.Ref;

/**
 * What this plugin's showcase bot holds: the bot the plugin window's <i>Looks like</i> tab draws each type against.
 * Studio makes that bot on your computer only; you never write, open or commit it.
 *
 * <p>Here, the {@code Greeting} the tab's slot holds: {@code Greeting.to("World")}. A plugin whose editors read the
 * bot's own files (a picker of its screens or pictures) also gives the showcase some, by {@code constant},
 * {@code group} and {@code resources}. Each expression is built only when Studio writes the showcase.
 */
final class ExampleShowcase implements ShowcaseHolder {

    private static final Ref.Of1<String, Greeting> TO = Greeting::to;

    @Override
    public Showcase showcase() {
        return Showcase.of().sample(Greeting.class, services -> Expr.call(TO, Expr.of("World")));
    }
}
