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

public final class Pane$PaneOutput extends GeneratedMessageLite<Pane$PaneOutput, a> implements e {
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
    public static final Pane$PaneOutput DEFAULT_INSTANCE;
    public static final int FLEXIBLE_FIELD_NUMBER = 128;
    public static final int GRID_SELECTION_FIELD_NUMBER = 114;
    public static final int HEADLESS_O_AUTH_FIELD_NUMBER = 120;
    public static final int LOADING_FIELD_NUMBER = 131;
    public static final int OAUTH_FIELD_NUMBER = 115;
    public static final int ORDERED_LIST_FIELD_NUMBER = 116;
    public static final int PANE_NODE_ID_FIELD_NUMBER = 2;
    public static final int PANE_RENDERING_ID_FIELD_NUMBER = 1;
    private static volatile Parser<Pane$PaneOutput> PARSER = null;
    public static final int QR_CODE_FIELD_NUMBER = 125;
    public static final int SEARCH_AND_SELECT_FIELD_NUMBER = 111;
    public static final int SESSION_HANDOFF_FIELD_NUMBER = 136;
    public static final int SINK_FIELD_NUMBER = 102;
    public static final int SOURCE_FIELD_NUMBER = 101;
    public static final int USER_INPUT_FIELD_NUMBER = 112;
    public static final int USER_SELECTION_FIELD_NUMBER = 113;
    private int outputCase_ = 0;
    private Object output_;
    private String paneNodeId_ = "";
    private String paneRenderingId_ = "";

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
        OUTPUT_NOT_SET(0);
        

        /* renamed from: a  reason: collision with root package name */
        public final int f21901a;

        /* access modifiers changed from: public */
        b(int i10) {
            this.f21901a = i10;
        }

        public static b forNumber(int i10) {
            if (i10 == 0) {
                return OUTPUT_NOT_SET;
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
            return this.f21901a;
        }

        @Deprecated
        public static b valueOf(int i10) {
            return forNumber(i10);
        }
    }

    static {
        Pane$PaneOutput pane$PaneOutput = new Pane$PaneOutput();
        DEFAULT_INSTANCE = pane$PaneOutput;
        GeneratedMessageLite.registerDefaultInstance(Pane$PaneOutput.class, pane$PaneOutput);
    }

    private Pane$PaneOutput() {
    }

    /* access modifiers changed from: private */
    public void clearBetaAssetsUserSelection() {
        if (this.outputCase_ == 122) {
            this.outputCase_ = 0;
            this.output_ = null;
        }
    }

    /* access modifiers changed from: private */
    public void clearBetaButtonSuccessEnrollment() {
        if (this.outputCase_ == 138) {
            this.outputCase_ = 0;
            this.output_ = null;
        }
    }

    /* access modifiers changed from: private */
    public void clearBetaButtonWithAccountList() {
        if (this.outputCase_ == 124) {
            this.outputCase_ = 0;
            this.output_ = null;
        }
    }

    /* access modifiers changed from: private */
    public void clearBetaButtonWithMultiTable() {
        if (this.outputCase_ == 121) {
            this.outputCase_ = 0;
            this.output_ = null;
        }
    }

    /* access modifiers changed from: private */
    public void clearBetaButtonWithMultiTableRow() {
        if (this.outputCase_ == 134) {
            this.outputCase_ = 0;
            this.output_ = null;
        }
    }

    /* access modifiers changed from: private */
    public void clearBetaButtonWithTabularList() {
        if (this.outputCase_ == 123) {
            this.outputCase_ = 0;
            this.output_ = null;
        }
    }

    /* access modifiers changed from: private */
    public void clearBetaCardDetailsEntry() {
        if (this.outputCase_ == 132) {
            this.outputCase_ = 0;
            this.output_ = null;
        }
    }

    /* access modifiers changed from: private */
    public void clearBetaExternalExtraction() {
        if (this.outputCase_ == 133) {
            this.outputCase_ = 0;
            this.output_ = null;
        }
    }

    /* access modifiers changed from: private */
    public void clearBetaSwitchSearchAndSelect() {
        if (this.outputCase_ == 119) {
            this.outputCase_ = 0;
            this.output_ = null;
        }
    }

    /* access modifiers changed from: private */
    public void clearBetaUnifiedConsent() {
        if (this.outputCase_ == 130) {
            this.outputCase_ = 0;
            this.output_ = null;
        }
    }

    /* access modifiers changed from: private */
    public void clearBetaUpload() {
        if (this.outputCase_ == 118) {
            this.outputCase_ = 0;
            this.output_ = null;
        }
    }

    /* access modifiers changed from: private */
    public void clearBetaUserInputEnrollment() {
        if (this.outputCase_ == 139) {
            this.outputCase_ = 0;
            this.output_ = null;
        }
    }

    /* access modifiers changed from: private */
    public void clearBetaUserInputRuxEnrollment() {
        if (this.outputCase_ == 135) {
            this.outputCase_ = 0;
            this.output_ = null;
        }
    }

    /* access modifiers changed from: private */
    public void clearBetaUserInputSuccessEnrollment() {
        if (this.outputCase_ == 137) {
            this.outputCase_ = 0;
            this.output_ = null;
        }
    }

    /* access modifiers changed from: private */
    public void clearBetaUserInputWithSearcher() {
        if (this.outputCase_ == 126) {
            this.outputCase_ = 0;
            this.output_ = null;
        }
    }

    /* access modifiers changed from: private */
    public void clearBetaWeb3Signature() {
        if (this.outputCase_ == 129) {
            this.outputCase_ = 0;
            this.output_ = null;
        }
    }

    /* access modifiers changed from: private */
    public void clearBetaWeb3Wallet() {
        if (this.outputCase_ == 127) {
            this.outputCase_ = 0;
            this.output_ = null;
        }
    }

    /* access modifiers changed from: private */
    public void clearButton() {
        if (this.outputCase_ == 105) {
            this.outputCase_ = 0;
            this.output_ = null;
        }
    }

    /* access modifiers changed from: private */
    public void clearButtonList() {
        if (this.outputCase_ == 106) {
            this.outputCase_ = 0;
            this.output_ = null;
        }
    }

    /* access modifiers changed from: private */
    public void clearButtonWithAccordion() {
        if (this.outputCase_ == 107) {
            this.outputCase_ = 0;
            this.output_ = null;
        }
    }

    /* access modifiers changed from: private */
    public void clearButtonWithCards() {
        if (this.outputCase_ == 108) {
            this.outputCase_ = 0;
            this.output_ = null;
        }
    }

    /* access modifiers changed from: private */
    public void clearButtonWithTable() {
        if (this.outputCase_ == 109) {
            this.outputCase_ = 0;
            this.output_ = null;
        }
    }

    /* access modifiers changed from: private */
    public void clearButtonWithWebview() {
        if (this.outputCase_ == 110) {
            this.outputCase_ = 0;
            this.output_ = null;
        }
    }

    /* access modifiers changed from: private */
    public void clearChallenge() {
        if (this.outputCase_ == 117) {
            this.outputCase_ = 0;
            this.output_ = null;
        }
    }

    /* access modifiers changed from: private */
    public void clearConsent() {
        if (this.outputCase_ == 104) {
            this.outputCase_ = 0;
            this.output_ = null;
        }
    }

    /* access modifiers changed from: private */
    public void clearCredentials() {
        if (this.outputCase_ == 103) {
            this.outputCase_ = 0;
            this.output_ = null;
        }
    }

    /* access modifiers changed from: private */
    public void clearFlexible() {
        if (this.outputCase_ == 128) {
            this.outputCase_ = 0;
            this.output_ = null;
        }
    }

    /* access modifiers changed from: private */
    public void clearGridSelection() {
        if (this.outputCase_ == 114) {
            this.outputCase_ = 0;
            this.output_ = null;
        }
    }

    /* access modifiers changed from: private */
    public void clearHeadlessOAuth() {
        if (this.outputCase_ == 120) {
            this.outputCase_ = 0;
            this.output_ = null;
        }
    }

    /* access modifiers changed from: private */
    public void clearLoading() {
        if (this.outputCase_ == 131) {
            this.outputCase_ = 0;
            this.output_ = null;
        }
    }

    /* access modifiers changed from: private */
    public void clearOauth() {
        if (this.outputCase_ == 115) {
            this.outputCase_ = 0;
            this.output_ = null;
        }
    }

    /* access modifiers changed from: private */
    public void clearOrderedList() {
        if (this.outputCase_ == 116) {
            this.outputCase_ = 0;
            this.output_ = null;
        }
    }

    /* access modifiers changed from: private */
    public void clearOutput() {
        this.outputCase_ = 0;
        this.output_ = null;
    }

    /* access modifiers changed from: private */
    public void clearPaneNodeId() {
        this.paneNodeId_ = getDefaultInstance().getPaneNodeId();
    }

    /* access modifiers changed from: private */
    public void clearPaneRenderingId() {
        this.paneRenderingId_ = getDefaultInstance().getPaneRenderingId();
    }

    /* access modifiers changed from: private */
    public void clearQrCode() {
        if (this.outputCase_ == 125) {
            this.outputCase_ = 0;
            this.output_ = null;
        }
    }

    /* access modifiers changed from: private */
    public void clearSearchAndSelect() {
        if (this.outputCase_ == 111) {
            this.outputCase_ = 0;
            this.output_ = null;
        }
    }

    /* access modifiers changed from: private */
    public void clearSessionHandoff() {
        if (this.outputCase_ == 136) {
            this.outputCase_ = 0;
            this.output_ = null;
        }
    }

    /* access modifiers changed from: private */
    public void clearSink() {
        if (this.outputCase_ == 102) {
            this.outputCase_ = 0;
            this.output_ = null;
        }
    }

    /* access modifiers changed from: private */
    public void clearSource() {
        if (this.outputCase_ == 101) {
            this.outputCase_ = 0;
            this.output_ = null;
        }
    }

    /* access modifiers changed from: private */
    public void clearUserInput() {
        if (this.outputCase_ == 112) {
            this.outputCase_ = 0;
            this.output_ = null;
        }
    }

    /* access modifiers changed from: private */
    public void clearUserSelection() {
        if (this.outputCase_ == 113) {
            this.outputCase_ = 0;
            this.output_ = null;
        }
    }

