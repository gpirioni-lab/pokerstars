package com.plaid.internal.core.protos.link.workflow.primitives;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;
import com.google.protobuf.Timestamp;
import com.plaid.internal.core.protos.link.workflow.primitives.AuthorizationNoticeOuterClass$ClientMeasurement;
import com.plaid.internal.g;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class AuthorizationNoticeOuterClass$AuthorizationNotice extends GeneratedMessageLite<AuthorizationNoticeOuterClass$AuthorizationNotice, a> implements MessageLiteOrBuilder {
    public static final int AUTH_TOKEN_FIELD_NUMBER = 2;
    public static final int CLIENT_MEASUREMENT_FIELD_NUMBER = 4;
    public static final int CREATED_AT_FIELD_NUMBER = 1;
    /* access modifiers changed from: private */
    public static final AuthorizationNoticeOuterClass$AuthorizationNotice DEFAULT_INSTANCE;
    private static volatile Parser<AuthorizationNoticeOuterClass$AuthorizationNotice> PARSER = null;
    public static final int USER_ID_FIELD_NUMBER = 3;
    private String authToken_ = "";
    private AuthorizationNoticeOuterClass$ClientMeasurement clientMeasurement_;
    private Timestamp createdAt_;
    private String userId_ = "";

    public static final class a extends GeneratedMessageLite.Builder<AuthorizationNoticeOuterClass$AuthorizationNotice, a> implements MessageLiteOrBuilder {
        public a() {
            super(AuthorizationNoticeOuterClass$AuthorizationNotice.DEFAULT_INSTANCE);
        }
    }

    static {
        AuthorizationNoticeOuterClass$AuthorizationNotice authorizationNoticeOuterClass$AuthorizationNotice = new AuthorizationNoticeOuterClass$AuthorizationNotice();
        DEFAULT_INSTANCE = authorizationNoticeOuterClass$AuthorizationNotice;
        GeneratedMessageLite.registerDefaultInstance(AuthorizationNoticeOuterClass$AuthorizationNotice.class, authorizationNoticeOuterClass$AuthorizationNotice);
    }

    private AuthorizationNoticeOuterClass$AuthorizationNotice() {
    }

    /* access modifiers changed from: private */
    public void clearAuthToken() {
        this.authToken_ = getDefaultInstance().getAuthToken();
    }

    /* access modifiers changed from: private */
    public void clearClientMeasurement() {
        this.clientMeasurement_ = null;
    }

    /* access modifiers changed from: private */
    public void clearCreatedAt() {
        this.createdAt_ = null;
    }

    /* access modifiers changed from: private */
    public void clearUserId() {
        this.userId_ = getDefaultInstance().getUserId();
    }

    public static AuthorizationNoticeOuterClass$AuthorizationNotice getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* access modifiers changed from: private */
    public void mergeClientMeasurement(AuthorizationNoticeOuterClass$ClientMeasurement authorizationNoticeOuterClass$ClientMeasurement) {
        authorizationNoticeOuterClass$ClientMeasurement.getClass();
        AuthorizationNoticeOuterClass$ClientMeasurement authorizationNoticeOuterClass$ClientMeasurement2 = this.clientMeasurement_;
        if (authorizationNoticeOuterClass$ClientMeasurement2 == null || authorizationNoticeOuterClass$ClientMeasurement2 == AuthorizationNoticeOuterClass$ClientMeasurement.getDefaultInstance()) {
            this.clientMeasurement_ = authorizationNoticeOuterClass$ClientMeasurement;
        } else {
            this.clientMeasurement_ = (AuthorizationNoticeOuterClass$ClientMeasurement) ((AuthorizationNoticeOuterClass$ClientMeasurement.a) AuthorizationNoticeOuterClass$ClientMeasurement.newBuilder(this.clientMeasurement_).mergeFrom(authorizationNoticeOuterClass$ClientMeasurement)).buildPartial();
        }
    }

    /* access modifiers changed from: private */
    public void mergeCreatedAt(Timestamp timestamp) {
        timestamp.getClass();
        Timestamp timestamp2 = this.createdAt_;
        if (timestamp2 == null || timestamp2 == Timestamp.getDefaultInstance()) {
            this.createdAt_ = timestamp;
        } else {
            this.createdAt_ = (Timestamp) ((Timestamp.Builder) Timestamp.newBuilder(this.createdAt_).mergeFrom(timestamp)).buildPartial();
        }
    }

    public static a newBuilder() {
        return (a) DEFAULT_INSTANCE.createBuilder();
    }

    public static AuthorizationNoticeOuterClass$AuthorizationNotice parseDelimitedFrom(InputStream inputStream) {
        return (AuthorizationNoticeOuterClass$AuthorizationNotice) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static AuthorizationNoticeOuterClass$AuthorizationNotice parseFrom(ByteBuffer byteBuffer) {
        return (AuthorizationNoticeOuterClass$AuthorizationNotice) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<AuthorizationNoticeOuterClass$AuthorizationNotice> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* access modifiers changed from: private */
    public void setAuthToken(String str) {
        str.getClass();
        this.authToken_ = str;
    }

    /* access modifiers changed from: private */
    public void setAuthTokenBytes(ByteString byteString) {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.authToken_ = byteString.toStringUtf8();
    }

    /* access modifiers changed from: private */
    public void setClientMeasurement(AuthorizationNoticeOuterClass$ClientMeasurement authorizationNoticeOuterClass$ClientMeasurement) {
        authorizationNoticeOuterClass$ClientMeasurement.getClass();
        this.clientMeasurement_ = authorizationNoticeOuterClass$ClientMeasurement;
    }

    /* access modifiers changed from: private */
    public void setCreatedAt(Timestamp timestamp) {
        timestamp.getClass();
        this.createdAt_ = timestamp;
    }

    /* access modifiers changed from: private */
    public void setUserId(String str) {
        str.getClass();
        this.userId_ = str;
    }

    /* access modifiers changed from: private */
    public void setUserIdBytes(ByteString byteString) {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.userId_ = byteString.toStringUtf8();
    }

    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (g.f22194a[methodToInvoke.ordinal()]) {
            case 1:
                return new AuthorizationNoticeOuterClass$AuthorizationNotice();
            case 2:
                return new a();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001\t\u0002Ȉ\u0003Ȉ\u0004\t", new Object[]{"createdAt_", "authToken_", "userId_", "clientMeasurement_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<AuthorizationNoticeOuterClass$AuthorizationNotice> parser = PARSER;
                if (parser == null) {
                    synchronized (AuthorizationNoticeOuterClass$AuthorizationNotice.class) {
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

    public String getAuthToken() {
        return this.authToken_;
    }

    public ByteString getAuthTokenBytes() {
        return ByteString.copyFromUtf8(this.authToken_);
    }

    public AuthorizationNoticeOuterClass$ClientMeasurement getClientMeasurement() {
        AuthorizationNoticeOuterClass$ClientMeasurement authorizationNoticeOuterClass$ClientMeasurement = this.clientMeasurement_;
        return authorizationNoticeOuterClass$ClientMeasurement == null ? AuthorizationNoticeOuterClass$ClientMeasurement.getDefaultInstance() : authorizationNoticeOuterClass$ClientMeasurement;
    }

    public Timestamp getCreatedAt() {
        Timestamp timestamp = this.createdAt_;
        return timestamp == null ? Timestamp.getDefaultInstance() : timestamp;
    }

    public String getUserId() {
        return this.userId_;
    }

    public ByteString getUserIdBytes() {
        return ByteString.copyFromUtf8(this.userId_);
    }

    public boolean hasClientMeasurement() {
        return this.clientMeasurement_ != null;
    }

    public boolean hasCreatedAt() {
        return this.createdAt_ != null;
    }

    public static a newBuilder(AuthorizationNoticeOuterClass$AuthorizationNotice authorizationNoticeOuterClass$AuthorizationNotice) {
        return (a) DEFAULT_INSTANCE.createBuilder(authorizationNoticeOuterClass$AuthorizationNotice);
    }

    public static AuthorizationNoticeOuterClass$AuthorizationNotice parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (AuthorizationNoticeOuterClass$AuthorizationNotice) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static AuthorizationNoticeOuterClass$AuthorizationNotice parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return (AuthorizationNoticeOuterClass$AuthorizationNotice) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static AuthorizationNoticeOuterClass$AuthorizationNotice parseFrom(ByteString byteString) {
        return (AuthorizationNoticeOuterClass$AuthorizationNotice) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static AuthorizationNoticeOuterClass$AuthorizationNotice parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return (AuthorizationNoticeOuterClass$AuthorizationNotice) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static AuthorizationNoticeOuterClass$AuthorizationNotice parseFrom(byte[] bArr) {
        return (AuthorizationNoticeOuterClass$AuthorizationNotice) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static AuthorizationNoticeOuterClass$AuthorizationNotice parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
        return (AuthorizationNoticeOuterClass$AuthorizationNotice) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static AuthorizationNoticeOuterClass$AuthorizationNotice parseFrom(InputStream inputStream) {
        return (AuthorizationNoticeOuterClass$AuthorizationNotice) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static AuthorizationNoticeOuterClass$AuthorizationNotice parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (AuthorizationNoticeOuterClass$AuthorizationNotice) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static AuthorizationNoticeOuterClass$AuthorizationNotice parseFrom(CodedInputStream codedInputStream) {
        return (AuthorizationNoticeOuterClass$AuthorizationNotice) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static AuthorizationNoticeOuterClass$AuthorizationNotice parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (AuthorizationNoticeOuterClass$AuthorizationNotice) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
