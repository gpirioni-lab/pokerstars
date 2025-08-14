package com.plaid.internal.core.protos.link.channel;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;
import com.google.protobuf.Timestamp;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$SDKEvent;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$SDKInternalEvent;
import com.plaid.internal.core.protos.link.workflow.primitives.SdkResult$SDKResult;
import com.plaid.internal.u1;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class Channel$Message extends GeneratedMessageLite<Channel$Message, a> implements a {
    /* access modifiers changed from: private */
    public static final Channel$Message DEFAULT_INSTANCE;
    public static final int EVENT_FIELD_NUMBER = 2;
    public static final int INTERNAL_EVENT_FIELD_NUMBER = 5;
    public static final int MESSAGE_ID_FIELD_NUMBER = 1;
    private static volatile Parser<Channel$Message> PARSER = null;
    public static final int PRE_COMPLETION_RESULT_FIELD_NUMBER = 6;
    public static final int RESULT_FIELD_NUMBER = 3;
    public static final int TIMESTAMP_FIELD_NUMBER = 4;
    private String messageId_ = "";
    private int payloadCase_ = 0;
    private Object payload_;
    private Timestamp timestamp_;

    public static final class SDKEvent extends GeneratedMessageLite<SDKEvent, a> implements MessageLiteOrBuilder {
        /* access modifiers changed from: private */
        public static final SDKEvent DEFAULT_INSTANCE;
        public static final int EVENT_NAME_FIELD_NUMBER = 1;
        public static final int METADATA_FIELD_NUMBER = 2;
        public static final int METADATA_JSON_FIELD_NUMBER = 3;
        private static volatile Parser<SDKEvent> PARSER;
        private String eventName_ = "";
        private String metadataJson_ = "";
        private Common$SDKEvent.Metadata metadata_;

        public static final class a extends GeneratedMessageLite.Builder<SDKEvent, a> implements MessageLiteOrBuilder {
            public a() {
                super(SDKEvent.DEFAULT_INSTANCE);
            }
        }

        static {
            SDKEvent sDKEvent = new SDKEvent();
            DEFAULT_INSTANCE = sDKEvent;
            GeneratedMessageLite.registerDefaultInstance(SDKEvent.class, sDKEvent);
        }

        private SDKEvent() {
        }

        /* access modifiers changed from: private */
        public void clearEventName() {
            this.eventName_ = getDefaultInstance().getEventName();
        }

        /* access modifiers changed from: private */
        public void clearMetadata() {
            this.metadata_ = null;
        }

        /* access modifiers changed from: private */
        public void clearMetadataJson() {
            this.metadataJson_ = getDefaultInstance().getMetadataJson();
        }

        public static SDKEvent getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* access modifiers changed from: private */
        public void mergeMetadata(Common$SDKEvent.Metadata metadata) {
            metadata.getClass();
            Common$SDKEvent.Metadata metadata2 = this.metadata_;
            if (metadata2 == null || metadata2 == Common$SDKEvent.Metadata.getDefaultInstance()) {
                this.metadata_ = metadata;
            } else {
                this.metadata_ = (Common$SDKEvent.Metadata) ((Common$SDKEvent.Metadata.a) Common$SDKEvent.Metadata.newBuilder(this.metadata_).mergeFrom(metadata)).buildPartial();
            }
        }

        public static a newBuilder() {
            return (a) DEFAULT_INSTANCE.createBuilder();
        }

        public static SDKEvent parseDelimitedFrom(InputStream inputStream) {
            return (SDKEvent) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static SDKEvent parseFrom(ByteBuffer byteBuffer) {
            return (SDKEvent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<SDKEvent> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* access modifiers changed from: private */
        public void setEventName(String str) {
            str.getClass();
            this.eventName_ = str;
        }

        /* access modifiers changed from: private */
        public void setEventNameBytes(ByteString byteString) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.eventName_ = byteString.toStringUtf8();
        }

        /* access modifiers changed from: private */
        public void setMetadata(Common$SDKEvent.Metadata metadata) {
            metadata.getClass();
            this.metadata_ = metadata;
        }

        /* access modifiers changed from: private */
        public void setMetadataJson(String str) {
            str.getClass();
            this.metadataJson_ = str;
        }

        /* access modifiers changed from: private */
        public void setMetadataJsonBytes(ByteString byteString) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.metadataJson_ = byteString.toStringUtf8();
        }

        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            switch (u1.f23358a[methodToInvoke.ordinal()]) {
                case 1:
                    return new SDKEvent();
                case 2:
                    return new a();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002\t\u0003Ȉ", new Object[]{"eventName_", "metadata_", "metadataJson_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<SDKEvent> parser = PARSER;
                    if (parser == null) {
                        synchronized (SDKEvent.class) {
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

        public String getEventName() {
            return this.eventName_;
        }

        public ByteString getEventNameBytes() {
            return ByteString.copyFromUtf8(this.eventName_);
        }

        public Common$SDKEvent.Metadata getMetadata() {
            Common$SDKEvent.Metadata metadata = this.metadata_;
            return metadata == null ? Common$SDKEvent.Metadata.getDefaultInstance() : metadata;
        }

        public String getMetadataJson() {
            return this.metadataJson_;
        }

        public ByteString getMetadataJsonBytes() {
            return ByteString.copyFromUtf8(this.metadataJson_);
        }

        public boolean hasMetadata() {
            return this.metadata_ != null;
        }

        public static a newBuilder(SDKEvent sDKEvent) {
            return (a) DEFAULT_INSTANCE.createBuilder(sDKEvent);
        }

        public static SDKEvent parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (SDKEvent) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static SDKEvent parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (SDKEvent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static SDKEvent parseFrom(ByteString byteString) {
            return (SDKEvent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static SDKEvent parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (SDKEvent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static SDKEvent parseFrom(byte[] bArr) {
            return (SDKEvent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static SDKEvent parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (SDKEvent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static SDKEvent parseFrom(InputStream inputStream) {
            return (SDKEvent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static SDKEvent parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (SDKEvent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static SDKEvent parseFrom(CodedInputStream codedInputStream) {
            return (SDKEvent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static SDKEvent parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (SDKEvent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public static final class SDKResult extends GeneratedMessageLite<SDKResult, a> implements MessageLiteOrBuilder {
        public static final int CALLBACK_FIELD_NUMBER = 1;
        /* access modifiers changed from: private */
        public static final SDKResult DEFAULT_INSTANCE;
        public static final int ERROR_FIELD_NUMBER = 3;
        public static final int ERROR_JSON_FIELD_NUMBER = 6;
        public static final int METADATA_FIELD_NUMBER = 4;
        public static final int METADATA_JSON_FIELD_NUMBER = 5;
        private static volatile Parser<SDKResult> PARSER = null;
        public static final int PUBLIC_TOKEN_FIELD_NUMBER = 2;
        private int callback_;
        private String errorJson_ = "";
        private SdkResult$SDKResult.Error error_;
        private String metadataJson_ = "";
        private SdkResult$SDKResult.Metadata metadata_;
        private String publicToken_ = "";

        public static final class a extends GeneratedMessageLite.Builder<SDKResult, a> implements MessageLiteOrBuilder {
            public a() {
                super(SDKResult.DEFAULT_INSTANCE);
            }
        }

        static {
            SDKResult sDKResult = new SDKResult();
            DEFAULT_INSTANCE = sDKResult;
            GeneratedMessageLite.registerDefaultInstance(SDKResult.class, sDKResult);
        }

        private SDKResult() {
        }

        /* access modifiers changed from: private */
        public void clearCallback() {
            this.callback_ = 0;
        }

        /* access modifiers changed from: private */
        public void clearError() {
            this.error_ = null;
        }

        /* access modifiers changed from: private */
        public void clearErrorJson() {
            this.errorJson_ = getDefaultInstance().getErrorJson();
        }

        /* access modifiers changed from: private */
        public void clearMetadata() {
            this.metadata_ = null;
        }

        /* access modifiers changed from: private */
        public void clearMetadataJson() {
            this.metadataJson_ = getDefaultInstance().getMetadataJson();
        }

        /* access modifiers changed from: private */
        public void clearPublicToken() {
            this.publicToken_ = getDefaultInstance().getPublicToken();
        }

        public static SDKResult getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* access modifiers changed from: private */
        public void mergeError(SdkResult$SDKResult.Error error) {
            error.getClass();
            SdkResult$SDKResult.Error error2 = this.error_;
            if (error2 == null || error2 == SdkResult$SDKResult.Error.getDefaultInstance()) {
                this.error_ = error;
            } else {
                this.error_ = (SdkResult$SDKResult.Error) ((SdkResult$SDKResult.Error.a) SdkResult$SDKResult.Error.newBuilder(this.error_).mergeFrom(error)).buildPartial();
            }
        }

        /* access modifiers changed from: private */
        public void mergeMetadata(SdkResult$SDKResult.Metadata metadata) {
            metadata.getClass();
            SdkResult$SDKResult.Metadata metadata2 = this.metadata_;
            if (metadata2 == null || metadata2 == SdkResult$SDKResult.Metadata.getDefaultInstance()) {
                this.metadata_ = metadata;
            } else {
                this.metadata_ = (SdkResult$SDKResult.Metadata) ((SdkResult$SDKResult.Metadata.b) SdkResult$SDKResult.Metadata.newBuilder(this.metadata_).mergeFrom(metadata)).buildPartial();
            }
        }

        public static a newBuilder() {
            return (a) DEFAULT_INSTANCE.createBuilder();
        }

        public static SDKResult parseDelimitedFrom(InputStream inputStream) {
            return (SDKResult) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static SDKResult parseFrom(ByteBuffer byteBuffer) {
            return (SDKResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<SDKResult> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* access modifiers changed from: private */
        public void setCallback(SdkResult$SDKResult.b bVar) {
            this.callback_ = bVar.getNumber();
        }

        /* access modifiers changed from: private */
        public void setCallbackValue(int i10) {
            this.callback_ = i10;
        }

        /* access modifiers changed from: private */
        public void setError(SdkResult$SDKResult.Error error) {
            error.getClass();
            this.error_ = error;
        }

        /* access modifiers changed from: private */
        public void setErrorJson(String str) {
            str.getClass();
            this.errorJson_ = str;
        }

        /* access modifiers changed from: private */
        public void setErrorJsonBytes(ByteString byteString) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.errorJson_ = byteString.toStringUtf8();
        }

        /* access modifiers changed from: private */
        public void setMetadata(SdkResult$SDKResult.Metadata metadata) {
            metadata.getClass();
            this.metadata_ = metadata;
        }

        /* access modifiers changed from: private */
        public void setMetadataJson(String str) {
            str.getClass();
            this.metadataJson_ = str;
        }

        /* access modifiers changed from: private */
        public void setMetadataJsonBytes(ByteString byteString) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.metadataJson_ = byteString.toStringUtf8();
        }

        /* access modifiers changed from: private */
        public void setPublicToken(String str) {
            str.getClass();
            this.publicToken_ = str;
        }

        /* access modifiers changed from: private */
        public void setPublicTokenBytes(ByteString byteString) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.publicToken_ = byteString.toStringUtf8();
        }

        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            switch (u1.f23358a[methodToInvoke.ordinal()]) {
                case 1:
                    return new SDKResult();
                case 2:
                    return new a();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0006\u0000\u0000\u0001\u0006\u0006\u0000\u0000\u0000\u0001\f\u0002Ȉ\u0003\t\u0004\t\u0005Ȉ\u0006Ȉ", new Object[]{"callback_", "publicToken_", "error_", "metadata_", "metadataJson_", "errorJson_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<SDKResult> parser = PARSER;
                    if (parser == null) {
                        synchronized (SDKResult.class) {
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

        public SdkResult$SDKResult.b getCallback() {
            SdkResult$SDKResult.b forNumber = SdkResult$SDKResult.b.forNumber(this.callback_);
            if (forNumber == null) {
                return SdkResult$SDKResult.b.UNRECOGNIZED;
            }
            return forNumber;
        }

        public int getCallbackValue() {
            return this.callback_;
        }

        public SdkResult$SDKResult.Error getError() {
            SdkResult$SDKResult.Error error = this.error_;
            return error == null ? SdkResult$SDKResult.Error.getDefaultInstance() : error;
        }

        public String getErrorJson() {
            return this.errorJson_;
        }

        public ByteString getErrorJsonBytes() {
            return ByteString.copyFromUtf8(this.errorJson_);
        }

        public SdkResult$SDKResult.Metadata getMetadata() {
            SdkResult$SDKResult.Metadata metadata = this.metadata_;
            return metadata == null ? SdkResult$SDKResult.Metadata.getDefaultInstance() : metadata;
        }

        public String getMetadataJson() {
            return this.metadataJson_;
        }

        public ByteString getMetadataJsonBytes() {
            return ByteString.copyFromUtf8(this.metadataJson_);
        }

        public String getPublicToken() {
            return this.publicToken_;
        }

        public ByteString getPublicTokenBytes() {
            return ByteString.copyFromUtf8(this.publicToken_);
        }

        public boolean hasError() {
            return this.error_ != null;
        }

        public boolean hasMetadata() {
            return this.metadata_ != null;
        }

        public static a newBuilder(SDKResult sDKResult) {
            return (a) DEFAULT_INSTANCE.createBuilder(sDKResult);
        }

        public static SDKResult parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (SDKResult) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static SDKResult parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (SDKResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static SDKResult parseFrom(ByteString byteString) {
            return (SDKResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static SDKResult parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (SDKResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static SDKResult parseFrom(byte[] bArr) {
            return (SDKResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static SDKResult parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (SDKResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static SDKResult parseFrom(InputStream inputStream) {
            return (SDKResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static SDKResult parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (SDKResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static SDKResult parseFrom(CodedInputStream codedInputStream) {
            return (SDKResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static SDKResult parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (SDKResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public static final class a extends GeneratedMessageLite.Builder<Channel$Message, a> implements a {
        public a() {
            super(Channel$Message.DEFAULT_INSTANCE);
        }
    }

    public enum b {
        EVENT(2),
        RESULT(3),
        PRE_COMPLETION_RESULT(6),
        INTERNAL_EVENT(5),
        PAYLOAD_NOT_SET(0);
        

        /* renamed from: a  reason: collision with root package name */
        public final int f21708a;

        /* access modifiers changed from: public */
        b(int i10) {
            this.f21708a = i10;
        }

        public static b forNumber(int i10) {
            if (i10 == 0) {
                return PAYLOAD_NOT_SET;
            }
            if (i10 == 2) {
                return EVENT;
            }
            if (i10 == 3) {
                return RESULT;
            }
            if (i10 == 5) {
                return INTERNAL_EVENT;
            }
            if (i10 != 6) {
                return null;
            }
            return PRE_COMPLETION_RESULT;
        }

        public int getNumber() {
            return this.f21708a;
        }

        @Deprecated
        public static b valueOf(int i10) {
            return forNumber(i10);
        }
    }

    static {
        Channel$Message channel$Message = new Channel$Message();
        DEFAULT_INSTANCE = channel$Message;
        GeneratedMessageLite.registerDefaultInstance(Channel$Message.class, channel$Message);
    }

    private Channel$Message() {
    }

    /* access modifiers changed from: private */
    public void clearEvent() {
        if (this.payloadCase_ == 2) {
            this.payloadCase_ = 0;
            this.payload_ = null;
        }
    }

    /* access modifiers changed from: private */
    public void clearInternalEvent() {
        if (this.payloadCase_ == 5) {
            this.payloadCase_ = 0;
            this.payload_ = null;
        }
    }

    /* access modifiers changed from: private */
    public void clearMessageId() {
        this.messageId_ = getDefaultInstance().getMessageId();
    }

    /* access modifiers changed from: private */
    public void clearPayload() {
        this.payloadCase_ = 0;
        this.payload_ = null;
    }

    /* access modifiers changed from: private */
    public void clearPreCompletionResult() {
        if (this.payloadCase_ == 6) {
            this.payloadCase_ = 0;
            this.payload_ = null;
        }
    }

    /* access modifiers changed from: private */
    public void clearResult() {
        if (this.payloadCase_ == 3) {
            this.payloadCase_ = 0;
            this.payload_ = null;
        }
    }

    /* access modifiers changed from: private */
    public void clearTimestamp() {
        this.timestamp_ = null;
    }

    public static Channel$Message getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* access modifiers changed from: private */
    public void mergeEvent(SDKEvent sDKEvent) {
        sDKEvent.getClass();
        if (this.payloadCase_ != 2 || this.payload_ == SDKEvent.getDefaultInstance()) {
            this.payload_ = sDKEvent;
        } else {
            this.payload_ = ((SDKEvent.a) SDKEvent.newBuilder((SDKEvent) this.payload_).mergeFrom(sDKEvent)).buildPartial();
        }
        this.payloadCase_ = 2;
    }

    /* access modifiers changed from: private */
    public void mergeInternalEvent(Common$SDKInternalEvent common$SDKInternalEvent) {
        common$SDKInternalEvent.getClass();
        if (this.payloadCase_ != 5 || this.payload_ == Common$SDKInternalEvent.getDefaultInstance()) {
            this.payload_ = common$SDKInternalEvent;
        } else {
            this.payload_ = ((Common$SDKInternalEvent.a) Common$SDKInternalEvent.newBuilder((Common$SDKInternalEvent) this.payload_).mergeFrom(common$SDKInternalEvent)).buildPartial();
        }
        this.payloadCase_ = 5;
    }

    /* access modifiers changed from: private */
    public void mergePreCompletionResult(SDKResult sDKResult) {
        sDKResult.getClass();
        if (this.payloadCase_ != 6 || this.payload_ == SDKResult.getDefaultInstance()) {
            this.payload_ = sDKResult;
        } else {
            this.payload_ = ((SDKResult.a) SDKResult.newBuilder((SDKResult) this.payload_).mergeFrom(sDKResult)).buildPartial();
        }
        this.payloadCase_ = 6;
    }

    /* access modifiers changed from: private */
    public void mergeResult(SDKResult sDKResult) {
        sDKResult.getClass();
        if (this.payloadCase_ != 3 || this.payload_ == SDKResult.getDefaultInstance()) {
            this.payload_ = sDKResult;
        } else {
            this.payload_ = ((SDKResult.a) SDKResult.newBuilder((SDKResult) this.payload_).mergeFrom(sDKResult)).buildPartial();
        }
        this.payloadCase_ = 3;
    }

    /* access modifiers changed from: private */
    public void mergeTimestamp(Timestamp timestamp) {
        timestamp.getClass();
        Timestamp timestamp2 = this.timestamp_;
        if (timestamp2 == null || timestamp2 == Timestamp.getDefaultInstance()) {
            this.timestamp_ = timestamp;
        } else {
            this.timestamp_ = (Timestamp) ((Timestamp.Builder) Timestamp.newBuilder(this.timestamp_).mergeFrom(timestamp)).buildPartial();
        }
    }

    public static a newBuilder() {
        return (a) DEFAULT_INSTANCE.createBuilder();
    }

    public static Channel$Message parseDelimitedFrom(InputStream inputStream) {
        return (Channel$Message) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Channel$Message parseFrom(ByteBuffer byteBuffer) {
        return (Channel$Message) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<Channel$Message> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* access modifiers changed from: private */
    public void setEvent(SDKEvent sDKEvent) {
        sDKEvent.getClass();
        this.payload_ = sDKEvent;
        this.payloadCase_ = 2;
    }

    /* access modifiers changed from: private */
    public void setInternalEvent(Common$SDKInternalEvent common$SDKInternalEvent) {
        common$SDKInternalEvent.getClass();
        this.payload_ = common$SDKInternalEvent;
        this.payloadCase_ = 5;
    }

    /* access modifiers changed from: private */
    public void setMessageId(String str) {
        str.getClass();
        this.messageId_ = str;
    }

    /* access modifiers changed from: private */
    public void setMessageIdBytes(ByteString byteString) {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.messageId_ = byteString.toStringUtf8();
    }

    /* access modifiers changed from: private */
    public void setPreCompletionResult(SDKResult sDKResult) {
        sDKResult.getClass();
        this.payload_ = sDKResult;
        this.payloadCase_ = 6;
    }

    /* access modifiers changed from: private */
    public void setResult(SDKResult sDKResult) {
        sDKResult.getClass();
        this.payload_ = sDKResult;
        this.payloadCase_ = 3;
    }

    /* access modifiers changed from: private */
    public void setTimestamp(Timestamp timestamp) {
        timestamp.getClass();
        this.timestamp_ = timestamp;
    }

    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Class<SDKResult> cls = SDKResult.class;
        switch (u1.f23358a[methodToInvoke.ordinal()]) {
            case 1:
                return new Channel$Message();
            case 2:
                return new a();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0006\u0001\u0000\u0001\u0006\u0006\u0000\u0000\u0000\u0001Ȉ\u0002<\u0000\u0003<\u0000\u0004\t\u0005<\u0000\u0006<\u0000", new Object[]{"payload_", "payloadCase_", "messageId_", SDKEvent.class, cls, "timestamp_", Common$SDKInternalEvent.class, cls});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<Channel$Message> parser = PARSER;
                if (parser == null) {
                    synchronized (Channel$Message.class) {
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

    public SDKEvent getEvent() {
        if (this.payloadCase_ == 2) {
            return (SDKEvent) this.payload_;
        }
        return SDKEvent.getDefaultInstance();
    }

    public Common$SDKInternalEvent getInternalEvent() {
        if (this.payloadCase_ == 5) {
            return (Common$SDKInternalEvent) this.payload_;
        }
        return Common$SDKInternalEvent.getDefaultInstance();
    }

    public String getMessageId() {
        return this.messageId_;
    }

    public ByteString getMessageIdBytes() {
        return ByteString.copyFromUtf8(this.messageId_);
    }

    public b getPayloadCase() {
        return b.forNumber(this.payloadCase_);
    }

    public SDKResult getPreCompletionResult() {
        if (this.payloadCase_ == 6) {
            return (SDKResult) this.payload_;
        }
        return SDKResult.getDefaultInstance();
    }

    public SDKResult getResult() {
        if (this.payloadCase_ == 3) {
            return (SDKResult) this.payload_;
        }
        return SDKResult.getDefaultInstance();
    }

    public Timestamp getTimestamp() {
        Timestamp timestamp = this.timestamp_;
        return timestamp == null ? Timestamp.getDefaultInstance() : timestamp;
    }

    public boolean hasEvent() {
        return this.payloadCase_ == 2;
    }

    public boolean hasInternalEvent() {
        return this.payloadCase_ == 5;
    }

    public boolean hasPreCompletionResult() {
        return this.payloadCase_ == 6;
    }

    public boolean hasResult() {
        return this.payloadCase_ == 3;
    }

    public boolean hasTimestamp() {
        return this.timestamp_ != null;
    }

    public static a newBuilder(Channel$Message channel$Message) {
        return (a) DEFAULT_INSTANCE.createBuilder(channel$Message);
    }

    public static Channel$Message parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (Channel$Message) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static Channel$Message parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return (Channel$Message) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static Channel$Message parseFrom(ByteString byteString) {
        return (Channel$Message) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static Channel$Message parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return (Channel$Message) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static Channel$Message parseFrom(byte[] bArr) {
        return (Channel$Message) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static Channel$Message parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
        return (Channel$Message) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static Channel$Message parseFrom(InputStream inputStream) {
        return (Channel$Message) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Channel$Message parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (Channel$Message) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static Channel$Message parseFrom(CodedInputStream codedInputStream) {
        return (Channel$Message) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static Channel$Message parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (Channel$Message) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
