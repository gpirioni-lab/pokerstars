package ae;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import j3.a;
import j3.b;
import ld.m1;

public final class f3 implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f19464a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Barrier f19465b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ConstraintLayout f19466c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f19467d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f19468e;

    private f3(@NonNull ConstraintLayout constraintLayout, @NonNull Barrier barrier, @NonNull ConstraintLayout constraintLayout2, @NonNull TextView textView, @NonNull TextView textView2) {
        this.f19464a = constraintLayout;
        this.f19465b = barrier;
        this.f19466c = constraintLayout2;
        this.f19467d = textView;
        this.f19468e = textView2;
    }

    @NonNull
    public static f3 a(@NonNull View view) {
        int i10 = m1.barrierCz;
        Barrier barrier = (Barrier) b.a(view, i10);
        if (barrier != null) {
            ConstraintLayout constraintLayout = (ConstraintLayout) view;
            i10 = m1.timerOverlayCz;
            TextView textView = (TextView) b.a(view, i10);
            if (textView != null) {
                i10 = m1.warningMessageOverlayCz;
                TextView textView2 = (TextView) b.a(view, i10);
                if (textView2 != null) {
                    return new f3(constraintLayout, barrier, constraintLayout, textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }
}
