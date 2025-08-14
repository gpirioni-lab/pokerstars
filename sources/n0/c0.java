package n0;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import android.os.Handler;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.core.util.i;
import java.util.List;
import java.util.concurrent.Executor;
import n0.k;

@RequiresApi
class c0 implements k.a {

    /* renamed from: a  reason: collision with root package name */
    final CameraCaptureSession f12433a;

    /* renamed from: b  reason: collision with root package name */
    final Object f12434b;

    private static class a {

        /* renamed from: a  reason: collision with root package name */
        final Handler f12435a;

        a(@NonNull Handler handler) {
            this.f12435a = handler;
        }
    }

    c0(@NonNull CameraCaptureSession cameraCaptureSession, @Nullable Object obj) {
        this.f12433a = (CameraCaptureSession) i.g(cameraCaptureSession);
        this.f12434b = obj;
    }

    static k.a d(@NonNull CameraCaptureSession cameraCaptureSession, @NonNull Handler handler) {
        return new c0(cameraCaptureSession, new a(handler));
    }

    @NonNull
    public CameraCaptureSession a() {
        return this.f12433a;
    }

    public int b(@NonNull List<CaptureRequest> list, @NonNull Executor executor, @NonNull CameraCaptureSession.CaptureCallback captureCallback) throws CameraAccessException {
        return this.f12433a.captureBurst(list, new k.b(executor, captureCallback), ((a) this.f12434b).f12435a);
    }

    public int c(@NonNull CaptureRequest captureRequest, @NonNull Executor executor, @NonNull CameraCaptureSession.CaptureCallback captureCallback) throws CameraAccessException {
        return this.f12433a.setRepeatingRequest(captureRequest, new k.b(executor, captureCallback), ((a) this.f12434b).f12435a);
    }
}
