package t4;

import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.os.Build;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import l4.j0;
import l4.k;
import n4.c;
import n4.e;
import o4.a;
import o4.d;
import o4.h;
import o4.p;
import q4.f;
import s4.h;
import s4.n;
import t4.e;
import v4.j;
import x4.l;

public abstract class b implements e, a.b, f {
    @Nullable
    private Paint A;
    float B;
    @Nullable
    BlurMaskFilter C;

    /* renamed from: a  reason: collision with root package name */
    private final Path f15021a = new Path();

    /* renamed from: b  reason: collision with root package name */
    private final Matrix f15022b = new Matrix();

    /* renamed from: c  reason: collision with root package name */
    private final Matrix f15023c = new Matrix();

    /* renamed from: d  reason: collision with root package name */
    private final Paint f15024d = new m4.a(1);

    /* renamed from: e  reason: collision with root package name */
    private final Paint f15025e = new m4.a(1, PorterDuff.Mode.DST_IN);

    /* renamed from: f  reason: collision with root package name */
    private final Paint f15026f = new m4.a(1, PorterDuff.Mode.DST_OUT);

    /* renamed from: g  reason: collision with root package name */
    private final Paint f15027g;

    /* renamed from: h  reason: collision with root package name */
    private final Paint f15028h;

    /* renamed from: i  reason: collision with root package name */
    private final RectF f15029i;

    /* renamed from: j  reason: collision with root package name */
    private final RectF f15030j;

    /* renamed from: k  reason: collision with root package name */
    private final RectF f15031k;

    /* renamed from: l  reason: collision with root package name */
    private final RectF f15032l;

    /* renamed from: m  reason: collision with root package name */
    private final RectF f15033m;

    /* renamed from: n  reason: collision with root package name */
    private final String f15034n;

    /* renamed from: o  reason: collision with root package name */
    final Matrix f15035o;

    /* renamed from: p  reason: collision with root package name */
    final j0 f15036p;

    /* renamed from: q  reason: collision with root package name */
    final e f15037q;
    @Nullable

    /* renamed from: r  reason: collision with root package name */
    private h f15038r;
    @Nullable

    /* renamed from: s  reason: collision with root package name */
    private d f15039s;
    @Nullable

    /* renamed from: t  reason: collision with root package name */
    private b f15040t;
    @Nullable

    /* renamed from: u  reason: collision with root package name */
    private b f15041u;

    /* renamed from: v  reason: collision with root package name */
    private List<b> f15042v;

    /* renamed from: w  reason: collision with root package name */
    private final List<o4.a<?, ?>> f15043w;

    /* renamed from: x  reason: collision with root package name */
    final p f15044x;

    /* renamed from: y  reason: collision with root package name */
    private boolean f15045y;

    /* renamed from: z  reason: collision with root package name */
    private boolean f15046z;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f15047a;

        /* renamed from: b  reason: collision with root package name */
        static final /* synthetic */ int[] f15048b;

