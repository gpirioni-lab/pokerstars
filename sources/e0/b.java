package e0;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.SparseArray;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

public class b extends Drawable implements Drawable.Callback {

    /* renamed from: a  reason: collision with root package name */
    private d f11054a;

    /* renamed from: b  reason: collision with root package name */
    private Rect f11055b;

    /* renamed from: c  reason: collision with root package name */
    private Drawable f11056c;

    /* renamed from: d  reason: collision with root package name */
    private Drawable f11057d;

    /* renamed from: e  reason: collision with root package name */
    private int f11058e = 255;

    /* renamed from: f  reason: collision with root package name */
    private boolean f11059f;

    /* renamed from: g  reason: collision with root package name */
    private int f11060g = -1;

    /* renamed from: h  reason: collision with root package name */
    private boolean f11061h;

    /* renamed from: i  reason: collision with root package name */
    private Runnable f11062i;

    /* renamed from: j  reason: collision with root package name */
    private long f11063j;

    /* renamed from: k  reason: collision with root package name */
    private long f11064k;

    /* renamed from: l  reason: collision with root package name */
    private c f11065l;

    class a implements Runnable {
        a() {
        }

        public void run() {
            b.this.a(true);
            b.this.invalidateSelf();
        }
    }

    @RequiresApi
    /* renamed from: e0.b$b  reason: collision with other inner class name */
    private static class C0140b {
        public static boolean a(Drawable.ConstantState constantState) {
            return constantState.canApplyTheme();
        }

        public static void b(Drawable drawable, Outline outline) {
            drawable.getOutline(outline);
        }

        public static Resources c(Resources.Theme theme) {
            return theme.getResources();
        }
    }

    static class c implements Drawable.Callback {

        /* renamed from: a  reason: collision with root package name */
        private Drawable.Callback f11067a;

        c() {
        }

        public Drawable.Callback a() {
            Drawable.Callback callback = this.f11067a;
            this.f11067a = null;
            return callback;
        }

        public c b(Drawable.Callback callback) {
            this.f11067a = callback;
            return this;
        }

        public void invalidateDrawable(@NonNull Drawable drawable) {
        }

        public void scheduleDrawable(@NonNull Drawable drawable, @NonNull Runnable runnable, long j10) {
            Drawable.Callback callback = this.f11067a;
            if (callback != null) {
                callback.scheduleDrawable(drawable, runnable, j10);
            }
        }

        public void unscheduleDrawable(@NonNull Drawable drawable, @NonNull Runnable runnable) {
            Drawable.Callback callback = this.f11067a;
            if (callback != null) {
                callback.unscheduleDrawable(drawable, runnable);
            }
        }
    }

    static abstract class d extends Drawable.ConstantState {
        int A = 0;
        int B = 0;
        boolean C;
        ColorFilter D;
        boolean E;
        ColorStateList F;
        PorterDuff.Mode G;
        boolean H;
        boolean I;

        /* renamed from: a  reason: collision with root package name */
        final b f11068a;

        /* renamed from: b  reason: collision with root package name */
        Resources f11069b;

        /* renamed from: c  reason: collision with root package name */
        int f11070c;

        /* renamed from: d  reason: collision with root package name */
        int f11071d;

        /* renamed from: e  reason: collision with root package name */
        int f11072e;

        /* renamed from: f  reason: collision with root package name */
        SparseArray<Drawable.ConstantState> f11073f;

        /* renamed from: g  reason: collision with root package name */
        Drawable[] f11074g;

        /* renamed from: h  reason: collision with root package name */
        int f11075h;

        /* renamed from: i  reason: collision with root package name */
        boolean f11076i = false;

        /* renamed from: j  reason: collision with root package name */
        boolean f11077j;

        /* renamed from: k  reason: collision with root package name */
        Rect f11078k;

        /* renamed from: l  reason: collision with root package name */
        boolean f11079l = false;

        /* renamed from: m  reason: collision with root package name */
        boolean f11080m;

        /* renamed from: n  reason: collision with root package name */
        int f11081n;

        /* renamed from: o  reason: collision with root package name */
        int f11082o;

        /* renamed from: p  reason: collision with root package name */
        int f11083p;

        /* renamed from: q  reason: collision with root package name */
        int f11084q;

