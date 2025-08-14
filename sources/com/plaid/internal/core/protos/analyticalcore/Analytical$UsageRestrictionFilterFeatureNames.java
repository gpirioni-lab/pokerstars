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

public final class Analytical$UsageRestrictionFilterFeatureNames extends GeneratedMessageLite<Analytical$UsageRestrictionFilterFeatureNames, a> implements MessageLiteOrBuilder {
    public static final int CLIENT_ID_COLUMN_NAME_FIELD_NUMBER = 2;
    /* access modifiers changed from: private */
    public static final Analytical$UsageRestrictionFilterFeatureNames DEFAULT_INSTANCE;
    public static final int INSTITUTION_ID_COLUMN_NAME_FIELD_NUMBER = 3;
    public static final int ITEM_ID_COLUMN_NAME_FIELD_NUMBER = 1;
    private static volatile Parser<Analytical$UsageRestrictionFilterFeatureNames> PARSER;
    private String clientIdColumnName_ = "";
    private String institutionIdColumnName_ = "";
    private String itemIdColumnName_ = "";

    public static final class a extends GeneratedMessageLite.Builder<Analytical$UsageRestrictionFilterFeatureNames, a> implements MessageLiteOrBuilder {
        public a() {
            super(Analytical$UsageRestrictionFilterFeatureNames.DEFAULT_INSTANCE);
        }
    }

    static {
        Analytical$UsageRestrictionFilterFeatureNames analytical$UsageRestrictionFilterFeatureNames = new Analytical$UsageRestrictionFilterFeatureNames();
        DEFAULT_INSTANCE = analytical$UsageRestrictionFilterFeatureNames;
        GeneratedMessageLite.registerDefaultInstance(Analytical$UsageRestrictionFilterFeatureNames.class, analytical$UsageRestrictionFilterFeatureNames);
    }

    private Analytical$UsageRestrictionFilterFeatureNames() {
    }

    /* access modifiers changed from: private */
    public void clearClientIdColumnName() {
        this.clientIdColumnName_ = getDefaultInstance().getClientIdColumnName();
    }

    /* access modifiers changed from: private */
    public void clearInstitutionIdColumnName() {
        this.institutionIdColumnName_ = getDefaultInstance().getInstitutionIdColumnName();
    }

    /* access modifiers changed from: private */
    public void clearItemIdColumnName() {
        this.itemIdColumnName_ = getDefaultInstance().getItemIdColumnName();
    }

    public static Analytical$UsageRestrictionFilterFeatureNames getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static a newBuilder() {
        return (a) DEFAULT_INSTANCE.createBuilder();
    }

    public static Analytical$UsageRestrictionFilterFeatureNames parseDelimitedFrom(InputStream inputStream) {
        return (Analytical$UsageRestrictionFilterFeatureNames) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Analytical$UsageRestrictionFilterFeatureNames parseFrom(ByteBuffer byteBuffer) {
        return (Analytical$UsageRestrictionFilterFeatureNames) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<Analytical$UsageRestrictionFilterFeatureNames> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* access modifiers changed from: private */
    public void setClientIdColumnName(String str) {
        str.getClass();
        this.clientIdColumnName_ = str;
    }

    /* access modifiers changed from: private */
    public void setClientIdColumnNameBytes(ByteString byteString) {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.clientIdColumnName_ = byteString.toStringUtf8();
    }

    /* access modifiers changed from: private */
    public void setInstitutionIdColumnName(String str) {
        str.getClass();
        this.institutionIdColumnName_ = str;
    }

    /* access modifiers changed from: private */
    public void setInstitutionIdColumnNameBytes(ByteString byteString) {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.institutionIdColumnName_ = byteString.toStringUtf8();
    }

    /* access modifiers changed from: private */
    public void setItemIdColumnName(String str) {
        str.getClass();
        this.itemIdColumnName_ = str;
    }

    /* access modifiers changed from: private */
    public void setItemIdColumnNameBytes(ByteString byteString) {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.itemIdColumnName_ = byteString.toStringUtf8();
    }

    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (com.plaid.internal.a.f21447a[methodToInvoke.ordinal()]) {
            case 1:
                return new Analytical$UsageRestrictionFilterFeatureNames();
            case 2:
                return new a();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003Ȉ", new Object[]{"itemIdColumnName_", "clientIdColumnName_", "institutionIdColumnName_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<Analytical$UsageRestrictionFilterFeatureNames> parser = PARSER;
                if (parser == null) {
                    synchronized (Analytical$UsageRestrictionFilterFeatureNames.class) {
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

    public String getClientIdColumnName() {
        return this.clientIdColumnName_;
    }

    public ByteString getClientIdColumnNameBytes() {
        return ByteString.copyFromUtf8(this.clientIdColumnName_);
    }

    public String getInstitutionIdColumnName() {
        return this.institutionIdColumnName_;
    }

    public ByteString getInstitutionIdColumnNameBytes() {
        return ByteString.copyFromUtf8(this.institutionIdColumnName_);
    }

    public String getItemIdColumnName() {
        return this.itemIdColumnName_;
    }

    public ByteString getItemIdColumnNameBytes() {
        return ByteString.copyFromUtf8(this.itemIdColumnName_);
    }

    public static a newBuilder(Analytical$UsageRestrictionFilterFeatureNames analytical$UsageRestrictionFilterFeatureNames) {
        return (a) DEFAULT_INSTANCE.createBuilder(analytical$UsageRestrictionFilterFeatureNames);
    }

    public static Analytical$UsageRestrictionFilterFeatureNames parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (Analytical$UsageRestrictionFilterFeatureNames) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static Analytical$UsageRestrictionFilterFeatureNames parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return (Analytical$UsageRestrictionFilterFeatureNames) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static Analytical$UsageRestrictionFilterFeatureNames parseFrom(ByteString byteString) {
        return (Analytical$UsageRestrictionFilterFeatureNames) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static Analytical$UsageRestrictionFilterFeatureNames parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return (Analytical$UsageRestrictionFilterFeatureNames) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static Analytical$UsageRestrictionFilterFeatureNames parseFrom(byte[] bArr) {
        return (Analytical$UsageRestrictionFilterFeatureNames) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static Analytical$UsageRestrictionFilterFeatureNames parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
        return (Analytical$UsageRestrictionFilterFeatureNames) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static Analytical$UsageRestrictionFilterFeatureNames parseFrom(InputStream inputStream) {
        return (Analytical$UsageRestrictionFilterFeatureNames) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Analytical$UsageRestrictionFilterFeatureNames parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (Analytical$UsageRestrictionFilterFeatureNames) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static Analytical$UsageRestrictionFilterFeatureNames parseFrom(CodedInputStream codedInputStream) {
        return (Analytical$UsageRestrictionFilterFeatureNames) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static Analytical$UsageRestrictionFilterFeatureNames parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (Analytical$UsageRestrictionFilterFeatureNames) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
