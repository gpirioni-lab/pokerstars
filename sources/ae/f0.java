package ae;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import j3.a;
import j3.b;
import ld.m1;
import ld.o1;

public final class f0 implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final CardView f19450a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final CardView f19451b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ImageView f19452c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f19453d;

    private f0(@NonNull CardView cardView, @NonNull CardView cardView2, @NonNull ImageView imageView, @NonNull TextView textView) {
        this.f19450a = cardView;
        this.f19451b = cardView2;
        this.f19452c = imageView;
        this.f19453d = textView;
    }

    @NonNull
    public static f0 a(@NonNull View view) {
        CardView cardView = (CardView) view;
        int i10 = m1.ivError;
        ImageView imageView = (ImageView) b.a(view, i10);
        if (imageView != null) {
            i10 = m1.tvError;
            TextView textView = (TextView) b.a(view, i10);
            if (textView != null) {
                return new f0(cardView, cardView, imageView, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static f0 b(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(o1.error_view, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }
}