        /* renamed from: r  reason: collision with root package name */
        boolean f11085r;

        /* renamed from: s  reason: collision with root package name */
        int f11086s;

        /* renamed from: t  reason: collision with root package name */
        boolean f11087t;

        /* renamed from: u  reason: collision with root package name */
        boolean f11088u;

        /* renamed from: v  reason: collision with root package name */
        boolean f11089v;

        /* renamed from: w  reason: collision with root package name */
        boolean f11090w;

        /* renamed from: x  reason: collision with root package name */
        boolean f11091x = true;

        /* renamed from: y  reason: collision with root package name */
        boolean f11092y;

        /* renamed from: z  reason: collision with root package name */
        int f11093z;

        d(d dVar, b bVar, Resources resources) {
            Resources resources2;
            int i10;
            this.f11068a = bVar;
            Rect rect = null;
            if (resources != null) {
                resources2 = resources;
            } else if (dVar != null) {
                resources2 = dVar.f11069b;
            } else {
                resources2 = null;
            }
            this.f11069b = resources2;
            if (dVar != null) {
                i10 = dVar.f11070c;
            } else {
                i10 = 0;
            }
            int f10 = b.f(resources, i10);
            this.f11070c = f10;
            if (dVar != null) {
                this.f11071d = dVar.f11071d;
                this.f11072e = dVar.f11072e;
                this.f11089v = true;
                this.f11090w = true;
                this.f11076i = dVar.f11076i;
                this.f11079l = dVar.f11079l;
                this.f11091x = dVar.f11091x;
                this.f11092y = dVar.f11092y;
                this.f11093z = dVar.f11093z;
                this.A = dVar.A;
                this.B = dVar.B;
                this.C = dVar.C;
                this.D = dVar.D;
                this.E = dVar.E;
                this.F = dVar.F;
                this.G = dVar.G;
                this.H = dVar.H;
                this.I = dVar.I;
                if (dVar.f11070c == f10) {
                    if (dVar.f11077j) {
                        this.f11078k = dVar.f11078k != null ? new Rect(dVar.f11078k) : rect;
                        this.f11077j = true;
                    }
                    if (dVar.f11080m) {
                        this.f11081n = dVar.f11081n;
                        this.f11082o = dVar.f11082o;
                        this.f11083p = dVar.f11083p;
                        this.f11084q = dVar.f11084q;
                        this.f11080m = true;
                    }
                }
                if (dVar.f11085r) {
                    this.f11086s = dVar.f11086s;
                    this.f11085r = true;
                }
                if (dVar.f11087t) {
                    this.f11088u = dVar.f11088u;
                    this.f11087t = true;
                }
                Drawable[] drawableArr = dVar.f11074g;
                this.f11074g = new Drawable[drawableArr.length];
                this.f11075h = dVar.f11075h;
                SparseArray<Drawable.ConstantState> sparseArray = dVar.f11073f;
                if (sparseArray != null) {
                    this.f11073f = sparseArray.clone();
                } else {
                    this.f11073f = new SparseArray<>(this.f11075h);
                }
                int i11 = this.f11075h;
                for (int i12 = 0; i12 < i11; i12++) {
                    Drawable drawable = drawableArr[i12];
                    if (drawable != null) {
                        Drawable.ConstantState constantState = drawable.getConstantState();
                        if (constantState != null) {
                            this.f11073f.put(i12, constantState);
                        } else {
                            this.f11074g[i12] = drawableArr[i12];
                        }
                    }
                }
                return;
            }
            this.f11074g = new Drawable[10];
            this.f11075h = 0;
        }

        private void e() {
            SparseArray<Drawable.ConstantState> sparseArray = this.f11073f;
            if (sparseArray != null) {
                int size = sparseArray.size();
                for (int i10 = 0; i10 < size; i10++) {
                    this.f11074g[this.f11073f.keyAt(i10)] = s(this.f11073f.valueAt(i10).newDrawable(this.f11069b));
                }
                this.f11073f = null;
            }
        }

        private Drawable s(Drawable drawable) {
            if (Build.VERSION.SDK_INT >= 23) {
                androidx.core.graphics.drawable.a.m(drawable, this.f11093z);
            }
            Drawable mutate = drawable.mutate();
            mutate.setCallback(this.f11068a);
            return mutate;
        }

