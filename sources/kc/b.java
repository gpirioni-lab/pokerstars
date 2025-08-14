package kc;

import android.content.Context;
import android.content.res.Resources;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.pokerstars.mf.w;
import com.pokerstars.mf.w1;
import gf.p;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.util.Locale;
import kotlin.jvm.internal.DefaultConstructorMarker;
import ld.f0;
import org.jetbrains.annotations.NotNull;
import uk.pokerstars.casino.R;
import we.j;
import we.p1;
import we.q0;

public final class b implements p {
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    public static final a f26461i = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public static b f26462j;

    /* renamed from: a  reason: collision with root package name */
    private JsonObject f26463a;

    /* renamed from: b  reason: collision with root package name */
    private String f26464b;

    /* renamed from: c  reason: collision with root package name */
    private String f26465c;

    /* renamed from: d  reason: collision with root package name */
    private String f26466d;

    /* renamed from: e  reason: collision with root package name */
    private String f26467e;

    /* renamed from: f  reason: collision with root package name */
    private String f26468f;

    /* renamed from: g  reason: collision with root package name */
    private String f26469g;

    /* renamed from: h  reason: collision with root package name */
    private String f26470h;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final b a() {
            return b(f0.y0());
        }

        @NotNull
        public final b b(@NotNull Context context) {
            b i10 = b.f26462j;
            if (i10 != null) {
                return i10;
            }
            b bVar = new b(context, (DefaultConstructorMarker) null);
            b.f26462j = bVar;
            return bVar;
        }
    }

    /* renamed from: kc.b$b  reason: collision with other inner class name */
    public static final class C0384b extends TypeToken<JsonObject> {
        C0384b() {
        }
    }

    private b(Context context) {
        try {
            JsonObject m10 = m(context.getResources(), R.raw.foundation_keys);
            if (m10 != null) {
                l(m10);
            }
        } catch (UnsupportedEncodingException unused) {
            j.f(false);
        }
    }

    public /* synthetic */ b(Context context, DefaultConstructorMarker defaultConstructorMarker) {
        this(context);
    }

    private final String k(String str, String str2) {
        boolean z10 = true;
        j.e(this.f26463a);
        j.f(p1.u(str));
        j.f(p1.u(str2));
        JsonObject u10 = w1.u(this.f26463a, "cfg");
        str2.toUpperCase(Locale.ROOT);
        JsonObject u11 = w1.u(u10, str);
        if (!j.e(u11)) {
            return str2;
        }
        String z11 = w1.z(u11, str2);
        if (z11 == null || !(!r.E(z11))) {
            z10 = false;
        }
        if (z10) {
            return z11;
        }
        return str2;
    }

    private final void l(JsonObject jsonObject) {
        JsonObject jsonObject2;
        this.f26463a = jsonObject;
        t(w1.z(jsonObject, "cfg.onetrust-endpoint"));
        JsonObject u10 = w1.u(this.f26463a, "production");
        String str = w.f31753h;
        String str2 = str + "-ps";
        if (!q0.d() || !u10.has(str2)) {
            jsonObject2 = null;
        } else {
            jsonObject2 = w1.u(u10, str2);
        }
        if (jsonObject2 == null) {
            jsonObject2 = w1.u(u10, str);
        }
        JsonObject u11 = w1.u(jsonObject2, "ua");
        n(w1.z(u11, "appkey"));
        o(w1.z(u11, "appsecret"));
        p(w1.z(w1.u(jsonObject2, "appsflyer"), "devkey"));
        r(w1.z(w1.u(jsonObject2, "ga"), "trackerid"));
        q(h("BRAND"));
        s(w1.z(w1.u(jsonObject2, "oneTrust"), RemoteConfigConstants.RequestFieldKey.APP_ID));
    }

    private final JsonObject m(Resources resources, int i10) {
        return (JsonObject) w1.k(new JsonReader(new InputStreamReader(resources.openRawResource(i10), p1.r())), new C0384b().getType());
    }

    public String a() {
        return this.f26465c;
    }

    public String b() {
        return this.f26468f;
    }

    public String c() {
        return this.f26467e;
    }

    public String d() {
        return this.f26470h;
    }

    public String e() {
        return this.f26466d;
    }

    public String f() {
        return this.f26464b;
    }

    public String g() {
        return this.f26469g;
    }

    @NotNull
    public String h(@NotNull String str) {
        return k("starscrm", str);
    }

    public void n(String str) {
        this.f26465c = str;
    }

    public void o(String str) {
        this.f26466d = str;
    }

    public void p(String str) {
        this.f26468f = str;
    }

    public void q(String str) {
        this.f26464b = str;
    }

    public void r(String str) {
        this.f26467e = str;
    }

    public void s(String str) {
        this.f26470h = str;
    }

    public void t(String str) {
        this.f26469g = str;
    }
}
