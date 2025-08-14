package com.plaid.internal.core.protos.analyticalcore;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;
import com.plaid.internal.core.protos.analyticalcore.Analytical$UsageRestrictionFilterFeatureNames;
import com.plaid.internal.d;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

public final class Analytical$UsageRestrictionConfiguration extends GeneratedMessageLite<Analytical$UsageRestrictionConfiguration, a> implements MessageLiteOrBuilder {
    /* access modifiers changed from: private */
    public static final Analytical$UsageRestrictionConfiguration DEFAULT_INSTANCE;
    private static volatile Parser<Analytical$UsageRestrictionConfiguration> PARSER = null;
    public static final int UNIQUE_ID_COLUMN_NAME_FIELD_NUMBER = 3;
    public static final int USAGE_RESTRICTION_FILTER_FEATURE_NAMES_FIELD_NUMBER = 1;
    public static final int USAGE_RESTRICTION_JOIN_CONFIGURATIONS_FIELD_NUMBER = 2;
    private String uniqueIdColumnName_ = "";
    private Analytical$UsageRestrictionFilterFeatureNames usageRestrictionFilterFeatureNames_;
    private Internal.ProtobufList<Analytical$UsageRestrictionJoinConfiguration> usageRestrictionJoinConfigurations_ = GeneratedMessageLite.emptyProtobufList();

    public static final class a extends GeneratedMessageLite.Builder<Analytical$UsageRestrictionConfiguration, a> implements MessageLiteOrBuilder {
        public a() {
            super(Analytical$UsageRestrictionConfiguration.DEFAULT_INSTANCE);
        }
    }

    static {
        Analytical$UsageRestrictionConfiguration analytical$UsageRestrictionConfiguration = new Analytical$UsageRestrictionConfiguration();
        DEFAULT_INSTANCE = analytical$UsageRestrictionConfiguration;
        GeneratedMessageLite.registerDefaultInstance(Analytical$UsageRestrictionConfiguration.class, analytical$UsageRestrictionConfiguration);
    }

    private Analytical$UsageRestrictionConfiguration() {
    }

    /* access modifiers changed from: private */
    public void addAllUsageRestrictionJoinConfigurations(Iterable<? extends Analytical$UsageRestrictionJoinConfiguration> iterable) {
        ensureUsageRestrictionJoinConfigurationsIsMutable();
        AbstractMessageLite.addAll(iterable, this.usageRestrictionJoinConfigurations_);
    }

    /* access modifiers changed from: private */
    public void addUsageRestrictionJoinConfigurations(Analytical$UsageRestrictionJoinConfiguration analytical$UsageRestrictionJoinConfiguration) {
        analytical$UsageRestrictionJoinConfiguration.getClass();
        ensureUsageRestrictionJoinConfigurationsIsMutable();
        this.usageRestrictionJoinConfigurations_.add(analytical$UsageRestrictionJoinConfiguration);
    }

    /* access modifiers changed from: private */
    public void clearUniqueIdColumnName() {
        this.uniqueIdColumnName_ = getDefaultInstance().getUniqueIdColumnName();
    }

    /* access modifiers changed from: private */
    public void clearUsageRestrictionFilterFeatureNames() {
        this.usageRestrictionFilterFeatureNames_ = null;
    }

    /* access modifiers changed from: private */
    public void clearUsageRestrictionJoinConfigurations() {
        this.usageRestrictionJoinConfigurations_ = GeneratedMessageLite.emptyProtobufList();
    }

    private void ensureUsageRestrictionJoinConfigurationsIsMutable() {
        Internal.ProtobufList<Analytical$UsageRestrictionJoinConfiguration> protobufList = this.usageRestrictionJoinConfigurations_;
        if (!protobufList.isModifiable()) {
            this.usageRestrictionJoinConfigurations_ = GeneratedMessageLite.mutableCopy(protobufList);
        }
    }

    public static Analytical$UsageRestrictionConfiguration getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* access modifiers changed from: private */
    public void mergeUsageRestrictionFilterFeatureNames(Analytical$UsageRestrictionFilterFeatureNames analytical$UsageRestrictionFilterFeatureNames) {
        analytical$UsageRestrictionFilterFeatureNames.getClass();
        Analytical$UsageRestrictionFilterFeatureNames analytical$UsageRestrictionFilterFeatureNames2 = this.usageRestrictionFilterFeatureNames_;
        if (analytical$UsageRestrictionFilterFeatureNames2 == null || analytical$UsageRestrictionFilterFeatureNames2 == Analytical$UsageRestrictionFilterFeatureNames.getDefaultInstance()) {
            this.usageRestrictionFilterFeatureNames_ = analytical$UsageRestrictionFilterFeatureNames;
        } else {
            this.usageRestrictionFilterFeatureNames_ = (Analytical$UsageRestrictionFilterFeatureNames) ((Analytical$UsageRestrictionFilterFeatureNames.a) Analytical$UsageRestrictionFilterFeatureNames.newBuilder(this.usageRestrictionFilterFeatureNames_).mergeFrom(analytical$UsageRestrictionFilterFeatureNames)).buildPartial();
        }
    }

    public static a newBuilder() {
        return (a) DEFAULT_INSTANCE.createBuilder();
    }

