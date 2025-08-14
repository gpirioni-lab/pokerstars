package ae;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.Barrier;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import j3.a;
import j3.b;
import ld.m1;
import ld.o1;

public final class s0 implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ScrollView f20149a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f20150b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ScrollView f20151c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextInputEditText f20152d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextInputLayout f20153e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextInputEditText f20154f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextInputLayout f20155g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final LinearLayoutCompat f20156h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TextInputEditText f20157i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TextInputLayout f20158j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final LinearLayoutCompat f20159k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TextView f20160l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final Barrier f20161m;

    private s0(@NonNull ScrollView scrollView, @NonNull Button button, @NonNull ScrollView scrollView2, @NonNull TextInputEditText textInputEditText, @NonNull TextInputLayout textInputLayout, @NonNull TextInputEditText textInputEditText2, @NonNull TextInputLayout textInputLayout2, @NonNull LinearLayoutCompat linearLayoutCompat, @NonNull TextInputEditText textInputEditText3, @NonNull TextInputLayout textInputLayout3, @NonNull LinearLayoutCompat linearLayoutCompat2, @NonNull TextView textView, @NonNull Barrier barrier) {
        this.f20149a = scrollView;
        this.f20150b = button;
        this.f20151c = scrollView2;
        this.f20152d = textInputEditText;
        this.f20153e = textInputLayout;
        this.f20154f = textInputEditText2;
        this.f20155g = textInputLayout2;
        this.f20156h = linearLayoutCompat;
        this.f20157i = textInputEditText3;
        this.f20158j = textInputLayout3;
        this.f20159k = linearLayoutCompat2;
        this.f20160l = textView;
        this.f20161m = barrier;
    }

    @NonNull
    public static s0 a(@NonNull View view) {
        View view2 = view;
        int i10 = m1.applyChangesButton;
        Button button = (Button) b.a(view2, i10);
        if (button != null) {
            ScrollView scrollView = (ScrollView) view2;
            i10 = m1.confirmNewPassword;
            TextInputEditText textInputEditText = (TextInputEditText) b.a(view2, i10);
            if (textInputEditText != null) {
                i10 = m1.confirmNewPasswordLayout;
                TextInputLayout textInputLayout = (TextInputLayout) b.a(view2, i10);
                if (textInputLayout != null) {
                    i10 = m1.currentPassword;
                    TextInputEditText textInputEditText2 = (TextInputEditText) b.a(view2, i10);
                    if (textInputEditText2 != null) {
                        i10 = m1.currentPasswordLayout;
                        TextInputLayout textInputLayout2 = (TextInputLayout) b.a(view2, i10);
                        if (textInputLayout2 != null) {
                            i10 = m1.leftPasswordValidationRules;
                            LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) b.a(view2, i10);
                            if (linearLayoutCompat != null) {
                                i10 = m1.newPassword;
                                TextInputEditText textInputEditText3 = (TextInputEditText) b.a(view2, i10);
                                if (textInputEditText3 != null) {
                                    i10 = m1.newPasswordLayout;
                                    TextInputLayout textInputLayout3 = (TextInputLayout) b.a(view2, i10);
                                    if (textInputLayout3 != null) {
                                        i10 = m1.rightPasswordValidationRules;
                                        LinearLayoutCompat linearLayoutCompat2 = (LinearLayoutCompat) b.a(view2, i10);
                                        if (linearLayoutCompat2 != null) {
                                            i10 = m1.tvInfo;
                                            TextView textView = (TextView) b.a(view2, i10);
                                            if (textView != null) {
                                                i10 = m1.validationsBarrier;
                                                Barrier barrier = (Barrier) b.a(view2, i10);
                                                if (barrier != null) {
                                                    return new s0(scrollView, button, scrollView, textInputEditText, textInputLayout, textInputEditText2, textInputLayout2, linearLayoutCompat, textInputEditText3, textInputLayout3, linearLayoutCompat2, textView, barrier);
                                                }
                                            }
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
    public static s0 c(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(o1.fragment_change_password, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    public ScrollView b() {
        return this.f20149a;
    }
}
