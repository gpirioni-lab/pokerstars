package androidx.transition;

import android.annotation.SuppressLint;
import android.os.Build;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;

class z {

    /* renamed from: a  reason: collision with root package name */
    private static boolean f7041a = true;

    static x a(@NonNull ViewGroup viewGroup) {
        return new w(viewGroup);
    }

    @RequiresApi
    @SuppressLint({"NewApi"})
    private static void b(@NonNull ViewGroup viewGroup, boolean z10) {
        if (f7041a) {
            try {
                viewGroup.suppressLayout(z10);
            } catch (NoSuchMethodError unused) {
                f7041a = false;
            }
        }
    }

    static void c(@NonNull ViewGroup viewGroup, boolean z10) {
        if (Build.VERSION.SDK_INT >= 29) {
            viewGroup.suppressLayout(z10);
        } else {
            b(viewGroup, z10);
        }
    }
}
