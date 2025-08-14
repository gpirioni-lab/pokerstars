package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.x1;
import androidx.core.graphics.d;
import c0.c;
import c0.e;

public final class j {
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public static final PorterDuff.Mode f1314b = PorterDuff.Mode.SRC_IN;

    /* renamed from: c  reason: collision with root package name */
    private static j f1315c;

    /* renamed from: a  reason: collision with root package name */
    private x1 f1316a;

    class a implements x1.f {

        /* renamed from: a  reason: collision with root package name */
        private final int[] f1317a = {e.R, e.P, e.f8259a};

        /* renamed from: b  reason: collision with root package name */
        private final int[] f1318b = {e.f8273o, e.B, e.f8278t, e.f8274p, e.f8275q, e.f8277s, e.f8276r};

        /* renamed from: c  reason: collision with root package name */
        private final int[] f1319c = {e.O, e.Q, e.f8269k, e.K, e.L, e.M, e.N};

        /* renamed from: d  reason: collision with root package name */
        private final int[] f1320d = {e.f8281w, e.f8267i, e.f8280v};

        /* renamed from: e  reason: collision with root package name */
        private final int[] f1321e = {e.J, e.S};

        /* renamed from: f  reason: collision with root package name */
        private final int[] f1322f = {e.f8261c, e.f8265g, e.f8262d, e.f8266h};

        a() {
        }

        private boolean f(int[] iArr, int i10) {
            for (int i11 : iArr) {
                if (i11 == i10) {
                    return true;
                }
            }
            return false;
        }

        private ColorStateList g(@NonNull Context context) {
            return h(context, 0);
        }

        private ColorStateList h(@NonNull Context context, int i10) {
            int c10 = d2.c(context, c0.a.f8231w);
            int b10 = d2.b(context, c0.a.f8229u);
            return new ColorStateList(new int[][]{d2.f1268b, d2.f1271e, d2.f1269c, d2.f1275i}, new int[]{b10, d.g(c10, i10), d.g(c10, i10), i10});
        }

        private ColorStateList i(@NonNull Context context) {
            return h(context, d2.c(context, c0.a.f8228t));
        }

        private ColorStateList j(@NonNull Context context) {
            return h(context, d2.c(context, c0.a.f8229u));
        }

        private ColorStateList k(Context context) {
            int[][] iArr = new int[3][];
            int[] iArr2 = new int[3];
            int i10 = c0.a.f8234z;
            ColorStateList e10 = d2.e(context, i10);
            if (e10 == null || !e10.isStateful()) {
                iArr[0] = d2.f1268b;
                iArr2[0] = d2.b(context, i10);
                iArr[1] = d2.f1272f;
                iArr2[1] = d2.c(context, c0.a.f8230v);
                iArr[2] = d2.f1275i;
                iArr2[2] = d2.c(context, i10);
            } else {
                int[] iArr3 = d2.f1268b;
                iArr[0] = iArr3;
                iArr2[0] = e10.getColorForState(iArr3, 0);
                iArr[1] = d2.f1272f;
                iArr2[1] = d2.c(context, c0.a.f8230v);
                iArr[2] = d2.f1275i;
                iArr2[2] = e10.getDefaultColor();
            }
            return new ColorStateList(iArr, iArr2);
        }

        private LayerDrawable l(@NonNull x1 x1Var, @NonNull Context context, int i10) {
            BitmapDrawable bitmapDrawable;
            BitmapDrawable bitmapDrawable2;
            BitmapDrawable bitmapDrawable3;
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(i10);
            Drawable j10 = x1Var.j(context, e.F);
            Drawable j11 = x1Var.j(context, e.G);
            if ((j10 instanceof BitmapDrawable) && j10.getIntrinsicWidth() == dimensionPixelSize && j10.getIntrinsicHeight() == dimensionPixelSize) {
                bitmapDrawable2 = (BitmapDrawable) j10;
                bitmapDrawable = new BitmapDrawable(bitmapDrawable2.getBitmap());
            } else {
                Bitmap createBitmap = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                j10.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
                j10.draw(canvas);
                bitmapDrawable2 = new BitmapDrawable(createBitmap);
                bitmapDrawable = new BitmapDrawable(createBitmap);
            }
            bitmapDrawable.setTileModeX(Shader.TileMode.REPEAT);
            if ((j11 instanceof BitmapDrawable) && j11.getIntrinsicWidth() == dimensionPixelSize && j11.getIntrinsicHeight() == dimensionPixelSize) {
                bitmapDrawable3 = (BitmapDrawable) j11;
            } else {
                Bitmap createBitmap2 = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
                Canvas canvas2 = new Canvas(createBitmap2);
                j11.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
                j11.draw(canvas2);
                bitmapDrawable3 = new BitmapDrawable(createBitmap2);
            }
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{bitmapDrawable2, bitmapDrawable3, bitmapDrawable});
            layerDrawable.setId(0, 16908288);
            layerDrawable.setId(1, 16908303);
            layerDrawable.setId(2, 16908301);
            return layerDrawable;
        }

