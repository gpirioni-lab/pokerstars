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
import com.pokerstars.casinog.views.LiveCasinoBannerView;
import j3.a;
import j3.b;
import ld.m1;
import ld.o1;

public final class n implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final CardView f19872a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f19873b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f19874c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final CardView f19875d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f19876e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final ImageView f19877f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final ImageView f19878g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f19879h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final ImageView f19880i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TextView f19881j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final LiveCasinoBannerView f19882k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TextView f19883l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TextView f19884m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TextView f19885n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final TextView f19886o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final ConstraintLayout f19887p;

    private n(@NonNull CardView cardView, @NonNull TextView textView, @NonNull TextView textView2, @NonNull CardView cardView2, @NonNull TextView textView3, @NonNull ImageView imageView, @NonNull ImageView imageView2, @NonNull TextView textView4, @NonNull ImageView imageView3, @NonNull TextView textView5, @NonNull LiveCasinoBannerView liveCasinoBannerView, @NonNull TextView textView6, @NonNull TextView textView7, @NonNull TextView textView8, @NonNull TextView textView9, @NonNull ConstraintLayout constraintLayout) {
        this.f19872a = cardView;
        this.f19873b = textView;
        this.f19874c = textView2;
        this.f19875d = cardView2;
        this.f19876e = textView3;
        this.f19877f = imageView;
        this.f19878g = imageView2;
        this.f19879h = textView4;
        this.f19880i = imageView3;
        this.f19881j = textView5;
        this.f19882k = liveCasinoBannerView;
        this.f19883l = textView6;
        this.f19884m = textView7;
        this.f19885n = textView8;
        this.f19886o = textView9;
        this.f19887p = constraintLayout;
    }

    @NonNull
    public static n a(@NonNull View view) {
        View view2 = view;
        int i10 = m1.betLimits;
        TextView textView = (TextView) b.a(view2, i10);
        if (textView != null) {
            i10 = m1.blackjackMessageBanner;
            TextView textView2 = (TextView) b.a(view2, i10);
            if (textView2 != null) {
                CardView cardView = (CardView) view2;
                i10 = m1.casinoGameTitle;
                TextView textView3 = (TextView) b.a(view2, i10);
                if (textView3 != null) {
                    i10 = m1.freeSpinsIcon;
                    ImageView imageView = (ImageView) b.a(view2, i10);
                    if (imageView != null) {
                        i10 = m1.f26671f6;
                        ImageView imageView2 = (ImageView) b.a(view2, i10);
                        if (imageView2 != null) {
                            i10 = m1.jackpot;
                            TextView textView4 = (TextView) b.a(view2, i10);
                            if (textView4 != null) {
                                i10 = m1.multiplayerIcon;
                                ImageView imageView3 = (ImageView) b.a(view2, i10);
                                if (imageView3 != null) {
                                    i10 = m1.multiplayerText;
                                    TextView textView5 = (TextView) b.a(view2, i10);
                                    if (textView5 != null) {
                                        i10 = m1.rouletteBannerView;
                                        LiveCasinoBannerView liveCasinoBannerView = (LiveCasinoBannerView) b.a(view2, i10);
                                        if (liveCasinoBannerView != null) {
                                            i10 = m1.tableOpensCountdown;
                                            TextView textView6 = (TextView) b.a(view2, i10);
                                            if (textView6 != null) {
                                                i10 = m1.tag1;
                                                TextView textView7 = (TextView) b.a(view2, i10);
                                                if (textView7 != null) {
                                                    i10 = m1.tag2;
                                                    TextView textView8 = (TextView) b.a(view2, i10);
                                                    if (textView8 != null) {
                                                        i10 = m1.tag3;
                                                        TextView textView9 = (TextView) b.a(view2, i10);
                                                        if (textView9 != null) {
                                                            i10 = m1.topBanner;
                                                            ConstraintLayout constraintLayout = (ConstraintLayout) b.a(view2, i10);
                                                            if (constraintLayout != null) {
                                                                return new n(cardView, textView, textView2, cardView, textView3, imageView, imageView2, textView4, imageView3, textView5, liveCasinoBannerView, textView6, textView7, textView8, textView9, constraintLayout);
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
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static n c(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(o1.cell_game_casino_header_live_casino, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    public CardView b() {
        return this.f19872a;
    }
}
