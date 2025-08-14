package q0;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.j2;
import p0.d;

@RequiresApi
public class l {

    /* renamed from: a  reason: collision with root package name */
    private final boolean f13755a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f13756b = false;

    public l(@NonNull j2 j2Var) {
        boolean z10 = false;
        this.f13755a = j2Var.b(d.class) != null ? true : z10;
    }

    public void a() {
        this.f13756b = false;
    }

    public void b() {
        this.f13756b = true;
    }

    public boolean c(int i10) {
        return this.f13756b && i10 == 0 && this.f13755a;
    }
}
