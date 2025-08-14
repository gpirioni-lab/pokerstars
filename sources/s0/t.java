package s0;

import a1.n;
import a1.o;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.core.b3;
import androidx.camera.core.c2;
import androidx.camera.core.r1;
import androidx.camera.core.v1;

@RequiresApi
public class t implements n<o<v1>, v1> {
    @NonNull
    /* renamed from: a */
    public v1 apply(@NonNull o<v1> oVar) throws r1 {
        v1 c10 = oVar.c();
        b3 b3Var = new b3(c10, oVar.h(), c2.e(c10.G0().b(), c10.G0().getTimestamp(), oVar.f(), oVar.g()));
        b3Var.U(oVar.b());
        return b3Var;
    }
}
