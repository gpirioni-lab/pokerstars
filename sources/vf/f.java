package vf;

import com.pokerstars.mppoker.BuyInProvider;
import com.pokerstars.mppoker.GameItem;
import com.pokerstars.mppoker.NGTournSpeedTypes;
import com.pokerstars.mppoker.PKRGameItemType;
import com.pokerstars.mppoker.PKRGameType;
import com.pokerstars.mppoker.PKRHandType;
import com.pokerstars.mppoker.PKRPotStructure;
import com.pokerstars.mppoker.PKRPrizeUnit;
import com.pokerstars.mppoker.PKRTableBuyInType;
import com.pokerstars.mppoker.PKRTournGroupTypes;
import com.pokerstars.mppoker.PKRTournStatus;
import com.pokerstars.mppoker.VectorInt64;
import com.pokerstars.mppoker.VectorString;
import com.pokerstars.mppoker.VectorTournAward;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

public final class f {
    @NotNull

    /* renamed from: i0  reason: collision with root package name */
    public static final a f40159i0 = new a((DefaultConstructorMarker) null);
    private final PKRPotStructure A;
    private final long B;
    private final long C;
    private final String D;
    private final long E;
    private final PKRPrizeUnit F;
    private final PKRTournStatus G;
    private final boolean H;
    private final long I;
    private final boolean J;
    private final boolean K;
    private final boolean L;
    private final PKRTournGroupTypes M;
    private final boolean N;
    private final boolean O;
    private final long P;
    private final long Q;
    private final boolean R;
    private final boolean S;
    @NotNull
    private final List<String> T;
    private final long U;
    @NotNull
    private final List<String> V;
    @NotNull
    private final VectorString W;
    private final boolean X;
    private final boolean Y;
    private final long Z;

    /* renamed from: a  reason: collision with root package name */
    private final long f40160a;

    /* renamed from: a0  reason: collision with root package name */
    private final String f40161a0;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final GameItem f40162b;

    /* renamed from: b0  reason: collision with root package name */
    private final String f40163b0;

    /* renamed from: c  reason: collision with root package name */
    private final PKRGameItemType f40164c;
    @NotNull

    /* renamed from: c0  reason: collision with root package name */
    private final List<String> f40165c0;

    /* renamed from: d  reason: collision with root package name */
    private final PKRTableBuyInType f40166d;

    /* renamed from: d0  reason: collision with root package name */
    private final int f40167d0;

    /* renamed from: e  reason: collision with root package name */
    private final PKRGameType f40168e;

    /* renamed from: e0  reason: collision with root package name */
    private final long f40169e0;

    /* renamed from: f  reason: collision with root package name */
    private final PKRHandType f40170f;

    /* renamed from: f0  reason: collision with root package name */
    private final long f40171f0;

    /* renamed from: g  reason: collision with root package name */
    private final String f40172g;

    /* renamed from: g0  reason: collision with root package name */
    private String f40173g0;

    /* renamed from: h  reason: collision with root package name */
    private final NGTournSpeedTypes f40174h;
    @NotNull

    /* renamed from: h0  reason: collision with root package name */
    private final BigInteger f40175h0;

    /* renamed from: i  reason: collision with root package name */
    private final String f40176i;

    /* renamed from: j  reason: collision with root package name */
    private final short f40177j;

    /* renamed from: k  reason: collision with root package name */
    private final short f40178k;

    /* renamed from: l  reason: collision with root package name */
    private final String f40179l;

    /* renamed from: m  reason: collision with root package name */
    private final String f40180m;

    /* renamed from: n  reason: collision with root package name */
    private final long f40181n;

    /* renamed from: o  reason: collision with root package name */
    private final long f40182o;

    /* renamed from: p  reason: collision with root package name */
    private final long f40183p;

    /* renamed from: q  reason: collision with root package name */
    private final long f40184q;

    /* renamed from: r  reason: collision with root package name */
    private final long f40185r;
    @NotNull

    /* renamed from: s  reason: collision with root package name */
    private final List<String> f40186s;

    /* renamed from: t  reason: collision with root package name */
    private final boolean f40187t;
    @NotNull

    /* renamed from: u  reason: collision with root package name */
    private final String f40188u;

    /* renamed from: v  reason: collision with root package name */
    private final long f40189v;

    /* renamed from: w  reason: collision with root package name */
    private final long f40190w;

