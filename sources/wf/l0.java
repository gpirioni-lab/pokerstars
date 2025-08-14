package wf;

import android.text.InputFilter;
import org.jetbrains.annotations.NotNull;
import we.i1;

public final class l0 implements a1 {

    /* renamed from: a  reason: collision with root package name */
    private final boolean f40659a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final a f40660b = new a();

    public l0(boolean z10) {
        this.f40659a = z10;
    }

    @NotNull
    /* renamed from: a */
    public a getConfig() {
        return this.f40660b;
    }

    @NotNull
    public b1 b(@NotNull String str) {
        if (!this.f40659a) {
            return b1.Valid;
        }
        return i1.f28685a.r(str, getConfig());
    }

    @NotNull
    public InputFilter[] c() {
        return new InputFilter[0];
    }
}
