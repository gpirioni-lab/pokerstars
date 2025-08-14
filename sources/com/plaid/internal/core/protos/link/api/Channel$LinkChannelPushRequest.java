package com.plaid.internal.core.protos.link.api;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;
import com.plaid.internal.core.protos.link.channel.Channel$Message;
import com.plaid.internal.v1;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class Channel$LinkChannelPushRequest extends GeneratedMessageLite<Channel$LinkChannelPushRequest, a> implements MessageLiteOrBuilder {
    public static final int CHANNEL_ID_FIELD_NUMBER = 1;
    /* access modifiers changed from: private */
    public static final Channel$LinkChannelPushRequest DEFAULT_INSTANCE;
    public static final int MESSAGE_FIELD_NUMBER = 2;
    private static volatile Parser<Channel$LinkChannelPushRequest> PARSER = null;
    public static final int WORKFLOW_SESSION_ID_FIELD_NUMBER = 3;
    private String channelId_ = "";
    private Channel$Message message_;
    private String workflowSessionId_ = "";

    public static final class a extends GeneratedMessageLite.Builder<Channel$LinkChannelPushRequest, a> implements MessageLiteOrBuilder {
        public a() {
            super(Channel$LinkChannelPushRequest.DEFAULT_INSTANCE);
        }
    }

    static {
        Channel$LinkChannelPushRequest channel$LinkChannelPushRequest = new Channel$LinkChannelPushRequest();
        DEFAULT_INSTANCE = channel$LinkChannelPushRequest;
        GeneratedMessageLite.registerDefaultInstance(Channel$LinkChannelPushRequest.class, channel$LinkChannelPushRequest);
    }

    private Channel$LinkChannelPushRequest() {
    }

    /* access modifiers changed from: private */
    public void clearChannelId() {
        this.channelId_ = getDefaultInstance().getChannelId();
    }

    /* access modifiers changed from: private */
    public void clearMessage() {
        this.message_ = null;
    }

    /* access modifiers changed from: private */
    public void clearWorkflowSessionId() {
        this.workflowSessionId_ = getDefaultInstance().getWorkflowSessionId();
    }

    public static Channel$LinkChannelPushRequest getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* access modifiers changed from: private */
    public void mergeMessage(Channel$Message channel$Message) {
        channel$Message.getClass();
        Channel$Message channel$Message2 = this.message_;
        if (channel$Message2 == null || channel$Message2 == Channel$Message.getDefaultInstance()) {
            this.message_ = channel$Message;
        } else {
            this.message_ = (Channel$Message) ((Channel$Message.a) Channel$Message.newBuilder(this.message_).mergeFrom(channel$Message)).buildPartial();
        }
    }

    public static a newBuilder() {
        return (a) DEFAULT_INSTANCE.createBuilder();
    }

    public static Channel$LinkChannelPushRequest parseDelimitedFrom(InputStream inputStream) {
        return (Channel$LinkChannelPushRequest) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Channel$LinkChannelPushRequest parseFrom(ByteBuffer byteBuffer) {
        return (Channel$LinkChannelPushRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<Channel$LinkChannelPushRequest> parser() {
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
    public void setMessage(Channel$Message channel$Message) {
        channel$Message.getClass();
        this.message_ = channel$Message;
    }

    /* access modifiers changed from: private */
    public void setWorkflowSessionId(String str) {
        str.getClass();
        this.workflowSessionId_ = str;
    }

    /* access modifiers changed from: private */
    public void setWorkflowSessionIdBytes(ByteString byteString) {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.workflowSessionId_ = byteString.toStringUtf8();
    }

    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (v1.f23416a[methodToInvoke.ordinal()]) {
            case 1:
                return new Channel$LinkChannelPushRequest();
            case 2:
                return new a();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002\t\u0003Ȉ", new Object[]{"channelId_", "message_", "workflowSessionId_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<Channel$LinkChannelPushRequest> parser = PARSER;
                if (parser == null) {
                    synchronized (Channel$LinkChannelPushRequest.class) {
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

    public Channel$Message getMessage() {
        Channel$Message channel$Message = this.message_;
        return channel$Message == null ? Channel$Message.getDefaultInstance() : channel$Message;
    }

    public String getWorkflowSessionId() {
        return this.workflowSessionId_;
    }

    public ByteString getWorkflowSessionIdBytes() {
        return ByteString.copyFromUtf8(this.workflowSessionId_);
    }

    public boolean hasMessage() {
        return this.message_ != null;
    }

    public static a newBuilder(Channel$LinkChannelPushRequest channel$LinkChannelPushRequest) {
        return (a) DEFAULT_INSTANCE.createBuilder(channel$LinkChannelPushRequest);
    }

    public static Channel$LinkChannelPushRequest parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (Channel$LinkChannelPushRequest) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static Channel$LinkChannelPushRequest parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return (Channel$LinkChannelPushRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static Channel$LinkChannelPushRequest parseFrom(ByteString byteString) {
        return (Channel$LinkChannelPushRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static Channel$LinkChannelPushRequest parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return (Channel$LinkChannelPushRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static Channel$LinkChannelPushRequest parseFrom(byte[] bArr) {
        return (Channel$LinkChannelPushRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static Channel$LinkChannelPushRequest parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
        return (Channel$LinkChannelPushRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static Channel$LinkChannelPushRequest parseFrom(InputStream inputStream) {
        return (Channel$LinkChannelPushRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Channel$LinkChannelPushRequest parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (Channel$LinkChannelPushRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static Channel$LinkChannelPushRequest parseFrom(CodedInputStream codedInputStream) {
        return (Channel$LinkChannelPushRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static Channel$LinkChannelPushRequest parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (Channel$LinkChannelPushRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
