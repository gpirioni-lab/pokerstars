package kotlin.collections;

import java.util.List;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;

class x extends w {
    @NotNull
    public static <T> List<T> N(@NotNull List<T> list) {
        return new q0(list);
    }

    /* access modifiers changed from: private */
    public static final int O(List<?> list, int i10) {
        if (new IntRange(0, r.l(list)).i(i10)) {
            return r.l(list) - i10;
        }
        throw new IndexOutOfBoundsException("Element index " + i10 + " must be in range [" + new IntRange(0, r.l(list)) + "].");
    }

    /* access modifiers changed from: private */
    public static final int P(List<?> list, int i10) {
        return r.l(list) - i10;
    }

    /* access modifiers changed from: private */
    public static final int Q(List<?> list, int i10) {
        if (new IntRange(0, list.size()).i(i10)) {
            return list.size() - i10;
        }
        throw new IndexOutOfBoundsException("Position index " + i10 + " must be in range [" + new IntRange(0, list.size()) + "].");
    }
}