    /* renamed from: x  reason: collision with root package name */
    private final long f40191x;

    /* renamed from: y  reason: collision with root package name */
    private final long f40192y;

    /* renamed from: z  reason: collision with root package name */
    private final long f40193z;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final List<String> a(VectorInt64 vectorInt64) {
            ArrayList arrayList = new ArrayList();
            if (vectorInt64 != null) {
                int size = vectorInt64.size();
                for (int i10 = 0; i10 < size; i10++) {
                    arrayList.add(String.valueOf(vectorInt64.get(i10)));
                }
            }
            return arrayList;
        }

        @NotNull
        public final List<String> b(VectorString vectorString) {
            ArrayList arrayList = new ArrayList();
            if (vectorString != null) {
                int size = vectorString.size();
                for (int i10 = 0; i10 < size; i10++) {
                    arrayList.add(vectorString.get(i10));
                }
            }
            return arrayList;
        }

        @NotNull
        public final List<String> c(VectorTournAward vectorTournAward) {
            ArrayList arrayList = new ArrayList();
            if (vectorTournAward != null) {
                int size = vectorTournAward.size();
                for (int i10 = 0; i10 < size; i10++) {
                    arrayList.add(vectorTournAward.get(i10).getCustomPrize());
                }
            }
            return arrayList;
        }
    }

    public f(long j10, @NotNull GameItem gameItem, BuyInProvider buyInProvider) {
        PKRTournGroupTypes pKRTournGroupTypes;
        this.f40160a = j10;
        this.f40162b = gameItem;
        this.f40164c = gameItem.getType();
        this.f40166d = gameItem.getBuyInType();
        this.f40168e = gameItem.getGameType();
        this.f40170f = gameItem.getHandType();
        this.f40172g = gameItem.getGameTypeName();
        this.f40174h = gameItem.getSpeed();
        this.f40176i = gameItem.getCustomSpeedName();
        this.f40177j = gameItem.getMaxPerTable();
        this.f40178k = gameItem.getMinPerTable();
        this.f40179l = gameItem.getName();
        this.f40180m = gameItem.getMobileName();
        long minBuyIn = gameItem.getMinBuyIn();
        this.f40181n = minBuyIn;
        long maxBuyIn = gameItem.getMaxBuyIn();
        this.f40182o = maxBuyIn;
        this.f40183p = gameItem.getMaxWinToDisplay();
        this.f40184q = 0 < gameItem.getLoBet() ? gameItem.getLoBet() : minBuyIn;
        this.f40185r = 0 < gameItem.getHiBet() ? gameItem.getHiBet() : maxBuyIn;
        this.f40186s = f40159i0.a(gameItem.getBlinds());
        this.f40187t = gameItem.getIsPlayMoney();
        this.f40188u = gameItem.getCurrency();
        this.f40189v = gameItem.getFppBuyIn();
        this.f40190w = gameItem.getStartTime();
        this.f40191x = gameItem.getEntrants();
        this.f40192y = gameItem.getMinPlayers();
        this.f40193z = gameItem.getMaxPlayers();
        this.A = gameItem.getPotStructure();
        this.B = gameItem.getRake();
        this.C = gameItem.getLateRegEnds();
        this.D = gameItem.getSatelliteTargetName();
        this.E = gameItem.getPrizePool();
        this.F = gameItem.getPrizeUnit();
        this.G = gameItem.getTournStatus();
        this.H = gameItem.getIsRegistrationOpen();
        this.I = gameItem.getTournVariantFlags();
        this.J = gameItem.getProgressiveKnockout();
        this.K = gameItem.getIsRestricted();
        this.L = gameItem.getIsPwdProtected();
        String str = null;
        try {
            pKRTournGroupTypes = gameItem.getTournGroup();
        } catch (Exception unused) {
            pKRTournGroupTypes = null;
        }
        this.M = pKRTournGroupTypes;
        this.N = this.f40162b.getIsUserRegistered();
        this.O = this.f40162b.getIsHiLo();
        this.P = this.f40162b.getCap();
        this.Q = this.f40162b.getAnte();
        this.R = this.f40162b.getIsStealth();
        this.S = this.f40162b.getIsEarlyBird();
        a aVar = f40159i0;
        this.T = aVar.a(this.f40162b.getVariableAntes());
        this.U = this.f40162b.getLastEntryTime();
        this.V = aVar.b(this.f40162b.getTicketNames());
        this.W = this.f40162b.getTicketNames();
        this.X = this.f40162b.getIsZoom();
        this.Y = this.f40162b.getIsButtonBlind();
        this.Z = this.f40162b.getMaxPayout();
        this.f40161a0 = this.f40162b.getSagPromoPayoutAmount();
        this.f40163b0 = this.f40162b.getSagPromoPrizePoolDescr();
        this.f40165c0 = aVar.c(this.f40162b.getAwards());
        this.f40167d0 = this.f40162b.getNumReentries();
        this.f40169e0 = this.f40162b.getAmountOnHead();
        this.f40171f0 = this.f40162b.getClubId();
        this.f40173g0 = buyInProvider != null ? buyInProvider.getExternalMiniGameUrlTag() : str;
        this.f40175h0 = this.f40162b.getPrimaryId();
    }

    public final short A() {
        return this.f40178k;
    }

    public final long B() {
        return this.f40192y;
    }

    public final String C() {
        return this.f40180m;
    }

    public final String D() {
        return this.f40179l;
    }

    public final int E() {
        return this.f40167d0;
    }

    public final PKRPotStructure F() {
        return this.A;
    }

    @NotNull
    public final BigInteger G() {
        return this.f40175h0;
    }

    public final long H() {
        return this.E;
    }

    public final PKRPrizeUnit I() {
        return this.F;
    }

    public final boolean J() {
        return this.J;
    }

    public final long K() {
        return this.B;
    }

    public final String L() {
        return this.f40163b0;
    }

    public final String M() {
        return this.D;
    }

    public final NGTournSpeedTypes N() {
        return this.f40174h;
    }

    public final long O() {
        return this.f40190w;
    }

    @NotNull
    public final List<String> P() {
        return this.V;
    }

    @NotNull
    public final VectorString Q() {
        return this.W;
    }

    public final PKRTournGroupTypes R() {
        return this.M;
    }

    public final PKRTournStatus S() {
        return this.G;
    }

    public final long T() {
        return this.I;
    }

    public final boolean U() {
        return this.Y;
    }

    public final boolean V() {
        return this.S;
    }

    public final boolean W() {
        return this.O;
    }

    public final boolean X() {
        return this.f40187t;
    }

    public final boolean Y() {
        return this.L;
    }

    public final boolean Z() {
        return this.H;
    }

    public final long a() {
        return this.f40169e0;
    }

    public final boolean a0() {
        return this.K;
    }

    public final long b() {
        return this.Q;
    }

    public final boolean b0() {
        return this.R;
    }

    @NotNull
    public final List<String> c() {
        return this.f40165c0;
    }

    public final boolean c0() {
        return this.N;
    }

    @NotNull
    public final List<String> d() {
        return this.f40186s;
    }

    public final boolean d0() {
        return this.X;
    }

    public final PKRTableBuyInType e() {
        return this.f40166d;
    }

    public final void e0(String str) {
        this.f40173g0 = str;
    }

    public final long f() {
        return this.P;
    }

    public final long g() {
        return this.f40171f0;
    }

    @NotNull
    public final String h() {
        return this.f40188u;
    }

    public final String i() {
        return this.f40176i;
    }

    public final long j() {
        return this.f40191x;
    }

    public final String k() {
        return this.f40173g0;
    }

    public final long l() {
        return this.f40189v;
    }

    public final PKRGameItemType m() {
        return this.f40164c;
    }

    public final PKRGameType n() {
        return this.f40168e;
    }

    public final String o() {
        return this.f40172g;
    }

    public final PKRHandType p() {
        return this.f40170f;
    }

    public final long q() {
        return this.f40185r;
    }

    public final long r() {
        return this.f40160a;
    }

    public final long s() {
        return this.U;
    }

    public final long t() {
        return this.C;
    }

    public final long u() {
        return this.f40184q;
    }

    public final long v() {
        return this.f40182o;
    }

    public final short w() {
        return this.f40177j;
    }

    public final long x() {
        return this.f40193z;
    }

    public final long y() {
        return this.f40183p;
    }

    public final long z() {
        return this.f40181n;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f(long j10, GameItem gameItem, BuyInProvider buyInProvider, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, gameItem, (i10 & 4) != 0 ? null : buyInProvider);
    }
}
