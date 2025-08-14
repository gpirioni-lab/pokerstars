package pn;

import nn.a;
import on.c0;
import on.l0;
import org.jetbrains.annotations.NotNull;

final class y extends c0<Integer> implements l0<Integer> {
    public y(int i10) {
        super(1, Integer.MAX_VALUE, a.DROP_OLDEST);
        a(Integer.valueOf(i10));
    }

    @NotNull
    /* renamed from: Z */
    public Integer getValue() {
        Integer valueOf;
        synchronized (this) {
            valueOf = Integer.valueOf(((Number) M()).intValue());
        }
        return valueOf;
    }

    public final boolean a0(int i10) {
        boolean a10;
        synchronized (this) {
            a10 = a(Integer.valueOf(((Number) M()).intValue() + i10));
        }
        return a10;
    }
}
