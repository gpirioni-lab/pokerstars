package kotlin.collections;

import java.util.Collections;
import java.util.List;
import java.util.SortedSet;
import java.util.TreeSet;
import org.jetbrains.annotations.NotNull;

class y extends x {
    public static <T> void R(@NotNull List<T> list) {
        Collections.reverse(list);
    }

    @NotNull
    public static <T extends Comparable<? super T>> SortedSet<T> S(@NotNull Iterable<? extends T> iterable) {
        return (SortedSet) z.Q0(iterable, new TreeSet());
    }
}
