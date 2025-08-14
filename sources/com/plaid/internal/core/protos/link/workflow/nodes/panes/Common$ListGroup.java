package com.plaid.internal.core.protos.link.workflow.nodes.panes;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;
import com.plaid.internal.x1;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

public final class Common$ListGroup extends GeneratedMessageLite<Common$ListGroup, a> implements MessageLiteOrBuilder {
    /* access modifiers changed from: private */
    public static final Common$ListGroup DEFAULT_INSTANCE;
    public static final int HEADER_COMPONENTS_FIELD_NUMBER = 1;
    public static final int LIST_ITEMS_FIELD_NUMBER = 2;
    private static volatile Parser<Common$ListGroup> PARSER;
    private Internal.ProtobufList<Common$FlexibleComponent> headerComponents_ = GeneratedMessageLite.emptyProtobufList();
    private Internal.ProtobufList<Common$FlexibleComponent> listItems_ = GeneratedMessageLite.emptyProtobufList();

    public static final class a extends GeneratedMessageLite.Builder<Common$ListGroup, a> implements MessageLiteOrBuilder {
        public a() {
            super(Common$ListGroup.DEFAULT_INSTANCE);
        }
    }

    static {
        Common$ListGroup common$ListGroup = new Common$ListGroup();
        DEFAULT_INSTANCE = common$ListGroup;
        GeneratedMessageLite.registerDefaultInstance(Common$ListGroup.class, common$ListGroup);
    }

    private Common$ListGroup() {
    }

    /* access modifiers changed from: private */
    public void addAllHeaderComponents(Iterable<? extends Common$FlexibleComponent> iterable) {
        ensureHeaderComponentsIsMutable();
        AbstractMessageLite.addAll(iterable, this.headerComponents_);
    }

    /* access modifiers changed from: private */
    public void addAllListItems(Iterable<? extends Common$FlexibleComponent> iterable) {
        ensureListItemsIsMutable();
        AbstractMessageLite.addAll(iterable, this.listItems_);
    }

    /* access modifiers changed from: private */
    public void addHeaderComponents(Common$FlexibleComponent common$FlexibleComponent) {
        common$FlexibleComponent.getClass();
        ensureHeaderComponentsIsMutable();
        this.headerComponents_.add(common$FlexibleComponent);
    }

    /* access modifiers changed from: private */
    public void addListItems(Common$FlexibleComponent common$FlexibleComponent) {
        common$FlexibleComponent.getClass();
        ensureListItemsIsMutable();
        this.listItems_.add(common$FlexibleComponent);
    }

    /* access modifiers changed from: private */
    public void clearHeaderComponents() {
        this.headerComponents_ = GeneratedMessageLite.emptyProtobufList();
    }

    /* access modifiers changed from: private */
    public void clearListItems() {
        this.listItems_ = GeneratedMessageLite.emptyProtobufList();
    }

    private void ensureHeaderComponentsIsMutable() {
        Internal.ProtobufList<Common$FlexibleComponent> protobufList = this.headerComponents_;
        if (!protobufList.isModifiable()) {
            this.headerComponents_ = GeneratedMessageLite.mutableCopy(protobufList);
        }
    }

    private void ensureListItemsIsMutable() {
        Internal.ProtobufList<Common$FlexibleComponent> protobufList = this.listItems_;
        if (!protobufList.isModifiable()) {
            this.listItems_ = GeneratedMessageLite.mutableCopy(protobufList);
        }
    }

    public static Common$ListGroup getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static a newBuilder() {
        return (a) DEFAULT_INSTANCE.createBuilder();
    }

