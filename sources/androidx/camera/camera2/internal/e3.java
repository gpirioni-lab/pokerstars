package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraCaptureSession;
import android.view.Surface;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.camera2.internal.r2;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import n0.c;
import n0.g;

@RequiresApi
final class e3 extends r2.a {

    /* renamed from: a  reason: collision with root package name */
    private final List<r2.a> f1719a;

    e3(@NonNull List<r2.a> list) {
        ArrayList arrayList = new ArrayList();
        this.f1719a = arrayList;
        arrayList.addAll(list);
    }

    @NonNull
    static r2.a v(@NonNull r2.a... aVarArr) {
        return new e3(Arrays.asList(aVarArr));
    }

    public void a(@NonNull r2 r2Var) {
        for (r2.a a10 : this.f1719a) {
            a10.a(r2Var);
        }
    }

    @RequiresApi
    public void o(@NonNull r2 r2Var) {
        for (r2.a o10 : this.f1719a) {
            o10.o(r2Var);
        }
    }

    public void p(@NonNull r2 r2Var) {
        for (r2.a p10 : this.f1719a) {
            p10.p(r2Var);
        }
    }

    public void q(@NonNull r2 r2Var) {
        for (r2.a q10 : this.f1719a) {
            q10.q(r2Var);
        }
    }

    public void r(@NonNull r2 r2Var) {
        for (r2.a r10 : this.f1719a) {
            r10.r(r2Var);
        }
    }

    public void s(@NonNull r2 r2Var) {
        for (r2.a s10 : this.f1719a) {
            s10.s(r2Var);
        }
    }

    /* access modifiers changed from: package-private */
    public void t(@NonNull r2 r2Var) {
        for (r2.a t10 : this.f1719a) {
            t10.t(r2Var);
        }
    }

    @RequiresApi
    public void u(@NonNull r2 r2Var, @NonNull Surface surface) {
        for (r2.a u10 : this.f1719a) {
            u10.u(r2Var, surface);
        }
    }

    @RequiresApi
    static class a extends r2.a {
        @NonNull

        /* renamed from: a  reason: collision with root package name */
        private final CameraCaptureSession.StateCallback f1720a;

        a(@NonNull CameraCaptureSession.StateCallback stateCallback) {
            this.f1720a = stateCallback;
        }

        public void a(@NonNull r2 r2Var) {
            this.f1720a.onActive(r2Var.l().c());
        }

        @RequiresApi
        public void o(@NonNull r2 r2Var) {
            g.b(this.f1720a, r2Var.l().c());
        }

        public void p(@NonNull r2 r2Var) {
            this.f1720a.onClosed(r2Var.l().c());
        }

        public void q(@NonNull r2 r2Var) {
            this.f1720a.onConfigureFailed(r2Var.l().c());
        }

        public void r(@NonNull r2 r2Var) {
            this.f1720a.onConfigured(r2Var.l().c());
        }

        public void s(@NonNull r2 r2Var) {
            this.f1720a.onReady(r2Var.l().c());
        }

        /* access modifiers changed from: package-private */
        public void t(@NonNull r2 r2Var) {
        }

        @RequiresApi
        public void u(@NonNull r2 r2Var, @NonNull Surface surface) {
            c.a(this.f1720a, r2Var.l().c(), surface);
        }

        a(@NonNull List<CameraCaptureSession.StateCallback> list) {
            this(i1.a(list));
        }
    }
}
