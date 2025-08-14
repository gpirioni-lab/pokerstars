package com.plaid.internal.core.protos.link.workflow.primitives;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;
import com.plaid.internal.core.protos.link.workflow.primitives.Configuration$DeviceMetadata;
import com.plaid.internal.g;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class AuthorizationNoticeOuterClass$ClientMeasurement extends GeneratedMessageLite<AuthorizationNoticeOuterClass$ClientMeasurement, a> implements MessageLiteOrBuilder {
    /* access modifiers changed from: private */
    public static final AuthorizationNoticeOuterClass$ClientMeasurement DEFAULT_INSTANCE;
    public static final int DEVICE_METADATA_FIELD_NUMBER = 2;
    private static volatile Parser<AuthorizationNoticeOuterClass$ClientMeasurement> PARSER = null;
    public static final int VERSION_FIELD_NUMBER = 1;
    private Configuration$DeviceMetadata deviceMetadata_;
    private String version_ = "";

    public static final class a extends GeneratedMessageLite.Builder<AuthorizationNoticeOuterClass$ClientMeasurement, a> implements MessageLiteOrBuilder {
        public a() {
            super(AuthorizationNoticeOuterClass$ClientMeasurement.DEFAULT_INSTANCE);
        }
    }

    static {
        AuthorizationNoticeOuterClass$ClientMeasurement authorizationNoticeOuterClass$ClientMeasurement = new AuthorizationNoticeOuterClass$ClientMeasurement();
        DEFAULT_INSTANCE = authorizationNoticeOuterClass$ClientMeasurement;
        GeneratedMessageLite.registerDefaultInstance(AuthorizationNoticeOuterClass$ClientMeasurement.class, authorizationNoticeOuterClass$ClientMeasurement);
    }

    private AuthorizationNoticeOuterClass$ClientMeasurement() {
    }

    /* access modifiers changed from: private */
    public void clearDeviceMetadata() {
        this.deviceMetadata_ = null;
    }

    /* access modifiers changed from: private */
    public void clearVersion() {
        this.version_ = getDefaultInstance().getVersion();
    }

    public static AuthorizationNoticeOuterClass$ClientMeasurement getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* access modifiers changed from: private */
    public void mergeDeviceMetadata(Configuration$DeviceMetadata configuration$DeviceMetadata) {
        configuration$DeviceMetadata.getClass();
        Configuration$DeviceMetadata configuration$DeviceMetadata2 = this.deviceMetadata_;
        if (configuration$DeviceMetadata2 == null || configuration$DeviceMetadata2 == Configuration$DeviceMetadata.getDefaultInstance()) {
            this.deviceMetadata_ = configuration$DeviceMetadata;
        } else {
            this.deviceMetadata_ = (Configuration$DeviceMetadata) ((Configuration$DeviceMetadata.a) Configuration$DeviceMetadata.newBuilder(this.deviceMetadata_).mergeFrom(configuration$DeviceMetadata)).buildPartial();
        }
    }

    public static a newBuilder() {
        return (a) DEFAULT_INSTANCE.createBuilder();
    }

    public static AuthorizationNoticeOuterClass$ClientMeasurement parseDelimitedFrom(InputStream inputStream) {
        return (AuthorizationNoticeOuterClass$ClientMeasurement) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static AuthorizationNoticeOuterClass$ClientMeasurement parseFrom(ByteBuffer byteBuffer) {
        return (AuthorizationNoticeOuterClass$ClientMeasurement) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<AuthorizationNoticeOuterClass$ClientMeasurement> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* access modifiers changed from: private */
    public void setDeviceMetadata(Configuration$DeviceMetadata configuration$DeviceMetadata) {
        configuration$DeviceMetadata.getClass();
        this.deviceMetadata_ = configuration$DeviceMetadata;
    }

    /* access modifiers changed from: private */
    public void setVersion(String str) {
        str.getClass();
        this.version_ = str;
    }

    /* access modifiers changed from: private */
    public void setVersionBytes(ByteString byteString) {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.version_ = byteString.toStringUtf8();
    }

    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (g.f22194a[methodToInvoke.ordinal()]) {
            case 1:
                return new AuthorizationNoticeOuterClass$ClientMeasurement();
            case 2:
                return new a();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002\t", new Object[]{"version_", "deviceMetadata_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<AuthorizationNoticeOuterClass$ClientMeasurement> parser = PARSER;
                if (parser == null) {
                    synchronized (AuthorizationNoticeOuterClass$ClientMeasurement.class) {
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

    public Configuration$DeviceMetadata getDeviceMetadata() {
        Configuration$DeviceMetadata configuration$DeviceMetadata = this.deviceMetadata_;
        return configuration$DeviceMetadata == null ? Configuration$DeviceMetadata.getDefaultInstance() : configuration$DeviceMetadata;
    }

    public String getVersion() {
        return this.version_;
    }

    public ByteString getVersionBytes() {
        return ByteString.copyFromUtf8(this.version_);
    }

    public boolean hasDeviceMetadata() {
        return this.deviceMetadata_ != null;
    }

    public static a newBuilder(AuthorizationNoticeOuterClass$ClientMeasurement authorizationNoticeOuterClass$ClientMeasurement) {
        return (a) DEFAULT_INSTANCE.createBuilder(authorizationNoticeOuterClass$ClientMeasurement);
    }

    public static AuthorizationNoticeOuterClass$ClientMeasurement parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (AuthorizationNoticeOuterClass$ClientMeasurement) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static AuthorizationNoticeOuterClass$ClientMeasurement parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return (AuthorizationNoticeOuterClass$ClientMeasurement) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static AuthorizationNoticeOuterClass$ClientMeasurement parseFrom(ByteString byteString) {
        return (AuthorizationNoticeOuterClass$ClientMeasurement) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static AuthorizationNoticeOuterClass$ClientMeasurement parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return (AuthorizationNoticeOuterClass$ClientMeasurement) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static AuthorizationNoticeOuterClass$ClientMeasurement parseFrom(byte[] bArr) {
        return (AuthorizationNoticeOuterClass$ClientMeasurement) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static AuthorizationNoticeOuterClass$ClientMeasurement parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
        return (AuthorizationNoticeOuterClass$ClientMeasurement) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static AuthorizationNoticeOuterClass$ClientMeasurement parseFrom(InputStream inputStream) {
        return (AuthorizationNoticeOuterClass$ClientMeasurement) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static AuthorizationNoticeOuterClass$ClientMeasurement parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (AuthorizationNoticeOuterClass$ClientMeasurement) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static AuthorizationNoticeOuterClass$ClientMeasurement parseFrom(CodedInputStream codedInputStream) {
        return (AuthorizationNoticeOuterClass$ClientMeasurement) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static AuthorizationNoticeOuterClass$ClientMeasurement parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (AuthorizationNoticeOuterClass$ClientMeasurement) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
