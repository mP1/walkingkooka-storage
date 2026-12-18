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

import walkingkooka.Binary;
import walkingkooka.Cast;
import walkingkooka.Either;
import walkingkooka.collect.list.SemiColonStringList;
import walkingkooka.io.FileExtension;
import walkingkooka.net.header.MediaType;
import walkingkooka.storage.StorageBinary;
import walkingkooka.storage.StorageValue;

/**
 * Converts a {@link StorageValue} into {@link StorageBinary} if the file extension is {@link FileExtension#SEMI_COLON}
 * and the {@link StorageValue#value()} can be converted into a {@link SemiColonStringList} and then {@link String} and then
 * {@link StorageBinary}.
 */
final class StorageConverterStorageValueToStorageBinarySharedSemiColonStringList<C extends StorageConverterContext> extends StorageConverterStorageValueToStorageBinaryShared<C> {

    /**
     * Type safe getter.
     */
    static <C extends StorageConverterContext> StorageConverterStorageValueToStorageBinarySharedSemiColonStringList<C> instance() {
        return Cast.to(INSTANCE);
    }

    private final static StorageConverterStorageValueToStorageBinarySharedSemiColonStringList INSTANCE = new StorageConverterStorageValueToStorageBinarySharedSemiColonStringList<>();

    private StorageConverterStorageValueToStorageBinarySharedSemiColonStringList() {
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
    boolean testValue(final Object value,
                      final C context) {
        return context.canConvert(value, SemiColonStringList.class) &&
            context.canConvert(SemiColonStringList.EMPTY, String.class) &&
            context.canConvert("", Binary.class);
    }

    @Override
    Either<Binary, String> toBinary(final StorageValue storageValue,
                                    final C context) {
        Either<SemiColonStringList, String> pipeStringList = context.convert(
            storageValue.value()
                .orElse(null),
            SemiColonStringList.class
        );

        return pipeStringList.isLeft() ?
            context.convert(
                pipeStringList.leftValue()
                    .text(),
                Binary.class
            ) :
            Cast.to(pipeStringList);
    }
}
