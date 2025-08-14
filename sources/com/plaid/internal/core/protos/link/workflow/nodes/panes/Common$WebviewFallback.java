package com.plaid.internal.core.protos.link.workflow.nodes.panes;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;
import com.plaid.internal.w2;
import com.plaid.internal.x1;
import com.plaid.internal.x2;
import com.plaid.internal.y2;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

public final class Common$WebviewFallback extends GeneratedMessageLite<Common$WebviewFallback, a> implements MessageLiteOrBuilder {
    public static final int CHANNEL_FROM_WEBVIEW_FIELD_NUMBER = 6;
    /* access modifiers changed from: private */
    public static final Common$WebviewFallback DEFAULT_INSTANCE;
    public static final int MODE_FIELD_NUMBER = 1;
    private static volatile Parser<Common$WebviewFallback> PARSER = null;
    public static final int POPUP_BEHAVIOR_IOS_FIELD_NUMBER = 4;
    public static final int PREFERS_EPHEMERAL_FIELD_NUMBER = 7;
    public static final int URL_BEHAVIOR_CONFIGURATIONS_FIELD_NUMBER = 3;
    public static final int URL_FIELD_NUMBER = 2;
    public static final int WEBVIEW_FALLBACK_BACKGROUND_FIELD_NUMBER = 8;
    public static final int WEBVIEW_FALLBACK_ID_FIELD_NUMBER = 5;
    private Channel channelFromWebview_;
    private int mode_;
    private int popupBehaviorIos_;
    private boolean prefersEphemeral_;
    private Internal.ProtobufList<Common$URLBehaviorConfiguration> urlBehaviorConfigurations_ = GeneratedMessageLite.emptyProtobufList();
    private String url_ = "";
    private int webviewFallbackBackground_;
    private String webviewFallbackId_ = "";

    public static final class Channel extends GeneratedMessageLite<Channel, a> implements MessageLiteOrBuilder {
        /* access modifiers changed from: private */
        public static final Channel DEFAULT_INSTANCE;
        public static final int ID_FIELD_NUMBER = 1;
        private static volatile Parser<Channel> PARSER = null;
        public static final int POLLING_INTERVAL_MS_FIELD_NUMBER = 3;
        public static final int SECRET_FIELD_NUMBER = 2;
        private String id_ = "";
        private long pollingIntervalMs_;
        private String secret_ = "";

        public static final class a extends GeneratedMessageLite.Builder<Channel, a> implements MessageLiteOrBuilder {
            public a() {
                super(Channel.DEFAULT_INSTANCE);
            }
        }

        static {
            Channel channel = new Channel();
            DEFAULT_INSTANCE = channel;
            GeneratedMessageLite.registerDefaultInstance(Channel.class, channel);
        }

        private Channel() {
        }

        /* access modifiers changed from: private */
        public void clearId() {
            this.id_ = getDefaultInstance().getId();
        }

        /* access modifiers changed from: private */
        public void clearPollingIntervalMs() {
            this.pollingIntervalMs_ = 0;
        }

        /* access modifiers changed from: private */
        public void clearSecret() {
            this.secret_ = getDefaultInstance().getSecret();
        }

        public static Channel getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static a newBuilder() {
            return (a) DEFAULT_INSTANCE.createBuilder();
        }

