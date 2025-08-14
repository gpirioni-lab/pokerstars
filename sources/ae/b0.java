package ae;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import j3.a;
import j3.b;
import ld.m1;

public final class b0 implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f19234a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ConstraintLayout f19235b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f19236c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f19237d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f19238e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f19239f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f19240g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f19241h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TextView f19242i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TextView f19243j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TextView f19244k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TextView f19245l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TextView f19246m;

    private b0(@NonNull ConstraintLayout constraintLayout, @NonNull ConstraintLayout constraintLayout2, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull TextView textView5, @NonNull TextView textView6, @NonNull TextView textView7, @NonNull TextView textView8, @NonNull TextView textView9, @NonNull TextView textView10, @NonNull TextView textView11) {
        this.f19234a = constraintLayout;
        this.f19235b = constraintLayout2;
        this.f19236c = textView;
        this.f19237d = textView2;
        this.f19238e = textView3;
        this.f19239f = textView4;
        this.f19240g = textView5;
        this.f19241h = textView6;
        this.f19242i = textView7;
        this.f19243j = textView8;
        this.f19244k = textView9;
        this.f19245l = textView10;
        this.f19246m = textView11;
    }

    @NonNull
    public static b0 a(@NonNull View view) {
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        int i10 = m1.info_amount_balance;
        TextView textView = (TextView) b.a(view, i10);
        if (textView != null) {
            i10 = m1.info_amount_loss;
            TextView textView2 = (TextView) b.a(view, i10);
            if (textView2 != null) {
                i10 = m1.info_amount_wagers;
                TextView textView3 = (TextView) b.a(view, i10);
                if (textView3 != null) {
                    i10 = m1.info_amount_win;
                    TextView textView4 = (TextView) b.a(view, i10);
                    if (textView4 != null) {
                        i10 = m1.info_amount_win_loss;
                        TextView textView5 = (TextView) b.a(view, i10);
                        if (textView5 != null) {
                            i10 = m1.label_balance;
                            TextView textView6 = (TextView) b.a(view, i10);
                            if (textView6 != null) {
                                i10 = m1.label_loss;
                                TextView textView7 = (TextView) b.a(view, i10);
                                if (textView7 != null) {
                                    i10 = m1.label_wagers;
                                    TextView textView8 = (TextView) b.a(view, i10);
                                    if (textView8 != null) {
                                        i10 = m1.label_win;
                                        TextView textView9 = (TextView) b.a(view, i10);
                                        if (textView9 != null) {
                                            i10 = m1.label_win_loss;
                                            TextView textView10 = (TextView) b.a(view, i10);
                                            if (textView10 != null) {
                                                i10 = m1.session_title;
                                                TextView textView11 = (TextView) b.a(view, i10);
                                                if (textView11 != null) {
                                                    return new b0(constraintLayout, constraintLayout, textView, textView2, textView3, textView4, textView5, textView6, textView7, textView8, textView9, textView10, textView11);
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
