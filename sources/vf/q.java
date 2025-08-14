package vf;

import androidx.fragment.app.Fragment;
import com.pokerstars.casinog.fragments.i5;
import com.pokerstars.casinog.fragments.x7;
import com.pokerstars.mf.MfLobbyService;
import com.pokerstars.mf.MfPokerDelegate;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.MfTableServiceDelegate;
import com.pokerstars.mf.a3;
import com.pokerstars.mf.b2;
import com.pokerstars.mf.f4;
import com.pokerstars.mf.i3;
import com.pokerstars.mf.poker.MfPokerSettingsDelegate;
import com.pokerstars.mf.q3;
import com.pokerstars.mf.t6;
import com.pokerstars.mf.y6;
import com.pokerstars.mpbba.api.PlatformApplication;
import com.pokerstars.mpcocos.CocosDirector;
import com.pokerstars.mppoker.BuyInProvider;
import com.pokerstars.mppoker.Engine;
import com.pokerstars.mppoker.Error;
import com.pokerstars.mppoker.GameItem;
import com.pokerstars.mppoker.GameManager;
import com.pokerstars.mppoker.ListProvider;
import com.pokerstars.mppoker.Lobby;
import com.pokerstars.mppoker.NGFilterTypes;
import com.pokerstars.mppoker.NGMaxTableSizeTypes;
import com.pokerstars.mppoker.NGTableHasAnteTypes;
import com.pokerstars.mppoker.NGTableHasCapTypes;
import com.pokerstars.mppoker.NGTableNumTypes;
import com.pokerstars.mppoker.NGTableVariantTypes;
import com.pokerstars.mppoker.NGTournSpeedTypes;
import com.pokerstars.mppoker.NGTournVariantTypes;
import com.pokerstars.mppoker.PKRBuyInRegErrorCode;
import com.pokerstars.mppoker.PKRGameCategoryType;
import com.pokerstars.mppoker.PKRGameType;
import com.pokerstars.mppoker.PKRPMFilter;
import com.pokerstars.mppoker.PKRSideGameStatusType;
import com.pokerstars.mppoker.PKRSideGameType;
import com.pokerstars.mppoker.PKRTableBuyInType;
import com.pokerstars.mppoker.PKRTileListType;
import com.pokerstars.mppoker.PKRWizardType;
import com.pokerstars.mppoker.ProgressivePlusInfo;
import com.pokerstars.mppoker.ProgressivePlusProvider;
import com.pokerstars.mppoker.VectorGameCategoryType;
import com.pokerstars.mppoker.VectorGameManagerCard;
import com.pokerstars.mppoker.VectorGameType;
import com.pokerstars.mppoker.VectorLobbyListInfo;
import com.pokerstars.mppoker.VectorMaxTableSizeType;
import com.pokerstars.mppoker.VectorTableHasAnteType;
import com.pokerstars.mppoker.VectorTableHasCapType;
import com.pokerstars.mppoker.VectorTableVariantType;
import com.pokerstars.mppoker.VectorTournSpeedTypes;
import com.pokerstars.mppoker.VectorTournVariantType;
import com.pokerstars.mppoker.VectorTournamentTicketInfo;
import com.pokerstars.mppoker.VectorUInt16;
import com.pokerstars.mppoker.VectorWizardTableNumTypes;
import com.pokerstars.mpsrv.Authentication;
import com.pokerstars.mpsrv.Configuration;
import com.pokerstars.mpsrv.PYRLimitedLoginMode;
import com.pokerstars.mpsrv.Regulator;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import le.u0;
import org.jetbrains.annotations.NotNull;
import vf.k;

public final class q extends i3<MfPokerDelegate> {
    private static boolean A;
    private static ProgressivePlusProvider B;
    @NotNull
    private static Map<Long, f> C = new LinkedHashMap();
    private static ListProvider.Filter D;
    private static ListProvider.Filter E;
    @NotNull
    private static Map<String, ArrayList<NGTournVariantTypes>> F = new LinkedHashMap();
    @NotNull
    private static List<u0> G = r.j();
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public static final q f40310c = new q();
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private static final Set<String> f40311d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private static final Set<String> f40312e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private static final Set<String> f40313f;
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private static final Set<String> f40314g;
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private static final Set<String> f40315h;
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    private static final Map<String, Set<a>> f40316i = new LinkedHashMap();
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    private static final Map<q3, j> f40317j = new LinkedHashMap();
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    private static final Map<String, ListProvider.ItemListInfo> f40318k = new LinkedHashMap();
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    private static final Map<String, ListProvider.Filter> f40319l = new LinkedHashMap();

    /* renamed from: m  reason: collision with root package name */
    private static BuyInProvider f40320m;

    /* renamed from: n  reason: collision with root package name */
    private static Error f40321n;

    /* renamed from: o  reason: collision with root package name */
    private static List<q0> f40322o;
    /* access modifiers changed from: private */

    /* renamed from: p  reason: collision with root package name */
    public static f f40323p;
    /* access modifiers changed from: private */

    /* renamed from: q  reason: collision with root package name */
    public static m f40324q;

    /* renamed from: r  reason: collision with root package name */
    private static boolean f40325r;

    /* renamed from: s  reason: collision with root package name */
    private static boolean f40326s;

    /* renamed from: t  reason: collision with root package name */
    private static boolean f40327t;

    /* renamed from: u  reason: collision with root package name */
    private static Lobby.Listener f40328u;

    /* renamed from: v  reason: collision with root package name */
    private static GameManager.Listener f40329v;

    /* renamed from: w  reason: collision with root package name */
    private static MfTableServiceDelegate f40330w;

    /* renamed from: x  reason: collision with root package name */
    private static t6 f40331x;

    /* renamed from: y  reason: collision with root package name */
    private static MfPokerSettingsDelegate f40332y;

    /* renamed from: z  reason: collision with root package name */
    private static ListProvider f40333z;

    public interface a {
        void a();

        void b();
    }

    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f40334a;

        /* JADX WARNING: Can't wrap try/catch for region: R(13:0|1|2|3|4|5|6|7|8|9|10|11|13) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0022 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x002b */
        static {
            /*
                com.pokerstars.mppoker.NGFilterTypes[] r0 = com.pokerstars.mppoker.NGFilterTypes.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.pokerstars.mppoker.NGFilterTypes r1 = com.pokerstars.mppoker.NGFilterTypes.NGFilter_GameType     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                com.pokerstars.mppoker.NGFilterTypes r1 = com.pokerstars.mppoker.NGFilterTypes.NGFilter_TableSize     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                com.pokerstars.mppoker.NGFilterTypes r1 = com.pokerstars.mppoker.NGFilterTypes.NGFilter_Speed     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                com.pokerstars.mppoker.NGFilterTypes r1 = com.pokerstars.mppoker.NGFilterTypes.NGFilter_TableNum     // Catch:{ NoSuchFieldError -> 0x002b }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x002b }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x002b }
            L_0x002b:
                com.pokerstars.mppoker.NGFilterTypes r1 = com.pokerstars.mppoker.NGFilterTypes.NGFilter_Last     // Catch:{ NoSuchFieldError -> 0x0034 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0034 }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0034 }
            L_0x0034:
                f40334a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: vf.q.b.<clinit>():void");
        }
    }

    public static final class c extends BuyInProvider {

        static final class a extends t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ long f40335l;

            /* renamed from: m  reason: collision with root package name */
            final /* synthetic */ String f40336m;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            a(long j10, String str) {
                super(0);
                this.f40335l = j10;
                this.f40336m = str;
            }

            @NotNull
            public final String invoke() {
                long j10 = this.f40335l;
                String str = this.f40336m;
                return "PKR - onBuyIn() requestId: " + j10 + ", message: " + str;
            }
        }

        public static final class b extends i3<MfPokerDelegate>.a {

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ long f40337b;

            /* renamed from: c  reason: collision with root package name */
            final /* synthetic */ String f40338c;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            b(long j10, String str) {
                super();
                this.f40337b = j10;
                this.f40338c = str;
            }

            /* renamed from: b */
            public void a(@NotNull MfPokerDelegate mfPokerDelegate) {
                mfPokerDelegate.d(this.f40337b, this.f40338c);
            }
        }

        /* renamed from: vf.q$c$c  reason: collision with other inner class name */
        static final class C0704c extends t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ Error f40339l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            C0704c(Error error) {
                super(0);
                this.f40339l = error;
            }

