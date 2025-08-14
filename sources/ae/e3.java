package ae;

import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import j3.a;
import j3.b;
import ld.m1;

public final class e3 implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final RelativeLayout f19418a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final RelativeLayout f19419b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f19420c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f19421d;

    private e3(@NonNull RelativeLayout relativeLayout, @NonNull RelativeLayout relativeLayout2, @NonNull TextView textView, @NonNull TextView textView2) {
        this.f19418a = relativeLayout;
        this.f19419b = relativeLayout2;
        this.f19420c = textView;
        this.f19421d = textView2;
    }

    @NonNull
    public static e3 a(@NonNull View view) {
        RelativeLayout relativeLayout = (RelativeLayout) view;
        int i10 = m1.timerOverlay;
        TextView textView = (TextView) b.a(view, i10);
        if (textView != null) {
            i10 = m1.warningMessageOverlay;
            TextView textView2 = (TextView) b.a(view, i10);
            if (textView2 != null) {
                return new e3(relativeLayout, relativeLayout, textView, textView2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }
}
