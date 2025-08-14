package y4;

import androidx.annotation.Nullable;
import o4.a;

public class c<T> {

    /* renamed from: a  reason: collision with root package name */
    private final b<T> f16242a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private a<?, ?> f16243b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    protected T f16244c;

    public c() {
        this.f16242a = new b<>();
        this.f16244c = null;
    }

    @Nullable
    public T a(b<T> bVar) {
        return this.f16244c;
    }

    @Nullable
    public final T b(float f10, float f11, T t10, T t11, float f12, float f13, float f14) {
        return a(this.f16242a.h(f10, f11, t10, t11, f12, f13, f14));
    }

    public final void c(@Nullable a<?, ?> aVar) {
        this.f16243b = aVar;
    }

    public c(@Nullable T t10) {
        this.f16242a = new b<>();
        this.f16244c = t10;
    }
}
