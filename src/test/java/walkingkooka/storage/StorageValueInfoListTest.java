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
import walkingkooka.collect.list.ImmutableListTesting;
import walkingkooka.collect.list.ListTesting2;
import walkingkooka.collect.list.Lists;
import walkingkooka.datetime.HasOptionalLastModifiedTesting;
import walkingkooka.environment.HasAuditInfoTesting;
import walkingkooka.reflect.PublicClassTesting;
import walkingkooka.text.HasMultiLineTextTesting;
import walkingkooka.text.HasTextTesting;
import walkingkooka.text.LineEnding;
import walkingkooka.text.printer.TreePrintableTesting;
import walkingkooka.tree.json.marshall.JsonNodeMarshallContext;
import walkingkooka.tree.json.marshall.JsonNodeMarshallUnmarshallContext;
import walkingkooka.tree.json.marshall.JsonNodeMarshaller;
import walkingkooka.tree.json.marshall.JsonNodeMarshallerTesting2;
import walkingkooka.tree.json.marshall.JsonNodeMarshallerUnmarshallerTesting;
import walkingkooka.tree.json.marshall.JsonNodeUnmarshallContext;
import walkingkooka.tree.json.marshall.JsonNodeUnmarshaller;
import walkingkooka.tree.json.marshall.JsonNodeUnmarshallerTesting2;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertThrows;

