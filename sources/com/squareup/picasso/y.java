package com.squareup.picasso;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import com.squareup.picasso.u;
import com.squareup.picasso.x;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicInteger;

public class y {

    /* renamed from: m  reason: collision with root package name */
    private static final AtomicInteger f32398m = new AtomicInteger();

    /* renamed from: a  reason: collision with root package name */
    private final u f32399a;

    /* renamed from: b  reason: collision with root package name */
    private final x.b f32400b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f32401c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f32402d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f32403e = true;

    /* renamed from: f  reason: collision with root package name */
    private int f32404f;

    /* renamed from: g  reason: collision with root package name */
    private int f32405g;

    /* renamed from: h  reason: collision with root package name */
    private int f32406h;

    /* renamed from: i  reason: collision with root package name */
    private int f32407i;

    /* renamed from: j  reason: collision with root package name */
    private Drawable f32408j;

    /* renamed from: k  reason: collision with root package name */
    private Drawable f32409k;

    /* renamed from: l  reason: collision with root package name */
    private Object f32410l;

    y(u uVar, Uri uri, int i10) {
        if (!uVar.f32335o) {
            this.f32399a = uVar;
            this.f32400b = new x.b(uri, i10, uVar.f32332l);
            return;
        }
        throw new IllegalStateException("Picasso instance already shut down. Cannot submit new requests.");
    }

    private x e(long j10) {
        int andIncrement = f32398m.getAndIncrement();
        x a10 = this.f32400b.a();
        a10.f32361a = andIncrement;
        a10.f32362b = j10;
        boolean z10 = this.f32399a.f32334n;
        if (z10) {
            g0.u("Main", "created", a10.g(), a10.toString());
        }
        x u10 = this.f32399a.u(a10);
        if (u10 != a10) {
            u10.f32361a = andIncrement;
            u10.f32362b = j10;
            if (z10) {
                String d10 = u10.d();
                g0.u("Main", "changed", d10, "into " + u10);
            }
        }
        return u10;
    }

    private Drawable i() {
        int i10 = this.f32404f;
        if (i10 != 0) {
            return this.f32399a.f32325e.getDrawable(i10);
        }
        return this.f32408j;
    }

    public y a() {
        this.f32400b.b(17);
        return this;
    }

    public y b(int i10) {
        this.f32400b.b(i10);
        return this;
    }

    public y c() {
        this.f32400b.c();
        return this;
    }

    /* access modifiers changed from: package-private */
    public y d() {
        this.f32410l = null;
        return this;
    }

    public y f(int i10) {
        if (i10 == 0) {
            throw new IllegalArgumentException("Error image resource invalid.");
        } else if (this.f32409k == null) {
            this.f32405g = i10;
            return this;
        } else {
            throw new IllegalStateException("Error image already set.");
        }
    }

    public y g() {
        this.f32402d = true;
        return this;
    }

    public Bitmap h() throws IOException {
        long nanoTime = System.nanoTime();
        g0.d();
        if (this.f32402d) {
            throw new IllegalStateException("Fit cannot be used with get.");
        } else if (!this.f32400b.d()) {
            return null;
        } else {
            x e10 = e(nanoTime);
            l lVar = new l(this.f32399a, e10, this.f32406h, this.f32407i, this.f32410l, g0.h(e10, new StringBuilder()));
            u uVar = this.f32399a;
            return c.g(uVar, uVar.f32326f, uVar.f32327g, uVar.f32328h, lVar).t();
        }
    }

    /* access modifiers changed from: package-private */
    public Object j() {
        return this.f32410l;
    }

    public void k(ImageView imageView) {
        l(imageView, (e) null);
    }

    public void l(ImageView imageView, e eVar) {
        Bitmap q10;
        ImageView imageView2 = imageView;
        e eVar2 = eVar;
        long nanoTime = System.nanoTime();
        g0.c();
        if (imageView2 == null) {
            throw new IllegalArgumentException("Target must not be null.");
        } else if (!this.f32400b.d()) {
            this.f32399a.b(imageView2);
            if (this.f32403e) {
                v.d(imageView2, i());
            }
        } else {
            if (this.f32402d) {
                if (!this.f32400b.e()) {
                    int width = imageView.getWidth();
                    int height = imageView.getHeight();
                    if (width == 0 || height == 0) {
                        if (this.f32403e) {
                            v.d(imageView2, i());
                        }
                        this.f32399a.f(imageView2, new h(this, imageView2, eVar2));
                        return;
                    }
                    this.f32400b.g(width, height);
                } else {
                    throw new IllegalStateException("Fit cannot be used with resize.");
                }
            }
            x e10 = e(nanoTime);
            String g10 = g0.g(e10);
            if (!q.shouldReadFromMemoryCache(this.f32406h) || (q10 = this.f32399a.q(g10)) == null) {
                if (this.f32403e) {
                    v.d(imageView2, i());
                }
                this.f32399a.h(new m(this.f32399a, imageView, e10, this.f32406h, this.f32407i, this.f32405g, this.f32409k, g10, this.f32410l, eVar, this.f32401c));
                return;
            }
            this.f32399a.b(imageView2);
            u uVar = this.f32399a;
            Context context = uVar.f32325e;
            u.e eVar3 = u.e.MEMORY;
            v.c(imageView, context, q10, eVar3, this.f32401c, uVar.f32333m);
            if (this.f32399a.f32334n) {
                String g11 = e10.g();
                g0.u("Main", "completed", g11, "from " + eVar3);
            }
            if (eVar2 != null) {
                eVar.onSuccess();
            }
        }
    }

