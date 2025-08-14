package h7;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\f\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lh7/c;", "", "", "apiName", "Ljava/lang/String;", "getApiName", "()Ljava/lang/String;", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "REQUEST_CONVERSATION", "START_NEW_CONVERSATION", "SHOW_PROACTIVE_MESSAGE_IN_CONVERSATION", "CLICK_STRUCTURED_CONTENT", "LOAD_SC_IMAGE_FAILED", "infra_release"}, k = 1, mv = {1, 6, 0})
public enum c {
    REQUEST_CONVERSATION("action_request_conversation"),
    START_NEW_CONVERSATION("action_new_conversation_started"),
    SHOW_PROACTIVE_MESSAGE_IN_CONVERSATION("action_show_proactive_conversation_message"),
    CLICK_STRUCTURED_CONTENT("action_click_sc"),
    LOAD_SC_IMAGE_FAILED("action_load_sc_img_failed");
    
    @NotNull
    private final String apiName;

    private c(String str) {
        this.apiName = str;
    }

    @NotNull
    public final String getApiName() {
        return this.apiName;
    }
}
