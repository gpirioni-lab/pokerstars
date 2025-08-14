package ff;

import com.pokerstars.mf.w;
import com.pokerstars.mpsrv.impl.GeoLocationChecker;
import gf.d;
import gf.f;
import gf.g;
import gf.h;
import gf.i;
import gf.j;
import gf.k;
import gf.l;
import gf.n;
import gf.o;
import gf.p;
import gf.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import sd.e;

public final class b {

    /* renamed from: a  reason: collision with root package name */
    private final w f38394a;

    /* renamed from: b  reason: collision with root package name */
    private final g f38395b;

    /* renamed from: c  reason: collision with root package name */
    private final GeoLocationChecker f38396c;

    /* renamed from: d  reason: collision with root package name */
    private final e f38397d;

    /* renamed from: e  reason: collision with root package name */
    private final r f38398e;

    /* renamed from: f  reason: collision with root package name */
    private final o f38399f;

    /* renamed from: g  reason: collision with root package name */
    private final h f38400g;

    /* renamed from: h  reason: collision with root package name */
    private final gf.e f38401h;

    /* renamed from: i  reason: collision with root package name */
    private final d f38402i;

    /* renamed from: j  reason: collision with root package name */
    private final f f38403j;

    /* renamed from: k  reason: collision with root package name */
    private final k f38404k;

    /* renamed from: l  reason: collision with root package name */
    private final gf.b f38405l;

    /* renamed from: m  reason: collision with root package name */
    private final j f38406m;

    /* renamed from: n  reason: collision with root package name */
    private final p f38407n;

    /* renamed from: o  reason: collision with root package name */
    private final i f38408o;

    /* renamed from: p  reason: collision with root package name */
    private final l f38409p;

    /* renamed from: q  reason: collision with root package name */
    private final n f38410q;

    public b() {
        this((w) null, (g) null, (GeoLocationChecker) null, (e) null, (r) null, (o) null, (h) null, (gf.e) null, (d) null, (f) null, (k) null, (gf.b) null, (j) null, (p) null, (i) null, (l) null, (n) null, 131071, (DefaultConstructorMarker) null);
    }

    public b(w wVar, g gVar, GeoLocationChecker geoLocationChecker, e eVar, r rVar, o oVar, h hVar, gf.e eVar2, d dVar, f fVar, k kVar, gf.b bVar, j jVar, p pVar, i iVar, l lVar, n nVar) {
        this.f38394a = wVar;
        this.f38395b = gVar;
        this.f38396c = geoLocationChecker;
        this.f38397d = eVar;
        this.f38398e = rVar;
        this.f38399f = oVar;
        this.f38400g = hVar;
        this.f38401h = eVar2;
        this.f38402i = dVar;
        this.f38403j = fVar;
        this.f38404k = kVar;
        this.f38405l = bVar;
        this.f38406m = jVar;
        this.f38407n = pVar;
        this.f38408o = iVar;
        this.f38409p = lVar;
        this.f38410q = nVar;
    }

    public final gf.b a() {
        return this.f38405l;
    }

    public final w b() {
        return this.f38394a;
    }

    public final e c() {
        return this.f38397d;
    }

    public final d d() {
        return this.f38402i;
    }

    public final gf.e e() {
        return this.f38401h;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.a(this.f38394a, bVar.f38394a) && Intrinsics.a(this.f38395b, bVar.f38395b) && Intrinsics.a(this.f38396c, bVar.f38396c) && Intrinsics.a(this.f38397d, bVar.f38397d) && Intrinsics.a(this.f38398e, bVar.f38398e) && Intrinsics.a(this.f38399f, bVar.f38399f) && Intrinsics.a(this.f38400g, bVar.f38400g) && Intrinsics.a(this.f38401h, bVar.f38401h) && Intrinsics.a(this.f38402i, bVar.f38402i) && Intrinsics.a(this.f38403j, bVar.f38403j) && Intrinsics.a(this.f38404k, bVar.f38404k) && Intrinsics.a(this.f38405l, bVar.f38405l) && Intrinsics.a(this.f38406m, bVar.f38406m) && Intrinsics.a(this.f38407n, bVar.f38407n) && Intrinsics.a(this.f38408o, bVar.f38408o) && Intrinsics.a(this.f38409p, bVar.f38409p) && Intrinsics.a(this.f38410q, bVar.f38410q);
    }

    public final GeoLocationChecker f() {
        return this.f38396c;
    }

    public final f g() {
        return this.f38403j;
    }

    public final g h() {
        return this.f38395b;
    }

