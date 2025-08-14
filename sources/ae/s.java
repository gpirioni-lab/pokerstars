package ae;

import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import j3.a;
import j3.b;
import ld.m1;

public final class s implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final CardView f20146a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ImageView f20147b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final CardView f20148c;

    private s(@NonNull CardView cardView, @NonNull ImageView imageView, @NonNull CardView cardView2) {
        this.f20146a = cardView;
        this.f20147b = imageView;
        this.f20148c = cardView2;
    }

    @NonNull
    public static s a(@NonNull View view) {
        int i10 = m1.f26671f6;
        ImageView imageView = (ImageView) b.a(view, i10);
        if (imageView != null) {
            CardView cardView = (CardView) view;
            return new s(cardView, imageView, cardView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }
}