            @NotNull
            public final String invoke() {
                Error error = this.f40339l;
                return "PKR - onBuyInError() error: " + error;
            }
        }

        public static final class d extends i3<MfPokerDelegate>.a {

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ Error f40340b;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            d(Error error) {
                super();
                this.f40340b = error;
            }

            /* renamed from: b */
            public void a(@NotNull MfPokerDelegate mfPokerDelegate) {
                mfPokerDelegate.e(this.f40340b);
            }
        }

        public static final class e extends i3<MfPokerDelegate>.a {
            e() {
                super();
            }

            /* renamed from: b */
            public void a(@NotNull MfPokerDelegate mfPokerDelegate) {
                mfPokerDelegate.g();
            }
        }

        public static final class f extends i3<MfPokerDelegate>.a {
            f() {
                super();
            }

            /* renamed from: b */
            public void a(@NotNull MfPokerDelegate mfPokerDelegate) {
                mfPokerDelegate.x(q.f40310c.s());
            }
        }

        static final class g extends t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ long f40341l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            g(long j10) {
                super(0);
                this.f40341l = j10;
            }

            @NotNull
            public final String invoke() {
                long j10 = this.f40341l;
                return "PKR - onLeave() requestId: " + j10;
            }
        }

        public static final class h extends i3<MfPokerDelegate>.a {

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ long f40342b;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            h(long j10) {
                super();
                this.f40342b = j10;
            }

            /* renamed from: b */
            public void a(@NotNull MfPokerDelegate mfPokerDelegate) {
                mfPokerDelegate.y(this.f40342b);
            }
        }

        static final class i extends t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ Error f40343l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            i(Error error) {
                super(0);
                this.f40343l = error;
            }

            @NotNull
            public final String invoke() {
                Error error = this.f40343l;
                return "PKR - onLeaveError() error: " + error;
            }
        }

        public static final class j extends i3<MfPokerDelegate>.a {

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ Error f40344b;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            j(Error error) {
                super();
                this.f40344b = error;
            }

            /* renamed from: b */
            public void a(@NotNull MfPokerDelegate mfPokerDelegate) {
                mfPokerDelegate.z(this.f40344b);
            }
        }

        static final class k extends t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ Error f40345l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            k(Error error) {
                super(0);
                this.f40345l = error;
            }

            @NotNull
            public final String invoke() {
                Error error = this.f40345l;
                return "PKR - onStartError() error: " + error;
            }
        }

        public static final class l extends i3<MfPokerDelegate>.a {

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ Error f40346b;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            l(Error error) {
                super();
                this.f40346b = error;
            }

            /* renamed from: b */
            public void a(@NotNull MfPokerDelegate mfPokerDelegate) {
                mfPokerDelegate.Q(this.f40346b);
            }
        }

        static final class m extends t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            public static final m f40347l = new m();

            m() {
                super(0);
            }

            @NotNull
            public final String invoke() {
                return "PKR - onTableSeated()";
            }
        }

        public static final class n extends i3<MfPokerDelegate>.a {
            n() {
                super();
            }

            /* renamed from: b */
            public void a(@NotNull MfPokerDelegate mfPokerDelegate) {
                mfPokerDelegate.R();
            }
        }

        c(String str) {
            super(str);
        }

        public void onBuyIn(long j10, @NotNull String str) {
            a3.J(a3.f30956a, this, com.pokerstars.mf.f.POKER, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new a(j10, str), 6, (Object) null);
            m t10 = q.t();
            boolean z10 = true;
            if (t10 == null || !t10.j()) {
                z10 = false;
            }
            if (z10) {
                Lobby.requestTournamentTickets();
            }
            super.onBuyIn(j10, str);
            q.f40310c.b(new b(j10, str));
        }

        public void onBuyInError(@NotNull Error error) {
            a3.J(a3.f30956a, this, com.pokerstars.mf.f.POKER, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new C0704c(error), 6, (Object) null);
            sd.c.f28159a.u(error.getMessage());
            super.onBuyInError(error);
            q.f40310c.b(new d(error));
        }

        public void onExternalMiniGameUrlTagUpdated() {
            String str;
            f f10 = q.f40323p;
            if (f10 != null) {
                BuyInProvider u10 = q.f40310c.u();
                if (u10 != null) {
                    str = u10.getExternalMiniGameUrlTag();
                } else {
                    str = null;
                }
                f10.e0(str);
            }
            q.f40310c.b(new e());
        }

        public void onInfoUpdated() {
            super.onInfoUpdated();
            q qVar = q.f40310c;
            qVar.d0(s0.a(getGameItem().getAwards()));
            f fVar = new f(0, getGameItem(), this);
            m mVar = new m(getInfo());
            q.f40323p = fVar;
            q.f40324q = mVar;
            MfLobbyService.n1().P();
            if (isInfoReady()) {
                qVar.b(new f());
            }
        }

        public void onLeave(long j10) {
            a3.J(a3.f30956a, this, com.pokerstars.mf.f.POKER, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new g(j10), 6, (Object) null);
            super.onLeave(j10);
            q.f40310c.b(new h(j10));
        }

        public void onLeaveError(@NotNull Error error) {
            a3.J(a3.f30956a, this, com.pokerstars.mf.f.POKER, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new i(error), 6, (Object) null);
            sd.c.f28159a.u(error.getMessage());
            super.onLeaveError(error);
            q.f40310c.b(new j(error));
        }

        public void onStartError(@NotNull Error error) {
            boolean z10;
            Error error2;
            a3.J(a3.f30956a, this, com.pokerstars.mf.f.POKER, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new k(error), 6, (Object) null);
            sd.c.f28159a.u(error.getMessage());
            super.onStartError(error);
            q qVar = q.f40310c;
            short code = error.getCode();
            boolean z11 = false;
            if (code == PKRBuyInRegErrorCode.PKRBIREC_RGLossLimit.swigValue() || code == PKRBuyInRegErrorCode.PKRBIREC_FrNotAllowedSharedLiquidity.swigValue()) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10 || code == PKRBuyInRegErrorCode.PKRBIREC_BannedByRegulator.swigValue()) {
                z11 = true;
            }
            if (z11) {
                error2 = error;
            } else {
                error2 = null;
            }
            qVar.e0(error2);
            qVar.b(new l(error));
        }

        public void onTableSeated() {
            a3.J(a3.f30956a, this, com.pokerstars.mf.f.POKER, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, m.f40347l, 6, (Object) null);
            super.onTableSeated();
            q.f40310c.b(new n());
        }
    }

    public static final class d extends i3<MfPokerDelegate>.a {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ q3 f40348b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ long f40349c;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        d(q3 q3Var, long j10) {
            super();
            this.f40348b = q3Var;
            this.f40349c = j10;
        }

        /* renamed from: b */
        public void a(@NotNull MfPokerDelegate mfPokerDelegate) {
            mfPokerDelegate.f(this.f40348b, this.f40349c);
        }
    }

    public static final class e extends i3<MfPokerDelegate>.a {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f40350b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ List<String> f40351c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ List<String> f40352d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ boolean f40353e;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        e(int i10, List<String> list, List<String> list2, boolean z10) {
            super();
            this.f40350b = i10;
            this.f40351c = list;
            this.f40352d = list2;
            this.f40353e = z10;
        }

        /* renamed from: b */
        public void a(@NotNull MfPokerDelegate mfPokerDelegate) {
            mfPokerDelegate.i(this.f40350b, this.f40351c, this.f40352d, this.f40353e);
        }
    }

    public static final class f extends ProgressivePlusProvider {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ q f40354a;

        static final class a extends t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ long f40355l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            a(long j10) {
                super(0);
                this.f40355l = j10;
            }

            @NotNull
            public final String invoke() {
                long j10 = this.f40355l;
                return "PKR - onEntriesUpdated() requestId: " + j10;
            }
        }

        public static final class b extends i3<MfPokerDelegate>.a {

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ long f40356b;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            b(q qVar, long j10) {
                super();
                this.f40356b = j10;
            }

            /* renamed from: b */
            public void a(@NotNull MfPokerDelegate mfPokerDelegate) {
                mfPokerDelegate.I(this.f40356b);
            }
        }

        static final class c extends t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            public static final c f40357l = new c();

            c() {
                super(0);
            }

            @NotNull
            public final String invoke() {
                return "PKR - onFeaturedUpdated()";
            }
        }

        public static final class d extends i3<MfPokerDelegate>.a {
            d(q qVar) {
                super();
            }

            /* renamed from: b */
            public void a(@NotNull MfPokerDelegate mfPokerDelegate) {
                mfPokerDelegate.J();
            }
        }

        public static final class e extends i3<MfPokerDelegate>.a {
            e(q qVar) {
                super();
            }

            /* renamed from: b */
            public void a(@NotNull MfPokerDelegate mfPokerDelegate) {
                mfPokerDelegate.K();
            }
        }

        /* renamed from: vf.q$f$f  reason: collision with other inner class name */
        static final class C0705f extends t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ long f40358l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            C0705f(long j10) {
                super(0);
                this.f40358l = j10;
            }

            @NotNull
            public final String invoke() {
                long j10 = this.f40358l;
                return "PKR - onUnregistered() requestId: " + j10;
            }
        }

        public static final class g extends i3<MfPokerDelegate>.a {

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ long f40359b;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            g(q qVar, long j10) {
                super();
                this.f40359b = j10;
            }

            /* renamed from: b */
            public void a(@NotNull MfPokerDelegate mfPokerDelegate) {
                mfPokerDelegate.L(this.f40359b);
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        f(q qVar, long j10) {
            super(j10);
            this.f40354a = qVar;
        }

        public void onEntriesUpdated(long j10) {
            a3.J(a3.f30956a, this, com.pokerstars.mf.f.POKER, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new a(j10), 6, (Object) null);
            q qVar = this.f40354a;
            qVar.b(new b(qVar, j10));
        }

        public void onFeaturedUpdated() {
            a3.J(a3.f30956a, this, com.pokerstars.mf.f.POKER, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, c.f40357l, 6, (Object) null);
            q qVar = this.f40354a;
            qVar.b(new d(qVar));
        }

        public void onInfoUpdated() {
            q qVar = this.f40354a;
            qVar.b(new e(qVar));
        }

        public void onUnregistered(long j10) {
            a3.J(a3.f30956a, this, com.pokerstars.mf.f.POKER, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new C0705f(j10), 6, (Object) null);
            q qVar = this.f40354a;
            qVar.b(new g(qVar, j10));
        }
    }

    public static final class g extends Lobby.Listener {

        static final class a extends kotlin.jvm.internal.t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ long f40360l;

            /* renamed from: m  reason: collision with root package name */
            final /* synthetic */ VectorLobbyListInfo f40361m;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            a(long j10, VectorLobbyListInfo vectorLobbyListInfo) {
                super(0);
                this.f40360l = j10;
                this.f40361m = vectorLobbyListInfo;
            }

            @NotNull
            public final String invoke() {
                long j10 = this.f40360l;
                VectorLobbyListInfo vectorLobbyListInfo = this.f40361m;
                Integer valueOf = vectorLobbyListInfo != null ? Integer.valueOf(vectorLobbyListInfo.size()) : null;
                return "PKR - onBrandedLobbiesUpdated() requestId: " + j10 + ", brandedLobbyInfo.size: " + valueOf;
            }
        }

        public static final class b extends i3<MfPokerDelegate>.a {

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ long f40362b;

            /* renamed from: c  reason: collision with root package name */
            final /* synthetic */ VectorLobbyListInfo f40363c;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            b(long j10, VectorLobbyListInfo vectorLobbyListInfo) {
                super();
                this.f40362b = j10;
                this.f40363c = vectorLobbyListInfo;
            }

            /* renamed from: b */
            public void a(@NotNull MfPokerDelegate mfPokerDelegate) {
                mfPokerDelegate.c(this.f40362b, this.f40363c);
            }
        }

        static final class c extends kotlin.jvm.internal.t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ Error f40364l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            c(Error error) {
                super(0);
                this.f40364l = error;
            }

            @NotNull
            public final String invoke() {
                short code = this.f40364l.getCode();
                return "onFailureTableConnection() " + code;
            }
        }

        public static final class d extends i3<MfPokerDelegate>.a {

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ Error f40365b;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            d(Error error) {
                super();
                this.f40365b = error;
            }

            /* renamed from: b */
            public void a(@NotNull MfPokerDelegate mfPokerDelegate) {
                mfPokerDelegate.h(this.f40365b);
            }
        }

        public static final class e extends i3<MfPokerDelegate>.a {
            e() {
                super();
            }

            /* renamed from: b */
            public void a(@NotNull MfPokerDelegate mfPokerDelegate) {
                mfPokerDelegate.A();
            }
        }

        static final class f extends kotlin.jvm.internal.t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ String f40366l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            f(String str) {
                super(0);
                this.f40366l = str;
            }

            @NotNull
            public final String invoke() {
                String str = this.f40366l;
                return "PKR - onOpenApplicationURL() url: " + str;
            }
        }

        /* renamed from: vf.q$g$g  reason: collision with other inner class name */
        public static final class C0706g extends i3<MfPokerDelegate>.a {

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ String f40367b;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            C0706g(String str) {
                super();
                this.f40367b = str;
            }

            /* renamed from: b */
            public void a(@NotNull MfPokerDelegate mfPokerDelegate) {
                mfPokerDelegate.B(this.f40367b);
            }
        }

        static final class h extends kotlin.jvm.internal.t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ long f40368l;

            /* renamed from: m  reason: collision with root package name */
            final /* synthetic */ Lobby.BrandedLobbyData f40369m;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            h(long j10, Lobby.BrandedLobbyData brandedLobbyData) {
                super(0);
                this.f40368l = j10;
                this.f40369m = brandedLobbyData;
            }

            @NotNull
            public final String invoke() {
                long j10 = this.f40368l;
                Lobby.BrandedLobbyData brandedLobbyData = this.f40369m;
                return "PKR - onOpenBrandedLobby() requestId: " + j10 + ", brandedLobbyData: " + brandedLobbyData;
            }
        }

        public static final class i extends i3<MfPokerDelegate>.a {

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ long f40370b;

            /* renamed from: c  reason: collision with root package name */
            final /* synthetic */ Lobby.BrandedLobbyData f40371c;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            i(long j10, Lobby.BrandedLobbyData brandedLobbyData) {
                super();
                this.f40370b = j10;
                this.f40371c = brandedLobbyData;
            }

            /* renamed from: b */
            public void a(@NotNull MfPokerDelegate mfPokerDelegate) {
                mfPokerDelegate.C(this.f40370b, this.f40371c);
            }
        }

        static final class j extends kotlin.jvm.internal.t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ long f40372l;

            /* renamed from: m  reason: collision with root package name */
            final /* synthetic */ String f40373m;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            j(long j10, String str) {
                super(0);
                this.f40372l = j10;
                this.f40373m = str;
            }

            @NotNull
            public final String invoke() {
                long j10 = this.f40372l;
                String str = this.f40373m;
                return "PKR - onOpenTable() requestId: " + j10 + ", tableDesc: " + str;
            }
        }

        public static final class k extends i3<MfPokerDelegate>.a {

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ long f40374b;

            /* renamed from: c  reason: collision with root package name */
            final /* synthetic */ String f40375c;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            k(long j10, String str) {
                super();
                this.f40374b = j10;
                this.f40375c = str;
            }

            /* renamed from: b */
            public void a(@NotNull MfPokerDelegate mfPokerDelegate) {
                mfPokerDelegate.D(this.f40374b, this.f40375c);
            }
        }

        static final class l extends kotlin.jvm.internal.t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ long f40376l;

            /* renamed from: m  reason: collision with root package name */
            final /* synthetic */ String f40377m;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            l(long j10, String str) {
                super(0);
                this.f40376l = j10;
                this.f40377m = str;
            }

            @NotNull
            public final String invoke() {
                long j10 = this.f40376l;
                String str = this.f40377m;
                return "PKR - onOpenTableBuyIn() requestId: " + j10 + ", tableBuyInDesc: " + str;
            }
        }

        public static final class m extends i3<MfPokerDelegate>.a {

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ long f40378b;

            /* renamed from: c  reason: collision with root package name */
            final /* synthetic */ String f40379c;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            m(long j10, String str) {
                super();
                this.f40378b = j10;
                this.f40379c = str;
            }

            /* renamed from: b */
            public void a(@NotNull MfPokerDelegate mfPokerDelegate) {
                mfPokerDelegate.E(this.f40378b, this.f40379c);
            }
        }

        static final class n extends kotlin.jvm.internal.t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ long f40380l;

            /* renamed from: m  reason: collision with root package name */
            final /* synthetic */ String f40381m;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            n(long j10, String str) {
                super(0);
                this.f40380l = j10;
                this.f40381m = str;
            }

            @NotNull
            public final String invoke() {
                long j10 = this.f40380l;
                String str = this.f40381m;
                return "PKR - onOpenTournament() requestId: " + j10 + ", tournamentDesc: " + str;
            }
        }

        public static final class o extends i3<MfPokerDelegate>.a {

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ long f40382b;

            /* renamed from: c  reason: collision with root package name */
            final /* synthetic */ String f40383c;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            o(long j10, String str) {
                super();
                this.f40382b = j10;
                this.f40383c = str;
            }

            /* renamed from: b */
            public void a(@NotNull MfPokerDelegate mfPokerDelegate) {
                mfPokerDelegate.F(this.f40382b, this.f40383c);
            }
        }

        static final class p extends kotlin.jvm.internal.t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ Error f40384l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            p(Error error) {
                super(0);
                this.f40384l = error;
            }

            @NotNull
            public final String invoke() {
                Error error = this.f40384l;
                return "PKR - onOpenTournamentError() error: " + error;
            }
        }

        /* renamed from: vf.q$g$q  reason: collision with other inner class name */
        public static final class C0707q extends i3<MfPokerDelegate>.a {

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ Error f40385b;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            C0707q(Error error) {
                super();
                this.f40385b = error;
            }

            /* renamed from: b */
            public void a(@NotNull MfPokerDelegate mfPokerDelegate) {
                mfPokerDelegate.G(this.f40385b);
            }
        }

        static final class r extends kotlin.jvm.internal.t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            public static final r f40386l = new r();

            r() {
                super(0);
            }

            @NotNull
            public final String invoke() {
                return "PKR - onPoolBlockStateUpdated()";
            }
        }

        public static final class s extends i3<MfPokerDelegate>.a {
            s() {
                super();
            }

            /* renamed from: b */
            public void a(@NotNull MfPokerDelegate mfPokerDelegate) {
                mfPokerDelegate.H();
            }
        }

        public static final class t extends i3<MfPokerDelegate>.a {
            t() {
                super();
            }

            /* renamed from: b */
            public void a(@NotNull MfPokerDelegate mfPokerDelegate) {
                mfPokerDelegate.N();
            }
        }

        static final class u extends kotlin.jvm.internal.t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ long f40387l;

            /* renamed from: m  reason: collision with root package name */
            final /* synthetic */ VectorTournamentTicketInfo f40388m;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            u(long j10, VectorTournamentTicketInfo vectorTournamentTicketInfo) {
                super(0);
                this.f40387l = j10;
                this.f40388m = vectorTournamentTicketInfo;
            }

            @NotNull
            public final String invoke() {
                long j10 = this.f40387l;
                VectorTournamentTicketInfo vectorTournamentTicketInfo = this.f40388m;
                return "PKR - onTournamentTickets() requestId: " + j10 + ", tickets: " + vectorTournamentTicketInfo;
            }
        }

        static final class v extends kotlin.jvm.internal.t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ Error f40389l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            v(Error error) {
                super(0);
                this.f40389l = error;
            }

            @NotNull
            public final String invoke() {
                Error error = this.f40389l;
                return "PKR - onWizardError() error: " + error;
            }
        }

        public static final class w extends i3<MfPokerDelegate>.a {

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ Error f40390b;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            w(Error error) {
                super();
                this.f40390b = error;
            }

            /* renamed from: b */
            public void a(@NotNull MfPokerDelegate mfPokerDelegate) {
                mfPokerDelegate.T(this.f40390b);
            }
        }

        g() {
        }

        /* access modifiers changed from: private */
        public static final void b(long j10, VectorLobbyListInfo vectorLobbyListInfo) {
            q.f40310c.b(new b(j10, vectorLobbyListInfo));
        }

        public void onBrandedLobbiesUpdated(long j10, VectorLobbyListInfo vectorLobbyListInfo) {
            a3.J(a3.f30956a, this, com.pokerstars.mf.f.POKER, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new a(j10, vectorLobbyListInfo), 6, (Object) null);
            if (vectorLobbyListInfo != null) {
                k.f40241a.d(vectorLobbyListInfo);
                MfLobbyService.n1().Q(new r(j10, vectorLobbyListInfo));
            }
        }

        public void onCurrentGamesUpdated() {
            q.f40310c.T();
        }

        public void onCurrentTablesOpened(long j10, long j11, long j12) {
            boolean z10;
            if (Authentication.getLimitedLoginMode() == PYRLimitedLoginMode.PYRLLM_Normal || MfLobbyService.n1().U2()) {
                q qVar = q.f40310c;
                if (j11 > 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                qVar.j0(z10);
            }
        }

        public void onFailureTableConnection(@NotNull Error error) {
            a3.J(a3.f30956a, this, com.pokerstars.mf.f.POKER, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new c(error), 6, (Object) null);
            q.f40310c.b(new d(error));
        }

        public void onMainLobbyAvailability() {
            q.f40310c.b(new e());
        }

        public void onOpenApplicationURL(@NotNull String str) {
            a3.J(a3.f30956a, this, com.pokerstars.mf.f.POKER, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new f(str), 6, (Object) null);
            q.f40310c.b(new C0706g(str));
        }

        public void onOpenBrandedLobby(long j10, @NotNull Lobby.BrandedLobbyData brandedLobbyData) {
            a3.J(a3.f30956a, this, com.pokerstars.mf.f.POKER, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new h(j10, brandedLobbyData), 6, (Object) null);
            q.f40310c.b(new i(j10, brandedLobbyData));
        }

        public void onOpenTable(long j10, @NotNull String str) {
            a3.J(a3.f30956a, this, com.pokerstars.mf.f.POKER, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new j(j10, str), 6, (Object) null);
            q.f40310c.b(new k(j10, str));
        }

        public void onOpenTableBuyIn(long j10, @NotNull String str) {
            a3.J(a3.f30956a, this, com.pokerstars.mf.f.POKER, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new l(j10, str), 6, (Object) null);
            q qVar = q.f40310c;
            qVar.m(str);
            qVar.b(new m(j10, str));
        }

        public void onOpenTournament(long j10, @NotNull String str) {
            a3.J(a3.f30956a, this, com.pokerstars.mf.f.POKER, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new n(j10, str), 6, (Object) null);
            q.f40310c.b(new o(j10, str));
        }

        public void onOpenTournamentError(@NotNull Error error) {
            a3.J(a3.f30956a, this, com.pokerstars.mf.f.POKER, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new p(error), 6, (Object) null);
            q.f40310c.b(new C0707q(error));
        }

        public void onPoolBlockStateUpdated() {
            a3.J(a3.f30956a, this, com.pokerstars.mf.f.POKER, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, r.f40386l, 6, (Object) null);
            q.f40310c.b(new s());
        }

        public void onRingGamesLobbyAvailability() {
            q.f40310c.b(new t());
        }

        public void onTournamentTickets(long j10, VectorTournamentTicketInfo vectorTournamentTicketInfo) {
            boolean z10;
            a3.J(a3.f30956a, this, com.pokerstars.mf.f.POKER, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new u(j10, vectorTournamentTicketInfo), 6, (Object) null);
            if (vectorTournamentTicketInfo != null) {
                List<u0> b10 = u0.f27015i.b(vectorTournamentTicketInfo);
                ArrayList arrayList = new ArrayList();
                for (T next : b10) {
                    if (((u0) next).a() > Configuration.getServerTime()) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (z10) {
                        arrayList.add(next);
                    }
                }
                if (!Intrinsics.a(arrayList, q.E())) {
                    q.m0(arrayList);
                    MfRAMService.R1().P5();
                }
            }
            MfRAMService.R1().O5(j10);
        }

        public void onWizardError(@NotNull Error error) {
            a3.J(a3.f30956a, this, com.pokerstars.mf.f.POKER, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new v(error), 6, (Object) null);
            q.f40310c.b(new w(error));
        }
    }

    public static final class h extends ListProvider {
        h(PKRTileListType pKRTileListType) {
            super(pKRTileListType);
        }

        public void onItemsReloaded(long j10, @NotNull ListProvider.ItemListInfo itemListInfo) {
            boolean z10;
            q qVar = q.f40310c;
            if (getTotalCount() > 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            qVar.i0(z10);
            x7.A0.c().b2();
        }
    }

    public static final class i extends GameManager.Listener {

        static final class a extends kotlin.jvm.internal.t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            public static final a f40391l = new a();

            a() {
                super(0);
            }

            @NotNull
            public final String invoke() {
                return "PKR - onGamblingTestRequested()";
            }
        }

        static final class a0 extends kotlin.jvm.internal.t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            public static final a0 f40392l = new a0();

            a0() {
                super(0);
            }

            @NotNull
            public final String invoke() {
                return "PKR - onResponsibleGamingRequested()";
            }
        }

        public static final class b extends i3<MfPokerDelegate>.a {
            b() {
                super();
            }

            /* renamed from: b */
            public void a(@NotNull MfPokerDelegate mfPokerDelegate) {
                mfPokerDelegate.j();
            }
        }

        public static final class b0 extends i3<MfPokerDelegate>.a {
            b0() {
                super();
            }

            /* renamed from: b */
            public void a(@NotNull MfPokerDelegate mfPokerDelegate) {
                mfPokerDelegate.M();
            }
        }

        static final class c extends kotlin.jvm.internal.t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ long f40393l;

            /* renamed from: m  reason: collision with root package name */
            final /* synthetic */ boolean f40394m;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            c(long j10, boolean z10) {
                super(0);
                this.f40393l = j10;
                this.f40394m = z10;
            }

            @NotNull
            public final String invoke() {
                long j10 = this.f40393l;
                String p10 = a3.p(Boolean.valueOf(this.f40394m));
                return "PKR - onGameActionRequired() gameId: " + j10 + ", actionRequired: " + p10;
            }
        }

        static final class c0 extends kotlin.jvm.internal.t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            public static final c0 f40395l = new c0();

            c0() {
                super(0);
            }

            @NotNull
            public final String invoke() {
                return "PKR - onSelfExclusionRequested()";
            }
        }

        public static final class d extends i3<MfPokerDelegate>.a {

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ long f40396b;

            /* renamed from: c  reason: collision with root package name */
            final /* synthetic */ boolean f40397c;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            d(long j10, boolean z10) {
                super();
                this.f40396b = j10;
                this.f40397c = z10;
            }

            /* renamed from: b */
            public void a(@NotNull MfPokerDelegate mfPokerDelegate) {
                mfPokerDelegate.k(this.f40396b, this.f40397c);
            }
        }

        public static final class d0 extends i3<MfPokerDelegate>.a {
            d0() {
                super();
            }

            /* renamed from: b */
            public void a(@NotNull MfPokerDelegate mfPokerDelegate) {
                mfPokerDelegate.O();
            }
        }

        static final class e extends kotlin.jvm.internal.t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ long f40398l;

            /* renamed from: m  reason: collision with root package name */
            final /* synthetic */ boolean f40399m;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            e(long j10, boolean z10) {
                super(0);
                this.f40398l = j10;
                this.f40399m = z10;
            }

            @NotNull
            public final String invoke() {
                long j10 = this.f40398l;
                String p10 = a3.p(Boolean.valueOf(this.f40399m));
                return "PKR - onGameAddOnOpen() gameId: " + j10 + ", addOnOpen: " + p10;
            }
        }

        static final class e0 extends kotlin.jvm.internal.t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ long f40400l;

            /* renamed from: m  reason: collision with root package name */
            final /* synthetic */ boolean f40401m;

            /* renamed from: n  reason: collision with root package name */
            final /* synthetic */ boolean f40402n;

            /* renamed from: o  reason: collision with root package name */
            final /* synthetic */ String f40403o;

            /* renamed from: p  reason: collision with root package name */
            final /* synthetic */ String f40404p;

            /* renamed from: q  reason: collision with root package name */
            final /* synthetic */ PKRSideGameType f40405q;

            /* renamed from: r  reason: collision with root package name */
            final /* synthetic */ PKRSideGameStatusType f40406r;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            e0(long j10, boolean z10, boolean z11, String str, String str2, PKRSideGameType pKRSideGameType, PKRSideGameStatusType pKRSideGameStatusType) {
                super(0);
                this.f40400l = j10;
                this.f40401m = z10;
                this.f40402n = z11;
                this.f40403o = str;
                this.f40404p = str2;
                this.f40405q = pKRSideGameType;
                this.f40406r = pKRSideGameStatusType;
            }

            @NotNull
            public final String invoke() {
                long j10 = this.f40400l;
                String p10 = a3.p(Boolean.valueOf(this.f40401m));
                String p11 = a3.p(Boolean.valueOf(this.f40402n));
                String str = this.f40403o;
                String str2 = this.f40404p;
                PKRSideGameType pKRSideGameType = this.f40405q;
                PKRSideGameStatusType pKRSideGameStatusType = this.f40406r;
                return "PKR - onSideGameUpdated() gameId: " + j10 + ", visible: " + p10 + ", showNudge: " + p11 + ", topText: " + str + ", bottomText: " + str2 + ", gameType: " + pKRSideGameType + ", gameStatus: " + pKRSideGameStatusType;
            }
        }

        public static final class f extends i3<MfPokerDelegate>.a {

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ long f40407b;

            /* renamed from: c  reason: collision with root package name */
            final /* synthetic */ boolean f40408c;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            f(long j10, boolean z10) {
                super();
                this.f40407b = j10;
                this.f40408c = z10;
            }

            /* renamed from: b */
            public void a(@NotNull MfPokerDelegate mfPokerDelegate) {
                mfPokerDelegate.l(this.f40407b, this.f40408c);
            }
        }

        public static final class f0 extends i3<MfPokerDelegate>.a {

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ long f40409b;

            /* renamed from: c  reason: collision with root package name */
            final /* synthetic */ boolean f40410c;

            /* renamed from: d  reason: collision with root package name */
            final /* synthetic */ boolean f40411d;

            /* renamed from: e  reason: collision with root package name */
            final /* synthetic */ String f40412e;

            /* renamed from: f  reason: collision with root package name */
            final /* synthetic */ String f40413f;

            /* renamed from: g  reason: collision with root package name */
            final /* synthetic */ PKRSideGameType f40414g;

            /* renamed from: h  reason: collision with root package name */
            final /* synthetic */ PKRSideGameStatusType f40415h;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            f0(long j10, boolean z10, boolean z11, String str, String str2, PKRSideGameType pKRSideGameType, PKRSideGameStatusType pKRSideGameStatusType) {
                super();
                this.f40409b = j10;
                this.f40410c = z10;
                this.f40411d = z11;
                this.f40412e = str;
                this.f40413f = str2;
                this.f40414g = pKRSideGameType;
                this.f40415h = pKRSideGameStatusType;
            }

            /* renamed from: b */
            public void a(@NotNull MfPokerDelegate mfPokerDelegate) {
                mfPokerDelegate.P(this.f40409b, this.f40410c, this.f40411d, this.f40412e, this.f40413f, this.f40414g, this.f40415h);
            }
        }

        static final class g extends kotlin.jvm.internal.t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ long f40416l;

            /* renamed from: m  reason: collision with root package name */
            final /* synthetic */ boolean f40417m;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            g(long j10, boolean z10) {
                super(0);
                this.f40416l = j10;
                this.f40417m = z10;
            }

            @NotNull
            public final String invoke() {
                long j10 = this.f40416l;
                String p10 = a3.p(Boolean.valueOf(this.f40417m));
                return "PKR - onGameAddStacksOpen() gameId: " + j10 + ", addStacksOpen: " + p10;
            }
        }

        static final class g0 extends kotlin.jvm.internal.t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ long f40418l;

            /* renamed from: m  reason: collision with root package name */
            final /* synthetic */ String f40419m;

            /* renamed from: n  reason: collision with root package name */
            final /* synthetic */ String f40420n;

            /* renamed from: o  reason: collision with root package name */
            final /* synthetic */ String f40421o;

            /* renamed from: p  reason: collision with root package name */
            final /* synthetic */ long f40422p;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            g0(long j10, String str, String str2, String str3, long j11) {
                super(0);
                this.f40418l = j10;
                this.f40419m = str;
                this.f40420n = str2;
                this.f40421o = str3;
                this.f40422p = j11;
            }

            @NotNull
            public final String invoke() {
                long j10 = this.f40418l;
                String str = this.f40419m;
                String str2 = this.f40420n;
                String str3 = this.f40421o;
                long j11 = this.f40422p;
                return "PKR - onUserActionReported() gameId: " + j10 + ", category: " + str + ", action: " + str2 + ", label: " + str3 + ", value: " + j11;
            }
        }

        public static final class h extends i3<MfPokerDelegate>.a {

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ long f40423b;

            /* renamed from: c  reason: collision with root package name */
            final /* synthetic */ boolean f40424c;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            h(long j10, boolean z10) {
                super();
                this.f40423b = j10;
                this.f40424c = z10;
            }

            /* renamed from: b */
            public void a(@NotNull MfPokerDelegate mfPokerDelegate) {
                mfPokerDelegate.m(this.f40423b, this.f40424c);
            }
        }

        public static final class h0 extends i3<MfPokerDelegate>.a {

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ long f40425b;

            /* renamed from: c  reason: collision with root package name */
            final /* synthetic */ String f40426c;

            /* renamed from: d  reason: collision with root package name */
            final /* synthetic */ String f40427d;

            /* renamed from: e  reason: collision with root package name */
            final /* synthetic */ String f40428e;

            /* renamed from: f  reason: collision with root package name */
            final /* synthetic */ long f40429f;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            h0(long j10, String str, String str2, String str3, long j11) {
                super();
                this.f40425b = j10;
                this.f40426c = str;
                this.f40427d = str2;
                this.f40428e = str3;
                this.f40429f = j11;
            }

            /* renamed from: b */
            public void a(@NotNull MfPokerDelegate mfPokerDelegate) {
                mfPokerDelegate.S(this.f40425b, this.f40426c, this.f40427d, this.f40428e, this.f40429f);
            }
        }

        /* renamed from: vf.q$i$i  reason: collision with other inner class name */
        static final class C0708i extends kotlin.jvm.internal.t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ long f40430l;

            /* renamed from: m  reason: collision with root package name */
            final /* synthetic */ byte f40431m;

            /* renamed from: n  reason: collision with root package name */
            final /* synthetic */ VectorGameManagerCard f40432n;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            C0708i(long j10, byte b10, VectorGameManagerCard vectorGameManagerCard) {
                super(0);
                this.f40430l = j10;
                this.f40431m = b10;
                this.f40432n = vectorGameManagerCard;
            }

            @NotNull
            public final String invoke() {
                long j10 = this.f40430l;
                byte b10 = this.f40431m;
                VectorGameManagerCard vectorGameManagerCard = this.f40432n;
                return "PKR - onGameCardsUpdated() gameId: " + j10 + ", cardNum: " + b10 + ", cards: " + vectorGameManagerCard;
            }
        }

        public static final class j extends i3<MfPokerDelegate>.a {

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ long f40433b;

            /* renamed from: c  reason: collision with root package name */
            final /* synthetic */ byte f40434c;

            /* renamed from: d  reason: collision with root package name */
            final /* synthetic */ VectorGameManagerCard f40435d;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            j(long j10, byte b10, VectorGameManagerCard vectorGameManagerCard) {
                super();
                this.f40433b = j10;
                this.f40434c = b10;
                this.f40435d = vectorGameManagerCard;
            }

            /* renamed from: b */
            public void a(@NotNull MfPokerDelegate mfPokerDelegate) {
                mfPokerDelegate.n(this.f40433b, this.f40434c, this.f40435d);
            }
        }

        static final class k extends kotlin.jvm.internal.t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ long f40436l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            k(long j10) {
                super(0);
                this.f40436l = j10;
            }

            @NotNull
            public final String invoke() {
                long j10 = this.f40436l;
                return "PKR - onGameClosed() gameId: " + j10;
            }
        }

        public static final class l extends i3<MfPokerDelegate>.a {

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ long f40437b;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            l(long j10) {
                super();
                this.f40437b = j10;
            }

            /* renamed from: b */
            public void a(@NotNull MfPokerDelegate mfPokerDelegate) {
                mfPokerDelegate.o(this.f40437b);
            }
        }

        static final class m extends kotlin.jvm.internal.t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ long f40438l;

            /* renamed from: m  reason: collision with root package name */
            final /* synthetic */ long f40439m;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            m(long j10, long j11) {
                super(0);
                this.f40438l = j10;
                this.f40439m = j11;
            }

            @NotNull
            public final String invoke() {
                long j10 = this.f40438l;
                long j11 = this.f40439m;
                return "PKR - onGameHideMessage() gameId: " + j10 + ", messageId: " + j11;
            }
        }

        public static final class n extends i3<MfPokerDelegate>.a {

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ long f40440b;

            /* renamed from: c  reason: collision with root package name */
            final /* synthetic */ long f40441c;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            n(long j10, long j11) {
                super();
                this.f40440b = j10;
                this.f40441c = j11;
            }

            /* renamed from: b */
            public void a(@NotNull MfPokerDelegate mfPokerDelegate) {
                mfPokerDelegate.p(this.f40440b, this.f40441c);
            }
        }

        static final class o extends kotlin.jvm.internal.t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ long f40442l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            o(long j10) {
                super(0);
                this.f40442l = j10;
            }

            @NotNull
            public final String invoke() {
                long j10 = this.f40442l;
                return "PKR - onGameItemUpdated() gameId: " + j10;
            }
        }

        public static final class p extends i3<MfPokerDelegate>.a {

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ long f40443b;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            p(long j10) {
                super();
                this.f40443b = j10;
            }

            /* renamed from: b */
            public void a(@NotNull MfPokerDelegate mfPokerDelegate) {
                mfPokerDelegate.q(this.f40443b);
            }
        }

        /* renamed from: vf.q$i$q  reason: collision with other inner class name */
        public static final class C0709q extends i3<MfPokerDelegate>.a {

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ long f40444b;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            C0709q(long j10) {
                super();
                this.f40444b = j10;
            }

            /* renamed from: b */
            public void a(@NotNull MfPokerDelegate mfPokerDelegate) {
                mfPokerDelegate.r(this.f40444b);
            }
        }

        static final class r extends kotlin.jvm.internal.t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ long f40445l;

            /* renamed from: m  reason: collision with root package name */
            final /* synthetic */ boolean f40446m;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            r(long j10, boolean z10) {
                super(0);
                this.f40445l = j10;
                this.f40446m = z10;
            }

            @NotNull
            public final String invoke() {
                long j10 = this.f40445l;
                String p10 = a3.p(Boolean.valueOf(this.f40446m));
                return "PKR - onGameRebuyOpen() gameId: " + j10 + ", rebuyOpen: " + p10;
            }
        }

        public static final class s extends i3<MfPokerDelegate>.a {

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ long f40447b;

            /* renamed from: c  reason: collision with root package name */
            final /* synthetic */ boolean f40448c;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            s(long j10, boolean z10) {
                super();
                this.f40447b = j10;
                this.f40448c = z10;
            }

            /* renamed from: b */
            public void a(@NotNull MfPokerDelegate mfPokerDelegate) {
                mfPokerDelegate.s(this.f40447b, this.f40448c);
            }
        }

        static final class t extends kotlin.jvm.internal.t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ long f40449l;

            /* renamed from: m  reason: collision with root package name */
            final /* synthetic */ GameManager.Message f40450m;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            t(long j10, GameManager.Message message) {
                super(0);
                this.f40449l = j10;
                this.f40450m = message;
            }

            @NotNull
            public final String invoke() {
                long j10 = this.f40449l;
                GameManager.Message message = this.f40450m;
                return "PKR - onGameShowMessage() gameId: " + j10 + ", message: " + message;
            }
        }

        public static final class u extends i3<MfPokerDelegate>.a {

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ long f40451b;

            /* renamed from: c  reason: collision with root package name */
            final /* synthetic */ GameManager.Message f40452c;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            u(long j10, GameManager.Message message) {
                super();
                this.f40451b = j10;
                this.f40452c = message;
            }

            /* renamed from: b */
            public void a(@NotNull MfPokerDelegate mfPokerDelegate) {
                mfPokerDelegate.t(this.f40451b, this.f40452c);
            }
        }

        static final class v extends kotlin.jvm.internal.t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ long f40453l;

            /* renamed from: m  reason: collision with root package name */
            final /* synthetic */ boolean f40454m;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            v(long j10, boolean z10) {
                super(0);
                this.f40453l = j10;
                this.f40454m = z10;
            }

            @NotNull
            public final String invoke() {
                long j10 = this.f40453l;
                String p10 = a3.p(Boolean.valueOf(this.f40454m));
                return "PKR - onGameShowdownRound() gameId: " + j10 + ", showdownRound: " + p10;
            }
        }

        public static final class w extends i3<MfPokerDelegate>.a {

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ long f40455b;

            /* renamed from: c  reason: collision with root package name */
            final /* synthetic */ boolean f40456c;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            w(long j10, boolean z10) {
                super();
                this.f40455b = j10;
                this.f40456c = z10;
            }

            /* renamed from: b */
            public void a(@NotNull MfPokerDelegate mfPokerDelegate) {
                mfPokerDelegate.u(this.f40455b, this.f40456c);
            }
        }

        static final class x extends kotlin.jvm.internal.t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ long f40457l;

            /* renamed from: m  reason: collision with root package name */
            final /* synthetic */ String f40458m;

            /* renamed from: n  reason: collision with root package name */
            final /* synthetic */ boolean f40459n;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            x(long j10, String str, boolean z10) {
                super(0);
                this.f40457l = j10;
                this.f40458m = str;
                this.f40459n = z10;
            }

            @NotNull
            public final String invoke() {
                long j10 = this.f40457l;
                String str = this.f40458m;
                String p10 = a3.p(Boolean.valueOf(this.f40459n));
                return "PKR - onGameTableBuyIn() gameId: " + j10 + ", tableBuyInDesc: " + str + ", show: " + p10;
            }
        }

        public static final class y extends i3<MfPokerDelegate>.a {

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ long f40460b;

            /* renamed from: c  reason: collision with root package name */
            final /* synthetic */ String f40461c;

            /* renamed from: d  reason: collision with root package name */
            final /* synthetic */ boolean f40462d;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            y(long j10, String str, boolean z10) {
                super();
                this.f40460b = j10;
                this.f40461c = str;
                this.f40462d = z10;
            }

            /* renamed from: b */
            public void a(@NotNull MfPokerDelegate mfPokerDelegate) {
                mfPokerDelegate.v(this.f40460b, this.f40461c, this.f40462d);
            }
        }

        public static final class z extends i3<MfPokerDelegate>.a {

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ long f40463b;

            /* renamed from: c  reason: collision with root package name */
            final /* synthetic */ GameManager.Message f40464c;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            z(long j10, GameManager.Message message) {
                super();
                this.f40463b = j10;
                this.f40464c = message;
            }

            /* renamed from: b */
            public void a(@NotNull MfPokerDelegate mfPokerDelegate) {
                mfPokerDelegate.w(this.f40463b, this.f40464c);
            }
        }

        i() {
        }

        /* access modifiers changed from: private */
        public static final void b() {
            Lobby.requestTournamentTickets();
        }

        public void onGamblingTestRequested() {
            a3.J(a3.f30956a, this, com.pokerstars.mf.f.POKER, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, a.f40391l, 6, (Object) null);
            super.onGamblingTestRequested();
            q.f40310c.b(new b());
        }

        public void onGameActionRequired(long j10, boolean z10) {
            a3.J(a3.f30956a, this, com.pokerstars.mf.f.POKER, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new c(j10, z10), 6, (Object) null);
            super.onGameActionRequired(j10, z10);
            q.f40310c.b(new d(j10, z10));
        }

        public void onGameAddOnOpen(long j10, boolean z10) {
            a3.J(a3.f30956a, this, com.pokerstars.mf.f.POKER, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new e(j10, z10), 6, (Object) null);
            super.onGameAddOnOpen(j10, z10);
            q.f40310c.b(new f(j10, z10));
        }

        public void onGameAddStacksOpen(long j10, boolean z10) {
            a3.J(a3.f30956a, this, com.pokerstars.mf.f.POKER, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new g(j10, z10), 6, (Object) null);
            super.onGameAddStacksOpen(j10, z10);
            q.f40310c.b(new h(j10, z10));
        }

        public void onGameCardsUpdated(long j10, byte b10, VectorGameManagerCard vectorGameManagerCard) {
            a3.J(a3.f30956a, this, com.pokerstars.mf.f.POKER, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new C0708i(j10, b10, vectorGameManagerCard), 6, (Object) null);
            super.onGameCardsUpdated(j10, b10, vectorGameManagerCard);
            q.f40310c.b(new j(j10, b10, vectorGameManagerCard));
        }

        public void onGameClosed(long j10) {
            a3.J(a3.f30956a, this, com.pokerstars.mf.f.POKER, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new k(j10), 6, (Object) null);
            q qVar = q.f40310c;
            qVar.j0(false);
            super.onGameClosed(j10);
            qVar.b(new l(j10));
            ld.f0.M.postDelayed(new s(), 500);
        }

        public void onGameHideMessage(long j10, long j11) {
            a3.J(a3.f30956a, this, com.pokerstars.mf.f.POKER, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new m(j10, j11), 6, (Object) null);
            super.onGameHideMessage(j10, j11);
            q.f40310c.b(new n(j10, j11));
        }

        public void onGameItemUpdated(long j10) {
            a3.J(a3.f30956a, this, com.pokerstars.mf.f.POKER, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new o(j10), 6, (Object) null);
            super.onGameItemUpdated(j10);
            q.f40310c.b(new p(j10));
        }

        public void onGameOptionalThemesUpdated(long j10) {
            super.onGameOptionalThemesUpdated(j10);
            q.f40310c.b(new C0709q(j10));
        }

        public void onGameRebuyOpen(long j10, boolean z10) {
            a3.J(a3.f30956a, this, com.pokerstars.mf.f.POKER, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new r(j10, z10), 6, (Object) null);
            super.onGameRebuyOpen(j10, z10);
            q.f40310c.b(new s(j10, z10));
        }

        public void onGameShowMessage(long j10, @NotNull GameManager.Message message) {
            a3.J(a3.f30956a, this, com.pokerstars.mf.f.POKER, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new t(j10, message), 6, (Object) null);
            super.onGameShowMessage(j10, message);
            q.f40310c.b(new u(j10, message));
        }

        public void onGameShowdownRound(long j10, boolean z10) {
            a3.J(a3.f30956a, this, com.pokerstars.mf.f.POKER, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new v(j10, z10), 6, (Object) null);
            super.onGameShowdownRound(j10, z10);
            q.f40310c.b(new w(j10, z10));
        }

        public void onGameTableBuyIn(long j10, @NotNull String str, boolean z10) {
            a3.J(a3.f30956a, this, com.pokerstars.mf.f.POKER, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new x(j10, str, z10), 6, (Object) null);
            super.onGameTableBuyIn(j10, str, z10);
            if (z10) {
                q.f40310c.m(str);
            }
            q.f40310c.b(new y(j10, str, z10));
        }

        public void onGameUpdateMessage(long j10, @NotNull GameManager.Message message) {
            super.onGameUpdateMessage(j10, message);
            q.f40310c.b(new z(j10, message));
        }

        public void onGeoLocationSitOut(int i10, @NotNull String str) {
            i5.k1(i10, "");
        }

        public void onResponsibleGamingRequested() {
            a3.J(a3.f30956a, this, com.pokerstars.mf.f.POKER, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, a0.f40392l, 6, (Object) null);
            super.onResponsibleGamingRequested();
            q.f40310c.b(new b0());
        }

        public void onSelfExclusionRequested() {
            a3.J(a3.f30956a, this, com.pokerstars.mf.f.POKER, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, c0.f40395l, 6, (Object) null);
            super.onSelfExclusionRequested();
            q.f40310c.b(new d0());
        }

        public void onSideGameUpdated(long j10, boolean z10, boolean z11, @NotNull String str, @NotNull String str2, PKRSideGameType pKRSideGameType, PKRSideGameStatusType pKRSideGameStatusType) {
            a3.J(a3.f30956a, this, com.pokerstars.mf.f.POKER, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new e0(j10, z10, z11, str, str2, pKRSideGameType, pKRSideGameStatusType), 6, (Object) null);
            super.onSideGameUpdated(j10, z10, z11, str, str2, pKRSideGameType, pKRSideGameStatusType);
            q.f40310c.b(new f0(j10, z10, z11, str, str2, pKRSideGameType, pKRSideGameStatusType));
        }

        public void onUserActionReported(long j10, @NotNull String str, @NotNull String str2, @NotNull String str3, long j11) {
            a3.J(a3.f30956a, this, com.pokerstars.mf.f.POKER, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new g0(j10, str, str2, str3, j11), 6, (Object) null);
            super.onUserActionReported(j10, str, str2, str3, j11);
            q.f40310c.b(new h0(j10, str, str2, str3, j11));
        }
    }

    public static final class j extends MfTableServiceDelegate {

        static final class a extends t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ b f40465l;

            /* renamed from: m  reason: collision with root package name */
            final /* synthetic */ int f40466m;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            a(b bVar, int i10) {
                super(0);
                this.f40465l = bVar;
                this.f40466m = i10;
            }

            @NotNull
            public final String invoke() {
                String p10 = a3.p(Boolean.valueOf(this.f40465l.w()));
                int i10 = this.f40466m;
                return "PKR - onGameOpened() isPokerGame: " + p10 + ", index: " + i10;
            }
        }

        j() {
        }

        public void d0(@NotNull b bVar, int i10) {
            GameItem j10;
            if (bVar.w() && (j10 = bVar.j()) != null) {
                if (bVar.r()) {
                    sd.c cVar = sd.c.f28159a;
                    cVar.s("Select Game", cVar.e(j10.getPrimaryId().intValue()));
                } else if (bVar.y()) {
                    sd.c cVar2 = sd.c.f28159a;
                    cVar2.s("Select Game", cVar2.f(j10));
                }
            }
            a3.J(a3.f30956a, this, com.pokerstars.mf.f.POKER, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new a(bVar, i10), 6, (Object) null);
        }
    }

    public static final class k extends t6 {

        static final class a extends t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            public static final a f40467l = new a();

            a() {
                super(0);
            }

            @NotNull
            public final String invoke() {
                return "PKR - onEventLogin()";
            }
        }

        static final class b extends t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ String f40468l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            b(String str) {
                super(0);
                this.f40468l = str;
            }

            @NotNull
            public final String invoke() {
                String str = this.f40468l;
                return "PKR - userName: " + str;
            }
        }

        static final class c extends t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            public static final c f40469l = new c();

            c() {
                super(0);
            }

            @NotNull
            public final String invoke() {
                return "PKR - onEventLogout()";
            }
        }

        k() {
        }

        public void H(@NotNull String str) {
            a3 a3Var = a3.f30956a;
            a3 a3Var2 = a3Var;
            com.pokerstars.mf.f fVar = com.pokerstars.mf.f.POKER;
            a3.J(a3Var2, this, fVar, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, a.f40467l, 6, (Object) null);
            a3.v(a3Var2, this, fVar, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new b(str), 6, (Object) null);
            q qVar = q.f40310c;
            qVar.X();
            Lobby.requestTournamentTickets();
            qVar.k0(true);
        }

        public void J() {
            a3.J(a3.f30956a, this, com.pokerstars.mf.f.POKER, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, c.f40469l, 6, (Object) null);
            q qVar = q.f40310c;
            qVar.X();
            qVar.k0(false);
            qVar.i0(false);
            q.m0(r.j());
            qVar.j0(false);
        }
    }

    public static final class l extends MfPokerSettingsDelegate {

        static final class a extends t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ boolean f40470l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            a(boolean z10) {
                super(0);
                this.f40470l = z10;
            }

            @NotNull
            public final String invoke() {
                boolean z10 = this.f40470l;
                return "PKR - onEventPlayMoneyLobbyChanged() value: " + z10;
            }
        }

        l() {
        }

        public void d(boolean z10) {
            a3.J(a3.f30956a, this, com.pokerstars.mf.f.POKER, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new a(z10), 6, (Object) null);
            q.f40310c.X();
        }
    }

    static {
        Set<String> i10 = t0.i("recentlyplayed_all", "recentlyplayed_cash", "recentlyplayed_sng", "recentlyplayed_mtt");
        f40311d = i10;
        Set<String> i11 = t0.i("currentlyplaying_all", "currentlyplaying_cash", "currentlyplaying_sng", "currentlyplaying_mtt");
        f40312e = i11;
        Set<String> i12 = t0.i("homegames_all", "homegames_cash", "homegames_mtt");
        f40313f = i12;
        Set<String> i13 = t0.i("allgamesfortickets", "pppentries");
        f40314g = i13;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.addAll(i10);
        linkedHashSet.addAll(i11);
        linkedHashSet.addAll(i12);
        linkedHashSet.addAll(i13);
        f40315h = z.X0(linkedHashSet);
    }

    private q() {
    }

    public static final ListProvider.Filter A() {
        return D;
    }

    public static final f B() {
        BuyInProvider buyInProvider;
        if (f40323p == null && (buyInProvider = f40320m) != null) {
            f40323p = new f(0, buyInProvider.getGameItem(), buyInProvider);
        }
        return f40323p;
    }

    public static final f D(long j10) {
        if (0 != j10) {
            return C.get(Long.valueOf(j10));
        }
        return null;
    }

    @NotNull
    public static final List<u0> E() {
        boolean z10;
        List<u0> list = G;
        ArrayList arrayList = new ArrayList();
        for (T next : list) {
            if (((u0) next).a() > Configuration.getServerTime()) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                arrayList.add(next);
            }
        }
        if (arrayList.size() != G.size()) {
            G = arrayList;
        }
        return G;
    }

    public static final void H(@NotNull String str) {
        Map<String, ListProvider.Filter> map = f40319l;
        if (map.get(str) == null) {
            ListProvider.Filter filter = new ListProvider.Filter();
            filter.setMinNumberOfPlayers(0);
            filter.setIgnoreEmptyFields(true);
            map.put(str, filter);
            F.remove(str);
            f40310c.c0(str, filter);
        }
    }

    public static final boolean J(@NotNull String str) {
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        VectorTableHasCapType tableHasCapTypes;
        VectorTableHasAnteType tableHasAnteTypes;
        VectorGameCategoryType gameCategoryTypes;
        VectorTableVariantType tableVariantTypes;
        VectorTournVariantType tournVariantTypes;
        VectorGameType gameTypes;
        VectorMaxTableSizeType maxTableSizeTypes;
        VectorTournSpeedTypes gameSpeeds;
        Map<String, ListProvider.Filter> map = f40319l;
        ListProvider.Filter filter = map.get(str);
        if (filter == null || (gameSpeeds = filter.getGameSpeeds()) == null) {
            i10 = 0;
        } else {
            i10 = gameSpeeds.size();
        }
        if (i10 == 0) {
            ListProvider.Filter filter2 = map.get(str);
            if (filter2 == null || (maxTableSizeTypes = filter2.getMaxTableSizeTypes()) == null) {
                i11 = 0;
            } else {
                i11 = maxTableSizeTypes.size();
            }
            if (i11 == 0) {
                ListProvider.Filter filter3 = map.get(str);
                if (filter3 == null || (gameTypes = filter3.getGameTypes()) == null) {
                    i12 = 0;
                } else {
                    i12 = gameTypes.size();
                }
                if (i12 == 0) {
                    ListProvider.Filter filter4 = map.get(str);
                    if (filter4 == null || (tournVariantTypes = filter4.getTournVariantTypes()) == null) {
                        i13 = 0;
                    } else {
                        i13 = tournVariantTypes.size();
                    }
                    if (i13 == 0) {
                        ListProvider.Filter filter5 = map.get(str);
                        if (filter5 == null || (tableVariantTypes = filter5.getTableVariantTypes()) == null) {
                            i14 = 0;
                        } else {
                            i14 = tableVariantTypes.size();
                        }
                        if (i14 == 0) {
                            ListProvider.Filter filter6 = map.get(str);
                            if (filter6 == null || (gameCategoryTypes = filter6.getGameCategoryTypes()) == null) {
                                i15 = 0;
                            } else {
                                i15 = gameCategoryTypes.size();
                            }
                            if (i15 == 0) {
                                ListProvider.Filter filter7 = map.get(str);
                                if (filter7 == null || (tableHasAnteTypes = filter7.getTableHasAnteTypes()) == null) {
                                    i16 = 0;
                                } else {
                                    i16 = tableHasAnteTypes.size();
                                }
                                if (i16 == 0) {
                                    ListProvider.Filter filter8 = map.get(str);
                                    if (filter8 == null || (tableHasCapTypes = filter8.getTableHasCapTypes()) == null) {
                                        i17 = 0;
                                    } else {
                                        i17 = tableHasCapTypes.size();
                                    }
                                    if (i17 != 0) {
                                        return true;
                                    }
                                    return false;
                                }
                            }
                        }
                    }
                }
            }
        }
        return true;
    }

    public static final boolean N(boolean z10) {
        boolean z11;
        if (MfRAMService.R1().C3()) {
            jf.l.f38944o.a().d0();
            z11 = false;
        } else {
            z11 = true;
        }
        if (z10) {
            if (!MfRAMService.R1().b4()) {
                hf.i.H(new p());
            } else if (MfRAMService.R1().Q3()) {
                hf.i.E((Runnable) null);
            } else if (!MfRAMService.R1().p3()) {
                hf.i.j().g((Fragment) null, hf.u0.J("sn.verify-email", y6.b.ADAPT));
            }
            z11 = false;
        }
        if (z11 && MfRAMService.R1().S3()) {
            hf.i.G((Runnable) null);
            z11 = false;
        }
        if (z11 && MfRAMService.R1().R3() && hf.i.F()) {
            z11 = false;
        }
        if (!z11 || !b2.h("withCheckAccountValidationMessageOnOpenPokerGame") || !Regulator.checkAccountValidationMessageOnOpenGame()) {
            return z11;
        }
        return false;
    }

    /* access modifiers changed from: private */
    public static final void O() {
        hf.i.j().g((Fragment) null, hf.u0.I("sn.rmf"));
    }

    private final ListProvider.Filter P(String str) {
        boolean z10;
        f4 a10 = f4.f31157e.a();
        String r10 = a10.r("filter-" + str);
        if (r10.length() > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            return null;
        }
        ListProvider.Filter filter = new ListProvider.Filter();
        filter.fromString(r10);
        filter.setIgnoreEmptyFields(true);
        return filter;
    }

    public static final void S(int i10, @NotNull List<String> list, List<String> list2, boolean z10) {
        f40310c.b(new e(i10, list, list2, z10));
    }

    /* access modifiers changed from: private */
    public final void X() {
        LinkedHashMap<String, k.a> c10 = k.c();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry next : c10.entrySet()) {
            if (f40315h.contains(((k.a) next.getValue()).d())) {
                linkedHashMap.put(next.getKey(), next.getValue());
            }
        }
        for (Map.Entry key : linkedHashMap.entrySet()) {
            f40317j.remove(q3.f31551j.a((String) key.getKey()));
        }
    }

    public static final void Y(@NotNull String str) {
        Long l10;
        ListProvider.Filter filter;
        Map<String, ListProvider.Filter> map = f40319l;
        ListProvider.Filter filter2 = map.get(str);
        Long l11 = null;
        if (filter2 != null) {
            l10 = Long.valueOf(filter2.getMinBuyIn());
        } else {
            l10 = null;
        }
        ListProvider.Filter filter3 = map.get(str);
        if (filter3 != null) {
            l11 = Long.valueOf(filter3.getMaxBuyIn());
        }
        ListProvider.Filter filter4 = map.get(str);
        if (filter4 != null) {
            filter4.delete();
        }
        map.remove(str);
        H(str);
        if (!(l10 == null || l11 == null || (filter = map.get(str)) == null)) {
            filter.setMinBuyIn(l10.longValue());
            filter.setMaxBuyIn(l11.longValue());
        }
        ListProvider.Filter filter5 = map.get(str);
        E = filter5;
        f40310c.c0(str, filter5);
    }

    private final void c0(String str, ListProvider.Filter filter) {
        if (filter != null) {
            f4 a10 = f4.f31157e.a();
            a10.C("filter-" + str, filter.toString());
        }
    }

    public static final void f0(@NotNull String str, @NotNull ListProvider.ItemListInfo itemListInfo) {
        f40318k.put(str, itemListInfo);
    }

    public static final void g0(@NotNull String str, long j10, long j11, boolean z10) {
        ListProvider.Filter filter = f40319l.get(str);
        if (filter != null) {
            filter.setMinBuyIn(j10);
            filter.setMaxBuyIn(j11);
            f40310c.c0(str, filter);
            if (z10) {
                r0(str);
            }
        }
    }

    public static final void h0(@NotNull String str) {
        ListProvider.Filter filter;
        ListProvider.ItemListInfo itemListInfo = f40318k.get(str);
        if (itemListInfo != null) {
            filter = itemListInfo.getAvailableRanges();
        } else {
            filter = null;
        }
        D = filter;
        E = f40319l.get(str);
    }

    public static final void k() {
        D = null;
        E = null;
    }

    /* access modifiers changed from: private */
    public final void m(String str) {
        f40321n = null;
        BuyInProvider buyInProvider = f40320m;
        if (buyInProvider != null) {
            buyInProvider.delete();
        }
        f40320m = new c(str);
    }

    public static final void m0(@NotNull List<u0> list) {
        G = list;
    }

    public static final void n(@NotNull String str) {
        int i10;
        Set set = f40316i.get(str);
        if (set != null) {
            i10 = set.size();
        } else {
            i10 = 0;
        }
        if (i10 <= 0) {
            Map<String, ListProvider.Filter> map = f40319l;
            ListProvider.Filter filter = map.get(str);
            if (filter != null) {
                filter.delete();
            }
            map.remove(str);
            f40318k.remove(str);
            F.remove(str);
            E = null;
            D = null;
        }
    }

    public static final void n0(@NotNull tf.q qVar) {
        we.j.g(qVar.B0(), "The poker data layer shouldn't be started for this license on this app.");
        CocosDirector.init(PlatformApplication.getInstance().getApplicationContext());
        Engine.start();
        A = true;
        f40328u = new g();
        f40333z = new h(PKRTileListType.PKRL_CurrentlyPlaying_All);
        f40329v = new i();
        f40330w = new j();
        f40331x = new k();
        f40332y = new l();
    }

    public static final void o0() {
        A = false;
        Lobby.Listener listener = f40328u;
        if (listener != null) {
            listener.delete();
            f40328u = null;
        }
        GameManager.Listener listener2 = f40329v;
        if (listener2 != null) {
            listener2.delete();
            f40329v = null;
        }
        MfTableServiceDelegate mfTableServiceDelegate = f40330w;
        if (mfTableServiceDelegate != null) {
            mfTableServiceDelegate.b();
            f40330w = null;
        }
        t6 t6Var = f40331x;
        if (t6Var != null) {
            t6Var.b();
            f40331x = null;
        }
        MfPokerSettingsDelegate mfPokerSettingsDelegate = f40332y;
        if (mfPokerSettingsDelegate != null) {
            mfPokerSettingsDelegate.b();
            f40332y = null;
        }
        ListProvider listProvider = f40333z;
        if (listProvider != null) {
            listProvider.delete();
            f40333z = null;
        }
        f40310c.o();
    }

    public static final boolean p() {
        return A;
    }

    public static final void p0(@NotNull String str, int i10, @NotNull List<String> list, List<String> list2, boolean z10) {
        ListProvider.Filter filter;
        ListProvider.Filter filter2 = f40319l.get(str);
        if (filter2 != null) {
            List list3 = null;
            boolean z11 = true;
            if (i10 == 1) {
                for (String str2 : list) {
                    NGTableVariantTypes t10 = e0.t(str2);
                    if (t10.swigValue() != 0) {
                        boolean contains = filter2.getTableVariantTypes().contains(t10);
                        if (z10) {
                            if (!contains) {
                                filter2.getTableVariantTypes().add(t10);
                            }
                        } else if (contains) {
                            filter2.getTableVariantTypes().remove(t10);
                        }
                    }
                    NGTableHasAnteTypes n10 = e0.n(str2);
                    if (n10.swigValue() != 0) {
                        boolean contains2 = filter2.getTableHasAnteTypes().contains(n10);
                        if (z10) {
                            if (!contains2) {
                                filter2.getTableHasAnteTypes().add(n10);
                            }
                        } else if (contains2) {
                            filter2.getTableHasAnteTypes().remove(n10);
                        }
                    }
                    NGTableHasCapTypes p10 = e0.p(str2);
                    if (p10.swigValue() != 0) {
                        boolean contains3 = filter2.getTableHasCapTypes().contains(p10);
                        if (z10) {
                            if (!contains3) {
                                filter2.getTableHasCapTypes().add(p10);
                            }
                        } else if (contains3) {
                            filter2.getTableHasCapTypes().remove(p10);
                        }
                    }
                    PKRGameCategoryType d10 = e0.d(str2);
                    if ((d10 != null ? Integer.valueOf(d10.swigValue()) : null) != null) {
                        boolean contains4 = filter2.getGameCategoryTypes().contains(d10);
                        if (z10) {
                            if (!contains4) {
                                filter2.getGameCategoryTypes().add(d10);
                            }
                        } else if (contains4) {
                            filter2.getGameCategoryTypes().remove(d10);
                        }
                    }
                }
            } else if (i10 == 2) {
                for (String i11 : list) {
                    PKRGameType i12 = e0.i(i11);
                    boolean contains5 = filter2.getGameTypes().contains(i12);
                    if (z10) {
                        if (!contains5) {
                            filter2.getGameTypes().add(i12);
                        }
                    } else if (contains5) {
                        filter2.getGameTypes().remove(i12);
                    }
                }
            } else if (i10 == 3) {
                for (String r10 : list) {
                    NGMaxTableSizeTypes r11 = e0.r(r10);
                    boolean contains6 = filter2.getMaxTableSizeTypes().contains(r11);
                    if (z10) {
                        if (!contains6) {
                            filter2.getMaxTableSizeTypes().add(r11);
                        }
                    } else if (contains6) {
                        filter2.getMaxTableSizeTypes().remove(r11);
                    }
                }
            } else if (i10 == 4) {
                for (String w10 : list) {
                    NGTournSpeedTypes w11 = e0.w(w10);
                    boolean contains7 = filter2.getGameSpeeds().contains(w11);
                    if (z10) {
                        if (!contains7) {
                            filter2.getGameSpeeds().add(w11);
                        }
                    } else if (contains7) {
                        filter2.getGameSpeeds().remove(w11);
                    }
                }
            } else if (i10 == 6) {
                for (String k10 : list) {
                    NGTournVariantTypes k11 = e0.k(k10);
                    boolean contains8 = filter2.getTournVariantTypes().contains(k11);
                    if (z10) {
                        if (!contains8) {
                            filter2.getTournVariantTypes().add(k11);
                        }
                    } else if (contains8) {
                        filter2.getTournVariantTypes().remove(k11);
                    }
                }
                if (list2 != null) {
                    for (String k12 : list2) {
                        NGTournVariantTypes k13 = e0.k(k12);
                        if (z10) {
                            ArrayList arrayList = F.get(str);
                            if (arrayList != null) {
                                arrayList.add(k13);
                            }
                        } else {
                            ArrayList arrayList2 = F.get(str);
                            if (arrayList2 != null) {
                                arrayList2.remove(k13);
                            }
                        }
                    }
                }
                ArrayList arrayList3 = F.get(str);
                if (arrayList3 != null) {
                    list3 = z.y0(arrayList3, filter2.getTournVariantTypes());
                }
                filter2.getNegateTournVariantTypes().clear();
                if (list3 != null && !list3.isEmpty()) {
                    z11 = false;
                }
                if (!z11) {
                    filter2.getNegateTournVariantTypes().addAll(list3);
                }
            } else if (i10 == 9) {
                for (String k14 : list) {
                    NGTournVariantTypes k15 = e0.k(k14);
                    boolean contains9 = filter2.getNegateTournVariantTypes().contains(k15);
                    if (!z10) {
                        if (!contains9) {
                            filter2.getNegateTournVariantTypes().add(k15);
                        }
                    } else if (contains9) {
                        filter2.getNegateTournVariantTypes().remove(k15);
                    }
                }
            } else if (i10 == 10 && (filter = D) != null) {
                if (filter.getTableVariantTypes() != null && filter.getTableVariantTypes().size() > 1) {
                    for (NGTableVariantTypes nGTableVariantTypes : filter.getTableVariantTypes()) {
                        VectorTableVariantType tableVariantTypes = filter.getTableVariantTypes();
                        if (tableVariantTypes != null && tableVariantTypes.contains(nGTableVariantTypes)) {
                            for (String t11 : list) {
                                NGTableVariantTypes t12 = e0.t(t11);
                                if (t12.swigValue() != 0) {
                                    boolean contains10 = filter2.getTableVariantTypes().contains(t12);
                                    if (z10) {
                                        if (!contains10) {
                                            filter2.getTableVariantTypes().add(t12);
                                        }
                                    } else if (contains10) {
                                        filter2.getTableVariantTypes().remove(t12);
                                    }
                                }
                            }
                        }
                    }
                }
                if (filter.getTableHasCapTypes() != null && filter.getTableHasCapTypes().size() > 1) {
                    for (NGTableHasCapTypes nGTableHasCapTypes : filter.getTableHasCapTypes()) {
                        VectorTableHasCapType tableHasCapTypes = filter.getTableHasCapTypes();
                        if (tableHasCapTypes != null && tableHasCapTypes.contains(nGTableHasCapTypes)) {
                            for (String p11 : list) {
                                NGTableHasCapTypes p12 = e0.p(p11);
                                if (p12.swigValue() != 0) {
                                    boolean contains11 = filter2.getTableHasCapTypes().contains(p12);
                                    if (z10) {
                                        if (!contains11) {
                                            filter2.getTableHasCapTypes().add(p12);
                                        }
                                    } else if (contains11) {
                                        filter2.getTableHasCapTypes().remove(p12);
                                    }
                                }
                            }
                        }
                    }
                }
                if (filter.getTableHasAnteTypes() != null && filter.getTableHasAnteTypes().size() > 1) {
                    for (NGTableHasAnteTypes nGTableHasAnteTypes : filter.getTableHasAnteTypes()) {
                        VectorTableHasAnteType tableHasAnteTypes = filter.getTableHasAnteTypes();
                        if (tableHasAnteTypes != null && tableHasAnteTypes.contains(nGTableHasAnteTypes)) {
                            for (String n11 : list) {
                                NGTableHasAnteTypes n12 = e0.n(n11);
                                if (n12.swigValue() != 0) {
                                    boolean contains12 = filter2.getTableHasAnteTypes().contains(n12);
                                    if (z10) {
                                        if (!contains12) {
                                            filter2.getTableHasAnteTypes().add(n12);
                                        }
                                    } else if (contains12) {
                                        filter2.getTableHasAnteTypes().remove(n12);
                                    }
                                }
                            }
                        }
                    }
                }
                if (filter.getGameCategoryTypes() != null && filter.getGameCategoryTypes().size() > 1) {
                    for (PKRGameCategoryType pKRGameCategoryType : filter.getGameCategoryTypes()) {
                        VectorGameCategoryType gameCategoryTypes = filter.getGameCategoryTypes();
                        if (gameCategoryTypes != null && gameCategoryTypes.contains(pKRGameCategoryType)) {
                            for (String d11 : list) {
                                PKRGameCategoryType d12 = e0.d(d11);
                                if ((d12 != null ? Integer.valueOf(d12.swigValue()) : null) != null) {
                                    boolean contains13 = filter2.getGameCategoryTypes().contains(d12);
                                    if (z10) {
                                        if (!contains13) {
                                            filter2.getGameCategoryTypes().add(d12);
                                        }
                                    } else if (contains13) {
                                        filter2.getGameCategoryTypes().remove(d12);
                                    }
                                }
                            }
                        }
                    }
                }
            }
            f40310c.c0(str, filter2);
            r0(str);
        }
    }

    public static final void q() {
        ListProvider listProvider = f40333z;
        if (listProvider != null) {
            listProvider.requestItems(Long.MAX_VALUE);
        }
    }

    public static final void r0(String str) {
        Set<a> set;
        if (str != null && (set = f40316i.get(str)) != null) {
            for (a a10 : set) {
                a10.a();
            }
        }
    }

    public static final m t() {
        BuyInProvider buyInProvider;
        if (f40324q == null && (buyInProvider = f40320m) != null) {
            f40324q = new m(buyInProvider.getInfo());
        }
        return f40324q;
    }

    public static final ListProvider.Filter v() {
        return E;
    }

    public final long C(@NotNull PKRTableBuyInType pKRTableBuyInType) {
        return Lobby.poolBlockPenaltyInSec(pKRTableBuyInType);
    }

    public final String G(@NotNull String str) {
        k.a aVar = k.c().get(str);
        if (aVar != null) {
            return aVar.f();
        }
        return null;
    }

    public final boolean I(@NotNull String str) {
        return f40312e.contains(str);
    }

    public final boolean K(@NotNull String str) {
        return f40313f.contains(str);
    }

    public final boolean L() {
        BuyInProvider buyInProvider = f40320m;
        if (buyInProvider != null) {
            return buyInProvider.isInfoReady();
        }
        return false;
    }

    public final boolean M(@NotNull PKRTableBuyInType pKRTableBuyInType) {
        return !MfRAMService.R1().P3() && Lobby.poolBlockPenaltyInSec(pKRTableBuyInType) > 0;
    }

    public final Lobby.WizardRequestData Q(int i10, boolean z10, @NotNull Map<Integer, ? extends List<String>> map) {
        PKRPMFilter pKRPMFilter;
        int i11;
        Lobby.WizardRequestData wizardRequestData = new Lobby.WizardRequestData();
        wizardRequestData.setWizardType(PKRWizardType.swigToEnum(i10));
        if (z10) {
            pKRPMFilter = PKRPMFilter.PKRPMF_RealMoney;
        } else {
            pKRPMFilter = PKRPMFilter.PKRPMF_PlayMoney;
        }
        wizardRequestData.setPmFilter(pKRPMFilter);
        for (Map.Entry next : map.entrySet()) {
            int intValue = ((Number) next.getKey()).intValue();
            List<String> list = (List) next.getValue();
            NGFilterTypes swigToEnum = NGFilterTypes.swigToEnum(intValue);
            if (swigToEnum == null) {
                i11 = -1;
            } else {
                i11 = b.f40334a[swigToEnum.ordinal()];
            }
            if (i11 == 1) {
                wizardRequestData.setGameTypes(new VectorGameType());
                for (String str : list) {
                    for (PKRGameType pKRGameType : PKRGameType.values()) {
                        if (Intrinsics.a(e0.j(pKRGameType), str)) {
                            wizardRequestData.getGameTypes().add(pKRGameType);
                        }
                    }
                }
            } else if (i11 == 2) {
                wizardRequestData.setNumberOfPlayers(new VectorUInt16());
                for (String parseInt : list) {
                    wizardRequestData.getNumberOfPlayers().add(Integer.valueOf(Integer.parseInt(parseInt)));
                }
            } else if (i11 == 3) {
                wizardRequestData.setGameSpeeds(new VectorTournSpeedTypes());
                for (String parseInt2 : list) {
                    wizardRequestData.getGameSpeeds().add(NGTournSpeedTypes.swigToEnum(Integer.parseInt(parseInt2)));
                }
            } else if (i11 == 4) {
                wizardRequestData.setTableNumTypes(new VectorWizardTableNumTypes());
                for (String parseInt3 : list) {
                    wizardRequestData.getTableNumTypes().add(NGTableNumTypes.swigToEnum(Integer.parseInt(parseInt3)));
                }
            }
        }
        return wizardRequestData;
    }

    public final void R(@NotNull q3 q3Var, long j10) {
        b(new d(q3Var, j10));
    }

    public final void T() {
        if (f40327t) {
            f40327t = false;
            Lobby.requestOpenCurrentTables((long) MfLobbyService.n1().F2());
        }
    }

    public final long U(@NotNull BigInteger bigInteger) {
        return Lobby.openTournament(bigInteger);
    }

    public final ProgressivePlusProvider V() {
        Object obj;
        boolean z10;
        ProgressivePlusProvider progressivePlusProvider = B;
        if (progressivePlusProvider != null) {
            return progressivePlusProvider;
        }
        Iterator it = Lobby.getProgressivePlusInfo().iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (((ProgressivePlusInfo) obj).getIsPlayMoney() == MfRAMService.R1().P3()) {
                z10 = true;
                continue;
            } else {
                z10 = false;
                continue;
            }
            if (z10) {
                break;
            }
        }
        ProgressivePlusInfo progressivePlusInfo = (ProgressivePlusInfo) obj;
        if (progressivePlusInfo == null) {
            return null;
        }
        f fVar = new f(this, progressivePlusInfo.getPppId());
        B = fVar;
        return fVar;
    }

    public final void W(@NotNull String str, @NotNull a aVar) {
        Map<String, Set<a>> map = f40316i;
        Set<a> set = map.get(str);
        if (set == null) {
            set = new LinkedHashSet<>();
            map.put(str, set);
        } else {
            for (a b10 : set) {
                b10.b();
            }
        }
        set.add(aVar);
    }

    public final void Z() {
        for (Map.Entry<q3, j> value : f40317j.entrySet()) {
            ((j) value.getValue()).clearItems();
        }
    }

    public final Unit a0() {
        BuyInProvider buyInProvider = f40320m;
        if (buyInProvider == null) {
            return null;
        }
        buyInProvider.restartBuyin();
        return Unit.f39065a;
    }

    public final boolean b0(@NotNull String str) {
        Map<String, ListProvider.Filter> map = f40319l;
        if (map.get(str) != null) {
            return true;
        }
        ListProvider.Filter P = P(str);
        if (P == null) {
            return false;
        }
        map.put(str, P);
        return true;
    }

    public final void d0(List<q0> list) {
        f40322o = list;
    }

    public final void e0(Error error) {
        f40321n = error;
    }

    public final void i0(boolean z10) {
        f40326s = z10;
    }

    public final Long j(long j10, @NotNull String str) {
        BuyInProvider buyInProvider = f40320m;
        if (buyInProvider != null) {
            return Long.valueOf(buyInProvider.buyIn(j10, str));
        }
        return null;
    }

    public final void j0(boolean z10) {
        f40325r = z10;
    }

    public final void k0(boolean z10) {
        f40327t = z10;
    }

    public final void l() {
        f40322o = null;
        f40323p = null;
        f40324q = null;
        BuyInProvider buyInProvider = f40320m;
        if (buyInProvider != null) {
            buyInProvider.delete();
            f40320m = null;
        }
        f40321n = null;
    }

    public final void l0(@NotNull f fVar, long j10) {
        if (0 != j10 && !C.containsKey(Long.valueOf(j10))) {
            C.put(Long.valueOf(j10), fVar);
        }
    }

    public final ProgressivePlusProvider o() {
        ProgressivePlusProvider progressivePlusProvider = B;
        if (progressivePlusProvider == null) {
            return null;
        }
        progressivePlusProvider.delete();
        B = null;
        return progressivePlusProvider;
    }

    public final void q0(String str, @NotNull a aVar) {
        Set set;
        if (str != null && (set = f40316i.get(str)) != null) {
            set.remove(aVar);
        }
    }

    public final List<q0> r() {
        return f40322o;
    }

    public final Error s() {
        return f40321n;
    }

    public final BuyInProvider u() {
        return f40320m;
    }

    @NotNull
    public final Map<String, ListProvider.Filter> w() {
        return f40319l;
    }

    public final boolean x() {
        return f40326s;
    }

    public final boolean y() {
        return f40325r;
    }

    public final String z(@NotNull String str) {
        k.a aVar = k.c().get(str);
        if (aVar != null) {
            return aVar.e();
        }
        return null;
    }
}