    public static Analytical$UsageRestrictionConfiguration parseDelimitedFrom(InputStream inputStream) {
        return (Analytical$UsageRestrictionConfiguration) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Analytical$UsageRestrictionConfiguration parseFrom(ByteBuffer byteBuffer) {
        return (Analytical$UsageRestrictionConfiguration) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<Analytical$UsageRestrictionConfiguration> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* access modifiers changed from: private */
    public void removeUsageRestrictionJoinConfigurations(int i10) {
        ensureUsageRestrictionJoinConfigurationsIsMutable();
        this.usageRestrictionJoinConfigurations_.remove(i10);
    }

    /* access modifiers changed from: private */
    public void setUniqueIdColumnName(String str) {
        str.getClass();
        this.uniqueIdColumnName_ = str;
    }

    /* access modifiers changed from: private */
    public void setUniqueIdColumnNameBytes(ByteString byteString) {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.uniqueIdColumnName_ = byteString.toStringUtf8();
    }

    /* access modifiers changed from: private */
    public void setUsageRestrictionFilterFeatureNames(Analytical$UsageRestrictionFilterFeatureNames analytical$UsageRestrictionFilterFeatureNames) {
        analytical$UsageRestrictionFilterFeatureNames.getClass();
        this.usageRestrictionFilterFeatureNames_ = analytical$UsageRestrictionFilterFeatureNames;
    }

    /* access modifiers changed from: private */
    public void setUsageRestrictionJoinConfigurations(int i10, Analytical$UsageRestrictionJoinConfiguration analytical$UsageRestrictionJoinConfiguration) {
        analytical$UsageRestrictionJoinConfiguration.getClass();
        ensureUsageRestrictionJoinConfigurationsIsMutable();
        this.usageRestrictionJoinConfigurations_.set(i10, analytical$UsageRestrictionJoinConfiguration);
    }

    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (com.plaid.internal.a.f21447a[methodToInvoke.ordinal()]) {
            case 1:
                return new Analytical$UsageRestrictionConfiguration();
            case 2:
                return new a();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0001\u0000\u0001\t\u0002\u001b\u0003Ȉ", new Object[]{"usageRestrictionFilterFeatureNames_", "usageRestrictionJoinConfigurations_", Analytical$UsageRestrictionJoinConfiguration.class, "uniqueIdColumnName_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<Analytical$UsageRestrictionConfiguration> parser = PARSER;
                if (parser == null) {
                    synchronized (Analytical$UsageRestrictionConfiguration.class) {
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

    public String getUniqueIdColumnName() {
        return this.uniqueIdColumnName_;
    }

    public ByteString getUniqueIdColumnNameBytes() {
        return ByteString.copyFromUtf8(this.uniqueIdColumnName_);
    }

    public Analytical$UsageRestrictionFilterFeatureNames getUsageRestrictionFilterFeatureNames() {
        Analytical$UsageRestrictionFilterFeatureNames analytical$UsageRestrictionFilterFeatureNames = this.usageRestrictionFilterFeatureNames_;
        return analytical$UsageRestrictionFilterFeatureNames == null ? Analytical$UsageRestrictionFilterFeatureNames.getDefaultInstance() : analytical$UsageRestrictionFilterFeatureNames;
    }

    public Analytical$UsageRestrictionJoinConfiguration getUsageRestrictionJoinConfigurations(int i10) {
        return this.usageRestrictionJoinConfigurations_.get(i10);
    }

    public int getUsageRestrictionJoinConfigurationsCount() {
        return this.usageRestrictionJoinConfigurations_.size();
    }

    public List<Analytical$UsageRestrictionJoinConfiguration> getUsageRestrictionJoinConfigurationsList() {
        return this.usageRestrictionJoinConfigurations_;
    }

    public d getUsageRestrictionJoinConfigurationsOrBuilder(int i10) {
        return this.usageRestrictionJoinConfigurations_.get(i10);
    }

    public List<? extends d> getUsageRestrictionJoinConfigurationsOrBuilderList() {
        return this.usageRestrictionJoinConfigurations_;
    }

    public boolean hasUsageRestrictionFilterFeatureNames() {
        return this.usageRestrictionFilterFeatureNames_ != null;
    }

    public static a newBuilder(Analytical$UsageRestrictionConfiguration analytical$UsageRestrictionConfiguration) {
        return (a) DEFAULT_INSTANCE.createBuilder(analytical$UsageRestrictionConfiguration);
    }

    public static Analytical$UsageRestrictionConfiguration parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (Analytical$UsageRestrictionConfiguration) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static Analytical$UsageRestrictionConfiguration parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return (Analytical$UsageRestrictionConfiguration) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static Analytical$UsageRestrictionConfiguration parseFrom(ByteString byteString) {
        return (Analytical$UsageRestrictionConfiguration) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    /* access modifiers changed from: private */
    public void addUsageRestrictionJoinConfigurations(int i10, Analytical$UsageRestrictionJoinConfiguration analytical$UsageRestrictionJoinConfiguration) {
        analytical$UsageRestrictionJoinConfiguration.getClass();
        ensureUsageRestrictionJoinConfigurationsIsMutable();
        this.usageRestrictionJoinConfigurations_.add(i10, analytical$UsageRestrictionJoinConfiguration);
    }

    public static Analytical$UsageRestrictionConfiguration parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return (Analytical$UsageRestrictionConfiguration) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static Analytical$UsageRestrictionConfiguration parseFrom(byte[] bArr) {
        return (Analytical$UsageRestrictionConfiguration) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static Analytical$UsageRestrictionConfiguration parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
        return (Analytical$UsageRestrictionConfiguration) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static Analytical$UsageRestrictionConfiguration parseFrom(InputStream inputStream) {
        return (Analytical$UsageRestrictionConfiguration) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Analytical$UsageRestrictionConfiguration parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (Analytical$UsageRestrictionConfiguration) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static Analytical$UsageRestrictionConfiguration parseFrom(CodedInputStream codedInputStream) {
        return (Analytical$UsageRestrictionConfiguration) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static Analytical$UsageRestrictionConfiguration parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (Analytical$UsageRestrictionConfiguration) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
