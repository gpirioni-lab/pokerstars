package ae;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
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
import ld.o1;

public final class g3 implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final CardView f19569a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final CardView f19570b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final AspectRatioImageView f19571c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ImageView f19572d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ConstraintLayout f19573e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f19574f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f19575g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f19576h;

    private g3(@NonNull CardView cardView, @NonNull CardView cardView2, @NonNull AspectRatioImageView aspectRatioImageView, @NonNull ImageView imageView, @NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3) {
        this.f19569a = cardView;
        this.f19570b = cardView2;
        this.f19571c = aspectRatioImageView;
        this.f19572d = imageView;
        this.f19573e = constraintLayout;
        this.f19574f = textView;
        this.f19575g = textView2;
        this.f19576h = textView3;
    }

    @NonNull
    public static g3 a(@NonNull View view) {
        CardView cardView = (CardView) view;
        int i10 = m1.f26671f6;
        AspectRatioImageView aspectRatioImageView = (AspectRatioImageView) b.a(view, i10);
        if (aspectRatioImageView != null) {
            i10 = m1.imageBottom;
            ImageView imageView = (ImageView) b.a(view, i10);
            if (imageView != null) {
                i10 = m1.mainLayout;
                ConstraintLayout constraintLayout = (ConstraintLayout) b.a(view, i10);
                if (constraintLayout != null) {
                    i10 = m1.textBottomInfo;
                    TextView textView = (TextView) b.a(view, i10);
                    if (textView != null) {
                        i10 = m1.textBottomLabel;
                        TextView textView2 = (TextView) b.a(view, i10);
                        if (textView2 != null) {
                            i10 = m1.textTopInfo;
                            TextView textView3 = (TextView) b.a(view, i10);
                            if (textView3 != null) {
                                return new g3(cardView, cardView, aspectRatioImageView, imageView, constraintLayout, textView, textView2, textView3);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static g3 c(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(o1.lobby_spin_of_the_day_cell_item, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    public CardView b() {
        return this.f19569a;
    }
}
