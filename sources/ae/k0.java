package ae;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.pokerstars.casinog.views.MfErrorView;
import com.pokerstars.casinog.views.MfInfoLabelView;
import com.pokerstars.casinog.views.MfSwitchView;
import j3.a;
import j3.b;
import ld.m1;
import ld.o1;

public final class k0 implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final CoordinatorLayout f19747a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final MfSwitchView f19748b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f19749c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final Button f19750d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final MfErrorView f19751e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextInputEditText f19752f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextInputEditText f19753g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final CoordinatorLayout f19754h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final MfInfoLabelView f19755i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TextInputLayout f19756j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TextInputLayout f19757k;

    private k0(@NonNull CoordinatorLayout coordinatorLayout, @NonNull MfSwitchView mfSwitchView, @NonNull TextView textView, @NonNull Button button, @NonNull MfErrorView mfErrorView, @NonNull TextInputEditText textInputEditText, @NonNull TextInputEditText textInputEditText2, @NonNull CoordinatorLayout coordinatorLayout2, @NonNull MfInfoLabelView mfInfoLabelView, @NonNull TextInputLayout textInputLayout, @NonNull TextInputLayout textInputLayout2) {
        this.f19747a = coordinatorLayout;
        this.f19748b = mfSwitchView;
        this.f19749c = textView;
        this.f19750d = button;
        this.f19751e = mfErrorView;
        this.f19752f = textInputEditText;
        this.f19753g = textInputEditText2;
        this.f19754h = coordinatorLayout2;
        this.f19755i = mfInfoLabelView;
        this.f19756j = textInputLayout;
        this.f19757k = textInputLayout2;
    }

    @NonNull
    public static k0 a(@NonNull View view) {
        int i10 = m1.acknowledgeSwitch;
        MfSwitchView mfSwitchView = (MfSwitchView) b.a(view, i10);
        if (mfSwitchView != null) {
            i10 = m1.blacklistedCheckDescription;
            TextView textView = (TextView) b.a(view, i10);
            if (textView != null) {
                i10 = m1.continueButton;
                Button button = (Button) b.a(view, i10);
                if (button != null) {
                    i10 = m1.errorView;
                    MfErrorView mfErrorView = (MfErrorView) b.a(view, i10);
                    if (mfErrorView != null) {
                        i10 = m1.etDateOfBirth;
                        TextInputEditText textInputEditText = (TextInputEditText) b.a(view, i10);
                        if (textInputEditText != null) {
                            i10 = m1.etDocumentNumber;
                            TextInputEditText textInputEditText2 = (TextInputEditText) b.a(view, i10);
                            if (textInputEditText2 != null) {
                                CoordinatorLayout coordinatorLayout = (CoordinatorLayout) view;
                                i10 = m1.selectDocumentTypeLabel;
                                MfInfoLabelView mfInfoLabelView = (MfInfoLabelView) b.a(view, i10);
                                if (mfInfoLabelView != null) {
                                    i10 = m1.tilDateOfBirth;
                                    TextInputLayout textInputLayout = (TextInputLayout) b.a(view, i10);
                                    if (textInputLayout != null) {
                                        i10 = m1.tilDocumentNumber;
                                        TextInputLayout textInputLayout2 = (TextInputLayout) b.a(view, i10);
                                        if (textInputLayout2 != null) {
                                            return new k0(coordinatorLayout, mfSwitchView, textView, button, mfErrorView, textInputEditText, textInputEditText2, coordinatorLayout, mfInfoLabelView, textInputLayout, textInputLayout2);
                                        }
                                    }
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
    public static k0 c(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(o1.fragment_blacklistedcheck, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    public CoordinatorLayout b() {
        return this.f19747a;
    }
}
