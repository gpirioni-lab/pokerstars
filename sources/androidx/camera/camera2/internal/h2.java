package androidx.camera.camera2.internal;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.c3;
import androidx.camera.core.impl.i1;
import androidx.camera.core.impl.q0;
import m0.a;
import q0.i;

@RequiresApi
final class h2 extends l0 {

    /* renamed from: c  reason: collision with root package name */
    static final h2 f1811c = new h2(new i());
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    private final i f1812b;

    private h2(@NonNull i iVar) {
        this.f1812b = iVar;
    }

    public void a(@NonNull c3<?> c3Var, @NonNull q0.a aVar) {
        super.a(c3Var, aVar);
        if (c3Var instanceof i1) {
            i1 i1Var = (i1) c3Var;
            a.C0162a aVar2 = new a.C0162a();
            if (i1Var.Q()) {
                this.f1812b.a(i1Var.I(), aVar2);
            }
            aVar.e(aVar2.c());
            return;
        }
        throw new IllegalArgumentException("config is not ImageCaptureConfig");
    }
}
