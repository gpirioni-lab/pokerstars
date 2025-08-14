package bn;

class l<T> {

    /* renamed from: a  reason: collision with root package name */
    private final T f41439a;

    /* renamed from: b  reason: collision with root package name */
    private final Thread f41440b = Thread.currentThread();

    l(T t10) {
        this.f41439a = t10;
    }

    public T a() {
        if (b()) {
            return this.f41439a;
        }
        throw new IllegalStateException("No value in this thread (hasValue should be checked before)");
    }

    public boolean b() {
        return this.f41440b == Thread.currentThread();
    }
}
