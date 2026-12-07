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

package walkingkooka.storage;

import org.junit.jupiter.api.Test;
import walkingkooka.collect.iterator.IteratorTesting;
import walkingkooka.collect.set.SortedSets;
import walkingkooka.compare.ComparableTesting2;
import walkingkooka.datetime.HasLastModifiedTesting;
import walkingkooka.environment.AuditInfo;
import walkingkooka.environment.HasAuditInfo;
import walkingkooka.environment.HasAuditInfoTesting;
import walkingkooka.reflect.PublicClassTesting;
import walkingkooka.text.HasTextTesting;
import walkingkooka.text.printer.TreePrintableTesting;
import walkingkooka.tree.json.marshall.JsonNodeMarshallContext;
import walkingkooka.tree.json.marshall.JsonNodeMarshallUnmarshallContext;
import walkingkooka.tree.json.marshall.JsonNodeMarshaller;
import walkingkooka.tree.json.marshall.JsonNodeMarshallerTesting2;
import walkingkooka.tree.json.marshall.JsonNodeMarshallerUnmarshallerTesting;
import walkingkooka.tree.json.marshall.JsonNodeUnmarshallContext;
import walkingkooka.tree.json.marshall.JsonNodeUnmarshaller;
import walkingkooka.tree.json.marshall.JsonNodeUnmarshallerTesting2;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

