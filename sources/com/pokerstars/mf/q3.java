package com.pokerstars.mf;

import com.pokerstars.mppoker.PKRPMFilter;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vf.q;

public final class q3 extends k3 {
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    public static final a f31551j = new a((DefaultConstructorMarker) null);

    /* renamed from: c  reason: collision with root package name */
    private final boolean f31552c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final PKRPMFilter f31553d;

    /* renamed from: e  reason: collision with root package name */
    private final String f31554e;

    /* renamed from: f  reason: collision with root package name */
    private final String f31555f;

    /* renamed from: g  reason: collision with root package name */
    private final boolean f31556g;
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private final String f31557h;

    /* renamed from: i  reason: collision with root package name */
    private final String f31558i;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final q3 a(@NotNull String str) {
            PKRPMFilter pKRPMFilter;
            String str2;
            boolean z10;
            String N = r.N(str, "poker-", "", false, 4, (Object) null);
            if (s.W(N, "pff-", false, 2, (Object) null)) {
                N = r.N(N, "pff-", "", false, 4, (Object) null);
                pKRPMFilter = PKRPMFilter.PKRPMF_PlayMoney;
            } else {
                pKRPMFilter = PKRPMFilter.PKRPMF_RealMoney;
            }
            PKRPMFilter pKRPMFilter2 = pKRPMFilter;
            boolean A = r.A(N, "/suggested", false, 2, (Object) null);
            int length = N.length();
            int i10 = 0;
            while (true) {
                if (i10 >= length) {
                    i10 = -1;
                    break;
                }
                if (N.charAt(i10) == '/') {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10) {
                    break;
                }
                i10++;
            }
            if (i10 >= 0) {
                str2 = N.substring(0, i10);
            } else {
                str2 = N;
            }
            String N2 = r.N(str, "poker-", "", false, 4, (Object) null);
            q qVar = q.f40310c;
            return new q3(str2, A, pKRPMFilter2, qVar.z(N2), qVar.G(N2), (DefaultConstructorMarker) null);
        }
    }

    private q3(String str, boolean z10, PKRPMFilter pKRPMFilter, String str2, String str3) {
        super(str);
        boolean z11;
        String str4;
        this.f31552c = z10;
        this.f31553d = pKRPMFilter;
        this.f31554e = str2;
        this.f31555f = str3;
        if (pKRPMFilter == PKRPMFilter.PKRPMF_PlayMoney) {
            z11 = true;
        } else {
            z11 = false;
        }
        this.f31556g = z11;
        if (z11) {
            str4 = "pff-";
        } else {
            str4 = "";
        }
        String str5 = "poker-" + str4 + str;
        this.f31557h = str5;
        String str6 = null;
        if (s.W(str5, "-mtt", false, 2, (Object) null)) {
            str6 = "mtt";
        } else if (s.W(str5, "-sng", false, 2, (Object) null)) {
            str6 = "sng";
        } else if (s.W(str5, "-cash", false, 2, (Object) null)) {
            str6 = "cash";
        } else if (s.W(str5, "-sag", false, 2, (Object) null)) {
            str6 = "sag";
        }
        this.f31558i = str6;
    }

    public /* synthetic */ q3(String str, boolean z10, PKRPMFilter pKRPMFilter, String str2, String str3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, z10, pKRPMFilter, str2, str3);
    }

    public final String c() {
        return this.f31558i;
    }

    public final String d() {
        return this.f31554e;
    }

    @NotNull
    public final PKRPMFilter e() {
        return this.f31553d;
    }

    public boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        Class<q3> cls2 = q3.class;
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.a(cls2, cls) || !super.equals(obj)) {
            return false;
        }
        q3 q3Var = (q3) obj;
        if (this.f31552c == q3Var.f31552c && this.f31553d == q3Var.f31553d) {
            return true;
        }
        return false;
    }

    @NotNull
    public final String f() {
        return this.f31557h;
    }

    public final boolean g() {
        return this.f31556g;
    }

    public final boolean h() {
        return this.f31552c;
    }

    public int hashCode() {
        return (((super.hashCode() * 31) + androidx.privacysandbox.ads.adservices.topics.a.a(this.f31552c)) * 31) + this.f31553d.hashCode();
    }

    public final String i() {
        return this.f31555f;
    }
}
