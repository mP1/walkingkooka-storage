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

import walkingkooka.convert.Converter;
import walkingkooka.reflect.PublicStaticHelper;

/**
 * Factories for Storage {@link walkingkooka.convert.Converter}.
 */
public final class StorageConverters implements PublicStaticHelper {

    /**
     * {see StorageConverterStorageBinaryToStorageValueBinary}
     */
    public static <C extends StorageConverterContext> Converter<C> storageBinaryToStorageValueBinary() {
        return StorageConverterStorageBinaryToStorageValueBinary.instance();
    }

    /**
     * {see StorageConverterStorageBinaryToStorageValueSharedCsv}
     */
    public static <C extends StorageConverterContext> Converter<C> storageBinaryToStorageValueCsv() {
        return StorageConverterStorageBinaryToStorageValueSharedCsv.instance();
    }

    /**
     * {see StorageConverterStorageBinaryToStorageValueSharedEnvironment}
     */
    public static <C extends StorageConverterContext> Converter<C> storageBinaryToStorageValueEnvironment() {
        return StorageConverterStorageBinaryToStorageValueSharedEnvironment.instance();
    }

    /**
     * {see StorageConverterStorageBinaryToStorageValueSharedExpression}
     */
    public static <C extends StorageConverterContext> Converter<C> storageBinaryToStorageValueExpression() {
        return StorageConverterStorageBinaryToStorageValueSharedExpression.instance();
    }

    /**
     * {see StorageConverterStorageBinaryToStorageValueSharedJson}
     */
    public static <C extends StorageConverterContext> Converter<C> storageBinaryToStorageValueJson() {
        return StorageConverterStorageBinaryToStorageValueSharedJson.instance();
    }

    /**
     * {see StorageConverterStorageBinaryToStorageValueSharedProperties}
     */
    public static <C extends StorageConverterContext> Converter<C> storageBinaryToStorageValueProperties() {
        return StorageConverterStorageBinaryToStorageValueSharedProperties.instance();
    }

    /**
     * {see StorageConverterStorageBinaryToStorageValueSharedPipeStringList}
     */
    public static <C extends StorageConverterContext> Converter<C> storageBinaryToStorageValuePipeStringList() {
        return StorageConverterStorageBinaryToStorageValueSharedPipeStringList.instance();
    }

    /**
     * {see StorageConverterStorageBinaryToStorageValueSharedSemiColon}
     */
    public static <C extends StorageConverterContext> Converter<C> storageBinaryToStorageValueSemiColonStringList() {
        return StorageConverterStorageBinaryToStorageValueSharedSemiColon.instance();
    }

    /**
     * {see StorageConverterStorageBinaryToStorageValueSharedTsv}
     */
    public static <C extends StorageConverterContext> Converter<C> storageBinaryToStorageValueTsv() {
        return StorageConverterStorageBinaryToStorageValueSharedTsv.instance();
    }

    /**
     * {see StorageConverterStorageBinaryToStorageValueSharedTxt}
     */
    public static <C extends StorageConverterContext> Converter<C> storageBinaryToStorageValueTxt() {
        return StorageConverterStorageBinaryToStorageValueSharedTxt.instance();
    }

    /**
     * {@see StorageConverterStorageValueInfoListToText}
     */
    public static <C extends StorageConverterContext> Converter<C> storageValueInfoListToText() {
        return StorageConverterStorageValueInfoListToText.instance();
    }

    /**
     * {@see StorageConverterStorageValueToMultiLineTextSharedCsv}
     */
    public static <C extends StorageConverterContext> Converter<C> storageValueToMultiLineTextCsv() {
        return StorageConverterStorageValueToMultiLineTextSharedCsv.instance();
    }

    /**
     * {@see StorageConverterStorageValueToMultiLineTextSharedEnvironment}
     */
    public static <C extends StorageConverterContext> Converter<C> storageValueToMultiLineTextEnvironment() {
        return StorageConverterStorageValueToMultiLineTextSharedEnvironment.instance();
    }

    /**
     * {@see StorageConverterStorageValueToMultiLineTextSharedExpression}
     */
    public static <C extends StorageConverterContext> Converter<C> storageValueToMultiLineTextExpression() {
        return StorageConverterStorageValueToMultiLineTextSharedExpression.instance();
    }

    /**
     * {@see StorageConverterStorageValueToMultiLineTextSharedJson}
     */
    public static <C extends StorageConverterContext> Converter<C> storageValueToMultiLineTextJson() {
        return StorageConverterStorageValueToMultiLineTextSharedJson.instance();
    }

    /**
     * {@see StorageConverterStorageValueToMultiLineTextSharedPipeStringList}
     */
    public static <C extends StorageConverterContext> Converter<C> storageValueToMultiLineTextPipeStringList() {
        return StorageConverterStorageValueToMultiLineTextSharedPipeStringList.instance();
    }

