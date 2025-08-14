package com.squareup.picasso;

import android.graphics.Bitmap;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.squareup.picasso.u;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.TimeUnit;

public final class x {

    /* renamed from: u  reason: collision with root package name */
    private static final long f32360u = TimeUnit.SECONDS.toNanos(5);

    /* renamed from: a  reason: collision with root package name */
    int f32361a;

    /* renamed from: b  reason: collision with root package name */
    long f32362b;

    /* renamed from: c  reason: collision with root package name */
    int f32363c;

    /* renamed from: d  reason: collision with root package name */
    public final Uri f32364d;

    /* renamed from: e  reason: collision with root package name */
    public final int f32365e;

    /* renamed from: f  reason: collision with root package name */
    public final String f32366f;

    /* renamed from: g  reason: collision with root package name */
    public final List<f0> f32367g;

    /* renamed from: h  reason: collision with root package name */
    public final int f32368h;

    /* renamed from: i  reason: collision with root package name */
    public final int f32369i;

    /* renamed from: j  reason: collision with root package name */
    public final boolean f32370j;

    /* renamed from: k  reason: collision with root package name */
    public final int f32371k;

    /* renamed from: l  reason: collision with root package name */
    public final boolean f32372l;

    /* renamed from: m  reason: collision with root package name */
    public final boolean f32373m;

    /* renamed from: n  reason: collision with root package name */
    public final float f32374n;

    /* renamed from: o  reason: collision with root package name */
    public final float f32375o;

    /* renamed from: p  reason: collision with root package name */
    public final float f32376p;

    /* renamed from: q  reason: collision with root package name */
    public final boolean f32377q;

    /* renamed from: r  reason: collision with root package name */
    public final boolean f32378r;

    /* renamed from: s  reason: collision with root package name */
    public final Bitmap.Config f32379s;

    /* renamed from: t  reason: collision with root package name */
    public final u.f f32380t;

    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        private Uri f32381a;

        /* renamed from: b  reason: collision with root package name */
        private int f32382b;

        /* renamed from: c  reason: collision with root package name */
        private String f32383c;

        /* renamed from: d  reason: collision with root package name */
        private int f32384d;

        /* renamed from: e  reason: collision with root package name */
        private int f32385e;

        /* renamed from: f  reason: collision with root package name */
        private boolean f32386f;

        /* renamed from: g  reason: collision with root package name */
        private int f32387g;

        /* renamed from: h  reason: collision with root package name */
        private boolean f32388h;

        /* renamed from: i  reason: collision with root package name */
        private boolean f32389i;

        /* renamed from: j  reason: collision with root package name */
        private float f32390j;

        /* renamed from: k  reason: collision with root package name */
        private float f32391k;

        /* renamed from: l  reason: collision with root package name */
        private float f32392l;

        /* renamed from: m  reason: collision with root package name */
        private boolean f32393m;

        /* renamed from: n  reason: collision with root package name */
        private boolean f32394n;

        /* renamed from: o  reason: collision with root package name */
        private List<f0> f32395o;

        /* renamed from: p  reason: collision with root package name */
        private Bitmap.Config f32396p;

        /* renamed from: q  reason: collision with root package name */
        private u.f f32397q;

        b(Uri uri, int i10, Bitmap.Config config) {
            this.f32381a = uri;
            this.f32382b = i10;
            this.f32396p = config;
        }

        public x a() {
            boolean z10 = this.f32388h;
            if (z10 && this.f32386f) {
                throw new IllegalStateException("Center crop and center inside can not be used together.");
            } else if (this.f32386f && this.f32384d == 0 && this.f32385e == 0) {
                throw new IllegalStateException("Center crop requires calling resize with positive width and height.");
            } else if (z10 && this.f32384d == 0 && this.f32385e == 0) {
                throw new IllegalStateException("Center inside requires calling resize with positive width and height.");
            } else {
                if (this.f32397q == null) {
                    this.f32397q = u.f.NORMAL;
                }
                x xVar = r2;
                x xVar2 = new x(this.f32381a, this.f32382b, this.f32383c, this.f32395o, this.f32384d, this.f32385e, this.f32386f, this.f32388h, this.f32387g, this.f32389i, this.f32390j, this.f32391k, this.f32392l, this.f32393m, this.f32394n, this.f32396p, this.f32397q);
                return xVar;
            }
        }

        public b b(int i10) {
            if (!this.f32388h) {
                this.f32386f = true;
                this.f32387g = i10;
                return this;
            }
            throw new IllegalStateException("Center crop can not be used after calling centerInside");
        }

        public b c() {
            if (!this.f32386f) {
                this.f32388h = true;
                return this;
            }
            throw new IllegalStateException("Center inside can not be used after calling centerCrop");
        }

        /* access modifiers changed from: package-private */
        public boolean d() {
            return (this.f32381a == null && this.f32382b == 0) ? false : true;
        }

