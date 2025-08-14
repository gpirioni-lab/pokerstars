package q0;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.e2;
import androidx.camera.core.impl.j2;
import androidx.camera.core.impl.z0;
import java.util.List;
import p0.d0;
import p0.j;
import p0.z;

@RequiresApi
public class h {

    /* renamed from: a  reason: collision with root package name */
    private final boolean f13750a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f13751b;

    /* renamed from: c  reason: collision with root package name */
    private final boolean f13752c;

    public h(@NonNull j2 j2Var, @NonNull j2 j2Var2) {
        this.f13750a = j2Var2.a(d0.class);
        this.f13751b = j2Var.a(z.class);
        this.f13752c = j2Var.a(j.class);
    }

    public void a(@Nullable List<z0> list) {
        if (b() && list != null) {
            for (z0 c10 : list) {
                c10.c();
            }
            e2.a("ForceCloseDeferrableSurface", "deferrableSurface closed");
        }
    }

    public boolean b() {
        return this.f13750a || this.f13751b || this.f13752c;
    }
}