    /**
     * {@see StorageConverterStorageValueToMultiLineTextSharedProperties}
     */
    public static <C extends StorageConverterContext> Converter<C> storageValueToMultiLineTextProperties() {
        return StorageConverterStorageValueToMultiLineTextSharedProperties.instance();
    }

    /**
     * {@see StorageConverterStorageValueToMultiLineTextSharedSemiColonStringList}
     */
    public static <C extends StorageConverterContext> Converter<C> storageValueToMultiLineTextSemiColonStringList() {
        return StorageConverterStorageValueToMultiLineTextSharedSemiColonStringList.instance();
    }

    /**
     * {@see StorageConverterStorageValueToMultiLineTextSharedTsv}
     */
    public static <C extends StorageConverterContext> Converter<C> storageValueToMultiLineTextTsv() {
        return StorageConverterStorageValueToMultiLineTextSharedTsv.instance();
    }

    /**
     * {@see StorageConverterStorageValueToMultiLineTextSharedTxt}
     */
    public static <C extends StorageConverterContext> Converter<C> storageValueToMultiLineTextTxt() {
        return StorageConverterStorageValueToMultiLineTextSharedTxt.instance();
    }
    
    /**
     * {@see StorageConverterStorageValueToStorageBinaryBinary}
     */
    public static <C extends StorageConverterContext> Converter<C> storageValueToStorageBinaryBinary() {
        return StorageConverterStorageValueToStorageBinaryBinary.instance();
    }

    /**
     * {@see StorageConverterStorageValueToStorageBinarySharedCsv}
     */
    public static <C extends StorageConverterContext> Converter<C> storageValueToStorageBinaryCsv() {
        return StorageConverterStorageValueToStorageBinarySharedCsv.instance();
    }

    /**
     * {@see StorageConverterStorageValueToStorageBinarySharedEnvironment}
     */
    public static <C extends StorageConverterContext> Converter<C> storageValueToStorageBinaryEnvironment() {
        return StorageConverterStorageValueToStorageBinarySharedEnvironment.instance();
    }

    /**
     * {@see StorageConverterStorageValueToStorageBinarySharedExpression}
     */
    public static <C extends StorageConverterContext> Converter<C> storageValueToStorageBinaryExpression() {
        return StorageConverterStorageValueToStorageBinarySharedExpression.instance();
    }

    /**
     * {@see StorageConverterStorageValueToStorageBinarySharedJson}
     */
    public static <C extends StorageConverterContext> Converter<C> storageValueToStorageBinaryJson() {
        return StorageConverterStorageValueToStorageBinarySharedJson.instance();
    }

    /**
     * {@see StorageConverterStorageValueToStorageBinaryMultiLineText}
     */
    public static <C extends StorageConverterContext> Converter<C> storageValueToStorageBinaryMultiLineText() {
        return StorageConverterStorageValueToStorageBinaryMultiLineText.instance();
    }

    /**
     * {@see StorageConverterStorageValueToStorageBinarySharedPipeStringList}
     */
    public static <C extends StorageConverterContext> Converter<C> storageValueToStorageBinaryPipeStringList() {
        return StorageConverterStorageValueToStorageBinarySharedPipeStringList.instance();
    }

    /**
     * {@see StorageConverterStorageValueToStorageBinarySharedProperties}
     */
    public static <C extends StorageConverterContext> Converter<C> storageValueToStorageBinaryProperties() {
        return StorageConverterStorageValueToStorageBinarySharedProperties.instance();
    }

    /**
     * {@see StorageConverterStorageValueToStorageBinarySharedSemiColonStringList}
     */
    public static <C extends StorageConverterContext> Converter<C> storageValueToStorageBinarySemiColonStringList() {
        return StorageConverterStorageValueToStorageBinarySharedSemiColonStringList.instance();
    }

    /**
     * {@see StorageConverterStorageValueToStorageBinarySharedTsv}
     */
    public static <C extends StorageConverterContext> Converter<C> storageValueToStorageBinaryTsv() {
        return StorageConverterStorageValueToStorageBinarySharedTsv.instance();
    }

    /**
     * {@see StorageConverterStorageValueToStorageBinarySharedTxt}
     */
    public static <C extends StorageConverterContext> Converter<C> storageValueToStorageBinaryTxt() {
        return StorageConverterStorageValueToStorageBinarySharedTxt.instance();
    }

    /**
     * {@see StorageConverterTextToStoragePath}
     */
    public static <C extends StorageConverterContext> Converter<C> textToStoragePath() {
        return StorageConverterTextToStoragePath.instance();
    }

    /**
     * Stop creation
     */
    private StorageConverters() {
        throw new UnsupportedOperationException();
    }
}
