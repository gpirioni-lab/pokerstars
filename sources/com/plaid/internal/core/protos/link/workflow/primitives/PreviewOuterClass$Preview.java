package com.plaid.internal.core.protos.link.workflow.primitives;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;
import com.plaid.internal.core.protos.clients.LinkCustomizations$LinkCustomization;
import com.plaid.internal.core.protos.link.workflow.primitives.LocaleOuterClass$Locale;
import com.plaid.internal.zd;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

public final class PreviewOuterClass$Preview extends GeneratedMessageLite<PreviewOuterClass$Preview, a> implements MessageLiteOrBuilder {
    public static final int COBRANDING_CONFIG_FIELD_NUMBER = 6;
    /* access modifiers changed from: private */
    public static final PreviewOuterClass$Preview DEFAULT_INSTANCE;
    public static final int LINK_CUSTOMIZATION_FIELD_NUMBER = 5;
    public static final int LOCALE_FIELD_NUMBER = 4;
    private static volatile Parser<PreviewOuterClass$Preview> PARSER = null;
    public static final int PRESET_FIELD_NUMBER = 1;
    public static final int PRODUCTS_FIELD_NUMBER = 3;
    public static final int SCENARIO_FIELD_NUMBER = 2;
    private CobrandingConfig cobrandingConfig_;
    private LinkCustomizations$LinkCustomization linkCustomization_;
    private LocaleOuterClass$Locale locale_;
    private int preset_;
    private Internal.ProtobufList<String> products_ = GeneratedMessageLite.emptyProtobufList();
    private int scenario_;

    public static final class CobrandingConfig extends GeneratedMessageLite<CobrandingConfig, a> implements MessageLiteOrBuilder {
        public static final int BRAND_COLOR_FIELD_NUMBER = 2;
        /* access modifiers changed from: private */
        public static final CobrandingConfig DEFAULT_INSTANCE;
        public static final int LOGO_URL_1024_FIELD_NUMBER = 1;
        private static volatile Parser<CobrandingConfig> PARSER;
        private String brandColor_ = "";
        private String logoUrl1024_ = "";

        public static final class a extends GeneratedMessageLite.Builder<CobrandingConfig, a> implements MessageLiteOrBuilder {
            public a() {
                super(CobrandingConfig.DEFAULT_INSTANCE);
            }
        }

        static {
            CobrandingConfig cobrandingConfig = new CobrandingConfig();
            DEFAULT_INSTANCE = cobrandingConfig;
            GeneratedMessageLite.registerDefaultInstance(CobrandingConfig.class, cobrandingConfig);
        }

        private CobrandingConfig() {
        }

        /* access modifiers changed from: private */
        public void clearBrandColor() {
            this.brandColor_ = getDefaultInstance().getBrandColor();
        }

        /* access modifiers changed from: private */
        public void clearLogoUrl1024() {
            this.logoUrl1024_ = getDefaultInstance().getLogoUrl1024();
        }

        public static CobrandingConfig getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static a newBuilder() {
            return (a) DEFAULT_INSTANCE.createBuilder();
        }

