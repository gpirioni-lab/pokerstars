package com.plaid.internal.core.protos.link.workflow.nodes.panes;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$LocalizedString;
import com.plaid.internal.r2;
import com.plaid.internal.x1;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

public final class Common$TabularList extends GeneratedMessageLite<Common$TabularList, a> implements MessageLiteOrBuilder {
    public static final int CAPTION_FIELD_NUMBER = 2;
    /* access modifiers changed from: private */
    public static final Common$TabularList DEFAULT_INSTANCE;
    public static final int ID_FIELD_NUMBER = 1;
    private static volatile Parser<Common$TabularList> PARSER = null;
    public static final int TABLE_ROWS_FIELD_NUMBER = 4;
    private Common$LocalizedString caption_;
    private String id_ = "";
    private Internal.ProtobufList<Common$TabularListRow> tableRows_ = GeneratedMessageLite.emptyProtobufList();

    public static final class a extends GeneratedMessageLite.Builder<Common$TabularList, a> implements MessageLiteOrBuilder {
        public a() {
            super(Common$TabularList.DEFAULT_INSTANCE);
        }
    }

    static {
        Common$TabularList common$TabularList = new Common$TabularList();
        DEFAULT_INSTANCE = common$TabularList;
        GeneratedMessageLite.registerDefaultInstance(Common$TabularList.class, common$TabularList);
    }

    private Common$TabularList() {
    }

    /* access modifiers changed from: private */
    public void addAllTableRows(Iterable<? extends Common$TabularListRow> iterable) {
        ensureTableRowsIsMutable();
        AbstractMessageLite.addAll(iterable, this.tableRows_);
    }

    /* access modifiers changed from: private */
    public void addTableRows(Common$TabularListRow common$TabularListRow) {
        common$TabularListRow.getClass();
        ensureTableRowsIsMutable();
        this.tableRows_.add(common$TabularListRow);
    }

    /* access modifiers changed from: private */
    public void clearCaption() {
        this.caption_ = null;
    }

    /* access modifiers changed from: private */
    public void clearId() {
        this.id_ = getDefaultInstance().getId();
    }

    /* access modifiers changed from: private */
    public void clearTableRows() {
        this.tableRows_ = GeneratedMessageLite.emptyProtobufList();
    }

    private void ensureTableRowsIsMutable() {
        Internal.ProtobufList<Common$TabularListRow> protobufList = this.tableRows_;
        if (!protobufList.isModifiable()) {
            this.tableRows_ = GeneratedMessageLite.mutableCopy(protobufList);
        }
    }

    public static Common$TabularList getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* access modifiers changed from: private */
    public void mergeCaption(Common$LocalizedString common$LocalizedString) {
        common$LocalizedString.getClass();
        Common$LocalizedString common$LocalizedString2 = this.caption_;
        if (common$LocalizedString2 == null || common$LocalizedString2 == Common$LocalizedString.getDefaultInstance()) {
            this.caption_ = common$LocalizedString;
        } else {
            this.caption_ = (Common$LocalizedString) ((Common$LocalizedString.a) Common$LocalizedString.newBuilder(this.caption_).mergeFrom(common$LocalizedString)).buildPartial();
        }
    }

    public static a newBuilder() {
        return (a) DEFAULT_INSTANCE.createBuilder();
    }

    public static Common$TabularList parseDelimitedFrom(InputStream inputStream) {
        return (Common$TabularList) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Common$TabularList parseFrom(ByteBuffer byteBuffer) {
        return (Common$TabularList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<Common$TabularList> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* access modifiers changed from: private */
    public void removeTableRows(int i10) {
        ensureTableRowsIsMutable();
        this.tableRows_.remove(i10);
    }

    /* access modifiers changed from: private */
    public void setCaption(Common$LocalizedString common$LocalizedString) {
        common$LocalizedString.getClass();
        this.caption_ = common$LocalizedString;
    }

    /* access modifiers changed from: private */
    public void setId(String str) {
        str.getClass();
        this.id_ = str;
    }

    /* access modifiers changed from: private */
    public void setIdBytes(ByteString byteString) {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.id_ = byteString.toStringUtf8();
    }

    /* access modifiers changed from: private */
    public void setTableRows(int i10, Common$TabularListRow common$TabularListRow) {
        common$TabularListRow.getClass();
        ensureTableRowsIsMutable();
        this.tableRows_.set(i10, common$TabularListRow);
    }

    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (x1.f23595a[methodToInvoke.ordinal()]) {
            case 1:
                return new Common$TabularList();
            case 2:
                return new a();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0004\u0003\u0000\u0001\u0000\u0001Ȉ\u0002\t\u0004\u001b", new Object[]{"id_", "caption_", "tableRows_", Common$TabularListRow.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<Common$TabularList> parser = PARSER;
                if (parser == null) {
                    synchronized (Common$TabularList.class) {
                        parser = PARSER;
                        if (parser == null) {
                            parser = new GeneratedMessageLite.DefaultInstanceBasedParser<>(DEFAULT_INSTANCE);
                            PARSER = parser;
                        }
                    }
                }
                return parser;
            case 6:
                return (byte) 1;
            case 7:
                return null;
            default:
                throw new UnsupportedOperationException();
        }
    }

    public Common$LocalizedString getCaption() {
        Common$LocalizedString common$LocalizedString = this.caption_;
        return common$LocalizedString == null ? Common$LocalizedString.getDefaultInstance() : common$LocalizedString;
    }

    public String getId() {
        return this.id_;
    }

    public ByteString getIdBytes() {
        return ByteString.copyFromUtf8(this.id_);
    }

    public Common$TabularListRow getTableRows(int i10) {
        return this.tableRows_.get(i10);
    }

    public int getTableRowsCount() {
        return this.tableRows_.size();
    }

    public List<Common$TabularListRow> getTableRowsList() {
        return this.tableRows_;
    }

    public r2 getTableRowsOrBuilder(int i10) {
        return this.tableRows_.get(i10);
    }

    public List<? extends r2> getTableRowsOrBuilderList() {
        return this.tableRows_;
    }

    public boolean hasCaption() {
        return this.caption_ != null;
    }

    public static a newBuilder(Common$TabularList common$TabularList) {
        return (a) DEFAULT_INSTANCE.createBuilder(common$TabularList);
    }

    public static Common$TabularList parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (Common$TabularList) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static Common$TabularList parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return (Common$TabularList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static Common$TabularList parseFrom(ByteString byteString) {
        return (Common$TabularList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    /* access modifiers changed from: private */
    public void addTableRows(int i10, Common$TabularListRow common$TabularListRow) {
        common$TabularListRow.getClass();
        ensureTableRowsIsMutable();
        this.tableRows_.add(i10, common$TabularListRow);
    }

    public static Common$TabularList parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return (Common$TabularList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static Common$TabularList parseFrom(byte[] bArr) {
        return (Common$TabularList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static Common$TabularList parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
        return (Common$TabularList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static Common$TabularList parseFrom(InputStream inputStream) {
        return (Common$TabularList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Common$TabularList parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (Common$TabularList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static Common$TabularList parseFrom(CodedInputStream codedInputStream) {
        return (Common$TabularList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static Common$TabularList parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (Common$TabularList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
