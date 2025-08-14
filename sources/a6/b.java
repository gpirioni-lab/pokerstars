package a6;

import androidx.annotation.NonNull;
import n6.j;
import u5.v;

public class b<T> implements v<T> {

    /* renamed from: a  reason: collision with root package name */
    protected final T f379a;

    public b(@NonNull T t10) {
        this.f379a = j.d(t10);
    }

    public void a() {
    }

    @NonNull
    public Class<T> b() {
        return this.f379a.getClass();
    }

    @NonNull
    public final T get() {
        return this.f379a;
    }

    public final int getSize() {
        return 1;
    }
}
