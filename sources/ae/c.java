package ae;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import j3.a;
import j3.b;
import ld.m1;

public final class c implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f19283a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f19284b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f19285c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f19286d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final LinearLayout f19287e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f19288f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f19289g;

    private c(@NonNull LinearLayout linearLayout, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull LinearLayout linearLayout2, @NonNull TextView textView4, @NonNull TextView textView5) {
        this.f19283a = linearLayout;
        this.f19284b = textView;
        this.f19285c = textView2;
        this.f19286d = textView3;
        this.f19287e = linearLayout2;
        this.f19288f = textView4;
        this.f19289g = textView5;
    }

    @NonNull
    public static c a(@NonNull View view) {
        int i10 = m1.ante;
        TextView textView = (TextView) b.a(view, i10);
        if (textView != null) {
            i10 = m1.blinds;
            TextView textView2 = (TextView) b.a(view, i10);
            if (textView2 != null) {
                i10 = m1.level;
                TextView textView3 = (TextView) b.a(view, i10);
                if (textView3 != null) {
                    LinearLayout linearLayout = (LinearLayout) view;
                    i10 = m1.minutes;
                    TextView textView4 = (TextView) b.a(view, i10);
                    if (textView4 != null) {
                        i10 = m1.timeBank;
                        TextView textView5 = (TextView) b.a(view, i10);
                        if (textView5 != null) {
                            return new c(linearLayout, textView, textView2, textView3, linearLayout, textView4, textView5);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }
}
