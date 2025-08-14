package q0;

import android.util.Size;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import androidx.camera.core.impl.t2;
import p0.l;
import p0.o;

@RequiresApi
public class j {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private final o f13753a;

    public j() {
        this((o) l.a(o.class));
    }

    @NonNull
    public Size a(@NonNull Size size) {
        Size b10;
        boolean z10;
        o oVar = this.f13753a;
        if (oVar == null || (b10 = oVar.b(t2.b.PRIV)) == null) {
            return size;
        }
        if (b10.getWidth() * b10.getHeight() > size.getWidth() * size.getHeight()) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            return b10;
        }
        return size;
    }

    @VisibleForTesting
    j(@Nullable o oVar) {
        this.f13753a = oVar;
    }
}
