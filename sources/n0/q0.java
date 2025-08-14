package n0;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.params.InputConfiguration;
import android.os.Handler;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.core.util.i;
import java.util.List;
import n0.k;
import n0.t0;
import o0.a;
import o0.b;
import o0.k;

@RequiresApi
class q0 extends n0 {
    q0(@NonNull CameraDevice cameraDevice, @Nullable Object obj) {
        super(cameraDevice, obj);
    }

    static q0 h(@NonNull CameraDevice cameraDevice, @NonNull Handler handler) {
        return new q0(cameraDevice, new t0.a(handler));
    }

    public void a(@NonNull k kVar) throws j {
        t0.c(this.f12497a, kVar);
        k.c cVar = new k.c(kVar.a(), kVar.e());
        List<b> c10 = kVar.c();
        Handler handler = ((t0.a) i.g((t0.a) this.f12498b)).f12499a;
        a b10 = kVar.b();
        if (b10 != null) {
            try {
                InputConfiguration inputConfiguration = (InputConfiguration) b10.a();
                i.g(inputConfiguration);
                this.f12497a.createReprocessableCaptureSessionByConfigurations(inputConfiguration, o0.k.h(c10), cVar, handler);
            } catch (CameraAccessException e10) {
                throw j.e(e10);
            }
        } else if (kVar.d() == 1) {
            this.f12497a.createConstrainedHighSpeedCaptureSession(t0.f(c10), cVar, handler);
        } else {
            this.f12497a.createCaptureSessionByOutputConfigurations(o0.k.h(c10), cVar, handler);
        }
    }
}
