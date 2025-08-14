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

public final class Common$ThreadsListItem extends GeneratedMessageLite<Common$ThreadsListItem, a> implements MessageLiteOrBuilder {
    /* access modifiers changed from: private */
    public static final Common$ThreadsListItem DEFAULT_INSTANCE;
    public static final int LEADING_CONTENTS_FIELD_NUMBER = 1;
    public static final int LEADING_TEXT_ROWS_FIELD_NUMBER = 2;
    private static volatile Parser<Common$ThreadsListItem> PARSER = null;
    public static final int TRAILING_CONTENTS_COLUMNS_FIELD_NUMBER = 3;
    private ListItemSection leadingContents_;
    private ListItemSection leadingTextRows_;
    private ListItemSection trailingContentsColumns_;

    public static final class ListItemRow extends GeneratedMessageLite<ListItemRow, a> implements b {
        public static final int COMPONENTS_FIELD_NUMBER = 1;
        /* access modifiers changed from: private */
        public static final ListItemRow DEFAULT_INSTANCE;
        private static volatile Parser<ListItemRow> PARSER;
        private Internal.ProtobufList<Common$FlexibleComponent> components_ = GeneratedMessageLite.emptyProtobufList();

        public static final class a extends GeneratedMessageLite.Builder<ListItemRow, a> implements b {
            public a() {
                super(ListItemRow.DEFAULT_INSTANCE);
            }
        }

        static {
            ListItemRow listItemRow = new ListItemRow();
            DEFAULT_INSTANCE = listItemRow;
            GeneratedMessageLite.registerDefaultInstance(ListItemRow.class, listItemRow);
        }

        private ListItemRow() {
        }

        /* access modifiers changed from: private */
        public void addAllComponents(Iterable<? extends Common$FlexibleComponent> iterable) {
            ensureComponentsIsMutable();
            AbstractMessageLite.addAll(iterable, this.components_);
        }

        /* access modifiers changed from: private */
        public void addComponents(Common$FlexibleComponent common$FlexibleComponent) {
            common$FlexibleComponent.getClass();
            ensureComponentsIsMutable();
            this.components_.add(common$FlexibleComponent);
        }

        /* access modifiers changed from: private */
        public void clearComponents() {
            this.components_ = GeneratedMessageLite.emptyProtobufList();
        }

        private void ensureComponentsIsMutable() {
            Internal.ProtobufList<Common$FlexibleComponent> protobufList = this.components_;
            if (!protobufList.isModifiable()) {
                this.components_ = GeneratedMessageLite.mutableCopy(protobufList);
            }
        }

        public static ListItemRow getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static a newBuilder() {
            return (a) DEFAULT_INSTANCE.createBuilder();
        }

