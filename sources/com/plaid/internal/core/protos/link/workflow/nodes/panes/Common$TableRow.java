package com.plaid.internal.core.protos.link.workflow.nodes.panes;

import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Parser;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$LocalizedString;
import com.plaid.internal.p2;
import com.plaid.internal.q2;
import com.plaid.internal.x1;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class Common$TableRow extends GeneratedMessageLite<Common$TableRow, a> implements p2 {
    /* access modifiers changed from: private */
    public static final Common$TableRow DEFAULT_INSTANCE;
    public static final int LABEL_FIELD_NUMBER = 1;
    private static volatile Parser<Common$TableRow> PARSER = null;
    public static final int STYLE_FIELD_NUMBER = 3;
    public static final int VALUE_FIELD_NUMBER = 2;
    private Common$LocalizedString label_;
    private int style_;
    private Common$LocalizedString value_;

    public static final class a extends GeneratedMessageLite.Builder<Common$TableRow, a> implements p2 {
        public a() {
            super(Common$TableRow.DEFAULT_INSTANCE);
        }
    }

    static {
        Common$TableRow common$TableRow = new Common$TableRow();
        DEFAULT_INSTANCE = common$TableRow;
        GeneratedMessageLite.registerDefaultInstance(Common$TableRow.class, common$TableRow);
    }

    private Common$TableRow() {
    }

    /* access modifiers changed from: private */
    public void clearLabel() {
        this.label_ = null;
    }

    /* access modifiers changed from: private */
    public void clearStyle() {
        this.style_ = 0;
    }

    /* access modifiers changed from: private */
    public void clearValue() {
        this.value_ = null;
    }

    public static Common$TableRow getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* access modifiers changed from: private */
    public void mergeLabel(Common$LocalizedString common$LocalizedString) {
        common$LocalizedString.getClass();
        Common$LocalizedString common$LocalizedString2 = this.label_;
        if (common$LocalizedString2 == null || common$LocalizedString2 == Common$LocalizedString.getDefaultInstance()) {
            this.label_ = common$LocalizedString;
        } else {
            this.label_ = (Common$LocalizedString) ((Common$LocalizedString.a) Common$LocalizedString.newBuilder(this.label_).mergeFrom(common$LocalizedString)).buildPartial();
        }
    }

    /* access modifiers changed from: private */
    public void mergeValue(Common$LocalizedString common$LocalizedString) {
        common$LocalizedString.getClass();
        Common$LocalizedString common$LocalizedString2 = this.value_;
        if (common$LocalizedString2 == null || common$LocalizedString2 == Common$LocalizedString.getDefaultInstance()) {
            this.value_ = common$LocalizedString;
        } else {
            this.value_ = (Common$LocalizedString) ((Common$LocalizedString.a) Common$LocalizedString.newBuilder(this.value_).mergeFrom(common$LocalizedString)).buildPartial();
        }
    }

    public static a newBuilder() {
        return (a) DEFAULT_INSTANCE.createBuilder();
    }

    public static Common$TableRow parseDelimitedFrom(InputStream inputStream) {
        return (Common$TableRow) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Common$TableRow parseFrom(ByteBuffer byteBuffer) {
        return (Common$TableRow) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<Common$TableRow> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* access modifiers changed from: private */
    public void setLabel(Common$LocalizedString common$LocalizedString) {
        common$LocalizedString.getClass();
        this.label_ = common$LocalizedString;
    }

    /* access modifiers changed from: private */
    public void setStyle(q2 q2Var) {
        this.style_ = q2Var.getNumber();
    }

    /* access modifiers changed from: private */
    public void setStyleValue(int i10) {
        this.style_ = i10;
    }

    /* access modifiers changed from: private */
    public void setValue(Common$LocalizedString common$LocalizedString) {
        common$LocalizedString.getClass();
        this.value_ = common$LocalizedString;
    }

    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (x1.f23595a[methodToInvoke.ordinal()]) {
            case 1:
                return new Common$TableRow();
            case 2:
                return new a();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\t\u0002\t\u0003\f", new Object[]{"label_", "value_", "style_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<Common$TableRow> parser = PARSER;
                if (parser == null) {
                    synchronized (Common$TableRow.class) {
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

    public Common$LocalizedString getLabel() {
        Common$LocalizedString common$LocalizedString = this.label_;
        return common$LocalizedString == null ? Common$LocalizedString.getDefaultInstance() : common$LocalizedString;
    }

    public q2 getStyle() {
        q2 forNumber = q2.forNumber(this.style_);
        if (forNumber == null) {
            return q2.UNRECOGNIZED;
        }
        return forNumber;
    }

    public int getStyleValue() {
        return this.style_;
    }

    public Common$LocalizedString getValue() {
        Common$LocalizedString common$LocalizedString = this.value_;
        return common$LocalizedString == null ? Common$LocalizedString.getDefaultInstance() : common$LocalizedString;
    }

    public boolean hasLabel() {
        return this.label_ != null;
    }

    public boolean hasValue() {
        return this.value_ != null;
    }

    public static a newBuilder(Common$TableRow common$TableRow) {
        return (a) DEFAULT_INSTANCE.createBuilder(common$TableRow);
    }

    public static Common$TableRow parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (Common$TableRow) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static Common$TableRow parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return (Common$TableRow) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static Common$TableRow parseFrom(ByteString byteString) {
        return (Common$TableRow) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static Common$TableRow parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return (Common$TableRow) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static Common$TableRow parseFrom(byte[] bArr) {
        return (Common$TableRow) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static Common$TableRow parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
        return (Common$TableRow) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static Common$TableRow parseFrom(InputStream inputStream) {
        return (Common$TableRow) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Common$TableRow parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (Common$TableRow) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static Common$TableRow parseFrom(CodedInputStream codedInputStream) {
        return (Common$TableRow) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static Common$TableRow parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (Common$TableRow) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
