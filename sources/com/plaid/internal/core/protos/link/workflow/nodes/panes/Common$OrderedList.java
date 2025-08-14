package com.plaid.internal.core.protos.link.workflow.nodes.panes;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;
import com.plaid.internal.k2;
import com.plaid.internal.x1;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

public final class Common$OrderedList extends GeneratedMessageLite<Common$OrderedList, a> implements MessageLiteOrBuilder {
    /* access modifiers changed from: private */
    public static final Common$OrderedList DEFAULT_INSTANCE;
    public static final int ID_FIELD_NUMBER = 1;
    public static final int ITEMS_FIELD_NUMBER = 2;
    private static volatile Parser<Common$OrderedList> PARSER;
    private String id_ = "";
    private Internal.ProtobufList<Common$OrderedListItem> items_ = GeneratedMessageLite.emptyProtobufList();

    public static final class a extends GeneratedMessageLite.Builder<Common$OrderedList, a> implements MessageLiteOrBuilder {
        public a() {
            super(Common$OrderedList.DEFAULT_INSTANCE);
        }
    }

    static {
        Common$OrderedList common$OrderedList = new Common$OrderedList();
        DEFAULT_INSTANCE = common$OrderedList;
        GeneratedMessageLite.registerDefaultInstance(Common$OrderedList.class, common$OrderedList);
    }

    private Common$OrderedList() {
    }

    /* access modifiers changed from: private */
    public void addAllItems(Iterable<? extends Common$OrderedListItem> iterable) {
        ensureItemsIsMutable();
        AbstractMessageLite.addAll(iterable, this.items_);
    }

    /* access modifiers changed from: private */
    public void addItems(Common$OrderedListItem common$OrderedListItem) {
        common$OrderedListItem.getClass();
        ensureItemsIsMutable();
        this.items_.add(common$OrderedListItem);
    }

    /* access modifiers changed from: private */
    public void clearId() {
        this.id_ = getDefaultInstance().getId();
    }

    /* access modifiers changed from: private */
    public void clearItems() {
        this.items_ = GeneratedMessageLite.emptyProtobufList();
    }

    private void ensureItemsIsMutable() {
        Internal.ProtobufList<Common$OrderedListItem> protobufList = this.items_;
        if (!protobufList.isModifiable()) {
            this.items_ = GeneratedMessageLite.mutableCopy(protobufList);
        }
    }

    public static Common$OrderedList getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static a newBuilder() {
        return (a) DEFAULT_INSTANCE.createBuilder();
    }

    public static Common$OrderedList parseDelimitedFrom(InputStream inputStream) {
        return (Common$OrderedList) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Common$OrderedList parseFrom(ByteBuffer byteBuffer) {
        return (Common$OrderedList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<Common$OrderedList> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* access modifiers changed from: private */
    public void removeItems(int i10) {
        ensureItemsIsMutable();
        this.items_.remove(i10);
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
    public void setItems(int i10, Common$OrderedListItem common$OrderedListItem) {
        common$OrderedListItem.getClass();
        ensureItemsIsMutable();
        this.items_.set(i10, common$OrderedListItem);
    }

    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (x1.f23595a[methodToInvoke.ordinal()]) {
            case 1:
                return new Common$OrderedList();
            case 2:
                return new a();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001Ȉ\u0002\u001b", new Object[]{"id_", "items_", Common$OrderedListItem.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<Common$OrderedList> parser = PARSER;
                if (parser == null) {
                    synchronized (Common$OrderedList.class) {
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

    public String getId() {
        return this.id_;
    }

    public ByteString getIdBytes() {
        return ByteString.copyFromUtf8(this.id_);
    }

    public Common$OrderedListItem getItems(int i10) {
        return this.items_.get(i10);
    }

    public int getItemsCount() {
        return this.items_.size();
    }

    public List<Common$OrderedListItem> getItemsList() {
        return this.items_;
    }

    public k2 getItemsOrBuilder(int i10) {
        return this.items_.get(i10);
    }

    public List<? extends k2> getItemsOrBuilderList() {
        return this.items_;
    }

    public static a newBuilder(Common$OrderedList common$OrderedList) {
        return (a) DEFAULT_INSTANCE.createBuilder(common$OrderedList);
    }

    public static Common$OrderedList parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (Common$OrderedList) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static Common$OrderedList parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return (Common$OrderedList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static Common$OrderedList parseFrom(ByteString byteString) {
        return (Common$OrderedList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    /* access modifiers changed from: private */
    public void addItems(int i10, Common$OrderedListItem common$OrderedListItem) {
        common$OrderedListItem.getClass();
        ensureItemsIsMutable();
        this.items_.add(i10, common$OrderedListItem);
    }

    public static Common$OrderedList parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return (Common$OrderedList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static Common$OrderedList parseFrom(byte[] bArr) {
        return (Common$OrderedList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static Common$OrderedList parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
        return (Common$OrderedList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static Common$OrderedList parseFrom(InputStream inputStream) {
        return (Common$OrderedList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Common$OrderedList parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (Common$OrderedList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static Common$OrderedList parseFrom(CodedInputStream codedInputStream) {
        return (Common$OrderedList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static Common$OrderedList parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (Common$OrderedList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
