package com.plaid.internal.core.protos.link.workflow.nodes.panes;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Parser;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.BetaAssetsUserSelectionPaneOuterClass$BetaAssetsUserSelectionPane;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.BetaButtonSuccessEnrollmentPaneOuterClass$BetaButtonSuccessEnrollmentPane;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.BetaButtonWithAccountListPaneOuterClass$BetaButtonWithAccountListPane;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.BetaButtonWithMultiTablePaneOuterClass$BetaButtonWithMultiTablePane;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.BetaButtonWithMultiTableRowPaneOuterClass$BetaButtonWithMultiTableRowPane;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.BetaButtonWithTabularListPaneOuterClass$BetaButtonWithTabularListPane;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.BetaCardDetailsEntryPaneOuterClass$BetaCardDetailsEntryPane;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.BetaExternalExtractionPaneOuterClass$BetaExternalExtractionPane;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.BetaSwitchSearchAndSelectPaneOuterClass$BetaSwitchSearchAndSelectPane;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.BetaUnifiedConsentPaneOuterClass$BetaUnifiedConsentPane;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.BetaUploadPaneOuterClass$BetaUploadPane;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.BetaUserInputEnrollmentPaneOuterClass$BetaUserInputEnrollmentPane;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.BetaUserInputRuxEnrollmentPane$BetaUserInputRUXEnrollmentPane;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.BetaUserInputSuccessEnrollmentPaneOuterClass$BetaUserInputSuccessEnrollmentPane;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.BetaUserInputWithSearcherPaneOuterClass$BetaUserInputWithSearcherPane;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.BetaWeb3SignaturePaneOuterClass$BetaWeb3SignaturePane;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.BetaWeb3WalletPaneOuterClass$BetaWeb3WalletPane;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.ButtonListPaneOuterClass$ButtonListPane;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.ButtonPaneOuterClass$ButtonPane;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.ButtonWithAccordionPaneOuterClass$ButtonWithAccordionPane;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.ButtonWithCardsPaneOuterClass$ButtonWithCardsPane;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.ButtonWithTablePaneOuterClass$ButtonWithTablePane;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.ButtonWithWebviewPaneOuterClass$ButtonWithWebviewPane;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.ChallengePaneOuterClass$ChallengePane;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.ConsentPaneOuterClass$ConsentPane;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.CredentialsPaneOuterClass$CredentialsPane;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.FlexiblePaneOuterClass$FlexiblePane;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.GridSelectionPaneOuterClass$GridSelectionPane;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.HeadlessOAuthPaneOuterClass$HeadlessOAuthPane;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.LoadingPaneOuterClass$LoadingPane;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.OauthPane$OAuthPane;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.OrderedListPaneOuterClass$OrderedListPane;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$Navigation;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PresentationMode;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.QrCodePane$QRCodePane;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.SearchAndSelectPaneOuterClass$SearchAndSelectPane;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.SessionHandoffPaneOuterClass$SessionHandoffPane;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.SinkPaneOuterClass$SinkPane;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.SourcePaneOuterClass$SourcePane;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.UserInputPaneOuterClass$UserInputPane;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.UserSelectionPaneOuterClass$UserSelectionPane;
import com.plaid.internal.sa;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class Pane$PaneRendering extends GeneratedMessageLite<Pane$PaneRendering, a> implements f {
    public static final int BETA_ASSETS_USER_SELECTION_FIELD_NUMBER = 122;
    public static final int BETA_BUTTON_SUCCESS_ENROLLMENT_FIELD_NUMBER = 138;
    public static final int BETA_BUTTON_WITH_ACCOUNT_LIST_FIELD_NUMBER = 124;
    public static final int BETA_BUTTON_WITH_MULTI_TABLE_FIELD_NUMBER = 121;
    public static final int BETA_BUTTON_WITH_MULTI_TABLE_ROW_FIELD_NUMBER = 134;
    public static final int BETA_BUTTON_WITH_TABULAR_LIST_FIELD_NUMBER = 123;
    public static final int BETA_CARD_DETAILS_ENTRY_FIELD_NUMBER = 132;
    public static final int BETA_EXTERNAL_EXTRACTION_FIELD_NUMBER = 133;
    public static final int BETA_SWITCH_SEARCH_AND_SELECT_FIELD_NUMBER = 119;
    public static final int BETA_UNIFIED_CONSENT_FIELD_NUMBER = 130;
    public static final int BETA_UPLOAD_FIELD_NUMBER = 118;
    public static final int BETA_USER_INPUT_ENROLLMENT_FIELD_NUMBER = 139;
    public static final int BETA_USER_INPUT_RUX_ENROLLMENT_FIELD_NUMBER = 135;
    public static final int BETA_USER_INPUT_SUCCESS_ENROLLMENT_FIELD_NUMBER = 137;
    public static final int BETA_USER_INPUT_WITH_SEARCHER_FIELD_NUMBER = 126;
    public static final int BETA_WEB3_SIGNATURE_FIELD_NUMBER = 129;
    public static final int BETA_WEB3_WALLET_FIELD_NUMBER = 127;
    public static final int BUTTON_FIELD_NUMBER = 105;
    public static final int BUTTON_LIST_FIELD_NUMBER = 106;
    public static final int BUTTON_WITH_ACCORDION_FIELD_NUMBER = 107;
    public static final int BUTTON_WITH_CARDS_FIELD_NUMBER = 108;
    public static final int BUTTON_WITH_TABLE_FIELD_NUMBER = 109;
    public static final int BUTTON_WITH_WEBVIEW_FIELD_NUMBER = 110;
    public static final int CHALLENGE_FIELD_NUMBER = 117;
    public static final int CONSENT_FIELD_NUMBER = 104;
    public static final int CREDENTIALS_FIELD_NUMBER = 103;
    /* access modifiers changed from: private */
    public static final Pane$PaneRendering DEFAULT_INSTANCE;
    public static final int FLEXIBLE_FIELD_NUMBER = 128;
    public static final int GRID_SELECTION_FIELD_NUMBER = 114;
    public static final int HEADLESS_O_AUTH_FIELD_NUMBER = 120;
    public static final int ID_FIELD_NUMBER = 1;
    public static final int LOADING_FIELD_NUMBER = 131;
    public static final int NAVIGATION_FIELD_NUMBER = 3;
    public static final int OAUTH_FIELD_NUMBER = 115;
    public static final int ORDERED_LIST_FIELD_NUMBER = 116;
    public static final int PANE_NODE_ID_FIELD_NUMBER = 2;
    private static volatile Parser<Pane$PaneRendering> PARSER = null;
    public static final int PRESENTATION_MODE_FIELD_NUMBER = 8;
    public static final int QR_CODE_FIELD_NUMBER = 125;
    public static final int RENDERING_PROPERTY_KEY_FIELD_NUMBER = 100;
    public static final int SANDBOX_MESSAGE_FIELD_NUMBER = 4;
    public static final int SEARCH_AND_SELECT_FIELD_NUMBER = 111;
    public static final int SESSION_HANDOFF_FIELD_NUMBER = 136;
    public static final int SINK_FIELD_NUMBER = 102;
    public static final int SOURCE_FIELD_NUMBER = 101;
    public static final int USER_INPUT_FIELD_NUMBER = 112;
    public static final int USER_SELECTION_FIELD_NUMBER = 113;
    private String id_ = "";
    private Pane$Navigation navigation_;
    private String paneNodeId_ = "";
    private Pane$PresentationMode presentationMode_;
    private int renderingCase_ = 0;
    private String renderingPropertyKey_ = "";
    private Object rendering_;
    private String sandboxMessage_ = "";

    public enum b {
        SOURCE(101),
        SINK(102),
        CREDENTIALS(103),
        CONSENT(104),
        BUTTON(105),
        BUTTON_LIST(106),
        BUTTON_WITH_ACCORDION(107),
        BUTTON_WITH_CARDS(108),
        BUTTON_WITH_TABLE(109),
        BUTTON_WITH_WEBVIEW(110),
        SEARCH_AND_SELECT(111),
        USER_INPUT(112),
        USER_SELECTION(113),
        GRID_SELECTION(114),
        OAUTH(115),
        ORDERED_LIST(116),
        CHALLENGE(117),
        BETA_UPLOAD(118),
        BETA_SWITCH_SEARCH_AND_SELECT(119),
        HEADLESS_O_AUTH(120),
        BETA_BUTTON_WITH_MULTI_TABLE(121),
        BETA_ASSETS_USER_SELECTION(122),
        BETA_BUTTON_WITH_TABULAR_LIST(123),
        BETA_BUTTON_WITH_ACCOUNT_LIST(124),
        QR_CODE(125),
        BETA_USER_INPUT_WITH_SEARCHER(126),
        BETA_WEB3_WALLET(127),
        FLEXIBLE(128),
        BETA_WEB3_SIGNATURE(129),
        BETA_UNIFIED_CONSENT(130),
        LOADING(131),
        BETA_CARD_DETAILS_ENTRY(132),
        BETA_EXTERNAL_EXTRACTION(133),
        BETA_BUTTON_WITH_MULTI_TABLE_ROW(134),
        BETA_USER_INPUT_RUX_ENROLLMENT(135),
        SESSION_HANDOFF(136),
        BETA_USER_INPUT_SUCCESS_ENROLLMENT(137),
        BETA_BUTTON_SUCCESS_ENROLLMENT(138),
        BETA_USER_INPUT_ENROLLMENT(139),
        RENDERING_NOT_SET(0);
        

        /* renamed from: a  reason: collision with root package name */
        public final int f21903a;

        /* access modifiers changed from: public */
        b(int i10) {
            this.f21903a = i10;
        }

        public static b forNumber(int i10) {
            if (i10 == 0) {
                return RENDERING_NOT_SET;
            }
            switch (i10) {
                case 101:
                    return SOURCE;
                case 102:
                    return SINK;
                case 103:
                    return CREDENTIALS;
                case 104:
                    return CONSENT;
                case 105:
                    return BUTTON;
                case 106:
                    return BUTTON_LIST;
                case 107:
                    return BUTTON_WITH_ACCORDION;
                case 108:
                    return BUTTON_WITH_CARDS;
                case 109:
                    return BUTTON_WITH_TABLE;
                case 110:
                    return BUTTON_WITH_WEBVIEW;
                case 111:
                    return SEARCH_AND_SELECT;
                case 112:
                    return USER_INPUT;
                case 113:
                    return USER_SELECTION;
                case 114:
                    return GRID_SELECTION;
                case 115:
                    return OAUTH;
                case 116:
                    return ORDERED_LIST;
                case 117:
                    return CHALLENGE;
                case 118:
                    return BETA_UPLOAD;
                case 119:
                    return BETA_SWITCH_SEARCH_AND_SELECT;
                case 120:
                    return HEADLESS_O_AUTH;
                case 121:
                    return BETA_BUTTON_WITH_MULTI_TABLE;
                case 122:
                    return BETA_ASSETS_USER_SELECTION;
                case 123:
                    return BETA_BUTTON_WITH_TABULAR_LIST;
                case 124:
                    return BETA_BUTTON_WITH_ACCOUNT_LIST;
                case 125:
                    return QR_CODE;
                case 126:
                    return BETA_USER_INPUT_WITH_SEARCHER;
                case 127:
                    return BETA_WEB3_WALLET;
                case 128:
                    return FLEXIBLE;
                case 129:
                    return BETA_WEB3_SIGNATURE;
                case 130:
                    return BETA_UNIFIED_CONSENT;
                case 131:
                    return LOADING;
                case 132:
                    return BETA_CARD_DETAILS_ENTRY;
                case 133:
                    return BETA_EXTERNAL_EXTRACTION;
                case 134:
                    return BETA_BUTTON_WITH_MULTI_TABLE_ROW;
                case 135:
                    return BETA_USER_INPUT_RUX_ENROLLMENT;
                case 136:
                    return SESSION_HANDOFF;
                case 137:
                    return BETA_USER_INPUT_SUCCESS_ENROLLMENT;
                case 138:
                    return BETA_BUTTON_SUCCESS_ENROLLMENT;
                case 139:
                    return BETA_USER_INPUT_ENROLLMENT;
                default:
                    return null;
            }
        }

        public int getNumber() {
            return this.f21903a;
        }

        @Deprecated
        public static b valueOf(int i10) {
            return forNumber(i10);
        }
    }

    static {
        Pane$PaneRendering pane$PaneRendering = new Pane$PaneRendering();
        DEFAULT_INSTANCE = pane$PaneRendering;
        GeneratedMessageLite.registerDefaultInstance(Pane$PaneRendering.class, pane$PaneRendering);
    }

    private Pane$PaneRendering() {
    }

    /* access modifiers changed from: private */
    public void clearBetaAssetsUserSelection() {
        if (this.renderingCase_ == 122) {
            this.renderingCase_ = 0;
            this.rendering_ = null;
        }
    }

    /* access modifiers changed from: private */
    public void clearBetaButtonSuccessEnrollment() {
        if (this.renderingCase_ == 138) {
            this.renderingCase_ = 0;
            this.rendering_ = null;
        }
    }

    /* access modifiers changed from: private */
    public void clearBetaButtonWithAccountList() {
        if (this.renderingCase_ == 124) {
            this.renderingCase_ = 0;
            this.rendering_ = null;
        }
    }

    /* access modifiers changed from: private */
    public void clearBetaButtonWithMultiTable() {
        if (this.renderingCase_ == 121) {
            this.renderingCase_ = 0;
            this.rendering_ = null;
        }
    }

    /* access modifiers changed from: private */
    public void clearBetaButtonWithMultiTableRow() {
        if (this.renderingCase_ == 134) {
            this.renderingCase_ = 0;
            this.rendering_ = null;
        }
    }

    /* access modifiers changed from: private */
    public void clearBetaButtonWithTabularList() {
        if (this.renderingCase_ == 123) {
            this.renderingCase_ = 0;
            this.rendering_ = null;
        }
    }

    /* access modifiers changed from: private */
    public void clearBetaCardDetailsEntry() {
        if (this.renderingCase_ == 132) {
            this.renderingCase_ = 0;
            this.rendering_ = null;
        }
    }

    /* access modifiers changed from: private */
    public void clearBetaExternalExtraction() {
        if (this.renderingCase_ == 133) {
            this.renderingCase_ = 0;
            this.rendering_ = null;
        }
    }

    /* access modifiers changed from: private */
    public void clearBetaSwitchSearchAndSelect() {
        if (this.renderingCase_ == 119) {
            this.renderingCase_ = 0;
            this.rendering_ = null;
        }
    }

    /* access modifiers changed from: private */
    public void clearBetaUnifiedConsent() {
        if (this.renderingCase_ == 130) {
            this.renderingCase_ = 0;
            this.rendering_ = null;
        }
    }

    /* access modifiers changed from: private */
    public void clearBetaUpload() {
        if (this.renderingCase_ == 118) {
            this.renderingCase_ = 0;
            this.rendering_ = null;
        }
    }

    /* access modifiers changed from: private */
    public void clearBetaUserInputEnrollment() {
        if (this.renderingCase_ == 139) {
            this.renderingCase_ = 0;
            this.rendering_ = null;
        }
    }

    /* access modifiers changed from: private */
    public void clearBetaUserInputRuxEnrollment() {
        if (this.renderingCase_ == 135) {
            this.renderingCase_ = 0;
            this.rendering_ = null;
        }
    }

    /* access modifiers changed from: private */
    public void clearBetaUserInputSuccessEnrollment() {
        if (this.renderingCase_ == 137) {
            this.renderingCase_ = 0;
            this.rendering_ = null;
        }
    }

    /* access modifiers changed from: private */
    public void clearBetaUserInputWithSearcher() {
        if (this.renderingCase_ == 126) {
            this.renderingCase_ = 0;
            this.rendering_ = null;
        }
    }

    /* access modifiers changed from: private */
    public void clearBetaWeb3Signature() {
        if (this.renderingCase_ == 129) {
            this.renderingCase_ = 0;
            this.rendering_ = null;
        }
    }

    /* access modifiers changed from: private */
    public void clearBetaWeb3Wallet() {
        if (this.renderingCase_ == 127) {
            this.renderingCase_ = 0;
            this.rendering_ = null;
        }
    }

    /* access modifiers changed from: private */
    public void clearButton() {
        if (this.renderingCase_ == 105) {
            this.renderingCase_ = 0;
            this.rendering_ = null;
        }
    }

    /* access modifiers changed from: private */
    public void clearButtonList() {
        if (this.renderingCase_ == 106) {
            this.renderingCase_ = 0;
            this.rendering_ = null;
        }
    }

    /* access modifiers changed from: private */
    public void clearButtonWithAccordion() {
        if (this.renderingCase_ == 107) {
            this.renderingCase_ = 0;
            this.rendering_ = null;
        }
    }

    /* access modifiers changed from: private */
    public void clearButtonWithCards() {
        if (this.renderingCase_ == 108) {
            this.renderingCase_ = 0;
            this.rendering_ = null;
        }
    }

    /* access modifiers changed from: private */
    public void clearButtonWithTable() {
        if (this.renderingCase_ == 109) {
            this.renderingCase_ = 0;
            this.rendering_ = null;
        }
    }

    /* access modifiers changed from: private */
    public void clearButtonWithWebview() {
        if (this.renderingCase_ == 110) {
            this.renderingCase_ = 0;
            this.rendering_ = null;
        }
    }

    /* access modifiers changed from: private */
    public void clearChallenge() {
        if (this.renderingCase_ == 117) {
            this.renderingCase_ = 0;
            this.rendering_ = null;
        }
    }

    /* access modifiers changed from: private */
    public void clearConsent() {
        if (this.renderingCase_ == 104) {
            this.renderingCase_ = 0;
            this.rendering_ = null;
        }
    }

    /* access modifiers changed from: private */
    public void clearCredentials() {
        if (this.renderingCase_ == 103) {
            this.renderingCase_ = 0;
            this.rendering_ = null;
        }
    }

    /* access modifiers changed from: private */
    public void clearFlexible() {
        if (this.renderingCase_ == 128) {
            this.renderingCase_ = 0;
            this.rendering_ = null;
        }
    }

    /* access modifiers changed from: private */
    public void clearGridSelection() {
        if (this.renderingCase_ == 114) {
            this.renderingCase_ = 0;
            this.rendering_ = null;
        }
    }

    /* access modifiers changed from: private */
    public void clearHeadlessOAuth() {
        if (this.renderingCase_ == 120) {
            this.renderingCase_ = 0;
            this.rendering_ = null;
        }
    }

    /* access modifiers changed from: private */
    public void clearId() {
        this.id_ = getDefaultInstance().getId();
    }

    /* access modifiers changed from: private */
    public void clearLoading() {
        if (this.renderingCase_ == 131) {
            this.renderingCase_ = 0;
            this.rendering_ = null;
        }
    }

    /* access modifiers changed from: private */
    public void clearNavigation() {
        this.navigation_ = null;
    }

    /* access modifiers changed from: private */
    public void clearOauth() {
        if (this.renderingCase_ == 115) {
            this.renderingCase_ = 0;
            this.rendering_ = null;
        }
    }

    /* access modifiers changed from: private */
    public void clearOrderedList() {
        if (this.renderingCase_ == 116) {
            this.renderingCase_ = 0;
            this.rendering_ = null;
        }
    }

    /* access modifiers changed from: private */
    public void clearPaneNodeId() {
        this.paneNodeId_ = getDefaultInstance().getPaneNodeId();
    }

    /* access modifiers changed from: private */
    public void clearPresentationMode() {
        this.presentationMode_ = null;
    }

    /* access modifiers changed from: private */
    public void clearQrCode() {
        if (this.renderingCase_ == 125) {
            this.renderingCase_ = 0;
            this.rendering_ = null;
        }
    }

    /* access modifiers changed from: private */
    public void clearRendering() {
        this.renderingCase_ = 0;
        this.rendering_ = null;
    }

    /* access modifiers changed from: private */
    public void clearRenderingPropertyKey() {
        this.renderingPropertyKey_ = getDefaultInstance().getRenderingPropertyKey();
    }

    /* access modifiers changed from: private */
    public void clearSandboxMessage() {
        this.sandboxMessage_ = getDefaultInstance().getSandboxMessage();
    }

    /* access modifiers changed from: private */
    public void clearSearchAndSelect() {
        if (this.renderingCase_ == 111) {
            this.renderingCase_ = 0;
            this.rendering_ = null;
        }
    }

    /* access modifiers changed from: private */
    public void clearSessionHandoff() {
        if (this.renderingCase_ == 136) {
            this.renderingCase_ = 0;
            this.rendering_ = null;
        }
    }

    /* access modifiers changed from: private */
    public void clearSink() {
        if (this.renderingCase_ == 102) {
            this.renderingCase_ = 0;
            this.rendering_ = null;
        }
    }

    /* access modifiers changed from: private */
    public void clearSource() {
        if (this.renderingCase_ == 101) {
            this.renderingCase_ = 0;
            this.rendering_ = null;
        }
    }

    /* access modifiers changed from: private */
    public void clearUserInput() {
        if (this.renderingCase_ == 112) {
            this.renderingCase_ = 0;
            this.rendering_ = null;
        }
    }

    /* access modifiers changed from: private */
    public void clearUserSelection() {
        if (this.renderingCase_ == 113) {
            this.renderingCase_ = 0;
            this.rendering_ = null;
        }
    }

    public static Pane$PaneRendering getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* access modifiers changed from: private */
    public void mergeBetaAssetsUserSelection(BetaAssetsUserSelectionPaneOuterClass$BetaAssetsUserSelectionPane.Rendering rendering) {
        rendering.getClass();
        if (this.renderingCase_ != 122 || this.rendering_ == BetaAssetsUserSelectionPaneOuterClass$BetaAssetsUserSelectionPane.Rendering.getDefaultInstance()) {
            this.rendering_ = rendering;
        } else {
            this.rendering_ = ((BetaAssetsUserSelectionPaneOuterClass$BetaAssetsUserSelectionPane.Rendering.a) BetaAssetsUserSelectionPaneOuterClass$BetaAssetsUserSelectionPane.Rendering.newBuilder((BetaAssetsUserSelectionPaneOuterClass$BetaAssetsUserSelectionPane.Rendering) this.rendering_).mergeFrom(rendering)).buildPartial();
        }
        this.renderingCase_ = 122;
    }

    /* access modifiers changed from: private */
    public void mergeBetaButtonSuccessEnrollment(BetaButtonSuccessEnrollmentPaneOuterClass$BetaButtonSuccessEnrollmentPane.Rendering rendering) {
        rendering.getClass();
        if (this.renderingCase_ != 138 || this.rendering_ == BetaButtonSuccessEnrollmentPaneOuterClass$BetaButtonSuccessEnrollmentPane.Rendering.getDefaultInstance()) {
            this.rendering_ = rendering;
        } else {
            this.rendering_ = ((BetaButtonSuccessEnrollmentPaneOuterClass$BetaButtonSuccessEnrollmentPane.Rendering.a) BetaButtonSuccessEnrollmentPaneOuterClass$BetaButtonSuccessEnrollmentPane.Rendering.newBuilder((BetaButtonSuccessEnrollmentPaneOuterClass$BetaButtonSuccessEnrollmentPane.Rendering) this.rendering_).mergeFrom(rendering)).buildPartial();
        }
        this.renderingCase_ = 138;
    }

    /* access modifiers changed from: private */
    public void mergeBetaButtonWithAccountList(BetaButtonWithAccountListPaneOuterClass$BetaButtonWithAccountListPane.Rendering rendering) {
        rendering.getClass();
        if (this.renderingCase_ != 124 || this.rendering_ == BetaButtonWithAccountListPaneOuterClass$BetaButtonWithAccountListPane.Rendering.getDefaultInstance()) {
            this.rendering_ = rendering;
        } else {
            this.rendering_ = ((BetaButtonWithAccountListPaneOuterClass$BetaButtonWithAccountListPane.Rendering.b) BetaButtonWithAccountListPaneOuterClass$BetaButtonWithAccountListPane.Rendering.newBuilder((BetaButtonWithAccountListPaneOuterClass$BetaButtonWithAccountListPane.Rendering) this.rendering_).mergeFrom(rendering)).buildPartial();
        }
        this.renderingCase_ = 124;
    }

    /* access modifiers changed from: private */
    public void mergeBetaButtonWithMultiTable(BetaButtonWithMultiTablePaneOuterClass$BetaButtonWithMultiTablePane.Rendering rendering) {
        rendering.getClass();
        if (this.renderingCase_ != 121 || this.rendering_ == BetaButtonWithMultiTablePaneOuterClass$BetaButtonWithMultiTablePane.Rendering.getDefaultInstance()) {
            this.rendering_ = rendering;
        } else {
            this.rendering_ = ((BetaButtonWithMultiTablePaneOuterClass$BetaButtonWithMultiTablePane.Rendering.a) BetaButtonWithMultiTablePaneOuterClass$BetaButtonWithMultiTablePane.Rendering.newBuilder((BetaButtonWithMultiTablePaneOuterClass$BetaButtonWithMultiTablePane.Rendering) this.rendering_).mergeFrom(rendering)).buildPartial();
        }
        this.renderingCase_ = 121;
    }

    /* access modifiers changed from: private */
    public void mergeBetaButtonWithMultiTableRow(BetaButtonWithMultiTableRowPaneOuterClass$BetaButtonWithMultiTableRowPane.Rendering rendering) {
        rendering.getClass();
        if (this.renderingCase_ != 134 || this.rendering_ == BetaButtonWithMultiTableRowPaneOuterClass$BetaButtonWithMultiTableRowPane.Rendering.getDefaultInstance()) {
            this.rendering_ = rendering;
        } else {
            this.rendering_ = ((BetaButtonWithMultiTableRowPaneOuterClass$BetaButtonWithMultiTableRowPane.Rendering.a) BetaButtonWithMultiTableRowPaneOuterClass$BetaButtonWithMultiTableRowPane.Rendering.newBuilder((BetaButtonWithMultiTableRowPaneOuterClass$BetaButtonWithMultiTableRowPane.Rendering) this.rendering_).mergeFrom(rendering)).buildPartial();
        }
        this.renderingCase_ = 134;
    }

    /* access modifiers changed from: private */
    public void mergeBetaButtonWithTabularList(BetaButtonWithTabularListPaneOuterClass$BetaButtonWithTabularListPane.Rendering rendering) {
        rendering.getClass();
        if (this.renderingCase_ != 123 || this.rendering_ == BetaButtonWithTabularListPaneOuterClass$BetaButtonWithTabularListPane.Rendering.getDefaultInstance()) {
            this.rendering_ = rendering;
        } else {
            this.rendering_ = ((BetaButtonWithTabularListPaneOuterClass$BetaButtonWithTabularListPane.Rendering.a) BetaButtonWithTabularListPaneOuterClass$BetaButtonWithTabularListPane.Rendering.newBuilder((BetaButtonWithTabularListPaneOuterClass$BetaButtonWithTabularListPane.Rendering) this.rendering_).mergeFrom(rendering)).buildPartial();
        }
        this.renderingCase_ = 123;
    }

    /* access modifiers changed from: private */
    public void mergeBetaCardDetailsEntry(BetaCardDetailsEntryPaneOuterClass$BetaCardDetailsEntryPane.Rendering rendering) {
        rendering.getClass();
        if (this.renderingCase_ != 132 || this.rendering_ == BetaCardDetailsEntryPaneOuterClass$BetaCardDetailsEntryPane.Rendering.getDefaultInstance()) {
            this.rendering_ = rendering;
        } else {
            this.rendering_ = ((BetaCardDetailsEntryPaneOuterClass$BetaCardDetailsEntryPane.Rendering.a) BetaCardDetailsEntryPaneOuterClass$BetaCardDetailsEntryPane.Rendering.newBuilder((BetaCardDetailsEntryPaneOuterClass$BetaCardDetailsEntryPane.Rendering) this.rendering_).mergeFrom(rendering)).buildPartial();
        }
        this.renderingCase_ = 132;
    }

    /* access modifiers changed from: private */
    public void mergeBetaExternalExtraction(BetaExternalExtractionPaneOuterClass$BetaExternalExtractionPane.Rendering rendering) {
        rendering.getClass();
        if (this.renderingCase_ != 133 || this.rendering_ == BetaExternalExtractionPaneOuterClass$BetaExternalExtractionPane.Rendering.getDefaultInstance()) {
            this.rendering_ = rendering;
        } else {
            this.rendering_ = ((BetaExternalExtractionPaneOuterClass$BetaExternalExtractionPane.Rendering.a) BetaExternalExtractionPaneOuterClass$BetaExternalExtractionPane.Rendering.newBuilder((BetaExternalExtractionPaneOuterClass$BetaExternalExtractionPane.Rendering) this.rendering_).mergeFrom(rendering)).buildPartial();
        }
        this.renderingCase_ = 133;
    }

    /* access modifiers changed from: private */
    public void mergeBetaSwitchSearchAndSelect(BetaSwitchSearchAndSelectPaneOuterClass$BetaSwitchSearchAndSelectPane.Rendering rendering) {
        rendering.getClass();
        if (this.renderingCase_ != 119 || this.rendering_ == BetaSwitchSearchAndSelectPaneOuterClass$BetaSwitchSearchAndSelectPane.Rendering.getDefaultInstance()) {
            this.rendering_ = rendering;
        } else {
            this.rendering_ = ((BetaSwitchSearchAndSelectPaneOuterClass$BetaSwitchSearchAndSelectPane.Rendering.a) BetaSwitchSearchAndSelectPaneOuterClass$BetaSwitchSearchAndSelectPane.Rendering.newBuilder((BetaSwitchSearchAndSelectPaneOuterClass$BetaSwitchSearchAndSelectPane.Rendering) this.rendering_).mergeFrom(rendering)).buildPartial();
        }
        this.renderingCase_ = 119;
    }

    /* access modifiers changed from: private */
    public void mergeBetaUnifiedConsent(BetaUnifiedConsentPaneOuterClass$BetaUnifiedConsentPane.Rendering rendering) {
        rendering.getClass();
        if (this.renderingCase_ != 130 || this.rendering_ == BetaUnifiedConsentPaneOuterClass$BetaUnifiedConsentPane.Rendering.getDefaultInstance()) {
            this.rendering_ = rendering;
        } else {
            this.rendering_ = ((BetaUnifiedConsentPaneOuterClass$BetaUnifiedConsentPane.Rendering.a) BetaUnifiedConsentPaneOuterClass$BetaUnifiedConsentPane.Rendering.newBuilder((BetaUnifiedConsentPaneOuterClass$BetaUnifiedConsentPane.Rendering) this.rendering_).mergeFrom(rendering)).buildPartial();
        }
        this.renderingCase_ = 130;
    }

    /* access modifiers changed from: private */
    public void mergeBetaUpload(BetaUploadPaneOuterClass$BetaUploadPane.Rendering rendering) {
        rendering.getClass();
        if (this.renderingCase_ != 118 || this.rendering_ == BetaUploadPaneOuterClass$BetaUploadPane.Rendering.getDefaultInstance()) {
            this.rendering_ = rendering;
        } else {
            this.rendering_ = ((BetaUploadPaneOuterClass$BetaUploadPane.Rendering.a) BetaUploadPaneOuterClass$BetaUploadPane.Rendering.newBuilder((BetaUploadPaneOuterClass$BetaUploadPane.Rendering) this.rendering_).mergeFrom(rendering)).buildPartial();
        }
        this.renderingCase_ = 118;
    }

    /* access modifiers changed from: private */
    public void mergeBetaUserInputEnrollment(BetaUserInputEnrollmentPaneOuterClass$BetaUserInputEnrollmentPane.Rendering rendering) {
        rendering.getClass();
        if (this.renderingCase_ != 139 || this.rendering_ == BetaUserInputEnrollmentPaneOuterClass$BetaUserInputEnrollmentPane.Rendering.getDefaultInstance()) {
            this.rendering_ = rendering;
        } else {
            this.rendering_ = ((BetaUserInputEnrollmentPaneOuterClass$BetaUserInputEnrollmentPane.Rendering.a) BetaUserInputEnrollmentPaneOuterClass$BetaUserInputEnrollmentPane.Rendering.newBuilder((BetaUserInputEnrollmentPaneOuterClass$BetaUserInputEnrollmentPane.Rendering) this.rendering_).mergeFrom(rendering)).buildPartial();
        }
        this.renderingCase_ = 139;
    }

    /* access modifiers changed from: private */
    public void mergeBetaUserInputRuxEnrollment(BetaUserInputRuxEnrollmentPane$BetaUserInputRUXEnrollmentPane.Rendering rendering) {
        rendering.getClass();
        if (this.renderingCase_ != 135 || this.rendering_ == BetaUserInputRuxEnrollmentPane$BetaUserInputRUXEnrollmentPane.Rendering.getDefaultInstance()) {
            this.rendering_ = rendering;
        } else {
            this.rendering_ = ((BetaUserInputRuxEnrollmentPane$BetaUserInputRUXEnrollmentPane.Rendering.a) BetaUserInputRuxEnrollmentPane$BetaUserInputRUXEnrollmentPane.Rendering.newBuilder((BetaUserInputRuxEnrollmentPane$BetaUserInputRUXEnrollmentPane.Rendering) this.rendering_).mergeFrom(rendering)).buildPartial();
        }
        this.renderingCase_ = 135;
    }

    /* access modifiers changed from: private */
    public void mergeBetaUserInputSuccessEnrollment(BetaUserInputSuccessEnrollmentPaneOuterClass$BetaUserInputSuccessEnrollmentPane.Rendering rendering) {
        rendering.getClass();
        if (this.renderingCase_ != 137 || this.rendering_ == BetaUserInputSuccessEnrollmentPaneOuterClass$BetaUserInputSuccessEnrollmentPane.Rendering.getDefaultInstance()) {
            this.rendering_ = rendering;
        } else {
            this.rendering_ = ((BetaUserInputSuccessEnrollmentPaneOuterClass$BetaUserInputSuccessEnrollmentPane.Rendering.a) BetaUserInputSuccessEnrollmentPaneOuterClass$BetaUserInputSuccessEnrollmentPane.Rendering.newBuilder((BetaUserInputSuccessEnrollmentPaneOuterClass$BetaUserInputSuccessEnrollmentPane.Rendering) this.rendering_).mergeFrom(rendering)).buildPartial();
        }
        this.renderingCase_ = 137;
    }

    /* access modifiers changed from: private */
    public void mergeBetaUserInputWithSearcher(BetaUserInputWithSearcherPaneOuterClass$BetaUserInputWithSearcherPane.Rendering rendering) {
        rendering.getClass();
        if (this.renderingCase_ != 126 || this.rendering_ == BetaUserInputWithSearcherPaneOuterClass$BetaUserInputWithSearcherPane.Rendering.getDefaultInstance()) {
            this.rendering_ = rendering;
        } else {
            this.rendering_ = ((BetaUserInputWithSearcherPaneOuterClass$BetaUserInputWithSearcherPane.Rendering.a) BetaUserInputWithSearcherPaneOuterClass$BetaUserInputWithSearcherPane.Rendering.newBuilder((BetaUserInputWithSearcherPaneOuterClass$BetaUserInputWithSearcherPane.Rendering) this.rendering_).mergeFrom(rendering)).buildPartial();
        }
        this.renderingCase_ = 126;
    }

    /* access modifiers changed from: private */
    public void mergeBetaWeb3Signature(BetaWeb3SignaturePaneOuterClass$BetaWeb3SignaturePane.Rendering rendering) {
        rendering.getClass();
        if (this.renderingCase_ != 129 || this.rendering_ == BetaWeb3SignaturePaneOuterClass$BetaWeb3SignaturePane.Rendering.getDefaultInstance()) {
            this.rendering_ = rendering;
        } else {
            this.rendering_ = ((BetaWeb3SignaturePaneOuterClass$BetaWeb3SignaturePane.Rendering.a) BetaWeb3SignaturePaneOuterClass$BetaWeb3SignaturePane.Rendering.newBuilder((BetaWeb3SignaturePaneOuterClass$BetaWeb3SignaturePane.Rendering) this.rendering_).mergeFrom(rendering)).buildPartial();
        }
        this.renderingCase_ = 129;
    }

    /* access modifiers changed from: private */
    public void mergeBetaWeb3Wallet(BetaWeb3WalletPaneOuterClass$BetaWeb3WalletPane.Rendering rendering) {
        rendering.getClass();
        if (this.renderingCase_ != 127 || this.rendering_ == BetaWeb3WalletPaneOuterClass$BetaWeb3WalletPane.Rendering.getDefaultInstance()) {
            this.rendering_ = rendering;
        } else {
            this.rendering_ = ((BetaWeb3WalletPaneOuterClass$BetaWeb3WalletPane.Rendering.a) BetaWeb3WalletPaneOuterClass$BetaWeb3WalletPane.Rendering.newBuilder((BetaWeb3WalletPaneOuterClass$BetaWeb3WalletPane.Rendering) this.rendering_).mergeFrom(rendering)).buildPartial();
        }
        this.renderingCase_ = 127;
    }

    /* access modifiers changed from: private */
    public void mergeButton(ButtonPaneOuterClass$ButtonPane.Rendering rendering) {
        rendering.getClass();
        if (this.renderingCase_ != 105 || this.rendering_ == ButtonPaneOuterClass$ButtonPane.Rendering.getDefaultInstance()) {
            this.rendering_ = rendering;
        } else {
            this.rendering_ = ((ButtonPaneOuterClass$ButtonPane.Rendering.a) ButtonPaneOuterClass$ButtonPane.Rendering.newBuilder((ButtonPaneOuterClass$ButtonPane.Rendering) this.rendering_).mergeFrom(rendering)).buildPartial();
        }
        this.renderingCase_ = 105;
    }

    /* access modifiers changed from: private */
    public void mergeButtonList(ButtonListPaneOuterClass$ButtonListPane.Rendering rendering) {
        rendering.getClass();
        if (this.renderingCase_ != 106 || this.rendering_ == ButtonListPaneOuterClass$ButtonListPane.Rendering.getDefaultInstance()) {
            this.rendering_ = rendering;
        } else {
            this.rendering_ = ((ButtonListPaneOuterClass$ButtonListPane.Rendering.a) ButtonListPaneOuterClass$ButtonListPane.Rendering.newBuilder((ButtonListPaneOuterClass$ButtonListPane.Rendering) this.rendering_).mergeFrom(rendering)).buildPartial();
        }
        this.renderingCase_ = 106;
    }

    /* access modifiers changed from: private */
    public void mergeButtonWithAccordion(ButtonWithAccordionPaneOuterClass$ButtonWithAccordionPane.Rendering rendering) {
        rendering.getClass();
        if (this.renderingCase_ != 107 || this.rendering_ == ButtonWithAccordionPaneOuterClass$ButtonWithAccordionPane.Rendering.getDefaultInstance()) {
            this.rendering_ = rendering;
        } else {
            this.rendering_ = ((ButtonWithAccordionPaneOuterClass$ButtonWithAccordionPane.Rendering.b) ButtonWithAccordionPaneOuterClass$ButtonWithAccordionPane.Rendering.newBuilder((ButtonWithAccordionPaneOuterClass$ButtonWithAccordionPane.Rendering) this.rendering_).mergeFrom(rendering)).buildPartial();
        }
        this.renderingCase_ = 107;
    }

    /* access modifiers changed from: private */
    public void mergeButtonWithCards(ButtonWithCardsPaneOuterClass$ButtonWithCardsPane.Rendering rendering) {
        rendering.getClass();
        if (this.renderingCase_ != 108 || this.rendering_ == ButtonWithCardsPaneOuterClass$ButtonWithCardsPane.Rendering.getDefaultInstance()) {
            this.rendering_ = rendering;
        } else {
            this.rendering_ = ((ButtonWithCardsPaneOuterClass$ButtonWithCardsPane.Rendering.a) ButtonWithCardsPaneOuterClass$ButtonWithCardsPane.Rendering.newBuilder((ButtonWithCardsPaneOuterClass$ButtonWithCardsPane.Rendering) this.rendering_).mergeFrom(rendering)).buildPartial();
        }
        this.renderingCase_ = 108;
    }

    /* access modifiers changed from: private */
    public void mergeButtonWithTable(ButtonWithTablePaneOuterClass$ButtonWithTablePane.Rendering rendering) {
        rendering.getClass();
        if (this.renderingCase_ != 109 || this.rendering_ == ButtonWithTablePaneOuterClass$ButtonWithTablePane.Rendering.getDefaultInstance()) {
            this.rendering_ = rendering;
        } else {
            this.rendering_ = ((ButtonWithTablePaneOuterClass$ButtonWithTablePane.Rendering.a) ButtonWithTablePaneOuterClass$ButtonWithTablePane.Rendering.newBuilder((ButtonWithTablePaneOuterClass$ButtonWithTablePane.Rendering) this.rendering_).mergeFrom(rendering)).buildPartial();
        }
        this.renderingCase_ = 109;
    }

    /* access modifiers changed from: private */
    public void mergeButtonWithWebview(ButtonWithWebviewPaneOuterClass$ButtonWithWebviewPane.Rendering rendering) {
        rendering.getClass();
        if (this.renderingCase_ != 110 || this.rendering_ == ButtonWithWebviewPaneOuterClass$ButtonWithWebviewPane.Rendering.getDefaultInstance()) {
            this.rendering_ = rendering;
        } else {
            this.rendering_ = ((ButtonWithWebviewPaneOuterClass$ButtonWithWebviewPane.Rendering.a) ButtonWithWebviewPaneOuterClass$ButtonWithWebviewPane.Rendering.newBuilder((ButtonWithWebviewPaneOuterClass$ButtonWithWebviewPane.Rendering) this.rendering_).mergeFrom(rendering)).buildPartial();
        }
        this.renderingCase_ = 110;
    }

    /* access modifiers changed from: private */
    public void mergeChallenge(ChallengePaneOuterClass$ChallengePane.Rendering rendering) {
        rendering.getClass();
        if (this.renderingCase_ != 117 || this.rendering_ == ChallengePaneOuterClass$ChallengePane.Rendering.getDefaultInstance()) {
            this.rendering_ = rendering;
        } else {
            this.rendering_ = ((ChallengePaneOuterClass$ChallengePane.Rendering.a) ChallengePaneOuterClass$ChallengePane.Rendering.newBuilder((ChallengePaneOuterClass$ChallengePane.Rendering) this.rendering_).mergeFrom(rendering)).buildPartial();
        }
        this.renderingCase_ = 117;
    }

    /* access modifiers changed from: private */
    public void mergeConsent(ConsentPaneOuterClass$ConsentPane.Rendering rendering) {
        rendering.getClass();
        if (this.renderingCase_ != 104 || this.rendering_ == ConsentPaneOuterClass$ConsentPane.Rendering.getDefaultInstance()) {
            this.rendering_ = rendering;
        } else {
            this.rendering_ = ((ConsentPaneOuterClass$ConsentPane.Rendering.a) ConsentPaneOuterClass$ConsentPane.Rendering.newBuilder((ConsentPaneOuterClass$ConsentPane.Rendering) this.rendering_).mergeFrom(rendering)).buildPartial();
        }
        this.renderingCase_ = 104;
    }

    /* access modifiers changed from: private */
    public void mergeCredentials(CredentialsPaneOuterClass$CredentialsPane.Rendering rendering) {
        rendering.getClass();
        if (this.renderingCase_ != 103 || this.rendering_ == CredentialsPaneOuterClass$CredentialsPane.Rendering.getDefaultInstance()) {
            this.rendering_ = rendering;
        } else {
            this.rendering_ = ((CredentialsPaneOuterClass$CredentialsPane.Rendering.a) CredentialsPaneOuterClass$CredentialsPane.Rendering.newBuilder((CredentialsPaneOuterClass$CredentialsPane.Rendering) this.rendering_).mergeFrom(rendering)).buildPartial();
        }
        this.renderingCase_ = 103;
    }

    /* access modifiers changed from: private */
    public void mergeFlexible(FlexiblePaneOuterClass$FlexiblePane.Rendering rendering) {
        rendering.getClass();
        if (this.renderingCase_ != 128 || this.rendering_ == FlexiblePaneOuterClass$FlexiblePane.Rendering.getDefaultInstance()) {
            this.rendering_ = rendering;
        } else {
            this.rendering_ = ((FlexiblePaneOuterClass$FlexiblePane.Rendering.a) FlexiblePaneOuterClass$FlexiblePane.Rendering.newBuilder((FlexiblePaneOuterClass$FlexiblePane.Rendering) this.rendering_).mergeFrom(rendering)).buildPartial();
        }
        this.renderingCase_ = 128;
    }

    /* access modifiers changed from: private */
    public void mergeGridSelection(GridSelectionPaneOuterClass$GridSelectionPane.Rendering rendering) {
        rendering.getClass();
        if (this.renderingCase_ != 114 || this.rendering_ == GridSelectionPaneOuterClass$GridSelectionPane.Rendering.getDefaultInstance()) {
            this.rendering_ = rendering;
        } else {
            this.rendering_ = ((GridSelectionPaneOuterClass$GridSelectionPane.Rendering.a) GridSelectionPaneOuterClass$GridSelectionPane.Rendering.newBuilder((GridSelectionPaneOuterClass$GridSelectionPane.Rendering) this.rendering_).mergeFrom(rendering)).buildPartial();
        }
        this.renderingCase_ = 114;
    }

    /* access modifiers changed from: private */
    public void mergeHeadlessOAuth(HeadlessOAuthPaneOuterClass$HeadlessOAuthPane.Rendering rendering) {
        rendering.getClass();
        if (this.renderingCase_ != 120 || this.rendering_ == HeadlessOAuthPaneOuterClass$HeadlessOAuthPane.Rendering.getDefaultInstance()) {
            this.rendering_ = rendering;
        } else {
            this.rendering_ = ((HeadlessOAuthPaneOuterClass$HeadlessOAuthPane.Rendering.a) HeadlessOAuthPaneOuterClass$HeadlessOAuthPane.Rendering.newBuilder((HeadlessOAuthPaneOuterClass$HeadlessOAuthPane.Rendering) this.rendering_).mergeFrom(rendering)).buildPartial();
        }
        this.renderingCase_ = 120;
    }

    /* access modifiers changed from: private */
    public void mergeLoading(LoadingPaneOuterClass$LoadingPane.Rendering rendering) {
        rendering.getClass();
        if (this.renderingCase_ != 131 || this.rendering_ == LoadingPaneOuterClass$LoadingPane.Rendering.getDefaultInstance()) {
            this.rendering_ = rendering;
        } else {
            this.rendering_ = ((LoadingPaneOuterClass$LoadingPane.Rendering.a) LoadingPaneOuterClass$LoadingPane.Rendering.newBuilder((LoadingPaneOuterClass$LoadingPane.Rendering) this.rendering_).mergeFrom(rendering)).buildPartial();
        }
        this.renderingCase_ = 131;
    }

    /* access modifiers changed from: private */
    public void mergeNavigation(Pane$Navigation pane$Navigation) {
        pane$Navigation.getClass();
        Pane$Navigation pane$Navigation2 = this.navigation_;
        if (pane$Navigation2 == null || pane$Navigation2 == Pane$Navigation.getDefaultInstance()) {
            this.navigation_ = pane$Navigation;
        } else {
            this.navigation_ = (Pane$Navigation) ((Pane$Navigation.a) Pane$Navigation.newBuilder(this.navigation_).mergeFrom(pane$Navigation)).buildPartial();
        }
    }

    /* access modifiers changed from: private */
    public void mergeOauth(OauthPane$OAuthPane.Rendering rendering) {
        rendering.getClass();
        if (this.renderingCase_ != 115 || this.rendering_ == OauthPane$OAuthPane.Rendering.getDefaultInstance()) {
            this.rendering_ = rendering;
        } else {
            this.rendering_ = ((OauthPane$OAuthPane.Rendering.a) OauthPane$OAuthPane.Rendering.newBuilder((OauthPane$OAuthPane.Rendering) this.rendering_).mergeFrom(rendering)).buildPartial();
        }
        this.renderingCase_ = 115;
    }

    /* access modifiers changed from: private */
    public void mergeOrderedList(OrderedListPaneOuterClass$OrderedListPane.Rendering rendering) {
        rendering.getClass();
        if (this.renderingCase_ != 116 || this.rendering_ == OrderedListPaneOuterClass$OrderedListPane.Rendering.getDefaultInstance()) {
            this.rendering_ = rendering;
        } else {
            this.rendering_ = ((OrderedListPaneOuterClass$OrderedListPane.Rendering.a) OrderedListPaneOuterClass$OrderedListPane.Rendering.newBuilder((OrderedListPaneOuterClass$OrderedListPane.Rendering) this.rendering_).mergeFrom(rendering)).buildPartial();
        }
        this.renderingCase_ = 116;
    }

    /* access modifiers changed from: private */
    public void mergePresentationMode(Pane$PresentationMode pane$PresentationMode) {
        pane$PresentationMode.getClass();
        Pane$PresentationMode pane$PresentationMode2 = this.presentationMode_;
        if (pane$PresentationMode2 == null || pane$PresentationMode2 == Pane$PresentationMode.getDefaultInstance()) {
            this.presentationMode_ = pane$PresentationMode;
        } else {
            this.presentationMode_ = (Pane$PresentationMode) ((Pane$PresentationMode.a) Pane$PresentationMode.newBuilder(this.presentationMode_).mergeFrom(pane$PresentationMode)).buildPartial();
        }
    }

    /* access modifiers changed from: private */
    public void mergeQrCode(QrCodePane$QRCodePane.Rendering rendering) {
        rendering.getClass();
        if (this.renderingCase_ != 125 || this.rendering_ == QrCodePane$QRCodePane.Rendering.getDefaultInstance()) {
            this.rendering_ = rendering;
        } else {
            this.rendering_ = ((QrCodePane$QRCodePane.Rendering.a) QrCodePane$QRCodePane.Rendering.newBuilder((QrCodePane$QRCodePane.Rendering) this.rendering_).mergeFrom(rendering)).buildPartial();
        }
        this.renderingCase_ = 125;
    }

    /* access modifiers changed from: private */
    public void mergeSearchAndSelect(SearchAndSelectPaneOuterClass$SearchAndSelectPane.Rendering rendering) {
        rendering.getClass();
        if (this.renderingCase_ != 111 || this.rendering_ == SearchAndSelectPaneOuterClass$SearchAndSelectPane.Rendering.getDefaultInstance()) {
            this.rendering_ = rendering;
        } else {
            this.rendering_ = ((SearchAndSelectPaneOuterClass$SearchAndSelectPane.Rendering.a) SearchAndSelectPaneOuterClass$SearchAndSelectPane.Rendering.newBuilder((SearchAndSelectPaneOuterClass$SearchAndSelectPane.Rendering) this.rendering_).mergeFrom(rendering)).buildPartial();
        }
        this.renderingCase_ = 111;
    }

    /* access modifiers changed from: private */
    public void mergeSessionHandoff(SessionHandoffPaneOuterClass$SessionHandoffPane.Rendering rendering) {
        rendering.getClass();
        if (this.renderingCase_ != 136 || this.rendering_ == SessionHandoffPaneOuterClass$SessionHandoffPane.Rendering.getDefaultInstance()) {
            this.rendering_ = rendering;
        } else {
            this.rendering_ = ((SessionHandoffPaneOuterClass$SessionHandoffPane.Rendering.a) SessionHandoffPaneOuterClass$SessionHandoffPane.Rendering.newBuilder((SessionHandoffPaneOuterClass$SessionHandoffPane.Rendering) this.rendering_).mergeFrom(rendering)).buildPartial();
        }
        this.renderingCase_ = 136;
    }

    /* access modifiers changed from: private */
    public void mergeSink(SinkPaneOuterClass$SinkPane.Rendering rendering) {
        rendering.getClass();
        if (this.renderingCase_ != 102 || this.rendering_ == SinkPaneOuterClass$SinkPane.Rendering.getDefaultInstance()) {
            this.rendering_ = rendering;
        } else {
            this.rendering_ = ((SinkPaneOuterClass$SinkPane.Rendering.a) SinkPaneOuterClass$SinkPane.Rendering.newBuilder((SinkPaneOuterClass$SinkPane.Rendering) this.rendering_).mergeFrom(rendering)).buildPartial();
        }
        this.renderingCase_ = 102;
    }

    /* access modifiers changed from: private */
    public void mergeSource(SourcePaneOuterClass$SourcePane.Rendering rendering) {
        rendering.getClass();
        if (this.renderingCase_ != 101 || this.rendering_ == SourcePaneOuterClass$SourcePane.Rendering.getDefaultInstance()) {
            this.rendering_ = rendering;
        } else {
            this.rendering_ = ((SourcePaneOuterClass$SourcePane.Rendering.a) SourcePaneOuterClass$SourcePane.Rendering.newBuilder((SourcePaneOuterClass$SourcePane.Rendering) this.rendering_).mergeFrom(rendering)).buildPartial();
        }
        this.renderingCase_ = 101;
    }

    /* access modifiers changed from: private */
    public void mergeUserInput(UserInputPaneOuterClass$UserInputPane.Rendering rendering) {
        rendering.getClass();
        if (this.renderingCase_ != 112 || this.rendering_ == UserInputPaneOuterClass$UserInputPane.Rendering.getDefaultInstance()) {
            this.rendering_ = rendering;
        } else {
            this.rendering_ = ((UserInputPaneOuterClass$UserInputPane.Rendering.a) UserInputPaneOuterClass$UserInputPane.Rendering.newBuilder((UserInputPaneOuterClass$UserInputPane.Rendering) this.rendering_).mergeFrom(rendering)).buildPartial();
        }
        this.renderingCase_ = 112;
    }

    /* access modifiers changed from: private */
    public void mergeUserSelection(UserSelectionPaneOuterClass$UserSelectionPane.Rendering rendering) {
        rendering.getClass();
        if (this.renderingCase_ != 113 || this.rendering_ == UserSelectionPaneOuterClass$UserSelectionPane.Rendering.getDefaultInstance()) {
            this.rendering_ = rendering;
        } else {
            this.rendering_ = ((UserSelectionPaneOuterClass$UserSelectionPane.Rendering.a) UserSelectionPaneOuterClass$UserSelectionPane.Rendering.newBuilder((UserSelectionPaneOuterClass$UserSelectionPane.Rendering) this.rendering_).mergeFrom(rendering)).buildPartial();
        }
        this.renderingCase_ = 113;
    }

    public static a newBuilder() {
        return (a) DEFAULT_INSTANCE.createBuilder();
    }

    public static Pane$PaneRendering parseDelimitedFrom(InputStream inputStream) {
        return (Pane$PaneRendering) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Pane$PaneRendering parseFrom(ByteBuffer byteBuffer) {
        return (Pane$PaneRendering) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<Pane$PaneRendering> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* access modifiers changed from: private */
    public void setBetaAssetsUserSelection(BetaAssetsUserSelectionPaneOuterClass$BetaAssetsUserSelectionPane.Rendering rendering) {
        rendering.getClass();
        this.rendering_ = rendering;
        this.renderingCase_ = 122;
    }

    /* access modifiers changed from: private */
    public void setBetaButtonSuccessEnrollment(BetaButtonSuccessEnrollmentPaneOuterClass$BetaButtonSuccessEnrollmentPane.Rendering rendering) {
        rendering.getClass();
        this.rendering_ = rendering;
        this.renderingCase_ = 138;
    }

    /* access modifiers changed from: private */
    public void setBetaButtonWithAccountList(BetaButtonWithAccountListPaneOuterClass$BetaButtonWithAccountListPane.Rendering rendering) {
        rendering.getClass();
        this.rendering_ = rendering;
        this.renderingCase_ = 124;
    }

    /* access modifiers changed from: private */
    public void setBetaButtonWithMultiTable(BetaButtonWithMultiTablePaneOuterClass$BetaButtonWithMultiTablePane.Rendering rendering) {
        rendering.getClass();
        this.rendering_ = rendering;
        this.renderingCase_ = 121;
    }

    /* access modifiers changed from: private */
    public void setBetaButtonWithMultiTableRow(BetaButtonWithMultiTableRowPaneOuterClass$BetaButtonWithMultiTableRowPane.Rendering rendering) {
        rendering.getClass();
        this.rendering_ = rendering;
        this.renderingCase_ = 134;
    }

    /* access modifiers changed from: private */
    public void setBetaButtonWithTabularList(BetaButtonWithTabularListPaneOuterClass$BetaButtonWithTabularListPane.Rendering rendering) {
        rendering.getClass();
        this.rendering_ = rendering;
        this.renderingCase_ = 123;
    }

    /* access modifiers changed from: private */
    public void setBetaCardDetailsEntry(BetaCardDetailsEntryPaneOuterClass$BetaCardDetailsEntryPane.Rendering rendering) {
        rendering.getClass();
        this.rendering_ = rendering;
        this.renderingCase_ = 132;
    }

    /* access modifiers changed from: private */
    public void setBetaExternalExtraction(BetaExternalExtractionPaneOuterClass$BetaExternalExtractionPane.Rendering rendering) {
        rendering.getClass();
        this.rendering_ = rendering;
        this.renderingCase_ = 133;
    }

    /* access modifiers changed from: private */
    public void setBetaSwitchSearchAndSelect(BetaSwitchSearchAndSelectPaneOuterClass$BetaSwitchSearchAndSelectPane.Rendering rendering) {
        rendering.getClass();
        this.rendering_ = rendering;
        this.renderingCase_ = 119;
    }

    /* access modifiers changed from: private */
    public void setBetaUnifiedConsent(BetaUnifiedConsentPaneOuterClass$BetaUnifiedConsentPane.Rendering rendering) {
        rendering.getClass();
        this.rendering_ = rendering;
        this.renderingCase_ = 130;
    }

    /* access modifiers changed from: private */
    public void setBetaUpload(BetaUploadPaneOuterClass$BetaUploadPane.Rendering rendering) {
        rendering.getClass();
        this.rendering_ = rendering;
        this.renderingCase_ = 118;
    }

    /* access modifiers changed from: private */
    public void setBetaUserInputEnrollment(BetaUserInputEnrollmentPaneOuterClass$BetaUserInputEnrollmentPane.Rendering rendering) {
        rendering.getClass();
        this.rendering_ = rendering;
        this.renderingCase_ = 139;
    }

    /* access modifiers changed from: private */
    public void setBetaUserInputRuxEnrollment(BetaUserInputRuxEnrollmentPane$BetaUserInputRUXEnrollmentPane.Rendering rendering) {
        rendering.getClass();
        this.rendering_ = rendering;
        this.renderingCase_ = 135;
    }

    /* access modifiers changed from: private */
    public void setBetaUserInputSuccessEnrollment(BetaUserInputSuccessEnrollmentPaneOuterClass$BetaUserInputSuccessEnrollmentPane.Rendering rendering) {
        rendering.getClass();
        this.rendering_ = rendering;
        this.renderingCase_ = 137;
    }

    /* access modifiers changed from: private */
    public void setBetaUserInputWithSearcher(BetaUserInputWithSearcherPaneOuterClass$BetaUserInputWithSearcherPane.Rendering rendering) {
        rendering.getClass();
        this.rendering_ = rendering;
        this.renderingCase_ = 126;
    }

    /* access modifiers changed from: private */
    public void setBetaWeb3Signature(BetaWeb3SignaturePaneOuterClass$BetaWeb3SignaturePane.Rendering rendering) {
        rendering.getClass();
        this.rendering_ = rendering;
        this.renderingCase_ = 129;
    }

    /* access modifiers changed from: private */
    public void setBetaWeb3Wallet(BetaWeb3WalletPaneOuterClass$BetaWeb3WalletPane.Rendering rendering) {
        rendering.getClass();
        this.rendering_ = rendering;
        this.renderingCase_ = 127;
    }

    /* access modifiers changed from: private */
    public void setButton(ButtonPaneOuterClass$ButtonPane.Rendering rendering) {
        rendering.getClass();
        this.rendering_ = rendering;
        this.renderingCase_ = 105;
    }

    /* access modifiers changed from: private */
    public void setButtonList(ButtonListPaneOuterClass$ButtonListPane.Rendering rendering) {
        rendering.getClass();
        this.rendering_ = rendering;
        this.renderingCase_ = 106;
    }

    /* access modifiers changed from: private */
    public void setButtonWithAccordion(ButtonWithAccordionPaneOuterClass$ButtonWithAccordionPane.Rendering rendering) {
        rendering.getClass();
        this.rendering_ = rendering;
        this.renderingCase_ = 107;
    }

    /* access modifiers changed from: private */
    public void setButtonWithCards(ButtonWithCardsPaneOuterClass$ButtonWithCardsPane.Rendering rendering) {
        rendering.getClass();
        this.rendering_ = rendering;
        this.renderingCase_ = 108;
    }

    /* access modifiers changed from: private */
    public void setButtonWithTable(ButtonWithTablePaneOuterClass$ButtonWithTablePane.Rendering rendering) {
        rendering.getClass();
        this.rendering_ = rendering;
        this.renderingCase_ = 109;
    }

    /* access modifiers changed from: private */
    public void setButtonWithWebview(ButtonWithWebviewPaneOuterClass$ButtonWithWebviewPane.Rendering rendering) {
        rendering.getClass();
        this.rendering_ = rendering;
        this.renderingCase_ = 110;
    }

    /* access modifiers changed from: private */
    public void setChallenge(ChallengePaneOuterClass$ChallengePane.Rendering rendering) {
        rendering.getClass();
        this.rendering_ = rendering;
        this.renderingCase_ = 117;
    }

    /* access modifiers changed from: private */
    public void setConsent(ConsentPaneOuterClass$ConsentPane.Rendering rendering) {
        rendering.getClass();
        this.rendering_ = rendering;
        this.renderingCase_ = 104;
    }

    /* access modifiers changed from: private */
    public void setCredentials(CredentialsPaneOuterClass$CredentialsPane.Rendering rendering) {
        rendering.getClass();
        this.rendering_ = rendering;
        this.renderingCase_ = 103;
    }

    /* access modifiers changed from: private */
    public void setFlexible(FlexiblePaneOuterClass$FlexiblePane.Rendering rendering) {
        rendering.getClass();
        this.rendering_ = rendering;
        this.renderingCase_ = 128;
    }

    /* access modifiers changed from: private */
    public void setGridSelection(GridSelectionPaneOuterClass$GridSelectionPane.Rendering rendering) {
        rendering.getClass();
        this.rendering_ = rendering;
        this.renderingCase_ = 114;
    }

    /* access modifiers changed from: private */
    public void setHeadlessOAuth(HeadlessOAuthPaneOuterClass$HeadlessOAuthPane.Rendering rendering) {
        rendering.getClass();
        this.rendering_ = rendering;
        this.renderingCase_ = 120;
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
    public void setLoading(LoadingPaneOuterClass$LoadingPane.Rendering rendering) {
        rendering.getClass();
        this.rendering_ = rendering;
        this.renderingCase_ = 131;
    }

    /* access modifiers changed from: private */
    public void setNavigation(Pane$Navigation pane$Navigation) {
        pane$Navigation.getClass();
        this.navigation_ = pane$Navigation;
    }

    /* access modifiers changed from: private */
    public void setOauth(OauthPane$OAuthPane.Rendering rendering) {
        rendering.getClass();
        this.rendering_ = rendering;
        this.renderingCase_ = 115;
    }

    /* access modifiers changed from: private */
    public void setOrderedList(OrderedListPaneOuterClass$OrderedListPane.Rendering rendering) {
        rendering.getClass();
        this.rendering_ = rendering;
        this.renderingCase_ = 116;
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
    public void setPresentationMode(Pane$PresentationMode pane$PresentationMode) {
        pane$PresentationMode.getClass();
        this.presentationMode_ = pane$PresentationMode;
    }

    /* access modifiers changed from: private */
    public void setQrCode(QrCodePane$QRCodePane.Rendering rendering) {
        rendering.getClass();
        this.rendering_ = rendering;
        this.renderingCase_ = 125;
    }

    /* access modifiers changed from: private */
    public void setRenderingPropertyKey(String str) {
        str.getClass();
        this.renderingPropertyKey_ = str;
    }

    /* access modifiers changed from: private */
    public void setRenderingPropertyKeyBytes(ByteString byteString) {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.renderingPropertyKey_ = byteString.toStringUtf8();
    }

    /* access modifiers changed from: private */
    public void setSandboxMessage(String str) {
        str.getClass();
        this.sandboxMessage_ = str;
    }

    /* access modifiers changed from: private */
    public void setSandboxMessageBytes(ByteString byteString) {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.sandboxMessage_ = byteString.toStringUtf8();
    }

    /* access modifiers changed from: private */
    public void setSearchAndSelect(SearchAndSelectPaneOuterClass$SearchAndSelectPane.Rendering rendering) {
        rendering.getClass();
        this.rendering_ = rendering;
        this.renderingCase_ = 111;
    }

    /* access modifiers changed from: private */
    public void setSessionHandoff(SessionHandoffPaneOuterClass$SessionHandoffPane.Rendering rendering) {
        rendering.getClass();
        this.rendering_ = rendering;
        this.renderingCase_ = 136;
    }

    /* access modifiers changed from: private */
    public void setSink(SinkPaneOuterClass$SinkPane.Rendering rendering) {
        rendering.getClass();
        this.rendering_ = rendering;
        this.renderingCase_ = 102;
    }

    /* access modifiers changed from: private */
    public void setSource(SourcePaneOuterClass$SourcePane.Rendering rendering) {
        rendering.getClass();
        this.rendering_ = rendering;
        this.renderingCase_ = 101;
    }

    /* access modifiers changed from: private */
    public void setUserInput(UserInputPaneOuterClass$UserInputPane.Rendering rendering) {
        rendering.getClass();
        this.rendering_ = rendering;
        this.renderingCase_ = 112;
    }

    /* access modifiers changed from: private */
    public void setUserSelection(UserSelectionPaneOuterClass$UserSelectionPane.Rendering rendering) {
        rendering.getClass();
        this.rendering_ = rendering;
        this.renderingCase_ = 113;
    }

    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (sa.f23268a[methodToInvoke.ordinal()]) {
            case 1:
                return new Pane$PaneRendering();
            case 2:
                return new a();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000-\u0001\u0000\u0001-\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003\t\u0004Ȉ\b\tdȈe<\u0000f<\u0000g<\u0000h<\u0000i<\u0000j<\u0000k<\u0000l<\u0000m<\u0000n<\u0000o<\u0000p<\u0000q<\u0000r<\u0000s<\u0000t<\u0000u<\u0000v<\u0000w<\u0000x<\u0000y<\u0000z<\u0000{<\u0000|<\u0000}<\u0000~<\u0000<\u0000<\u0000<\u0000<\u0000<\u0000<\u0000<\u0000<\u0000<\u0000<\u0000<\u0000<\u0000<\u0000", new Object[]{"rendering_", "renderingCase_", "id_", "paneNodeId_", "navigation_", "sandboxMessage_", "presentationMode_", "renderingPropertyKey_", SourcePaneOuterClass$SourcePane.Rendering.class, SinkPaneOuterClass$SinkPane.Rendering.class, CredentialsPaneOuterClass$CredentialsPane.Rendering.class, ConsentPaneOuterClass$ConsentPane.Rendering.class, ButtonPaneOuterClass$ButtonPane.Rendering.class, ButtonListPaneOuterClass$ButtonListPane.Rendering.class, ButtonWithAccordionPaneOuterClass$ButtonWithAccordionPane.Rendering.class, ButtonWithCardsPaneOuterClass$ButtonWithCardsPane.Rendering.class, ButtonWithTablePaneOuterClass$ButtonWithTablePane.Rendering.class, ButtonWithWebviewPaneOuterClass$ButtonWithWebviewPane.Rendering.class, SearchAndSelectPaneOuterClass$SearchAndSelectPane.Rendering.class, UserInputPaneOuterClass$UserInputPane.Rendering.class, UserSelectionPaneOuterClass$UserSelectionPane.Rendering.class, GridSelectionPaneOuterClass$GridSelectionPane.Rendering.class, OauthPane$OAuthPane.Rendering.class, OrderedListPaneOuterClass$OrderedListPane.Rendering.class, ChallengePaneOuterClass$ChallengePane.Rendering.class, BetaUploadPaneOuterClass$BetaUploadPane.Rendering.class, BetaSwitchSearchAndSelectPaneOuterClass$BetaSwitchSearchAndSelectPane.Rendering.class, HeadlessOAuthPaneOuterClass$HeadlessOAuthPane.Rendering.class, BetaButtonWithMultiTablePaneOuterClass$BetaButtonWithMultiTablePane.Rendering.class, BetaAssetsUserSelectionPaneOuterClass$BetaAssetsUserSelectionPane.Rendering.class, BetaButtonWithTabularListPaneOuterClass$BetaButtonWithTabularListPane.Rendering.class, BetaButtonWithAccountListPaneOuterClass$BetaButtonWithAccountListPane.Rendering.class, QrCodePane$QRCodePane.Rendering.class, BetaUserInputWithSearcherPaneOuterClass$BetaUserInputWithSearcherPane.Rendering.class, BetaWeb3WalletPaneOuterClass$BetaWeb3WalletPane.Rendering.class, FlexiblePaneOuterClass$FlexiblePane.Rendering.class, BetaWeb3SignaturePaneOuterClass$BetaWeb3SignaturePane.Rendering.class, BetaUnifiedConsentPaneOuterClass$BetaUnifiedConsentPane.Rendering.class, LoadingPaneOuterClass$LoadingPane.Rendering.class, BetaCardDetailsEntryPaneOuterClass$BetaCardDetailsEntryPane.Rendering.class, BetaExternalExtractionPaneOuterClass$BetaExternalExtractionPane.Rendering.class, BetaButtonWithMultiTableRowPaneOuterClass$BetaButtonWithMultiTableRowPane.Rendering.class, BetaUserInputRuxEnrollmentPane$BetaUserInputRUXEnrollmentPane.Rendering.class, SessionHandoffPaneOuterClass$SessionHandoffPane.Rendering.class, BetaUserInputSuccessEnrollmentPaneOuterClass$BetaUserInputSuccessEnrollmentPane.Rendering.class, BetaButtonSuccessEnrollmentPaneOuterClass$BetaButtonSuccessEnrollmentPane.Rendering.class, BetaUserInputEnrollmentPaneOuterClass$BetaUserInputEnrollmentPane.Rendering.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<Pane$PaneRendering> parser = PARSER;
                if (parser == null) {
                    synchronized (Pane$PaneRendering.class) {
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

    public BetaAssetsUserSelectionPaneOuterClass$BetaAssetsUserSelectionPane.Rendering getBetaAssetsUserSelection() {
        if (this.renderingCase_ == 122) {
            return (BetaAssetsUserSelectionPaneOuterClass$BetaAssetsUserSelectionPane.Rendering) this.rendering_;
        }
        return BetaAssetsUserSelectionPaneOuterClass$BetaAssetsUserSelectionPane.Rendering.getDefaultInstance();
    }

    public BetaButtonSuccessEnrollmentPaneOuterClass$BetaButtonSuccessEnrollmentPane.Rendering getBetaButtonSuccessEnrollment() {
        if (this.renderingCase_ == 138) {
            return (BetaButtonSuccessEnrollmentPaneOuterClass$BetaButtonSuccessEnrollmentPane.Rendering) this.rendering_;
        }
        return BetaButtonSuccessEnrollmentPaneOuterClass$BetaButtonSuccessEnrollmentPane.Rendering.getDefaultInstance();
    }

    public BetaButtonWithAccountListPaneOuterClass$BetaButtonWithAccountListPane.Rendering getBetaButtonWithAccountList() {
        if (this.renderingCase_ == 124) {
            return (BetaButtonWithAccountListPaneOuterClass$BetaButtonWithAccountListPane.Rendering) this.rendering_;
        }
        return BetaButtonWithAccountListPaneOuterClass$BetaButtonWithAccountListPane.Rendering.getDefaultInstance();
    }

    public BetaButtonWithMultiTablePaneOuterClass$BetaButtonWithMultiTablePane.Rendering getBetaButtonWithMultiTable() {
        if (this.renderingCase_ == 121) {
            return (BetaButtonWithMultiTablePaneOuterClass$BetaButtonWithMultiTablePane.Rendering) this.rendering_;
        }
        return BetaButtonWithMultiTablePaneOuterClass$BetaButtonWithMultiTablePane.Rendering.getDefaultInstance();
    }

    public BetaButtonWithMultiTableRowPaneOuterClass$BetaButtonWithMultiTableRowPane.Rendering getBetaButtonWithMultiTableRow() {
        if (this.renderingCase_ == 134) {
            return (BetaButtonWithMultiTableRowPaneOuterClass$BetaButtonWithMultiTableRowPane.Rendering) this.rendering_;
        }
        return BetaButtonWithMultiTableRowPaneOuterClass$BetaButtonWithMultiTableRowPane.Rendering.getDefaultInstance();
    }

    public BetaButtonWithTabularListPaneOuterClass$BetaButtonWithTabularListPane.Rendering getBetaButtonWithTabularList() {
        if (this.renderingCase_ == 123) {
            return (BetaButtonWithTabularListPaneOuterClass$BetaButtonWithTabularListPane.Rendering) this.rendering_;
        }
        return BetaButtonWithTabularListPaneOuterClass$BetaButtonWithTabularListPane.Rendering.getDefaultInstance();
    }

    public BetaCardDetailsEntryPaneOuterClass$BetaCardDetailsEntryPane.Rendering getBetaCardDetailsEntry() {
        if (this.renderingCase_ == 132) {
            return (BetaCardDetailsEntryPaneOuterClass$BetaCardDetailsEntryPane.Rendering) this.rendering_;
        }
        return BetaCardDetailsEntryPaneOuterClass$BetaCardDetailsEntryPane.Rendering.getDefaultInstance();
    }

    public BetaExternalExtractionPaneOuterClass$BetaExternalExtractionPane.Rendering getBetaExternalExtraction() {
        if (this.renderingCase_ == 133) {
            return (BetaExternalExtractionPaneOuterClass$BetaExternalExtractionPane.Rendering) this.rendering_;
        }
        return BetaExternalExtractionPaneOuterClass$BetaExternalExtractionPane.Rendering.getDefaultInstance();
    }

    public BetaSwitchSearchAndSelectPaneOuterClass$BetaSwitchSearchAndSelectPane.Rendering getBetaSwitchSearchAndSelect() {
        if (this.renderingCase_ == 119) {
            return (BetaSwitchSearchAndSelectPaneOuterClass$BetaSwitchSearchAndSelectPane.Rendering) this.rendering_;
        }
        return BetaSwitchSearchAndSelectPaneOuterClass$BetaSwitchSearchAndSelectPane.Rendering.getDefaultInstance();
    }

    public BetaUnifiedConsentPaneOuterClass$BetaUnifiedConsentPane.Rendering getBetaUnifiedConsent() {
        if (this.renderingCase_ == 130) {
            return (BetaUnifiedConsentPaneOuterClass$BetaUnifiedConsentPane.Rendering) this.rendering_;
        }
        return BetaUnifiedConsentPaneOuterClass$BetaUnifiedConsentPane.Rendering.getDefaultInstance();
    }

    public BetaUploadPaneOuterClass$BetaUploadPane.Rendering getBetaUpload() {
        if (this.renderingCase_ == 118) {
            return (BetaUploadPaneOuterClass$BetaUploadPane.Rendering) this.rendering_;
        }
        return BetaUploadPaneOuterClass$BetaUploadPane.Rendering.getDefaultInstance();
    }

    public BetaUserInputEnrollmentPaneOuterClass$BetaUserInputEnrollmentPane.Rendering getBetaUserInputEnrollment() {
        if (this.renderingCase_ == 139) {
            return (BetaUserInputEnrollmentPaneOuterClass$BetaUserInputEnrollmentPane.Rendering) this.rendering_;
        }
        return BetaUserInputEnrollmentPaneOuterClass$BetaUserInputEnrollmentPane.Rendering.getDefaultInstance();
    }

    public BetaUserInputRuxEnrollmentPane$BetaUserInputRUXEnrollmentPane.Rendering getBetaUserInputRuxEnrollment() {
        if (this.renderingCase_ == 135) {
            return (BetaUserInputRuxEnrollmentPane$BetaUserInputRUXEnrollmentPane.Rendering) this.rendering_;
        }
        return BetaUserInputRuxEnrollmentPane$BetaUserInputRUXEnrollmentPane.Rendering.getDefaultInstance();
    }

    public BetaUserInputSuccessEnrollmentPaneOuterClass$BetaUserInputSuccessEnrollmentPane.Rendering getBetaUserInputSuccessEnrollment() {
        if (this.renderingCase_ == 137) {
            return (BetaUserInputSuccessEnrollmentPaneOuterClass$BetaUserInputSuccessEnrollmentPane.Rendering) this.rendering_;
        }
        return BetaUserInputSuccessEnrollmentPaneOuterClass$BetaUserInputSuccessEnrollmentPane.Rendering.getDefaultInstance();
    }

    public BetaUserInputWithSearcherPaneOuterClass$BetaUserInputWithSearcherPane.Rendering getBetaUserInputWithSearcher() {
        if (this.renderingCase_ == 126) {
            return (BetaUserInputWithSearcherPaneOuterClass$BetaUserInputWithSearcherPane.Rendering) this.rendering_;
        }
        return BetaUserInputWithSearcherPaneOuterClass$BetaUserInputWithSearcherPane.Rendering.getDefaultInstance();
    }

    public BetaWeb3SignaturePaneOuterClass$BetaWeb3SignaturePane.Rendering getBetaWeb3Signature() {
        if (this.renderingCase_ == 129) {
            return (BetaWeb3SignaturePaneOuterClass$BetaWeb3SignaturePane.Rendering) this.rendering_;
        }
        return BetaWeb3SignaturePaneOuterClass$BetaWeb3SignaturePane.Rendering.getDefaultInstance();
    }

    public BetaWeb3WalletPaneOuterClass$BetaWeb3WalletPane.Rendering getBetaWeb3Wallet() {
        if (this.renderingCase_ == 127) {
            return (BetaWeb3WalletPaneOuterClass$BetaWeb3WalletPane.Rendering) this.rendering_;
        }
        return BetaWeb3WalletPaneOuterClass$BetaWeb3WalletPane.Rendering.getDefaultInstance();
    }

    public ButtonPaneOuterClass$ButtonPane.Rendering getButton() {
        if (this.renderingCase_ == 105) {
            return (ButtonPaneOuterClass$ButtonPane.Rendering) this.rendering_;
        }
        return ButtonPaneOuterClass$ButtonPane.Rendering.getDefaultInstance();
    }

    public ButtonListPaneOuterClass$ButtonListPane.Rendering getButtonList() {
        if (this.renderingCase_ == 106) {
            return (ButtonListPaneOuterClass$ButtonListPane.Rendering) this.rendering_;
        }
        return ButtonListPaneOuterClass$ButtonListPane.Rendering.getDefaultInstance();
    }

    public ButtonWithAccordionPaneOuterClass$ButtonWithAccordionPane.Rendering getButtonWithAccordion() {
        if (this.renderingCase_ == 107) {
            return (ButtonWithAccordionPaneOuterClass$ButtonWithAccordionPane.Rendering) this.rendering_;
        }
        return ButtonWithAccordionPaneOuterClass$ButtonWithAccordionPane.Rendering.getDefaultInstance();
    }

    public ButtonWithCardsPaneOuterClass$ButtonWithCardsPane.Rendering getButtonWithCards() {
        if (this.renderingCase_ == 108) {
            return (ButtonWithCardsPaneOuterClass$ButtonWithCardsPane.Rendering) this.rendering_;
        }
        return ButtonWithCardsPaneOuterClass$ButtonWithCardsPane.Rendering.getDefaultInstance();
    }

    public ButtonWithTablePaneOuterClass$ButtonWithTablePane.Rendering getButtonWithTable() {
        if (this.renderingCase_ == 109) {
            return (ButtonWithTablePaneOuterClass$ButtonWithTablePane.Rendering) this.rendering_;
        }
        return ButtonWithTablePaneOuterClass$ButtonWithTablePane.Rendering.getDefaultInstance();
    }

    public ButtonWithWebviewPaneOuterClass$ButtonWithWebviewPane.Rendering getButtonWithWebview() {
        if (this.renderingCase_ == 110) {
            return (ButtonWithWebviewPaneOuterClass$ButtonWithWebviewPane.Rendering) this.rendering_;
        }
        return ButtonWithWebviewPaneOuterClass$ButtonWithWebviewPane.Rendering.getDefaultInstance();
    }

    public ChallengePaneOuterClass$ChallengePane.Rendering getChallenge() {
        if (this.renderingCase_ == 117) {
            return (ChallengePaneOuterClass$ChallengePane.Rendering) this.rendering_;
        }
        return ChallengePaneOuterClass$ChallengePane.Rendering.getDefaultInstance();
    }

    public ConsentPaneOuterClass$ConsentPane.Rendering getConsent() {
        if (this.renderingCase_ == 104) {
            return (ConsentPaneOuterClass$ConsentPane.Rendering) this.rendering_;
        }
        return ConsentPaneOuterClass$ConsentPane.Rendering.getDefaultInstance();
    }

    public CredentialsPaneOuterClass$CredentialsPane.Rendering getCredentials() {
        if (this.renderingCase_ == 103) {
            return (CredentialsPaneOuterClass$CredentialsPane.Rendering) this.rendering_;
        }
        return CredentialsPaneOuterClass$CredentialsPane.Rendering.getDefaultInstance();
    }

    public FlexiblePaneOuterClass$FlexiblePane.Rendering getFlexible() {
        if (this.renderingCase_ == 128) {
            return (FlexiblePaneOuterClass$FlexiblePane.Rendering) this.rendering_;
        }
        return FlexiblePaneOuterClass$FlexiblePane.Rendering.getDefaultInstance();
    }

    public GridSelectionPaneOuterClass$GridSelectionPane.Rendering getGridSelection() {
        if (this.renderingCase_ == 114) {
            return (GridSelectionPaneOuterClass$GridSelectionPane.Rendering) this.rendering_;
        }
        return GridSelectionPaneOuterClass$GridSelectionPane.Rendering.getDefaultInstance();
    }

    public HeadlessOAuthPaneOuterClass$HeadlessOAuthPane.Rendering getHeadlessOAuth() {
        if (this.renderingCase_ == 120) {
            return (HeadlessOAuthPaneOuterClass$HeadlessOAuthPane.Rendering) this.rendering_;
        }
        return HeadlessOAuthPaneOuterClass$HeadlessOAuthPane.Rendering.getDefaultInstance();
    }

    public String getId() {
        return this.id_;
    }

    public ByteString getIdBytes() {
        return ByteString.copyFromUtf8(this.id_);
    }

    public LoadingPaneOuterClass$LoadingPane.Rendering getLoading() {
        if (this.renderingCase_ == 131) {
            return (LoadingPaneOuterClass$LoadingPane.Rendering) this.rendering_;
        }
        return LoadingPaneOuterClass$LoadingPane.Rendering.getDefaultInstance();
    }

    public Pane$Navigation getNavigation() {
        Pane$Navigation pane$Navigation = this.navigation_;
        return pane$Navigation == null ? Pane$Navigation.getDefaultInstance() : pane$Navigation;
    }

    public OauthPane$OAuthPane.Rendering getOauth() {
        if (this.renderingCase_ == 115) {
            return (OauthPane$OAuthPane.Rendering) this.rendering_;
        }
        return OauthPane$OAuthPane.Rendering.getDefaultInstance();
    }

    public OrderedListPaneOuterClass$OrderedListPane.Rendering getOrderedList() {
        if (this.renderingCase_ == 116) {
            return (OrderedListPaneOuterClass$OrderedListPane.Rendering) this.rendering_;
        }
        return OrderedListPaneOuterClass$OrderedListPane.Rendering.getDefaultInstance();
    }

    public String getPaneNodeId() {
        return this.paneNodeId_;
    }

    public ByteString getPaneNodeIdBytes() {
        return ByteString.copyFromUtf8(this.paneNodeId_);
    }

    public Pane$PresentationMode getPresentationMode() {
        Pane$PresentationMode pane$PresentationMode = this.presentationMode_;
        return pane$PresentationMode == null ? Pane$PresentationMode.getDefaultInstance() : pane$PresentationMode;
    }

    public QrCodePane$QRCodePane.Rendering getQrCode() {
        if (this.renderingCase_ == 125) {
            return (QrCodePane$QRCodePane.Rendering) this.rendering_;
        }
        return QrCodePane$QRCodePane.Rendering.getDefaultInstance();
    }

    public b getRenderingCase() {
        return b.forNumber(this.renderingCase_);
    }

    public String getRenderingPropertyKey() {
        return this.renderingPropertyKey_;
    }

    public ByteString getRenderingPropertyKeyBytes() {
        return ByteString.copyFromUtf8(this.renderingPropertyKey_);
    }

    public String getSandboxMessage() {
        return this.sandboxMessage_;
    }

    public ByteString getSandboxMessageBytes() {
        return ByteString.copyFromUtf8(this.sandboxMessage_);
    }

    public SearchAndSelectPaneOuterClass$SearchAndSelectPane.Rendering getSearchAndSelect() {
        if (this.renderingCase_ == 111) {
            return (SearchAndSelectPaneOuterClass$SearchAndSelectPane.Rendering) this.rendering_;
        }
        return SearchAndSelectPaneOuterClass$SearchAndSelectPane.Rendering.getDefaultInstance();
    }

    public SessionHandoffPaneOuterClass$SessionHandoffPane.Rendering getSessionHandoff() {
        if (this.renderingCase_ == 136) {
            return (SessionHandoffPaneOuterClass$SessionHandoffPane.Rendering) this.rendering_;
        }
        return SessionHandoffPaneOuterClass$SessionHandoffPane.Rendering.getDefaultInstance();
    }

    public SinkPaneOuterClass$SinkPane.Rendering getSink() {
        if (this.renderingCase_ == 102) {
            return (SinkPaneOuterClass$SinkPane.Rendering) this.rendering_;
        }
        return SinkPaneOuterClass$SinkPane.Rendering.getDefaultInstance();
    }

    public SourcePaneOuterClass$SourcePane.Rendering getSource() {
        if (this.renderingCase_ == 101) {
            return (SourcePaneOuterClass$SourcePane.Rendering) this.rendering_;
        }
        return SourcePaneOuterClass$SourcePane.Rendering.getDefaultInstance();
    }

    public UserInputPaneOuterClass$UserInputPane.Rendering getUserInput() {
        if (this.renderingCase_ == 112) {
            return (UserInputPaneOuterClass$UserInputPane.Rendering) this.rendering_;
        }
        return UserInputPaneOuterClass$UserInputPane.Rendering.getDefaultInstance();
    }

    public UserSelectionPaneOuterClass$UserSelectionPane.Rendering getUserSelection() {
        if (this.renderingCase_ == 113) {
            return (UserSelectionPaneOuterClass$UserSelectionPane.Rendering) this.rendering_;
        }
        return UserSelectionPaneOuterClass$UserSelectionPane.Rendering.getDefaultInstance();
    }

    public boolean hasBetaAssetsUserSelection() {
        return this.renderingCase_ == 122;
    }

    public boolean hasBetaButtonSuccessEnrollment() {
        return this.renderingCase_ == 138;
    }

    public boolean hasBetaButtonWithAccountList() {
        return this.renderingCase_ == 124;
    }

    public boolean hasBetaButtonWithMultiTable() {
        return this.renderingCase_ == 121;
    }

    public boolean hasBetaButtonWithMultiTableRow() {
        return this.renderingCase_ == 134;
    }

    public boolean hasBetaButtonWithTabularList() {
        return this.renderingCase_ == 123;
    }

    public boolean hasBetaCardDetailsEntry() {
        return this.renderingCase_ == 132;
    }

    public boolean hasBetaExternalExtraction() {
        return this.renderingCase_ == 133;
    }

    public boolean hasBetaSwitchSearchAndSelect() {
        return this.renderingCase_ == 119;
    }

    public boolean hasBetaUnifiedConsent() {
        return this.renderingCase_ == 130;
    }

    public boolean hasBetaUpload() {
        return this.renderingCase_ == 118;
    }

    public boolean hasBetaUserInputEnrollment() {
        return this.renderingCase_ == 139;
    }

    public boolean hasBetaUserInputRuxEnrollment() {
        return this.renderingCase_ == 135;
    }

    public boolean hasBetaUserInputSuccessEnrollment() {
        return this.renderingCase_ == 137;
    }

    public boolean hasBetaUserInputWithSearcher() {
        return this.renderingCase_ == 126;
    }

    public boolean hasBetaWeb3Signature() {
        return this.renderingCase_ == 129;
    }

    public boolean hasBetaWeb3Wallet() {
        return this.renderingCase_ == 127;
    }

    public boolean hasButton() {
        return this.renderingCase_ == 105;
    }

    public boolean hasButtonList() {
        return this.renderingCase_ == 106;
    }

    public boolean hasButtonWithAccordion() {
        return this.renderingCase_ == 107;
    }

    public boolean hasButtonWithCards() {
        return this.renderingCase_ == 108;
    }

    public boolean hasButtonWithTable() {
        return this.renderingCase_ == 109;
    }

    public boolean hasButtonWithWebview() {
        return this.renderingCase_ == 110;
    }

    public boolean hasChallenge() {
        return this.renderingCase_ == 117;
    }

    public boolean hasConsent() {
        return this.renderingCase_ == 104;
    }

    public boolean hasCredentials() {
        return this.renderingCase_ == 103;
    }

    public boolean hasFlexible() {
        return this.renderingCase_ == 128;
    }

    public boolean hasGridSelection() {
        return this.renderingCase_ == 114;
    }

    public boolean hasHeadlessOAuth() {
        return this.renderingCase_ == 120;
    }

    public boolean hasLoading() {
        return this.renderingCase_ == 131;
    }

    public boolean hasNavigation() {
        return this.navigation_ != null;
    }

    public boolean hasOauth() {
        return this.renderingCase_ == 115;
    }

    public boolean hasOrderedList() {
        return this.renderingCase_ == 116;
    }

    public boolean hasPresentationMode() {
        return this.presentationMode_ != null;
    }

    public boolean hasQrCode() {
        return this.renderingCase_ == 125;
    }

    public boolean hasSearchAndSelect() {
        return this.renderingCase_ == 111;
    }

    public boolean hasSessionHandoff() {
        return this.renderingCase_ == 136;
    }

    public boolean hasSink() {
        return this.renderingCase_ == 102;
    }

    public boolean hasSource() {
        return this.renderingCase_ == 101;
    }

    public boolean hasUserInput() {
        return this.renderingCase_ == 112;
    }

    public boolean hasUserSelection() {
        return this.renderingCase_ == 113;
    }

    public static final class a extends GeneratedMessageLite.Builder<Pane$PaneRendering, a> implements f {
        public a() {
            super(Pane$PaneRendering.DEFAULT_INSTANCE);
        }

        public a a(String str) {
            copyOnWrite();
            ((Pane$PaneRendering) this.instance).setId(str);
            return this;
        }

        public a b(String str) {
            copyOnWrite();
            ((Pane$PaneRendering) this.instance).setPaneNodeId(str);
            return this;
        }

        public a a(Pane$Navigation pane$Navigation) {
            copyOnWrite();
            ((Pane$PaneRendering) this.instance).setNavigation(pane$Navigation);
            return this;
        }

        public a a(ButtonPaneOuterClass$ButtonPane.Rendering rendering) {
            copyOnWrite();
            ((Pane$PaneRendering) this.instance).setButton(rendering);
            return this;
        }
    }

    public static a newBuilder(Pane$PaneRendering pane$PaneRendering) {
        return (a) DEFAULT_INSTANCE.createBuilder(pane$PaneRendering);
    }

    public static Pane$PaneRendering parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (Pane$PaneRendering) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static Pane$PaneRendering parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return (Pane$PaneRendering) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static Pane$PaneRendering parseFrom(ByteString byteString) {
        return (Pane$PaneRendering) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static Pane$PaneRendering parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return (Pane$PaneRendering) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static Pane$PaneRendering parseFrom(byte[] bArr) {
        return (Pane$PaneRendering) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static Pane$PaneRendering parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
        return (Pane$PaneRendering) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static Pane$PaneRendering parseFrom(InputStream inputStream) {
        return (Pane$PaneRendering) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Pane$PaneRendering parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (Pane$PaneRendering) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static Pane$PaneRendering parseFrom(CodedInputStream codedInputStream) {
        return (Pane$PaneRendering) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static Pane$PaneRendering parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (Pane$PaneRendering) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