    public int hashCode() {
        w wVar = this.f38394a;
        int i10 = 0;
        int hashCode = (wVar == null ? 0 : wVar.hashCode()) * 31;
        g gVar = this.f38395b;
        int hashCode2 = (hashCode + (gVar == null ? 0 : gVar.hashCode())) * 31;
        GeoLocationChecker geoLocationChecker = this.f38396c;
        int hashCode3 = (hashCode2 + (geoLocationChecker == null ? 0 : geoLocationChecker.hashCode())) * 31;
        e eVar = this.f38397d;
        int hashCode4 = (hashCode3 + (eVar == null ? 0 : eVar.hashCode())) * 31;
        r rVar = this.f38398e;
        int hashCode5 = (hashCode4 + (rVar == null ? 0 : rVar.hashCode())) * 31;
        o oVar = this.f38399f;
        int hashCode6 = (hashCode5 + (oVar == null ? 0 : oVar.hashCode())) * 31;
        h hVar = this.f38400g;
        int hashCode7 = (hashCode6 + (hVar == null ? 0 : hVar.hashCode())) * 31;
        gf.e eVar2 = this.f38401h;
        int hashCode8 = (hashCode7 + (eVar2 == null ? 0 : eVar2.hashCode())) * 31;
        d dVar = this.f38402i;
        int hashCode9 = (hashCode8 + (dVar == null ? 0 : dVar.hashCode())) * 31;
        f fVar = this.f38403j;
        int hashCode10 = (hashCode9 + (fVar == null ? 0 : fVar.hashCode())) * 31;
        k kVar = this.f38404k;
        int hashCode11 = (hashCode10 + (kVar == null ? 0 : kVar.hashCode())) * 31;
        gf.b bVar = this.f38405l;
        int hashCode12 = (hashCode11 + (bVar == null ? 0 : bVar.hashCode())) * 31;
        j jVar = this.f38406m;
        int hashCode13 = (hashCode12 + (jVar == null ? 0 : jVar.hashCode())) * 31;
        p pVar = this.f38407n;
        int hashCode14 = (hashCode13 + (pVar == null ? 0 : pVar.hashCode())) * 31;
        i iVar = this.f38408o;
        int hashCode15 = (hashCode14 + (iVar == null ? 0 : iVar.hashCode())) * 31;
        l lVar = this.f38409p;
        int hashCode16 = (hashCode15 + (lVar == null ? 0 : lVar.hashCode())) * 31;
        n nVar = this.f38410q;
        if (nVar != null) {
            i10 = nVar.hashCode();
        }
        return hashCode16 + i10;
    }

    public final h i() {
        return this.f38400g;
    }

    public final i j() {
        return this.f38408o;
    }

    public final j k() {
        return this.f38406m;
    }

    public final k l() {
        return this.f38404k;
    }

    public final l m() {
        return this.f38409p;
    }

    public final n n() {
        return this.f38410q;
    }

    public final o o() {
        return this.f38399f;
    }

    public final p p() {
        return this.f38407n;
    }

    public final r q() {
        return this.f38398e;
    }

