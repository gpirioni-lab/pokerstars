package kotlin.collections;

import java.lang.reflect.Array;
import org.jetbrains.annotations.NotNull;

class j {
    @NotNull
    public static final <T> T[] a(@NotNull T[] tArr, int i10) {
        return (Object[]) Array.newInstance(tArr.getClass().getComponentType(), i10);
    }

    public static final void b(int i10, int i11) {
        if (i10 > i11) {
            throw new IndexOutOfBoundsException("toIndex (" + i10 + ") is greater than size (" + i11 + ").");
        }
    }
}