        private void m(Drawable drawable, int i10, PorterDuff.Mode mode) {
            if (j1.a(drawable)) {
                drawable = drawable.mutate();
            }
            if (mode == null) {
                mode = j.f1314b;
            }
            drawable.setColorFilter(j.e(i10, mode));
        }

        public Drawable a(@NonNull x1 x1Var, @NonNull Context context, int i10) {
            if (i10 == e.f8268j) {
                return new LayerDrawable(new Drawable[]{x1Var.j(context, e.f8267i), x1Var.j(context, e.f8269k)});
            } else if (i10 == e.f8283y) {
                return l(x1Var, context, c0.d.f8252i);
            } else {
                if (i10 == e.f8282x) {
                    return l(x1Var, context, c0.d.f8253j);
                }
                if (i10 == e.f8284z) {
                    return l(x1Var, context, c0.d.f8254k);
                }
                return null;
            }
        }

        public ColorStateList b(@NonNull Context context, int i10) {
            if (i10 == e.f8271m) {
                return d0.a.a(context, c.f8240e);
            }
            if (i10 == e.I) {
                return d0.a.a(context, c.f8243h);
            }
            if (i10 == e.H) {
                return k(context);
            }
            if (i10 == e.f8264f) {
                return j(context);
            }
            if (i10 == e.f8260b) {
                return g(context);
            }
            if (i10 == e.f8263e) {
                return i(context);
            }
            if (i10 == e.D || i10 == e.E) {
                return d0.a.a(context, c.f8242g);
            }
            if (f(this.f1318b, i10)) {
                return d2.e(context, c0.a.f8232x);
            }
            if (f(this.f1321e, i10)) {
                return d0.a.a(context, c.f8239d);
            }
            if (f(this.f1322f, i10)) {
                return d0.a.a(context, c.f8238c);
            }
            if (i10 == e.A) {
                return d0.a.a(context, c.f8241f);
            }
            return null;
        }

