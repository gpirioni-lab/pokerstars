package q0;

import android.hardware.camera2.CaptureRequest;
import android.util.Range;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.j2;
import m0.a;

@RequiresApi
public class a {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private final Range<Integer> f13742a;

    public a(@NonNull j2 j2Var) {
        p0.a aVar = (p0.a) j2Var.b(p0.a.class);
        if (aVar == null) {
            this.f13742a = null;
        } else {
            this.f13742a = aVar.c();
        }
    }

    public void a(@NonNull a.C0162a aVar) {
        Range<Integer> range = this.f13742a;
        if (range != null) {
            aVar.e(CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE, range);
        }
    }
}
