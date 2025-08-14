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
import j3.a;
import j3.b;
import ld.m1;
import ld.o1;

public final class m implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final CardView f19832a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f19833b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final CardView f19834c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final AppCompatImageView f19835d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ImageView f19836e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f19837f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final AppCompatImageView f19838g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final AppCompatImageView f19839h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TextView f19840i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TextView f19841j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TextView f19842k;

    private m(@NonNull CardView cardView, @NonNull TextView textView, @NonNull CardView cardView2, @NonNull AppCompatImageView appCompatImageView, @NonNull ImageView imageView, @NonNull TextView textView2, @NonNull AppCompatImageView appCompatImageView2, @NonNull AppCompatImageView appCompatImageView3, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull TextView textView5) {
        this.f19832a = cardView;
        this.f19833b = textView;
        this.f19834c = cardView2;
        this.f19835d = appCompatImageView;
        this.f19836e = imageView;
        this.f19837f = textView2;
        this.f19838g = appCompatImageView2;
        this.f19839h = appCompatImageView3;
        this.f19840i = textView3;
        this.f19841j = textView4;
        this.f19842k = textView5;
    }

    @NonNull
    public static m a(@NonNull View view) {
        int i10 = m1.betLimits;
        TextView textView = (TextView) b.a(view, i10);
        if (textView != null) {
            CardView cardView = (CardView) view;
            i10 = m1.freeSpinsIcon;
            AppCompatImageView appCompatImageView = (AppCompatImageView) b.a(view, i10);
            if (appCompatImageView != null) {
                i10 = m1.f26671f6;
                ImageView imageView = (ImageView) b.a(view, i10);
                if (imageView != null) {
                    i10 = m1.jackpot;
                    TextView textView2 = (TextView) b.a(view, i10);
                    if (textView2 != null) {
                        i10 = m1.marketingIcon;
                        AppCompatImageView appCompatImageView2 = (AppCompatImageView) b.a(view, i10);
                        if (appCompatImageView2 != null) {
                            i10 = m1.multiplayerIcon;
                            AppCompatImageView appCompatImageView3 = (AppCompatImageView) b.a(view, i10);
                            if (appCompatImageView3 != null) {
                                i10 = m1.tag1;
                                TextView textView3 = (TextView) b.a(view, i10);
                                if (textView3 != null) {
                                    i10 = m1.tag2;
                                    TextView textView4 = (TextView) b.a(view, i10);
                                    if (textView4 != null) {
                                        i10 = m1.tag3;
                                        TextView textView5 = (TextView) b.a(view, i10);
                                        if (textView5 != null) {
                                            return new m(cardView, textView, cardView, appCompatImageView, imageView, textView2, appCompatImageView2, appCompatImageView3, textView3, textView4, textView5);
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
    public static m c(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(o1.cell_game_casino_header, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    public CardView b() {
        return this.f19832a;
    }
}
