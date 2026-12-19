package com.example.greetings.plugin;

import com.example.greetings.api.ExampleApi;
import com.botmaker.plugin.api.PaletteHolder;
import com.botmaker.plugin.api.catalog.Category;
import com.botmaker.plugin.api.palette.PaletteSteps;
import com.botmaker.plugin.api.value.Ref;

/**
 * <b>Level 2, a palette block:</b> what Studio's block palette offers of the library.
 *
 * <p>{@code offer} names a class of the library; every {@code public} method it declares is then offered, and
 * {@code hidden} takes one back out. Classes are named by class literal and members by method reference, never
 * by string, so renaming {@code ExampleApi.greet} renames the palette entry and cannot leave a palette pointing at a
 * member that no longer exists. The library itself carries no mark of any of this: it stays plain Java.
 *
 * <p>The unit of a palette entry is the member <em>name</em>, not the overload: two {@code greet} methods make one
 * menu entry with a submenu, not two entries. A method reference to an overloaded or generic method needs a cast to
 * say which ({@code (Ref.Of1<String, String>) ExampleApi::internalHelper}).
 */
public final class ExamplePalette implements PaletteHolder {

    @Override
    public PaletteSteps palette() {
        return PaletteSteps.of()
                .offer(ExampleApi.class, Category.of("util", "Greeter"), "👋", "")
                .hidden((Ref.Of1<String, String>) ExampleApi::internalHelper,
                        "a public method a bot never calls itself");
    }
}
