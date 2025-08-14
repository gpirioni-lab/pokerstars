package com.bumptech.glide.request;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import b6.i;
import b6.q;
import com.bumptech.glide.f;
import com.bumptech.glide.request.a;
import java.util.Map;
import n6.b;
import n6.k;
import r5.h;
import r5.l;
import u5.j;

public abstract class a<T extends a<T>> implements Cloneable {

    /* renamed from: a  reason: collision with root package name */
    private int f8902a;

    /* renamed from: b  reason: collision with root package name */
    private float f8903b = 1.0f;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    private j f8904c = j.f15485e;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    private f f8905d = f.NORMAL;
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    private Drawable f8906e;

    /* renamed from: f  reason: collision with root package name */
    private int f8907f;
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    private Drawable f8908g;

    /* renamed from: h  reason: collision with root package name */
    private int f8909h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f8910i = true;

    /* renamed from: j  reason: collision with root package name */
    private int f8911j = -1;

    /* renamed from: k  reason: collision with root package name */
    private int f8912k = -1;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    private r5.f f8913l = m6.a.c();

    /* renamed from: m  reason: collision with root package name */
    private boolean f8914m;

    /* renamed from: n  reason: collision with root package name */
    private boolean f8915n = true;
    @Nullable

    /* renamed from: o  reason: collision with root package name */
    private Drawable f8916o;

    /* renamed from: p  reason: collision with root package name */
    private int f8917p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    private h f8918q = new h();
    @NonNull

    /* renamed from: r  reason: collision with root package name */
    private Map<Class<?>, l<?>> f8919r = new b();
    @NonNull

    /* renamed from: s  reason: collision with root package name */
    private Class<?> f8920s = Object.class;

    /* renamed from: t  reason: collision with root package name */
    private boolean f8921t;
    @Nullable

    /* renamed from: u  reason: collision with root package name */
    private Resources.Theme f8922u;

    /* renamed from: v  reason: collision with root package name */
    private boolean f8923v;

    /* renamed from: w  reason: collision with root package name */
    private boolean f8924w;

    /* renamed from: x  reason: collision with root package name */
    private boolean f8925x;

    /* renamed from: y  reason: collision with root package name */
    private boolean f8926y = true;

    /* renamed from: z  reason: collision with root package name */
    private boolean f8927z;

    private boolean G(int i10) {
        return H(this.f8902a, i10);
    }

    private static boolean H(int i10, int i11) {
        return (i10 & i11) != 0;
    }

