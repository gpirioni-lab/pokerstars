package com.plaid.internal.core.protos.link.api;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneOutput;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.e;
import com.plaid.internal.yg;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

public final class Workflow$LinkWorkflowNextRequest extends GeneratedMessageLite<Workflow$LinkWorkflowNextRequest, a> implements MessageLiteOrBuilder {
    public static final int CONTINUATION_TOKEN_FIELD_NUMBER = 3;
    /* access modifiers changed from: private */
    public static final Workflow$LinkWorkflowNextRequest DEFAULT_INSTANCE;
    public static final int PANE_META_OUTPUTS_FIELD_NUMBER = 4;
    public static final int PANE_OUTPUTS_FIELD_NUMBER = 2;
    private static volatile Parser<Workflow$LinkWorkflowNextRequest> PARSER = null;
    public static final int WORKFLOW_SESSION_ID_FIELD_NUMBER = 1;
    private String continuationToken_ = "";
    private Internal.ProtobufList<PaneMetaOutput> paneMetaOutputs_ = GeneratedMessageLite.emptyProtobufList();
    private Internal.ProtobufList<Pane$PaneOutput> paneOutputs_ = GeneratedMessageLite.emptyProtobufList();
    private String workflowSessionId_ = "";

    public static final class PaneMetaOutput extends GeneratedMessageLite<PaneMetaOutput, a> implements b {
        /* access modifiers changed from: private */
        public static final PaneMetaOutput DEFAULT_INSTANCE;
        public static final int PANE_NODE_ID_FIELD_NUMBER = 1;
        private static volatile Parser<PaneMetaOutput> PARSER = null;
        public static final int RECAPTCHA_ENTERPRISE_TOKEN_FIELD_NUMBER = 2;
        private String paneNodeId_ = "";
        private String recaptchaEnterpriseToken_ = "";

        public static final class a extends GeneratedMessageLite.Builder<PaneMetaOutput, a> implements b {
            public a() {
                super(PaneMetaOutput.DEFAULT_INSTANCE);
            }
        }

        static {
            PaneMetaOutput paneMetaOutput = new PaneMetaOutput();
            DEFAULT_INSTANCE = paneMetaOutput;
            GeneratedMessageLite.registerDefaultInstance(PaneMetaOutput.class, paneMetaOutput);
        }

        private PaneMetaOutput() {
        }

        /* access modifiers changed from: private */
        public void clearPaneNodeId() {
            this.paneNodeId_ = getDefaultInstance().getPaneNodeId();
        }

        /* access modifiers changed from: private */
        public void clearRecaptchaEnterpriseToken() {
            this.recaptchaEnterpriseToken_ = getDefaultInstance().getRecaptchaEnterpriseToken();
        }

        public static PaneMetaOutput getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static a newBuilder() {
            return (a) DEFAULT_INSTANCE.createBuilder();
        }

