package ab;

import android.text.TextUtils;
import com.liveperson.infra.c;
import com.liveperson.infra.g;
import com.liveperson.infra.l;
import gb.c3;
import gb.j4;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s0;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONObject;
import sa.j0;
import t8.e;
import v8.d;
import z8.f;

@Metadata(bv = {}, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \b2\u00020\u0001:\u0001\u000fB7\u0012\u0006\u0010\u0013\u001a\u00020\u000e\u0012\u0006\u0010\u0018\u001a\u00020\u0002\u0012\u001e\u0010!\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u001a\u0012\b\u0012\u00060\u001bj\u0002`\u001c\u0018\u00010\u0019¢\u0006\u0004\b\"\u0010#J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\b\u001a\u00020\u0007H\u0002J\u001c\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\u00020\nj\b\u0012\u0004\u0012\u00020\u0002`\u000b*\u00020\tH\u0002J\b\u0010\r\u001a\u00020\u0004H\u0016R\u0017\u0010\u0013\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0018\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R/\u0010!\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u001a\u0012\b\u0012\u00060\u001bj\u0002`\u001c\u0018\u00010\u00198\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006$"}, d2 = {"Lab/b;", "Lcom/liveperson/infra/c;", "", "requestURL", "", "h", "f", "Lorg/json/JSONObject;", "d", "Lorg/json/JSONArray;", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "g", "execute", "Lsa/j0;", "a", "Lsa/j0;", "getMessagingController", "()Lsa/j0;", "messagingController", "b", "Ljava/lang/String;", "getBrandId", "()Ljava/lang/String;", "brandId", "Lcom/liveperson/infra/g;", "", "Ljava/lang/Exception;", "Lkotlin/Exception;", "c", "Lcom/liveperson/infra/g;", "e", "()Lcom/liveperson/infra/g;", "callback", "<init>", "(Lsa/j0;Ljava/lang/String;Lcom/liveperson/infra/g;)V", "messaging_release"}, k = 1, mv = {1, 6, 0})
public final class b implements c {
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public static final a f18995d = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public static boolean f18996e;
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final j0 f18997a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final String f18998b;

    /* renamed from: c  reason: collision with root package name */
    private final g<List<String>, Exception> f18999c;

    @Metadata(bv = {}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\f\u0010\rJ\u0006\u0010\u0003\u001a\u00020\u0002R\u0014\u0010\u0005\u001a\u00020\u00048\u0002XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0002XT¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0002XT¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0016\u0010\n\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\u000e"}, d2 = {"Lab/b$a;", "", "", "a", "", "CONSUMER_ID", "Ljava/lang/String;", "PUSHER_URL", "TAG", "", "hasClearedBadge", "Z", "<init>", "()V", "messaging_release"}, k = 1, mv = {1, 6, 0})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a() {
            u7.c.f17176a.i("ClearUnreadMessagesCountCommand", "cleanRequestState");
            b.f18996e = false;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u0016\u0012\u0004\u0012\u00020\u0002\u0012\f\u0012\n\u0018\u00010\u0003j\u0004\u0018\u0001`\u00040\u0001J\u0012\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0016J\u0018\u0010\t\u001a\u00020\u00062\u000e\u0010\b\u001a\n\u0018\u00010\u0003j\u0004\u0018\u0001`\u0004H\u0016¨\u0006\n"}, d2 = {"ab/b$b", "Lcom/liveperson/infra/g;", "", "Ljava/lang/Exception;", "Lkotlin/Exception;", "value", "", "b", "exception", "a", "messaging_release"}, k = 1, mv = {1, 6, 0})
    /* renamed from: ab.b$b  reason: collision with other inner class name */
    public static final class C0270b implements g<String, Exception> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ b f19000a;

        C0270b(b bVar) {
            this.f19000a = bVar;
        }

        /* renamed from: a */
        public void onError(Exception exc) {
            b.f18996e = false;
            if (exc != null) {
                u7.c.f17176a.d("ClearUnreadMessagesCountCommand", r7.a.ERR_00000168, "Failed to clear badge count for the consumer");
                g<List<String>, Exception> e10 = this.f19000a.e();
                if (e10 != null) {
                    e10.onError(exc);
                }
            }
        }

        /* renamed from: b */
        public void onSuccess(String str) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    u7.c cVar = u7.c.f17176a;
                    cVar.a("ClearUnreadMessagesCountCommand", "onSuccess: " + str);
                    JSONArray jSONArray = new JSONArray(str);
                    g<List<String>, Exception> e10 = this.f19000a.e();
                    if (e10 != null) {
                        e10.onSuccess(this.f19000a.g(jSONArray));
                        return;
                    }
                    return;
                }
                u7.c.f17176a.i("ClearUnreadMessagesCountCommand", "Received empty response from pusher for clear-badge-count request");
            } catch (Exception e11) {
                b.f18996e = false;
                u7.c.f17176a.e("ClearUnreadMessagesCountCommand", r7.a.ERR_00000167, "Failed to parse clear-badge-count response: ", e11);
                g<List<String>, Exception> e12 = this.f19000a.e();
                if (e12 != null) {
                    e12.onError(e11);
                }
            }
        }
    }

    public b(@NotNull j0 j0Var, @NotNull String str, g<List<String>, Exception> gVar) {
        this.f18997a = j0Var;
        this.f18998b = str;
        this.f18999c = gVar;
    }

    private final JSONObject d() {
        String str;
        JSONObject jSONObject = new JSONObject();
        try {
            c3 c3Var = this.f18997a.f28015f;
            if (c3Var != null) {
                str = c3Var.T(this.f18998b);
            } else {
                str = null;
            }
            jSONObject.put("consumerId", str);
        } catch (Exception e10) {
            f18996e = false;
            u7.c.f17176a.e("ClearUnreadMessagesCountCommand", r7.a.ERR_0000016A, "getBody: ", e10);
        }
        return jSONObject;
    }

    private final void f(String str) {
        String str2;
        boolean z10;
        cb.a aVar = this.f18997a.f28011b;
        if (aVar != null) {
            str2 = aVar.k(this.f18998b);
        } else {
            str2 = null;
        }
        if (str2 == null || str2.length() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            u7.c.f17176a.d("ClearUnreadMessagesCountCommand", r7.a.ERR_00000169, "Authorization failed. Token is missing");
            g<List<String>, Exception> gVar = this.f18999c;
            if (gVar != null) {
                gVar.onError(new Exception("Authorization failed. Token is missing"));
                return;
            }
            return;
        }
        JSONObject d10 = d();
        d dVar = new d(str, f.PUSHER_CLEAR_BADGE_COUNT_REQ);
        dVar.m(new e(d10));
        dVar.a("authorization", "bearer " + str2);
        dVar.n(new C0270b(this));
        u7.c.f17176a.i("ClearUnreadMessagesCountCommand", "Sending clear-badge-count to pusher");
        s8.c.d(dVar);
    }

    /* access modifiers changed from: private */
    public final ArrayList<String> g(JSONArray jSONArray) {
        ArrayList<String> arrayList = new ArrayList<>();
        int length = jSONArray.length();
        for (int i10 = 0; i10 < length; i10++) {
            arrayList.add(jSONArray.getString(i10));
        }
        return arrayList;
    }

    private final void h(String str) {
        if (l.a()) {
            f(str);
        } else {
            new j4(new a(this, str)).execute();
        }
    }

    /* access modifiers changed from: private */
    public static final void i(b bVar, String str) {
        bVar.f(str);
    }

    public final g<List<String>, Exception> e() {
        return this.f18999c;
    }

    public void execute() {
        if (f18996e || !com.liveperson.infra.e.b().a(this.f18998b)) {
            u7.c.f17176a.i("ClearUnreadMessagesCountCommand", "Unread count is already cleared. Ignore request.");
            return;
        }
        f18996e = true;
        String j10 = this.f18997a.f28011b.j(this.f18998b, "pusher");
        s0 s0Var = s0.f39155a;
        h(String.format("https://%s/api/account/%s/device/clear-badge-count", Arrays.copyOf(new Object[]{j10, this.f18998b}, 2)));
    }
}