        public static ListItemRow parseDelimitedFrom(InputStream inputStream) {
            return (ListItemRow) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ListItemRow parseFrom(ByteBuffer byteBuffer) {
            return (ListItemRow) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<ListItemRow> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* access modifiers changed from: private */
        public void removeComponents(int i10) {
            ensureComponentsIsMutable();
            this.components_.remove(i10);
        }

        /* access modifiers changed from: private */
        public void setComponents(int i10, Common$FlexibleComponent common$FlexibleComponent) {
            common$FlexibleComponent.getClass();
            ensureComponentsIsMutable();
            this.components_.set(i10, common$FlexibleComponent);
        }

        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            switch (x1.f23595a[methodToInvoke.ordinal()]) {
                case 1:
                    return new ListItemRow();
                case 2:
                    return new a();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"components_", Common$FlexibleComponent.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<ListItemRow> parser = PARSER;
                    if (parser == null) {
                        synchronized (ListItemRow.class) {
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

        public Common$FlexibleComponent getComponents(int i10) {
            return this.components_.get(i10);
        }

        public int getComponentsCount() {
            return this.components_.size();
        }

        public List<Common$FlexibleComponent> getComponentsList() {
            return this.components_;
        }

        public a getComponentsOrBuilder(int i10) {
            return this.components_.get(i10);
        }

        public List<? extends a> getComponentsOrBuilderList() {
            return this.components_;
        }

        public static a newBuilder(ListItemRow listItemRow) {
            return (a) DEFAULT_INSTANCE.createBuilder(listItemRow);
        }

        public static ListItemRow parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (ListItemRow) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static ListItemRow parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (ListItemRow) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static ListItemRow parseFrom(ByteString byteString) {
            return (ListItemRow) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        /* access modifiers changed from: private */
        public void addComponents(int i10, Common$FlexibleComponent common$FlexibleComponent) {
            common$FlexibleComponent.getClass();
            ensureComponentsIsMutable();
            this.components_.add(i10, common$FlexibleComponent);
        }

        public static ListItemRow parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (ListItemRow) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static ListItemRow parseFrom(byte[] bArr) {
            return (ListItemRow) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static ListItemRow parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (ListItemRow) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static ListItemRow parseFrom(InputStream inputStream) {
            return (ListItemRow) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ListItemRow parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (ListItemRow) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static ListItemRow parseFrom(CodedInputStream codedInputStream) {
            return (ListItemRow) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static ListItemRow parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (ListItemRow) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public static final class ListItemSection extends GeneratedMessageLite<ListItemSection, a> implements MessageLiteOrBuilder {
        public static final int COMPONENTS_FIELD_NUMBER = 1;
        /* access modifiers changed from: private */
        public static final ListItemSection DEFAULT_INSTANCE;
        private static volatile Parser<ListItemSection> PARSER;
        private Internal.ProtobufList<ListItemRow> components_ = GeneratedMessageLite.emptyProtobufList();

        public static final class a extends GeneratedMessageLite.Builder<ListItemSection, a> implements MessageLiteOrBuilder {
            public a() {
                super(ListItemSection.DEFAULT_INSTANCE);
            }
        }

        static {
            ListItemSection listItemSection = new ListItemSection();
            DEFAULT_INSTANCE = listItemSection;
            GeneratedMessageLite.registerDefaultInstance(ListItemSection.class, listItemSection);
        }

        private ListItemSection() {
        }

        /* access modifiers changed from: private */
        public void addAllComponents(Iterable<? extends ListItemRow> iterable) {
            ensureComponentsIsMutable();
            AbstractMessageLite.addAll(iterable, this.components_);
        }

        /* access modifiers changed from: private */
        public void addComponents(ListItemRow listItemRow) {
            listItemRow.getClass();
            ensureComponentsIsMutable();
            this.components_.add(listItemRow);
        }

        /* access modifiers changed from: private */
        public void clearComponents() {
            this.components_ = GeneratedMessageLite.emptyProtobufList();
        }

        private void ensureComponentsIsMutable() {
            Internal.ProtobufList<ListItemRow> protobufList = this.components_;
            if (!protobufList.isModifiable()) {
                this.components_ = GeneratedMessageLite.mutableCopy(protobufList);
            }
        }

        public static ListItemSection getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static a newBuilder() {
            return (a) DEFAULT_INSTANCE.createBuilder();
        }

        public static ListItemSection parseDelimitedFrom(InputStream inputStream) {
            return (ListItemSection) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ListItemSection parseFrom(ByteBuffer byteBuffer) {
            return (ListItemSection) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<ListItemSection> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* access modifiers changed from: private */
        public void removeComponents(int i10) {
            ensureComponentsIsMutable();
            this.components_.remove(i10);
        }

        /* access modifiers changed from: private */
        public void setComponents(int i10, ListItemRow listItemRow) {
            listItemRow.getClass();
            ensureComponentsIsMutable();
            this.components_.set(i10, listItemRow);
        }

        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            switch (x1.f23595a[methodToInvoke.ordinal()]) {
                case 1:
                    return new ListItemSection();
                case 2:
                    return new a();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"components_", ListItemRow.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<ListItemSection> parser = PARSER;
                    if (parser == null) {
                        synchronized (ListItemSection.class) {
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

        public ListItemRow getComponents(int i10) {
            return this.components_.get(i10);
        }

        public int getComponentsCount() {
            return this.components_.size();
        }

        public List<ListItemRow> getComponentsList() {
            return this.components_;
        }

        public b getComponentsOrBuilder(int i10) {
            return this.components_.get(i10);
        }

        public List<? extends b> getComponentsOrBuilderList() {
            return this.components_;
        }

        public static a newBuilder(ListItemSection listItemSection) {
            return (a) DEFAULT_INSTANCE.createBuilder(listItemSection);
        }

        public static ListItemSection parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (ListItemSection) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static ListItemSection parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (ListItemSection) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static ListItemSection parseFrom(ByteString byteString) {
            return (ListItemSection) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        /* access modifiers changed from: private */
        public void addComponents(int i10, ListItemRow listItemRow) {
            listItemRow.getClass();
            ensureComponentsIsMutable();
            this.components_.add(i10, listItemRow);
        }

        public static ListItemSection parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (ListItemSection) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static ListItemSection parseFrom(byte[] bArr) {
            return (ListItemSection) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static ListItemSection parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (ListItemSection) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static ListItemSection parseFrom(InputStream inputStream) {
            return (ListItemSection) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ListItemSection parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (ListItemSection) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static ListItemSection parseFrom(CodedInputStream codedInputStream) {
            return (ListItemSection) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static ListItemSection parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (ListItemSection) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public static final class a extends GeneratedMessageLite.Builder<Common$ThreadsListItem, a> implements MessageLiteOrBuilder {
        public a() {
            super(Common$ThreadsListItem.DEFAULT_INSTANCE);
        }
    }

    public interface b extends MessageLiteOrBuilder {
    }

    static {
        Common$ThreadsListItem common$ThreadsListItem = new Common$ThreadsListItem();
        DEFAULT_INSTANCE = common$ThreadsListItem;
        GeneratedMessageLite.registerDefaultInstance(Common$ThreadsListItem.class, common$ThreadsListItem);
    }

    private Common$ThreadsListItem() {
    }

    /* access modifiers changed from: private */
    public void clearLeadingContents() {
        this.leadingContents_ = null;
    }

    /* access modifiers changed from: private */
    public void clearLeadingTextRows() {
        this.leadingTextRows_ = null;
    }

    /* access modifiers changed from: private */
    public void clearTrailingContentsColumns() {
        this.trailingContentsColumns_ = null;
    }

    public static Common$ThreadsListItem getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* access modifiers changed from: private */
    public void mergeLeadingContents(ListItemSection listItemSection) {
        listItemSection.getClass();
        ListItemSection listItemSection2 = this.leadingContents_;
        if (listItemSection2 == null || listItemSection2 == ListItemSection.getDefaultInstance()) {
            this.leadingContents_ = listItemSection;
        } else {
            this.leadingContents_ = (ListItemSection) ((ListItemSection.a) ListItemSection.newBuilder(this.leadingContents_).mergeFrom(listItemSection)).buildPartial();
        }
    }

    /* access modifiers changed from: private */
    public void mergeLeadingTextRows(ListItemSection listItemSection) {
        listItemSection.getClass();
        ListItemSection listItemSection2 = this.leadingTextRows_;
        if (listItemSection2 == null || listItemSection2 == ListItemSection.getDefaultInstance()) {
            this.leadingTextRows_ = listItemSection;
        } else {
            this.leadingTextRows_ = (ListItemSection) ((ListItemSection.a) ListItemSection.newBuilder(this.leadingTextRows_).mergeFrom(listItemSection)).buildPartial();
        }
    }

    /* access modifiers changed from: private */
    public void mergeTrailingContentsColumns(ListItemSection listItemSection) {
        listItemSection.getClass();
        ListItemSection listItemSection2 = this.trailingContentsColumns_;
        if (listItemSection2 == null || listItemSection2 == ListItemSection.getDefaultInstance()) {
            this.trailingContentsColumns_ = listItemSection;
        } else {
            this.trailingContentsColumns_ = (ListItemSection) ((ListItemSection.a) ListItemSection.newBuilder(this.trailingContentsColumns_).mergeFrom(listItemSection)).buildPartial();
        }
    }

    public static a newBuilder() {
        return (a) DEFAULT_INSTANCE.createBuilder();
    }

    public static Common$ThreadsListItem parseDelimitedFrom(InputStream inputStream) {
        return (Common$ThreadsListItem) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Common$ThreadsListItem parseFrom(ByteBuffer byteBuffer) {
        return (Common$ThreadsListItem) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<Common$ThreadsListItem> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* access modifiers changed from: private */
    public void setLeadingContents(ListItemSection listItemSection) {
        listItemSection.getClass();
        this.leadingContents_ = listItemSection;
    }

    /* access modifiers changed from: private */
    public void setLeadingTextRows(ListItemSection listItemSection) {
        listItemSection.getClass();
        this.leadingTextRows_ = listItemSection;
    }

    /* access modifiers changed from: private */
    public void setTrailingContentsColumns(ListItemSection listItemSection) {
        listItemSection.getClass();
        this.trailingContentsColumns_ = listItemSection;
    }

    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (x1.f23595a[methodToInvoke.ordinal()]) {
            case 1:
                return new Common$ThreadsListItem();
            case 2:
                return new a();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\t\u0002\t\u0003\t", new Object[]{"leadingContents_", "leadingTextRows_", "trailingContentsColumns_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<Common$ThreadsListItem> parser = PARSER;
                if (parser == null) {
                    synchronized (Common$ThreadsListItem.class) {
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

    public ListItemSection getLeadingContents() {
        ListItemSection listItemSection = this.leadingContents_;
        return listItemSection == null ? ListItemSection.getDefaultInstance() : listItemSection;
    }

    public ListItemSection getLeadingTextRows() {
        ListItemSection listItemSection = this.leadingTextRows_;
        return listItemSection == null ? ListItemSection.getDefaultInstance() : listItemSection;
    }

    public ListItemSection getTrailingContentsColumns() {
        ListItemSection listItemSection = this.trailingContentsColumns_;
        return listItemSection == null ? ListItemSection.getDefaultInstance() : listItemSection;
    }

    public boolean hasLeadingContents() {
        return this.leadingContents_ != null;
    }

    public boolean hasLeadingTextRows() {
        return this.leadingTextRows_ != null;
    }

    public boolean hasTrailingContentsColumns() {
        return this.trailingContentsColumns_ != null;
    }

    public static a newBuilder(Common$ThreadsListItem common$ThreadsListItem) {
        return (a) DEFAULT_INSTANCE.createBuilder(common$ThreadsListItem);
    }

    public static Common$ThreadsListItem parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (Common$ThreadsListItem) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static Common$ThreadsListItem parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return (Common$ThreadsListItem) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static Common$ThreadsListItem parseFrom(ByteString byteString) {
        return (Common$ThreadsListItem) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static Common$ThreadsListItem parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return (Common$ThreadsListItem) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static Common$ThreadsListItem parseFrom(byte[] bArr) {
        return (Common$ThreadsListItem) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static Common$ThreadsListItem parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
        return (Common$ThreadsListItem) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static Common$ThreadsListItem parseFrom(InputStream inputStream) {
        return (Common$ThreadsListItem) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Common$ThreadsListItem parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (Common$ThreadsListItem) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static Common$ThreadsListItem parseFrom(CodedInputStream codedInputStream) {
        return (Common$ThreadsListItem) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static Common$ThreadsListItem parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (Common$ThreadsListItem) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
