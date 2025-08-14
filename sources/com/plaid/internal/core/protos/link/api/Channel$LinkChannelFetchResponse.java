package com.plaid.internal.core.protos.link.api;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;
import com.plaid.internal.core.protos.link.channel.Channel$Message;
import com.plaid.internal.v1;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

public final class Channel$LinkChannelFetchResponse extends GeneratedMessageLite<Channel$LinkChannelFetchResponse, a> implements MessageLiteOrBuilder {
    /* access modifiers changed from: private */
    public static final Channel$LinkChannelFetchResponse DEFAULT_INSTANCE;
    public static final int FETCH_ID_FIELD_NUMBER = 3;
    public static final int MESSAGES_FIELD_NUMBER = 2;
    private static volatile Parser<Channel$LinkChannelFetchResponse> PARSER = null;
    public static final int REQUEST_ID_FIELD_NUMBER = 1;
    private String fetchId_ = "";
    private Internal.ProtobufList<Channel$Message> messages_ = GeneratedMessageLite.emptyProtobufList();
    private String requestId_ = "";

    public static final class a extends GeneratedMessageLite.Builder<Channel$LinkChannelFetchResponse, a> implements MessageLiteOrBuilder {
        public a() {
            super(Channel$LinkChannelFetchResponse.DEFAULT_INSTANCE);
        }
    }

    static {
        Channel$LinkChannelFetchResponse channel$LinkChannelFetchResponse = new Channel$LinkChannelFetchResponse();
        DEFAULT_INSTANCE = channel$LinkChannelFetchResponse;
        GeneratedMessageLite.registerDefaultInstance(Channel$LinkChannelFetchResponse.class, channel$LinkChannelFetchResponse);
    }

    private Channel$LinkChannelFetchResponse() {
    }

    /* access modifiers changed from: private */
    public void addAllMessages(Iterable<? extends Channel$Message> iterable) {
        ensureMessagesIsMutable();
        AbstractMessageLite.addAll(iterable, this.messages_);
    }

    /* access modifiers changed from: private */
    public void addMessages(Channel$Message channel$Message) {
        channel$Message.getClass();
        ensureMessagesIsMutable();
        this.messages_.add(channel$Message);
    }

    /* access modifiers changed from: private */
    public void clearFetchId() {
        this.fetchId_ = getDefaultInstance().getFetchId();
    }

    /* access modifiers changed from: private */
    public void clearMessages() {
        this.messages_ = GeneratedMessageLite.emptyProtobufList();
    }

    /* access modifiers changed from: private */
    public void clearRequestId() {
        this.requestId_ = getDefaultInstance().getRequestId();
    }

    private void ensureMessagesIsMutable() {
        Internal.ProtobufList<Channel$Message> protobufList = this.messages_;
        if (!protobufList.isModifiable()) {
            this.messages_ = GeneratedMessageLite.mutableCopy(protobufList);
        }
    }

    public static Channel$LinkChannelFetchResponse getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static a newBuilder() {
        return (a) DEFAULT_INSTANCE.createBuilder();
    }

    public static Channel$LinkChannelFetchResponse parseDelimitedFrom(InputStream inputStream) {
        return (Channel$LinkChannelFetchResponse) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Channel$LinkChannelFetchResponse parseFrom(ByteBuffer byteBuffer) {
        return (Channel$LinkChannelFetchResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<Channel$LinkChannelFetchResponse> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* access modifiers changed from: private */
    public void removeMessages(int i10) {
        ensureMessagesIsMutable();
        this.messages_.remove(i10);
    }

    /* access modifiers changed from: private */
    public void setFetchId(String str) {
        str.getClass();
        this.fetchId_ = str;
    }

    /* access modifiers changed from: private */
    public void setFetchIdBytes(ByteString byteString) {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.fetchId_ = byteString.toStringUtf8();
    }

    /* access modifiers changed from: private */
    public void setMessages(int i10, Channel$Message channel$Message) {
        channel$Message.getClass();
        ensureMessagesIsMutable();
        this.messages_.set(i10, channel$Message);
    }

    /* access modifiers changed from: private */
    public void setRequestId(String str) {
        str.getClass();
        this.requestId_ = str;
    }

    /* access modifiers changed from: private */
    public void setRequestIdBytes(ByteString byteString) {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.requestId_ = byteString.toStringUtf8();
    }

    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (v1.f23416a[methodToInvoke.ordinal()]) {
            case 1:
                return new Channel$LinkChannelFetchResponse();
            case 2:
                return new a();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0001\u0000\u0001Ȉ\u0002\u001b\u0003Ȉ", new Object[]{"requestId_", "messages_", Channel$Message.class, "fetchId_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<Channel$LinkChannelFetchResponse> parser = PARSER;
                if (parser == null) {
                    synchronized (Channel$LinkChannelFetchResponse.class) {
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

    public String getFetchId() {
        return this.fetchId_;
    }

    public ByteString getFetchIdBytes() {
        return ByteString.copyFromUtf8(this.fetchId_);
    }

    public Channel$Message getMessages(int i10) {
        return this.messages_.get(i10);
    }

    public int getMessagesCount() {
        return this.messages_.size();
    }

    public List<Channel$Message> getMessagesList() {
        return this.messages_;
    }

    public com.plaid.internal.core.protos.link.channel.a getMessagesOrBuilder(int i10) {
        return this.messages_.get(i10);
    }

    public List<? extends com.plaid.internal.core.protos.link.channel.a> getMessagesOrBuilderList() {
        return this.messages_;
    }

    public String getRequestId() {
        return this.requestId_;
    }

    public ByteString getRequestIdBytes() {
        return ByteString.copyFromUtf8(this.requestId_);
    }

    public static a newBuilder(Channel$LinkChannelFetchResponse channel$LinkChannelFetchResponse) {
        return (a) DEFAULT_INSTANCE.createBuilder(channel$LinkChannelFetchResponse);
    }

    public static Channel$LinkChannelFetchResponse parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (Channel$LinkChannelFetchResponse) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static Channel$LinkChannelFetchResponse parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return (Channel$LinkChannelFetchResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static Channel$LinkChannelFetchResponse parseFrom(ByteString byteString) {
        return (Channel$LinkChannelFetchResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    /* access modifiers changed from: private */
    public void addMessages(int i10, Channel$Message channel$Message) {
        channel$Message.getClass();
        ensureMessagesIsMutable();
        this.messages_.add(i10, channel$Message);
    }

    public static Channel$LinkChannelFetchResponse parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return (Channel$LinkChannelFetchResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static Channel$LinkChannelFetchResponse parseFrom(byte[] bArr) {
        return (Channel$LinkChannelFetchResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static Channel$LinkChannelFetchResponse parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
        return (Channel$LinkChannelFetchResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static Channel$LinkChannelFetchResponse parseFrom(InputStream inputStream) {
        return (Channel$LinkChannelFetchResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Channel$LinkChannelFetchResponse parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (Channel$LinkChannelFetchResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static Channel$LinkChannelFetchResponse parseFrom(CodedInputStream codedInputStream) {
        return (Channel$LinkChannelFetchResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static Channel$LinkChannelFetchResponse parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (Channel$LinkChannelFetchResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
