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
import walkingkooka.net.HasUrlFragmentTesting;
import walkingkooka.net.UrlFragment;
import walkingkooka.text.CaseSensitivity;
import walkingkooka.tree.json.marshall.JsonNodeMarshallContext;
import walkingkooka.tree.json.marshall.JsonNodeMarshallUnmarshallContext;
import walkingkooka.tree.json.marshall.JsonNodeMarshaller;
import walkingkooka.tree.json.marshall.JsonNodeMarshallerTesting2;
import walkingkooka.tree.json.marshall.JsonNodeMarshallerUnmarshallerTesting;
import walkingkooka.tree.json.marshall.JsonNodeUnmarshallContext;
import walkingkooka.tree.json.marshall.JsonNodeUnmarshaller;
import walkingkooka.tree.json.marshall.JsonNodeUnmarshallerTesting2;

public interface PluginNameTesting<N extends PluginNameLike<N>> extends NameTesting2<N, N>,
    JsonNodeMarshallerTesting2<JsonNodeMarshaller<N, JsonNodeMarshallContext>, N, JsonNodeMarshallContext>,
    JsonNodeUnmarshallerTesting2<JsonNodeUnmarshaller<N, JsonNodeUnmarshallContext>, N, JsonNodeUnmarshallContext>,
    JsonNodeMarshallerUnmarshallerTesting<N, JsonNodeMarshallUnmarshallContext>,
    HasUrlFragmentTesting {

    // Comparator ......................................................................................................

    @Override
    default void testCompareDifferentCase() {
        throw new UnsupportedOperationException();
    }

    @Test
    default void testSort() {
        final N a = this.createName("aaa");
        final N b = this.createName("date-of-month");
        final N c = this.createName("text-case-insensitive");
        final N d = this.createName("month-of-year");

        this.compareToArraySortAndCheck(
            a, b, c, d,
            a, b, d, c
        );
    }

    @Override
    default CaseSensitivity caseSensitivity() {
        return CaseSensitivity.SENSITIVE;
    }

    @Override
    default String nameText() {
        return "string";
    }

    @Override
    default String differentNameText() {
        return "different";
    }

    @Override
    default String nameTextLess() {
        return "day-of-month";
    }

    @Override
    default int minLength() {
        return 1;
    }

    @Override
    default int maxLength() {
        return Integer.MAX_VALUE;
    }

    @Override
    default String possibleValidChars(final int position) {
        return 0 == position ?
            ASCII_LETTERS.toLowerCase() :
            ASCII_LETTERS_DIGITS.toLowerCase() + "-";
    }

    @Override
    default String possibleInvalidChars(final int position) {
        return CONTROL + BYTE_NON_ASCII;
    }

    // Json.............................................................................................................

    @Override
    default JsonNodeMarshaller<N, JsonNodeMarshallContext> createJsonNodeMarshaller() {
        return (final N pluginName, final JsonNodeMarshallContext context) -> context.marshall(pluginName);
    }

    @Override
    default N createJsonNodeMarshallingValue() {
        return this.createObject();
    }

    @Override
    default JsonNodeMarshallUnmarshallContext createContext() {
        return JSON_NODE_MARSHALL_UNMARSHALL_CONTEXT;
    }

    @Override
    default Class<N> jsonNodeMarshallingValueType() {
        return this.type();
    }

    // HasUrlFragment...................................................................................................

    @Test
    default void testUrlFragment() {
        final N name = this.createObject();
        this.urlFragmentAndCheck(
            name,
            UrlFragment.with(name.value())
        );
    }
}
