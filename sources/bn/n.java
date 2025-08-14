package bn;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

public interface n {
    @NotNull
    <K, V> a<K, V> a();

    @NotNull
    <T> i<T> b(@NotNull Function0<? extends T> function0, @NotNull T t10);

    @NotNull
    <T> i<T> c(@NotNull Function0<? extends T> function0);

    <T> T d(@NotNull Function0<? extends T> function0);

    @NotNull
    <T> j<T> e(@NotNull Function0<? extends T> function0);

    @NotNull
    <T> i<T> f(@NotNull Function0<? extends T> function0, Function1<? super Boolean, ? extends T> function1, @NotNull Function1<? super T, Unit> function12);

    @NotNull
    <K, V> h<K, V> g(@NotNull Function1<? super K, ? extends V> function1);

    @NotNull
    <K, V> b<K, V> h();

    @NotNull
    <K, V> g<K, V> i(@NotNull Function1<? super K, ? extends V> function1);
}
