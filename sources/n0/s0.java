package n0;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.params.SessionConfiguration;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.core.util.i;
import o0.k;

@RequiresApi
class s0 extends q0 {
    s0(@NonNull CameraDevice cameraDevice) {
        super((CameraDevice) i.g(cameraDevice), (Object) null);
    }

    public void a(@NonNull k kVar) throws j {
        SessionConfiguration sessionConfiguration = (SessionConfiguration) kVar.j();
        i.g(sessionConfiguration);
        try {
            this.f12497a.createCaptureSession(sessionConfiguration);
        } catch (CameraAccessException e10) {
            throw j.e(e10);
        }
    }
}
