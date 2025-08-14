package o4;

import android.view.animation.Interpolator;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;

public abstract class a<K, A> {

    /* renamed from: a  reason: collision with root package name */
    final List<b> f13174a = new ArrayList(1);

    /* renamed from: b  reason: collision with root package name */
    private boolean f13175b = false;

    /* renamed from: c  reason: collision with root package name */
    private final d<K> f13176c;

    /* renamed from: d  reason: collision with root package name */
    protected float f13177d = 0.0f;
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    protected y4.c<A> f13178e;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    private A f13179f = null;

    /* renamed from: g  reason: collision with root package name */
    private float f13180g = -1.0f;

    /* renamed from: h  reason: collision with root package name */
    private float f13181h = -1.0f;

    public interface b {
        void a();
    }

    private static final class c<T> implements d<T> {
        private c() {
        }

        public boolean a(float f10) {
            throw new IllegalStateException("not implemented");
        }

        public y4.a<T> b() {
            throw new IllegalStateException("not implemented");
        }

        public boolean c(float f10) {
            return false;
        }

        public float d() {
            return 0.0f;
        }

        public float e() {
            return 1.0f;
        }

        public boolean isEmpty() {
            return true;
        }
    }

    private interface d<T> {
        boolean a(float f10);

        y4.a<T> b();

        boolean c(float f10);

        float d();

        float e();

        boolean isEmpty();
    }

    private static final class e<T> implements d<T> {

        /* renamed from: a  reason: collision with root package name */
        private final List<? extends y4.a<T>> f13182a;
        @NonNull

        /* renamed from: b  reason: collision with root package name */
        private y4.a<T> f13183b;

        /* renamed from: c  reason: collision with root package name */
        private y4.a<T> f13184c = null;

        /* renamed from: d  reason: collision with root package name */
        private float f13185d = -1.0f;

        e(List<? extends y4.a<T>> list) {
            this.f13182a = list;
            this.f13183b = f(0.0f);
        }

        private y4.a<T> f(float f10) {
            List<? extends y4.a<T>> list = this.f13182a;
            y4.a<T> aVar = (y4.a) list.get(list.size() - 1);
            if (f10 >= aVar.f()) {
                return aVar;
            }
            for (int size = this.f13182a.size() - 2; size >= 1; size--) {
                y4.a<T> aVar2 = (y4.a) this.f13182a.get(size);
                if (this.f13183b != aVar2 && aVar2.a(f10)) {
                    return aVar2;
                }
            }
            return (y4.a) this.f13182a.get(0);
        }

        public boolean a(float f10) {
            y4.a<T> aVar = this.f13184c;
            y4.a<T> aVar2 = this.f13183b;
            if (aVar == aVar2 && this.f13185d == f10) {
                return true;
            }
            this.f13184c = aVar2;
            this.f13185d = f10;
            return false;
        }

        @NonNull
        public y4.a<T> b() {
            return this.f13183b;
        }

        public boolean c(float f10) {
            if (this.f13183b.a(f10)) {
                return !this.f13183b.i();
            }
            this.f13183b = f(f10);
            return true;
        }

        public float d() {
            return ((y4.a) this.f13182a.get(0)).f();
        }

        public float e() {
            List<? extends y4.a<T>> list = this.f13182a;
            return ((y4.a) list.get(list.size() - 1)).c();
        }

        public boolean isEmpty() {
            return false;
        }
    }

    private static final class f<T> implements d<T> {
        @NonNull

        /* renamed from: a  reason: collision with root package name */
        private final y4.a<T> f13186a;

        /* renamed from: b  reason: collision with root package name */
        private float f13187b = -1.0f;

        f(List<? extends y4.a<T>> list) {
            this.f13186a = (y4.a) list.get(0);
        }

        public boolean a(float f10) {
            if (this.f13187b == f10) {
                return true;
            }
            this.f13187b = f10;
            return false;
        }

        public y4.a<T> b() {
            return this.f13186a;
        }

