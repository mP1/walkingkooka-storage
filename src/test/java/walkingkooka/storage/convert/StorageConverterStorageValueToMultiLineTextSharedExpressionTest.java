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
import walkingkooka.text.LineEnding;
import walkingkooka.tree.expression.Expression;
import walkingkooka.tree.expression.HasExpression;
import walkingkooka.tree.expression.HasExpressionNumberKindTesting;
import walkingkooka.tree.expression.convert.TreeConverters;

import java.util.Optional;

public final class StorageConverterStorageValueToMultiLineTextSharedExpressionTest extends StorageConverterStorageValueToMultiLineTextSharedTestCase<StorageConverterStorageValueToMultiLineTextShared<FakeStorageConverterContext>>
implements HasExpressionNumberKindTesting {

    private final static Expression EXPRESSION = Expression.add(
        Expression.value(111),
            Expression.value(
                EXPRESSION_NUMBER_KIND.create(222)
            )
    );

    private final static HasExpression HAS_EXPRESSION = new HasExpression() {
        
        @Override
        public Optional<Expression> expression() {
            return Optional.of(EXPRESSION);
        }
    };

    private final static StoragePath STORAGE_PATH_ENV = StoragePath.parse("/dir/production.expression.txt");

    private final static Optional<MediaType> CONTENT_TYPE = Optional.of(MediaType.EXPRESSION);

    @Test
    public void testConvertStorageValueHasExpressionWithoutContentTypeToMultiLineText() {
        this.convertAndCheck(
            StorageValue.with(STORAGE_PATH_ENV)
                .setValue(
                    Optional.of(HAS_EXPRESSION)
                ).clearContentType(),
            "111+222"
        );
    }

    @Test
    public void testConvertStorageValueHasExpressionWithContentTypeToMultiLineText() {
        this.convertAndCheck(
            StorageValue.with(STORAGE_PATH_ENV)
                .setValue(
                    Optional.of(HAS_EXPRESSION)
                ).setContentType(CONTENT_TYPE),
            "111+222"
        );
    }

    @Test
    public void testConvertStorageValueHasExpressionWithoutFileExtensionToMultiLineText() {
        final StoragePath storagePath = StoragePath.parse("/dir/production");

        this.convertAndCheck(
            StorageValue.with(storagePath)
                .setValue(
                    Optional.of(HAS_EXPRESSION)
                ).setContentType(CONTENT_TYPE),
            "111+222"
        );
    }

    @Override
    public StorageConverterStorageValueToMultiLineTextSharedExpression<FakeStorageConverterContext> createConverter() {
        return StorageConverterStorageValueToMultiLineTextSharedExpression.instance();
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
                    TreeConverters.toExpression(),
                    Converters.objectToString()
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
            "*.expression.txt to MultiLineText"
        );
    }

    @Override
    public Class<StorageConverterStorageValueToMultiLineTextShared<FakeStorageConverterContext>> type() {
        return Cast.to(StorageConverterStorageValueToMultiLineTextSharedExpression.class);
    }
}