        public final int a(Drawable drawable) {
            int i10 = this.f11075h;
            if (i10 >= this.f11074g.length) {
                o(i10, i10 + 10);
            }
            drawable.mutate();
            drawable.setVisible(false, true);
            drawable.setCallback(this.f11068a);
            this.f11074g[i10] = drawable;
            this.f11075h++;
            this.f11072e = drawable.getChangingConfigurations() | this.f11072e;
            p();
            this.f11078k = null;
            this.f11077j = false;
            this.f11080m = false;
            this.f11089v = false;
            return i10;
        }

        /* access modifiers changed from: package-private */
        @RequiresApi
        public final void b(Resources.Theme theme) {
            if (theme != null) {
                e();
                int i10 = this.f11075h;
                Drawable[] drawableArr = this.f11074g;
                for (int i11 = 0; i11 < i10; i11++) {
                    Drawable drawable = drawableArr[i11];
                    if (drawable != null && androidx.core.graphics.drawable.a.b(drawable)) {
                        androidx.core.graphics.drawable.a.a(drawableArr[i11], theme);
                        this.f11072e |= drawableArr[i11].getChangingConfigurations();
                    }
                }
                y(C0140b.c(theme));
            }
        }

        public boolean c() {
            if (this.f11089v) {
                return this.f11090w;
            }
            e();
            this.f11089v = true;
            int i10 = this.f11075h;
            Drawable[] drawableArr = this.f11074g;
            for (int i11 = 0; i11 < i10; i11++) {
                if (drawableArr[i11].getConstantState() == null) {
                    this.f11090w = false;
                    return false;
                }
            }
            this.f11090w = true;
            return true;
        }

        @RequiresApi
        public boolean canApplyTheme() {
            int i10 = this.f11075h;
            Drawable[] drawableArr = this.f11074g;
            for (int i11 = 0; i11 < i10; i11++) {
                Drawable drawable = drawableArr[i11];
                if (drawable == null) {
                    Drawable.ConstantState constantState = this.f11073f.get(i11);
                    if (constantState != null && C0140b.a(constantState)) {
                        return true;
                    }
                } else if (androidx.core.graphics.drawable.a.b(drawable)) {
                    return true;
                }
            }
            return false;
        }

        /* access modifiers changed from: protected */
        public void d() {
            this.f11080m = true;
            e();
            int i10 = this.f11075h;
            Drawable[] drawableArr = this.f11074g;
            this.f11082o = -1;
            this.f11081n = -1;
            this.f11084q = 0;
            this.f11083p = 0;
            for (int i11 = 0; i11 < i10; i11++) {
                Drawable drawable = drawableArr[i11];
                int intrinsicWidth = drawable.getIntrinsicWidth();
                if (intrinsicWidth > this.f11081n) {
                    this.f11081n = intrinsicWidth;
                }
                int intrinsicHeight = drawable.getIntrinsicHeight();
                if (intrinsicHeight > this.f11082o) {
                    this.f11082o = intrinsicHeight;
                }
                int minimumWidth = drawable.getMinimumWidth();
                if (minimumWidth > this.f11083p) {
                    this.f11083p = minimumWidth;
                }
                int minimumHeight = drawable.getMinimumHeight();
                if (minimumHeight > this.f11084q) {
                    this.f11084q = minimumHeight;
                }
            }
        }

        /* access modifiers changed from: package-private */
        public final int f() {
            return this.f11074g.length;
        }

        public final Drawable g(int i10) {
            int indexOfKey;
            Drawable drawable = this.f11074g[i10];
            if (drawable != null) {
                return drawable;
            }
            SparseArray<Drawable.ConstantState> sparseArray = this.f11073f;
            if (sparseArray == null || (indexOfKey = sparseArray.indexOfKey(i10)) < 0) {
                return null;
            }
            Drawable s10 = s(this.f11073f.valueAt(indexOfKey).newDrawable(this.f11069b));
            this.f11074g[i10] = s10;
            this.f11073f.removeAt(indexOfKey);
            if (this.f11073f.size() == 0) {
                this.f11073f = null;
            }
            return s10;
        }

