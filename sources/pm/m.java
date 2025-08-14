package pm;

import java.util.Collection;
import java.util.LinkedList;
import jn.g;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;

public final class m {

    static final class a extends t implements Function1<H, Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ g<H> f45601l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(g<H> gVar) {
            super(1);
            this.f45601l = gVar;
        }

        public final void a(H h10) {
            this.f45601l.add(h10);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a(obj);
            return Unit.f39065a;
        }
    }

    @NotNull
    public static final <H> Collection<H> a(@NotNull Collection<? extends H> collection, @NotNull Function1<? super H, ? extends pl.a> function1) {
        if (collection.size() <= 1) {
            return collection;
        }
        LinkedList linkedList = new LinkedList(collection);
        g a10 = g.f42420c.a();
        while (!linkedList.isEmpty()) {
            Object h02 = z.h0(linkedList);
            g a11 = g.f42420c.a();
            Collection<H> p10 = k.p(h02, linkedList, function1, new a(a11));
            if (p10.size() != 1 || !a11.isEmpty()) {
                Object L = k.L(p10, function1);
                pl.a aVar = (pl.a) function1.invoke(L);
                for (T next : p10) {
                    if (!k.B(aVar, (pl.a) function1.invoke(next))) {
                        a11.add(next);
                    }
                }
                if (!a11.isEmpty()) {
                    a10.addAll(a11);
                }
                a10.add(L);
            } else {
                a10.add(z.G0(p10));
            }
        }
        return a10;
    }
}