        /* JADX WARNING: Can't wrap try/catch for region: R(23:0|(2:1|2)|3|(2:5|6)|7|9|10|11|(2:13|14)|15|17|18|19|20|21|22|23|24|25|26|27|28|(3:29|30|32)) */
        /* JADX WARNING: Can't wrap try/catch for region: R(27:0|1|2|3|(2:5|6)|7|9|10|11|13|14|15|17|18|19|20|21|22|23|24|25|26|27|28|29|30|32) */
        /* JADX WARNING: Can't wrap try/catch for region: R(28:0|1|2|3|5|6|7|9|10|11|13|14|15|17|18|19|20|21|22|23|24|25|26|27|28|29|30|32) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:19:0x0044 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:21:0x004e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:23:0x0058 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:25:0x0062 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:27:0x006d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:29:0x0078 */
        static {
            /*
                s4.h$a[] r0 = s4.h.a.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f15048b = r0
                r1 = 1
                s4.h$a r2 = s4.h.a.MASK_MODE_NONE     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r0[r2] = r1     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                r0 = 2
                int[] r2 = f15048b     // Catch:{ NoSuchFieldError -> 0x001d }
                s4.h$a r3 = s4.h.a.MASK_MODE_SUBTRACT     // Catch:{ NoSuchFieldError -> 0x001d }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2[r3] = r0     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                r2 = 3
                int[] r3 = f15048b     // Catch:{ NoSuchFieldError -> 0x0028 }
                s4.h$a r4 = s4.h.a.MASK_MODE_INTERSECT     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r3[r4] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                r3 = 4
                int[] r4 = f15048b     // Catch:{ NoSuchFieldError -> 0x0033 }
                s4.h$a r5 = s4.h.a.MASK_MODE_ADD     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r4[r5] = r3     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                t4.e$a[] r4 = t4.e.a.values()
                int r4 = r4.length
                int[] r4 = new int[r4]
                f15047a = r4
                t4.e$a r5 = t4.e.a.SHAPE     // Catch:{ NoSuchFieldError -> 0x0044 }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x0044 }
                r4[r5] = r1     // Catch:{ NoSuchFieldError -> 0x0044 }
            L_0x0044:
                int[] r1 = f15047a     // Catch:{ NoSuchFieldError -> 0x004e }
                t4.e$a r4 = t4.e.a.PRE_COMP     // Catch:{ NoSuchFieldError -> 0x004e }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x004e }
                r1[r4] = r0     // Catch:{ NoSuchFieldError -> 0x004e }
            L_0x004e:
                int[] r0 = f15047a     // Catch:{ NoSuchFieldError -> 0x0058 }
                t4.e$a r1 = t4.e.a.SOLID     // Catch:{ NoSuchFieldError -> 0x0058 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0058 }
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0058 }
            L_0x0058:
                int[] r0 = f15047a     // Catch:{ NoSuchFieldError -> 0x0062 }
                t4.e$a r1 = t4.e.a.IMAGE     // Catch:{ NoSuchFieldError -> 0x0062 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0062 }
                r0[r1] = r3     // Catch:{ NoSuchFieldError -> 0x0062 }
            L_0x0062:
                int[] r0 = f15047a     // Catch:{ NoSuchFieldError -> 0x006d }
                t4.e$a r1 = t4.e.a.NULL     // Catch:{ NoSuchFieldError -> 0x006d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x006d }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x006d }
            L_0x006d:
                int[] r0 = f15047a     // Catch:{ NoSuchFieldError -> 0x0078 }
                t4.e$a r1 = t4.e.a.TEXT     // Catch:{ NoSuchFieldError -> 0x0078 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0078 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0078 }
            L_0x0078:
                int[] r0 = f15047a     // Catch:{ NoSuchFieldError -> 0x0083 }
                t4.e$a r1 = t4.e.a.UNKNOWN     // Catch:{ NoSuchFieldError -> 0x0083 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0083 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0083 }
            L_0x0083:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: t4.b.a.<clinit>():void");
        }
    }

    b(j0 j0Var, e eVar) {
        m4.a aVar = new m4.a(1);
        this.f15027g = aVar;
        this.f15028h = new m4.a(PorterDuff.Mode.CLEAR);
        this.f15029i = new RectF();
        this.f15030j = new RectF();
        this.f15031k = new RectF();
        this.f15032l = new RectF();
        this.f15033m = new RectF();
        this.f15035o = new Matrix();
        this.f15043w = new ArrayList();
        this.f15045y = true;
        this.B = 0.0f;
        this.f15036p = j0Var;
        this.f15037q = eVar;
        this.f15034n = eVar.i() + "#draw";
        if (eVar.h() == e.b.INVERT) {
            aVar.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        } else {
            aVar.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        }
        p b10 = eVar.w().b();
        this.f15044x = b10;
        b10.b(this);
        if (eVar.g() != null && !eVar.g().isEmpty()) {
            h hVar = new h(eVar.g());
            this.f15038r = hVar;
            for (o4.a<n, Path> a10 : hVar.a()) {
                a10.a(this);
            }
            for (o4.a next : this.f15038r.c()) {
                i(next);
                next.a(this);
            }
        }
        N();
    }

    private void B(RectF rectF, Matrix matrix) {
        this.f15031k.set(0.0f, 0.0f, 0.0f, 0.0f);
        if (z()) {
            int size = this.f15038r.b().size();
            for (int i10 = 0; i10 < size; i10++) {
                s4.h hVar = this.f15038r.b().get(i10);
                Path path = (Path) this.f15038r.a().get(i10).h();
                if (path != null) {
                    this.f15021a.set(path);
                    this.f15021a.transform(matrix);
                    int i11 = a.f15048b[hVar.a().ordinal()];
                    if (i11 != 1 && i11 != 2) {
                        if ((i11 != 3 && i11 != 4) || !hVar.d()) {
                            this.f15021a.computeBounds(this.f15033m, false);
                            if (i10 == 0) {
                                this.f15031k.set(this.f15033m);
                            } else {
                                RectF rectF2 = this.f15031k;
                                rectF2.set(Math.min(rectF2.left, this.f15033m.left), Math.min(this.f15031k.top, this.f15033m.top), Math.max(this.f15031k.right, this.f15033m.right), Math.max(this.f15031k.bottom, this.f15033m.bottom));
                            }
                        } else {
                            return;
                        }
                    } else {
                        return;
                    }
                }
            }
            if (!rectF.intersect(this.f15031k)) {
                rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
            }
        }
    }

    private void C(RectF rectF, Matrix matrix) {
        if (A() && this.f15037q.h() != e.b.INVERT) {
            this.f15032l.set(0.0f, 0.0f, 0.0f, 0.0f);
            this.f15040t.e(this.f15032l, matrix, true);
            if (!rectF.intersect(this.f15032l)) {
                rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
            }
        }
    }

    private void D() {
        this.f15036p.invalidateSelf();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E() {
        M(this.f15039s.p() == 1.0f);
    }

    private void F(float f10) {
        this.f15036p.I().n().a(this.f15037q.i(), f10);
    }

    private void M(boolean z10) {
        if (z10 != this.f15045y) {
            this.f15045y = z10;
            D();
        }
    }

    private void N() {
        boolean z10 = true;
        if (!this.f15037q.e().isEmpty()) {
            d dVar = new d(this.f15037q.e());
            this.f15039s = dVar;
            dVar.l();
            this.f15039s.a(new a(this));
            if (((Float) this.f15039s.h()).floatValue() != 1.0f) {
                z10 = false;
            }
            M(z10);
            i(this.f15039s);
            return;
        }
        M(true);
    }

    private void j(Canvas canvas, Matrix matrix, o4.a<n, Path> aVar, o4.a<Integer, Integer> aVar2) {
        this.f15021a.set(aVar.h());
        this.f15021a.transform(matrix);
        this.f15024d.setAlpha((int) (((float) aVar2.h().intValue()) * 2.55f));
        canvas.drawPath(this.f15021a, this.f15024d);
    }

    private void k(Canvas canvas, Matrix matrix, o4.a<n, Path> aVar, o4.a<Integer, Integer> aVar2) {
        l.m(canvas, this.f15029i, this.f15025e);
        this.f15021a.set(aVar.h());
        this.f15021a.transform(matrix);
        this.f15024d.setAlpha((int) (((float) aVar2.h().intValue()) * 2.55f));
        canvas.drawPath(this.f15021a, this.f15024d);
        canvas.restore();
    }

    private void l(Canvas canvas, Matrix matrix, o4.a<n, Path> aVar, o4.a<Integer, Integer> aVar2) {
        l.m(canvas, this.f15029i, this.f15024d);
        canvas.drawRect(this.f15029i, this.f15024d);
        this.f15021a.set(aVar.h());
        this.f15021a.transform(matrix);
        this.f15024d.setAlpha((int) (((float) aVar2.h().intValue()) * 2.55f));
        canvas.drawPath(this.f15021a, this.f15026f);
        canvas.restore();
    }

    private void m(Canvas canvas, Matrix matrix, o4.a<n, Path> aVar, o4.a<Integer, Integer> aVar2) {
        l.m(canvas, this.f15029i, this.f15025e);
        canvas.drawRect(this.f15029i, this.f15024d);
        this.f15026f.setAlpha((int) (((float) aVar2.h().intValue()) * 2.55f));
        this.f15021a.set(aVar.h());
        this.f15021a.transform(matrix);
        canvas.drawPath(this.f15021a, this.f15026f);
        canvas.restore();
    }

    private void n(Canvas canvas, Matrix matrix, o4.a<n, Path> aVar, o4.a<Integer, Integer> aVar2) {
        l.m(canvas, this.f15029i, this.f15026f);
        canvas.drawRect(this.f15029i, this.f15024d);
        this.f15026f.setAlpha((int) (((float) aVar2.h().intValue()) * 2.55f));
        this.f15021a.set(aVar.h());
        this.f15021a.transform(matrix);
        canvas.drawPath(this.f15021a, this.f15026f);
        canvas.restore();
    }

    private void o(Canvas canvas, Matrix matrix) {
        l4.e.b("Layer#saveLayer");
        l.n(canvas, this.f15029i, this.f15025e, 19);
        if (Build.VERSION.SDK_INT < 28) {
            s(canvas);
        }
        l4.e.c("Layer#saveLayer");
        for (int i10 = 0; i10 < this.f15038r.b().size(); i10++) {
            s4.h hVar = this.f15038r.b().get(i10);
            o4.a aVar = this.f15038r.a().get(i10);
            o4.a aVar2 = this.f15038r.c().get(i10);
            int i11 = a.f15048b[hVar.a().ordinal()];
            if (i11 != 1) {
                if (i11 == 2) {
                    if (i10 == 0) {
                        this.f15024d.setColor(-16777216);
                        this.f15024d.setAlpha(255);
                        canvas.drawRect(this.f15029i, this.f15024d);
                    }
                    if (hVar.d()) {
                        n(canvas, matrix, aVar, aVar2);
                    } else {
                        p(canvas, matrix, aVar);
                    }
                } else if (i11 != 3) {
                    if (i11 == 4) {
                        if (hVar.d()) {
                            l(canvas, matrix, aVar, aVar2);
                        } else {
                            j(canvas, matrix, aVar, aVar2);
                        }
                    }
                } else if (hVar.d()) {
                    m(canvas, matrix, aVar, aVar2);
                } else {
                    k(canvas, matrix, aVar, aVar2);
                }
            } else if (q()) {
                this.f15024d.setAlpha(255);
                canvas.drawRect(this.f15029i, this.f15024d);
            }
        }
        l4.e.b("Layer#restoreLayer");
        canvas.restore();
        l4.e.c("Layer#restoreLayer");
    }

    private void p(Canvas canvas, Matrix matrix, o4.a<n, Path> aVar) {
        this.f15021a.set(aVar.h());
        this.f15021a.transform(matrix);
        canvas.drawPath(this.f15021a, this.f15026f);
    }

    private boolean q() {
        if (this.f15038r.a().isEmpty()) {
            return false;
        }
        for (int i10 = 0; i10 < this.f15038r.b().size(); i10++) {
            if (this.f15038r.b().get(i10).a() != h.a.MASK_MODE_NONE) {
                return false;
            }
        }
        return true;
    }

    private void r() {
        if (this.f15042v == null) {
            if (this.f15041u == null) {
                this.f15042v = Collections.emptyList();
                return;
            }
            this.f15042v = new ArrayList();
            for (b bVar = this.f15041u; bVar != null; bVar = bVar.f15041u) {
                this.f15042v.add(bVar);
            }
        }
    }

    private void s(Canvas canvas) {
        l4.e.b("Layer#clearLayer");
        RectF rectF = this.f15029i;
        canvas.drawRect(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f, this.f15028h);
        l4.e.c("Layer#clearLayer");
    }

    @Nullable
    static b u(c cVar, e eVar, j0 j0Var, k kVar) {
        switch (a.f15047a[eVar.f().ordinal()]) {
            case 1:
                return new g(j0Var, eVar, cVar, kVar);
            case 2:
                return new c(j0Var, eVar, kVar.o(eVar.m()), kVar);
            case 3:
                return new h(j0Var, eVar);
            case 4:
                return new d(j0Var, eVar);
            case 5:
                return new f(j0Var, eVar);
            case 6:
                return new i(j0Var, eVar);
            default:
                x4.f.c("Unknown layer type " + eVar.f());
                return null;
        }
    }

    /* access modifiers changed from: package-private */
    public boolean A() {
        return this.f15040t != null;
    }

    public void G(o4.a<?, ?> aVar) {
        this.f15043w.remove(aVar);
    }

    /* access modifiers changed from: package-private */
    public void H(q4.e eVar, int i10, List<q4.e> list, q4.e eVar2) {
    }

    /* access modifiers changed from: package-private */
    public void I(@Nullable b bVar) {
        this.f15040t = bVar;
    }

    /* access modifiers changed from: package-private */
    public void J(boolean z10) {
        if (z10 && this.A == null) {
            this.A = new m4.a();
        }
        this.f15046z = z10;
    }

    /* access modifiers changed from: package-private */
    public void K(@Nullable b bVar) {
        this.f15041u = bVar;
    }

    /* access modifiers changed from: package-private */
    public void L(float f10) {
        l4.e.b("BaseLayer#setProgress");
        l4.e.b("BaseLayer#setProgress.transform");
        this.f15044x.j(f10);
        l4.e.c("BaseLayer#setProgress.transform");
        if (this.f15038r != null) {
            l4.e.b("BaseLayer#setProgress.mask");
            for (int i10 = 0; i10 < this.f15038r.a().size(); i10++) {
                this.f15038r.a().get(i10).m(f10);
            }
            l4.e.c("BaseLayer#setProgress.mask");
        }
        if (this.f15039s != null) {
            l4.e.b("BaseLayer#setProgress.inout");
            this.f15039s.m(f10);
            l4.e.c("BaseLayer#setProgress.inout");
        }
        if (this.f15040t != null) {
            l4.e.b("BaseLayer#setProgress.matte");
            this.f15040t.L(f10);
            l4.e.c("BaseLayer#setProgress.matte");
        }
        l4.e.b("BaseLayer#setProgress.animations." + this.f15043w.size());
        for (int i11 = 0; i11 < this.f15043w.size(); i11++) {
            this.f15043w.get(i11).m(f10);
        }
        l4.e.c("BaseLayer#setProgress.animations." + this.f15043w.size());
        l4.e.c("BaseLayer#setProgress");
    }

    public void a() {
        D();
    }

    public void b(List<c> list, List<c> list2) {
    }

    public void c(q4.e eVar, int i10, List<q4.e> list, q4.e eVar2) {
        b bVar = this.f15040t;
        if (bVar != null) {
            q4.e a10 = eVar2.a(bVar.getName());
            if (eVar.c(this.f15040t.getName(), i10)) {
                list.add(a10.i(this.f15040t));
            }
            if (eVar.h(getName(), i10)) {
                this.f15040t.H(eVar, eVar.e(this.f15040t.getName(), i10) + i10, list, a10);
            }
        }
        if (eVar.g(getName(), i10)) {
            if (!"__container".equals(getName())) {
                eVar2 = eVar2.a(getName());
                if (eVar.c(getName(), i10)) {
                    list.add(eVar2.i(this));
                }
            }
            if (eVar.h(getName(), i10)) {
                H(eVar, i10 + eVar.e(getName(), i10), list, eVar2);
            }
        }
    }

    public <T> void d(T t10, @Nullable y4.c<T> cVar) {
        this.f15044x.c(t10, cVar);
    }

    public void e(RectF rectF, Matrix matrix, boolean z10) {
        this.f15029i.set(0.0f, 0.0f, 0.0f, 0.0f);
        r();
        this.f15035o.set(matrix);
        if (z10) {
            List<b> list = this.f15042v;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    this.f15035o.preConcat(this.f15042v.get(size).f15044x.f());
                }
            } else {
                b bVar = this.f15041u;
                if (bVar != null) {
                    this.f15035o.preConcat(bVar.f15044x.f());
                }
            }
        }
        this.f15035o.preConcat(this.f15044x.f());
    }

    public void g(Canvas canvas, Matrix matrix, int i10) {
        Paint paint;
        Integer h10;
        l4.e.b(this.f15034n);
        if (!this.f15045y || this.f15037q.x()) {
            l4.e.c(this.f15034n);
            return;
        }
        r();
        l4.e.b("Layer#parentMatrix");
        this.f15022b.reset();
        this.f15022b.set(matrix);
        for (int size = this.f15042v.size() - 1; size >= 0; size--) {
            this.f15022b.preConcat(this.f15042v.get(size).f15044x.f());
        }
        l4.e.c("Layer#parentMatrix");
        int i11 = 100;
        o4.a<?, Integer> h11 = this.f15044x.h();
        if (!(h11 == null || (h10 = h11.h()) == null)) {
            i11 = h10.intValue();
        }
        int i12 = (int) ((((((float) i10) / 255.0f) * ((float) i11)) / 100.0f) * 255.0f);
        if (A() || z()) {
            l4.e.b("Layer#computeBounds");
            e(this.f15029i, this.f15022b, false);
            C(this.f15029i, matrix);
            this.f15022b.preConcat(this.f15044x.f());
            B(this.f15029i, this.f15022b);
            this.f15030j.set(0.0f, 0.0f, (float) canvas.getWidth(), (float) canvas.getHeight());
            canvas.getMatrix(this.f15023c);
            if (!this.f15023c.isIdentity()) {
                Matrix matrix2 = this.f15023c;
                matrix2.invert(matrix2);
                this.f15023c.mapRect(this.f15030j);
            }
            if (!this.f15029i.intersect(this.f15030j)) {
                this.f15029i.set(0.0f, 0.0f, 0.0f, 0.0f);
            }
            l4.e.c("Layer#computeBounds");
            if (this.f15029i.width() >= 1.0f && this.f15029i.height() >= 1.0f) {
                l4.e.b("Layer#saveLayer");
                this.f15024d.setAlpha(255);
                l.m(canvas, this.f15029i, this.f15024d);
                l4.e.c("Layer#saveLayer");
                s(canvas);
                l4.e.b("Layer#drawLayer");
                t(canvas, this.f15022b, i12);
                l4.e.c("Layer#drawLayer");
                if (z()) {
                    o(canvas, this.f15022b);
                }
                if (A()) {
                    l4.e.b("Layer#drawMatte");
                    l4.e.b("Layer#saveLayer");
                    l.n(canvas, this.f15029i, this.f15027g, 19);
                    l4.e.c("Layer#saveLayer");
                    s(canvas);
                    this.f15040t.g(canvas, matrix, i12);
                    l4.e.b("Layer#restoreLayer");
                    canvas.restore();
                    l4.e.c("Layer#restoreLayer");
                    l4.e.c("Layer#drawMatte");
                }
                l4.e.b("Layer#restoreLayer");
                canvas.restore();
                l4.e.c("Layer#restoreLayer");
            }
            if (this.f15046z && (paint = this.A) != null) {
                paint.setStyle(Paint.Style.STROKE);
                this.A.setColor(-251901);
                this.A.setStrokeWidth(4.0f);
                canvas.drawRect(this.f15029i, this.A);
                this.A.setStyle(Paint.Style.FILL);
                this.A.setColor(1357638635);
                canvas.drawRect(this.f15029i, this.A);
            }
            F(l4.e.c(this.f15034n));
            return;
        }
        this.f15022b.preConcat(this.f15044x.f());
        l4.e.b("Layer#drawLayer");
        t(canvas, this.f15022b, i12);
        l4.e.c("Layer#drawLayer");
        F(l4.e.c(this.f15034n));
    }

    public String getName() {
        return this.f15037q.i();
    }

    public void i(@Nullable o4.a<?, ?> aVar) {
        if (aVar != null) {
            this.f15043w.add(aVar);
        }
    }

    /* access modifiers changed from: package-private */
    public abstract void t(Canvas canvas, Matrix matrix, int i10);

    @Nullable
    public s4.a v() {
        return this.f15037q.a();
    }

    public BlurMaskFilter w(float f10) {
        if (this.B == f10) {
            return this.C;
        }
        BlurMaskFilter blurMaskFilter = new BlurMaskFilter(f10 / 2.0f, BlurMaskFilter.Blur.NORMAL);
        this.C = blurMaskFilter;
        this.B = f10;
        return blurMaskFilter;
    }

    @Nullable
    public j x() {
        return this.f15037q.c();
    }

    /* access modifiers changed from: package-private */
    public e y() {
        return this.f15037q;
    }

    /* access modifiers changed from: package-private */
    public boolean z() {
        o4.h hVar = this.f15038r;
        return hVar != null && !hVar.a().isEmpty();
    }
}