        public int getChangingConfigurations() {
            return this.f11071d | this.f11072e;
        }

        public final int h() {
            return this.f11075h;
        }

        public final int i() {
            if (!this.f11080m) {
                d();
            }
            return this.f11082o;
        }

        public final int j() {
            if (!this.f11080m) {
                d();
            }
            return this.f11084q;
        }

        public final int k() {
            if (!this.f11080m) {
                d();
            }
            return this.f11083p;
        }

        public final Rect l() {
            Rect rect = null;
            if (this.f11076i) {
                return null;
            }
            Rect rect2 = this.f11078k;
            if (rect2 != null || this.f11077j) {
                return rect2;
            }
            e();
            Rect rect3 = new Rect();
            int i10 = this.f11075h;
            Drawable[] drawableArr = this.f11074g;
            for (int i11 = 0; i11 < i10; i11++) {
                if (drawableArr[i11].getPadding(rect3)) {
                    if (rect == null) {
                        rect = new Rect(0, 0, 0, 0);
                    }
                    int i12 = rect3.left;
                    if (i12 > rect.left) {
                        rect.left = i12;
                    }
                    int i13 = rect3.top;
                    if (i13 > rect.top) {
                        rect.top = i13;
                    }
                    int i14 = rect3.right;
                    if (i14 > rect.right) {
                        rect.right = i14;
                    }
                    int i15 = rect3.bottom;
                    if (i15 > rect.bottom) {
                        rect.bottom = i15;
                    }
                }
            }
            this.f11077j = true;
            this.f11078k = rect;
            return rect;
        }

        public final int m() {
            if (!this.f11080m) {
                d();
            }
            return this.f11081n;
        }

        public final int n() {
            int i10;
            if (this.f11085r) {
                return this.f11086s;
            }
            e();
            int i11 = this.f11075h;
            Drawable[] drawableArr = this.f11074g;
            if (i11 > 0) {
                i10 = drawableArr[0].getOpacity();
            } else {
                i10 = -2;
            }
            for (int i12 = 1; i12 < i11; i12++) {
                i10 = Drawable.resolveOpacity(i10, drawableArr[i12].getOpacity());
            }
            this.f11086s = i10;
            this.f11085r = true;
            return i10;
        }

        public void o(int i10, int i11) {
            Drawable[] drawableArr = new Drawable[i11];
            Drawable[] drawableArr2 = this.f11074g;
            if (drawableArr2 != null) {
                System.arraycopy(drawableArr2, 0, drawableArr, 0, i10);
            }
            this.f11074g = drawableArr;
        }

        /* access modifiers changed from: package-private */
        public void p() {
            this.f11085r = false;
            this.f11087t = false;
        }

        public final boolean q() {
            return this.f11079l;
        }

        /* access modifiers changed from: package-private */
        public abstract void r();

        public final void t(boolean z10) {
            this.f11079l = z10;
        }

        public final void u(int i10) {
            this.A = i10;
        }

        public final void v(int i10) {
            this.B = i10;
        }

        /* access modifiers changed from: package-private */
        public final boolean w(int i10, int i11) {
            boolean z10;
            int i12 = this.f11075h;
            Drawable[] drawableArr = this.f11074g;
            boolean z11 = false;
            for (int i13 = 0; i13 < i12; i13++) {
                Drawable drawable = drawableArr[i13];
                if (drawable != null) {
                    if (Build.VERSION.SDK_INT >= 23) {
                        z10 = androidx.core.graphics.drawable.a.m(drawable, i10);
                    } else {
                        z10 = false;
                    }
                    if (i13 == i11) {
                        z11 = z10;
                    }
                }
            }
            this.f11093z = i10;
            return z11;
        }

        public final void x(boolean z10) {
            this.f11076i = z10;
        }

        /* access modifiers changed from: package-private */
        public final void y(Resources resources) {
            if (resources != null) {
                this.f11069b = resources;
                int f10 = b.f(resources, this.f11070c);
                int i10 = this.f11070c;
                this.f11070c = f10;
                if (i10 != f10) {
                    this.f11080m = false;
                    this.f11077j = false;
                }
            }
        }
    }

