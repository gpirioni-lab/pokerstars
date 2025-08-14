package com.plaid.internal.core.protos.link.api;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;
import com.plaid.internal.core.protos.clients.LinkCustomizations$LinkCustomization;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$AttributedLocalizedString;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$SDKEvent;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$WebviewFallback;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.c;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.f;
import com.plaid.internal.yg;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

public final class Workflow$LinkWorkflowStartResponse extends GeneratedMessageLite<Workflow$LinkWorkflowStartResponse, a> implements MessageLiteOrBuilder {
    public static final int ADDITIONAL_PANES_FIELD_NUMBER = 3;
    public static final int CONTINUATION_TOKEN_FIELD_NUMBER = 6;
    /* access modifiers changed from: private */
    public static final Workflow$LinkWorkflowStartResponse DEFAULT_INSTANCE;
    public static final int ERROR_TRACKING_METADATA_FIELD_NUMBER = 10;
    public static final int EVENTS_FIELD_NUMBER = 5;
    public static final int HEARTBEAT_CONFIGURATION_FIELD_NUMBER = 9;
    public static final int NEXT_PANE_FIELD_NUMBER = 2;
    private static volatile Parser<Workflow$LinkWorkflowStartResponse> PARSER = null;
    public static final int REQUEST_ID_FIELD_NUMBER = 4;
    public static final int SESSION_RENDERING_DATA_FIELD_NUMBER = 8;
    public static final int USE_FINGERPRINT_JS_FIELD_NUMBER = 11;
    public static final int WEBVIEW_FALLBACK_FIELD_NUMBER = 7;
    public static final int WORKFLOW_SESSION_ID_FIELD_NUMBER = 1;
    private Internal.ProtobufList<Pane$PaneRendering> additionalPanes_ = GeneratedMessageLite.emptyProtobufList();
    private String continuationToken_ = "";
    private ErrorTrackingMetadata errorTrackingMetadata_;
    private Events events_;
    private HeartbeatConfiguration heartbeatConfiguration_;
    private Pane$PaneRendering nextPane_;
    private String requestId_ = "";
    private SessionRenderingData sessionRenderingData_;
    private boolean useFingerprintJs_;
    private Common$WebviewFallback webviewFallback_;
    private String workflowSessionId_ = "";

    public static final class ErrorTrackingMetadata extends GeneratedMessageLite<ErrorTrackingMetadata, a> implements MessageLiteOrBuilder {
        /* access modifiers changed from: private */
        public static final ErrorTrackingMetadata DEFAULT_INSTANCE;
        private static volatile Parser<ErrorTrackingMetadata> PARSER = null;
        public static final int WORKFLOW_NAME_FIELD_NUMBER = 1;
        private String workflowName_ = "";

        public static final class a extends GeneratedMessageLite.Builder<ErrorTrackingMetadata, a> implements MessageLiteOrBuilder {
            public a() {
                super(ErrorTrackingMetadata.DEFAULT_INSTANCE);
            }
        }

        static {
            ErrorTrackingMetadata errorTrackingMetadata = new ErrorTrackingMetadata();
            DEFAULT_INSTANCE = errorTrackingMetadata;
            GeneratedMessageLite.registerDefaultInstance(ErrorTrackingMetadata.class, errorTrackingMetadata);
        }

        private ErrorTrackingMetadata() {
        }

        /* access modifiers changed from: private */
        public void clearWorkflowName() {
            this.workflowName_ = getDefaultInstance().getWorkflowName();
        }

        public static ErrorTrackingMetadata getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static a newBuilder() {
            return (a) DEFAULT_INSTANCE.createBuilder();
        }

