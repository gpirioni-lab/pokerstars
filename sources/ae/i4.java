package ae;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.SwitchCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import j3.a;
import j3.b;
import ld.m1;

public final class i4 implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f19660a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final SwitchCompat f19661b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f19662c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ConstraintLayout f19663d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f19664e;

    private i4(@NonNull ConstraintLayout constraintLayout, @NonNull SwitchCompat switchCompat, @NonNull TextView textView, @NonNull ConstraintLayout constraintLayout2, @NonNull TextView textView2) {
        this.f19660a = constraintLayout;
        this.f19661b = switchCompat;
        this.f19662c = textView;
        this.f19663d = constraintLayout2;
        this.f19664e = textView2;
    }

    @NonNull
    public static i4 a(@NonNull View view) {
        int i10 = m1.cellSwitch;
        SwitchCompat switchCompat = (SwitchCompat) b.a(view, i10);
        if (switchCompat != null) {
            i10 = m1.leftText;
            TextView textView = (TextView) b.a(view, i10);
            if (textView != null) {
                ConstraintLayout constraintLayout = (ConstraintLayout) view;
                i10 = m1.rightText;
                TextView textView2 = (TextView) b.a(view, i10);
                if (textView2 != null) {
                    return new i4(constraintLayout, switchCompat, textView, constraintLayout, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }
}
