package com.example.greetings.plugin.editors;

import com.botmaker.plugin.api.value.Expr;
import com.botmaker.plugin.host.Exprs;
import com.example.greetings.api.Greeting;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * The editor's edit, tested the way Studio runs it: the greeting read from a bot's Java, edited, and written back.
 * {@code Exprs} comes from {@code botmaker-plugin-host} at {@code test} scope; your plugin's code never names it.
 */
class GreetingEditorTest {

    /** A rename keeps the link the bot wrote: {@code .times(2)} is not the editor's to drop. */
    @Test
    void a_rename_keeps_the_calls_after_the_factory() {
        String java = "Greeting.to(\"world\").times(2)";
        Expr<Greeting> greeting = Exprs.read(Greeting.class, java);
        assertEquals("Greeting.to(\"Ann\").times(2)", Exprs.write(GreetingEditor.renamed(greeting, "Ann"), java));
    }

    /** A greeting that starts with no factory call, here a constructor, is replaced by a new one. */
    @Test
    void a_greeting_with_no_factory_becomes_a_new_one() {
        Expr<Greeting> greeting = Exprs.read(Greeting.class, "new Greeting(\"world\", 2)");
        assertEquals("Greeting.to(\"Ann\")", Exprs.write(GreetingEditor.renamed(greeting, "Ann")));
    }

    /** Only what changed is written anew: the bot's spacing and comments stay. */
    @Test
    void a_rename_leaves_the_bots_comments() {
        String java = "Greeting.to(\"world\")  // the team\n        .times(2)";
        Expr<Greeting> greeting = Exprs.read(Greeting.class, java);
        assertEquals(java.replace("world", "Ann"), Exprs.write(GreetingEditor.renamed(greeting, "Ann"), java));
    }
}
