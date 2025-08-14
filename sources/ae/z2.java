package ae;

import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.pokerstars.casinog.views.AspectRatioImageView;
import j3.a;
import j3.b;
import ld.m1;

public final class z2 implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f20398a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f20399b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final CardView f20400c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ConstraintLayout f20401d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final AspectRatioImageView f20402e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final Button f20403f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f20404g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f20405h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final RecyclerView f20406i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final ConstraintLayout f20407j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final ConstraintLayout f20408k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final LinearLayout f20409l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TextView f20410m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final ConstraintLayout f20411n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final TextView f20412o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final TextView f20413p;

    private z2(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull CardView cardView, @NonNull ConstraintLayout constraintLayout2, @NonNull AspectRatioImageView aspectRatioImageView, @NonNull Button button, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull RecyclerView recyclerView, @NonNull ConstraintLayout constraintLayout3, @NonNull ConstraintLayout constraintLayout4, @NonNull LinearLayout linearLayout, @NonNull TextView textView4, @NonNull ConstraintLayout constraintLayout5, @NonNull TextView textView5, @NonNull TextView textView6) {
        this.f20398a = constraintLayout;
        this.f20399b = textView;
        this.f20400c = cardView;
        this.f20401d = constraintLayout2;
        this.f20402e = aspectRatioImageView;
        this.f20403f = button;
        this.f20404g = textView2;
        this.f20405h = textView3;
        this.f20406i = recyclerView;
        this.f20407j = constraintLayout3;
        this.f20408k = constraintLayout4;
        this.f20409l = linearLayout;
        this.f20410m = textView4;
        this.f20411n = constraintLayout5;
        this.f20412o = textView5;
        this.f20413p = textView6;
    }

    @NonNull
    public static z2 a(@NonNull View view) {
        View view2 = view;
        int i10 = m1.additionalText;
        TextView textView = (TextView) b.a(view2, i10);
        if (textView != null) {
            i10 = m1.additionalTextCard;
            CardView cardView = (CardView) b.a(view2, i10);
            if (cardView != null) {
                i10 = m1.additionalTextLayout;
                ConstraintLayout constraintLayout = (ConstraintLayout) b.a(view2, i10);
                if (constraintLayout != null) {
                    i10 = m1.backgroundImage;
                    AspectRatioImageView aspectRatioImageView = (AspectRatioImageView) b.a(view2, i10);
                    if (aspectRatioImageView != null) {
                        i10 = m1.btnJoinClub;
                        Button button = (Button) b.a(view2, i10);
                        if (button != null) {
                            i10 = m1.f26674p3;
                            TextView textView2 = (TextView) b.a(view2, i10);
                            if (textView2 != null) {
                                i10 = m1.gameCount;
                                TextView textView3 = (TextView) b.a(view2, i10);
                                if (textView3 != null) {
                                    i10 = m1.list;
                                    RecyclerView recyclerView = (RecyclerView) b.a(view2, i10);
                                    if (recyclerView != null) {
                                        i10 = m1.listContainer;
                                        ConstraintLayout constraintLayout2 = (ConstraintLayout) b.a(view2, i10);
                                        if (constraintLayout2 != null) {
                                            ConstraintLayout constraintLayout3 = (ConstraintLayout) view2;
                                            i10 = m1.rlJoinClubContainer;
                                            LinearLayout linearLayout = (LinearLayout) b.a(view2, i10);
                                            if (linearLayout != null) {
                                                i10 = m1.Eg;
                                                TextView textView4 = (TextView) b.a(view2, i10);
                                                if (textView4 != null) {
                                                    i10 = m1.titleContainer;
                                                    ConstraintLayout constraintLayout4 = (ConstraintLayout) b.a(view2, i10);
                                                    if (constraintLayout4 != null) {
                                                        i10 = m1.tvJoinClub;
                                                        TextView textView5 = (TextView) b.a(view2, i10);
                                                        if (textView5 != null) {
                                                            i10 = m1.tvNoGames;
                                                            TextView textView6 = (TextView) b.a(view2, i10);
                                                            if (textView6 != null) {
                                                                return new z2(constraintLayout3, textView, cardView, constraintLayout, aspectRatioImageView, button, textView2, textView3, recyclerView, constraintLayout2, constraintLayout3, linearLayout, textView4, constraintLayout4, textView5, textView6);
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
