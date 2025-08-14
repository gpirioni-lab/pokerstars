package q0;

import android.hardware.camera2.CaptureRequest;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.n2;
import m0.a;
import p0.a0;
import p0.l;

@RequiresApi
public class m {
    public static void a(@NonNull n2.b bVar) {
        if (((a0) l.a(a0.class)) != null) {
            a.C0162a aVar = new a.C0162a();
            aVar.e(CaptureRequest.TONEMAP_MODE, 2);
            bVar.g(aVar.c());
        }
    }
}
