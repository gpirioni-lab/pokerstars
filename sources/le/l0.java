package le;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.privacysandbox.ads.adservices.topics.d;
import com.pokerstars.mpsrv.PYRLimitType;
import com.pokerstars.mpsrv.PYRUserDataUpdateType;
import java.math.BigDecimal;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import wf.i;
import wf.k;

public final class l0 implements Parcelable {
    @NotNull
    public static final Parcelable.Creator<l0> CREATOR = new b();
    @NotNull

    /* renamed from: t0  reason: collision with root package name */
    public static final a f26910t0 = new a((DefaultConstructorMarker) null);
    private String A;
    private String B;
    private String C;
    private String D;
    private String E;
    private boolean F;
    private String G;
    private Long H;
    private String I;
    private String K;
    @NotNull
    private wf.b L;
    private String O;
    private String P;
    private BigDecimal Q;
    private BigDecimal R;
    private BigDecimal S;
    private BigDecimal T;
    private String X;
    private String Y;
    private String Z;

    /* renamed from: a  reason: collision with root package name */
    private String f26911a;

    /* renamed from: a0  reason: collision with root package name */
    private Boolean f26912a0;

    /* renamed from: b  reason: collision with root package name */
    private String f26913b;

    /* renamed from: c  reason: collision with root package name */
    private String f26914c;

    /* renamed from: d  reason: collision with root package name */
    private String f26915d;

    /* renamed from: e  reason: collision with root package name */
    private String f26916e;

    /* renamed from: f  reason: collision with root package name */
    private String f26917f;

    /* renamed from: f0  reason: collision with root package name */
    private Boolean f26918f0;

    /* renamed from: g  reason: collision with root package name */
    private boolean f26919g;

    /* renamed from: g0  reason: collision with root package name */
    private Boolean f26920g0;

    /* renamed from: h  reason: collision with root package name */
    private String f26921h;

    /* renamed from: h0  reason: collision with root package name */
    private i f26922h0;

    /* renamed from: i  reason: collision with root package name */
    private Date f26923i;

    /* renamed from: i0  reason: collision with root package name */
    private String f26924i0;

    /* renamed from: j  reason: collision with root package name */
    private String f26925j;

    /* renamed from: j0  reason: collision with root package name */
    private Date f26926j0;

    /* renamed from: k  reason: collision with root package name */
    private boolean f26927k;

    /* renamed from: k0  reason: collision with root package name */
    private Date f26928k0;

    /* renamed from: l  reason: collision with root package name */
    private String f26929l;

    /* renamed from: l0  reason: collision with root package name */
    private k f26930l0;

    /* renamed from: m  reason: collision with root package name */
    private String f26931m;

    /* renamed from: m0  reason: collision with root package name */
    private String f26932m0;

    /* renamed from: n  reason: collision with root package name */
    private String f26933n;

    /* renamed from: n0  reason: collision with root package name */
    private Long f26934n0;

    /* renamed from: o  reason: collision with root package name */
    private String f26935o;

    /* renamed from: o0  reason: collision with root package name */
    private String f26936o0;

    /* renamed from: p  reason: collision with root package name */
    private String f26937p;

    /* renamed from: p0  reason: collision with root package name */
    private Long f26938p0;

    /* renamed from: q  reason: collision with root package name */
    private String f26939q;

    /* renamed from: q0  reason: collision with root package name */
    private String f26940q0;

    /* renamed from: r  reason: collision with root package name */
    private long f26941r;
    @NotNull

    /* renamed from: r0  reason: collision with root package name */
    private HashMap<PYRUserDataUpdateType, Boolean> f26942r0;

    /* renamed from: s  reason: collision with root package name */
    private long f26943s;
    @NotNull

    /* renamed from: s0  reason: collision with root package name */
    private HashMap<PYRLimitType, Boolean> f26944s0;

    /* renamed from: t  reason: collision with root package name */
    private long f26945t;

    /* renamed from: u  reason: collision with root package name */
    private String f26946u;

    /* renamed from: v  reason: collision with root package name */
    private Integer f26947v;

    /* renamed from: w  reason: collision with root package name */
    private String f26948w;

    /* renamed from: x  reason: collision with root package name */
    private String f26949x;

    /* renamed from: y  reason: collision with root package name */
    private String f26950y;

    /* renamed from: z  reason: collision with root package name */
    private String f26951z;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static final class b implements Parcelable.Creator<l0> {
        @NotNull
        /* renamed from: a */
        public final l0 createFromParcel(@NotNull Parcel parcel) {
            Boolean bool;
            Boolean bool2;
            Boolean bool3;
            String readString = parcel.readString();
            String readString2 = parcel.readString();
            String readString3 = parcel.readString();
            String readString4 = parcel.readString();
            String readString5 = parcel.readString();
            String readString6 = parcel.readString();
            boolean z10 = parcel.readInt() != 0;
            String readString7 = parcel.readString();
            Date date = (Date) parcel.readSerializable();
            String readString8 = parcel.readString();
            boolean z11 = parcel.readInt() != 0;
            String readString9 = parcel.readString();
            String readString10 = parcel.readString();
            String readString11 = parcel.readString();
            String readString12 = parcel.readString();
            String readString13 = parcel.readString();
            String readString14 = parcel.readString();
            long readLong = parcel.readLong();
            long readLong2 = parcel.readLong();
            long readLong3 = parcel.readLong();
            String readString15 = parcel.readString();
            Integer valueOf = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            String readString16 = parcel.readString();
            String readString17 = parcel.readString();
            String readString18 = parcel.readString();
            String readString19 = parcel.readString();
            String readString20 = parcel.readString();
            String readString21 = parcel.readString();
            String readString22 = parcel.readString();
            String readString23 = parcel.readString();
            String readString24 = parcel.readString();
            boolean z12 = parcel.readInt() != 0;
            String readString25 = parcel.readString();
            Long valueOf2 = parcel.readInt() == 0 ? null : Long.valueOf(parcel.readLong());
            String readString26 = parcel.readString();
            String readString27 = parcel.readString();
            wf.b valueOf3 = wf.b.valueOf(parcel.readString());
            String readString28 = parcel.readString();
            String readString29 = parcel.readString();
            BigDecimal bigDecimal = (BigDecimal) parcel.readSerializable();
            BigDecimal bigDecimal2 = (BigDecimal) parcel.readSerializable();
            BigDecimal bigDecimal3 = (BigDecimal) parcel.readSerializable();
            BigDecimal bigDecimal4 = (BigDecimal) parcel.readSerializable();
            String readString30 = parcel.readString();
            String readString31 = parcel.readString();
            String readString32 = parcel.readString();
            if (parcel.readInt() == 0) {
                bool = null;
            } else {
                bool = Boolean.valueOf(parcel.readInt() != 0);
            }
            if (parcel.readInt() == 0) {
                bool2 = null;
            } else {
                bool2 = Boolean.valueOf(parcel.readInt() != 0);
            }
            if (parcel.readInt() == 0) {
                bool3 = null;
            } else {
                bool3 = Boolean.valueOf(parcel.readInt() != 0);
            }
            i valueOf4 = parcel.readInt() == 0 ? null : i.valueOf(parcel.readString());
            String readString33 = parcel.readString();
            Date date2 = (Date) parcel.readSerializable();
            Date date3 = (Date) parcel.readSerializable();
            k valueOf5 = parcel.readInt() == 0 ? null : k.valueOf(parcel.readString());
            String readString34 = parcel.readString();
            Long valueOf6 = parcel.readInt() == 0 ? null : Long.valueOf(parcel.readLong());
            String readString35 = parcel.readString();
            Long valueOf7 = parcel.readInt() == 0 ? null : Long.valueOf(parcel.readLong());
            String readString36 = parcel.readString();
            int readInt = parcel.readInt();
            String str = readString10;
            HashMap hashMap = new HashMap(readInt);
            int i10 = 0;
            while (i10 != readInt) {
                int i11 = readInt;
                hashMap.put(PYRUserDataUpdateType.valueOf(parcel.readString()), Boolean.valueOf(parcel.readInt() != 0));
                i10++;
                readInt = i11;
            }
            int readInt2 = parcel.readInt();
            HashMap hashMap2 = new HashMap(readInt2);
            int i12 = 0;
            while (i12 != readInt2) {
                int i13 = readInt2;
                HashMap hashMap3 = hashMap;
                hashMap2.put(PYRLimitType.valueOf(parcel.readString()), Boolean.valueOf(parcel.readInt() != 0));
                i12++;
                readInt2 = i13;
                hashMap = hashMap3;
            }
            return new l0(readString, readString2, readString3, readString4, readString5, readString6, z10, readString7, date, readString8, z11, readString9, str, readString11, readString12, readString13, readString14, readLong, readLong2, readLong3, readString15, valueOf, readString16, readString17, readString18, readString19, readString20, readString21, readString22, readString23, readString24, z12, readString25, valueOf2, readString26, readString27, valueOf3, readString28, readString29, bigDecimal, bigDecimal2, bigDecimal3, bigDecimal4, readString30, readString31, readString32, bool, bool2, bool3, valueOf4, readString33, date2, date3, valueOf5, readString34, valueOf6, readString35, valueOf7, readString36, hashMap, hashMap2);
        }

        @NotNull
        /* renamed from: b */
        public final l0[] newArray(int i10) {
            return new l0[i10];
        }
    }

