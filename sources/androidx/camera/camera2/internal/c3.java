package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.os.Handler;
import android.view.Surface;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.e2;
import androidx.camera.core.impl.j2;
import androidx.camera.core.impl.z0;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import o0.k;
import q0.g;
import q0.h;
import q0.v;
import u0.f;

@RequiresApi
class c3 extends x2 {

    /* renamed from: o  reason: collision with root package name */
    private final Object f1682o = new Object();
    @Nullable

    /* renamed from: p  reason: collision with root package name */
    private List<z0> f1683p;
    @Nullable

    /* renamed from: q  reason: collision with root package name */
    ListenableFuture<Void> f1684q;

    /* renamed from: r  reason: collision with root package name */
    private final h f1685r;

    /* renamed from: s  reason: collision with root package name */
    private final v f1686s;

    /* renamed from: t  reason: collision with root package name */
    private final g f1687t;

    c3(@NonNull j2 j2Var, @NonNull j2 j2Var2, @NonNull w1 w1Var, @NonNull Executor executor, @NonNull ScheduledExecutorService scheduledExecutorService, @NonNull Handler handler) {
        super(w1Var, executor, scheduledExecutorService, handler);
        this.f1685r = new h(j2Var, j2Var2);
        this.f1686s = new v(j2Var);
        this.f1687t = new g(j2Var2);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O() {
        N("Session call super.close()");
        super.close();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P(r2 r2Var) {
        super.r(r2Var);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ ListenableFuture Q(CameraDevice cameraDevice, k kVar, List list) {
        return super.j(cameraDevice, kVar, list);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ int R(CaptureRequest captureRequest, CameraCaptureSession.CaptureCallback captureCallback) throws CameraAccessException {
        return super.g(captureRequest, captureCallback);
    }

    /* access modifiers changed from: package-private */
    public void N(String str) {
        e2.a("SyncCaptureSessionImpl", "[" + this + "] " + str);
    }

    public void close() {
        N("Session call close()");
        this.f1686s.f();
        this.f1686s.c().addListener(new z2(this), b());
    }

    public int g(@NonNull CaptureRequest captureRequest, @NonNull CameraCaptureSession.CaptureCallback captureCallback) throws CameraAccessException {
        return this.f1686s.h(captureRequest, captureCallback, new y2(this));
    }

    @NonNull
    public ListenableFuture<List<Surface>> i(@NonNull List<z0> list, long j10) {
        ListenableFuture<List<Surface>> i10;
        synchronized (this.f1682o) {
            this.f1683p = list;
            i10 = super.i(list, j10);
        }
        return i10;
    }

    @NonNull
    public ListenableFuture<Void> j(@NonNull CameraDevice cameraDevice, @NonNull k kVar, @NonNull List<z0> list) {
        ListenableFuture<Void> j10;
        synchronized (this.f1682o) {
            ListenableFuture<Void> g10 = this.f1686s.g(cameraDevice, kVar, list, this.f2081b.e(), new a3(this));
            this.f1684q = g10;
            j10 = f.j(g10);
        }
        return j10;
    }

    @NonNull
    public ListenableFuture<Void> n() {
        return this.f1686s.c();
    }

    public void p(@NonNull r2 r2Var) {
        synchronized (this.f1682o) {
            this.f1685r.a(this.f1683p);
        }
        N("onClosed()");
        super.p(r2Var);
    }

    public void r(@NonNull r2 r2Var) {
        N("Session onConfigured()");
        this.f1687t.c(r2Var, this.f2081b.f(), this.f2081b.d(), new b3(this));
    }

    public boolean stop() {
        boolean stop;
        synchronized (this.f1682o) {
            if (C()) {
                this.f1685r.a(this.f1683p);
            } else {
                ListenableFuture<Void> listenableFuture = this.f1684q;
                if (listenableFuture != null) {
                    listenableFuture.cancel(true);
                }
            }
            stop = super.stop();
        }
        return stop;
    }
}
