/*
 * Copyright 2025 Miroslav Pokorny (github.com/mP1)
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

package walkingkooka.storage.convert;

import org.junit.jupiter.api.Test;
import walkingkooka.Cast;
import walkingkooka.Either;
import walkingkooka.collect.list.Lists;
import walkingkooka.convert.Converter;
import walkingkooka.convert.Converters;
import walkingkooka.net.header.MediaType;
import walkingkooka.storage.StoragePath;
import walkingkooka.storage.StorageValue;
import walkingkooka.text.Indentation;
import walkingkooka.text.LineEnding;
import walkingkooka.tree.json.JsonNode;
import walkingkooka.tree.json.JsonString;
import walkingkooka.tree.json.convert.JsonNodeConverters;
import walkingkooka.tree.json.marshall.JsonNodeMarshallUnmarshallContextTesting;
import walkingkooka.util.HasLocaleTesting;

import java.util.Optional;

public final class StorageConverterStorageValueToMultiLineTextSharedJsonTest extends StorageConverterStorageValueToMultiLineTextSharedTestCase<StorageConverterStorageValueToMultiLineTextShared<FakeStorageConverterContext>>
    implements HasLocaleTesting,
    JsonNodeMarshallUnmarshallContextTesting {

    private final static Optional<Object> OPTIONAL_LOCALE = Optional.of(LOCALE);

    private final static StoragePath STORAGE_PATH_ENV = StoragePath.parse("/dir/message.json");

    private final static Optional<MediaType> CONTENT_TYPE = Optional.of(MediaType.APPLICATION_JSON);

    @Test
    public void testConvertStorageValueHasJsonWithoutContentTypeToMultiLineText() {
        this.convertAndCheck(
            StorageValue.with(STORAGE_PATH_ENV)
                .setValue(OPTIONAL_LOCALE)
                .clearContentType(),
            "\"en-AU\""
        );
    }

    @Test
    public void testConvertStorageValueHasJsonWithContentTypeToMultiLineText() {
        this.convertAndCheck(
            StorageValue.with(STORAGE_PATH_ENV)
                .setValue(OPTIONAL_LOCALE)
                .setContentType(CONTENT_TYPE),
            "\"en-AU\""
        );
    }

    @Test
    public void testConvertStorageValueHasJsonWithoutFileExtensionToMultiLineText() {
        final StoragePath storagePath = StoragePath.parse("/dir/message");

        this.convertAndCheck(
            StorageValue.with(storagePath)
                .setValue(
                    OPTIONAL_LOCALE
                ).setContentType(CONTENT_TYPE),
            "\"en-AU\""
        );
    }

    @Override
    public StorageConverterStorageValueToMultiLineTextSharedJson<FakeStorageConverterContext> createConverter() {
        return StorageConverterStorageValueToMultiLineTextSharedJson.instance();
    }

    @Override
    public FakeStorageConverterContext createContext() {
        return new FakeStorageConverterContext() {

            @Override
            public boolean canConvert(final Object value,
                                      final Class<?> type) {
                return this.converter.canConvert(
                    value,
                    type,
                    this
                );
            }

            @Override
            public <T> Either<T, String> convert(final Object value,
                                                 final Class<T> target) {
                return this.converter.convert(
                    value,
                    target,
                    this
                );
            }

            private final Converter<FakeStorageConverterContext> converter = Converters.collection(
                Lists.of(
                    Converters.toText(),
                    JsonNodeConverters.toJsonNode()
                )
            );

            @Override
            public Indentation indentation() {
                return INDENTATION;
            }

            @Override
            public LineEnding lineEnding() {
                return LINE_ENDING;
            }

            @Override
            public Optional<JsonString> typeName(Class<?> type) {
                return JSON_NODE_UNMARSHALL_CONTEXT.typeName(type);
            }

            @Override
            public JsonNode marshall(final Object value) {
                return JSON_NODE_MARSHALL_CONTEXT.marshall(value);
            }
        };
    }

    @Test
    public void testToString() {
        this.toStringAndCheck(
            this.createConverter(),
            "*.json to MultiLineText"
        );
    }

    @Override
    public Class<StorageConverterStorageValueToMultiLineTextShared<FakeStorageConverterContext>> type() {
        return Cast.to(StorageConverterStorageValueToMultiLineTextSharedJson.class);
    }
}
