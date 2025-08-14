package ae;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import j3.a;
import j3.b;
import ld.m1;

public final class t3 implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f20203a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f20204b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f20205c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f20206d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ConstraintLayout f20207e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f20208f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f20209g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f20210h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TextView f20211i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TextView f20212j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TextView f20213k;

    private t3(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull ConstraintLayout constraintLayout2, @NonNull TextView textView4, @NonNull TextView textView5, @NonNull TextView textView6, @NonNull TextView textView7, @NonNull TextView textView8, @NonNull TextView textView9) {
        this.f20203a = constraintLayout;
        this.f20204b = textView;
        this.f20205c = textView2;
        this.f20206d = textView3;
        this.f20207e = constraintLayout2;
        this.f20208f = textView4;
        this.f20209g = textView5;
        this.f20210h = textView6;
        this.f20211i = textView7;
        this.f20212j = textView8;
        this.f20213k = textView9;
    }

    @NonNull
    public static t3 a(@NonNull View view) {
        int i10 = m1.centerCross;
        TextView textView = (TextView) b.a(view, i10);
        if (textView != null) {
            i10 = m1.eastLabel;
            TextView textView2 = (TextView) b.a(view, i10);
            if (textView2 != null) {
                i10 = m1.eastValue;
                TextView textView3 = (TextView) b.a(view, i10);
                if (textView3 != null) {
                    ConstraintLayout constraintLayout = (ConstraintLayout) view;
                    i10 = m1.northLabel;
                    TextView textView4 = (TextView) b.a(view, i10);
                    if (textView4 != null) {
                        i10 = m1.northValue;
                        TextView textView5 = (TextView) b.a(view, i10);
                        if (textView5 != null) {
                            i10 = m1.southLabel;
                            TextView textView6 = (TextView) b.a(view, i10);
                            if (textView6 != null) {
                                i10 = m1.southValue;
                                TextView textView7 = (TextView) b.a(view, i10);
                                if (textView7 != null) {
                                    i10 = m1.westLabel;
                                    TextView textView8 = (TextView) b.a(view, i10);
                                    if (textView8 != null) {
                                        i10 = m1.westValue;
                                        TextView textView9 = (TextView) b.a(view, i10);
                                        if (textView9 != null) {
                                            return new t3(constraintLayout, textView, textView2, textView3, constraintLayout, textView4, textView5, textView6, textView7, textView8, textView9);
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