    private void d(Drawable drawable) {
        if (this.f11065l == null) {
            this.f11065l = new c();
        }
        drawable.setCallback(this.f11065l.b(drawable.getCallback()));
        try {
            if (this.f11054a.A <= 0 && this.f11059f) {
                drawable.setAlpha(this.f11058e);
            }
            d dVar = this.f11054a;
            if (dVar.E) {
                drawable.setColorFilter(dVar.D);
            } else {
                if (dVar.H) {
                    androidx.core.graphics.drawable.a.o(drawable, dVar.F);
                }
                d dVar2 = this.f11054a;
                if (dVar2.I) {
                    androidx.core.graphics.drawable.a.p(drawable, dVar2.G);
                }
            }
            drawable.setVisible(isVisible(), true);
            drawable.setDither(this.f11054a.f11091x);
            drawable.setState(getState());
            drawable.setLevel(getLevel());
            drawable.setBounds(getBounds());
            if (Build.VERSION.SDK_INT >= 23) {
                androidx.core.graphics.drawable.a.m(drawable, androidx.core.graphics.drawable.a.f(this));
            }
            androidx.core.graphics.drawable.a.j(drawable, this.f11054a.C);
            Rect rect = this.f11055b;
            if (rect != null) {
                androidx.core.graphics.drawable.a.l(drawable, rect.left, rect.top, rect.right, rect.bottom);
            }
        } finally {
            drawable.setCallback(this.f11065l.a());
        }
    }

    private boolean e() {
        if (!isAutoMirrored() || androidx.core.graphics.drawable.a.f(this) != 1) {
            return false;
        }
        return true;
    }

