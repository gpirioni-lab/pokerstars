package ae;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import j3.a;
import j3.b;
import ld.m1;
import ld.o1;

public final class g1 implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ScrollView f19523a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f19524b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f19525c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final LinearLayout f19526d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f19527e;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    public final View f19528f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final ConstraintLayout f19529g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final ImageView f19530h;
    @Nullable

    /* renamed from: i  reason: collision with root package name */
    public final Barrier f19531i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final Button f19532j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TextInputEditText f19533k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TextInputLayout f19534l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TextView f19535m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final ImageView f19536n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final TextView f19537o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final Button f19538p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    public final LinearLayout f19539q;
    @NonNull

    /* renamed from: r  reason: collision with root package name */
    public final TextView f19540r;
    @NonNull

    /* renamed from: s  reason: collision with root package name */
    public final TextInputEditText f19541s;
    @NonNull

    /* renamed from: t  reason: collision with root package name */
    public final TextInputLayout f19542t;

    private g1(@NonNull ScrollView scrollView, @NonNull Button button, @NonNull TextView textView, @NonNull LinearLayout linearLayout, @NonNull TextView textView2, @Nullable View view, @NonNull ConstraintLayout constraintLayout, @NonNull ImageView imageView, @Nullable Barrier barrier, @NonNull Button button2, @NonNull TextInputEditText textInputEditText, @NonNull TextInputLayout textInputLayout, @NonNull TextView textView3, @NonNull ImageView imageView2, @NonNull TextView textView4, @NonNull Button button3, @NonNull LinearLayout linearLayout2, @NonNull TextView textView5, @NonNull TextInputEditText textInputEditText2, @NonNull TextInputLayout textInputLayout2) {
        this.f19523a = scrollView;
        this.f19524b = button;
        this.f19525c = textView;
        this.f19526d = linearLayout;
        this.f19527e = textView2;
        this.f19528f = view;
        this.f19529g = constraintLayout;
        this.f19530h = imageView;
        this.f19531i = barrier;
        this.f19532j = button2;
        this.f19533k = textInputEditText;
        this.f19534l = textInputLayout;
        this.f19535m = textView3;
        this.f19536n = imageView2;
        this.f19537o = textView4;
        this.f19538p = button3;
        this.f19539q = linearLayout2;
        this.f19540r = textView5;
        this.f19541s = textInputEditText2;
        this.f19542t = textInputLayout2;
    }

    @NonNull
    public static g1 a(@NonNull View view) {
        View view2 = view;
        int i10 = m1.createAccountButton;
        Button button = (Button) b.a(view2, i10);
        if (button != null) {
            i10 = m1.disclaimer;
            TextView textView = (TextView) b.a(view2, i10);
            if (textView != null) {
                i10 = m1.disclaimerLayout;
                LinearLayout linearLayout = (LinearLayout) b.a(view2, i10);
                if (linearLayout != null) {
                    i10 = m1.firstActionButton;
                    TextView textView2 = (TextView) b.a(view2, i10);
                    if (textView2 != null) {
                        View a10 = b.a(view2, m1.focus_thief);
                        i10 = m1.fullscreenLoginMainLayout;
                        ConstraintLayout constraintLayout = (ConstraintLayout) b.a(view2, i10);
                        if (constraintLayout != null) {
                            i10 = m1.loginBadges;
                            ImageView imageView = (ImageView) b.a(view2, i10);
                            if (imageView != null) {
                                Barrier barrier = (Barrier) b.a(view2, m1.loginBarrier);
                                i10 = m1.loginButton;
                                Button button2 = (Button) b.a(view2, i10);
                                if (button2 != null) {
                                    i10 = m1.password;
                                    TextInputEditText textInputEditText = (TextInputEditText) b.a(view2, i10);
                                    if (textInputEditText != null) {
                                        i10 = m1.passwordLayout;
                                        TextInputLayout textInputLayout = (TextInputLayout) b.a(view2, i10);
                                        if (textInputLayout != null) {
                                            i10 = m1.responsibleText;
                                            TextView textView3 = (TextView) b.a(view2, i10);
                                            if (textView3 != null) {
                                                i10 = m1.rgIcon;
                                                ImageView imageView2 = (ImageView) b.a(view2, i10);
                                                if (imageView2 != null) {
                                                    i10 = m1.secondActionButton;
                                                    TextView textView4 = (TextView) b.a(view2, i10);
                                                    if (textView4 != null) {
                                                        i10 = m1.userSettingsButton;
                                                        Button button3 = (Button) b.a(view2, i10);
                                                        if (button3 != null) {
                                                            i10 = m1.userSettingsLayout;
                                                            LinearLayout linearLayout2 = (LinearLayout) b.a(view2, i10);
                                                            if (linearLayout2 != null) {
                                                                i10 = m1.userSettingsStateName;
                                                                TextView textView5 = (TextView) b.a(view2, i10);
                                                                if (textView5 != null) {
                                                                    i10 = m1.username;
                                                                    TextInputEditText textInputEditText2 = (TextInputEditText) b.a(view2, i10);
                                                                    if (textInputEditText2 != null) {
                                                                        i10 = m1.usernameLayout;
                                                                        TextInputLayout textInputLayout2 = (TextInputLayout) b.a(view2, i10);
                                                                        if (textInputLayout2 != null) {
                                                                            return new g1((ScrollView) view2, button, textView, linearLayout, textView2, a10, constraintLayout, imageView, barrier, button2, textInputEditText, textInputLayout, textView3, imageView2, textView4, button3, linearLayout2, textView5, textInputEditText2, textInputLayout2);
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
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static g1 c(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(o1.fragment_login, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    public ScrollView b() {
        return this.f19523a;
    }
}