    public static Pane$PaneOutput getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* access modifiers changed from: private */
    public void mergeBetaAssetsUserSelection(BetaAssetsUserSelectionPaneOuterClass$BetaAssetsUserSelectionPane.Actions actions) {
        actions.getClass();
        if (this.outputCase_ != 122 || this.output_ == BetaAssetsUserSelectionPaneOuterClass$BetaAssetsUserSelectionPane.Actions.getDefaultInstance()) {
            this.output_ = actions;
        } else {
            this.output_ = ((BetaAssetsUserSelectionPaneOuterClass$BetaAssetsUserSelectionPane.Actions.b) BetaAssetsUserSelectionPaneOuterClass$BetaAssetsUserSelectionPane.Actions.newBuilder((BetaAssetsUserSelectionPaneOuterClass$BetaAssetsUserSelectionPane.Actions) this.output_).mergeFrom(actions)).buildPartial();
        }
        this.outputCase_ = 122;
    }

    /* access modifiers changed from: private */
    public void mergeBetaButtonSuccessEnrollment(BetaButtonSuccessEnrollmentPaneOuterClass$BetaButtonSuccessEnrollmentPane.Actions actions) {
        actions.getClass();
        if (this.outputCase_ != 138 || this.output_ == BetaButtonSuccessEnrollmentPaneOuterClass$BetaButtonSuccessEnrollmentPane.Actions.getDefaultInstance()) {
            this.output_ = actions;
        } else {
            this.output_ = ((BetaButtonSuccessEnrollmentPaneOuterClass$BetaButtonSuccessEnrollmentPane.Actions.b) BetaButtonSuccessEnrollmentPaneOuterClass$BetaButtonSuccessEnrollmentPane.Actions.newBuilder((BetaButtonSuccessEnrollmentPaneOuterClass$BetaButtonSuccessEnrollmentPane.Actions) this.output_).mergeFrom(actions)).buildPartial();
        }
        this.outputCase_ = 138;
    }

    /* access modifiers changed from: private */
    public void mergeBetaButtonWithAccountList(BetaButtonWithAccountListPaneOuterClass$BetaButtonWithAccountListPane.Actions actions) {
        actions.getClass();
        if (this.outputCase_ != 124 || this.output_ == BetaButtonWithAccountListPaneOuterClass$BetaButtonWithAccountListPane.Actions.getDefaultInstance()) {
            this.output_ = actions;
        } else {
            this.output_ = ((BetaButtonWithAccountListPaneOuterClass$BetaButtonWithAccountListPane.Actions.b) BetaButtonWithAccountListPaneOuterClass$BetaButtonWithAccountListPane.Actions.newBuilder((BetaButtonWithAccountListPaneOuterClass$BetaButtonWithAccountListPane.Actions) this.output_).mergeFrom(actions)).buildPartial();
        }
        this.outputCase_ = 124;
    }

    /* access modifiers changed from: private */
    public void mergeBetaButtonWithMultiTable(BetaButtonWithMultiTablePaneOuterClass$BetaButtonWithMultiTablePane.Actions actions) {
        actions.getClass();
        if (this.outputCase_ != 121 || this.output_ == BetaButtonWithMultiTablePaneOuterClass$BetaButtonWithMultiTablePane.Actions.getDefaultInstance()) {
            this.output_ = actions;
        } else {
            this.output_ = ((BetaButtonWithMultiTablePaneOuterClass$BetaButtonWithMultiTablePane.Actions.b) BetaButtonWithMultiTablePaneOuterClass$BetaButtonWithMultiTablePane.Actions.newBuilder((BetaButtonWithMultiTablePaneOuterClass$BetaButtonWithMultiTablePane.Actions) this.output_).mergeFrom(actions)).buildPartial();
        }
        this.outputCase_ = 121;
    }

    /* access modifiers changed from: private */
    public void mergeBetaButtonWithMultiTableRow(BetaButtonWithMultiTableRowPaneOuterClass$BetaButtonWithMultiTableRowPane.Actions actions) {
        actions.getClass();
        if (this.outputCase_ != 134 || this.output_ == BetaButtonWithMultiTableRowPaneOuterClass$BetaButtonWithMultiTableRowPane.Actions.getDefaultInstance()) {
            this.output_ = actions;
        } else {
            this.output_ = ((BetaButtonWithMultiTableRowPaneOuterClass$BetaButtonWithMultiTableRowPane.Actions.b) BetaButtonWithMultiTableRowPaneOuterClass$BetaButtonWithMultiTableRowPane.Actions.newBuilder((BetaButtonWithMultiTableRowPaneOuterClass$BetaButtonWithMultiTableRowPane.Actions) this.output_).mergeFrom(actions)).buildPartial();
        }
        this.outputCase_ = 134;
    }

    /* access modifiers changed from: private */
    public void mergeBetaButtonWithTabularList(BetaButtonWithTabularListPaneOuterClass$BetaButtonWithTabularListPane.Actions actions) {
        actions.getClass();
        if (this.outputCase_ != 123 || this.output_ == BetaButtonWithTabularListPaneOuterClass$BetaButtonWithTabularListPane.Actions.getDefaultInstance()) {
            this.output_ = actions;
        } else {
            this.output_ = ((BetaButtonWithTabularListPaneOuterClass$BetaButtonWithTabularListPane.Actions.b) BetaButtonWithTabularListPaneOuterClass$BetaButtonWithTabularListPane.Actions.newBuilder((BetaButtonWithTabularListPaneOuterClass$BetaButtonWithTabularListPane.Actions) this.output_).mergeFrom(actions)).buildPartial();
        }
        this.outputCase_ = 123;
    }

    /* access modifiers changed from: private */
    public void mergeBetaCardDetailsEntry(BetaCardDetailsEntryPaneOuterClass$BetaCardDetailsEntryPane.Actions actions) {
        actions.getClass();
        if (this.outputCase_ != 132 || this.output_ == BetaCardDetailsEntryPaneOuterClass$BetaCardDetailsEntryPane.Actions.getDefaultInstance()) {
            this.output_ = actions;
        } else {
            this.output_ = ((BetaCardDetailsEntryPaneOuterClass$BetaCardDetailsEntryPane.Actions.b) BetaCardDetailsEntryPaneOuterClass$BetaCardDetailsEntryPane.Actions.newBuilder((BetaCardDetailsEntryPaneOuterClass$BetaCardDetailsEntryPane.Actions) this.output_).mergeFrom(actions)).buildPartial();
        }
        this.outputCase_ = 132;
    }

    /* access modifiers changed from: private */
    public void mergeBetaExternalExtraction(BetaExternalExtractionPaneOuterClass$BetaExternalExtractionPane.Actions actions) {
        actions.getClass();
        if (this.outputCase_ != 133 || this.output_ == BetaExternalExtractionPaneOuterClass$BetaExternalExtractionPane.Actions.getDefaultInstance()) {
            this.output_ = actions;
        } else {
            this.output_ = ((BetaExternalExtractionPaneOuterClass$BetaExternalExtractionPane.Actions.b) BetaExternalExtractionPaneOuterClass$BetaExternalExtractionPane.Actions.newBuilder((BetaExternalExtractionPaneOuterClass$BetaExternalExtractionPane.Actions) this.output_).mergeFrom(actions)).buildPartial();
        }
        this.outputCase_ = 133;
    }

    /* access modifiers changed from: private */
    public void mergeBetaSwitchSearchAndSelect(BetaSwitchSearchAndSelectPaneOuterClass$BetaSwitchSearchAndSelectPane.Actions actions) {
        actions.getClass();
        if (this.outputCase_ != 119 || this.output_ == BetaSwitchSearchAndSelectPaneOuterClass$BetaSwitchSearchAndSelectPane.Actions.getDefaultInstance()) {
            this.output_ = actions;
        } else {
            this.output_ = ((BetaSwitchSearchAndSelectPaneOuterClass$BetaSwitchSearchAndSelectPane.Actions.b) BetaSwitchSearchAndSelectPaneOuterClass$BetaSwitchSearchAndSelectPane.Actions.newBuilder((BetaSwitchSearchAndSelectPaneOuterClass$BetaSwitchSearchAndSelectPane.Actions) this.output_).mergeFrom(actions)).buildPartial();
        }
        this.outputCase_ = 119;
    }

    /* access modifiers changed from: private */
    public void mergeBetaUnifiedConsent(BetaUnifiedConsentPaneOuterClass$BetaUnifiedConsentPane.Actions actions) {
        actions.getClass();
        if (this.outputCase_ != 130 || this.output_ == BetaUnifiedConsentPaneOuterClass$BetaUnifiedConsentPane.Actions.getDefaultInstance()) {
            this.output_ = actions;
        } else {
            this.output_ = ((BetaUnifiedConsentPaneOuterClass$BetaUnifiedConsentPane.Actions.b) BetaUnifiedConsentPaneOuterClass$BetaUnifiedConsentPane.Actions.newBuilder((BetaUnifiedConsentPaneOuterClass$BetaUnifiedConsentPane.Actions) this.output_).mergeFrom(actions)).buildPartial();
        }
        this.outputCase_ = 130;
    }

    /* access modifiers changed from: private */
    public void mergeBetaUpload(BetaUploadPaneOuterClass$BetaUploadPane.Actions actions) {
        actions.getClass();
        if (this.outputCase_ != 118 || this.output_ == BetaUploadPaneOuterClass$BetaUploadPane.Actions.getDefaultInstance()) {
            this.output_ = actions;
        } else {
            this.output_ = ((BetaUploadPaneOuterClass$BetaUploadPane.Actions.b) BetaUploadPaneOuterClass$BetaUploadPane.Actions.newBuilder((BetaUploadPaneOuterClass$BetaUploadPane.Actions) this.output_).mergeFrom(actions)).buildPartial();
        }
        this.outputCase_ = 118;
    }

