package m0;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.a2;
import androidx.camera.core.impl.f2;
import androidx.camera.core.impl.u0;
import androidx.camera.core.impl.z1;
import androidx.camera.core.l0;
import r0.j;

@RequiresApi
public final class a extends j {
    public static final u0.a<Integer> B = u0.a.a("camera2.captureRequest.templateType", Integer.TYPE);
    public static final u0.a<Long> C = u0.a.a("camera2.cameraCaptureSession.streamUseCase", Long.TYPE);
    public static final u0.a<CameraDevice.StateCallback> D = u0.a.a("camera2.cameraDevice.stateCallback", CameraDevice.StateCallback.class);
    public static final u0.a<CameraCaptureSession.StateCallback> E = u0.a.a("camera2.cameraCaptureSession.stateCallback", CameraCaptureSession.StateCallback.class);
    public static final u0.a<CameraCaptureSession.CaptureCallback> F = u0.a.a("camera2.cameraCaptureSession.captureCallback", CameraCaptureSession.CaptureCallback.class);
    public static final u0.a<c> G = u0.a.a("camera2.cameraEvent.callback", c.class);
    public static final u0.a<Object> H = u0.a.a("camera2.captureRequest.tag", Object.class);
    public static final u0.a<String> I = u0.a.a("camera2.cameraCaptureSession.physicalCameraId", String.class);

    /* renamed from: m0.a$a  reason: collision with other inner class name */
    public static final class C0162a implements l0<a> {

        /* renamed from: a  reason: collision with root package name */
        private final a2 f12226a = a2.L();

        @NonNull
        public z1 a() {
            return this.f12226a;
        }

        @NonNull
        public a c() {
            return new a(f2.J(this.f12226a));
        }

        @NonNull
        public C0162a d(@NonNull u0 u0Var) {
            for (u0.a next : u0Var.c()) {
                this.f12226a.o(next, u0Var.a(next));
            }
            return this;
        }

        @NonNull
        public <ValueT> C0162a e(@NonNull CaptureRequest.Key<ValueT> key, @NonNull ValueT valuet) {
            this.f12226a.o(a.H(key), valuet);
            return this;
        }
    }

    public a(@NonNull u0 u0Var) {
        super(u0Var);
    }

    @NonNull
    public static u0.a<Object> H(@NonNull CaptureRequest.Key<?> key) {
        return u0.a.b("camera2.captureRequest.option." + key.getName(), Object.class, key);
    }

    @Nullable
    public c I(@Nullable c cVar) {
        return (c) getConfig().d(G, cVar);
    }

    @NonNull
    public j J() {
        return j.a.e(getConfig()).d();
    }

    @Nullable
    public Object K(@Nullable Object obj) {
        return getConfig().d(H, obj);
    }

    public int L(int i10) {
        return ((Integer) getConfig().d(B, Integer.valueOf(i10))).intValue();
    }

    @Nullable
    public CameraDevice.StateCallback M(@Nullable CameraDevice.StateCallback stateCallback) {
        return (CameraDevice.StateCallback) getConfig().d(D, stateCallback);
    }

    @Nullable
    public String N(@Nullable String str) {
        return (String) getConfig().d(I, str);
    }

    @Nullable
    public CameraCaptureSession.CaptureCallback O(@Nullable CameraCaptureSession.CaptureCallback captureCallback) {
        return (CameraCaptureSession.CaptureCallback) getConfig().d(F, captureCallback);
    }

    @Nullable
    public CameraCaptureSession.StateCallback P(@Nullable CameraCaptureSession.StateCallback stateCallback) {
        return (CameraCaptureSession.StateCallback) getConfig().d(E, stateCallback);
    }

    public long Q(long j10) {
        return ((Long) getConfig().d(C, Long.valueOf(j10))).longValue();
    }
}
