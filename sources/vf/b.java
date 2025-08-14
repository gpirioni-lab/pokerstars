package vf;

import com.pokerstars.mf.MfLobbyService;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.b2;
import com.pokerstars.mf.e1;
import com.pokerstars.mf.m1;
import com.pokerstars.mf.o3;
import com.pokerstars.mf.s1;
import com.pokerstars.mf.z2;
import com.pokerstars.mppoker.GameItem;
import com.pokerstars.mppoker.GameManager;
import com.pokerstars.mppoker.PKRGameItemType;
import com.pokerstars.mppoker.PKRSideGameStatusType;
import com.pokerstars.mppoker.PKRSideGameType;
import com.pokerstars.mppoker.PKRTournVariants;
import com.pokerstars.mpsrv.MiniGameInfo;
import com.pokerstars.mpsrv.Subscription;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class b {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String f40086a;

    /* renamed from: b  reason: collision with root package name */
    private final int f40087b;

    /* renamed from: c  reason: collision with root package name */
    private a f40088c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f40089d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f40090e;

    /* renamed from: f  reason: collision with root package name */
    private final long f40091f = ((long) hashCode());

    /* renamed from: g  reason: collision with root package name */
    private MiniGameInfo f40092g;

    /* renamed from: h  reason: collision with root package name */
    private List<? extends GameManager.Card> f40093h;

    /* renamed from: i  reason: collision with root package name */
    private byte f40094i;
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    private String f40095j = "";

    /* renamed from: k  reason: collision with root package name */
    private boolean f40096k;

    /* renamed from: l  reason: collision with root package name */
    private m1 f40097l;

    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private final boolean f40098a;

        /* renamed from: b  reason: collision with root package name */
        private final boolean f40099b;
        @NotNull

        /* renamed from: c  reason: collision with root package name */
        private final String f40100c;
        @NotNull

        /* renamed from: d  reason: collision with root package name */
        private final String f40101d;

        /* renamed from: e  reason: collision with root package name */
        private final PKRSideGameType f40102e;

        /* renamed from: f  reason: collision with root package name */
        private final PKRSideGameStatusType f40103f;

        public a(boolean z10, boolean z11, @NotNull String str, @NotNull String str2, PKRSideGameType pKRSideGameType, PKRSideGameStatusType pKRSideGameStatusType) {
            this.f40098a = z10;
            this.f40099b = z11;
            this.f40100c = str;
            this.f40101d = str2;
            this.f40102e = pKRSideGameType;
            this.f40103f = pKRSideGameStatusType;
        }

        public final PKRSideGameType a() {
            return this.f40102e;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f40098a == aVar.f40098a && this.f40099b == aVar.f40099b && Intrinsics.a(this.f40100c, aVar.f40100c) && Intrinsics.a(this.f40101d, aVar.f40101d) && this.f40102e == aVar.f40102e && this.f40103f == aVar.f40103f;
        }

        public int hashCode() {
            boolean z10 = this.f40098a;
            boolean z11 = true;
            if (z10) {
                z10 = true;
            }
            int i10 = (z10 ? 1 : 0) * true;
            boolean z12 = this.f40099b;
            if (!z12) {
                z11 = z12;
            }
            int hashCode = (((((i10 + (z11 ? 1 : 0)) * 31) + this.f40100c.hashCode()) * 31) + this.f40101d.hashCode()) * 31;
            PKRSideGameType pKRSideGameType = this.f40102e;
            int i11 = 0;
            int hashCode2 = (hashCode + (pKRSideGameType == null ? 0 : pKRSideGameType.hashCode())) * 31;
            PKRSideGameStatusType pKRSideGameStatusType = this.f40103f;
            if (pKRSideGameStatusType != null) {
                i11 = pKRSideGameStatusType.hashCode();
            }
            return hashCode2 + i11;
        }

        @NotNull
        public String toString() {
            boolean z10 = this.f40098a;
            boolean z11 = this.f40099b;
            String str = this.f40100c;
            String str2 = this.f40101d;
            PKRSideGameType pKRSideGameType = this.f40102e;
            PKRSideGameStatusType pKRSideGameStatusType = this.f40103f;
            return "SideGameData(visible=" + z10 + ", showNudge=" + z11 + ", topText=" + str + ", bottomText=" + str2 + ", gameType=" + pKRSideGameType + ", gameStatus=" + pKRSideGameStatusType + ")";
        }
    }

    /* renamed from: vf.b$b  reason: collision with other inner class name */
    public /* synthetic */ class C0700b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f40104a;

        /* renamed from: b  reason: collision with root package name */
        public static final /* synthetic */ int[] f40105b;

        /* JADX WARNING: Can't wrap try/catch for region: R(19:0|(2:1|2)|3|5|6|7|8|9|10|11|12|13|14|15|16|17|18|19|21) */
        /* JADX WARNING: Can't wrap try/catch for region: R(20:0|1|2|3|5|6|7|8|9|10|11|12|13|14|15|16|17|18|19|21) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x0033 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x003c */
        /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x0045 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:17:0x004e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0021 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x002a */
        static {
            /*
                com.pokerstars.mpsrv.PYRLicense[] r0 = com.pokerstars.mpsrv.PYRLicense.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                r1 = 1
                com.pokerstars.mpsrv.PYRLicense r2 = com.pokerstars.mpsrv.PYRLicense.PYRL_FR     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r0[r2] = r1     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                f40104a = r0
                com.pokerstars.mppoker.PKRGameItemType[] r0 = com.pokerstars.mppoker.PKRGameItemType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.pokerstars.mppoker.PKRGameItemType r2 = com.pokerstars.mppoker.PKRGameItemType.PKRIT_Table     // Catch:{ NoSuchFieldError -> 0x0021 }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x0021 }
                r0[r2] = r1     // Catch:{ NoSuchFieldError -> 0x0021 }
            L_0x0021:
                com.pokerstars.mppoker.PKRGameItemType r1 = com.pokerstars.mppoker.PKRGameItemType.PKRIT_RingGame     // Catch:{ NoSuchFieldError -> 0x002a }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x002a }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x002a }
            L_0x002a:
                com.pokerstars.mppoker.PKRGameItemType r1 = com.pokerstars.mppoker.PKRGameItemType.PKRIT_SitAndGo     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                com.pokerstars.mppoker.PKRGameItemType r1 = com.pokerstars.mppoker.PKRGameItemType.PKRIT_Tournament     // Catch:{ NoSuchFieldError -> 0x003c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003c }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003c }
            L_0x003c:
                com.pokerstars.mppoker.PKRGameItemType r1 = com.pokerstars.mppoker.PKRGameItemType.PKRIT_ProgressivePlus     // Catch:{ NoSuchFieldError -> 0x0045 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0045 }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0045 }
            L_0x0045:
                com.pokerstars.mppoker.PKRGameItemType r1 = com.pokerstars.mppoker.PKRGameItemType.PKRIT_SpinAndGo     // Catch:{ NoSuchFieldError -> 0x004e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x004e }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x004e }
            L_0x004e:
                com.pokerstars.mppoker.PKRGameItemType r1 = com.pokerstars.mppoker.PKRGameItemType.PKRIT_Unknown     // Catch:{ NoSuchFieldError -> 0x0057 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0057 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0057 }
            L_0x0057:
                f40105b = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: vf.b.C0700b.<clinit>():void");
        }
    }

    public b(@NotNull String str, int i10) {
        this.f40086a = str;
        this.f40087b = i10;
    }

    public final void A(boolean z10) {
        this.f40096k = z10;
    }

    public final void B(byte b10) {
        this.f40094i = b10;
    }

    public final void C(List<? extends GameManager.Card> list) {
        this.f40093h = list;
    }

    public final void D(@NotNull String str) {
        this.f40095j = str;
    }

    public final void E(boolean z10) {
        this.f40089d = z10;
    }

    public final void F(a aVar) {
        this.f40088c = aVar;
    }

    public final void G(boolean z10) {
        this.f40090e = z10;
    }

    @NotNull
    public final String a() {
        String str;
        String r10;
        String m10;
        int i10 = this.f40087b;
        String str2 = null;
        if (i10 == 1) {
            GameItem gameItem = GameManager.getGameItem(Long.parseLong(this.f40095j));
            PKRGameItemType type = gameItem.getType();
            if (type != null) {
                switch (C0700b.f40105b[type.ordinal()]) {
                    case 1:
                    case 2:
                        if (!gameItem.getIsZoom()) {
                            str = "TXTMOB_Cash_Game";
                            break;
                        } else {
                            str = "TXTCLI_Zoom";
                            break;
                        }
                    case 3:
                        str = "TXTCLI_Sit_X_Go";
                        break;
                    case 4:
                        str = "TXTCLI_Tournament";
                        break;
                    case 5:
                        if (!b2.h("withPPPKickOffPromoImages")) {
                            if (C0700b.f40104a[MfRAMService.R1().w2().getLicense().ordinal()] != 1) {
                                str = "TXTHHY_Grand_Tour";
                                break;
                            } else {
                                str = "TXTCLI_La_Course";
                                break;
                            }
                        } else {
                            str = "TXTCLI_Kick_Off";
                            break;
                        }
                    case 6:
                        if (0 == (gameItem.getTournVariantFlags() & ((long) PKRTournVariants.PKRTV_SpinAndGoMax.swigValue()))) {
                            if (0 == (gameItem.getTournVariantFlags() & ((long) PKRTournVariants.PKRTV_SpinAndGoFlash.swigValue()))) {
                                str = "TXTCLI_Spin_X_Go";
                                break;
                            } else {
                                str = "TXTMOB_Spin_X_Go_Flash";
                                break;
                            }
                        } else {
                            str = "TXTMOB_Spin_X_Go_Max";
                            break;
                        }
                }
                str2 = str;
            }
        } else if (i10 == 2) {
            o3 i11 = i();
            if (!(i11 == null || (m10 = i11.m()) == null)) {
                return m10;
            }
        } else if (i10 == 3) {
            str2 = "TXTCLI_The_Deal";
        }
        String str3 = str2;
        if (str3 == null || (r10 = z2.r(str3, (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null)) == null) {
            return "---";
        }
        return r10;
    }

    public final byte b() {
        return this.f40094i;
    }

    public final List<GameManager.Card> c() {
        return this.f40093h;
    }

    public final int d() {
        return this.f40087b;
    }

    public final MiniGameInfo e() {
        return this.f40092g;
    }

    @NotNull
    public final String f() {
        return this.f40095j;
    }

    public final m1 g() {
        return this.f40097l;
    }

    @NotNull
    public final String h() {
        return this.f40086a;
    }

    public final o3 i() {
        String d10;
        m1 m1Var = this.f40097l;
        if (m1Var == null || (d10 = m1Var.d()) == null) {
            return null;
        }
        return s1.p(d10);
    }

    public final GameItem j() {
        Long s10 = q.s(this.f40095j);
        if (s10 == null || s10.longValue() == 0 || !GameManager.isGameItemReady(s10.longValue())) {
            return null;
        }
        return GameManager.getGameItem(s10.longValue());
    }

    public final a k() {
        return this.f40088c;
    }

    public final long l() {
        return this.f40091f;
    }

    @NotNull
    public final String m(boolean z10) {
        String d10;
        o3 p10;
        if (s()) {
            m1 m1Var = this.f40097l;
            if (m1Var == null || (d10 = m1Var.d()) == null || (p10 = s1.p(d10)) == null) {
                return "";
            }
            return MfLobbyService.n1().k1(p10, z10 ^ true ? 1 : 0);
        } else if (t()) {
            return "&ic_pkr_deal";
        } else {
            return "";
        }
    }

    @NotNull
    public final b n(@NotNull String str, @NotNull m1 m1Var) {
        this.f40095j = str;
        this.f40097l = m1Var;
        return this;
    }

    @NotNull
    public final b o(MiniGameInfo miniGameInfo) {
        if (miniGameInfo == null) {
            miniGameInfo = Subscription.getTheDealMiniGameDefaultInfo();
        }
        this.f40092g = miniGameInfo;
        return this;
    }

    @NotNull
    public final b p(byte b10) {
        this.f40094i = b10;
        return this;
    }

    public final boolean q() {
        return this.f40096k;
    }

    public final boolean r() {
        GameItem j10;
        if (this.f40087b != 1 || (j10 = j()) == null) {
            return false;
        }
        return e0.B(j10.getType());
    }

    public final boolean s() {
        return this.f40087b == 2;
    }

    public final boolean t() {
        return this.f40087b == 3;
    }

    public final boolean u(PKRSideGameType pKRSideGameType) {
        boolean z10;
        if (this.f40087b != 1) {
            return false;
        }
        if (GameManager.getExternalMiniGameUrlTag(Long.parseLong(this.f40095j)).length() > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10 || pKRSideGameType != PKRSideGameType.PKRSG_PokerExternalContent) {
            return false;
        }
        return true;
    }

    public final boolean v() {
        o3 p10;
        e1 f10;
        if (w()) {
            GameItem j10 = j();
            if (j10 != null) {
                return j10.getIsPlayMoney();
            }
            return true;
        } else if (!s() || (p10 = s1.p(this.f40095j)) == null || (f10 = p10.f()) == null) {
            return false;
        } else {
            return !f10.isReal();
        }
    }

    public final boolean w() {
        return this.f40087b == 1;
    }

    public final boolean x() {
        return this.f40089d;
    }

    public final boolean y() {
        GameItem j10;
        if (this.f40087b != 1 || (j10 = j()) == null) {
            return false;
        }
        return e0.G(j10.getType());
    }

    public final boolean z() {
        return this.f40090e;
    }
}
