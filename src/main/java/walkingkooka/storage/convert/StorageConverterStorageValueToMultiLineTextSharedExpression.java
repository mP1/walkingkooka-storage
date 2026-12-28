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
import walkingkooka.convert.Converter;
import walkingkooka.io.FileExtension;
import walkingkooka.net.header.MediaType;
import walkingkooka.text.MultiLineText;
import walkingkooka.tree.expression.Expression;

import java.util.Optional;

/**
 * A {@link Converter} that tries to convert values to {@link Expression} and then converting that to a {@link MultiLineText}.
 */
final class StorageConverterStorageValueToMultiLineTextSharedExpression<C extends StorageConverterContext> extends StorageConverterStorageValueToMultiLineTextShared<C> {

    /**
     * Type safe getter.
     */
    static <C extends StorageConverterContext> StorageConverterStorageValueToMultiLineTextSharedExpression<C> instance() {
        return Cast.to(INSTANCE);
    }

    private final static StorageConverterStorageValueToMultiLineTextSharedExpression INSTANCE = new StorageConverterStorageValueToMultiLineTextSharedExpression<>();

    StorageConverterStorageValueToMultiLineTextSharedExpression() {
        super();
    }

    @Override
    FileExtension fileExtension() {
        return FileExtension.EXPRESSION;
    }

    @Override
    MediaType contentType() {
        return MediaType.EXPRESSION;
    }

    @Override
    boolean testValue(final Object value,
                      final C context) {
        return context.canConvert(
            value,
            Expression.class
        );
    }

    @Override
    Either<MultiLineText, String> toMultiLineText(final Optional<?> value,
                                                  final C context) {
        final Either<MultiLineText, String> toMultiLineText;

        final Either<Expression, String> expression = context.convert(
            value.orElse(null),
            Expression.class
        );
        if (expression.isLeft()) {
            final Either<String, String> string = context.convert(
                expression.leftValue(),
                String.class
            );
            if (string.isLeft()) {
                toMultiLineText = this.successfulConversion(
                    MultiLineText.EMPTY.setText(string.leftValue()),
                    MultiLineText.class
                );
            } else {
                toMultiLineText = Cast.to(string);
            }
        } else {
            toMultiLineText = Cast.to(expression);
        }

        return toMultiLineText;
    }
}
