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
import walkingkooka.storage.StorageBinary;
import walkingkooka.storage.StorageValue;
import walkingkooka.text.MultiLineText;

/**
 * Attempts to convert the {@link StorageValue#value()} to a {@link MultiLineText} and then that to {@link StorageBinary}.
 */
final class StorageConverterStorageValueToStorageBinaryMultiLineText<C extends StorageConverterContext> extends StorageConverter<C> {

    /**
     * Type safe getter.
     */
    static <C extends StorageConverterContext> StorageConverterStorageValueToStorageBinaryMultiLineText<C> instance() {
        return Cast.to(INSTANCE);
    }

    /**
     * Singleton
     */
    private final static StorageConverterStorageValueToStorageBinaryMultiLineText INSTANCE = new StorageConverterStorageValueToStorageBinaryMultiLineText<>();

    private StorageConverterStorageValueToStorageBinaryMultiLineText() {
        super();
    }

    @Override
    public boolean canConvert(final Object value,
                              final Class<?> type,
                              final C context) {
        return StorageBinary.class == type &&
            value instanceof StorageValue &&
            this.testStorageValue(
                (StorageValue) value,
                context
            );
    }

    private boolean testStorageValue(final StorageValue storageValue,
                                     final C context) {
//        return context.canConvert(
//            storageValue.value()
//                .orElse(null),
//            MultiLineText.class
//        );
        return context.canConvert(
            storageValue,
            MultiLineText.class
        );
    }

    @Override
    public <T> Either<T, String> doConvert(final Object value,
                                           final Class<T> type,
                                           final C context) {
        final StorageValue storageValue = (StorageValue) value;

        final Either<T, String> storageBinary;

        final Either<MultiLineText, String> multiLineText = context.convert(
            storageValue,
            MultiLineText.class
        );

        if(multiLineText.isLeft()) {
            final Either<Binary, String> binary = context.convert(
                multiLineText.leftValue(),
                Binary.class
            );

            if(binary.isLeft()) {
                storageBinary = this.successfulConversion(
                    StorageBinary.with(
                        storageValue.path(),
                        binary.leftValue()
                    ),
                    type
                );
            } else {
                storageBinary = Cast.to(binary);
            }
        } else {
            storageBinary = Cast.to(multiLineText);
        }

        return storageBinary;
    }

    @Override
    public String toString() {
        // StorageValue to MultiLineText to StorageBinary
        return StorageValue.class.getSimpleName() + " to " + MultiLineText.class.getSimpleName() + " to " + StorageBinary.class.getSimpleName() ;
    }
}
