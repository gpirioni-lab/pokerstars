package f6;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.i;
import com.bumptech.glide.j;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import r5.f;
import r5.l;

class g {

    /* renamed from: a  reason: collision with root package name */
    private final q5.a f11326a;

    /* renamed from: b  reason: collision with root package name */
    private final Handler f11327b;

    /* renamed from: c  reason: collision with root package name */
    private final List<b> f11328c;

    /* renamed from: d  reason: collision with root package name */
    final j f11329d;

    /* renamed from: e  reason: collision with root package name */
    private final v5.d f11330e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f11331f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f11332g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f11333h;

    /* renamed from: i  reason: collision with root package name */
    private i<Bitmap> f11334i;

    /* renamed from: j  reason: collision with root package name */
    private a f11335j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f11336k;

    /* renamed from: l  reason: collision with root package name */
    private a f11337l;

    /* renamed from: m  reason: collision with root package name */
    private Bitmap f11338m;

    /* renamed from: n  reason: collision with root package name */
    private l<Bitmap> f11339n;

    /* renamed from: o  reason: collision with root package name */
    private a f11340o;
    @Nullable

    /* renamed from: p  reason: collision with root package name */
    private d f11341p;

    /* renamed from: q  reason: collision with root package name */
    private int f11342q;

    /* renamed from: r  reason: collision with root package name */
    private int f11343r;

    /* renamed from: s  reason: collision with root package name */
    private int f11344s;

    @VisibleForTesting
    static class a extends k6.c<Bitmap> {

        /* renamed from: d  reason: collision with root package name */
        private final Handler f11345d;

        /* renamed from: e  reason: collision with root package name */
        final int f11346e;

        /* renamed from: f  reason: collision with root package name */
        private final long f11347f;

        /* renamed from: g  reason: collision with root package name */
        private Bitmap f11348g;

        a(Handler handler, int i10, long j10) {
            this.f11345d = handler;
            this.f11346e = i10;
            this.f11347f = j10;
        }

        public void c(@Nullable Drawable drawable) {
            this.f11348g = null;
        }

        /* access modifiers changed from: package-private */
        public Bitmap h() {
            return this.f11348g;
        }

        /* renamed from: i */
        public void b(@NonNull Bitmap bitmap, @Nullable l6.b<? super Bitmap> bVar) {
            this.f11348g = bitmap;
            this.f11345d.sendMessageAtTime(this.f11345d.obtainMessage(1, this), this.f11347f);
        }
    }

    public interface b {
        void a();
    }

    private class c implements Handler.Callback {
        c() {
        }

        public boolean handleMessage(Message message) {
            int i10 = message.what;
            if (i10 == 1) {
                g.this.m((a) message.obj);
                return true;
            } else if (i10 != 2) {
                return false;
            } else {
                g.this.f11329d.k((a) message.obj);
                return false;
            }
        }
    }

    @VisibleForTesting
    interface d {
        void a();
    }

    g(com.bumptech.glide.b bVar, q5.a aVar, int i10, int i11, l<Bitmap> lVar, Bitmap bitmap) {
        this(bVar.f(), com.bumptech.glide.b.t(bVar.h()), aVar, (Handler) null, i(com.bumptech.glide.b.t(bVar.h()), i10, i11), lVar, bitmap);
    }

    private static f g() {
        return new m6.b(Double.valueOf(Math.random()));
    }

    private static i<Bitmap> i(j jVar, int i10, int i11) {
        return jVar.i().a(((com.bumptech.glide.request.f) ((com.bumptech.glide.request.f) com.bumptech.glide.request.f.j0(u5.j.f15482b).h0(true)).b0(true)).S(i10, i11));
    }

    private void l() {
        boolean z10;
        if (this.f11331f && !this.f11332g) {
            if (this.f11333h) {
                if (this.f11340o == null) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                n6.j.a(z10, "Pending target must be null when starting from the first frame");
                this.f11326a.g();
                this.f11333h = false;
            }
            a aVar = this.f11340o;
            if (aVar != null) {
                this.f11340o = null;
                m(aVar);
                return;
            }
            this.f11332g = true;
            long uptimeMillis = SystemClock.uptimeMillis() + ((long) this.f11326a.f());
            this.f11326a.c();
            this.f11337l = new a(this.f11327b, this.f11326a.h(), uptimeMillis);
            this.f11334i.a(com.bumptech.glide.request.f.k0(g())).w0(this.f11326a).q0(this.f11337l);
        }
    }

    private void n() {
        Bitmap bitmap = this.f11338m;
        if (bitmap != null) {
            this.f11330e.b(bitmap);
            this.f11338m = null;
        }
    }

    private void p() {
        if (!this.f11331f) {
            this.f11331f = true;
            this.f11336k = false;
            l();
        }
    }

