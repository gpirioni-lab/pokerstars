package wf;

import android.net.Uri;
import android.view.View;
import android.webkit.URLUtil;
import com.google.android.exoplayer2.ExoPlayer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.pokerstars.mf.MfLobbyService;
import com.pokerstars.mf.MfStarsCRM;
import com.pokerstars.mf.a1;
import com.pokerstars.mf.a3;
import com.pokerstars.mf.e;
import com.pokerstars.mf.f;
import com.pokerstars.mf.j4;
import com.pokerstars.mf.k1;
import com.pokerstars.mpbba.api.utils.UrlUtils;
import com.pokerstars.mpsrv.Error;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import ld.f0;
import okhttp3.Request;
import org.jetbrains.annotations.NotNull;
import se.r0;
import we.i1;
import we.i2;
import we.p1;

public final class u {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final u f40749a = new u();
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public static final String f40750b = "WELCOMEBONUSNG";

    /* renamed from: c  reason: collision with root package name */
    public static Boolean f40751c;

    /* renamed from: d  reason: collision with root package name */
    public static qe.b f40752d;

    /* renamed from: e  reason: collision with root package name */
    public static qe.b f40753e;

    public static final class a implements a1 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ a1 f40754a;

        /* renamed from: wf.u$a$a  reason: collision with other inner class name */
        public static final class C0718a implements a1 {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ Object f40755a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ a1 f40756b;

            C0718a(Object obj, a1 a1Var) {
                this.f40755a = obj;
                this.f40756b = a1Var;
            }

            public void a(Object obj, Object obj2, Error error) {
                Boolean bool;
                boolean z10;
                u uVar = u.f40749a;
                u.f40752d = (qe.b) this.f40755a;
                if (obj2 instanceof Boolean) {
                    bool = (Boolean) obj2;
                } else {
                    bool = null;
                }
                if (bool != null) {
                    z10 = bool.booleanValue();
                } else {
                    z10 = false;
                }
                u.f40751c = Boolean.valueOf(z10);
                if (!z10) {
                    u.f40749a.l("CRM zone's (" + u.f40750b + ") welcome bonus is invalid.");
                }
                this.f40756b.a((Object) null, u.f40751c, (Error) null);
            }
        }

        a(a1 a1Var) {
            this.f40754a = a1Var;
        }