    static int f(@Nullable Resources resources, int i10) {
        if (resources != null) {
            i10 = resources.getDisplayMetrics().densityDpi;
        }
        if (i10 == 0) {
            return 160;
        }
        return i10;
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x003f  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0065  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x006a A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:24:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void a(boolean r14) {
        /*
            r13 = this;
            r0 = 1
            r13.f11059f = r0
            long r1 = android.os.SystemClock.uptimeMillis()
            android.graphics.drawable.Drawable r3 = r13.f11056c
            r4 = 255(0xff, double:1.26E-321)
            r6 = 0
            r7 = 0
            if (r3 == 0) goto L_0x0038
            long r9 = r13.f11063j
            int r11 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r11 == 0) goto L_0x003a
            int r11 = (r9 > r1 ? 1 : (r9 == r1 ? 0 : -1))
            if (r11 > 0) goto L_0x0022
            int r9 = r13.f11058e
            r3.setAlpha(r9)
            r13.f11063j = r7
            goto L_0x003a
        L_0x0022:
            long r9 = r9 - r1
            long r9 = r9 * r4
            int r10 = (int) r9
            e0.b$d r9 = r13.f11054a
            int r9 = r9.A
            int r10 = r10 / r9
            int r9 = 255 - r10
            int r10 = r13.f11058e
            int r9 = r9 * r10
            int r9 = r9 / 255
            r3.setAlpha(r9)
            r3 = 1
            goto L_0x003b
        L_0x0038:
            r13.f11063j = r7
        L_0x003a:
            r3 = 0
        L_0x003b:
            android.graphics.drawable.Drawable r9 = r13.f11057d
            if (r9 == 0) goto L_0x0065
            long r10 = r13.f11064k
            int r12 = (r10 > r7 ? 1 : (r10 == r7 ? 0 : -1))
            if (r12 == 0) goto L_0x0067
            int r12 = (r10 > r1 ? 1 : (r10 == r1 ? 0 : -1))
            if (r12 > 0) goto L_0x0052
            r9.setVisible(r6, r6)
            r0 = 0
            r13.f11057d = r0
            r13.f11064k = r7
            goto L_0x0067
        L_0x0052:
            long r10 = r10 - r1
            long r10 = r10 * r4
            int r3 = (int) r10
            e0.b$d r4 = r13.f11054a
            int r4 = r4.B
            int r3 = r3 / r4
            int r4 = r13.f11058e
            int r3 = r3 * r4
            int r3 = r3 / 255
            r9.setAlpha(r3)
            goto L_0x0068
        L_0x0065:
            r13.f11064k = r7
        L_0x0067:
            r0 = r3
        L_0x0068:
            if (r14 == 0) goto L_0x0074
            if (r0 == 0) goto L_0x0074
            java.lang.Runnable r14 = r13.f11062i
            r3 = 16
            long r1 = r1 + r3
            r13.scheduleSelf(r14, r1)
        L_0x0074:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: e0.b.a(boolean):void");
    }

    @RequiresApi
    public void applyTheme(@NonNull Resources.Theme theme) {
        this.f11054a.b(theme);
    }

    /* access modifiers changed from: package-private */
    public d b() {
        throw null;
    }

    /* access modifiers changed from: package-private */
    public int c() {
        return this.f11060g;
    }

    @RequiresApi
    public boolean canApplyTheme() {
        return this.f11054a.canApplyTheme();
    }

    public void draw(@NonNull Canvas canvas) {
        Drawable drawable = this.f11056c;
        if (drawable != null) {
            drawable.draw(canvas);
        }
        Drawable drawable2 = this.f11057d;
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x006b  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x0073  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean g(int r10) {
        /*
            r9 = this;
            int r0 = r9.f11060g
            r1 = 0
            if (r10 != r0) goto L_0x0006
            return r1
        L_0x0006:
            long r2 = android.os.SystemClock.uptimeMillis()
            e0.b$d r0 = r9.f11054a
            int r0 = r0.B
            r4 = 0
            r5 = 0
            if (r0 <= 0) goto L_0x002e
            android.graphics.drawable.Drawable r0 = r9.f11057d
            if (r0 == 0) goto L_0x001a
            r0.setVisible(r1, r1)
        L_0x001a:
            android.graphics.drawable.Drawable r0 = r9.f11056c
            if (r0 == 0) goto L_0x0029
            r9.f11057d = r0
            e0.b$d r0 = r9.f11054a
            int r0 = r0.B
            long r0 = (long) r0
            long r0 = r0 + r2
            r9.f11064k = r0
            goto L_0x0035
        L_0x0029:
            r9.f11057d = r4
            r9.f11064k = r5
            goto L_0x0035
        L_0x002e:
            android.graphics.drawable.Drawable r0 = r9.f11056c
            if (r0 == 0) goto L_0x0035
            r0.setVisible(r1, r1)
        L_0x0035:
            if (r10 < 0) goto L_0x0055
            e0.b$d r0 = r9.f11054a
            int r1 = r0.f11075h
            if (r10 >= r1) goto L_0x0055
            android.graphics.drawable.Drawable r0 = r0.g(r10)
            r9.f11056c = r0
            r9.f11060g = r10
            if (r0 == 0) goto L_0x005a
            e0.b$d r10 = r9.f11054a
            int r10 = r10.A
            if (r10 <= 0) goto L_0x0051
            long r7 = (long) r10
            long r2 = r2 + r7
            r9.f11063j = r2
        L_0x0051:
            r9.d(r0)
            goto L_0x005a
        L_0x0055:
            r9.f11056c = r4
            r10 = -1
            r9.f11060g = r10
        L_0x005a:
            long r0 = r9.f11063j
            r10 = 1
            int r2 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r2 != 0) goto L_0x0067
            long r0 = r9.f11064k
            int r2 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r2 == 0) goto L_0x0079
        L_0x0067:
            java.lang.Runnable r0 = r9.f11062i
            if (r0 != 0) goto L_0x0073
            e0.b$a r0 = new e0.b$a
            r0.<init>()
            r9.f11062i = r0
            goto L_0x0076
        L_0x0073:
            r9.unscheduleSelf(r0)
        L_0x0076:
            r9.a(r10)
        L_0x0079:
            r9.invalidateSelf()
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: e0.b.g(int):boolean");
    }

    public int getAlpha() {
        return this.f11058e;
    }

    public int getChangingConfigurations() {
        return super.getChangingConfigurations() | this.f11054a.getChangingConfigurations();
    }

    public final Drawable.ConstantState getConstantState() {
        if (!this.f11054a.c()) {
            return null;
        }
        this.f11054a.f11071d = getChangingConfigurations();
        return this.f11054a;
    }

    @NonNull
    public Drawable getCurrent() {
        return this.f11056c;
    }

    public void getHotspotBounds(@NonNull Rect rect) {
        Rect rect2 = this.f11055b;
        if (rect2 != null) {
            rect.set(rect2);
        } else {
            super.getHotspotBounds(rect);
        }
    }

    public int getIntrinsicHeight() {
        if (this.f11054a.q()) {
            return this.f11054a.i();
        }
        Drawable drawable = this.f11056c;
        if (drawable != null) {
            return drawable.getIntrinsicHeight();
        }
        return -1;
    }

    public int getIntrinsicWidth() {
        if (this.f11054a.q()) {
            return this.f11054a.m();
        }
        Drawable drawable = this.f11056c;
        if (drawable != null) {
            return drawable.getIntrinsicWidth();
        }
        return -1;
    }

    public int getMinimumHeight() {
        if (this.f11054a.q()) {
            return this.f11054a.j();
        }
        Drawable drawable = this.f11056c;
        if (drawable != null) {
            return drawable.getMinimumHeight();
        }
        return 0;
    }

    public int getMinimumWidth() {
        if (this.f11054a.q()) {
            return this.f11054a.k();
        }
        Drawable drawable = this.f11056c;
        if (drawable != null) {
            return drawable.getMinimumWidth();
        }
        return 0;
    }

    public int getOpacity() {
        Drawable drawable = this.f11056c;
        if (drawable == null || !drawable.isVisible()) {
            return -2;
        }
        return this.f11054a.n();
    }

    @RequiresApi
    public void getOutline(@NonNull Outline outline) {
        Drawable drawable = this.f11056c;
        if (drawable != null) {
            C0140b.b(drawable, outline);
        }
    }

    public boolean getPadding(@NonNull Rect rect) {
        boolean z10;
        Rect l10 = this.f11054a.l();
        if (l10 != null) {
            rect.set(l10);
            if ((l10.right | l10.left | l10.top | l10.bottom) != 0) {
                z10 = true;
            } else {
                z10 = false;
            }
        } else {
            Drawable drawable = this.f11056c;
            if (drawable != null) {
                z10 = drawable.getPadding(rect);
            } else {
                z10 = super.getPadding(rect);
            }
        }
        if (e()) {
            int i10 = rect.left;
            rect.left = rect.right;
            rect.right = i10;
        }
        return z10;
    }

    /* access modifiers changed from: package-private */
    public void h(d dVar) {
        this.f11054a = dVar;
        int i10 = this.f11060g;
        if (i10 >= 0) {
            Drawable g10 = dVar.g(i10);
            this.f11056c = g10;
            if (g10 != null) {
                d(g10);
            }
        }
        this.f11057d = null;
    }

    /* access modifiers changed from: package-private */
    public final void i(Resources resources) {
        this.f11054a.y(resources);
    }

    public void invalidateDrawable(@NonNull Drawable drawable) {
        d dVar = this.f11054a;
        if (dVar != null) {
            dVar.p();
        }
        if (drawable == this.f11056c && getCallback() != null) {
            getCallback().invalidateDrawable(this);
        }
    }

    public boolean isAutoMirrored() {
        return this.f11054a.C;
    }

    public void jumpToCurrentState() {
        boolean z10;
        Drawable drawable = this.f11057d;
        boolean z11 = true;
        if (drawable != null) {
            drawable.jumpToCurrentState();
            this.f11057d = null;
            z10 = true;
        } else {
            z10 = false;
        }
        Drawable drawable2 = this.f11056c;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
            if (this.f11059f) {
                this.f11056c.setAlpha(this.f11058e);
            }
        }
        if (this.f11064k != 0) {
            this.f11064k = 0;
            z10 = true;
        }
        if (this.f11063j != 0) {
            this.f11063j = 0;
        } else {
            z11 = z10;
        }
        if (z11) {
            invalidateSelf();
        }
    }

    public Drawable mutate() {
        if (!this.f11061h && super.mutate() == this) {
            d b10 = b();
            b10.r();
            h(b10);
            this.f11061h = true;
        }
        return this;
    }

    /* access modifiers changed from: protected */
    public void onBoundsChange(Rect rect) {
        Drawable drawable = this.f11057d;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
        Drawable drawable2 = this.f11056c;
        if (drawable2 != null) {
            drawable2.setBounds(rect);
        }
    }

    public boolean onLayoutDirectionChanged(int i10) {
        return this.f11054a.w(i10, c());
    }

    /* access modifiers changed from: protected */
    public boolean onLevelChange(int i10) {
        Drawable drawable = this.f11057d;
        if (drawable != null) {
            return drawable.setLevel(i10);
        }
        Drawable drawable2 = this.f11056c;
        if (drawable2 != null) {
            return drawable2.setLevel(i10);
        }
        return false;
    }

    /* access modifiers changed from: protected */
    public boolean onStateChange(@NonNull int[] iArr) {
        Drawable drawable = this.f11057d;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        Drawable drawable2 = this.f11056c;
        if (drawable2 != null) {
            return drawable2.setState(iArr);
        }
        return false;
    }

    public void scheduleDrawable(@NonNull Drawable drawable, @NonNull Runnable runnable, long j10) {
        if (drawable == this.f11056c && getCallback() != null) {
            getCallback().scheduleDrawable(this, runnable, j10);
        }
    }

    public void setAlpha(int i10) {
        if (!this.f11059f || this.f11058e != i10) {
            this.f11059f = true;
            this.f11058e = i10;
            Drawable drawable = this.f11056c;
            if (drawable == null) {
                return;
            }
            if (this.f11063j == 0) {
                drawable.setAlpha(i10);
            } else {
                a(false);
            }
        }
    }

    public void setAutoMirrored(boolean z10) {
        d dVar = this.f11054a;
        if (dVar.C != z10) {
            dVar.C = z10;
            Drawable drawable = this.f11056c;
            if (drawable != null) {
                androidx.core.graphics.drawable.a.j(drawable, z10);
            }
        }
    }

    public void setColorFilter(ColorFilter colorFilter) {
        d dVar = this.f11054a;
        dVar.E = true;
        if (dVar.D != colorFilter) {
            dVar.D = colorFilter;
            Drawable drawable = this.f11056c;
            if (drawable != null) {
                drawable.setColorFilter(colorFilter);
            }
        }
    }

    public void setDither(boolean z10) {
        d dVar = this.f11054a;
        if (dVar.f11091x != z10) {
            dVar.f11091x = z10;
            Drawable drawable = this.f11056c;
            if (drawable != null) {
                drawable.setDither(z10);
            }
        }
    }

    public void setHotspot(float f10, float f11) {
        Drawable drawable = this.f11056c;
        if (drawable != null) {
            androidx.core.graphics.drawable.a.k(drawable, f10, f11);
        }
    }

    public void setHotspotBounds(int i10, int i11, int i12, int i13) {
        Rect rect = this.f11055b;
        if (rect == null) {
            this.f11055b = new Rect(i10, i11, i12, i13);
        } else {
            rect.set(i10, i11, i12, i13);
        }
        Drawable drawable = this.f11056c;
        if (drawable != null) {
            androidx.core.graphics.drawable.a.l(drawable, i10, i11, i12, i13);
        }
    }

    public void setTint(int i10) {
        setTintList(ColorStateList.valueOf(i10));
    }

    public void setTintList(ColorStateList colorStateList) {
        d dVar = this.f11054a;
        dVar.H = true;
        if (dVar.F != colorStateList) {
            dVar.F = colorStateList;
            androidx.core.graphics.drawable.a.o(this.f11056c, colorStateList);
        }
    }

    public void setTintMode(@NonNull PorterDuff.Mode mode) {
        d dVar = this.f11054a;
        dVar.I = true;
        if (dVar.G != mode) {
            dVar.G = mode;
            androidx.core.graphics.drawable.a.p(this.f11056c, mode);
        }
    }

    public boolean setVisible(boolean z10, boolean z11) {
        boolean visible = super.setVisible(z10, z11);
        Drawable drawable = this.f11057d;
        if (drawable != null) {
            drawable.setVisible(z10, z11);
        }
        Drawable drawable2 = this.f11056c;
        if (drawable2 != null) {
            drawable2.setVisible(z10, z11);
        }
        return visible;
    }

    public void unscheduleDrawable(@NonNull Drawable drawable, @NonNull Runnable runnable) {
        if (drawable == this.f11056c && getCallback() != null) {
            getCallback().unscheduleDrawable(this, runnable);
        }
    }
}