    private void q() {
        this.f11331f = false;
    }

    /* access modifiers changed from: package-private */
    public void a() {
        this.f11328c.clear();
        n();
        q();
        a aVar = this.f11335j;
        if (aVar != null) {
            this.f11329d.k(aVar);
            this.f11335j = null;
        }
        a aVar2 = this.f11337l;
        if (aVar2 != null) {
            this.f11329d.k(aVar2);
            this.f11337l = null;
        }
        a aVar3 = this.f11340o;
        if (aVar3 != null) {
            this.f11329d.k(aVar3);
            this.f11340o = null;
        }
        this.f11326a.clear();
        this.f11336k = true;
    }

    /* access modifiers changed from: package-private */
    public ByteBuffer b() {
        return this.f11326a.getData().asReadOnlyBuffer();
    }

    /* access modifiers changed from: package-private */
    public Bitmap c() {
        a aVar = this.f11335j;
        return aVar != null ? aVar.h() : this.f11338m;
    }

    /* access modifiers changed from: package-private */
    public int d() {
        a aVar = this.f11335j;
        if (aVar != null) {
            return aVar.f11346e;
        }
        return -1;
    }

    /* access modifiers changed from: package-private */
    public Bitmap e() {
        return this.f11338m;
    }

    /* access modifiers changed from: package-private */
    public int f() {
        return this.f11326a.d();
    }

    /* access modifiers changed from: package-private */
    public int h() {
        return this.f11344s;
    }

    /* access modifiers changed from: package-private */
    public int j() {
        return this.f11326a.a() + this.f11342q;
    }

    /* access modifiers changed from: package-private */
    public int k() {
        return this.f11343r;
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    public void m(a aVar) {
        d dVar = this.f11341p;
        if (dVar != null) {
            dVar.a();
        }
        this.f11332g = false;
        if (this.f11336k) {
            this.f11327b.obtainMessage(2, aVar).sendToTarget();
        } else if (!this.f11331f) {
            this.f11340o = aVar;
        } else {
            if (aVar.h() != null) {
                n();
                a aVar2 = this.f11335j;
                this.f11335j = aVar;
                for (int size = this.f11328c.size() - 1; size >= 0; size--) {
                    this.f11328c.get(size).a();
                }
                if (aVar2 != null) {
                    this.f11327b.obtainMessage(2, aVar2).sendToTarget();
                }
            }
            l();
        }
    }

    /* JADX WARNING: type inference failed for: r3v0, types: [r5.l, r5.l<android.graphics.Bitmap>, java.lang.Object] */
    /* access modifiers changed from: package-private */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void o(r5.l<android.graphics.Bitmap> r3, android.graphics.Bitmap r4) {
        /*
            r2 = this;
            java.lang.Object r0 = n6.j.d(r3)
            r5.l r0 = (r5.l) r0
            r2.f11339n = r0
            java.lang.Object r0 = n6.j.d(r4)
            android.graphics.Bitmap r0 = (android.graphics.Bitmap) r0
            r2.f11338m = r0
            com.bumptech.glide.i<android.graphics.Bitmap> r0 = r2.f11334i
            com.bumptech.glide.request.f r1 = new com.bumptech.glide.request.f
            r1.<init>()
            com.bumptech.glide.request.a r3 = r1.f0(r3)
            com.bumptech.glide.i r3 = r0.a(r3)
            r2.f11334i = r3
            int r3 = n6.k.g(r4)
            r2.f11342q = r3
            int r3 = r4.getWidth()
            r2.f11343r = r3
            int r3 = r4.getHeight()
            r2.f11344s = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: f6.g.o(r5.l, android.graphics.Bitmap):void");
    }

    /* access modifiers changed from: package-private */
    public void r(b bVar) {
        if (this.f11336k) {
            throw new IllegalStateException("Cannot subscribe to a cleared frame loader");
        } else if (!this.f11328c.contains(bVar)) {
            boolean isEmpty = this.f11328c.isEmpty();
            this.f11328c.add(bVar);
            if (isEmpty) {
                p();
            }
        } else {
            throw new IllegalStateException("Cannot subscribe twice in a row");
        }
    }

    /* access modifiers changed from: package-private */
    public void s(b bVar) {
        this.f11328c.remove(bVar);
        if (this.f11328c.isEmpty()) {
            q();
        }
    }

    g(v5.d dVar, j jVar, q5.a aVar, Handler handler, i<Bitmap> iVar, l<Bitmap> lVar, Bitmap bitmap) {
        this.f11328c = new ArrayList();
        this.f11329d = jVar;
        handler = handler == null ? new Handler(Looper.getMainLooper(), new c()) : handler;
        this.f11330e = dVar;
        this.f11327b = handler;
        this.f11334i = iVar;
        this.f11326a = aVar;
        o(lVar, bitmap);
    }
}
