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

public final class p implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final CardView f19984a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f19985b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f19986c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final CardView f19987d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f19988e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final ImageView f19989f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final ImageView f19990g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f19991h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final ConstraintLayout f19992i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final ImageView f19993j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TextView f19994k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final LiveCasinoBannerView f19995l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TextView f19996m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TextView f19997n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final TextView f19998o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final TextView f19999p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    public final ConstraintLayout f20000q;

    private p(@NonNull CardView cardView, @NonNull TextView textView, @NonNull TextView textView2, @NonNull CardView cardView2, @NonNull TextView textView3, @NonNull ImageView imageView, @NonNull ImageView imageView2, @NonNull TextView textView4, @NonNull ConstraintLayout constraintLayout, @NonNull ImageView imageView3, @NonNull TextView textView5, @NonNull LiveCasinoBannerView liveCasinoBannerView, @NonNull TextView textView6, @NonNull TextView textView7, @NonNull TextView textView8, @NonNull TextView textView9, @NonNull ConstraintLayout constraintLayout2) {
        this.f19984a = cardView;
        this.f19985b = textView;
        this.f19986c = textView2;
        this.f19987d = cardView2;
        this.f19988e = textView3;
        this.f19989f = imageView;
        this.f19990g = imageView2;
        this.f19991h = textView4;
        this.f19992i = constraintLayout;
        this.f19993j = imageView3;
        this.f19994k = textView5;
        this.f19995l = liveCasinoBannerView;
        this.f19996m = textView6;
        this.f19997n = textView7;
        this.f19998o = textView8;
        this.f19999p = textView9;
        this.f20000q = constraintLayout2;
    }

    @NonNull
    public static p a(@NonNull View view) {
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
                                i10 = m1.mainLayout;
                                ConstraintLayout constraintLayout = (ConstraintLayout) b.a(view2, i10);
                                if (constraintLayout != null) {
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
                                                                ConstraintLayout constraintLayout2 = (ConstraintLayout) b.a(view2, i10);
                                                                if (constraintLayout2 != null) {
                                                                    return new p(cardView, textView, textView2, cardView, textView3, imageView, imageView2, textView4, constraintLayout, imageView3, textView5, liveCasinoBannerView, textView6, textView7, textView8, textView9, constraintLayout2);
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
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static p c(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(o1.cell_game_casino_vertical_live_casino, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    public CardView b() {
        return this.f19984a;
    }
}
