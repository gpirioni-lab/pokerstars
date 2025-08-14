package com.pokerstars.mf;

import com.pokerstars.mpsrv.PYRDownloadSource;
import java.util.Locale;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ld.e1;
import org.jetbrains.annotations.NotNull;

public class w {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public static final a f31748c;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public static String f31749d = "1.0.0";
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public static int f31750e = 1;

    /* renamed from: f  reason: collision with root package name */
    public static boolean f31751f;
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    public static final String f31752g;
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    public static final String f31753h;
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public static final boolean f31754i = false;
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public static final boolean f31755j = false;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    public static final String f31756k = "playStore";
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    public static final String f31757l = "";
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: m  reason: collision with root package name */
    public static final String f31758m;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: n  reason: collision with root package name */
    public static String f31759n = "";
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    public static String f31760o = "";
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private String f31761a = "1.0.0";

    /* renamed from: b  reason: collision with root package name */
    private int f31762b = 1;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final String[] h() {
            String[] strArr = e1.f26600a;
            return strArr == null ? new String[0] : strArr;
        }

        @NotNull
        public final String a() {
            return w.f31759n;
        }

        @NotNull
        public final String b() {
            return w.f31757l;
        }

        @NotNull
        public final String c() {
            return w.f31758m;
        }

        @NotNull
        public final PYRDownloadSource d() {
            return PYRDownloadSource.PYRD_GooglePlay;
        }

        @NotNull
        public final String e() {
            boolean z10;
            if (!l()) {
                return "PR";
            }
            String r10 = f4.f31157e.a().r("mfprefs_environment");
            if (r10.length() == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                return "PR";
            }
            return r10;
        }

        @NotNull
        public final String f() {
            return w.f31760o;
        }

        @NotNull
        public final String g() {
            return w.f31756k;
        }

        public final int i() {
            w b10 = ff.a.f38392a.a().b();
            return b10 != null ? b10.m() : w.f31750e;
        }

        /* JADX WARNING: Code restructure failed: missing block: B:2:0x000c, code lost:
            r0 = r0.n();
         */
        @org.jetbrains.annotations.NotNull
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.String j() {
            /*
                r1 = this;
                ff.a$a r0 = ff.a.f38392a
                ff.b r0 = r0.a()
                com.pokerstars.mf.w r0 = r0.b()
                if (r0 == 0) goto L_0x0012
                java.lang.String r0 = r0.n()
                if (r0 != 0) goto L_0x0016
            L_0x0012:
                java.lang.String r0 = com.pokerstars.mf.w.f31749d
            L_0x0016:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.pokerstars.mf.w.a.j():java.lang.String");
        }

        public final boolean k() {
            if (r() && (q() || n())) {
                if (h().length == 0) {
                    return true;
                }
            }
            return false;
        }

        public final boolean l() {
            return w.f31755j;
        }

        public final boolean m() {
            return w.f31754i;
        }

        public final boolean n() {
            return false;
        }

        public final boolean o() {
            return !(h().length == 0);
        }

        public final boolean p() {
            return d() == PYRDownloadSource.PYRD_PokerStars && r();
        }

        public final boolean q() {
            return false;
        }

        public final boolean r() {
            if (r.B("PR", e(), true)) {
                return true;
            }
            return (h().length == 0) ^ true;
        }

        public final boolean s() {
            return true;
        }

        public final void t(@NotNull String str) {
            w.f31759n = str;
        }

        public final void u(@NotNull String str) {
            w.f31760o = str;
        }
    }

    static {
        String str;
        a aVar = new a((DefaultConstructorMarker) null);
        f31748c = aVar;
        Locale locale = Locale.ROOT;
        if (Intrinsics.a("uk".toLowerCase(locale), "eu")) {
            str = "com";
        } else {
            str = "uk".toLowerCase(locale);
        }
        f31752g = str;
        f31753h = "UK".toLowerCase(locale);
        String j10 = aVar.j();
        int i10 = aVar.i();
        f31758m = j10 + "." + i10;
    }

    @NotNull
    public static final String l() {
        return f31748c.a();
    }

    @NotNull
    public static final PYRDownloadSource o() {
        return f31748c.d();
    }

    @NotNull
    public static final String p() {
        return f31748c.e();
    }

    public static final int q() {
        return f31748c.i();
    }

    @NotNull
    public static final String r() {
        return f31748c.j();
    }

    public static final boolean s() {
        return f31748c.m();
    }

    public static final boolean t() {
        return f31748c.q();
    }

    public static final boolean u() {
        return f31748c.s();
    }

    public int m() {
        return this.f31762b;
    }

    @NotNull
    public String n() {
        return this.f31761a;
    }
}
