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
import walkingkooka.collect.list.CsvStringList;
import walkingkooka.collect.list.HasCsvStringList;
import walkingkooka.convert.Converter;
import walkingkooka.convert.ConverterContext;
import walkingkooka.convert.Converters;
import walkingkooka.net.header.MediaType;
import walkingkooka.storage.StoragePath;
import walkingkooka.storage.StorageValue;
import walkingkooka.text.LineEnding;

import java.util.Optional;

public final class StorageConverterStorageValueToMultiLineTextSharedCsvTest extends StorageConverterStorageValueToMultiLineTextSharedTestCase<StorageConverterStorageValueToMultiLineTextSharedCsv<FakeStorageConverterContext>> {

    private final static CsvStringList CSV_STRING_LIST = CsvStringList.EMPTY.concat("abc")
        .concat("def")
        .lastLineBreak()
        .concat("ghi");

    private final static HasCsvStringList HAS_CSV_STRING_LIST = new HasCsvStringList() {
        @Override
        public CsvStringList csvStringList() {
            return CSV_STRING_LIST;
        }
    };

    private final static StoragePath STORAGE_PATH_CSV = StoragePath.parse("/dir/letters.csv");

    private final static Optional<MediaType> CONTENT_TYPE = Optional.of(MediaType.TEXT_CSV);

    @Test
    public void testConvertStorageValueHasCsvStringListWithoutContentTypeToMultiLineText() {
        this.convertAndCheck(
            StorageValue.with(STORAGE_PATH_CSV)
                .setValue(
                    Optional.of(HAS_CSV_STRING_LIST)
                ).clearContentType(),
            "abc,def\n" +
                "ghi"
        );
    }

    @Test
    public void testConvertStorageValueHasCsvStringListWithContentTypeToMultiLineText() {
        this.convertAndCheck(
            StorageValue.with(STORAGE_PATH_CSV)
                .setValue(
                    Optional.of(HAS_CSV_STRING_LIST)
                ).setContentType(CONTENT_TYPE),
            "abc,def\n" +
                "ghi"
        );
    }

    @Test
    public void testConvertStorageValueHasCsvStringListWithoutFileExtensionToMultiLineText() {
        final StoragePath storagePath = StoragePath.parse("/dir/letters");

        this.convertAndCheck(
            StorageValue.with(storagePath)
                .setValue(
                    Optional.of(HAS_CSV_STRING_LIST)
                ).setContentType(CONTENT_TYPE),
            "abc,def\n" +
                "ghi"
        );
    }

    @Override
    public StorageConverterStorageValueToMultiLineTextSharedCsv<FakeStorageConverterContext> createConverter() {
        return StorageConverterStorageValueToMultiLineTextSharedCsv.instance();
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

            private final Converter<ConverterContext> converter = Converters.toCsvStringList();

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
            "*.csv to MultiLineText"
        );
    }

    @Override
    public Class<StorageConverterStorageValueToMultiLineTextSharedCsv<FakeStorageConverterContext>> type() {
        return Cast.to(StorageConverterStorageValueToMultiLineTextSharedCsv.class);
    }
}
