package vf;

import androidx.privacysandbox.ads.adservices.topics.d;
import com.pokerstars.mppoker.NGTournSpeedTypes;
import com.pokerstars.mppoker.PKRGameItemType;
import com.pokerstars.mppoker.PKRGameType;
import com.pokerstars.mppoker.PKRHandType;
import com.pokerstars.mppoker.PKRPotStructure;
import com.pokerstars.mppoker.PKRPrizeUnit;
import com.pokerstars.mppoker.PKRTournGroupTypes;
import com.pokerstars.mppoker.PKRTournStatus;
import com.pokerstars.mppoker.VectorString;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class v {
    @NotNull
    private final PKRTournStatus A;
    private final long B;
    @NotNull
    private final PKRTournGroupTypes C;
    private final boolean D;
    private final boolean E;
    private final boolean F;
    private final boolean G;
    private final long H;
    private final long I;
    private final int J;
    private final long K;
    @NotNull
    private final VectorString L;
    private final boolean M;
    private final boolean N;
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final PKRGameItemType f40522a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final PKRGameType f40523b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final PKRHandType f40524c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final String f40525d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final NGTournSpeedTypes f40526e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final String f40527f;

    /* renamed from: g  reason: collision with root package name */
    private final short f40528g;
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private final String f40529h;
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    private final String f40530i;

    /* renamed from: j  reason: collision with root package name */
    private final long f40531j;

    /* renamed from: k  reason: collision with root package name */
    private final long f40532k;

    /* renamed from: l  reason: collision with root package name */
    private final long f40533l;

    /* renamed from: m  reason: collision with root package name */
    private final long f40534m;

    /* renamed from: n  reason: collision with root package name */
    private final boolean f40535n;
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    private final String f40536o;

    /* renamed from: p  reason: collision with root package name */
    private final long f40537p;

    /* renamed from: q  reason: collision with root package name */
    private final long f40538q;

    /* renamed from: r  reason: collision with root package name */
    private final long f40539r;

    /* renamed from: s  reason: collision with root package name */
    private final long f40540s;

    /* renamed from: t  reason: collision with root package name */
    private final long f40541t;

    /* renamed from: u  reason: collision with root package name */
    private final long f40542u;
    @NotNull

    /* renamed from: v  reason: collision with root package name */
    private final PKRPotStructure f40543v;

    /* renamed from: w  reason: collision with root package name */
    private final long f40544w;
    @NotNull

    /* renamed from: x  reason: collision with root package name */
    private final String f40545x;

    /* renamed from: y  reason: collision with root package name */
    private final long f40546y;
    @NotNull

    /* renamed from: z  reason: collision with root package name */
    private final PKRPrizeUnit f40547z;

    public v(@NotNull PKRGameItemType pKRGameItemType, @NotNull PKRGameType pKRGameType, @NotNull PKRHandType pKRHandType, @NotNull String str, @NotNull NGTournSpeedTypes nGTournSpeedTypes, @NotNull String str2, short s10, @NotNull String str3, @NotNull String str4, long j10, long j11, long j12, long j13, boolean z10, @NotNull String str5, long j14, long j15, long j16, long j17, long j18, long j19, @NotNull PKRPotStructure pKRPotStructure, long j20, @NotNull String str6, long j21, @NotNull PKRPrizeUnit pKRPrizeUnit, @NotNull PKRTournStatus pKRTournStatus, long j22, @NotNull PKRTournGroupTypes pKRTournGroupTypes, boolean z11, boolean z12, boolean z13, boolean z14, long j23, long j24, int i10, long j25, @NotNull VectorString vectorString, boolean z15, boolean z16) {
        this.f40522a = pKRGameItemType;
        this.f40523b = pKRGameType;
        this.f40524c = pKRHandType;
        this.f40525d = str;
        this.f40526e = nGTournSpeedTypes;
        this.f40527f = str2;
        this.f40528g = s10;
        this.f40529h = str3;
        this.f40530i = str4;
        this.f40531j = j10;
        this.f40532k = j11;
        this.f40533l = j12;
        this.f40534m = j13;
        this.f40535n = z10;
        this.f40536o = str5;
        this.f40537p = j14;
        this.f40538q = j15;
        this.f40539r = j16;
        this.f40540s = j17;
        this.f40541t = j18;
        this.f40542u = j19;
        this.f40543v = pKRPotStructure;
        this.f40544w = j20;
        this.f40545x = str6;
        this.f40546y = j21;
        this.f40547z = pKRPrizeUnit;
        this.A = pKRTournStatus;
        this.B = j22;
        this.C = pKRTournGroupTypes;
        this.D = z11;
        this.E = z12;
        this.F = z13;
        this.G = z14;
        this.H = j23;
        this.I = j24;
        this.J = i10;
        this.K = j25;
        this.L = vectorString;
        this.M = z15;
        this.N = z16;
    }

    public final long a() {
        return this.I;
    }

    public final long b() {
        return this.H;
    }

    @NotNull
    public final String c() {
        return this.f40536o;
    }

    public final long d() {
        return this.f40537p;
    }

    @NotNull
    public final PKRGameType e() {
        return this.f40523b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        return this.f40522a == vVar.f40522a && this.f40523b == vVar.f40523b && this.f40524c == vVar.f40524c && Intrinsics.a(this.f40525d, vVar.f40525d) && this.f40526e == vVar.f40526e && Intrinsics.a(this.f40527f, vVar.f40527f) && this.f40528g == vVar.f40528g && Intrinsics.a(this.f40529h, vVar.f40529h) && Intrinsics.a(this.f40530i, vVar.f40530i) && this.f40531j == vVar.f40531j && this.f40532k == vVar.f40532k && this.f40533l == vVar.f40533l && this.f40534m == vVar.f40534m && this.f40535n == vVar.f40535n && Intrinsics.a(this.f40536o, vVar.f40536o) && this.f40537p == vVar.f40537p && this.f40538q == vVar.f40538q && this.f40539r == vVar.f40539r && this.f40540s == vVar.f40540s && this.f40541t == vVar.f40541t && this.f40542u == vVar.f40542u && this.f40543v == vVar.f40543v && this.f40544w == vVar.f40544w && Intrinsics.a(this.f40545x, vVar.f40545x) && this.f40546y == vVar.f40546y && this.f40547z == vVar.f40547z && this.A == vVar.A && this.B == vVar.B && this.C == vVar.C && this.D == vVar.D && this.E == vVar.E && this.F == vVar.F && this.G == vVar.G && this.H == vVar.H && this.I == vVar.I && this.J == vVar.J && this.K == vVar.K && Intrinsics.a(this.L, vVar.L) && this.M == vVar.M && this.N == vVar.N;
    }

    public final long f() {
        return this.f40533l;
    }

    public final short g() {
        return this.f40528g;
    }

    public final long h() {
        return this.f40531j;
    }

    public int hashCode() {
        int hashCode = ((((((((((((((((((((((((this.f40522a.hashCode() * 31) + this.f40523b.hashCode()) * 31) + this.f40524c.hashCode()) * 31) + this.f40525d.hashCode()) * 31) + this.f40526e.hashCode()) * 31) + this.f40527f.hashCode()) * 31) + this.f40528g) * 31) + this.f40529h.hashCode()) * 31) + this.f40530i.hashCode()) * 31) + d.a(this.f40531j)) * 31) + d.a(this.f40532k)) * 31) + d.a(this.f40533l)) * 31) + d.a(this.f40534m)) * 31;
        boolean z10 = this.f40535n;
        boolean z11 = true;
        if (z10) {
            z10 = true;
        }
        int hashCode2 = (((((((((((((((((((((((((((((((hashCode + (z10 ? 1 : 0)) * 31) + this.f40536o.hashCode()) * 31) + d.a(this.f40537p)) * 31) + d.a(this.f40538q)) * 31) + d.a(this.f40539r)) * 31) + d.a(this.f40540s)) * 31) + d.a(this.f40541t)) * 31) + d.a(this.f40542u)) * 31) + this.f40543v.hashCode()) * 31) + d.a(this.f40544w)) * 31) + this.f40545x.hashCode()) * 31) + d.a(this.f40546y)) * 31) + this.f40547z.hashCode()) * 31) + this.A.hashCode()) * 31) + d.a(this.B)) * 31) + this.C.hashCode()) * 31;
        boolean z12 = this.D;
        if (z12) {
            z12 = true;
        }
        int i10 = (hashCode2 + (z12 ? 1 : 0)) * 31;
        boolean z13 = this.E;
        if (z13) {
            z13 = true;
        }
        int i11 = (i10 + (z13 ? 1 : 0)) * 31;
        boolean z14 = this.F;
        if (z14) {
            z14 = true;
        }
        int i12 = (i11 + (z14 ? 1 : 0)) * 31;
        boolean z15 = this.G;
        if (z15) {
            z15 = true;
        }
        int a10 = (((((((((((i12 + (z15 ? 1 : 0)) * 31) + d.a(this.H)) * 31) + d.a(this.I)) * 31) + this.J) * 31) + d.a(this.K)) * 31) + this.L.hashCode()) * 31;
        boolean z16 = this.M;
        if (z16) {
            z16 = true;
        }
        int i13 = (a10 + (z16 ? 1 : 0)) * 31;
        boolean z17 = this.N;
        if (!z17) {
            z11 = z17;
        }
        return i13 + (z11 ? 1 : 0);
    }

    @NotNull
    public final PKRPotStructure i() {
        return this.f40543v;
    }

    public final long j() {
        return this.f40544w;
    }

    public final int k() {
        return this.J;
    }

    @NotNull
    public final PKRTournGroupTypes l() {
        return this.C;
    }

    public final long m() {
        return this.B;
    }

    @NotNull
    public final PKRGameItemType n() {
        return this.f40522a;
    }

    public final boolean o() {
        return this.N;
    }

    public final boolean p() {
        return this.G;
    }

    public final boolean q() {
        return this.f40535n;
    }

    public final boolean r() {
        return this.M;
    }

    @NotNull
    public String toString() {
        PKRGameItemType pKRGameItemType = this.f40522a;
        PKRGameType pKRGameType = this.f40523b;
        PKRHandType pKRHandType = this.f40524c;
        String str = this.f40525d;
        NGTournSpeedTypes nGTournSpeedTypes = this.f40526e;
        String str2 = this.f40527f;
        short s10 = this.f40528g;
        String str3 = this.f40529h;
        String str4 = this.f40530i;
        long j10 = this.f40531j;
        long j11 = this.f40532k;
        long j12 = this.f40533l;
        long j13 = this.f40534m;
        boolean z10 = this.f40535n;
        String str5 = this.f40536o;
        long j14 = this.f40537p;
        long j15 = this.f40538q;
        long j16 = this.f40539r;
        long j17 = this.f40540s;
        long j18 = this.f40541t;
        long j19 = this.f40542u;
        PKRPotStructure pKRPotStructure = this.f40543v;
        long j20 = this.f40544w;
        String str6 = this.f40545x;
        long j21 = this.f40546y;
        PKRPrizeUnit pKRPrizeUnit = this.f40547z;
        PKRTournStatus pKRTournStatus = this.A;
        long j22 = this.B;
        PKRTournGroupTypes pKRTournGroupTypes = this.C;
        boolean z11 = this.D;
        boolean z12 = this.E;
        boolean z13 = this.F;
        PKRTournGroupTypes pKRTournGroupTypes2 = pKRTournGroupTypes;
        boolean z14 = this.G;
        long j23 = this.H;
        long j24 = this.I;
        int i10 = this.J;
        long j25 = this.K;
        VectorString vectorString = this.L;
        boolean z15 = this.M;
        boolean z16 = this.N;
        return "MfPokerItemAttributes(type=" + pKRGameItemType + ", gameType=" + pKRGameType + ", handType=" + pKRHandType + ", gameTypeName=" + str + ", speed=" + nGTournSpeedTypes + ", customSpeedName=" + str2 + ", maxPerTable=" + s10 + ", name=" + str3 + ", mobileName=" + str4 + ", minBuyIn=" + j10 + ", maxBuyIn=" + j11 + ", loBet=" + j12 + ", hiBet=" + j13 + ", isPlayMoney=" + z10 + ", currency=" + str5 + ", fppBuyIn=" + j14 + ", startTime=" + j15 + ", lateRegEnds=" + j16 + ", entrants=" + j17 + ", minPlayers=" + j18 + ", maxPlayers=" + j19 + ", potStructure=" + pKRPotStructure + ", rake=" + j20 + ", satelliteTargetName=" + str6 + ", prizePool=" + j21 + ", prizeUnit=" + pKRPrizeUnit + ", tournStatus=" + pKRTournStatus + ", tournVariantFlags=" + j22 + ", tournGroup=" + pKRTournGroupTypes2 + ", isRestricted=" + z11 + ", isPwdProtected=" + z12 + ", isUserRegistered=" + z13 + ", isHiLo=" + z14 + ", cap=" + j23 + ", ante=" + j24 + ", reentries=" + i10 + ", lastEntryTime=" + j25 + ", ticketNames=" + vectorString + ", isZoom=" + z15 + ", isEarlyBird=" + z16 + ")";
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public v(@org.jetbrains.annotations.NotNull com.pokerstars.mppoker.TournamentProvider.Info r64) {
        /*
            r63 = this;
            long r0 = r64.getTournVariantFlags()
            com.pokerstars.mppoker.PKRTournVariants r2 = com.pokerstars.mppoker.PKRTournVariants.PKRTV_SpinAndGo
            int r2 = r2.swigValue()
            com.pokerstars.mppoker.PKRTournVariants r3 = com.pokerstars.mppoker.PKRTournVariants.PKRTV_SpinAndGoMax
            int r3 = r3.swigValue()
            r2 = r2 | r3
            long r2 = (long) r2
            long r0 = r0 & r2
            r2 = 0
            int r4 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r4 == 0) goto L_0x001d
            com.pokerstars.mppoker.PKRGameItemType r0 = com.pokerstars.mppoker.PKRGameItemType.PKRIT_SpinAndGo
        L_0x001b:
            r5 = r0
            goto L_0x0033
        L_0x001d:
            long r0 = r64.getTournVariantFlags()
            com.pokerstars.mppoker.PKRTournVariants r4 = com.pokerstars.mppoker.PKRTournVariants.PKRTV_SitAndGo
            int r4 = r4.swigValue()
            long r4 = (long) r4
            long r0 = r0 & r4
            int r4 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r4 == 0) goto L_0x0030
            com.pokerstars.mppoker.PKRGameItemType r0 = com.pokerstars.mppoker.PKRGameItemType.PKRIT_SitAndGo
            goto L_0x001b
        L_0x0030:
            com.pokerstars.mppoker.PKRGameItemType r0 = com.pokerstars.mppoker.PKRGameItemType.PKRIT_Tournament
            goto L_0x001b
        L_0x0033:
            com.pokerstars.mppoker.PKRGameType r6 = r64.getGameType()
            com.pokerstars.mppoker.PKRHandType r7 = r64.getHandType()
            java.lang.String r8 = r64.getGameTypeName()
            com.pokerstars.mppoker.NGTournSpeedTypes r9 = r64.getSpeed()
            java.lang.String r10 = r64.getCustomSpeedName()
            short r11 = r64.getMaxPerTable()
            java.lang.String r12 = r64.getName()
            java.lang.String r13 = r64.getMobileName()
            long r14 = r64.getBuyIn()
            long r16 = r64.getBuyIn()
            long r18 = r64.getLoBet()
            long r20 = r64.getHiBet()
            boolean r22 = r64.getIsPlayMoney()
            java.lang.String r23 = r64.getCurrency()
            long r24 = r64.getFppBuyIn()
            long r26 = r64.getStartTime()
            long r28 = r64.getLateRegEnds()
            long r30 = r64.getEntrants()
            long r32 = r64.getMinPlayers()
            long r34 = r64.getMaxPlayers()
            com.pokerstars.mppoker.PKRPotStructure r36 = r64.getPotStructure()
            long r37 = r64.getRake()
            java.lang.String r39 = r64.getSatelliteTargetName()
            long r40 = r64.getPrizePool()
            com.pokerstars.mppoker.PKRPrizeUnit r42 = r64.getPrizeUnit()
            com.pokerstars.mppoker.PKRTournStatus r43 = r64.getTournStatus()
            long r44 = r64.getTournVariantFlags()
            com.pokerstars.mppoker.PKRTournGroupTypes r0 = r64.getTournGroup()     // Catch:{ RuntimeException -> 0x00a6 }
        L_0x00a3:
            r46 = r0
            goto L_0x00a9
        L_0x00a6:
            com.pokerstars.mppoker.PKRTournGroupTypes r0 = com.pokerstars.mppoker.PKRTournGroupTypes.PKRTGT_None
            goto L_0x00a3
        L_0x00a9:
            boolean r47 = r64.getIsRestricted()
            boolean r48 = r64.getIsPwdProtected()
            boolean r49 = r64.getIsUserRegistered()
            boolean r50 = r64.getIsHiLo()
            r51 = 0
            long r53 = r64.getAnte()
            int r55 = r64.getReEntryAllowed()
            r56 = 0
            com.pokerstars.mppoker.VectorString r58 = r64.getTicketNames()
            long r0 = r64.getTournVariantFlags()
            com.pokerstars.mppoker.PKRTournVariants r4 = com.pokerstars.mppoker.PKRTournVariants.PKRTV_Zoom
            int r4 = r4.swigValue()
            r61 = r14
            long r14 = (long) r4
            long r0 = r0 & r14
            int r4 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r4 == 0) goto L_0x00df
            r0 = 1
            r59 = 1
            goto L_0x00e2
        L_0x00df:
            r0 = 0
            r59 = 0
        L_0x00e2:
            r60 = 0
            r4 = r63
            r14 = r61
            r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r16, r18, r20, r22, r23, r24, r26, r28, r30, r32, r34, r36, r37, r39, r40, r42, r43, r44, r46, r47, r48, r49, r50, r51, r53, r55, r56, r58, r59, r60)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vf.v.<init>(com.pokerstars.mppoker.TournamentProvider$Info):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public v(@org.jetbrains.annotations.NotNull com.pokerstars.mppoker.GameItem r58, boolean r59) {
        /*
            r57 = this;
            com.pokerstars.mppoker.PKRGameItemType r1 = r58.getType()
            com.pokerstars.mppoker.PKRGameType r2 = r58.getGameType()
            com.pokerstars.mppoker.PKRHandType r3 = r58.getHandType()
            java.lang.String r4 = r58.getGameTypeName()
            com.pokerstars.mppoker.NGTournSpeedTypes r5 = r58.getSpeed()
            java.lang.String r6 = r58.getCustomSpeedName()
            short r7 = r58.getMaxPerTable()
            java.lang.String r8 = r58.getName()
            java.lang.String r9 = r58.getMobileName()
            long r10 = r58.getMinBuyIn()
            long r12 = r58.getRake()
            long r10 = r10 + r12
            long r12 = r58.getMaxBuyIn()
            long r14 = r58.getRake()
            long r12 = r12 + r14
            long r14 = r58.getLoBet()
            r16 = 0
            int r0 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
            if (r0 <= 0) goto L_0x0045
            long r14 = r58.getLoBet()
            goto L_0x0049
        L_0x0045:
            long r14 = r58.getMinBuyIn()
        L_0x0049:
            long r18 = r58.getHiBet()
            int r0 = (r18 > r16 ? 1 : (r18 == r16 ? 0 : -1))
            if (r0 <= 0) goto L_0x0056
            long r16 = r58.getHiBet()
            goto L_0x005a
        L_0x0056:
            long r16 = r58.getMaxBuyIn()
        L_0x005a:
            boolean r18 = r58.getIsPlayMoney()
            java.lang.String r19 = r58.getCurrency()
            long r20 = r58.getFppBuyIn()
            long r22 = r58.getStartTime()
            long r24 = r58.getLateRegEnds()
            long r26 = r58.getEntrants()
            long r28 = r58.getMinPlayers()
            long r30 = r58.getMaxPlayers()
            com.pokerstars.mppoker.PKRPotStructure r32 = r58.getPotStructure()
            long r33 = r58.getRake()
            java.lang.String r35 = r58.getSatelliteTargetName()
            long r36 = r58.getPrizePool()
            com.pokerstars.mppoker.PKRPrizeUnit r38 = r58.getPrizeUnit()
            com.pokerstars.mppoker.PKRTournStatus r39 = r58.getTournStatus()
            long r40 = r58.getTournVariantFlags()
            if (r59 == 0) goto L_0x00a0
            com.pokerstars.mppoker.PKRTournGroupTypes r0 = r58.getTournGroup()     // Catch:{ Exception -> 0x009d }
            goto L_0x00a2
        L_0x009d:
            com.pokerstars.mppoker.PKRTournGroupTypes r0 = com.pokerstars.mppoker.PKRTournGroupTypes.PKRTGT_None
            goto L_0x00a2
        L_0x00a0:
            com.pokerstars.mppoker.PKRTournGroupTypes r0 = com.pokerstars.mppoker.PKRTournGroupTypes.PKRTGT_None
        L_0x00a2:
            r42 = r0
            boolean r43 = r58.getIsRestricted()
            boolean r44 = r58.getIsPwdProtected()
            boolean r45 = r58.getIsUserRegistered()
            boolean r46 = r58.getIsHiLo()
            long r47 = r58.getCap()
            long r49 = r58.getAnte()
            int r51 = r58.getNumReentries()
            long r52 = r58.getLastEntryTime()
            com.pokerstars.mppoker.VectorString r54 = r58.getTicketNames()
            boolean r55 = r58.getIsZoom()
            boolean r56 = r58.getIsEarlyBird()
            r0 = r57
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r12, r14, r16, r18, r19, r20, r22, r24, r26, r28, r30, r32, r33, r35, r36, r38, r39, r40, r42, r43, r44, r45, r46, r47, r49, r51, r52, r54, r55, r56)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vf.v.<init>(com.pokerstars.mppoker.GameItem, boolean):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public v(@org.jetbrains.annotations.NotNull vf.f r59, boolean r60) {
        /*
            r58 = this;
            com.pokerstars.mppoker.PKRGameItemType r0 = r59.m()
            if (r0 != 0) goto L_0x0008
            com.pokerstars.mppoker.PKRGameItemType r0 = com.pokerstars.mppoker.PKRGameItemType.PKRIT_Unknown
        L_0x0008:
            r2 = r0
            com.pokerstars.mppoker.PKRGameType r0 = r59.n()
            if (r0 != 0) goto L_0x0011
            com.pokerstars.mppoker.PKRGameType r0 = com.pokerstars.mppoker.PKRGameType.PKRG_None
        L_0x0011:
            r3 = r0
            com.pokerstars.mppoker.PKRHandType r0 = r59.p()
            if (r0 != 0) goto L_0x001a
            com.pokerstars.mppoker.PKRHandType r0 = com.pokerstars.mppoker.PKRHandType.PKRH_Unknown
        L_0x001a:
            r4 = r0
            java.lang.String r0 = r59.o()
            if (r0 != 0) goto L_0x0027
            com.pokerstars.mppoker.PKRGameItemType r0 = com.pokerstars.mppoker.PKRGameItemType.PKRIT_Unknown
            java.lang.String r0 = r0.toString()
        L_0x0027:
            r5 = r0
            com.pokerstars.mppoker.NGTournSpeedTypes r0 = r59.N()
            if (r0 != 0) goto L_0x0030
            com.pokerstars.mppoker.NGTournSpeedTypes r0 = com.pokerstars.mppoker.NGTournSpeedTypes.NGTournSpeed_Slow
        L_0x0030:
            r6 = r0
            java.lang.String r0 = r59.i()
            java.lang.String r1 = ""
            if (r0 != 0) goto L_0x003b
            r7 = r1
            goto L_0x003c
        L_0x003b:
            r7 = r0
        L_0x003c:
            short r8 = r59.w()
            java.lang.String r0 = r59.D()
            if (r0 != 0) goto L_0x0048
            r9 = r1
            goto L_0x0049
        L_0x0048:
            r9 = r0
        L_0x0049:
            java.lang.String r0 = r59.C()
            if (r0 != 0) goto L_0x0051
            r10 = r1
            goto L_0x0052
        L_0x0051:
            r10 = r0
        L_0x0052:
            long r11 = r59.z()
            long r13 = r59.K()
            long r11 = r11 + r13
            long r13 = r59.v()
            long r15 = r59.K()
            long r13 = r13 + r15
            long r15 = r59.u()
            r17 = 0
            int r0 = (r15 > r17 ? 1 : (r15 == r17 ? 0 : -1))
            if (r0 <= 0) goto L_0x0073
            long r15 = r59.u()
            goto L_0x0077
        L_0x0073:
            long r15 = r59.z()
        L_0x0077:
            long r19 = r59.q()
            int r0 = (r19 > r17 ? 1 : (r19 == r17 ? 0 : -1))
            if (r0 <= 0) goto L_0x0084
            long r17 = r59.q()
            goto L_0x0088
        L_0x0084:
            long r17 = r59.v()
        L_0x0088:
            boolean r19 = r59.X()
            java.lang.String r20 = r59.h()
            long r21 = r59.l()
            long r23 = r59.O()
            long r25 = r59.t()
            long r27 = r59.j()
            long r29 = r59.B()
            long r31 = r59.x()
            com.pokerstars.mppoker.PKRPotStructure r0 = r59.F()
            if (r0 != 0) goto L_0x00b0
            com.pokerstars.mppoker.PKRPotStructure r0 = com.pokerstars.mppoker.PKRPotStructure.PKRPS_Unknown
        L_0x00b0:
            r33 = r0
            long r34 = r59.K()
            java.lang.String r0 = r59.M()
            if (r0 != 0) goto L_0x00bf
            r36 = r1
            goto L_0x00c1
        L_0x00bf:
            r36 = r0
        L_0x00c1:
            long r37 = r59.H()
            com.pokerstars.mppoker.PKRPrizeUnit r0 = r59.I()
            if (r0 != 0) goto L_0x00cd
            com.pokerstars.mppoker.PKRPrizeUnit r0 = com.pokerstars.mppoker.PKRPrizeUnit.PKRPU_Unknown
        L_0x00cd:
            r39 = r0
            com.pokerstars.mppoker.PKRTournStatus r0 = r59.S()
            if (r0 != 0) goto L_0x00d7
            com.pokerstars.mppoker.PKRTournStatus r0 = com.pokerstars.mppoker.PKRTournStatus.PKRTS_Unknown
        L_0x00d7:
            r40 = r0
            long r41 = r59.T()
            if (r60 == 0) goto L_0x00eb
            com.pokerstars.mppoker.PKRTournGroupTypes r0 = r59.R()     // Catch:{ Exception -> 0x00e8 }
            if (r0 != 0) goto L_0x00ed
            com.pokerstars.mppoker.PKRTournGroupTypes r0 = com.pokerstars.mppoker.PKRTournGroupTypes.PKRTGT_None     // Catch:{ Exception -> 0x00e8 }
            goto L_0x00ed
        L_0x00e8:
            com.pokerstars.mppoker.PKRTournGroupTypes r0 = com.pokerstars.mppoker.PKRTournGroupTypes.PKRTGT_None
            goto L_0x00ed
        L_0x00eb:
            com.pokerstars.mppoker.PKRTournGroupTypes r0 = com.pokerstars.mppoker.PKRTournGroupTypes.PKRTGT_None
        L_0x00ed:
            r43 = r0
            boolean r44 = r59.a0()
            boolean r45 = r59.Y()
            boolean r46 = r59.c0()
            boolean r47 = r59.W()
            long r48 = r59.f()
            long r50 = r59.b()
            int r52 = r59.E()
            long r53 = r59.s()
            com.pokerstars.mppoker.VectorString r55 = r59.Q()
            boolean r56 = r59.d0()
            boolean r57 = r59.V()
            r1 = r58
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r13, r15, r17, r19, r20, r21, r23, r25, r27, r29, r31, r33, r34, r36, r37, r39, r40, r41, r43, r44, r45, r46, r47, r48, r50, r52, r53, r55, r56, r57)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vf.v.<init>(vf.f, boolean):void");
    }
}
