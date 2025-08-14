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
import androidx.emoji.widget.EmojiTextView;
import com.pokerstars.casinog.views.ExoPlayerView;
import j3.a;
import j3.b;
import ld.m1;
import ld.o1;

public final class k implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f19725a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f19726b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final CardView f19727c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ExoPlayerView f19728d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ConstraintLayout f19729e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f19730f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final ImageView f19731g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final Guideline f19732h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final ImageView f19733i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TextView f19734j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TextView f19735k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final ImageView f19736l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final AppCompatImageView f19737m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TextView f19738n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final ConstraintLayout f19739o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final ImageView f19740p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    public final EmojiTextView f19741q;
    @NonNull

    /* renamed from: r  reason: collision with root package name */
    public final TextView f19742r;
    @NonNull

    /* renamed from: s  reason: collision with root package name */
    public final TextView f19743s;
    @NonNull

    /* renamed from: t  reason: collision with root package name */
    public final TextView f19744t;
    @NonNull

    /* renamed from: u  reason: collision with root package name */
    public final TextView f19745u;
    @NonNull

    /* renamed from: v  reason: collision with root package name */
    public final TextView f19746v;

    private k(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull CardView cardView, @NonNull ExoPlayerView exoPlayerView, @NonNull ConstraintLayout constraintLayout2, @NonNull TextView textView2, @NonNull ImageView imageView, @NonNull Guideline guideline, @NonNull ImageView imageView2, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull ImageView imageView3, @NonNull AppCompatImageView appCompatImageView, @NonNull TextView textView5, @NonNull ConstraintLayout constraintLayout3, @NonNull ImageView imageView4, @NonNull EmojiTextView emojiTextView, @NonNull TextView textView6, @NonNull TextView textView7, @NonNull TextView textView8, @NonNull TextView textView9, @NonNull TextView textView10) {
        this.f19725a = constraintLayout;
        this.f19726b = textView;
        this.f19727c = cardView;
        this.f19728d = exoPlayerView;
        this.f19729e = constraintLayout2;
        this.f19730f = textView2;
        this.f19731g = imageView;
        this.f19732h = guideline;
        this.f19733i = imageView2;
        this.f19734j = textView3;
        this.f19735k = textView4;
        this.f19736l = imageView3;
        this.f19737m = appCompatImageView;
        this.f19738n = textView5;
        this.f19739o = constraintLayout3;
        this.f19740p = imageView4;
        this.f19741q = emojiTextView;
        this.f19742r = textView6;
        this.f19743s = textView7;
        this.f19744t = textView8;
        this.f19745u = textView9;
        this.f19746v = textView10;
    }

    @NonNull
    public static k a(@NonNull View view) {
        View view2 = view;
        int i10 = m1.betLimits;
        TextView textView = (TextView) b.a(view2, i10);
        if (textView != null) {
            i10 = m1.card;
            CardView cardView = (CardView) b.a(view2, i10);
            if (cardView != null) {
                i10 = m1.casinoCellVideoView;
                ExoPlayerView exoPlayerView = (ExoPlayerView) b.a(view2, i10);
                if (exoPlayerView != null) {
                    ConstraintLayout constraintLayout = (ConstraintLayout) view2;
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
                                ImageView imageView2 = (ImageView) b.a(view2, i10);
                                if (imageView2 != null) {
                                    i10 = m1.jackpot;
                                    TextView textView3 = (TextView) b.a(view2, i10);
                                    if (textView3 != null) {
                                        i10 = m1.jackpotOverlay;
                                        TextView textView4 = (TextView) b.a(view2, i10);
                                        if (textView4 != null) {
                                            i10 = m1.marketingIcon;
                                            ImageView imageView3 = (ImageView) b.a(view2, i10);
                                            if (imageView3 != null) {
                                                i10 = m1.multiplayerIcon;
                                                AppCompatImageView appCompatImageView = (AppCompatImageView) b.a(view2, i10);
                                                if (appCompatImageView != null) {
                                                    i10 = m1.positionLabel;
                                                    TextView textView5 = (TextView) b.a(view2, i10);
                                                    if (textView5 != null) {
                                                        i10 = m1.positionLayout;
                                                        ConstraintLayout constraintLayout2 = (ConstraintLayout) b.a(view2, i10);
                                                        if (constraintLayout2 != null) {
                                                            i10 = m1.positionShadow;
                                                            ImageView imageView4 = (ImageView) b.a(view2, i10);
                                                            if (imageView4 != null) {
                                                                i10 = m1.tag;
                                                                EmojiTextView emojiTextView = (EmojiTextView) b.a(view2, i10);
                                                                if (emojiTextView != null) {
                                                                    i10 = m1.tag1;
                                                                    TextView textView6 = (TextView) b.a(view2, i10);
                                                                    if (textView6 != null) {
                                                                        i10 = m1.tag2;
                                                                        TextView textView7 = (TextView) b.a(view2, i10);
                                                                        if (textView7 != null) {
                                                                            i10 = m1.tag3;
                                                                            TextView textView8 = (TextView) b.a(view2, i10);
                                                                            if (textView8 != null) {
                                                                                i10 = m1.Eg;
                                                                                TextView textView9 = (TextView) b.a(view2, i10);
                                                                                if (textView9 != null) {
                                                                                    i10 = m1.variantCount;
                                                                                    TextView textView10 = (TextView) b.a(view2, i10);
                                                                                    if (textView10 != null) {
                                                                                        return new k(constraintLayout, textView, cardView, exoPlayerView, constraintLayout, textView2, imageView, guideline, imageView2, textView3, textView4, imageView3, appCompatImageView, textView5, constraintLayout2, imageView4, emojiTextView, textView6, textView7, textView8, textView9, textView10);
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
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static k c(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(o1.cell_game_casino, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    public ConstraintLayout b() {
        return this.f19725a;
    }
}
