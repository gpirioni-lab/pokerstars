package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.TotalCaptureResult;
import android.os.Build;
import android.os.Looper;
import android.util.Range;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import androidx.camera.camera2.internal.t;
import androidx.camera.core.e2;
import androidx.camera.core.y3;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.d0;
import java.util.concurrent.Executor;
import m0.a;
import n0.f0;
import v0.g;

@RequiresApi
final class j3 {

    /* renamed from: a  reason: collision with root package name */
    private final t f1848a;

    /* renamed from: b  reason: collision with root package name */
    private final Executor f1849b;

    /* renamed from: c  reason: collision with root package name */
    private final k3 f1850c;

    /* renamed from: d  reason: collision with root package name */
    private final d0<y3> f1851d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    final b f1852e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f1853f = false;

    /* renamed from: g  reason: collision with root package name */
    private t.c f1854g = new a();

    class a implements t.c {
        a() {
        }

        public boolean a(@NonNull TotalCaptureResult totalCaptureResult) {
            j3.this.f1852e.a(totalCaptureResult);
            return false;
        }
    }

    interface b {
        void a(@NonNull TotalCaptureResult totalCaptureResult);

        float b();

        void c(@NonNull a.C0162a aVar);

        void d();

        float e();
    }

    j3(@NonNull t tVar, @NonNull f0 f0Var, @NonNull Executor executor) {
        this.f1848a = tVar;
        this.f1849b = executor;
        b b10 = b(f0Var);
        this.f1852e = b10;
        k3 k3Var = new k3(b10.e(), b10.b());
        this.f1850c = k3Var;
        k3Var.f(1.0f);
        this.f1851d = new d0<>(g.e(k3Var));
        tVar.t(this.f1854g);
    }

    private static b b(@NonNull f0 f0Var) {
        if (e(f0Var)) {
            return new a(f0Var);
        }
        return new x1(f0Var);
    }

    @RequiresApi
    private static Range<Float> c(f0 f0Var) {
        try {
            return (Range) f0Var.a(CameraCharacteristics.CONTROL_ZOOM_RATIO_RANGE);
        } catch (AssertionError e10) {
            e2.m("ZoomControl", "AssertionError, fail to get camera characteristic.", e10);
            return null;
        }
    }

    @VisibleForTesting
    static boolean e(f0 f0Var) {
        return Build.VERSION.SDK_INT >= 30 && c(f0Var) != null;
    }

    private void g(y3 y3Var) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            this.f1851d.setValue(y3Var);
        } else {
            this.f1851d.postValue(y3Var);
        }
    }

    /* access modifiers changed from: package-private */
    public void a(@NonNull a.C0162a aVar) {
        this.f1852e.c(aVar);
    }

    /* access modifiers changed from: package-private */
    public LiveData<y3> d() {
        return this.f1851d;
    }

    /* access modifiers changed from: package-private */
    public void f(boolean z10) {
        y3 e10;
        if (this.f1853f != z10) {
            this.f1853f = z10;
            if (!z10) {
                synchronized (this.f1850c) {
                    this.f1850c.f(1.0f);
                    e10 = g.e(this.f1850c);
                }
                g(e10);
                this.f1852e.d();
                this.f1848a.i0();
            }
        }
    }
}
