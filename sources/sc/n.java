package sc;

import android.net.Uri;
import androidx.annotation.NonNull;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import com.ngapp.dependencies.liveperson.c;
import com.pokerstars.mf.MfLobbyService;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.a3;
import com.pokerstars.mf.f;
import com.pokerstars.mf.g9;
import com.pokerstars.mf.w1;
import com.pokerstars.mpbba.api.utils.UrlUtils;
import com.pokerstars.mpsrv.Configuration;
import com.pokerstars.mpsrv.Error;
import com.pokerstars.mpsrv.PYREnvironment;
import com.pokerstars.mpsrv.PYRWebTokenType;
import com.pokerstars.mpsrv.UserInfo;
import java.lang.ref.WeakReference;
import java.util.Map;
import le.x;
import okhttp3.OkHttpClient;
import retrofit2.b;
import retrofit2.d;
import retrofit2.u;
import retrofit2.v;
import tf.l;
import tf.q;
import we.j;
import we.n0;
import we.p1;
import wo.k;

public class n {

    /* renamed from: a  reason: collision with root package name */
    final c f28137a;

    class a implements d<x> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ WeakReference f28138a;

        a(WeakReference weakReference) {
            this.f28138a = weakReference;
        }

        /* access modifiers changed from: private */
        public static /* synthetic */ String d() {
            return "onResponse() - about to call callback";
        }

        public void onFailure(@NonNull b<x> bVar, @NonNull Throwable th2) {
            o oVar = (o) this.f28138a.get();
            if (oVar != null) {
                a3.f30956a.L(this, f.LIVE_PERSON, new l(th2));
                oVar.a(bVar, th2);
            }
        }

        public void onResponse(@NonNull b<x> bVar, @NonNull u<x> uVar) {
            a3.f30956a.d(this, f.LIVE_PERSON, new m());
            o oVar = (o) this.f28138a.get();
            if (oVar != null) {
                oVar.b(uVar);
            }
        }
    }

    public n() {
        OkHttpClient f10 = n0.f();
        Uri F1 = MfRAMService.R1().F1();
        String str = F1.getScheme() + "://" + F1.getHost();
        a3.f30956a.d(this, f.LIVE_PERSON, new f(str));
        j.f(p1.u(str));
        this.f28137a = (c) new v.b().g(f10).b(k.f()).b(uo.a.g(new GsonBuilder().setLenient().create())).c(str).e().b(c.class);
    }

    @NonNull
    private d<x> l(WeakReference<o> weakReference) {
        return new a(weakReference);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String o(String str, String str2) {
        return "enqueueRequest() - cached host '" + str + "' - '" + p1.C(str2) + "'";
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p(String str, String str2, o oVar, Object obj, Object obj2, Error error) {
        if (error == null && (obj2 instanceof String)) {
            JsonObject G = w1.G((String) obj2);
            if (w1.C(G)) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("grant_type=authorization_code&code=");
                sb2.append(Uri.encode("WBID=" + str + "; SBTK=" + p1.C(w1.z(G, "token")) + "; SBSG=" + p1.C(w1.z(G, "signature"))));
                String sb3 = sb2.toString();
                a3 a3Var = a3.f30956a;
                f fVar = f.LIVE_PERSON;
                a3Var.d(this, fVar, new k(sb3));
                Map<String, String> a10 = p.a(str2);
                a3Var.d(this, fVar, new b(a10));
                this.f28137a.a(a10, sb3).enqueue(l(new WeakReference(oVar)));
            }
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String q(String str, String str2) {
        return "enqueueRequest() - host mapped '" + str + "' - '" + str2 + "'";
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String r(String str) {
        return "enqueueRequest() - host urlTag '" + str + "'";
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u(o oVar, String str, Object obj, Object obj2, Error error) {
        if (g9.o(error, obj2)) {
            String host = UrlUtils.safeParseUri("LivePersonClient", p1.B(obj2)).getHost();
            a3.f30956a.d(this, f.LIVE_PERSON, new i(host));
            n(oVar, host);
            return;
        }
        a3.f30956a.d(this, f.LIVE_PERSON, new j(str));
        oVar.b((u<x>) null);
    }

    public void m(@NonNull o oVar) {
        String str;
        String str2 = null;
        if (!MfRAMService.R1().B3()) {
            oVar.b((u<x>) null);
            return;
        }
        q c10 = q.f39874p0.c();
        String o10 = c10.o();
        if (!(c10 instanceof l) || !MfRAMService.R1().a7()) {
            str = o10;
        } else {
            str = "de";
        }
        JsonObject t02 = MfLobbyService.n1().t0();
        String N = w1.N(w1.u(t02, "withLivePerson.map").get(str));
        if (Configuration.getEnvironment() == PYREnvironment.PYRE_PR) {
            str2 = N;
        }
        a3 a3Var = a3.f30956a;
        f fVar = f.LIVE_PERSON;
        a3Var.d(this, fVar, new a(o10, N));
        if (p1.u(str2)) {
            a3Var.d(this, fVar, new c(o10, str2));
            n(oVar, str2);
            return;
        }
        String O = w1.O(w1.u(t02, "withLivePerson.urlTag").get("host"), "sw-help");
        a3Var.d(this, fVar, new d(O));
        g9.n().x(O, PYRWebTokenType.PYRT_None, new e(this, oVar, O));
    }

    public void n(@NonNull o oVar, @NonNull String str) {
        MfRAMService R1 = MfRAMService.R1();
        UserInfo F2 = R1.F2();
        a3.f30956a.d(this, f.LIVE_PERSON, new g(str));
        if (F2 != null) {
            R1.v1(PYRWebTokenType.PYRT_RationalWebServices, true, new h(this, F2.getWebId(), str, oVar));
            return;
        }
        oVar.b((u<x>) null);
    }
}
