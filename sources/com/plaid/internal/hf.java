package com.plaid.internal;

import android.content.res.TypedArray;
import android.graphics.RectF;
import com.plaid.link.R;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class hf {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final float[] f22278a = new float[4];
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final int[] f22279b = new int[4];

    /* renamed from: c  reason: collision with root package name */
    public int f22280c;

    /* renamed from: d  reason: collision with root package name */
    public int f22281d;

    /* renamed from: e  reason: collision with root package name */
    public int f22282e;

    /* renamed from: f  reason: collision with root package name */
    public int f22283f;

    /* renamed from: g  reason: collision with root package name */
    public int f22284g;

    /* renamed from: h  reason: collision with root package name */
    public int f22285h;

    /* renamed from: i  reason: collision with root package name */
    public float f22286i;

    /* renamed from: j  reason: collision with root package name */
    public float f22287j;

    /* renamed from: k  reason: collision with root package name */
    public float f22288k;

    /* renamed from: l  reason: collision with root package name */
    public float f22289l;

    /* renamed from: m  reason: collision with root package name */
    public float f22290m;

    /* renamed from: n  reason: collision with root package name */
    public boolean f22291n;

    /* renamed from: o  reason: collision with root package name */
    public boolean f22292o;

    /* renamed from: p  reason: collision with root package name */
    public boolean f22293p;

    /* renamed from: q  reason: collision with root package name */
    public int f22294q;

    /* renamed from: r  reason: collision with root package name */
    public int f22295r;

    /* renamed from: s  reason: collision with root package name */
    public long f22296s;

    /* renamed from: t  reason: collision with root package name */
    public long f22297t;

    /* renamed from: u  reason: collision with root package name */
    public long f22298u;

    public static final class a extends b<a> {
        public a() {
            b().a(true);
        }

        public b c() {
            return this;
        }
    }

    public static abstract class b<T extends b<T>> {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public final hf f22299a = new hf();

        public T a(@NotNull TypedArray typedArray) {
            int i10 = R.styleable.ShimmerFrameLayout_shimmer_clip_to_children;
            if (typedArray.hasValue(i10)) {
                this.f22299a.f22291n = typedArray.getBoolean(i10, this.f22299a.f22291n);
                c();
            }
            int i11 = R.styleable.ShimmerFrameLayout_shimmer_auto_start;
            if (typedArray.hasValue(i11)) {
                this.f22299a.f22292o = typedArray.getBoolean(i11, this.f22299a.f22292o);
                c();
            }
            int i12 = R.styleable.ShimmerFrameLayout_shimmer_base_alpha;
            if (typedArray.hasValue(i12)) {
                hf hfVar = this.f22299a;
                hfVar.f22282e = (((int) (Math.min(1.0f, Math.max(0.0f, typedArray.getFloat(i12, 0.3f))) * 255.0f)) << 24) | (hfVar.f22282e & FlexItem.MAX_SIZE);
                c();
            }
            int i13 = R.styleable.ShimmerFrameLayout_shimmer_highlight_alpha;
            if (typedArray.hasValue(i13)) {
                hf hfVar2 = this.f22299a;
                hfVar2.f22281d = (((int) (Math.min(1.0f, Math.max(0.0f, typedArray.getFloat(i13, 1.0f))) * 255.0f)) << 24) | (16777215 & hfVar2.f22281d);
                c();
            }
            int i14 = R.styleable.ShimmerFrameLayout_shimmer_duration;
            boolean z10 = true;
            if (typedArray.hasValue(i14)) {
                long j10 = (long) typedArray.getInt(i14, (int) this.f22299a.f22296s);
                if (j10 >= 0) {
                    this.f22299a.f22296s = j10;
                    c();
                } else {
                    throw new IllegalArgumentException(Intrinsics.i("Given a negative duration: ", Long.valueOf(j10)).toString());
                }
            }
            int i15 = R.styleable.ShimmerFrameLayout_shimmer_repeat_count;
            if (typedArray.hasValue(i15)) {
                this.f22299a.f22294q = typedArray.getInt(i15, this.f22299a.f22294q);
                c();
            }
            int i16 = R.styleable.ShimmerFrameLayout_shimmer_repeat_delay;
            if (typedArray.hasValue(i16)) {
                long j11 = (long) typedArray.getInt(i16, (int) this.f22299a.f22297t);
                if (j11 >= 0) {
                    this.f22299a.f22297t = j11;
                    c();
                } else {
                    throw new IllegalArgumentException(Intrinsics.i("Given a negative repeat delay: ", Long.valueOf(j11)).toString());
                }
            }
            int i17 = R.styleable.ShimmerFrameLayout_shimmer_repeat_mode;
            if (typedArray.hasValue(i17)) {
                this.f22299a.f22295r = typedArray.getInt(i17, this.f22299a.f22295r);
                c();
            }
            int i18 = R.styleable.ShimmerFrameLayout_shimmer_start_delay;
            if (typedArray.hasValue(i18)) {
                long j12 = (long) typedArray.getInt(i18, (int) this.f22299a.f22298u);
                if (j12 >= 0) {
                    this.f22299a.f22298u = j12;
                    c();
                } else {
                    throw new IllegalArgumentException(Intrinsics.i("Given a negative start delay: ", Long.valueOf(j12)).toString());
                }
            }
            int i19 = R.styleable.ShimmerFrameLayout_shimmer_direction;
            if (typedArray.hasValue(i19)) {
                int i20 = typedArray.getInt(i19, this.f22299a.f22280c);
                if (i20 == 0) {
                    a(0);
                } else if (i20 == 1) {
                    a(1);
                } else if (i20 == 2) {
                    a(2);
                } else if (i20 == 3) {
                    a(3);
                } else {
                    a(0);
                }
            }
            int i21 = R.styleable.ShimmerFrameLayout_shimmer_shape;
            if (typedArray.hasValue(i21)) {
                int i22 = typedArray.getInt(i21, this.f22299a.f22283f);
                if (i22 == 0) {
                    b(0);
                } else if (i22 == 1) {
                    b(1);
                } else {
                    b(0);
                }
            }
            int i23 = R.styleable.ShimmerFrameLayout_shimmer_dropoff;
            if (typedArray.hasValue(i23)) {
                float f10 = typedArray.getFloat(i23, this.f22299a.f22289l);
                if (f10 >= 0.0f) {
                    this.f22299a.f22289l = f10;
                    c();
                } else {
                    throw new IllegalArgumentException(Intrinsics.i("Given invalid dropoff value: ", Float.valueOf(f10)).toString());
                }
            }
            int i24 = R.styleable.ShimmerFrameLayout_shimmer_fixed_width;
            if (typedArray.hasValue(i24)) {
                int dimensionPixelSize = typedArray.getDimensionPixelSize(i24, this.f22299a.f22284g);
                if (dimensionPixelSize >= 0) {
                    this.f22299a.f22284g = dimensionPixelSize;
                    c();
                } else {
                    throw new IllegalArgumentException(Intrinsics.i("Given invalid width: ", Integer.valueOf(dimensionPixelSize)).toString());
                }
            }
            int i25 = R.styleable.ShimmerFrameLayout_shimmer_fixed_height;
            if (typedArray.hasValue(i25)) {
                int dimensionPixelSize2 = typedArray.getDimensionPixelSize(i25, this.f22299a.f22285h);
                if (dimensionPixelSize2 >= 0) {
                    this.f22299a.f22285h = dimensionPixelSize2;
                    c();
                } else {
                    throw new IllegalArgumentException(Intrinsics.i("Given invalid height: ", Integer.valueOf(dimensionPixelSize2)).toString());
                }
            }
            int i26 = R.styleable.ShimmerFrameLayout_shimmer_intensity;
            if (typedArray.hasValue(i26)) {
                float f11 = typedArray.getFloat(i26, this.f22299a.f22288k);
                if (f11 >= 0.0f) {
                    this.f22299a.f22288k = f11;
                    c();
                } else {
                    throw new IllegalArgumentException(Intrinsics.i("Given invalid intensity value: ", Float.valueOf(f11)).toString());
                }
            }
            int i27 = R.styleable.ShimmerFrameLayout_shimmer_width_ratio;
            if (typedArray.hasValue(i27)) {
                float f12 = typedArray.getFloat(i27, this.f22299a.f22286i);
                if (f12 >= 0.0f) {
                    this.f22299a.f22286i = f12;
                    c();
                } else {
                    throw new IllegalArgumentException(Intrinsics.i("Given invalid width ratio: ", Float.valueOf(f12)).toString());
                }
            }
            int i28 = R.styleable.ShimmerFrameLayout_shimmer_height_ratio;
            if (typedArray.hasValue(i28)) {
                float f13 = typedArray.getFloat(i28, this.f22299a.f22287j);
                if (f13 < 0.0f) {
                    z10 = false;
                }
                if (z10) {
                    this.f22299a.f22287j = f13;
                    c();
                } else {
                    throw new IllegalArgumentException(Intrinsics.i("Given invalid height ratio: ", Float.valueOf(f13)).toString());
                }
            }
            int i29 = R.styleable.ShimmerFrameLayout_shimmer_tilt;
            if (typedArray.hasValue(i29)) {
                this.f22299a.f22290m = typedArray.getFloat(i29, this.f22299a.f22290m);
                c();
            }
            return c();
        }

        @NotNull
        public final hf b() {
            return this.f22299a;
        }

        public abstract T c();

        public final T b(@e int i10) {
            this.f22299a.f22283f = i10;
            return c();
        }

        public final T a(@d int i10) {
            this.f22299a.f22280c = i10;
            return c();
        }

        @NotNull
        public final hf a() {
            hf hfVar = this.f22299a;
            int i10 = hfVar.f22283f;
            if (i10 == 0) {
                int[] iArr = hfVar.f22279b;
                int i11 = hfVar.f22282e;
                iArr[0] = i11;
                int i12 = hfVar.f22281d;
                iArr[1] = i12;
                iArr[2] = i12;
                iArr[3] = i11;
            } else if (i10 == 1) {
                int[] iArr2 = hfVar.f22279b;
                int i13 = hfVar.f22281d;
                iArr2[0] = i13;
                iArr2[1] = i13;
                int i14 = hfVar.f22282e;
                iArr2[2] = i14;
                iArr2[3] = i14;
            } else {
                int[] iArr3 = hfVar.f22279b;
                int i15 = hfVar.f22282e;
                iArr3[0] = i15;
                int i16 = hfVar.f22281d;
                iArr3[1] = i16;
                iArr3[2] = i16;
                iArr3[3] = i15;
            }
            if (i10 == 0) {
                hfVar.f22278a[0] = Math.max(((1.0f - hfVar.f22288k) - hfVar.f22289l) / 2.0f, 0.0f);
                hfVar.f22278a[1] = Math.max(((1.0f - hfVar.f22288k) - 0.001f) / 2.0f, 0.0f);
                hfVar.f22278a[2] = Math.min(((hfVar.f22288k + 1.0f) + 0.001f) / 2.0f, 1.0f);
                hfVar.f22278a[3] = Math.min(((hfVar.f22288k + 1.0f) + hfVar.f22289l) / 2.0f, 1.0f);
            } else if (i10 == 1) {
                float[] fArr = hfVar.f22278a;
                fArr[0] = 0.0f;
                fArr[1] = Math.min(hfVar.f22288k, 1.0f);
                hfVar.f22278a[2] = Math.min(hfVar.f22288k + hfVar.f22289l, 1.0f);
                hfVar.f22278a[3] = 1.0f;
            } else {
                hfVar.f22278a[0] = Math.max(((1.0f - hfVar.f22288k) - hfVar.f22289l) / 2.0f, 0.0f);
                hfVar.f22278a[1] = Math.max(((1.0f - hfVar.f22288k) - 0.001f) / 2.0f, 0.0f);
                hfVar.f22278a[2] = Math.min(((hfVar.f22288k + 1.0f) + 0.001f) / 2.0f, 1.0f);
                hfVar.f22278a[3] = Math.min(((hfVar.f22288k + 1.0f) + hfVar.f22289l) / 2.0f, 1.0f);
            }
            return this.f22299a;
        }
    }

    public static final class c extends b<c> {
        public c() {
            b().a(false);
        }

        public b a(TypedArray typedArray) {
            super.a(typedArray);
            int i10 = R.styleable.ShimmerFrameLayout_shimmer_base_color;
            if (typedArray.hasValue(i10)) {
                int color = typedArray.getColor(i10, this.f22299a.f22282e);
                hf hfVar = this.f22299a;
                hfVar.f22282e = (color & FlexItem.MAX_SIZE) | (hfVar.f22282e & -16777216);
            }
            int i11 = R.styleable.ShimmerFrameLayout_shimmer_highlight_color;
            if (typedArray.hasValue(i11)) {
                this.f22299a.f22281d = typedArray.getColor(i11, this.f22299a.f22281d);
            }
            return this;
        }

        public b c() {
            return this;
        }
    }

    @Retention(RetentionPolicy.RUNTIME)
    public @interface d {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int f22300a = 0;
    }

    @Retention(RetentionPolicy.RUNTIME)
    public @interface e {

        /* renamed from: b  reason: collision with root package name */
        public static final /* synthetic */ int f22301b = 0;
    }

    public hf() {
        new RectF();
        this.f22280c = 0;
        this.f22281d = -1;
        this.f22282e = 1291845631;
        this.f22283f = 0;
        this.f22286i = 1.0f;
        this.f22287j = 1.0f;
        this.f22289l = 0.5f;
        this.f22290m = 20.0f;
        this.f22291n = true;
        this.f22292o = true;
        this.f22293p = true;
        this.f22294q = -1;
        this.f22295r = 1;
        this.f22296s = 1000;
    }

    public final void a(boolean z10) {
        this.f22293p = z10;
    }
}
