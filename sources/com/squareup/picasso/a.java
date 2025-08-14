package com.squareup.picasso;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import com.squareup.picasso.u;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

abstract class a<T> {

    /* renamed from: a  reason: collision with root package name */
    final u f32193a;

    /* renamed from: b  reason: collision with root package name */
    final x f32194b;

    /* renamed from: c  reason: collision with root package name */
    final WeakReference<T> f32195c;

    /* renamed from: d  reason: collision with root package name */
    final boolean f32196d;

    /* renamed from: e  reason: collision with root package name */
    final int f32197e;

    /* renamed from: f  reason: collision with root package name */
    final int f32198f;

    /* renamed from: g  reason: collision with root package name */
    final int f32199g;

    /* renamed from: h  reason: collision with root package name */
    final Drawable f32200h;

    /* renamed from: i  reason: collision with root package name */
    final String f32201i;

    /* renamed from: j  reason: collision with root package name */
    final Object f32202j;

    /* renamed from: k  reason: collision with root package name */
    boolean f32203k;

    /* renamed from: l  reason: collision with root package name */
    boolean f32204l;

    /* renamed from: com.squareup.picasso.a$a  reason: collision with other inner class name */
    static class C0492a<M> extends WeakReference<M> {

        /* renamed from: a  reason: collision with root package name */
        final a f32205a;

        C0492a(a aVar, M m10, ReferenceQueue<? super M> referenceQueue) {
            super(m10, referenceQueue);
            this.f32205a = aVar;
        }
    }

    a(u uVar, T t10, x xVar, int i10, int i11, int i12, Drawable drawable, String str, Object obj, boolean z10) {
        C0492a aVar;
        this.f32193a = uVar;
        this.f32194b = xVar;
        if (t10 == null) {
            aVar = null;
        } else {
            aVar = new C0492a(this, t10, uVar.f32331k);
        }
        this.f32195c = aVar;
        this.f32197e = i10;
        this.f32198f = i11;
        this.f32196d = z10;
        this.f32199g = i12;
        this.f32200h = drawable;
        this.f32201i = str;
        this.f32202j = obj == null ? this : obj;
    }

    /* access modifiers changed from: package-private */
    public void a() {
        this.f32204l = true;
    }

    /* access modifiers changed from: package-private */
    public abstract void b(Bitmap bitmap, u.e eVar);

    /* access modifiers changed from: package-private */
    public abstract void c(Exception exc);

    /* access modifiers changed from: package-private */
    public String d() {
        return this.f32201i;
    }

    /* access modifiers changed from: package-private */
    public int e() {
        return this.f32197e;
    }

    /* access modifiers changed from: package-private */
    public int f() {
        return this.f32198f;
    }

    /* access modifiers changed from: package-private */
    public u g() {
        return this.f32193a;
    }

    /* access modifiers changed from: package-private */
    public u.f h() {
        return this.f32194b.f32380t;
    }

    /* access modifiers changed from: package-private */
    public x i() {
        return this.f32194b;
    }

    /* access modifiers changed from: package-private */
    public Object j() {
        return this.f32202j;
    }

    /* access modifiers changed from: package-private */
    public T k() {
        WeakReference<T> weakReference = this.f32195c;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    /* access modifiers changed from: package-private */
    public boolean l() {
        return this.f32204l;
    }

    /* access modifiers changed from: package-private */
    public boolean m() {
        return this.f32203k;
    }
}