    /* JADX WARNING: type inference failed for: r3v0, types: [r5.l, r5.l<android.graphics.Bitmap>] */
    /* JADX WARNING: Unknown variable types count: 1 */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private T Q(@androidx.annotation.NonNull b6.l r2, @androidx.annotation.NonNull r5.l<android.graphics.Bitmap> r3) {
        /*
            r1 = this;
            r0 = 0
            com.bumptech.glide.request.a r2 = r1.V(r2, r3, r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.a.Q(b6.l, r5.l):com.bumptech.glide.request.a");
    }

    /* JADX WARNING: type inference failed for: r3v0, types: [r5.l, r5.l<android.graphics.Bitmap>] */
    /* JADX WARNING: Unknown variable types count: 1 */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private T U(@androidx.annotation.NonNull b6.l r2, @androidx.annotation.NonNull r5.l<android.graphics.Bitmap> r3) {
        /*
            r1 = this;
            r0 = 1
            com.bumptech.glide.request.a r2 = r1.V(r2, r3, r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.a.U(b6.l, r5.l):com.bumptech.glide.request.a");
    }

    /* JADX WARNING: type inference failed for: r2v0, types: [r5.l, r5.l<android.graphics.Bitmap>] */
    /* JADX WARNING: Unknown variable types count: 1 */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private T V(@androidx.annotation.NonNull b6.l r1, @androidx.annotation.NonNull r5.l<android.graphics.Bitmap> r2, boolean r3) {
        /*
            r0 = this;
            if (r3 == 0) goto L_0x0007
            com.bumptech.glide.request.a r1 = r0.d0(r1, r2)
            goto L_0x000b
        L_0x0007:
            com.bumptech.glide.request.a r1 = r0.R(r1, r2)
        L_0x000b:
            r2 = 1
            r1.f8926y = r2
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.a.V(b6.l, r5.l, boolean):com.bumptech.glide.request.a");
    }

    private T W() {
        return this;
    }

    @NonNull
    private T X() {
        if (!this.f8921t) {
            return W();
        }
        throw new IllegalStateException("You cannot modify locked T, consider clone()");
    }

    @NonNull
    public final Map<Class<?>, l<?>> A() {
        return this.f8919r;
    }

    public final boolean B() {
        return this.f8927z;
    }

    public final boolean C() {
        return this.f8924w;
    }

    public final boolean D() {
        return this.f8910i;
    }

    public final boolean E() {
        return G(8);
    }

    /* access modifiers changed from: package-private */
    public boolean F() {
        return this.f8926y;
    }

    public final boolean I() {
        return this.f8915n;
    }

    public final boolean J() {
        return this.f8914m;
    }

    public final boolean K() {
        return G(2048);
    }

    public final boolean L() {
        return k.r(this.f8912k, this.f8911j);
    }

    @NonNull
    public T M() {
        this.f8921t = true;
        return W();
    }

    @NonNull
    public T N() {
        return R(b6.l.f8157e, new i());
    }

    @NonNull
    public T O() {
        return Q(b6.l.f8156d, new b6.j());
    }

    @NonNull
    public T P() {
        return Q(b6.l.f8155c, new q());
    }

    /* JADX WARNING: type inference failed for: r3v0, types: [r5.l, r5.l<android.graphics.Bitmap>] */
    /* access modifiers changed from: package-private */
    /* JADX WARNING: Unknown variable types count: 1 */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final T R(@androidx.annotation.NonNull b6.l r2, @androidx.annotation.NonNull r5.l<android.graphics.Bitmap> r3) {
        /*
            r1 = this;
            boolean r0 = r1.f8923v
            if (r0 == 0) goto L_0x000d
            com.bumptech.glide.request.a r0 = r1.clone()
            com.bumptech.glide.request.a r2 = r0.R(r2, r3)
            return r2
        L_0x000d:
            r1.h(r2)
            r2 = 0
            com.bumptech.glide.request.a r2 = r1.g0(r3, r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.a.R(b6.l, r5.l):com.bumptech.glide.request.a");
    }

    @NonNull
    public T S(int i10, int i11) {
        if (this.f8923v) {
            return clone().S(i10, i11);
        }
        this.f8912k = i10;
        this.f8911j = i11;
        this.f8902a |= 512;
        return X();
    }

    @NonNull
    public T T(@NonNull f fVar) {
        if (this.f8923v) {
            return clone().T(fVar);
        }
        this.f8905d = (f) n6.j.d(fVar);
        this.f8902a |= 8;
        return X();
    }

    /* JADX WARNING: type inference failed for: r2v0, types: [r5.g<Y>, r5.g, java.lang.Object] */
    /* JADX WARNING: Unknown variable types count: 1 */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public <Y> T Y(@androidx.annotation.NonNull r5.g<Y> r2, @androidx.annotation.NonNull Y r3) {
        /*
            r1 = this;
            boolean r0 = r1.f8923v
            if (r0 == 0) goto L_0x000d
            com.bumptech.glide.request.a r0 = r1.clone()
            com.bumptech.glide.request.a r2 = r0.Y(r2, r3)
            return r2
        L_0x000d:
            n6.j.d(r2)
            n6.j.d(r3)
            r5.h r0 = r1.f8918q
            r0.e(r2, r3)
            com.bumptech.glide.request.a r2 = r1.X()
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.a.Y(r5.g, java.lang.Object):com.bumptech.glide.request.a");
    }

    @NonNull
    public T Z(@NonNull r5.f fVar) {
        if (this.f8923v) {
            return clone().Z(fVar);
        }
        this.f8913l = (r5.f) n6.j.d(fVar);
        this.f8902a |= 1024;
        return X();
    }

    @NonNull
    public T a(@NonNull a<?> aVar) {
        if (this.f8923v) {
            return clone().a(aVar);
        }
        if (H(aVar.f8902a, 2)) {
            this.f8903b = aVar.f8903b;
        }
        if (H(aVar.f8902a, 262144)) {
            this.f8924w = aVar.f8924w;
        }
        if (H(aVar.f8902a, 1048576)) {
            this.f8927z = aVar.f8927z;
        }
        if (H(aVar.f8902a, 4)) {
            this.f8904c = aVar.f8904c;
        }
        if (H(aVar.f8902a, 8)) {
            this.f8905d = aVar.f8905d;
        }
        if (H(aVar.f8902a, 16)) {
            this.f8906e = aVar.f8906e;
            this.f8907f = 0;
            this.f8902a &= -33;
        }
        if (H(aVar.f8902a, 32)) {
            this.f8907f = aVar.f8907f;
            this.f8906e = null;
            this.f8902a &= -17;
        }
        if (H(aVar.f8902a, 64)) {
            this.f8908g = aVar.f8908g;
            this.f8909h = 0;
            this.f8902a &= -129;
        }
        if (H(aVar.f8902a, 128)) {
            this.f8909h = aVar.f8909h;
            this.f8908g = null;
            this.f8902a &= -65;
        }
        if (H(aVar.f8902a, 256)) {
            this.f8910i = aVar.f8910i;
        }
        if (H(aVar.f8902a, 512)) {
            this.f8912k = aVar.f8912k;
            this.f8911j = aVar.f8911j;
        }
        if (H(aVar.f8902a, 1024)) {
            this.f8913l = aVar.f8913l;
        }
        if (H(aVar.f8902a, 4096)) {
            this.f8920s = aVar.f8920s;
        }
        if (H(aVar.f8902a, 8192)) {
            this.f8916o = aVar.f8916o;
            this.f8917p = 0;
            this.f8902a &= -16385;
        }
        if (H(aVar.f8902a, 16384)) {
            this.f8917p = aVar.f8917p;
            this.f8916o = null;
            this.f8902a &= -8193;
        }
        if (H(aVar.f8902a, 32768)) {
            this.f8922u = aVar.f8922u;
        }
        if (H(aVar.f8902a, 65536)) {
            this.f8915n = aVar.f8915n;
        }
        if (H(aVar.f8902a, 131072)) {
            this.f8914m = aVar.f8914m;
        }
        if (H(aVar.f8902a, 2048)) {
            this.f8919r.putAll(aVar.f8919r);
            this.f8926y = aVar.f8926y;
        }
        if (H(aVar.f8902a, 524288)) {
            this.f8925x = aVar.f8925x;
        }
        if (!this.f8915n) {
            this.f8919r.clear();
            this.f8914m = false;
            this.f8902a = this.f8902a & -2049 & -131073;
            this.f8926y = true;
        }
        this.f8902a |= aVar.f8902a;
        this.f8918q.d(aVar.f8918q);
        return X();
    }

    @NonNull
    public T a0(float f10) {
        if (this.f8923v) {
            return clone().a0(f10);
        }
        if (f10 < 0.0f || f10 > 1.0f) {
            throw new IllegalArgumentException("sizeMultiplier must be between 0 and 1");
        }
        this.f8903b = f10;
        this.f8902a |= 2;
        return X();
    }

    @NonNull
    public T b() {
        if (!this.f8921t || this.f8923v) {
            this.f8923v = true;
            return M();
        }
        throw new IllegalStateException("You cannot auto lock an already locked options object, try clone() first");
    }

    @NonNull
    public T b0(boolean z10) {
        if (this.f8923v) {
            return clone().b0(true);
        }
        this.f8910i = !z10;
        this.f8902a |= 256;
        return X();
    }

    /* renamed from: c */
    public T clone() {
        try {
            T t10 = (a) super.clone();
            h hVar = new h();
            t10.f8918q = hVar;
            hVar.d(this.f8918q);
            b bVar = new b();
            t10.f8919r = bVar;
            bVar.putAll(this.f8919r);
            t10.f8921t = false;
            t10.f8923v = false;
            return t10;
        } catch (CloneNotSupportedException e10) {
            throw new RuntimeException(e10);
        }
    }

    @NonNull
    public T c0(int i10) {
        return Y(z5.a.f16407b, Integer.valueOf(i10));
    }

    /* JADX WARNING: type inference failed for: r3v0, types: [r5.l, r5.l<android.graphics.Bitmap>] */
    /* access modifiers changed from: package-private */
    /* JADX WARNING: Unknown variable types count: 1 */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final T d0(@androidx.annotation.NonNull b6.l r2, @androidx.annotation.NonNull r5.l<android.graphics.Bitmap> r3) {
        /*
            r1 = this;
            boolean r0 = r1.f8923v
            if (r0 == 0) goto L_0x000d
            com.bumptech.glide.request.a r0 = r1.clone()
            com.bumptech.glide.request.a r2 = r0.d0(r2, r3)
            return r2
        L_0x000d:
            r1.h(r2)
            com.bumptech.glide.request.a r2 = r1.f0(r3)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.a.d0(b6.l, r5.l):com.bumptech.glide.request.a");
    }

    @NonNull
    public T e(@NonNull Class<?> cls) {
        if (this.f8923v) {
            return clone().e(cls);
        }
        this.f8920s = (Class) n6.j.d(cls);
        this.f8902a |= 4096;
        return X();
    }

    /* JADX WARNING: type inference failed for: r2v0, types: [java.lang.Class<Y>, java.lang.Object, java.lang.Class] */
    /* JADX WARNING: type inference failed for: r3v0, types: [r5.l, java.lang.Object, r5.l<Y>] */
    /* access modifiers changed from: package-private */
    /* JADX WARNING: Unknown variable types count: 2 */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public <Y> T e0(@androidx.annotation.NonNull java.lang.Class<Y> r2, @androidx.annotation.NonNull r5.l<Y> r3, boolean r4) {
        /*
            r1 = this;
            boolean r0 = r1.f8923v
            if (r0 == 0) goto L_0x000d
            com.bumptech.glide.request.a r0 = r1.clone()
            com.bumptech.glide.request.a r2 = r0.e0(r2, r3, r4)
            return r2
        L_0x000d:
            n6.j.d(r2)
            n6.j.d(r3)
            java.util.Map<java.lang.Class<?>, r5.l<?>> r0 = r1.f8919r
            r0.put(r2, r3)
            int r2 = r1.f8902a
            r2 = r2 | 2048(0x800, float:2.87E-42)
            r3 = 1
            r1.f8915n = r3
            r0 = 65536(0x10000, float:9.18355E-41)
            r2 = r2 | r0
            r1.f8902a = r2
            r0 = 0
            r1.f8926y = r0
            if (r4 == 0) goto L_0x0030
            r4 = 131072(0x20000, float:1.83671E-40)
            r2 = r2 | r4
            r1.f8902a = r2
            r1.f8914m = r3
        L_0x0030:
            com.bumptech.glide.request.a r2 = r1.X()
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.a.e0(java.lang.Class, r5.l, boolean):com.bumptech.glide.request.a");
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (Float.compare(aVar.f8903b, this.f8903b) == 0 && this.f8907f == aVar.f8907f && k.c(this.f8906e, aVar.f8906e) && this.f8909h == aVar.f8909h && k.c(this.f8908g, aVar.f8908g) && this.f8917p == aVar.f8917p && k.c(this.f8916o, aVar.f8916o) && this.f8910i == aVar.f8910i && this.f8911j == aVar.f8911j && this.f8912k == aVar.f8912k && this.f8914m == aVar.f8914m && this.f8915n == aVar.f8915n && this.f8924w == aVar.f8924w && this.f8925x == aVar.f8925x && this.f8904c.equals(aVar.f8904c) && this.f8905d == aVar.f8905d && this.f8918q.equals(aVar.f8918q) && this.f8919r.equals(aVar.f8919r) && this.f8920s.equals(aVar.f8920s) && k.c(this.f8913l, aVar.f8913l) && k.c(this.f8922u, aVar.f8922u)) {
            return true;
        }
        return false;
    }

    @NonNull
    public T f(@NonNull j jVar) {
        if (this.f8923v) {
            return clone().f(jVar);
        }
        this.f8904c = (j) n6.j.d(jVar);
        this.f8902a |= 4;
        return X();
    }

    /* JADX WARNING: type inference failed for: r2v0, types: [r5.l, r5.l<android.graphics.Bitmap>] */
    /* JADX WARNING: Unknown variable types count: 1 */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public T f0(@androidx.annotation.NonNull r5.l<android.graphics.Bitmap> r2) {
        /*
            r1 = this;
            r0 = 1
            com.bumptech.glide.request.a r2 = r1.g0(r2, r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.a.f0(r5.l):com.bumptech.glide.request.a");
    }

    /* JADX WARNING: type inference failed for: r3v0, types: [r5.l, r5.l<android.graphics.Bitmap>] */
    /* access modifiers changed from: package-private */
    /* JADX WARNING: Unknown variable types count: 1 */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public T g0(@androidx.annotation.NonNull r5.l<android.graphics.Bitmap> r3, boolean r4) {
        /*
            r2 = this;
            boolean r0 = r2.f8923v
            if (r0 == 0) goto L_0x000d
            com.bumptech.glide.request.a r0 = r2.clone()
            com.bumptech.glide.request.a r3 = r0.g0(r3, r4)
            return r3
        L_0x000d:
            b6.o r0 = new b6.o
            r0.<init>(r3, r4)
            java.lang.Class<android.graphics.Bitmap> r1 = android.graphics.Bitmap.class
            r2.e0(r1, r3, r4)
            java.lang.Class<android.graphics.drawable.Drawable> r1 = android.graphics.drawable.Drawable.class
            r2.e0(r1, r0, r4)
            java.lang.Class<android.graphics.drawable.BitmapDrawable> r1 = android.graphics.drawable.BitmapDrawable.class
            r5.l r0 = r0.c()
            r2.e0(r1, r0, r4)
            java.lang.Class<f6.c> r0 = f6.c.class
            f6.f r1 = new f6.f
            r1.<init>(r3)
            r2.e0(r0, r1, r4)
            com.bumptech.glide.request.a r3 = r2.X()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.a.g0(r5.l, boolean):com.bumptech.glide.request.a");
    }

    @NonNull
    public T h(@NonNull b6.l lVar) {
        return Y(b6.l.f8160h, n6.j.d(lVar));
    }

    @NonNull
    public T h0(boolean z10) {
        if (this.f8923v) {
            return clone().h0(z10);
        }
        this.f8927z = z10;
        this.f8902a |= 1048576;
        return X();
    }

    public int hashCode() {
        return k.m(this.f8922u, k.m(this.f8913l, k.m(this.f8920s, k.m(this.f8919r, k.m(this.f8918q, k.m(this.f8905d, k.m(this.f8904c, k.n(this.f8925x, k.n(this.f8924w, k.n(this.f8915n, k.n(this.f8914m, k.l(this.f8912k, k.l(this.f8911j, k.n(this.f8910i, k.m(this.f8916o, k.l(this.f8917p, k.m(this.f8908g, k.l(this.f8909h, k.m(this.f8906e, k.l(this.f8907f, k.j(this.f8903b)))))))))))))))))))));
    }

    @NonNull
    public T i(int i10) {
        if (this.f8923v) {
            return clone().i(i10);
        }
        this.f8917p = i10;
        this.f8916o = null;
        this.f8902a = (this.f8902a | 16384) & -8193;
        return X();
    }

    @NonNull
    public T j() {
        return U(b6.l.f8155c, new q());
    }

    @NonNull
    public final j k() {
        return this.f8904c;
    }

    public final int l() {
        return this.f8907f;
    }

    @Nullable
    public final Drawable m() {
        return this.f8906e;
    }

    @Nullable
    public final Drawable n() {
        return this.f8916o;
    }

    public final int o() {
        return this.f8917p;
    }

    public final boolean p() {
        return this.f8925x;
    }

    @NonNull
    public final h q() {
        return this.f8918q;
    }

    public final int r() {
        return this.f8911j;
    }

    public final int s() {
        return this.f8912k;
    }

    @Nullable
    public final Drawable t() {
        return this.f8908g;
    }

    public final int u() {
        return this.f8909h;
    }

    @NonNull
    public final f v() {
        return this.f8905d;
    }

    @NonNull
    public final Class<?> w() {
        return this.f8920s;
    }

    @NonNull
    public final r5.f x() {
        return this.f8913l;
    }

    public final float y() {
        return this.f8903b;
    }

    @Nullable
    public final Resources.Theme z() {
        return this.f8922u;
    }
}
