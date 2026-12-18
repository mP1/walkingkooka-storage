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
import walkingkooka.Binary;
import walkingkooka.Cast;
import walkingkooka.Either;
import walkingkooka.collect.list.Lists;
import walkingkooka.collect.list.SemiColonStringList;
import walkingkooka.convert.Converter;
import walkingkooka.convert.ConverterContext;
import walkingkooka.convert.Converters;
import walkingkooka.net.header.MediaType;
import walkingkooka.storage.StorageBinary;
import walkingkooka.storage.StoragePath;
import walkingkooka.storage.StorageValue;

import java.nio.charset.Charset;
import java.util.Optional;

public final class StorageConverterStorageValueToStorageBinarySharedSemiColonStringListTest extends StorageConverterStorageValueToStorageBinarySharedTestCase<StorageConverterStorageValueToStorageBinarySharedSemiColonStringList<FakeStorageConverterContext>> {

    private final static SemiColonStringList SEMI_COLON_STRING_LIST = SemiColonStringList.EMPTY.concat("abc")
        .concat("def")
        .concat("g h i");

    private final static StoragePath STORAGE_PATH_SEMI_COLON = StoragePath.parse("/dir/letters.ssv");

    private final static Optional<MediaType> CONTENT_TYPE = Optional.of(MediaType.TEXT_SEMI_COLON_STRING_LIST);

    @Test
    public void testConvertStorageValueSemiColonWithoutContentTypeToStringFails() {
        this.convertFails(
            StorageValue.with(STORAGE_PATH_SEMI_COLON)
                .setValue(
                    Optional.of(SEMI_COLON_STRING_LIST)
                ).clearContentType(),
            String.class
        );
    }

    @Test
    public void testConvertStorageValueSemiColonWithoutContentTypeToStorageBinary() {
        this.convertAndCheck(
            StorageValue.with(STORAGE_PATH_SEMI_COLON)
                .setValue(
                    Optional.of(SEMI_COLON_STRING_LIST)
                ).clearContentType(),
            StorageBinary.with(
                STORAGE_PATH_SEMI_COLON,
                Binary.with(
                    SEMI_COLON_STRING_LIST.text()
                        .getBytes(CHARSET)
                )
            ).setContentType(CONTENT_TYPE)
        );
    }

    @Test
    public void testConvertStorageValueSemiColonWithContentTypeToStorageBinary() {
        this.convertAndCheck(
            StorageValue.with(STORAGE_PATH_SEMI_COLON)
                .setValue(
                    Optional.of(SEMI_COLON_STRING_LIST)
                ).setContentType(CONTENT_TYPE),
            StorageBinary.with(
                STORAGE_PATH_SEMI_COLON,
                Binary.with(
                    SEMI_COLON_STRING_LIST.text()
                        .getBytes(CHARSET)
                )
            ).setContentType(CONTENT_TYPE)
        );
    }

    @Test
    public void testConvertStorageValueWithoutFileExtensionToStorageBinary() {
        final StoragePath storagePath = StoragePath.parse("/dir/letters");

        this.convertAndCheck(
            StorageValue.with(storagePath)
                .setValue(
                    Optional.of(SEMI_COLON_STRING_LIST)
                ).setContentType(CONTENT_TYPE),
            StorageBinary.with(
                storagePath,
                Binary.with(
                    SEMI_COLON_STRING_LIST.text()
                        .getBytes(CHARSET)
                )
            ).setContentType(CONTENT_TYPE)
        );
    }

    @Override
    public StorageConverterStorageValueToStorageBinarySharedSemiColonStringList<FakeStorageConverterContext> createConverter() {
        return StorageConverterStorageValueToStorageBinarySharedSemiColonStringList.instance();
    }

    @Override
    public FakeStorageConverterContext createContext() {
        return new FakeStorageConverterContext() {

            @Override
            public Charset charset() {
                return CHARSET;
            }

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

            private final Converter<ConverterContext> converter = Converters.collection(
                Lists.of(
                    Converters.toText(),
                    Converters.toText(),
                    Converters.simple(),
                    Converters.textToBinary()
                )
            );
        };
    }

    @Test
    public void testToString() {
        this.toStringAndCheck(
            this.createConverter(),
            "*.ssv to StorageBinary"
        );
    }

    @Override
    public Class<StorageConverterStorageValueToStorageBinarySharedSemiColonStringList<FakeStorageConverterContext>> type() {
        return Cast.to(StorageConverterStorageValueToStorageBinarySharedSemiColonStringList.class);
    }
}
