package ae;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import j3.a;
import j3.b;
import ld.m1;
import ld.o1;

public final class a1 implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final RelativeLayout f19179a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final AppCompatImageView f19180b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ImageView f19181c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ImageView f19182d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ImageView f19183e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final ImageView f19184f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final LinearLayout f19185g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final LinearLayout f19186h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final LinearLayout f19187i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final LinearLayout f19188j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final LinearLayout f19189k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final RelativeLayout f19190l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final RelativeLayout f19191m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final RelativeLayout f19192n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final RelativeLayout f19193o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final RelativeLayout f19194p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    public final TextView f19195q;
    @NonNull

    /* renamed from: r  reason: collision with root package name */
    public final TextView f19196r;
    @NonNull

    /* renamed from: s  reason: collision with root package name */
    public final TextView f19197s;
    @NonNull

    /* renamed from: t  reason: collision with root package name */
    public final TextView f19198t;
    @NonNull

    /* renamed from: u  reason: collision with root package name */
    public final TextView f19199u;
    @NonNull

    /* renamed from: v  reason: collision with root package name */
    public final TextView f19200v;
    @NonNull

    /* renamed from: w  reason: collision with root package name */
    public final TextView f19201w;
    @NonNull

    /* renamed from: x  reason: collision with root package name */
    public final TextView f19202x;
    @NonNull

    /* renamed from: y  reason: collision with root package name */
    public final TextView f19203y;

    private a1(@NonNull RelativeLayout relativeLayout, @NonNull AppCompatImageView appCompatImageView, @NonNull ImageView imageView, @NonNull ImageView imageView2, @NonNull ImageView imageView3, @NonNull ImageView imageView4, @NonNull LinearLayout linearLayout, @NonNull LinearLayout linearLayout2, @NonNull LinearLayout linearLayout3, @NonNull LinearLayout linearLayout4, @NonNull LinearLayout linearLayout5, @NonNull RelativeLayout relativeLayout2, @NonNull RelativeLayout relativeLayout3, @NonNull RelativeLayout relativeLayout4, @NonNull RelativeLayout relativeLayout5, @NonNull RelativeLayout relativeLayout6, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull TextView textView5, @NonNull TextView textView6, @NonNull TextView textView7, @NonNull TextView textView8, @NonNull TextView textView9) {
        this.f19179a = relativeLayout;
        this.f19180b = appCompatImageView;
        this.f19181c = imageView;
        this.f19182d = imageView2;
        this.f19183e = imageView3;
        this.f19184f = imageView4;
        this.f19185g = linearLayout;
        this.f19186h = linearLayout2;
        this.f19187i = linearLayout3;
        this.f19188j = linearLayout4;
        this.f19189k = linearLayout5;
        this.f19190l = relativeLayout2;
        this.f19191m = relativeLayout3;
        this.f19192n = relativeLayout4;
        this.f19193o = relativeLayout5;
        this.f19194p = relativeLayout6;
        this.f19195q = textView;
        this.f19196r = textView2;
        this.f19197s = textView3;
        this.f19198t = textView4;
        this.f19199u = textView5;
        this.f19200v = textView6;
        this.f19201w = textView7;
        this.f19202x = textView8;
        this.f19203y = textView9;
    }

    @NonNull
    public static a1 a(@NonNull View view) {
        View view2 = view;
        int i10 = m1.ivBack;
        AppCompatImageView appCompatImageView = (AppCompatImageView) b.a(view2, i10);
        if (appCompatImageView != null) {
            i10 = m1.ivBonusRoundIcon;
            ImageView imageView = (ImageView) b.a(view2, i10);
            if (imageView != null) {
                i10 = m1.ivFreeSpinIcon;
                ImageView imageView2 = (ImageView) b.a(view2, i10);
                if (imageView2 != null) {
                    i10 = m1.ivMultiplierIcon;
                    ImageView imageView3 = (ImageView) b.a(view2, i10);
                    if (imageView3 != null) {
                        i10 = m1.ivWildsIcon;
                        ImageView imageView4 = (ImageView) b.a(view2, i10);
                        if (imageView4 != null) {
                            i10 = m1.llBonusRoundContainer;
                            LinearLayout linearLayout = (LinearLayout) b.a(view2, i10);
                            if (linearLayout != null) {
                                i10 = m1.llDetailContainer;
                                LinearLayout linearLayout2 = (LinearLayout) b.a(view2, i10);
                                if (linearLayout2 != null) {
                                    i10 = m1.llFreeSpinsContainer;
                                    LinearLayout linearLayout3 = (LinearLayout) b.a(view2, i10);
                                    if (linearLayout3 != null) {
                                        i10 = m1.llMuliplierContainer;
                                        LinearLayout linearLayout4 = (LinearLayout) b.a(view2, i10);
                                        if (linearLayout4 != null) {
                                            i10 = m1.llWildsContainer;
                                            LinearLayout linearLayout5 = (LinearLayout) b.a(view2, i10);
                                            if (linearLayout5 != null) {
                                                RelativeLayout relativeLayout = (RelativeLayout) view2;
                                                i10 = m1.rlBonusRound;
                                                RelativeLayout relativeLayout2 = (RelativeLayout) b.a(view2, i10);
                                                if (relativeLayout2 != null) {
                                                    i10 = m1.rlFreeSpins;
                                                    RelativeLayout relativeLayout3 = (RelativeLayout) b.a(view2, i10);
                                                    if (relativeLayout3 != null) {
                                                        i10 = m1.rlMultipliers;
                                                        RelativeLayout relativeLayout4 = (RelativeLayout) b.a(view2, i10);
                                                        if (relativeLayout4 != null) {
                                                            i10 = m1.rlWilds;
                                                            RelativeLayout relativeLayout5 = (RelativeLayout) b.a(view2, i10);
                                                            if (relativeLayout5 != null) {
                                                                i10 = m1.tvBonusRoundDescription;
                                                                TextView textView = (TextView) b.a(view2, i10);
                                                                if (textView != null) {
                                                                    i10 = m1.tvBonusRoundLabel;
                                                                    TextView textView2 = (TextView) b.a(view2, i10);
                                                                    if (textView2 != null) {
                                                                        i10 = m1.tvFreeSpinLabel;
                                                                        TextView textView3 = (TextView) b.a(view2, i10);
                                                                        if (textView3 != null) {
                                                                            i10 = m1.tvFreeSpinsDescription;
                                                                            TextView textView4 = (TextView) b.a(view2, i10);
                                                                            if (textView4 != null) {
                                                                                i10 = m1.tvMultiplierDescription;
                                                                                TextView textView5 = (TextView) b.a(view2, i10);
                                                                                if (textView5 != null) {
                                                                                    i10 = m1.tvMultiplierLabel;
                                                                                    TextView textView6 = (TextView) b.a(view2, i10);
                                                                                    if (textView6 != null) {
                                                                                        i10 = m1.tvTitle;
                                                                                        TextView textView7 = (TextView) b.a(view2, i10);
                                                                                        if (textView7 != null) {
                                                                                            i10 = m1.tvWildsDescription;
                                                                                            TextView textView8 = (TextView) b.a(view2, i10);
                                                                                            if (textView8 != null) {
                                                                                                i10 = m1.tvWildsLabel;
                                                                                                TextView textView9 = (TextView) b.a(view2, i10);
                                                                                                if (textView9 != null) {
                                                                                                    return new a1(relativeLayout, appCompatImageView, imageView, imageView2, imageView3, imageView4, linearLayout, linearLayout2, linearLayout3, linearLayout4, linearLayout5, relativeLayout, relativeLayout2, relativeLayout3, relativeLayout4, relativeLayout5, textView, textView2, textView3, textView4, textView5, textView6, textView7, textView8, textView9);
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
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static a1 c(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(o1.fragment_game_detail_bonus_feature_layout, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    public RelativeLayout b() {
        return this.f19179a;
    }
}
