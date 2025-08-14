package ia;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.helper.widget.Flow;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.liveperson.lpappointmentscheduler.views.CustomTextView;
import ga.h;
import ga.i;

public final class a implements j3.a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f26089a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final CustomTextView f26090b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ImageView f26091c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final CustomTextView f26092d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final CustomTextView f26093e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final ConstraintLayout f26094f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final Flow f26095g;

    private a(@NonNull ConstraintLayout constraintLayout, @NonNull CustomTextView customTextView, @NonNull ImageView imageView, @NonNull CustomTextView customTextView2, @NonNull CustomTextView customTextView3, @NonNull ConstraintLayout constraintLayout2, @NonNull Flow flow) {
        this.f26089a = constraintLayout;
        this.f26090b = customTextView;
        this.f26091c = imageView;
        this.f26092d = customTextView2;
        this.f26093e = customTextView3;
        this.f26094f = constraintLayout2;
        this.f26095g = flow;
    }

    @NonNull
    public static a a(@NonNull View view) {
        int i10 = h.appointmentDescription;
        CustomTextView customTextView = (CustomTextView) view.findViewById(i10);
        if (customTextView != null) {
            i10 = h.appointmentImage;
            ImageView imageView = (ImageView) view.findViewById(i10);
            if (imageView != null) {
                i10 = h.appointmentTime;
                CustomTextView customTextView2 = (CustomTextView) view.findViewById(i10);
                if (customTextView2 != null) {
                    i10 = h.appointmentTitle;
                    CustomTextView customTextView3 = (CustomTextView) view.findViewById(i10);
                    if (customTextView3 != null) {
                        ConstraintLayout constraintLayout = (ConstraintLayout) view;
                        i10 = h.constraintFlow;
                        Flow flow = (Flow) view.findViewById(i10);
                        if (flow != null) {
                            return new a(constraintLayout, customTextView, imageView, customTextView2, customTextView3, constraintLayout, flow);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static a c(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(i.appointment_list_item, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    public ConstraintLayout b() {
        return this.f26089a;
    }
}
