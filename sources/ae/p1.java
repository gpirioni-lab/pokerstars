package ae;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import j3.a;
import j3.b;
import ld.m1;

public final class p1 implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final FrameLayout f20005a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final LinearLayout f20006b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final FrameLayout f20007c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final LinearLayout f20008d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final LinearLayout f20009e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final ConstraintLayout f20010f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final RecyclerView f20011g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f20012h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TextView f20013i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TextView f20014j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TextView f20015k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TextView f20016l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TextView f20017m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TextView f20018n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final TextView f20019o;

    private p1(@NonNull FrameLayout frameLayout, @NonNull LinearLayout linearLayout, @NonNull FrameLayout frameLayout2, @NonNull LinearLayout linearLayout2, @NonNull LinearLayout linearLayout3, @NonNull ConstraintLayout constraintLayout, @NonNull RecyclerView recyclerView, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull TextView textView5, @NonNull TextView textView6, @NonNull TextView textView7, @NonNull TextView textView8) {
        this.f20005a = frameLayout;
        this.f20006b = linearLayout;
        this.f20007c = frameLayout2;
        this.f20008d = linearLayout2;
        this.f20009e = linearLayout3;
        this.f20010f = constraintLayout;
        this.f20011g = recyclerView;
        this.f20012h = textView;
        this.f20013i = textView2;
        this.f20014j = textView3;
        this.f20015k = textView4;
        this.f20016l = textView5;
        this.f20017m = textView6;
        this.f20018n = textView7;
        this.f20019o = textView8;
    }

    @NonNull
    public static p1 a(@NonNull View view) {
        View view2 = view;
        int i10 = m1.backgroundFrame;
        LinearLayout linearLayout = (LinearLayout) b.a(view2, i10);
        if (linearLayout != null) {
            i10 = m1.flListContainer;
            FrameLayout frameLayout = (FrameLayout) b.a(view2, i10);
            if (frameLayout != null) {
                i10 = m1.llLabelContainer;
                LinearLayout linearLayout2 = (LinearLayout) b.a(view2, i10);
                if (linearLayout2 != null) {
                    i10 = m1.llStickyItem;
                    LinearLayout linearLayout3 = (LinearLayout) b.a(view2, i10);
                    if (linearLayout3 != null) {
                        i10 = m1.mainLayout;
                        ConstraintLayout constraintLayout = (ConstraintLayout) b.a(view2, i10);
                        if (constraintLayout != null) {
                            i10 = m1.rvRecyclerView;
                            RecyclerView recyclerView = (RecyclerView) b.a(view2, i10);
                            if (recyclerView != null) {
                                i10 = m1.tvBounty;
                                TextView textView = (TextView) b.a(view2, i10);
                                if (textView != null) {
                                    i10 = m1.tvBountyLabel;
                                    TextView textView2 = (TextView) b.a(view2, i10);
                                    if (textView2 != null) {
                                        i10 = m1.tvChips;
                                        TextView textView3 = (TextView) b.a(view2, i10);
                                        if (textView3 != null) {
                                            i10 = m1.tvChipsLabel;
                                            TextView textView4 = (TextView) b.a(view2, i10);
                                            if (textView4 != null) {
                                                i10 = m1.tvPlayer;
                                                TextView textView5 = (TextView) b.a(view2, i10);
                                                if (textView5 != null) {
                                                    i10 = m1.tvPlayerLabel;
                                                    TextView textView6 = (TextView) b.a(view2, i10);
                                                    if (textView6 != null) {
                                                        i10 = m1.tvRank;
                                                        TextView textView7 = (TextView) b.a(view2, i10);
                                                        if (textView7 != null) {
                                                            i10 = m1.tvRankLabel;
                                                            TextView textView8 = (TextView) b.a(view2, i10);
                                                            if (textView8 != null) {
                                                                return new p1((FrameLayout) view2, linearLayout, frameLayout, linearLayout2, linearLayout3, constraintLayout, recyclerView, textView, textView2, textView3, textView4, textView5, textView6, textView7, textView8);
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
}
