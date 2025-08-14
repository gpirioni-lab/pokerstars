package wf;

import android.text.InputFilter;
import org.jetbrains.annotations.NotNull;
import we.i1;
import we.k1;

public final class k0 implements a1 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final a f40657a = new a();

    @NotNull
    /* renamed from: a */
    public a getConfig() {
        return this.f40657a;
    }

    @NotNull
    public b1 b(@NotNull String str) {
        return i1.f28685a.r(str, getConfig());
    }

    @NotNull
    public InputFilter[] c() {
        return new InputFilter[]{new InputFilter.LengthFilter(getConfig().getMax()), new k1()};
    }
}
