package q0;

import android.annotation.SuppressLint;
import android.hardware.camera2.CaptureRequest;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import m0.a;
import p0.l;
import p0.u;

@RequiresApi
public class i {
    @SuppressLint({"NewApi"})
    public void a(int i10, @NonNull a.C0162a aVar) {
        if (((u) l.a(u.class)) != null) {
            if (i10 == 0) {
                aVar.e(CaptureRequest.CONTROL_ENABLE_ZSL, Boolean.TRUE);
            } else if (i10 == 1) {
                aVar.e(CaptureRequest.CONTROL_ENABLE_ZSL, Boolean.FALSE);
            }
        }
    }
}
