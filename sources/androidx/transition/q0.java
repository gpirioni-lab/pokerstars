package androidx.transition;

import android.view.View;
import android.view.WindowId;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;

@RequiresApi
class q0 implements r0 {

    /* renamed from: a  reason: collision with root package name */
    private final WindowId f7021a;

    q0(@NonNull View view) {
        this.f7021a = view.getWindowId();
    }

    public boolean equals(Object obj) {
        return (obj instanceof q0) && ((q0) obj).f7021a.equals(this.f7021a);
    }

    public int hashCode() {
        return this.f7021a.hashCode();
    }
}