        public boolean c(float f10) {
            return !this.f13186a.i();
        }

        public float d() {
            return this.f13186a.f();
        }

        public float e() {
            return this.f13186a.c();
        }

        public boolean isEmpty() {
            return false;
        }
    }

    a(List<? extends y4.a<K>> list) {
        this.f13176c = o(list);
    }

    private float g() {
        if (this.f13180g == -1.0f) {
            this.f13180g = this.f13176c.d();
        }
        return this.f13180g;
    }

    private static <T> d<T> o(List<? extends y4.a<T>> list) {
        if (list.isEmpty()) {
            return new c();
        }
        if (list.size() == 1) {
            return new f(list);
        }
        return new e(list);
    }

    public void a(b bVar) {
        this.f13174a.add(bVar);
    }

    /* access modifiers changed from: protected */
    public y4.a<K> b() {
        l4.e.b("BaseKeyframeAnimation#getCurrentKeyframe");
        y4.a<K> b10 = this.f13176c.b();
        l4.e.c("BaseKeyframeAnimation#getCurrentKeyframe");
        return b10;
    }

    /* access modifiers changed from: package-private */
    public float c() {
        if (this.f13181h == -1.0f) {
            this.f13181h = this.f13176c.e();
        }
        return this.f13181h;
    }

    /* access modifiers changed from: protected */
    public float d() {
        y4.a b10 = b();
        if (b10 == null || b10.i()) {
            return 0.0f;
        }
        return b10.f16222d.getInterpolation(e());
    }

    /* access modifiers changed from: package-private */
    public float e() {
        if (this.f13175b) {
            return 0.0f;
        }
        y4.a b10 = b();
        if (b10.i()) {
            return 0.0f;
        }
        return (this.f13177d - b10.f()) / (b10.c() - b10.f());
    }

    public float f() {
        return this.f13177d;
    }

    public A h() {
        A a10;
        float e10 = e();
        if (this.f13178e == null && this.f13176c.a(e10)) {
            return this.f13179f;
        }
        y4.a b10 = b();
        Interpolator interpolator = b10.f16223e;
        if (interpolator == null || b10.f16224f == null) {
            a10 = i(b10, d());
        } else {
            a10 = j(b10, e10, interpolator.getInterpolation(e10), b10.f16224f.getInterpolation(e10));
        }
        this.f13179f = a10;
        return a10;
    }

    /* access modifiers changed from: package-private */
    public abstract A i(y4.a<K> aVar, float f10);

    /* access modifiers changed from: protected */
    public A j(y4.a<K> aVar, float f10, float f11, float f12) {
        throw new UnsupportedOperationException("This animation does not support split dimensions!");
    }

    public void k() {
        l4.e.b("BaseKeyframeAnimation#notifyListeners");
        for (int i10 = 0; i10 < this.f13174a.size(); i10++) {
            this.f13174a.get(i10).a();
        }
        l4.e.c("BaseKeyframeAnimation#notifyListeners");
    }

    public void l() {
        this.f13175b = true;
    }

    public void m(float f10) {
        l4.e.b("BaseKeyframeAnimation#setProgress");
        if (this.f13176c.isEmpty()) {
            l4.e.c("BaseKeyframeAnimation#setProgress");
            return;
        }
        if (f10 < g()) {
            f10 = g();
        } else if (f10 > c()) {
            f10 = c();
        }
        if (f10 == this.f13177d) {
            l4.e.c("BaseKeyframeAnimation#setProgress");
            return;
        }
        this.f13177d = f10;
        if (this.f13176c.c(f10)) {
            k();
        }
        l4.e.c("BaseKeyframeAnimation#setProgress");
    }

    public void n(@Nullable y4.c<A> cVar) {
        y4.c<A> cVar2 = this.f13178e;
        if (cVar2 != null) {
            cVar2.c((a<?, ?>) null);
        }
        this.f13178e = cVar;
        if (cVar != null) {
            cVar.c(this);
        }
    }
}