    @NotNull
    public String toString() {
        w wVar = this.f38394a;
        g gVar = this.f38395b;
        GeoLocationChecker geoLocationChecker = this.f38396c;
        e eVar = this.f38397d;
        r rVar = this.f38398e;
        o oVar = this.f38399f;
        h hVar = this.f38400g;
        gf.e eVar2 = this.f38401h;
        d dVar = this.f38402i;
        f fVar = this.f38403j;
        k kVar = this.f38404k;
        gf.b bVar = this.f38405l;
        j jVar = this.f38406m;
        p pVar = this.f38407n;
        i iVar = this.f38408o;
        l lVar = this.f38409p;
        n nVar = this.f38410q;
        return "LibraryDependencyProvider(buildConfig=" + wVar + ", graphQLDelegate=" + gVar + ", geoLocationCheckerDelegate=" + geoLocationChecker + ", businessEventsDelegate=" + eVar + ", urbanAirshipDelegate=" + rVar + ", sumSubDelegate=" + oVar + ", livePersonDelegate=" + hVar + ", firebaseCrashlyticsDelegate=" + eVar2 + ", firebaseAnalyticsDelegate=" + dVar + ", googleAnalyticsDelegate=" + fVar + ", plaidDelegate=" + kVar + ", appsFlyerDelegate=" + bVar + ", oneTrustDelegate=" + jVar + ", thirdPartiesInfoDelegate=" + pVar + ", loginDelegate=" + iVar + ", rateAppDelegate=" + lVar + ", starterActivityDelegate=" + nVar + ")";
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ b(com.pokerstars.mf.w r19, gf.g r20, com.pokerstars.mpsrv.impl.GeoLocationChecker r21, sd.e r22, gf.r r23, gf.o r24, gf.h r25, gf.e r26, gf.d r27, gf.f r28, gf.k r29, gf.b r30, gf.j r31, gf.p r32, gf.i r33, gf.l r34, gf.n r35, int r36, kotlin.jvm.internal.DefaultConstructorMarker r37) {
        /*
            r18 = this;
            r0 = r36
            r1 = r0 & 1
            if (r1 == 0) goto L_0x0008
            r1 = 0
            goto L_0x000a
        L_0x0008:
            r1 = r19
        L_0x000a:
            r3 = r0 & 2
            if (r3 == 0) goto L_0x0010
            r3 = 0
            goto L_0x0012
        L_0x0010:
            r3 = r20
        L_0x0012:
            r4 = r0 & 4
            if (r4 == 0) goto L_0x0018
            r4 = 0
            goto L_0x001a
        L_0x0018:
            r4 = r21
        L_0x001a:
            r5 = r0 & 8
            if (r5 == 0) goto L_0x0020
            r5 = 0
            goto L_0x0022
        L_0x0020:
            r5 = r22
        L_0x0022:
            r6 = r0 & 16
            if (r6 == 0) goto L_0x0028
            r6 = 0
            goto L_0x002a
        L_0x0028:
            r6 = r23
        L_0x002a:
            r7 = r0 & 32
            if (r7 == 0) goto L_0x0030
            r7 = 0
            goto L_0x0032
        L_0x0030:
            r7 = r24
        L_0x0032:
            r8 = r0 & 64
            if (r8 == 0) goto L_0x0038
            r8 = 0
            goto L_0x003a
        L_0x0038:
            r8 = r25
        L_0x003a:
            r9 = r0 & 128(0x80, float:1.794E-43)
            if (r9 == 0) goto L_0x0040
            r9 = 0
            goto L_0x0042
        L_0x0040:
            r9 = r26
        L_0x0042:
            r10 = r0 & 256(0x100, float:3.59E-43)
            if (r10 == 0) goto L_0x0048
            r10 = 0
            goto L_0x004a
        L_0x0048:
            r10 = r27
        L_0x004a:
            r11 = r0 & 512(0x200, float:7.175E-43)
            if (r11 == 0) goto L_0x0050
            r11 = 0
            goto L_0x0052
        L_0x0050:
            r11 = r28
        L_0x0052:
            r12 = r0 & 1024(0x400, float:1.435E-42)
            if (r12 == 0) goto L_0x0058
            r12 = 0
            goto L_0x005a
        L_0x0058:
            r12 = r29
        L_0x005a:
            r13 = r0 & 2048(0x800, float:2.87E-42)
            if (r13 == 0) goto L_0x0060
            r13 = 0
            goto L_0x0062
        L_0x0060:
            r13 = r30
        L_0x0062:
            r14 = r0 & 4096(0x1000, float:5.74E-42)
            if (r14 == 0) goto L_0x0068
            r14 = 0
            goto L_0x006a
        L_0x0068:
            r14 = r31
        L_0x006a:
            r15 = r0 & 8192(0x2000, float:1.14794E-41)
            if (r15 == 0) goto L_0x0070
            r15 = 0
            goto L_0x0072
        L_0x0070:
            r15 = r32
        L_0x0072:
            r2 = r0 & 16384(0x4000, float:2.2959E-41)
            if (r2 == 0) goto L_0x0078
            r2 = 0
            goto L_0x007a
        L_0x0078:
            r2 = r33
        L_0x007a:
            r16 = 32768(0x8000, float:4.5918E-41)
            r16 = r0 & r16
            if (r16 == 0) goto L_0x0084
            r16 = 0
            goto L_0x0086
        L_0x0084:
            r16 = r34
        L_0x0086:
            r17 = 65536(0x10000, float:9.18355E-41)
            r0 = r0 & r17
            if (r0 == 0) goto L_0x008e
            r0 = 0
            goto L_0x0090
        L_0x008e:
            r0 = r35
        L_0x0090:
            r19 = r18
            r20 = r1
            r21 = r3
            r22 = r4
            r23 = r5
            r24 = r6
            r25 = r7
            r26 = r8
            r27 = r9
            r28 = r10
            r29 = r11
            r30 = r12
            r31 = r13
            r32 = r14
            r33 = r15
            r34 = r2
            r35 = r16
            r36 = r0
            r19.<init>(r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ff.b.<init>(com.pokerstars.mf.w, gf.g, com.pokerstars.mpsrv.impl.GeoLocationChecker, sd.e, gf.r, gf.o, gf.h, gf.e, gf.d, gf.f, gf.k, gf.b, gf.j, gf.p, gf.i, gf.l, gf.n, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
