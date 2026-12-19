package com.example.greetings.plugin;

import com.example.greetings.api.ExampleApi;
import com.example.greetings.api.Greeting;
import com.example.greetings.plugin.editors.ExampleEditors;
import com.example.greetings.plugin.types.ExampleTypes;
import com.example.greetings.plugin.values.ExampleValues;
import com.botmaker.plugin.api.Showcase;
import com.botmaker.plugin.api.catalog.PaletteCatalog;
import com.botmaker.plugin.api.slot.SlotEditor;
import com.botmaker.plugin.api.source.ManagedParam;
import com.botmaker.plugin.host.Exprs;
import com.botmaker.plugin.toolkit.testing.PluginTests;
import com.botmaker.plugin.toolkit.testing.TestContexts;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * What can be asserted about a plugin with no host, no project and no JavaFX thread.
 *
 * <p>{@code TestContexts} is the toolkit's recording {@code ValueContext}/{@code SlotContext}: it answers the
 * questions an editor asks and records what the editor writes. Without it the first thing a plugin author has
 * to write is a stub, which is why the half of an editor that is easiest to get wrong — <b>the predicate</b>,
 * and specifically the contexts it must DECLINE — usually goes untested.
 *
 * <p>Building the node itself is not asserted here: {@code Editors} returns real JavaFX controls, and a
 * headless build has no toolkit to construct them on. Run those in an integration test with TestFX, or by
 * loading the plugin in Studio.
 */
class ExamplePluginTest {

    private final ExamplePlugin plugin = new ExamplePlugin();

    /** The host reads the plugin's palette exactly like this; {@code botmaker plugin validate} asks the same. */
    private static final PaletteCatalog PALETTE = new ExamplePlugin().catalog();

    /**
     * A host finds a plugin only through the {@code botmaker.plugin} property of its pom, so a plugin class
     * renamed or moved without it loads nothing, and nothing else says so. The same check constructs the plugin
     * and builds every holder it names, as a host does.
     */
    @Test
    void the_pom_names_this_plugin_and_a_host_can_load_it() {
        PluginTests.assertDeclared(ExamplePlugin.class);
    }

    /** A declaration written as a field and never listed by its holder's method is declared nowhere. */
    @Test
    void every_holder_lists_every_field() {
        PluginTests.assertListsEveryField(ExampleTypes.class);
        PluginTests.assertListsEveryField(ExampleValues.class);
        PluginTests.assertListsEveryField(ExampleEditors.class);
    }

    @Test
    void the_palette_is_well_formed() {
        // problems() is load-time validation, collected rather than thrown: no malformed catalog may be the
        // reason a user's project will not open. An empty list is the assertion worth holding.
        assertTrue(PALETTE.problems().isEmpty(), PALETTE.problems().toString());
    }

    @Test
    void the_hidden_member_is_not_offered() {
        assertTrue(offers("greet"));
        assertFalse(offers("internalHelper"));
    }

    @Test
    void the_showcase_holds_a_greeting_for_the_looks_like_tab() {
        // Built here with no bot: a step's expression must not need one, since Studio builds it while it writes the
        // showcase. Exprs (plugin-host, a test dependency) writes it as the showcase will hold it.
        Showcase.Sample sample = (Showcase.Sample) plugin.showcase().steps().getFirst();
        assertEquals(Greeting.class, sample.type());
        assertEquals("Greeting.to(\"World\")", Exprs.write(sample.sample().build(null)));
    }

    @Test
    void the_greeting_is_the_one_type_this_plugin_owns() {
        assertEquals(1, plugin.types().size());
        assertEquals(Greeting.class, plugin.types().getFirst().type());
    }

    /**
     * The host writes a greeting your code built by its factory's parts and reads it back through
     * {@code build}, so a value that did not survive this would be rewritten every time a bot is saved.
     * {@code botmaker plugin validate} asks the same question of every type a plugin declares.
     */
    @Test
    void a_greeting_survives_being_taken_apart_and_put_back() {
        var type = ExampleTypes.GREETING;
        Greeting fresh = type.fresh();
        assertEquals(fresh, type.build(type.components(fresh)));
        Greeting quoted = Greeting.to("it's \"quoted\"");
        assertEquals(quoted, type.build(type.components(quoted)));
    }

    /**
     * {@code writtenAs(Greeting::to)} names no part: {@code who} is read by {@code who()}. The link
     * {@code times(int)} is not declared: the host edits it where the bot wrote it, and refuses to write a
     * greeting your code built with it, which the factory alone would build without.
     */
    @Test
    void a_greeting_is_written_by_its_factory_and_its_link_is_the_bots() {
        assertEquals("to", ExampleTypes.GREETING.factory().getName());
        assertFalse(ExampleTypes.GREETING.rebuilds(Greeting.to("world").times(2)));
    }

    /**
     * The one value this plugin keeps in a bot: a parameter Studio writes into the bot's {@code Greetings}
     * class, starting as a greeting the type above can write. {@code botmaker plugin validate} checks the same.
     */
    @Test
    void the_welcome_is_a_parameter_studio_writes_into_the_bot() {
        assertEquals(List.of(ExampleValues.WELCOME), plugin.managedValues());
        ManagedParam<Greeting> welcome = ExampleValues.WELCOME;
        assertEquals("Greetings", welcome.holder());
        assertEquals(Greeting.to("world"), welcome.initial());
        assertEquals(welcome.initial(), ExampleTypes.GREETING.build(
                ExampleTypes.GREETING.components(ExampleValues.welcome())));
    }

    @Test
    void the_editor_claims_the_first_argument_of_greet() {
        assertTrue(editor().matches(
                TestContexts.slot(TestContexts.call(ExampleApi::greet), 0, "\"world\"")));
    }

    @Test
    void the_editor_declines_a_second_argument_another_call_and_an_unresolved_one() {
        assertFalse(editor().matches(TestContexts.slot(TestContexts.call(ExampleApi::greet), 1, "\"x\"")));
        assertFalse(editor().matches(
                TestContexts.slot(TestContexts.call(ExampleApi::internalHelper), 0, "\"x\"")));
        assertFalse(editor().matches(TestContexts.slot(null, 0, "\"x\"")));
    }

    @Test
    void the_editor_declines_a_parameters_row() {
        // The case a plugin author never hits by hand: every context in front of you while developing an
        // editor is a slot with a call in it. A row has no call behind it, so a call-site predicate must
        // decline rather than guess.
        assertFalse(editor().matches(TestContexts.row(String.class, "world")));
    }

    private SlotEditor editor() {
        return plugin.slotEditors().get(0);
    }

    private boolean offers(String member) {
        return PALETTE.offers(ExampleApi.class, member);
    }
}
