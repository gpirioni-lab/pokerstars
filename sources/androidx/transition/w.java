package androidx.transition;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewGroupOverlay;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;

@RequiresApi
class w implements x {

    /* renamed from: a  reason: collision with root package name */
    private final ViewGroupOverlay f7040a;

    w(@NonNull ViewGroup viewGroup) {
        this.f7040a = viewGroup.getOverlay();
    }

    public void add(@NonNull Drawable drawable) {
        this.f7040a.add(drawable);
    }

    public void remove(@NonNull Drawable drawable) {
        this.f7040a.remove(drawable);
    }

    public void add(@NonNull View view) {
        this.f7040a.add(view);
    }

    public void remove(@NonNull View view) {
        this.f7040a.remove(view);
    }
}
