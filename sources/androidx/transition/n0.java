package androidx.transition;

import android.graphics.Matrix;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;

@RequiresApi
class n0 extends m0 {
    n0() {
    }

    public float c(@NonNull View view) {
        return view.getTransitionAlpha();
    }

    public void e(@NonNull View view, int i10, int i11, int i12, int i13) {
        view.setLeftTopRightBottom(i10, i11, i12, i13);
    }

    public void f(@NonNull View view, float f10) {
        view.setTransitionAlpha(f10);
    }

    public void g(@NonNull View view, int i10) {
        view.setTransitionVisibility(i10);
    }

    public void h(@NonNull View view, @NonNull Matrix matrix) {
        view.transformMatrixToGlobal(matrix);
    }

    public void i(@NonNull View view, @NonNull Matrix matrix) {
        view.transformMatrixToLocal(matrix);
    }
}
