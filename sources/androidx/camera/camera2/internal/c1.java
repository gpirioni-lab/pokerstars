package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import android.os.Build;
import android.view.Surface;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.e2;
import androidx.camera.core.impl.q0;
import androidx.camera.core.impl.u0;
import androidx.camera.core.impl.w;
import androidx.camera.core.impl.z0;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import r0.j;

@RequiresApi
class c1 {

    @RequiresApi
    static class a {
        static CaptureRequest.Builder a(@NonNull CameraDevice cameraDevice, @NonNull TotalCaptureResult totalCaptureResult) throws CameraAccessException {
            return cameraDevice.createReprocessCaptureRequest(totalCaptureResult);
        }
    }

    private static void a(CaptureRequest.Builder builder, u0 u0Var) {
        j d10 = j.a.e(u0Var).d();
        for (u0.a aVar : d10.c()) {
            CaptureRequest.Key key = (CaptureRequest.Key) aVar.d();
            try {
                builder.set(key, d10.a(aVar));
            } catch (IllegalArgumentException unused) {
                e2.c("Camera2CaptureRequestBuilder", "CaptureRequest.Key is not supported: " + key);
            }
        }
    }

    @Nullable
    public static CaptureRequest b(@NonNull q0 q0Var, @Nullable CameraDevice cameraDevice, @NonNull Map<z0, Surface> map) throws CameraAccessException {
        CaptureRequest.Builder builder;
        if (cameraDevice == null) {
            return null;
        }
        List<Surface> d10 = d(q0Var.e(), map);
        if (d10.isEmpty()) {
            return null;
        }
        w c10 = q0Var.c();
        if (Build.VERSION.SDK_INT < 23 || q0Var.g() != 5 || c10 == null || !(c10.d() instanceof TotalCaptureResult)) {
            e2.a("Camera2CaptureRequestBuilder", "createCaptureRequest");
            builder = cameraDevice.createCaptureRequest(q0Var.g());
        } else {
            e2.a("Camera2CaptureRequestBuilder", "createReprocessCaptureRequest");
            builder = a.a(cameraDevice, (TotalCaptureResult) c10.d());
        }
        a(builder, q0Var.d());
        u0 d11 = q0Var.d();
        u0.a<Integer> aVar = q0.f2356h;
        if (d11.b(aVar)) {
            builder.set(CaptureRequest.JPEG_ORIENTATION, (Integer) q0Var.d().a(aVar));
        }
        u0 d12 = q0Var.d();
        u0.a<Integer> aVar2 = q0.f2357i;
        if (d12.b(aVar2)) {
            builder.set(CaptureRequest.JPEG_QUALITY, Byte.valueOf(((Integer) q0Var.d().a(aVar2)).byteValue()));
        }
        for (Surface addTarget : d10) {
            builder.addTarget(addTarget);
        }
        builder.setTag(q0Var.f());
        return builder.build();
    }

    @Nullable
    public static CaptureRequest c(@NonNull q0 q0Var, @Nullable CameraDevice cameraDevice) throws CameraAccessException {
        if (cameraDevice == null) {
            return null;
        }
        CaptureRequest.Builder createCaptureRequest = cameraDevice.createCaptureRequest(q0Var.g());
        a(createCaptureRequest, q0Var.d());
        return createCaptureRequest.build();
    }

    @NonNull
    private static List<Surface> d(List<z0> list, Map<z0, Surface> map) {
        ArrayList arrayList = new ArrayList();
        for (z0 z0Var : list) {
            Surface surface = map.get(z0Var);
            if (surface != null) {
                arrayList.add(surface);
            } else {
                throw new IllegalArgumentException("DeferrableSurface not in configuredSurfaceMap");
            }
        }
        return arrayList;
    }
}
