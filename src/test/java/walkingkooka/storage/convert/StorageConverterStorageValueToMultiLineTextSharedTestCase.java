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
import walkingkooka.storage.StorageValue;
import walkingkooka.text.MultiLineText;

public abstract class StorageConverterStorageValueToMultiLineTextSharedTestCase<C extends StorageConverterStorageValueToMultiLineTextShared<FakeStorageConverterContext>> extends StorageConverterTestCase<C> {

    StorageConverterStorageValueToMultiLineTextSharedTestCase() {
        super();
    }

    @Test
    public final void testConvertStorageValueToNotMultiLineTextFails() {
        this.convertFails(
            StorageValue.ROOT,
            Void.class
        );
    }

    @Test
    public final void testConvertNonStorageValueToMultiLineTextFails() {
        this.convertFails(
            this,
            MultiLineText.class
        );
    }

    final void convertAndCheck(final Object value,
                               final String expected) {
        this.convertAndCheck(
            value,
            MultiLineText.EMPTY.setText(expected)
        );
    }
}
