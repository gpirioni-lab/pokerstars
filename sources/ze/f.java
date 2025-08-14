package ze;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.jetbrains.annotations.NotNull;

public final class f extends LinearLayout {

    /* renamed from: a  reason: collision with root package name */
    private final ImageView f40854a;

    /* renamed from: b  reason: collision with root package name */
    private final TextView f40855b;

    /* renamed from: c  reason: collision with root package name */
    private int f40856c;

    /* renamed from: d  reason: collision with root package name */
    private int f40857d;

    public final void setColor(int i10) {
        this.f40857d = i10;
        ImageView imageView = this.f40854a;
        if (imageView != null) {
            imageView.setColorFilter(i10);
        }
        TextView textView = this.f40855b;
        if (textView != null) {
            textView.setTextColor(i10);
        }
    }

    public final void setImageDrawable(@NotNull Drawable drawable) {
        ImageView imageView = this.f40854a;
        if (imageView != null) {
            imageView.setImageDrawable(drawable);
        }
    }

    public void setSelected(boolean z10) {
        int i10;
        super.setSelected(z10);
        ImageView imageView = this.f40854a;
        if (imageView != null) {
            imageView.setSelected(z10);
        }
        TextView textView = this.f40855b;
        if (textView != null) {
            textView.setSelected(z10);
        }
        if (z10) {
            i10 = this.f40856c;
        } else {
            i10 = this.f40857d;
        }
        if (-1 != i10) {
            ImageView imageView2 = this.f40854a;
            if (imageView2 != null) {
                imageView2.setColorFilter(i10);
            }
            TextView textView2 = this.f40855b;
            if (textView2 != null) {
                textView2.setTextColor(i10);
            }
        }
    }

    public final void setSelectedColor(int i10) {
        this.f40856c = i10;
    }

    public final void setText(@NotNull String str) {
        TextView textView = this.f40855b;
        if (textView != null) {
            textView.setText(str);
        }
    }

    public final void setTextSize(float f10) {
        TextView textView = this.f40855b;
        if (textView != null) {
            textView.setTextSize(f10);
        }
    }
}