    public static Common$ListGroup parseDelimitedFrom(InputStream inputStream) {
        return (Common$ListGroup) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Common$ListGroup parseFrom(ByteBuffer byteBuffer) {
        return (Common$ListGroup) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<Common$ListGroup> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* access modifiers changed from: private */
    public void removeHeaderComponents(int i10) {
        ensureHeaderComponentsIsMutable();
        this.headerComponents_.remove(i10);
    }

    /* access modifiers changed from: private */
    public void removeListItems(int i10) {
        ensureListItemsIsMutable();
        this.listItems_.remove(i10);
    }

    /* access modifiers changed from: private */
    public void setHeaderComponents(int i10, Common$FlexibleComponent common$FlexibleComponent) {
        common$FlexibleComponent.getClass();
        ensureHeaderComponentsIsMutable();
        this.headerComponents_.set(i10, common$FlexibleComponent);
    }

    /* access modifiers changed from: private */
    public void setListItems(int i10, Common$FlexibleComponent common$FlexibleComponent) {
        common$FlexibleComponent.getClass();
        ensureListItemsIsMutable();
        this.listItems_.set(i10, common$FlexibleComponent);
    }

    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Class<Common$FlexibleComponent> cls = Common$FlexibleComponent.class;
        switch (x1.f23595a[methodToInvoke.ordinal()]) {
            case 1:
                return new Common$ListGroup();
            case 2:
                return new a();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0002\u0000\u0001\u001b\u0002\u001b", new Object[]{"headerComponents_", cls, "listItems_", cls});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<Common$ListGroup> parser = PARSER;
                if (parser == null) {
                    synchronized (Common$ListGroup.class) {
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

    public Common$FlexibleComponent getHeaderComponents(int i10) {
        return this.headerComponents_.get(i10);
    }

    public int getHeaderComponentsCount() {
        return this.headerComponents_.size();
    }

    public List<Common$FlexibleComponent> getHeaderComponentsList() {
        return this.headerComponents_;
    }

    public a getHeaderComponentsOrBuilder(int i10) {
        return this.headerComponents_.get(i10);
    }

    public List<? extends a> getHeaderComponentsOrBuilderList() {
        return this.headerComponents_;
    }

    public Common$FlexibleComponent getListItems(int i10) {
        return this.listItems_.get(i10);
    }

    public int getListItemsCount() {
        return this.listItems_.size();
    }

    public List<Common$FlexibleComponent> getListItemsList() {
        return this.listItems_;
    }

    public a getListItemsOrBuilder(int i10) {
        return this.listItems_.get(i10);
    }

    public List<? extends a> getListItemsOrBuilderList() {
        return this.listItems_;
    }

    public static a newBuilder(Common$ListGroup common$ListGroup) {
        return (a) DEFAULT_INSTANCE.createBuilder(common$ListGroup);
    }

    public static Common$ListGroup parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (Common$ListGroup) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static Common$ListGroup parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return (Common$ListGroup) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static Common$ListGroup parseFrom(ByteString byteString) {
        return (Common$ListGroup) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    /* access modifiers changed from: private */
    public void addHeaderComponents(int i10, Common$FlexibleComponent common$FlexibleComponent) {
        common$FlexibleComponent.getClass();
        ensureHeaderComponentsIsMutable();
        this.headerComponents_.add(i10, common$FlexibleComponent);
    }

    /* access modifiers changed from: private */
    public void addListItems(int i10, Common$FlexibleComponent common$FlexibleComponent) {
        common$FlexibleComponent.getClass();
        ensureListItemsIsMutable();
        this.listItems_.add(i10, common$FlexibleComponent);
    }

    public static Common$ListGroup parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return (Common$ListGroup) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static Common$ListGroup parseFrom(byte[] bArr) {
        return (Common$ListGroup) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static Common$ListGroup parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
        return (Common$ListGroup) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static Common$ListGroup parseFrom(InputStream inputStream) {
        return (Common$ListGroup) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Common$ListGroup parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (Common$ListGroup) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static Common$ListGroup parseFrom(CodedInputStream codedInputStream) {
        return (Common$ListGroup) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static Common$ListGroup parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (Common$ListGroup) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