        public static CobrandingConfig parseDelimitedFrom(InputStream inputStream) {
            return (CobrandingConfig) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static CobrandingConfig parseFrom(ByteBuffer byteBuffer) {
            return (CobrandingConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<CobrandingConfig> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* access modifiers changed from: private */
        public void setBrandColor(String str) {
            str.getClass();
            this.brandColor_ = str;
        }

        /* access modifiers changed from: private */
        public void setBrandColorBytes(ByteString byteString) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.brandColor_ = byteString.toStringUtf8();
        }

        /* access modifiers changed from: private */
        public void setLogoUrl1024(String str) {
            str.getClass();
            this.logoUrl1024_ = str;
        }

        /* access modifiers changed from: private */
        public void setLogoUrl1024Bytes(ByteString byteString) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.logoUrl1024_ = byteString.toStringUtf8();
        }

        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            switch (zd.f23696a[methodToInvoke.ordinal()]) {
                case 1:
                    return new CobrandingConfig();
                case 2:
                    return new a();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ", new Object[]{"logoUrl1024_", "brandColor_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<CobrandingConfig> parser = PARSER;
                    if (parser == null) {
                        synchronized (CobrandingConfig.class) {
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

        public String getBrandColor() {
            return this.brandColor_;
        }

        public ByteString getBrandColorBytes() {
            return ByteString.copyFromUtf8(this.brandColor_);
        }

        public String getLogoUrl1024() {
            return this.logoUrl1024_;
        }

        public ByteString getLogoUrl1024Bytes() {
            return ByteString.copyFromUtf8(this.logoUrl1024_);
        }

        public static a newBuilder(CobrandingConfig cobrandingConfig) {
            return (a) DEFAULT_INSTANCE.createBuilder(cobrandingConfig);
        }

        public static CobrandingConfig parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (CobrandingConfig) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static CobrandingConfig parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (CobrandingConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static CobrandingConfig parseFrom(ByteString byteString) {
            return (CobrandingConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static CobrandingConfig parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (CobrandingConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static CobrandingConfig parseFrom(byte[] bArr) {
            return (CobrandingConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static CobrandingConfig parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (CobrandingConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static CobrandingConfig parseFrom(InputStream inputStream) {
            return (CobrandingConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static CobrandingConfig parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (CobrandingConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static CobrandingConfig parseFrom(CodedInputStream codedInputStream) {
            return (CobrandingConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static CobrandingConfig parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (CobrandingConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public static final class RenderingOptions extends GeneratedMessageLite<RenderingOptions, a> implements MessageLiteOrBuilder {
        /* access modifiers changed from: private */
        public static final RenderingOptions DEFAULT_INSTANCE;
        public static final int EXECUTE_ACTION_IDS_FIELD_NUMBER = 3;
        public static final int PANE_DISABLED_FIELD_NUMBER = 1;
        private static volatile Parser<RenderingOptions> PARSER = null;
        public static final int SHOW_TRANSITION_FIELD_NUMBER = 2;
        private Internal.ProtobufList<String> executeActionIds_ = GeneratedMessageLite.emptyProtobufList();
        private boolean paneDisabled_;
        private boolean showTransition_;

        public static final class a extends GeneratedMessageLite.Builder<RenderingOptions, a> implements MessageLiteOrBuilder {
            public a() {
                super(RenderingOptions.DEFAULT_INSTANCE);
            }
        }

        static {
            RenderingOptions renderingOptions = new RenderingOptions();
            DEFAULT_INSTANCE = renderingOptions;
            GeneratedMessageLite.registerDefaultInstance(RenderingOptions.class, renderingOptions);
        }

        private RenderingOptions() {
        }

        /* access modifiers changed from: private */
        public void addAllExecuteActionIds(Iterable<String> iterable) {
            ensureExecuteActionIdsIsMutable();
            AbstractMessageLite.addAll(iterable, this.executeActionIds_);
        }

        /* access modifiers changed from: private */
        public void addExecuteActionIds(String str) {
            str.getClass();
            ensureExecuteActionIdsIsMutable();
            this.executeActionIds_.add(str);
        }

        /* access modifiers changed from: private */
        public void addExecuteActionIdsBytes(ByteString byteString) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            ensureExecuteActionIdsIsMutable();
            this.executeActionIds_.add(byteString.toStringUtf8());
        }

        /* access modifiers changed from: private */
        public void clearExecuteActionIds() {
            this.executeActionIds_ = GeneratedMessageLite.emptyProtobufList();
        }

        /* access modifiers changed from: private */
        public void clearPaneDisabled() {
            this.paneDisabled_ = false;
        }

        /* access modifiers changed from: private */
        public void clearShowTransition() {
            this.showTransition_ = false;
        }

        private void ensureExecuteActionIdsIsMutable() {
            Internal.ProtobufList<String> protobufList = this.executeActionIds_;
            if (!protobufList.isModifiable()) {
                this.executeActionIds_ = GeneratedMessageLite.mutableCopy(protobufList);
            }
        }

        public static RenderingOptions getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static a newBuilder() {
            return (a) DEFAULT_INSTANCE.createBuilder();
        }

        public static RenderingOptions parseDelimitedFrom(InputStream inputStream) {
            return (RenderingOptions) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static RenderingOptions parseFrom(ByteBuffer byteBuffer) {
            return (RenderingOptions) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<RenderingOptions> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* access modifiers changed from: private */
        public void setExecuteActionIds(int i10, String str) {
            str.getClass();
            ensureExecuteActionIdsIsMutable();
            this.executeActionIds_.set(i10, str);
        }

        /* access modifiers changed from: private */
        public void setPaneDisabled(boolean z10) {
            this.paneDisabled_ = z10;
        }

        /* access modifiers changed from: private */
        public void setShowTransition(boolean z10) {
            this.showTransition_ = z10;
        }

        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            switch (zd.f23696a[methodToInvoke.ordinal()]) {
                case 1:
                    return new RenderingOptions();
                case 2:
                    return new a();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u0007\u0002\u0007\u0003Ț", new Object[]{"paneDisabled_", "showTransition_", "executeActionIds_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<RenderingOptions> parser = PARSER;
                    if (parser == null) {
                        synchronized (RenderingOptions.class) {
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

        public String getExecuteActionIds(int i10) {
            return this.executeActionIds_.get(i10);
        }

        public ByteString getExecuteActionIdsBytes(int i10) {
            return ByteString.copyFromUtf8(this.executeActionIds_.get(i10));
        }

        public int getExecuteActionIdsCount() {
            return this.executeActionIds_.size();
        }

        public List<String> getExecuteActionIdsList() {
            return this.executeActionIds_;
        }

        public boolean getPaneDisabled() {
            return this.paneDisabled_;
        }

        public boolean getShowTransition() {
            return this.showTransition_;
        }

        public static a newBuilder(RenderingOptions renderingOptions) {
            return (a) DEFAULT_INSTANCE.createBuilder(renderingOptions);
        }

        public static RenderingOptions parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (RenderingOptions) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static RenderingOptions parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (RenderingOptions) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static RenderingOptions parseFrom(ByteString byteString) {
            return (RenderingOptions) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static RenderingOptions parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (RenderingOptions) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static RenderingOptions parseFrom(byte[] bArr) {
            return (RenderingOptions) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static RenderingOptions parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (RenderingOptions) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static RenderingOptions parseFrom(InputStream inputStream) {
            return (RenderingOptions) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static RenderingOptions parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (RenderingOptions) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static RenderingOptions parseFrom(CodedInputStream codedInputStream) {
            return (RenderingOptions) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static RenderingOptions parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (RenderingOptions) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public static final class a extends GeneratedMessageLite.Builder<PreviewOuterClass$Preview, a> implements MessageLiteOrBuilder {
        public a() {
            super(PreviewOuterClass$Preview.DEFAULT_INSTANCE);
        }
    }

    public enum b implements Internal.EnumLite {
        PREVIEW_PRESET_UNKNOWN(0),
        PREVIEW_PRESET_ACCOUNT_NUMBER_PANE(1),
        PREVIEW_PRESET_ACCOUNT_SELECT_PANE(2),
        PREVIEW_PRESET_CONNECTED_PANE(3),
        PREVIEW_PRESET_CREDENTIAL_PANE(4),
        PREVIEW_PRESET_ERROR_PANE(5),
        PREVIEW_PRESET_EUCONSENT_PANE(6),
        PREVIEW_PRESET_EXIT_PANE(7),
        PREVIEW_PRESET_INSTITUTION_SEARCH_PANE(8),
        PREVIEW_PRESET_INSTITUTION_SELECT_PANE(9),
        PREVIEW_PRESET_LOADING_PANE(10),
        PREVIEW_PRESET_MANUAL_VERIFICATION_OF_INCOME_START_PANE(11),
        PREVIEW_PRESET_MANUAL_VERIFICATION_OF_INCOME_UPLOAD_COMPLETE_PANE(12),
        PREVIEW_PRESET_MANUAL_VERIFICATION_OF_INCOME_UPLOAD_PANE(13),
        PREVIEW_PRESET_MFA_DEVICE_PANE(14),
        PREVIEW_PRESET_MFA_QUESTION_PANE(15),
        PREVIEW_PRESET_MFA_SELECTION_PANE(16),
        PREVIEW_PRESET_OAUTH_LOADING_PANE(17),
        PREVIEW_PRESET_PRIVACY_INTERSTITIAL_PANE(18),
        PREVIEW_PRESET_RECAPTCHA_PANE(19),
        PREVIEW_PRESET_RECONNECTED_PANE(20),
        PREVIEW_PRESET_ROUTING_NUMBER_PANE(21),
        PREVIEW_PRESET_PRODUCT_SCOPES_TRANSPARENCY_PANE(22),
        PREVIEW_PRESET_PRODUCT_SCOPES_TRANSPARENCY_UPDATE_PANE(23),
        PREVIEW_PRESET_EU_EDUCATION_PANE(24),
        PREVIEW_PRESET_WEB3_PINNED_WALLETS_PANE(25),
        UNRECOGNIZED(-1);
        
        public static final int PREVIEW_PRESET_ACCOUNT_NUMBER_PANE_VALUE = 1;
        public static final int PREVIEW_PRESET_ACCOUNT_SELECT_PANE_VALUE = 2;
        public static final int PREVIEW_PRESET_CONNECTED_PANE_VALUE = 3;
        public static final int PREVIEW_PRESET_CREDENTIAL_PANE_VALUE = 4;
        public static final int PREVIEW_PRESET_ERROR_PANE_VALUE = 5;
        public static final int PREVIEW_PRESET_EUCONSENT_PANE_VALUE = 6;
        public static final int PREVIEW_PRESET_EU_EDUCATION_PANE_VALUE = 24;
        public static final int PREVIEW_PRESET_EXIT_PANE_VALUE = 7;
        public static final int PREVIEW_PRESET_INSTITUTION_SEARCH_PANE_VALUE = 8;
        public static final int PREVIEW_PRESET_INSTITUTION_SELECT_PANE_VALUE = 9;
        public static final int PREVIEW_PRESET_LOADING_PANE_VALUE = 10;
        public static final int PREVIEW_PRESET_MANUAL_VERIFICATION_OF_INCOME_START_PANE_VALUE = 11;
        public static final int PREVIEW_PRESET_MANUAL_VERIFICATION_OF_INCOME_UPLOAD_COMPLETE_PANE_VALUE = 12;
        public static final int PREVIEW_PRESET_MANUAL_VERIFICATION_OF_INCOME_UPLOAD_PANE_VALUE = 13;
        public static final int PREVIEW_PRESET_MFA_DEVICE_PANE_VALUE = 14;
        public static final int PREVIEW_PRESET_MFA_QUESTION_PANE_VALUE = 15;
        public static final int PREVIEW_PRESET_MFA_SELECTION_PANE_VALUE = 16;
        public static final int PREVIEW_PRESET_OAUTH_LOADING_PANE_VALUE = 17;
        public static final int PREVIEW_PRESET_PRIVACY_INTERSTITIAL_PANE_VALUE = 18;
        public static final int PREVIEW_PRESET_PRODUCT_SCOPES_TRANSPARENCY_PANE_VALUE = 22;
        public static final int PREVIEW_PRESET_PRODUCT_SCOPES_TRANSPARENCY_UPDATE_PANE_VALUE = 23;
        public static final int PREVIEW_PRESET_RECAPTCHA_PANE_VALUE = 19;
        public static final int PREVIEW_PRESET_RECONNECTED_PANE_VALUE = 20;
        public static final int PREVIEW_PRESET_ROUTING_NUMBER_PANE_VALUE = 21;
        public static final int PREVIEW_PRESET_UNKNOWN_VALUE = 0;
        public static final int PREVIEW_PRESET_WEB3_PINNED_WALLETS_PANE_VALUE = 25;

        /* renamed from: b  reason: collision with root package name */
        public static final Internal.EnumLiteMap<b> f21931b = null;

        /* renamed from: a  reason: collision with root package name */
        public final int f21933a;

        public class a implements Internal.EnumLiteMap<b> {
            public Internal.EnumLite findValueByNumber(int i10) {
                return b.forNumber(i10);
            }
        }

        /* renamed from: com.plaid.internal.core.protos.link.workflow.primitives.PreviewOuterClass$Preview$b$b  reason: collision with other inner class name */
        public static final class C0323b implements Internal.EnumVerifier {

            /* renamed from: a  reason: collision with root package name */
            public static final Internal.EnumVerifier f21934a = null;

            static {
                f21934a = new C0323b();
            }

            public boolean isInRange(int i10) {
                return b.forNumber(i10) != null;
            }
        }

        /* access modifiers changed from: public */
        static {
            f21931b = new a();
        }

        /* access modifiers changed from: public */
        b(int i10) {
            this.f21933a = i10;
        }

        public static b forNumber(int i10) {
            switch (i10) {
                case 0:
                    return PREVIEW_PRESET_UNKNOWN;
                case 1:
                    return PREVIEW_PRESET_ACCOUNT_NUMBER_PANE;
                case 2:
                    return PREVIEW_PRESET_ACCOUNT_SELECT_PANE;
                case 3:
                    return PREVIEW_PRESET_CONNECTED_PANE;
                case 4:
                    return PREVIEW_PRESET_CREDENTIAL_PANE;
                case 5:
                    return PREVIEW_PRESET_ERROR_PANE;
                case 6:
                    return PREVIEW_PRESET_EUCONSENT_PANE;
                case 7:
                    return PREVIEW_PRESET_EXIT_PANE;
                case 8:
                    return PREVIEW_PRESET_INSTITUTION_SEARCH_PANE;
                case 9:
                    return PREVIEW_PRESET_INSTITUTION_SELECT_PANE;
                case 10:
                    return PREVIEW_PRESET_LOADING_PANE;
                case 11:
                    return PREVIEW_PRESET_MANUAL_VERIFICATION_OF_INCOME_START_PANE;
                case 12:
                    return PREVIEW_PRESET_MANUAL_VERIFICATION_OF_INCOME_UPLOAD_COMPLETE_PANE;
                case 13:
                    return PREVIEW_PRESET_MANUAL_VERIFICATION_OF_INCOME_UPLOAD_PANE;
                case 14:
                    return PREVIEW_PRESET_MFA_DEVICE_PANE;
                case 15:
                    return PREVIEW_PRESET_MFA_QUESTION_PANE;
                case 16:
                    return PREVIEW_PRESET_MFA_SELECTION_PANE;
                case 17:
                    return PREVIEW_PRESET_OAUTH_LOADING_PANE;
                case 18:
                    return PREVIEW_PRESET_PRIVACY_INTERSTITIAL_PANE;
                case 19:
                    return PREVIEW_PRESET_RECAPTCHA_PANE;
                case 20:
                    return PREVIEW_PRESET_RECONNECTED_PANE;
                case 21:
                    return PREVIEW_PRESET_ROUTING_NUMBER_PANE;
                case 22:
                    return PREVIEW_PRESET_PRODUCT_SCOPES_TRANSPARENCY_PANE;
                case 23:
                    return PREVIEW_PRESET_PRODUCT_SCOPES_TRANSPARENCY_UPDATE_PANE;
                case 24:
                    return PREVIEW_PRESET_EU_EDUCATION_PANE;
                case 25:
                    return PREVIEW_PRESET_WEB3_PINNED_WALLETS_PANE;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<b> internalGetValueMap() {
            return f21931b;
        }

        public static Internal.EnumVerifier internalGetVerifier() {
            return C0323b.f21934a;
        }

        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.f21933a;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        @Deprecated
        public static b valueOf(int i10) {
            return forNumber(i10);
        }
    }

    public enum c implements Internal.EnumLite {
        PREVIEW_SCENARIO_UNKNOWN(0),
        PREVIEW_SCENARIO_ACCOUNT_SELECT_V2(1),
        PREVIEW_SCENARIO_SCROLLED_TO_BOTTOM(2),
        PREVIEW_SCENARIO_ENTERING_CODE(3),
        PREVIEW_SCENARIO_NO_RESULTS(4),
        PREVIEW_SCENARIO_UPDATE_MODE(5),
        PREVIEW_SCENARIO_PST_CONSENT(6),
        PREVIEW_SCENARIO_PST_CONSENT_MODAL_OPEN(7),
        UNRECOGNIZED(-1);
        
        public static final int PREVIEW_SCENARIO_ACCOUNT_SELECT_V2_VALUE = 1;
        public static final int PREVIEW_SCENARIO_ENTERING_CODE_VALUE = 3;
        public static final int PREVIEW_SCENARIO_NO_RESULTS_VALUE = 4;
        public static final int PREVIEW_SCENARIO_PST_CONSENT_MODAL_OPEN_VALUE = 7;
        public static final int PREVIEW_SCENARIO_PST_CONSENT_VALUE = 6;
        public static final int PREVIEW_SCENARIO_SCROLLED_TO_BOTTOM_VALUE = 2;
        public static final int PREVIEW_SCENARIO_UNKNOWN_VALUE = 0;
        public static final int PREVIEW_SCENARIO_UPDATE_MODE_VALUE = 5;

        /* renamed from: b  reason: collision with root package name */
        public static final Internal.EnumLiteMap<c> f21935b = null;

        /* renamed from: a  reason: collision with root package name */
        public final int f21937a;

        public class a implements Internal.EnumLiteMap<c> {
            public Internal.EnumLite findValueByNumber(int i10) {
                return c.forNumber(i10);
            }
        }

        public static final class b implements Internal.EnumVerifier {

            /* renamed from: a  reason: collision with root package name */
            public static final Internal.EnumVerifier f21938a = null;

            static {
                f21938a = new b();
            }

            public boolean isInRange(int i10) {
                return c.forNumber(i10) != null;
            }
        }

        /* access modifiers changed from: public */
        static {
            f21935b = new a();
        }

        /* access modifiers changed from: public */
        c(int i10) {
            this.f21937a = i10;
        }

        public static c forNumber(int i10) {
            switch (i10) {
                case 0:
                    return PREVIEW_SCENARIO_UNKNOWN;
                case 1:
                    return PREVIEW_SCENARIO_ACCOUNT_SELECT_V2;
                case 2:
                    return PREVIEW_SCENARIO_SCROLLED_TO_BOTTOM;
                case 3:
                    return PREVIEW_SCENARIO_ENTERING_CODE;
                case 4:
                    return PREVIEW_SCENARIO_NO_RESULTS;
                case 5:
                    return PREVIEW_SCENARIO_UPDATE_MODE;
                case 6:
                    return PREVIEW_SCENARIO_PST_CONSENT;
                case 7:
                    return PREVIEW_SCENARIO_PST_CONSENT_MODAL_OPEN;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<c> internalGetValueMap() {
            return f21935b;
        }

        public static Internal.EnumVerifier internalGetVerifier() {
            return b.f21938a;
        }

        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.f21937a;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        @Deprecated
        public static c valueOf(int i10) {
            return forNumber(i10);
        }
    }

    static {
        PreviewOuterClass$Preview previewOuterClass$Preview = new PreviewOuterClass$Preview();
        DEFAULT_INSTANCE = previewOuterClass$Preview;
        GeneratedMessageLite.registerDefaultInstance(PreviewOuterClass$Preview.class, previewOuterClass$Preview);
    }

    private PreviewOuterClass$Preview() {
    }

    /* access modifiers changed from: private */
    public void addAllProducts(Iterable<String> iterable) {
        ensureProductsIsMutable();
        AbstractMessageLite.addAll(iterable, this.products_);
    }

    /* access modifiers changed from: private */
    public void addProducts(String str) {
        str.getClass();
        ensureProductsIsMutable();
        this.products_.add(str);
    }

    /* access modifiers changed from: private */
    public void addProductsBytes(ByteString byteString) {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        ensureProductsIsMutable();
        this.products_.add(byteString.toStringUtf8());
    }

    /* access modifiers changed from: private */
    public void clearCobrandingConfig() {
        this.cobrandingConfig_ = null;
    }

    /* access modifiers changed from: private */
    public void clearLinkCustomization() {
        this.linkCustomization_ = null;
    }

    /* access modifiers changed from: private */
    public void clearLocale() {
        this.locale_ = null;
    }

    /* access modifiers changed from: private */
    public void clearPreset() {
        this.preset_ = 0;
    }

    /* access modifiers changed from: private */
    public void clearProducts() {
        this.products_ = GeneratedMessageLite.emptyProtobufList();
    }

    /* access modifiers changed from: private */
    public void clearScenario() {
        this.scenario_ = 0;
    }

    private void ensureProductsIsMutable() {
        Internal.ProtobufList<String> protobufList = this.products_;
        if (!protobufList.isModifiable()) {
            this.products_ = GeneratedMessageLite.mutableCopy(protobufList);
        }
    }

    public static PreviewOuterClass$Preview getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* access modifiers changed from: private */
    public void mergeCobrandingConfig(CobrandingConfig cobrandingConfig) {
        cobrandingConfig.getClass();
        CobrandingConfig cobrandingConfig2 = this.cobrandingConfig_;
        if (cobrandingConfig2 == null || cobrandingConfig2 == CobrandingConfig.getDefaultInstance()) {
            this.cobrandingConfig_ = cobrandingConfig;
        } else {
            this.cobrandingConfig_ = (CobrandingConfig) ((CobrandingConfig.a) CobrandingConfig.newBuilder(this.cobrandingConfig_).mergeFrom(cobrandingConfig)).buildPartial();
        }
    }

    /* access modifiers changed from: private */
    public void mergeLinkCustomization(LinkCustomizations$LinkCustomization linkCustomizations$LinkCustomization) {
        linkCustomizations$LinkCustomization.getClass();
        LinkCustomizations$LinkCustomization linkCustomizations$LinkCustomization2 = this.linkCustomization_;
        if (linkCustomizations$LinkCustomization2 == null || linkCustomizations$LinkCustomization2 == LinkCustomizations$LinkCustomization.getDefaultInstance()) {
            this.linkCustomization_ = linkCustomizations$LinkCustomization;
        } else {
            this.linkCustomization_ = (LinkCustomizations$LinkCustomization) ((LinkCustomizations$LinkCustomization.c) LinkCustomizations$LinkCustomization.newBuilder(this.linkCustomization_).mergeFrom(linkCustomizations$LinkCustomization)).buildPartial();
        }
    }

    /* access modifiers changed from: private */
    public void mergeLocale(LocaleOuterClass$Locale localeOuterClass$Locale) {
        localeOuterClass$Locale.getClass();
        LocaleOuterClass$Locale localeOuterClass$Locale2 = this.locale_;
        if (localeOuterClass$Locale2 == null || localeOuterClass$Locale2 == LocaleOuterClass$Locale.getDefaultInstance()) {
            this.locale_ = localeOuterClass$Locale;
        } else {
            this.locale_ = (LocaleOuterClass$Locale) ((LocaleOuterClass$Locale.a) LocaleOuterClass$Locale.newBuilder(this.locale_).mergeFrom(localeOuterClass$Locale)).buildPartial();
        }
    }

    public static a newBuilder() {
        return (a) DEFAULT_INSTANCE.createBuilder();
    }

    public static PreviewOuterClass$Preview parseDelimitedFrom(InputStream inputStream) {
        return (PreviewOuterClass$Preview) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static PreviewOuterClass$Preview parseFrom(ByteBuffer byteBuffer) {
        return (PreviewOuterClass$Preview) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<PreviewOuterClass$Preview> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* access modifiers changed from: private */
    public void setCobrandingConfig(CobrandingConfig cobrandingConfig) {
        cobrandingConfig.getClass();
        this.cobrandingConfig_ = cobrandingConfig;
    }

    /* access modifiers changed from: private */
    public void setLinkCustomization(LinkCustomizations$LinkCustomization linkCustomizations$LinkCustomization) {
        linkCustomizations$LinkCustomization.getClass();
        this.linkCustomization_ = linkCustomizations$LinkCustomization;
    }

    /* access modifiers changed from: private */
    public void setLocale(LocaleOuterClass$Locale localeOuterClass$Locale) {
        localeOuterClass$Locale.getClass();
        this.locale_ = localeOuterClass$Locale;
    }

    /* access modifiers changed from: private */
    public void setPreset(b bVar) {
        this.preset_ = bVar.getNumber();
    }

    /* access modifiers changed from: private */
    public void setPresetValue(int i10) {
        this.preset_ = i10;
    }

    /* access modifiers changed from: private */
    public void setProducts(int i10, String str) {
        str.getClass();
        ensureProductsIsMutable();
        this.products_.set(i10, str);
    }

    /* access modifiers changed from: private */
    public void setScenario(c cVar) {
        this.scenario_ = cVar.getNumber();
    }

    /* access modifiers changed from: private */
    public void setScenarioValue(int i10) {
        this.scenario_ = i10;
    }

    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (zd.f23696a[methodToInvoke.ordinal()]) {
            case 1:
                return new PreviewOuterClass$Preview();
            case 2:
                return new a();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0006\u0000\u0000\u0001\u0006\u0006\u0000\u0001\u0000\u0001\f\u0002\f\u0003Ț\u0004\t\u0005\t\u0006\t", new Object[]{"preset_", "scenario_", "products_", "locale_", "linkCustomization_", "cobrandingConfig_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<PreviewOuterClass$Preview> parser = PARSER;
                if (parser == null) {
                    synchronized (PreviewOuterClass$Preview.class) {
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

    public CobrandingConfig getCobrandingConfig() {
        CobrandingConfig cobrandingConfig = this.cobrandingConfig_;
        return cobrandingConfig == null ? CobrandingConfig.getDefaultInstance() : cobrandingConfig;
    }

    public LinkCustomizations$LinkCustomization getLinkCustomization() {
        LinkCustomizations$LinkCustomization linkCustomizations$LinkCustomization = this.linkCustomization_;
        return linkCustomizations$LinkCustomization == null ? LinkCustomizations$LinkCustomization.getDefaultInstance() : linkCustomizations$LinkCustomization;
    }

    public LocaleOuterClass$Locale getLocale() {
        LocaleOuterClass$Locale localeOuterClass$Locale = this.locale_;
        return localeOuterClass$Locale == null ? LocaleOuterClass$Locale.getDefaultInstance() : localeOuterClass$Locale;
    }

    public b getPreset() {
        b forNumber = b.forNumber(this.preset_);
        if (forNumber == null) {
            return b.UNRECOGNIZED;
        }
        return forNumber;
    }

    public int getPresetValue() {
        return this.preset_;
    }

    public String getProducts(int i10) {
        return this.products_.get(i10);
    }

    public ByteString getProductsBytes(int i10) {
        return ByteString.copyFromUtf8(this.products_.get(i10));
    }

    public int getProductsCount() {
        return this.products_.size();
    }

    public List<String> getProductsList() {
        return this.products_;
    }

    public c getScenario() {
        c forNumber = c.forNumber(this.scenario_);
        if (forNumber == null) {
            return c.UNRECOGNIZED;
        }
        return forNumber;
    }

    public int getScenarioValue() {
        return this.scenario_;
    }

    public boolean hasCobrandingConfig() {
        return this.cobrandingConfig_ != null;
    }

    public boolean hasLinkCustomization() {
        return this.linkCustomization_ != null;
    }

    public boolean hasLocale() {
        return this.locale_ != null;
    }

    public static a newBuilder(PreviewOuterClass$Preview previewOuterClass$Preview) {
        return (a) DEFAULT_INSTANCE.createBuilder(previewOuterClass$Preview);
    }

    public static PreviewOuterClass$Preview parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (PreviewOuterClass$Preview) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static PreviewOuterClass$Preview parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return (PreviewOuterClass$Preview) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static PreviewOuterClass$Preview parseFrom(ByteString byteString) {
        return (PreviewOuterClass$Preview) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static PreviewOuterClass$Preview parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return (PreviewOuterClass$Preview) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static PreviewOuterClass$Preview parseFrom(byte[] bArr) {
        return (PreviewOuterClass$Preview) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static PreviewOuterClass$Preview parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
        return (PreviewOuterClass$Preview) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static PreviewOuterClass$Preview parseFrom(InputStream inputStream) {
        return (PreviewOuterClass$Preview) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static PreviewOuterClass$Preview parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (PreviewOuterClass$Preview) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static PreviewOuterClass$Preview parseFrom(CodedInputStream codedInputStream) {
        return (PreviewOuterClass$Preview) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static PreviewOuterClass$Preview parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (PreviewOuterClass$Preview) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
