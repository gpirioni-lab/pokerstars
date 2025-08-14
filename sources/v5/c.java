package v5;

import java.util.Queue;
import n6.k;
import v5.l;

abstract class c<T extends l> {

    /* renamed from: a  reason: collision with root package name */
    private final Queue<T> f15888a = k.e(20);

    c() {
    }

    /* access modifiers changed from: package-private */
    public abstract T a();

    /* access modifiers changed from: package-private */
    public T b() {
        T t10 = (l) this.f15888a.poll();
        if (t10 == null) {
            return a();
        }
        return t10;
    }

    public void c(T t10) {
        if (this.f15888a.size() < 20) {
            this.f15888a.offer(t10);
        }
    }
}
