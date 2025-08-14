package n4;

import android.graphics.PointF;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;
import l4.j0;
import o4.a;
import s4.m;
import s4.n;
import t4.b;

public class q implements s, a.b {

    /* renamed from: a  reason: collision with root package name */
    private final j0 f12765a;

    /* renamed from: b  reason: collision with root package name */
    private final String f12766b;

    /* renamed from: c  reason: collision with root package name */
    private final a<Float, Float> f12767c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private n f12768d;

    public q(j0 j0Var, b bVar, m mVar) {
        this.f12765a = j0Var;
        this.f12766b = mVar.c();
        a<Float, Float> a10 = mVar.b().a();
        this.f12767c = a10;
        bVar.i(a10);
        a10.a(this);
    }

    private static int c(int i10, int i11) {
        int i12 = i10 / i11;
        return ((i10 ^ i11) >= 0 || i11 * i12 == i10) ? i12 : i12 - 1;
    }

    private static int d(int i10, int i11) {
        return i10 - (c(i10, i11) * i11);
    }

    @NonNull
    private n i(n nVar) {
        PointF pointF;
        PointF pointF2;
        boolean z10;
        List<q4.a> a10 = nVar.a();
        boolean d10 = nVar.d();
        int i10 = 0;
        for (int size = a10.size() - 1; size >= 0; size--) {
            q4.a aVar = a10.get(size);
            q4.a aVar2 = a10.get(d(size - 1, a10.size()));
            if (size != 0 || d10) {
                pointF = aVar2.c();
            } else {
                pointF = nVar.b();
            }
            if (size != 0 || d10) {
                pointF2 = aVar2.b();
            } else {
                pointF2 = pointF;
            }
            PointF a11 = aVar.a();
            if (!nVar.d() && size == 0 && size == a10.size() - 1) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!pointF2.equals(pointF) || !a11.equals(pointF) || z10) {
                i10++;
            } else {
                i10 += 2;
            }
        }
        n nVar2 = this.f12768d;
        if (nVar2 == null || nVar2.a().size() != i10) {
            ArrayList arrayList = new ArrayList(i10);
            for (int i11 = 0; i11 < i10; i11++) {
                arrayList.add(new q4.a());
            }
            this.f12768d = new n(new PointF(0.0f, 0.0f), false, arrayList);
        }
        this.f12768d.e(d10);
        return this.f12768d;
    }

    public void a() {
        this.f12765a.invalidateSelf();
    }

    public void b(List<c> list, List<c> list2) {
    }

    public a<Float, Float> f() {
        return this.f12767c;
    }

    public n h(n nVar) {
        PointF pointF;
        PointF pointF2;
        boolean z10;
        List<q4.a> list;
        List<q4.a> a10 = nVar.a();
        if (a10.size() <= 2) {
            return nVar;
        }
        float floatValue = this.f12767c.h().floatValue();
        if (floatValue == 0.0f) {
            return nVar;
        }
        n i10 = i(nVar);
        i10.f(nVar.b().x, nVar.b().y);
        List<q4.a> a11 = i10.a();
        boolean d10 = nVar.d();
        int i11 = 0;
        int i12 = 0;
        while (i11 < a10.size()) {
            q4.a aVar = a10.get(i11);
            q4.a aVar2 = a10.get(d(i11 - 1, a10.size()));
            q4.a aVar3 = a10.get(d(i11 - 2, a10.size()));
            if (i11 != 0 || d10) {
                pointF = aVar2.c();
            } else {
                pointF = nVar.b();
            }
            if (i11 != 0 || d10) {
                pointF2 = aVar2.b();
            } else {
                pointF2 = pointF;
            }
            PointF a12 = aVar.a();
            PointF c10 = aVar3.c();
            PointF c11 = aVar.c();
            if (!nVar.d() && i11 == 0 && i11 == a10.size() - 1) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!pointF2.equals(pointF) || !a12.equals(pointF) || z10) {
                list = a10;
                q4.a aVar4 = a11.get(d(i12 - 1, a11.size()));
                aVar4.e(aVar2.b().x, aVar2.b().y);
                aVar4.f(aVar2.c().x, aVar2.c().y);
                a11.get(i12).d(aVar.a().x, aVar.a().y);
            } else {
                float f10 = pointF.x;
                float f11 = f10 - c10.x;
                float f12 = pointF.y;
                float f13 = c11.x - f10;
                list = a10;
                float min = Math.min(floatValue / ((float) Math.hypot((double) f11, (double) (f12 - c10.y))), 0.5f);
                float min2 = Math.min(floatValue / ((float) Math.hypot((double) f13, (double) (c11.y - f12))), 0.5f);
                float f14 = pointF.x;
                float f15 = ((c10.x - f14) * min) + f14;
                float f16 = pointF.y;
                float f17 = ((c10.y - f16) * min) + f16;
                float f18 = ((c11.x - f14) * min2) + f14;
                float f19 = ((c11.y - f16) * min2) + f16;
                float f20 = f15 - ((f15 - f14) * 0.5519f);
                float f21 = f17 - ((f17 - f16) * 0.5519f);
                float f22 = f18 - ((f18 - f14) * 0.5519f);
                float f23 = f19 - ((f19 - f16) * 0.5519f);
                q4.a aVar5 = a11.get(d(i12 - 1, a11.size()));
                q4.a aVar6 = a11.get(i12);
                aVar5.e(f15, f17);
                aVar5.f(f15, f17);
                if (i11 == 0) {
                    i10.f(f15, f17);
                }
                aVar6.d(f20, f21);
                i12++;
                aVar6.e(f22, f23);
                aVar6.f(f18, f19);
                a11.get(i12).d(f18, f19);
            }
            i12++;
            i11++;
            a10 = list;
        }
        return i10;
    }
}