    public void m(@NonNull d0 d0Var) {
        Bitmap q10;
        long nanoTime = System.nanoTime();
        g0.c();
        if (d0Var == null) {
            throw new IllegalArgumentException("Target must not be null.");
        } else if (!this.f32402d) {
            Drawable drawable = null;
            if (!this.f32400b.d()) {
                this.f32399a.c(d0Var);
                if (this.f32403e) {
                    drawable = i();
                }
                d0Var.c(drawable);
                return;
            }
            x e10 = e(nanoTime);
            String g10 = g0.g(e10);
            if (!q.shouldReadFromMemoryCache(this.f32406h) || (q10 = this.f32399a.q(g10)) == null) {
                if (this.f32403e) {
                    drawable = i();
                }
                d0Var.c(drawable);
                this.f32399a.h(new e0(this.f32399a, d0Var, e10, this.f32406h, this.f32407i, this.f32409k, g10, this.f32410l, this.f32405g));
                return;
            }
            this.f32399a.c(d0Var);
            d0Var.a(q10, u.e.MEMORY);
        } else {
            throw new IllegalStateException("Fit cannot be used with a Target.");
        }
    }

    public y n(@NonNull q qVar, @NonNull q... qVarArr) {
        if (qVar != null) {
            this.f32406h = qVar.index | this.f32406h;
            if (qVarArr != null) {
                if (qVarArr.length > 0) {
                    int length = qVarArr.length;
                    int i10 = 0;
                    while (i10 < length) {
                        q qVar2 = qVarArr[i10];
                        if (qVar2 != null) {
                            this.f32406h = qVar2.index | this.f32406h;
                            i10++;
                        } else {
                            throw new IllegalArgumentException("Memory policy cannot be null.");
                        }
                    }
                }
                return this;
            }
            throw new IllegalArgumentException("Memory policy cannot be null.");
        }
        throw new IllegalArgumentException("Memory policy cannot be null.");
    }

    public y o(@NonNull r rVar, @NonNull r... rVarArr) {
        if (rVar != null) {
            this.f32407i = rVar.index | this.f32407i;
            if (rVarArr != null) {
                if (rVarArr.length > 0) {
                    int length = rVarArr.length;
                    int i10 = 0;
                    while (i10 < length) {
                        r rVar2 = rVarArr[i10];
                        if (rVar2 != null) {
                            this.f32407i = rVar2.index | this.f32407i;
                            i10++;
                        } else {
                            throw new IllegalArgumentException("Network policy cannot be null.");
                        }
                    }
                }
                return this;
            }
            throw new IllegalArgumentException("Network policy cannot be null.");
        }
        throw new IllegalArgumentException("Network policy cannot be null.");
    }

    public y p() {
        if (this.f32404f != 0) {
            throw new IllegalStateException("Placeholder resource already set.");
        } else if (this.f32408j == null) {
            this.f32403e = false;
            return this;
        } else {
            throw new IllegalStateException("Placeholder image already set.");
        }
    }

    public y q() {
        this.f32400b.f();
        return this;
    }

    public y r(int i10) {
        if (!this.f32403e) {
            throw new IllegalStateException("Already explicitly declared as no placeholder.");
        } else if (i10 == 0) {
            throw new IllegalArgumentException("Placeholder image resource invalid.");
        } else if (this.f32408j == null) {
            this.f32404f = i10;
            return this;
        } else {
            throw new IllegalStateException("Placeholder image already set.");
        }
    }

    public y s(@NonNull Drawable drawable) {
        if (!this.f32403e) {
            throw new IllegalStateException("Already explicitly declared as no placeholder.");
        } else if (this.f32404f == 0) {
            this.f32408j = drawable;
            return this;
        } else {
            throw new IllegalStateException("Placeholder image already set.");
        }
    }

    public y t(int i10, int i11) {
        this.f32400b.g(i10, i11);
        return this;
    }

    public y u(float f10) {
        this.f32400b.h(f10);
        return this;
    }

    public y v(@NonNull String str) {
        this.f32400b.i(str);
        return this;
    }

    public y w(@NonNull Object obj) {
        if (obj == null) {
            throw new IllegalArgumentException("Tag invalid.");
        } else if (this.f32410l == null) {
            this.f32410l = obj;
            return this;
        } else {
            throw new IllegalStateException("Tag already set.");
        }
    }

    public y x(@NonNull f0 f0Var) {
        this.f32400b.j(f0Var);
        return this;
    }

    /* access modifiers changed from: package-private */
    public y y() {
        this.f32402d = false;
        return this;
    }
}
