package com.example.greetings.plugin.editors;

import com.example.greetings.api.Greeting;
import com.botmaker.plugin.api.slot.ValueContext;
import com.botmaker.plugin.api.value.Expr;
import com.botmaker.plugin.toolkit.Editors;
import com.botmaker.plugin.toolkit.Fields;
import javafx.scene.Node;

/**
 * What a {@link Greeting} looks like when a bot author clicks one.
 *
 * <p>The editor is handed the greeting as the bot wrote it, never text: {@code ctx.expression(Greeting.class)} is
 * the calls that build it, {@code Greeting.to("world").times(2)}, and {@code ctx.set(…)} hands an edit of them back.
 * Edit the expression, not the object it evaluates to: an object forgets that the bot wrote {@code .times(2)}, a
 * comment between the calls, or a parameter in place of the text, and writing it back would lose them.
 */
public final class GreetingEditor {

    private GreetingEditor() {
    }

    /** The argument of {@code greet}: who to greet, typed. */
    public static Node who(ValueContext ctx) {
        return Editors.text(ctx, "Who to greet");
    }

    public static Node of(ValueContext ctx) {
        Expr<Greeting> current = ctx.expression(Greeting.class);
        // set answers why a write was refused (it would not compile): say it, or the author sees nothing happen.
        return Fields.committing(who(current), "Who to greet",
                who -> ctx.set(renamed(current, who)).ifPresent(ctx.services()::status));
    }

    /**
     * The greeting to {@code who} instead, every call after {@code Greeting.to} kept as the bot wrote it. Kept apart
     * from the field so a plain test checks it: {@code GreetingEditorTest}.
     */
    public static Expr<Greeting> renamed(Expr<Greeting> greeting, String who) {
        try {
            return greeting.made(Greeting::to, Expr.of(who));
        } catch (IllegalArgumentException startsWithNoFactory) {
            // A constant, a parameter, or Java the host keeps as written: nothing of it to keep, so a new greeting.
            return Expr.call(Greeting::to, Expr.of(who));
        }
    }

    /** Who the greeting is to, or nothing when the host cannot evaluate it here: building an editor never throws. */
    private static String who(Expr<Greeting> greeting) {
        try {
            return greeting.value().who();
        } catch (Expr.Unreadable unread) {
            return "";
        }
    }
}
