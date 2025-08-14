package ae;

import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import j3.a;
import j3.b;
import ld.m1;

public final class d0 implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final RelativeLayout f19338a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final View f19339b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final RelativeLayout f19340c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f19341d;

    private d0(@NonNull RelativeLayout relativeLayout, @NonNull View view, @NonNull RelativeLayout relativeLayout2, @NonNull TextView textView) {
        this.f19338a = relativeLayout;
        this.f19339b = view;
        this.f19340c = relativeLayout2;
        this.f19341d = textView;
    }

    @NonNull
    public static d0 a(@NonNull View view) {
        int i10 = m1.line;
        View a10 = b.a(view, i10);
        if (a10 != null) {
            RelativeLayout relativeLayout = (RelativeLayout) view;
            int i11 = m1.Eg;
            TextView textView = (TextView) b.a(view, i11);
            if (textView != null) {
                return new d0(relativeLayout, a10, relativeLayout, textView);
            }
            i10 = i11;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }
}
