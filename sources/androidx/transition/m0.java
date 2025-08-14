package androidx.transition;

import android.annotation.SuppressLint;
import android.os.Build;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;

@RequiresApi
class m0 extends k0 {

    /* renamed from: i  reason: collision with root package name */
    private static boolean f6985i = true;

    m0() {
    }

    @SuppressLint({"NewApi"})
    public void g(@NonNull View view, int i10) {
        if (Build.VERSION.SDK_INT == 28) {
            super.g(view, i10);
        } else if (f6985i) {
            try {
                view.setTransitionVisibility(i10);
            } catch (NoSuchMethodError unused) {
                f6985i = false;
            }
        }
    }
}
