package ae;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import com.pokerstars.casinog.views.AspectRatioImageView;
import j3.a;
import j3.b;
import ld.m1;
import ld.o1;

public final class o implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final CardView f19937a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f19938b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final CardView f19939c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f19940d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ImageView f19941e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final Guideline f19942f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final AspectRatioImageView f19943g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f19944h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final ConstraintLayout f19945i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final ImageView f19946j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final AppCompatImageView f19947k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TextView f19948l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TextView f19949m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TextView f19950n;

    private o(@NonNull CardView cardView, @NonNull TextView textView, @NonNull CardView cardView2, @NonNull TextView textView2, @NonNull ImageView imageView, @NonNull Guideline guideline, @NonNull AspectRatioImageView aspectRatioImageView, @NonNull TextView textView3, @NonNull ConstraintLayout constraintLayout, @NonNull ImageView imageView2, @NonNull AppCompatImageView appCompatImageView, @NonNull TextView textView4, @NonNull TextView textView5, @NonNull TextView textView6) {
        this.f19937a = cardView;
        this.f19938b = textView;
        this.f19939c = cardView2;
        this.f19940d = textView2;
        this.f19941e = imageView;
        this.f19942f = guideline;
        this.f19943g = aspectRatioImageView;
        this.f19944h = textView3;
        this.f19945i = constraintLayout;
        this.f19946j = imageView2;
        this.f19947k = appCompatImageView;
        this.f19948l = textView4;
        this.f19949m = textView5;
        this.f19950n = textView6;
    }

    @NonNull
    public static o a(@NonNull View view) {
        View view2 = view;
        int i10 = m1.betLimits;
        TextView textView = (TextView) b.a(view2, i10);
        if (textView != null) {
            CardView cardView = (CardView) view2;
            i10 = m1.casinoGameTitle;
            TextView textView2 = (TextView) b.a(view2, i10);
            if (textView2 != null) {
                i10 = m1.freeSpinsIcon;
                ImageView imageView = (ImageView) b.a(view2, i10);
                if (imageView != null) {
                    i10 = m1.U5;
                    Guideline guideline = (Guideline) b.a(view2, i10);
                    if (guideline != null) {
                        i10 = m1.f26671f6;
                        AspectRatioImageView aspectRatioImageView = (AspectRatioImageView) b.a(view2, i10);
                        if (aspectRatioImageView != null) {
                            i10 = m1.jackpot;
                            TextView textView3 = (TextView) b.a(view2, i10);
                            if (textView3 != null) {
                                i10 = m1.mainLayout;
                                ConstraintLayout constraintLayout = (ConstraintLayout) b.a(view2, i10);
                                if (constraintLayout != null) {
                                    i10 = m1.marketingIcon;
                                    ImageView imageView2 = (ImageView) b.a(view2, i10);
                                    if (imageView2 != null) {
                                        i10 = m1.multiplayerIcon;
                                        AppCompatImageView appCompatImageView = (AppCompatImageView) b.a(view2, i10);
                                        if (appCompatImageView != null) {
                                            i10 = m1.tag1;
                                            TextView textView4 = (TextView) b.a(view2, i10);
                                            if (textView4 != null) {
                                                i10 = m1.tag2;
                                                TextView textView5 = (TextView) b.a(view2, i10);
                                                if (textView5 != null) {
                                                    i10 = m1.tag3;
                                                    TextView textView6 = (TextView) b.a(view2, i10);
                                                    if (textView6 != null) {
                                                        return new o(cardView, textView, cardView, textView2, imageView, guideline, aspectRatioImageView, textView3, constraintLayout, imageView2, appCompatImageView, textView4, textView5, textView6);
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static o c(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(o1.cell_game_casino_vertical, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    public CardView b() {
        return this.f19937a;
    }
}
