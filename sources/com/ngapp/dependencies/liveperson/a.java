package com.ngapp.dependencies.liveperson;

import androidx.fragment.app.Fragment;
import com.google.gson.JsonObject;
import com.ngapp.dependencies.liveperson.d;
import com.pokerstars.mf.a3;
import com.pokerstars.mf.e;
import com.pokerstars.mf.f;
import com.pokerstars.mf.g3;
import com.pokerstars.mf.y6;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import com.pokerstars.mpsrv.Authentication;
import hf.i;
import hf.u0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;

public final class a {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final a f21178a = new a();

    /* renamed from: com.ngapp.dependencies.liveperson.a$a  reason: collision with other inner class name */
    public /* synthetic */ class C0291a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f21179a;

        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        static {
            /*
                com.ngapp.dependencies.liveperson.d$d[] r0 = com.ngapp.dependencies.liveperson.d.C0293d.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.ngapp.dependencies.liveperson.d$d r1 = com.ngapp.dependencies.liveperson.d.C0293d.CAN_SHOW     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                com.ngapp.dependencies.liveperson.d$d r1 = com.ngapp.dependencies.liveperson.d.C0293d.NEED_LOGIN     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                f21179a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ngapp.dependencies.liveperson.a.C0291a.<clinit>():void");
        }
    }

    static final class b extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ d.e f21180l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(d.e eVar) {
            super(0);
            this.f21180l = eVar;
        }

        @NotNull
        public final String invoke() {
            d.e eVar = this.f21180l;
            return "handleLivePersonDeepLink() not handling request for deepLinkHandlingResult  " + eVar + StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX;
        }
    }

    static final class c extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        public static final c f21181l = new c();

        c() {
            super(0);
        }

        @NotNull
        public final String invoke() {
            return "Already showing Live Person - ignoring request";
        }
    }

    private a() {
    }

    public static final void a(@NotNull d.e eVar) {
        int i10 = C0291a.f21179a[eVar.a().ordinal()];
        String str = "sn.live_person_auth";
        if (i10 != 1) {
            if (i10 != 2) {
                a3.f(a3.f30956a, f21178a, f.LIVE_PERSON, (e) null, new f[]{f.DEEP_LINKS}, new b(eVar), 2, (Object) null);
                str = null;
            }
        } else if (!Authentication.isLoggedIn()) {
            str = "sn.live_person";
        }
        if (str != null) {
            String d10 = d.f21187l.d();
            if (d10 == null || !g3.W(d10)) {
                JsonObject J = u0.J(str, y6.b.DIALOG);
                J.addProperty("lpWebId", eVar.b());
                i.j().g((Fragment) null, J);
                return;
            }
            a3.f(a3.f30956a, f21178a, f.LIVE_PERSON, (e) null, new f[]{f.DEEP_LINKS}, c.f21181l, 2, (Object) null);
        }
    }
}
