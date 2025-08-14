package ia;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import ga.i;
import j3.a;

public final class c implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f26108a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final LinearLayout f26109b;

    private c(@NonNull LinearLayout linearLayout, @NonNull LinearLayout linearLayout2) {
        this.f26108a = linearLayout;
        this.f26109b = linearLayout2;
    }

    @NonNull
    public static c a(@NonNull View view) {
        if (view != null) {
            LinearLayout linearLayout = (LinearLayout) view;
            return new c(linearLayout, linearLayout);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static c c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static c d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(i.lp_appointment_calendar_week_layout, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    public LinearLayout b() {
        return this.f26108a;
    }
}
