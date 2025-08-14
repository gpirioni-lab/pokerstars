package com.plaid.internal.core.protos.link.workflow.nodes.panes;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.Parser;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$AttributedLocalizedString;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$ButtonContent;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$Modal;
import com.plaid.internal.r2;
import com.plaid.internal.x1;
import com.plaid.internal.z1;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

public final class Common$TabularListRow extends GeneratedMessageLite<Common$TabularListRow, a> implements r2 {
    public static final int BUTTON_FIELD_NUMBER = 3;
    public static final int BUTTON_MODAL_FIELD_NUMBER = 4;
    /* access modifiers changed from: private */
    public static final Common$TabularListRow DEFAULT_INSTANCE;
    public static final int LABEL_FIELD_NUMBER = 1;
    private static volatile Parser<Common$TabularListRow> PARSER = null;
    public static final int VALUES_FIELD_NUMBER = 2;
    private Common$Modal buttonModal_;
    private Common$ButtonContent button_;
    private Common$AttributedLocalizedString label_;
    private Internal.ProtobufList<Common$AttributedLocalizedString> values_ = GeneratedMessageLite.emptyProtobufList();

    public static final class a extends GeneratedMessageLite.Builder<Common$TabularListRow, a> implements r2 {
        public a() {
            super(Common$TabularListRow.DEFAULT_INSTANCE);
        }
    }

    static {
        Common$TabularListRow common$TabularListRow = new Common$TabularListRow();
        DEFAULT_INSTANCE = common$TabularListRow;
        GeneratedMessageLite.registerDefaultInstance(Common$TabularListRow.class, common$TabularListRow);
    }

    private Common$TabularListRow() {
    }

    /* access modifiers changed from: private */
    public void addAllValues(Iterable<? extends Common$AttributedLocalizedString> iterable) {
        ensureValuesIsMutable();
        AbstractMessageLite.addAll(iterable, this.values_);
    }

    /* access modifiers changed from: private */
    public void addValues(Common$AttributedLocalizedString common$AttributedLocalizedString) {
        common$AttributedLocalizedString.getClass();
        ensureValuesIsMutable();
        this.values_.add(common$AttributedLocalizedString);
    }

    /* access modifiers changed from: private */
    public void clearButton() {
        this.button_ = null;
    }

    /* access modifiers changed from: private */
    public void clearButtonModal() {
        this.buttonModal_ = null;
    }

    /* access modifiers changed from: private */
    public void clearLabel() {
        this.label_ = null;
    }

    /* access modifiers changed from: private */
    public void clearValues() {
        this.values_ = GeneratedMessageLite.emptyProtobufList();
    }

    private void ensureValuesIsMutable() {
        Internal.ProtobufList<Common$AttributedLocalizedString> protobufList = this.values_;
        if (!protobufList.isModifiable()) {
            this.values_ = GeneratedMessageLite.mutableCopy(protobufList);
        }
    }

    public static Common$TabularListRow getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* access modifiers changed from: private */
    public void mergeButton(Common$ButtonContent common$ButtonContent) {
        common$ButtonContent.getClass();
        Common$ButtonContent common$ButtonContent2 = this.button_;
        if (common$ButtonContent2 == null || common$ButtonContent2 == Common$ButtonContent.getDefaultInstance()) {
            this.button_ = common$ButtonContent;
        } else {
            this.button_ = (Common$ButtonContent) ((Common$ButtonContent.a) Common$ButtonContent.newBuilder(this.button_).mergeFrom(common$ButtonContent)).buildPartial();
        }
    }

    /* access modifiers changed from: private */
    public void mergeButtonModal(Common$Modal common$Modal) {
        common$Modal.getClass();
        Common$Modal common$Modal2 = this.buttonModal_;
        if (common$Modal2 == null || common$Modal2 == Common$Modal.getDefaultInstance()) {
            this.buttonModal_ = common$Modal;
        } else {
            this.buttonModal_ = (Common$Modal) ((Common$Modal.a) Common$Modal.newBuilder(this.buttonModal_).mergeFrom(common$Modal)).buildPartial();
        }
    }

    /* access modifiers changed from: private */
    public void mergeLabel(Common$AttributedLocalizedString common$AttributedLocalizedString) {
        common$AttributedLocalizedString.getClass();
        Common$AttributedLocalizedString common$AttributedLocalizedString2 = this.label_;
        if (common$AttributedLocalizedString2 == null || common$AttributedLocalizedString2 == Common$AttributedLocalizedString.getDefaultInstance()) {
            this.label_ = common$AttributedLocalizedString;
        } else {
            this.label_ = (Common$AttributedLocalizedString) ((Common$AttributedLocalizedString.b) Common$AttributedLocalizedString.newBuilder(this.label_).mergeFrom(common$AttributedLocalizedString)).buildPartial();
        }
    }

