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
import walkingkooka.collect.set.ImmutableSetTesting;
import walkingkooka.naming.Name;
import walkingkooka.net.http.server.hateos.HateosResourceSetTesting2;
import walkingkooka.reflect.PublicClassTesting;
import walkingkooka.test.ParseStringTesting;
import walkingkooka.text.HasTextTesting;
import walkingkooka.tree.json.JsonNode;
import walkingkooka.tree.json.marshall.JsonNodeMarshallContext;
import walkingkooka.tree.json.marshall.JsonNodeMarshallUnmarshallContext;
import walkingkooka.tree.json.marshall.JsonNodeMarshaller;
import walkingkooka.tree.json.marshall.JsonNodeMarshallerTesting2;
import walkingkooka.tree.json.marshall.JsonNodeUnmarshallContext;
import walkingkooka.tree.json.marshall.JsonNodeUnmarshaller;
import walkingkooka.tree.json.marshall.JsonNodeUnmarshallerTesting2;

import java.util.stream.Collectors;

public interface PluginInfoSetLikeTesting<N extends Name & Comparable<N>,
    I extends PluginInfoLike<I, N>,
    IS extends PluginInfoSetLike<N, I, IS, S, A, AS>,
    S extends PluginSelectorLike<N>,
    A extends PluginAliasLike<N, S, A>,
    AS extends PluginAliasSetLike<N, I, IS, S, A, AS>>
    extends ImmutableSetTesting<IS, I>,
    HateosResourceSetTesting2<IS, I, N, JsonNodeMarshallUnmarshallContext>,
    JsonNodeMarshallerTesting2<JsonNodeMarshaller<IS, JsonNodeMarshallContext>, IS, JsonNodeMarshallContext>,
    JsonNodeUnmarshallerTesting2<JsonNodeUnmarshaller<IS, JsonNodeUnmarshallContext>, IS, JsonNodeUnmarshallContext>,
    ParseStringTesting<IS>,
    PublicClassTesting<IS>,
    HasTextTesting {

    // empty............................................................................................................

    @Test
    default void testEmpty() throws Exception {
        this.textAndCheck(
            (IS) this.type()
                .getField("EMPTY")
                .get(null),
            ""
        );
    }

    @Test
    default void testEmptyConcatText() throws Exception {
        final IS set = (IS) this.type()
            .getField("EMPTY")
            .get(null);

        final I info = this.info();

        this.textAndCheck(
            set.concat(
                info
            ),
            info.toString()
        );
    }

    I info();

    // aliasSet.........................................................................................................

    default void aliasSetAndCheck(final IS infos,
                                  final AS aliases) {
        this.checkEquals(
            aliases,
            infos.aliasSet(),
            infos::text
        );
    }

    // json.............................................................................................................

    @Override
    default JsonNodeMarshaller<IS, JsonNodeMarshallContext> createJsonNodeMarshaller() {
        return (final IS pluginInfoSetLike, final JsonNodeMarshallContext context) -> context.marshall(pluginInfoSetLike);
    }

    @Override
    default JsonNodeUnmarshaller<IS, JsonNodeUnmarshallContext> createJsonNodeUnmarshaller() {
        return (final JsonNode jsonNode,
                final JsonNodeUnmarshallContext context) -> context.unmarshall(
            jsonNode,
            this.jsonNodeMarshallingValueType()
        );
    }

    @Override
    default IS createJsonNodeMarshallingValue() {
        return this.createSet();
    }

    @Override
    default Class<IS> jsonNodeMarshallingValueType() {
        return this.type();
    }

    @Override
    default JsonNodeMarshallUnmarshallContext createContext() {
        return JSON_NODE_MARSHALL_UNMARSHALL_CONTEXT;
    }

    // hasText..........................................................................................................

    @Test
    default void testText() {
        final IS set = this.createSet();

        this.textAndCheck(
            set,
            set.stream()
                .map(Object::toString)
                .collect(Collectors.joining(", "))
        );
    }
}
