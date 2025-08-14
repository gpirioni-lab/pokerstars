package kotlin.coroutines;

import kotlin.coroutines.e;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;

public interface CoroutineContext {

    public interface Element extends CoroutineContext {

        public static final class a {
            public static <R> R a(@NotNull Element element, R r10, @NotNull Function2<? super R, ? super Element, ? extends R> function2) {
                return function2.invoke(r10, element);
            }

            public static <E extends Element> E b(@NotNull Element element, @NotNull b<E> bVar) {
                if (Intrinsics.a(element.getKey(), bVar)) {
                    return element;
                }
                return null;
            }

            @NotNull
            public static CoroutineContext c(@NotNull Element element, @NotNull b<?> bVar) {
                return Intrinsics.a(element.getKey(), bVar) ? g.f39114a : element;
            }

            @NotNull
            public static CoroutineContext d(@NotNull Element element, @NotNull CoroutineContext coroutineContext) {
                return a.a(element, coroutineContext);
            }
        }

        <E extends Element> E get(@NotNull b<E> bVar);

        @NotNull
        b<?> getKey();
    }

    public static final class a {

        /* renamed from: kotlin.coroutines.CoroutineContext$a$a  reason: collision with other inner class name */
        static final class C0679a extends t implements Function2<CoroutineContext, Element, CoroutineContext> {

            /* renamed from: l  reason: collision with root package name */
            public static final C0679a f39103l = new C0679a();

            C0679a() {
                super(2);
            }

            @NotNull
            /* renamed from: a */
            public final CoroutineContext invoke(@NotNull CoroutineContext coroutineContext, @NotNull Element element) {
                c cVar;
                CoroutineContext minusKey = coroutineContext.minusKey(element.getKey());
                g gVar = g.f39114a;
                if (minusKey == gVar) {
                    return element;
                }
                e.b bVar = e.V;
                e eVar = (e) minusKey.get(bVar);
                if (eVar == null) {
                    cVar = new c(minusKey, element);
                } else {
                    CoroutineContext minusKey2 = minusKey.minusKey(bVar);
                    if (minusKey2 == gVar) {
                        return new c(element, eVar);
                    }
                    cVar = new c(new c(minusKey2, element), eVar);
                }
                return cVar;
            }
        }

        @NotNull
        public static CoroutineContext a(@NotNull CoroutineContext coroutineContext, @NotNull CoroutineContext coroutineContext2) {
            if (coroutineContext2 == g.f39114a) {
                return coroutineContext;
            }
            return (CoroutineContext) coroutineContext2.fold(coroutineContext, C0679a.f39103l);
        }
    }

    public interface b<E extends Element> {
    }

    <R> R fold(R r10, @NotNull Function2<? super R, ? super Element, ? extends R> function2);

    <E extends Element> E get(@NotNull b<E> bVar);

    @NotNull
    CoroutineContext minusKey(@NotNull b<?> bVar);

    @NotNull
    CoroutineContext plus(@NotNull CoroutineContext coroutineContext);
}