    /* access modifiers changed from: private */
    public void mergeBetaUserInputEnrollment(BetaUserInputEnrollmentPaneOuterClass$BetaUserInputEnrollmentPane.Actions actions) {
        actions.getClass();
        if (this.outputCase_ != 139 || this.output_ == BetaUserInputEnrollmentPaneOuterClass$BetaUserInputEnrollmentPane.Actions.getDefaultInstance()) {
            this.output_ = actions;
        } else {
            this.output_ = ((BetaUserInputEnrollmentPaneOuterClass$BetaUserInputEnrollmentPane.Actions.b) BetaUserInputEnrollmentPaneOuterClass$BetaUserInputEnrollmentPane.Actions.newBuilder((BetaUserInputEnrollmentPaneOuterClass$BetaUserInputEnrollmentPane.Actions) this.output_).mergeFrom(actions)).buildPartial();
        }
        this.outputCase_ = 139;
    }

    /* access modifiers changed from: private */
    public void mergeBetaUserInputRuxEnrollment(BetaUserInputRuxEnrollmentPane$BetaUserInputRUXEnrollmentPane.Actions actions) {
        actions.getClass();
        if (this.outputCase_ != 135 || this.output_ == BetaUserInputRuxEnrollmentPane$BetaUserInputRUXEnrollmentPane.Actions.getDefaultInstance()) {
            this.output_ = actions;
        } else {
            this.output_ = ((BetaUserInputRuxEnrollmentPane$BetaUserInputRUXEnrollmentPane.Actions.b) BetaUserInputRuxEnrollmentPane$BetaUserInputRUXEnrollmentPane.Actions.newBuilder((BetaUserInputRuxEnrollmentPane$BetaUserInputRUXEnrollmentPane.Actions) this.output_).mergeFrom(actions)).buildPartial();
        }
        this.outputCase_ = 135;
    }

    /* access modifiers changed from: private */
    public void mergeBetaUserInputSuccessEnrollment(BetaUserInputSuccessEnrollmentPaneOuterClass$BetaUserInputSuccessEnrollmentPane.Actions actions) {
        actions.getClass();
        if (this.outputCase_ != 137 || this.output_ == BetaUserInputSuccessEnrollmentPaneOuterClass$BetaUserInputSuccessEnrollmentPane.Actions.getDefaultInstance()) {
            this.output_ = actions;
        } else {
            this.output_ = ((BetaUserInputSuccessEnrollmentPaneOuterClass$BetaUserInputSuccessEnrollmentPane.Actions.b) BetaUserInputSuccessEnrollmentPaneOuterClass$BetaUserInputSuccessEnrollmentPane.Actions.newBuilder((BetaUserInputSuccessEnrollmentPaneOuterClass$BetaUserInputSuccessEnrollmentPane.Actions) this.output_).mergeFrom(actions)).buildPartial();
        }
        this.outputCase_ = 137;
    }

    /* access modifiers changed from: private */
    public void mergeBetaUserInputWithSearcher(BetaUserInputWithSearcherPaneOuterClass$BetaUserInputWithSearcherPane.Actions actions) {
        actions.getClass();
        if (this.outputCase_ != 126 || this.output_ == BetaUserInputWithSearcherPaneOuterClass$BetaUserInputWithSearcherPane.Actions.getDefaultInstance()) {
            this.output_ = actions;
        } else {
            this.output_ = ((BetaUserInputWithSearcherPaneOuterClass$BetaUserInputWithSearcherPane.Actions.b) BetaUserInputWithSearcherPaneOuterClass$BetaUserInputWithSearcherPane.Actions.newBuilder((BetaUserInputWithSearcherPaneOuterClass$BetaUserInputWithSearcherPane.Actions) this.output_).mergeFrom(actions)).buildPartial();
        }
        this.outputCase_ = 126;
    }

    /* access modifiers changed from: private */
    public void mergeBetaWeb3Signature(BetaWeb3SignaturePaneOuterClass$BetaWeb3SignaturePane.Actions actions) {
        actions.getClass();
        if (this.outputCase_ != 129 || this.output_ == BetaWeb3SignaturePaneOuterClass$BetaWeb3SignaturePane.Actions.getDefaultInstance()) {
            this.output_ = actions;
        } else {
            this.output_ = ((BetaWeb3SignaturePaneOuterClass$BetaWeb3SignaturePane.Actions.b) BetaWeb3SignaturePaneOuterClass$BetaWeb3SignaturePane.Actions.newBuilder((BetaWeb3SignaturePaneOuterClass$BetaWeb3SignaturePane.Actions) this.output_).mergeFrom(actions)).buildPartial();
        }
        this.outputCase_ = 129;
    }

    /* access modifiers changed from: private */
    public void mergeBetaWeb3Wallet(BetaWeb3WalletPaneOuterClass$BetaWeb3WalletPane.Actions actions) {
        actions.getClass();
        if (this.outputCase_ != 127 || this.output_ == BetaWeb3WalletPaneOuterClass$BetaWeb3WalletPane.Actions.getDefaultInstance()) {
            this.output_ = actions;
        } else {
            this.output_ = ((BetaWeb3WalletPaneOuterClass$BetaWeb3WalletPane.Actions.b) BetaWeb3WalletPaneOuterClass$BetaWeb3WalletPane.Actions.newBuilder((BetaWeb3WalletPaneOuterClass$BetaWeb3WalletPane.Actions) this.output_).mergeFrom(actions)).buildPartial();
        }
        this.outputCase_ = 127;
    }

    /* access modifiers changed from: private */
    public void mergeButton(ButtonPaneOuterClass$ButtonPane.Actions actions) {
        actions.getClass();
        if (this.outputCase_ != 105 || this.output_ == ButtonPaneOuterClass$ButtonPane.Actions.getDefaultInstance()) {
            this.output_ = actions;
        } else {
            this.output_ = ((ButtonPaneOuterClass$ButtonPane.Actions.b) ButtonPaneOuterClass$ButtonPane.Actions.newBuilder((ButtonPaneOuterClass$ButtonPane.Actions) this.output_).mergeFrom(actions)).buildPartial();
        }
        this.outputCase_ = 105;
    }

    /* access modifiers changed from: private */
    public void mergeButtonList(ButtonListPaneOuterClass$ButtonListPane.Actions actions) {
        actions.getClass();
        if (this.outputCase_ != 106 || this.output_ == ButtonListPaneOuterClass$ButtonListPane.Actions.getDefaultInstance()) {
            this.output_ = actions;
        } else {
            this.output_ = ((ButtonListPaneOuterClass$ButtonListPane.Actions.b) ButtonListPaneOuterClass$ButtonListPane.Actions.newBuilder((ButtonListPaneOuterClass$ButtonListPane.Actions) this.output_).mergeFrom(actions)).buildPartial();
        }
        this.outputCase_ = 106;
    }

    /* access modifiers changed from: private */
    public void mergeButtonWithAccordion(ButtonWithAccordionPaneOuterClass$ButtonWithAccordionPane.Actions actions) {
        actions.getClass();
        if (this.outputCase_ != 107 || this.output_ == ButtonWithAccordionPaneOuterClass$ButtonWithAccordionPane.Actions.getDefaultInstance()) {
            this.output_ = actions;
        } else {
            this.output_ = ((ButtonWithAccordionPaneOuterClass$ButtonWithAccordionPane.Actions.b) ButtonWithAccordionPaneOuterClass$ButtonWithAccordionPane.Actions.newBuilder((ButtonWithAccordionPaneOuterClass$ButtonWithAccordionPane.Actions) this.output_).mergeFrom(actions)).buildPartial();
        }
        this.outputCase_ = 107;
    }

    /* access modifiers changed from: private */
    public void mergeButtonWithCards(ButtonWithCardsPaneOuterClass$ButtonWithCardsPane.Actions actions) {
        actions.getClass();
        if (this.outputCase_ != 108 || this.output_ == ButtonWithCardsPaneOuterClass$ButtonWithCardsPane.Actions.getDefaultInstance()) {
            this.output_ = actions;
        } else {
            this.output_ = ((ButtonWithCardsPaneOuterClass$ButtonWithCardsPane.Actions.b) ButtonWithCardsPaneOuterClass$ButtonWithCardsPane.Actions.newBuilder((ButtonWithCardsPaneOuterClass$ButtonWithCardsPane.Actions) this.output_).mergeFrom(actions)).buildPartial();
        }
        this.outputCase_ = 108;
    }

    /* access modifiers changed from: private */
    public void mergeButtonWithTable(ButtonWithTablePaneOuterClass$ButtonWithTablePane.Actions actions) {
        actions.getClass();
        if (this.outputCase_ != 109 || this.output_ == ButtonWithTablePaneOuterClass$ButtonWithTablePane.Actions.getDefaultInstance()) {
            this.output_ = actions;
        } else {
            this.output_ = ((ButtonWithTablePaneOuterClass$ButtonWithTablePane.Actions.b) ButtonWithTablePaneOuterClass$ButtonWithTablePane.Actions.newBuilder((ButtonWithTablePaneOuterClass$ButtonWithTablePane.Actions) this.output_).mergeFrom(actions)).buildPartial();
        }
        this.outputCase_ = 109;
    }

    /* access modifiers changed from: private */
    public void mergeButtonWithWebview(ButtonWithWebviewPaneOuterClass$ButtonWithWebviewPane.Actions actions) {
        actions.getClass();
        if (this.outputCase_ != 110 || this.output_ == ButtonWithWebviewPaneOuterClass$ButtonWithWebviewPane.Actions.getDefaultInstance()) {
            this.output_ = actions;
        } else {
            this.output_ = ((ButtonWithWebviewPaneOuterClass$ButtonWithWebviewPane.Actions.b) ButtonWithWebviewPaneOuterClass$ButtonWithWebviewPane.Actions.newBuilder((ButtonWithWebviewPaneOuterClass$ButtonWithWebviewPane.Actions) this.output_).mergeFrom(actions)).buildPartial();
        }
        this.outputCase_ = 110;
    }

    /* access modifiers changed from: private */
    public void mergeChallenge(ChallengePaneOuterClass$ChallengePane.Actions actions) {
        actions.getClass();
        if (this.outputCase_ != 117 || this.output_ == ChallengePaneOuterClass$ChallengePane.Actions.getDefaultInstance()) {
            this.output_ = actions;
        } else {
            this.output_ = ((ChallengePaneOuterClass$ChallengePane.Actions.b) ChallengePaneOuterClass$ChallengePane.Actions.newBuilder((ChallengePaneOuterClass$ChallengePane.Actions) this.output_).mergeFrom(actions)).buildPartial();
        }
        this.outputCase_ = 117;
    }

