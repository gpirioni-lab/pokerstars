package aj;

public final class a<T> implements qk.a<T>, zi.a<T> {

    /* renamed from: c  reason: collision with root package name */
    private static final Object f29221c = new Object();

    /* renamed from: a  reason: collision with root package name */
    private volatile qk.a<T> f29222a;

    /* renamed from: b  reason: collision with root package name */
    private volatile Object f29223b = f29221c;

    private a(qk.a<T> aVar) {
        this.f29222a = aVar;
    }

    public static <P extends qk.a<T>, T> zi.a<T> a(P p10) {
        if (p10 instanceof zi.a) {
            return (zi.a) p10;
        }
        return new a((qk.a) d.b(p10));
    }

    public static <P extends qk.a<T>, T> qk.a<T> b(P p10) {
        d.b(p10);
        if (p10 instanceof a) {
            return p10;
        }
        return new a(p10);
    }

    private static Object c(Object obj, Object obj2) {
        boolean z10;
        if (obj != f29221c) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10 || obj == obj2) {
            return obj2;
        }
        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj + " & " + obj2 + ". This is likely due to a circular dependency.");
    }

    public T get() {
        T t10 = this.f29223b;
        T t11 = f29221c;
        if (t10 == t11) {
            synchronized (this) {
                t10 = this.f29223b;
                if (t10 == t11) {
                    t10 = this.f29222a.get();
                    this.f29223b = c(this.f29223b, t10);
                    this.f29222a = null;
                }
            }
        }
        return t10;
    }
}
