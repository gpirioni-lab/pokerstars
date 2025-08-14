package r0;

import android.hardware.camera2.CaptureRequest;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.a2;
import androidx.camera.core.impl.f2;
import androidx.camera.core.impl.k2;
import androidx.camera.core.impl.l2;
import androidx.camera.core.impl.u0;
import androidx.camera.core.impl.z1;
import androidx.camera.core.l0;
import java.util.Set;

@RequiresApi
public class j implements l2 {
    private final u0 A;

    @RequiresApi
    public static final class a implements l0<j> {

        /* renamed from: a  reason: collision with root package name */
        private final a2 f14189a = a2.L();

        @NonNull
        public static a e(@NonNull u0 u0Var) {
            a aVar = new a();
            u0Var.l("camera2.captureRequest.option.", new i(aVar, u0Var));
            return aVar;
        }

        @NonNull
        public z1 a() {
            return this.f14189a;
        }

        @NonNull
        public j d() {
            return new j(f2.J(this.f14189a));
        }

        @NonNull
        public <ValueT> a g(@NonNull CaptureRequest.Key<ValueT> key, @NonNull ValueT valuet) {
            this.f14189a.o(m0.a.H(key), valuet);
            return this;
        }
    }

    public j(@NonNull u0 u0Var) {
        this.A = u0Var;
    }

    public /* synthetic */ Object a(u0.a aVar) {
        return k2.f(this, aVar);
    }

    public /* synthetic */ boolean b(u0.a aVar) {
        return k2.a(this, aVar);
    }

    public /* synthetic */ Set c() {
        return k2.e(this);
    }

    public /* synthetic */ Object d(u0.a aVar, Object obj) {
        return k2.g(this, aVar, obj);
    }

    public /* synthetic */ u0.c e(u0.a aVar) {
        return k2.c(this, aVar);
    }

    @NonNull
    public u0 getConfig() {
        return this.A;
    }

    public /* synthetic */ void l(String str, u0.b bVar) {
        k2.b(this, str, bVar);
    }

    public /* synthetic */ Object m(u0.a aVar, u0.c cVar) {
        return k2.h(this, aVar, cVar);
    }

    public /* synthetic */ Set t(u0.a aVar) {
        return k2.d(this, aVar);
    }
}
