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

public final class Analytical$DataLakeDataset extends GeneratedMessageLite<Analytical$DataLakeDataset, a> implements MessageLiteOrBuilder {
    public static final int BATCH_DATASET_NAMESPACE_FIELD_NUMBER = 1;
    public static final int BATCH_DATASET_TABLE_NAME_FIELD_NUMBER = 2;
    /* access modifiers changed from: private */
    public static final Analytical$DataLakeDataset DEFAULT_INSTANCE;
    private static volatile Parser<Analytical$DataLakeDataset> PARSER;
    private String batchDatasetNamespace_ = "";
    private String batchDatasetTableName_ = "";

    public static final class a extends GeneratedMessageLite.Builder<Analytical$DataLakeDataset, a> implements MessageLiteOrBuilder {
        public a() {
            super(Analytical$DataLakeDataset.DEFAULT_INSTANCE);
        }
    }

    static {
        Analytical$DataLakeDataset analytical$DataLakeDataset = new Analytical$DataLakeDataset();
        DEFAULT_INSTANCE = analytical$DataLakeDataset;
        GeneratedMessageLite.registerDefaultInstance(Analytical$DataLakeDataset.class, analytical$DataLakeDataset);
    }

    private Analytical$DataLakeDataset() {
    }

    /* access modifiers changed from: private */
    public void clearBatchDatasetNamespace() {
        this.batchDatasetNamespace_ = getDefaultInstance().getBatchDatasetNamespace();
    }

    /* access modifiers changed from: private */
    public void clearBatchDatasetTableName() {
        this.batchDatasetTableName_ = getDefaultInstance().getBatchDatasetTableName();
    }

    public static Analytical$DataLakeDataset getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static a newBuilder() {
        return (a) DEFAULT_INSTANCE.createBuilder();
    }

    public static Analytical$DataLakeDataset parseDelimitedFrom(InputStream inputStream) {
        return (Analytical$DataLakeDataset) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Analytical$DataLakeDataset parseFrom(ByteBuffer byteBuffer) {
        return (Analytical$DataLakeDataset) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<Analytical$DataLakeDataset> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* access modifiers changed from: private */
    public void setBatchDatasetNamespace(String str) {
        str.getClass();
        this.batchDatasetNamespace_ = str;
    }

    /* access modifiers changed from: private */
    public void setBatchDatasetNamespaceBytes(ByteString byteString) {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.batchDatasetNamespace_ = byteString.toStringUtf8();
    }

    /* access modifiers changed from: private */
    public void setBatchDatasetTableName(String str) {
        str.getClass();
        this.batchDatasetTableName_ = str;
    }

    /* access modifiers changed from: private */
    public void setBatchDatasetTableNameBytes(ByteString byteString) {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.batchDatasetTableName_ = byteString.toStringUtf8();
    }

    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (com.plaid.internal.a.f21447a[methodToInvoke.ordinal()]) {
            case 1:
                return new Analytical$DataLakeDataset();
            case 2:
                return new a();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ", new Object[]{"batchDatasetNamespace_", "batchDatasetTableName_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<Analytical$DataLakeDataset> parser = PARSER;
                if (parser == null) {
                    synchronized (Analytical$DataLakeDataset.class) {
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

    public String getBatchDatasetNamespace() {
        return this.batchDatasetNamespace_;
    }

    public ByteString getBatchDatasetNamespaceBytes() {
        return ByteString.copyFromUtf8(this.batchDatasetNamespace_);
    }

    public String getBatchDatasetTableName() {
        return this.batchDatasetTableName_;
    }

    public ByteString getBatchDatasetTableNameBytes() {
        return ByteString.copyFromUtf8(this.batchDatasetTableName_);
    }

    public static a newBuilder(Analytical$DataLakeDataset analytical$DataLakeDataset) {
        return (a) DEFAULT_INSTANCE.createBuilder(analytical$DataLakeDataset);
    }

    public static Analytical$DataLakeDataset parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (Analytical$DataLakeDataset) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static Analytical$DataLakeDataset parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return (Analytical$DataLakeDataset) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static Analytical$DataLakeDataset parseFrom(ByteString byteString) {
        return (Analytical$DataLakeDataset) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static Analytical$DataLakeDataset parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return (Analytical$DataLakeDataset) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static Analytical$DataLakeDataset parseFrom(byte[] bArr) {
        return (Analytical$DataLakeDataset) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static Analytical$DataLakeDataset parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
        return (Analytical$DataLakeDataset) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static Analytical$DataLakeDataset parseFrom(InputStream inputStream) {
        return (Analytical$DataLakeDataset) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Analytical$DataLakeDataset parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (Analytical$DataLakeDataset) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static Analytical$DataLakeDataset parseFrom(CodedInputStream codedInputStream) {
        return (Analytical$DataLakeDataset) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static Analytical$DataLakeDataset parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (Analytical$DataLakeDataset) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
