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
import walkingkooka.convert.ConverterContext;
import walkingkooka.convert.Converters;
import walkingkooka.net.header.MediaType;
import walkingkooka.storage.StoragePath;
import walkingkooka.storage.StorageValue;
import walkingkooka.text.HasText;
import walkingkooka.text.LineEnding;

import java.util.Optional;

public final class StorageConverterStorageValueToMultiLineTextSharedTxtTest extends StorageConverterStorageValueToMultiLineTextSharedTestCase<StorageConverterStorageValueToMultiLineTextSharedTxt<FakeStorageConverterContext>> {

    private final static String TEXT = "Hello\rWorld\n123\r\n";

    private final static HasText HAS_TEXT = new HasText() {

        @Override
        public String text() {
            return TEXT;
        }
    };

    private final static StoragePath STORAGE_PATH_TSV = StoragePath.parse("/dir/something.txt");

    private final static Optional<MediaType> CONTENT_TYPE = Optional.of(MediaType.TEXT_PLAIN);

    @Test
    public void testConvertStorageValueHasTsvStringListWithoutContentTypeToMultiLineText() {
        this.convertAndCheck(
            StorageValue.with(STORAGE_PATH_TSV)
                .setValue(
                    Optional.of(HAS_TEXT)
                ).clearContentType(),
            TEXT
        );
    }

    @Test
    public void testConvertStorageValueHasTsvStringListWithContentTypeToMultiLineText() {
        this.convertAndCheck(
            StorageValue.with(STORAGE_PATH_TSV)
                .setValue(
                    Optional.of(HAS_TEXT)
                ).setContentType(CONTENT_TYPE),
            TEXT
        );
    }

    @Test
    public void testConvertStorageValueHasTsvStringListWithoutFileExtensionToMultiLineText() {
        final StoragePath storagePath = StoragePath.parse("/dir/something");

        this.convertAndCheck(
            StorageValue.with(storagePath)
                .setValue(
                    Optional.of(HAS_TEXT)
                ).setContentType(CONTENT_TYPE),
            TEXT
        );
    }

    @Override
    public StorageConverterStorageValueToMultiLineTextSharedTxt<FakeStorageConverterContext> createConverter() {
        return StorageConverterStorageValueToMultiLineTextSharedTxt.instance();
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

            private final Converter<ConverterContext> converter = Converters.collection(
                Lists.of(
                    Converters.toText(),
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
            "*.txt to MultiLineText"
        );
    }

    @Override
    public Class<StorageConverterStorageValueToMultiLineTextSharedTxt<FakeStorageConverterContext>> type() {
        return Cast.to(StorageConverterStorageValueToMultiLineTextSharedTxt.class);
    }
}
