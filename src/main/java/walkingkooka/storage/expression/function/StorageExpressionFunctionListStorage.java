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

package walkingkooka.storage.expression.function;

import walkingkooka.Cast;
import walkingkooka.storage.StoragePath;
import walkingkooka.storage.StorageValueInfoList;
import walkingkooka.storage.expression.StorageExpressionEvaluationContext;
import walkingkooka.tree.expression.function.ExpressionFunctionParameter;

import java.util.List;

/**
 * Lists the entries for a given {@link StoragePath}.
 */
final class StorageExpressionFunctionListStorage<C extends StorageExpressionEvaluationContext> extends StorageExpressionFunction<C, StorageValueInfoList> {

    /**
     * Type safe getter.
     */
    static <C extends StorageExpressionEvaluationContext> StorageExpressionFunctionListStorage<C> instance() {
        return Cast.to(INSTANCE);
    }

    final static StorageExpressionFunctionListStorage<?> INSTANCE = new StorageExpressionFunctionListStorage<>();

    private StorageExpressionFunctionListStorage() {
        super("listStorage");
    }

    @Override
    public List<ExpressionFunctionParameter<?>> parameters(final int count) {
        return parametersWithOnlyPath(count);
    }

    @Override
    public Class<StorageValueInfoList> returnType() {
        return StorageValueInfoList.class;
    }

    @Override
    public StorageValueInfoList apply(final List<Object> parameters,
                                      final C context) {
        final StoragePath path = PATH_OPTIONAL.get(
            parameters,
            0
        ).orElse(
            context.currentWorkingDirectory()
            .orElse(StoragePath.ROOT)
        );

        return StorageValueInfoList.EMPTY.concatAll(
            context.listStorage(
                    path,
                    0,
                    Integer.MAX_VALUE
                )
        );
    }
}
