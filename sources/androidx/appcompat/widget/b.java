package androidx.appcompat.widget;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;

class b extends Drawable {

    /* renamed from: a  reason: collision with root package name */
    final ActionBarContainer f1207a;

    @RequiresApi
    private static class a {
        public static void a(Drawable drawable, Outline outline) {
            drawable.getOutline(outline);
        }
    }

    public b(ActionBarContainer actionBarContainer) {
        this.f1207a = actionBarContainer;
    }

    public void draw(Canvas canvas) {
        ActionBarContainer actionBarContainer = this.f1207a;
        if (actionBarContainer.f1020h) {
            Drawable drawable = actionBarContainer.f1019g;
            if (drawable != null) {
                drawable.draw(canvas);
                return;
            }
            return;
        }
        Drawable drawable2 = actionBarContainer.f1017e;
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
        ActionBarContainer actionBarContainer2 = this.f1207a;
        Drawable drawable3 = actionBarContainer2.f1018f;
        if (drawable3 != null && actionBarContainer2.f1021i) {
            drawable3.draw(canvas);
        }
    }

    public int getOpacity() {
        return 0;
    }

    @RequiresApi
    public void getOutline(@NonNull Outline outline) {
        ActionBarContainer actionBarContainer = this.f1207a;
        if (!actionBarContainer.f1020h) {
            Drawable drawable = actionBarContainer.f1017e;
            if (drawable != null) {
                a.a(drawable, outline);
            }
        } else if (actionBarContainer.f1019g != null) {
            a.a(actionBarContainer.f1017e, outline);
        }
    }

    public void setAlpha(int i10) {
    }

    public void setColorFilter(ColorFilter colorFilter) {
    }
}