        public void a(Object obj, Object obj2, Error error) {
            String str;
            if (!(obj2 instanceof qe.b)) {
                a1 a1Var = this.f40754a;
                if (error != null) {
                    str = error.getErrStr();
                } else {
                    str = null;
                }
                a1Var.a((Object) null, (Object) null, new Error(-1, str));
                u.f40749a.l("CRM zone (" + u.f40750b + ") is not available.");
            } else if (j4.f31247a.f0()) {
                u.f40749a.i(p1.C(((qe.b) obj2).a()), new C0718a(obj2, this.f40754a));
            } else {
                u uVar = u.f40749a;
                u.f40752d = (qe.b) obj2;
                Boolean bool = Boolean.TRUE;
                u.f40751c = bool;
                this.f40754a.a((Object) null, bool, (Error) null);
            }
        }
    }

    public static final class b implements a1 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ a1 f40757a;

        public static final class a implements retrofit2.d<String> {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ a1 f40758a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ Object f40759b;

            a(a1 a1Var, Object obj) {
                this.f40758a = a1Var;
                this.f40759b = obj;
            }

            public void onFailure(@NotNull retrofit2.b<String> bVar, @NotNull Throwable th2) {
                a1 a1Var = this.f40758a;
                Object obj = this.f40759b;
                a1Var.a((Object) null, (Object) null, new Error(-1, "Cannot fetch data from URL: " + obj));
            }

            public void onResponse(@NotNull retrofit2.b<String> bVar, @NotNull retrofit2.u<String> uVar) {
                if (uVar.f()) {
                    u.f40749a.j(String.valueOf(uVar.a()), this.f40758a);
                    return;
                }
                a1 a1Var = this.f40758a;
                Object obj = this.f40759b;
                a1Var.a((Object) null, (Object) null, new Error(-1, "Cannot fetch data from URL: " + obj));
            }
        }

        /* renamed from: wf.u$b$b  reason: collision with other inner class name */
        static final class C0719b extends t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            public static final C0719b f40760l = new C0719b();

            C0719b() {
                super(0);
            }

            @NotNull
            public final String invoke() {
                String c10 = u.f40750b;
                return "Mf - Cannot resolve zone: " + c10;
            }
        }

        static final class c extends t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            public static final c f40761l = new c();

            c() {
                super(0);
            }

            @NotNull
            public final String invoke() {
                String c10 = u.f40750b;
                return "Mf - Cannot resolve zone: " + c10;
            }
        }

        b(a1 a1Var) {
            this.f40757a = a1Var;
        }

        public void a(Object obj, Object obj2, Error error) {
            if (error == null) {
                if (obj2 instanceof String) {
                    String str = (String) obj2;
                    if (URLUtil.isValidUrl(str)) {
                        r0.f0().r(str, n0.i()).enqueue(new a(this.f40757a, obj2));
                        return;
                    }
                }
                a1 a1Var = this.f40757a;
                String c10 = u.f40750b;
                a1Var.a((Object) null, (Object) null, new Error(-1, "Mf - Cannot resolve zone: " + c10));
                a3.R(a3.f30956a, this, (f) null, (e) null, (f[]) null, C0719b.f40760l, 7, (Object) null);
                return;
            }
            a1 a1Var2 = this.f40757a;
            String c11 = u.f40750b;
            a1Var2.a((Object) null, (Object) null, new Error(-1, "Mf - Cannot resolve zone: " + c11));
            a3.R(a3.f30956a, this, (f) null, (e) null, (f[]) null, c.f40761l, 7, (Object) null);
        }
    }

    public static final class c implements retrofit2.d<JsonObject> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ a1 f40762a;

        c(a1 a1Var) {
            this.f40762a = a1Var;
        }

        public void onFailure(@NotNull retrofit2.b<JsonObject> bVar, @NotNull Throwable th2) {
            a1 a1Var = this.f40762a;
            Request request = bVar.request();
            a1Var.a((Object) null, (Object) null, new Error(-1, "Cannot fetch data from URL: " + request));
        }

        public void onResponse(@NotNull retrofit2.b<JsonObject> bVar, @NotNull retrofit2.u<JsonObject> uVar) {
            if (uVar.f()) {
                this.f40762a.a((Object) null, uVar.a(), (Error) null);
            } else if (uVar.b() == 408) {
                this.f40762a.a((Object) null, (Object) null, (Error) null);
            } else {
                a1 a1Var = this.f40762a;
                a1Var.a((Object) null, (Object) null, new Error(-1, "Cannot fetch data from URL: " + uVar));
            }
        }
    }

    static final class d extends t implements Function1<Boolean, Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ String f40763l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ a1 f40764m;

        public static final class a implements a1 {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ String f40765a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ a1 f40766b;

            a(String str, a1 a1Var) {
                this.f40765a = str;
                this.f40766b = a1Var;
            }

            public void a(Object obj, Object obj2, Error error) {
                if (error == null) {
                    if (obj2 instanceof JsonObject) {
                        u uVar = u.f40749a;
                        u.f40753e = i1.f28685a.l((JsonElement) obj2, this.f40765a);
                    }
                    this.f40766b.a((Object) null, Boolean.TRUE, (Error) null);
                    return;
                }
                this.f40766b.a((Object) null, Boolean.FALSE, (Error) null);
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        d(String str, a1 a1Var) {
            super(1);
            this.f40763l = str;
            this.f40764m = a1Var;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke(((Boolean) obj).booleanValue());
            return Unit.f39065a;
        }

        public final void invoke(boolean z10) {
            if (z10) {
                u.f40753e = null;
                String X0 = MfLobbyService.n1().X0("bonus_code_info_suffix");
                if (X0 == null) {
                    X0 = "";
                }
                String g10 = q0.f40701a.g(X0);
                u uVar = u.f40749a;
                String str = this.f40763l;
                uVar.h(g10, str, new a(str, this.f40764m));
                return;
            }
            this.f40764m.a((Object) null, Boolean.TRUE, (Error) null);
        }
    }

    private u() {
    }

    private final void g(a1 a1Var) {
        MfStarsCRM.o().D(f40750b, new b(a1Var));
    }

    /* access modifiers changed from: private */
    public final void h(String str, String str2, a1 a1Var) {
        r0.f0().e(p1.C(q0.f40701a.k()), str, str2).enqueue(new c(a1Var));
    }

    /* access modifiers changed from: private */
    public final void j(String str, a1 a1Var) {
        qe.b m10 = i1.f28685a.m(j4.f31247a.m(), str);
        m10.f(n(m10.b()));
        a1Var.a((Object) null, m10, (Error) null);
    }

    /* access modifiers changed from: private */
    public final void l(String str) {
        if (a3.f30957b) {
            f0.M.postDelayed(new t(str), ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS);
        }
    }

    /* access modifiers changed from: private */
    public static final void m(String str) {
        i2.x(str, (String) null, (View.OnClickListener) null, 6, (Object) null);
    }

    private final String n(String str) {
        if (str == null) {
            return null;
        }
        try {
            Uri.Builder builder = new Uri.Builder();
            Uri safeParseUri = UrlUtils.safeParseUri("MfR2DBonusesService.urlFallback()", str);
            String scheme = safeParseUri.getScheme();
            if (scheme == null) {
                scheme = "https";
            }
            builder.scheme(scheme);
            builder.authority(safeParseUri.getAuthority());
            builder.path(safeParseUri.getPath());
            return builder.build().toString();
        } catch (Exception unused) {
            return null;
        }
    }

    public final void f(@NotNull a1 a1Var) {
        f40751c = null;
        f40752d = null;
        f40753e = null;
        q0.f40701a.m();
        if (k1.SW_DEPOSIT.off()) {
            a1Var.a((Object) null, (Object) null, (Error) null);
        } else {
            g(new a(a1Var));
        }
    }

    public final void i(@NotNull String str, @NotNull a1 a1Var) {
        q0.f40701a.f(new d(str, a1Var));
    }

    public final qe.b k(String str, Boolean bool) {
        String str2;
        String str3;
        if (str == null || bool == null) {
            return null;
        }
        if (bool.booleanValue()) {
            qe.b bVar = f40752d;
            if (bVar != null) {
                str3 = bVar.a();
            } else {
                str3 = null;
            }
            if (Intrinsics.a(str, str3)) {
                return f40752d;
            }
        }
        if (bool.booleanValue()) {
            return null;
        }
        qe.b bVar2 = f40753e;
        if (bVar2 != null) {
            str2 = bVar2.a();
        } else {
            str2 = null;
        }
        if (Intrinsics.a(str, str2)) {
            return f40753e;
        }
        return null;
    }
}
