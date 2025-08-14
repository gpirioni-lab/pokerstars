package com.plaid.internal.core.protos.link.workflow.nodes.panes;

import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;
import com.plaid.internal.x1;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class Common$AutoLoginOpenOptions extends GeneratedMessageLite<Common$AutoLoginOpenOptions, a> implements MessageLiteOrBuilder {
    /* access modifiers changed from: private */
    public static final Common$AutoLoginOpenOptions DEFAULT_INSTANCE;
    public static final int DELAY_MS_FIELD_NUMBER = 1;
    private static volatile Parser<Common$AutoLoginOpenOptions> PARSER;
    private int delayMs_;

    public static final class a extends GeneratedMessageLite.Builder<Common$AutoLoginOpenOptions, a> implements MessageLiteOrBuilder {
        public a() {
            super(Common$AutoLoginOpenOptions.DEFAULT_INSTANCE);
        }
    }

    static {
        Common$AutoLoginOpenOptions common$AutoLoginOpenOptions = new Common$AutoLoginOpenOptions();
        DEFAULT_INSTANCE = common$AutoLoginOpenOptions;
        GeneratedMessageLite.registerDefaultInstance(Common$AutoLoginOpenOptions.class, common$AutoLoginOpenOptions);
    }

    private Common$AutoLoginOpenOptions() {
    }

    /* access modifiers changed from: private */
    public void clearDelayMs() {
        this.delayMs_ = 0;
    }

    public static Common$AutoLoginOpenOptions getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static a newBuilder() {
        return (a) DEFAULT_INSTANCE.createBuilder();
    }

    public static Common$AutoLoginOpenOptions parseDelimitedFrom(InputStream inputStream) {
        return (Common$AutoLoginOpenOptions) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Common$AutoLoginOpenOptions parseFrom(ByteBuffer byteBuffer) {
        return (Common$AutoLoginOpenOptions) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<Common$AutoLoginOpenOptions> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* access modifiers changed from: private */
    public void setDelayMs(int i10) {
        this.delayMs_ = i10;
    }

    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (x1.f23595a[methodToInvoke.ordinal()]) {
            case 1:
                return new Common$AutoLoginOpenOptions();
            case 2:
                return new a();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0004", new Object[]{"delayMs_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<Common$AutoLoginOpenOptions> parser = PARSER;
                if (parser == null) {
                    synchronized (Common$AutoLoginOpenOptions.class) {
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

    public int getDelayMs() {
        return this.delayMs_;
    }

    public static a newBuilder(Common$AutoLoginOpenOptions common$AutoLoginOpenOptions) {
        return (a) DEFAULT_INSTANCE.createBuilder(common$AutoLoginOpenOptions);
    }

    public static Common$AutoLoginOpenOptions parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (Common$AutoLoginOpenOptions) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static Common$AutoLoginOpenOptions parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return (Common$AutoLoginOpenOptions) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static Common$AutoLoginOpenOptions parseFrom(ByteString byteString) {
        return (Common$AutoLoginOpenOptions) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static Common$AutoLoginOpenOptions parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return (Common$AutoLoginOpenOptions) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static Common$AutoLoginOpenOptions parseFrom(byte[] bArr) {
        return (Common$AutoLoginOpenOptions) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static Common$AutoLoginOpenOptions parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
        return (Common$AutoLoginOpenOptions) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static Common$AutoLoginOpenOptions parseFrom(InputStream inputStream) {
        return (Common$AutoLoginOpenOptions) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Common$AutoLoginOpenOptions parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (Common$AutoLoginOpenOptions) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static Common$AutoLoginOpenOptions parseFrom(CodedInputStream codedInputStream) {
        return (Common$AutoLoginOpenOptions) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static Common$AutoLoginOpenOptions parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (Common$AutoLoginOpenOptions) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
