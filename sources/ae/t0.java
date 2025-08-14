package ae;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import j3.a;
import j3.b;
import ld.m1;
import ld.o1;

public final class t0 implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f20189a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f20190b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ConstraintLayout f20191c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f20192d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final Button f20193e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f20194f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f20195g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f20196h;

    private t0(@NonNull ConstraintLayout constraintLayout, @NonNull Button button, @NonNull ConstraintLayout constraintLayout2, @NonNull TextView textView, @NonNull Button button2, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TextView textView4) {
        this.f20189a = constraintLayout;
        this.f20190b = button;
        this.f20191c = constraintLayout2;
        this.f20192d = textView;
        this.f20193e = button2;
        this.f20194f = textView2;
        this.f20195g = textView3;
        this.f20196h = textView4;
    }

    @NonNull
    public static t0 a(@NonNull View view) {
        int i10 = m1.firstActionButton;
        Button button = (Button) b.a(view, i10);
        if (button != null) {
            ConstraintLayout constraintLayout = (ConstraintLayout) view;
            i10 = m1.X9;
            TextView textView = (TextView) b.a(view, i10);
            if (textView != null) {
                i10 = m1.secondActionButton;
                Button button2 = (Button) b.a(view, i10);
                if (button2 != null) {
                    i10 = m1.subMessage;
                    TextView textView2 = (TextView) b.a(view, i10);
                    if (textView2 != null) {
                        i10 = m1.subtitle;
                        TextView textView3 = (TextView) b.a(view, i10);
                        if (textView3 != null) {
                            i10 = m1.Eg;
                            TextView textView4 = (TextView) b.a(view, i10);
                            if (textView4 != null) {
                                return new t0(constraintLayout, button, constraintLayout, textView, button2, textView2, textView3, textView4);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static t0 c(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(o1.fragment_close_account_info, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    public ConstraintLayout b() {
        return this.f20189a;
    }
}