    public l0() {
        this((String) null, (String) null, (String) null, (String) null, (String) null, (String) null, false, (String) null, (Date) null, (String) null, false, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, 0, 0, 0, (String) null, (Integer) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, false, (String) null, (Long) null, (String) null, (String) null, (wf.b) null, (String) null, (String) null, (BigDecimal) null, (BigDecimal) null, (BigDecimal) null, (BigDecimal) null, (String) null, (String) null, (String) null, (Boolean) null, (Boolean) null, (Boolean) null, (i) null, (String) null, (Date) null, (Date) null, (k) null, (String) null, (Long) null, (String) null, (Long) null, (String) null, (HashMap) null, (HashMap) null, -1, 536870911, (DefaultConstructorMarker) null);
    }

    public l0(String str, String str2, String str3, String str4, String str5, String str6, boolean z10, String str7, Date date, String str8, boolean z11, String str9, String str10, String str11, String str12, String str13, String str14, long j10, long j11, long j12, String str15, Integer num, String str16, String str17, String str18, String str19, String str20, String str21, String str22, String str23, String str24, boolean z12, String str25, Long l10, String str26, String str27, @NotNull wf.b bVar, String str28, String str29, BigDecimal bigDecimal, BigDecimal bigDecimal2, BigDecimal bigDecimal3, BigDecimal bigDecimal4, String str30, String str31, String str32, Boolean bool, Boolean bool2, Boolean bool3, i iVar, String str33, Date date2, Date date3, k kVar, String str34, Long l11, String str35, Long l12, String str36, @NotNull HashMap<PYRUserDataUpdateType, Boolean> hashMap, @NotNull HashMap<PYRLimitType, Boolean> hashMap2) {
        this.f26911a = str;
        this.f26913b = str2;
        this.f26914c = str3;
        this.f26915d = str4;
        this.f26916e = str5;
        this.f26917f = str6;
        this.f26919g = z10;
        this.f26921h = str7;
        this.f26923i = date;
        this.f26925j = str8;
        this.f26927k = z11;
        this.f26929l = str9;
        this.f26931m = str10;
        this.f26933n = str11;
        this.f26935o = str12;
        this.f26937p = str13;
        this.f26939q = str14;
        this.f26941r = j10;
        this.f26943s = j11;
        this.f26945t = j12;
        this.f26946u = str15;
        this.f26947v = num;
        this.f26948w = str16;
        this.f26949x = str17;
        this.f26950y = str18;
        this.f26951z = str19;
        this.A = str20;
        this.B = str21;
        this.C = str22;
        this.D = str23;
        this.E = str24;
        this.F = z12;
        this.G = str25;
        this.H = l10;
        this.I = str26;
        this.K = str27;
        this.L = bVar;
        this.O = str28;
        this.P = str29;
        this.Q = bigDecimal;
        this.R = bigDecimal2;
        this.S = bigDecimal3;
        this.T = bigDecimal4;
        this.X = str30;
        this.Y = str31;
        this.Z = str32;
        this.f26912a0 = bool;
        this.f26918f0 = bool2;
        this.f26920g0 = bool3;
        this.f26922h0 = iVar;
        this.f26924i0 = str33;
        this.f26926j0 = date2;
        this.f26928k0 = date3;
        this.f26930l0 = kVar;
        this.f26932m0 = str34;
        this.f26934n0 = l11;
        this.f26936o0 = str35;
        this.f26938p0 = l12;
        this.f26940q0 = str36;
        this.f26942r0 = hashMap;
        this.f26944s0 = hashMap2;
    }

    public final i A() {
        return this.f26922h0;
    }

    public final void A0(long j10) {
        this.f26941r = j10;
    }

    public final String B() {
        return this.f26917f;
    }

    public final void B0(String str) {
        this.f26929l = str;
    }

    public final Date C() {
        return this.f26928k0;
    }

    public final void C0(long j10) {
        this.f26943s = j10;
    }

    public final String D() {
        return this.f26915d;
    }

    public final void D0(String str) {
        this.f26933n = str;
    }

    public final String E() {
        return this.f26946u;
    }

    public final void E0(String str) {
        this.f26937p = str;
    }

    public final String F() {
        return this.f26951z;
    }

    public final void F0(String str) {
        this.f26931m = str;
    }

    public final Date G() {
        return this.f26926j0;
    }

    public final void G0(String str) {
        this.f26924i0 = str;
    }

    public final k H() {
        return this.f26930l0;
    }

    public final void H0(i iVar) {
        this.f26922h0 = iVar;
    }

    public final String I() {
        return this.f26916e;
    }

    public final void I0(String str) {
        this.f26917f = str;
    }

    public final String J() {
        return this.G;
    }

    public final void J0(Date date) {
        this.f26928k0 = date;
    }

    public final Long K() {
        return this.H;
    }

    public final void K0(String str) {
        this.f26915d = str;
    }

    public final String L() {
        return this.K;
    }

    public final void L0(String str) {
        this.f26946u = str;
    }

    @NotNull
    public final wf.b M() {
        return this.L;
    }

