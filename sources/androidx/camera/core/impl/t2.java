package androidx.camera.core.impl;

import android.util.Size;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import com.google.auto.value.AutoValue;
import z0.d;

@RequiresApi
@AutoValue
public abstract class t2 {

    public enum a {
        VGA(0),
        PREVIEW(1),
        RECORD(2),
        MAXIMUM(3),
        NOT_SUPPORT(4);
        
        final int mId;

        private a(int i10) {
            this.mId = i10;
        }

        /* access modifiers changed from: package-private */
        public int getId() {
            return this.mId;
        }
    }

    public enum b {
        PRIV,
        YUV,
        JPEG,
        RAW
    }

    t2() {
    }

    @NonNull
    public static t2 a(@NonNull b bVar, @NonNull a aVar) {
        return new j(bVar, aVar);
    }

    @NonNull
    public static b d(int i10) {
        if (i10 == 35) {
            return b.YUV;
        }
        if (i10 == 256) {
            return b.JPEG;
        }
        if (i10 == 32) {
            return b.RAW;
        }
        return b.PRIV;
    }

    @NonNull
    public static t2 f(int i10, @NonNull Size size, @NonNull u2 u2Var) {
        a aVar;
        b d10 = d(i10);
        a aVar2 = a.VGA;
        int a10 = d.a(size);
        if (a10 <= d.a(u2Var.b())) {
            aVar = a.VGA;
        } else if (a10 <= d.a(u2Var.c())) {
            aVar = a.PREVIEW;
        } else if (a10 <= d.a(u2Var.d())) {
            aVar = a.RECORD;
        } else {
            aVar = a.MAXIMUM;
        }
        return a(d10, aVar);
    }

    @NonNull
    public abstract a b();

    @NonNull
    public abstract b c();

    public final boolean e(@NonNull t2 t2Var) {
        b c10 = t2Var.c();
        if (t2Var.b().getId() > b().getId() || c10 != c()) {
            return false;
        }
        return true;
    }
}
