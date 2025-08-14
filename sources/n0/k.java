package n0;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureFailure;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.os.Build;
import android.os.Handler;
import android.view.Surface;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import java.util.List;
import java.util.concurrent.Executor;

@RequiresApi
public final class k {

    /* renamed from: a  reason: collision with root package name */
    private final a f12456a;

    interface a {
        @NonNull
        CameraCaptureSession a();

        int b(@NonNull List<CaptureRequest> list, @NonNull Executor executor, @NonNull CameraCaptureSession.CaptureCallback captureCallback) throws CameraAccessException;

        int c(@NonNull CaptureRequest captureRequest, @NonNull Executor executor, @NonNull CameraCaptureSession.CaptureCallback captureCallback) throws CameraAccessException;
    }

    @RequiresApi
    static final class b extends CameraCaptureSession.CaptureCallback {

        /* renamed from: a  reason: collision with root package name */
        final CameraCaptureSession.CaptureCallback f12457a;

        /* renamed from: b  reason: collision with root package name */
        private final Executor f12458b;

        b(@NonNull Executor executor, @NonNull CameraCaptureSession.CaptureCallback captureCallback) {
            this.f12458b = executor;
            this.f12457a = captureCallback;
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void h(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, Surface surface, long j10) {
            e.a(this.f12457a, cameraCaptureSession, captureRequest, surface, j10);
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void i(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
            this.f12457a.onCaptureCompleted(cameraCaptureSession, captureRequest, totalCaptureResult);
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void j(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, CaptureFailure captureFailure) {
            this.f12457a.onCaptureFailed(cameraCaptureSession, captureRequest, captureFailure);
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void k(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, CaptureResult captureResult) {
            this.f12457a.onCaptureProgressed(cameraCaptureSession, captureRequest, captureResult);
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void l(CameraCaptureSession cameraCaptureSession, int i10) {
            this.f12457a.onCaptureSequenceAborted(cameraCaptureSession, i10);
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void m(CameraCaptureSession cameraCaptureSession, int i10, long j10) {
            this.f12457a.onCaptureSequenceCompleted(cameraCaptureSession, i10, j10);
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void n(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, long j10, long j11) {
            this.f12457a.onCaptureStarted(cameraCaptureSession, captureRequest, j10, j11);
        }

        @RequiresApi
        public void onCaptureBufferLost(@NonNull CameraCaptureSession cameraCaptureSession, @NonNull CaptureRequest captureRequest, @NonNull Surface surface, long j10) {
            this.f12458b.execute(new m(this, cameraCaptureSession, captureRequest, surface, j10));
        }

        public void onCaptureCompleted(@NonNull CameraCaptureSession cameraCaptureSession, @NonNull CaptureRequest captureRequest, @NonNull TotalCaptureResult totalCaptureResult) {
            this.f12458b.execute(new p(this, cameraCaptureSession, captureRequest, totalCaptureResult));
        }

        public void onCaptureFailed(@NonNull CameraCaptureSession cameraCaptureSession, @NonNull CaptureRequest captureRequest, @NonNull CaptureFailure captureFailure) {
            this.f12458b.execute(new r(this, cameraCaptureSession, captureRequest, captureFailure));
        }

        public void onCaptureProgressed(@NonNull CameraCaptureSession cameraCaptureSession, @NonNull CaptureRequest captureRequest, @NonNull CaptureResult captureResult) {
            this.f12458b.execute(new o(this, cameraCaptureSession, captureRequest, captureResult));
        }

        public void onCaptureSequenceAborted(@NonNull CameraCaptureSession cameraCaptureSession, int i10) {
            this.f12458b.execute(new l(this, cameraCaptureSession, i10));
        }

        public void onCaptureSequenceCompleted(@NonNull CameraCaptureSession cameraCaptureSession, int i10, long j10) {
            this.f12458b.execute(new n(this, cameraCaptureSession, i10, j10));
        }

        public void onCaptureStarted(@NonNull CameraCaptureSession cameraCaptureSession, @NonNull CaptureRequest captureRequest, long j10, long j11) {
            this.f12458b.execute(new q(this, cameraCaptureSession, captureRequest, j10, j11));
        }
    }

    @RequiresApi
    static final class c extends CameraCaptureSession.StateCallback {

        /* renamed from: a  reason: collision with root package name */
        final CameraCaptureSession.StateCallback f12459a;

        /* renamed from: b  reason: collision with root package name */
        private final Executor f12460b;

        c(@NonNull Executor executor, @NonNull CameraCaptureSession.StateCallback stateCallback) {
            this.f12460b = executor;
            this.f12459a = stateCallback;
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void h(CameraCaptureSession cameraCaptureSession) {
            this.f12459a.onActive(cameraCaptureSession);
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void i(CameraCaptureSession cameraCaptureSession) {
            g.b(this.f12459a, cameraCaptureSession);
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void j(CameraCaptureSession cameraCaptureSession) {
            this.f12459a.onClosed(cameraCaptureSession);
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void k(CameraCaptureSession cameraCaptureSession) {
            this.f12459a.onConfigureFailed(cameraCaptureSession);
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void l(CameraCaptureSession cameraCaptureSession) {
            this.f12459a.onConfigured(cameraCaptureSession);
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void m(CameraCaptureSession cameraCaptureSession) {
            this.f12459a.onReady(cameraCaptureSession);
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void n(CameraCaptureSession cameraCaptureSession, Surface surface) {
            c.a(this.f12459a, cameraCaptureSession, surface);
        }

        public void onActive(@NonNull CameraCaptureSession cameraCaptureSession) {
            this.f12460b.execute(new v(this, cameraCaptureSession));
        }

        @RequiresApi
        public void onCaptureQueueEmpty(@NonNull CameraCaptureSession cameraCaptureSession) {
            this.f12460b.execute(new u(this, cameraCaptureSession));
        }

        public void onClosed(@NonNull CameraCaptureSession cameraCaptureSession) {
            this.f12460b.execute(new t(this, cameraCaptureSession));
        }

        public void onConfigureFailed(@NonNull CameraCaptureSession cameraCaptureSession) {
            this.f12460b.execute(new w(this, cameraCaptureSession));
        }

        public void onConfigured(@NonNull CameraCaptureSession cameraCaptureSession) {
            this.f12460b.execute(new s(this, cameraCaptureSession));
        }

        public void onReady(@NonNull CameraCaptureSession cameraCaptureSession) {
            this.f12460b.execute(new x(this, cameraCaptureSession));
        }

        @RequiresApi
        public void onSurfacePrepared(@NonNull CameraCaptureSession cameraCaptureSession, @NonNull Surface surface) {
            this.f12460b.execute(new y(this, cameraCaptureSession, surface));
        }
    }

    private k(@NonNull CameraCaptureSession cameraCaptureSession, @NonNull Handler handler) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f12456a = new b0(cameraCaptureSession);
        } else {
            this.f12456a = c0.d(cameraCaptureSession, handler);
        }
    }

    @NonNull
    public static k d(@NonNull CameraCaptureSession cameraCaptureSession, @NonNull Handler handler) {
        return new k(cameraCaptureSession, handler);
    }

    public int a(@NonNull List<CaptureRequest> list, @NonNull Executor executor, @NonNull CameraCaptureSession.CaptureCallback captureCallback) throws CameraAccessException {
        return this.f12456a.b(list, executor, captureCallback);
    }

    public int b(@NonNull CaptureRequest captureRequest, @NonNull Executor executor, @NonNull CameraCaptureSession.CaptureCallback captureCallback) throws CameraAccessException {
        return this.f12456a.c(captureRequest, executor, captureCallback);
    }

    @NonNull
    public CameraCaptureSession c() {
        return this.f12456a.a();
    }
}