public class StorageValueInfoListTest implements ListTesting2<StorageValueInfoList, StorageValueInfo>,
    HasAuditInfoTesting,
    HasOptionalLastModifiedTesting,
    HasTextTesting,
    HasMultiLineTextTesting,
    ImmutableListTesting<StorageValueInfoList, StorageValueInfo>,
    JsonNodeMarshallerTesting2<JsonNodeMarshaller<StorageValueInfoList, JsonNodeMarshallContext>, StorageValueInfoList, JsonNodeMarshallContext>,
    JsonNodeUnmarshallerTesting2<JsonNodeUnmarshaller<StorageValueInfoList, JsonNodeUnmarshallContext>, StorageValueInfoList, JsonNodeUnmarshallContext>,
    JsonNodeMarshallerUnmarshallerTesting<StorageValueInfoList, JsonNodeMarshallUnmarshallContext>,
    PublicClassTesting<StorageValueInfoList>,
    TreePrintableTesting {

    private final static StorageValueInfo STORAGE_VALUE_INFO1 = StorageValueInfo.with(
        StoragePath.parse("/file1"),
        AUDIT_INFO
    );

    private final static StorageValueInfo STORAGE_VALUE_INFO2 = StorageValueInfo.with(
        StoragePath.parse("/file2"),
        AUDIT_INFO
    );

    private final static StorageValueInfo STORAGE_VALUE_INFO3 = StorageValueInfo.with(
        StoragePath.parse("/file3"),
        AUDIT_INFO
    );

    private final static StorageValueInfo STORAGE_VALUE_INFO4 = StorageValueInfo.with(
        StoragePath.parse("/file4"),
        AUDIT_INFO
    );

    private final static StorageValueInfo STORAGE_VALUE_INFO5 = StorageValueInfo.with(
        StoragePath.parse("/file5"),
        AUDIT_INFO
    );

    // list.............................................................................................................

    @Test
    public void testGet() {
        this.getAndCheck(
            this.createList(),
            0, // index
            STORAGE_VALUE_INFO1 // expected
        );
    }

    @Test
    public void testGet2() {
        this.getAndCheck(
            this.createList(),
            1, // index
            STORAGE_VALUE_INFO2 // expected
        );
    }

    @Test
    public void testSetFails() {
        this.setFails(
            this.createList(),
            0, // index
            STORAGE_VALUE_INFO1 // expected
        );
    }

    @Test
    public void testRemoveIndexFails() {
        final StorageValueInfoList list = this.createList();

        this.removeIndexFails(
            list,
            0
        );
    }

    @Test
    public void testRemoveElementFails() {
        final StorageValueInfoList list = this.createList();

        this.removeFails(
            list,
            list.get(0)
        );
    }

    @Test
    public void testSetElementsIncludesNullFails() {
        final NullPointerException thrown = assertThrows(
            NullPointerException.class,
            () -> this.createList()
                .setElements(
                    Lists.of(
                        STORAGE_VALUE_INFO1,
                        null
                    )
                )
        );
        this.checkEquals(
            "Includes null StorageValueInfo",
            thrown.getMessage()
        );
    }

    @Test
    public void testSetElementsWithStorageValueInfoList() {
        final StorageValueInfoList list = this.createList();
        final StorageValueInfoList expected = this.createList();

        this.setElementsAndCheck(
            list,
            expected,
            expected
        );
    }

    @Test
    public void testSetElementsWithEmpty() {
        this.setElementsAndCheck(
            new StorageValueInfoList(Lists.empty()),
            StorageValueInfoList.EMPTY,
            StorageValueInfoList.EMPTY
        );
    }

    // subList..........................................................................................................

    private final static List<StorageValueInfo> ELEMENTS = Lists.of(
        STORAGE_VALUE_INFO1,
        STORAGE_VALUE_INFO2,
        STORAGE_VALUE_INFO3,
        STORAGE_VALUE_INFO4,
        STORAGE_VALUE_INFO5
    );

    @Test
    public void testSubList() {
        this.subListAndCheck(
            new StorageValueInfoList(ELEMENTS),
            0,
            2,
            new StorageValueInfoList(
                Lists.of(
                    STORAGE_VALUE_INFO1,
                    STORAGE_VALUE_INFO2
                )
            )
        );
    }

    @Test
    public void testSubList2() {
        this.subListAndCheck(
            new StorageValueInfoList(ELEMENTS),
            2,
            4,
            new StorageValueInfoList(
                Lists.of(
                    STORAGE_VALUE_INFO3,
                    STORAGE_VALUE_INFO4
                )
            )
        );
    }

    @Test
    public void testSubListSubList() {
        this.subListAndCheck(
            new StorageValueInfoList(ELEMENTS)
                .subList(
                    1,
                    4
                ), // 2, 3, 4
            1,
            3,
            new StorageValueInfoList(
                Lists.of(
                    STORAGE_VALUE_INFO3,
                    STORAGE_VALUE_INFO4
                )
            )
        );
    }

    @Override
    public StorageValueInfoList createList() {
        return new StorageValueInfoList(
            Lists.of(
                STORAGE_VALUE_INFO1,
                STORAGE_VALUE_INFO2
            )
        );
    }

    // HasText..........................................................................................................

    @Test
    public void testText() {
        this.textAndCheck(
            this.createList(),
            "/file1\r\n" +
                "/file2\r\n"
        );
    }

    // HasMultiLineText...........................................................................................

    @Test
    public void testMultiLineTextWithCrlf() {
        this.multiLineTextAndCheck(
            this.createList(),
            LineEnding.CRNL,
            "/file1\r\n" +
                "/file2\r\n"
        );
    }

    @Test
    public void testMultiLineTextWithNl() {
        this.multiLineTextAndCheck(
            this.createList(),
            LineEnding.NL,
            "/file1\n" +
                "/file2\n"
        );
    }

    // Json.............................................................................................................

    @Test
    public void testMarshall() {
        this.marshallAndCheck(
            this.createList(),
            "[\n" +
                "  {\n" +
                "    \"path\": \"/file1\",\n" +
                "    \"auditInfo\": {\n" +
                "      \"createdBy\": \"user123@example.com\",\n" +
                "      \"createdTimestamp\": \"1999-12-31T12:58:59\",\n" +
                "      \"modifiedBy\": \"user123@example.com\",\n" +
                "      \"modifiedTimestamp\": \"1999-12-31T12:58:59\"\n" +
                "    }\n" +
                "  },\n" +
                "  {\n" +
                "    \"path\": \"/file2\",\n" +
                "    \"auditInfo\": {\n" +
                "      \"createdBy\": \"user123@example.com\",\n" +
                "      \"createdTimestamp\": \"1999-12-31T12:58:59\",\n" +
                "      \"modifiedBy\": \"user123@example.com\",\n" +
                "      \"modifiedTimestamp\": \"1999-12-31T12:58:59\"\n" +
                "    }\n" +
                "  }\n" +
                "]"
        );
    }

    @Test
    public void testUnmarshall() {
        this.unmarshallAndCheck(
            "[\n" +
                "  {\n" +
                "    \"path\": \"/file1\",\n" +
                "    \"auditInfo\": {\n" +
                "      \"createdBy\": \"user123@example.com\",\n" +
                "      \"createdTimestamp\": \"1999-12-31T12:58:59\",\n" +
                "      \"modifiedBy\": \"user123@example.com\",\n" +
                "      \"modifiedTimestamp\": \"1999-12-31T12:58:59\"\n" +
                "    }\n" +
                "  },\n" +
                "  {\n" +
                "    \"path\": \"/file2\",\n" +
                "    \"auditInfo\": {\n" +
                "      \"createdBy\": \"user123@example.com\",\n" +
                "      \"createdTimestamp\": \"1999-12-31T12:58:59\",\n" +
                "      \"modifiedBy\": \"user123@example.com\",\n" +
                "      \"modifiedTimestamp\": \"1999-12-31T12:58:59\"\n" +
                "    }\n" +
                "  }\n" +
                "]",
            this.createList()
        );
    }

    @Override
    public JsonNodeMarshaller<StorageValueInfoList, JsonNodeMarshallContext> createJsonNodeMarshaller() {
        return (final StorageValueInfoList storageValueInfoList,
                final JsonNodeMarshallContext context) -> context.marshall(storageValueInfoList);
    }

    @Override
    public JsonNodeUnmarshaller<StorageValueInfoList, JsonNodeUnmarshallContext> createJsonNodeUnmarshaller() {
        return StorageValueInfoList::unmarshall;
    }

    @Override
    public StorageValueInfoList createJsonNodeMarshallingValue() {
        return this.createList();
    }

    @Override
    public Class<StorageValueInfoList> jsonNodeMarshallingValueType() {
        return this.type();
    }

    @Override
    public JsonNodeMarshallUnmarshallContext createContext() {
        return JSON_NODE_MARSHALL_UNMARSHALL_CONTEXT;
    }

    // TreePrintable....................................................................................................

    @Test
    public void testPrintTree() {
        this.treePrintAndCheck(
            this.createList(),
            "StorageValueInfoList\n" +
                "  /file1\n" +
                "    AuditInfo\n" +
                "      created\n" +
                "        user123@example.com 1999-12-31T12:58:59\n" +
                "      modified\n" +
                "        user123@example.com 1999-12-31T12:58:59\n" +
                "  /file2\n" +
                "    AuditInfo\n" +
                "      created\n" +
                "        user123@example.com 1999-12-31T12:58:59\n" +
                "      modified\n" +
                "        user123@example.com 1999-12-31T12:58:59\n"
        );
    }

    // firstOrEmpty.....................................................................................................

    @Test
    public void testFirstOrEmptyWhenEmpty() {
        this.firstOrEmptyAndCheck(
            StorageValueInfoList.EMPTY
        );
    }

    @Test
    public void testFirstOrEmptyWhenNotEmpty() {
        this.firstOrEmptyAndCheck(
            StorageValueInfoList.EMPTY.concat(STORAGE_VALUE_INFO1)
                .concat(STORAGE_VALUE_INFO2),
            STORAGE_VALUE_INFO1
        );
    }

    // HasOptionalLastModified...................................................................................

    @Test
    public void testLastModifiedWhenEmpty() {
        this.lastModifiedAndCheck(
            StorageValueInfoList.EMPTY
        );
    }

    @Test
    public void testLastModifiedWhenOneStorageValueInfo() {
        this.lastModifiedAndCheck(
            StorageValueInfoList.EMPTY.concat(STORAGE_VALUE_INFO1),
            STORAGE_VALUE_INFO1.lastModified()
        );
    }

    @Test
    public void testLastModifiedWhenNotEmpty2() {
        this.lastModifiedAndCheck(
            StorageValueInfoList.EMPTY.concat(STORAGE_VALUE_INFO1)
                .concat(
                    STORAGE_VALUE_INFO2.setAuditInfo(
                        STORAGE_VALUE_INFO2.auditInfo()
                            .setModifiedTimestamp(DIFFERENT_LAST_MODIFIED)
                    )
                ),
            DIFFERENT_LAST_MODIFIED
        );
    }

    // class............................................................................................................

    @Override
    public Class<StorageValueInfoList> type() {
        return StorageValueInfoList.class;
    }
}
