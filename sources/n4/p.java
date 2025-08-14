package n4;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import androidx.annotation.Nullable;
import java.util.List;
import l4.j0;
import l4.o0;
import o4.a;
import q4.e;
import s4.l;
import t4.b;
import x4.k;
import y4.c;

public class p implements e, m, j, a.b, k {

    /* renamed from: a  reason: collision with root package name */
    private final Matrix f12755a = new Matrix();

    /* renamed from: b  reason: collision with root package name */
    private final Path f12756b = new Path();

    /* renamed from: c  reason: collision with root package name */
    private final j0 f12757c;

    /* renamed from: d  reason: collision with root package name */
    private final b f12758d;

    /* renamed from: e  reason: collision with root package name */
    private final String f12759e;

    /* renamed from: f  reason: collision with root package name */
    private final boolean f12760f;

    /* renamed from: g  reason: collision with root package name */
    private final a<Float, Float> f12761g;

    /* renamed from: h  reason: collision with root package name */
    private final a<Float, Float> f12762h;

    /* renamed from: i  reason: collision with root package name */
    private final o4.p f12763i;

    /* renamed from: j  reason: collision with root package name */
    private d f12764j;

    public p(j0 j0Var, b bVar, l lVar) {
        this.f12757c = j0Var;
        this.f12758d = bVar;
        this.f12759e = lVar.c();
        this.f12760f = lVar.f();
        a<Float, Float> a10 = lVar.b().a();
        this.f12761g = a10;
        bVar.i(a10);
        a10.a(this);
        a<Float, Float> a11 = lVar.d().a();
        this.f12762h = a11;
        bVar.i(a11);
        a11.a(this);
        o4.p b10 = lVar.e().b();
        this.f12763i = b10;
        b10.a(bVar);
        b10.b(this);
    }

    public void a() {
        this.f12757c.invalidateSelf();
    }

    public void b(List<c> list, List<c> list2) {
        this.f12764j.b(list, list2);
    }

    public void c(e eVar, int i10, List<e> list, e eVar2) {
        k.k(eVar, i10, list, eVar2, this);
        for (int i11 = 0; i11 < this.f12764j.j().size(); i11++) {
            c cVar = this.f12764j.j().get(i11);
            if (cVar instanceof k) {
                k.k(eVar, i10, list, eVar2, (k) cVar);
            }
        }
    }

    public <T> void d(T t10, @Nullable c<T> cVar) {
        if (!this.f12763i.c(t10, cVar)) {
            if (t10 == o0.f12048u) {
                this.f12761g.n(cVar);
            } else if (t10 == o0.f12049v) {
                this.f12762h.n(cVar);
            }
        }
    }

    public void e(RectF rectF, Matrix matrix, boolean z10) {
        this.f12764j.e(rectF, matrix, z10);
    }

    /* JADX WARNING: Removed duplicated region for block: B:3:0x0005 A[LOOP:0: B:3:0x0005->B:6:0x000f, LOOP_START] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void f(java.util.ListIterator<n4.c> r9) {
        /*
            r8 = this;
            n4.d r0 = r8.f12764j
            if (r0 == 0) goto L_0x0005
            return
        L_0x0005:
            boolean r0 = r9.hasPrevious()
            if (r0 == 0) goto L_0x0012
            java.lang.Object r0 = r9.previous()
            if (r0 == r8) goto L_0x0012
            goto L_0x0005
        L_0x0012:
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
        L_0x0017:
            boolean r0 = r9.hasPrevious()
            if (r0 == 0) goto L_0x002a
            java.lang.Object r0 = r9.previous()
            n4.c r0 = (n4.c) r0
            r6.add(r0)
            r9.remove()
            goto L_0x0017
        L_0x002a:
            java.util.Collections.reverse(r6)
            n4.d r9 = new n4.d
            l4.j0 r2 = r8.f12757c
            t4.b r3 = r8.f12758d
            boolean r5 = r8.f12760f
            r7 = 0
            java.lang.String r4 = "Repeater"
            r1 = r9
            r1.<init>(r2, r3, r4, r5, r6, r7)
            r8.f12764j = r9
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: n4.p.f(java.util.ListIterator):void");
    }

    public void g(Canvas canvas, Matrix matrix, int i10) {
        float floatValue = this.f12761g.h().floatValue();
        float floatValue2 = this.f12762h.h().floatValue();
        float floatValue3 = this.f12763i.i().h().floatValue() / 100.0f;
        float floatValue4 = this.f12763i.e().h().floatValue() / 100.0f;
        for (int i11 = ((int) floatValue) - 1; i11 >= 0; i11--) {
            this.f12755a.set(matrix);
            float f10 = (float) i11;
            this.f12755a.preConcat(this.f12763i.g(f10 + floatValue2));
            this.f12764j.g(canvas, this.f12755a, (int) (((float) i10) * k.i(floatValue3, floatValue4, f10 / floatValue)));
        }
    }

    public String getName() {
        return this.f12759e;
    }

    public Path getPath() {
        Path path = this.f12764j.getPath();
        this.f12756b.reset();
        float floatValue = this.f12761g.h().floatValue();
        float floatValue2 = this.f12762h.h().floatValue();
        for (int i10 = ((int) floatValue) - 1; i10 >= 0; i10--) {
            this.f12755a.set(this.f12763i.g(((float) i10) + floatValue2));
            this.f12756b.addPath(path, this.f12755a);
        }
        return this.f12756b;
    }
}
