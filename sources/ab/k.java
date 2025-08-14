package ab;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import c9.d;
import com.liveperson.infra.c;
import com.liveperson.infra.g;
import com.liveperson.infra.l;
import com.liveperson.infra.r;
import gb.j4;
import java.util.List;
import java.util.Objects;
import sa.j0;
import w7.b;
import w8.j;

public class k implements c {

    /* renamed from: a  reason: collision with root package name */
    private final j0 f19038a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public String f19039b;

    /* renamed from: c  reason: collision with root package name */
    private String f19040c;

    /* renamed from: d  reason: collision with root package name */
    private String f19041d;

    /* renamed from: e  reason: collision with root package name */
    private String f19042e;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    public g<Void, Exception> f19043f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public boolean f19044g;

    /* renamed from: h  reason: collision with root package name */
    private r f19045h;
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public int f19046i;

    /* renamed from: j  reason: collision with root package name */
    private f f19047j;

    /* renamed from: k  reason: collision with root package name */
    private g<Void, Exception> f19048k;

    class a implements g<Void, Exception> {
        a() {
        }

        /* renamed from: a */
        public void onError(Exception exc) {
            if (!k.this.f19044g || k.this.f19046i >= 3) {
                u7.c.f17176a.e("UnregisterPusherCommand", r7.a.ERR_00000148, "Failed to unregister pusher", exc);
                if (k.this.f19043f != null) {
                    k.this.f19043f.onError(exc);
                    return;
                }
                return;
            }
            k.f(k.this);
            u7.c cVar = u7.c.f17176a;
            cVar.q("UnregisterPusherCommand", "Unregister pusher retry #: " + k.this.f19046i, exc);
            k.this.j();
        }

        /* renamed from: b */
        public void onSuccess(Void voidR) {
            b.e().k("IS_PUSHER_REGISTERED_PREFERENCE_KEY", k.this.f19039b, false);
            b.e().j("CONSUMER_UNREGISTER_PUSHER_PREFERENCE_KEY", k.this.f19039b);
            if (k.this.f19043f != null) {
                k.this.f19043f.onSuccess(voidR);
            }
        }
    }

    public k(j0 j0Var, String str, String str2) {
        this(j0Var, str, "", (r) null, (g<Void, Exception>) null, false);
        this.f19042e = str2;
    }

    static /* synthetic */ int f(k kVar) {
        int i10 = kVar.f19046i;
        kVar.f19046i = i10 + 1;
        return i10;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h(String str, List list) {
        u7.c cVar = u7.c.f17176a;
        cVar.a("UnregisterPusherCommand", "run: Unregister push for consumerId: " + cVar.m(this.f19042e));
        new j(this.f19041d, this.f19042e, this.f19040c, str, this.f19047j.b(), list).e(this.f19045h).d(this.f19048k).execute();
    }

    private void i() {
        g<Void, Exception> gVar = this.f19043f;
        if (gVar != null) {
            gVar.onSuccess(null);
        }
    }

    /* access modifiers changed from: private */
    public void j() {
        List<String> c10 = this.f19047j.c();
        String l10 = d.f17408a.l();
        if (this.f19044g) {
            u7.c.f17176a.a("UnregisterPusherCommand", "run: Unregister push immediately");
            if (l.a()) {
                new j(this.f19041d, this.f19042e, this.f19040c, l10, this.f19047j.b(), c10).e(this.f19045h).d(this.f19048k).execute();
                return;
            }
            g<Void, Exception> gVar = this.f19043f;
            if (gVar != null) {
                gVar.onError(new Exception("No network available"));
                return;
            }
            return;
        }
        new j4(new j(this, l10, c10)).execute();
    }

    public void execute() {
        this.f19047j = new f(this.f19039b, this.f19038a);
        if (!b.e().d("IS_PUSHER_REGISTERED_PREFERENCE_KEY", this.f19039b, false) || TextUtils.isEmpty(d.f17408a.l()) || (this.f19045h == r.NONE && Objects.equals(this.f19047j.b(), k7.b.AUTH.name()))) {
            i();
            return;
        }
        u7.c cVar = u7.c.f17176a;
        cVar.i("UnregisterPusherCommand", "execute unregister for brandId " + this.f19039b);
        String e10 = this.f19047j.e();
        if (TextUtils.isEmpty(e10)) {
            cVar.p("UnregisterPusherCommand", "pusherDomain does not exists. Quit unregister push");
            i();
            return;
        }
        if (!TextUtils.isEmpty(this.f19040c) || TextUtils.isEmpty(this.f19042e)) {
            b.e().n("APP_ID_PREFERENCE_KEY", this.f19039b, this.f19040c);
        } else {
            this.f19040c = b.e().i("APP_ID_PREFERENCE_KEY", this.f19039b, "");
            b.e().n("CONSUMER_UNREGISTER_PUSHER_PREFERENCE_KEY", this.f19039b, this.f19042e);
        }
        gb.c c10 = this.f19038a.f28011b.c(this.f19039b);
        if (!this.f19044g || c10 == null || c10.i()) {
            this.f19041d = String.format("https://%s/api/account/%s/device/unregister?v=2.0", new Object[]{e10, this.f19039b});
        } else {
            this.f19041d = String.format("https://%s/api/account/%s/device/unregister", new Object[]{e10, this.f19039b});
        }
        if (TextUtils.isEmpty(this.f19042e)) {
            this.f19042e = this.f19047j.d();
        }
        if (TextUtils.isEmpty(this.f19042e)) {
            cVar.p("UnregisterPusherCommand", "onResult: Cannot get consumerId. Quit unregister push");
            g<Void, Exception> gVar = this.f19043f;
            if (gVar != null && this.f19044g) {
                gVar.onSuccess(null);
                return;
            }
            return;
        }
        j();
    }

    public k(j0 j0Var, String str, String str2, r rVar, @Nullable g<Void, Exception> gVar, boolean z10) {
        this.f19048k = new a();
        this.f19038a = j0Var;
        this.f19039b = str;
        this.f19040c = str2;
        this.f19043f = gVar;
        this.f19044g = z10;
        this.f19045h = rVar;
        this.f19046i = 0;
    }
}
