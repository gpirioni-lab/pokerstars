package l4;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.Semaphore;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import q4.e;
import q4.h;
import t4.c;
import v4.v;
import x4.f;
import x4.g;
import x4.i;
import x4.k;

public class j0 extends Drawable implements Drawable.Callback, Animatable {
    private static final Executor S = new ThreadPoolExecutor(0, 2, 35, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), new g());
    private Rect A;
    private RectF B;
    private Paint C;
    private Rect D;
    private Rect E;
    private RectF F;
    private RectF G;
    private Matrix H;
    private Matrix I;
    private a K = a.AUTOMATIC;
    private final ValueAnimator.AnimatorUpdateListener L;
    private final Semaphore O;
    private final Runnable P;
    private float Q;
    private boolean R;

    /* renamed from: a  reason: collision with root package name */
    private k f11974a;

    /* renamed from: b  reason: collision with root package name */
    private final i f11975b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f11976c = true;

    /* renamed from: d  reason: collision with root package name */
    private boolean f11977d = false;

    /* renamed from: e  reason: collision with root package name */
    private boolean f11978e = false;

    /* renamed from: f  reason: collision with root package name */
    private b f11979f = b.NONE;

    /* renamed from: g  reason: collision with root package name */
    private final ArrayList<a> f11980g = new ArrayList<>();
    @Nullable

    /* renamed from: h  reason: collision with root package name */
    private p4.b f11981h;
    @Nullable

    /* renamed from: i  reason: collision with root package name */
    private String f11982i;
    @Nullable

    /* renamed from: j  reason: collision with root package name */
    private c f11983j;
    @Nullable

    /* renamed from: k  reason: collision with root package name */
    private p4.a f11984k;
    @Nullable

    /* renamed from: l  reason: collision with root package name */
    private Map<String, Typeface> f11985l;
    @Nullable

    /* renamed from: m  reason: collision with root package name */
    String f11986m;

    /* renamed from: n  reason: collision with root package name */
    private boolean f11987n;

    /* renamed from: o  reason: collision with root package name */
    private boolean f11988o = false;

    /* renamed from: p  reason: collision with root package name */
    private boolean f11989p = true;
    @Nullable

    /* renamed from: q  reason: collision with root package name */
    private c f11990q;

    /* renamed from: r  reason: collision with root package name */
    private int f11991r = 255;

    /* renamed from: s  reason: collision with root package name */
    private boolean f11992s;

    /* renamed from: t  reason: collision with root package name */
    private boolean f11993t;

    /* renamed from: u  reason: collision with root package name */
    private boolean f11994u;

    /* renamed from: v  reason: collision with root package name */
    private w0 f11995v = w0.AUTOMATIC;

    /* renamed from: w  reason: collision with root package name */
    private boolean f11996w = false;

    /* renamed from: x  reason: collision with root package name */
    private final Matrix f11997x = new Matrix();

    /* renamed from: y  reason: collision with root package name */
    private Bitmap f11998y;

    /* renamed from: z  reason: collision with root package name */
    private Canvas f11999z;

    private interface a {
        void a(k kVar);
    }

    private enum b {
        NONE,
        PLAY,
        RESUME
    }

    public j0() {
        i iVar = new i();
        this.f11975b = iVar;
        u uVar = new u(this);
        this.L = uVar;
        this.O = new Semaphore(1);
        this.P = new a0(this);
        this.Q = -3.4028235E38f;
        this.R = false;
        iVar.addUpdateListener(uVar);
    }

    private void C(int i10, int i11) {
        Bitmap bitmap = this.f11998y;
        if (bitmap == null || bitmap.getWidth() < i10 || this.f11998y.getHeight() < i11) {
            Bitmap createBitmap = Bitmap.createBitmap(i10, i11, Bitmap.Config.ARGB_8888);
            this.f11998y = createBitmap;
            this.f11999z.setBitmap(createBitmap);
            this.R = true;
        } else if (this.f11998y.getWidth() > i10 || this.f11998y.getHeight() > i11) {
            Bitmap createBitmap2 = Bitmap.createBitmap(this.f11998y, 0, 0, i10, i11);
            this.f11998y = createBitmap2;
            this.f11999z.setBitmap(createBitmap2);
            this.R = true;
        }
    }

    private void D() {
        if (this.f11999z == null) {
            this.f11999z = new Canvas();
            this.G = new RectF();
            this.H = new Matrix();
            this.I = new Matrix();
            this.A = new Rect();
            this.B = new RectF();
            this.C = new m4.a();
            this.D = new Rect();
            this.E = new Rect();
            this.F = new RectF();
        }
    }

    @Nullable
    private Context J() {
        Drawable.Callback callback = getCallback();
        if (callback != null && (callback instanceof View)) {
            return ((View) callback).getContext();
        }
        return null;
    }

    private p4.a K() {
        if (getCallback() == null) {
            return null;
        }
        if (this.f11984k == null) {
            p4.a aVar = new p4.a(getCallback(), (b) null);
            this.f11984k = aVar;
            String str = this.f11986m;
            if (str != null) {
                aVar.c(str);
            }
        }
        return this.f11984k;
    }

    private p4.b M() {
        p4.b bVar = this.f11981h;
        if (bVar != null && !bVar.b(J())) {
            this.f11981h = null;
        }
        if (this.f11981h == null) {
            this.f11981h = new p4.b(getCallback(), this.f11982i, this.f11983j, this.f11974a.j());
        }
        return this.f11981h;
    }

    private boolean a0() {
        Drawable.Callback callback = getCallback();
        if (!(callback instanceof View)) {
            return false;
        }
        ViewParent parent = ((View) callback).getParent();
        if (parent instanceof ViewGroup) {
            return !((ViewGroup) parent).getClipChildren();
        }
        return false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void e0(e eVar, Object obj, y4.c cVar, k kVar) {
        q(eVar, obj, cVar);
    }

    private boolean e1() {
        k kVar = this.f11974a;
        if (kVar == null) {
            return false;
        }
        float f10 = this.Q;
        float l10 = this.f11975b.l();
        this.Q = l10;
        if (Math.abs(l10 - f10) * kVar.d() >= 50.0f) {
            return true;
        }
        return false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void f0(ValueAnimator valueAnimator) {
        if (F()) {
            invalidateSelf();
            return;
        }
        c cVar = this.f11990q;
        if (cVar != null) {
            cVar.L(this.f11975b.l());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g0() {
        c cVar = this.f11990q;
        if (cVar != null) {
            try {
                this.O.acquire();
                cVar.L(this.f11975b.l());
            } catch (InterruptedException unused) {
            } catch (Throwable th2) {
                this.O.release();
                throw th2;
            }
            this.O.release();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h0(k kVar) {
        u0();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i0(k kVar) {
        x0();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j0(int i10, k kVar) {
        G0(i10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void k0(int i10, k kVar) {
        L0(i10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l0(String str, k kVar) {
        M0(str);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void m0(float f10, k kVar) {
        N0(f10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void n0(String str, k kVar) {
        P0(str);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void o0(int i10, int i11, k kVar) {
        O0(i10, i11);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p0(int i10, k kVar) {
        Q0(i10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void q0(String str, k kVar) {
        R0(str);
    }

    private boolean r() {
        return this.f11976c || this.f11977d;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r0(float f10, k kVar) {
        S0(f10);
    }

    private void s() {
        k kVar = this.f11974a;
        if (kVar != null) {
            c cVar = new c(this, v.a(kVar), kVar.k(), kVar);
            this.f11990q = cVar;
            if (this.f11993t) {
                cVar.J(true);
            }
            this.f11990q.P(this.f11989p);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s0(float f10, k kVar) {
        V0(f10);
    }

    private void v() {
        k kVar = this.f11974a;
        if (kVar != null) {
            this.f11996w = this.f11995v.useSoftwareRendering(Build.VERSION.SDK_INT, kVar.q(), kVar.m());
        }
    }

    private void v0(Canvas canvas, c cVar) {
        if (this.f11974a != null && cVar != null) {
            D();
            canvas.getMatrix(this.H);
            canvas.getClipBounds(this.A);
            w(this.A, this.B);
            this.H.mapRect(this.B);
            x(this.B, this.A);
            if (this.f11989p) {
                this.G.set(0.0f, 0.0f, (float) getIntrinsicWidth(), (float) getIntrinsicHeight());
            } else {
                cVar.e(this.G, (Matrix) null, false);
            }
            this.H.mapRect(this.G);
            Rect bounds = getBounds();
            float width = ((float) bounds.width()) / ((float) getIntrinsicWidth());
            float height = ((float) bounds.height()) / ((float) getIntrinsicHeight());
            y0(this.G, width, height);
            if (!a0()) {
                RectF rectF = this.G;
                Rect rect = this.A;
                rectF.intersect((float) rect.left, (float) rect.top, (float) rect.right, (float) rect.bottom);
            }
            int ceil = (int) Math.ceil((double) this.G.width());
            int ceil2 = (int) Math.ceil((double) this.G.height());
            if (ceil != 0 && ceil2 != 0) {
                C(ceil, ceil2);
                if (this.R) {
                    this.f11997x.set(this.H);
                    this.f11997x.preScale(width, height);
                    Matrix matrix = this.f11997x;
                    RectF rectF2 = this.G;
                    matrix.postTranslate(-rectF2.left, -rectF2.top);
                    this.f11998y.eraseColor(0);
                    cVar.g(this.f11999z, this.f11997x, this.f11991r);
                    this.H.invert(this.I);
                    this.I.mapRect(this.F, this.G);
                    x(this.F, this.E);
                }
                this.D.set(0, 0, ceil, ceil2);
                canvas.drawBitmap(this.f11998y, this.D, this.E, this.C);
            }
        }
    }

    private void w(Rect rect, RectF rectF) {
        rectF.set((float) rect.left, (float) rect.top, (float) rect.right, (float) rect.bottom);
    }

    private void x(RectF rectF, Rect rect) {
        rect.set((int) Math.floor((double) rectF.left), (int) Math.floor((double) rectF.top), (int) Math.ceil((double) rectF.right), (int) Math.ceil((double) rectF.bottom));
    }

    private void y(Canvas canvas) {
        c cVar = this.f11990q;
        k kVar = this.f11974a;
        if (cVar != null && kVar != null) {
            this.f11997x.reset();
            Rect bounds = getBounds();
            if (!bounds.isEmpty()) {
                this.f11997x.preScale(((float) bounds.width()) / ((float) kVar.b().width()), ((float) bounds.height()) / ((float) kVar.b().height()));
                this.f11997x.preTranslate((float) bounds.left, (float) bounds.top);
            }
            cVar.g(canvas, this.f11997x, this.f11991r);
        }
    }

    private void y0(RectF rectF, float f10, float f11) {
        rectF.set(rectF.left * f10, rectF.top * f11, rectF.right * f10, rectF.bottom * f11);
    }

    public boolean A() {
        return this.f11987n;
    }

    public void A0(a aVar) {
        this.K = aVar;
    }

    public void B() {
        this.f11980g.clear();
        this.f11975b.k();
        if (!isVisible()) {
            this.f11979f = b.NONE;
        }
    }

    public void B0(boolean z10) {
        if (z10 != this.f11989p) {
            this.f11989p = z10;
            c cVar = this.f11990q;
            if (cVar != null) {
                cVar.P(z10);
            }
            invalidateSelf();
        }
    }

    public boolean C0(k kVar) {
        if (this.f11974a == kVar) {
            return false;
        }
        this.R = true;
        u();
        this.f11974a = kVar;
        s();
        this.f11975b.z(kVar);
        V0(this.f11975b.getAnimatedFraction());
        Iterator it = new ArrayList(this.f11980g).iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            if (aVar != null) {
                aVar.a(kVar);
            }
            it.remove();
        }
        this.f11980g.clear();
        kVar.v(this.f11992s);
        v();
        Drawable.Callback callback = getCallback();
        if (callback instanceof ImageView) {
            ImageView imageView = (ImageView) callback;
            imageView.setImageDrawable((Drawable) null);
            imageView.setImageDrawable(this);
        }
        return true;
    }

    public void D0(String str) {
        this.f11986m = str;
        p4.a K2 = K();
        if (K2 != null) {
            K2.c(str);
        }
    }

    public a E() {
        return this.K;
    }

    public void E0(b bVar) {
        p4.a aVar = this.f11984k;
        if (aVar != null) {
            aVar.d(bVar);
        }
    }

    public boolean F() {
        return this.K == a.ENABLED;
    }

    public void F0(@Nullable Map<String, Typeface> map) {
        if (map != this.f11985l) {
            this.f11985l = map;
            invalidateSelf();
        }
    }

    @Nullable
    public Bitmap G(String str) {
        p4.b M = M();
        if (M != null) {
            return M.a(str);
        }
        return null;
    }

    public void G0(int i10) {
        if (this.f11974a == null) {
            this.f11980g.add(new x(this, i10));
        } else {
            this.f11975b.A((float) i10);
        }
    }

    public boolean H() {
        return this.f11989p;
    }

    public void H0(boolean z10) {
        this.f11977d = z10;
    }

    public k I() {
        return this.f11974a;
    }

    public void I0(c cVar) {
        this.f11983j = cVar;
        p4.b bVar = this.f11981h;
        if (bVar != null) {
            bVar.d(cVar);
        }
    }

    public void J0(@Nullable String str) {
        this.f11982i = str;
    }

    public void K0(boolean z10) {
        this.f11988o = z10;
    }

    public int L() {
        return (int) this.f11975b.m();
    }

    public void L0(int i10) {
        if (this.f11974a == null) {
            this.f11980g.add(new e0(this, i10));
        } else {
            this.f11975b.B(((float) i10) + 0.99f);
        }
    }

    public void M0(String str) {
        k kVar = this.f11974a;
        if (kVar == null) {
            this.f11980g.add(new g0(this, str));
            return;
        }
        h l10 = kVar.l(str);
        if (l10 != null) {
            L0((int) (l10.f13915b + l10.f13916c));
            return;
        }
        throw new IllegalArgumentException("Cannot find marker with name " + str + ".");
    }

    @Nullable
    public String N() {
        return this.f11982i;
    }

    public void N0(float f10) {
        k kVar = this.f11974a;
        if (kVar == null) {
            this.f11980g.add(new v(this, f10));
        } else {
            this.f11975b.B(k.i(kVar.p(), this.f11974a.f(), f10));
        }
    }

    @Nullable
    public k0 O(String str) {
        k kVar = this.f11974a;
        if (kVar == null) {
            return null;
        }
        return kVar.j().get(str);
    }

    public void O0(int i10, int i11) {
        if (this.f11974a == null) {
            this.f11980g.add(new y(this, i10, i11));
        } else {
            this.f11975b.C((float) i10, ((float) i11) + 0.99f);
        }
    }

    public boolean P() {
        return this.f11988o;
    }

    public void P0(String str) {
        k kVar = this.f11974a;
        if (kVar == null) {
            this.f11980g.add(new z(this, str));
            return;
        }
        h l10 = kVar.l(str);
        if (l10 != null) {
            int i10 = (int) l10.f13915b;
            O0(i10, ((int) l10.f13916c) + i10);
            return;
        }
        throw new IllegalArgumentException("Cannot find marker with name " + str + ".");
    }

    public float Q() {
        return this.f11975b.o();
    }

    public void Q0(int i10) {
        if (this.f11974a == null) {
            this.f11980g.add(new c0(this, i10));
        } else {
            this.f11975b.D(i10);
        }
    }

    public float R() {
        return this.f11975b.p();
    }

    public void R0(String str) {
        k kVar = this.f11974a;
        if (kVar == null) {
            this.f11980g.add(new h0(this, str));
            return;
        }
        h l10 = kVar.l(str);
        if (l10 != null) {
            Q0((int) l10.f13915b);
            return;
        }
        throw new IllegalArgumentException("Cannot find marker with name " + str + ".");
    }

    @Nullable
    public t0 S() {
        k kVar = this.f11974a;
        if (kVar != null) {
            return kVar.n();
        }
        return null;
    }

    public void S0(float f10) {
        k kVar = this.f11974a;
        if (kVar == null) {
            this.f11980g.add(new d0(this, f10));
        } else {
            Q0((int) k.i(kVar.p(), this.f11974a.f(), f10));
        }
    }

    public float T() {
        return this.f11975b.l();
    }

    public void T0(boolean z10) {
        if (this.f11993t != z10) {
            this.f11993t = z10;
            c cVar = this.f11990q;
            if (cVar != null) {
                cVar.J(z10);
            }
        }
    }

    public w0 U() {
        return this.f11996w ? w0.SOFTWARE : w0.HARDWARE;
    }

    public void U0(boolean z10) {
        this.f11992s = z10;
        k kVar = this.f11974a;
        if (kVar != null) {
            kVar.v(z10);
        }
    }

    public int V() {
        return this.f11975b.getRepeatCount();
    }

    public void V0(float f10) {
        if (this.f11974a == null) {
            this.f11980g.add(new b0(this, f10));
            return;
        }
        e.b("Drawable#setProgress");
        this.f11975b.A(this.f11974a.h(f10));
        e.c("Drawable#setProgress");
    }

    @SuppressLint({"WrongConstant"})
    public int W() {
        return this.f11975b.getRepeatMode();
    }

    public void W0(w0 w0Var) {
        this.f11995v = w0Var;
        v();
    }

    public float X() {
        return this.f11975b.q();
    }

    public void X0(int i10) {
        this.f11975b.setRepeatCount(i10);
    }

    @Nullable
    public y0 Y() {
        return null;
    }

    public void Y0(int i10) {
        this.f11975b.setRepeatMode(i10);
    }

    @Nullable
    public Typeface Z(q4.c cVar) {
        Map<String, Typeface> map = this.f11985l;
        if (map != null) {
            String a10 = cVar.a();
            if (map.containsKey(a10)) {
                return map.get(a10);
            }
            String b10 = cVar.b();
            if (map.containsKey(b10)) {
                return map.get(b10);
            }
            String str = cVar.a() + "-" + cVar.c();
            if (map.containsKey(str)) {
                return map.get(str);
            }
        }
        p4.a K2 = K();
        if (K2 != null) {
            return K2.b(cVar);
        }
        return null;
    }

    public void Z0(boolean z10) {
        this.f11978e = z10;
    }

    public void a1(float f10) {
        this.f11975b.E(f10);
    }

    public boolean b0() {
        i iVar = this.f11975b;
        if (iVar == null) {
            return false;
        }
        return iVar.isRunning();
    }

    public void b1(Boolean bool) {
        this.f11976c = bool.booleanValue();
    }

    /* access modifiers changed from: package-private */
    public boolean c0() {
        if (isVisible()) {
            return this.f11975b.isRunning();
        }
        b bVar = this.f11979f;
        if (bVar == b.PLAY || bVar == b.RESUME) {
            return true;
        }
        return false;
    }

    public void c1(y0 y0Var) {
    }

    public boolean d0() {
        return this.f11994u;
    }

    public void d1(boolean z10) {
        this.f11975b.F(z10);
    }

    public void draw(@NonNull Canvas canvas) {
        c cVar = this.f11990q;
        if (cVar != null) {
            boolean F2 = F();
            if (F2) {
                try {
                    this.O.acquire();
                } catch (InterruptedException unused) {
                    e.c("Drawable#draw");
                    if (F2) {
                        this.O.release();
                        if (cVar.O() == this.f11975b.l()) {
                            return;
                        }
                    } else {
                        return;
                    }
                } catch (Throwable th2) {
                    e.c("Drawable#draw");
                    if (F2) {
                        this.O.release();
                        if (cVar.O() != this.f11975b.l()) {
                            S.execute(this.P);
                        }
                    }
                    throw th2;
                }
            }
            e.b("Drawable#draw");
            if (F2 && e1()) {
                V0(this.f11975b.l());
            }
            if (this.f11978e) {
                try {
                    if (this.f11996w) {
                        v0(canvas, cVar);
                    } else {
                        y(canvas);
                    }
                } catch (Throwable th3) {
                    f.b("Lottie crashed in draw!", th3);
                }
            } else if (this.f11996w) {
                v0(canvas, cVar);
            } else {
                y(canvas);
            }
            this.R = false;
            e.c("Drawable#draw");
            if (F2) {
                this.O.release();
                if (cVar.O() == this.f11975b.l()) {
                    return;
                }
                S.execute(this.P);
            }
        }
    }

    public boolean f1() {
        return this.f11985l == null && this.f11974a.c().n() > 0;
    }

    public int getAlpha() {
        return this.f11991r;
    }

    public int getIntrinsicHeight() {
        k kVar = this.f11974a;
        if (kVar == null) {
            return -1;
        }
        return kVar.b().height();
    }

    public int getIntrinsicWidth() {
        k kVar = this.f11974a;
        if (kVar == null) {
            return -1;
        }
        return kVar.b().width();
    }

    public int getOpacity() {
        return -3;
    }

    public void invalidateDrawable(@NonNull Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    public void invalidateSelf() {
        if (!this.R) {
            this.R = true;
            Drawable.Callback callback = getCallback();
            if (callback != null) {
                callback.invalidateDrawable(this);
            }
        }
    }

    public boolean isRunning() {
        return b0();
    }

    public void p(Animator.AnimatorListener animatorListener) {
        this.f11975b.addListener(animatorListener);
    }

    public <T> void q(e eVar, T t10, @Nullable y4.c<T> cVar) {
        c cVar2 = this.f11990q;
        if (cVar2 == null) {
            this.f11980g.add(new i0(this, eVar, t10, cVar));
            return;
        }
        boolean z10 = true;
        if (eVar == e.f13909c) {
            cVar2.d(t10, cVar);
        } else if (eVar.d() != null) {
            eVar.d().d(t10, cVar);
        } else {
            List<e> w02 = w0(eVar);
            for (int i10 = 0; i10 < w02.size(); i10++) {
                w02.get(i10).d().d(t10, cVar);
            }
            z10 = true ^ w02.isEmpty();
        }
        if (z10) {
            invalidateSelf();
            if (t10 == o0.E) {
                V0(T());
            }
        }
    }

    public void scheduleDrawable(@NonNull Drawable drawable, @NonNull Runnable runnable, long j10) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.scheduleDrawable(this, runnable, j10);
        }
    }

    public void setAlpha(int i10) {
        this.f11991r = i10;
        invalidateSelf();
    }

    public void setColorFilter(@Nullable ColorFilter colorFilter) {
        f.c("Use addColorFilter instead.");
    }

    public boolean setVisible(boolean z10, boolean z11) {
        boolean z12 = !isVisible();
        boolean visible = super.setVisible(z10, z11);
        if (z10) {
            b bVar = this.f11979f;
            if (bVar == b.PLAY) {
                u0();
            } else if (bVar == b.RESUME) {
                x0();
            }
        } else if (this.f11975b.isRunning()) {
            t0();
            this.f11979f = b.RESUME;
        } else if (!z12) {
            this.f11979f = b.NONE;
        }
        return visible;
    }

    public void start() {
        Drawable.Callback callback = getCallback();
        if (!(callback instanceof View) || !((View) callback).isInEditMode()) {
            u0();
        }
    }

    public void stop() {
        B();
    }

    public void t() {
        this.f11980g.clear();
        this.f11975b.cancel();
        if (!isVisible()) {
            this.f11979f = b.NONE;
        }
    }

    public void t0() {
        this.f11980g.clear();
        this.f11975b.s();
        if (!isVisible()) {
            this.f11979f = b.NONE;
        }
    }

    public void u() {
        if (this.f11975b.isRunning()) {
            this.f11975b.cancel();
            if (!isVisible()) {
                this.f11979f = b.NONE;
            }
        }
        this.f11974a = null;
        this.f11990q = null;
        this.f11981h = null;
        this.Q = -3.4028235E38f;
        this.f11975b.j();
        invalidateSelf();
    }

    public void u0() {
        float f10;
        if (this.f11990q == null) {
            this.f11980g.add(new w(this));
            return;
        }
        v();
        if (r() || V() == 0) {
            if (isVisible()) {
                this.f11975b.t();
                this.f11979f = b.NONE;
            } else {
                this.f11979f = b.PLAY;
            }
        }
        if (!r()) {
            if (X() < 0.0f) {
                f10 = R();
            } else {
                f10 = Q();
            }
            G0((int) f10);
            this.f11975b.k();
            if (!isVisible()) {
                this.f11979f = b.NONE;
            }
        }
    }

    public void unscheduleDrawable(@NonNull Drawable drawable, @NonNull Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.unscheduleDrawable(this, runnable);
        }
    }

    public List<e> w0(e eVar) {
        if (this.f11990q == null) {
            f.c("Cannot resolve KeyPath. Composition is not set yet.");
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        this.f11990q.c(eVar, 0, arrayList, new e(new String[0]));
        return arrayList;
    }

    public void x0() {
        float f10;
        if (this.f11990q == null) {
            this.f11980g.add(new f0(this));
            return;
        }
        v();
        if (r() || V() == 0) {
            if (isVisible()) {
                this.f11975b.x();
                this.f11979f = b.NONE;
            } else {
                this.f11979f = b.RESUME;
            }
        }
        if (!r()) {
            if (X() < 0.0f) {
                f10 = R();
            } else {
                f10 = Q();
            }
            G0((int) f10);
            this.f11975b.k();
            if (!isVisible()) {
                this.f11979f = b.NONE;
            }
        }
    }

    public void z(boolean z10) {
        if (this.f11987n != z10) {
            this.f11987n = z10;
            if (this.f11974a != null) {
                s();
            }
        }
    }

    public void z0(boolean z10) {
        this.f11994u = z10;
    }
}
