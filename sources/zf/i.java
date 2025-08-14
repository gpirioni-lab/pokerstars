package zf;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import zf.o;

public final class i implements o {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public static final a f40963b = new a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String f40964a = "player";

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @NotNull
    public String getKey() {
        return this.f40964a;
    }

    public boolean staticTransformer() {
        return o.a.a(this);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:515:0x0c2e, code lost:
        if (kotlin.text.r.R(r12, "loginCount", false, 2, (java.lang.Object) null) == false) goto L_0x0c47;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:517:0x0c46, code lost:
        return ag.u.b(r12.substring(10), com.pokerstars.mf.f4.f31157e.a().n("mfprefs_app_login_counter"));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:519:0x0c4b, code lost:
        if (kotlin.text.r.R(r12, "pinStatus", false, 2, (java.lang.Object) null) == false) goto L_?;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:521:?, code lost:
        return zf.b.a.j(zf.b.f40949a, com.pokerstars.mpsrv.Authentication.getStarsPinStatus().name().substring(6), "pinStatus", r12, false, (java.lang.String) null, 24, (java.lang.Object) null);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:661:?, code lost:
        return "";
     */
    /* JADX WARNING: Code restructure failed: missing block: B:669:?, code lost:
        return r12;
     */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.String transform(@org.jetbrains.annotations.NotNull java.lang.String r12) {
        /*
            r11 = this;
            com.pokerstars.mf.MfRAMService r0 = com.pokerstars.mf.MfRAMService.R1()
            int r1 = r12.hashCode()
            r2 = 6
            java.lang.String r3 = "pinStatus"
            r4 = 0
            r5 = 2
            java.lang.String r6 = ""
            r7 = 0
            r9 = 1
            r10 = 0
            switch(r1) {
                case -2143499011: goto L_0x0c16;
                case -2053432374: goto L_0x0c0d;
                case -2039435661: goto L_0x0bfb;
                case -2037473716: goto L_0x0be8;
                case -1976449906: goto L_0x0bd3;
                case -1955731304: goto L_0x0bc2;
                case -1944981715: goto L_0x0bb2;
                case -1931416329: goto L_0x0b95;
                case -1897186980: goto L_0x0b85;
                case -1873011873: goto L_0x0b71;
                case -1756128214: goto L_0x0b53;
                case -1741371014: goto L_0x0b3f;
                case -1719557480: goto L_0x0b15;
                case -1716990286: goto L_0x0b01;
                case -1707403232: goto L_0x0ae5;
                case -1677353695: goto L_0x0ac9;
                case -1659062332: goto L_0x0ab5;
                case -1618871008: goto L_0x0aa1;
                case -1596599903: goto L_0x0a8d;
                case -1559508545: goto L_0x0a79;
                case -1541355867: goto L_0x0a65;
                case -1537942067: goto L_0x0a51;
                case -1477067101: goto L_0x0a3b;
                case -1442817201: goto L_0x0a27;
                case -1436674624: goto L_0x0a13;
                case -1434034727: goto L_0x0a03;
                case -1345508854: goto L_0x09ef;
                case -1317610277: goto L_0x09db;
                case -1294267555: goto L_0x09c7;
                case -1283166321: goto L_0x09b3;
                case -1249512767: goto L_0x09a3;
                case -1231804702: goto L_0x098f;
                case -1149615625: goto L_0x0979;
                case -1147692044: goto L_0x0969;
                case -1055788588: goto L_0x0951;
                case -1012909413: goto L_0x093b;
                case -1010210774: goto L_0x092b;
                case -963399468: goto L_0x0917;
                case -946446316: goto L_0x0901;
                case -932435481: goto L_0x08eb;
                case -927604104: goto L_0x08e1;
                case -911179939: goto L_0x08cd;
                case -865068063: goto L_0x08bb;
                case -857592276: goto L_0x08a7;
                case -819817957: goto L_0x0897;
                case -707276847: goto L_0x0883;
                case -659116430: goto L_0x086d;
                case -642602899: goto L_0x085b;
                case -577245341: goto L_0x0847;
                case -503529297: goto L_0x0839;
                case -461578245: goto L_0x0825;
                case -453374639: goto L_0x080f;
                case -449563758: goto L_0x07fb;
                case -386871910: goto L_0x07eb;
                case -343311769: goto L_0x07d7;
                case -319354685: goto L_0x07c5;
                case -225162500: goto L_0x07b1;
                case -185415172: goto L_0x079b;
                case -135410831: goto L_0x0779;
                case -130619760: goto L_0x0765;
                case -90599960: goto L_0x0749;
                case -66969217: goto L_0x0735;
                case -42010041: goto L_0x0720;
                case -38432097: goto L_0x070c;
                case -21012430: goto L_0x06f6;
                case -9951248: goto L_0x06e2;
                case 3373707: goto L_0x06d2;
                case 3564754: goto L_0x06b0;
                case 55800110: goto L_0x069a;
                case 58167143: goto L_0x0686;
                case 94324743: goto L_0x0676;
                case 96619420: goto L_0x0666;
                case 106642798: goto L_0x0656;
                case 110327241: goto L_0x063e;
                case 110507228: goto L_0x061c;
                case 166757441: goto L_0x0606;
                case 196453340: goto L_0x05f2;
                case 204387493: goto L_0x05de;
                case 204446382: goto L_0x05ca;
                case 213438414: goto L_0x05b6;
                case 239261643: goto L_0x0592;
                case 254596530: goto L_0x0582;
                case 264683182: goto L_0x056e;
                case 301496726: goto L_0x0564;
                case 319040607: goto L_0x0550;
                case 356736545: goto L_0x0540;
                case 366721736: goto L_0x0530;
                case 378125117: goto L_0x0516;
                case 394881728: goto L_0x0502;
                case 458297501: goto L_0x04ee;
                case 467583559: goto L_0x04cc;
                case 486468586: goto L_0x04b8;
                case 530872665: goto L_0x04a2;
                case 533683556: goto L_0x048c;
                case 565271564: goto L_0x047c;
                case 588931018: goto L_0x0468;
                case 591652443: goto L_0x0454;
                case 615709964: goto L_0x0440;
                case 626043394: goto L_0x042c;
                case 670719103: goto L_0x0418;
                case 672316230: goto L_0x0402;
                case 676265299: goto L_0x03ee;
                case 709409517: goto L_0x03cc;
                case 771212699: goto L_0x03ac;
                case 774451968: goto L_0x038a;
                case 849748979: goto L_0x0376;
                case 915934562: goto L_0x0362;
                case 926255941: goto L_0x034e;
                case 945461233: goto L_0x033a;
                case 957194833: goto L_0x031e;
                case 957831062: goto L_0x0308;
                case 1049637605: goto L_0x02f4;
                case 1053365843: goto L_0x02e4;
                case 1064004271: goto L_0x02d0;
                case 1115806954: goto L_0x02ae;
                case 1132341843: goto L_0x029a;
                case 1136725095: goto L_0x0286;
                case 1166954726: goto L_0x0272;
                case 1169078345: goto L_0x025c;
                case 1227378065: goto L_0x0248;
                case 1255710932: goto L_0x0234;
                case 1279398598: goto L_0x0220;
                case 1283704699: goto L_0x01fe;
                case 1305329297: goto L_0x01e8;
                case 1315454465: goto L_0x01d2;
                case 1340203405: goto L_0x01bc;
                case 1408904185: goto L_0x01a8;
                case 1506036002: goto L_0x0194;
                case 1522787237: goto L_0x0180;
                case 1523612311: goto L_0x0176;
                case 1542492133: goto L_0x0162;
                case 1550536156: goto L_0x014c;
                case 1550848580: goto L_0x0138;
                case 1599004416: goto L_0x0124;
                case 1699696583: goto L_0x0110;
                case 1738361770: goto L_0x0100;
                case 1772938976: goto L_0x00ec;
                case 1780328964: goto L_0x00d8;
                case 1783789662: goto L_0x00c4;
                case 1785067010: goto L_0x00b0;
                case 1816967385: goto L_0x009c;
                case 1840059316: goto L_0x0088;
                case 1888669002: goto L_0x0072;
                case 1986149778: goto L_0x0060;
                case 2010659041: goto L_0x0046;
                case 2062257853: goto L_0x0032;
                case 2141205956: goto L_0x0018;
                default: goto L_0x0016;
            }
        L_0x0016:
            goto L_0x0c28
        L_0x0018:
            java.lang.String r1 = "numOfSportsBonusTickets"
            boolean r1 = r12.equals(r1)
            if (r1 != 0) goto L_0x0022
            goto L_0x0c28
        L_0x0022:
            int r12 = r0.a2()
            if (r12 <= 0) goto L_0x0baf
            int r12 = r0.a2()
            java.lang.String r12 = java.lang.String.valueOf(r12)
            goto L_0x0c67
        L_0x0032:
            java.lang.String r1 = "casinoVisible"
            boolean r1 = r12.equals(r1)
            if (r1 != 0) goto L_0x003c
            goto L_0x0c28
        L_0x003c:
            boolean r12 = r0.g3()
            java.lang.String r12 = java.lang.String.valueOf(r12)
            goto L_0x0c67
        L_0x0046:
            java.lang.String r1 = "hasIceChallenges"
            boolean r1 = r12.equals(r1)
            if (r1 != 0) goto L_0x0050
            goto L_0x0c28
        L_0x0050:
            long r0 = r0.O1()
            int r12 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            if (r12 <= 0) goto L_0x0059
            goto L_0x005a
        L_0x0059:
            r9 = 0
        L_0x005a:
            java.lang.String r12 = java.lang.String.valueOf(r9)
            goto L_0x0c67
        L_0x0060:
            java.lang.String r0 = "bonusStr"
            boolean r0 = r12.equals(r0)
            if (r0 != 0) goto L_0x006a
            goto L_0x0c28
        L_0x006a:
            com.pokerstars.mf.z r12 = com.pokerstars.mf.z.f31853c
            java.lang.String r12 = r12.p()
            goto L_0x0c67
        L_0x0072:
            java.lang.String r0 = "withAmericanOdds"
            boolean r0 = r12.equals(r0)
            if (r0 != 0) goto L_0x007c
            goto L_0x0c28
        L_0x007c:
            com.pokerstars.mf.k1 r12 = com.pokerstars.mf.k1.AMERICAN_ODDS
            boolean r12 = r12.on()
            java.lang.String r12 = java.lang.String.valueOf(r12)
            goto L_0x0c67
        L_0x0088:
            java.lang.String r1 = "isAMLVerifyAccountVisible"
            boolean r1 = r12.equals(r1)
            if (r1 != 0) goto L_0x0092
            goto L_0x0c28
        L_0x0092:
            boolean r12 = r0.Q2()
            java.lang.String r12 = java.lang.String.valueOf(r12)
            goto L_0x0c67
        L_0x009c:
            java.lang.String r1 = "isRestrictVolumeOfBetsVisible"
            boolean r1 = r12.equals(r1)
            if (r1 != 0) goto L_0x00a6
            goto L_0x0c28
        L_0x00a6:
            boolean r12 = r0.i4()
            java.lang.String r12 = java.lang.String.valueOf(r12)
            goto L_0x0c67
        L_0x00b0:
            java.lang.String r1 = "sochiPokerAppVisible"
            boolean r1 = r12.equals(r1)
            if (r1 != 0) goto L_0x00ba
            goto L_0x0c28
        L_0x00ba:
            boolean r12 = r0.r4()
            java.lang.String r12 = java.lang.String.valueOf(r12)
            goto L_0x0c67
        L_0x00c4:
            java.lang.String r1 = "numOfIceChallenges"
            boolean r1 = r12.equals(r1)
            if (r1 != 0) goto L_0x00ce
            goto L_0x0c28
        L_0x00ce:
            long r0 = r0.O1()
            java.lang.String r12 = java.lang.String.valueOf(r0)
            goto L_0x0c67
        L_0x00d8:
            java.lang.String r1 = "isRestrictPlayingTimeExtendedVisible"
            boolean r1 = r12.equals(r1)
            if (r1 != 0) goto L_0x00e2
            goto L_0x0c28
        L_0x00e2:
            boolean r12 = r0.g4()
            java.lang.String r12 = java.lang.String.valueOf(r12)
            goto L_0x0c67
        L_0x00ec:
            java.lang.String r1 = "tempestVisible"
            boolean r1 = r12.equals(r1)
            if (r1 != 0) goto L_0x00f6
            goto L_0x0c28
        L_0x00f6:
            boolean r12 = r0.B4()
            java.lang.String r12 = java.lang.String.valueOf(r12)
            goto L_0x0c67
        L_0x0100:
            java.lang.String r1 = "currentLobbyBrand"
            boolean r1 = r12.equals(r1)
            if (r1 != 0) goto L_0x010a
            goto L_0x0c28
        L_0x010a:
            java.lang.String r12 = r0.y1()
            goto L_0x0c67
        L_0x0110:
            java.lang.String r1 = "homeGamesAvailable"
            boolean r1 = r12.equals(r1)
            if (r1 != 0) goto L_0x011a
            goto L_0x0c28
        L_0x011a:
            boolean r12 = r0.S0()
            java.lang.String r12 = java.lang.String.valueOf(r12)
            goto L_0x0c67
        L_0x0124:
            java.lang.String r1 = "deepWaterHoldemVisible"
            boolean r1 = r12.equals(r1)
            if (r1 != 0) goto L_0x012e
            goto L_0x0c28
        L_0x012e:
            boolean r12 = r0.l3()
            java.lang.String r12 = java.lang.String.valueOf(r12)
            goto L_0x0c67
        L_0x0138:
            java.lang.String r1 = "isValidateAVCVisible"
            boolean r1 = r12.equals(r1)
            if (r1 != 0) goto L_0x0142
            goto L_0x0c28
        L_0x0142:
            boolean r12 = r0.G4()
            java.lang.String r12 = java.lang.String.valueOf(r12)
            goto L_0x0c67
        L_0x014c:
            java.lang.String r0 = "isMainLobbyOpened"
            boolean r0 = r12.equals(r0)
            if (r0 != 0) goto L_0x0156
            goto L_0x0c28
        L_0x0156:
            com.pokerstars.casinog.fragments.x7$b r12 = com.pokerstars.casinog.fragments.x7.A0
            boolean r12 = r12.h()
            java.lang.String r12 = java.lang.String.valueOf(r12)
            goto L_0x0c67
        L_0x0162:
            java.lang.String r1 = "pokerTableLimitsVisible"
            boolean r1 = r12.equals(r1)
            if (r1 != 0) goto L_0x016c
            goto L_0x0c28
        L_0x016c:
            boolean r12 = r0.Y3()
            java.lang.String r12 = java.lang.String.valueOf(r12)
            goto L_0x0c67
        L_0x0176:
            java.lang.String r0 = "openGames"
            boolean r0 = r12.equals(r0)
            if (r0 != 0) goto L_0x0c67
            goto L_0x0c28
        L_0x0180:
            java.lang.String r1 = "withVegasBrandingActive"
            boolean r1 = r12.equals(r1)
            if (r1 != 0) goto L_0x018a
            goto L_0x0c28
        L_0x018a:
            boolean r12 = r0.a7()
            java.lang.String r12 = java.lang.String.valueOf(r12)
            goto L_0x0c67
        L_0x0194:
            java.lang.String r1 = "isIspActive"
            boolean r1 = r12.equals(r1)
            if (r1 != 0) goto L_0x019e
            goto L_0x0c28
        L_0x019e:
            boolean r12 = r0.x3()
            java.lang.String r12 = java.lang.String.valueOf(r12)
            goto L_0x0c67
        L_0x01a8:
            java.lang.String r1 = "isYoungUser"
            boolean r1 = r12.equals(r1)
            if (r1 != 0) goto L_0x01b2
            goto L_0x0c28
        L_0x01b2:
            boolean r12 = r0.S4()
            java.lang.String r12 = java.lang.String.valueOf(r12)
            goto L_0x0c67
        L_0x01bc:
            java.lang.String r1 = "oddsDecimal"
            boolean r1 = r12.equals(r1)
            if (r1 != 0) goto L_0x01c6
            goto L_0x0c28
        L_0x01c6:
            com.pokerstars.mpsrv.PYROddsFormat r12 = com.pokerstars.mpsrv.PYROddsFormat.PYRODF_Decimal
            boolean r12 = r0.L3(r12)
            java.lang.String r12 = java.lang.String.valueOf(r12)
            goto L_0x0c67
        L_0x01d2:
            java.lang.String r1 = "sublicense"
            boolean r1 = r12.equals(r1)
            if (r1 != 0) goto L_0x01dc
            goto L_0x0c28
        L_0x01dc:
            tf.q$a r12 = tf.q.f39874p0
            tf.q r12 = r12.c()
            java.lang.String r12 = r0.z2(r12)
            goto L_0x0c67
        L_0x01e8:
            java.lang.String r1 = "sublicenseBadges"
            boolean r1 = r12.equals(r1)
            if (r1 != 0) goto L_0x01f2
            goto L_0x0c28
        L_0x01f2:
            tf.q$a r12 = tf.q.f39874p0
            tf.q r12 = r12.c()
            java.lang.String r12 = r0.s1(r12)
            goto L_0x0c67
        L_0x01fe:
            java.lang.String r1 = "time_bank_never"
            boolean r1 = r12.equals(r1)
            if (r1 != 0) goto L_0x0208
            goto L_0x0c28
        L_0x0208:
            boolean r12 = r0.P4()
            if (r12 == 0) goto L_0x0219
            vf.b0 r12 = vf.b0.f40106c
            com.pokerstars.mppoker.PKRTimeBankTriggerOption r12 = r12.r()
            com.pokerstars.mppoker.PKRTimeBankTriggerOption r0 = com.pokerstars.mppoker.PKRTimeBankTriggerOption.PKRTBT_Never
            if (r12 != r0) goto L_0x0219
            goto L_0x021a
        L_0x0219:
            r9 = 0
        L_0x021a:
            java.lang.String r12 = java.lang.String.valueOf(r9)
            goto L_0x0c67
        L_0x0220:
            java.lang.String r1 = "isPokerLimitVisible"
            boolean r1 = r12.equals(r1)
            if (r1 != 0) goto L_0x022a
            goto L_0x0c28
        L_0x022a:
            boolean r12 = r0.V3()
            java.lang.String r12 = java.lang.String.valueOf(r12)
            goto L_0x0c67
        L_0x0234:
            java.lang.String r1 = "details_shown"
            boolean r1 = r12.equals(r1)
            if (r1 != 0) goto L_0x023e
            goto L_0x0c28
        L_0x023e:
            boolean r12 = r0.m3()
            java.lang.String r12 = java.lang.String.valueOf(r12)
            goto L_0x0c67
        L_0x0248:
            java.lang.String r1 = "isLoggedIn"
            boolean r1 = r12.equals(r1)
            if (r1 != 0) goto L_0x0252
            goto L_0x0c28
        L_0x0252:
            boolean r12 = r0.B3()
            java.lang.String r12 = java.lang.String.valueOf(r12)
            goto L_0x0c67
        L_0x025c:
            java.lang.String r1 = "sublicenseVegas"
            boolean r1 = r12.equals(r1)
            if (r1 != 0) goto L_0x0266
            goto L_0x0c28
        L_0x0266:
            tf.q$a r12 = tf.q.f39874p0
            tf.q r12 = r12.c()
            java.lang.String r12 = r0.B2(r12)
            goto L_0x0c67
        L_0x0272:
            java.lang.String r1 = "casinoAppVisible"
            boolean r1 = r12.equals(r1)
            if (r1 != 0) goto L_0x027c
            goto L_0x0c28
        L_0x027c:
            boolean r12 = r0.Z2()
            java.lang.String r12 = java.lang.String.valueOf(r12)
            goto L_0x0c67
        L_0x0286:
            java.lang.String r1 = "isMyStarsVisible"
            boolean r1 = r12.equals(r1)
            if (r1 != 0) goto L_0x0290
            goto L_0x0c28
        L_0x0290:
            boolean r12 = r0.H3()
            java.lang.String r12 = java.lang.String.valueOf(r12)
            goto L_0x0c67
        L_0x029a:
            java.lang.String r1 = "isRestrictTimeBetweenLoginsVisible"
            boolean r1 = r12.equals(r1)
            if (r1 != 0) goto L_0x02a4
            goto L_0x0c28
        L_0x02a4:
            boolean r12 = r0.h4()
            java.lang.String r12 = java.lang.String.valueOf(r12)
            goto L_0x0c67
        L_0x02ae:
            java.lang.String r1 = "rit_never"
            boolean r1 = r12.equals(r1)
            if (r1 != 0) goto L_0x02b8
            goto L_0x0c28
        L_0x02b8:
            boolean r12 = r0.P4()
            if (r12 == 0) goto L_0x02c9
            vf.b0 r12 = vf.b0.f40106c
            com.pokerstars.mppoker.PKRRunItTwice r12 = r12.q()
            com.pokerstars.mppoker.PKRRunItTwice r0 = com.pokerstars.mppoker.PKRRunItTwice.PKRRIT_Never
            if (r12 != r0) goto L_0x02c9
            goto L_0x02ca
        L_0x02c9:
            r9 = 0
        L_0x02ca:
            java.lang.String r12 = java.lang.String.valueOf(r9)
            goto L_0x0c67
        L_0x02d0:
            java.lang.String r1 = "prestigeVisible"
            boolean r1 = r12.equals(r1)
            if (r1 != 0) goto L_0x02da
            goto L_0x0c28
        L_0x02da:
            boolean r12 = r0.Z3()
            java.lang.String r12 = java.lang.String.valueOf(r12)
            goto L_0x0c67
        L_0x02e4:
            java.lang.String r1 = "oddsDisplayStr"
            boolean r1 = r12.equals(r1)
            if (r1 != 0) goto L_0x02ee
            goto L_0x0c28
        L_0x02ee:
            java.lang.String r12 = r0.d2()
            goto L_0x0c67
        L_0x02f4:
            java.lang.String r1 = "casinoRacesVisible"
            boolean r1 = r12.equals(r1)
            if (r1 != 0) goto L_0x02fe
            goto L_0x0c28
        L_0x02fe:
            boolean r12 = r0.e3()
            java.lang.String r12 = java.lang.String.valueOf(r12)
            goto L_0x0c67
        L_0x0308:
            java.lang.String r1 = "country"
            boolean r1 = r12.equals(r1)
            if (r1 != 0) goto L_0x0312
            goto L_0x0c28
        L_0x0312:
            java.lang.String r12 = r0.M1()
            java.util.Locale r0 = java.util.Locale.ROOT
            java.lang.String r12 = r12.toLowerCase(r0)
            goto L_0x0c67
        L_0x031e:
            java.lang.String r0 = "isGermanPlayer"
            boolean r0 = r12.equals(r0)
            if (r0 != 0) goto L_0x0328
            goto L_0x0c28
        L_0x0328:
            com.pokerstars.mf.f4$b r12 = com.pokerstars.mf.f4.f31157e
            com.pokerstars.mf.f4 r12 = r12.a()
            java.lang.String r0 = "mfprefs_is_german_player"
            boolean r12 = com.pokerstars.mf.f4.k(r12, r0, r10, r5, r4)
            java.lang.String r12 = java.lang.String.valueOf(r12)
            goto L_0x0c67
        L_0x033a:
            java.lang.String r1 = "chestPageEnabled"
            boolean r1 = r12.equals(r1)
            if (r1 != 0) goto L_0x0344
            goto L_0x0c28
        L_0x0344:
            boolean r12 = r0.i3()
            java.lang.String r12 = java.lang.String.valueOf(r12)
            goto L_0x0c67
        L_0x034e:
            java.lang.String r1 = "casinoLimitsVisible"
            boolean r1 = r12.equals(r1)
            if (r1 != 0) goto L_0x0358
            goto L_0x0c28
        L_0x0358:
            boolean r12 = r0.b3()
            java.lang.String r12 = java.lang.String.valueOf(r12)
            goto L_0x0c67
        L_0x0362:
            java.lang.String r1 = "isRestrictNumberOfLoginsVisible"
            boolean r1 = r12.equals(r1)
            if (r1 != 0) goto L_0x036c
            goto L_0x0c28
        L_0x036c:
            boolean r12 = r0.f4()
            java.lang.String r12 = java.lang.String.valueOf(r12)
            goto L_0x0c67
        L_0x0376:
            java.lang.String r1 = "sportsVisible"
            boolean r1 = r12.equals(r1)
            if (r1 != 0) goto L_0x0380
            goto L_0x0c28
        L_0x0380:
            boolean r12 = r0.x4()
            java.lang.String r12 = java.lang.String.valueOf(r12)
            goto L_0x0c67
        L_0x038a:
            java.lang.String r1 = "time_bank_always"
            boolean r1 = r12.equals(r1)
            if (r1 != 0) goto L_0x0394
            goto L_0x0c28
        L_0x0394:
            boolean r12 = r0.P4()
            if (r12 == 0) goto L_0x03a5
            vf.b0 r12 = vf.b0.f40106c
            com.pokerstars.mppoker.PKRTimeBankTriggerOption r12 = r12.r()
            com.pokerstars.mppoker.PKRTimeBankTriggerOption r0 = com.pokerstars.mppoker.PKRTimeBankTriggerOption.PKRTBT_Always
            if (r12 != r0) goto L_0x03a5
            goto L_0x03a6
        L_0x03a5:
            r9 = 0
        L_0x03a6:
            java.lang.String r12 = java.lang.String.valueOf(r9)
            goto L_0x0c67
        L_0x03ac:
            java.lang.String r1 = "freeSpinAvailable"
            boolean r1 = r12.equals(r1)
            if (r1 != 0) goto L_0x03b6
            goto L_0x0c28
        L_0x03b6:
            boolean r12 = r0.r3()
            if (r12 == 0) goto L_0x03c5
            long r0 = r0.Y1()
            int r12 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            if (r12 <= 0) goto L_0x03c5
            goto L_0x03c6
        L_0x03c5:
            r9 = 0
        L_0x03c6:
            java.lang.String r12 = java.lang.String.valueOf(r9)
            goto L_0x0c67
        L_0x03cc:
            java.lang.String r1 = "hasTickets"
            boolean r1 = r12.equals(r1)
            if (r1 != 0) goto L_0x03d6
            goto L_0x0c28
        L_0x03d6:
            boolean r12 = r0.P4()
            if (r12 == 0) goto L_0x03e7
            java.util.List r12 = vf.q.E()
            int r12 = r12.size()
            if (r12 <= 0) goto L_0x03e7
            goto L_0x03e8
        L_0x03e7:
            r9 = 0
        L_0x03e8:
            java.lang.String r12 = java.lang.String.valueOf(r9)
            goto L_0x0c67
        L_0x03ee:
            java.lang.String r1 = "sportsOptionsVisible"
            boolean r1 = r12.equals(r1)
            if (r1 != 0) goto L_0x03f8
            goto L_0x0c28
        L_0x03f8:
            boolean r12 = r0.w4()
            java.lang.String r12 = java.lang.String.valueOf(r12)
            goto L_0x0c67
        L_0x0402:
            java.lang.String r1 = "oddsFraction"
            boolean r1 = r12.equals(r1)
            if (r1 != 0) goto L_0x040c
            goto L_0x0c28
        L_0x040c:
            com.pokerstars.mpsrv.PYROddsFormat r12 = com.pokerstars.mpsrv.PYROddsFormat.PYRODF_Fractional
            boolean r12 = r0.L3(r12)
            java.lang.String r12 = java.lang.String.valueOf(r12)
            goto L_0x0c67
        L_0x0418:
            java.lang.String r1 = "casinoSessionReminderVisible"
            boolean r1 = r12.equals(r1)
            if (r1 != 0) goto L_0x0422
            goto L_0x0c28
        L_0x0422:
            boolean r12 = r0.f3()
            java.lang.String r12 = java.lang.String.valueOf(r12)
            goto L_0x0c67
        L_0x042c:
            java.lang.String r1 = "showStackInBBVisible"
            boolean r1 = r12.equals(r1)
            if (r1 != 0) goto L_0x0436
            goto L_0x0c28
        L_0x0436:
            boolean r12 = r0.m4()
            java.lang.String r12 = java.lang.String.valueOf(r12)
            goto L_0x0c67
        L_0x0440:
            java.lang.String r1 = "theDealMiniGameVisible"
            boolean r1 = r12.equals(r1)
            if (r1 != 0) goto L_0x044a
            goto L_0x0c28
        L_0x044a:
            boolean r12 = r0.C4()
            java.lang.String r12 = java.lang.String.valueOf(r12)
            goto L_0x0c67
        L_0x0454:
            java.lang.String r1 = "isMyStarsTMoneyVisible"
            boolean r1 = r12.equals(r1)
            if (r1 != 0) goto L_0x045e
            goto L_0x0c28
        L_0x045e:
            boolean r12 = r0.F3()
            java.lang.String r12 = java.lang.String.valueOf(r12)
            goto L_0x0c67
        L_0x0468:
            java.lang.String r1 = "accountHistoryStatementVisible"
            boolean r1 = r12.equals(r1)
            if (r1 != 0) goto L_0x0472
            goto L_0x0c28
        L_0x0472:
            boolean r12 = r0.S2()
            java.lang.String r12 = java.lang.String.valueOf(r12)
            goto L_0x0c67
        L_0x047c:
            java.lang.String r1 = "announcements"
            boolean r1 = r12.equals(r1)
            if (r1 != 0) goto L_0x0486
            goto L_0x0c28
        L_0x0486:
            java.lang.String r12 = r0.q1()
            goto L_0x0c67
        L_0x048c:
            java.lang.String r1 = "oddsAmerican"
            boolean r1 = r12.equals(r1)
            if (r1 != 0) goto L_0x0496
            goto L_0x0c28
        L_0x0496:
            com.pokerstars.mpsrv.PYROddsFormat r12 = com.pokerstars.mpsrv.PYROddsFormat.PYRODF_American
            boolean r12 = r0.L3(r12)
            java.lang.String r12 = java.lang.String.valueOf(r12)
            goto L_0x0c67
        L_0x04a2:
            java.lang.String r0 = "isWithPanicButton"
            boolean r0 = r12.equals(r0)
            if (r0 != 0) goto L_0x04ac
            goto L_0x0c28
        L_0x04ac:
            uf.e r12 = uf.e.f40058a
            boolean r12 = r12.h()
            java.lang.String r12 = java.lang.String.valueOf(r12)
            goto L_0x0c67
        L_0x04b8:
            java.lang.String r1 = "pokerAppVisible"
            boolean r1 = r12.equals(r1)
            if (r1 != 0) goto L_0x04c2
            goto L_0x0c28
        L_0x04c2:
            boolean r12 = r0.U3()
            java.lang.String r12 = java.lang.String.valueOf(r12)
            goto L_0x0c67
        L_0x04cc:
            java.lang.String r1 = "time_bank_when_money_invested"
            boolean r1 = r12.equals(r1)
            if (r1 != 0) goto L_0x04d6
            goto L_0x0c28
        L_0x04d6:
            boolean r12 = r0.P4()
            if (r12 == 0) goto L_0x04e7
            vf.b0 r12 = vf.b0.f40106c
            com.pokerstars.mppoker.PKRTimeBankTriggerOption r12 = r12.r()
            com.pokerstars.mppoker.PKRTimeBankTriggerOption r0 = com.pokerstars.mppoker.PKRTimeBankTriggerOption.PKRTBT_WhenInvested
            if (r12 != r0) goto L_0x04e7
            goto L_0x04e8
        L_0x04e7:
            r9 = 0
        L_0x04e8:
            java.lang.String r12 = java.lang.String.valueOf(r9)
            goto L_0x0c67
        L_0x04ee:
            java.lang.String r1 = "isOccupationVisible"
            boolean r1 = r12.equals(r1)
            if (r1 != 0) goto L_0x04f8
            goto L_0x0c28
        L_0x04f8:
            boolean r12 = r0.K3()
            java.lang.String r12 = java.lang.String.valueOf(r12)
            goto L_0x0c67
        L_0x0502:
            java.lang.String r1 = "showtimeOmahaVisible"
            boolean r1 = r12.equals(r1)
            if (r1 != 0) goto L_0x050c
            goto L_0x0c28
        L_0x050c:
            boolean r12 = r0.p4()
            java.lang.String r12 = java.lang.String.valueOf(r12)
            goto L_0x0c67
        L_0x0516:
            java.lang.String r1 = "hasStarsRewards"
            boolean r1 = r12.equals(r1)
            if (r1 != 0) goto L_0x0520
            goto L_0x0c28
        L_0x0520:
            long r0 = r0.l2()
            int r12 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            if (r12 <= 0) goto L_0x0529
            goto L_0x052a
        L_0x0529:
            r9 = 0
        L_0x052a:
            java.lang.String r12 = java.lang.String.valueOf(r9)
            goto L_0x0c67
        L_0x0530:
            java.lang.String r1 = "timeBankStr"
            boolean r1 = r12.equals(r1)
            if (r1 != 0) goto L_0x053a
            goto L_0x0c28
        L_0x053a:
            java.lang.String r12 = r0.D2()
            goto L_0x0c67
        L_0x0540:
            java.lang.String r1 = "placeOfBirth"
            boolean r1 = r12.equals(r1)
            if (r1 != 0) goto L_0x054a
            goto L_0x0c28
        L_0x054a:
            java.lang.String r12 = r0.j2()
            goto L_0x0c67
        L_0x0550:
            java.lang.String r1 = "userIntId"
            boolean r1 = r12.equals(r1)
            if (r1 != 0) goto L_0x055a
            goto L_0x0c28
        L_0x055a:
            long r0 = r0.H2()
            java.lang.String r12 = java.lang.String.valueOf(r0)
            goto L_0x0c67
        L_0x0564:
            java.lang.String r0 = "revalidate_with_sms"
            boolean r0 = r12.equals(r0)
            if (r0 != 0) goto L_0x0c67
            goto L_0x0c28
        L_0x056e:
            java.lang.String r1 = "oddsVisible"
            boolean r1 = r12.equals(r1)
            if (r1 != 0) goto L_0x0578
            goto L_0x0c28
        L_0x0578:
            boolean r12 = r0.M3()
            java.lang.String r12 = java.lang.String.valueOf(r12)
            goto L_0x0c67
        L_0x0582:
            java.lang.String r1 = "runItTwice"
            boolean r1 = r12.equals(r1)
            if (r1 != 0) goto L_0x058c
            goto L_0x0c28
        L_0x058c:
            java.lang.String r12 = r0.o2()
            goto L_0x0c67
        L_0x0592:
            java.lang.String r1 = "touchIdLoggedInCapable"
            boolean r1 = r12.equals(r1)
            if (r1 != 0) goto L_0x059c
            goto L_0x0c28
        L_0x059c:
            boolean r12 = r0.B3()
            if (r12 == 0) goto L_0x05af
            com.pokerstars.mf.t$c r12 = com.pokerstars.mf.t.f31659i
            android.content.Context r0 = ld.f0.y0()
            boolean r12 = r12.k(r0)
            if (r12 == 0) goto L_0x05af
            goto L_0x05b0
        L_0x05af:
            r9 = 0
        L_0x05b0:
            java.lang.String r12 = java.lang.String.valueOf(r9)
            goto L_0x0c67
        L_0x05b6:
            java.lang.String r1 = "fusionVisible"
            boolean r1 = r12.equals(r1)
            if (r1 != 0) goto L_0x05c0
            goto L_0x0c28
        L_0x05c0:
            boolean r12 = r0.t3()
            java.lang.String r12 = java.lang.String.valueOf(r12)
            goto L_0x0c67
        L_0x05ca:
            java.lang.String r1 = "isPlayMoneyOnly"
            boolean r1 = r12.equals(r1)
            if (r1 != 0) goto L_0x05d4
            goto L_0x0c28
        L_0x05d4:
            boolean r12 = r0.Q3()
            java.lang.String r12 = java.lang.String.valueOf(r12)
            goto L_0x0c67
        L_0x05de:
            java.lang.String r1 = "isPlayMoneyMode"
            boolean r1 = r12.equals(r1)
            if (r1 != 0) goto L_0x05e8
            goto L_0x0c28
        L_0x05e8:
            boolean r12 = r0.P3()
            java.lang.String r12 = java.lang.String.valueOf(r12)
            goto L_0x0c67
        L_0x05f2:
            java.lang.String r1 = "isInstantBonusesVisible"
            boolean r1 = r12.equals(r1)
            if (r1 != 0) goto L_0x05fc
            goto L_0x0c28
        L_0x05fc:
            boolean r12 = r0.w3()
            java.lang.String r12 = java.lang.String.valueOf(r12)
            goto L_0x0c67
        L_0x0606:
            java.lang.String r0 = "license"
            boolean r0 = r12.equals(r0)
            if (r0 != 0) goto L_0x0610
            goto L_0x0c28
        L_0x0610:
            tf.q$a r12 = tf.q.f39874p0
            tf.q r12 = r12.c()
            java.lang.String r12 = r12.o()
            goto L_0x0c67
        L_0x061c:
            java.lang.String r1 = "rit_table_off"
            boolean r1 = r12.equals(r1)
            if (r1 != 0) goto L_0x0626
            goto L_0x0c28
        L_0x0626:
            boolean r12 = r0.P4()
            if (r12 == 0) goto L_0x0637
            vf.b0 r12 = vf.b0.f40106c
            com.pokerstars.mppoker.PKRRunItTwice r12 = r12.q()
            com.pokerstars.mppoker.PKRRunItTwice r0 = com.pokerstars.mppoker.PKRRunItTwice.PKRRIT_ByTableOff
            if (r12 != r0) goto L_0x0637
            goto L_0x0638
        L_0x0637:
            r9 = 0
        L_0x0638:
            java.lang.String r12 = java.lang.String.valueOf(r9)
            goto L_0x0c67
        L_0x063e:
            java.lang.String r0 = "theme"
            boolean r0 = r12.equals(r0)
            if (r0 != 0) goto L_0x0648
            goto L_0x0c28
        L_0x0648:
            boolean r12 = we.g0.d()
            if (r12 == 0) goto L_0x0652
            java.lang.String r12 = "darkTheme"
            goto L_0x0c67
        L_0x0652:
            java.lang.String r12 = "lightTheme"
            goto L_0x0c67
        L_0x0656:
            java.lang.String r1 = "phone"
            boolean r1 = r12.equals(r1)
            if (r1 != 0) goto L_0x0660
            goto L_0x0c28
        L_0x0660:
            java.lang.String r12 = r0.e2(r12)
            goto L_0x0c67
        L_0x0666:
            java.lang.String r1 = "email"
            boolean r1 = r12.equals(r1)
            if (r1 != 0) goto L_0x0670
            goto L_0x0c28
        L_0x0670:
            java.lang.String r12 = r0.z1(r12)
            goto L_0x0c67
        L_0x0676:
            java.lang.String r1 = "registrationDate"
            boolean r1 = r12.equals(r1)
            if (r1 != 0) goto L_0x0680
            goto L_0x0c28
        L_0x0680:
            java.lang.String r12 = r0.k2()
            goto L_0x0c67
        L_0x0686:
            java.lang.String r1 = "iceVisible"
            boolean r1 = r12.equals(r1)
            if (r1 != 0) goto L_0x0690
            goto L_0x0c28
        L_0x0690:
            boolean r12 = r0.v3()
            java.lang.String r12 = java.lang.String.valueOf(r12)
            goto L_0x0c67
        L_0x069a:
            java.lang.String r1 = "footerSublicenseVegas"
            boolean r1 = r12.equals(r1)
            if (r1 != 0) goto L_0x06a4
            goto L_0x0c28
        L_0x06a4:
            tf.q$a r12 = tf.q.f39874p0
            tf.q r12 = r12.c()
            java.lang.String r12 = r0.K1(r12)
            goto L_0x0c67
        L_0x06b0:
            java.lang.String r1 = "rit_table_on"
            boolean r1 = r12.equals(r1)
            if (r1 != 0) goto L_0x06ba
            goto L_0x0c28
        L_0x06ba:
            boolean r12 = r0.P4()
            if (r12 == 0) goto L_0x06cb
            vf.b0 r12 = vf.b0.f40106c
            com.pokerstars.mppoker.PKRRunItTwice r12 = r12.q()
            com.pokerstars.mppoker.PKRRunItTwice r0 = com.pokerstars.mppoker.PKRRunItTwice.PKRRIT_ByTableOn
            if (r12 != r0) goto L_0x06cb
            goto L_0x06cc
        L_0x06cb:
            r9 = 0
        L_0x06cc:
            java.lang.String r12 = java.lang.String.valueOf(r9)
            goto L_0x0c67
        L_0x06d2:
            java.lang.String r1 = "name"
            boolean r1 = r12.equals(r1)
            if (r1 != 0) goto L_0x06dc
            goto L_0x0c28
        L_0x06dc:
            java.lang.String r12 = r0.i2()
            goto L_0x0c67
        L_0x06e2:
            java.lang.String r1 = "sportsAppVisible"
            boolean r1 = r12.equals(r1)
            if (r1 != 0) goto L_0x06ec
            goto L_0x0c28
        L_0x06ec:
            boolean r12 = r0.u4()
            java.lang.String r12 = java.lang.String.valueOf(r12)
            goto L_0x0c67
        L_0x06f6:
            java.lang.String r1 = "announcements_show_all"
            boolean r1 = r12.equals(r1)
            if (r1 != 0) goto L_0x0700
            goto L_0x0c28
        L_0x0700:
            com.pokerstars.mf.MfRAMService$c0 r12 = com.pokerstars.mf.MfRAMService.c0.SHOW_ALL
            boolean r12 = r0.U2(r12)
            java.lang.String r12 = java.lang.String.valueOf(r12)
            goto L_0x0c67
        L_0x070c:
            java.lang.String r1 = "isMyStarsTournamnentTicketsVisible"
            boolean r1 = r12.equals(r1)
            if (r1 != 0) goto L_0x0716
            goto L_0x0c28
        L_0x0716:
            boolean r12 = r0.G3()
            java.lang.String r12 = java.lang.String.valueOf(r12)
            goto L_0x0c67
        L_0x0720:
            java.lang.String r1 = "details_hidden"
            boolean r1 = r12.equals(r1)
            if (r1 != 0) goto L_0x072a
            goto L_0x0c28
        L_0x072a:
            boolean r12 = r0.m3()
            r12 = r12 ^ r9
            java.lang.String r12 = java.lang.String.valueOf(r12)
            goto L_0x0c67
        L_0x0735:
            java.lang.String r0 = "lastLoginAndSessionTime"
            boolean r0 = r12.equals(r0)
            if (r0 != 0) goto L_0x073f
            goto L_0x0c28
        L_0x073f:
            java.lang.CharSequence r12 = xf.d.i(r9)
            java.lang.String r12 = r12.toString()
            goto L_0x0c67
        L_0x0749:
            java.lang.String r1 = "numOfFreeSpins"
            boolean r1 = r12.equals(r1)
            if (r1 != 0) goto L_0x0753
            goto L_0x0c28
        L_0x0753:
            long r1 = r0.Y1()
            int r12 = (r1 > r7 ? 1 : (r1 == r7 ? 0 : -1))
            if (r12 <= 0) goto L_0x0baf
            long r0 = r0.Y1()
            java.lang.String r12 = java.lang.String.valueOf(r0)
            goto L_0x0c67
        L_0x0765:
            java.lang.String r1 = "splitOmahaVisible"
            boolean r1 = r12.equals(r1)
            if (r1 != 0) goto L_0x076f
            goto L_0x0c28
        L_0x076f:
            boolean r12 = r0.t4()
            java.lang.String r12 = java.lang.String.valueOf(r12)
            goto L_0x0c67
        L_0x0779:
            java.lang.String r1 = "rit_always"
            boolean r1 = r12.equals(r1)
            if (r1 != 0) goto L_0x0783
            goto L_0x0c28
        L_0x0783:
            boolean r12 = r0.P4()
            if (r12 == 0) goto L_0x0794
            vf.b0 r12 = vf.b0.f40106c
            com.pokerstars.mppoker.PKRRunItTwice r12 = r12.q()
            com.pokerstars.mppoker.PKRRunItTwice r0 = com.pokerstars.mppoker.PKRRunItTwice.PKRRIT_Always
            if (r12 != r0) goto L_0x0794
            goto L_0x0795
        L_0x0794:
            r9 = 0
        L_0x0795:
            java.lang.String r12 = java.lang.String.valueOf(r9)
            goto L_0x0c67
        L_0x079b:
            java.lang.String r1 = "footerSublicense"
            boolean r1 = r12.equals(r1)
            if (r1 != 0) goto L_0x07a5
            goto L_0x0c28
        L_0x07a5:
            tf.q$a r12 = tf.q.f39874p0
            tf.q r12 = r12.c()
            java.lang.String r12 = r0.J1(r12)
            goto L_0x0c67
        L_0x07b1:
            java.lang.String r1 = "leaderboardsVisible"
            boolean r1 = r12.equals(r1)
            if (r1 != 0) goto L_0x07bb
            goto L_0x0c28
        L_0x07bb:
            boolean r12 = r0.u3()
            java.lang.String r12 = java.lang.String.valueOf(r12)
            goto L_0x0c67
        L_0x07c5:
            java.lang.String r0 = "freeBetsStr"
            boolean r0 = r12.equals(r0)
            if (r0 != 0) goto L_0x07cf
            goto L_0x0c28
        L_0x07cf:
            com.pokerstars.mf.z r12 = com.pokerstars.mf.z.f31853c
            java.lang.String r12 = r12.n()
            goto L_0x0c67
        L_0x07d7:
            java.lang.String r1 = "progressiveVisible"
            boolean r1 = r12.equals(r1)
            if (r1 != 0) goto L_0x07e1
            goto L_0x0c28
        L_0x07e1:
            boolean r12 = r0.a4()
            java.lang.String r12 = java.lang.String.valueOf(r12)
            goto L_0x0c67
        L_0x07eb:
            java.lang.String r1 = "dateOfBirth"
            boolean r1 = r12.equals(r1)
            if (r1 != 0) goto L_0x07f5
            goto L_0x0c28
        L_0x07f5:
            java.lang.String r12 = r0.f2()
            goto L_0x0c67
        L_0x07fb:
            java.lang.String r1 = "casinoLiveGamesVisible"
            boolean r1 = r12.equals(r1)
            if (r1 != 0) goto L_0x0805
            goto L_0x0c28
        L_0x0805:
            boolean r12 = r0.c3()
            java.lang.String r12 = java.lang.String.valueOf(r12)
            goto L_0x0c67
        L_0x080f:
            java.lang.String r1 = "announcements_block_pop_up_and_chat"
            boolean r1 = r12.equals(r1)
            if (r1 != 0) goto L_0x0819
            goto L_0x0c28
        L_0x0819:
            com.pokerstars.mf.MfRAMService$c0 r12 = com.pokerstars.mf.MfRAMService.c0.BLOCK_POP_UP_AND_CHAT
            boolean r12 = r0.U2(r12)
            java.lang.String r12 = java.lang.String.valueOf(r12)
            goto L_0x0c67
        L_0x0825:
            java.lang.String r1 = "sportsLimitsVisible"
            boolean r1 = r12.equals(r1)
            if (r1 != 0) goto L_0x082f
            goto L_0x0c28
        L_0x082f:
            boolean r12 = r0.v4()
            java.lang.String r12 = java.lang.String.valueOf(r12)
            goto L_0x0c67
        L_0x0839:
            java.lang.String r0 = "mystarswidget_mystars"
            boolean r0 = r12.equals(r0)
            if (r0 != 0) goto L_0x0843
            goto L_0x0c28
        L_0x0843:
            java.lang.String r12 = "150"
            goto L_0x0c67
        L_0x0847:
            java.lang.String r1 = "connectedAccountsVisible"
            boolean r1 = r12.equals(r1)
            if (r1 != 0) goto L_0x0851
            goto L_0x0c28
        L_0x0851:
            boolean r12 = r0.j3()
            java.lang.String r12 = java.lang.String.valueOf(r12)
            goto L_0x0c67
        L_0x085b:
            java.lang.String r0 = "prizeGameStr"
            boolean r0 = r12.equals(r0)
            if (r0 != 0) goto L_0x0865
            goto L_0x0c28
        L_0x0865:
            com.pokerstars.mf.z r12 = com.pokerstars.mf.z.f31853c
            java.lang.String r12 = r12.C()
            goto L_0x0c67
        L_0x086d:
            java.lang.String r0 = "isMainLobbyCurrentScreen"
            boolean r0 = r12.equals(r0)
            if (r0 != 0) goto L_0x0877
            goto L_0x0c28
        L_0x0877:
            com.pokerstars.casinog.fragments.x7$b r12 = com.pokerstars.casinog.fragments.x7.A0
            boolean r12 = r12.e()
            java.lang.String r12 = java.lang.String.valueOf(r12)
            goto L_0x0c67
        L_0x0883:
            java.lang.String r1 = "splitHoldemVisible"
            boolean r1 = r12.equals(r1)
            if (r1 != 0) goto L_0x088d
            goto L_0x0c28
        L_0x088d:
            boolean r12 = r0.s4()
            java.lang.String r12 = java.lang.String.valueOf(r12)
            goto L_0x0c67
        L_0x0897:
            java.lang.String r1 = "ageConsent"
            boolean r1 = r12.equals(r1)
            if (r1 != 0) goto L_0x08a1
            goto L_0x0c28
        L_0x08a1:
            java.lang.String r12 = r0.p1()
            goto L_0x0c67
        L_0x08a7:
            java.lang.String r1 = "exchangeSettingsVisible"
            boolean r1 = r12.equals(r1)
            if (r1 != 0) goto L_0x08b1
            goto L_0x0c28
        L_0x08b1:
            boolean r12 = r0.q3()
            java.lang.String r12 = java.lang.String.valueOf(r12)
            goto L_0x0c67
        L_0x08bb:
            java.lang.String r0 = "bonusCountStr"
            boolean r0 = r12.equals(r0)
            if (r0 != 0) goto L_0x08c5
            goto L_0x0c28
        L_0x08c5:
            com.pokerstars.mf.z r12 = com.pokerstars.mf.z.f31853c
            java.lang.String r12 = r12.s()
            goto L_0x0c67
        L_0x08cd:
            java.lang.String r1 = "isRewardsOptedIn"
            boolean r1 = r12.equals(r1)
            if (r1 != 0) goto L_0x08d7
            goto L_0x0c28
        L_0x08d7:
            boolean r12 = r0.j4()
            java.lang.String r12 = java.lang.String.valueOf(r12)
            goto L_0x0c67
        L_0x08e1:
            java.lang.String r0 = "tournamentBuyInLimitsVisible"
            boolean r0 = r12.equals(r0)
            if (r0 != 0) goto L_0x0c67
            goto L_0x0c28
        L_0x08eb:
            boolean r0 = r12.equals(r3)
            if (r0 != 0) goto L_0x08f3
            goto L_0x0c28
        L_0x08f3:
            com.pokerstars.mpsrv.PYRPinStatus r12 = com.pokerstars.mpsrv.Authentication.getStarsPinStatus()
            java.lang.String r12 = r12.name()
            java.lang.String r12 = r12.substring(r2)
            goto L_0x0c67
        L_0x0901:
            java.lang.String r0 = "withWebHomeGames"
            boolean r0 = r12.equals(r0)
            if (r0 != 0) goto L_0x090b
            goto L_0x0c28
        L_0x090b:
            com.pokerstars.mf.k1 r12 = com.pokerstars.mf.k1.WEB_HOME_GAMES
            boolean r12 = r12.on()
            java.lang.String r12 = java.lang.String.valueOf(r12)
            goto L_0x0c67
        L_0x0917:
            java.lang.String r1 = "miniGameTicketsVisible"
            boolean r1 = r12.equals(r1)
            if (r1 != 0) goto L_0x0921
            goto L_0x0c28
        L_0x0921:
            boolean r12 = r0.D3()
            java.lang.String r12 = java.lang.String.valueOf(r12)
            goto L_0x0c67
        L_0x092b:
            java.lang.String r1 = "eulaAcceptanceDate"
            boolean r1 = r12.equals(r1)
            if (r1 != 0) goto L_0x0935
            goto L_0x0c28
        L_0x0935:
            java.lang.String r12 = r0.g2()
            goto L_0x0c67
        L_0x093b:
            java.lang.String r0 = "withPlayMoneyGames"
            boolean r0 = r12.equals(r0)
            if (r0 != 0) goto L_0x0945
            goto L_0x0c28
        L_0x0945:
            com.pokerstars.mf.k1 r12 = com.pokerstars.mf.k1.PLAY_MONEY_GAMES
            boolean r12 = r12.on()
            java.lang.String r12 = java.lang.String.valueOf(r12)
            goto L_0x0c67
        L_0x0951:
            java.lang.String r0 = "bduaClassification"
            boolean r0 = r12.equals(r0)
            if (r0 != 0) goto L_0x095b
            goto L_0x0c28
        L_0x095b:
            com.pokerstars.mf.k1 r0 = com.pokerstars.mf.k1.BDUA
            boolean r0 = r0.on()
            if (r0 == 0) goto L_0x0c67
            java.lang.String r12 = vf.d.a()
            goto L_0x0c67
        L_0x0969:
            java.lang.String r1 = "address"
            boolean r1 = r12.equals(r1)
            if (r1 != 0) goto L_0x0973
            goto L_0x0c28
        L_0x0973:
            java.lang.String r12 = r0.o1(r12)
            goto L_0x0c67
        L_0x0979:
            java.lang.String r0 = "isEnvSwitchSupported"
            boolean r0 = r12.equals(r0)
            if (r0 != 0) goto L_0x0983
            goto L_0x0c28
        L_0x0983:
            com.pokerstars.mf.w$a r12 = com.pokerstars.mf.w.f31748c
            boolean r12 = r12.l()
            java.lang.String r12 = java.lang.String.valueOf(r12)
            goto L_0x0c67
        L_0x098f:
            java.lang.String r1 = "isNetDepositLimitVisible"
            boolean r1 = r12.equals(r1)
            if (r1 != 0) goto L_0x0999
            goto L_0x0c28
        L_0x0999:
            boolean r12 = r0.I3()
            java.lang.String r12 = java.lang.String.valueOf(r12)
            goto L_0x0c67
        L_0x09a3:
            java.lang.String r1 = "gender"
            boolean r1 = r12.equals(r1)
            if (r1 != 0) goto L_0x09ad
            goto L_0x0c28
        L_0x09ad:
            java.lang.String r12 = r0.h2()
            goto L_0x0c67
        L_0x09b3:
            java.lang.String r1 = "isRestrictDailyLoginTimeVisible"
            boolean r1 = r12.equals(r1)
            if (r1 != 0) goto L_0x09bd
            goto L_0x0c28
        L_0x09bd:
            boolean r12 = r0.d4()
            java.lang.String r12 = java.lang.String.valueOf(r12)
            goto L_0x0c67
        L_0x09c7:
            java.lang.String r1 = "hasPhoneNumber"
            boolean r1 = r12.equals(r1)
            if (r1 != 0) goto L_0x09d1
            goto L_0x0c28
        L_0x09d1:
            boolean r12 = r0.K2()
            java.lang.String r12 = java.lang.String.valueOf(r12)
            goto L_0x0c67
        L_0x09db:
            java.lang.String r1 = "sagFlashVisible"
            boolean r1 = r12.equals(r1)
            if (r1 != 0) goto L_0x09e5
            goto L_0x0c28
        L_0x09e5:
            boolean r12 = r0.k4()
            java.lang.String r12 = java.lang.String.valueOf(r12)
            goto L_0x0c67
        L_0x09ef:
            java.lang.String r1 = "isMyStarsRewardsStoreVisible"
            boolean r1 = r12.equals(r1)
            if (r1 != 0) goto L_0x09f9
            goto L_0x0c28
        L_0x09f9:
            boolean r12 = r0.E3()
            java.lang.String r12 = java.lang.String.valueOf(r12)
            goto L_0x0c67
        L_0x0a03:
            java.lang.String r1 = "imageidUrl"
            boolean r1 = r12.equals(r1)
            if (r1 != 0) goto L_0x0a0d
            goto L_0x0c28
        L_0x0a0d:
            java.lang.String r12 = r0.P1(r12)
            goto L_0x0c67
        L_0x0a13:
            java.lang.String r1 = "isAMLVerifyAccountCTAVisible"
            boolean r1 = r12.equals(r1)
            if (r1 != 0) goto L_0x0a1d
            goto L_0x0c28
        L_0x0a1d:
            boolean r12 = r0.P2()
            java.lang.String r12 = java.lang.String.valueOf(r12)
            goto L_0x0c67
        L_0x0a27:
            java.lang.String r1 = "theRailVisible"
            boolean r1 = r12.equals(r1)
            if (r1 != 0) goto L_0x0a31
            goto L_0x0c28
        L_0x0a31:
            boolean r12 = r0.D4()
            java.lang.String r12 = java.lang.String.valueOf(r12)
            goto L_0x0c67
        L_0x0a3b:
            java.lang.String r1 = "countryCode"
            boolean r1 = r12.equals(r1)
            if (r1 != 0) goto L_0x0a45
            goto L_0x0c28
        L_0x0a45:
            java.lang.String r12 = r0.G2()
            java.util.Locale r0 = java.util.Locale.ROOT
            java.lang.String r12 = r12.toUpperCase(r0)
            goto L_0x0c67
        L_0x0a51:
            java.lang.String r1 = "isStarsRewards"
            boolean r1 = r12.equals(r1)
            if (r1 != 0) goto L_0x0a5b
            goto L_0x0c28
        L_0x0a5b:
            boolean r12 = r0.z4()
            java.lang.String r12 = java.lang.String.valueOf(r12)
            goto L_0x0c67
        L_0x0a65:
            java.lang.String r1 = "periodicSessionReminderVisible"
            boolean r1 = r12.equals(r1)
            if (r1 != 0) goto L_0x0a6f
            goto L_0x0c28
        L_0x0a6f:
            boolean r12 = r0.O3()
            java.lang.String r12 = java.lang.String.valueOf(r12)
            goto L_0x0c67
        L_0x0a79:
            java.lang.String r1 = "throwablesVisible"
            boolean r1 = r12.equals(r1)
            if (r1 != 0) goto L_0x0a83
            goto L_0x0c28
        L_0x0a83:
            boolean r12 = r0.E4()
            java.lang.String r12 = java.lang.String.valueOf(r12)
            goto L_0x0c67
        L_0x0a8d:
            java.lang.String r1 = "showtimeHoldemVisible"
            boolean r1 = r12.equals(r1)
            if (r1 != 0) goto L_0x0a97
            goto L_0x0c28
        L_0x0a97:
            boolean r12 = r0.o4()
            java.lang.String r12 = java.lang.String.valueOf(r12)
            goto L_0x0c67
        L_0x0aa1:
            java.lang.String r1 = "isRestrictLossLimitVisible"
            boolean r1 = r12.equals(r1)
            if (r1 != 0) goto L_0x0aab
            goto L_0x0c28
        L_0x0aab:
            boolean r12 = r0.e4()
            java.lang.String r12 = java.lang.String.valueOf(r12)
            goto L_0x0c67
        L_0x0ab5:
            java.lang.String r1 = "freeSpinVisible"
            boolean r1 = r12.equals(r1)
            if (r1 != 0) goto L_0x0abf
            goto L_0x0c28
        L_0x0abf:
            boolean r12 = r0.r3()
            java.lang.String r12 = java.lang.String.valueOf(r12)
            goto L_0x0c67
        L_0x0ac9:
            java.lang.String r1 = "isLicenseMobileVerified"
            boolean r1 = r12.equals(r1)
            if (r1 != 0) goto L_0x0ad3
            goto L_0x0c28
        L_0x0ad3:
            com.pokerstars.mpsrv.UserInfo r12 = r0.F2()
            if (r12 == 0) goto L_0x0adf
            com.pokerstars.mpsrv.PYRUserFlags r0 = com.pokerstars.mpsrv.PYRUserFlags.PYRFLG_LicenseMobileVerified
            boolean r10 = r12.hasUserFlag(r0)
        L_0x0adf:
            java.lang.String r12 = java.lang.String.valueOf(r10)
            goto L_0x0c67
        L_0x0ae5:
            java.lang.String r1 = "numOfStarsRewards"
            boolean r1 = r12.equals(r1)
            if (r1 != 0) goto L_0x0aef
            goto L_0x0c28
        L_0x0aef:
            long r1 = r0.l2()
            int r12 = (r1 > r7 ? 1 : (r1 == r7 ? 0 : -1))
            if (r12 <= 0) goto L_0x0baf
            long r0 = r0.l2()
            java.lang.String r12 = java.lang.String.valueOf(r0)
            goto L_0x0c67
        L_0x0b01:
            java.lang.String r1 = "freemiumVisible"
            boolean r1 = r12.equals(r1)
            if (r1 != 0) goto L_0x0b0b
            goto L_0x0c28
        L_0x0b0b:
            boolean r12 = r0.s3()
            java.lang.String r12 = java.lang.String.valueOf(r12)
            goto L_0x0c67
        L_0x0b15:
            java.lang.String r0 = "currentBalanceFormattedStr"
            boolean r0 = r12.equals(r0)
            if (r0 != 0) goto L_0x0b1f
            goto L_0x0c28
        L_0x0b1f:
            com.pokerstars.mf.z r12 = com.pokerstars.mf.z.f31853c
            com.pokerstars.mpsrv.BalanceInfoEx r0 = r12.o()
            com.pokerstars.mf.MfRAMService r12 = com.pokerstars.mf.MfRAMService.R1()
            boolean r12 = r12.P3()
            r1 = r12 ^ 1
            r2 = 0
            r3 = 0
            r4 = 2
            r5 = 12
            r6 = 0
            java.lang.CharSequence r12 = com.pokerstars.mf.f1.h(r0, r1, r2, r3, r4, r5, r6)
            java.lang.String r12 = r12.toString()
            goto L_0x0c67
        L_0x0b3f:
            java.lang.String r1 = "isEmailVerified"
            boolean r1 = r12.equals(r1)
            if (r1 != 0) goto L_0x0b49
            goto L_0x0c28
        L_0x0b49:
            boolean r12 = r0.p3()
            java.lang.String r12 = java.lang.String.valueOf(r12)
            goto L_0x0c67
        L_0x0b53:
            java.lang.String r1 = "numOfTickets"
            boolean r1 = r12.equals(r1)
            if (r1 != 0) goto L_0x0b5d
            goto L_0x0c28
        L_0x0b5d:
            boolean r12 = r0.P4()
            if (r12 == 0) goto L_0x0baf
            java.util.List r12 = vf.q.E()
            int r12 = r12.size()
            java.lang.String r12 = java.lang.String.valueOf(r12)
            goto L_0x0c67
        L_0x0b71:
            java.lang.String r1 = "swapVisible"
            boolean r1 = r12.equals(r1)
            if (r1 != 0) goto L_0x0b7b
            goto L_0x0c28
        L_0x0b7b:
            boolean r12 = r0.A4()
            java.lang.String r12 = java.lang.String.valueOf(r12)
            goto L_0x0c67
        L_0x0b85:
            java.lang.String r1 = "starsId"
            boolean r1 = r12.equals(r1)
            if (r1 != 0) goto L_0x0b8f
            goto L_0x0c28
        L_0x0b8f:
            java.lang.String r12 = r0.x2()
            goto L_0x0c67
        L_0x0b95:
            java.lang.String r1 = "numOfIspFreeBets"
            boolean r1 = r12.equals(r1)
            if (r1 != 0) goto L_0x0b9f
            goto L_0x0c28
        L_0x0b9f:
            int r12 = r0.Z1()
            if (r12 <= 0) goto L_0x0baf
            int r12 = r0.Z1()
            java.lang.String r12 = java.lang.String.valueOf(r12)
            goto L_0x0c67
        L_0x0baf:
            r12 = r6
            goto L_0x0c67
        L_0x0bb2:
            java.lang.String r1 = "AMLNudgeStatus"
            boolean r1 = r12.equals(r1)
            if (r1 != 0) goto L_0x0bbc
            goto L_0x0c28
        L_0x0bbc:
            java.lang.String r12 = r0.n1()
            goto L_0x0c67
        L_0x0bc2:
            java.lang.String r0 = "fppBonusStr"
            boolean r0 = r12.equals(r0)
            if (r0 != 0) goto L_0x0bcb
            goto L_0x0c28
        L_0x0bcb:
            com.pokerstars.mf.z r12 = com.pokerstars.mf.z.f31853c
            java.lang.String r12 = r12.r()
            goto L_0x0c67
        L_0x0bd3:
            java.lang.String r1 = "announcements_block_pop_up"
            boolean r1 = r12.equals(r1)
            if (r1 != 0) goto L_0x0bdc
            goto L_0x0c28
        L_0x0bdc:
            com.pokerstars.mf.MfRAMService$c0 r12 = com.pokerstars.mf.MfRAMService.c0.BLOCK_POP_UP
            boolean r12 = r0.U2(r12)
            java.lang.String r12 = java.lang.String.valueOf(r12)
            goto L_0x0c67
        L_0x0be8:
            java.lang.String r1 = "isVerifyAccountCTAVisible"
            boolean r1 = r12.equals(r1)
            if (r1 != 0) goto L_0x0bf1
            goto L_0x0c28
        L_0x0bf1:
            boolean r12 = r0.H4()
            java.lang.String r12 = java.lang.String.valueOf(r12)
            goto L_0x0c67
        L_0x0bfb:
            java.lang.String r1 = "hgVisible"
            boolean r1 = r12.equals(r1)
            if (r1 != 0) goto L_0x0c04
            goto L_0x0c28
        L_0x0c04:
            boolean r12 = r0.R0()
            java.lang.String r12 = java.lang.String.valueOf(r12)
            goto L_0x0c67
        L_0x0c0d:
            java.lang.String r0 = "revalidate_with_questions"
            boolean r0 = r12.equals(r0)
            if (r0 != 0) goto L_0x0c67
            goto L_0x0c28
        L_0x0c16:
            java.lang.String r1 = "allInCashoutVisible"
            boolean r1 = r12.equals(r1)
            if (r1 != 0) goto L_0x0c1f
            goto L_0x0c28
        L_0x0c1f:
            boolean r12 = r0.T2()
            java.lang.String r12 = java.lang.String.valueOf(r12)
            goto L_0x0c67
        L_0x0c28:
            java.lang.String r0 = "loginCount"
            boolean r0 = kotlin.text.r.R(r12, r0, r10, r5, r4)
            if (r0 == 0) goto L_0x0c47
            com.pokerstars.mf.f4$b r0 = com.pokerstars.mf.f4.f31157e
            com.pokerstars.mf.f4 r0 = r0.a()
            java.lang.String r1 = "mfprefs_app_login_counter"
            long r0 = r0.n(r1)
            r2 = 10
            java.lang.String r12 = r12.substring(r2)
            java.lang.String r12 = ag.u.b(r12, r0)
            return r12
        L_0x0c47:
            boolean r0 = kotlin.text.r.R(r12, r3, r10, r5, r4)
            if (r0 == 0) goto L_0x0c67
            zf.b$a r3 = zf.b.f40949a
            com.pokerstars.mpsrv.PYRPinStatus r0 = com.pokerstars.mpsrv.Authentication.getStarsPinStatus()
            java.lang.String r0 = r0.name()
            java.lang.String r4 = r0.substring(r2)
            r7 = 0
            r8 = 0
            r9 = 24
            r10 = 0
            java.lang.String r5 = "pinStatus"
            r6 = r12
            java.lang.String r12 = zf.b.a.j(r3, r4, r5, r6, r7, r8, r9, r10)
        L_0x0c67:
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: zf.i.transform(java.lang.String):java.lang.String");
    }
}
