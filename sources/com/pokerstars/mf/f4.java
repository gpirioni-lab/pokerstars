package com.pokerstars.mf;

import android.content.SharedPreferences;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import com.pokerstars.mpsrv.Configuration;
import com.pokerstars.mpsrv.UserInfo;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import ld.f0;
import org.jetbrains.annotations.NotNull;
import sk.m;
import tf.q;
import vf.k0;
import we.j;
import we.p1;

public final class f4 extends i3<MfPreferencesDelegate> {
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    public static final b f31157e = new b((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    public static final m<f4> f31158f = o.a(a.f31162l);
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public static q f31159g;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final JsonObject f31160c;

    /* renamed from: d  reason: collision with root package name */
    private int f31161d;

    static final class a extends t implements Function0<f4> {

        /* renamed from: l  reason: collision with root package name */
        public static final a f31162l = new a();

        a() {
            super(0);
        }

        @NotNull
        /* renamed from: b */
        public final f4 invoke() {
            return new f4((DefaultConstructorMarker) null);
        }
    }

    public static final class b {

        public static final class a extends TypeToken<Map<String, ? extends String>> {
            a() {
            }
        }

        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final f4 a() {
            return (f4) f4.f31158f.getValue();
        }

        @NotNull
        public final Map<String, String> b(@NotNull String str) {
            String r10 = a().r(str);
            boolean z10 = true;
            if (!(!r.E(r10)) || w1.G(r10).size() <= 0) {
                z10 = false;
            }
            if (!z10) {
                return n0.i();
            }
            Map<String, String> map = (Map) w1.m(r10, new a().getType());
            if (map == null) {
                return n0.i();
            }
            return map;
        }

        public final void c(@NotNull String str, @NotNull Map<String, String> map) {
            a().C(str, w1.R(map));
        }

        public final void d(q qVar) {
            f4.f31159g = qVar;
        }
    }

    public static final class c extends i3<MfPreferencesDelegate>.a {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f31163b;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(f4 f4Var, String str) {
            super();
            this.f31163b = str;
        }

        /* renamed from: b */
        public void a(@NotNull MfPreferencesDelegate mfPreferencesDelegate) {
            mfPreferencesDelegate.c(this.f31163b);
        }
    }

    private f4() {
        boolean z10;
        JsonObject jsonObject = new JsonObject();
        this.f31160c = jsonObject;
        Boolean bool = Boolean.TRUE;
        jsonObject.addProperty("mfprefs_sounds_on", bool);
        jsonObject.addProperty("mfprefs_autoswitchtables_on", bool);
        String str = w.f31752g;
        int hashCode = str.hashCode();
        if (hashCode == 3201 ? !str.equals("de") : hashCode == 3248 ? !str.equals("eu") : !(hashCode == 98689 && str.equals("com"))) {
            z10 = false;
        } else {
            z10 = true;
        }
        jsonObject.addProperty("mfprefs_is_german_player", Boolean.valueOf(z10));
    }

    public /* synthetic */ f4(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public static /* synthetic */ boolean k(f4 f4Var, String str, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return f4Var.j(str, z10);
    }

    @NotNull
    public static final f4 l() {
        return f31157e.a();
    }

    private final SharedPreferences p() {
        return f0.y0().getSharedPreferences("mf_prefs_name", 0);
    }

    private final boolean q() {
        return this.f31161d > 0;
    }

    private final boolean u() {
        return k0.D() && k0.G();
    }

    private final void w(String str) {
        if (!q()) {
            f0.M.post(new e4(this, str));
        }
    }

    /* access modifiers changed from: private */
    public static final void x(f4 f4Var, String str) {
        f4Var.b(new c(f4Var, str));
    }

    public final void A(@NotNull String str, int i10) {
        if (((long) m(str)) != ((long) i10)) {
            p().edit().putInt(str, i10).apply();
            w(str);
        }
    }

    public final void B(@NotNull String str, long j10) {
        if (n(str) != j10) {
            p().edit().putLong(str, j10).apply();
            w(str);
        }
    }

    public final void C(@NotNull String str, @NotNull String str2) {
        String C = p1.C(p().getString(str, (String) null));
        String C2 = p1.C(str2);
        if (!Intrinsics.a(C2, C)) {
            p().edit().putString(str, C2).apply();
            if (Intrinsics.a("mfprefs_starsid", str) && !Intrinsics.a(C, C2)) {
                z("mfprefs_touchid_on", false);
            }
            w(str);
        }
    }

    public final void g() {
        this.f31161d++;
    }

    @NotNull
    public final q h() {
        String r10 = r("mfprefs_app_license");
        q qVar = f31159g;
        if (qVar != null && !Intrinsics.a(qVar.o(), r10)) {
            r10 = qVar.o();
        }
        q.a aVar = q.f39874p0;
        q b10 = aVar.b(r10);
        if (b10 == null) {
            return aVar.e();
        }
        return b10;
    }

    public final boolean i(@NotNull String str) {
        return k(this, str, false, 2, (Object) null);
    }

    public final boolean j(@NotNull String str, boolean z10) {
        switch (str.hashCode()) {
            case -398084399:
                if (str.equals("mfprefs_participate_in_upcoming_on")) {
                    UserInfo F2 = MfRAMService.R1().F2();
                    if (F2 != null) {
                        return F2.getParticipateInUpcomingLeaderBoards();
                    }
                    return false;
                }
                break;
            case 1608818724:
                if (str.equals("mfprefs_beta_features")) {
                    return p().getBoolean(str, false);
                }
                break;
            case 1706053938:
                if (str.equals("mfprefs_sounds_on")) {
                    return Configuration.isSoundOn();
                }
                break;
            case 2133313429:
                if (str.equals("mfprefs_table_theme_active")) {
                    return u();
                }
                break;
        }
        return p().getBoolean(str, w1.I(this.f31160c.get(str), z10));
    }

    public final int m(@NotNull String str) {
        return p().getInt(str, 0);
    }

    public final long n(@NotNull String str) {
        return o(str, 0);
    }

    public final long o(@NotNull String str, long j10) {
        return p().getLong(str, j10);
    }

    @NotNull
    public final String r(@NotNull String str) {
        String str2 = null;
        if (j.e(p())) {
            str2 = p().getString(str, (String) null);
        }
        return p1.C(str2);
    }

    public final boolean s(@NotNull String str) {
        return p().contains(str);
    }

    public final boolean t() {
        return n("mfprefs_app_login_counter") <= 0;
    }

    public final void v() {
        int i10 = this.f31161d;
        if (i10 > 0) {
            this.f31161d = i10 - 1;
        }
    }

    public final void y(@NotNull q qVar) {
        C("mfprefs_app_license", qVar.o());
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void z(@org.jetbrains.annotations.NotNull java.lang.String r4, boolean r5) {
        /*
            r3 = this;
            r0 = 0
            r1 = 2
            r2 = 0
            boolean r0 = k(r3, r4, r0, r1, r2)
            boolean r1 = r3.s(r4)
            if (r1 == 0) goto L_0x000f
            if (r0 == r5) goto L_0x0080
        L_0x000f:
            int r0 = r4.hashCode()
            switch(r0) {
                case -516701534: goto L_0x003d;
                case -398084399: goto L_0x0031;
                case 1706053938: goto L_0x0024;
                case 2133313429: goto L_0x0017;
                default: goto L_0x0016;
            }
        L_0x0016:
            goto L_0x006e
        L_0x0017:
            java.lang.String r0 = "mfprefs_table_theme_active"
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto L_0x0020
            goto L_0x006e
        L_0x0020:
            vf.k0.g0(r5)
            goto L_0x007d
        L_0x0024:
            java.lang.String r0 = "mfprefs_sounds_on"
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto L_0x002d
            goto L_0x006e
        L_0x002d:
            com.pokerstars.mpsrv.Configuration.setSound(r5)
            goto L_0x007d
        L_0x0031:
            java.lang.String r0 = "mfprefs_participate_in_upcoming_on"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L_0x006e
            com.pokerstars.mpsrv.Authentication.participateInUpcomingLeaderBoards(r5)
            goto L_0x007d
        L_0x003d:
            java.lang.String r0 = "mfprefs_geo_comply_emulator"
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto L_0x0046
            goto L_0x006e
        L_0x0046:
            android.content.SharedPreferences r0 = r3.p()
            android.content.SharedPreferences$Editor r0 = r0.edit()
            android.content.SharedPreferences$Editor r5 = r0.putBoolean(r4, r5)
            r5.apply()
            com.pokerstars.mf.MfRAMService r5 = com.pokerstars.mf.MfRAMService.R1()
            tf.q$a r0 = tf.q.f39874p0
            tf.q r1 = r0.c()
            r5.C6(r1)
            com.pokerstars.mf.MfRAMService r5 = com.pokerstars.mf.MfRAMService.R1()
            tf.q r0 = r0.c()
            r5.B6(r0)
            goto L_0x007d
        L_0x006e:
            android.content.SharedPreferences r0 = r3.p()
            android.content.SharedPreferences$Editor r0 = r0.edit()
            android.content.SharedPreferences$Editor r5 = r0.putBoolean(r4, r5)
            r5.apply()
        L_0x007d:
            r3.w(r4)
        L_0x0080:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pokerstars.mf.f4.z(java.lang.String, boolean):void");
    }
}
