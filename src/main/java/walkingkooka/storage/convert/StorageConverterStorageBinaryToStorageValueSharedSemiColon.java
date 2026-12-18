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
import walkingkooka.collect.list.SemiColonStringList;
import walkingkooka.io.FileExtension;
import walkingkooka.net.header.MediaType;
import walkingkooka.storage.StorageBinary;


/**
 * Converts {@link FileExtension#SEMI_COLON} files in several steps,
 * <ul>
 * <li>Convert {@link StorageBinary} to a {@link String}, which is expected to hold SEMI_COLON and then convert that to a {@link SemiColonStringList}</li>
 * </ul>
 */
final class StorageConverterStorageBinaryToStorageValueSharedSemiColon<C extends StorageConverterContext> extends StorageConverterStorageBinaryToStorageValueShared<C> {

    /**
     * Type safe getter.
     */
    static <C extends StorageConverterContext> StorageConverterStorageBinaryToStorageValueSharedSemiColon<C> instance() {
        return Cast.to(INSTANCE);
    }

    private final static StorageConverterStorageBinaryToStorageValueSharedSemiColon INSTANCE = new StorageConverterStorageBinaryToStorageValueSharedSemiColon<>();

    private StorageConverterStorageBinaryToStorageValueSharedSemiColon() {
        super();
    }

    @Override
    FileExtension fileExtension() {
        return FileExtension.SEMI_COLON;
    }

    @Override
    MediaType contentType() {
        return MediaType.TEXT_SEMI_COLON_STRING_LIST;
    }

    @Override
    <T> Either<T, String> storageBinaryToStorageValue(final StorageBinary storageBinary,
                                                      final Class<T> type,
                                                      final C context) {
        final Either<T, String> result;

        // convert Binary to String
        final Either<String, String> text = context.convert(
            storageBinary,
            String.class
        );
        if (text.isRight()) {
            result = Cast.to(text);
        } else {
            final Either<SemiColonStringList, String> semiColonStringList = context.convert(
                storageBinary,
                SemiColonStringList.class
            );

            if (semiColonStringList.isRight()) {
                result = Cast.to(semiColonStringList);
            } else {
                result = this.successfulConversion(
                    storageBinary.path(),
                    type,
                    semiColonStringList.leftValue(),
                    storageBinary.contentType()
                );
            }
        }

        return result;
    }
}
