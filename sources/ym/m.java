package ym;

import an.f;
import bn.n;
import im.s;
import java.util.List;
import km.a;
import km.c;
import km.g;
import km.h;
import km.i;
import org.jetbrains.annotations.NotNull;

public final class m {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final k f47010a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final c f47011b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final pl.m f47012c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final g f47013d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final h f47014e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final a f47015f;

    /* renamed from: g  reason: collision with root package name */
    private final f f47016g;
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private final c0 f47017h;
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    private final v f47018i;

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x002f, code lost:
        r2 = r8.a();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public m(@org.jetbrains.annotations.NotNull ym.k r2, @org.jetbrains.annotations.NotNull km.c r3, @org.jetbrains.annotations.NotNull pl.m r4, @org.jetbrains.annotations.NotNull km.g r5, @org.jetbrains.annotations.NotNull km.h r6, @org.jetbrains.annotations.NotNull km.a r7, an.f r8, ym.c0 r9, @org.jetbrains.annotations.NotNull java.util.List<im.s> r10) {
        /*
            r1 = this;
            r1.<init>()
            r1.f47010a = r2
            r1.f47011b = r3
            r1.f47012c = r4
            r1.f47013d = r5
            r1.f47014e = r6
            r1.f47015f = r7
            r1.f47016g = r8
            ym.c0 r0 = new ym.c0
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "Deserializer for \""
            r2.append(r3)
            nm.f r3 = r4.getName()
            r2.append(r3)
            r3 = 34
            r2.append(r3)
            java.lang.String r6 = r2.toString()
            if (r8 == 0) goto L_0x0035
            java.lang.String r2 = r8.a()
            if (r2 != 0) goto L_0x0037
        L_0x0035:
            java.lang.String r2 = "[container not found]"
        L_0x0037:
            r7 = r2
            r2 = r0
            r3 = r1
            r4 = r9
            r5 = r10
            r2.<init>(r3, r4, r5, r6, r7)
            r1.f47017h = r0
            ym.v r2 = new ym.v
            r2.<init>(r1)
            r1.f47018i = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ym.m.<init>(ym.k, km.c, pl.m, km.g, km.h, km.a, an.f, ym.c0, java.util.List):void");
    }

    public static /* synthetic */ m b(m mVar, pl.m mVar2, List list, c cVar, g gVar, h hVar, a aVar, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            cVar = mVar.f47011b;
        }
        c cVar2 = cVar;
        if ((i10 & 8) != 0) {
            gVar = mVar.f47013d;
        }
        g gVar2 = gVar;
        if ((i10 & 16) != 0) {
            hVar = mVar.f47014e;
        }
        h hVar2 = hVar;
        if ((i10 & 32) != 0) {
            aVar = mVar.f47015f;
        }
        return mVar.a(mVar2, list, cVar2, gVar2, hVar2, aVar);
    }

    @NotNull
    public final m a(@NotNull pl.m mVar, @NotNull List<s> list, @NotNull c cVar, @NotNull g gVar, @NotNull h hVar, @NotNull a aVar) {
        h hVar2;
        k kVar = this.f47010a;
        if (i.b(aVar)) {
            hVar2 = hVar;
        } else {
            hVar2 = this.f47014e;
        }
        return new m(kVar, cVar, mVar, gVar, hVar2, aVar, this.f47016g, this.f47017h, list);
    }

    @NotNull
    public final k c() {
        return this.f47010a;
    }

    public final f d() {
        return this.f47016g;
    }

    @NotNull
    public final pl.m e() {
        return this.f47012c;
    }

    @NotNull
    public final v f() {
        return this.f47018i;
    }

    @NotNull
    public final c g() {
        return this.f47011b;
    }

    @NotNull
    public final n h() {
        return this.f47010a.u();
    }

    @NotNull
    public final c0 i() {
        return this.f47017h;
    }

    @NotNull
    public final g j() {
        return this.f47013d;
    }

    @NotNull
    public final h k() {
        return this.f47014e;
    }
}
