package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraCaptureSession;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.n;

@RequiresApi
final class o1 extends n {

    /* renamed from: a  reason: collision with root package name */
    private final CameraCaptureSession.CaptureCallback f1924a;

    private o1(CameraCaptureSession.CaptureCallback captureCallback) {
        if (captureCallback != null) {
            this.f1924a = captureCallback;
            return;
        }
        throw new NullPointerException("captureCallback is null");
    }

    static o1 d(CameraCaptureSession.CaptureCallback captureCallback) {
        return new o1(captureCallback);
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public CameraCaptureSession.CaptureCallback e() {
        return this.f1924a;
    }
}
