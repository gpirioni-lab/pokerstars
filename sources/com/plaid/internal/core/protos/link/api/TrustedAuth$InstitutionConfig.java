package com.plaid.internal.core.protos.link.api;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$RenderedInstitution;
import com.plaid.internal.sf;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class TrustedAuth$InstitutionConfig extends GeneratedMessageLite<TrustedAuth$InstitutionConfig, a> implements MessageLiteOrBuilder {
    /* access modifiers changed from: private */
    public static final TrustedAuth$InstitutionConfig DEFAULT_INSTANCE;
    public static final int INSTITUTION_ID_FIELD_NUMBER = 1;
    private static volatile Parser<TrustedAuth$InstitutionConfig> PARSER = null;
    public static final int PASSWORD_LABEL_FIELD_NUMBER = 6;
    public static final int RENDERED_INSTITUTION_FIELD_NUMBER = 8;
    public static final int RESET_PASSWORD_BUTTON_URL_FIELD_NUMBER = 7;
    public static final int USERNAME_LABEL_FIELD_NUMBER = 5;
    private String institutionId_ = "";
    private String passwordLabel_ = "";
    private Common$RenderedInstitution renderedInstitution_;
    private String resetPasswordButtonUrl_ = "";
    private String usernameLabel_ = "";

    public static final class a extends GeneratedMessageLite.Builder<TrustedAuth$InstitutionConfig, a> implements MessageLiteOrBuilder {
        public a() {
            super(TrustedAuth$InstitutionConfig.DEFAULT_INSTANCE);
        }
    }

    static {
        TrustedAuth$InstitutionConfig trustedAuth$InstitutionConfig = new TrustedAuth$InstitutionConfig();
        DEFAULT_INSTANCE = trustedAuth$InstitutionConfig;
        GeneratedMessageLite.registerDefaultInstance(TrustedAuth$InstitutionConfig.class, trustedAuth$InstitutionConfig);
    }

    private TrustedAuth$InstitutionConfig() {
    }

    /* access modifiers changed from: private */
    public void clearInstitutionId() {
        this.institutionId_ = getDefaultInstance().getInstitutionId();
    }

    /* access modifiers changed from: private */
    public void clearPasswordLabel() {
        this.passwordLabel_ = getDefaultInstance().getPasswordLabel();
    }

    /* access modifiers changed from: private */
    public void clearRenderedInstitution() {
        this.renderedInstitution_ = null;
    }

    /* access modifiers changed from: private */
    public void clearResetPasswordButtonUrl() {
        this.resetPasswordButtonUrl_ = getDefaultInstance().getResetPasswordButtonUrl();
    }

    /* access modifiers changed from: private */
    public void clearUsernameLabel() {
        this.usernameLabel_ = getDefaultInstance().getUsernameLabel();
    }

    public static TrustedAuth$InstitutionConfig getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* access modifiers changed from: private */
    public void mergeRenderedInstitution(Common$RenderedInstitution common$RenderedInstitution) {
        common$RenderedInstitution.getClass();
        Common$RenderedInstitution common$RenderedInstitution2 = this.renderedInstitution_;
        if (common$RenderedInstitution2 == null || common$RenderedInstitution2 == Common$RenderedInstitution.getDefaultInstance()) {
            this.renderedInstitution_ = common$RenderedInstitution;
        } else {
            this.renderedInstitution_ = (Common$RenderedInstitution) ((Common$RenderedInstitution.a) Common$RenderedInstitution.newBuilder(this.renderedInstitution_).mergeFrom(common$RenderedInstitution)).buildPartial();
        }
    }

    public static a newBuilder() {
        return (a) DEFAULT_INSTANCE.createBuilder();
    }

    public static TrustedAuth$InstitutionConfig parseDelimitedFrom(InputStream inputStream) {
        return (TrustedAuth$InstitutionConfig) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static TrustedAuth$InstitutionConfig parseFrom(ByteBuffer byteBuffer) {
        return (TrustedAuth$InstitutionConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<TrustedAuth$InstitutionConfig> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* access modifiers changed from: private */
    public void setInstitutionId(String str) {
        str.getClass();
        this.institutionId_ = str;
    }

    /* access modifiers changed from: private */
    public void setInstitutionIdBytes(ByteString byteString) {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.institutionId_ = byteString.toStringUtf8();
    }

    /* access modifiers changed from: private */
    public void setPasswordLabel(String str) {
        str.getClass();
        this.passwordLabel_ = str;
    }

    /* access modifiers changed from: private */
    public void setPasswordLabelBytes(ByteString byteString) {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.passwordLabel_ = byteString.toStringUtf8();
    }

    /* access modifiers changed from: private */
    public void setRenderedInstitution(Common$RenderedInstitution common$RenderedInstitution) {
        common$RenderedInstitution.getClass();
        this.renderedInstitution_ = common$RenderedInstitution;
    }

    /* access modifiers changed from: private */
    public void setResetPasswordButtonUrl(String str) {
        str.getClass();
        this.resetPasswordButtonUrl_ = str;
    }

    /* access modifiers changed from: private */
    public void setResetPasswordButtonUrlBytes(ByteString byteString) {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.resetPasswordButtonUrl_ = byteString.toStringUtf8();
    }

    /* access modifiers changed from: private */
    public void setUsernameLabel(String str) {
        str.getClass();
        this.usernameLabel_ = str;
    }

    /* access modifiers changed from: private */
    public void setUsernameLabelBytes(ByteString byteString) {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.usernameLabel_ = byteString.toStringUtf8();
    }

    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (sf.f23282a[methodToInvoke.ordinal()]) {
            case 1:
                return new TrustedAuth$InstitutionConfig();
            case 2:
                return new a();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0000\u0001\b\u0005\u0000\u0000\u0000\u0001Ȉ\u0005Ȉ\u0006Ȉ\u0007Ȉ\b\t", new Object[]{"institutionId_", "usernameLabel_", "passwordLabel_", "resetPasswordButtonUrl_", "renderedInstitution_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<TrustedAuth$InstitutionConfig> parser = PARSER;
                if (parser == null) {
                    synchronized (TrustedAuth$InstitutionConfig.class) {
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

    public String getInstitutionId() {
        return this.institutionId_;
    }

    public ByteString getInstitutionIdBytes() {
        return ByteString.copyFromUtf8(this.institutionId_);
    }

    public String getPasswordLabel() {
        return this.passwordLabel_;
    }

    public ByteString getPasswordLabelBytes() {
        return ByteString.copyFromUtf8(this.passwordLabel_);
    }

    public Common$RenderedInstitution getRenderedInstitution() {
        Common$RenderedInstitution common$RenderedInstitution = this.renderedInstitution_;
        return common$RenderedInstitution == null ? Common$RenderedInstitution.getDefaultInstance() : common$RenderedInstitution;
    }

    public String getResetPasswordButtonUrl() {
        return this.resetPasswordButtonUrl_;
    }

    public ByteString getResetPasswordButtonUrlBytes() {
        return ByteString.copyFromUtf8(this.resetPasswordButtonUrl_);
    }

    public String getUsernameLabel() {
        return this.usernameLabel_;
    }

    public ByteString getUsernameLabelBytes() {
        return ByteString.copyFromUtf8(this.usernameLabel_);
    }

    public boolean hasRenderedInstitution() {
        return this.renderedInstitution_ != null;
    }

    public static a newBuilder(TrustedAuth$InstitutionConfig trustedAuth$InstitutionConfig) {
        return (a) DEFAULT_INSTANCE.createBuilder(trustedAuth$InstitutionConfig);
    }

    public static TrustedAuth$InstitutionConfig parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (TrustedAuth$InstitutionConfig) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static TrustedAuth$InstitutionConfig parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return (TrustedAuth$InstitutionConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static TrustedAuth$InstitutionConfig parseFrom(ByteString byteString) {
        return (TrustedAuth$InstitutionConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static TrustedAuth$InstitutionConfig parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return (TrustedAuth$InstitutionConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static TrustedAuth$InstitutionConfig parseFrom(byte[] bArr) {
        return (TrustedAuth$InstitutionConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static TrustedAuth$InstitutionConfig parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
        return (TrustedAuth$InstitutionConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static TrustedAuth$InstitutionConfig parseFrom(InputStream inputStream) {
        return (TrustedAuth$InstitutionConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static TrustedAuth$InstitutionConfig parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (TrustedAuth$InstitutionConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static TrustedAuth$InstitutionConfig parseFrom(CodedInputStream codedInputStream) {
        return (TrustedAuth$InstitutionConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static TrustedAuth$InstitutionConfig parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (TrustedAuth$InstitutionConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
