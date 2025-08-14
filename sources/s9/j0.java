package s9;

import java.util.LinkedList;

public class j0<T> {

    /* renamed from: a  reason: collision with root package name */
    private final LinkedList<T> f27893a = new LinkedList<>();

    public void a(T t10) {
        this.f27893a.add(t10);
    }

    public T b() {
        return this.f27893a.poll();
    }

    public String toString() {
        return this.f27893a.toString();
    }
}
