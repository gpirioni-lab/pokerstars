package com.plaid.internal.core.protos.link.api;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;
import com.plaid.internal.yg;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class Workflow$LinkWorkflowEnabledResponse extends GeneratedMessageLite<Workflow$LinkWorkflowEnabledResponse, a> implements MessageLiteOrBuilder {
    /* access modifiers changed from: private */
    public static final Workflow$LinkWorkflowEnabledResponse DEFAULT_INSTANCE;
    public static final int IS_ENABLED_FIELD_NUMBER = 1;
    public static final int LAMBDA_VIEWER_REQUEST_DATA_FIELD_NUMBER = 5;
    public static final int LATENCY_VARIATION_FIELD_NUMBER = 6;
    private static volatile Parser<Workflow$LinkWorkflowEnabledResponse> PARSER = null;
    public static final int REQUEST_ID_FIELD_NUMBER = 2;
    public static final int VARIATION_FIELD_NUMBER = 4;
    private boolean isEnabled_;
    private LambdaViewerRequestData lambdaViewerRequestData_;
    private String latencyVariation_ = "";
    private String requestId_ = "";
    private String variation_ = "";

    public static final class LambdaViewerRequestData extends GeneratedMessageLite<LambdaViewerRequestData, a> implements MessageLiteOrBuilder {
        public static final int CONTENT_SECURITY_POLICY_FRAME_ANCESTORS_FIELD_NUMBER = 1;
        /* access modifiers changed from: private */
        public static final LambdaViewerRequestData DEFAULT_INSTANCE;
        private static volatile Parser<LambdaViewerRequestData> PARSER;
        private String contentSecurityPolicyFrameAncestors_ = "";

        public static final class a extends GeneratedMessageLite.Builder<LambdaViewerRequestData, a> implements MessageLiteOrBuilder {
            public a() {
                super(LambdaViewerRequestData.DEFAULT_INSTANCE);
            }
        }

        static {
            LambdaViewerRequestData lambdaViewerRequestData = new LambdaViewerRequestData();
            DEFAULT_INSTANCE = lambdaViewerRequestData;
            GeneratedMessageLite.registerDefaultInstance(LambdaViewerRequestData.class, lambdaViewerRequestData);
        }

        private LambdaViewerRequestData() {
        }

        /* access modifiers changed from: private */
        public void clearContentSecurityPolicyFrameAncestors() {
            this.contentSecurityPolicyFrameAncestors_ = getDefaultInstance().getContentSecurityPolicyFrameAncestors();
        }

        public static LambdaViewerRequestData getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static a newBuilder() {
            return (a) DEFAULT_INSTANCE.createBuilder();
        }

        public static LambdaViewerRequestData parseDelimitedFrom(InputStream inputStream) {
            return (LambdaViewerRequestData) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static LambdaViewerRequestData parseFrom(ByteBuffer byteBuffer) {
            return (LambdaViewerRequestData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<LambdaViewerRequestData> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* access modifiers changed from: private */
        public void setContentSecurityPolicyFrameAncestors(String str) {
            str.getClass();
            this.contentSecurityPolicyFrameAncestors_ = str;
        }

        /* access modifiers changed from: private */
        public void setContentSecurityPolicyFrameAncestorsBytes(ByteString byteString) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.contentSecurityPolicyFrameAncestors_ = byteString.toStringUtf8();
        }

        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            switch (yg.f23667a[methodToInvoke.ordinal()]) {
                case 1:
                    return new LambdaViewerRequestData();
                case 2:
                    return new a();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001Ȉ", new Object[]{"contentSecurityPolicyFrameAncestors_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<LambdaViewerRequestData> parser = PARSER;
                    if (parser == null) {
                        synchronized (LambdaViewerRequestData.class) {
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

        public String getContentSecurityPolicyFrameAncestors() {
            return this.contentSecurityPolicyFrameAncestors_;
        }

        public ByteString getContentSecurityPolicyFrameAncestorsBytes() {
            return ByteString.copyFromUtf8(this.contentSecurityPolicyFrameAncestors_);
        }

        public static a newBuilder(LambdaViewerRequestData lambdaViewerRequestData) {
            return (a) DEFAULT_INSTANCE.createBuilder(lambdaViewerRequestData);
        }

        public static LambdaViewerRequestData parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (LambdaViewerRequestData) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static LambdaViewerRequestData parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (LambdaViewerRequestData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static LambdaViewerRequestData parseFrom(ByteString byteString) {
            return (LambdaViewerRequestData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static LambdaViewerRequestData parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (LambdaViewerRequestData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static LambdaViewerRequestData parseFrom(byte[] bArr) {
            return (LambdaViewerRequestData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static LambdaViewerRequestData parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (LambdaViewerRequestData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static LambdaViewerRequestData parseFrom(InputStream inputStream) {
            return (LambdaViewerRequestData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static LambdaViewerRequestData parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (LambdaViewerRequestData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static LambdaViewerRequestData parseFrom(CodedInputStream codedInputStream) {
            return (LambdaViewerRequestData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static LambdaViewerRequestData parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (LambdaViewerRequestData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public static final class a extends GeneratedMessageLite.Builder<Workflow$LinkWorkflowEnabledResponse, a> implements MessageLiteOrBuilder {
        public a() {
            super(Workflow$LinkWorkflowEnabledResponse.DEFAULT_INSTANCE);
        }
    }

    static {
        Workflow$LinkWorkflowEnabledResponse workflow$LinkWorkflowEnabledResponse = new Workflow$LinkWorkflowEnabledResponse();
        DEFAULT_INSTANCE = workflow$LinkWorkflowEnabledResponse;
        GeneratedMessageLite.registerDefaultInstance(Workflow$LinkWorkflowEnabledResponse.class, workflow$LinkWorkflowEnabledResponse);
    }

    private Workflow$LinkWorkflowEnabledResponse() {
    }

    /* access modifiers changed from: private */
    public void clearIsEnabled() {
        this.isEnabled_ = false;
    }

    /* access modifiers changed from: private */
    public void clearLambdaViewerRequestData() {
        this.lambdaViewerRequestData_ = null;
    }

    /* access modifiers changed from: private */
    public void clearLatencyVariation() {
        this.latencyVariation_ = getDefaultInstance().getLatencyVariation();
    }

    /* access modifiers changed from: private */
    public void clearRequestId() {
        this.requestId_ = getDefaultInstance().getRequestId();
    }

    /* access modifiers changed from: private */
    public void clearVariation() {
        this.variation_ = getDefaultInstance().getVariation();
    }

    public static Workflow$LinkWorkflowEnabledResponse getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* access modifiers changed from: private */
    public void mergeLambdaViewerRequestData(LambdaViewerRequestData lambdaViewerRequestData) {
        lambdaViewerRequestData.getClass();
        LambdaViewerRequestData lambdaViewerRequestData2 = this.lambdaViewerRequestData_;
        if (lambdaViewerRequestData2 == null || lambdaViewerRequestData2 == LambdaViewerRequestData.getDefaultInstance()) {
            this.lambdaViewerRequestData_ = lambdaViewerRequestData;
        } else {
            this.lambdaViewerRequestData_ = (LambdaViewerRequestData) ((LambdaViewerRequestData.a) LambdaViewerRequestData.newBuilder(this.lambdaViewerRequestData_).mergeFrom(lambdaViewerRequestData)).buildPartial();
        }
    }

    public static a newBuilder() {
        return (a) DEFAULT_INSTANCE.createBuilder();
    }

    public static Workflow$LinkWorkflowEnabledResponse parseDelimitedFrom(InputStream inputStream) {
        return (Workflow$LinkWorkflowEnabledResponse) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Workflow$LinkWorkflowEnabledResponse parseFrom(ByteBuffer byteBuffer) {
        return (Workflow$LinkWorkflowEnabledResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<Workflow$LinkWorkflowEnabledResponse> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* access modifiers changed from: private */
    public void setIsEnabled(boolean z10) {
        this.isEnabled_ = z10;
    }

    /* access modifiers changed from: private */
    public void setLambdaViewerRequestData(LambdaViewerRequestData lambdaViewerRequestData) {
        lambdaViewerRequestData.getClass();
        this.lambdaViewerRequestData_ = lambdaViewerRequestData;
    }

    /* access modifiers changed from: private */
    public void setLatencyVariation(String str) {
        str.getClass();
        this.latencyVariation_ = str;
    }

    /* access modifiers changed from: private */
    public void setLatencyVariationBytes(ByteString byteString) {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.latencyVariation_ = byteString.toStringUtf8();
    }

    /* access modifiers changed from: private */
    public void setRequestId(String str) {
        str.getClass();
        this.requestId_ = str;
    }

    /* access modifiers changed from: private */
    public void setRequestIdBytes(ByteString byteString) {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.requestId_ = byteString.toStringUtf8();
    }

    /* access modifiers changed from: private */
    public void setVariation(String str) {
        str.getClass();
        this.variation_ = str;
    }

    /* access modifiers changed from: private */
    public void setVariationBytes(ByteString byteString) {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.variation_ = byteString.toStringUtf8();
    }

    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (yg.f23667a[methodToInvoke.ordinal()]) {
            case 1:
                return new Workflow$LinkWorkflowEnabledResponse();
            case 2:
                return new a();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0000\u0001\u0006\u0005\u0000\u0000\u0000\u0001\u0007\u0002Ȉ\u0004Ȉ\u0005\t\u0006Ȉ", new Object[]{"isEnabled_", "requestId_", "variation_", "lambdaViewerRequestData_", "latencyVariation_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<Workflow$LinkWorkflowEnabledResponse> parser = PARSER;
                if (parser == null) {
                    synchronized (Workflow$LinkWorkflowEnabledResponse.class) {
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

    public boolean getIsEnabled() {
        return this.isEnabled_;
    }

    public LambdaViewerRequestData getLambdaViewerRequestData() {
        LambdaViewerRequestData lambdaViewerRequestData = this.lambdaViewerRequestData_;
        return lambdaViewerRequestData == null ? LambdaViewerRequestData.getDefaultInstance() : lambdaViewerRequestData;
    }

    public String getLatencyVariation() {
        return this.latencyVariation_;
    }

    public ByteString getLatencyVariationBytes() {
        return ByteString.copyFromUtf8(this.latencyVariation_);
    }

    public String getRequestId() {
        return this.requestId_;
    }

    public ByteString getRequestIdBytes() {
        return ByteString.copyFromUtf8(this.requestId_);
    }

    public String getVariation() {
        return this.variation_;
    }

    public ByteString getVariationBytes() {
        return ByteString.copyFromUtf8(this.variation_);
    }

    public boolean hasLambdaViewerRequestData() {
        return this.lambdaViewerRequestData_ != null;
    }

    public static a newBuilder(Workflow$LinkWorkflowEnabledResponse workflow$LinkWorkflowEnabledResponse) {
        return (a) DEFAULT_INSTANCE.createBuilder(workflow$LinkWorkflowEnabledResponse);
    }

    public static Workflow$LinkWorkflowEnabledResponse parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (Workflow$LinkWorkflowEnabledResponse) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static Workflow$LinkWorkflowEnabledResponse parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return (Workflow$LinkWorkflowEnabledResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static Workflow$LinkWorkflowEnabledResponse parseFrom(ByteString byteString) {
        return (Workflow$LinkWorkflowEnabledResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static Workflow$LinkWorkflowEnabledResponse parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return (Workflow$LinkWorkflowEnabledResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static Workflow$LinkWorkflowEnabledResponse parseFrom(byte[] bArr) {
        return (Workflow$LinkWorkflowEnabledResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static Workflow$LinkWorkflowEnabledResponse parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
        return (Workflow$LinkWorkflowEnabledResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static Workflow$LinkWorkflowEnabledResponse parseFrom(InputStream inputStream) {
        return (Workflow$LinkWorkflowEnabledResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Workflow$LinkWorkflowEnabledResponse parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (Workflow$LinkWorkflowEnabledResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static Workflow$LinkWorkflowEnabledResponse parseFrom(CodedInputStream codedInputStream) {
        return (Workflow$LinkWorkflowEnabledResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static Workflow$LinkWorkflowEnabledResponse parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (Workflow$LinkWorkflowEnabledResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
