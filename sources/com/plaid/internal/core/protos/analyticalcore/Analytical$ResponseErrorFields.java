package com.plaid.internal.core.protos.analyticalcore;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class Analytical$ResponseErrorFields extends GeneratedMessageLite<Analytical$ResponseErrorFields, a> implements MessageLiteOrBuilder {
    /* access modifiers changed from: private */
    public static final Analytical$ResponseErrorFields DEFAULT_INSTANCE;
    public static final int HTTP_STATUS_CODE_FIELD_NUMBER = 4;
    private static volatile Parser<Analytical$ResponseErrorFields> PARSER = null;
    public static final int PLAID_ERROR_CODE_FIELD_NUMBER = 1;
    public static final int PLAID_ERROR_MESSAGE_FIELD_NUMBER = 2;
    public static final int PLAID_ERROR_TYPE_FIELD_NUMBER = 3;
    private int httpStatusCode_;
    private String plaidErrorCode_ = "";
    private String plaidErrorMessage_ = "";
    private String plaidErrorType_ = "";

    public static final class a extends GeneratedMessageLite.Builder<Analytical$ResponseErrorFields, a> implements MessageLiteOrBuilder {
        public a() {
            super(Analytical$ResponseErrorFields.DEFAULT_INSTANCE);
        }
    }

    static {
        Analytical$ResponseErrorFields analytical$ResponseErrorFields = new Analytical$ResponseErrorFields();
        DEFAULT_INSTANCE = analytical$ResponseErrorFields;
        GeneratedMessageLite.registerDefaultInstance(Analytical$ResponseErrorFields.class, analytical$ResponseErrorFields);
    }

    private Analytical$ResponseErrorFields() {
    }

    /* access modifiers changed from: private */
    public void clearHttpStatusCode() {
        this.httpStatusCode_ = 0;
    }

    /* access modifiers changed from: private */
    public void clearPlaidErrorCode() {
        this.plaidErrorCode_ = getDefaultInstance().getPlaidErrorCode();
    }

    /* access modifiers changed from: private */
    public void clearPlaidErrorMessage() {
        this.plaidErrorMessage_ = getDefaultInstance().getPlaidErrorMessage();
    }

    /* access modifiers changed from: private */
    public void clearPlaidErrorType() {
        this.plaidErrorType_ = getDefaultInstance().getPlaidErrorType();
    }

    public static Analytical$ResponseErrorFields getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static a newBuilder() {
        return (a) DEFAULT_INSTANCE.createBuilder();
    }

    public static Analytical$ResponseErrorFields parseDelimitedFrom(InputStream inputStream) {
        return (Analytical$ResponseErrorFields) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Analytical$ResponseErrorFields parseFrom(ByteBuffer byteBuffer) {
        return (Analytical$ResponseErrorFields) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<Analytical$ResponseErrorFields> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* access modifiers changed from: private */
    public void setHttpStatusCode(int i10) {
        this.httpStatusCode_ = i10;
    }

    /* access modifiers changed from: private */
    public void setPlaidErrorCode(String str) {
        str.getClass();
        this.plaidErrorCode_ = str;
    }

    /* access modifiers changed from: private */
    public void setPlaidErrorCodeBytes(ByteString byteString) {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.plaidErrorCode_ = byteString.toStringUtf8();
    }

    /* access modifiers changed from: private */
    public void setPlaidErrorMessage(String str) {
        str.getClass();
        this.plaidErrorMessage_ = str;
    }

    /* access modifiers changed from: private */
    public void setPlaidErrorMessageBytes(ByteString byteString) {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.plaidErrorMessage_ = byteString.toStringUtf8();
    }

    /* access modifiers changed from: private */
    public void setPlaidErrorType(String str) {
        str.getClass();
        this.plaidErrorType_ = str;
    }

    /* access modifiers changed from: private */
    public void setPlaidErrorTypeBytes(ByteString byteString) {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.plaidErrorType_ = byteString.toStringUtf8();
    }

    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (com.plaid.internal.a.f21447a[methodToInvoke.ordinal()]) {
            case 1:
                return new Analytical$ResponseErrorFields();
            case 2:
                return new a();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003Ȉ\u0004\u0004", new Object[]{"plaidErrorCode_", "plaidErrorMessage_", "plaidErrorType_", "httpStatusCode_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<Analytical$ResponseErrorFields> parser = PARSER;
                if (parser == null) {
                    synchronized (Analytical$ResponseErrorFields.class) {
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

    public int getHttpStatusCode() {
        return this.httpStatusCode_;
    }

    public String getPlaidErrorCode() {
        return this.plaidErrorCode_;
    }

    public ByteString getPlaidErrorCodeBytes() {
        return ByteString.copyFromUtf8(this.plaidErrorCode_);
    }

    public String getPlaidErrorMessage() {
        return this.plaidErrorMessage_;
    }

    public ByteString getPlaidErrorMessageBytes() {
        return ByteString.copyFromUtf8(this.plaidErrorMessage_);
    }

    public String getPlaidErrorType() {
        return this.plaidErrorType_;
    }

    public ByteString getPlaidErrorTypeBytes() {
        return ByteString.copyFromUtf8(this.plaidErrorType_);
    }

    public static a newBuilder(Analytical$ResponseErrorFields analytical$ResponseErrorFields) {
        return (a) DEFAULT_INSTANCE.createBuilder(analytical$ResponseErrorFields);
    }

    public static Analytical$ResponseErrorFields parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (Analytical$ResponseErrorFields) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static Analytical$ResponseErrorFields parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return (Analytical$ResponseErrorFields) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static Analytical$ResponseErrorFields parseFrom(ByteString byteString) {
        return (Analytical$ResponseErrorFields) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static Analytical$ResponseErrorFields parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return (Analytical$ResponseErrorFields) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static Analytical$ResponseErrorFields parseFrom(byte[] bArr) {
        return (Analytical$ResponseErrorFields) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static Analytical$ResponseErrorFields parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
        return (Analytical$ResponseErrorFields) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static Analytical$ResponseErrorFields parseFrom(InputStream inputStream) {
        return (Analytical$ResponseErrorFields) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Analytical$ResponseErrorFields parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (Analytical$ResponseErrorFields) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static Analytical$ResponseErrorFields parseFrom(CodedInputStream codedInputStream) {
        return (Analytical$ResponseErrorFields) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static Analytical$ResponseErrorFields parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (Analytical$ResponseErrorFields) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
