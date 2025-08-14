package androidx.transition;

import android.annotation.SuppressLint;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;

@RequiresApi
class f0 extends o0 {

    /* renamed from: e  reason: collision with root package name */
    private static boolean f6962e = true;

    f0() {
    }

    public void a(@NonNull View view) {
    }

    @SuppressLint({"NewApi"})
    public float c(@NonNull View view) {
        if (f6962e) {
            try {
                return view.getTransitionAlpha();
            } catch (NoSuchMethodError unused) {
                f6962e = false;
            }
        }
        return view.getAlpha();
    }

    public void d(@NonNull View view) {
    }

    @SuppressLint({"NewApi"})
    public void f(@NonNull View view, float f10) {
        if (f6962e) {
            try {
                view.setTransitionAlpha(f10);
                return;
            } catch (NoSuchMethodError unused) {
                f6962e = false;
            }
        }
        view.setAlpha(f10);
    }
}
