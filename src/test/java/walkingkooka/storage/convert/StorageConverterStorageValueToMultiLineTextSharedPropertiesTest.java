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
import walkingkooka.props.HasProperties;
import walkingkooka.props.HasPropertiesTesting;
import walkingkooka.props.Properties;
import walkingkooka.storage.StoragePath;
import walkingkooka.storage.StorageValue;
import walkingkooka.text.LineEnding;

import java.util.Optional;

public final class StorageConverterStorageValueToMultiLineTextSharedPropertiesTest extends StorageConverterStorageValueToMultiLineTextSharedTestCase<StorageConverterStorageValueToMultiLineTextSharedProperties<FakeStorageConverterContext>> 
    implements HasPropertiesTesting {

    private final static Properties PROPERTIES = Properties.parse("hello=world\njump=how\n");

    private final static HasProperties HAS_PROPERTIES = new HasProperties() {
        @Override
        public Properties properties() {
            return PROPERTIES;
        }
    };

    private final static StoragePath STORAGE_PATH_PROPERTIES = StoragePath.parse("/dir/config.properties");

    private final static Optional<MediaType> CONTENT_TYPE = Optional.of(MediaType.TEXT_PROPERTIES);

    @Test
    public void testConvertStorageValueHasPropertiesWithoutContentTypeToMultiLineText() {
        this.convertAndCheck(
            StorageValue.with(STORAGE_PATH_PROPERTIES)
                .setValue(
                    Optional.of(HAS_PROPERTIES)
                ).clearContentType(),
            "hello=world\n" +
                "jump=how\n"
        );
    }

    @Test
    public void testConvertStorageValueHasPropertiesWithContentTypeToMultiLineText() {
        this.convertAndCheck(
            StorageValue.with(STORAGE_PATH_PROPERTIES)
                .setValue(
                    Optional.of(HAS_PROPERTIES)
                ).setContentType(CONTENT_TYPE),
            "hello=world\n" +
                "jump=how\n"
        );
    }

    @Test
    public void testConvertStorageValueHasPropertiesWithoutFileExtensionToMultiLineText() {
        final StoragePath storagePath = StoragePath.parse("/dir/config");

        this.convertAndCheck(
            StorageValue.with(storagePath)
                .setValue(
                    Optional.of(HAS_PROPERTIES)
                ).setContentType(CONTENT_TYPE),
            "hello=world\n" +
                "jump=how\n"
        );
    }

    @Override
    public StorageConverterStorageValueToMultiLineTextSharedProperties<FakeStorageConverterContext> createConverter() {
        return StorageConverterStorageValueToMultiLineTextSharedProperties.instance();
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
                    Converters.toProperties(),
                    Converters.toMultiLineText()
                )
            );

            @Override
            public LineEnding lineEnding() {
                return LINE_ENDING;
            }
        };
    }

    @Test
    public void testToString() {
        this.toStringAndCheck(
            this.createConverter(),
            "*.properties to MultiLineText"
        );
    }

    @Override
    public Class<StorageConverterStorageValueToMultiLineTextSharedProperties<FakeStorageConverterContext>> type() {
        return Cast.to(StorageConverterStorageValueToMultiLineTextSharedProperties.class);
    }
}
