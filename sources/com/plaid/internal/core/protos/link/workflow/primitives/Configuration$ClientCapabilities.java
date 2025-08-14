package com.plaid.internal.core.protos.link.workflow.primitives;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;
import com.plaid.internal.b3;
import com.plaid.internal.z2;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

public final class Configuration$ClientCapabilities extends GeneratedMessageLite<Configuration$ClientCapabilities, a> implements MessageLiteOrBuilder {
    /* access modifiers changed from: private */
    public static final Configuration$ClientCapabilities DEFAULT_INSTANCE;
    public static final int DETECTED_WEB3_WALLET_IDS_FIELD_NUMBER = 3;
    public static final int DISABLE_CUSTOM_TABS_FIELD_NUMBER = 4;
    public static final int INCREMENTAL_CALLBACK_SUPPORT_FIELD_NUMBER = 2;
    private static volatile Parser<Configuration$ClientCapabilities> PARSER = null;
    public static final int SUPPORTS_INCREMENTAL_RESULTS_FIELD_NUMBER = 1;
    private Internal.ProtobufList<String> detectedWeb3WalletIds_ = GeneratedMessageLite.emptyProtobufList();
    private boolean disableCustomTabs_;
    private int incrementalCallbackSupport_;
    private boolean supportsIncrementalResults_;

    public static final class a extends GeneratedMessageLite.Builder<Configuration$ClientCapabilities, a> implements MessageLiteOrBuilder {
        public a() {
            super(Configuration$ClientCapabilities.DEFAULT_INSTANCE);
        }

        public a a(boolean z10) {
            copyOnWrite();
            ((Configuration$ClientCapabilities) this.instance).setDisableCustomTabs(z10);
            return this;
        }
    }

    static {
        Configuration$ClientCapabilities configuration$ClientCapabilities = new Configuration$ClientCapabilities();
        DEFAULT_INSTANCE = configuration$ClientCapabilities;
        GeneratedMessageLite.registerDefaultInstance(Configuration$ClientCapabilities.class, configuration$ClientCapabilities);
    }

    private Configuration$ClientCapabilities() {
    }

    /* access modifiers changed from: private */
    public void addAllDetectedWeb3WalletIds(Iterable<String> iterable) {
        ensureDetectedWeb3WalletIdsIsMutable();
        AbstractMessageLite.addAll(iterable, this.detectedWeb3WalletIds_);
    }

    /* access modifiers changed from: private */
    public void addDetectedWeb3WalletIds(String str) {
        str.getClass();
        ensureDetectedWeb3WalletIdsIsMutable();
        this.detectedWeb3WalletIds_.add(str);
    }

    /* access modifiers changed from: private */
    public void addDetectedWeb3WalletIdsBytes(ByteString byteString) {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        ensureDetectedWeb3WalletIdsIsMutable();
        this.detectedWeb3WalletIds_.add(byteString.toStringUtf8());
    }

    /* access modifiers changed from: private */
    public void clearDetectedWeb3WalletIds() {
        this.detectedWeb3WalletIds_ = GeneratedMessageLite.emptyProtobufList();
    }

    /* access modifiers changed from: private */
    public void clearDisableCustomTabs() {
        this.disableCustomTabs_ = false;
    }

    /* access modifiers changed from: private */
    public void clearIncrementalCallbackSupport() {
        this.incrementalCallbackSupport_ = 0;
    }

    /* access modifiers changed from: private */
    public void clearSupportsIncrementalResults() {
        this.supportsIncrementalResults_ = false;
    }

    private void ensureDetectedWeb3WalletIdsIsMutable() {
        Internal.ProtobufList<String> protobufList = this.detectedWeb3WalletIds_;
        if (!protobufList.isModifiable()) {
            this.detectedWeb3WalletIds_ = GeneratedMessageLite.mutableCopy(protobufList);
        }
    }

    public static Configuration$ClientCapabilities getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static a newBuilder() {
        return (a) DEFAULT_INSTANCE.createBuilder();
    }

