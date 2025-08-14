package androidx.core.view;

import android.view.MotionEvent;
import androidx.annotation.NonNull;

public final class b0 {
    public static boolean a(@NonNull MotionEvent motionEvent, int i10) {
        return (motionEvent.getSource() & i10) == i10;
    }
}
