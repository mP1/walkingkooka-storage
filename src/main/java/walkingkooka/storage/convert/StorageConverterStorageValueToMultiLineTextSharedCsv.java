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

import walkingkooka.Cast;
import walkingkooka.Either;
import walkingkooka.collect.list.CsvStringList;
import walkingkooka.convert.Converter;
import walkingkooka.io.FileExtension;
import walkingkooka.net.header.MediaType;
import walkingkooka.text.MultiLineText;

import java.util.Optional;

/**
 * A {@link Converter} that tries to convert values to {@link CsvStringList} and then converting that to a {@link MultiLineText}.
 */
final class StorageConverterStorageValueToMultiLineTextSharedCsv<C extends StorageConverterContext> extends StorageConverterStorageValueToMultiLineTextShared<C> {

    /**
     * Type safe getter.
     */
    static <C extends StorageConverterContext> StorageConverterStorageValueToMultiLineTextSharedCsv<C> instance() {
        return Cast.to(INSTANCE);
    }

    private final static StorageConverterStorageValueToMultiLineTextSharedCsv INSTANCE = new StorageConverterStorageValueToMultiLineTextSharedCsv<>();

    StorageConverterStorageValueToMultiLineTextSharedCsv() {
        super();
    }

    @Override
    FileExtension fileExtension() {
        return FileExtension.CSV;
    }

    @Override
    MediaType contentType() {
        return MediaType.TEXT_CSV;
    }

    @Override
    boolean testValue(final Object value,
                      final C context) {
        return context.canConvert(
            value,
            CsvStringList.class
        );
    }

    @Override
    Either<MultiLineText, String> toMultiLineText(final Optional<?> value,
                                                  final C context) {
        final Either<MultiLineText, String> toMultiLineText;

        final Either<CsvStringList, String> csvStringList = context.convert(
            value.orElse(null),
            CsvStringList.class
        );
        if (csvStringList.isLeft()) {
            toMultiLineText = this.successfulConversion(
                csvStringList.leftValue()
                    .multiLineText(context),
                MultiLineText.class
            );
        } else {
            toMultiLineText = Cast.to(csvStringList);
        }

        return toMultiLineText;
    }
}
