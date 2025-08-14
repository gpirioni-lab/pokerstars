package q0;

import android.hardware.camera2.CameraCharacteristics;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.core.e2;
import java.nio.BufferUnderflowException;
import n0.f0;
import p0.l;
import p0.q;

@RequiresApi
public final class f {
    private static boolean a(@NonNull f0 f0Var) {
        Boolean bool = (Boolean) f0Var.a(CameraCharacteristics.FLASH_INFO_AVAILABLE);
        if (bool == null) {
            e2.l("FlashAvailability", "Characteristics did not contain key FLASH_INFO_AVAILABLE. Flash is not available.");
        }
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    private static boolean b(@NonNull f0 f0Var) {
        try {
            return a(f0Var);
        } catch (BufferUnderflowException unused) {
            return false;
        }
    }

    public static boolean c(@NonNull f0 f0Var) {
        Class cls = q.class;
        if (l.a(cls) == null) {
            return a(f0Var);
        }
        e2.a("FlashAvailability", "Device has quirk " + cls.getSimpleName() + ". Checking for flash availability safely...");
        return b(f0Var);
    }
}
