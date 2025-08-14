package s0;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.utils.q;
import androidx.camera.core.v1;
import androidx.core.util.i;
import java.util.Objects;
import s0.a0;
import s0.m;

@RequiresApi
class g0 {

    /* renamed from: a  reason: collision with root package name */
    private b0 f14626a;

    /* renamed from: b  reason: collision with root package name */
    private a0.a f14627b;

    g0() {
    }

    /* access modifiers changed from: private */
    public void c(@NonNull v1 v1Var) {
        boolean z10;
        q.a();
        boolean z11 = true;
        if (this.f14626a != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        i.i(z10);
        Object c10 = v1Var.G0().b().c(this.f14626a.g());
        Objects.requireNonNull(c10);
        if (((Integer) c10).intValue() != this.f14626a.f().get(0).intValue()) {
            z11 = false;
        }
        i.i(z11);
        this.f14627b.a().accept(a0.b.c(this.f14626a, v1Var));
        this.f14626a = null;
    }

    /* access modifiers changed from: private */
    public void e(@NonNull b0 b0Var) {
        boolean z10;
        q.a();
        boolean z11 = false;
        if (b0Var.f().size() == 1) {
            z10 = true;
        } else {
            z10 = false;
        }
        i.j(z10, "Cannot handle multi-image capture.");
        if (this.f14626a == null) {
            z11 = true;
        }
        i.j(z11, "Already has an existing request.");
        this.f14626a = b0Var;
    }

    public void d() {
    }

    @NonNull
    public a0.a f(@NonNull m.b bVar) {
        bVar.b().a(new e0(this));
        bVar.c().a(new f0(this));
        a0.a c10 = a0.a.c(bVar.a());
        this.f14627b = c10;
        return c10;
    }
}
