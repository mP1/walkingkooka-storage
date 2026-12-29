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
import walkingkooka.HasCharsetTesting;
import walkingkooka.ToStringTesting;
import walkingkooka.collect.list.CsvStringList;
import walkingkooka.collect.list.HasCsvStringList;
import walkingkooka.collect.list.HasPipeStringList;
import walkingkooka.collect.list.HasSemiColonStringList;
import walkingkooka.collect.list.HasTsvStringList;
import walkingkooka.collect.list.Lists;
import walkingkooka.collect.list.PipeStringList;
import walkingkooka.collect.list.SemiColonStringList;
import walkingkooka.collect.list.TsvStringList;
import walkingkooka.convert.Converter;
import walkingkooka.convert.Converters;
import walkingkooka.storage.StorageBinary;
import walkingkooka.storage.StoragePath;
import walkingkooka.storage.StorageValue;
import walkingkooka.text.LineEnding;

import java.nio.charset.Charset;
import java.util.Optional;

public final class StorageConverterStorageValueToStorageBinaryMultiLineTextTest extends StorageConverterTestCase<StorageConverterStorageValueToStorageBinaryMultiLineText<FakeStorageConverterContext>>
    implements HasCharsetTesting,
    ToStringTesting {

    private final static StoragePath STORAGE_PATH = StoragePath.parse("/file123.txt");

    @Test
    public void testConvertStorageValueWithBinaryToBinaryFails() {
        final Binary binary = Binary.with(
            "Hello".getBytes(CHARSET)
        );

        this.convertFails(
            StorageValue.with(STORAGE_PATH)
                .setValue(
                    Optional.of(binary)
                ),
            String.class
        );
    }

    @Test
    public void testConvertStorageValueWithBinaryToStringFails() {
        final Binary binary = Binary.with(
            "Hello".getBytes(CHARSET)
        );

        this.convertFails(
            StorageValue.with(STORAGE_PATH)
                .setValue(
                    Optional.of(binary)
                ),
            String.class
        );
    }

    @Test
    public void testConvertStorageValueWithStringCsvToBinary() {
        final StoragePath storagePath = StoragePath.parse("/data.csv");
        final String text = "abc,def\n,ghi";

        this.convertAndCheck(
            StorageValue.with(storagePath)
                .setValue(
                    Optional.of(
                        new HasCsvStringList() {
                            @Override
                            public CsvStringList csvStringList() {
                                return CsvStringList.parse(text);
                            }
                        }
                    )
                ),
            StorageBinary.class,
            StorageBinary.with(
                storagePath,
                Binary.with(
                    text.getBytes(CHARSET)
                )
            )
        );
    }

    @Test
    public void testConvertStorageValueWithStringPipeStringListToBinary() {
        final StoragePath storagePath = StoragePath.parse("/data.psv");
        final String text = "abc|def\n|ghi";

        this.convertAndCheck(
            StorageValue.with(storagePath)
                .setValue(
                    Optional.of(
                        new HasPipeStringList() {
                            @Override
                            public PipeStringList pipeStringList() {
                                return PipeStringList.parse(text);
                            }
                        }
                    )
                ),
            StorageBinary.class,
            StorageBinary.with(
                storagePath,
                Binary.with(
                    text.getBytes(CHARSET)
                )
            )
        );
    }

    @Test
    public void testConvertStorageValueWithStringSemiColonStringListToBinary() {
        final StoragePath storagePath = StoragePath.parse("/data.ssv");
        final String text = "abc;def\n;ghi";

        this.convertAndCheck(
            StorageValue.with(storagePath)
                .setValue(
                    Optional.of(
                        new HasSemiColonStringList() {
                            @Override
                            public SemiColonStringList semiColonStringList() {
                                return SemiColonStringList.parse(text);
                            }
                        }
                    )
                ),
            StorageBinary.class,
            StorageBinary.with(
                storagePath,
                Binary.with(
                    text.getBytes(CHARSET)
                )
            )
        );
    }

    @Test
    public void testConvertStorageValueWithStringTsvStringListToBinary() {
        final StoragePath storagePath = StoragePath.parse("/data.tsv");
        final String text = "abc\tdef\n\tghi";

        this.convertAndCheck(
            StorageValue.with(storagePath)
                .setValue(
                    Optional.of(
                        new HasTsvStringList() {
                            @Override
                            public TsvStringList tsvStringList() {
                                return TsvStringList.parse(text);
                            }
                        }
                    )
                ),
            StorageBinary.class,
            StorageBinary.with(
                storagePath,
                Binary.with(
                    text.getBytes(CHARSET)
                )
            )
        );
    }

    @Test
    public void testConvertStorageValueWithStringListToBinary() {
        final StoragePath storagePath = StoragePath.parse("/data.txt");
        final String text = "Hello\nWorld\r123";

        this.convertAndCheck(
            StorageValue.with(storagePath)
                .setValue(
                    Optional.of(text)
                ),
            StorageBinary.class,
            StorageBinary.with(
                storagePath,
                Binary.with(
                    text.getBytes(CHARSET)
                )
            )
        );
    }

    @Override
    public StorageConverterStorageValueToStorageBinaryMultiLineText<FakeStorageConverterContext> createConverter() {
        return StorageConverterStorageValueToStorageBinaryMultiLineText.instance();
    }

    @Override
    public FakeStorageConverterContext createContext() {
        return new FakeStorageConverterContext() {

            @Override
            public Charset charset() {
                return StorageConverterStorageValueToStorageBinaryMultiLineTextTest.CHARSET;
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

            private final Converter<FakeStorageConverterContext> converter = Converters.collection(
                Lists.of(
                    Converters.toCsvStringList(),
                    Converters.toPipeStringList(),
                    Converters.toSemiColonStringList(),
                    Converters.toTsvStringList(),
                    Converters.toMultiLineText(),
                    Converters.toText(),
                    Converters.textToBinary(),
                    StorageConverters.storageValueToMultiLineTextCsv(),
                    StorageConverters.storageValueToMultiLineTextPipeStringList(),
                    StorageConverters.storageValueToMultiLineTextSemiColonStringList(),
                    StorageConverters.storageValueToMultiLineTextTsv(),
                    StorageConverters.storageValueToMultiLineTextTxt()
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
            "StorageValue to MultiLineText to StorageBinary"
        );
    }

    @Override
    public Class<StorageConverterStorageValueToStorageBinaryMultiLineText<FakeStorageConverterContext>> type() {
        return Cast.to(StorageConverterStorageValueToStorageBinaryMultiLineText.class);
    }
}
