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
import walkingkooka.tree.json.JsonNode;

import java.util.Optional;

/**
 * A {@link Converter} that tries to convert values to {@link JsonNode} and then converting that to a {@link MultiLineText}.
 */
final class StorageConverterStorageValueToMultiLineTextSharedJson<C extends StorageConverterContext> extends StorageConverterStorageValueToMultiLineTextShared<C> {

    /**
     * Type safe getter.
     */
    static <C extends StorageConverterContext> StorageConverterStorageValueToMultiLineTextSharedJson<C> instance() {
        return Cast.to(INSTANCE);
    }

    private final static StorageConverterStorageValueToMultiLineTextSharedJson INSTANCE = new StorageConverterStorageValueToMultiLineTextSharedJson<>();

    StorageConverterStorageValueToMultiLineTextSharedJson() {
        super();
    }

    @Override
    FileExtension fileExtension() {
        return FileExtension.JSON;
    }

    @Override
    MediaType contentType() {
        return MediaType.APPLICATION_JSON;
    }

    @Override
    boolean testValue(final Object value,
                      final C context) {
        return context.canConvert(
            value,
            JsonNode.class
        );
    }

    @Override
    Either<MultiLineText, String> toMultiLineText(final Optional<?> value,
                                                  final C context) {
        final Either<MultiLineText, String> toMultiLineText;

        final Either<JsonNode, String> json = context.convert(
            value.orElse(null),
            JsonNode.class
        );
        if (json.isLeft()) {
            toMultiLineText = this.successfulConversion(
                json.leftValue()
                    .multiLineText(context),
                MultiLineText.class
            );
        } else {
            toMultiLineText = Cast.to(json);
        }

        return toMultiLineText;
    }
}