    public static a newBuilder() {
        return (a) DEFAULT_INSTANCE.createBuilder();
    }

    public static Common$TabularListRow parseDelimitedFrom(InputStream inputStream) {
        return (Common$TabularListRow) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Common$TabularListRow parseFrom(ByteBuffer byteBuffer) {
        return (Common$TabularListRow) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<Common$TabularListRow> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* access modifiers changed from: private */
    public void removeValues(int i10) {
        ensureValuesIsMutable();
        this.values_.remove(i10);
    }

    /* access modifiers changed from: private */
    public void setButton(Common$ButtonContent common$ButtonContent) {
        common$ButtonContent.getClass();
        this.button_ = common$ButtonContent;
    }

    /* access modifiers changed from: private */
    public void setButtonModal(Common$Modal common$Modal) {
        common$Modal.getClass();
        this.buttonModal_ = common$Modal;
    }

    /* access modifiers changed from: private */
    public void setLabel(Common$AttributedLocalizedString common$AttributedLocalizedString) {
        common$AttributedLocalizedString.getClass();
        this.label_ = common$AttributedLocalizedString;
    }

    /* access modifiers changed from: private */
    public void setValues(int i10, Common$AttributedLocalizedString common$AttributedLocalizedString) {
        common$AttributedLocalizedString.getClass();
        ensureValuesIsMutable();
        this.values_.set(i10, common$AttributedLocalizedString);
    }

    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (x1.f23595a[methodToInvoke.ordinal()]) {
            case 1:
                return new Common$TabularListRow();
            case 2:
                return new a();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0001\u0000\u0001\t\u0002\u001b\u0003\t\u0004\t", new Object[]{"label_", "values_", Common$AttributedLocalizedString.class, "button_", "buttonModal_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<Common$TabularListRow> parser = PARSER;
                if (parser == null) {
                    synchronized (Common$TabularListRow.class) {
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

    public Common$ButtonContent getButton() {
        Common$ButtonContent common$ButtonContent = this.button_;
        return common$ButtonContent == null ? Common$ButtonContent.getDefaultInstance() : common$ButtonContent;
    }

    public Common$Modal getButtonModal() {
        Common$Modal common$Modal = this.buttonModal_;
        return common$Modal == null ? Common$Modal.getDefaultInstance() : common$Modal;
    }

    public Common$AttributedLocalizedString getLabel() {
        Common$AttributedLocalizedString common$AttributedLocalizedString = this.label_;
        return common$AttributedLocalizedString == null ? Common$AttributedLocalizedString.getDefaultInstance() : common$AttributedLocalizedString;
    }

    public Common$AttributedLocalizedString getValues(int i10) {
        return this.values_.get(i10);
    }

    public int getValuesCount() {
        return this.values_.size();
    }

    public List<Common$AttributedLocalizedString> getValuesList() {
        return this.values_;
    }

    public z1 getValuesOrBuilder(int i10) {
        return this.values_.get(i10);
    }

    public List<? extends z1> getValuesOrBuilderList() {
        return this.values_;
    }

    public boolean hasButton() {
        return this.button_ != null;
    }

    public boolean hasButtonModal() {
        return this.buttonModal_ != null;
    }

    public boolean hasLabel() {
        return this.label_ != null;
    }

    public static a newBuilder(Common$TabularListRow common$TabularListRow) {
        return (a) DEFAULT_INSTANCE.createBuilder(common$TabularListRow);
    }

    public static Common$TabularListRow parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (Common$TabularListRow) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static Common$TabularListRow parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return (Common$TabularListRow) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static Common$TabularListRow parseFrom(ByteString byteString) {
        return (Common$TabularListRow) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    /* access modifiers changed from: private */
    public void addValues(int i10, Common$AttributedLocalizedString common$AttributedLocalizedString) {
        common$AttributedLocalizedString.getClass();
        ensureValuesIsMutable();
        this.values_.add(i10, common$AttributedLocalizedString);
    }

    public static Common$TabularListRow parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return (Common$TabularListRow) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static Common$TabularListRow parseFrom(byte[] bArr) {
        return (Common$TabularListRow) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static Common$TabularListRow parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
        return (Common$TabularListRow) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static Common$TabularListRow parseFrom(InputStream inputStream) {
        return (Common$TabularListRow) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Common$TabularListRow parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (Common$TabularListRow) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static Common$TabularListRow parseFrom(CodedInputStream codedInputStream) {
        return (Common$TabularListRow) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static Common$TabularListRow parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (Common$TabularListRow) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
