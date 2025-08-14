package mf;

import androidx.privacysandbox.ads.adservices.topics.d;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.pokerstars.mf.casinoraces.MfCasinoRacesProvider;
import com.pokerstars.mf.m3;
import com.pokerstars.mf.o3;
import com.pokerstars.mf.s1;
import com.pokerstars.mf.w0;
import com.pokerstars.mf.w1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class a {
    @NotNull

    /* renamed from: v  reason: collision with root package name */
    public static final C0686a f39301v = new C0686a((DefaultConstructorMarker) null);
    @SerializedName("id")
    @NotNull
    @Expose

    /* renamed from: a  reason: collision with root package name */
    private String f39302a;
    @SerializedName("name")
    @NotNull
    @Expose

    /* renamed from: b  reason: collision with root package name */
    private String f39303b;
    @SerializedName("startTime")
    @Expose

    /* renamed from: c  reason: collision with root package name */
    private long f39304c;
    @SerializedName("endTime")
    @Expose

    /* renamed from: d  reason: collision with root package name */
    private long f39305d;
    @SerializedName("prizeDetails")
    @NotNull
    @Expose

    /* renamed from: e  reason: collision with root package name */
    private c f39306e;
    @SerializedName("minBet")
    @Expose

    /* renamed from: f  reason: collision with root package name */
    private long f39307f;
    @SerializedName("liveRaceImgUrl")
    @Expose

    /* renamed from: g  reason: collision with root package name */
    private final String f39308g;
    @SerializedName("ldcntRaceImgUrl")
    @Expose

    /* renamed from: h  reason: collision with root package name */
    private final String f39309h;
    @SerializedName("gameInfo")
    @NotNull
    @Expose

    /* renamed from: i  reason: collision with root package name */
    private final JsonObject f39310i;
    @SerializedName("multiGameList")
    @Expose

    /* renamed from: j  reason: collision with root package name */
    private final JsonArray f39311j;
    @SerializedName("maxSpins")
    @Expose

    /* renamed from: k  reason: collision with root package name */
    private int f39312k;
    @SerializedName("numOfPlayers")
    @Expose

    /* renamed from: l  reason: collision with root package name */
    private int f39313l;
    @SerializedName("status")
    @NotNull
    @Expose

    /* renamed from: m  reason: collision with root package name */
    private String f39314m;
    @SerializedName("leaderboard")
    @NotNull
    @Expose

    /* renamed from: n  reason: collision with root package name */
    private List<b> f39315n;
    @SerializedName("userRaceStanding")
    @NotNull
    @Expose

    /* renamed from: o  reason: collision with root package name */
    private b f39316o;
    @SerializedName("raceType")
    @Expose

    /* renamed from: p  reason: collision with root package name */
    private Integer f39317p;
    @SerializedName("tncVersion")
    @Expose

    /* renamed from: q  reason: collision with root package name */
    private String f39318q;
    @SerializedName("promoUrl")
    @Expose

    /* renamed from: r  reason: collision with root package name */
    private final String f39319r;

    /* renamed from: s  reason: collision with root package name */
    private int f39320s;

    /* renamed from: t  reason: collision with root package name */
    private int f39321t;
    @NotNull

    /* renamed from: u  reason: collision with root package name */
    private transient List<o3> f39322u;

    /* renamed from: mf.a$a  reason: collision with other inner class name */
    public static final class C0686a {
        private C0686a() {
        }

        public /* synthetic */ C0686a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public enum b {
        NONE,
        CREATED,
        ANNOUNCED,
        REGOPEN,
        STARTED,
        REGCLOSED,
        COMPLETED,
        CANCELLED,
        ABORTED
    }

    public /* synthetic */ class c {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f39323a;

        /* JADX WARNING: Can't wrap try/catch for region: R(11:0|1|2|3|4|5|6|7|8|9|11) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0022 */
        static {
            /*
                mf.a$b[] r0 = mf.a.b.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                mf.a$b r1 = mf.a.b.NONE     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                mf.a$b r1 = mf.a.b.CREATED     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                mf.a$b r1 = mf.a.b.ANNOUNCED     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                mf.a$b r1 = mf.a.b.REGOPEN     // Catch:{ NoSuchFieldError -> 0x002b }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x002b }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x002b }
            L_0x002b:
                f39323a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: mf.a.c.<clinit>():void");
        }
    }

    public a(@NotNull String str, @NotNull String str2, long j10, long j11, @NotNull c cVar, long j12, String str3, String str4, @NotNull JsonObject jsonObject, JsonArray jsonArray, int i10, int i11, @NotNull String str5, @NotNull List<b> list, @NotNull b bVar, Integer num, String str6, String str7) {
        JsonObject jsonObject2 = jsonObject;
        this.f39302a = str;
        this.f39303b = str2;
        this.f39304c = j10;
        this.f39305d = j11;
        this.f39306e = cVar;
        this.f39307f = j12;
        this.f39308g = str3;
        this.f39309h = str4;
        this.f39310i = jsonObject2;
        this.f39311j = jsonArray;
        this.f39312k = i10;
        this.f39313l = i11;
        this.f39314m = str5;
        this.f39315n = list;
        this.f39316o = bVar;
        this.f39317p = num;
        this.f39318q = str6;
        this.f39319r = str7;
        this.f39320s = w1.r(jsonObject2, "gType", 0);
        this.f39321t = w1.r(jsonObject2, "vType", 0);
        this.f39322u = r.j();
    }

    private final List<o3> i() {
        o3 j10;
        T t10;
        ArrayList arrayList = new ArrayList();
        JsonArray jsonArray = this.f39311j;
        if (jsonArray != null) {
            int size = jsonArray.size();
            for (int i10 = 0; i10 < size; i10++) {
                Iterator<T> it = new m3(this.f39311j.get(i10).getAsJsonObject()).l().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        t10 = null;
                        break;
                    }
                    t10 = it.next();
                    if (!((o3) t10).A()) {
                        break;
                    }
                }
                o3 o3Var = (o3) t10;
                if (o3Var != null && s1.C(o3Var)) {
                    arrayList.add(o3Var);
                }
            }
            if (arrayList.size() == 0 && (j10 = j()) != null) {
                arrayList.add(j10);
            }
        } else {
            o3 j11 = j();
            if (j11 != null) {
                arrayList.add(j11);
            }
        }
        return arrayList;
    }

    public final long A() {
        int i10 = c.f39323a[z().ordinal()];
        if (i10 == 1 || i10 == 2 || i10 == 3 || i10 == 4) {
            return this.f39304c;
        }
        return this.f39305d;
    }

    public final long a() {
        return this.f39305d;
    }

    @NotNull
    public final List<o3> b() {
        List<o3> list = this.f39322u;
        if (list == null || list.isEmpty()) {
            this.f39322u = i();
        }
        return this.f39322u;
    }

    @NotNull
    public final String c() {
        return this.f39302a;
    }

    public final String d() {
        return this.f39309h;
    }

    @NotNull
    public final List<b> e() {
        return this.f39315n;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.a(this.f39302a, aVar.f39302a) && Intrinsics.a(this.f39303b, aVar.f39303b) && this.f39304c == aVar.f39304c && this.f39305d == aVar.f39305d && Intrinsics.a(this.f39306e, aVar.f39306e) && this.f39307f == aVar.f39307f && Intrinsics.a(this.f39308g, aVar.f39308g) && Intrinsics.a(this.f39309h, aVar.f39309h) && Intrinsics.a(this.f39310i, aVar.f39310i) && Intrinsics.a(this.f39311j, aVar.f39311j) && this.f39312k == aVar.f39312k && this.f39313l == aVar.f39313l && Intrinsics.a(this.f39314m, aVar.f39314m) && Intrinsics.a(this.f39315n, aVar.f39315n) && Intrinsics.a(this.f39316o, aVar.f39316o) && Intrinsics.a(this.f39317p, aVar.f39317p) && Intrinsics.a(this.f39318q, aVar.f39318q) && Intrinsics.a(this.f39319r, aVar.f39319r);
    }

    public final long f() {
        return this.f39307f;
    }

    @NotNull
    public final String g() {
        return this.f39303b;
    }

    public final int h() {
        return this.f39313l;
    }

    public int hashCode() {
        int hashCode = ((((((((((this.f39302a.hashCode() * 31) + this.f39303b.hashCode()) * 31) + d.a(this.f39304c)) * 31) + d.a(this.f39305d)) * 31) + this.f39306e.hashCode()) * 31) + d.a(this.f39307f)) * 31;
        String str = this.f39308g;
        int i10 = 0;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f39309h;
        int hashCode3 = (((hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.f39310i.hashCode()) * 31;
        JsonArray jsonArray = this.f39311j;
        int hashCode4 = (((((((((((hashCode3 + (jsonArray == null ? 0 : jsonArray.hashCode())) * 31) + this.f39312k) * 31) + this.f39313l) * 31) + this.f39314m.hashCode()) * 31) + this.f39315n.hashCode()) * 31) + this.f39316o.hashCode()) * 31;
        Integer num = this.f39317p;
        int hashCode5 = (hashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        String str3 = this.f39318q;
        int hashCode6 = (hashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f39319r;
        if (str4 != null) {
            i10 = str4.hashCode();
        }
        return hashCode6 + i10;
    }

    public final o3 j() {
        T t10;
        Iterator<T> it = new m3(this.f39310i).l().iterator();
        while (true) {
            if (!it.hasNext()) {
                t10 = null;
                break;
            }
            t10 = it.next();
            if (!((o3) t10).A()) {
                break;
            }
        }
        return (o3) t10;
    }

    @NotNull
    public final c k() {
        return this.f39306e;
    }

    public final String l() {
        return this.f39319r;
    }

    public final long m() {
        return this.f39304c;
    }

    public final String n() {
        return this.f39318q;
    }

    public final Long o() {
        T t10;
        Iterator<T> it = this.f39315n.iterator();
        while (true) {
            if (!it.hasNext()) {
                t10 = null;
                break;
            }
            t10 = it.next();
            if (((b) t10).f()) {
                break;
            }
        }
        b bVar = (b) t10;
        if (bVar != null) {
            return Long.valueOf(bVar.d());
        }
        return null;
    }

    @NotNull
    public final b p() {
        return this.f39316o;
    }

    public final boolean q() {
        if (!w()) {
            int ordinal = b.REGOPEN.ordinal();
            int ordinal2 = b.REGCLOSED.ordinal();
            int ordinal3 = z().ordinal();
            if (ordinal <= ordinal3 && ordinal3 < ordinal2) {
                return true;
            }
        }
        return false;
    }

    public final boolean r() {
        return b.CANCELLED.compareTo(z()) <= 0;
    }

    public final boolean s() {
        return b.COMPLETED.compareTo(z()) <= 0;
    }

    public final boolean t() {
        Integer num = this.f39317p;
        return num != null && 1 == (num.intValue() & 1);
    }

    @NotNull
    public String toString() {
        String str = this.f39302a;
        String str2 = this.f39303b;
        long j10 = this.f39304c;
        long j11 = this.f39305d;
        c cVar = this.f39306e;
        long j12 = this.f39307f;
        String str3 = this.f39308g;
        String str4 = this.f39309h;
        JsonObject jsonObject = this.f39310i;
        JsonArray jsonArray = this.f39311j;
        int i10 = this.f39312k;
        int i11 = this.f39313l;
        String str5 = this.f39314m;
        List<b> list = this.f39315n;
        b bVar = this.f39316o;
        Integer num = this.f39317p;
        String str6 = this.f39318q;
        String str7 = this.f39319r;
        return "MfCasinoRace(id=" + str + ", name=" + str2 + ", startTime=" + j10 + ", endTime=" + j11 + ", prizeDetails=" + cVar + ", minBet=" + j12 + ", liveRaceImgUrl=" + str3 + ", ldcntRaceImgUrl=" + str4 + ", gameInfo=" + jsonObject + ", multiGameList=" + jsonArray + ", maxSpins=" + i10 + ", numOfPlayers=" + i11 + ", status=" + str5 + ", leaderboard=" + list + ", userRaceStanding=" + bVar + ", raceType=" + num + ", tncVersion=" + str6 + ", promoUrl=" + str7 + ")";
    }

    public final boolean u() {
        Integer num = this.f39317p;
        if (num == null || (num.intValue() & 2) == 0 || !w0.f31763a.i(this.f39320s, this.f39321t)) {
            return false;
        }
        return true;
    }

    public final boolean v() {
        int ordinal = b.REGOPEN.ordinal();
        int ordinal2 = b.COMPLETED.ordinal();
        int ordinal3 = z().ordinal();
        return ordinal <= ordinal3 && ordinal3 < ordinal2;
    }

    public final boolean w() {
        return MfCasinoRacesProvider.f31049a.Z(this.f39302a);
    }

    public final boolean x() {
        int ordinal = b.STARTED.ordinal();
        int ordinal2 = b.COMPLETED.ordinal();
        int ordinal3 = z().ordinal();
        return ordinal <= ordinal3 && ordinal3 < ordinal2;
    }

    public final void y(@NotNull List<b> list) {
        this.f39315n = list;
    }

    @NotNull
    public final b z() {
        boolean z10;
        b valueOf = b.valueOf(this.f39314m);
        b bVar = b.CREATED;
        boolean z11 = true;
        if (valueOf.compareTo(b.REGOPEN) > 0 || valueOf.compareTo(bVar) < 0) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (!z10) {
            b bVar2 = b.STARTED;
            if (valueOf.compareTo(b.REGCLOSED) > 0 || valueOf.compareTo(bVar2) < 0) {
                z11 = false;
            }
            if (!z11 || this.f39305d >= we.w1.f28803a.s().getTime()) {
                return valueOf;
            }
            return b.COMPLETED;
        } else if (this.f39304c < we.w1.f28803a.s().getTime()) {
            return b.STARTED;
        } else {
            return valueOf;
        }
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ a(java.lang.String r26, java.lang.String r27, long r28, long r30, mf.c r32, long r33, java.lang.String r35, java.lang.String r36, com.google.gson.JsonObject r37, com.google.gson.JsonArray r38, int r39, int r40, java.lang.String r41, java.util.List r42, mf.b r43, java.lang.Integer r44, java.lang.String r45, java.lang.String r46, int r47, kotlin.jvm.internal.DefaultConstructorMarker r48) {
        /*
            r25 = this;
            r0 = r47
            r1 = r0 & 512(0x200, float:7.175E-43)
            r2 = 0
            if (r1 == 0) goto L_0x000a
            r16 = r2
            goto L_0x000c
        L_0x000a:
            r16 = r38
        L_0x000c:
            r1 = 65536(0x10000, float:9.18355E-41)
            r1 = r1 & r0
            if (r1 == 0) goto L_0x0014
            r23 = r2
            goto L_0x0016
        L_0x0014:
            r23 = r45
        L_0x0016:
            r1 = 131072(0x20000, float:1.83671E-40)
            r0 = r0 & r1
            if (r0 == 0) goto L_0x001e
            r24 = r2
            goto L_0x0020
        L_0x001e:
            r24 = r46
        L_0x0020:
            r3 = r25
            r4 = r26
            r5 = r27
            r6 = r28
            r8 = r30
            r10 = r32
            r11 = r33
            r13 = r35
            r14 = r36
            r15 = r37
            r17 = r39
            r18 = r40
            r19 = r41
            r20 = r42
            r21 = r43
            r22 = r44
            r3.<init>(r4, r5, r6, r8, r10, r11, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: mf.a.<init>(java.lang.String, java.lang.String, long, long, mf.c, long, java.lang.String, java.lang.String, com.google.gson.JsonObject, com.google.gson.JsonArray, int, int, java.lang.String, java.util.List, mf.b, java.lang.Integer, java.lang.String, java.lang.String, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