    /* access modifiers changed from: private */
    public void mergeConsent(ConsentPaneOuterClass$ConsentPane.Actions actions) {
        actions.getClass();
        if (this.outputCase_ != 104 || this.output_ == ConsentPaneOuterClass$ConsentPane.Actions.getDefaultInstance()) {
            this.output_ = actions;
        } else {
            this.output_ = ((ConsentPaneOuterClass$ConsentPane.Actions.b) ConsentPaneOuterClass$ConsentPane.Actions.newBuilder((ConsentPaneOuterClass$ConsentPane.Actions) this.output_).mergeFrom(actions)).buildPartial();
        }
        this.outputCase_ = 104;
    }

    /* access modifiers changed from: private */
    public void mergeCredentials(CredentialsPaneOuterClass$CredentialsPane.Actions actions) {
        actions.getClass();
        if (this.outputCase_ != 103 || this.output_ == CredentialsPaneOuterClass$CredentialsPane.Actions.getDefaultInstance()) {
            this.output_ = actions;
        } else {
            this.output_ = ((CredentialsPaneOuterClass$CredentialsPane.Actions.b) CredentialsPaneOuterClass$CredentialsPane.Actions.newBuilder((CredentialsPaneOuterClass$CredentialsPane.Actions) this.output_).mergeFrom(actions)).buildPartial();
        }
        this.outputCase_ = 103;
    }

    /* access modifiers changed from: private */
    public void mergeFlexible(FlexiblePaneOuterClass$FlexiblePane.Actions actions) {
        actions.getClass();
        if (this.outputCase_ != 128 || this.output_ == FlexiblePaneOuterClass$FlexiblePane.Actions.getDefaultInstance()) {
            this.output_ = actions;
        } else {
            this.output_ = ((FlexiblePaneOuterClass$FlexiblePane.Actions.b) FlexiblePaneOuterClass$FlexiblePane.Actions.newBuilder((FlexiblePaneOuterClass$FlexiblePane.Actions) this.output_).mergeFrom(actions)).buildPartial();
        }
        this.outputCase_ = 128;
    }

    /* access modifiers changed from: private */
    public void mergeGridSelection(GridSelectionPaneOuterClass$GridSelectionPane.Actions actions) {
        actions.getClass();
        if (this.outputCase_ != 114 || this.output_ == GridSelectionPaneOuterClass$GridSelectionPane.Actions.getDefaultInstance()) {
            this.output_ = actions;
        } else {
            this.output_ = ((GridSelectionPaneOuterClass$GridSelectionPane.Actions.b) GridSelectionPaneOuterClass$GridSelectionPane.Actions.newBuilder((GridSelectionPaneOuterClass$GridSelectionPane.Actions) this.output_).mergeFrom(actions)).buildPartial();
        }
        this.outputCase_ = 114;
    }

    /* access modifiers changed from: private */
    public void mergeHeadlessOAuth(HeadlessOAuthPaneOuterClass$HeadlessOAuthPane.Actions actions) {
        actions.getClass();
        if (this.outputCase_ != 120 || this.output_ == HeadlessOAuthPaneOuterClass$HeadlessOAuthPane.Actions.getDefaultInstance()) {
            this.output_ = actions;
        } else {
            this.output_ = ((HeadlessOAuthPaneOuterClass$HeadlessOAuthPane.Actions.b) HeadlessOAuthPaneOuterClass$HeadlessOAuthPane.Actions.newBuilder((HeadlessOAuthPaneOuterClass$HeadlessOAuthPane.Actions) this.output_).mergeFrom(actions)).buildPartial();
        }
        this.outputCase_ = 120;
    }

    /* access modifiers changed from: private */
    public void mergeLoading(LoadingPaneOuterClass$LoadingPane.Actions actions) {
        actions.getClass();
        if (this.outputCase_ != 131 || this.output_ == LoadingPaneOuterClass$LoadingPane.Actions.getDefaultInstance()) {
            this.output_ = actions;
        } else {
            this.output_ = ((LoadingPaneOuterClass$LoadingPane.Actions.b) LoadingPaneOuterClass$LoadingPane.Actions.newBuilder((LoadingPaneOuterClass$LoadingPane.Actions) this.output_).mergeFrom(actions)).buildPartial();
        }
        this.outputCase_ = 131;
    }

    /* access modifiers changed from: private */
    public void mergeOauth(OauthPane$OAuthPane.Actions actions) {
        actions.getClass();
        if (this.outputCase_ != 115 || this.output_ == OauthPane$OAuthPane.Actions.getDefaultInstance()) {
            this.output_ = actions;
        } else {
            this.output_ = ((OauthPane$OAuthPane.Actions.b) OauthPane$OAuthPane.Actions.newBuilder((OauthPane$OAuthPane.Actions) this.output_).mergeFrom(actions)).buildPartial();
        }
        this.outputCase_ = 115;
    }

    /* access modifiers changed from: private */
    public void mergeOrderedList(OrderedListPaneOuterClass$OrderedListPane.Actions actions) {
        actions.getClass();
        if (this.outputCase_ != 116 || this.output_ == OrderedListPaneOuterClass$OrderedListPane.Actions.getDefaultInstance()) {
            this.output_ = actions;
        } else {
            this.output_ = ((OrderedListPaneOuterClass$OrderedListPane.Actions.b) OrderedListPaneOuterClass$OrderedListPane.Actions.newBuilder((OrderedListPaneOuterClass$OrderedListPane.Actions) this.output_).mergeFrom(actions)).buildPartial();
        }
        this.outputCase_ = 116;
    }

    /* access modifiers changed from: private */
    public void mergeQrCode(QrCodePane$QRCodePane.Actions actions) {
        actions.getClass();
        if (this.outputCase_ != 125 || this.output_ == QrCodePane$QRCodePane.Actions.getDefaultInstance()) {
            this.output_ = actions;
        } else {
            this.output_ = ((QrCodePane$QRCodePane.Actions.b) QrCodePane$QRCodePane.Actions.newBuilder((QrCodePane$QRCodePane.Actions) this.output_).mergeFrom(actions)).buildPartial();
        }
        this.outputCase_ = 125;
    }

    /* access modifiers changed from: private */
    public void mergeSearchAndSelect(SearchAndSelectPaneOuterClass$SearchAndSelectPane.Actions actions) {
        actions.getClass();
        if (this.outputCase_ != 111 || this.output_ == SearchAndSelectPaneOuterClass$SearchAndSelectPane.Actions.getDefaultInstance()) {
            this.output_ = actions;
        } else {
            this.output_ = ((SearchAndSelectPaneOuterClass$SearchAndSelectPane.Actions.b) SearchAndSelectPaneOuterClass$SearchAndSelectPane.Actions.newBuilder((SearchAndSelectPaneOuterClass$SearchAndSelectPane.Actions) this.output_).mergeFrom(actions)).buildPartial();
        }
        this.outputCase_ = 111;
    }

    /* access modifiers changed from: private */
    public void mergeSessionHandoff(SessionHandoffPaneOuterClass$SessionHandoffPane.Actions actions) {
        actions.getClass();
        if (this.outputCase_ != 136 || this.output_ == SessionHandoffPaneOuterClass$SessionHandoffPane.Actions.getDefaultInstance()) {
            this.output_ = actions;
        } else {
            this.output_ = ((SessionHandoffPaneOuterClass$SessionHandoffPane.Actions.b) SessionHandoffPaneOuterClass$SessionHandoffPane.Actions.newBuilder((SessionHandoffPaneOuterClass$SessionHandoffPane.Actions) this.output_).mergeFrom(actions)).buildPartial();
        }
        this.outputCase_ = 136;
    }

    /* access modifiers changed from: private */
    public void mergeSink(SinkPaneOuterClass$SinkPane.Actions actions) {
        actions.getClass();
        if (this.outputCase_ != 102 || this.output_ == SinkPaneOuterClass$SinkPane.Actions.getDefaultInstance()) {
            this.output_ = actions;
        } else {
            this.output_ = ((SinkPaneOuterClass$SinkPane.Actions.a) SinkPaneOuterClass$SinkPane.Actions.newBuilder((SinkPaneOuterClass$SinkPane.Actions) this.output_).mergeFrom(actions)).buildPartial();
        }
        this.outputCase_ = 102;
    }

    /* access modifiers changed from: private */
    public void mergeSource(SourcePaneOuterClass$SourcePane.Actions actions) {
        actions.getClass();
        if (this.outputCase_ != 101 || this.output_ == SourcePaneOuterClass$SourcePane.Actions.getDefaultInstance()) {
            this.output_ = actions;
        } else {
            this.output_ = ((SourcePaneOuterClass$SourcePane.Actions.b) SourcePaneOuterClass$SourcePane.Actions.newBuilder((SourcePaneOuterClass$SourcePane.Actions) this.output_).mergeFrom(actions)).buildPartial();
        }
        this.outputCase_ = 101;
    }

    /* access modifiers changed from: private */
    public void mergeUserInput(UserInputPaneOuterClass$UserInputPane.Actions actions) {
        actions.getClass();
        if (this.outputCase_ != 112 || this.output_ == UserInputPaneOuterClass$UserInputPane.Actions.getDefaultInstance()) {
            this.output_ = actions;
        } else {
            this.output_ = ((UserInputPaneOuterClass$UserInputPane.Actions.b) UserInputPaneOuterClass$UserInputPane.Actions.newBuilder((UserInputPaneOuterClass$UserInputPane.Actions) this.output_).mergeFrom(actions)).buildPartial();
        }
        this.outputCase_ = 112;
    }

    /* access modifiers changed from: private */
    public void mergeUserSelection(UserSelectionPaneOuterClass$UserSelectionPane.Actions actions) {
        actions.getClass();
        if (this.outputCase_ != 113 || this.output_ == UserSelectionPaneOuterClass$UserSelectionPane.Actions.getDefaultInstance()) {
            this.output_ = actions;
        } else {
            this.output_ = ((UserSelectionPaneOuterClass$UserSelectionPane.Actions.b) UserSelectionPaneOuterClass$UserSelectionPane.Actions.newBuilder((UserSelectionPaneOuterClass$UserSelectionPane.Actions) this.output_).mergeFrom(actions)).buildPartial();
        }
        this.outputCase_ = 113;
    }

