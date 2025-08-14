package h7;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b+\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,¨\u0006-"}, d2 = {"Lh7/d;", "", "", "apiName", "Ljava/lang/String;", "getApiName", "()Ljava/lang/String;", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "INITIALIZE", "SHOW_CONVERSATION_LP_CONTROL", "SHOW_CONVERSATION_HOST_CONTROL", "REGISTER_PUSHER", "GET_UNREAD_MESSAGES_COUNT", "HANDLE_PUSH", "RECONNECT", "LOGOUT", "CHECK_ACTIVE_CONVERSATION", "CHECK_CONVERSATION_MARKED_URGENT", "CHECK_AGENT_ID", "MARK_CONVERSATION_URGENT", "MARK_CONVERSATION_NORMAL", "RESOLVE_CONVERSATION", "SET_USER_PROFILE", "CLEAR_HISTORY", "SHUTDOWN", "SET_IMAGE_SERVICE_PENDING_INTENT", "SET_PUSH_NOTIFICATIOM_TAPPED", "IS_DEBUGGABLE", "SET_IMAGE_SERVICE_DOWNLOAD_NOTIFICATION_BUILDER", "SET_IMAGE_SERVICE_UPLOPAD_NOTIFICATION_BUILDER", "SET_LOG_LEVEL", "GET_LOG_LEVEL", "GET_LOG_SNAPSHOT", "GET_LOG_SNAPSHOT_STRING", "GET_LOG_SNAPSHOT_BLOCK", "LOGGING_CLEAR_HISTORY", "SET_DATA_MASKING", "IS_PUSHER_REGISTERED", "UNREGISTER_PUSHER", "HIDE_CONVERSATION", "UPDATE_TOKEN_IN_BACKGROUND", "REMOVE_CALLBACK", "GET_SDK_VERSION", "SET_CALLBACK", "infra_release"}, k = 1, mv = {1, 6, 0})
public enum d {
    INITIALIZE("lpf_initialize"),
    SHOW_CONVERSATION_LP_CONTROL("lpf_show_conversation_lp_control"),
    SHOW_CONVERSATION_HOST_CONTROL("lpf_show_conversation_host_control"),
    REGISTER_PUSHER("lpf_register_pusher"),
    GET_UNREAD_MESSAGES_COUNT("lpf_get_unread_message_count"),
    HANDLE_PUSH("lpf_handle_push"),
    RECONNECT("lpf_reconnect"),
    LOGOUT("lpf_logout"),
    CHECK_ACTIVE_CONVERSATION("lpf_has_active_conversation"),
    CHECK_CONVERSATION_MARKED_URGENT("lpf_has_urgent_conversation"),
    CHECK_AGENT_ID("lpf_get_agent_profile"),
    MARK_CONVERSATION_URGENT("lpf_set_conversation_priority_urgent"),
    MARK_CONVERSATION_NORMAL("lpf_set_conversation_priority_normal"),
    RESOLVE_CONVERSATION("lpf_set_conversation_resolved"),
    SET_USER_PROFILE("lpf_set_user_profile"),
    CLEAR_HISTORY("lpf_clear_history"),
    SHUTDOWN("lpf_shutdown"),
    SET_IMAGE_SERVICE_PENDING_INTENT("lpf_set_img_svc_intent"),
    SET_PUSH_NOTIFICATIOM_TAPPED("lpf_set_push_notif_tapped"),
    IS_DEBUGGABLE("lpf_is_debuggable"),
    SET_IMAGE_SERVICE_DOWNLOAD_NOTIFICATION_BUILDER("lpf_set_img_svc_download_notif_builder"),
    SET_IMAGE_SERVICE_UPLOPAD_NOTIFICATION_BUILDER("lpf_set_img_svc_upload_notif_builder"),
    SET_LOG_LEVEL("lpf_set_log_level"),
    GET_LOG_LEVEL("lpf_get_log_dump"),
    GET_LOG_SNAPSHOT("lpf_get_log_snapshot"),
    GET_LOG_SNAPSHOT_STRING("lpf_get_log_snapshot_strings"),
    GET_LOG_SNAPSHOT_BLOCK("lpf_get_log_snapshot_block"),
    LOGGING_CLEAR_HISTORY("lpf_logging_clear_history"),
    SET_DATA_MASKING("lpf_set_data_masking"),
    IS_PUSHER_REGISTERED("lpf_is_pusher_registered"),
    UNREGISTER_PUSHER("lpf_unregister_pusher"),
    HIDE_CONVERSATION("lpf_hide_conversation"),
    UPDATE_TOKEN_IN_BACKGROUND("lpf_update_token_in_background"),
    REMOVE_CALLBACK("lpf_remove_lp_callback"),
    GET_SDK_VERSION("lpf_get_sdk_version"),
    SET_CALLBACK("lpf_set_lp_callback");
    
    @NotNull
    private final String apiName;

    private d(String str) {
        this.apiName = str;
    }

    @NotNull
    public final String getApiName() {
        return this.apiName;
    }
}
