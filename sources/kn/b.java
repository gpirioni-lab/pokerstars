package kn;

import java.text.DecimalFormat;
import org.jetbrains.annotations.NotNull;

public final class b {

    /* renamed from: a  reason: collision with root package name */
    private static final boolean f42526a = false;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static final ThreadLocal<DecimalFormat>[] f42527b;

    static {
        Class<a> cls = a.class;
        ThreadLocal<DecimalFormat>[] threadLocalArr = new ThreadLocal[4];
        for (int i10 = 0; i10 < 4; i10++) {
            threadLocalArr[i10] = new ThreadLocal<>();
        }
        f42527b = threadLocalArr;
    }

    public static final boolean a() {
        return f42526a;
    }
}
