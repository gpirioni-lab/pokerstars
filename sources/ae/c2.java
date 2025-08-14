package ae;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import j3.a;
import j3.b;
import ld.m1;
import ld.o1;

public final class c2 implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f19314a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final AppCompatImageView f19315b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final AppCompatImageView f19316c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final FrameLayout f19317d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ConstraintLayout f19318e;

    private c2(@NonNull ConstraintLayout constraintLayout, @NonNull AppCompatImageView appCompatImageView, @NonNull AppCompatImageView appCompatImageView2, @NonNull FrameLayout frameLayout, @NonNull ConstraintLayout constraintLayout2) {
        this.f19314a = constraintLayout;
        this.f19315b = appCompatImageView;
        this.f19316c = appCompatImageView2;
        this.f19317d = frameLayout;
        this.f19318e = constraintLayout2;
    }

    @NonNull
    public static c2 a(@NonNull View view) {
        int i10 = m1.btnBack;
        AppCompatImageView appCompatImageView = (AppCompatImageView) b.a(view, i10);
        if (appCompatImageView != null) {
            i10 = m1.btnClose;
            AppCompatImageView appCompatImageView2 = (AppCompatImageView) b.a(view, i10);
            if (appCompatImageView2 != null) {
                i10 = m1.fragmentContainer;
                FrameLayout frameLayout = (FrameLayout) b.a(view, i10);
                if (frameLayout != null) {
                    ConstraintLayout constraintLayout = (ConstraintLayout) view;
                    return new c2(constraintLayout, appCompatImageView, appCompatImageView2, frameLayout, constraintLayout);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static c2 c(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(o1.fragment_search_wizard_container, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    public ConstraintLayout b() {
        return this.f19314a;
    }
}
