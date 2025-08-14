package ae;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import j3.a;
import j3.b;
import ld.m1;
import ld.o1;

public final class e2 implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f19410a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final b0 f19411b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ImageView f19412c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f19413d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ImageButton f19414e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final ConstraintLayout f19415f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final ConstraintLayout f19416g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final p4 f19417h;

    private e2(@NonNull ConstraintLayout constraintLayout, @NonNull b0 b0Var, @NonNull ImageView imageView, @NonNull TextView textView, @NonNull ImageButton imageButton, @NonNull ConstraintLayout constraintLayout2, @NonNull ConstraintLayout constraintLayout3, @NonNull p4 p4Var) {
        this.f19410a = constraintLayout;
        this.f19411b = b0Var;
        this.f19412c = imageView;
        this.f19413d = textView;
        this.f19414e = imageButton;
        this.f19415f = constraintLayout2;
        this.f19416g = constraintLayout3;
        this.f19417h = p4Var;
    }

    @NonNull
    public static e2 a(@NonNull View view) {
        int i10 = m1.current_session_info_view;
        View a10 = b.a(view, i10);
        if (a10 != null) {
            b0 a11 = b0.a(a10);
            i10 = m1.history_link_img;
            ImageView imageView = (ImageView) b.a(view, i10);
            if (imageView != null) {
                i10 = m1.history_link_text;
                TextView textView = (TextView) b.a(view, i10);
                if (textView != null) {
                    i10 = m1.session_summary_close;
                    ImageButton imageButton = (ImageButton) b.a(view, i10);
                    if (imageButton != null) {
                        i10 = m1.session_summary_container;
                        ConstraintLayout constraintLayout = (ConstraintLayout) b.a(view, i10);
                        if (constraintLayout != null) {
                            ConstraintLayout constraintLayout2 = (ConstraintLayout) view;
                            i10 = m1.your_gaming_limits_info_view;
                            View a12 = b.a(view, i10);
                            if (a12 != null) {
                                return new e2(constraintLayout2, a11, imageView, textView, imageButton, constraintLayout, constraintLayout2, p4.a(a12));
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static e2 c(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(o1.fragment_session_summary, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    public ConstraintLayout b() {
        return this.f19410a;
    }
}
