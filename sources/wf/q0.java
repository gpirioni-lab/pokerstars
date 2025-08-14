package wf;

import android.net.Uri;
import android.webkit.URLUtil;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.pokerstars.mf.MfLobbyService;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.a1;
import com.pokerstars.mf.f4;
import com.pokerstars.mf.g9;
import com.pokerstars.mf.h0;
import com.pokerstars.mf.w1;
import com.pokerstars.mpbba.api.utils.UrlUtils;
import com.pokerstars.mpbba.impl.components.WebComponentsConstants;
import com.pokerstars.mpsrv.Error;
import com.pokerstars.mpsrv.PYRWebTokenType;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.t0;
import okhttp3.Request;
import org.jetbrains.annotations.NotNull;
import retrofit2.u;
import se.r0;
import we.p1;

public final class q0 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final q0 f40701a = new q0();
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public static String f40702b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public static String f40703c;

    public static final class a implements a1 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ a1 f40704a;

        /* renamed from: wf.q0$a$a  reason: collision with other inner class name */
        public static final class C0715a implements a1 {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ Map<String, String> f40705a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ a1 f40706b;

            /* renamed from: wf.q0$a$a$a  reason: collision with other inner class name */
            public static final class C0716a implements a1 {

                /* renamed from: a  reason: collision with root package name */
                final /* synthetic */ a1 f40707a;

                C0716a(a1 a1Var) {
                    this.f40707a = a1Var;
                }

                public void a(Object obj, Object obj2, Error error) {
                    if (error == null) {
                        if (obj2 instanceof JsonObject) {
                            q0 q0Var = q0.f40701a;
                            q0.f40702b = ((JsonObject) obj2).toString();
                        }
                        this.f40707a.a(obj, obj2, error);
                        return;
                    }
                    this.f40707a.a((Object) null, (Object) null, new Error(-1, error.getErrStr()));
                }
            }

            C0715a(Map<String, String> map, a1 a1Var) {
                this.f40705a = map;
                this.f40706b = a1Var;
            }

            public void a(Object obj, Object obj2, Error error) {
                String str;
                String str2;
                if (g9.o(error, obj2)) {
                    q0 q0Var = q0.f40701a;
                    q0.f40703c = String.valueOf(obj2);
                    if (URLUtil.isValidUrl(q0.f40703c)) {
                        f4.f31157e.a().C("AUTH_ORIGIN", p1.C(q0.f40703c));
                        String X0 = MfLobbyService.n1().X0("auth_session_suffix");
                        if (X0 == null) {
                            X0 = "";
                        }
                        q0 q0Var2 = q0.f40701a;
                        q0Var2.i(q0Var2.g(X0), this.f40705a, new C0716a(this.f40706b));
                        return;
                    }
                    a1 a1Var = this.f40706b;
                    if (error != null) {
                        str2 = error.getErrStr();
                    } else {
                        str2 = null;
                    }
                    a1Var.a((Object) null, (Object) null, new Error(-1, str2));
                    return;
                }
                a1 a1Var2 = this.f40706b;
                if (error != null) {
                    str = error.getErrStr();
                } else {
                    str = null;
                }
                a1Var2.a((Object) null, (Object) null, new Error(-1, str));
            }
        }

        a(a1 a1Var) {
            this.f40704a = a1Var;
        }

        public void a(Object obj, Object obj2, Error error) {
            if (error == null) {
                Map d10 = t0.d(obj2);
                d10.putAll(h0.f31202a.i());
                g9.n().z(WebComponentsConstants.STARSWEB_TAG, PYRWebTokenType.PYRT_None, true, new C0715a(d10, this.f40704a));
                return;
            }
            this.f40704a.a((Object) null, (Object) null, new Error(-1, error.getErrStr()));
        }
    }

    public static final class b implements a1 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Function1<Boolean, Unit> f40708a;

        b(Function1<? super Boolean, Unit> function1) {
            this.f40708a = function1;
        }

        public void a(Object obj, Object obj2, Error error) {
            if (obj2 instanceof JsonObject) {
                this.f40708a.invoke(Boolean.TRUE);
            } else {
                this.f40708a.invoke(Boolean.FALSE);
            }
        }
    }

    public static final class c implements a1 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ a1 f40709a;

        c(a1 a1Var) {
            this.f40709a = a1Var;
        }

        public void a(Object obj, Object obj2, Error error) {
            String str;
            if (error != null || !(obj2 instanceof JsonObject)) {
                a1 a1Var = this.f40709a;
                if (error != null) {
                    str = error.getErrStr();
                } else {
                    str = null;
                }
                a1Var.a((Object) null, (Object) null, new Error(-1, str));
                return;
            }
            JsonElement jsonElement = (JsonElement) obj2;
            String C = p1.C(w1.z(jsonElement, "u"));
            String C2 = p1.C(w1.z(jsonElement, "token"));
            String C3 = p1.C(w1.z(jsonElement, "signature"));
            f4.b bVar = f4.f31157e;
            bVar.a().C("WBID", C);
            bVar.a().C("SBTK", C2);
            bVar.a().C("SBSG", C3);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("u", C);
            linkedHashMap.put("token", C2);
            linkedHashMap.put("signature", C3);
            this.f40709a.a((Object) null, linkedHashMap, (Error) null);
        }
    }

    public static final class d implements retrofit2.d<JsonObject> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ a1 f40710a;

        d(a1 a1Var) {
            this.f40710a = a1Var;
        }

        public void onFailure(@NotNull retrofit2.b<JsonObject> bVar, @NotNull Throwable th2) {
            a1 a1Var = this.f40710a;
            Request request = bVar.request();
            a1Var.a((Object) null, (Object) null, new Error(-1, "Cannot fetch data from URL: " + request));
        }

        public void onResponse(@NotNull retrofit2.b<JsonObject> bVar, @NotNull u<JsonObject> uVar) {
            if (uVar.f()) {
                this.f40710a.a((Object) null, uVar.a(), (Error) null);
            } else {
                this.f40710a.a((Object) null, (Object) null, (Error) null);
            }
        }
    }

    public static final class e implements a1 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ MfRAMService f40711a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ PYRWebTokenType f40712b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ a1 f40713c;

        e(MfRAMService mfRAMService, PYRWebTokenType pYRWebTokenType, a1 a1Var) {
            this.f40711a = mfRAMService;
            this.f40712b = pYRWebTokenType;
            this.f40713c = a1Var;
        }

        public void a(Object obj, Object obj2, Error error) {
            String str;
            if (error != null || !this.f40711a.B3()) {
                a1 a1Var = this.f40713c;
                if (error != null) {
                    str = error.getErrStr();
                } else {
                    str = null;
                }
                a1Var.a((Object) null, (Object) null, new Error(-1, str));
                return;
            }
            this.f40713c.a((Object) null, this.f40711a.w1(this.f40712b), (Error) null);
        }
    }

    private q0() {
    }

    private final void e(a1 a1Var) {
        h(new a(a1Var));
    }

    private final void h(a1 a1Var) {
        if (MfRAMService.R1().B3()) {
            j(new c(a1Var));
        } else {
            a1Var.a((Object) null, (Object) null, new Error(-1, "Not logged in!"));
        }
    }

    /* access modifiers changed from: private */
    public final void i(String str, Map<String, String> map, a1 a1Var) {
        r0.f0().s(str, map).enqueue(new d(a1Var));
    }

    private final void j(a1 a1Var) {
        MfRAMService R1 = MfRAMService.R1();
        PYRWebTokenType pYRWebTokenType = PYRWebTokenType.PYRT_RationalWebServices;
        if (R1.B3()) {
            MfRAMService.R1().v1(pYRWebTokenType, true, new e(R1, pYRWebTokenType, a1Var));
        } else {
            a1Var.a((Object) null, (Object) null, new Error(-1, "Not logged in!"));
        }
    }

    private final boolean l() {
        return p1.u(f40702b);
    }

    public final void f(@NotNull Function1<? super Boolean, Unit> function1) {
        if (l()) {
            function1.invoke(Boolean.TRUE);
        } else {
            e(new b(function1));
        }
    }

    @NotNull
    public final String g(@NotNull String str) {
        Uri.Builder builder = new Uri.Builder();
        Uri safeParseUri = UrlUtils.safeParseUri("buildStarsWebUrl()", p1.C(f40703c));
        builder.scheme(safeParseUri.getScheme());
        builder.authority(safeParseUri.getAuthority());
        builder.path(str);
        return builder.build().toString();
    }

    public final String k() {
        return f40702b;
    }

    public final void m() {
        f40702b = null;
        f40703c = null;
    }
}
