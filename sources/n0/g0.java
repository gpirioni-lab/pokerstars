package n0;

import android.hardware.camera2.CameraDevice;
import android.os.Build;
import android.os.Handler;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import java.util.concurrent.Executor;
import o0.k;

@RequiresApi
public final class g0 {

    /* renamed from: a  reason: collision with root package name */
    private final a f12443a;

    interface a {
        void a(@NonNull k kVar) throws j;
    }

    @RequiresApi
    static final class b extends CameraDevice.StateCallback {

        /* renamed from: a  reason: collision with root package name */
        final CameraDevice.StateCallback f12444a;

        /* renamed from: b  reason: collision with root package name */
        private final Executor f12445b;

        b(@NonNull Executor executor, @NonNull CameraDevice.StateCallback stateCallback) {
            this.f12445b = executor;
            this.f12444a = stateCallback;
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void e(CameraDevice cameraDevice) {
            this.f12444a.onClosed(cameraDevice);
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void f(CameraDevice cameraDevice) {
            this.f12444a.onDisconnected(cameraDevice);
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void g(CameraDevice cameraDevice, int i10) {
            this.f12444a.onError(cameraDevice, i10);
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void h(CameraDevice cameraDevice) {
            this.f12444a.onOpened(cameraDevice);
        }

        public void onClosed(@NonNull CameraDevice cameraDevice) {
            this.f12445b.execute(new h0(this, cameraDevice));
        }

        public void onDisconnected(@NonNull CameraDevice cameraDevice) {
            this.f12445b.execute(new i0(this, cameraDevice));
        }

        public void onError(@NonNull CameraDevice cameraDevice, int i10) {
            this.f12445b.execute(new k0(this, cameraDevice, i10));
        }

        public void onOpened(@NonNull CameraDevice cameraDevice) {
            this.f12445b.execute(new j0(this, cameraDevice));
        }
    }

    private g0(@NonNull CameraDevice cameraDevice, @NonNull Handler handler) {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 28) {
            this.f12443a = new s0(cameraDevice);
        } else if (i10 >= 24) {
            this.f12443a = q0.h(cameraDevice, handler);
        } else if (i10 >= 23) {
            this.f12443a = n0.g(cameraDevice, handler);
        } else {
            this.f12443a = t0.d(cameraDevice, handler);
        }
    }

    @NonNull
    public static g0 b(@NonNull CameraDevice cameraDevice, @NonNull Handler handler) {
        return new g0(cameraDevice, handler);
    }

    public void a(@NonNull k kVar) throws j {
        this.f12443a.a(kVar);
    }
}
