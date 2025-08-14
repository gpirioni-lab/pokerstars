package fl;

import kotlin.reflect.l;
import org.jetbrains.annotations.NotNull;

public abstract class b<V> implements d<Object, V> {

    /* renamed from: a  reason: collision with root package name */
    private V f38461a;

    public b(V v10) {
        this.f38461a = v10;
    }

    public V a(Object obj, @NotNull l<?> lVar) {
        return this.f38461a;
    }

    public void b(Object obj, @NotNull l<?> lVar, V v10) {
        V v11 = this.f38461a;
        if (d(lVar, v11, v10)) {
            this.f38461a = v10;
            c(lVar, v11, v10);
        }
    }

    /* access modifiers changed from: protected */
    public void c(@NotNull l<?> lVar, V v10, V v11) {
    }

    /* access modifiers changed from: protected */
    public boolean d(@NotNull l<?> lVar, V v10, V v11) {
        return true;
    }

    @NotNull
    public String toString() {
        return "ObservableProperty(value=" + this.f38461a + ')';
    }
}
