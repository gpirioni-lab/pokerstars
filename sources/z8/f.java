package z8;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b@\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-j\u0002\b.j\u0002\b/j\u0002\b0j\u0002\b1j\u0002\b2j\u0002\b3j\u0002\b4j\u0002\b5j\u0002\b6j\u0002\b7j\u0002\b8j\u0002\b9j\u0002\b:j\u0002\b;j\u0002\b<j\u0002\b=j\u0002\b>j\u0002\b?j\u0002\b@j\u0002\bA¨\u0006B"}, d2 = {"Lz8/f;", "", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "NOT_TRACKING", "INIT_SDK", "SHOW_CONV", "SHOW_CONV_BG_FG", "ENABLE_OFFLINE_MESSAGING", "RECONNECT_AFTER_TOKEN_EXPIRED", "RECONNECT_AFTER_NETWORK_STATUS_CHANGED", "VALIDATE_TOKEN", "AUTHENTICATION_ANONYMOUS_FLOW", "AUTHENTICATION_AUTHED_FLOW", "AUTHENTICATION_NON_AUTHED_FLOW", "AUTHENTICATION_SIGNUP_FLOW", "AUTHENTICATION_STEP_UP_FLOW", "AUTHENTICATION_CODE_PKCE_FLOW", "HTTP_REQUEST", "PERFORM_AUTH_WITH_BODY_REQ", "PERFORM_AUTH_WITHOUT_BODY_REQ", "GET_JWKS_KEY_REQ", "TRACE_REQ", "INCA_CONV_LIST_REQ", "INCA_HANDLE_CONV_LIST_RES", "INCA_GET_CONV_MESSAGES_REQ", "INCA_HANDLE_CONV_MESSAGES_RES", "PUSHER_REGISTER_REQ", "PUSHER_READ_ACK_REQ", "PUSHER_CLEAR_BADGE_COUNT_REQ", "PUSHER_IS_REGISTER_REQ", "PUSHER_UNREGISTER_REQ", "PUSHER_UNREAD_MSG_COUNT_REQ", "PUSHER_UNREAD_MSG_COUNT_REQ_V2", "UMS_GET_CLOCK_REQ", "UMS_GET_USER_PROFILE_REQ", "UMS_REQUEST_CONV_REQ", "UMS_UNREAD_MSG_REQ", "UMS_GET_CONV_LIST", "UMS_GET_CONV_MESSAGES", "UMS_OPEN_SOCKET", "UMS_OPEN_EXISTING_SOCKET", "SHARK_SEND_SDE_REQ", "SHARK_GET_ENGAGEMENT_REQ", "ACCDN_SETTINGS_REQ", "ACCDN_CONNECTORS_REQ", "ACCDN_ENGAGEMENT_REQ", "ACCDN_USER_DETAILS_REQ", "LPCDN_SETTINGS_REQ", "CSDS_DOMAINS_REQ", "LP_TAG_REQ", "DOWNLOAD_FILE_REQ", "UPLOAD_FILE_REQ", "GENERATE_FILE_SHARING_DOWNLOAD_URL_REQ", "GENERATE_AUDIO", "GENERATE_FILE", "GENERATE_PHOTO", "LOGOUT", "CLEAR_HISTORY", "MASKING_LOCAL_MESSAGES_FROM_INCA", "CSDS_DOMAINS_CHANGED", "infra_release"}, k = 1, mv = {1, 6, 0})
public enum f {
    NOT_TRACKING("notTracking"),
    INIT_SDK("initializeSdk"),
    SHOW_CONV("showConversation"),
    SHOW_CONV_BG_FG("showConversationBackgroundToForeground"),
    ENABLE_OFFLINE_MESSAGING("enableOfflineMessagingForConsumer"),
    RECONNECT_AFTER_TOKEN_EXPIRED("reconnectAfterTokenExpired"),
    RECONNECT_AFTER_NETWORK_STATUS_CHANGED("reconnectAfterNetworkStatusChanged"),
    VALIDATE_TOKEN("validateToken"),
    AUTHENTICATION_ANONYMOUS_FLOW("authenticationAnonymousFlow"),
    AUTHENTICATION_AUTHED_FLOW("authenticationAuthenticatedFlow"),
    AUTHENTICATION_NON_AUTHED_FLOW("authenticationNonAuthFlow"),
    AUTHENTICATION_SIGNUP_FLOW("authenticationSignUpFlow"),
    AUTHENTICATION_STEP_UP_FLOW("authenticationStepUpFlow"),
    AUTHENTICATION_CODE_PKCE_FLOW("authenticationCodePKCEFlow"),
    HTTP_REQUEST("httpRequest"),
    PERFORM_AUTH_WITH_BODY_REQ("performAuthWithBodyRequest"),
    PERFORM_AUTH_WITHOUT_BODY_REQ("performAuthWithoutBodyRequest"),
    GET_JWKS_KEY_REQ("getJWKSKeyRequest"),
    TRACE_REQ("traceRequest"),
    INCA_CONV_LIST_REQ("INCAConversationListRequest"),
    INCA_HANDLE_CONV_LIST_RES("INCAHandleConversationListResponse"),
    INCA_GET_CONV_MESSAGES_REQ("INCAGetConversationMessagesRequest"),
    INCA_HANDLE_CONV_MESSAGES_RES("INCAHandleConversationMessagesResponse"),
    PUSHER_REGISTER_REQ("pusherRegisterRequest"),
    PUSHER_READ_ACK_REQ("pusherReadAcknowledgementRequest"),
    PUSHER_CLEAR_BADGE_COUNT_REQ("pusherClearBadgeCountRequest"),
    PUSHER_IS_REGISTER_REQ("pusherIsRegisteredRequest"),
    PUSHER_UNREGISTER_REQ("pusherUnregisterRequest"),
    PUSHER_UNREAD_MSG_COUNT_REQ("pusherUnreadMessageCountRequest"),
    PUSHER_UNREAD_MSG_COUNT_REQ_V2("pusherUnreadMessageCountRequestV2"),
    UMS_GET_CLOCK_REQ("UMSGetClockRequest"),
    UMS_GET_USER_PROFILE_REQ("UMSGetUserProfileRequest"),
    UMS_REQUEST_CONV_REQ("UMSRequestConversationRequest"),
    UMS_UNREAD_MSG_REQ("UMSUnreadMessageCountRequest"),
    UMS_GET_CONV_LIST("UMSGetConversationList"),
    UMS_GET_CONV_MESSAGES("UMSGetConversationMessages"),
    UMS_OPEN_SOCKET("UMSOpenSocket"),
    UMS_OPEN_EXISTING_SOCKET("UMSOpenExistingSocket"),
    SHARK_SEND_SDE_REQ("sharkSendSDERequest"),
    SHARK_GET_ENGAGEMENT_REQ("sharkGetEngagementRequest"),
    ACCDN_SETTINGS_REQ("ACCDNSettingsRequest"),
    ACCDN_CONNECTORS_REQ("ACCDNConnectorsRequest"),
    ACCDN_ENGAGEMENT_REQ("ACCDNEngagementRequest"),
    ACCDN_USER_DETAILS_REQ("ACCDNUserDetailsRequest"),
    LPCDN_SETTINGS_REQ("LPCDNSettingsRequest"),
    CSDS_DOMAINS_REQ("CSDSDomainsRequest"),
    LP_TAG_REQ("LPTagRequest"),
    DOWNLOAD_FILE_REQ("downloadFileRequest"),
    UPLOAD_FILE_REQ("uploadFileRequest"),
    GENERATE_FILE_SHARING_DOWNLOAD_URL_REQ("generateFileSharingDownloadURLRequest"),
    GENERATE_AUDIO("generateAudio"),
    GENERATE_FILE("generateFile"),
    GENERATE_PHOTO("generatePhoto"),
    LOGOUT("logout"),
    CLEAR_HISTORY("clearHistory"),
    MASKING_LOCAL_MESSAGES_FROM_INCA("maskingUpdateLocalMessagesFromINCA"),
    CSDS_DOMAINS_CHANGED("CSDSDomainsChanged");
    
    @NotNull
    private final String value;

    private f(String str) {
        this.value = str;
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }
}
