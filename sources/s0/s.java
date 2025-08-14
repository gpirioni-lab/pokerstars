package s0;

import a1.n;
import a1.o;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.core.ImageProcessingUtil;
import androidx.camera.core.a3;
import androidx.camera.core.impl.utils.i;
import androidx.camera.core.r1;
import androidx.camera.core.v1;
import androidx.camera.core.x1;
import java.util.Objects;

@RequiresApi
public class s implements n<o<byte[]>, o<v1>> {
    @NonNull
    /* renamed from: a */
    public o<v1> apply(@NonNull o<byte[]> oVar) throws r1 {
        a3 a3Var = new a3(x1.a(oVar.h().getWidth(), oVar.h().getHeight(), 256, 2));
        v1 e10 = ImageProcessingUtil.e(a3Var, oVar.c());
        a3Var.l();
        Objects.requireNonNull(e10);
        i d10 = oVar.d();
        Objects.requireNonNull(d10);
        return o.k(e10, d10, oVar.b(), oVar.f(), oVar.g(), oVar.a());
    }
}
