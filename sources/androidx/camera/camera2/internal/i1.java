package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraCaptureSession;
import android.view.Surface;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import java.util.ArrayList;
import java.util.List;
import n0.c;
import n0.g;

@RequiresApi
public final class i1 {

    @RequiresApi
    static final class a extends CameraCaptureSession.StateCallback {

        /* renamed from: a  reason: collision with root package name */
        private final List<CameraCaptureSession.StateCallback> f1818a = new ArrayList();

        a(@NonNull List<CameraCaptureSession.StateCallback> list) {
            for (CameraCaptureSession.StateCallback next : list) {
                if (!(next instanceof b)) {
                    this.f1818a.add(next);
                }
            }
        }

        public void onActive(@NonNull CameraCaptureSession cameraCaptureSession) {
            for (CameraCaptureSession.StateCallback onActive : this.f1818a) {
                onActive.onActive(cameraCaptureSession);
            }
        }

        @RequiresApi
        public void onCaptureQueueEmpty(@NonNull CameraCaptureSession cameraCaptureSession) {
            for (CameraCaptureSession.StateCallback b10 : this.f1818a) {
                g.b(b10, cameraCaptureSession);
            }
        }

        public void onClosed(@NonNull CameraCaptureSession cameraCaptureSession) {
            for (CameraCaptureSession.StateCallback onClosed : this.f1818a) {
                onClosed.onClosed(cameraCaptureSession);
            }
        }

        public void onConfigureFailed(@NonNull CameraCaptureSession cameraCaptureSession) {
            for (CameraCaptureSession.StateCallback onConfigureFailed : this.f1818a) {
                onConfigureFailed.onConfigureFailed(cameraCaptureSession);
            }
        }

        public void onConfigured(@NonNull CameraCaptureSession cameraCaptureSession) {
            for (CameraCaptureSession.StateCallback onConfigured : this.f1818a) {
                onConfigured.onConfigured(cameraCaptureSession);
            }
        }

        public void onReady(@NonNull CameraCaptureSession cameraCaptureSession) {
            for (CameraCaptureSession.StateCallback onReady : this.f1818a) {
                onReady.onReady(cameraCaptureSession);
            }
        }

        @RequiresApi
        public void onSurfacePrepared(@NonNull CameraCaptureSession cameraCaptureSession, @NonNull Surface surface) {
            for (CameraCaptureSession.StateCallback a10 : this.f1818a) {
                c.a(a10, cameraCaptureSession, surface);
            }
        }
    }

    static final class b extends CameraCaptureSession.StateCallback {
        b() {
        }

        public void onActive(@NonNull CameraCaptureSession cameraCaptureSession) {
        }

        public void onCaptureQueueEmpty(@NonNull CameraCaptureSession cameraCaptureSession) {
        }

        public void onClosed(@NonNull CameraCaptureSession cameraCaptureSession) {
        }

        public void onConfigureFailed(@NonNull CameraCaptureSession cameraCaptureSession) {
        }

        public void onConfigured(@NonNull CameraCaptureSession cameraCaptureSession) {
        }

        public void onReady(@NonNull CameraCaptureSession cameraCaptureSession) {
        }

        public void onSurfacePrepared(@NonNull CameraCaptureSession cameraCaptureSession, @NonNull Surface surface) {
        }
    }

    @NonNull
    public static CameraCaptureSession.StateCallback a(@NonNull List<CameraCaptureSession.StateCallback> list) {
        if (list.isEmpty()) {
            return b();
        }
        if (list.size() == 1) {
            return list.get(0);
        }
        return new a(list);
    }

    @NonNull
    public static CameraCaptureSession.StateCallback b() {
        return new b();
    }
}
