package ae;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.pokerstars.casinog.views.MfErrorView;
import j3.a;
import j3.b;
import ld.m1;
import ld.o1;

public final class l1 implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f19800a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f19801b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final MfErrorView f19802c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextInputEditText f19803d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final RelativeLayout f19804e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final ConstraintLayout f19805f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextInputLayout f19806g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final AppCompatTextView f19807h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final AppCompatTextView f19808i;

    private l1(@NonNull ConstraintLayout constraintLayout, @NonNull Button button, @NonNull MfErrorView mfErrorView, @NonNull TextInputEditText textInputEditText, @NonNull RelativeLayout relativeLayout, @NonNull ConstraintLayout constraintLayout2, @NonNull TextInputLayout textInputLayout, @NonNull AppCompatTextView appCompatTextView, @NonNull AppCompatTextView appCompatTextView2) {
        this.f19800a = constraintLayout;
        this.f19801b = button;
        this.f19802c = mfErrorView;
        this.f19803d = textInputEditText;
        this.f19804e = relativeLayout;
        this.f19805f = constraintLayout2;
        this.f19806g = textInputLayout;
        this.f19807h = appCompatTextView;
        this.f19808i = appCompatTextView2;
    }

    @NonNull
    public static l1 a(@NonNull View view) {
        int i10 = m1.btnContinue;
        Button button = (Button) b.a(view, i10);
        if (button != null) {
            i10 = m1.errorView;
            MfErrorView mfErrorView = (MfErrorView) b.a(view, i10);
            if (mfErrorView != null) {
                i10 = m1.etToken;
                TextInputEditText textInputEditText = (TextInputEditText) b.a(view, i10);
                if (textInputEditText != null) {
                    i10 = m1.llContainer;
                    RelativeLayout relativeLayout = (RelativeLayout) b.a(view, i10);
                    if (relativeLayout != null) {
                        ConstraintLayout constraintLayout = (ConstraintLayout) view;
                        i10 = m1.tilToken;
                        TextInputLayout textInputLayout = (TextInputLayout) b.a(view, i10);
                        if (textInputLayout != null) {
                            i10 = m1.tvDetails;
                            AppCompatTextView appCompatTextView = (AppCompatTextView) b.a(view, i10);
                            if (appCompatTextView != null) {
                                i10 = m1.tvTitle;
                                AppCompatTextView appCompatTextView2 = (AppCompatTextView) b.a(view, i10);
                                if (appCompatTextView2 != null) {
                                    return new l1(constraintLayout, button, mfErrorView, textInputEditText, relativeLayout, constraintLayout, textInputLayout, appCompatTextView, appCompatTextView2);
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
    public static l1 c(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(o1.fragment_native_action_dialog_rsa, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    public ConstraintLayout b() {
        return this.f19800a;
    }
}
