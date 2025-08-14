package vf;

import android.net.Uri;
import android.os.Build;
import androidx.fragment.app.Fragment;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.pokerstars.casinog.analytics.reporting.MfAppHealthClient;
import com.pokerstars.casinog.fragments.r5;
import com.pokerstars.casinog.fragments.z5;
import com.pokerstars.mf.MfLobbyService;
import com.pokerstars.mf.MfPokerDelegate;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.a1;
import com.pokerstars.mf.a3;
import com.pokerstars.mf.f4;
import com.pokerstars.mf.g3;
import com.pokerstars.mf.g9;
import com.pokerstars.mf.k1;
import com.pokerstars.mf.m1;
import com.pokerstars.mf.o3;
import com.pokerstars.mf.s1;
import com.pokerstars.mf.t6;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.y6;
import com.pokerstars.mf.z2;
import com.pokerstars.mpbba.api.FragmentDelegate;
import com.pokerstars.mpbba.api.utils.UrlUtils;
import com.pokerstars.mppoker.GameItem;
import com.pokerstars.mppoker.GameManager;
import com.pokerstars.mppoker.PKRMessageActionType;
import com.pokerstars.mppoker.PKRSideGameStatusType;
import com.pokerstars.mppoker.PKRSideGameType;
import com.pokerstars.mppoker.VectorGameManagerCard;
import com.pokerstars.mpsrv.Error;
import com.pokerstars.mpsrv.MiniGameInfo;
import com.pokerstars.mpsrv.PYRGeoLocationError;
import com.pokerstars.mpsrv.PYRWebTokenType;
import hf.i;
import hf.u0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.s0;
import kotlin.jvm.internal.t;
import ld.f0;
import org.jetbrains.annotations.NotNull;
import tf.q;
import tf.w;
import vf.b;
import we.g0;
import we.l0;

