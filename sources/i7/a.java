package i7;

import com.google.android.gms.common.internal.ImagesContract;
import com.google.firebase.messaging.Constants;
import h7.b;
import h7.c;
import h7.e;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u0000 \u00142\u00020\u0001:\u0001\u0012B\u000f\u0012\u0006\u0010\u0017\u001a\u00020\u0015¢\u0006\u0004\b\u0018\u0010\u0019J2\u0010\u000b\u001a\u00020\n2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\u0004J<\u0010\u000f\u001a\u00020\n2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\u0004J*\u0010\u0010\u001a\u00020\n2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\u0004J(\u0010\u0012\u001a\u00020\n2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0004J*\u0010\u0014\u001a\u00020\n2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\u0004R\u0014\u0010\u0017\u001a\u00020\u00158\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0016¨\u0006\u001a"}, d2 = {"Li7/a;", "", "Lk7/b;", "authType", "", "language", "", "isOutBoundCampaignConversation", "is_proactive_rich_content", "transactionId", "", "c", "is_success", "conversationId", "error", "e", "d", "scActionType", "a", "imageUrl", "b", "Lh7/b;", "Lh7/b;", "analyticsService", "<init>", "(Lh7/b;)V", "infra_release"}, k = 1, mv = {1, 6, 0})
public class a {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public static final C0152a f11686b = new C0152a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final b f11687a;

    @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\b\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\t\u0010\u0004R\u0014\u0010\n\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\n\u0010\u0004R\u0014\u0010\u000b\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u000b\u0010\u0004R\u0014\u0010\f\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\f\u0010\u0004R\u0014\u0010\r\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\r\u0010\u0004R\u0014\u0010\u000e\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u000e\u0010\u0004¨\u0006\u0011"}, d2 = {"Li7/a$a;", "", "", "AUTH_TYPE", "Ljava/lang/String;", "CONVERSATION_ID", "ERROR", "ERROR_START_CONVO", "IMAGE_URL", "IS_OUTBOUND_CAMPAIGN_CONVERSATION", "IS_PROACTIVE_RICH_CONTENT", "IS_SUCCESS", "LANGUAGE", "SC_ACTION_TYPE", "TRANSACTION_ID", "<init>", "()V", "infra_release"}, k = 1, mv = {1, 6, 0})
    /* renamed from: i7.a$a  reason: collision with other inner class name */
    public static final class C0152a {
        private C0152a() {
        }

        public /* synthetic */ C0152a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public a(@NotNull b bVar) {
        this.f11687a = bVar;
    }

    public final void a(k7.b bVar, @NotNull String str, boolean z10, @NotNull String str2) {
        this.f11687a.l(new h7.a(c.CLICK_STRUCTURED_CONTENT, new e("auth_type", bVar), new e("language", str), new e("richContent", Boolean.valueOf(z10)), new e("action", str2)));
    }

    public final void b(k7.b bVar, @NotNull String str, @NotNull String str2, String str3) {
        this.f11687a.l(new h7.a(c.LOAD_SC_IMAGE_FAILED, new e("auth_type", bVar), new e("language", str), new e(ImagesContract.URL, str2), new e(Constants.IPC_BUNDLE_KEY_SEND_ERROR, str3)));
    }

    public final void c(k7.b bVar, @NotNull String str, boolean z10, boolean z11, String str2) {
        this.f11687a.l(new h7.a(c.REQUEST_CONVERSATION, new e("auth_type", bVar), new e("language", str), new e("isOutBoundCampaignConversation", Boolean.valueOf(z10)), new e("richContent", Boolean.valueOf(z11)), new e("transaction_id", str2)));
    }

    public final void d(k7.b bVar, @NotNull String str, boolean z10, String str2) {
        this.f11687a.l(new h7.a(c.SHOW_PROACTIVE_MESSAGE_IN_CONVERSATION, new e("auth_type", bVar), new e("language", str), new e("richContent", Boolean.valueOf(z10)), new e("transaction_id", str2)));
    }

    public final void e(k7.b bVar, @NotNull String str, boolean z10, @NotNull String str2, String str3, String str4) {
        this.f11687a.l(new h7.a(c.START_NEW_CONVERSATION, new e("auth_type", bVar), new e("language", str), new e("isSuccessRequest", Boolean.valueOf(z10)), new e("conversation_id", str2), new e("transaction_id", str3), new e("error_message", str4)));
    }
}
