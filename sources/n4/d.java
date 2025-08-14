package n4;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;
import l4.j0;
import l4.k;
import o4.a;
import o4.p;
import q4.e;
import q4.f;
import r4.l;
import s4.c;
import t4.b;

public class d implements e, m, a.b, f {

    /* renamed from: a  reason: collision with root package name */
    private final Paint f12659a;

    /* renamed from: b  reason: collision with root package name */
    private final RectF f12660b;

    /* renamed from: c  reason: collision with root package name */
    private final Matrix f12661c;

    /* renamed from: d  reason: collision with root package name */
    private final Path f12662d;

    /* renamed from: e  reason: collision with root package name */
    private final RectF f12663e;

    /* renamed from: f  reason: collision with root package name */
    private final String f12664f;

    /* renamed from: g  reason: collision with root package name */
    private final boolean f12665g;

    /* renamed from: h  reason: collision with root package name */
    private final List<c> f12666h;

    /* renamed from: i  reason: collision with root package name */
    private final j0 f12667i;
    @Nullable

    /* renamed from: j  reason: collision with root package name */
    private List<m> f12668j;
    @Nullable

    /* renamed from: k  reason: collision with root package name */
    private p f12669k;

    public d(j0 j0Var, b bVar, s4.p pVar, k kVar) {
        this(j0Var, bVar, pVar.c(), pVar.d(), f(j0Var, kVar, bVar, pVar.b()), i(pVar.b()));
    }

    private static List<c> f(j0 j0Var, k kVar, b bVar, List<c> list) {
        ArrayList arrayList = new ArrayList(list.size());
        for (int i10 = 0; i10 < list.size(); i10++) {
            c a10 = list.get(i10).a(j0Var, kVar, bVar);
            if (a10 != null) {
                arrayList.add(a10);
            }
        }
        return arrayList;
    }

    @Nullable
    static l i(List<c> list) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            c cVar = list.get(i10);
            if (cVar instanceof l) {
                return (l) cVar;
            }
        }
        return null;
    }

    private boolean m() {
        int i10 = 0;
        for (int i11 = 0; i11 < this.f12666h.size(); i11++) {
            if ((this.f12666h.get(i11) instanceof e) && (i10 = i10 + 1) >= 2) {
                return true;
            }
        }
        return false;
    }

    public void a() {
        this.f12667i.invalidateSelf();
    }

    public void b(List<c> list, List<c> list2) {
        ArrayList arrayList = new ArrayList(list.size() + this.f12666h.size());
        arrayList.addAll(list);
        for (int size = this.f12666h.size() - 1; size >= 0; size--) {
            c cVar = this.f12666h.get(size);
            cVar.b(arrayList, this.f12666h.subList(0, size));
            arrayList.add(cVar);
        }
    }

    public void c(e eVar, int i10, List<e> list, e eVar2) {
        if (eVar.g(getName(), i10) || "__container".equals(getName())) {
            if (!"__container".equals(getName())) {
                eVar2 = eVar2.a(getName());
                if (eVar.c(getName(), i10)) {
                    list.add(eVar2.i(this));
                }
            }
            if (eVar.h(getName(), i10)) {
                int e10 = i10 + eVar.e(getName(), i10);
                for (int i11 = 0; i11 < this.f12666h.size(); i11++) {
                    c cVar = this.f12666h.get(i11);
                    if (cVar instanceof f) {
                        ((f) cVar).c(eVar, e10, list, eVar2);
                    }
                }
            }
        }
    }

    public <T> void d(T t10, @Nullable y4.c<T> cVar) {
        p pVar = this.f12669k;
        if (pVar != null) {
            pVar.c(t10, cVar);
        }
    }

    public void e(RectF rectF, Matrix matrix, boolean z10) {
        this.f12661c.set(matrix);
        p pVar = this.f12669k;
        if (pVar != null) {
            this.f12661c.preConcat(pVar.f());
        }
        this.f12663e.set(0.0f, 0.0f, 0.0f, 0.0f);
        for (int size = this.f12666h.size() - 1; size >= 0; size--) {
            c cVar = this.f12666h.get(size);
            if (cVar instanceof e) {
                ((e) cVar).e(this.f12663e, this.f12661c, z10);
                rectF.union(this.f12663e);
            }
        }
    }

    public void g(Canvas canvas, Matrix matrix, int i10) {
        boolean z10;
        int i11;
        if (!this.f12665g) {
            this.f12661c.set(matrix);
            p pVar = this.f12669k;
            if (pVar != null) {
                this.f12661c.preConcat(pVar.f());
                if (this.f12669k.h() == null) {
                    i11 = 100;
                } else {
                    i11 = this.f12669k.h().h().intValue();
                }
                i10 = (int) ((((((float) i11) / 100.0f) * ((float) i10)) / 255.0f) * 255.0f);
            }
            if (!this.f12667i.d0() || !m() || i10 == 255) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (z10) {
                this.f12660b.set(0.0f, 0.0f, 0.0f, 0.0f);
                e(this.f12660b, this.f12661c, true);
                this.f12659a.setAlpha(i10);
                x4.l.m(canvas, this.f12660b, this.f12659a);
            }
            if (z10) {
                i10 = 255;
            }
            for (int size = this.f12666h.size() - 1; size >= 0; size--) {
                c cVar = this.f12666h.get(size);
                if (cVar instanceof e) {
                    ((e) cVar).g(canvas, this.f12661c, i10);
                }
            }
            if (z10) {
                canvas.restore();
            }
        }
    }

    public String getName() {
        return this.f12664f;
    }

    public Path getPath() {
        this.f12661c.reset();
        p pVar = this.f12669k;
        if (pVar != null) {
            this.f12661c.set(pVar.f());
        }
        this.f12662d.reset();
        if (this.f12665g) {
            return this.f12662d;
        }
        for (int size = this.f12666h.size() - 1; size >= 0; size--) {
            c cVar = this.f12666h.get(size);
            if (cVar instanceof m) {
                this.f12662d.addPath(((m) cVar).getPath(), this.f12661c);
            }
        }
        return this.f12662d;
    }

    public List<c> j() {
        return this.f12666h;
    }

    /* access modifiers changed from: package-private */
    public List<m> k() {
        if (this.f12668j == null) {
            this.f12668j = new ArrayList();
            for (int i10 = 0; i10 < this.f12666h.size(); i10++) {
                c cVar = this.f12666h.get(i10);
                if (cVar instanceof m) {
                    this.f12668j.add((m) cVar);
                }
            }
        }
        return this.f12668j;
    }

    /* access modifiers changed from: package-private */
    public Matrix l() {
        p pVar = this.f12669k;
        if (pVar != null) {
            return pVar.f();
        }
        this.f12661c.reset();
        return this.f12661c;
    }

    d(j0 j0Var, b bVar, String str, boolean z10, List<c> list, @Nullable l lVar) {
        this.f12659a = new m4.a();
        this.f12660b = new RectF();
        this.f12661c = new Matrix();
        this.f12662d = new Path();
        this.f12663e = new RectF();
        this.f12664f = str;
        this.f12667i = j0Var;
        this.f12665g = z10;
        this.f12666h = list;
        if (lVar != null) {
            p b10 = lVar.b();
            this.f12669k = b10;
            b10.a(bVar);
            this.f12669k.b(this);
        }
        ArrayList arrayList = new ArrayList();
        for (int size = list.size() - 1; size >= 0; size--) {
            c cVar = list.get(size);
            if (cVar instanceof j) {
                arrayList.add((j) cVar);
            }
        }
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            ((j) arrayList.get(size2)).f(list.listIterator(list.size()));
        }
    }
}