public final class k0 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final k0 f40255a = new k0();
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public static final ArrayList<a> f40256b = new ArrayList<>();

    /* renamed from: c  reason: collision with root package name */
    private static int f40257c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private static ArrayList<Long> f40258d = new ArrayList<>();
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private static ArrayList<b> f40259e = new ArrayList<>();
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    public static ArrayList<u> f40260f = new ArrayList<>();
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private static final b f40261g = new b();

    /* renamed from: h  reason: collision with root package name */
    private static final c f40262h;

    /* renamed from: i  reason: collision with root package name */
    private static boolean f40263i;

    public interface a {

        /* renamed from: vf.k0$a$a  reason: collision with other inner class name */
        public static final class C0702a {
            public static void a(@NotNull a aVar) {
            }

            public static void b(@NotNull a aVar) {
            }

            public static void c(@NotNull a aVar) {
            }

            public static void d(@NotNull a aVar, @NotNull Fragment fragment, boolean z10) {
            }

            public static void e(@NotNull a aVar, int i10, boolean z10) {
            }

            public static void f(@NotNull a aVar, int i10) {
            }

            public static void g(@NotNull a aVar, long j10) {
            }

            public static void h(@NotNull a aVar, int i10, @NotNull b bVar, boolean z10) {
            }

            public static void i(@NotNull a aVar, @NotNull b bVar, int i10) {
            }

            public static void j(@NotNull a aVar, long j10) {
            }

            public static void k(@NotNull a aVar, @NotNull String str) {
            }

            public static void l(@NotNull a aVar) {
            }

            public static void m(@NotNull a aVar, @NotNull b bVar) {
            }

            public static void n(@NotNull a aVar) {
            }

            public static void o(@NotNull a aVar, int i10, int i11, boolean z10) {
            }

            public static void p(@NotNull a aVar) {
            }

            public static void q(@NotNull a aVar, long j10, @NotNull GameManager.Message message) {
            }

            public static void r(@NotNull a aVar, long j10) {
            }

            public static void s(@NotNull a aVar) {
            }

            public static void t(@NotNull a aVar) {
            }

            public static void u(@NotNull a aVar, boolean z10) {
            }

            public static void v(@NotNull a aVar, int i10) {
            }

            public static void w(@NotNull a aVar) {
            }

            public static void x(@NotNull a aVar) {
            }

            public static void y(@NotNull a aVar, long j10, @NotNull GameManager.Message message) {
            }
        }

        void C(int i10, @NotNull b bVar, boolean z10);

        void D(int i10, int i11, boolean z10);

        void G();

        void J(long j10);

        void K(long j10);

        void L();

        void S();

        void T(long j10, @NotNull GameManager.Message message);

        void V(int i10);

        void W();

        void X();

        void Z(int i10, boolean z10);

        void d0(@NotNull b bVar, int i10);

        void h0(long j10);

        void j0(@NotNull b bVar);

        void k0();

        void n0(@NotNull String str);

        void o0();

        void onFocusChanged(@NotNull Fragment fragment, boolean z10);

        void p0(long j10, @NotNull GameManager.Message message);

        void s0();

        void t0(boolean z10);

        void w0();

        void x();

        void z(int i10);
    }

    public static final class b extends t6 {
        b() {
        }

        /* access modifiers changed from: private */
        public static final void e0() {
            while (k0.A().size() > 0) {
                b bVar = (b) z.t0(k0.A());
                k0.k(bVar.d(), bVar.f());
            }
            z5.K.a();
            r5.f24401f0.c();
        }

        public void J() {
            f0.M.post(new l0());
        }
    }

    public static final class c extends MfPokerDelegate {

        public /* synthetic */ class a {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f40264a;

            /* renamed from: b  reason: collision with root package name */
            public static final /* synthetic */ int[] f40265b;

            /* JADX WARNING: Can't wrap try/catch for region: R(26:0|(2:1|2)|3|(2:5|6)|7|(2:9|10)|11|(2:13|14)|15|17|18|19|20|21|23|24|25|26|27|28|29|30|31|32|33|35) */
            /* JADX WARNING: Can't wrap try/catch for region: R(28:0|1|2|3|(2:5|6)|7|9|10|11|(2:13|14)|15|17|18|19|20|21|23|24|25|26|27|28|29|30|31|32|33|35) */
            /* JADX WARNING: Failed to process nested try/catch */
            /* JADX WARNING: Missing exception handler attribute for start block: B:19:0x0034 */
            /* JADX WARNING: Missing exception handler attribute for start block: B:25:0x004e */
            /* JADX WARNING: Missing exception handler attribute for start block: B:27:0x0056 */
            /* JADX WARNING: Missing exception handler attribute for start block: B:29:0x005e */
            /* JADX WARNING: Missing exception handler attribute for start block: B:31:0x0066 */
            static {
                /*
                    com.pokerstars.mpsrv.PYRGeoLocationError[] r0 = com.pokerstars.mpsrv.PYRGeoLocationError.values()
                    int r0 = r0.length
                    int[] r0 = new int[r0]
                    r1 = 1
                    com.pokerstars.mpsrv.PYRGeoLocationError r2 = com.pokerstars.mpsrv.PYRGeoLocationError.PYRGLE_None     // Catch:{ NoSuchFieldError -> 0x0010 }
                    int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                    r0[r2] = r1     // Catch:{ NoSuchFieldError -> 0x0010 }
                L_0x0010:
                    r2 = 2
                    com.pokerstars.mpsrv.PYRGeoLocationError r3 = com.pokerstars.mpsrv.PYRGeoLocationError.PYRGLE_OutsideAllowedArea     // Catch:{ NoSuchFieldError -> 0x0019 }
                    int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                    r0[r3] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
                L_0x0019:
                    r3 = 3
                    com.pokerstars.mpsrv.PYRGeoLocationError r4 = com.pokerstars.mpsrv.PYRGeoLocationError.PYRGLE_Proxy     // Catch:{ NoSuchFieldError -> 0x0022 }
                    int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                    r0[r4] = r3     // Catch:{ NoSuchFieldError -> 0x0022 }
                L_0x0022:
                    r4 = 4
                    com.pokerstars.mpsrv.PYRGeoLocationError r5 = com.pokerstars.mpsrv.PYRGeoLocationError.PYRGLE_ForbiddenSoftware     // Catch:{ NoSuchFieldError -> 0x002b }
                    int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x002b }
                    r0[r5] = r4     // Catch:{ NoSuchFieldError -> 0x002b }
                L_0x002b:
                    r5 = 5
                    com.pokerstars.mpsrv.PYRGeoLocationError r6 = com.pokerstars.mpsrv.PYRGeoLocationError.PYRGLE_UnknownLocation     // Catch:{ NoSuchFieldError -> 0x0034 }
                    int r6 = r6.ordinal()     // Catch:{ NoSuchFieldError -> 0x0034 }
                    r0[r6] = r5     // Catch:{ NoSuchFieldError -> 0x0034 }
                L_0x0034:
                    com.pokerstars.mpsrv.PYRGeoLocationError r6 = com.pokerstars.mpsrv.PYRGeoLocationError.PYRGLE_InExclusionBoundary     // Catch:{ NoSuchFieldError -> 0x003d }
                    int r6 = r6.ordinal()     // Catch:{ NoSuchFieldError -> 0x003d }
                    r7 = 6
                    r0[r6] = r7     // Catch:{ NoSuchFieldError -> 0x003d }
                L_0x003d:
                    f40264a = r0
                    com.pokerstars.mppoker.PKRMessageType[] r0 = com.pokerstars.mppoker.PKRMessageType.values()
                    int r0 = r0.length
                    int[] r0 = new int[r0]
                    com.pokerstars.mppoker.PKRMessageType r6 = com.pokerstars.mppoker.PKRMessageType.PKRM_Warning     // Catch:{ NoSuchFieldError -> 0x004e }
                    int r6 = r6.ordinal()     // Catch:{ NoSuchFieldError -> 0x004e }
                    r0[r6] = r1     // Catch:{ NoSuchFieldError -> 0x004e }
                L_0x004e:
                    com.pokerstars.mppoker.PKRMessageType r1 = com.pokerstars.mppoker.PKRMessageType.PKRM_Info     // Catch:{ NoSuchFieldError -> 0x0056 }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0056 }
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0056 }
                L_0x0056:
                    com.pokerstars.mppoker.PKRMessageType r1 = com.pokerstars.mppoker.PKRMessageType.PKRM_AMLSuspended     // Catch:{ NoSuchFieldError -> 0x005e }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x005e }
                    r0[r1] = r3     // Catch:{ NoSuchFieldError -> 0x005e }
                L_0x005e:
                    com.pokerstars.mppoker.PKRMessageType r1 = com.pokerstars.mppoker.PKRMessageType.PKRM_Error     // Catch:{ NoSuchFieldError -> 0x0066 }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0066 }
                    r0[r1] = r4     // Catch:{ NoSuchFieldError -> 0x0066 }
                L_0x0066:
                    com.pokerstars.mppoker.PKRMessageType r1 = com.pokerstars.mppoker.PKRMessageType.PKRM_GeoComply     // Catch:{ NoSuchFieldError -> 0x006e }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x006e }
                    r0[r1] = r5     // Catch:{ NoSuchFieldError -> 0x006e }
                L_0x006e:
                    f40265b = r0
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: vf.k0.c.a.<clinit>():void");
            }
        }

        public static final class b implements a1 {
            b() {
            }

            public void a(Object obj, Object obj2, Error error) {
                if (error == null && obj2 != null) {
                    nf.d.o(obj2.toString());
                }
            }
        }

        /* renamed from: vf.k0$c$c  reason: collision with other inner class name */
        static final class C0703c extends t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            public static final C0703c f40266l = new C0703c();

            C0703c() {
                super(0);
            }

            @NotNull
            public final String invoke() {
                return "FAIL:  PKR - Unexpected value - Race Condition?";
            }
        }

        static final class d extends t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ PYRGeoLocationError f40267l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            d(PYRGeoLocationError pYRGeoLocationError) {
                super(0);
                this.f40267l = pYRGeoLocationError;
            }

            @NotNull
            public final String invoke() {
                int swigValue = this.f40267l.swigValue();
                PYRGeoLocationError pYRGeoLocationError = this.f40267l;
                return "INFO:  PKR - Routing PKRM_GeoComply code: " + swigValue + " to proper UX " + pYRGeoLocationError;
            }
        }

        static final class e extends t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ boolean f40268l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            e(boolean z10) {
                super(0);
                this.f40268l = z10;
            }

            @NotNull
            public final String invoke() {
                boolean z10 = this.f40268l;
                return "\"onGameShowdownRound | true showdownRound | " + z10 + " Real Money";
            }
        }

        static final class f extends t implements Function1<MfAppHealthClient, Unit> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ boolean f40269l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            f(boolean z10) {
                super(1);
                this.f40269l = z10;
            }

            public final void a(@NotNull MfAppHealthClient mfAppHealthClient) {
                mfAppHealthClient.z(this.f40269l ? com.pokerstars.casinog.analytics.reporting.b.PkrRMShowdown : com.pokerstars.casinog.analytics.reporting.b.PkrPMShowdown);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a((MfAppHealthClient) obj);
                return Unit.f39065a;
            }
        }

        public static final class g implements a1 {
            g() {
            }

            public void a(Object obj, Object obj2, Error error) {
                if (error == null && obj2 != null) {
                    nf.d.o(obj2.toString());
                }
            }
        }

        c() {
        }

        private final void U(long j10) {
            if (k1.PKR_SHOWDOWN_HEALTH_COUNTERS.on()) {
                boolean z10 = !GameManager.getGameItem(j10).getIsPlayMoney();
                a3 a3Var = a3.f30956a;
                a3.v(a3Var, a3Var, com.pokerstars.mf.f.Health, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new e(z10), 6, (Object) null);
                MfAppHealthClient.f23736g.g(new f(z10));
            }
        }

        public void B(@NotNull String str) {
            Iterator it = k0.f40256b.iterator();
            while (it.hasNext()) {
                ((a) it.next()).n0(str);
            }
        }

        public void M() {
            Iterator it = k0.f40256b.iterator();
            while (it.hasNext()) {
                ((a) it.next()).S();
            }
        }

        public void O() {
            y6.b bVar;
            q.a aVar = q.f39874p0;
            if (Intrinsics.a(aVar.c(), w.f39949v0)) {
                g9.n().x("help_rg_se", PYRWebTokenType.PYRT_None, new g());
                return;
            }
            if (g0.D()) {
                bVar = y6.b.PUSHED;
            } else {
                bVar = y6.b.DIALOG;
            }
            i.j().g((Fragment) null, u0.J(aVar.c().Y(), bVar));
        }

        public void P(long j10, boolean z10, boolean z11, @NotNull String str, @NotNull String str2, PKRSideGameType pKRSideGameType, PKRSideGameStatusType pKRSideGameStatusType) {
            int z12 = k0.z(String.valueOf(j10), 1);
            if (z12 >= 0) {
                k0.A().get(z12).F(new b.a(z10, z11, str, str2, pKRSideGameType, pKRSideGameStatusType));
                Iterator it = k0.f40256b.iterator();
                while (it.hasNext()) {
                    long j11 = j10;
                    ((a) it.next()).h0(j10);
                }
            }
        }

        public void S(long j10, @NotNull String str, @NotNull String str2, @NotNull String str3, long j11) {
            sd.a.f(str, str2, str3, j11);
        }

        public void j() {
            g9.n().x("help_rg_regulator_se", PYRWebTokenType.PYRT_None, new b());
        }

        public void k(long j10, boolean z10) {
            boolean z11 = z10;
            int z12 = k0.z(String.valueOf(j10), 1);
            if (z12 >= 0) {
                k0.A().get(z12).A(z11);
                Iterator it = k0.f40256b.iterator();
                while (it.hasNext()) {
                    ((a) it.next()).Z(z12, z11);
                }
            }
            if (z11) {
                k0.f40255a.i(new u(j10, 0, 0, (GameManager.Message) null, 8, (DefaultConstructorMarker) null));
            } else {
                k0.f40255a.U(j10, 0, 0);
            }
            k0.f40255a.S();
        }

        public void l(long j10, boolean z10) {
            int z11 = k0.z(String.valueOf(j10), 1);
            if (z11 == k0.f40255a.x()) {
                Iterator it = k0.f40256b.iterator();
                while (it.hasNext()) {
                    ((a) it.next()).j0(k0.A().get(z11));
                }
            }
        }

        public void n(long j10, byte b10, VectorGameManagerCard vectorGameManagerCard) {
            int z10 = k0.z(String.valueOf(j10), 1);
            if (z10 >= 0) {
                k0.A().get(z10).B(b10);
                if (b10 > 0) {
                    ArrayList arrayList = new ArrayList();
                    if (vectorGameManagerCard != null) {
                        int size = vectorGameManagerCard.size();
                        for (int i10 = 0; i10 < size; i10++) {
                            GameManager.Card card = new GameManager.Card();
                            card.setRank(vectorGameManagerCard.get(i10).getRank());
                            card.setSuit(vectorGameManagerCard.get(i10).getSuit());
                            card.setState(vectorGameManagerCard.get(i10).getState());
                            arrayList.add(i10, card);
                        }
                    }
                    k0.A().get(z10).C(arrayList);
                } else {
                    k0.A().get(z10).C((List<? extends GameManager.Card>) null);
                }
                Iterator it = k0.f40256b.iterator();
                while (it.hasNext()) {
                    ((a) it.next()).z(z10);
                }
            }
        }

        public void o(long j10) {
            k0.f40255a.N(String.valueOf(j10), 1);
        }

        public void p(long j10, long j11) {
            p0.n(j10, j11);
            Iterator it = k0.f40256b.iterator();
            while (it.hasNext()) {
                ((a) it.next()).K(j11);
            }
            k0 k0Var = k0.f40255a;
            k0Var.U(j10, 1, j11);
            k0Var.S();
        }

        public void q(long j10) {
            int z10 = k0.z(String.valueOf(j10), 1);
            if (z10 >= 0 && !k0.A().get(z10).z()) {
                k0.d0(z10, true);
                k0.A().get(z10).G(true);
            }
        }

        public void r(long j10) {
            Iterator it = k0.f40256b.iterator();
            while (it.hasNext()) {
                ((a) it.next()).J(j10);
            }
        }

        public void s(long j10, boolean z10) {
            int z11 = k0.z(String.valueOf(j10), 1);
            if (z11 == k0.f40255a.x()) {
                Iterator it = k0.f40256b.iterator();
                while (it.hasNext()) {
                    ((a) it.next()).j0(k0.A().get(z11));
                }
            }
        }

        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v13, resolved type: java.lang.Object} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v8, resolved type: com.pokerstars.mppoker.GameManager$MessageAction} */
        /* JADX WARNING: Multi-variable type inference failed */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void t(long r19, com.pokerstars.mppoker.GameManager.Message r21) {
            /*
                r18 = this;
                if (r21 == 0) goto L_0x00d4
                com.pokerstars.mppoker.GameManager$Message r6 = new com.pokerstars.mppoker.GameManager$Message
                r6.<init>()
                long r0 = r21.getMessageId()
                r6.setMessageId(r0)
                com.pokerstars.mppoker.VectorString r0 = r21.getTexts()
                r6.setTexts(r0)
                com.pokerstars.mppoker.VectorMessageAction r0 = r21.getActions()
                r6.setActions(r0)
                com.pokerstars.mppoker.PKRMessageType r0 = r21.getType()
                r6.setType(r0)
                long r0 = r21.getExpiresAt()
                r6.setExpiresAt(r0)
                long r0 = r21.getTournPlace()
                r6.setTournPlace(r0)
                com.pokerstars.mppoker.PKRMessageType r0 = r21.getType()
                int[] r1 = vf.k0.c.a.f40265b
                int r0 = r0.ordinal()
                r0 = r1[r0]
                r1 = 1
                if (r0 == r1) goto L_0x00d1
                r1 = 2
                if (r0 == r1) goto L_0x00d1
                r1 = 3
                if (r0 == r1) goto L_0x00d1
                r1 = 4
                if (r0 == r1) goto L_0x00d1
                r1 = 5
                if (r0 == r1) goto L_0x0060
                vf.u r7 = new vf.u
                r3 = 1
                long r4 = r6.getMessageId()
                r0 = r7
                r1 = r19
                r0.<init>(r1, r3, r4, r6)
                vf.k0 r0 = vf.k0.f40255a
                r0.i(r7)
                goto L_0x00d4
            L_0x0060:
                com.pokerstars.casinog.fragments.i5 r0 = com.pokerstars.casinog.fragments.i5.i0()
                r1 = 0
                if (r0 == 0) goto L_0x006a
                com.pokerstars.mpsrv.PYRGeoLocationError r0 = r0.f24121a
                goto L_0x006b
            L_0x006a:
                r0 = r1
            L_0x006b:
                if (r0 != 0) goto L_0x006f
                r2 = -1
                goto L_0x0077
            L_0x006f:
                int[] r2 = vf.k0.c.a.f40264a
                int r3 = r0.ordinal()
                r2 = r2[r3]
            L_0x0077:
                switch(r2) {
                    case 1: goto L_0x00bf;
                    case 2: goto L_0x007b;
                    case 3: goto L_0x007b;
                    case 4: goto L_0x007b;
                    case 5: goto L_0x007b;
                    case 6: goto L_0x007b;
                    default: goto L_0x007a;
                }
            L_0x007a:
                goto L_0x00d4
            L_0x007b:
                com.pokerstars.mf.a3 r3 = com.pokerstars.mf.a3.f30956a
                com.pokerstars.mf.f r5 = com.pokerstars.mf.f.POKER
                r6 = 0
                r7 = 0
                vf.k0$c$d r8 = new vf.k0$c$d
                r8.<init>(r0)
                r9 = 6
                r10 = 0
                r4 = r18
                com.pokerstars.mf.a3.v(r3, r4, r5, r6, r7, r8, r9, r10)
                androidx.fragment.app.Fragment r2 = com.pokerstars.mf.g3.r()
                boolean r2 = r2 instanceof com.pokerstars.casinog.fragments.c7
                if (r2 == 0) goto L_0x009e
                int r0 = r0.swigValue()
                java.lang.String r2 = ""
                com.pokerstars.casinog.fragments.i5.k1(r0, r2)
            L_0x009e:
                com.pokerstars.mppoker.VectorMessageAction r0 = r21.getActions()
                if (r0 == 0) goto L_0x00ab
                java.lang.Object r0 = kotlin.collections.z.h0(r0)
                r1 = r0
                com.pokerstars.mppoker.GameManager$MessageAction r1 = (com.pokerstars.mppoker.GameManager.MessageAction) r1
            L_0x00ab:
                if (r1 == 0) goto L_0x00d4
                long r4 = r21.getMessageId()
                com.pokerstars.mppoker.PKRMessageActionType r6 = r1.getActionId()
                r7 = 0
                r8 = 8
                r9 = 0
                r2 = r19
                vf.k0.p(r2, r4, r6, r7, r8, r9)
                goto L_0x00d4
            L_0x00bf:
                com.pokerstars.mf.a3 r10 = com.pokerstars.mf.a3.f30956a
                com.pokerstars.mf.f r12 = com.pokerstars.mf.f.POKER
                r13 = 0
                r14 = 0
                vf.k0$c$c r15 = vf.k0.c.C0703c.f40266l
                r16 = 6
                r17 = 0
                r11 = r18
                com.pokerstars.mf.a3.v(r10, r11, r12, r13, r14, r15, r16, r17)
                goto L_0x00d4
            L_0x00d1:
                vf.p0.s(r19, r21)
            L_0x00d4:
                vf.k0 r0 = vf.k0.f40255a
                r0.S()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: vf.k0.c.t(long, com.pokerstars.mppoker.GameManager$Message):void");
        }

        public void u(long j10, boolean z10) {
            if (z10) {
                U(j10);
                k0.f40255a.i(new u(j10, 2, 0, (GameManager.Message) null, 8, (DefaultConstructorMarker) null));
            } else {
                k0.f40255a.U(j10, 2, 0);
            }
            k0.f40255a.S();
        }

        /* JADX WARNING: Removed duplicated region for block: B:25:0x0044 A[EDGE_INSN: B:25:0x0044->B:18:0x0044 ?: BREAK  , SYNTHETIC] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void w(long r10, com.pokerstars.mppoker.GameManager.Message r12) {
            /*
                r9 = this;
                if (r12 == 0) goto L_0x0064
                java.util.ArrayList r0 = vf.k0.f40260f
                java.util.Iterator r0 = r0.iterator()
            L_0x000a:
                boolean r1 = r0.hasNext()
                if (r1 == 0) goto L_0x0043
                java.lang.Object r1 = r0.next()
                r2 = r1
                vf.u r2 = (vf.u) r2
                long r3 = r2.d()
                r5 = 1
                r6 = 0
                int r7 = (r3 > r10 ? 1 : (r3 == r10 ? 0 : -1))
                if (r7 != 0) goto L_0x003f
                int r3 = r2.b()
                if (r3 != r5) goto L_0x003f
                com.pokerstars.mppoker.GameManager$Message r2 = r2.e()
                if (r2 == 0) goto L_0x003b
                long r2 = r2.getMessageId()
                long r7 = r12.getMessageId()
                int r4 = (r2 > r7 ? 1 : (r2 == r7 ? 0 : -1))
                if (r4 != 0) goto L_0x003b
                r2 = 1
                goto L_0x003c
            L_0x003b:
                r2 = 0
            L_0x003c:
                if (r2 == 0) goto L_0x003f
                goto L_0x0040
            L_0x003f:
                r5 = 0
            L_0x0040:
                if (r5 == 0) goto L_0x000a
                goto L_0x0044
            L_0x0043:
                r1 = 0
            L_0x0044:
                vf.u r1 = (vf.u) r1
                if (r1 != 0) goto L_0x0049
                goto L_0x004c
            L_0x0049:
                r1.g(r12)
            L_0x004c:
                java.util.ArrayList r0 = vf.k0.f40256b
                java.util.Iterator r0 = r0.iterator()
            L_0x0054:
                boolean r1 = r0.hasNext()
                if (r1 == 0) goto L_0x0064
                java.lang.Object r1 = r0.next()
                vf.k0$a r1 = (vf.k0.a) r1
                r1.T(r10, r12)
                goto L_0x0054
            L_0x0064:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: vf.k0.c.w(long, com.pokerstars.mppoker.GameManager$Message):void");
        }
    }

    static final class d extends t implements Function1<u, Boolean> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ long f40270l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        d(long j10) {
            super(1);
            this.f40270l = j10;
        }

        @NotNull
        /* renamed from: a */
        public final Boolean invoke(@NotNull u uVar) {
            return Boolean.valueOf(uVar.d() == this.f40270l);
        }
    }

    static {
        c cVar;
        if (MfRAMService.R1().P4()) {
            cVar = new c();
        } else {
            cVar = null;
        }
        f40262h = cVar;
    }

    private k0() {
    }

    @NotNull
    public static final ArrayList<b> A() {
        return f40259e;
    }

    @NotNull
    public static final String B(@NotNull b bVar) {
        s0 s0Var = s0.f39155a;
        return String.format(Locale.US, "table_%d_%s", Arrays.copyOf(new Object[]{Integer.valueOf(bVar.d()), bVar.f()}, 2));
    }

    public static final String C(Object obj) {
        if (obj instanceof b) {
            Uri safeParseUri = UrlUtils.safeParseUri("MfTableService", ((b) obj).h());
            String queryParameter = safeParseUri.getQueryParameter("tIdStr");
            if (queryParameter == null) {
                return safeParseUri.getQueryParameter("tId");
            }
            return queryParameter;
        } else if (!(obj instanceof JsonObject)) {
            return null;
        } else {
            if (((JsonObject) obj).has("tIdStr")) {
                return w1.z((JsonElement) obj, "tIdStr");
            }
            return String.valueOf(w1.w((JsonElement) obj, "tId", 0));
        }
    }

    public static final boolean D() {
        long y10 = f40255a.y();
        if (y10 != 0) {
            return GameManager.hasOptionalThemes(y10);
        }
        return false;
    }

    public static final boolean G() {
        long y10 = f40255a.y();
        if (y10 != 0) {
            return GameManager.isOptionalThemesEnabled(y10);
        }
        return false;
    }

    private final boolean H(String str, int i10) {
        return z(str, i10) >= 0;
    }

    public static final void K(@NotNull Fragment fragment, boolean z10) {
        Iterator<a> it = f40256b.iterator();
        while (it.hasNext()) {
            it.next().onFocusChanged(fragment, z10);
        }
    }

    private final void L() {
        f40260f.clear();
        f40258d.clear();
    }

    public static final void M() {
        Iterator<a> it = f40256b.iterator();
        while (it.hasNext()) {
            it.next().X();
        }
    }

    /* access modifiers changed from: private */
    public final synchronized void N(String str, int i10) {
        int i11 = -1;
        int size = f40259e.size();
        boolean z10 = false;
        int i12 = 0;
        while (true) {
            if (i12 >= size) {
                break;
            }
            b bVar = f40259e.get(i12);
            if (i10 == bVar.d() && Intrinsics.a(bVar.f(), str)) {
                i11 = i12;
                break;
            }
            i12++;
        }
        if (i11 >= 0) {
            b bVar2 = f40259e.get(i11);
            f40259e.remove(i11);
            if (f40259e.size() == 0) {
                z10 = true;
            }
            Iterator<a> it = f40256b.iterator();
            while (it.hasNext()) {
                it.next().C(i11, bVar2, z10);
            }
            if (z10) {
                L();
            } else {
                int size2 = f40259e.size();
                int i13 = f40257c;
                int i14 = size2 - 1;
                if (i13 > i14) {
                    i13 = i14;
                }
                d0(i13, true);
            }
            g3.M(B(bVar2));
        }
        if (1 == i10) {
            V(Long.parseLong(str));
        }
    }

    private final synchronized void O(b bVar) {
        if (bVar.w()) {
            bVar.D(String.valueOf(GameManager.findGame(bVar.h(), true)));
        }
        f40259e.add(bVar);
        int size = f40259e.size() - 1;
        Iterator<a> it = f40256b.iterator();
        while (it.hasNext()) {
            it.next().d0(bVar, size);
        }
        if (!bVar.w() || GameManager.isGameItemReady(Long.parseLong(bVar.f()))) {
            d0(size, true);
            bVar.G(true);
        }
        if (f40259e.size() == 1) {
            M();
        }
        Iterator<Long> it2 = f40258d.iterator();
        while (it2.hasNext()) {
            GameManager.closeGame(it2.next().longValue(), true);
            it2.remove();
        }
        g3.a(B(bVar));
    }

    public static final void P() {
        Iterator<a> it = f40256b.iterator();
        while (it.hasNext()) {
            it.next().W();
        }
    }

    public static final void Q(boolean z10) {
        Iterator<a> it = f40256b.iterator();
        while (it.hasNext()) {
            it.next().t0(z10);
        }
    }

    public static final void R() {
        Iterator<a> it = f40256b.iterator();
        while (it.hasNext()) {
            it.next().k0();
        }
    }

    /* access modifiers changed from: private */
    public final void S() {
        if (f40260f.size() > 0) {
            u uVar = f40260f.get(0);
            int z10 = z(String.valueOf(uVar.d()), 1);
            if (z10 >= 0) {
                if (!uVar.c() && f40257c != z10 && f4.k(f4.f31157e.a(), "mfprefs_autoswitchtables_on", false, 2, (Object) null)) {
                    e0(z10, false, 2, (Object) null);
                }
                r(uVar);
                return;
            }
            f40260f.remove(uVar);
            S();
        }
    }

    public static final void T(@NotNull a aVar) {
        f40256b.remove(aVar);
    }

    /* access modifiers changed from: private */
    public final void U(long j10, int i10, long j11) {
        Iterator<u> it = f40260f.iterator();
        while (it.hasNext()) {
            u next = it.next();
            if (next.d() == j10 && next.b() == i10 && next.a() == j11) {
                it.remove();
                return;
            }
        }
    }

    /* access modifiers changed from: private */
    public static final boolean W(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    public static final void X() {
        Iterator<a> it = f40256b.iterator();
        while (it.hasNext()) {
            it.next().o0();
        }
    }

    public static final void Y() {
        Iterator<a> it = f40256b.iterator();
        while (it.hasNext()) {
            it.next().G();
        }
    }

    public static final void Z() {
        Iterator<a> it = f40256b.iterator();
        while (it.hasNext()) {
            it.next().L();
        }
    }

    public static final void a0() {
        Iterator<a> it = f40256b.iterator();
        while (it.hasNext()) {
            it.next().x();
        }
    }

    public static final void b0() {
        Iterator<a> it = f40256b.iterator();
        while (it.hasNext()) {
            it.next().w0();
        }
    }

    public static final void c0(int i10) {
        e0(i10, false, 2, (Object) null);
    }

    public static final void d0(int i10, boolean z10) {
        boolean z11;
        if (i10 >= 0 && i10 < f40259e.size()) {
            if (z10 || f40257c != i10) {
                int i11 = f40257c;
                f40257c = i10;
                int size = f40259e.size();
                for (int i12 = 0; i12 < size; i12++) {
                    b bVar = f40259e.get(i12);
                    if (i12 == i10) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    bVar.E(z11);
                }
                Iterator<a> it = f40256b.iterator();
                while (it.hasNext()) {
                    it.next().D(i11, i10, z10);
                }
            }
        }
    }

    public static /* synthetic */ void e0(int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z10 = false;
        }
        d0(i10, z10);
    }

    public static final void g0(boolean z10) {
        long y10 = f40255a.y();
        if (y10 != 0) {
            GameManager.enableOptionalThemes(y10, z10);
        }
    }

    public static final void h(@NotNull a aVar) {
        ArrayList<a> arrayList = f40256b;
        if (!arrayList.contains(aVar)) {
            arrayList.add(aVar);
        }
    }

    public static final void h0() {
        Iterator<a> it = f40256b.iterator();
        while (it.hasNext()) {
            it.next().s0();
        }
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0058, code lost:
        if (r4 == null) goto L_0x005a;
     */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0057 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void i(vf.u r12) {
        /*
            r11 = this;
            int r0 = r12.b()
            r1 = 0
            r2 = 1
            if (r0 != r2) goto L_0x005a
            java.util.ArrayList<vf.u> r0 = f40260f
            java.util.Iterator r0 = r0.iterator()
        L_0x000e:
            boolean r3 = r0.hasNext()
            r4 = 0
            if (r3 == 0) goto L_0x0058
            java.lang.Object r3 = r0.next()
            r5 = r3
            vf.u r5 = (vf.u) r5
            long r6 = r5.d()
            long r8 = r12.d()
            int r10 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r10 != 0) goto L_0x0054
            int r6 = r5.b()
            if (r6 != r2) goto L_0x0054
            com.pokerstars.mppoker.GameManager$Message r5 = r5.e()
            if (r5 == 0) goto L_0x003d
            long r5 = r5.getMessageId()
            java.lang.Long r5 = java.lang.Long.valueOf(r5)
            goto L_0x003e
        L_0x003d:
            r5 = r4
        L_0x003e:
            com.pokerstars.mppoker.GameManager$Message r6 = r12.e()
            if (r6 == 0) goto L_0x004c
            long r6 = r6.getMessageId()
            java.lang.Long r4 = java.lang.Long.valueOf(r6)
        L_0x004c:
            boolean r4 = kotlin.jvm.internal.Intrinsics.a(r5, r4)
            if (r4 == 0) goto L_0x0054
            r4 = 1
            goto L_0x0055
        L_0x0054:
            r4 = 0
        L_0x0055:
            if (r4 == 0) goto L_0x000e
            r4 = r3
        L_0x0058:
            if (r4 != 0) goto L_0x005b
        L_0x005a:
            r1 = 1
        L_0x005b:
            if (r1 == 0) goto L_0x0066
            java.util.ArrayList<vf.u> r0 = f40260f
            int r1 = r0.size()
            r0.add(r1, r12)
        L_0x0066:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vf.k0.i(vf.u):void");
    }

    private final void i0(String str) {
        f0.N1(str, 1);
    }

    public static final int j(@NotNull String str, int i10) {
        FragmentDelegate.ScreenOrientation screenOrientation;
        FragmentDelegate.ScreenOrientation n10;
        FragmentDelegate.ScreenOrientation screenOrientation2;
        k0 k0Var = f40255a;
        if (k0Var.H(str, i10)) {
            return 1;
        }
        if (k0Var.m(0) < MfLobbyService.n1().G2()) {
            if (i10 == 2 && k0Var.m(2) >= MfLobbyService.n1().E2()) {
                return 3;
            }
            if (i10 != 1 || k0Var.m(1) < MfLobbyService.n1().F2()) {
                if (k0Var.m(0) > 0 && g0.D()) {
                    if (i10 != 1) {
                        if (i10 == 2) {
                            o3 p10 = s1.p(str);
                            if (p10 == null || (screenOrientation = l0.b(p10)) == null) {
                                screenOrientation = FragmentDelegate.ScreenOrientation.SENSOR;
                            }
                        } else if (i10 != 3) {
                            screenOrientation = FragmentDelegate.ScreenOrientation.LANDSCAPE;
                        }
                        n10 = k0Var.n();
                        screenOrientation2 = FragmentDelegate.ScreenOrientation.SENSOR;
                        if (n10 != screenOrientation2 || screenOrientation == screenOrientation2 || n10 == screenOrientation) {
                            return 0;
                        }
                        return 4;
                    }
                    if (MfRAMService.R1().V6()) {
                        screenOrientation = FragmentDelegate.ScreenOrientation.SENSOR;
                    } else {
                        screenOrientation = FragmentDelegate.ScreenOrientation.LANDSCAPE;
                    }
                    n10 = k0Var.n();
                    screenOrientation2 = FragmentDelegate.ScreenOrientation.SENSOR;
                    if (n10 != screenOrientation2) {
                    }
                }
                return 0;
            }
        }
        return 2;
    }

    public static final void j0(int i10) {
        String str;
        if (i10 == 2) {
            str = z2.r("TXTMOB_You_canXt_open_any_more_gamesX", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
        } else if (i10 == 3) {
            str = z2.r("TXTMOB_You_canXt_open_any_more_Casino_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
        } else if (i10 != 4) {
            str = null;
        } else {
            str = "You can't play a portrait only game with other games.";
        }
        if (str != null) {
            f40255a.i0(str);
        }
        sd.c.f28159a.w(f40255a.q(i10), "", "", "gameLaunch");
        if (i10 == 2) {
            i.j().g((Fragment) null, u0.I("sn.games.control.center"));
        }
    }

    public static final void k(int i10, @NotNull String str) {
        if (i10 == 1) {
            GameManager.closeGame(Long.parseLong(str), true);
        }
        f40255a.N(str, i10);
    }

    public static /* synthetic */ void l(int i10, String str, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str = "";
        }
        k(i10, str);
    }

    public static final void o(long j10, long j11, @NotNull PKRMessageActionType pKRMessageActionType, boolean z10) {
        GameManager.dismissGameMessage(j10, j11, pKRMessageActionType.swigValue());
        if (pKRMessageActionType == PKRMessageActionType.PKRMA_ForceClose) {
            GameManager.closeGame(j10, true);
        } else if (!z10) {
        } else {
            if (pKRMessageActionType == PKRMessageActionType.PKRMA_Register) {
                f40258d.add(Long.valueOf(j10));
                if (f40259e.size() > 1) {
                    f40255a.N(String.valueOf(j10), 1);
                }
            } else if (pKRMessageActionType != PKRMessageActionType.PKRMA_ReEntry) {
                GameManager.closeGame(j10, true);
            }
        }
    }

    public static /* synthetic */ void p(long j10, long j11, PKRMessageActionType pKRMessageActionType, boolean z10, int i10, Object obj) {
        o(j10, j11, pKRMessageActionType, (i10 & 8) != 0 ? false : z10);
    }

    private final String q(int i10) {
        return i10 != 1 ? i10 != 2 ? i10 != 3 ? i10 != 4 ? "" : "kEMfCanPlayGameStatus_PortraitOnly" : "kEMfCanPlayGameStatus_CasinoLimitExceeded" : "kEMfCanPlayGameStatus_LimitExceeded" : "kEMfCanPlayGameStatus_Duplicate";
    }

    private final void r(u uVar) {
        GameManager.Message e10;
        if (!uVar.c()) {
            uVar.f(true);
            if (uVar.b() == 1 && (e10 = uVar.e()) != null) {
                p0.s(uVar.d(), e10);
                Iterator<a> it = f40256b.iterator();
                while (it.hasNext()) {
                    it.next().p0(uVar.d(), e10);
                }
            }
        }
    }

    private final boolean s(b bVar) {
        String str;
        if (xf.d.n()) {
            return false;
        }
        int d10 = bVar.d();
        if (d10 == 1) {
            str = String.valueOf(GameManager.findGame(bVar.h(), false));
        } else if (d10 != 2) {
            str = "";
        } else {
            str = bVar.f();
        }
        int j10 = j(str, bVar.d());
        if (j10 == 0) {
            O(bVar);
        } else if (j10 != 1) {
            j0(j10);
        } else {
            int z10 = z(str, bVar.d());
            if (z10 >= 0 && bVar.s()) {
                if (!Intrinsics.a(C(bVar), C(f40259e.get(z10)))) {
                    f40259e.set(z10, bVar);
                    Iterator<a> it = f40256b.iterator();
                    while (it.hasNext()) {
                        it.next().V(z10);
                    }
                }
            }
            e0(z10, false, 2, (Object) null);
        }
        if (j10 == 0 || j10 == 1) {
            return true;
        }
        return false;
    }

    public static final boolean t(@NotNull String str, @NotNull m1 m1Var) {
        String d10 = m1Var.d();
        if (d10 == null) {
            d10 = "";
        }
        return f40255a.s(new b(str, 2).n(d10, m1Var));
    }

    public static final boolean u(MiniGameInfo miniGameInfo) {
        return f40255a.s(new b("", 3).o(miniGameInfo));
    }

    public static final boolean v(@NotNull String str) {
        return f40255a.s(new b(str, 1).p((byte) 2));
    }

    public static final b w() {
        if (f40259e.size() <= 0 || f40257c >= f40259e.size()) {
            return null;
        }
        return f40259e.get(f40257c);
    }

    public static final int z(String str, int i10) {
        int size = f40259e.size();
        for (int i11 = 0; i11 < size; i11++) {
            if (f40259e.get(i11).d() == i10 && (str == null || Intrinsics.a(str, f40259e.get(i11).f()))) {
                return i11;
            }
        }
        return -1;
    }

    public final boolean E() {
        b w10 = w();
        if (w10 != null) {
            return w10.r();
        }
        return false;
    }

    public final boolean F() {
        return f40263i;
    }

    public final boolean I() {
        b w10 = w();
        if (w10 != null) {
            return w10.v();
        }
        return false;
    }

    public final boolean J() {
        b w10 = w();
        if (w10 != null) {
            return w10.y();
        }
        return false;
    }

    public final void V(long j10) {
        if (Build.VERSION.SDK_INT >= 24) {
            boolean unused = f40260f.removeIf(new j0(new d(j10)));
            return;
        }
        Iterator<u> it = f40260f.iterator();
        while (it.hasNext()) {
            if (it.next().d() == j10) {
                it.remove();
            }
        }
    }

    public final void f0(boolean z10) {
        f40263i = z10;
    }

    public final boolean k0() {
        GameItem gameItem;
        MfRAMService R1 = MfRAMService.R1();
        if (!R1.P4() || !R1.I4()) {
            return false;
        }
        b w10 = w();
        if (w10 != null) {
            gameItem = w10.j();
        } else {
            gameItem = null;
        }
        boolean Q0 = f0.A0().Q0();
        if (gameItem == null || !gameItem.getHasVideoChat() || !Q0) {
            return false;
        }
        return true;
    }

    public final int m(int i10) {
        if (i10 == 0) {
            return f40259e.size();
        }
        int size = f40259e.size();
        int i11 = 0;
        for (int i12 = 0; i12 < size; i12++) {
            if (f40259e.get(i12).d() == i10) {
                i11++;
            }
        }
        return i11;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:48:0x00a4, code lost:
        if (com.pokerstars.mf.MfRAMService.R1().R6() != false) goto L_0x00a8;
     */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0044  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x0086  */
    /* JADX WARNING: Removed duplicated region for block: B:52:? A[RETURN, SYNTHETIC] */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.pokerstars.mpbba.api.FragmentDelegate.ScreenOrientation n() {
        /*
            r5 = this;
            com.pokerstars.mpbba.api.FragmentDelegate$ScreenOrientation r0 = com.pokerstars.mpbba.api.FragmentDelegate.ScreenOrientation.SENSOR
            boolean r1 = we.g0.D()
            r2 = 1
            if (r1 == 0) goto L_0x002a
            java.util.ArrayList<vf.b> r1 = f40259e
            int r1 = r1.size()
            if (r1 != r2) goto L_0x002a
            java.util.ArrayList<vf.b> r1 = f40259e
            java.lang.Object r1 = kotlin.collections.z.h0(r1)
            vf.b r1 = (vf.b) r1
            boolean r3 = r1.s()
            if (r3 == 0) goto L_0x002a
            com.pokerstars.mf.o3 r1 = r1.i()
            if (r1 == 0) goto L_0x002a
            com.pokerstars.mpbba.api.FragmentDelegate$ScreenOrientation r1 = we.l0.b(r1)
            goto L_0x002b
        L_0x002a:
            r1 = r0
        L_0x002b:
            boolean r3 = we.g0.F()
            if (r3 == 0) goto L_0x003a
            com.pokerstars.mf.k1 r3 = com.pokerstars.mf.k1.RESPONSIVE_TABLET_ORIENTATION
            boolean r3 = r3.on()
            if (r3 == 0) goto L_0x003a
            r1 = r0
        L_0x003a:
            com.pokerstars.mf.MfRAMService r3 = com.pokerstars.mf.MfRAMService.R1()
            boolean r3 = r3.V6()
            if (r3 == 0) goto L_0x0080
            boolean r3 = we.g0.D()
            if (r3 == 0) goto L_0x007f
            vf.b r3 = w()
            if (r3 == 0) goto L_0x0080
            boolean r4 = r3.w()
            if (r4 == 0) goto L_0x0062
            java.lang.String r4 = r3.h()
            boolean r4 = com.pokerstars.mppoker.GameManager.isPortraitThemeSupported(r4)
            if (r4 == 0) goto L_0x0062
            r4 = 1
            goto L_0x0063
        L_0x0062:
            r4 = 0
        L_0x0063:
            if (r4 != 0) goto L_0x006d
            java.util.ArrayList<vf.b> r4 = f40259e
            int r4 = r4.size()
            if (r4 <= r2) goto L_0x006e
        L_0x006d:
            r1 = r0
        L_0x006e:
            boolean r2 = r3.s()
            if (r2 == 0) goto L_0x0080
            com.pokerstars.mf.o3 r2 = r3.i()
            if (r2 == 0) goto L_0x0080
            com.pokerstars.mpbba.api.FragmentDelegate$ScreenOrientation r1 = we.l0.b(r2)
            goto L_0x0080
        L_0x007f:
            r1 = r0
        L_0x0080:
            vf.b r2 = w()
            if (r2 == 0) goto L_0x00a9
            boolean r3 = r2.t()
            if (r3 == 0) goto L_0x00a7
            com.pokerstars.mpsrv.MiniGameInfo r2 = r2.e()
            if (r2 == 0) goto L_0x0097
            com.pokerstars.mpsrv.PYRMiniGameType r2 = r2.getMiniGameType()
            goto L_0x0098
        L_0x0097:
            r2 = 0
        L_0x0098:
            com.pokerstars.mpsrv.PYRMiniGameType r3 = com.pokerstars.mpsrv.PYRMiniGameType.PYRMT_TheDeal2
            if (r2 != r3) goto L_0x00a7
            com.pokerstars.mf.MfRAMService r2 = com.pokerstars.mf.MfRAMService.R1()
            boolean r2 = r2.R6()
            if (r2 == 0) goto L_0x00a7
            goto L_0x00a8
        L_0x00a7:
            r0 = r1
        L_0x00a8:
            r1 = r0
        L_0x00a9:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vf.k0.n():com.pokerstars.mpbba.api.FragmentDelegate$ScreenOrientation");
    }

    public final int x() {
        return f40257c;
    }

    public final long y() {
        b w10 = w();
        if (w10 == null || !w10.w()) {
            return 0;
        }
        return Long.parseLong(w10.f());
    }
}