    public static a newBuilder() {
        return (a) DEFAULT_INSTANCE.createBuilder();
    }

    public static Pane$PaneOutput parseDelimitedFrom(InputStream inputStream) {
        return (Pane$PaneOutput) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Pane$PaneOutput parseFrom(ByteBuffer byteBuffer) {
        return (Pane$PaneOutput) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<Pane$PaneOutput> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* access modifiers changed from: private */
    public void setBetaAssetsUserSelection(BetaAssetsUserSelectionPaneOuterClass$BetaAssetsUserSelectionPane.Actions actions) {
        actions.getClass();
        this.output_ = actions;
        this.outputCase_ = 122;
    }

    /* access modifiers changed from: private */
    public void setBetaButtonSuccessEnrollment(BetaButtonSuccessEnrollmentPaneOuterClass$BetaButtonSuccessEnrollmentPane.Actions actions) {
        actions.getClass();
        this.output_ = actions;
        this.outputCase_ = 138;
    }

    /* access modifiers changed from: private */
    public void setBetaButtonWithAccountList(BetaButtonWithAccountListPaneOuterClass$BetaButtonWithAccountListPane.Actions actions) {
        actions.getClass();
        this.output_ = actions;
        this.outputCase_ = 124;
    }

    /* access modifiers changed from: private */
    public void setBetaButtonWithMultiTable(BetaButtonWithMultiTablePaneOuterClass$BetaButtonWithMultiTablePane.Actions actions) {
        actions.getClass();
        this.output_ = actions;
        this.outputCase_ = 121;
    }

    /* access modifiers changed from: private */
    public void setBetaButtonWithMultiTableRow(BetaButtonWithMultiTableRowPaneOuterClass$BetaButtonWithMultiTableRowPane.Actions actions) {
        actions.getClass();
        this.output_ = actions;
        this.outputCase_ = 134;
    }

    /* access modifiers changed from: private */
    public void setBetaButtonWithTabularList(BetaButtonWithTabularListPaneOuterClass$BetaButtonWithTabularListPane.Actions actions) {
        actions.getClass();
        this.output_ = actions;
        this.outputCase_ = 123;
    }

    /* access modifiers changed from: private */
    public void setBetaCardDetailsEntry(BetaCardDetailsEntryPaneOuterClass$BetaCardDetailsEntryPane.Actions actions) {
        actions.getClass();
        this.output_ = actions;
        this.outputCase_ = 132;
    }

    /* access modifiers changed from: private */
    public void setBetaExternalExtraction(BetaExternalExtractionPaneOuterClass$BetaExternalExtractionPane.Actions actions) {
        actions.getClass();
        this.output_ = actions;
        this.outputCase_ = 133;
    }

    /* access modifiers changed from: private */
    public void setBetaSwitchSearchAndSelect(BetaSwitchSearchAndSelectPaneOuterClass$BetaSwitchSearchAndSelectPane.Actions actions) {
        actions.getClass();
        this.output_ = actions;
        this.outputCase_ = 119;
    }

    /* access modifiers changed from: private */
    public void setBetaUnifiedConsent(BetaUnifiedConsentPaneOuterClass$BetaUnifiedConsentPane.Actions actions) {
        actions.getClass();
        this.output_ = actions;
        this.outputCase_ = 130;
    }

    /* access modifiers changed from: private */
    public void setBetaUpload(BetaUploadPaneOuterClass$BetaUploadPane.Actions actions) {
        actions.getClass();
        this.output_ = actions;
        this.outputCase_ = 118;
    }

    /* access modifiers changed from: private */
    public void setBetaUserInputEnrollment(BetaUserInputEnrollmentPaneOuterClass$BetaUserInputEnrollmentPane.Actions actions) {
        actions.getClass();
        this.output_ = actions;
        this.outputCase_ = 139;
    }

    /* access modifiers changed from: private */
    public void setBetaUserInputRuxEnrollment(BetaUserInputRuxEnrollmentPane$BetaUserInputRUXEnrollmentPane.Actions actions) {
        actions.getClass();
        this.output_ = actions;
        this.outputCase_ = 135;
    }

    /* access modifiers changed from: private */
    public void setBetaUserInputSuccessEnrollment(BetaUserInputSuccessEnrollmentPaneOuterClass$BetaUserInputSuccessEnrollmentPane.Actions actions) {
        actions.getClass();
        this.output_ = actions;
        this.outputCase_ = 137;
    }

    /* access modifiers changed from: private */
    public void setBetaUserInputWithSearcher(BetaUserInputWithSearcherPaneOuterClass$BetaUserInputWithSearcherPane.Actions actions) {
        actions.getClass();
        this.output_ = actions;
        this.outputCase_ = 126;
    }

    /* access modifiers changed from: private */
    public void setBetaWeb3Signature(BetaWeb3SignaturePaneOuterClass$BetaWeb3SignaturePane.Actions actions) {
        actions.getClass();
        this.output_ = actions;
        this.outputCase_ = 129;
    }

    /* access modifiers changed from: private */
    public void setBetaWeb3Wallet(BetaWeb3WalletPaneOuterClass$BetaWeb3WalletPane.Actions actions) {
        actions.getClass();
        this.output_ = actions;
        this.outputCase_ = 127;
    }

    /* access modifiers changed from: private */
    public void setButton(ButtonPaneOuterClass$ButtonPane.Actions actions) {
        actions.getClass();
        this.output_ = actions;
        this.outputCase_ = 105;
    }

    /* access modifiers changed from: private */
    public void setButtonList(ButtonListPaneOuterClass$ButtonListPane.Actions actions) {
        actions.getClass();
        this.output_ = actions;
        this.outputCase_ = 106;
    }

    /* access modifiers changed from: private */
    public void setButtonWithAccordion(ButtonWithAccordionPaneOuterClass$ButtonWithAccordionPane.Actions actions) {
        actions.getClass();
        this.output_ = actions;
        this.outputCase_ = 107;
    }

    /* access modifiers changed from: private */
    public void setButtonWithCards(ButtonWithCardsPaneOuterClass$ButtonWithCardsPane.Actions actions) {
        actions.getClass();
        this.output_ = actions;
        this.outputCase_ = 108;
    }

    /* access modifiers changed from: private */
    public void setButtonWithTable(ButtonWithTablePaneOuterClass$ButtonWithTablePane.Actions actions) {
        actions.getClass();
        this.output_ = actions;
        this.outputCase_ = 109;
    }

    /* access modifiers changed from: private */
    public void setButtonWithWebview(ButtonWithWebviewPaneOuterClass$ButtonWithWebviewPane.Actions actions) {
        actions.getClass();
        this.output_ = actions;
        this.outputCase_ = 110;
    }

    /* access modifiers changed from: private */
    public void setChallenge(ChallengePaneOuterClass$ChallengePane.Actions actions) {
        actions.getClass();
        this.output_ = actions;
        this.outputCase_ = 117;
    }

    /* access modifiers changed from: private */
    public void setConsent(ConsentPaneOuterClass$ConsentPane.Actions actions) {
        actions.getClass();
        this.output_ = actions;
        this.outputCase_ = 104;
    }

    /* access modifiers changed from: private */
    public void setCredentials(CredentialsPaneOuterClass$CredentialsPane.Actions actions) {
        actions.getClass();
        this.output_ = actions;
        this.outputCase_ = 103;
    }

    /* access modifiers changed from: private */
    public void setFlexible(FlexiblePaneOuterClass$FlexiblePane.Actions actions) {
        actions.getClass();
        this.output_ = actions;
        this.outputCase_ = 128;
    }

    /* access modifiers changed from: private */
    public void setGridSelection(GridSelectionPaneOuterClass$GridSelectionPane.Actions actions) {
        actions.getClass();
        this.output_ = actions;
        this.outputCase_ = 114;
    }

    /* access modifiers changed from: private */
    public void setHeadlessOAuth(HeadlessOAuthPaneOuterClass$HeadlessOAuthPane.Actions actions) {
        actions.getClass();
        this.output_ = actions;
        this.outputCase_ = 120;
    }

    /* access modifiers changed from: private */
    public void setLoading(LoadingPaneOuterClass$LoadingPane.Actions actions) {
        actions.getClass();
        this.output_ = actions;
        this.outputCase_ = 131;
    }

    /* access modifiers changed from: private */
    public void setOauth(OauthPane$OAuthPane.Actions actions) {
        actions.getClass();
        this.output_ = actions;
        this.outputCase_ = 115;
    }

    /* access modifiers changed from: private */
    public void setOrderedList(OrderedListPaneOuterClass$OrderedListPane.Actions actions) {
        actions.getClass();
        this.output_ = actions;
        this.outputCase_ = 116;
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
    public void setPaneRenderingId(String str) {
        str.getClass();
        this.paneRenderingId_ = str;
    }

    /* access modifiers changed from: private */
    public void setPaneRenderingIdBytes(ByteString byteString) {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.paneRenderingId_ = byteString.toStringUtf8();
    }

    /* access modifiers changed from: private */
    public void setQrCode(QrCodePane$QRCodePane.Actions actions) {
        actions.getClass();
        this.output_ = actions;
        this.outputCase_ = 125;
    }

    /* access modifiers changed from: private */
    public void setSearchAndSelect(SearchAndSelectPaneOuterClass$SearchAndSelectPane.Actions actions) {
        actions.getClass();
        this.output_ = actions;
        this.outputCase_ = 111;
    }

    /* access modifiers changed from: private */
    public void setSessionHandoff(SessionHandoffPaneOuterClass$SessionHandoffPane.Actions actions) {
        actions.getClass();
        this.output_ = actions;
        this.outputCase_ = 136;
    }

    /* access modifiers changed from: private */
    public void setSink(SinkPaneOuterClass$SinkPane.Actions actions) {
        actions.getClass();
        this.output_ = actions;
        this.outputCase_ = 102;
    }

    /* access modifiers changed from: private */
    public void setSource(SourcePaneOuterClass$SourcePane.Actions actions) {
        actions.getClass();
        this.output_ = actions;
        this.outputCase_ = 101;
    }

    /* access modifiers changed from: private */
    public void setUserInput(UserInputPaneOuterClass$UserInputPane.Actions actions) {
        actions.getClass();
        this.output_ = actions;
        this.outputCase_ = 112;
    }

    /* access modifiers changed from: private */
    public void setUserSelection(UserSelectionPaneOuterClass$UserSelectionPane.Actions actions) {
        actions.getClass();
        this.output_ = actions;
        this.outputCase_ = 113;
    }

    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (sa.f23268a[methodToInvoke.ordinal()]) {
            case 1:
                return new Pane$PaneOutput();
            case 2:
                return new a();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000)\u0001\u0000\u0001)\u0000\u0000\u0000\u0001Ȉ\u0002Ȉe<\u0000f<\u0000g<\u0000h<\u0000i<\u0000j<\u0000k<\u0000l<\u0000m<\u0000n<\u0000o<\u0000p<\u0000q<\u0000r<\u0000s<\u0000t<\u0000u<\u0000v<\u0000w<\u0000x<\u0000y<\u0000z<\u0000{<\u0000|<\u0000}<\u0000~<\u0000<\u0000<\u0000<\u0000<\u0000<\u0000<\u0000<\u0000<\u0000<\u0000<\u0000<\u0000<\u0000<\u0000", new Object[]{"output_", "outputCase_", "paneRenderingId_", "paneNodeId_", SourcePaneOuterClass$SourcePane.Actions.class, SinkPaneOuterClass$SinkPane.Actions.class, CredentialsPaneOuterClass$CredentialsPane.Actions.class, ConsentPaneOuterClass$ConsentPane.Actions.class, ButtonPaneOuterClass$ButtonPane.Actions.class, ButtonListPaneOuterClass$ButtonListPane.Actions.class, ButtonWithAccordionPaneOuterClass$ButtonWithAccordionPane.Actions.class, ButtonWithCardsPaneOuterClass$ButtonWithCardsPane.Actions.class, ButtonWithTablePaneOuterClass$ButtonWithTablePane.Actions.class, ButtonWithWebviewPaneOuterClass$ButtonWithWebviewPane.Actions.class, SearchAndSelectPaneOuterClass$SearchAndSelectPane.Actions.class, UserInputPaneOuterClass$UserInputPane.Actions.class, UserSelectionPaneOuterClass$UserSelectionPane.Actions.class, GridSelectionPaneOuterClass$GridSelectionPane.Actions.class, OauthPane$OAuthPane.Actions.class, OrderedListPaneOuterClass$OrderedListPane.Actions.class, ChallengePaneOuterClass$ChallengePane.Actions.class, BetaUploadPaneOuterClass$BetaUploadPane.Actions.class, BetaSwitchSearchAndSelectPaneOuterClass$BetaSwitchSearchAndSelectPane.Actions.class, HeadlessOAuthPaneOuterClass$HeadlessOAuthPane.Actions.class, BetaButtonWithMultiTablePaneOuterClass$BetaButtonWithMultiTablePane.Actions.class, BetaAssetsUserSelectionPaneOuterClass$BetaAssetsUserSelectionPane.Actions.class, BetaButtonWithTabularListPaneOuterClass$BetaButtonWithTabularListPane.Actions.class, BetaButtonWithAccountListPaneOuterClass$BetaButtonWithAccountListPane.Actions.class, QrCodePane$QRCodePane.Actions.class, BetaUserInputWithSearcherPaneOuterClass$BetaUserInputWithSearcherPane.Actions.class, BetaWeb3WalletPaneOuterClass$BetaWeb3WalletPane.Actions.class, FlexiblePaneOuterClass$FlexiblePane.Actions.class, BetaWeb3SignaturePaneOuterClass$BetaWeb3SignaturePane.Actions.class, BetaUnifiedConsentPaneOuterClass$BetaUnifiedConsentPane.Actions.class, LoadingPaneOuterClass$LoadingPane.Actions.class, BetaCardDetailsEntryPaneOuterClass$BetaCardDetailsEntryPane.Actions.class, BetaExternalExtractionPaneOuterClass$BetaExternalExtractionPane.Actions.class, BetaButtonWithMultiTableRowPaneOuterClass$BetaButtonWithMultiTableRowPane.Actions.class, BetaUserInputRuxEnrollmentPane$BetaUserInputRUXEnrollmentPane.Actions.class, SessionHandoffPaneOuterClass$SessionHandoffPane.Actions.class, BetaUserInputSuccessEnrollmentPaneOuterClass$BetaUserInputSuccessEnrollmentPane.Actions.class, BetaButtonSuccessEnrollmentPaneOuterClass$BetaButtonSuccessEnrollmentPane.Actions.class, BetaUserInputEnrollmentPaneOuterClass$BetaUserInputEnrollmentPane.Actions.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<Pane$PaneOutput> parser = PARSER;
                if (parser == null) {
                    synchronized (Pane$PaneOutput.class) {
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

    public BetaAssetsUserSelectionPaneOuterClass$BetaAssetsUserSelectionPane.Actions getBetaAssetsUserSelection() {
        if (this.outputCase_ == 122) {
            return (BetaAssetsUserSelectionPaneOuterClass$BetaAssetsUserSelectionPane.Actions) this.output_;
        }
        return BetaAssetsUserSelectionPaneOuterClass$BetaAssetsUserSelectionPane.Actions.getDefaultInstance();
    }

    public BetaButtonSuccessEnrollmentPaneOuterClass$BetaButtonSuccessEnrollmentPane.Actions getBetaButtonSuccessEnrollment() {
        if (this.outputCase_ == 138) {
            return (BetaButtonSuccessEnrollmentPaneOuterClass$BetaButtonSuccessEnrollmentPane.Actions) this.output_;
        }
        return BetaButtonSuccessEnrollmentPaneOuterClass$BetaButtonSuccessEnrollmentPane.Actions.getDefaultInstance();
    }

    public BetaButtonWithAccountListPaneOuterClass$BetaButtonWithAccountListPane.Actions getBetaButtonWithAccountList() {
        if (this.outputCase_ == 124) {
            return (BetaButtonWithAccountListPaneOuterClass$BetaButtonWithAccountListPane.Actions) this.output_;
        }
        return BetaButtonWithAccountListPaneOuterClass$BetaButtonWithAccountListPane.Actions.getDefaultInstance();
    }

    public BetaButtonWithMultiTablePaneOuterClass$BetaButtonWithMultiTablePane.Actions getBetaButtonWithMultiTable() {
        if (this.outputCase_ == 121) {
            return (BetaButtonWithMultiTablePaneOuterClass$BetaButtonWithMultiTablePane.Actions) this.output_;
        }
        return BetaButtonWithMultiTablePaneOuterClass$BetaButtonWithMultiTablePane.Actions.getDefaultInstance();
    }

    public BetaButtonWithMultiTableRowPaneOuterClass$BetaButtonWithMultiTableRowPane.Actions getBetaButtonWithMultiTableRow() {
        if (this.outputCase_ == 134) {
            return (BetaButtonWithMultiTableRowPaneOuterClass$BetaButtonWithMultiTableRowPane.Actions) this.output_;
        }
        return BetaButtonWithMultiTableRowPaneOuterClass$BetaButtonWithMultiTableRowPane.Actions.getDefaultInstance();
    }

    public BetaButtonWithTabularListPaneOuterClass$BetaButtonWithTabularListPane.Actions getBetaButtonWithTabularList() {
        if (this.outputCase_ == 123) {
            return (BetaButtonWithTabularListPaneOuterClass$BetaButtonWithTabularListPane.Actions) this.output_;
        }
        return BetaButtonWithTabularListPaneOuterClass$BetaButtonWithTabularListPane.Actions.getDefaultInstance();
    }

    public BetaCardDetailsEntryPaneOuterClass$BetaCardDetailsEntryPane.Actions getBetaCardDetailsEntry() {
        if (this.outputCase_ == 132) {
            return (BetaCardDetailsEntryPaneOuterClass$BetaCardDetailsEntryPane.Actions) this.output_;
        }
        return BetaCardDetailsEntryPaneOuterClass$BetaCardDetailsEntryPane.Actions.getDefaultInstance();
    }

    public BetaExternalExtractionPaneOuterClass$BetaExternalExtractionPane.Actions getBetaExternalExtraction() {
        if (this.outputCase_ == 133) {
            return (BetaExternalExtractionPaneOuterClass$BetaExternalExtractionPane.Actions) this.output_;
        }
        return BetaExternalExtractionPaneOuterClass$BetaExternalExtractionPane.Actions.getDefaultInstance();
    }

    public BetaSwitchSearchAndSelectPaneOuterClass$BetaSwitchSearchAndSelectPane.Actions getBetaSwitchSearchAndSelect() {
        if (this.outputCase_ == 119) {
            return (BetaSwitchSearchAndSelectPaneOuterClass$BetaSwitchSearchAndSelectPane.Actions) this.output_;
        }
        return BetaSwitchSearchAndSelectPaneOuterClass$BetaSwitchSearchAndSelectPane.Actions.getDefaultInstance();
    }

    public BetaUnifiedConsentPaneOuterClass$BetaUnifiedConsentPane.Actions getBetaUnifiedConsent() {
        if (this.outputCase_ == 130) {
            return (BetaUnifiedConsentPaneOuterClass$BetaUnifiedConsentPane.Actions) this.output_;
        }
        return BetaUnifiedConsentPaneOuterClass$BetaUnifiedConsentPane.Actions.getDefaultInstance();
    }

    public BetaUploadPaneOuterClass$BetaUploadPane.Actions getBetaUpload() {
        if (this.outputCase_ == 118) {
            return (BetaUploadPaneOuterClass$BetaUploadPane.Actions) this.output_;
        }
        return BetaUploadPaneOuterClass$BetaUploadPane.Actions.getDefaultInstance();
    }

    public BetaUserInputEnrollmentPaneOuterClass$BetaUserInputEnrollmentPane.Actions getBetaUserInputEnrollment() {
        if (this.outputCase_ == 139) {
            return (BetaUserInputEnrollmentPaneOuterClass$BetaUserInputEnrollmentPane.Actions) this.output_;
        }
        return BetaUserInputEnrollmentPaneOuterClass$BetaUserInputEnrollmentPane.Actions.getDefaultInstance();
    }

    public BetaUserInputRuxEnrollmentPane$BetaUserInputRUXEnrollmentPane.Actions getBetaUserInputRuxEnrollment() {
        if (this.outputCase_ == 135) {
            return (BetaUserInputRuxEnrollmentPane$BetaUserInputRUXEnrollmentPane.Actions) this.output_;
        }
        return BetaUserInputRuxEnrollmentPane$BetaUserInputRUXEnrollmentPane.Actions.getDefaultInstance();
    }

    public BetaUserInputSuccessEnrollmentPaneOuterClass$BetaUserInputSuccessEnrollmentPane.Actions getBetaUserInputSuccessEnrollment() {
        if (this.outputCase_ == 137) {
            return (BetaUserInputSuccessEnrollmentPaneOuterClass$BetaUserInputSuccessEnrollmentPane.Actions) this.output_;
        }
        return BetaUserInputSuccessEnrollmentPaneOuterClass$BetaUserInputSuccessEnrollmentPane.Actions.getDefaultInstance();
    }

    public BetaUserInputWithSearcherPaneOuterClass$BetaUserInputWithSearcherPane.Actions getBetaUserInputWithSearcher() {
        if (this.outputCase_ == 126) {
            return (BetaUserInputWithSearcherPaneOuterClass$BetaUserInputWithSearcherPane.Actions) this.output_;
        }
        return BetaUserInputWithSearcherPaneOuterClass$BetaUserInputWithSearcherPane.Actions.getDefaultInstance();
    }

    public BetaWeb3SignaturePaneOuterClass$BetaWeb3SignaturePane.Actions getBetaWeb3Signature() {
        if (this.outputCase_ == 129) {
            return (BetaWeb3SignaturePaneOuterClass$BetaWeb3SignaturePane.Actions) this.output_;
        }
        return BetaWeb3SignaturePaneOuterClass$BetaWeb3SignaturePane.Actions.getDefaultInstance();
    }

    public BetaWeb3WalletPaneOuterClass$BetaWeb3WalletPane.Actions getBetaWeb3Wallet() {
        if (this.outputCase_ == 127) {
            return (BetaWeb3WalletPaneOuterClass$BetaWeb3WalletPane.Actions) this.output_;
        }
        return BetaWeb3WalletPaneOuterClass$BetaWeb3WalletPane.Actions.getDefaultInstance();
    }

    public ButtonPaneOuterClass$ButtonPane.Actions getButton() {
        if (this.outputCase_ == 105) {
            return (ButtonPaneOuterClass$ButtonPane.Actions) this.output_;
        }
        return ButtonPaneOuterClass$ButtonPane.Actions.getDefaultInstance();
    }

    public ButtonListPaneOuterClass$ButtonListPane.Actions getButtonList() {
        if (this.outputCase_ == 106) {
            return (ButtonListPaneOuterClass$ButtonListPane.Actions) this.output_;
        }
        return ButtonListPaneOuterClass$ButtonListPane.Actions.getDefaultInstance();
    }

    public ButtonWithAccordionPaneOuterClass$ButtonWithAccordionPane.Actions getButtonWithAccordion() {
        if (this.outputCase_ == 107) {
            return (ButtonWithAccordionPaneOuterClass$ButtonWithAccordionPane.Actions) this.output_;
        }
        return ButtonWithAccordionPaneOuterClass$ButtonWithAccordionPane.Actions.getDefaultInstance();
    }

    public ButtonWithCardsPaneOuterClass$ButtonWithCardsPane.Actions getButtonWithCards() {
        if (this.outputCase_ == 108) {
            return (ButtonWithCardsPaneOuterClass$ButtonWithCardsPane.Actions) this.output_;
        }
        return ButtonWithCardsPaneOuterClass$ButtonWithCardsPane.Actions.getDefaultInstance();
    }

    public ButtonWithTablePaneOuterClass$ButtonWithTablePane.Actions getButtonWithTable() {
        if (this.outputCase_ == 109) {
            return (ButtonWithTablePaneOuterClass$ButtonWithTablePane.Actions) this.output_;
        }
        return ButtonWithTablePaneOuterClass$ButtonWithTablePane.Actions.getDefaultInstance();
    }

    public ButtonWithWebviewPaneOuterClass$ButtonWithWebviewPane.Actions getButtonWithWebview() {
        if (this.outputCase_ == 110) {
            return (ButtonWithWebviewPaneOuterClass$ButtonWithWebviewPane.Actions) this.output_;
        }
        return ButtonWithWebviewPaneOuterClass$ButtonWithWebviewPane.Actions.getDefaultInstance();
    }

    public ChallengePaneOuterClass$ChallengePane.Actions getChallenge() {
        if (this.outputCase_ == 117) {
            return (ChallengePaneOuterClass$ChallengePane.Actions) this.output_;
        }
        return ChallengePaneOuterClass$ChallengePane.Actions.getDefaultInstance();
    }

    public ConsentPaneOuterClass$ConsentPane.Actions getConsent() {
        if (this.outputCase_ == 104) {
            return (ConsentPaneOuterClass$ConsentPane.Actions) this.output_;
        }
        return ConsentPaneOuterClass$ConsentPane.Actions.getDefaultInstance();
    }

    public CredentialsPaneOuterClass$CredentialsPane.Actions getCredentials() {
        if (this.outputCase_ == 103) {
            return (CredentialsPaneOuterClass$CredentialsPane.Actions) this.output_;
        }
        return CredentialsPaneOuterClass$CredentialsPane.Actions.getDefaultInstance();
    }

    public FlexiblePaneOuterClass$FlexiblePane.Actions getFlexible() {
        if (this.outputCase_ == 128) {
            return (FlexiblePaneOuterClass$FlexiblePane.Actions) this.output_;
        }
        return FlexiblePaneOuterClass$FlexiblePane.Actions.getDefaultInstance();
    }

    public GridSelectionPaneOuterClass$GridSelectionPane.Actions getGridSelection() {
        if (this.outputCase_ == 114) {
            return (GridSelectionPaneOuterClass$GridSelectionPane.Actions) this.output_;
        }
        return GridSelectionPaneOuterClass$GridSelectionPane.Actions.getDefaultInstance();
    }

    public HeadlessOAuthPaneOuterClass$HeadlessOAuthPane.Actions getHeadlessOAuth() {
        if (this.outputCase_ == 120) {
            return (HeadlessOAuthPaneOuterClass$HeadlessOAuthPane.Actions) this.output_;
        }
        return HeadlessOAuthPaneOuterClass$HeadlessOAuthPane.Actions.getDefaultInstance();
    }

    public LoadingPaneOuterClass$LoadingPane.Actions getLoading() {
        if (this.outputCase_ == 131) {
            return (LoadingPaneOuterClass$LoadingPane.Actions) this.output_;
        }
        return LoadingPaneOuterClass$LoadingPane.Actions.getDefaultInstance();
    }

    public OauthPane$OAuthPane.Actions getOauth() {
        if (this.outputCase_ == 115) {
            return (OauthPane$OAuthPane.Actions) this.output_;
        }
        return OauthPane$OAuthPane.Actions.getDefaultInstance();
    }

    public OrderedListPaneOuterClass$OrderedListPane.Actions getOrderedList() {
        if (this.outputCase_ == 116) {
            return (OrderedListPaneOuterClass$OrderedListPane.Actions) this.output_;
        }
        return OrderedListPaneOuterClass$OrderedListPane.Actions.getDefaultInstance();
    }

    public b getOutputCase() {
        return b.forNumber(this.outputCase_);
    }

    public String getPaneNodeId() {
        return this.paneNodeId_;
    }

    public ByteString getPaneNodeIdBytes() {
        return ByteString.copyFromUtf8(this.paneNodeId_);
    }

    public String getPaneRenderingId() {
        return this.paneRenderingId_;
    }

    public ByteString getPaneRenderingIdBytes() {
        return ByteString.copyFromUtf8(this.paneRenderingId_);
    }

    public QrCodePane$QRCodePane.Actions getQrCode() {
        if (this.outputCase_ == 125) {
            return (QrCodePane$QRCodePane.Actions) this.output_;
        }
        return QrCodePane$QRCodePane.Actions.getDefaultInstance();
    }

    public SearchAndSelectPaneOuterClass$SearchAndSelectPane.Actions getSearchAndSelect() {
        if (this.outputCase_ == 111) {
            return (SearchAndSelectPaneOuterClass$SearchAndSelectPane.Actions) this.output_;
        }
        return SearchAndSelectPaneOuterClass$SearchAndSelectPane.Actions.getDefaultInstance();
    }

    public SessionHandoffPaneOuterClass$SessionHandoffPane.Actions getSessionHandoff() {
        if (this.outputCase_ == 136) {
            return (SessionHandoffPaneOuterClass$SessionHandoffPane.Actions) this.output_;
        }
        return SessionHandoffPaneOuterClass$SessionHandoffPane.Actions.getDefaultInstance();
    }

    public SinkPaneOuterClass$SinkPane.Actions getSink() {
        if (this.outputCase_ == 102) {
            return (SinkPaneOuterClass$SinkPane.Actions) this.output_;
        }
        return SinkPaneOuterClass$SinkPane.Actions.getDefaultInstance();
    }

    public SourcePaneOuterClass$SourcePane.Actions getSource() {
        if (this.outputCase_ == 101) {
            return (SourcePaneOuterClass$SourcePane.Actions) this.output_;
        }
        return SourcePaneOuterClass$SourcePane.Actions.getDefaultInstance();
    }

    public UserInputPaneOuterClass$UserInputPane.Actions getUserInput() {
        if (this.outputCase_ == 112) {
            return (UserInputPaneOuterClass$UserInputPane.Actions) this.output_;
        }
        return UserInputPaneOuterClass$UserInputPane.Actions.getDefaultInstance();
    }

    public UserSelectionPaneOuterClass$UserSelectionPane.Actions getUserSelection() {
        if (this.outputCase_ == 113) {
            return (UserSelectionPaneOuterClass$UserSelectionPane.Actions) this.output_;
        }
        return UserSelectionPaneOuterClass$UserSelectionPane.Actions.getDefaultInstance();
    }

    public boolean hasBetaAssetsUserSelection() {
        return this.outputCase_ == 122;
    }

    public boolean hasBetaButtonSuccessEnrollment() {
        return this.outputCase_ == 138;
    }

    public boolean hasBetaButtonWithAccountList() {
        return this.outputCase_ == 124;
    }

    public boolean hasBetaButtonWithMultiTable() {
        return this.outputCase_ == 121;
    }

    public boolean hasBetaButtonWithMultiTableRow() {
        return this.outputCase_ == 134;
    }

    public boolean hasBetaButtonWithTabularList() {
        return this.outputCase_ == 123;
    }

    public boolean hasBetaCardDetailsEntry() {
        return this.outputCase_ == 132;
    }

    public boolean hasBetaExternalExtraction() {
        return this.outputCase_ == 133;
    }

    public boolean hasBetaSwitchSearchAndSelect() {
        return this.outputCase_ == 119;
    }

    public boolean hasBetaUnifiedConsent() {
        return this.outputCase_ == 130;
    }

    public boolean hasBetaUpload() {
        return this.outputCase_ == 118;
    }

    public boolean hasBetaUserInputEnrollment() {
        return this.outputCase_ == 139;
    }

    public boolean hasBetaUserInputRuxEnrollment() {
        return this.outputCase_ == 135;
    }

    public boolean hasBetaUserInputSuccessEnrollment() {
        return this.outputCase_ == 137;
    }

    public boolean hasBetaUserInputWithSearcher() {
        return this.outputCase_ == 126;
    }

    public boolean hasBetaWeb3Signature() {
        return this.outputCase_ == 129;
    }

    public boolean hasBetaWeb3Wallet() {
        return this.outputCase_ == 127;
    }

    public boolean hasButton() {
        return this.outputCase_ == 105;
    }

    public boolean hasButtonList() {
        return this.outputCase_ == 106;
    }

    public boolean hasButtonWithAccordion() {
        return this.outputCase_ == 107;
    }

    public boolean hasButtonWithCards() {
        return this.outputCase_ == 108;
    }

    public boolean hasButtonWithTable() {
        return this.outputCase_ == 109;
    }

    public boolean hasButtonWithWebview() {
        return this.outputCase_ == 110;
    }

    public boolean hasChallenge() {
        return this.outputCase_ == 117;
    }

    public boolean hasConsent() {
        return this.outputCase_ == 104;
    }

    public boolean hasCredentials() {
        return this.outputCase_ == 103;
    }

    public boolean hasFlexible() {
        return this.outputCase_ == 128;
    }

    public boolean hasGridSelection() {
        return this.outputCase_ == 114;
    }

    public boolean hasHeadlessOAuth() {
        return this.outputCase_ == 120;
    }

    public boolean hasLoading() {
        return this.outputCase_ == 131;
    }

    public boolean hasOauth() {
        return this.outputCase_ == 115;
    }

    public boolean hasOrderedList() {
        return this.outputCase_ == 116;
    }

    public boolean hasQrCode() {
        return this.outputCase_ == 125;
    }

    public boolean hasSearchAndSelect() {
        return this.outputCase_ == 111;
    }

    public boolean hasSessionHandoff() {
        return this.outputCase_ == 136;
    }

    public boolean hasSink() {
        return this.outputCase_ == 102;
    }

    public boolean hasSource() {
        return this.outputCase_ == 101;
    }

    public boolean hasUserInput() {
        return this.outputCase_ == 112;
    }

    public boolean hasUserSelection() {
        return this.outputCase_ == 113;
    }

    public static final class a extends GeneratedMessageLite.Builder<Pane$PaneOutput, a> implements e {
        public a() {
            super(Pane$PaneOutput.DEFAULT_INSTANCE);
        }

        public a a(String str) {
            copyOnWrite();
            ((Pane$PaneOutput) this.instance).setPaneNodeId(str);
            return this;
        }

        public a b(String str) {
            copyOnWrite();
            ((Pane$PaneOutput) this.instance).setPaneRenderingId(str);
            return this;
        }

        public a a(CredentialsPaneOuterClass$CredentialsPane.Actions.b bVar) {
            copyOnWrite();
            ((Pane$PaneOutput) this.instance).setCredentials((CredentialsPaneOuterClass$CredentialsPane.Actions) bVar.build());
            return this;
        }

        public a a(ConsentPaneOuterClass$ConsentPane.Actions actions) {
            copyOnWrite();
            ((Pane$PaneOutput) this.instance).setConsent(actions);
            return this;
        }

        public a a(ConsentPaneOuterClass$ConsentPane.Actions.b bVar) {
            copyOnWrite();
            ((Pane$PaneOutput) this.instance).setConsent((ConsentPaneOuterClass$ConsentPane.Actions) bVar.build());
            return this;
        }

        public a a(ButtonPaneOuterClass$ButtonPane.Actions.b bVar) {
            copyOnWrite();
            ((Pane$PaneOutput) this.instance).setButton((ButtonPaneOuterClass$ButtonPane.Actions) bVar.build());
            return this;
        }

        public a a(ButtonListPaneOuterClass$ButtonListPane.Actions.b bVar) {
            copyOnWrite();
            ((Pane$PaneOutput) this.instance).setButtonList((ButtonListPaneOuterClass$ButtonListPane.Actions) bVar.build());
            return this;
        }

        public a a(ButtonWithAccordionPaneOuterClass$ButtonWithAccordionPane.Actions.b bVar) {
            copyOnWrite();
            ((Pane$PaneOutput) this.instance).setButtonWithAccordion((ButtonWithAccordionPaneOuterClass$ButtonWithAccordionPane.Actions) bVar.build());
            return this;
        }

        public a a(ButtonWithCardsPaneOuterClass$ButtonWithCardsPane.Actions.b bVar) {
            copyOnWrite();
            ((Pane$PaneOutput) this.instance).setButtonWithCards((ButtonWithCardsPaneOuterClass$ButtonWithCardsPane.Actions) bVar.build());
            return this;
        }

        public a a(ButtonWithTablePaneOuterClass$ButtonWithTablePane.Actions.b bVar) {
            copyOnWrite();
            ((Pane$PaneOutput) this.instance).setButtonWithTable((ButtonWithTablePaneOuterClass$ButtonWithTablePane.Actions) bVar.build());
            return this;
        }

        public a a(ButtonWithWebviewPaneOuterClass$ButtonWithWebviewPane.Actions.b bVar) {
            copyOnWrite();
            ((Pane$PaneOutput) this.instance).setButtonWithWebview((ButtonWithWebviewPaneOuterClass$ButtonWithWebviewPane.Actions) bVar.build());
            return this;
        }

        public a a(SearchAndSelectPaneOuterClass$SearchAndSelectPane.Actions.b bVar) {
            copyOnWrite();
            ((Pane$PaneOutput) this.instance).setSearchAndSelect((SearchAndSelectPaneOuterClass$SearchAndSelectPane.Actions) bVar.build());
            return this;
        }

        public a a(UserInputPaneOuterClass$UserInputPane.Actions.b bVar) {
            copyOnWrite();
            ((Pane$PaneOutput) this.instance).setUserInput((UserInputPaneOuterClass$UserInputPane.Actions) bVar.build());
            return this;
        }

        public a a(UserSelectionPaneOuterClass$UserSelectionPane.Actions.b bVar) {
            copyOnWrite();
            ((Pane$PaneOutput) this.instance).setUserSelection((UserSelectionPaneOuterClass$UserSelectionPane.Actions) bVar.build());
            return this;
        }

        public a a(GridSelectionPaneOuterClass$GridSelectionPane.Actions.b bVar) {
            copyOnWrite();
            ((Pane$PaneOutput) this.instance).setGridSelection((GridSelectionPaneOuterClass$GridSelectionPane.Actions) bVar.build());
            return this;
        }

        public a a(OauthPane$OAuthPane.Actions.b bVar) {
            copyOnWrite();
            ((Pane$PaneOutput) this.instance).setOauth((OauthPane$OAuthPane.Actions) bVar.build());
            return this;
        }

        public a a(OrderedListPaneOuterClass$OrderedListPane.Actions.b bVar) {
            copyOnWrite();
            ((Pane$PaneOutput) this.instance).setOrderedList((OrderedListPaneOuterClass$OrderedListPane.Actions) bVar.build());
            return this;
        }

        public a a(ChallengePaneOuterClass$ChallengePane.Actions.b bVar) {
            copyOnWrite();
            ((Pane$PaneOutput) this.instance).setChallenge((ChallengePaneOuterClass$ChallengePane.Actions) bVar.build());
            return this;
        }

        public a a(HeadlessOAuthPaneOuterClass$HeadlessOAuthPane.Actions.b bVar) {
            copyOnWrite();
            ((Pane$PaneOutput) this.instance).setHeadlessOAuth((HeadlessOAuthPaneOuterClass$HeadlessOAuthPane.Actions) bVar.build());
            return this;
        }

        public a a(QrCodePane$QRCodePane.Actions.b bVar) {
            copyOnWrite();
            ((Pane$PaneOutput) this.instance).setQrCode((QrCodePane$QRCodePane.Actions) bVar.build());
            return this;
        }
    }

    public static a newBuilder(Pane$PaneOutput pane$PaneOutput) {
        return (a) DEFAULT_INSTANCE.createBuilder(pane$PaneOutput);
    }

    public static Pane$PaneOutput parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (Pane$PaneOutput) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static Pane$PaneOutput parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return (Pane$PaneOutput) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static Pane$PaneOutput parseFrom(ByteString byteString) {
        return (Pane$PaneOutput) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static Pane$PaneOutput parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return (Pane$PaneOutput) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static Pane$PaneOutput parseFrom(byte[] bArr) {
        return (Pane$PaneOutput) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static Pane$PaneOutput parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
        return (Pane$PaneOutput) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static Pane$PaneOutput parseFrom(InputStream inputStream) {
        return (Pane$PaneOutput) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Pane$PaneOutput parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (Pane$PaneOutput) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static Pane$PaneOutput parseFrom(CodedInputStream codedInputStream) {
        return (Pane$PaneOutput) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static Pane$PaneOutput parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (Pane$PaneOutput) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
