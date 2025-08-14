package androidx.transition;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewOverlay;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;

@RequiresApi
class a0 implements b0 {

    /* renamed from: a  reason: collision with root package name */
    private final ViewOverlay f6903a;

    a0(@NonNull View view) {
        this.f6903a = view.getOverlay();
    }

    public void add(@NonNull Drawable drawable) {
        this.f6903a.add(drawable);
    }

    public void remove(@NonNull Drawable drawable) {
        this.f6903a.remove(drawable);
    }
}
