package ae;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.pokerstars.casinog.views.AspectRatioImageView;
import j3.a;
import j3.b;
import ld.m1;

public final class h3 implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f19609a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    public final CardView f19610b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    public final AspectRatioImageView f19611c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    public final ImageView f19612d;
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    public final ConstraintLayout f19613e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final ConstraintLayout f19614f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f19615g;
    @Nullable

    /* renamed from: h  reason: collision with root package name */
    public final TextView f19616h;
    @Nullable

    /* renamed from: i  reason: collision with root package name */
    public final TextView f19617i;
    @Nullable

    /* renamed from: j  reason: collision with root package name */
    public final TextView f19618j;

    private h3(@NonNull ConstraintLayout constraintLayout, @Nullable CardView cardView, @Nullable AspectRatioImageView aspectRatioImageView, @Nullable ImageView imageView, @Nullable ConstraintLayout constraintLayout2, @NonNull ConstraintLayout constraintLayout3, @NonNull TextView textView, @Nullable TextView textView2, @Nullable TextView textView3, @Nullable TextView textView4) {
        this.f19609a = constraintLayout;
        this.f19610b = cardView;
        this.f19611c = aspectRatioImageView;
        this.f19612d = imageView;
        this.f19613e = constraintLayout2;
        this.f19614f = constraintLayout3;
        this.f19615g = textView;
        this.f19616h = textView2;
        this.f19617i = textView3;
        this.f19618j = textView4;
    }

    @NonNull
    public static h3 a(@NonNull View view) {
        CardView cardView = (CardView) b.a(view, m1.card);
        AspectRatioImageView aspectRatioImageView = (AspectRatioImageView) b.a(view, m1.f26671f6);
        ImageView imageView = (ImageView) b.a(view, m1.imageBottom);
        ConstraintLayout constraintLayout = (ConstraintLayout) b.a(view, m1.mainLayout);
        ConstraintLayout constraintLayout2 = (ConstraintLayout) view;
        int i10 = m1.sotdLabelText;
        TextView textView = (TextView) b.a(view, i10);
        if (textView != null) {
            return new h3(constraintLayout2, cardView, aspectRatioImageView, imageView, constraintLayout, constraintLayout2, textView, (TextView) b.a(view, m1.textBottomInfo), (TextView) b.a(view, m1.textBottomLabel), (TextView) b.a(view, m1.textTopInfo));
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public ConstraintLayout b() {
        return this.f19609a;
    }
}
