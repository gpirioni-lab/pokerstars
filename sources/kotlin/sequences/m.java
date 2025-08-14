package kotlin.sequences;

import java.util.Iterator;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;

class m {

    public static final class a implements Sequence<T> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Function2 f43332a;

        public a(Function2 function2) {
            this.f43332a = function2;
        }

        @NotNull
        public Iterator<T> iterator() {
            return m.a(this.f43332a);
        }
    }

    @NotNull
    public static final <T> Iterator<T> a(@NotNull Function2<? super k<? super T>, ? super d<? super Unit>, ? extends Object> function2) {
        j jVar = new j();
        jVar.l(c.b(function2, jVar, jVar));
        return jVar;
    }

    @NotNull
    public static <T> Sequence<T> b(@NotNull Function2<? super k<? super T>, ? super d<? super Unit>, ? extends Object> function2) {
        return new a(function2);
    }
}
