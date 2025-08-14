package androidx.camera.camera2.internal;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.core.x;
import n0.j;

@RequiresApi
public final class m1 {
    @NonNull
    public static x a(@NonNull j jVar) {
        int d10 = jVar.d();
        int i10 = 5;
        if (d10 == 1) {
            i10 = 1;
        } else if (d10 == 2) {
            i10 = 2;
        } else if (d10 == 3) {
            i10 = 3;
        } else if (d10 == 4) {
            i10 = 4;
        } else if (d10 != 5) {
            if (d10 != 10001) {
                i10 = 0;
            } else {
                i10 = 6;
            }
        }
        return new x(i10, jVar);
    }
}
