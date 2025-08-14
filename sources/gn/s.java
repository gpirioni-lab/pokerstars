package gn;

import java.util.Collection;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.t;
import kotlin.reflect.d;
import org.jetbrains.annotations.NotNull;

public abstract class s<K, V> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final ConcurrentHashMap<String, Integer> f41791a = new ConcurrentHashMap<>();
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final AtomicInteger f41792b = new AtomicInteger(0);

    static final class a extends t implements Function1<String, Integer> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ s<K, V> f41793l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(s<K, V> sVar) {
            super(1);
            this.f41793l = sVar;
        }

        @NotNull
        /* renamed from: b */
        public final Integer invoke(@NotNull String str) {
            return Integer.valueOf(this.f41793l.f41792b.getAndIncrement());
        }
    }

    public abstract int b(@NotNull ConcurrentHashMap<String, Integer> concurrentHashMap, @NotNull String str, @NotNull Function1<? super String, Integer> function1);

    @NotNull
    public final <T extends V, KK extends K> n<K, V, T> c(@NotNull d<KK> dVar) {
        return new n<>(dVar, d(dVar));
    }

    public final <T extends K> int d(@NotNull d<T> dVar) {
        return b(this.f41791a, dVar.l(), new a(this));
    }

    /* access modifiers changed from: protected */
    @NotNull
    public final Collection<Integer> e() {
        return this.f41791a.values();
    }
}
