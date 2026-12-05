/*
 * Copyright 2024 Miroslav Pokorny (github.com/mP1)
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 *
 */

package walkingkooka.plugin;

import org.junit.jupiter.api.Test;
import walkingkooka.collect.set.ImmutableSortedSetTesting;
import walkingkooka.collect.set.SortedSets;
import walkingkooka.net.HasUrlFragmentTesting;
import walkingkooka.test.ParseStringTesting;
import walkingkooka.text.HasTextTesting;
import walkingkooka.text.printer.TreePrintableTesting;
import walkingkooka.tree.json.JsonNode;
import walkingkooka.tree.json.marshall.JsonNodeMarshallContext;
import walkingkooka.tree.json.marshall.JsonNodeMarshallUnmarshallContext;
import walkingkooka.tree.json.marshall.JsonNodeMarshaller;
import walkingkooka.tree.json.marshall.JsonNodeMarshallerTesting2;
import walkingkooka.tree.json.marshall.JsonNodeMarshallerUnmarshallerTesting;
import walkingkooka.tree.json.marshall.JsonNodeUnmarshallContext;
import walkingkooka.tree.json.marshall.JsonNodeUnmarshallerTesting2;

import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

public final class PluginNameSetTest implements ImmutableSortedSetTesting<PluginNameSet, PluginName>,
    HasTextTesting,
    ParseStringTesting<PluginNameSet>,
    TreePrintableTesting,
    JsonNodeMarshallerTesting2<JsonNodeMarshaller<PluginNameSet, JsonNodeMarshallContext>, PluginNameSet, JsonNodeMarshallContext>,
    JsonNodeUnmarshallerTesting2<PluginNameSet>,
    JsonNodeMarshallerUnmarshallerTesting<PluginNameSet, JsonNodeMarshallUnmarshallContext>,
    HasUrlFragmentTesting {

    private final static String PLUGIN_LABEL = PluginName.class.getSimpleName();

    @Test
    public void testWithIncludesNullFails() {
        assertThrows(
            NullPointerException.class,
            () -> PluginNameSet.with(
                SortedSets.of(
                    (PluginName)null
                )
            )
        );
    }

    // concat...........................................................................................................

    @Test
    public void testConcatNullFails() {
        assertThrows(
            NullPointerException.class,
            () -> this.createSet()
                .concat(null)
        );
    }

    // delete...........................................................................................................

    @Test
    public void testDeleteNullFails() {
        assertThrows(
            NullPointerException.class,
            () -> this.createSet()
                .delete(
                    null
                )
        );
    }

    @Test
    public void testDeleteBecomesEmpty() {
        final PluginName name = PluginName.with(
            PLUGIN_LABEL,
            "plugin-111"
        );

        assertSame(
            PluginNameSet.EMPTY,
            PluginNameSet.with(
                SortedSets.of(name)
            ).delete(name)
        );
    }

    // replace..........................................................................................................

    @Test
    public void testReplaceNullOldElementFails() {
        assertThrows(
            NullPointerException.class,
            () -> this.createSet()
                .replace(
                    null,
                    PluginName.with(
                        PLUGIN_LABEL,
                        "plugin-222"
                    )
                )
        );
    }

    @Test
    public void testReplaceNullNewElementFails() {
        assertThrows(
            NullPointerException.class,
            () -> this.createSet()
                .replace(
                    PluginName.with(
                        PLUGIN_LABEL,
                        "plugin-111"
                    ),
                    null
                )
        );
    }

    @Test
    public void testSetElementsIncludesNullFails() {
        assertThrows(
            NullPointerException.class,
            () -> this.createSet()
                .setElements(
                    SortedSets.of(
                        (PluginName)null
                    )
                )
        );
    }

    @Override
    public PluginNameSet createSet() {
        return PluginNameSet.with(
            SortedSets.of(
                PluginName.with(
                    PLUGIN_LABEL,
                    "plugin-111"
                ),
                PluginName.with(
                    PLUGIN_LABEL,
                    "plugin-222"
                )
            )
        );
    }

    // parseString......................................................................................................

    @Override
    public void testParseStringEmptyFails() {
        throw new UnsupportedOperationException();
    }

    @Test
    public void testParseInvalidCharacterFails() {
        this.parseStringInvalidCharacterFails(
            "plugin!1, plugin2",
            '!'
        );
    }

    @Test
    public void testParseInvalidCharacterSecondPluginNameFails() {
        this.parseStringInvalidCharacterFails(
            "plugin1, plugin2!",
            '!'
        );
    }

    @Test
    public void testParseEmpty() {
        assertSame(
            PluginNameSet.EMPTY,
            this.parseStringAndCheck(
                "",
                PluginNameSet.EMPTY
            )
        );
    }

    @Test
    public void testParseSpaces() {
        assertSame(
            PluginNameSet.EMPTY,
            this.parseStringAndCheck(
                "   ",
                PluginNameSet.EMPTY
            )
        );
    }

    @Test
    public void testParse() {
        this.parseStringAndCheck(
            "plugin-111,plugin-222",
            this.createSet()
        );
    }

    @Test
    public void testParseWithExtraSpaces() {
        this.parseStringAndCheck(
            " plugin-111 , plugin-222 ",
            this.createSet()
        );
    }

    @Override
    public PluginNameSet parseString(final String text) {
        return PluginNameSet.parse(text);
    }

    // HasText..........................................................................................................

    @Test
    public void testText() {
        this.textAndCheck(
            this.createSet(),
            "plugin-111,plugin-222"
        );
    }

    // TreePrintable....................................................................................................

    @Test
    public void testTreePrint() {
        this.treePrintAndCheck(
            this.createSet(),
            "plugin-111\n" +
                "plugin-222\n"
        );
    }

    // json.............................................................................................................

    @Test
    public void testMarshall() {
        this.marshallAndCheck(
            this.createJsonNodeMarshallingValue(),
            "\"plugin-111,plugin-222\""
        );
    }

    @Override
    public PluginNameSet unmarshall(final JsonNode jsonNode,
                                    final JsonNodeUnmarshallContext context) {
        return PluginNameSet.unmarshall(
            jsonNode,
            context
        );
    }

    @Override
    public JsonNodeMarshaller<PluginNameSet, JsonNodeMarshallContext> createJsonMarshaller() {
        return (final PluginNameSet pluginNameSet, final JsonNodeMarshallContext context) -> context.marshall(pluginNameSet);
    }

    @Override
    public PluginNameSet createJsonNodeMarshallingValue() {
        return this.createSet();
    }

    @Override
    public Class<PluginNameSet> jsonNodeMarshallingValueType() {
        return this.type();
    }

    @Override
    public JsonNodeMarshallUnmarshallContext createContext() {
        return JSON_NODE_MARSHALL_UNMARSHALL_CONTEXT;
    }

    // HasUrlFragment...................................................................................................

    @Test
    public void testUrlFragment() {
        this.urlFragmentAndCheck(
            this.createSet(),
            "plugin-111,plugin-222"
        );
    }

    // class............................................................................................................

    @Override
    public Class<PluginNameSet> type() {
        return PluginNameSet.class;
    }
}
