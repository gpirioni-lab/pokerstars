package ae;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import com.google.android.material.card.MaterialCardView;
import com.pokerstars.casinog.views.AspectRatioImageView;
import j3.a;
import j3.b;
import ld.m1;
import ld.o1;

public final class y implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final MaterialCardView f20323a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final MaterialCardView f20324b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final Group f20325c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final AspectRatioImageView f20326d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ConstraintLayout f20327e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final ConstraintLayout f20328f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f20329g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f20330h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TextView f20331i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TextView f20332j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TextView f20333k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TextView f20334l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TextView f20335m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final Barrier f20336n;

    private y(@NonNull MaterialCardView materialCardView, @NonNull MaterialCardView materialCardView2, @NonNull Group group, @NonNull AspectRatioImageView aspectRatioImageView, @NonNull ConstraintLayout constraintLayout, @NonNull ConstraintLayout constraintLayout2, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull TextView textView5, @NonNull TextView textView6, @NonNull TextView textView7, @NonNull Barrier barrier) {
        this.f20323a = materialCardView;
        this.f20324b = materialCardView2;
        this.f20325c = group;
        this.f20326d = aspectRatioImageView;
        this.f20327e = constraintLayout;
        this.f20328f = constraintLayout2;
        this.f20329g = textView;
        this.f20330h = textView2;
        this.f20331i = textView3;
        this.f20332j = textView4;
        this.f20333k = textView5;
        this.f20334l = textView6;
        this.f20335m = textView7;
        this.f20336n = barrier;
    }

    @NonNull
    public static y a(@NonNull View view) {
        MaterialCardView materialCardView = (MaterialCardView) view;
        int i10 = m1.clubIdGroup;
        Group group = (Group) b.a(view, i10);
        if (group != null) {
            i10 = m1.ivClubIcon;
            AspectRatioImageView aspectRatioImageView = (AspectRatioImageView) b.a(view, i10);
            if (aspectRatioImageView != null) {
                i10 = m1.mainLayout;
                ConstraintLayout constraintLayout = (ConstraintLayout) b.a(view, i10);
                if (constraintLayout != null) {
                    i10 = m1.rlClubLayout;
                    ConstraintLayout constraintLayout2 = (ConstraintLayout) b.a(view, i10);
                    if (constraintLayout2 != null) {
                        i10 = m1.tvClubIdLabel;
                        TextView textView = (TextView) b.a(view, i10);
                        if (textView != null) {
                            i10 = m1.tvClubIdValue;
                            TextView textView2 = (TextView) b.a(view, i10);
                            if (textView2 != null) {
                                i10 = m1.tvClubMembersLabel;
                                TextView textView3 = (TextView) b.a(view, i10);
                                if (textView3 != null) {
                                    i10 = m1.tvClubMembersValue;
                                    TextView textView4 = (TextView) b.a(view, i10);
                                    if (textView4 != null) {
                                        i10 = m1.tvClubNameValue;
                                        TextView textView5 = (TextView) b.a(view, i10);
                                        if (textView5 != null) {
                                            i10 = m1.tvStatusLabel;
                                            TextView textView6 = (TextView) b.a(view, i10);
                                            if (textView6 != null) {
                                                i10 = m1.tvStatusValue;
                                                TextView textView7 = (TextView) b.a(view, i10);
                                                if (textView7 != null) {
                                                    i10 = m1.values_barrier;
                                                    Barrier barrier = (Barrier) b.a(view, i10);
                                                    if (barrier != null) {
                                                        return new y(materialCardView, materialCardView, group, aspectRatioImageView, constraintLayout, constraintLayout2, textView, textView2, textView3, textView4, textView5, textView6, textView7, barrier);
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
    public static y c(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(o1.club_item, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    public MaterialCardView b() {
        return this.f20323a;
    }
}
