package za;

import androidx.annotation.NonNull;
import gb.z3;
import s9.f0;
import sa.j0;

public class y extends d0 {

    /* renamed from: t  reason: collision with root package name */
    private String f29020t;

    public y(j0 j0Var, String str, String str2, String str3, String str4, String str5, String str6, f0 f0Var, String str7) {
        super(j0Var, str, str2, str3, str4, str5, str6, f0Var);
        this.f29020t = str7;
    }

    /* access modifiers changed from: protected */
    @NonNull
    public z3.c F(f0 f0Var) {
        return z3.c.CONSUMER_DOCUMENT;
    }

    public void N(String str, String str2, String str3) {
        super.N(str, str2, str3);
        this.f28943o = "data:" + this.f29020t + ";base64," + str3;
    }
}
