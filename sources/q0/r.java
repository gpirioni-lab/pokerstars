package q0;

import android.hardware.camera2.CaptureRequest;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.q0;
import androidx.camera.core.impl.z0;
import java.util.List;
import m0.a;
import p0.e0;
import p0.l;

@RequiresApi
public class r {

    /* renamed from: a  reason: collision with root package name */
    private final boolean f13762a;

    public r() {
        boolean z10;
        if (l.a(e0.class) != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        this.f13762a = z10;
    }

    @NonNull
    public q0 a(@NonNull q0 q0Var) {
        q0.a aVar = new q0.a();
        aVar.q(q0Var.g());
        for (z0 f10 : q0Var.e()) {
            aVar.f(f10);
        }
        aVar.e(q0Var.d());
        a.C0162a aVar2 = new a.C0162a();
        aVar2.e(CaptureRequest.FLASH_MODE, 0);
        aVar.e(aVar2.c());
        return aVar.h();
    }

    public boolean b(@NonNull List<CaptureRequest> list, boolean z10) {
        if (!this.f13762a || !z10) {
            return false;
        }
        for (CaptureRequest captureRequest : list) {
            Integer num = (Integer) captureRequest.get(CaptureRequest.FLASH_MODE);
            if (num != null && num.intValue() == 2) {
                return true;
            }
        }
        return false;
    }
}
