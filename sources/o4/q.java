package o4;

import androidx.annotation.Nullable;
import java.util.Collections;
import y4.a;
import y4.c;

public class q<K, A> extends a<K, A> {

    /* renamed from: i  reason: collision with root package name */
    private final A f13236i;

    public q(c<A> cVar) {
        this(cVar, (Object) null);
    }

    /* access modifiers changed from: package-private */
    public float c() {
        return 1.0f;
    }

    public A h() {
        c<A> cVar = this.f13178e;
        A a10 = this.f13236i;
        return cVar.b(0.0f, 0.0f, a10, a10, f(), f(), f());
    }

    /* access modifiers changed from: package-private */
    public A i(a<K> aVar, float f10) {
        return h();
    }

    public void k() {
        if (this.f13178e != null) {
            super.k();
        }
    }

    public void m(float f10) {
        this.f13177d = f10;
    }

    public q(c<A> cVar, @Nullable A a10) {
        super(Collections.emptyList());
        n(cVar);
        this.f13236i = a10;
    }
}
