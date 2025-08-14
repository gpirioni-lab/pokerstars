package wf;

import android.text.InputFilter;
import org.jetbrains.annotations.NotNull;

public final class p0 implements a1 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final a f40700a = new a();

    @NotNull
    /* renamed from: a */
    public a getConfig() {
        return this.f40700a;
    }

    @NotNull
    public b1 b(@NotNull String str) {
        boolean z10;
        if (str.length() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            return b1.Empty;
        }
        return b1.Valid;
    }

    @NotNull
    public InputFilter[] c() {
        return new InputFilter[0];
    }
}
