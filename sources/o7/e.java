package o7;

import android.os.Handler;
import android.os.Looper;
import u7.c;

public class e<DATA> {

    /* renamed from: a  reason: collision with root package name */
    private b<DATA> f17140a;

    /* renamed from: b  reason: collision with root package name */
    private Handler f17141b = new Handler(Looper.getMainLooper());

    /* renamed from: c  reason: collision with root package name */
    protected a<DATA> f17142c;

    /* renamed from: d  reason: collision with root package name */
    protected Runnable f17143d;

    /* renamed from: e  reason: collision with root package name */
    protected a<DATA> f17144e;

    public interface a<T> {
        void onResult(T t10);
    }

    public interface b<T> {
        T a();
    }

    public e(b<DATA> bVar) {
        this.f17140a = bVar;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void e(Object obj) {
        this.f17142c.onResult(obj);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void f() {
        try {
            Runnable runnable = this.f17143d;
            if (runnable != null) {
                runnable.run();
            }
            Object d10 = d();
            a<DATA> aVar = this.f17144e;
            if (aVar != null) {
                aVar.onResult(d10);
            }
            if (this.f17142c != null) {
                this.f17141b.post(new d(this, d10));
            }
        } catch (Exception e10) {
            c.f17176a.e("DataBaseCommand", r7.a.ERR_00000044, "Error while running DataBaseCommand.", e10);
        }
    }

    public void c() {
        g.b(new c(this));
    }

    public DATA d() {
        return this.f17140a.a();
    }

    public e<DATA> g(a<DATA> aVar) {
        this.f17144e = aVar;
        return this;
    }

    public e<DATA> h(a<DATA> aVar) {
        this.f17142c = aVar;
        return this;
    }

    public e<DATA> i(Runnable runnable) {
        this.f17143d = runnable;
        return this;
    }
}
