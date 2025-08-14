package ia;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.liveperson.lpappointmentscheduler.views.CustomTextView;
import ga.i;
import j3.a;

public final class d implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final CustomTextView f26110a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final CustomTextView f26111b;

    private d(@NonNull CustomTextView customTextView, @NonNull CustomTextView customTextView2) {
        this.f26110a = customTextView;
        this.f26111b = customTextView2;
    }

    @NonNull
    public static d a(@NonNull View view) {
        if (view != null) {
            CustomTextView customTextView = (CustomTextView) view;
            return new d(customTextView, customTextView);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static d b(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(i.lp_appointment_week_day_layout, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }
}
