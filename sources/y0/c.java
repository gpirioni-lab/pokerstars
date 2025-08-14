package y0;

import android.media.MediaCodec;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.n2;
import androidx.camera.core.impl.z0;
import androidx.camera.core.n2;
import androidx.camera.core.v3;
import java.util.Collections;
import java.util.List;
import x0.a;
import x0.f;

@RequiresApi
public class c {

    /* renamed from: a  reason: collision with root package name */
    private final boolean f16192a;

    public c() {
        boolean z10;
        if (a.a(f.class) != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        this.f16192a = z10;
    }

    private int b(@NonNull z0 z0Var) {
        if (z0Var.e() == MediaCodec.class || z0Var.e() == v3.class) {
            return 2;
        }
        if (z0Var.e() == n2.class) {
            return 0;
        }
        return 1;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ int c(n2.e eVar, n2.e eVar2) {
        return b(eVar.d()) - b(eVar2.d());
    }

    public void d(@NonNull List<n2.e> list) {
        if (this.f16192a) {
            Collections.sort(list, new b(this));
        }
    }
}