    public final void M0(String str) {
        this.f26951z = str;
    }

    public final boolean N() {
        return this.f26927k;
    }

    public final void N0(Date date) {
        this.f26926j0 = date;
    }

    public final boolean O() {
        return this.f26919g;
    }

    public final void O0(k kVar) {
        this.f26930l0 = kVar;
    }

    public final String P() {
        return this.f26914c;
    }

    public final void P0(String str) {
        this.f26916e = str;
    }

    public final String Q() {
        return this.P;
    }

    public final void Q0(String str) {
        this.G = str;
    }

    public final String R() {
        return this.f26932m0;
    }

    public final void R0(Long l10) {
        this.H = l10;
    }

    public final BigDecimal S() {
        return this.S;
    }

    public final void S0(String str) {
        this.K = str;
    }

    public final BigDecimal T() {
        return this.Q;
    }

    public final void T0(@NotNull wf.b bVar) {
        this.L = bVar;
    }

    public final String U() {
        return this.D;
    }

    public final void U0(boolean z10) {
        this.f26927k = z10;
    }

    public final String V() {
        return this.f26921h;
    }

    public final void V0(boolean z10) {
        this.f26919g = z10;
    }

    public final String W() {
        return this.C;
    }

    public final void W0(String str) {
        this.f26914c = str;
    }

    public final String X() {
        return this.Y;
    }

    public final void X0(String str) {
        this.P = str;
    }

    @NotNull
    public final HashMap<PYRLimitType, Boolean> Y() {
        return this.f26944s0;
    }

    public final void Y0(Boolean bool) {
        this.f26920g0 = bool;
    }

    @NotNull
    public final HashMap<PYRUserDataUpdateType, Boolean> Z() {
        return this.f26942r0;
    }

    public final void Z0(Boolean bool) {
        this.f26912a0 = bool;
    }

    public final String a() {
        return this.f26948w;
    }

    public final BigDecimal a0() {
        return this.T;
    }

    public final void a1(Boolean bool) {
        this.f26918f0 = bool;
    }

    public final String b() {
        return this.f26949x;
    }

    public final String b0() {
        return this.f26950y;
    }

    public final void b1(String str) {
        this.f26932m0 = str;
    }

    public final String c() {
        return this.A;
    }

    public final String c0() {
        return this.B;
    }

    public final void c1(BigDecimal bigDecimal) {
        this.S = bigDecimal;
    }

    public final Integer d() {
        return this.f26947v;
    }

    public final String d0() {
        return this.f26913b;
    }

    public final void d1(BigDecimal bigDecimal) {
        this.Q = bigDecimal;
    }

    public int describeContents() {
        return 0;
    }

    public final BigDecimal e() {
        return this.R;
    }

    public final Boolean e0() {
        return this.f26920g0;
    }

