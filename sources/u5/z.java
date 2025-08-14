package u5;

import android.util.Log;
import androidx.annotation.NonNull;
import java.util.Collections;
import java.util.List;
import r5.a;
import s5.d;
import u5.f;
import y5.n;

class z implements f, d.a<Object>, f.a {

    /* renamed from: a  reason: collision with root package name */
    private final g<?> f15601a;

    /* renamed from: b  reason: collision with root package name */
    private final f.a f15602b;

    /* renamed from: c  reason: collision with root package name */
    private int f15603c;

    /* renamed from: d  reason: collision with root package name */
    private c f15604d;

    /* renamed from: e  reason: collision with root package name */
    private Object f15605e;

    /* renamed from: f  reason: collision with root package name */
    private volatile n.a<?> f15606f;

    /* renamed from: g  reason: collision with root package name */
    private d f15607g;

    z(g<?> gVar, f.a aVar) {
        this.f15601a = gVar;
        this.f15602b = aVar;
    }

    /* JADX INFO: finally extract failed */
    private void e(Object obj) {
        long b10 = n6.f.b();
        try {
            r5.d<X> p10 = this.f15601a.p(obj);
            e eVar = new e(p10, obj, this.f15601a.k());
            this.f15607g = new d(this.f15606f.f16297a, this.f15601a.o());
            this.f15601a.d().a(this.f15607g, eVar);
            if (Log.isLoggable("SourceGenerator", 2)) {
                Log.v("SourceGenerator", "Finished encoding source to cache, key: " + this.f15607g + ", data: " + obj + ", encoder: " + p10 + ", duration: " + n6.f.a(b10));
            }
            this.f15606f.f16299c.b();
            this.f15604d = new c(Collections.singletonList(this.f15606f.f16297a), this.f15601a, this);
        } catch (Throwable th2) {
            this.f15606f.f16299c.b();
            throw th2;
        }
    }

    private boolean h() {
        return this.f15603c < this.f15601a.g().size();
    }

    public void a(r5.f fVar, Object obj, d<?> dVar, a aVar, r5.f fVar2) {
        this.f15602b.a(fVar, obj, dVar, this.f15606f.f16299c.e(), fVar);
    }

    public boolean b() {
        Object obj = this.f15605e;
        if (obj != null) {
            this.f15605e = null;
            e(obj);
        }
        c cVar = this.f15604d;
        if (cVar != null && cVar.b()) {
            return true;
        }
        this.f15604d = null;
        this.f15606f = null;
        boolean z10 = false;
        while (!z10 && h()) {
            List<n.a<?>> g10 = this.f15601a.g();
            int i10 = this.f15603c;
            this.f15603c = i10 + 1;
            this.f15606f = g10.get(i10);
            if (this.f15606f != null && (this.f15601a.e().c(this.f15606f.f16299c.e()) || this.f15601a.t(this.f15606f.f16299c.a()))) {
                this.f15606f.f16299c.d(this.f15601a.l(), this);
                z10 = true;
            }
        }
        return z10;
    }

    public void c(@NonNull Exception exc) {
        this.f15602b.g(this.f15607g, exc, this.f15606f.f16299c, this.f15606f.f16299c.e());
    }

    public void cancel() {
        n.a<?> aVar = this.f15606f;
        if (aVar != null) {
            aVar.f16299c.cancel();
        }
    }

    public void d() {
        throw new UnsupportedOperationException();
    }

    public void f(Object obj) {
        j e10 = this.f15601a.e();
        if (obj == null || !e10.c(this.f15606f.f16299c.e())) {
            this.f15602b.a(this.f15606f.f16297a, obj, this.f15606f.f16299c, this.f15606f.f16299c.e(), this.f15607g);
            return;
        }
        this.f15605e = obj;
        this.f15602b.d();
    }

    public void g(r5.f fVar, Exception exc, d<?> dVar, a aVar) {
        this.f15602b.g(fVar, exc, dVar, this.f15606f.f16299c.e());
    }
}