    public static Configuration$ClientCapabilities parseDelimitedFrom(InputStream inputStream) {
        return (Configuration$ClientCapabilities) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Configuration$ClientCapabilities parseFrom(ByteBuffer byteBuffer) {
        return (Configuration$ClientCapabilities) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<Configuration$ClientCapabilities> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* access modifiers changed from: private */
    public void setDetectedWeb3WalletIds(int i10, String str) {
        str.getClass();
        ensureDetectedWeb3WalletIdsIsMutable();
        this.detectedWeb3WalletIds_.set(i10, str);
    }

    /* access modifiers changed from: private */
    public void setDisableCustomTabs(boolean z10) {
        this.disableCustomTabs_ = z10;
    }

    /* access modifiers changed from: private */
    public void setIncrementalCallbackSupport(b3 b3Var) {
        this.incrementalCallbackSupport_ = b3Var.getNumber();
    }

    /* access modifiers changed from: private */
    public void setIncrementalCallbackSupportValue(int i10) {
        this.incrementalCallbackSupport_ = i10;
    }

    /* access modifiers changed from: private */
    public void setSupportsIncrementalResults(boolean z10) {
        this.supportsIncrementalResults_ = z10;
    }

    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (z2.f23670a[methodToInvoke.ordinal()]) {
            case 1:
                return new Configuration$ClientCapabilities();
            case 2:
                return new a();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0001\u0000\u0001\u0007\u0002\f\u0003Ț\u0004\u0007", new Object[]{"supportsIncrementalResults_", "incrementalCallbackSupport_", "detectedWeb3WalletIds_", "disableCustomTabs_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<Configuration$ClientCapabilities> parser = PARSER;
                if (parser == null) {
                    synchronized (Configuration$ClientCapabilities.class) {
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

    public String getDetectedWeb3WalletIds(int i10) {
        return this.detectedWeb3WalletIds_.get(i10);
    }

    public ByteString getDetectedWeb3WalletIdsBytes(int i10) {
        return ByteString.copyFromUtf8(this.detectedWeb3WalletIds_.get(i10));
    }

    public int getDetectedWeb3WalletIdsCount() {
        return this.detectedWeb3WalletIds_.size();
    }

    public List<String> getDetectedWeb3WalletIdsList() {
        return this.detectedWeb3WalletIds_;
    }

    public boolean getDisableCustomTabs() {
        return this.disableCustomTabs_;
    }

    public b3 getIncrementalCallbackSupport() {
        b3 forNumber = b3.forNumber(this.incrementalCallbackSupport_);
        if (forNumber == null) {
            return b3.UNRECOGNIZED;
        }
        return forNumber;
    }

    public int getIncrementalCallbackSupportValue() {
        return this.incrementalCallbackSupport_;
    }

    public boolean getSupportsIncrementalResults() {
        return this.supportsIncrementalResults_;
    }

    public static a newBuilder(Configuration$ClientCapabilities configuration$ClientCapabilities) {
        return (a) DEFAULT_INSTANCE.createBuilder(configuration$ClientCapabilities);
    }

    public static Configuration$ClientCapabilities parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (Configuration$ClientCapabilities) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static Configuration$ClientCapabilities parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return (Configuration$ClientCapabilities) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static Configuration$ClientCapabilities parseFrom(ByteString byteString) {
        return (Configuration$ClientCapabilities) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static Configuration$ClientCapabilities parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return (Configuration$ClientCapabilities) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static Configuration$ClientCapabilities parseFrom(byte[] bArr) {
        return (Configuration$ClientCapabilities) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static Configuration$ClientCapabilities parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
        return (Configuration$ClientCapabilities) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static Configuration$ClientCapabilities parseFrom(InputStream inputStream) {
        return (Configuration$ClientCapabilities) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Configuration$ClientCapabilities parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (Configuration$ClientCapabilities) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static Configuration$ClientCapabilities parseFrom(CodedInputStream codedInputStream) {
        return (Configuration$ClientCapabilities) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static Configuration$ClientCapabilities parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (Configuration$ClientCapabilities) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
