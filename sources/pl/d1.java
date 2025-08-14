package pl;

import java.util.Collection;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.types.f1;
import kotlin.reflect.jvm.internal.impl.types.g0;
import org.jetbrains.annotations.NotNull;

public interface d1 {

    public static final class a implements d1 {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public static final a f45494a = new a();

        private a() {
        }

        @NotNull
        public Collection<g0> a(@NotNull f1 f1Var, @NotNull Collection<? extends g0> collection, @NotNull Function1<? super f1, ? extends Iterable<? extends g0>> function1, @NotNull Function1<? super g0, Unit> function12) {
            return collection;
        }
    }

    @NotNull
    Collection<g0> a(@NotNull f1 f1Var, @NotNull Collection<? extends g0> collection, @NotNull Function1<? super f1, ? extends Iterable<? extends g0>> function1, @NotNull Function1<? super g0, Unit> function12);
}
