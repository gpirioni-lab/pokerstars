package androidx.camera.camera2.internal;

import android.os.Build;
import androidx.annotation.NonNull;
import androidx.camera.core.impl.c3;
import androidx.camera.core.impl.e3;
import androidx.camera.core.impl.h1;
import androidx.camera.core.impl.h2;
import androidx.camera.core.impl.i1;
import androidx.camera.core.impl.n2;
import java.util.Collection;

public final class p2 {
    public static long a(@NonNull Collection<c3<?>> collection, @NonNull Collection<n2> collection2) {
        if (Build.VERSION.SDK_INT < 33) {
            return -1;
        }
        if (collection.isEmpty()) {
            return 0;
        }
        for (n2 l10 : collection2) {
            if (l10.l() == 5) {
                return 0;
            }
        }
        boolean z10 = false;
        boolean z11 = false;
        boolean z12 = false;
        for (c3 next : collection) {
            if (next instanceof h1) {
                return 0;
            }
            if (next instanceof h2) {
                z12 = true;
            } else if (next instanceof i1) {
                if (z11) {
                    return 4;
                }
                z10 = true;
            } else if (!(next instanceof e3)) {
                continue;
            } else if (z10) {
                return 4;
            } else {
                z11 = true;
            }
        }
        if (z10) {
            return 2;
        }
        if (z11) {
            return 3;
        }
        if (!z12) {
            return 0;
        }
        return 1;
    }
}
