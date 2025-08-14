package we;

import org.jetbrains.annotations.NotNull;

public final class w0 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final w0 f28802a = new w0();

    private w0() {
    }

    private final int a(int i10, int i11) {
        while (true) {
            int i12 = i11;
            int i13 = i10;
            i10 = i12;
            if (i10 <= 0) {
                return i13;
            }
            i11 = i13 % i10;
        }
    }

    private final int b(int i10, int i11) {
        return i10 * (i11 / a(i10, i11));
    }

    public final int c(@NotNull Iterable<Integer> iterable) {
        int intValue = iterable.iterator().next().intValue();
        for (Integer intValue2 : iterable) {
            intValue = b(intValue, intValue2.intValue());
        }
        return intValue;
    }
}