        public static PaneMetaOutput parseDelimitedFrom(InputStream inputStream) {
            return (PaneMetaOutput) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static PaneMetaOutput parseFrom(ByteBuffer byteBuffer) {
            return (PaneMetaOutput) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<PaneMetaOutput> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* access modifiers changed from: private */
        public void setPaneNodeId(String str) {
            str.getClass();
            this.paneNodeId_ = str;
        }

        /* access modifiers changed from: private */
        public void setPaneNodeIdBytes(ByteString byteString) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.paneNodeId_ = byteString.toStringUtf8();
        }

        /* access modifiers changed from: private */
        public void setRecaptchaEnterpriseToken(String str) {
            str.getClass();
            this.recaptchaEnterpriseToken_ = str;
        }

        /* access modifiers changed from: private */
        public void setRecaptchaEnterpriseTokenBytes(ByteString byteString) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.recaptchaEnterpriseToken_ = byteString.toStringUtf8();
        }

        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            switch (yg.f23667a[methodToInvoke.ordinal()]) {
                case 1:
                    return new PaneMetaOutput();
                case 2:
                    return new a();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ", new Object[]{"paneNodeId_", "recaptchaEnterpriseToken_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<PaneMetaOutput> parser = PARSER;
                    if (parser == null) {
                        synchronized (PaneMetaOutput.class) {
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

        public String getPaneNodeId() {
            return this.paneNodeId_;
        }

        public ByteString getPaneNodeIdBytes() {
            return ByteString.copyFromUtf8(this.paneNodeId_);
        }

        public String getRecaptchaEnterpriseToken() {
            return this.recaptchaEnterpriseToken_;
        }

        public ByteString getRecaptchaEnterpriseTokenBytes() {
            return ByteString.copyFromUtf8(this.recaptchaEnterpriseToken_);
        }

        public static a newBuilder(PaneMetaOutput paneMetaOutput) {
            return (a) DEFAULT_INSTANCE.createBuilder(paneMetaOutput);
        }

        public static PaneMetaOutput parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (PaneMetaOutput) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static PaneMetaOutput parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (PaneMetaOutput) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static PaneMetaOutput parseFrom(ByteString byteString) {
            return (PaneMetaOutput) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static PaneMetaOutput parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (PaneMetaOutput) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static PaneMetaOutput parseFrom(byte[] bArr) {
            return (PaneMetaOutput) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static PaneMetaOutput parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (PaneMetaOutput) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static PaneMetaOutput parseFrom(InputStream inputStream) {
            return (PaneMetaOutput) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static PaneMetaOutput parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (PaneMetaOutput) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static PaneMetaOutput parseFrom(CodedInputStream codedInputStream) {
            return (PaneMetaOutput) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static PaneMetaOutput parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (PaneMetaOutput) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface b extends MessageLiteOrBuilder {
    }

    static {
        Workflow$LinkWorkflowNextRequest workflow$LinkWorkflowNextRequest = new Workflow$LinkWorkflowNextRequest();
        DEFAULT_INSTANCE = workflow$LinkWorkflowNextRequest;
        GeneratedMessageLite.registerDefaultInstance(Workflow$LinkWorkflowNextRequest.class, workflow$LinkWorkflowNextRequest);
    }

    private Workflow$LinkWorkflowNextRequest() {
    }

    /* access modifiers changed from: private */
    public void addAllPaneMetaOutputs(Iterable<? extends PaneMetaOutput> iterable) {
        ensurePaneMetaOutputsIsMutable();
        AbstractMessageLite.addAll(iterable, this.paneMetaOutputs_);
    }

    /* access modifiers changed from: private */
    public void addAllPaneOutputs(Iterable<? extends Pane$PaneOutput> iterable) {
        ensurePaneOutputsIsMutable();
        AbstractMessageLite.addAll(iterable, this.paneOutputs_);
    }

    /* access modifiers changed from: private */
    public void addPaneMetaOutputs(PaneMetaOutput paneMetaOutput) {
        paneMetaOutput.getClass();
        ensurePaneMetaOutputsIsMutable();
        this.paneMetaOutputs_.add(paneMetaOutput);
    }

    /* access modifiers changed from: private */
    public void addPaneOutputs(Pane$PaneOutput pane$PaneOutput) {
        pane$PaneOutput.getClass();
        ensurePaneOutputsIsMutable();
        this.paneOutputs_.add(pane$PaneOutput);
    }

    /* access modifiers changed from: private */
    public void clearContinuationToken() {
        this.continuationToken_ = getDefaultInstance().getContinuationToken();
    }

    /* access modifiers changed from: private */
    public void clearPaneMetaOutputs() {
        this.paneMetaOutputs_ = GeneratedMessageLite.emptyProtobufList();
    }

    /* access modifiers changed from: private */
    public void clearPaneOutputs() {
        this.paneOutputs_ = GeneratedMessageLite.emptyProtobufList();
    }

    /* access modifiers changed from: private */
    public void clearWorkflowSessionId() {
        this.workflowSessionId_ = getDefaultInstance().getWorkflowSessionId();
    }

    private void ensurePaneMetaOutputsIsMutable() {
        Internal.ProtobufList<PaneMetaOutput> protobufList = this.paneMetaOutputs_;
        if (!protobufList.isModifiable()) {
            this.paneMetaOutputs_ = GeneratedMessageLite.mutableCopy(protobufList);
        }
    }

    private void ensurePaneOutputsIsMutable() {
        Internal.ProtobufList<Pane$PaneOutput> protobufList = this.paneOutputs_;
        if (!protobufList.isModifiable()) {
            this.paneOutputs_ = GeneratedMessageLite.mutableCopy(protobufList);
        }
    }

    public static Workflow$LinkWorkflowNextRequest getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static a newBuilder() {
        return (a) DEFAULT_INSTANCE.createBuilder();
    }

    public static Workflow$LinkWorkflowNextRequest parseDelimitedFrom(InputStream inputStream) {
        return (Workflow$LinkWorkflowNextRequest) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Workflow$LinkWorkflowNextRequest parseFrom(ByteBuffer byteBuffer) {
        return (Workflow$LinkWorkflowNextRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<Workflow$LinkWorkflowNextRequest> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* access modifiers changed from: private */
    public void removePaneMetaOutputs(int i10) {
        ensurePaneMetaOutputsIsMutable();
        this.paneMetaOutputs_.remove(i10);
    }

    /* access modifiers changed from: private */
    public void removePaneOutputs(int i10) {
        ensurePaneOutputsIsMutable();
        this.paneOutputs_.remove(i10);
    }

    /* access modifiers changed from: private */
    public void setContinuationToken(String str) {
        str.getClass();
        this.continuationToken_ = str;
    }

    /* access modifiers changed from: private */
    public void setContinuationTokenBytes(ByteString byteString) {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.continuationToken_ = byteString.toStringUtf8();
    }

    /* access modifiers changed from: private */
    public void setPaneMetaOutputs(int i10, PaneMetaOutput paneMetaOutput) {
        paneMetaOutput.getClass();
        ensurePaneMetaOutputsIsMutable();
        this.paneMetaOutputs_.set(i10, paneMetaOutput);
    }

    /* access modifiers changed from: private */
    public void setPaneOutputs(int i10, Pane$PaneOutput pane$PaneOutput) {
        pane$PaneOutput.getClass();
        ensurePaneOutputsIsMutable();
        this.paneOutputs_.set(i10, pane$PaneOutput);
    }

    /* access modifiers changed from: private */
    public void setWorkflowSessionId(String str) {
        str.getClass();
        this.workflowSessionId_ = str;
    }

    /* access modifiers changed from: private */
    public void setWorkflowSessionIdBytes(ByteString byteString) {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.workflowSessionId_ = byteString.toStringUtf8();
    }

    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (yg.f23667a[methodToInvoke.ordinal()]) {
            case 1:
                return new Workflow$LinkWorkflowNextRequest();
            case 2:
                return new a();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0002\u0000\u0001Ȉ\u0002\u001b\u0003Ȉ\u0004\u001b", new Object[]{"workflowSessionId_", "paneOutputs_", Pane$PaneOutput.class, "continuationToken_", "paneMetaOutputs_", PaneMetaOutput.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<Workflow$LinkWorkflowNextRequest> parser = PARSER;
                if (parser == null) {
                    synchronized (Workflow$LinkWorkflowNextRequest.class) {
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

    public String getContinuationToken() {
        return this.continuationToken_;
    }

    public ByteString getContinuationTokenBytes() {
        return ByteString.copyFromUtf8(this.continuationToken_);
    }

    public PaneMetaOutput getPaneMetaOutputs(int i10) {
        return this.paneMetaOutputs_.get(i10);
    }

    public int getPaneMetaOutputsCount() {
        return this.paneMetaOutputs_.size();
    }

    public List<PaneMetaOutput> getPaneMetaOutputsList() {
        return this.paneMetaOutputs_;
    }

    public b getPaneMetaOutputsOrBuilder(int i10) {
        return this.paneMetaOutputs_.get(i10);
    }

    public List<? extends b> getPaneMetaOutputsOrBuilderList() {
        return this.paneMetaOutputs_;
    }

    public Pane$PaneOutput getPaneOutputs(int i10) {
        return this.paneOutputs_.get(i10);
    }

    public int getPaneOutputsCount() {
        return this.paneOutputs_.size();
    }

    public List<Pane$PaneOutput> getPaneOutputsList() {
        return this.paneOutputs_;
    }

    public e getPaneOutputsOrBuilder(int i10) {
        return this.paneOutputs_.get(i10);
    }

    public List<? extends e> getPaneOutputsOrBuilderList() {
        return this.paneOutputs_;
    }

    public String getWorkflowSessionId() {
        return this.workflowSessionId_;
    }

    public ByteString getWorkflowSessionIdBytes() {
        return ByteString.copyFromUtf8(this.workflowSessionId_);
    }

    public static final class a extends GeneratedMessageLite.Builder<Workflow$LinkWorkflowNextRequest, a> implements MessageLiteOrBuilder {
        public a() {
            super(Workflow$LinkWorkflowNextRequest.DEFAULT_INSTANCE);
        }

        public a a(String str) {
            copyOnWrite();
            ((Workflow$LinkWorkflowNextRequest) this.instance).setContinuationToken(str);
            return this;
        }

        public a b(String str) {
            copyOnWrite();
            ((Workflow$LinkWorkflowNextRequest) this.instance).setWorkflowSessionId(str);
            return this;
        }

        public a a(Iterable<? extends Pane$PaneOutput> iterable) {
            copyOnWrite();
            ((Workflow$LinkWorkflowNextRequest) this.instance).addAllPaneOutputs(iterable);
            return this;
        }
    }

    public static a newBuilder(Workflow$LinkWorkflowNextRequest workflow$LinkWorkflowNextRequest) {
        return (a) DEFAULT_INSTANCE.createBuilder(workflow$LinkWorkflowNextRequest);
    }

    public static Workflow$LinkWorkflowNextRequest parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (Workflow$LinkWorkflowNextRequest) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static Workflow$LinkWorkflowNextRequest parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return (Workflow$LinkWorkflowNextRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static Workflow$LinkWorkflowNextRequest parseFrom(ByteString byteString) {
        return (Workflow$LinkWorkflowNextRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    /* access modifiers changed from: private */
    public void addPaneMetaOutputs(int i10, PaneMetaOutput paneMetaOutput) {
        paneMetaOutput.getClass();
        ensurePaneMetaOutputsIsMutable();
        this.paneMetaOutputs_.add(i10, paneMetaOutput);
    }

    /* access modifiers changed from: private */
    public void addPaneOutputs(int i10, Pane$PaneOutput pane$PaneOutput) {
        pane$PaneOutput.getClass();
        ensurePaneOutputsIsMutable();
        this.paneOutputs_.add(i10, pane$PaneOutput);
    }

    public static Workflow$LinkWorkflowNextRequest parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return (Workflow$LinkWorkflowNextRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static Workflow$LinkWorkflowNextRequest parseFrom(byte[] bArr) {
        return (Workflow$LinkWorkflowNextRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static Workflow$LinkWorkflowNextRequest parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
        return (Workflow$LinkWorkflowNextRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static Workflow$LinkWorkflowNextRequest parseFrom(InputStream inputStream) {
        return (Workflow$LinkWorkflowNextRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Workflow$LinkWorkflowNextRequest parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (Workflow$LinkWorkflowNextRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static Workflow$LinkWorkflowNextRequest parseFrom(CodedInputStream codedInputStream) {
        return (Workflow$LinkWorkflowNextRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static Workflow$LinkWorkflowNextRequest parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (Workflow$LinkWorkflowNextRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
