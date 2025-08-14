package kotlin.collections;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.t0;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;

class w extends v {
    public static <T> boolean A(@NotNull Collection<? super T> collection, @NotNull T[] tArr) {
        return collection.addAll(l.d(tArr));
    }

    @NotNull
    public static final <T> Collection<T> B(@NotNull Iterable<? extends T> iterable) {
        return iterable instanceof Collection ? (Collection) iterable : z.T0(iterable);
    }

    private static final <T> boolean C(Iterable<? extends T> iterable, Function1<? super T, Boolean> function1, boolean z10) {
        Iterator<? extends T> it = iterable.iterator();
        boolean z11 = false;
        while (it.hasNext()) {
            if (function1.invoke(it.next()).booleanValue() == z10) {
                it.remove();
                z11 = true;
            }
        }
        return z11;
    }

    private static final <T> boolean D(List<T> list, Function1<? super T, Boolean> function1, boolean z10) {
        if (!(list instanceof RandomAccess)) {
            return C(t0.b(list), function1, z10);
        }
        h0 g10 = new IntRange(0, r.l(list)).iterator();
        int i10 = 0;
        while (g10.hasNext()) {
            int nextInt = g10.nextInt();
            T t10 = list.get(nextInt);
            if (function1.invoke(t10).booleanValue() != z10) {
                if (i10 != nextInt) {
                    list.set(i10, t10);
                }
                i10++;
            }
        }
        if (i10 >= list.size()) {
            return false;
        }
        int l10 = r.l(list);
        if (i10 > l10) {
            return true;
        }
        while (true) {
            list.remove(l10);
            if (l10 == i10) {
                return true;
            }
            l10--;
        }
    }

    public static <T> boolean E(@NotNull List<T> list, @NotNull Function1<? super T, Boolean> function1) {
        return D(list, function1, true);
    }

    public static <T> T F(@NotNull List<T> list) {
        if (!list.isEmpty()) {
            return list.remove(0);
        }
        throw new NoSuchElementException("List is empty.");
    }

    public static <T> T G(@NotNull List<T> list) {
        if (!list.isEmpty()) {
            return list.remove(r.l(list));
        }
        throw new NoSuchElementException("List is empty.");
    }

    public static <T> T H(@NotNull List<T> list) {
        if (list.isEmpty()) {
            return null;
        }
        return list.remove(r.l(list));
    }

    public static <T> boolean I(@NotNull Iterable<? extends T> iterable, @NotNull Function1<? super T, Boolean> function1) {
        return C(iterable, function1, false);
    }

    public static final <T> boolean J(@NotNull Collection<? super T> collection, @NotNull Iterable<? extends T> iterable) {
        return collection.retainAll(B(iterable));
    }

    public static <T> boolean z(@NotNull Collection<? super T> collection, @NotNull Iterable<? extends T> iterable) {
        if (iterable instanceof Collection) {
            return collection.addAll((Collection) iterable);
        }
        boolean z10 = false;
        for (Object add : iterable) {
            if (collection.add(add)) {
                z10 = true;
            }
        }
        return z10;
    }
}
