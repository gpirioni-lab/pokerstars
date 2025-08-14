package com.plaid.internal.core.protos.link.api;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;
import com.plaid.internal.v1;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class Channel$LinkChannelFetchRequest extends GeneratedMessageLite<Channel$LinkChannelFetchRequest, a> implements MessageLiteOrBuilder {
    public static final int CHANNEL_ID_FIELD_NUMBER = 1;
    public static final int CHANNEL_SECRET_FIELD_NUMBER = 2;
    /* access modifiers changed from: private */
    public static final Channel$LinkChannelFetchRequest DEFAULT_INSTANCE;
    private static volatile Parser<Channel$LinkChannelFetchRequest> PARSER = null;
    public static final int PREVIOUS_FETCH_ID_FIELD_NUMBER = 3;
    public static final int WEBVIEW_FALLBACK_ID_FIELD_NUMBER = 4;
    private String channelId_ = "";
    private String channelSecret_ = "";
    private String previousFetchId_ = "";
    private String webviewFallbackId_ = "";

    public static final class a extends GeneratedMessageLite.Builder<Channel$LinkChannelFetchRequest, a> implements MessageLiteOrBuilder {
        public a() {
            super(Channel$LinkChannelFetchRequest.DEFAULT_INSTANCE);
        }

        public a a(String str) {
            copyOnWrite();
            ((Channel$LinkChannelFetchRequest) this.instance).setChannelId(str);
            return this;
        }

        public a b(String str) {
            copyOnWrite();
            ((Channel$LinkChannelFetchRequest) this.instance).setChannelSecret(str);
            return this;
        }

        public a c(String str) {
            copyOnWrite();
            ((Channel$LinkChannelFetchRequest) this.instance).setPreviousFetchId(str);
            return this;
        }
    }

    static {
        Channel$LinkChannelFetchRequest channel$LinkChannelFetchRequest = new Channel$LinkChannelFetchRequest();
        DEFAULT_INSTANCE = channel$LinkChannelFetchRequest;
        GeneratedMessageLite.registerDefaultInstance(Channel$LinkChannelFetchRequest.class, channel$LinkChannelFetchRequest);
    }

    private Channel$LinkChannelFetchRequest() {
    }

    /* access modifiers changed from: private */
    public void clearChannelId() {
        this.channelId_ = getDefaultInstance().getChannelId();
    }

    /* access modifiers changed from: private */
    public void clearChannelSecret() {
        this.channelSecret_ = getDefaultInstance().getChannelSecret();
    }

    /* access modifiers changed from: private */
    public void clearPreviousFetchId() {
        this.previousFetchId_ = getDefaultInstance().getPreviousFetchId();
    }

    /* access modifiers changed from: private */
    public void clearWebviewFallbackId() {
        this.webviewFallbackId_ = getDefaultInstance().getWebviewFallbackId();
    }

    public static Channel$LinkChannelFetchRequest getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static a newBuilder() {
        return (a) DEFAULT_INSTANCE.createBuilder();
    }

    public static Channel$LinkChannelFetchRequest parseDelimitedFrom(InputStream inputStream) {
        return (Channel$LinkChannelFetchRequest) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Channel$LinkChannelFetchRequest parseFrom(ByteBuffer byteBuffer) {
        return (Channel$LinkChannelFetchRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<Channel$LinkChannelFetchRequest> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* access modifiers changed from: private */
    public void setChannelId(String str) {
        str.getClass();
        this.channelId_ = str;
    }

    /* access modifiers changed from: private */
    public void setChannelIdBytes(ByteString byteString) {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.channelId_ = byteString.toStringUtf8();
    }

    /* access modifiers changed from: private */
    public void setChannelSecret(String str) {
        str.getClass();
        this.channelSecret_ = str;
    }

    /* access modifiers changed from: private */
    public void setChannelSecretBytes(ByteString byteString) {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.channelSecret_ = byteString.toStringUtf8();
    }

    /* access modifiers changed from: private */
    public void setPreviousFetchId(String str) {
        str.getClass();
        this.previousFetchId_ = str;
    }

    /* access modifiers changed from: private */
    public void setPreviousFetchIdBytes(ByteString byteString) {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.previousFetchId_ = byteString.toStringUtf8();
    }

    /* access modifiers changed from: private */
    public void setWebviewFallbackId(String str) {
        str.getClass();
        this.webviewFallbackId_ = str;
    }

    /* access modifiers changed from: private */
    public void setWebviewFallbackIdBytes(ByteString byteString) {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.webviewFallbackId_ = byteString.toStringUtf8();
    }

    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (v1.f23416a[methodToInvoke.ordinal()]) {
            case 1:
                return new Channel$LinkChannelFetchRequest();
            case 2:
                return new a();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003Ȉ\u0004Ȉ", new Object[]{"channelId_", "channelSecret_", "previousFetchId_", "webviewFallbackId_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<Channel$LinkChannelFetchRequest> parser = PARSER;
                if (parser == null) {
                    synchronized (Channel$LinkChannelFetchRequest.class) {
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

    public String getChannelId() {
        return this.channelId_;
    }

    public ByteString getChannelIdBytes() {
        return ByteString.copyFromUtf8(this.channelId_);
    }

    public String getChannelSecret() {
        return this.channelSecret_;
    }

    public ByteString getChannelSecretBytes() {
        return ByteString.copyFromUtf8(this.channelSecret_);
    }

    public String getPreviousFetchId() {
        return this.previousFetchId_;
    }

    public ByteString getPreviousFetchIdBytes() {
        return ByteString.copyFromUtf8(this.previousFetchId_);
    }

    public String getWebviewFallbackId() {
        return this.webviewFallbackId_;
    }

    public ByteString getWebviewFallbackIdBytes() {
        return ByteString.copyFromUtf8(this.webviewFallbackId_);
    }

    public static a newBuilder(Channel$LinkChannelFetchRequest channel$LinkChannelFetchRequest) {
        return (a) DEFAULT_INSTANCE.createBuilder(channel$LinkChannelFetchRequest);
    }

    public static Channel$LinkChannelFetchRequest parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (Channel$LinkChannelFetchRequest) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static Channel$LinkChannelFetchRequest parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return (Channel$LinkChannelFetchRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static Channel$LinkChannelFetchRequest parseFrom(ByteString byteString) {
        return (Channel$LinkChannelFetchRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static Channel$LinkChannelFetchRequest parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return (Channel$LinkChannelFetchRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static Channel$LinkChannelFetchRequest parseFrom(byte[] bArr) {
        return (Channel$LinkChannelFetchRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static Channel$LinkChannelFetchRequest parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
        return (Channel$LinkChannelFetchRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static Channel$LinkChannelFetchRequest parseFrom(InputStream inputStream) {
        return (Channel$LinkChannelFetchRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Channel$LinkChannelFetchRequest parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (Channel$LinkChannelFetchRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static Channel$LinkChannelFetchRequest parseFrom(CodedInputStream codedInputStream) {
        return (Channel$LinkChannelFetchRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static Channel$LinkChannelFetchRequest parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (Channel$LinkChannelFetchRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
