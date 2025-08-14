package ae;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.appcompat.widget.SwitchCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import j3.a;
import j3.b;
import ld.m1;
import ld.o1;

public final class n1 implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f19896a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f19897b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final Button f19898c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final Button f19899d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final AppCompatImageView f19900e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final LinearLayoutCompat f19901f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final LinearLayout f19902g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final ConstraintLayout f19903h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final SwitchCompat f19904i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final ScrollView f19905j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final AppCompatTextView f19906k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final AppCompatTextView f19907l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TextView f19908m;

    private n1(@NonNull ConstraintLayout constraintLayout, @NonNull Button button, @NonNull Button button2, @NonNull Button button3, @NonNull AppCompatImageView appCompatImageView, @NonNull LinearLayoutCompat linearLayoutCompat, @NonNull LinearLayout linearLayout, @NonNull ConstraintLayout constraintLayout2, @NonNull SwitchCompat switchCompat, @NonNull ScrollView scrollView, @NonNull AppCompatTextView appCompatTextView, @NonNull AppCompatTextView appCompatTextView2, @NonNull TextView textView) {
        this.f19896a = constraintLayout;
        this.f19897b = button;
        this.f19898c = button2;
        this.f19899d = button3;
        this.f19900e = appCompatImageView;
        this.f19901f = linearLayoutCompat;
        this.f19902g = linearLayout;
        this.f19903h = constraintLayout2;
        this.f19904i = switchCompat;
        this.f19905j = scrollView;
        this.f19906k = appCompatTextView;
        this.f19907l = appCompatTextView2;
        this.f19908m = textView;
    }

    @NonNull
    public static n1 a(@NonNull View view) {
        View view2 = view;
        int i10 = m1.btnActivate;
        Button button = (Button) b.a(view2, i10);
        if (button != null) {
            i10 = m1.btnChangeState;
            Button button2 = (Button) b.a(view2, i10);
            if (button2 != null) {
                i10 = m1.btnOrder;
                Button button3 = (Button) b.a(view2, i10);
                if (button3 != null) {
                    i10 = m1.ivBanner;
                    AppCompatImageView appCompatImageView = (AppCompatImageView) b.a(view2, i10);
                    if (appCompatImageView != null) {
                        i10 = m1.llBtnContainer;
                        LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) b.a(view2, i10);
                        if (linearLayoutCompat != null) {
                            i10 = m1.llSwitchContainer;
                            LinearLayout linearLayout = (LinearLayout) b.a(view2, i10);
                            if (linearLayout != null) {
                                ConstraintLayout constraintLayout = (ConstraintLayout) view2;
                                i10 = m1.scLostToken;
                                SwitchCompat switchCompat = (SwitchCompat) b.a(view2, i10);
                                if (switchCompat != null) {
                                    i10 = m1.svDescription;
                                    ScrollView scrollView = (ScrollView) b.a(view2, i10);
                                    if (scrollView != null) {
                                        i10 = m1.tvDetailsBottom;
                                        AppCompatTextView appCompatTextView = (AppCompatTextView) b.a(view2, i10);
                                        if (appCompatTextView != null) {
                                            i10 = m1.tvDetailsTop;
                                            AppCompatTextView appCompatTextView2 = (AppCompatTextView) b.a(view2, i10);
                                            if (appCompatTextView2 != null) {
                                                i10 = m1.tvSwitchLabel;
                                                TextView textView = (TextView) b.a(view2, i10);
                                                if (textView != null) {
                                                    return new n1(constraintLayout, button, button2, button3, appCompatImageView, linearLayoutCompat, linearLayout, constraintLayout, switchCompat, scrollView, appCompatTextView, appCompatTextView2, textView);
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
    public static n1 c(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(o1.fragment_native_rsa_token_landing, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    public ConstraintLayout b() {
        return this.f19896a;
    }
}
