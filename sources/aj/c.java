package aj;

import zi.a;

public final class c<T> implements b<T>, a<T> {

    /* renamed from: b  reason: collision with root package name */
    private static final c<Object> f29224b = new c<>((Object) null);

    /* renamed from: a  reason: collision with root package name */
    private final T f29225a;

    private c(T t10) {
        this.f29225a = t10;
    }

    public static <T> b<T> a(T t10) {
        return new c(d.c(t10, "instance cannot be null"));
    }

    public T get() {
        return this.f29225a;
    }
}
