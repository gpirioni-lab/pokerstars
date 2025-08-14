package x0;

import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.i2;
import androidx.camera.core.impl.q0;
import androidx.camera.core.impl.u0;

@RequiresApi
public final class c implements i2 {
    private static boolean b() {
        return "HONOR".equalsIgnoreCase(Build.BRAND) && "STK-LX1".equalsIgnoreCase(Build.MODEL);
    }

    private static boolean c() {
        return "HUAWEI".equalsIgnoreCase(Build.BRAND) && "SNE-LX1".equalsIgnoreCase(Build.MODEL);
    }

    static boolean e() {
        return c() || b();
    }

    public boolean d(@NonNull u0.a<?> aVar) {
        return aVar != q0.f2356h;
    }
}
