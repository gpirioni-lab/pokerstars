package androidx.transition;

import android.annotation.SuppressLint;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;

@RequiresApi
class k0 extends i0 {

    /* renamed from: h  reason: collision with root package name */
    private static boolean f6971h = true;

    k0() {
    }

    @SuppressLint({"NewApi"})
    public void e(@NonNull View view, int i10, int i11, int i12, int i13) {
        if (f6971h) {
            try {
                view.setLeftTopRightBottom(i10, i11, i12, i13);
            } catch (NoSuchMethodError unused) {
                f6971h = false;
            }
        }
    }
}
