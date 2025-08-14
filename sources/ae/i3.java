package ae;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.pokerstars.casinog.views.MfWebView;
import j3.a;
import j3.b;
import ld.m1;

public final class i3 implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f19658a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final MfWebView f19659b;

    private i3(@NonNull ConstraintLayout constraintLayout, @NonNull MfWebView mfWebView) {
        this.f19658a = constraintLayout;
        this.f19659b = mfWebView;
    }

    @NonNull
    public static i3 a(@NonNull View view) {
        int i10 = m1.webView;
        MfWebView mfWebView = (MfWebView) b.a(view, i10);
        if (mfWebView != null) {
            return new i3((ConstraintLayout) view, mfWebView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }
}
