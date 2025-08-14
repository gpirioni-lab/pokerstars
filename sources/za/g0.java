package za;

import androidx.annotation.NonNull;
import gb.z3;
import s9.f0;
import sa.j0;

public class g0 extends d0 {
    public g0(j0 j0Var, String str, String str2, String str3, String str4, String str5, String str6, f0 f0Var) {
        super(j0Var, str, str2, str3, str4, str5, str6, f0Var);
    }

    /* access modifiers changed from: protected */
    @NonNull
    public z3.c F(f0 f0Var) {
        return f0Var.d() ? z3.c.CONSUMER_IMAGE_MASKED : z3.c.CONSUMER_IMAGE;
    }
}
