package zf;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;
import zf.o;

public final class d implements o {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public static final a f40952b = new a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String f40953a = "dyn";

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static final class b extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ String f40954l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ String f40955m;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(String str, String str2) {
            super(0);
            this.f40954l = str;
            this.f40955m = str2;
        }

        @NotNull
        public final String invoke() {
            String str = this.f40954l;
            String str2 = this.f40955m;
            return "Is last digit in " + str + " matching: " + str2;
        }
    }

    static final class c extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        public static final c f40956l = new c();

        c() {
            super(0);
        }

        @NotNull
        public final String invoke() {
            return " isCurrentServerTimeWithinRange";
        }
    }

    @NotNull
    public String getKey() {
        return this.f40953a;
    }

    public boolean staticTransformer() {
        return o.a.a(this);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0086, code lost:
        if (zf.e.d(r0.substring(6)) <= 0) goto L_0x0088;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:260:?, code lost:
        return com.pokerstars.mpsrv.mpsrvConstants.PYRC2LTrue;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:58:0x0172, code lost:
        if (r1.k().size() == 1) goto L_0x008b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:61:0x017c, code lost:
        if (com.pokerstars.mf.h0.f31202a.n() != false) goto L_0x008b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:71:0x01ac, code lost:
        if (com.pokerstars.mf.MfRAMService.R1().Q4() != false) goto L_0x008b;
     */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.String transform(@org.jetbrains.annotations.NotNull java.lang.String r22) {
        /*
            r21 = this;
            r0 = r22
            java.lang.String r1 = "poker:"
            r7 = 0
            r8 = 2
            r9 = 0
            boolean r1 = kotlin.text.r.R(r0, r1, r7, r8, r9)
            java.lang.String r10 = ""
            r2 = 6
            java.lang.String r11 = "true"
            java.lang.String r12 = "false"
            r13 = 1
            if (r1 == 0) goto L_0x0047
            java.lang.String r0 = r0.substring(r2)
            java.lang.CharSequence r0 = kotlin.text.s.n1(r0)
            java.lang.String r10 = r0.toString()
            java.lang.String r0 = "ringGamesLobbyDown"
            boolean r0 = kotlin.jvm.internal.Intrinsics.a(r10, r0)
            if (r0 == 0) goto L_0x0034
            boolean r0 = com.pokerstars.mppoker.Lobby.isRingGamesLobbyAvailable()
            r0 = r0 ^ r13
            java.lang.String r10 = java.lang.String.valueOf(r0)
            goto L_0x065e
        L_0x0034:
            java.lang.String r0 = "mainLobbyDown"
            boolean r0 = kotlin.jvm.internal.Intrinsics.a(r10, r0)
            if (r0 == 0) goto L_0x065e
            boolean r0 = com.pokerstars.mppoker.Lobby.isMainLobbyAvailable()
            r0 = r0 ^ r13
            java.lang.String r10 = java.lang.String.valueOf(r0)
            goto L_0x065e
        L_0x0047:
            java.lang.String r1 = "or="
            boolean r1 = kotlin.text.r.R(r0, r1, r7, r8, r9)
            r3 = 3
            java.lang.String r14 = "|"
            if (r1 == 0) goto L_0x0076
            java.lang.String r15 = r0.substring(r3)
            java.lang.String[] r16 = new java.lang.String[]{r14}
            r17 = 0
            r18 = 0
            r19 = 6
            r20 = 0
            java.util.List r0 = kotlin.text.s.O0(r15, r16, r17, r18, r19, r20)
            com.google.gson.JsonArray r0 = zf.e.f(r0)
            zf.p$a r1 = zf.p.f40970e
            zf.p r1 = r1.a()
            java.lang.String r10 = r1.l(r0, r7)
            goto L_0x065e
        L_0x0076:
            java.lang.String r1 = "count:"
            boolean r1 = kotlin.text.r.R(r0, r1, r7, r8, r9)
            if (r1 == 0) goto L_0x008e
            java.lang.String r0 = r0.substring(r2)
            int r0 = zf.e.d(r0)
            if (r0 > 0) goto L_0x008b
        L_0x0088:
            r10 = r12
            goto L_0x065e
        L_0x008b:
            r10 = r11
            goto L_0x065e
        L_0x008e:
            java.lang.String r1 = "cached_count:"
            boolean r1 = kotlin.text.r.R(r0, r1, r7, r8, r9)
            if (r1 == 0) goto L_0x00af
            r1 = 13
            java.lang.String r0 = r0.substring(r1)
            int r1 = com.pokerstars.mf.s1.m(r0)
            int r0 = com.pokerstars.mf.s1.j(r0)
            if (r1 > 0) goto L_0x00a8
            if (r0 <= 0) goto L_0x00a9
        L_0x00a8:
            r7 = 1
        L_0x00a9:
            java.lang.String r10 = java.lang.String.valueOf(r7)
            goto L_0x065e
        L_0x00af:
            java.lang.String r1 = "vip:"
            boolean r1 = kotlin.text.r.R(r0, r1, r7, r8, r9)
            if (r1 == 0) goto L_0x0131
            r3 = 0
            r4 = 0
            r5 = 6
            r6 = 0
            java.lang.String r2 = ":"
            r1 = r22
            int r1 = kotlin.text.s.l0(r1, r2, r3, r4, r5, r6)
            int r1 = r1 + r13
            java.lang.String r0 = r0.substring(r1)
            java.util.Locale r1 = java.util.Locale.ROOT
            java.lang.String r2 = r0.toLowerCase(r1)
            java.lang.String[] r3 = new java.lang.String[]{r14}
            r5 = 0
            r6 = 6
            r7 = 0
            java.util.List r0 = kotlin.text.s.O0(r2, r3, r4, r5, r6, r7)
            com.pokerstars.mf.MfRAMService r1 = com.pokerstars.mf.MfRAMService.R1()
            java.util.Iterator r0 = r0.iterator()
        L_0x00e1:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L_0x065e
            java.lang.Object r2 = r0.next()
            java.lang.String r2 = (java.lang.String) r2
            com.pokerstars.mf.k1 r3 = com.pokerstars.mf.k1.VIP
            boolean r3 = r3.on()
            if (r3 == 0) goto L_0x00e1
            java.lang.String r3 = "casino"
            boolean r3 = kotlin.jvm.internal.Intrinsics.a(r2, r3)
            if (r3 == 0) goto L_0x0103
            boolean r3 = r1.J4()
            if (r3 != 0) goto L_0x012d
        L_0x0103:
            java.lang.String r3 = "poker"
            boolean r3 = kotlin.jvm.internal.Intrinsics.a(r2, r3)
            if (r3 == 0) goto L_0x0111
            boolean r3 = r1.K4()
            if (r3 != 0) goto L_0x012d
        L_0x0111:
            java.lang.String r3 = "sports"
            boolean r3 = kotlin.jvm.internal.Intrinsics.a(r2, r3)
            if (r3 == 0) goto L_0x011f
            boolean r3 = r1.L4()
            if (r3 != 0) goto L_0x012d
        L_0x011f:
            java.lang.String r3 = "app"
            boolean r2 = kotlin.jvm.internal.Intrinsics.a(r2, r3)
            if (r2 == 0) goto L_0x00e1
            boolean r2 = r1.K4()
            if (r2 == 0) goto L_0x00e1
        L_0x012d:
            java.lang.String r2 = "vip_"
            r10 = r2
            goto L_0x00e1
        L_0x0131:
            java.lang.String r1 = "cbg:"
            boolean r1 = kotlin.text.r.R(r0, r1, r7, r8, r9)
            if (r1 == 0) goto L_0x01b0
            r1 = 4
            java.lang.String r0 = r0.substring(r1)
            java.lang.CharSequence r0 = kotlin.text.s.n1(r0)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "visible"
            boolean r1 = kotlin.jvm.internal.Intrinsics.a(r0, r1)
            if (r1 == 0) goto L_0x0180
            com.pokerstars.mf.MfRAMService r0 = com.pokerstars.mf.MfRAMService.R1()
            boolean r0 = r0.Q4()
            com.pokerstars.mf.MfRAMService r1 = com.pokerstars.mf.MfRAMService.R1()
            boolean r1 = r1.M4()
            if (r1 != 0) goto L_0x0088
            if (r0 == 0) goto L_0x0174
            com.pokerstars.mf.h0 r1 = com.pokerstars.mf.h0.f31202a
            boolean r2 = r1.o()
            if (r2 == 0) goto L_0x0174
            java.util.List r1 = r1.k()
            int r1 = r1.size()
            if (r1 == r13) goto L_0x008b
        L_0x0174:
            if (r0 != 0) goto L_0x0088
            com.pokerstars.mf.h0 r0 = com.pokerstars.mf.h0.f31202a
            boolean r0 = r0.n()
            if (r0 == 0) goto L_0x0088
            goto L_0x008b
        L_0x0180:
            java.lang.String r1 = "visible_multi"
            boolean r0 = kotlin.jvm.internal.Intrinsics.a(r0, r1)
            if (r0 == 0) goto L_0x065e
            com.pokerstars.mf.MfRAMService r0 = com.pokerstars.mf.MfRAMService.R1()
            boolean r0 = r0.M4()
            if (r0 != 0) goto L_0x0088
            com.pokerstars.mf.h0 r0 = com.pokerstars.mf.h0.f31202a
            boolean r1 = r0.o()
            if (r1 == 0) goto L_0x0088
            java.util.List r0 = r0.k()
            int r0 = r0.size()
            if (r0 <= r13) goto L_0x0088
            com.pokerstars.mf.MfRAMService r0 = com.pokerstars.mf.MfRAMService.R1()
            boolean r0 = r0.Q4()
            if (r0 == 0) goto L_0x0088
            goto L_0x008b
        L_0x01b0:
            java.lang.String r1 = "hsp:"
            boolean r1 = kotlin.text.r.R(r0, r1, r7, r8, r9)
            if (r1 == 0) goto L_0x01f8
            java.lang.String r1 = ":"
            java.lang.String[] r2 = new java.lang.String[]{r1}
            r3 = 0
            r4 = 0
            r5 = 6
            r6 = 0
            r1 = r22
            java.util.List r0 = kotlin.text.s.O0(r1, r2, r3, r4, r5, r6)
            int r1 = r0.size()
            if (r1 < r8) goto L_0x0088
            java.lang.Object r0 = r0.get(r13)
            r1 = r0
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            java.lang.String[] r2 = new java.lang.String[]{r14}
            r3 = 0
            r4 = 0
            r5 = 6
            r6 = 0
            java.util.List r0 = kotlin.text.s.O0(r1, r2, r3, r4, r5, r6)
            java.util.Iterator r0 = r0.iterator()
        L_0x01e5:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x0088
            java.lang.Object r1 = r0.next()
            java.lang.String r1 = (java.lang.String) r1
            boolean r1 = com.pokerstars.mf.v1.d(r1, r7, r8, r9)
            if (r1 == 0) goto L_0x01e5
            return r11
        L_0x01f8:
            java.lang.String r1 = "license:"
            boolean r1 = kotlin.text.r.R(r0, r1, r7, r8, r9)
            if (r1 == 0) goto L_0x022a
            java.lang.String r0 = zf.e.e(r22)
            java.util.Locale r1 = java.util.Locale.ROOT
            java.lang.String r2 = r0.toLowerCase(r1)
            java.lang.String[] r3 = new java.lang.String[]{r14}
            r4 = 0
            r5 = 0
            r6 = 6
            r7 = 0
            java.util.List r0 = kotlin.text.s.O0(r2, r3, r4, r5, r6, r7)
            tf.q$a r1 = tf.q.f39874p0
            tf.q r1 = r1.c()
            java.lang.String r1 = r1.o()
            boolean r0 = r0.contains(r1)
            java.lang.String r10 = java.lang.String.valueOf(r0)
            goto L_0x065e
        L_0x022a:
            java.lang.String r1 = "country:"
            boolean r1 = kotlin.text.r.R(r0, r1, r7, r8, r9)
            if (r1 == 0) goto L_0x026c
            java.lang.String r15 = zf.e.e(r22)
            r18 = 0
            r19 = 4
            r20 = 0
            java.lang.String r16 = "UK"
            java.lang.String r17 = "GB|GG|GI|JE"
            java.lang.String r0 = kotlin.text.r.L(r15, r16, r17, r18, r19, r20)
            java.lang.String r0 = zf.e.e(r0)
            java.util.Locale r1 = java.util.Locale.ROOT
            java.lang.String r2 = r0.toUpperCase(r1)
            java.lang.String[] r3 = new java.lang.String[]{r14}
            r4 = 0
            r5 = 0
            r6 = 6
            r7 = 0
            java.util.List r0 = kotlin.text.s.O0(r2, r3, r4, r5, r6, r7)
            com.pokerstars.mf.MfRAMService r1 = com.pokerstars.mf.MfRAMService.R1()
            java.lang.String r1 = r1.G2()
            boolean r0 = r0.contains(r1)
            java.lang.String r10 = java.lang.String.valueOf(r0)
            goto L_0x065e
        L_0x026c:
            java.lang.String r1 = "filter:installId|"
            boolean r1 = kotlin.text.r.R(r0, r1, r7, r8, r9)
            if (r1 == 0) goto L_0x02ba
            r1 = 17
            java.lang.String r1 = r0.substring(r1)
            java.lang.String r2 = com.pokerstars.mpsrv.Configuration.getInstallId()
            r3 = 16
            int r3 = kotlin.text.CharsKt__CharJVMKt.checkRadix(r3)
            long r2 = java.lang.Long.parseLong(r2, r3)
            java.lang.String r2 = java.lang.String.valueOf(r2)
            java.lang.Character r3 = kotlin.text.u.y1(r2)
            if (r3 == 0) goto L_0x029d
            r3.charValue()
            char r3 = r3.charValue()
            boolean r7 = kotlin.text.s.V(r1, r3, r7, r8, r9)
        L_0x029d:
            com.pokerstars.mf.a3 r9 = com.pokerstars.mf.a3.f30956a
            com.pokerstars.mf.f r10 = com.pokerstars.mf.f.VISIBILITY
            if (r7 == 0) goto L_0x02a6
            com.pokerstars.mf.e r1 = com.pokerstars.mf.e.SUCCESS
            goto L_0x02a8
        L_0x02a6:
            com.pokerstars.mf.e r1 = com.pokerstars.mf.e.ERROR
        L_0x02a8:
            r11 = r1
            r12 = 0
            zf.d$b r13 = new zf.d$b
            r13.<init>(r2, r0)
            r14 = 4
            r15 = 0
            r8 = r9
            com.pokerstars.mf.a3.v(r8, r9, r10, r11, r12, r13, r14, r15)
            java.lang.String r0 = java.lang.String.valueOf(r7)
            return r0
        L_0x02ba:
            java.lang.String r1 = "dtRange:"
            boolean r1 = kotlin.text.r.R(r0, r1, r7, r8, r9)
            if (r1 == 0) goto L_0x0344
            java.lang.String r1 = zf.e.e(r22)
            java.util.Locale r2 = java.util.Locale.ROOT
            java.lang.String r15 = r1.toLowerCase(r2)
            java.lang.String[] r16 = new java.lang.String[]{r14}
            r17 = 0
            r18 = 0
            r19 = 6
            r20 = 0
            java.util.List r1 = kotlin.text.s.O0(r15, r16, r17, r18, r19, r20)
            int r2 = r1.size()
            java.lang.String r3 = "Invalid format for `dtRange:` transformer: "
            if (r2 != r8) goto L_0x0331
            java.lang.Object r0 = r1.get(r7)     // Catch:{ Exception -> 0x0319 }
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ Exception -> 0x0319 }
            long r4 = java.lang.Long.parseLong(r0)     // Catch:{ Exception -> 0x0319 }
            java.lang.Object r0 = r1.get(r13)     // Catch:{ Exception -> 0x0319 }
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ Exception -> 0x0319 }
            long r0 = java.lang.Long.parseLong(r0)     // Catch:{ Exception -> 0x0319 }
            boolean r0 = ag.u.a(r4, r0)     // Catch:{ Exception -> 0x0319 }
            com.pokerstars.mf.a3 r14 = com.pokerstars.mf.a3.f30956a     // Catch:{ Exception -> 0x0319 }
            com.pokerstars.mf.f r15 = com.pokerstars.mf.f.GENERAL     // Catch:{ Exception -> 0x0319 }
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r0)     // Catch:{ Exception -> 0x0319 }
            com.pokerstars.mf.e r16 = com.pokerstars.mf.a3.q(r1)     // Catch:{ Exception -> 0x0319 }
            r17 = 0
            zf.d$c r18 = zf.d.c.f40956l     // Catch:{ Exception -> 0x0319 }
            r19 = 4
            r20 = 0
            r13 = r14
            com.pokerstars.mf.a3.v(r13, r14, r15, r16, r17, r18, r19, r20)     // Catch:{ Exception -> 0x0319 }
            java.lang.String r0 = java.lang.String.valueOf(r0)     // Catch:{ Exception -> 0x0319 }
            return r0
        L_0x0319:
            r0 = move-exception
            java.lang.String r0 = r0.getMessage()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r3)
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            we.j.b(r0, r9, r8, r9)
            return r12
        L_0x0331:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r3)
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            we.j.b(r0, r9, r8, r9)
            return r12
        L_0x0344:
            java.lang.String r1 = "isSearchEnabled"
            boolean r1 = kotlin.jvm.internal.Intrinsics.a(r0, r1)
            if (r1 == 0) goto L_0x035c
            com.pokerstars.casinog.fragments.x7$b r0 = com.pokerstars.casinog.fragments.x7.A0
            com.pokerstars.casinog.fragments.x7 r0 = r0.c()
            boolean r0 = r0.L1()
            java.lang.String r10 = java.lang.String.valueOf(r0)
            goto L_0x065e
        L_0x035c:
            java.lang.String r1 = "license"
            boolean r1 = kotlin.jvm.internal.Intrinsics.a(r0, r1)
            if (r1 == 0) goto L_0x0376
            tf.q$a r0 = tf.q.f39874p0
            tf.q r0 = r0.c()
            java.lang.String r0 = r0.o()
            java.util.Locale r1 = java.util.Locale.ROOT
            java.lang.String r10 = r0.toUpperCase(r1)
            goto L_0x065e
        L_0x0376:
            java.lang.String r1 = "currentTabSelected"
            boolean r1 = kotlin.jvm.internal.Intrinsics.a(r0, r1)
            if (r1 == 0) goto L_0x0386
            com.pokerstars.casinog.fragments.x7$b r0 = com.pokerstars.casinog.fragments.x7.A0
            java.lang.String r10 = r0.a()
            goto L_0x065e
        L_0x0386:
            java.lang.String r1 = "orientation"
            boolean r1 = kotlin.jvm.internal.Intrinsics.a(r0, r1)
            if (r1 == 0) goto L_0x039c
            boolean r0 = we.g0.z()
            if (r0 == 0) goto L_0x0398
            java.lang.String r10 = "portrait"
            goto L_0x065e
        L_0x0398:
            java.lang.String r10 = "landscape"
            goto L_0x065e
        L_0x039c:
            java.lang.String r1 = "hasPendingGames"
            boolean r1 = kotlin.jvm.internal.Intrinsics.a(r0, r1)
            if (r1 == 0) goto L_0x03b4
            com.pokerstars.casinog.fragments.x7$b r0 = com.pokerstars.casinog.fragments.x7.A0
            com.pokerstars.casinog.fragments.x7 r0 = r0.c()
            boolean r0 = r0.E1()
            java.lang.String r10 = java.lang.String.valueOf(r0)
            goto L_0x065e
        L_0x03b4:
            java.lang.String r1 = "withGamesControlCenter"
            boolean r1 = kotlin.jvm.internal.Intrinsics.a(r0, r1)
            if (r1 == 0) goto L_0x03cc
            com.pokerstars.casinog.fragments.x7$b r0 = com.pokerstars.casinog.fragments.x7.A0
            com.pokerstars.casinog.fragments.x7 r0 = r0.c()
            boolean r0 = r0.e2()
            java.lang.String r10 = java.lang.String.valueOf(r0)
            goto L_0x065e
        L_0x03cc:
            java.lang.String r1 = "withIAP"
            boolean r1 = kotlin.jvm.internal.Intrinsics.a(r0, r1)
            if (r1 == 0) goto L_0x03e0
            com.pokerstars.mf.k1 r0 = com.pokerstars.mf.k1.IAP
            boolean r0 = r0.on()
            java.lang.String r10 = java.lang.String.valueOf(r0)
            goto L_0x065e
        L_0x03e0:
            java.lang.String r1 = "hasBonusCash"
            boolean r1 = kotlin.jvm.internal.Intrinsics.a(r0, r1)
            if (r1 == 0) goto L_0x03ff
            com.pokerstars.mf.MfRAMService r0 = com.pokerstars.mf.MfRAMService.R1()
            boolean r0 = r0.x3()
            if (r0 == 0) goto L_0x03f9
            boolean r0 = com.pokerstars.mf.v1.f()
            if (r0 == 0) goto L_0x03f9
            r7 = 1
        L_0x03f9:
            java.lang.String r10 = java.lang.String.valueOf(r7)
            goto L_0x065e
        L_0x03ff:
            java.lang.String r1 = "withSnowplowDefault"
            boolean r1 = kotlin.jvm.internal.Intrinsics.a(r0, r1)
            java.lang.String r2 = "kBusinessEventsEndPoint"
            if (r1 == 0) goto L_0x041c
            com.pokerstars.mf.f4$b r0 = com.pokerstars.mf.f4.f31157e
            com.pokerstars.mf.f4 r0 = r0.a()
            int r0 = r0.m(r2)
            if (r0 != 0) goto L_0x0416
            r7 = 1
        L_0x0416:
            java.lang.String r10 = java.lang.String.valueOf(r7)
            goto L_0x065e
        L_0x041c:
            java.lang.String r1 = "withSnowplowKibana"
            boolean r1 = kotlin.jvm.internal.Intrinsics.a(r0, r1)
            if (r1 == 0) goto L_0x0437
            com.pokerstars.mf.f4$b r0 = com.pokerstars.mf.f4.f31157e
            com.pokerstars.mf.f4 r0 = r0.a()
            int r0 = r0.m(r2)
            if (r0 != r13) goto L_0x0431
            r7 = 1
        L_0x0431:
            java.lang.String r10 = java.lang.String.valueOf(r7)
            goto L_0x065e
        L_0x0437:
            java.lang.String r1 = "withSnowplowDatabricks"
            boolean r1 = kotlin.jvm.internal.Intrinsics.a(r0, r1)
            if (r1 == 0) goto L_0x0452
            com.pokerstars.mf.f4$b r0 = com.pokerstars.mf.f4.f31157e
            com.pokerstars.mf.f4 r0 = r0.a()
            int r0 = r0.m(r2)
            if (r0 != r8) goto L_0x044c
            r7 = 1
        L_0x044c:
            java.lang.String r10 = java.lang.String.valueOf(r7)
            goto L_0x065e
        L_0x0452:
            java.lang.String r1 = "withSnowplowProduction"
            boolean r1 = kotlin.jvm.internal.Intrinsics.a(r0, r1)
            if (r1 == 0) goto L_0x046d
            com.pokerstars.mf.f4$b r0 = com.pokerstars.mf.f4.f31157e
            com.pokerstars.mf.f4 r0 = r0.a()
            int r0 = r0.m(r2)
            if (r0 != r3) goto L_0x0467
            r7 = 1
        L_0x0467:
            java.lang.String r10 = java.lang.String.valueOf(r7)
            goto L_0x065e
        L_0x046d:
            java.lang.String r1 = "withCNP"
            boolean r1 = kotlin.jvm.internal.Intrinsics.a(r0, r1)
            if (r1 == 0) goto L_0x0481
            com.pokerstars.mpsrv.PYRLicenseConfigFeature r0 = com.pokerstars.mpsrv.PYRLicenseConfigFeature.PYRLCF_CNP
            boolean r0 = com.pokerstars.mpsrv.Configuration.hasLicenseConfigFeature(r0)
            java.lang.String r10 = java.lang.String.valueOf(r0)
            goto L_0x065e
        L_0x0481:
            java.lang.String r1 = "betaFeatures"
            boolean r1 = kotlin.jvm.internal.Intrinsics.a(r0, r1)
            if (r1 == 0) goto L_0x0495
            if.a$a r0 = p002if.a.f38733a
            boolean r0 = r0.a()
            java.lang.String r10 = java.lang.String.valueOf(r0)
            goto L_0x065e
        L_0x0495:
            java.lang.String r1 = "withAddressPicker"
            boolean r1 = kotlin.jvm.internal.Intrinsics.a(r0, r1)
            if (r1 == 0) goto L_0x04a9
            com.pokerstars.mf.j4 r0 = com.pokerstars.mf.j4.f31247a
            boolean r0 = r0.G()
            java.lang.String r10 = java.lang.String.valueOf(r0)
            goto L_0x065e
        L_0x04a9:
            java.lang.String r1 = "withDepositLimits"
            boolean r1 = kotlin.jvm.internal.Intrinsics.a(r0, r1)
            if (r1 == 0) goto L_0x04bd
            com.pokerstars.mf.j4 r0 = com.pokerstars.mf.j4.f31247a
            boolean r0 = r0.O()
            java.lang.String r10 = java.lang.String.valueOf(r0)
            goto L_0x065e
        L_0x04bd:
            java.lang.String r1 = "withGamingLimits"
            boolean r1 = kotlin.jvm.internal.Intrinsics.a(r0, r1)
            if (r1 == 0) goto L_0x04d1
            com.pokerstars.mf.j4 r0 = com.pokerstars.mf.j4.f31247a
            boolean r0 = r0.S()
            java.lang.String r10 = java.lang.String.valueOf(r0)
            goto L_0x065e
        L_0x04d1:
            java.lang.String r1 = "withAlternativeDepositLimits"
            boolean r1 = kotlin.jvm.internal.Intrinsics.a(r0, r1)
            if (r1 == 0) goto L_0x04e5
            com.pokerstars.mf.j4 r0 = com.pokerstars.mf.j4.f31247a
            boolean r0 = r0.J()
            java.lang.String r10 = java.lang.String.valueOf(r0)
            goto L_0x065e
        L_0x04e5:
            java.lang.String r1 = "withPlaceOfBirthPicker"
            boolean r1 = kotlin.jvm.internal.Intrinsics.a(r0, r1)
            if (r1 == 0) goto L_0x04f9
            com.pokerstars.mf.j4 r0 = com.pokerstars.mf.j4.f31247a
            boolean r0 = r0.W()
            java.lang.String r10 = java.lang.String.valueOf(r0)
            goto L_0x065e
        L_0x04f9:
            java.lang.String r1 = "withChallengeQuestions"
            boolean r1 = kotlin.jvm.internal.Intrinsics.a(r0, r1)
            if (r1 == 0) goto L_0x050d
            com.pokerstars.mf.j4 r0 = com.pokerstars.mf.j4.f31247a
            boolean r0 = r0.L()
            java.lang.String r10 = java.lang.String.valueOf(r0)
            goto L_0x065e
        L_0x050d:
            java.lang.String r1 = "withProofOfID"
            boolean r1 = kotlin.jvm.internal.Intrinsics.a(r0, r1)
            if (r1 == 0) goto L_0x0521
            com.pokerstars.mf.j4 r0 = com.pokerstars.mf.j4.f31247a
            boolean r0 = r0.X()
            java.lang.String r10 = java.lang.String.valueOf(r0)
            goto L_0x065e
        L_0x0521:
            java.lang.String r1 = "withFiscalCode"
            boolean r1 = kotlin.jvm.internal.Intrinsics.a(r0, r1)
            if (r1 == 0) goto L_0x0535
            com.pokerstars.mf.j4 r0 = com.pokerstars.mf.j4.f31247a
            boolean r0 = r0.Q()
            java.lang.String r10 = java.lang.String.valueOf(r0)
            goto L_0x065e
        L_0x0535:
            java.lang.String r1 = "casinoDisabled"
            boolean r1 = kotlin.jvm.internal.Intrinsics.a(r0, r1)
            if (r1 == 0) goto L_0x0549
            com.pokerstars.mf.k1 r0 = com.pokerstars.mf.k1.CASINO_DISABLED
            boolean r0 = r0.on()
            java.lang.String r10 = java.lang.String.valueOf(r0)
            goto L_0x065e
        L_0x0549:
            java.lang.String r1 = "bannerLanguage"
            boolean r1 = kotlin.jvm.internal.Intrinsics.a(r0, r1)
            if (r1 == 0) goto L_0x055b
            com.pokerstars.mf.MfRAMService r0 = com.pokerstars.mf.MfRAMService.R1()
            java.lang.String r10 = r0.t1()
            goto L_0x065e
        L_0x055b:
            java.lang.String r1 = "pnrActive"
            boolean r1 = kotlin.jvm.internal.Intrinsics.a(r0, r1)
            if (r1 == 0) goto L_0x056f
            com.pokerstars.mf.k1 r0 = com.pokerstars.mf.k1.PROMOTION_AND_REWARDS
            boolean r0 = r0.on()
            java.lang.String r10 = java.lang.String.valueOf(r0)
            goto L_0x065e
        L_0x056f:
            java.lang.String r1 = "brandMigrationMaintenanceEnabled"
            boolean r1 = kotlin.jvm.internal.Intrinsics.a(r0, r1)
            if (r1 == 0) goto L_0x0583
            com.pokerstars.mf.k1 r0 = com.pokerstars.mf.k1.BRAND_MIGRATION_MAINTENANCE_ENABLED
            boolean r0 = r0.on()
            java.lang.String r10 = java.lang.String.valueOf(r0)
            goto L_0x065e
        L_0x0583:
            java.lang.String r1 = "brandMigrationActivated"
            boolean r1 = kotlin.jvm.internal.Intrinsics.a(r0, r1)
            if (r1 == 0) goto L_0x0599
            com.pokerstars.mf.MfRAMService r0 = com.pokerstars.mf.MfRAMService.R1()
            boolean r0 = r0.Y2()
            java.lang.String r10 = java.lang.String.valueOf(r0)
            goto L_0x065e
        L_0x0599:
            java.lang.String r1 = "withBonusScreen"
            boolean r1 = kotlin.jvm.internal.Intrinsics.a(r0, r1)
            if (r1 == 0) goto L_0x05bb
            java.lang.Boolean r0 = wf.u.f40751c
            if (r0 == 0) goto L_0x05aa
            boolean r0 = r0.booleanValue()
            goto L_0x05ab
        L_0x05aa:
            r0 = 0
        L_0x05ab:
            java.lang.String r1 = "swc-affiliate-bonus"
            boolean r1 = com.pokerstars.mf.v1.d(r1, r7, r8, r9)
            if (r0 != 0) goto L_0x05b5
            if (r1 == 0) goto L_0x05b6
        L_0x05b5:
            r7 = 1
        L_0x05b6:
            java.lang.String r0 = java.lang.String.valueOf(r7)
            return r0
        L_0x05bb:
            java.lang.String r1 = "withSwcDepositVariant"
            boolean r1 = kotlin.jvm.internal.Intrinsics.a(r0, r1)
            if (r1 == 0) goto L_0x05d4
            com.pokerstars.mf.j4 r0 = com.pokerstars.mf.j4.f31247a
            le.m r0 = r0.p()
            le.m r1 = le.m.StarsWebCashier
            if (r0 != r1) goto L_0x05ce
            r7 = 1
        L_0x05ce:
            java.lang.String r10 = java.lang.String.valueOf(r7)
            goto L_0x065e
        L_0x05d4:
            java.lang.String r1 = "depositLimitsSet"
            boolean r1 = kotlin.jvm.internal.Intrinsics.a(r0, r1)
            if (r1 == 0) goto L_0x05e8
            wf.z r0 = wf.z.f40782a
            boolean r0 = r0.h()
            java.lang.String r10 = java.lang.String.valueOf(r0)
            goto L_0x065e
        L_0x05e8:
            java.lang.String r1 = "isVulnerablePlayer"
            boolean r1 = kotlin.jvm.internal.Intrinsics.a(r0, r1)
            if (r1 == 0) goto L_0x05fb
            wf.n0 r0 = wf.n0.f40665a
            boolean r0 = r0.i()
            java.lang.String r10 = java.lang.String.valueOf(r0)
            goto L_0x065e
        L_0x05fb:
            java.lang.String r1 = "withSwcDeposit"
            boolean r1 = kotlin.jvm.internal.Intrinsics.a(r0, r1)
            if (r1 == 0) goto L_0x060e
            com.pokerstars.mf.k1 r0 = com.pokerstars.mf.k1.SW_DEPOSIT
            boolean r0 = r0.on()
            java.lang.String r10 = java.lang.String.valueOf(r0)
            goto L_0x065e
        L_0x060e:
            java.lang.String r1 = "migrationTarget:"
            boolean r1 = kotlin.text.r.R(r0, r1, r7, r8, r9)
            if (r1 == 0) goto L_0x0645
            java.lang.String r0 = zf.e.e(r22)
            java.util.Locale r1 = java.util.Locale.ROOT
            java.lang.String r2 = r0.toLowerCase(r1)
            java.lang.String[] r3 = new java.lang.String[]{r14}
            r4 = 0
            r5 = 0
            r6 = 6
            r7 = 0
            java.util.List r0 = kotlin.text.s.O0(r2, r3, r4, r5, r6, r7)
            tf.q$a r1 = tf.q.f39874p0
            com.pokerstars.mpsrv.PYRLicense r2 = com.pokerstars.mpsrv.Authentication.getMigrationTargetSiteId()
            tf.q r1 = r1.a(r2)
            if (r1 == 0) goto L_0x0088
            java.lang.String r1 = r1.o()
            boolean r0 = r0.contains(r1)
            java.lang.String r0 = java.lang.String.valueOf(r0)
            return r0
        L_0x0645:
            com.pokerstars.mf.MfLobbyService r1 = com.pokerstars.mf.MfLobbyService.n1()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "dyn."
            r2.append(r3)
            r2.append(r0)
            java.lang.String r2 = r2.toString()
            java.lang.String r10 = r1.H0(r2, r0)
        L_0x065e:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: zf.d.transform(java.lang.String):java.lang.String");
    }
}
