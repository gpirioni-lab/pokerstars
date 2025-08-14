package a1;

import androidx.annotation.NonNull;
import androidx.camera.core.e3;
import androidx.camera.core.f3;
import androidx.camera.core.o3;
import androidx.core.util.i;
import java.util.concurrent.Executor;

public class h0 implements b0 {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final f3 f65a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    private final Executor f66b;

    public h0(@NonNull f3 f3Var, @NonNull Executor executor) {
        i.j(!(f3Var instanceof b0), "SurfaceProcessorInternal should always be thread safe. Do not wrap.");
        this.f65a = f3Var;
        this.f66b = executor;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void e(o3 o3Var) {
        this.f65a.a(o3Var);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void f(e3 e3Var) {
        this.f65a.b(e3Var);
    }

    public void a(@NonNull o3 o3Var) {
        this.f66b.execute(new f0(this, o3Var));
    }

    public void b(@NonNull e3 e3Var) {
        this.f66b.execute(new g0(this, e3Var));
    }

    public void release() {
    }
}
