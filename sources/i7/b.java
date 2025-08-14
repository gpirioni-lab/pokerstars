package i7;

import com.google.firebase.messaging.Constants;
import com.liveperson.infra.q;
import com.liveperson.infra.r;
import h7.d;
import h7.e;
import h7.f;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u0000  2\u00020\u0001:\u0001\u000fB\u000f\u0012\u0006\u0010#\u001a\u00020!¢\u0006\u0004\b$\u0010%J \u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006J2\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006J<\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0013\u001a\u00020\f2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006J,\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006JD\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\f2\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006J,\u0010\u001e\u001a\u00020\b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u001c\u001a\u00020\f2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u001d\u001a\u00020\fH\u0016J\u001c\u0010 \u001a\u00020\b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00062\b\u0010\u001f\u001a\u0004\u0018\u00010\u0006H\u0016R\u0014\u0010#\u001a\u00020!8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\"¨\u0006&"}, d2 = {"Li7/b;", "", "Lh7/f;", "version", "", "startUpTime", "", "error", "", "c", "Lk7/b;", "authType", "", "hasCampaignInfo", "isUsingFragment", "a", "brandId", "Lcom/liveperson/infra/q;", "pushType", "isPushTokenProvided", "f", "e", "executionTime", "hasAppId", "forceLogOut", "Lcom/liveperson/infra/r;", "type", "d", "isListenerAvailable", "isSetCallback", "g", "sdkVersion", "b", "Lh7/b;", "Lh7/b;", "analyticsService", "<init>", "(Lh7/b;)V", "infra_release"}, k = 1, mv = {1, 6, 0})
public class b {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public static final a f11688b = new a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final h7.b f11689a;