        public static Channel parseDelimitedFrom(InputStream inputStream) {
            return (Channel) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static Channel parseFrom(ByteBuffer byteBuffer) {
            return (Channel) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<Channel> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* access modifiers changed from: private */
        public void setId(String str) {
            str.getClass();
            this.id_ = str;
        }

        /* access modifiers changed from: private */
        public void setIdBytes(ByteString byteString) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.id_ = byteString.toStringUtf8();
        }

        /* access modifiers changed from: private */
        public void setPollingIntervalMs(long j10) {
            this.pollingIntervalMs_ = j10;
        }

        /* access modifiers changed from: private */
        public void setSecret(String str) {
            str.getClass();
            this.secret_ = str;
        }

        /* access modifiers changed from: private */
        public void setSecretBytes(ByteString byteString) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.secret_ = byteString.toStringUtf8();
        }

        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            switch (x1.f23595a[methodToInvoke.ordinal()]) {
                case 1:
                    return new Channel();
                case 2:
                    return new a();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003\u0003", new Object[]{"id_", "secret_", "pollingIntervalMs_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<Channel> parser = PARSER;
                    if (parser == null) {
                        synchronized (Channel.class) {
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

        public String getId() {
            return this.id_;
        }

        public ByteString getIdBytes() {
            return ByteString.copyFromUtf8(this.id_);
        }

        public long getPollingIntervalMs() {
            return this.pollingIntervalMs_;
        }

        public String getSecret() {
            return this.secret_;
        }

        public ByteString getSecretBytes() {
            return ByteString.copyFromUtf8(this.secret_);
        }

        public static a newBuilder(Channel channel) {
            return (a) DEFAULT_INSTANCE.createBuilder(channel);
        }

        public static Channel parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (Channel) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static Channel parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (Channel) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static Channel parseFrom(ByteString byteString) {
            return (Channel) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static Channel parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (Channel) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static Channel parseFrom(byte[] bArr) {
            return (Channel) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static Channel parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (Channel) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static Channel parseFrom(InputStream inputStream) {
            return (Channel) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static Channel parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (Channel) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static Channel parseFrom(CodedInputStream codedInputStream) {
            return (Channel) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static Channel parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (Channel) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public static final class a extends GeneratedMessageLite.Builder<Common$WebviewFallback, a> implements MessageLiteOrBuilder {
        public a() {
            super(Common$WebviewFallback.DEFAULT_INSTANCE);
        }
    }

    static {
        Common$WebviewFallback common$WebviewFallback = new Common$WebviewFallback();
        DEFAULT_INSTANCE = common$WebviewFallback;
        GeneratedMessageLite.registerDefaultInstance(Common$WebviewFallback.class, common$WebviewFallback);
    }

    private Common$WebviewFallback() {
    }

    /* access modifiers changed from: private */
    public void addAllUrlBehaviorConfigurations(Iterable<? extends Common$URLBehaviorConfiguration> iterable) {
        ensureUrlBehaviorConfigurationsIsMutable();
        AbstractMessageLite.addAll(iterable, this.urlBehaviorConfigurations_);
    }

    /* access modifiers changed from: private */
    public void addUrlBehaviorConfigurations(Common$URLBehaviorConfiguration common$URLBehaviorConfiguration) {
        common$URLBehaviorConfiguration.getClass();
        ensureUrlBehaviorConfigurationsIsMutable();
        this.urlBehaviorConfigurations_.add(common$URLBehaviorConfiguration);
    }

    /* access modifiers changed from: private */
    public void clearChannelFromWebview() {
        this.channelFromWebview_ = null;
    }

    /* access modifiers changed from: private */
    public void clearMode() {
        this.mode_ = 0;
    }

    /* access modifiers changed from: private */
    public void clearPopupBehaviorIos() {
        this.popupBehaviorIos_ = 0;
    }

    /* access modifiers changed from: private */
    public void clearPrefersEphemeral() {
        this.prefersEphemeral_ = false;
    }

    /* access modifiers changed from: private */
    public void clearUrl() {
        this.url_ = getDefaultInstance().getUrl();
    }

    /* access modifiers changed from: private */
    public void clearUrlBehaviorConfigurations() {
        this.urlBehaviorConfigurations_ = GeneratedMessageLite.emptyProtobufList();
    }

    /* access modifiers changed from: private */
    public void clearWebviewFallbackBackground() {
        this.webviewFallbackBackground_ = 0;
    }

    /* access modifiers changed from: private */
    public void clearWebviewFallbackId() {
        this.webviewFallbackId_ = getDefaultInstance().getWebviewFallbackId();
    }

    private void ensureUrlBehaviorConfigurationsIsMutable() {
        Internal.ProtobufList<Common$URLBehaviorConfiguration> protobufList = this.urlBehaviorConfigurations_;
        if (!protobufList.isModifiable()) {
            this.urlBehaviorConfigurations_ = GeneratedMessageLite.mutableCopy(protobufList);
        }
    }

    public static Common$WebviewFallback getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* access modifiers changed from: private */
    public void mergeChannelFromWebview(Channel channel) {
        channel.getClass();
        Channel channel2 = this.channelFromWebview_;
        if (channel2 == null || channel2 == Channel.getDefaultInstance()) {
            this.channelFromWebview_ = channel;
        } else {
            this.channelFromWebview_ = (Channel) ((Channel.a) Channel.newBuilder(this.channelFromWebview_).mergeFrom(channel)).buildPartial();
        }
    }

    public static a newBuilder() {
        return (a) DEFAULT_INSTANCE.createBuilder();
    }

    public static Common$WebviewFallback parseDelimitedFrom(InputStream inputStream) {
        return (Common$WebviewFallback) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Common$WebviewFallback parseFrom(ByteBuffer byteBuffer) {
        return (Common$WebviewFallback) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<Common$WebviewFallback> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* access modifiers changed from: private */
    public void removeUrlBehaviorConfigurations(int i10) {
        ensureUrlBehaviorConfigurationsIsMutable();
        this.urlBehaviorConfigurations_.remove(i10);
    }

    /* access modifiers changed from: private */
    public void setChannelFromWebview(Channel channel) {
        channel.getClass();
        this.channelFromWebview_ = channel;
    }

    /* access modifiers changed from: private */
    public void setMode(y2 y2Var) {
        this.mode_ = y2Var.getNumber();
    }

    /* access modifiers changed from: private */
    public void setModeValue(int i10) {
        this.mode_ = i10;
    }

    /* access modifiers changed from: private */
    public void setPopupBehaviorIos(x2 x2Var) {
        this.popupBehaviorIos_ = x2Var.getNumber();
    }

    /* access modifiers changed from: private */
    public void setPopupBehaviorIosValue(int i10) {
        this.popupBehaviorIos_ = i10;
    }

    /* access modifiers changed from: private */
    public void setPrefersEphemeral(boolean z10) {
        this.prefersEphemeral_ = z10;
    }

    /* access modifiers changed from: private */
    public void setUrl(String str) {
        str.getClass();
        this.url_ = str;
    }

    /* access modifiers changed from: private */
    public void setUrlBehaviorConfigurations(int i10, Common$URLBehaviorConfiguration common$URLBehaviorConfiguration) {
        common$URLBehaviorConfiguration.getClass();
        ensureUrlBehaviorConfigurationsIsMutable();
        this.urlBehaviorConfigurations_.set(i10, common$URLBehaviorConfiguration);
    }

    /* access modifiers changed from: private */
    public void setUrlBytes(ByteString byteString) {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.url_ = byteString.toStringUtf8();
    }

    /* access modifiers changed from: private */
    public void setWebviewFallbackBackground(w2 w2Var) {
        this.webviewFallbackBackground_ = w2Var.getNumber();
    }

    /* access modifiers changed from: private */
    public void setWebviewFallbackBackgroundValue(int i10) {
        this.webviewFallbackBackground_ = i10;
    }

    /* access modifiers changed from: private */
    public void setWebviewFallbackId(String str) {
        str.getClass();
        this.webviewFallbackId_ = str;
    }

    /* access modifiers changed from: private */
    public void setWebviewFallbackIdBytes(ByteString byteString) {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.webviewFallbackId_ = byteString.toStringUtf8();
    }

    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (x1.f23595a[methodToInvoke.ordinal()]) {
            case 1:
                return new Common$WebviewFallback();
            case 2:
                return new a();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\b\u0000\u0000\u0001\b\b\u0000\u0001\u0000\u0001\f\u0002Ȉ\u0003\u001b\u0004\f\u0005Ȉ\u0006\t\u0007\u0007\b\f", new Object[]{"mode_", "url_", "urlBehaviorConfigurations_", Common$URLBehaviorConfiguration.class, "popupBehaviorIos_", "webviewFallbackId_", "channelFromWebview_", "prefersEphemeral_", "webviewFallbackBackground_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<Common$WebviewFallback> parser = PARSER;
                if (parser == null) {
                    synchronized (Common$WebviewFallback.class) {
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

    public Channel getChannelFromWebview() {
        Channel channel = this.channelFromWebview_;
        return channel == null ? Channel.getDefaultInstance() : channel;
    }

    public y2 getMode() {
        y2 forNumber = y2.forNumber(this.mode_);
        if (forNumber == null) {
            return y2.UNRECOGNIZED;
        }
        return forNumber;
    }

    public int getModeValue() {
        return this.mode_;
    }

    public x2 getPopupBehaviorIos() {
        x2 forNumber = x2.forNumber(this.popupBehaviorIos_);
        if (forNumber == null) {
            return x2.UNRECOGNIZED;
        }
        return forNumber;
    }

    public int getPopupBehaviorIosValue() {
        return this.popupBehaviorIos_;
    }

    public boolean getPrefersEphemeral() {
        return this.prefersEphemeral_;
    }

    public String getUrl() {
        return this.url_;
    }

    public Common$URLBehaviorConfiguration getUrlBehaviorConfigurations(int i10) {
        return this.urlBehaviorConfigurations_.get(i10);
    }

    public int getUrlBehaviorConfigurationsCount() {
        return this.urlBehaviorConfigurations_.size();
    }

    public List<Common$URLBehaviorConfiguration> getUrlBehaviorConfigurationsList() {
        return this.urlBehaviorConfigurations_;
    }

    public d getUrlBehaviorConfigurationsOrBuilder(int i10) {
        return this.urlBehaviorConfigurations_.get(i10);
    }

    public List<? extends d> getUrlBehaviorConfigurationsOrBuilderList() {
        return this.urlBehaviorConfigurations_;
    }

    public ByteString getUrlBytes() {
        return ByteString.copyFromUtf8(this.url_);
    }

    public w2 getWebviewFallbackBackground() {
        w2 forNumber = w2.forNumber(this.webviewFallbackBackground_);
        if (forNumber == null) {
            return w2.UNRECOGNIZED;
        }
        return forNumber;
    }

    public int getWebviewFallbackBackgroundValue() {
        return this.webviewFallbackBackground_;
    }

    public String getWebviewFallbackId() {
        return this.webviewFallbackId_;
    }

    public ByteString getWebviewFallbackIdBytes() {
        return ByteString.copyFromUtf8(this.webviewFallbackId_);
    }

    public boolean hasChannelFromWebview() {
        return this.channelFromWebview_ != null;
    }

    public static a newBuilder(Common$WebviewFallback common$WebviewFallback) {
        return (a) DEFAULT_INSTANCE.createBuilder(common$WebviewFallback);
    }

    public static Common$WebviewFallback parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (Common$WebviewFallback) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static Common$WebviewFallback parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return (Common$WebviewFallback) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static Common$WebviewFallback parseFrom(ByteString byteString) {
        return (Common$WebviewFallback) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    /* access modifiers changed from: private */
    public void addUrlBehaviorConfigurations(int i10, Common$URLBehaviorConfiguration common$URLBehaviorConfiguration) {
        common$URLBehaviorConfiguration.getClass();
        ensureUrlBehaviorConfigurationsIsMutable();
        this.urlBehaviorConfigurations_.add(i10, common$URLBehaviorConfiguration);
    }

    public static Common$WebviewFallback parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return (Common$WebviewFallback) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static Common$WebviewFallback parseFrom(byte[] bArr) {
        return (Common$WebviewFallback) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static Common$WebviewFallback parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
        return (Common$WebviewFallback) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static Common$WebviewFallback parseFrom(InputStream inputStream) {
        return (Common$WebviewFallback) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Common$WebviewFallback parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (Common$WebviewFallback) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static Common$WebviewFallback parseFrom(CodedInputStream codedInputStream) {
        return (Common$WebviewFallback) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static Common$WebviewFallback parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (Common$WebviewFallback) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
