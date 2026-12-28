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
import walkingkooka.environment.Environment;
import walkingkooka.environment.EnvironmentValueName;
import walkingkooka.environment.HasEnvironment;
import walkingkooka.environment.convert.EnvironmentConverters;
import walkingkooka.logging.LoggingLevel;
import walkingkooka.net.header.MediaType;
import walkingkooka.storage.StoragePath;
import walkingkooka.storage.StorageValue;
import walkingkooka.text.Indentation;
import walkingkooka.text.LineEnding;

import java.util.Optional;

public final class StorageConverterStorageValueToMultiLineTextSharedEnvironmentTest extends StorageConverterStorageValueToMultiLineTextSharedTestCase<StorageConverterStorageValueToMultiLineTextShared<FakeStorageConverterContext>> {

    private final static Environment ENVIRONMENT = Environment.empty()
            .set(
                EnvironmentValueName.LOGGING_LEVEL,
                LoggingLevel.DEBUG
            ).set(
                EnvironmentValueName.INDENTATION,
            Indentation.SPACES2
        );

    private final static HasEnvironment HAS_ENVIRONMENT = new HasEnvironment() {
        @Override
        public Environment environment() {
            return ENVIRONMENT;
        }
    };

    private final static StoragePath STORAGE_PATH_ENV = StoragePath.parse("/dir/production.env");

    private final static Optional<MediaType> CONTENT_TYPE = Optional.of(MediaType.TEXT_ENV);

    @Test
    public void testConvertStorageValueHasEnvironmentWithoutContentTypeToMultiLineText() {
        this.convertAndCheck(
            StorageValue.with(STORAGE_PATH_ENV)
                .setValue(
                    Optional.of(HAS_ENVIRONMENT)
                ).clearContentType(),
            "indentation=\"  \"\n" +
                "loggingLevel=DEBUG\n"
        );
    }

    @Test
    public void testConvertStorageValueHasEnvironmentWithContentTypeToMultiLineText() {
        this.convertAndCheck(
            StorageValue.with(STORAGE_PATH_ENV)
                .setValue(
                    Optional.of(HAS_ENVIRONMENT)
                ).setContentType(CONTENT_TYPE),
            "indentation=\"  \"\n" +
                "loggingLevel=DEBUG\n"
        );
    }

    @Test
    public void testConvertStorageValueHasEnvironmentWithoutFileExtensionToMultiLineText() {
        final StoragePath storagePath = StoragePath.parse("/dir/production");

        this.convertAndCheck(
            StorageValue.with(storagePath)
                .setValue(
                    Optional.of(HAS_ENVIRONMENT)
                ).setContentType(CONTENT_TYPE),
            "indentation=\"  \"\n" +
                "loggingLevel=DEBUG\n"
        );
    }

    @Override
    public StorageConverterStorageValueToMultiLineTextSharedEnvironment<FakeStorageConverterContext> createConverter() {
        return StorageConverterStorageValueToMultiLineTextSharedEnvironment.instance();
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
                    EnvironmentConverters.toEnvironment()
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
            "*.env to MultiLineText"
        );
    }

    @Override
    public Class<StorageConverterStorageValueToMultiLineTextShared<FakeStorageConverterContext>> type() {
        return Cast.to(StorageConverterStorageValueToMultiLineTextSharedEnvironment.class);
    }
}