    @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u001b\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\b\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\t\u0010\u0004R\u0014\u0010\n\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\n\u0010\u0004R\u0014\u0010\u000b\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u000b\u0010\u0004R\u0014\u0010\f\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\f\u0010\u0004R\u0014\u0010\r\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\r\u0010\u0004R\u0014\u0010\u000e\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u000e\u0010\u0004R\u0014\u0010\u000f\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u000f\u0010\u0004R\u0014\u0010\u0010\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0010\u0010\u0004R\u0014\u0010\u0011\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0011\u0010\u0004R\u0014\u0010\u0012\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0012\u0010\u0004R\u0014\u0010\u0013\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0013\u0010\u0004R\u0014\u0010\u0014\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0014\u0010\u0004R\u0014\u0010\u0015\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0015\u0010\u0004R\u0014\u0010\u0016\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0016\u0010\u0004R\u0014\u0010\u0017\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0017\u0010\u0004R\u0014\u0010\u0018\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0018\u0010\u0004R\u0014\u0010\u0019\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0019\u0010\u0004R\u0014\u0010\u001a\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u001a\u0010\u0004¨\u0006\u001d"}, d2 = {"Li7/b$a;", "", "", "API_VERSION", "Ljava/lang/String;", "AUTH_TYPE", "BACKEND_SERVICE", "DATA_MASKING", "DEBUGGABLE", "EXECUTION_TIME", "Error", "FORCE_LOGOUT", "HAS_APP_ID", "HAS_CALLBACK", "HAS_CAMPAIGN_INFO", "HAS_FIRST_NAME", "HAS_LAST_NAME", "HAS_NOTIFICATION_TOKEN", "HAS_PHONE_NUMBER", "IS_OUTBOUND_CAMPAIGN_PUSH", "IS_PROACTIVE_RICH_CONTENT", "LOG_LEVEL", "LP_SDK_VERSION", "PUSH_PLATFORM", "PUSH_UNREGISTER_TYPE", "SHOW_NOTIFICATION", "STARTUP_TIME", "<init>", "()V", "infra_release"}, k = 1, mv = {1, 6, 0})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public b(@NotNull h7.b bVar) {
        this.f11689a = bVar;
    }

    public final void a(@NotNull f fVar, k7.b bVar, boolean z10, boolean z11, String str) {
        d dVar;
        if (z11) {
            dVar = d.SHOW_CONVERSATION_HOST_CONTROL;
        } else {
            dVar = d.SHOW_CONVERSATION_LP_CONTROL;
        }
        this.f11689a.l(new h7.a(dVar, new e("api_version", Integer.valueOf(fVar.getValue())), new e("auth_type", bVar), new e("has_campaign_info", Boolean.valueOf(z10)), new e(Constants.IPC_BUNDLE_KEY_SEND_ERROR, str)));
    }

    public void b(String str, String str2) {
        this.f11689a.n(str);
        this.f11689a.l(new h7.a(d.GET_SDK_VERSION, new e("lp_sdk_version", str2)));
    }

    public final void c(@NotNull f fVar, long j10, String str) {
        this.f11689a.l(new h7.a(d.INITIALIZE, new e("api_version", Integer.valueOf(fVar.getValue())), new e("startup_time", Long.valueOf(j10)), new e(Constants.IPC_BUNDLE_KEY_SEND_ERROR, str)));
    }

    public final void d(@NotNull f fVar, String str, long j10, boolean z10, boolean z11, r rVar, String str2) {
        String str3;
        boolean z12;
        this.f11689a.n(str);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new e("api_version", Integer.valueOf(fVar.getValue())));
        arrayList.add(new e("execution_time", Long.valueOf(j10)));
        arrayList.add(new e("has_app_id", Boolean.valueOf(z10)));
        arrayList.add(new e("force_logout", Boolean.valueOf(z11)));
        String str4 = null;
        if (rVar != null) {
            str3 = rVar.name();
        } else {
            str3 = null;
        }
        boolean z13 = true;
        if (str3 == null || str3.length() == 0) {
            z12 = true;
        } else {
            z12 = false;
        }
        if (!z12) {
            if (rVar != null) {
                str4 = rVar.name();
            }
            arrayList.add(new e("push_unregister_type", str4));
        }
        if (!(str2 == null || str2.length() == 0)) {
            z13 = false;
        }
        if (!z13) {
            arrayList.add(new e(Constants.IPC_BUNDLE_KEY_SEND_ERROR, str2));
        }
        h7.b bVar = this.f11689a;
        d dVar = d.LOGOUT;
        e[] eVarArr = (e[]) arrayList.toArray(new e[0]);
        bVar.l(new h7.a(dVar, (e[]) Arrays.copyOf(eVarArr, eVarArr.length)));
    }

    public final void e(@NotNull f fVar, String str, k7.b bVar, String str2) {
        this.f11689a.n(str);
        this.f11689a.l(new h7.a(d.RECONNECT, new e("api_version", Integer.valueOf(fVar.getValue())), new e("auth_type", bVar), new e(Constants.IPC_BUNDLE_KEY_SEND_ERROR, str2)));
    }

    public final void f(@NotNull f fVar, String str, @NotNull q qVar, k7.b bVar, boolean z10, String str2) {
        this.f11689a.n(str);
        this.f11689a.l(new h7.a(d.REGISTER_PUSHER, new e("api_version", Integer.valueOf(fVar.getValue())), new e("auth_type", bVar), new e("push_platform", qVar.getPlatform()), new e("has_notification_token", Boolean.valueOf(z10)), new e(Constants.IPC_BUNDLE_KEY_SEND_ERROR, str2)));
    }

    public void g(String str, boolean z10, String str2, boolean z11) {
        this.f11689a.n(str);
        if (z11) {
            this.f11689a.l(new h7.a(d.SET_CALLBACK, new e("is_callback_listener", Boolean.valueOf(z10)), new e(Constants.IPC_BUNDLE_KEY_SEND_ERROR, str2)));
            return;
        }
        this.f11689a.l(new h7.a(d.REMOVE_CALLBACK, new e(Constants.IPC_BUNDLE_KEY_SEND_ERROR, str2)));
    }
}
