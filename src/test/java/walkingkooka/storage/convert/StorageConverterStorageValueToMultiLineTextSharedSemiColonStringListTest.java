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
import walkingkooka.collect.list.HasSemiColonStringList;
import walkingkooka.collect.list.SemiColonStringList;
import walkingkooka.convert.Converter;
import walkingkooka.convert.ConverterContext;
import walkingkooka.convert.Converters;
import walkingkooka.net.header.MediaType;
import walkingkooka.storage.StoragePath;
import walkingkooka.storage.StorageValue;
import walkingkooka.text.LineEnding;

import java.util.Optional;

public final class StorageConverterStorageValueToMultiLineTextSharedSemiColonStringListTest extends StorageConverterStorageValueToMultiLineTextSharedTestCase<StorageConverterStorageValueToMultiLineTextSharedSemiColonStringList<FakeStorageConverterContext>> {

    private final static SemiColonStringList SEMICOLON_STRING_LIST = SemiColonStringList.EMPTY.concat("abc")
        .concat("def")
        .lastLineBreak()
        .concat("ghi");

    private final static HasSemiColonStringList HAS_SEMICOLON_STRING_LIST = new HasSemiColonStringList() {
        @Override
        public SemiColonStringList semiColonStringList() {
            return SEMICOLON_STRING_LIST;
        }
    };

    private final static StoragePath STORAGE_PATH_SEMICOLON = StoragePath.parse("/dir/data.ssv");

    private final static Optional<MediaType> CONTENT_TYPE = Optional.of(MediaType.TEXT_SEMI_COLON_STRING_LIST);

    @Test
    public void testConvertStorageValueHasSemiColonStringListWithoutContentTypeToMultiLineText() {
        this.convertAndCheck(
            StorageValue.with(STORAGE_PATH_SEMICOLON)
                .setValue(
                    Optional.of(HAS_SEMICOLON_STRING_LIST)
                ).clearContentType(),
            "abc;def\n" +
                "ghi"
        );
    }

    @Test
    public void testConvertStorageValueHasSemiColonStringListWithContentTypeToMultiLineText() {
        this.convertAndCheck(
            StorageValue.with(STORAGE_PATH_SEMICOLON)
                .setValue(
                    Optional.of(HAS_SEMICOLON_STRING_LIST)
                ).setContentType(CONTENT_TYPE),
            "abc;def\n" +
                "ghi"
        );
    }

    @Test
    public void testConvertStorageValueHasSemiColonStringListWithoutFileExtensionToMultiLineText() {
        final StoragePath storagePath = StoragePath.parse("/dir/data");

        this.convertAndCheck(
            StorageValue.with(storagePath)
                .setValue(
                    Optional.of(HAS_SEMICOLON_STRING_LIST)
                ).setContentType(CONTENT_TYPE),
            "abc;def\n" +
                "ghi"
        );
    }

    @Override
    public StorageConverterStorageValueToMultiLineTextSharedSemiColonStringList<FakeStorageConverterContext> createConverter() {
        return StorageConverterStorageValueToMultiLineTextSharedSemiColonStringList.instance();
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

            private final Converter<ConverterContext> converter = Converters.toSemiColonStringList();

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
            "*.ssv to MultiLineText"
        );
    }

    @Override
    public Class<StorageConverterStorageValueToMultiLineTextSharedSemiColonStringList<FakeStorageConverterContext>> type() {
        return Cast.to(StorageConverterStorageValueToMultiLineTextSharedSemiColonStringList.class);
    }
}
