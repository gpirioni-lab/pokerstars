package ae;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import j3.a;
import j3.b;
import ld.m1;

public final class s2 implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f20175a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f20176b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f20177c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ConstraintLayout f20178d;

    private s2(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull TextView textView2, @NonNull ConstraintLayout constraintLayout2) {
        this.f20175a = constraintLayout;
        this.f20176b = textView;
        this.f20177c = textView2;
        this.f20178d = constraintLayout2;
    }

    @NonNull
    public static s2 a(@NonNull View view) {
        int i10 = m1.infoMessage;
        TextView textView = (TextView) b.a(view, i10);
        if (textView != null) {
            i10 = m1.infoTitle;
            TextView textView2 = (TextView) b.a(view, i10);
            if (textView2 != null) {
                ConstraintLayout constraintLayout = (ConstraintLayout) view;
                return new s2(constraintLayout, textView, textView2, constraintLayout);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }
}
