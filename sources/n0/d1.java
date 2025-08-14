package n0;

import android.content.Context;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.os.Handler;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.core.util.i;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import n0.g0;
import n0.x0;

@RequiresApi
class d1 implements x0.b {

    /* renamed from: a  reason: collision with root package name */
    final CameraManager f12436a;

    /* renamed from: b  reason: collision with root package name */
    final Object f12437b;

    static final class a {

        /* renamed from: a  reason: collision with root package name */
        final Map<CameraManager.AvailabilityCallback, x0.a> f12438a = new HashMap();

        /* renamed from: b  reason: collision with root package name */
        final Handler f12439b;

        a(@NonNull Handler handler) {
            this.f12439b = handler;
        }
    }

    d1(@NonNull Context context, @Nullable Object obj) {
        this.f12436a = (CameraManager) context.getSystemService("camera");
        this.f12437b = obj;
    }

    static d1 f(@NonNull Context context, @NonNull Handler handler) {
        return new d1(context, new a(handler));
    }

    public void a(@NonNull Executor executor, @NonNull CameraManager.AvailabilityCallback availabilityCallback) {
        if (executor != null) {
            x0.a aVar = null;
            a aVar2 = (a) this.f12437b;
            if (availabilityCallback != null) {
                synchronized (aVar2.f12438a) {
                    aVar = aVar2.f12438a.get(availabilityCallback);
                    if (aVar == null) {
                        aVar = new x0.a(executor, availabilityCallback);
                        aVar2.f12438a.put(availabilityCallback, aVar);
                    }
                }
            }
            this.f12436a.registerAvailabilityCallback(aVar, aVar2.f12439b);
            return;
        }
        throw new IllegalArgumentException("executor was null");
    }

    @NonNull
    public CameraCharacteristics b(@NonNull String str) throws j {
        try {
            return this.f12436a.getCameraCharacteristics(str);
        } catch (CameraAccessException e10) {
            throw j.e(e10);
        }
    }

    public void c(@NonNull String str, @NonNull Executor executor, @NonNull CameraDevice.StateCallback stateCallback) throws j {
        i.g(executor);
        i.g(stateCallback);
        try {
            this.f12436a.openCamera(str, new g0.b(executor, stateCallback), ((a) this.f12437b).f12439b);
        } catch (CameraAccessException e10) {
            throw j.e(e10);
        }
    }

    @NonNull
    public String[] d() throws j {
        try {
            return this.f12436a.getCameraIdList();
        } catch (CameraAccessException e10) {
            throw j.e(e10);
        }
    }

    public void e(@NonNull CameraManager.AvailabilityCallback availabilityCallback) {
        x0.a aVar;
        if (availabilityCallback != null) {
            a aVar2 = (a) this.f12437b;
            synchronized (aVar2.f12438a) {
                aVar = aVar2.f12438a.remove(availabilityCallback);
            }
        } else {
            aVar = null;
        }
        if (aVar != null) {
            aVar.g();
        }
        this.f12436a.unregisterAvailabilityCallback(aVar);
    }
}
