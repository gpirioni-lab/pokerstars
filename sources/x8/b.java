package x8;

import java.util.ArrayList;
import java.util.Iterator;
import s9.v0;
import x8.b;

public abstract class b<T, REQUEST extends b> {

    /* renamed from: a  reason: collision with root package name */
    private ArrayList<g<T>> f18893a = new ArrayList<>();

    /* renamed from: b  reason: collision with root package name */
    private long f18894b = b();

    public static long b() {
        return v0.b();
    }

    public void a(g<T> gVar) {
        this.f18893a.add(gVar);
    }

    /* access modifiers changed from: package-private */
    public void c() {
        Iterator<g<T>> it = this.f18893a.iterator();
        while (it.hasNext()) {
            it.next().a();
        }
    }

    /* access modifiers changed from: package-private */
    public void d(T t10) {
        Iterator<g<T>> it = this.f18893a.iterator();
        while (it.hasNext()) {
            it.next().onSuccess(t10);
        }
    }

    /* access modifiers changed from: protected */
    public abstract String e();

    public long f() {
        return this.f18894b;
    }

    /* access modifiers changed from: protected */
    public abstract String g();

    /* access modifiers changed from: protected */
    public abstract a<T, REQUEST> h();

    /* access modifiers changed from: protected */
    public abstract String i();

    public boolean j(g<T> gVar) {
        return this.f18893a.remove(gVar);
    }

    public b k(long j10) {
        this.f18894b = j10;
        return this;
    }
}
