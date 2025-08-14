package ae;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.pokerstars.casinog.views.MfWebView;
import j3.a;

public final class o1 implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final MfWebView f19959a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final MfWebView f19960b;

    private o1(@NonNull MfWebView mfWebView, @NonNull MfWebView mfWebView2) {
        this.f19959a = mfWebView;
        this.f19960b = mfWebView2;
    }

    @NonNull
    public static o1 a(@NonNull View view) {
        if (view != null) {
            MfWebView mfWebView = (MfWebView) view;
            return new o1(mfWebView, mfWebView);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static o1 c(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(ld.o1.fragment_nem_id, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    public MfWebView b() {
        return this.f19959a;
    }
}
