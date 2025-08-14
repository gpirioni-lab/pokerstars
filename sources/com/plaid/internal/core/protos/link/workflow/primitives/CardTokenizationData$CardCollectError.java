package com.plaid.internal.core.protos.link.workflow.primitives;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;
import com.plaid.internal.l1;
import com.plaid.internal.m1;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class CardTokenizationData$CardCollectError extends GeneratedMessageLite<CardTokenizationData$CardCollectError, a> implements MessageLiteOrBuilder {
    /* access modifiers changed from: private */
    public static final CardTokenizationData$CardCollectError DEFAULT_INSTANCE;
    public static final int ERROR_MESSAGE_FIELD_NUMBER = 2;
    private static volatile Parser<CardTokenizationData$CardCollectError> PARSER = null;
    public static final int TYPE_FIELD_NUMBER = 1;
    private String errorMessage_ = "";
    private int type_;

    public static final class a extends GeneratedMessageLite.Builder<CardTokenizationData$CardCollectError, a> implements MessageLiteOrBuilder {
        public a() {
            super(CardTokenizationData$CardCollectError.DEFAULT_INSTANCE);
        }
    }

    static {
        CardTokenizationData$CardCollectError cardTokenizationData$CardCollectError = new CardTokenizationData$CardCollectError();
        DEFAULT_INSTANCE = cardTokenizationData$CardCollectError;
        GeneratedMessageLite.registerDefaultInstance(CardTokenizationData$CardCollectError.class, cardTokenizationData$CardCollectError);
    }

    private CardTokenizationData$CardCollectError() {
    }

    /* access modifiers changed from: private */
    public void clearErrorMessage() {
        this.errorMessage_ = getDefaultInstance().getErrorMessage();
    }

    /* access modifiers changed from: private */
    public void clearType() {
        this.type_ = 0;
    }

    public static CardTokenizationData$CardCollectError getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static a newBuilder() {
        return (a) DEFAULT_INSTANCE.createBuilder();
    }

    public static CardTokenizationData$CardCollectError parseDelimitedFrom(InputStream inputStream) {
        return (CardTokenizationData$CardCollectError) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static CardTokenizationData$CardCollectError parseFrom(ByteBuffer byteBuffer) {
        return (CardTokenizationData$CardCollectError) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<CardTokenizationData$CardCollectError> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* access modifiers changed from: private */
    public void setErrorMessage(String str) {
        str.getClass();
        this.errorMessage_ = str;
    }

    /* access modifiers changed from: private */
    public void setErrorMessageBytes(ByteString byteString) {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.errorMessage_ = byteString.toStringUtf8();
    }

    /* access modifiers changed from: private */
    public void setType(m1 m1Var) {
        this.type_ = m1Var.getNumber();
    }

    /* access modifiers changed from: private */
    public void setTypeValue(int i10) {
        this.type_ = i10;
    }

    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (l1.f22657a[methodToInvoke.ordinal()]) {
            case 1:
                return new CardTokenizationData$CardCollectError();
            case 2:
                return new a();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\f\u0002Ȉ", new Object[]{"type_", "errorMessage_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<CardTokenizationData$CardCollectError> parser = PARSER;
                if (parser == null) {
                    synchronized (CardTokenizationData$CardCollectError.class) {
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

    public String getErrorMessage() {
        return this.errorMessage_;
    }

    public ByteString getErrorMessageBytes() {
        return ByteString.copyFromUtf8(this.errorMessage_);
    }

    public m1 getType() {
        m1 forNumber = m1.forNumber(this.type_);
        if (forNumber == null) {
            return m1.UNRECOGNIZED;
        }
        return forNumber;
    }

    public int getTypeValue() {
        return this.type_;
    }

    public static a newBuilder(CardTokenizationData$CardCollectError cardTokenizationData$CardCollectError) {
        return (a) DEFAULT_INSTANCE.createBuilder(cardTokenizationData$CardCollectError);
    }

    public static CardTokenizationData$CardCollectError parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (CardTokenizationData$CardCollectError) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static CardTokenizationData$CardCollectError parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return (CardTokenizationData$CardCollectError) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static CardTokenizationData$CardCollectError parseFrom(ByteString byteString) {
        return (CardTokenizationData$CardCollectError) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static CardTokenizationData$CardCollectError parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return (CardTokenizationData$CardCollectError) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static CardTokenizationData$CardCollectError parseFrom(byte[] bArr) {
        return (CardTokenizationData$CardCollectError) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static CardTokenizationData$CardCollectError parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
        return (CardTokenizationData$CardCollectError) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static CardTokenizationData$CardCollectError parseFrom(InputStream inputStream) {
        return (CardTokenizationData$CardCollectError) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static CardTokenizationData$CardCollectError parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (CardTokenizationData$CardCollectError) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static CardTokenizationData$CardCollectError parseFrom(CodedInputStream codedInputStream) {
        return (CardTokenizationData$CardCollectError) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static CardTokenizationData$CardCollectError parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (CardTokenizationData$CardCollectError) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