    public final void e1(String str) {
        this.D = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l0)) {
            return false;
        }
        l0 l0Var = (l0) obj;
        return Intrinsics.a(this.f26911a, l0Var.f26911a) && Intrinsics.a(this.f26913b, l0Var.f26913b) && Intrinsics.a(this.f26914c, l0Var.f26914c) && Intrinsics.a(this.f26915d, l0Var.f26915d) && Intrinsics.a(this.f26916e, l0Var.f26916e) && Intrinsics.a(this.f26917f, l0Var.f26917f) && this.f26919g == l0Var.f26919g && Intrinsics.a(this.f26921h, l0Var.f26921h) && Intrinsics.a(this.f26923i, l0Var.f26923i) && Intrinsics.a(this.f26925j, l0Var.f26925j) && this.f26927k == l0Var.f26927k && Intrinsics.a(this.f26929l, l0Var.f26929l) && Intrinsics.a(this.f26931m, l0Var.f26931m) && Intrinsics.a(this.f26933n, l0Var.f26933n) && Intrinsics.a(this.f26935o, l0Var.f26935o) && Intrinsics.a(this.f26937p, l0Var.f26937p) && Intrinsics.a(this.f26939q, l0Var.f26939q) && this.f26941r == l0Var.f26941r && this.f26943s == l0Var.f26943s && this.f26945t == l0Var.f26945t && Intrinsics.a(this.f26946u, l0Var.f26946u) && Intrinsics.a(this.f26947v, l0Var.f26947v) && Intrinsics.a(this.f26948w, l0Var.f26948w) && Intrinsics.a(this.f26949x, l0Var.f26949x) && Intrinsics.a(this.f26950y, l0Var.f26950y) && Intrinsics.a(this.f26951z, l0Var.f26951z) && Intrinsics.a(this.A, l0Var.A) && Intrinsics.a(this.B, l0Var.B) && Intrinsics.a(this.C, l0Var.C) && Intrinsics.a(this.D, l0Var.D) && Intrinsics.a(this.E, l0Var.E) && this.F == l0Var.F && Intrinsics.a(this.G, l0Var.G) && Intrinsics.a(this.H, l0Var.H) && Intrinsics.a(this.I, l0Var.I) && Intrinsics.a(this.K, l0Var.K) && this.L == l0Var.L && Intrinsics.a(this.O, l0Var.O) && Intrinsics.a(this.P, l0Var.P) && Intrinsics.a(this.Q, l0Var.Q) && Intrinsics.a(this.R, l0Var.R) && Intrinsics.a(this.S, l0Var.S) && Intrinsics.a(this.T, l0Var.T) && Intrinsics.a(this.X, l0Var.X) && Intrinsics.a(this.Y, l0Var.Y) && Intrinsics.a(this.Z, l0Var.Z) && Intrinsics.a(this.f26912a0, l0Var.f26912a0) && Intrinsics.a(this.f26918f0, l0Var.f26918f0) && Intrinsics.a(this.f26920g0, l0Var.f26920g0) && this.f26922h0 == l0Var.f26922h0 && Intrinsics.a(this.f26924i0, l0Var.f26924i0) && Intrinsics.a(this.f26926j0, l0Var.f26926j0) && Intrinsics.a(this.f26928k0, l0Var.f26928k0) && this.f26930l0 == l0Var.f26930l0 && Intrinsics.a(this.f26932m0, l0Var.f26932m0) && Intrinsics.a(this.f26934n0, l0Var.f26934n0) && Intrinsics.a(this.f26936o0, l0Var.f26936o0) && Intrinsics.a(this.f26938p0, l0Var.f26938p0) && Intrinsics.a(this.f26940q0, l0Var.f26940q0) && Intrinsics.a(this.f26942r0, l0Var.f26942r0) && Intrinsics.a(this.f26944s0, l0Var.f26944s0);
    }

    public final String f() {
        return this.O;
    }

    public final Boolean f0() {
        return this.f26912a0;
    }

    public final void f1(String str) {
        this.f26921h = str;
    }

    public final String g() {
        return this.E;
    }

    public final Boolean g0() {
        return this.f26918f0;
    }

    public final void g1(String str) {
        this.C = str;
    }

    public final String h() {
        return this.f26936o0;
    }

    public final boolean h0() {
        return this.F;
    }

    public final void h1(String str) {
        this.Y = str;
    }

    public int hashCode() {
        String str = this.f26911a;
        int i10 = 0;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f26913b;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f26914c;
        int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f26915d;
        int hashCode4 = (hashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f26916e;
        int hashCode5 = (hashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.f26917f;
        int hashCode6 = (hashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        boolean z10 = this.f26919g;
        boolean z11 = true;
        if (z10) {
            z10 = true;
        }
        int i11 = (hashCode6 + (z10 ? 1 : 0)) * 31;
        String str7 = this.f26921h;
        int hashCode7 = (i11 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Date date = this.f26923i;
        int hashCode8 = (hashCode7 + (date == null ? 0 : date.hashCode())) * 31;
        String str8 = this.f26925j;
        int hashCode9 = (hashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
        boolean z12 = this.f26927k;
        if (z12) {
            z12 = true;
        }
        int i12 = (hashCode9 + (z12 ? 1 : 0)) * 31;
        String str9 = this.f26929l;
        int hashCode10 = (i12 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.f26931m;
        int hashCode11 = (hashCode10 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.f26933n;
        int hashCode12 = (hashCode11 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.f26935o;
        int hashCode13 = (hashCode12 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.f26937p;
        int hashCode14 = (hashCode13 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.f26939q;
        int hashCode15 = (((((((hashCode14 + (str14 == null ? 0 : str14.hashCode())) * 31) + d.a(this.f26941r)) * 31) + d.a(this.f26943s)) * 31) + d.a(this.f26945t)) * 31;
        String str15 = this.f26946u;
        int hashCode16 = (hashCode15 + (str15 == null ? 0 : str15.hashCode())) * 31;
        Integer num = this.f26947v;
        int hashCode17 = (hashCode16 + (num == null ? 0 : num.hashCode())) * 31;
        String str16 = this.f26948w;
        int hashCode18 = (hashCode17 + (str16 == null ? 0 : str16.hashCode())) * 31;
        String str17 = this.f26949x;
        int hashCode19 = (hashCode18 + (str17 == null ? 0 : str17.hashCode())) * 31;
        String str18 = this.f26950y;
        int hashCode20 = (hashCode19 + (str18 == null ? 0 : str18.hashCode())) * 31;
        String str19 = this.f26951z;
        int hashCode21 = (hashCode20 + (str19 == null ? 0 : str19.hashCode())) * 31;
        String str20 = this.A;
        int hashCode22 = (hashCode21 + (str20 == null ? 0 : str20.hashCode())) * 31;
        String str21 = this.B;
        int hashCode23 = (hashCode22 + (str21 == null ? 0 : str21.hashCode())) * 31;
        String str22 = this.C;
        int hashCode24 = (hashCode23 + (str22 == null ? 0 : str22.hashCode())) * 31;
        String str23 = this.D;
        int hashCode25 = (hashCode24 + (str23 == null ? 0 : str23.hashCode())) * 31;
        String str24 = this.E;
        int hashCode26 = (hashCode25 + (str24 == null ? 0 : str24.hashCode())) * 31;
        boolean z13 = this.F;
        if (!z13) {
            z11 = z13;
        }
        int i13 = (hashCode26 + (z11 ? 1 : 0)) * 31;
        String str25 = this.G;
        int hashCode27 = (i13 + (str25 == null ? 0 : str25.hashCode())) * 31;
        Long l10 = this.H;
        int hashCode28 = (hashCode27 + (l10 == null ? 0 : l10.hashCode())) * 31;
        String str26 = this.I;
        int hashCode29 = (hashCode28 + (str26 == null ? 0 : str26.hashCode())) * 31;
        String str27 = this.K;
        int hashCode30 = (((hashCode29 + (str27 == null ? 0 : str27.hashCode())) * 31) + this.L.hashCode()) * 31;
        String str28 = this.O;
        int hashCode31 = (hashCode30 + (str28 == null ? 0 : str28.hashCode())) * 31;
        String str29 = this.P;
        int hashCode32 = (hashCode31 + (str29 == null ? 0 : str29.hashCode())) * 31;
        BigDecimal bigDecimal = this.Q;
        int hashCode33 = (hashCode32 + (bigDecimal == null ? 0 : bigDecimal.hashCode())) * 31;
        BigDecimal bigDecimal2 = this.R;
        int hashCode34 = (hashCode33 + (bigDecimal2 == null ? 0 : bigDecimal2.hashCode())) * 31;
        BigDecimal bigDecimal3 = this.S;
        int hashCode35 = (hashCode34 + (bigDecimal3 == null ? 0 : bigDecimal3.hashCode())) * 31;
        BigDecimal bigDecimal4 = this.T;
        int hashCode36 = (hashCode35 + (bigDecimal4 == null ? 0 : bigDecimal4.hashCode())) * 31;
        String str30 = this.X;
        int hashCode37 = (hashCode36 + (str30 == null ? 0 : str30.hashCode())) * 31;
        String str31 = this.Y;
        int hashCode38 = (hashCode37 + (str31 == null ? 0 : str31.hashCode())) * 31;
        String str32 = this.Z;
        int hashCode39 = (hashCode38 + (str32 == null ? 0 : str32.hashCode())) * 31;
        Boolean bool = this.f26912a0;
        int hashCode40 = (hashCode39 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.f26918f0;
        int hashCode41 = (hashCode40 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.f26920g0;
        int hashCode42 = (hashCode41 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        i iVar = this.f26922h0;
        int hashCode43 = (hashCode42 + (iVar == null ? 0 : iVar.hashCode())) * 31;
        String str33 = this.f26924i0;
        int hashCode44 = (hashCode43 + (str33 == null ? 0 : str33.hashCode())) * 31;
        Date date2 = this.f26926j0;
        int hashCode45 = (hashCode44 + (date2 == null ? 0 : date2.hashCode())) * 31;
        Date date3 = this.f26928k0;
        int hashCode46 = (hashCode45 + (date3 == null ? 0 : date3.hashCode())) * 31;
        k kVar = this.f26930l0;
        int hashCode47 = (hashCode46 + (kVar == null ? 0 : kVar.hashCode())) * 31;
        String str34 = this.f26932m0;
        int hashCode48 = (hashCode47 + (str34 == null ? 0 : str34.hashCode())) * 31;
        Long l11 = this.f26934n0;
        int hashCode49 = (hashCode48 + (l11 == null ? 0 : l11.hashCode())) * 31;
        String str35 = this.f26936o0;
        int hashCode50 = (hashCode49 + (str35 == null ? 0 : str35.hashCode())) * 31;
        Long l12 = this.f26938p0;
        int hashCode51 = (hashCode50 + (l12 == null ? 0 : l12.hashCode())) * 31;
        String str36 = this.f26940q0;
        if (str36 != null) {
            i10 = str36.hashCode();
        }
        return ((((hashCode51 + i10) * 31) + this.f26942r0.hashCode()) * 31) + this.f26944s0.hashCode();
    }

    public final Long i() {
        return this.f26934n0;
    }

    public final void i0(String str) {
        this.f26948w = str;
    }

    public final void i1(BigDecimal bigDecimal) {
        this.T = bigDecimal;
    }

    public final String j() {
        return this.f26940q0;
    }

    public final void j0(String str) {
        this.f26949x = str;
    }

    public final void j1(String str) {
        this.f26950y = str;
    }

    public final Long k() {
        return this.f26938p0;
    }

    public final void k0(String str) {
        this.A = str;
    }

    public final void k1(String str) {
        this.B = str;
    }

    public final String l() {
        return this.I;
    }

    public final void l0(Integer num) {
        this.f26947v = num;
    }

    public final void l1(String str) {
        this.f26913b = str;
    }

    public final String m() {
        return this.Z;
    }

    public final void m0(BigDecimal bigDecimal) {
        this.R = bigDecimal;
    }

    public final void m1(boolean z10) {
        this.F = z10;
    }

    public final String n() {
        return this.X;
    }

    public final void n0(String str) {
        this.O = str;
    }

    public final Date o() {
        return this.f26923i;
    }

    public final void o0(String str) {
        this.E = str;
    }

    public final String p() {
        return this.f26925j;
    }

    public final void p0(String str) {
        this.f26936o0 = str;
    }

    public final String q() {
        return this.f26935o;
    }

    public final void q0(Long l10) {
        this.f26934n0 = l10;
    }

    public final long r() {
        return this.f26945t;
    }

    public final void r0(String str) {
        this.f26940q0 = str;
    }

    public final String s() {
        return this.f26939q;
    }

    public final void s0(Long l10) {
        this.f26938p0 = l10;
    }

    public final long t() {
        return this.f26941r;
    }

    public final void t0(String str) {
        this.I = str;
    }

    @NotNull
    public String toString() {
        String str = this.f26911a;
        String str2 = this.f26913b;
        String str3 = this.f26914c;
        String str4 = this.f26915d;
        String str5 = this.f26916e;
        String str6 = this.f26917f;
        boolean z10 = this.f26919g;
        String str7 = this.f26921h;
        Date date = this.f26923i;
        String str8 = this.f26925j;
        boolean z11 = this.f26927k;
        String str9 = this.f26929l;
        String str10 = this.f26931m;
        String str11 = this.f26933n;
        String str12 = this.f26935o;
        String str13 = this.f26937p;
        String str14 = str11;
        String str15 = this.f26939q;
        long j10 = this.f26941r;
        long j11 = this.f26943s;
        long j12 = this.f26945t;
        String str16 = this.f26946u;
        Integer num = this.f26947v;
        String str17 = this.f26948w;
        String str18 = this.f26949x;
        String str19 = this.f26950y;
        String str20 = this.f26951z;
        String str21 = this.A;
        String str22 = this.B;
        String str23 = this.C;
        String str24 = this.D;
        String str25 = this.E;
        boolean z12 = this.F;
        String str26 = this.G;
        Long l10 = this.H;
        String str27 = this.I;
        String str28 = this.K;
        wf.b bVar = this.L;
        String str29 = this.O;
        String str30 = this.P;
        BigDecimal bigDecimal = this.Q;
        BigDecimal bigDecimal2 = this.R;
        BigDecimal bigDecimal3 = this.S;
        BigDecimal bigDecimal4 = this.T;
        String str31 = this.X;
        String str32 = this.Y;
        String str33 = this.Z;
        Boolean bool = this.f26912a0;
        Boolean bool2 = this.f26918f0;
        Boolean bool3 = this.f26920g0;
        i iVar = this.f26922h0;
        String str34 = this.f26924i0;
        Date date2 = this.f26926j0;
        Date date3 = this.f26928k0;
        k kVar = this.f26930l0;
        String str35 = this.f26932m0;
        Long l11 = this.f26934n0;
        String str36 = this.f26936o0;
        Long l12 = this.f26938p0;
        String str37 = this.f26940q0;
        HashMap<PYRUserDataUpdateType, Boolean> hashMap = this.f26942r0;
        HashMap<PYRLimitType, Boolean> hashMap2 = this.f26944s0;
        return "R2DData(country=" + str + ", username=" + str2 + ", password=" + str3 + ", firstName=" + str4 + ", lastName=" + str5 + ", email=" + str6 + ", optInPromo=" + z10 + ", promoCode=" + str7 + ", dateOfBirth=" + date + ", depositLimit=" + str8 + ", noDepositLimit=" + z11 + ", depositLimit7=" + str9 + ", depositLimitLocal7=" + str10 + ", depositLimitLocal24=" + str14 + ", depositLimit24=" + str12 + ", depositLimitLocal30=" + str13 + ", depositLimit30=" + str15 + ", depositLimit30Value=" + j10 + ", depositLimit7Value=" + j11 + ", depositLimit24Value=" + j12 + ", gender=" + str16 + ", addressPosition=" + num + ", address=" + str17 + ", addressId=" + str18 + ", streetName=" + str19 + ", houseNumber=" + str20 + ", addressLine1=" + str21 + ", town=" + str22 + ", region=" + str23 + ", postcode=" + str24 + ", bonusCode=" + str25 + ", isWelcomeBonusSelected=" + z12 + ", mobileNumber=" + str26 + ", mobileValidationCode=" + l10 + ", citizenship=" + str27 + ", nationalDocument=" + str28 + ", nationalDocumentType=" + bVar + ", birthName=" + str29 + ", placeOfBirth=" + str30 + ", pokerTimeLimit=" + bigDecimal + ", automaticWithdrawalLimit=" + bigDecimal2 + ", pokerBuyInLimit=" + bigDecimal3 + ", sportsBettingLimit=" + bigDecimal4 + ", countryOfBirth=" + str31 + ", regionOfBirth=" + str32 + ", cityOfBirth=" + str33 + ", isPlaceOfBirthCountryLocked=" + bool + ", isPlaceOfBirthRegionLocked=" + bool2 + ", isPlaceOfBirthCityLocked=" + bool3 + ", documentType=" + iVar + ", documentNumber=" + str34 + ", issueDate=" + date2 + ", expiryDate=" + date3 + ", issuingAuthority=" + kVar + ", placeOfIssue=" + str35 + ", challengeQuestion1Id=" + l11 + ", challengeQuestion1Answer=" + str36 + ", challengeQuestion2Id=" + l12 + ", challengeQuestion2Answer=" + str37 + ", saveUserData=" + hashMap + ", saveLimitType=" + hashMap2 + ")";
    }

    public final String u() {
        return this.f26929l;
    }

    public final void u0(String str) {
        this.Z = str;
    }

    public final long v() {
        return this.f26943s;
    }

    public final void v0(String str) {
        this.X = str;
    }

    public final String w() {
        return this.f26933n;
    }

    public final void w0(Date date) {
        this.f26923i = date;
    }

    public void writeToParcel(@NotNull Parcel parcel, int i10) {
        parcel.writeString(this.f26911a);
        parcel.writeString(this.f26913b);
        parcel.writeString(this.f26914c);
        parcel.writeString(this.f26915d);
        parcel.writeString(this.f26916e);
        parcel.writeString(this.f26917f);
        parcel.writeInt(this.f26919g ? 1 : 0);
        parcel.writeString(this.f26921h);
        parcel.writeSerializable(this.f26923i);
        parcel.writeString(this.f26925j);
        parcel.writeInt(this.f26927k ? 1 : 0);
        parcel.writeString(this.f26929l);
        parcel.writeString(this.f26931m);
        parcel.writeString(this.f26933n);
        parcel.writeString(this.f26935o);
        parcel.writeString(this.f26937p);
        parcel.writeString(this.f26939q);
        parcel.writeLong(this.f26941r);
        parcel.writeLong(this.f26943s);
        parcel.writeLong(this.f26945t);
        parcel.writeString(this.f26946u);
        Integer num = this.f26947v;
        if (num == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(num.intValue());
        }
        parcel.writeString(this.f26948w);
        parcel.writeString(this.f26949x);
        parcel.writeString(this.f26950y);
        parcel.writeString(this.f26951z);
        parcel.writeString(this.A);
        parcel.writeString(this.B);
        parcel.writeString(this.C);
        parcel.writeString(this.D);
        parcel.writeString(this.E);
        parcel.writeInt(this.F ? 1 : 0);
        parcel.writeString(this.G);
        Long l10 = this.H;
        if (l10 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeLong(l10.longValue());
        }
        parcel.writeString(this.I);
        parcel.writeString(this.K);
        parcel.writeString(this.L.name());
        parcel.writeString(this.O);
        parcel.writeString(this.P);
        parcel.writeSerializable(this.Q);
        parcel.writeSerializable(this.R);
        parcel.writeSerializable(this.S);
        parcel.writeSerializable(this.T);
        parcel.writeString(this.X);
        parcel.writeString(this.Y);
        parcel.writeString(this.Z);
        Boolean bool = this.f26912a0;
        if (bool == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(bool.booleanValue() ? 1 : 0);
        }
        Boolean bool2 = this.f26918f0;
        if (bool2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(bool2.booleanValue() ? 1 : 0);
        }
        Boolean bool3 = this.f26920g0;
        if (bool3 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(bool3.booleanValue() ? 1 : 0);
        }
        i iVar = this.f26922h0;
        if (iVar == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(iVar.name());
        }
        parcel.writeString(this.f26924i0);
        parcel.writeSerializable(this.f26926j0);
        parcel.writeSerializable(this.f26928k0);
        k kVar = this.f26930l0;
        if (kVar == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(kVar.name());
        }
        parcel.writeString(this.f26932m0);
        Long l11 = this.f26934n0;
        if (l11 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeLong(l11.longValue());
        }
        parcel.writeString(this.f26936o0);
        Long l12 = this.f26938p0;
        if (l12 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeLong(l12.longValue());
        }
        parcel.writeString(this.f26940q0);
        HashMap<PYRUserDataUpdateType, Boolean> hashMap = this.f26942r0;
        parcel.writeInt(hashMap.size());
        for (Map.Entry next : hashMap.entrySet()) {
            parcel.writeString(((PYRUserDataUpdateType) next.getKey()).name());
            parcel.writeInt(((Boolean) next.getValue()).booleanValue() ? 1 : 0);
        }
        HashMap<PYRLimitType, Boolean> hashMap2 = this.f26944s0;
        parcel.writeInt(hashMap2.size());
        for (Map.Entry next2 : hashMap2.entrySet()) {
            parcel.writeString(((PYRLimitType) next2.getKey()).name());
            parcel.writeInt(((Boolean) next2.getValue()).booleanValue() ? 1 : 0);
        }
    }

    public final String x() {
        return this.f26937p;
    }

    public final void x0(String str) {
        this.f26935o = str;
    }

    public final String y() {
        return this.f26931m;
    }

    public final void y0(long j10) {
        this.f26945t = j10;
    }

    public final String z() {
        return this.f26924i0;
    }

    public final void z0(String str) {
        this.f26939q = str;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ l0(java.lang.String r65, java.lang.String r66, java.lang.String r67, java.lang.String r68, java.lang.String r69, java.lang.String r70, boolean r71, java.lang.String r72, java.util.Date r73, java.lang.String r74, boolean r75, java.lang.String r76, java.lang.String r77, java.lang.String r78, java.lang.String r79, java.lang.String r80, java.lang.String r81, long r82, long r84, long r86, java.lang.String r88, java.lang.Integer r89, java.lang.String r90, java.lang.String r91, java.lang.String r92, java.lang.String r93, java.lang.String r94, java.lang.String r95, java.lang.String r96, java.lang.String r97, java.lang.String r98, boolean r99, java.lang.String r100, java.lang.Long r101, java.lang.String r102, java.lang.String r103, wf.b r104, java.lang.String r105, java.lang.String r106, java.math.BigDecimal r107, java.math.BigDecimal r108, java.math.BigDecimal r109, java.math.BigDecimal r110, java.lang.String r111, java.lang.String r112, java.lang.String r113, java.lang.Boolean r114, java.lang.Boolean r115, java.lang.Boolean r116, wf.i r117, java.lang.String r118, java.util.Date r119, java.util.Date r120, wf.k r121, java.lang.String r122, java.lang.Long r123, java.lang.String r124, java.lang.Long r125, java.lang.String r126, java.util.HashMap r127, java.util.HashMap r128, int r129, int r130, kotlin.jvm.internal.DefaultConstructorMarker r131) {
        /*
            r64 = this;
            r0 = r129
            r1 = r130
            r2 = r0 & 1
            if (r2 == 0) goto L_0x000a
            r2 = 0
            goto L_0x000c
        L_0x000a:
            r2 = r65
        L_0x000c:
            r4 = r0 & 2
            if (r4 == 0) goto L_0x0012
            r4 = 0
            goto L_0x0014
        L_0x0012:
            r4 = r66
        L_0x0014:
            r5 = r0 & 4
            if (r5 == 0) goto L_0x001a
            r5 = 0
            goto L_0x001c
        L_0x001a:
            r5 = r67
        L_0x001c:
            r6 = r0 & 8
            if (r6 == 0) goto L_0x0022
            r6 = 0
            goto L_0x0024
        L_0x0022:
            r6 = r68
        L_0x0024:
            r7 = r0 & 16
            if (r7 == 0) goto L_0x002a
            r7 = 0
            goto L_0x002c
        L_0x002a:
            r7 = r69
        L_0x002c:
            r8 = r0 & 32
            if (r8 == 0) goto L_0x0032
            r8 = 0
            goto L_0x0034
        L_0x0032:
            r8 = r70
        L_0x0034:
            r9 = r0 & 64
            r10 = 0
            if (r9 == 0) goto L_0x003b
            r9 = 0
            goto L_0x003d
        L_0x003b:
            r9 = r71
        L_0x003d:
            r11 = r0 & 128(0x80, float:1.794E-43)
            if (r11 == 0) goto L_0x0043
            r11 = 0
            goto L_0x0045
        L_0x0043:
            r11 = r72
        L_0x0045:
            r12 = r0 & 256(0x100, float:3.59E-43)
            if (r12 == 0) goto L_0x004b
            r12 = 0
            goto L_0x004d
        L_0x004b:
            r12 = r73
        L_0x004d:
            r13 = r0 & 512(0x200, float:7.175E-43)
            if (r13 == 0) goto L_0x0053
            r13 = 0
            goto L_0x0055
        L_0x0053:
            r13 = r74
        L_0x0055:
            r14 = r0 & 1024(0x400, float:1.435E-42)
            if (r14 == 0) goto L_0x005a
            goto L_0x005c
        L_0x005a:
            r10 = r75
        L_0x005c:
            r14 = r0 & 2048(0x800, float:2.87E-42)
            if (r14 == 0) goto L_0x0062
            r14 = 0
            goto L_0x0064
        L_0x0062:
            r14 = r76
        L_0x0064:
            r15 = r0 & 4096(0x1000, float:5.74E-42)
            if (r15 == 0) goto L_0x006a
            r15 = 0
            goto L_0x006c
        L_0x006a:
            r15 = r77
        L_0x006c:
            r3 = r0 & 8192(0x2000, float:1.14794E-41)
            if (r3 == 0) goto L_0x0072
            r3 = 0
            goto L_0x0074
        L_0x0072:
            r3 = r78
        L_0x0074:
            r16 = r3
            r3 = r0 & 16384(0x4000, float:2.2959E-41)
            if (r3 == 0) goto L_0x007c
            r3 = 0
            goto L_0x007e
        L_0x007c:
            r3 = r79
        L_0x007e:
            r17 = 32768(0x8000, float:4.5918E-41)
            r18 = r0 & r17
            if (r18 == 0) goto L_0x0088
            r18 = 0
            goto L_0x008a
        L_0x0088:
            r18 = r80
        L_0x008a:
            r19 = 65536(0x10000, float:9.18355E-41)
            r20 = r0 & r19
            if (r20 == 0) goto L_0x0093
            r20 = 0
            goto L_0x0095
        L_0x0093:
            r20 = r81
        L_0x0095:
            r21 = 131072(0x20000, float:1.83671E-40)
            r22 = r0 & r21
            r23 = -1
            if (r22 == 0) goto L_0x00a0
            r25 = r23
            goto L_0x00a2
        L_0x00a0:
            r25 = r82
        L_0x00a2:
            r22 = 262144(0x40000, float:3.67342E-40)
            r27 = r0 & r22
            if (r27 == 0) goto L_0x00ab
            r27 = r23
            goto L_0x00ad
        L_0x00ab:
            r27 = r84
        L_0x00ad:
            r29 = 524288(0x80000, float:7.34684E-40)
            r29 = r0 & r29
            if (r29 == 0) goto L_0x00b4
            goto L_0x00b6
        L_0x00b4:
            r23 = r86
        L_0x00b6:
            r29 = 1048576(0x100000, float:1.469368E-39)
            r29 = r0 & r29
            if (r29 == 0) goto L_0x00bf
            r29 = 0
            goto L_0x00c1
        L_0x00bf:
            r29 = r88
        L_0x00c1:
            r30 = 2097152(0x200000, float:2.938736E-39)
            r30 = r0 & r30
            if (r30 == 0) goto L_0x00ca
            r30 = 0
            goto L_0x00cc
        L_0x00ca:
            r30 = r89
        L_0x00cc:
            r31 = 4194304(0x400000, float:5.877472E-39)
            r31 = r0 & r31
            if (r31 == 0) goto L_0x00d5
            r31 = 0
            goto L_0x00d7
        L_0x00d5:
            r31 = r90
        L_0x00d7:
            r32 = 8388608(0x800000, float:1.17549435E-38)
            r32 = r0 & r32
            if (r32 == 0) goto L_0x00e0
            r32 = 0
            goto L_0x00e2
        L_0x00e0:
            r32 = r91
        L_0x00e2:
            r33 = 16777216(0x1000000, float:2.3509887E-38)
            r33 = r0 & r33
            if (r33 == 0) goto L_0x00eb
            r33 = 0
            goto L_0x00ed
        L_0x00eb:
            r33 = r92
        L_0x00ed:
            r34 = 33554432(0x2000000, float:9.403955E-38)
            r34 = r0 & r34
            if (r34 == 0) goto L_0x00f6
            r34 = 0
            goto L_0x00f8
        L_0x00f6:
            r34 = r93
        L_0x00f8:
            r35 = 67108864(0x4000000, float:1.5046328E-36)
            r35 = r0 & r35
            if (r35 == 0) goto L_0x0101
            r35 = 0
            goto L_0x0103
        L_0x0101:
            r35 = r94
        L_0x0103:
            r36 = 134217728(0x8000000, float:3.85186E-34)
            r36 = r0 & r36
            if (r36 == 0) goto L_0x010c
            r36 = 0
            goto L_0x010e
        L_0x010c:
            r36 = r95
        L_0x010e:
            r37 = 268435456(0x10000000, float:2.5243549E-29)
            r37 = r0 & r37
            if (r37 == 0) goto L_0x0117
            r37 = 0
            goto L_0x0119
        L_0x0117:
            r37 = r96
        L_0x0119:
            r38 = 536870912(0x20000000, float:1.0842022E-19)
            r38 = r0 & r38
            if (r38 == 0) goto L_0x0122
            r38 = 0
            goto L_0x0124
        L_0x0122:
            r38 = r97
        L_0x0124:
            r39 = 1073741824(0x40000000, float:2.0)
            r39 = r0 & r39
            if (r39 == 0) goto L_0x012d
            r39 = 0
            goto L_0x012f
        L_0x012d:
            r39 = r98
        L_0x012f:
            r40 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r0 & r40
            if (r0 == 0) goto L_0x0137
            r0 = 1
            goto L_0x0139
        L_0x0137:
            r0 = r99
        L_0x0139:
            r40 = r1 & 1
            if (r40 == 0) goto L_0x0140
            r40 = 0
            goto L_0x0142
        L_0x0140:
            r40 = r100
        L_0x0142:
            r41 = r1 & 2
            if (r41 == 0) goto L_0x0149
            r41 = 0
            goto L_0x014b
        L_0x0149:
            r41 = r101
        L_0x014b:
            r42 = r1 & 4
            if (r42 == 0) goto L_0x0152
            r42 = 0
            goto L_0x0154
        L_0x0152:
            r42 = r102
        L_0x0154:
            r43 = r1 & 8
            if (r43 == 0) goto L_0x015b
            r43 = 0
            goto L_0x015d
        L_0x015b:
            r43 = r103
        L_0x015d:
            r44 = r1 & 16
            if (r44 == 0) goto L_0x0164
            wf.b r44 = wf.b.UnifiedCivilNumber
            goto L_0x0166
        L_0x0164:
            r44 = r104
        L_0x0166:
            r45 = r1 & 32
            if (r45 == 0) goto L_0x016d
            r45 = 0
            goto L_0x016f
        L_0x016d:
            r45 = r105
        L_0x016f:
            r46 = r1 & 64
            if (r46 == 0) goto L_0x0176
            r46 = 0
            goto L_0x0178
        L_0x0176:
            r46 = r106
        L_0x0178:
            r129 = r0
            r0 = r1 & 128(0x80, float:1.794E-43)
            if (r0 == 0) goto L_0x0180
            r0 = 0
            goto L_0x0182
        L_0x0180:
            r0 = r107
        L_0x0182:
            r47 = r0
            r0 = r1 & 256(0x100, float:3.59E-43)
            if (r0 == 0) goto L_0x018a
            r0 = 0
            goto L_0x018c
        L_0x018a:
            r0 = r108
        L_0x018c:
            r48 = r0
            r0 = r1 & 512(0x200, float:7.175E-43)
            if (r0 == 0) goto L_0x0194
            r0 = 0
            goto L_0x0196
        L_0x0194:
            r0 = r109
        L_0x0196:
            r49 = r0
            r0 = r1 & 1024(0x400, float:1.435E-42)
            if (r0 == 0) goto L_0x019e
            r0 = 0
            goto L_0x01a0
        L_0x019e:
            r0 = r110
        L_0x01a0:
            r50 = r0
            r0 = r1 & 2048(0x800, float:2.87E-42)
            if (r0 == 0) goto L_0x01a8
            r0 = 0
            goto L_0x01aa
        L_0x01a8:
            r0 = r111
        L_0x01aa:
            r51 = r0
            r0 = r1 & 4096(0x1000, float:5.74E-42)
            if (r0 == 0) goto L_0x01b2
            r0 = 0
            goto L_0x01b4
        L_0x01b2:
            r0 = r112
        L_0x01b4:
            r52 = r0
            r0 = r1 & 8192(0x2000, float:1.14794E-41)
            if (r0 == 0) goto L_0x01bc
            r0 = 0
            goto L_0x01be
        L_0x01bc:
            r0 = r113
        L_0x01be:
            r53 = r0
            r0 = r1 & 16384(0x4000, float:2.2959E-41)
            if (r0 == 0) goto L_0x01c6
            r0 = 0
            goto L_0x01c8
        L_0x01c6:
            r0 = r114
        L_0x01c8:
            r17 = r1 & r17
            if (r17 == 0) goto L_0x01cf
            r17 = 0
            goto L_0x01d1
        L_0x01cf:
            r17 = r115
        L_0x01d1:
            r19 = r1 & r19
            if (r19 == 0) goto L_0x01d8
            r19 = 0
            goto L_0x01da
        L_0x01d8:
            r19 = r116
        L_0x01da:
            r21 = r1 & r21
            if (r21 == 0) goto L_0x01e1
            r21 = 0
            goto L_0x01e3
        L_0x01e1:
            r21 = r117
        L_0x01e3:
            r22 = r1 & r22
            if (r22 == 0) goto L_0x01ea
            r22 = 0
            goto L_0x01ec
        L_0x01ea:
            r22 = r118
        L_0x01ec:
            r54 = 524288(0x80000, float:7.34684E-40)
            r54 = r1 & r54
            if (r54 == 0) goto L_0x01f5
            r54 = 0
            goto L_0x01f7
        L_0x01f5:
            r54 = r119
        L_0x01f7:
            r55 = 1048576(0x100000, float:1.469368E-39)
            r55 = r1 & r55
            if (r55 == 0) goto L_0x0200
            r55 = 0
            goto L_0x0202
        L_0x0200:
            r55 = r120
        L_0x0202:
            r56 = 2097152(0x200000, float:2.938736E-39)
            r56 = r1 & r56
            if (r56 == 0) goto L_0x020b
            r56 = 0
            goto L_0x020d
        L_0x020b:
            r56 = r121
        L_0x020d:
            r57 = 4194304(0x400000, float:5.877472E-39)
            r57 = r1 & r57
            if (r57 == 0) goto L_0x0216
            r57 = 0
            goto L_0x0218
        L_0x0216:
            r57 = r122
        L_0x0218:
            r58 = 8388608(0x800000, float:1.17549435E-38)
            r58 = r1 & r58
            if (r58 == 0) goto L_0x0221
            r58 = 0
            goto L_0x0223
        L_0x0221:
            r58 = r123
        L_0x0223:
            r59 = 16777216(0x1000000, float:2.3509887E-38)
            r59 = r1 & r59
            if (r59 == 0) goto L_0x022c
            r59 = 0
            goto L_0x022e
        L_0x022c:
            r59 = r124
        L_0x022e:
            r60 = 33554432(0x2000000, float:9.403955E-38)
            r60 = r1 & r60
            if (r60 == 0) goto L_0x0237
            r60 = 0
            goto L_0x0239
        L_0x0237:
            r60 = r125
        L_0x0239:
            r61 = 67108864(0x4000000, float:1.5046328E-36)
            r61 = r1 & r61
            if (r61 == 0) goto L_0x0242
            r61 = 0
            goto L_0x0244
        L_0x0242:
            r61 = r126
        L_0x0244:
            r62 = 134217728(0x8000000, float:3.85186E-34)
            r62 = r1 & r62
            if (r62 == 0) goto L_0x0250
            java.util.HashMap r62 = new java.util.HashMap
            r62.<init>()
            goto L_0x0252
        L_0x0250:
            r62 = r127
        L_0x0252:
            r63 = 268435456(0x10000000, float:2.5243549E-29)
            r1 = r1 & r63
            if (r1 == 0) goto L_0x025e
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            goto L_0x0260
        L_0x025e:
            r1 = r128
        L_0x0260:
            r65 = r64
            r66 = r2
            r67 = r4
            r68 = r5
            r69 = r6
            r70 = r7
            r71 = r8
            r72 = r9
            r73 = r11
            r74 = r12
            r75 = r13
            r76 = r10
            r77 = r14
            r78 = r15
            r79 = r16
            r80 = r3
            r81 = r18
            r82 = r20
            r83 = r25
            r85 = r27
            r87 = r23
            r89 = r29
            r90 = r30
            r91 = r31
            r92 = r32
            r93 = r33
            r94 = r34
            r95 = r35
            r96 = r36
            r97 = r37
            r98 = r38
            r99 = r39
            r100 = r129
            r101 = r40
            r102 = r41
            r103 = r42
            r104 = r43
            r105 = r44
            r106 = r45
            r107 = r46
            r108 = r47
            r109 = r48
            r110 = r49
            r111 = r50
            r112 = r51
            r113 = r52
            r114 = r53
            r115 = r0
            r116 = r17
            r117 = r19
            r118 = r21
            r119 = r22
            r120 = r54
            r121 = r55
            r122 = r56
            r123 = r57
            r124 = r58
            r125 = r59
            r126 = r60
            r127 = r61
            r128 = r62
            r129 = r1
            r65.<init>(r66, r67, r68, r69, r70, r71, r72, r73, r74, r75, r76, r77, r78, r79, r80, r81, r82, r83, r85, r87, r89, r90, r91, r92, r93, r94, r95, r96, r97, r98, r99, r100, r101, r102, r103, r104, r105, r106, r107, r108, r109, r110, r111, r112, r113, r114, r115, r116, r117, r118, r119, r120, r121, r122, r123, r124, r125, r126, r127, r128, r129)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: le.l0.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, java.lang.String, java.util.Date, java.lang.String, boolean, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, long, long, long, java.lang.String, java.lang.Integer, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, java.lang.String, java.lang.Long, java.lang.String, java.lang.String, wf.b, java.lang.String, java.lang.String, java.math.BigDecimal, java.math.BigDecimal, java.math.BigDecimal, java.math.BigDecimal, java.lang.String, java.lang.String, java.lang.String, java.lang.Boolean, java.lang.Boolean, java.lang.Boolean, wf.i, java.lang.String, java.util.Date, java.util.Date, wf.k, java.lang.String, java.lang.Long, java.lang.String, java.lang.Long, java.lang.String, java.util.HashMap, java.util.HashMap, int, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
