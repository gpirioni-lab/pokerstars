package zf;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

public final class a implements o {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public static final C0724a f40947b = new C0724a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String f40948a = com.sumsub.sentry.a.f32726h;

    /* renamed from: zf.a$a  reason: collision with other inner class name */
    public static final class C0724a {
        private C0724a() {
        }

        public /* synthetic */ C0724a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @NotNull
    public String getKey() {
        return this.f40948a;
    }

    public boolean staticTransformer() {
        return true;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:140:0x02d2, code lost:
        if (r12.equals(com.sumsub.sentry.Device.F) == false) goto L_0x038e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:142:0x02da, code lost:
        if (we.g0.F() == false) goto L_0x02df;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:144:0x02df, code lost:
        return "phone";
     */
    /* JADX WARNING: Code restructure failed: missing block: B:175:0x038e, code lost:
        r2 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:176:0x0396, code lost:
        if (kotlin.text.r.R(r12, "dpi", false, 2, (java.lang.Object) null) == false) goto L_0x03ad;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:179:0x03b3, code lost:
        if (kotlin.text.r.R(r12, "isAndroid", false, 2, (java.lang.Object) null) == false) goto L_0x03c3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:182:0x03cb, code lost:
        if (kotlin.text.r.R(r12, "isMemoryMB", false, 2, (java.lang.Object) null) == false) goto L_0x03da;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:185:0x03e0, code lost:
        if (kotlin.text.r.R(r12, "lessThanMB", false, 2, (java.lang.Object) null) == false) goto L_?;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:186:0x03e2, code lost:
        r12 = r12.substring(10);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:188:?, code lost:
        r0 = we.x0.a();
        r12 = java.lang.Integer.valueOf(r12);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:189:0x03ee, code lost:
        if (r12 == null) goto L_0x03f9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:190:0x03f0, code lost:
        r2 = java.lang.Long.valueOf((long) r12.intValue());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:193:0x03ff, code lost:
        if (r0 > r2.longValue()) goto L_0x0402;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:194:0x0402, code lost:
        r9 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:195:0x0403, code lost:
        r10 = r9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:209:?, code lost:
        return "small";
     */
    /* JADX WARNING: Code restructure failed: missing block: B:210:?, code lost:
        return "large";
     */
    /* JADX WARNING: Code restructure failed: missing block: B:223:?, code lost:
        return "";
     */
    /* JADX WARNING: Code restructure failed: missing block: B:227:?, code lost:
        return "tablet";
     */
    /* JADX WARNING: Code restructure failed: missing block: B:235:?, code lost:
        return ag.u.b(r12.substring(3), (long) we.g0.f28667a.H(ld.f0.y0()));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:236:?, code lost:
        return ag.u.b(r12.substring(9), (long) android.os.Build.VERSION.SDK_INT);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:237:?, code lost:
        return ag.u.b(r12.substring(10), we.x0.a());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:238:?, code lost:
        return r12;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0021, code lost:
        if (r12.equals("ndevice") == false) goto L_0x038e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:0x0119, code lost:
        if (kotlin.jvm.internal.Intrinsics.a(we.g0.v(), "small") != false) goto L_0x0142;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:59:0x0140, code lost:
        if (we.g0.D() != false) goto L_0x0142;
     */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.String transform(@org.jetbrains.annotations.NotNull java.lang.String r12) {
        /*
            r11 = this;
            int r0 = r12.hashCode()
            java.lang.String r1 = "large"
            java.lang.String r2 = ""
            r3 = 25
            r4 = 21
            r5 = 24
            r6 = 22
            java.lang.String r7 = "small"
            java.lang.String r8 = "tablet"
            r9 = 1
            r10 = 0
            switch(r0) {
                case -2092253689: goto L_0x0379;
                case -2007745357: goto L_0x036a;
                case -1973113450: goto L_0x0351;
                case -1898242715: goto L_0x033a;
                case -1881228167: goto L_0x0327;
                case -1776319535: goto L_0x0311;
                case -1613589672: goto L_0x02fb;
                case -1439500848: goto L_0x02e3;
                case -1335157162: goto L_0x02cc;
                case -1180235241: goto L_0x02b4;
                case -1138807375: goto L_0x02a4;
                case -1066751678: goto L_0x028e;
                case -934408293: goto L_0x0267;
                case -918046215: goto L_0x0251;
                case -913144249: goto L_0x023c;
                case -881377690: goto L_0x022a;
                case -879662505: goto L_0x0214;
                case -794301591: goto L_0x0202;
                case -794153116: goto L_0x01f0;
                case -794136500: goto L_0x01dc;
                case -417399155: goto L_0x01cc;
                case -404627987: goto L_0x01b8;
                case -365628080: goto L_0x01a0;
                case -316200534: goto L_0x018a;
                case -283509169: goto L_0x0176;
                case -191501435: goto L_0x0148;
                case 3215: goto L_0x0132;
                case 15429: goto L_0x011c;
                case 114691: goto L_0x00ff;
                case 95458899: goto L_0x00f1;
                case 219061880: goto L_0x00db;
                case 351608024: goto L_0x00c9;
                case 826681277: goto L_0x00b3;
                case 1018183954: goto L_0x009d;
                case 1018214546: goto L_0x0087;
                case 1326933013: goto L_0x0077;
                case 1349938173: goto L_0x0061;
                case 1375273301: goto L_0x0049;
                case 1550431503: goto L_0x0033;
                case 1680400190: goto L_0x0025;
                case 1800967236: goto L_0x001b;
                default: goto L_0x0019;
            }
        L_0x0019:
            goto L_0x038e
        L_0x001b:
            java.lang.String r0 = "ndevice"
            boolean r0 = r12.equals(r0)
            if (r0 != 0) goto L_0x02d6
            goto L_0x038e
        L_0x0025:
            java.lang.String r0 = "environmentName"
            boolean r0 = r12.equals(r0)
            if (r0 != 0) goto L_0x002f
            goto L_0x038e
        L_0x002f:
            java.lang.String r12 = "PR"
            goto L_0x0408
        L_0x0033:
            java.lang.String r0 = "isNougat_"
            boolean r0 = r12.equals(r0)
            if (r0 != 0) goto L_0x003d
            goto L_0x038e
        L_0x003d:
            int r12 = android.os.Build.VERSION.SDK_INT
            if (r12 != r5) goto L_0x0042
            goto L_0x0043
        L_0x0042:
            r9 = 0
        L_0x0043:
            java.lang.String r12 = java.lang.String.valueOf(r9)
            goto L_0x0408
        L_0x0049:
            java.lang.String r0 = "isLollipop"
            boolean r0 = r12.equals(r0)
            if (r0 != 0) goto L_0x0053
            goto L_0x038e
        L_0x0053:
            int r12 = android.os.Build.VERSION.SDK_INT
            if (r12 == r4) goto L_0x005b
            if (r12 != r6) goto L_0x005a
            goto L_0x005b
        L_0x005a:
            r9 = 0
        L_0x005b:
            java.lang.String r12 = java.lang.String.valueOf(r9)
            goto L_0x0408
        L_0x0061:
            java.lang.String r0 = "isLargeScreen"
            boolean r0 = r12.equals(r0)
            if (r0 != 0) goto L_0x006b
            goto L_0x038e
        L_0x006b:
            we.g0 r12 = we.g0.f28667a
            boolean r12 = r12.A()
            java.lang.String r12 = java.lang.String.valueOf(r12)
            goto L_0x0408
        L_0x0077:
            java.lang.String r0 = "serverVersion"
            boolean r0 = r12.equals(r0)
            if (r0 != 0) goto L_0x0081
            goto L_0x038e
        L_0x0081:
            java.lang.String r12 = com.pokerstars.mpsrv.Configuration.getServerVersion()
            goto L_0x0408
        L_0x0087:
            java.lang.String r0 = "showPlayMoneyGames"
            boolean r0 = r12.equals(r0)
            if (r0 != 0) goto L_0x0091
            goto L_0x038e
        L_0x0091:
            com.pokerstars.mf.k1 r12 = com.pokerstars.mf.k1.SHOW_PLAY_MONEY_GAMES
            boolean r12 = r12.on()
            java.lang.String r12 = java.lang.String.valueOf(r12)
            goto L_0x0408
        L_0x009d:
            java.lang.String r0 = "defaultEnvironment"
            boolean r0 = r12.equals(r0)
            if (r0 != 0) goto L_0x00a7
            goto L_0x038e
        L_0x00a7:
            com.pokerstars.mpsrv.PYREnvironment r12 = com.pokerstars.mf.g.f31173q
            int r12 = r12.ordinal()
            java.lang.String r12 = java.lang.String.valueOf(r12)
            goto L_0x0408
        L_0x00b3:
            java.lang.String r0 = "isNougat_MR1"
            boolean r0 = r12.equals(r0)
            if (r0 != 0) goto L_0x00bd
            goto L_0x038e
        L_0x00bd:
            int r12 = android.os.Build.VERSION.SDK_INT
            if (r12 != r3) goto L_0x00c2
            goto L_0x00c3
        L_0x00c2:
            r9 = 0
        L_0x00c3:
            java.lang.String r12 = java.lang.String.valueOf(r9)
            goto L_0x0408
        L_0x00c9:
            java.lang.String r0 = "version"
            boolean r0 = r12.equals(r0)
            if (r0 != 0) goto L_0x00d3
            goto L_0x038e
        L_0x00d3:
            com.pokerstars.mf.w$a r12 = com.pokerstars.mf.w.f31748c
            java.lang.String r12 = r12.j()
            goto L_0x0408
        L_0x00db:
            java.lang.String r0 = "withOneTrust"
            boolean r0 = r12.equals(r0)
            if (r0 != 0) goto L_0x00e5
            goto L_0x038e
        L_0x00e5:
            com.pokerstars.mf.k1 r12 = com.pokerstars.mf.k1.ONE_TRUST
            boolean r12 = r12.on()
            java.lang.String r12 = java.lang.String.valueOf(r12)
            goto L_0x0408
        L_0x00f1:
            java.lang.String r0 = "debug"
            boolean r0 = r12.equals(r0)
            if (r0 != 0) goto L_0x00fb
            goto L_0x038e
        L_0x00fb:
            java.lang.String r12 = "false"
            goto L_0x0408
        L_0x00ff:
            java.lang.String r0 = "tds"
            boolean r0 = r12.equals(r0)
            if (r0 != 0) goto L_0x0109
            goto L_0x038e
        L_0x0109:
            boolean r12 = we.g0.F()
            if (r12 == 0) goto L_0x0111
            goto L_0x02dc
        L_0x0111:
            java.lang.String r12 = we.g0.v()
            boolean r12 = kotlin.jvm.internal.Intrinsics.a(r12, r7)
            if (r12 == 0) goto L_0x0145
            goto L_0x0142
        L_0x011c:
            java.lang.String r0 = "shortlicense"
            boolean r0 = r12.equals(r0)
            if (r0 != 0) goto L_0x0126
            goto L_0x038e
        L_0x0126:
            tf.q$a r12 = tf.q.f39874p0
            tf.q r12 = r12.c()
            java.lang.String r12 = r12.o()
            goto L_0x0408
        L_0x0132:
            java.lang.String r0 = "ds"
            boolean r0 = r12.equals(r0)
            if (r0 != 0) goto L_0x013c
            goto L_0x038e
        L_0x013c:
            boolean r12 = we.g0.D()
            if (r12 == 0) goto L_0x0145
        L_0x0142:
            r12 = r7
            goto L_0x0408
        L_0x0145:
            r12 = r1
            goto L_0x0408
        L_0x0148:
            java.lang.String r0 = "feedback"
            boolean r0 = r12.equals(r0)
            if (r0 != 0) goto L_0x0152
            goto L_0x038e
        L_0x0152:
            com.pokerstars.mf.MfRAMService r12 = com.pokerstars.mf.MfRAMService.R1()
            boolean r12 = r12.B3()
            if (r12 == 0) goto L_0x016f
            com.pokerstars.mf.f4$b r12 = com.pokerstars.mf.f4.f31157e
            com.pokerstars.mf.f4 r12 = r12.a()
            java.lang.String r0 = "mfprefs_app_login_counter"
            long r0 = r12.n(r0)
            r2 = 8
            int r12 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r12 < 0) goto L_0x016f
            goto L_0x0170
        L_0x016f:
            r9 = 0
        L_0x0170:
            java.lang.String r12 = java.lang.String.valueOf(r9)
            goto L_0x0408
        L_0x0176:
            java.lang.String r0 = "tablet_device"
            boolean r0 = r12.equals(r0)
            if (r0 != 0) goto L_0x0180
            goto L_0x038e
        L_0x0180:
            boolean r12 = we.g0.F()
            java.lang.String r12 = java.lang.String.valueOf(r12)
            goto L_0x0408
        L_0x018a:
            java.lang.String r0 = "isLollipop_"
            boolean r0 = r12.equals(r0)
            if (r0 != 0) goto L_0x0194
            goto L_0x038e
        L_0x0194:
            int r12 = android.os.Build.VERSION.SDK_INT
            if (r12 != r4) goto L_0x0199
            goto L_0x019a
        L_0x0199:
            r9 = 0
        L_0x019a:
            java.lang.String r12 = java.lang.String.valueOf(r9)
            goto L_0x0408
        L_0x01a0:
            java.lang.String r0 = "isNougat"
            boolean r0 = r12.equals(r0)
            if (r0 != 0) goto L_0x01aa
            goto L_0x038e
        L_0x01aa:
            int r12 = android.os.Build.VERSION.SDK_INT
            if (r12 == r5) goto L_0x01b2
            if (r12 != r3) goto L_0x01b1
            goto L_0x01b2
        L_0x01b1:
            r9 = 0
        L_0x01b2:
            java.lang.String r12 = java.lang.String.valueOf(r9)
            goto L_0x0408
        L_0x01b8:
            java.lang.String r0 = "isTopCellExcludedDevice"
            boolean r0 = r12.equals(r0)
            if (r0 != 0) goto L_0x01c2
            goto L_0x038e
        L_0x01c2:
            boolean r12 = com.pokerstars.mf.b2.y()
            java.lang.String r12 = java.lang.String.valueOf(r12)
            goto L_0x0408
        L_0x01cc:
            java.lang.String r0 = "screenSize"
            boolean r0 = r12.equals(r0)
            if (r0 != 0) goto L_0x01d6
            goto L_0x038e
        L_0x01d6:
            java.lang.String r12 = we.g0.v()
            goto L_0x0408
        L_0x01dc:
            java.lang.String r0 = "appName"
            boolean r0 = r12.equals(r0)
            if (r0 != 0) goto L_0x01e6
            goto L_0x038e
        L_0x01e6:
            ld.f0 r12 = ld.f0.A0()
            java.lang.String r12 = r12.getAppName()
            goto L_0x0408
        L_0x01f0:
            java.lang.String r0 = "appMode"
            boolean r0 = r12.equals(r0)
            if (r0 != 0) goto L_0x01fa
            goto L_0x038e
        L_0x01fa:
            boolean r12 = com.pokerstars.mf.w.f31751f
            java.lang.String r12 = java.lang.String.valueOf(r12)
            goto L_0x0408
        L_0x0202:
            java.lang.String r0 = "appHost"
            boolean r0 = r12.equals(r0)
            if (r0 != 0) goto L_0x020c
            goto L_0x038e
        L_0x020c:
            com.pokerstars.mf.w$a r12 = com.pokerstars.mf.w.f31748c
            java.lang.String r12 = r12.g()
            goto L_0x0408
        L_0x0214:
            java.lang.String r0 = "withDynamicTabbar"
            boolean r0 = r12.equals(r0)
            if (r0 != 0) goto L_0x021e
            goto L_0x038e
        L_0x021e:
            com.pokerstars.mf.k1 r12 = com.pokerstars.mf.k1.DYNAMIC_TAB_BAR
            boolean r12 = r12.on()
            java.lang.String r12 = java.lang.String.valueOf(r12)
            goto L_0x0408
        L_0x022a:
            boolean r0 = r12.equals(r8)
            if (r0 != 0) goto L_0x0232
            goto L_0x038e
        L_0x0232:
            boolean r12 = we.g0.F()
            if (r12 == 0) goto L_0x027d
            java.lang.String r12 = "_ipad"
            goto L_0x0408
        L_0x023c:
            java.lang.String r0 = "phone_device"
            boolean r0 = r12.equals(r0)
            if (r0 != 0) goto L_0x0246
            goto L_0x038e
        L_0x0246:
            boolean r12 = we.g0.F()
            r12 = r12 ^ r9
            java.lang.String r12 = java.lang.String.valueOf(r12)
            goto L_0x0408
        L_0x0251:
            java.lang.String r0 = "withUSDynamicTabbar"
            boolean r0 = r12.equals(r0)
            if (r0 != 0) goto L_0x025b
            goto L_0x038e
        L_0x025b:
            com.pokerstars.mf.k1 r12 = com.pokerstars.mf.k1.US_DYNAMIC_TAB_BAR
            boolean r12 = r12.on()
            java.lang.String r12 = java.lang.String.valueOf(r12)
            goto L_0x0408
        L_0x0267:
            java.lang.String r0 = "retina"
            boolean r0 = r12.equals(r0)
            if (r0 != 0) goto L_0x0271
            goto L_0x038e
        L_0x0271:
            we.g0 r12 = we.g0.f28667a
            float r12 = r12.g()
            r0 = 1131413504(0x43700000, float:240.0)
            int r0 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
            if (r0 >= 0) goto L_0x0280
        L_0x027d:
            r12 = r2
            goto L_0x0408
        L_0x0280:
            r0 = 1137180672(0x43c80000, float:400.0)
            int r12 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
            if (r12 >= 0) goto L_0x028a
            java.lang.String r12 = "@2x"
            goto L_0x0408
        L_0x028a:
            java.lang.String r12 = "@3x"
            goto L_0x0408
        L_0x028e:
            java.lang.String r0 = "isLollipop_MR1"
            boolean r0 = r12.equals(r0)
            if (r0 != 0) goto L_0x0298
            goto L_0x038e
        L_0x0298:
            int r12 = android.os.Build.VERSION.SDK_INT
            if (r12 != r6) goto L_0x029d
            goto L_0x029e
        L_0x029d:
            r9 = 0
        L_0x029e:
            java.lang.String r12 = java.lang.String.valueOf(r9)
            goto L_0x0408
        L_0x02a4:
            java.lang.String r0 = "verticalBrand"
            boolean r0 = r12.equals(r0)
            if (r0 != 0) goto L_0x02ae
            goto L_0x038e
        L_0x02ae:
            java.lang.String r12 = com.pokerstars.mf.l1.f()
            goto L_0x0408
        L_0x02b4:
            java.lang.String r0 = "isOreo"
            boolean r0 = r12.equals(r0)
            if (r0 != 0) goto L_0x02be
            goto L_0x038e
        L_0x02be:
            int r12 = android.os.Build.VERSION.SDK_INT
            r0 = 26
            if (r12 != r0) goto L_0x02c5
            goto L_0x02c6
        L_0x02c5:
            r9 = 0
        L_0x02c6:
            java.lang.String r12 = java.lang.String.valueOf(r9)
            goto L_0x0408
        L_0x02cc:
            java.lang.String r0 = "device"
            boolean r0 = r12.equals(r0)
            if (r0 != 0) goto L_0x02d6
            goto L_0x038e
        L_0x02d6:
            boolean r12 = we.g0.F()
            if (r12 == 0) goto L_0x02df
        L_0x02dc:
            r12 = r8
            goto L_0x0408
        L_0x02df:
            java.lang.String r12 = "phone"
            goto L_0x0408
        L_0x02e3:
            java.lang.String r0 = "orientation"
            boolean r0 = r12.equals(r0)
            if (r0 != 0) goto L_0x02ed
            goto L_0x038e
        L_0x02ed:
            boolean r12 = we.g0.z()
            if (r12 == 0) goto L_0x02f7
            java.lang.String r12 = "portrait"
            goto L_0x0408
        L_0x02f7:
            java.lang.String r12 = "landscape"
            goto L_0x0408
        L_0x02fb:
            java.lang.String r0 = "language"
            boolean r0 = r12.equals(r0)
            if (r0 != 0) goto L_0x0305
            goto L_0x038e
        L_0x0305:
            java.lang.String r12 = ld.f0.E0()
            java.util.Locale r0 = java.util.Locale.ROOT
            java.lang.String r12 = r12.toLowerCase(r0)
            goto L_0x0408
        L_0x0311:
            java.lang.String r0 = "withBack2Lobby"
            boolean r0 = r12.equals(r0)
            if (r0 != 0) goto L_0x031b
            goto L_0x038e
        L_0x031b:
            com.pokerstars.mf.k1 r12 = com.pokerstars.mf.k1.BACK2LOBBY
            boolean r12 = r12.on()
            java.lang.String r12 = java.lang.String.valueOf(r12)
            goto L_0x0408
        L_0x0327:
            java.lang.String r0 = "isFromPlayStore"
            boolean r0 = r12.equals(r0)
            if (r0 != 0) goto L_0x0330
            goto L_0x038e
        L_0x0330:
            boolean r12 = we.q0.d()
            java.lang.String r12 = java.lang.String.valueOf(r12)
            goto L_0x0408
        L_0x033a:
            java.lang.String r0 = "isMarshmallow"
            boolean r0 = r12.equals(r0)
            if (r0 != 0) goto L_0x0343
            goto L_0x038e
        L_0x0343:
            int r12 = android.os.Build.VERSION.SDK_INT
            r0 = 23
            if (r12 != r0) goto L_0x034a
            goto L_0x034b
        L_0x034a:
            r9 = 0
        L_0x034b:
            java.lang.String r12 = java.lang.String.valueOf(r9)
            goto L_0x0408
        L_0x0351:
            java.lang.String r0 = "hasLeftBurger"
            boolean r0 = r12.equals(r0)
            if (r0 != 0) goto L_0x035a
            goto L_0x038e
        L_0x035a:
            tf.q$a r12 = tf.q.f39874p0
            tf.q r12 = r12.c()
            boolean r12 = r12.w()
            java.lang.String r12 = java.lang.String.valueOf(r12)
            goto L_0x0408
        L_0x036a:
            java.lang.String r0 = "screenHeight"
            boolean r0 = r12.equals(r0)
            if (r0 != 0) goto L_0x0373
            goto L_0x038e
        L_0x0373:
            java.lang.String r12 = we.g0.p()
            goto L_0x0408
        L_0x0379:
            java.lang.String r0 = "languageFull"
            boolean r0 = r12.equals(r0)
            if (r0 != 0) goto L_0x0382
            goto L_0x038e
        L_0x0382:
            java.lang.String r12 = ld.f0.D0()
            java.util.Locale r0 = java.util.Locale.ROOT
            java.lang.String r12 = r12.toLowerCase(r0)
            goto L_0x0408
        L_0x038e:
            java.lang.String r0 = "dpi"
            r1 = 2
            r2 = 0
            boolean r0 = kotlin.text.r.R(r12, r0, r10, r1, r2)
            if (r0 == 0) goto L_0x03ad
            r0 = 3
            java.lang.String r12 = r12.substring(r0)
            we.g0 r0 = we.g0.f28667a
            android.content.Context r1 = ld.f0.y0()
            int r0 = r0.H(r1)
            long r0 = (long) r0
            java.lang.String r12 = ag.u.b(r12, r0)
            goto L_0x0408
        L_0x03ad:
            java.lang.String r0 = "isAndroid"
            boolean r0 = kotlin.text.r.R(r12, r0, r10, r1, r2)
            if (r0 == 0) goto L_0x03c3
            r0 = 9
            java.lang.String r12 = r12.substring(r0)
            int r0 = android.os.Build.VERSION.SDK_INT
            long r0 = (long) r0
            java.lang.String r12 = ag.u.b(r12, r0)
            goto L_0x0408
        L_0x03c3:
            java.lang.String r0 = "isMemoryMB"
            boolean r0 = kotlin.text.r.R(r12, r0, r10, r1, r2)
            r3 = 10
            if (r0 == 0) goto L_0x03da
            java.lang.String r12 = r12.substring(r3)
            long r0 = we.x0.a()
            java.lang.String r12 = ag.u.b(r12, r0)
            goto L_0x0408
        L_0x03da:
            java.lang.String r0 = "lessThanMB"
            boolean r0 = kotlin.text.r.R(r12, r0, r10, r1, r2)
            if (r0 == 0) goto L_0x0408
            java.lang.String r12 = r12.substring(r3)
            long r0 = we.x0.a()     // Catch:{ NumberFormatException -> 0x0404 }
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)     // Catch:{ NumberFormatException -> 0x0404 }
            if (r12 == 0) goto L_0x03f9
            int r12 = r12.intValue()     // Catch:{ NumberFormatException -> 0x0404 }
            long r2 = (long) r12     // Catch:{ NumberFormatException -> 0x0404 }
            java.lang.Long r2 = java.lang.Long.valueOf(r2)     // Catch:{ NumberFormatException -> 0x0404 }
        L_0x03f9:
            long r2 = r2.longValue()     // Catch:{ NumberFormatException -> 0x0404 }
            int r12 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r12 > 0) goto L_0x0402
            goto L_0x0403
        L_0x0402:
            r9 = 0
        L_0x0403:
            r10 = r9
        L_0x0404:
            java.lang.String r12 = java.lang.String.valueOf(r10)
        L_0x0408:
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: zf.a.transform(java.lang.String):java.lang.String");
    }
}
