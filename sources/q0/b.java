package q0;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.j2;
import p0.k;
import p0.l;
import p0.s;

@RequiresApi
public class b {

    /* renamed from: a  reason: collision with root package name */
    private final boolean f13743a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f13744b;

    public b(@NonNull j2 j2Var) {
        boolean z10;
        this.f13743a = j2Var.a(s.class);
        if (l.a(k.class) != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        this.f13744b = z10;
    }

    public int a(int i10) {
        if ((this.f13743a || this.f13744b) && i10 == 2) {
            return 1;
        }
        return i10;
    }
}
