package com.plaid.internal.core.protos.link.api;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;
import com.plaid.internal.sf;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class TrustedAuth$ClientConfig extends GeneratedMessageLite<TrustedAuth$ClientConfig, a> implements MessageLiteOrBuilder {
    public static final int CREDENTIAL_PANE_RESET_PASSWORD_COPY_FIELD_NUMBER = 3;
    public static final int CREDENTIAL_PANE_SUBMIT_BUTTON_COPY_FIELD_NUMBER = 1;
    public static final int CREDENTIAL_PANE_TITLE_COPY_FIELD_NUMBER = 2;
    /* access modifiers changed from: private */
    public static final TrustedAuth$ClientConfig DEFAULT_INSTANCE;
    private static volatile Parser<TrustedAuth$ClientConfig> PARSER;
    private String credentialPaneResetPasswordCopy_ = "";
    private String credentialPaneSubmitButtonCopy_ = "";
    private String credentialPaneTitleCopy_ = "";

    public static final class a extends GeneratedMessageLite.Builder<TrustedAuth$ClientConfig, a> implements MessageLiteOrBuilder {
        public a() {
            super(TrustedAuth$ClientConfig.DEFAULT_INSTANCE);
        }
    }

    static {
        TrustedAuth$ClientConfig trustedAuth$ClientConfig = new TrustedAuth$ClientConfig();
        DEFAULT_INSTANCE = trustedAuth$ClientConfig;
        GeneratedMessageLite.registerDefaultInstance(TrustedAuth$ClientConfig.class, trustedAuth$ClientConfig);
    }

    private TrustedAuth$ClientConfig() {
    }

    /* access modifiers changed from: private */
    public void clearCredentialPaneResetPasswordCopy() {
        this.credentialPaneResetPasswordCopy_ = getDefaultInstance().getCredentialPaneResetPasswordCopy();
    }

    /* access modifiers changed from: private */
    public void clearCredentialPaneSubmitButtonCopy() {
        this.credentialPaneSubmitButtonCopy_ = getDefaultInstance().getCredentialPaneSubmitButtonCopy();
    }

    /* access modifiers changed from: private */
    public void clearCredentialPaneTitleCopy() {
        this.credentialPaneTitleCopy_ = getDefaultInstance().getCredentialPaneTitleCopy();
    }

    public static TrustedAuth$ClientConfig getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static a newBuilder() {
        return (a) DEFAULT_INSTANCE.createBuilder();
    }

    public static TrustedAuth$ClientConfig parseDelimitedFrom(InputStream inputStream) {
        return (TrustedAuth$ClientConfig) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static TrustedAuth$ClientConfig parseFrom(ByteBuffer byteBuffer) {
        return (TrustedAuth$ClientConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<TrustedAuth$ClientConfig> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* access modifiers changed from: private */
    public void setCredentialPaneResetPasswordCopy(String str) {
        str.getClass();
        this.credentialPaneResetPasswordCopy_ = str;
    }

    /* access modifiers changed from: private */
    public void setCredentialPaneResetPasswordCopyBytes(ByteString byteString) {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.credentialPaneResetPasswordCopy_ = byteString.toStringUtf8();
    }

    /* access modifiers changed from: private */
    public void setCredentialPaneSubmitButtonCopy(String str) {
        str.getClass();
        this.credentialPaneSubmitButtonCopy_ = str;
    }

    /* access modifiers changed from: private */
    public void setCredentialPaneSubmitButtonCopyBytes(ByteString byteString) {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.credentialPaneSubmitButtonCopy_ = byteString.toStringUtf8();
    }

    /* access modifiers changed from: private */
    public void setCredentialPaneTitleCopy(String str) {
        str.getClass();
        this.credentialPaneTitleCopy_ = str;
    }

    /* access modifiers changed from: private */
    public void setCredentialPaneTitleCopyBytes(ByteString byteString) {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.credentialPaneTitleCopy_ = byteString.toStringUtf8();
    }

    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (sf.f23282a[methodToInvoke.ordinal()]) {
            case 1:
                return new TrustedAuth$ClientConfig();
            case 2:
                return new a();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003Ȉ", new Object[]{"credentialPaneSubmitButtonCopy_", "credentialPaneTitleCopy_", "credentialPaneResetPasswordCopy_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<TrustedAuth$ClientConfig> parser = PARSER;
                if (parser == null) {
                    synchronized (TrustedAuth$ClientConfig.class) {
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

    public String getCredentialPaneResetPasswordCopy() {
        return this.credentialPaneResetPasswordCopy_;
    }

    public ByteString getCredentialPaneResetPasswordCopyBytes() {
        return ByteString.copyFromUtf8(this.credentialPaneResetPasswordCopy_);
    }

    public String getCredentialPaneSubmitButtonCopy() {
        return this.credentialPaneSubmitButtonCopy_;
    }

    public ByteString getCredentialPaneSubmitButtonCopyBytes() {
        return ByteString.copyFromUtf8(this.credentialPaneSubmitButtonCopy_);
    }

    public String getCredentialPaneTitleCopy() {
        return this.credentialPaneTitleCopy_;
    }

    public ByteString getCredentialPaneTitleCopyBytes() {
        return ByteString.copyFromUtf8(this.credentialPaneTitleCopy_);
    }

    public static a newBuilder(TrustedAuth$ClientConfig trustedAuth$ClientConfig) {
        return (a) DEFAULT_INSTANCE.createBuilder(trustedAuth$ClientConfig);
    }

    public static TrustedAuth$ClientConfig parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (TrustedAuth$ClientConfig) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static TrustedAuth$ClientConfig parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return (TrustedAuth$ClientConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static TrustedAuth$ClientConfig parseFrom(ByteString byteString) {
        return (TrustedAuth$ClientConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static TrustedAuth$ClientConfig parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return (TrustedAuth$ClientConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static TrustedAuth$ClientConfig parseFrom(byte[] bArr) {
        return (TrustedAuth$ClientConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static TrustedAuth$ClientConfig parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
        return (TrustedAuth$ClientConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static TrustedAuth$ClientConfig parseFrom(InputStream inputStream) {
        return (TrustedAuth$ClientConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static TrustedAuth$ClientConfig parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (TrustedAuth$ClientConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static TrustedAuth$ClientConfig parseFrom(CodedInputStream codedInputStream) {
        return (TrustedAuth$ClientConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static TrustedAuth$ClientConfig parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (TrustedAuth$ClientConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
