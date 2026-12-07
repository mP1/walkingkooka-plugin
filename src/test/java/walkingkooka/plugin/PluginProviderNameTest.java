/*
 * Copyright 2019 Miroslav Pokorny (github.com/mP1)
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
import walkingkooka.naming.NameTesting2;
import walkingkooka.reflect.PublicClassTesting;
import walkingkooka.text.CaseSensitivity;
import walkingkooka.tree.json.marshall.JsonNodeMarshallContext;
import walkingkooka.tree.json.marshall.JsonNodeMarshallUnmarshallContext;
import walkingkooka.tree.json.marshall.JsonNodeMarshaller;
import walkingkooka.tree.json.marshall.JsonNodeMarshallerTesting2;
import walkingkooka.tree.json.marshall.JsonNodeMarshallerUnmarshallerTesting;
import walkingkooka.tree.json.marshall.JsonNodeUnmarshallContext;
import walkingkooka.tree.json.marshall.JsonNodeUnmarshaller;
import walkingkooka.tree.json.marshall.JsonNodeUnmarshallerTesting2;

final public class PluginProviderNameTest implements PublicClassTesting<PluginProviderName>,
    NameTesting2<PluginProviderName, PluginProviderName>,
    JsonNodeMarshallerTesting2<JsonNodeMarshaller<PluginProviderName, JsonNodeMarshallContext>, PluginProviderName, JsonNodeMarshallContext>,
    JsonNodeUnmarshallerTesting2<JsonNodeUnmarshaller<PluginProviderName, JsonNodeUnmarshallContext>, PluginProviderName, JsonNodeUnmarshallContext>,
    JsonNodeMarshallerUnmarshallerTesting<PluginProviderName, JsonNodeMarshallUnmarshallContext> {

    // Comparator ......................................................................................................

    @Test
    public void testSort() {
        final PluginProviderName a = PluginProviderName.with("STRING");
        final PluginProviderName b = PluginProviderName.with("date-of-month");
        final PluginProviderName c = PluginProviderName.with("text-case-insensitive");
        final PluginProviderName d = PluginProviderName.with("month-of-year");

        this.compareToArraySortAndCheck(
            a, b, c, d,
            a, b, d, c
        );
    }

    @Override
    public PluginProviderName createName(final String name) {
        return PluginProviderName.with(name);
    }

    @Override
    public CaseSensitivity caseSensitivity() {
        return CaseSensitivity.SENSITIVE;
    }

    @Override
    public String nameText() {
        return "plugin-provider-1";
    }

    @Override
    public String differentNameText() {
        return "different";
    }

    @Override
    public String nameTextLess() {
        return "abc-plugin-provder";
    }

    @Override
    public int minLength() {
        return 1;
    }

    @Override
    public int maxLength() {
        return Integer.MAX_VALUE;
    }

    @Override
    public String possibleValidChars(final int position) {
        return 0 == position ?
            ASCII_LETTERS :
            ASCII_LETTERS_DIGITS + "-";
    }

    @Override
    public String possibleInvalidChars(final int position) {
        return CONTROL + BYTE_NON_ASCII;
    }

    // Json.............................................................................................................

    @Override
    public JsonNodeMarshaller<PluginProviderName, JsonNodeMarshallContext> createJsonNodeMarshaller() {
        return (final PluginProviderName pluginProviderName, final JsonNodeMarshallContext context) -> context.marshall(pluginProviderName);
    }

    @Override
    public JsonNodeUnmarshaller<PluginProviderName, JsonNodeUnmarshallContext> createJsonNodeUnmarshaller() {
        return PluginProviderName::unmarshall;
    }

    @Override
    public PluginProviderName createJsonNodeMarshallingValue() {
        return this.createObject();
    }

    @Override
    public Class<PluginProviderName> jsonNodeMarshallingValueType() {
        return PluginProviderName.class;
    }

    @Override
    public JsonNodeMarshallUnmarshallContext createContext() {
        return JSON_NODE_MARSHALL_UNMARSHALL_CONTEXT;
    }

    // Class............................................................................................................

    @Override
    public Class<PluginProviderName> type() {
        return PluginProviderName.class;
    }
}