public final class StorageValueInfoTest implements ComparableTesting2<StorageValueInfo>,
    PublicClassTesting<StorageValueInfo>,
    HasAuditInfoTesting,
    HasLastModifiedTesting,
    HasTextTesting,
    TreePrintableTesting,
    JsonNodeMarshallerTesting2<JsonNodeMarshaller<StorageValueInfo, JsonNodeMarshallContext>, StorageValueInfo, JsonNodeMarshallContext>,
    JsonNodeUnmarshallerTesting2<JsonNodeUnmarshaller<StorageValueInfo, JsonNodeUnmarshallContext>, StorageValueInfo, JsonNodeUnmarshallContext>,
    JsonNodeMarshallerUnmarshallerTesting<StorageValueInfo, JsonNodeMarshallUnmarshallContext>,
    IteratorTesting {

    private final static StoragePath PATH = StoragePath.parse("/path123");

    // with.............................................................................................................

    @Test
    public void testWithNullPathFails() {
        assertThrows(
            NullPointerException.class,
            () -> StorageValueInfo.with(
                null,
                AUDIT_INFO
            )
        );
    }

    @Test
    public void testWithNullAuditInfoFails() {
        assertThrows(
            NullPointerException.class,
            () -> StorageValueInfo.with(
                PATH,
                null
            )
        );
    }

    @Test
    public void testWith() {
        final StorageValueInfo info = StorageValueInfo.with(
            PATH,
            AUDIT_INFO
        );

        this.pathAndCheck(info);
        this.auditInfoAndCheck(info);
    }

    // setPath..........................................................................................................

    @Test
    public void testSetPathWithNullFails() {
        assertThrows(
            NullPointerException.class,
            () -> this.createObject()
                .setPath(null)
        );
    }

    @Test
    public void testSetPathWithSame() {
        final StorageValueInfo info = this.createObject();

        assertSame(
            info,
            info.setPath(PATH)
        );
    }

    @Test
    public void testSetPathWithDifferent() {
        final StorageValueInfo info = this.createObject();

        final StoragePath differentPath = StoragePath.parse("/different.path");
        final StorageValueInfo different = info.setPath(differentPath);

        assertNotSame(
            info,
            different
        );

        this.pathAndCheck(info);
        this.pathAndCheck(different, differentPath);

        this.auditInfoAndCheck(info);
        this.auditInfoAndCheck(different);
    }

    private void pathAndCheck(final StorageValueInfo info) {
        this.pathAndCheck(
            info,
            PATH
        );
    }

    private void pathAndCheck(final StorageValueInfo info,
                              final StoragePath expected) {
        this.checkEquals(
            expected,
            info.path()
        );
    }

    // setAuditInfo.....................................................................................................

    @Test
    public void testSetAuditInfoWithNullFails() {
        assertThrows(
            NullPointerException.class,
            () -> this.createObject()
                .setAuditInfo(null)
        );
    }

    @Test
    public void testSetAuditInfoWithSame() {
        final StorageValueInfo info = this.createObject();

        assertSame(
            info,
            info.setAuditInfo(AUDIT_INFO)
        );
    }

    @Test
    public void testSetAuditInfoWithDifferent() {
        final StorageValueInfo info = this.createObject();

        final StorageValueInfo different = info.setAuditInfo(DIFFERENT_AUDIT_INFO);

        assertNotSame(
            info,
            different
        );

        this.pathAndCheck(info);
        this.pathAndCheck(different);

        this.auditInfoAndCheck(info);
        this.auditInfoAndCheck(different, DIFFERENT_AUDIT_INFO);
    }

    private void auditInfoAndCheck(final StorageValueInfo info) {
        this.auditInfoAndCheck(
            info,
            AUDIT_INFO
        );
    }

    @Override
    public void auditInfoAndCheck(final HasAuditInfo info,
                                  final AuditInfo expected) {
        HasAuditInfoTesting.super.auditInfoAndCheck(
            info,
            expected
        );

        this.lastModifiedAndCheck(
            (StorageValueInfo)info,
            expected.lastModified()
        );
    }

    // HasText..........................................................................................................

    @Test
    public void testText() {
        final String text = "/path1/file2.txt";

        this.textAndCheck(
            StorageValueInfo.with(
                StoragePath.parse(text),
                AUDIT_INFO
            ),
            text
        );
    }

    // equals...........................................................................................................

    @Test
    public void testEqualsDifferentPath() {
        this.checkNotEquals(
            StorageValueInfo.with(
                StoragePath.parse("/different"),
                AUDIT_INFO
            )
        );
    }

    @Test
    public void testEqualsDifferentCreatedBy() {
        this.checkNotEquals(
            StorageValueInfo.with(
                PATH,
                DIFFERENT_AUDIT_INFO
            )
        );
    }

    @Test
    public void testCompareUsingTreeSet() {
        final StorageValueInfo info1 = StorageValueInfo.with(
            StoragePath.parse("/file1.txt"),
            DIFFERENT_AUDIT_INFO
        );
        final StorageValueInfo info2 = StorageValueInfo.with(
            StoragePath.parse("/file2.txt"),
            DIFFERENT_AUDIT_INFO
        );
        final StorageValueInfo info3 = StorageValueInfo.with(
            StoragePath.parse("/zzzdir3/file3.txt"),
            DIFFERENT_AUDIT_INFO
        );

        final Set<StorageValueInfo> set = SortedSets.tree();
        set.add(info3);
        set.add(info1);
        set.add(info2);

        this.iterateAndCheck(
            set.iterator(),
            info1,
            info2,
            info3
        );
    }

    @Override
    public StorageValueInfo createComparable() {
        return StorageValueInfo.with(
            PATH,
            AUDIT_INFO
        );
    }

    // json.............................................................................................................

    @Test
    public void testMarshall() {
        this.marshallAndCheck(
            this.createJsonNodeMarshallingValue(),
            "{\n" +
                "  \"path\": \"/path123\",\n" +
                "  \"auditInfo\": {\n" +
                "    \"createdBy\": \"user123@example.com\",\n" +
                "    \"createdTimestamp\": \"1999-12-31T12:58:59\",\n" +
                "    \"modifiedBy\": \"user123@example.com\",\n" +
                "    \"modifiedTimestamp\": \"1999-12-31T12:58:59\"\n" +
                "  }\n" +
                "}"
        );
    }

    @Override
    public JsonNodeMarshaller<StorageValueInfo, JsonNodeMarshallContext> createJsonNodeMarshaller() {
        return (final StorageValueInfo storageValueInfo,
                final JsonNodeMarshallContext context) -> context.marshall(storageValueInfo);
    }

    @Override
    public JsonNodeUnmarshaller<StorageValueInfo, JsonNodeUnmarshallContext> createJsonNodeUnmarshaller() {
        return StorageValueInfo::unmarshall;
    }

    @Override
    public StorageValueInfo createJsonNodeMarshallingValue() {
        return this.createObject();
    }

    @Override
    public Class<StorageValueInfo> jsonNodeMarshallingValueType() {
        return this.type();
    }

    @Override
    public JsonNodeMarshallUnmarshallContext createContext() {
        return JSON_NODE_MARSHALL_UNMARSHALL_CONTEXT;
    }

    // TreePrintable....................................................................................................

    @Test
    public void testTreePrint() {
        this.treePrintAndCheck(
            this.createObject(),
            "/path123\n" +
                "  AuditInfo\n" +
                "    created\n" +
                "      user123@example.com 1999-12-31T12:58:59\n" +
                "    modified\n" +
                "      user123@example.com 1999-12-31T12:58:59\n"
        );
    }

    // class............................................................................................................

    @Override
    public Class<StorageValueInfo> type() {
        return StorageValueInfo.class;
    }
}
