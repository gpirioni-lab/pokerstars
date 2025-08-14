package kotlin.sequences;

import java.util.HashSet;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

final class b<T, K> extends kotlin.collections.b<T> {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final Iterator<T> f43300c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final Function1<T, K> f43301d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final HashSet<K> f43302e = new HashSet<>();

    public b(@NotNull Iterator<? extends T> it, @NotNull Function1<? super T, ? extends K> function1) {
        this.f43300c = it;
        this.f43301d = function1;
    }

    /* access modifiers changed from: protected */
    public void b() {
        while (this.f43300c.hasNext()) {
            T next = this.f43300c.next();
            if (this.f43302e.add(this.f43301d.invoke(next))) {
                d(next);
                return;
            }
        }
        c();
    }
}
