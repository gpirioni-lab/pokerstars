package ae;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.flexbox.FlexboxLayout;
import com.pokerstars.casinog.views.MfLottieAnimationView;
import j3.a;
import j3.b;
import ld.m1;
import ld.o1;

public final class l3 implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f19819a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f19820b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final FlexboxLayout f19821c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final MfLottieAnimationView f19822d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ConstraintLayout f19823e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f19824f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f19825g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f19826h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TextView f19827i;

    private l3(@NonNull ConstraintLayout constraintLayout, @NonNull Button button, @NonNull FlexboxLayout flexboxLayout, @NonNull MfLottieAnimationView mfLottieAnimationView, @NonNull ConstraintLayout constraintLayout2, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TextView textView4) {
        this.f19819a = constraintLayout;
        this.f19820b = button;
        this.f19821c = flexboxLayout;
        this.f19822d = mfLottieAnimationView;
        this.f19823e = constraintLayout2;
        this.f19824f = textView;
        this.f19825g = textView2;
        this.f19826h = textView3;
        this.f19827i = textView4;
    }

    @NonNull
    public static l3 a(@NonNull View view) {
        int i10 = m1.btnFeedback;
        Button button = (Button) b.a(view, i10);
        if (button != null) {
            i10 = m1.buttonsContainer;
            FlexboxLayout flexboxLayout = (FlexboxLayout) b.a(view, i10);
            if (flexboxLayout != null) {
                i10 = m1.emoji;
                MfLottieAnimationView mfLottieAnimationView = (MfLottieAnimationView) b.a(view, i10);
                if (mfLottieAnimationView != null) {
                    ConstraintLayout constraintLayout = (ConstraintLayout) view;
                    i10 = m1.tvCloseBtn;
                    TextView textView = (TextView) b.a(view, i10);
                    if (textView != null) {
                        i10 = m1.tvFullSurvey;
                        TextView textView2 = (TextView) b.a(view, i10);
                        if (textView2 != null) {
                            i10 = m1.tvQuestion;
                            TextView textView3 = (TextView) b.a(view, i10);
                            if (textView3 != null) {
                                i10 = m1.tvThanksFeedback;
                                TextView textView4 = (TextView) b.a(view, i10);
                                if (textView4 != null) {
                                    return new l3(constraintLayout, button, flexboxLayout, mfLottieAnimationView, constraintLayout, textView, textView2, textView3, textView4);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static l3 c(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(o1.nps_widget_dialog, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    public ConstraintLayout b() {
        return this.f19819a;
    }
}
