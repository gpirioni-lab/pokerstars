package gn;

import java.util.Iterator;
import kotlin.reflect.d;
import org.jetbrains.annotations.NotNull;

public abstract class a<K, V> implements Iterable<V>, dl.a {

    /* renamed from: gn.a$a  reason: collision with other inner class name */
    public static abstract class C0755a<K, V, T extends V> {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final d<? extends K> f41718a;

        /* renamed from: b  reason: collision with root package name */
        private final int f41719b;

        public C0755a(@NotNull d<? extends K> dVar, int i10) {
            this.f41718a = dVar;
            this.f41719b = i10;
        }

        /* JADX WARNING: type inference failed for: r2v0, types: [gn.a, gn.a<K, V>] */
        /* access modifiers changed from: protected */
        /* JADX WARNING: Unknown variable types count: 1 */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final T c(@org.jetbrains.annotations.NotNull gn.a<K, V> r2) {
            /*
                r1 = this;
                gn.c r2 = r2.b()
                int r0 = r1.f41719b
                java.lang.Object r2 = r2.get(r0)
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: gn.a.C0755a.c(gn.a):java.lang.Object");
        }
    }

    /* access modifiers changed from: protected */
    @NotNull
    public abstract c<V> b();

    /* access modifiers changed from: protected */
    @NotNull
    public abstract s<K, V> c();

    public final boolean isEmpty() {
        return b().b() == 0;
    }

    @NotNull
    public final Iterator<V> iterator() {
        return b().iterator();
    }
}