        public static ErrorTrackingMetadata parseDelimitedFrom(InputStream inputStream) {
            return (ErrorTrackingMetadata) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ErrorTrackingMetadata parseFrom(ByteBuffer byteBuffer) {
            return (ErrorTrackingMetadata) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<ErrorTrackingMetadata> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* access modifiers changed from: private */
        public void setWorkflowName(String str) {
            str.getClass();
            this.workflowName_ = str;
        }

        /* access modifiers changed from: private */
        public void setWorkflowNameBytes(ByteString byteString) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.workflowName_ = byteString.toStringUtf8();
        }

        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            switch (yg.f23667a[methodToInvoke.ordinal()]) {
                case 1:
                    return new ErrorTrackingMetadata();
                case 2:
                    return new a();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001Ȉ", new Object[]{"workflowName_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<ErrorTrackingMetadata> parser = PARSER;
                    if (parser == null) {
                        synchronized (ErrorTrackingMetadata.class) {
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

        public String getWorkflowName() {
            return this.workflowName_;
        }

        public ByteString getWorkflowNameBytes() {
            return ByteString.copyFromUtf8(this.workflowName_);
        }

        public static a newBuilder(ErrorTrackingMetadata errorTrackingMetadata) {
            return (a) DEFAULT_INSTANCE.createBuilder(errorTrackingMetadata);
        }

        public static ErrorTrackingMetadata parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (ErrorTrackingMetadata) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static ErrorTrackingMetadata parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (ErrorTrackingMetadata) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static ErrorTrackingMetadata parseFrom(ByteString byteString) {
            return (ErrorTrackingMetadata) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static ErrorTrackingMetadata parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (ErrorTrackingMetadata) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static ErrorTrackingMetadata parseFrom(byte[] bArr) {
            return (ErrorTrackingMetadata) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static ErrorTrackingMetadata parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (ErrorTrackingMetadata) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static ErrorTrackingMetadata parseFrom(InputStream inputStream) {
            return (ErrorTrackingMetadata) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ErrorTrackingMetadata parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (ErrorTrackingMetadata) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static ErrorTrackingMetadata parseFrom(CodedInputStream codedInputStream) {
            return (ErrorTrackingMetadata) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static ErrorTrackingMetadata parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (ErrorTrackingMetadata) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public static final class Events extends GeneratedMessageLite<Events, a> implements MessageLiteOrBuilder {
        /* access modifiers changed from: private */
        public static final Events DEFAULT_INSTANCE;
        public static final int ON_APPEAR_FIELD_NUMBER = 1;
        private static volatile Parser<Events> PARSER;
        private Internal.ProtobufList<Common$SDKEvent> onAppear_ = GeneratedMessageLite.emptyProtobufList();

        public static final class a extends GeneratedMessageLite.Builder<Events, a> implements MessageLiteOrBuilder {
            public a() {
                super(Events.DEFAULT_INSTANCE);
            }
        }

        static {
            Events events = new Events();
            DEFAULT_INSTANCE = events;
            GeneratedMessageLite.registerDefaultInstance(Events.class, events);
        }

        private Events() {
        }

        /* access modifiers changed from: private */
        public void addAllOnAppear(Iterable<? extends Common$SDKEvent> iterable) {
            ensureOnAppearIsMutable();
            AbstractMessageLite.addAll(iterable, this.onAppear_);
        }

        /* access modifiers changed from: private */
        public void addOnAppear(Common$SDKEvent common$SDKEvent) {
            common$SDKEvent.getClass();
            ensureOnAppearIsMutable();
            this.onAppear_.add(common$SDKEvent);
        }

        /* access modifiers changed from: private */
        public void clearOnAppear() {
            this.onAppear_ = GeneratedMessageLite.emptyProtobufList();
        }

        private void ensureOnAppearIsMutable() {
            Internal.ProtobufList<Common$SDKEvent> protobufList = this.onAppear_;
            if (!protobufList.isModifiable()) {
                this.onAppear_ = GeneratedMessageLite.mutableCopy(protobufList);
            }
        }

        public static Events getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static a newBuilder() {
            return (a) DEFAULT_INSTANCE.createBuilder();
        }

        public static Events parseDelimitedFrom(InputStream inputStream) {
            return (Events) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static Events parseFrom(ByteBuffer byteBuffer) {
            return (Events) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<Events> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* access modifiers changed from: private */
        public void removeOnAppear(int i10) {
            ensureOnAppearIsMutable();
            this.onAppear_.remove(i10);
        }

        /* access modifiers changed from: private */
        public void setOnAppear(int i10, Common$SDKEvent common$SDKEvent) {
            common$SDKEvent.getClass();
            ensureOnAppearIsMutable();
            this.onAppear_.set(i10, common$SDKEvent);
        }

        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            switch (yg.f23667a[methodToInvoke.ordinal()]) {
                case 1:
                    return new Events();
                case 2:
                    return new a();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"onAppear_", Common$SDKEvent.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<Events> parser = PARSER;
                    if (parser == null) {
                        synchronized (Events.class) {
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

        public Common$SDKEvent getOnAppear(int i10) {
            return this.onAppear_.get(i10);
        }

        public int getOnAppearCount() {
            return this.onAppear_.size();
        }

        public List<Common$SDKEvent> getOnAppearList() {
            return this.onAppear_;
        }

        public c getOnAppearOrBuilder(int i10) {
            return this.onAppear_.get(i10);
        }

        public List<? extends c> getOnAppearOrBuilderList() {
            return this.onAppear_;
        }

        public static a newBuilder(Events events) {
            return (a) DEFAULT_INSTANCE.createBuilder(events);
        }

        public static Events parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (Events) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static Events parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (Events) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static Events parseFrom(ByteString byteString) {
            return (Events) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        /* access modifiers changed from: private */
        public void addOnAppear(int i10, Common$SDKEvent common$SDKEvent) {
            common$SDKEvent.getClass();
            ensureOnAppearIsMutable();
            this.onAppear_.add(i10, common$SDKEvent);
        }

        public static Events parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (Events) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static Events parseFrom(byte[] bArr) {
            return (Events) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static Events parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (Events) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static Events parseFrom(InputStream inputStream) {
            return (Events) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static Events parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (Events) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static Events parseFrom(CodedInputStream codedInputStream) {
            return (Events) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static Events parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (Events) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public static final class HeartbeatConfiguration extends GeneratedMessageLite<HeartbeatConfiguration, a> implements MessageLiteOrBuilder {
        /* access modifiers changed from: private */
        public static final HeartbeatConfiguration DEFAULT_INSTANCE;
        public static final int LINK_SESSION_ID_FIELD_NUMBER = 1;
        private static volatile Parser<HeartbeatConfiguration> PARSER;
        private String linkSessionId_ = "";

        public static final class a extends GeneratedMessageLite.Builder<HeartbeatConfiguration, a> implements MessageLiteOrBuilder {
            public a() {
                super(HeartbeatConfiguration.DEFAULT_INSTANCE);
            }
        }

        static {
            HeartbeatConfiguration heartbeatConfiguration = new HeartbeatConfiguration();
            DEFAULT_INSTANCE = heartbeatConfiguration;
            GeneratedMessageLite.registerDefaultInstance(HeartbeatConfiguration.class, heartbeatConfiguration);
        }

        private HeartbeatConfiguration() {
        }

        /* access modifiers changed from: private */
        public void clearLinkSessionId() {
            this.linkSessionId_ = getDefaultInstance().getLinkSessionId();
        }

        public static HeartbeatConfiguration getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static a newBuilder() {
            return (a) DEFAULT_INSTANCE.createBuilder();
        }

        public static HeartbeatConfiguration parseDelimitedFrom(InputStream inputStream) {
            return (HeartbeatConfiguration) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static HeartbeatConfiguration parseFrom(ByteBuffer byteBuffer) {
            return (HeartbeatConfiguration) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<HeartbeatConfiguration> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* access modifiers changed from: private */
        public void setLinkSessionId(String str) {
            str.getClass();
            this.linkSessionId_ = str;
        }

        /* access modifiers changed from: private */
        public void setLinkSessionIdBytes(ByteString byteString) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.linkSessionId_ = byteString.toStringUtf8();
        }

        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            switch (yg.f23667a[methodToInvoke.ordinal()]) {
                case 1:
                    return new HeartbeatConfiguration();
                case 2:
                    return new a();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001Ȉ", new Object[]{"linkSessionId_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<HeartbeatConfiguration> parser = PARSER;
                    if (parser == null) {
                        synchronized (HeartbeatConfiguration.class) {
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

        public String getLinkSessionId() {
            return this.linkSessionId_;
        }

        public ByteString getLinkSessionIdBytes() {
            return ByteString.copyFromUtf8(this.linkSessionId_);
        }

        public static a newBuilder(HeartbeatConfiguration heartbeatConfiguration) {
            return (a) DEFAULT_INSTANCE.createBuilder(heartbeatConfiguration);
        }

        public static HeartbeatConfiguration parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (HeartbeatConfiguration) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static HeartbeatConfiguration parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (HeartbeatConfiguration) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static HeartbeatConfiguration parseFrom(ByteString byteString) {
            return (HeartbeatConfiguration) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static HeartbeatConfiguration parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (HeartbeatConfiguration) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static HeartbeatConfiguration parseFrom(byte[] bArr) {
            return (HeartbeatConfiguration) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static HeartbeatConfiguration parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (HeartbeatConfiguration) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static HeartbeatConfiguration parseFrom(InputStream inputStream) {
            return (HeartbeatConfiguration) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static HeartbeatConfiguration parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (HeartbeatConfiguration) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static HeartbeatConfiguration parseFrom(CodedInputStream codedInputStream) {
            return (HeartbeatConfiguration) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static HeartbeatConfiguration parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (HeartbeatConfiguration) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public static final class SessionRenderingData extends GeneratedMessageLite<SessionRenderingData, a> implements MessageLiteOrBuilder {
        public static final int APPEARANCE_FIELD_NUMBER = 6;
        /* access modifiers changed from: private */
        public static final SessionRenderingData DEFAULT_INSTANCE;
        public static final int EXTERNAL_EVENT_QUEUE_ENABLED_FIELD_NUMBER = 4;
        public static final int INSTANTIATE_WEB3_BRIDGE_FIELD_NUMBER = 5;
        public static final int OVERLAY_BACKGROUND_COLOR_FIELD_NUMBER = 2;
        public static final int OVERLAY_BACKGROUND_FOOTER_FIELD_NUMBER = 1;
        private static volatile Parser<SessionRenderingData> PARSER = null;
        public static final int RECAPTCHA_ENTERPRISE_ENABLED_FIELD_NUMBER = 3;
        private int appearance_;
        private boolean externalEventQueueEnabled_;
        private boolean instantiateWeb3Bridge_;
        private String overlayBackgroundColor_ = "";
        private Common$AttributedLocalizedString overlayBackgroundFooter_;
        private boolean recaptchaEnterpriseEnabled_;

        public static final class a extends GeneratedMessageLite.Builder<SessionRenderingData, a> implements MessageLiteOrBuilder {
            public a() {
                super(SessionRenderingData.DEFAULT_INSTANCE);
            }
        }

        static {
            SessionRenderingData sessionRenderingData = new SessionRenderingData();
            DEFAULT_INSTANCE = sessionRenderingData;
            GeneratedMessageLite.registerDefaultInstance(SessionRenderingData.class, sessionRenderingData);
        }

        private SessionRenderingData() {
        }

        /* access modifiers changed from: private */
        public void clearAppearance() {
            this.appearance_ = 0;
        }

        /* access modifiers changed from: private */
        public void clearExternalEventQueueEnabled() {
            this.externalEventQueueEnabled_ = false;
        }

        /* access modifiers changed from: private */
        public void clearInstantiateWeb3Bridge() {
            this.instantiateWeb3Bridge_ = false;
        }

        /* access modifiers changed from: private */
        public void clearOverlayBackgroundColor() {
            this.overlayBackgroundColor_ = getDefaultInstance().getOverlayBackgroundColor();
        }

        /* access modifiers changed from: private */
        public void clearOverlayBackgroundFooter() {
            this.overlayBackgroundFooter_ = null;
        }

        /* access modifiers changed from: private */
        public void clearRecaptchaEnterpriseEnabled() {
            this.recaptchaEnterpriseEnabled_ = false;
        }

        public static SessionRenderingData getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* access modifiers changed from: private */
        public void mergeOverlayBackgroundFooter(Common$AttributedLocalizedString common$AttributedLocalizedString) {
            common$AttributedLocalizedString.getClass();
            Common$AttributedLocalizedString common$AttributedLocalizedString2 = this.overlayBackgroundFooter_;
            if (common$AttributedLocalizedString2 == null || common$AttributedLocalizedString2 == Common$AttributedLocalizedString.getDefaultInstance()) {
                this.overlayBackgroundFooter_ = common$AttributedLocalizedString;
            } else {
                this.overlayBackgroundFooter_ = (Common$AttributedLocalizedString) ((Common$AttributedLocalizedString.b) Common$AttributedLocalizedString.newBuilder(this.overlayBackgroundFooter_).mergeFrom(common$AttributedLocalizedString)).buildPartial();
            }
        }

        public static a newBuilder() {
            return (a) DEFAULT_INSTANCE.createBuilder();
        }

        public static SessionRenderingData parseDelimitedFrom(InputStream inputStream) {
            return (SessionRenderingData) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static SessionRenderingData parseFrom(ByteBuffer byteBuffer) {
            return (SessionRenderingData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<SessionRenderingData> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* access modifiers changed from: private */
        public void setAppearance(LinkCustomizations$LinkCustomization.b bVar) {
            this.appearance_ = bVar.getNumber();
        }

        /* access modifiers changed from: private */
        public void setAppearanceValue(int i10) {
            this.appearance_ = i10;
        }

        /* access modifiers changed from: private */
        public void setExternalEventQueueEnabled(boolean z10) {
            this.externalEventQueueEnabled_ = z10;
        }

        /* access modifiers changed from: private */
        public void setInstantiateWeb3Bridge(boolean z10) {
            this.instantiateWeb3Bridge_ = z10;
        }

        /* access modifiers changed from: private */
        public void setOverlayBackgroundColor(String str) {
            str.getClass();
            this.overlayBackgroundColor_ = str;
        }

        /* access modifiers changed from: private */
        public void setOverlayBackgroundColorBytes(ByteString byteString) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.overlayBackgroundColor_ = byteString.toStringUtf8();
        }

        /* access modifiers changed from: private */
        public void setOverlayBackgroundFooter(Common$AttributedLocalizedString common$AttributedLocalizedString) {
            common$AttributedLocalizedString.getClass();
            this.overlayBackgroundFooter_ = common$AttributedLocalizedString;
        }

        /* access modifiers changed from: private */
        public void setRecaptchaEnterpriseEnabled(boolean z10) {
            this.recaptchaEnterpriseEnabled_ = z10;
        }

        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            switch (yg.f23667a[methodToInvoke.ordinal()]) {
                case 1:
                    return new SessionRenderingData();
                case 2:
                    return new a();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0006\u0000\u0000\u0001\u0006\u0006\u0000\u0000\u0000\u0001\t\u0002Ȉ\u0003\u0007\u0004\u0007\u0005\u0007\u0006\f", new Object[]{"overlayBackgroundFooter_", "overlayBackgroundColor_", "recaptchaEnterpriseEnabled_", "externalEventQueueEnabled_", "instantiateWeb3Bridge_", "appearance_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<SessionRenderingData> parser = PARSER;
                    if (parser == null) {
                        synchronized (SessionRenderingData.class) {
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

        public LinkCustomizations$LinkCustomization.b getAppearance() {
            LinkCustomizations$LinkCustomization.b forNumber = LinkCustomizations$LinkCustomization.b.forNumber(this.appearance_);
            if (forNumber == null) {
                return LinkCustomizations$LinkCustomization.b.UNRECOGNIZED;
            }
            return forNumber;
        }

        public int getAppearanceValue() {
            return this.appearance_;
        }

        public boolean getExternalEventQueueEnabled() {
            return this.externalEventQueueEnabled_;
        }

        public boolean getInstantiateWeb3Bridge() {
            return this.instantiateWeb3Bridge_;
        }

        public String getOverlayBackgroundColor() {
            return this.overlayBackgroundColor_;
        }

        public ByteString getOverlayBackgroundColorBytes() {
            return ByteString.copyFromUtf8(this.overlayBackgroundColor_);
        }

        public Common$AttributedLocalizedString getOverlayBackgroundFooter() {
            Common$AttributedLocalizedString common$AttributedLocalizedString = this.overlayBackgroundFooter_;
            return common$AttributedLocalizedString == null ? Common$AttributedLocalizedString.getDefaultInstance() : common$AttributedLocalizedString;
        }

        public boolean getRecaptchaEnterpriseEnabled() {
            return this.recaptchaEnterpriseEnabled_;
        }

        public boolean hasOverlayBackgroundFooter() {
            return this.overlayBackgroundFooter_ != null;
        }

        public static a newBuilder(SessionRenderingData sessionRenderingData) {
            return (a) DEFAULT_INSTANCE.createBuilder(sessionRenderingData);
        }

        public static SessionRenderingData parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (SessionRenderingData) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static SessionRenderingData parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (SessionRenderingData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static SessionRenderingData parseFrom(ByteString byteString) {
            return (SessionRenderingData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static SessionRenderingData parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (SessionRenderingData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static SessionRenderingData parseFrom(byte[] bArr) {
            return (SessionRenderingData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static SessionRenderingData parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (SessionRenderingData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static SessionRenderingData parseFrom(InputStream inputStream) {
            return (SessionRenderingData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static SessionRenderingData parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (SessionRenderingData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static SessionRenderingData parseFrom(CodedInputStream codedInputStream) {
            return (SessionRenderingData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static SessionRenderingData parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (SessionRenderingData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public static final class a extends GeneratedMessageLite.Builder<Workflow$LinkWorkflowStartResponse, a> implements MessageLiteOrBuilder {
        public a() {
            super(Workflow$LinkWorkflowStartResponse.DEFAULT_INSTANCE);
        }
    }

    static {
        Workflow$LinkWorkflowStartResponse workflow$LinkWorkflowStartResponse = new Workflow$LinkWorkflowStartResponse();
        DEFAULT_INSTANCE = workflow$LinkWorkflowStartResponse;
        GeneratedMessageLite.registerDefaultInstance(Workflow$LinkWorkflowStartResponse.class, workflow$LinkWorkflowStartResponse);
    }

    private Workflow$LinkWorkflowStartResponse() {
    }

    /* access modifiers changed from: private */
    public void addAdditionalPanes(Pane$PaneRendering pane$PaneRendering) {
        pane$PaneRendering.getClass();
        ensureAdditionalPanesIsMutable();
        this.additionalPanes_.add(pane$PaneRendering);
    }

    /* access modifiers changed from: private */
    public void addAllAdditionalPanes(Iterable<? extends Pane$PaneRendering> iterable) {
        ensureAdditionalPanesIsMutable();
        AbstractMessageLite.addAll(iterable, this.additionalPanes_);
    }

    /* access modifiers changed from: private */
    public void clearAdditionalPanes() {
        this.additionalPanes_ = GeneratedMessageLite.emptyProtobufList();
    }

    /* access modifiers changed from: private */
    public void clearContinuationToken() {
        this.continuationToken_ = getDefaultInstance().getContinuationToken();
    }

    /* access modifiers changed from: private */
    public void clearErrorTrackingMetadata() {
        this.errorTrackingMetadata_ = null;
    }

    /* access modifiers changed from: private */
    public void clearEvents() {
        this.events_ = null;
    }

    /* access modifiers changed from: private */
    public void clearHeartbeatConfiguration() {
        this.heartbeatConfiguration_ = null;
    }

    /* access modifiers changed from: private */
    public void clearNextPane() {
        this.nextPane_ = null;
    }

    /* access modifiers changed from: private */
    public void clearRequestId() {
        this.requestId_ = getDefaultInstance().getRequestId();
    }

    /* access modifiers changed from: private */
    public void clearSessionRenderingData() {
        this.sessionRenderingData_ = null;
    }

    /* access modifiers changed from: private */
    public void clearUseFingerprintJs() {
        this.useFingerprintJs_ = false;
    }

    /* access modifiers changed from: private */
    public void clearWebviewFallback() {
        this.webviewFallback_ = null;
    }

    /* access modifiers changed from: private */
    public void clearWorkflowSessionId() {
        this.workflowSessionId_ = getDefaultInstance().getWorkflowSessionId();
    }

    private void ensureAdditionalPanesIsMutable() {
        Internal.ProtobufList<Pane$PaneRendering> protobufList = this.additionalPanes_;
        if (!protobufList.isModifiable()) {
            this.additionalPanes_ = GeneratedMessageLite.mutableCopy(protobufList);
        }
    }

    public static Workflow$LinkWorkflowStartResponse getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* access modifiers changed from: private */
    public void mergeErrorTrackingMetadata(ErrorTrackingMetadata errorTrackingMetadata) {
        errorTrackingMetadata.getClass();
        ErrorTrackingMetadata errorTrackingMetadata2 = this.errorTrackingMetadata_;
        if (errorTrackingMetadata2 == null || errorTrackingMetadata2 == ErrorTrackingMetadata.getDefaultInstance()) {
            this.errorTrackingMetadata_ = errorTrackingMetadata;
        } else {
            this.errorTrackingMetadata_ = (ErrorTrackingMetadata) ((ErrorTrackingMetadata.a) ErrorTrackingMetadata.newBuilder(this.errorTrackingMetadata_).mergeFrom(errorTrackingMetadata)).buildPartial();
        }
    }

    /* access modifiers changed from: private */
    public void mergeEvents(Events events) {
        events.getClass();
        Events events2 = this.events_;
        if (events2 == null || events2 == Events.getDefaultInstance()) {
            this.events_ = events;
        } else {
            this.events_ = (Events) ((Events.a) Events.newBuilder(this.events_).mergeFrom(events)).buildPartial();
        }
    }

    /* access modifiers changed from: private */
    public void mergeHeartbeatConfiguration(HeartbeatConfiguration heartbeatConfiguration) {
        heartbeatConfiguration.getClass();
        HeartbeatConfiguration heartbeatConfiguration2 = this.heartbeatConfiguration_;
        if (heartbeatConfiguration2 == null || heartbeatConfiguration2 == HeartbeatConfiguration.getDefaultInstance()) {
            this.heartbeatConfiguration_ = heartbeatConfiguration;
        } else {
            this.heartbeatConfiguration_ = (HeartbeatConfiguration) ((HeartbeatConfiguration.a) HeartbeatConfiguration.newBuilder(this.heartbeatConfiguration_).mergeFrom(heartbeatConfiguration)).buildPartial();
        }
    }

    /* access modifiers changed from: private */
    public void mergeNextPane(Pane$PaneRendering pane$PaneRendering) {
        pane$PaneRendering.getClass();
        Pane$PaneRendering pane$PaneRendering2 = this.nextPane_;
        if (pane$PaneRendering2 == null || pane$PaneRendering2 == Pane$PaneRendering.getDefaultInstance()) {
            this.nextPane_ = pane$PaneRendering;
        } else {
            this.nextPane_ = (Pane$PaneRendering) ((Pane$PaneRendering.a) Pane$PaneRendering.newBuilder(this.nextPane_).mergeFrom(pane$PaneRendering)).buildPartial();
        }
    }

    /* access modifiers changed from: private */
    public void mergeSessionRenderingData(SessionRenderingData sessionRenderingData) {
        sessionRenderingData.getClass();
        SessionRenderingData sessionRenderingData2 = this.sessionRenderingData_;
        if (sessionRenderingData2 == null || sessionRenderingData2 == SessionRenderingData.getDefaultInstance()) {
            this.sessionRenderingData_ = sessionRenderingData;
        } else {
            this.sessionRenderingData_ = (SessionRenderingData) ((SessionRenderingData.a) SessionRenderingData.newBuilder(this.sessionRenderingData_).mergeFrom(sessionRenderingData)).buildPartial();
        }
    }

    /* access modifiers changed from: private */
    public void mergeWebviewFallback(Common$WebviewFallback common$WebviewFallback) {
        common$WebviewFallback.getClass();
        Common$WebviewFallback common$WebviewFallback2 = this.webviewFallback_;
        if (common$WebviewFallback2 == null || common$WebviewFallback2 == Common$WebviewFallback.getDefaultInstance()) {
            this.webviewFallback_ = common$WebviewFallback;
        } else {
            this.webviewFallback_ = (Common$WebviewFallback) ((Common$WebviewFallback.a) Common$WebviewFallback.newBuilder(this.webviewFallback_).mergeFrom(common$WebviewFallback)).buildPartial();
        }
    }

    public static a newBuilder() {
        return (a) DEFAULT_INSTANCE.createBuilder();
    }

    public static Workflow$LinkWorkflowStartResponse parseDelimitedFrom(InputStream inputStream) {
        return (Workflow$LinkWorkflowStartResponse) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Workflow$LinkWorkflowStartResponse parseFrom(ByteBuffer byteBuffer) {
        return (Workflow$LinkWorkflowStartResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<Workflow$LinkWorkflowStartResponse> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* access modifiers changed from: private */
    public void removeAdditionalPanes(int i10) {
        ensureAdditionalPanesIsMutable();
        this.additionalPanes_.remove(i10);
    }

    /* access modifiers changed from: private */
    public void setAdditionalPanes(int i10, Pane$PaneRendering pane$PaneRendering) {
        pane$PaneRendering.getClass();
        ensureAdditionalPanesIsMutable();
        this.additionalPanes_.set(i10, pane$PaneRendering);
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
    public void setErrorTrackingMetadata(ErrorTrackingMetadata errorTrackingMetadata) {
        errorTrackingMetadata.getClass();
        this.errorTrackingMetadata_ = errorTrackingMetadata;
    }

    /* access modifiers changed from: private */
    public void setEvents(Events events) {
        events.getClass();
        this.events_ = events;
    }

    /* access modifiers changed from: private */
    public void setHeartbeatConfiguration(HeartbeatConfiguration heartbeatConfiguration) {
        heartbeatConfiguration.getClass();
        this.heartbeatConfiguration_ = heartbeatConfiguration;
    }

    /* access modifiers changed from: private */
    public void setNextPane(Pane$PaneRendering pane$PaneRendering) {
        pane$PaneRendering.getClass();
        this.nextPane_ = pane$PaneRendering;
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
    public void setSessionRenderingData(SessionRenderingData sessionRenderingData) {
        sessionRenderingData.getClass();
        this.sessionRenderingData_ = sessionRenderingData;
    }

    /* access modifiers changed from: private */
    public void setUseFingerprintJs(boolean z10) {
        this.useFingerprintJs_ = z10;
    }

    /* access modifiers changed from: private */
    public void setWebviewFallback(Common$WebviewFallback common$WebviewFallback) {
        common$WebviewFallback.getClass();
        this.webviewFallback_ = common$WebviewFallback;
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
                return new Workflow$LinkWorkflowStartResponse();
            case 2:
                return new a();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u000b\u0000\u0000\u0001\u000b\u000b\u0000\u0001\u0000\u0001Ȉ\u0002\t\u0003\u001b\u0004Ȉ\u0005\t\u0006Ȉ\u0007\t\b\t\t\t\n\t\u000b\u0007", new Object[]{"workflowSessionId_", "nextPane_", "additionalPanes_", Pane$PaneRendering.class, "requestId_", "events_", "continuationToken_", "webviewFallback_", "sessionRenderingData_", "heartbeatConfiguration_", "errorTrackingMetadata_", "useFingerprintJs_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<Workflow$LinkWorkflowStartResponse> parser = PARSER;
                if (parser == null) {
                    synchronized (Workflow$LinkWorkflowStartResponse.class) {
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

    public Pane$PaneRendering getAdditionalPanes(int i10) {
        return this.additionalPanes_.get(i10);
    }

    public int getAdditionalPanesCount() {
        return this.additionalPanes_.size();
    }

    public List<Pane$PaneRendering> getAdditionalPanesList() {
        return this.additionalPanes_;
    }

    public f getAdditionalPanesOrBuilder(int i10) {
        return this.additionalPanes_.get(i10);
    }

    public List<? extends f> getAdditionalPanesOrBuilderList() {
        return this.additionalPanes_;
    }

    public String getContinuationToken() {
        return this.continuationToken_;
    }

    public ByteString getContinuationTokenBytes() {
        return ByteString.copyFromUtf8(this.continuationToken_);
    }

    public ErrorTrackingMetadata getErrorTrackingMetadata() {
        ErrorTrackingMetadata errorTrackingMetadata = this.errorTrackingMetadata_;
        return errorTrackingMetadata == null ? ErrorTrackingMetadata.getDefaultInstance() : errorTrackingMetadata;
    }

    public Events getEvents() {
        Events events = this.events_;
        return events == null ? Events.getDefaultInstance() : events;
    }

    public HeartbeatConfiguration getHeartbeatConfiguration() {
        HeartbeatConfiguration heartbeatConfiguration = this.heartbeatConfiguration_;
        return heartbeatConfiguration == null ? HeartbeatConfiguration.getDefaultInstance() : heartbeatConfiguration;
    }

    public Pane$PaneRendering getNextPane() {
        Pane$PaneRendering pane$PaneRendering = this.nextPane_;
        return pane$PaneRendering == null ? Pane$PaneRendering.getDefaultInstance() : pane$PaneRendering;
    }

    public String getRequestId() {
        return this.requestId_;
    }

    public ByteString getRequestIdBytes() {
        return ByteString.copyFromUtf8(this.requestId_);
    }

    public SessionRenderingData getSessionRenderingData() {
        SessionRenderingData sessionRenderingData = this.sessionRenderingData_;
        return sessionRenderingData == null ? SessionRenderingData.getDefaultInstance() : sessionRenderingData;
    }

    public boolean getUseFingerprintJs() {
        return this.useFingerprintJs_;
    }

    public Common$WebviewFallback getWebviewFallback() {
        Common$WebviewFallback common$WebviewFallback = this.webviewFallback_;
        return common$WebviewFallback == null ? Common$WebviewFallback.getDefaultInstance() : common$WebviewFallback;
    }

    public String getWorkflowSessionId() {
        return this.workflowSessionId_;
    }

    public ByteString getWorkflowSessionIdBytes() {
        return ByteString.copyFromUtf8(this.workflowSessionId_);
    }

    public boolean hasErrorTrackingMetadata() {
        return this.errorTrackingMetadata_ != null;
    }

    public boolean hasEvents() {
        return this.events_ != null;
    }

    public boolean hasHeartbeatConfiguration() {
        return this.heartbeatConfiguration_ != null;
    }

    public boolean hasNextPane() {
        return this.nextPane_ != null;
    }

    public boolean hasSessionRenderingData() {
        return this.sessionRenderingData_ != null;
    }

    public boolean hasWebviewFallback() {
        return this.webviewFallback_ != null;
    }

    public static a newBuilder(Workflow$LinkWorkflowStartResponse workflow$LinkWorkflowStartResponse) {
        return (a) DEFAULT_INSTANCE.createBuilder(workflow$LinkWorkflowStartResponse);
    }

    public static Workflow$LinkWorkflowStartResponse parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (Workflow$LinkWorkflowStartResponse) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static Workflow$LinkWorkflowStartResponse parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return (Workflow$LinkWorkflowStartResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static Workflow$LinkWorkflowStartResponse parseFrom(ByteString byteString) {
        return (Workflow$LinkWorkflowStartResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    /* access modifiers changed from: private */
    public void addAdditionalPanes(int i10, Pane$PaneRendering pane$PaneRendering) {
        pane$PaneRendering.getClass();
        ensureAdditionalPanesIsMutable();
        this.additionalPanes_.add(i10, pane$PaneRendering);
    }

    public static Workflow$LinkWorkflowStartResponse parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return (Workflow$LinkWorkflowStartResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static Workflow$LinkWorkflowStartResponse parseFrom(byte[] bArr) {
        return (Workflow$LinkWorkflowStartResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static Workflow$LinkWorkflowStartResponse parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
        return (Workflow$LinkWorkflowStartResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static Workflow$LinkWorkflowStartResponse parseFrom(InputStream inputStream) {
        return (Workflow$LinkWorkflowStartResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Workflow$LinkWorkflowStartResponse parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (Workflow$LinkWorkflowStartResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static Workflow$LinkWorkflowStartResponse parseFrom(CodedInputStream codedInputStream) {
        return (Workflow$LinkWorkflowStartResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static Workflow$LinkWorkflowStartResponse parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (Workflow$LinkWorkflowStartResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
