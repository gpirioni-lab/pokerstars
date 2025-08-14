package n0;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.os.Handler;
import android.view.Surface;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.e2;
import androidx.core.util.i;
import java.util.ArrayList;
import java.util.List;
import n0.g0;
import n0.k;
import o0.b;
import o0.k;

@RequiresApi
class t0 implements g0.a {

    /* renamed from: a  reason: collision with root package name */
    final CameraDevice f12497a;

    /* renamed from: b  reason: collision with root package name */
    final Object f12498b;

    static class a {

        /* renamed from: a  reason: collision with root package name */
        final Handler f12499a;

        a(@NonNull Handler handler) {
            this.f12499a = handler;
        }
    }

    t0(@NonNull CameraDevice cameraDevice, @Nullable Object obj) {
        this.f12497a = (CameraDevice) i.g(cameraDevice);
        this.f12498b = obj;
    }

    private static void b(CameraDevice cameraDevice, @NonNull List<b> list) {
        String id2 = cameraDevice.getId();
        for (b c10 : list) {
            String c11 = c10.c();
            if (c11 != null && !c11.isEmpty()) {
                e2.l("CameraDeviceCompat", "Camera " + id2 + ": Camera doesn't support physicalCameraId " + c11 + ". Ignoring.");
            }
        }
    }

    static void c(CameraDevice cameraDevice, k kVar) {
        i.g(cameraDevice);
        i.g(kVar);
        i.g(kVar.e());
        List<b> c10 = kVar.c();
        if (c10 == null) {
            throw new IllegalArgumentException("Invalid output configurations");
        } else if (kVar.a() != null) {
            b(cameraDevice, c10);
        } else {
            throw new IllegalArgumentException("Invalid executor");
        }
    }

    static t0 d(@NonNull CameraDevice cameraDevice, @NonNull Handler handler) {
        return new t0(cameraDevice, new a(handler));
    }

    static List<Surface> f(@NonNull List<b> list) {
        ArrayList arrayList = new ArrayList(list.size());
        for (b d10 : list) {
            arrayList.add(d10.d());
        }
        return arrayList;
    }

    public void a(@NonNull k kVar) throws j {
        c(this.f12497a, kVar);
        if (kVar.b() != null) {
            throw new IllegalArgumentException("Reprocessing sessions not supported until API 23");
        } else if (kVar.d() != 1) {
            k.c cVar = new k.c(kVar.a(), kVar.e());
            e(this.f12497a, f(kVar.c()), cVar, ((a) this.f12498b).f12499a);
        } else {
            throw new IllegalArgumentException("High speed capture sessions not supported until API 23");
        }
    }

    /* access modifiers changed from: package-private */
    public void e(@NonNull CameraDevice cameraDevice, @NonNull List<Surface> list, @NonNull CameraCaptureSession.StateCallback stateCallback, @NonNull Handler handler) throws j {
        try {
            cameraDevice.createCaptureSession(list, stateCallback, handler);
        } catch (CameraAccessException e10) {
            throw j.e(e10);
        }
    }
}