        /* JADX WARNING: Removed duplicated region for block: B:18:0x0046  */
        /* JADX WARNING: Removed duplicated region for block: B:25:0x0061 A[RETURN] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public boolean c(@androidx.annotation.NonNull android.content.Context r7, int r8, @androidx.annotation.NonNull android.graphics.drawable.Drawable r9) {
            /*
                r6 = this;
                android.graphics.PorterDuff$Mode r0 = androidx.appcompat.widget.j.f1314b
                int[] r1 = r6.f1317a
                boolean r1 = r6.f(r1, r8)
                r2 = 16842801(0x1010031, float:2.3693695E-38)
                r3 = -1
                r4 = 0
                r5 = 1
                if (r1 == 0) goto L_0x0017
                int r2 = c0.a.f8232x
            L_0x0014:
                r8 = -1
            L_0x0015:
                r1 = 1
                goto L_0x0044
            L_0x0017:
                int[] r1 = r6.f1319c
                boolean r1 = r6.f(r1, r8)
                if (r1 == 0) goto L_0x0022
                int r2 = c0.a.f8230v
                goto L_0x0014
            L_0x0022:
                int[] r1 = r6.f1320d
                boolean r1 = r6.f(r1, r8)
                if (r1 == 0) goto L_0x002d
                android.graphics.PorterDuff$Mode r0 = android.graphics.PorterDuff.Mode.MULTIPLY
                goto L_0x0014
            L_0x002d:
                int r1 = c0.e.f8279u
                if (r8 != r1) goto L_0x003c
                r2 = 16842800(0x1010030, float:2.3693693E-38)
                r8 = 1109603123(0x42233333, float:40.8)
                int r8 = java.lang.Math.round(r8)
                goto L_0x0015
            L_0x003c:
                int r1 = c0.e.f8270l
                if (r8 != r1) goto L_0x0041
                goto L_0x0014
            L_0x0041:
                r8 = -1
                r1 = 0
                r2 = 0
            L_0x0044:
                if (r1 == 0) goto L_0x0061
                boolean r1 = androidx.appcompat.widget.j1.a(r9)
                if (r1 == 0) goto L_0x0050
                android.graphics.drawable.Drawable r9 = r9.mutate()
            L_0x0050:
                int r7 = androidx.appcompat.widget.d2.c(r7, r2)
                android.graphics.PorterDuffColorFilter r7 = androidx.appcompat.widget.j.e(r7, r0)
                r9.setColorFilter(r7)
                if (r8 == r3) goto L_0x0060
                r9.setAlpha(r8)
            L_0x0060:
                return r5
            L_0x0061:
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.j.a.c(android.content.Context, int, android.graphics.drawable.Drawable):boolean");
        }

        public PorterDuff.Mode d(int i10) {
            if (i10 == e.H) {
                return PorterDuff.Mode.MULTIPLY;
            }
            return null;
        }

        public boolean e(@NonNull Context context, int i10, @NonNull Drawable drawable) {
            if (i10 == e.C) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                Drawable findDrawableByLayerId = layerDrawable.findDrawableByLayerId(16908288);
                int i11 = c0.a.f8232x;
                m(findDrawableByLayerId, d2.c(context, i11), j.f1314b);
                m(layerDrawable.findDrawableByLayerId(16908303), d2.c(context, i11), j.f1314b);
                m(layerDrawable.findDrawableByLayerId(16908301), d2.c(context, c0.a.f8230v), j.f1314b);
                return true;
            } else if (i10 != e.f8283y && i10 != e.f8282x && i10 != e.f8284z) {
                return false;
            } else {
                LayerDrawable layerDrawable2 = (LayerDrawable) drawable;
                m(layerDrawable2.findDrawableByLayerId(16908288), d2.b(context, c0.a.f8232x), j.f1314b);
                Drawable findDrawableByLayerId2 = layerDrawable2.findDrawableByLayerId(16908303);
                int i12 = c0.a.f8230v;
                m(findDrawableByLayerId2, d2.c(context, i12), j.f1314b);
                m(layerDrawable2.findDrawableByLayerId(16908301), d2.c(context, i12), j.f1314b);
                return true;
            }
        }
    }

    public static synchronized j b() {
        j jVar;
        synchronized (j.class) {
            if (f1315c == null) {
                h();
            }
            jVar = f1315c;
        }
        return jVar;
    }

    public static synchronized PorterDuffColorFilter e(int i10, PorterDuff.Mode mode) {
        PorterDuffColorFilter l10;
        synchronized (j.class) {
            l10 = x1.l(i10, mode);
        }
        return l10;
    }

    public static synchronized void h() {
        synchronized (j.class) {
            if (f1315c == null) {
                j jVar = new j();
                f1315c = jVar;
                jVar.f1316a = x1.h();
                f1315c.f1316a.u(new a());
            }
        }
    }

    static void i(Drawable drawable, g2 g2Var, int[] iArr) {
        x1.w(drawable, g2Var, iArr);
    }

    public synchronized Drawable c(@NonNull Context context, int i10) {
        return this.f1316a.j(context, i10);
    }

    /* access modifiers changed from: package-private */
    public synchronized Drawable d(@NonNull Context context, int i10, boolean z10) {
        return this.f1316a.k(context, i10, z10);
    }

    /* access modifiers changed from: package-private */
    public synchronized ColorStateList f(@NonNull Context context, int i10) {
        return this.f1316a.m(context, i10);
    }

    public synchronized void g(@NonNull Context context) {
        this.f1316a.s(context);
    }
}
