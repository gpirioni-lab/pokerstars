package kotlin.coroutines;

import kotlin.coroutines.CoroutineContext;
import org.jetbrains.annotations.NotNull;

public interface e extends CoroutineContext.Element {
    @NotNull
    public static final b V = b.f39113a;

    public static final class a {
        public static <E extends CoroutineContext.Element> E a(@NotNull e eVar, @NotNull CoroutineContext.b<E> bVar) {
            if (bVar instanceof b) {
                b bVar2 = (b) bVar;
                if (!bVar2.a(eVar.getKey())) {
                    return null;
                }
                E b10 = bVar2.b(eVar);
                if (b10 instanceof CoroutineContext.Element) {
                    return b10;
                }
                return null;
            } else if (e.V == bVar) {
                return eVar;
            } else {
                return null;
            }
        }

        @NotNull
        public static CoroutineContext b(@NotNull e eVar, @NotNull CoroutineContext.b<?> bVar) {
            if (bVar instanceof b) {
                b bVar2 = (b) bVar;
                if (!bVar2.a(eVar.getKey()) || bVar2.b(eVar) == null) {
                    return eVar;
                }
                return g.f39114a;
            } else if (e.V == bVar) {
                return g.f39114a;
            } else {
                return eVar;
            }
        }
    }

    public static final class b implements CoroutineContext.b<e> {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ b f39113a = new b();

        private b() {
        }
    }

    void g(@NotNull d<?> dVar);

    @NotNull
    <T> d<T> p(@NotNull d<? super T> dVar);
}
