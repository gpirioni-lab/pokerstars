package androidx.dynamicanimation.animation;

import android.os.SystemClock;
import android.view.Choreographer;
import androidx.annotation.RequiresApi;
import androidx.collection.g;
import java.util.ArrayList;

class a {

    /* renamed from: g  reason: collision with root package name */
    public static final ThreadLocal<a> f5266g = new ThreadLocal<>();

    /* renamed from: a  reason: collision with root package name */
    private final g<b, Long> f5267a = new g<>();

    /* renamed from: b  reason: collision with root package name */
    final ArrayList<b> f5268b = new ArrayList<>();

    /* renamed from: c  reason: collision with root package name */
    private final C0066a f5269c = new C0066a();

    /* renamed from: d  reason: collision with root package name */
    private c f5270d;

    /* renamed from: e  reason: collision with root package name */
    long f5271e = 0;

    /* renamed from: f  reason: collision with root package name */
    private boolean f5272f = false;

    /* renamed from: androidx.dynamicanimation.animation.a$a  reason: collision with other inner class name */
    class C0066a {
        C0066a() {
        }

        /* access modifiers changed from: package-private */
        public void a() {
            a.this.f5271e = SystemClock.uptimeMillis();
            a aVar = a.this;
            aVar.c(aVar.f5271e);
            if (a.this.f5268b.size() > 0) {
                a.this.e().a();
            }
        }
    }

    interface b {
        boolean a(long j10);
    }

    static abstract class c {

        /* renamed from: a  reason: collision with root package name */
        final C0066a f5274a;

        c(C0066a aVar) {
            this.f5274a = aVar;
        }

        /* access modifiers changed from: package-private */
        public abstract void a();
    }

    @RequiresApi
    private static class d extends c {

        /* renamed from: b  reason: collision with root package name */
        private final Choreographer f5275b = Choreographer.getInstance();

        /* renamed from: c  reason: collision with root package name */
        private final Choreographer.FrameCallback f5276c = new C0067a();

        /* renamed from: androidx.dynamicanimation.animation.a$d$a  reason: collision with other inner class name */
        class C0067a implements Choreographer.FrameCallback {
            C0067a() {
            }

            public void doFrame(long j10) {
                d.this.f5274a.a();
            }
        }

        d(C0066a aVar) {
            super(aVar);
        }

        /* access modifiers changed from: package-private */
        public void a() {
            this.f5275b.postFrameCallback(this.f5276c);
        }
    }

    a() {
    }

    private void b() {
        if (this.f5272f) {
            for (int size = this.f5268b.size() - 1; size >= 0; size--) {
                if (this.f5268b.get(size) == null) {
                    this.f5268b.remove(size);
                }
            }
            this.f5272f = false;
        }
    }

    public static a d() {
        ThreadLocal<a> threadLocal = f5266g;
        if (threadLocal.get() == null) {
            threadLocal.set(new a());
        }
        return threadLocal.get();
    }

    private boolean f(b bVar, long j10) {
        Long l10 = this.f5267a.get(bVar);
        if (l10 == null) {
            return true;
        }
        if (l10.longValue() >= j10) {
            return false;
        }
        this.f5267a.remove(bVar);
        return true;
    }

    public void a(b bVar, long j10) {
        if (this.f5268b.size() == 0) {
            e().a();
        }
        if (!this.f5268b.contains(bVar)) {
            this.f5268b.add(bVar);
        }
        if (j10 > 0) {
            this.f5267a.put(bVar, Long.valueOf(SystemClock.uptimeMillis() + j10));
        }
    }

    /* access modifiers changed from: package-private */
    public void c(long j10) {
        long uptimeMillis = SystemClock.uptimeMillis();
        for (int i10 = 0; i10 < this.f5268b.size(); i10++) {
            b bVar = this.f5268b.get(i10);
            if (bVar != null && f(bVar, uptimeMillis)) {
                bVar.a(j10);
            }
        }
        b();
    }

    /* access modifiers changed from: package-private */
    public c e() {
        if (this.f5270d == null) {
            this.f5270d = new d(this.f5269c);
        }
        return this.f5270d;
    }

    public void g(b bVar) {
        this.f5267a.remove(bVar);
        int indexOf = this.f5268b.indexOf(bVar);
        if (indexOf >= 0) {
            this.f5268b.set(indexOf, (Object) null);
            this.f5272f = true;
        }
    }
}
