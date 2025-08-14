package ae;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.flexbox.FlexboxLayout;
import j3.a;
import j3.b;
import ld.m1;

public final class v2 implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f20265a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final FlexboxLayout f20266b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ConstraintLayout f20267c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f20268d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f20269e;

    private v2(@NonNull ConstraintLayout constraintLayout, @NonNull FlexboxLayout flexboxLayout, @NonNull ConstraintLayout constraintLayout2, @NonNull TextView textView, @NonNull TextView textView2) {
        this.f20265a = constraintLayout;
        this.f20266b = flexboxLayout;
        this.f20267c = constraintLayout2;
        this.f20268d = textView;
        this.f20269e = textView2;
    }

    @NonNull
    public static v2 a(@NonNull View view) {
        int i10 = m1.fblLogos;
        FlexboxLayout flexboxLayout = (FlexboxLayout) b.a(view, i10);
        if (flexboxLayout != null) {
            ConstraintLayout constraintLayout = (ConstraintLayout) view;
            i10 = m1.tvClock;
            TextView textView = (TextView) b.a(view, i10);
            if (textView != null) {
                i10 = m1.tvHtml;
                TextView textView2 = (TextView) b.a(view, i10);
                if (textView2 != null) {
                    return new v2(constraintLayout, flexboxLayout, constraintLayout, textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public ConstraintLayout b() {
        return this.f20265a;
    }
}
