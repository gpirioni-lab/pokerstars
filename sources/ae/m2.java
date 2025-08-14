package ae;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import com.google.android.flexbox.FlexboxLayout;
import j3.a;
import j3.b;
import ld.m1;
import ld.o1;

public final class m2 implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final FrameLayout f19858a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final LinearLayout f19859b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final FlexboxLayout f19860c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ConstraintLayout f19861d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final Button f19862e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final NestedScrollView f19863f;

    private m2(@NonNull FrameLayout frameLayout, @NonNull LinearLayout linearLayout, @NonNull FlexboxLayout flexboxLayout, @NonNull ConstraintLayout constraintLayout, @NonNull Button button, @NonNull NestedScrollView nestedScrollView) {
        this.f19858a = frameLayout;
        this.f19859b = linearLayout;
        this.f19860c = flexboxLayout;
        this.f19861d = constraintLayout;
        this.f19862e = button;
        this.f19863f = nestedScrollView;
    }

    @NonNull
    public static m2 a(@NonNull View view) {
        int i10 = m1.backgroundFrame;
        LinearLayout linearLayout = (LinearLayout) b.a(view, i10);
        if (linearLayout != null) {
            i10 = m1.bodyLayout;
            FlexboxLayout flexboxLayout = (FlexboxLayout) b.a(view, i10);
            if (flexboxLayout != null) {
                i10 = m1.mainLayout;
                ConstraintLayout constraintLayout = (ConstraintLayout) b.a(view, i10);
                if (constraintLayout != null) {
                    i10 = m1.register;
                    Button button = (Button) b.a(view, i10);
                    if (button != null) {
                        i10 = m1.scroll;
                        NestedScrollView nestedScrollView = (NestedScrollView) b.a(view, i10);
                        if (nestedScrollView != null) {
                            return new m2((FrameLayout) view, linearLayout, flexboxLayout, constraintLayout, button, nestedScrollView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static m2 c(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(o1.fragment_tournament_sub_screen, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    public FrameLayout b() {
        return this.f19858a;
    }
}
