package androidx.camera.core;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.p1;
import u0.c;
import u0.f;

@RequiresApi
final class v0 extends u0 {

    class a implements c<Void> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ v1 f2788a;

        a(v1 v1Var) {
            this.f2788a = v1Var;
        }

        /* renamed from: a */
        public void onSuccess(Void voidR) {
        }

        public void onFailure(@NonNull Throwable th2) {
            this.f2788a.close();
        }
    }

    v0() {
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public v1 d(@NonNull p1 p1Var) {
        return p1Var.g();
    }

    /* access modifiers changed from: package-private */
    public void g() {
    }

    /* access modifiers changed from: package-private */
    public void o(@NonNull v1 v1Var) {
        f.b(e(v1Var), new a(v1Var), t0.a.a());
    }
}
