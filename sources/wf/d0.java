package wf;

import android.text.InputFilter;
import org.jetbrains.annotations.NotNull;

public final class d0 extends m0 {
    public d0() {
        super(s0.FiscalCode);
    }

    @NotNull
    public InputFilter[] c() {
        return (InputFilter[]) l.p(super.c(), new InputFilter.AllCaps());
    }
}
