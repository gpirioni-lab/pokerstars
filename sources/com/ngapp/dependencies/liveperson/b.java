package com.ngapp.dependencies.liveperson;

import android.net.Uri;
import androidx.fragment.app.Fragment;
import com.google.gson.JsonObject;
import com.ngapp.dependencies.liveperson.d;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.a3;
import com.pokerstars.mf.e;
import com.pokerstars.mf.f;
import com.pokerstars.mf.k1;
import com.pokerstars.mf.v6;
import com.pokerstars.mf.w1;
import com.pokerstars.mpsrv.UserInfo;
import gf.h;
import hf.i;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;
import we.g0;

public final class b implements h {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final b f21182a = new b();

    /* renamed from: b  reason: collision with root package name */
    private static d f21183b;

    static final class a extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ String f21184l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(String str) {
            super(0);
            this.f21184l = str;
        }

        @NotNull
        public final String invoke() {
            String str = this.f21184l;
            return "Ignore deep link - Login to wrong user %s - should be " + str;
        }
    }

    private b() {
    }

    public void a(@NotNull Uri uri) {
        d.e x10;
        d c10 = c();
        if (c10 != null && (x10 = c10.x(uri)) != null) {
            a.a(x10);
        }
    }

    public void b(@NotNull v6 v6Var, Fragment fragment, @NotNull JsonObject jsonObject) {
        String N;
        UserInfo F2;
        if (!Intrinsics.a("sn.live_person_auth", v6Var.d()) || (N = w1.N(jsonObject.get("lpWebId"))) == null || Intrinsics.a(N, "LP_SHARED_NOT_LOGGED_IN_USER_NAME") || ((F2 = MfRAMService.R1().F2()) != null && Intrinsics.a(N, F2.getWebId()))) {
            String A = i.A(new e().K0(w1.z(jsonObject, "src")), v6Var, g0.F(), fragment, jsonObject);
            if (A != null) {
                d.f21187l.h(A);
                return;
            }
            return;
        }
        a3.M(a3.f30956a, this, f.LIVE_PERSON, (e) null, (f[]) null, new a(N), 6, (Object) null);
    }

    public final d c() {
        if (f21183b == null && k1.LIVE_PERSON.on()) {
            f21183b = new d();
        }
        return f21183b;
    }
}
