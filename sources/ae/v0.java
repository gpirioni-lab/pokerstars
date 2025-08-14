package ae;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import j3.a;
import j3.b;
import ld.m1;
import ld.o1;

public final class v0 implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f20252a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f20253b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final Button f20254c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ImageView f20255d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ConstraintLayout f20256e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f20257f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f20258g;

    private v0(@NonNull ConstraintLayout constraintLayout, @NonNull Button button, @NonNull Button button2, @NonNull ImageView imageView, @NonNull ConstraintLayout constraintLayout2, @NonNull TextView textView, @NonNull TextView textView2) {
        this.f20252a = constraintLayout;
        this.f20253b = button;
        this.f20254c = button2;
        this.f20255d = imageView;
        this.f20256e = constraintLayout2;
        this.f20257f = textView;
        this.f20258g = textView2;
    }

    @NonNull
    public static v0 a(@NonNull View view) {
        int i10 = m1.btnAction1;
        Button button = (Button) b.a(view, i10);
        if (button != null) {
            i10 = m1.btnAction2;
            Button button2 = (Button) b.a(view, i10);
            if (button2 != null) {
                i10 = m1.ivBanner;
                ImageView imageView = (ImageView) b.a(view, i10);
                if (imageView != null) {
                    ConstraintLayout constraintLayout = (ConstraintLayout) view;
                    i10 = m1.tvMessage;
                    TextView textView = (TextView) b.a(view, i10);
                    if (textView != null) {
                        i10 = m1.tvTitle;
                        TextView textView2 = (TextView) b.a(view, i10);
                        if (textView2 != null) {
                            return new v0(constraintLayout, button, button2, imageView, constraintLayout, textView, textView2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static v0 c(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(o1.fragment_congratulations, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    public ConstraintLayout b() {
        return this.f20252a;
    }
}