        /* access modifiers changed from: package-private */
        public boolean e() {
            return (this.f32384d == 0 && this.f32385e == 0) ? false : true;
        }

        public b f() {
            if (this.f32385e == 0 && this.f32384d == 0) {
                throw new IllegalStateException("onlyScaleDown can not be applied without resize");
            }
            this.f32389i = true;
            return this;
        }

        public b g(int i10, int i11) {
            if (i10 < 0) {
                throw new IllegalArgumentException("Width must be positive number or 0.");
            } else if (i11 < 0) {
                throw new IllegalArgumentException("Height must be positive number or 0.");
            } else if (i11 == 0 && i10 == 0) {
                throw new IllegalArgumentException("At least one dimension has to be positive number.");
            } else {
                this.f32384d = i10;
                this.f32385e = i11;
                return this;
            }
        }

        public b h(float f10) {
            this.f32390j = f10;
            return this;
        }

        public b i(@Nullable String str) {
            this.f32383c = str;
            return this;
        }

        public b j(@NonNull f0 f0Var) {
            if (f0Var == null) {
                throw new IllegalArgumentException("Transformation must not be null.");
            } else if (f0Var.a() != null) {
                if (this.f32395o == null) {
                    this.f32395o = new ArrayList(2);
                }
                this.f32395o.add(f0Var);
                return this;
            } else {
                throw new IllegalArgumentException("Transformation key must not be null.");
            }
        }
    }

    /* access modifiers changed from: package-private */
    public String a() {
        Uri uri = this.f32364d;
        if (uri != null) {
            return String.valueOf(uri.getPath());
        }
        return Integer.toHexString(this.f32365e);
    }

    /* access modifiers changed from: package-private */
    public boolean b() {
        return this.f32367g != null;
    }

    public boolean c() {
        return (this.f32368h == 0 && this.f32369i == 0) ? false : true;
    }

    /* access modifiers changed from: package-private */
    public String d() {
        long nanoTime = System.nanoTime() - this.f32362b;
        if (nanoTime > f32360u) {
            return g() + '+' + TimeUnit.NANOSECONDS.toSeconds(nanoTime) + 's';
        }
        return g() + '+' + TimeUnit.NANOSECONDS.toMillis(nanoTime) + "ms";
    }

    /* access modifiers changed from: package-private */
    public boolean e() {
        return c() || this.f32374n != 0.0f;
    }

    /* access modifiers changed from: package-private */
    public boolean f() {
        return e() || b();
    }

    /* access modifiers changed from: package-private */
    public String g() {
        return "[R" + this.f32361a + ']';
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("Request{");
        int i10 = this.f32365e;
        if (i10 > 0) {
            sb2.append(i10);
        } else {
            sb2.append(this.f32364d);
        }
        List<f0> list = this.f32367g;
        if (list != null && !list.isEmpty()) {
            for (f0 a10 : this.f32367g) {
                sb2.append(' ');
                sb2.append(a10.a());
            }
        }
        if (this.f32366f != null) {
            sb2.append(" stableKey(");
            sb2.append(this.f32366f);
            sb2.append(')');
        }
        if (this.f32368h > 0) {
            sb2.append(" resize(");
            sb2.append(this.f32368h);
            sb2.append(',');
            sb2.append(this.f32369i);
            sb2.append(')');
        }
        if (this.f32370j) {
            sb2.append(" centerCrop");
        }
        if (this.f32372l) {
            sb2.append(" centerInside");
        }
        if (this.f32374n != 0.0f) {
            sb2.append(" rotation(");
            sb2.append(this.f32374n);
            if (this.f32377q) {
                sb2.append(" @ ");
                sb2.append(this.f32375o);
                sb2.append(',');
                sb2.append(this.f32376p);
            }
            sb2.append(')');
        }
        if (this.f32378r) {
            sb2.append(" purgeable");
        }
        if (this.f32379s != null) {
            sb2.append(' ');
            sb2.append(this.f32379s);
        }
        sb2.append('}');
        return sb2.toString();
    }

    private x(Uri uri, int i10, String str, List<f0> list, int i11, int i12, boolean z10, boolean z11, int i13, boolean z12, float f10, float f11, float f12, boolean z13, boolean z14, Bitmap.Config config, u.f fVar) {
        this.f32364d = uri;
        this.f32365e = i10;
        this.f32366f = str;
        if (list == null) {
            this.f32367g = null;
        } else {
            this.f32367g = Collections.unmodifiableList(list);
        }
        this.f32368h = i11;
        this.f32369i = i12;
        this.f32370j = z10;
        this.f32372l = z11;
        this.f32371k = i13;
        this.f32373m = z12;
        this.f32374n = f10;
        this.f32375o = f11;
        this.f32376p = f12;
        this.f32377q = z13;
        this.f32378r = z14;
        this.f32379s = config;
        this.f32380t = fVar;
    }
}
