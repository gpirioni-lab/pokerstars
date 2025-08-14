package ae;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.SwitchCompat;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import j3.a;
import j3.b;
import ld.m1;
import ld.o1;

public final class e1 implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final CoordinatorLayout f19393a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f19394b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final Button f19395c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextInputLayout f19396d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextInputEditText f19397e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextInputEditText f19398f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextInputEditText f19399g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextInputLayout f19400h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final LinearLayout f19401i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final LinearLayout f19402j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final CoordinatorLayout f19403k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TextInputLayout f19404l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final RelativeLayout f19405m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final SwitchCompat f19406n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final TextView f19407o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final TextView f19408p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    public final TextView f19409q;

    private e1(@NonNull CoordinatorLayout coordinatorLayout, @NonNull Button button, @NonNull Button button2, @NonNull TextInputLayout textInputLayout, @NonNull TextInputEditText textInputEditText, @NonNull TextInputEditText textInputEditText2, @NonNull TextInputEditText textInputEditText3, @NonNull TextInputLayout textInputLayout2, @NonNull LinearLayout linearLayout, @NonNull LinearLayout linearLayout2, @NonNull CoordinatorLayout coordinatorLayout2, @NonNull TextInputLayout textInputLayout3, @NonNull RelativeLayout relativeLayout, @NonNull SwitchCompat switchCompat, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3) {
        this.f19393a = coordinatorLayout;
        this.f19394b = button;
        this.f19395c = button2;
        this.f19396d = textInputLayout;
        this.f19397e = textInputEditText;
        this.f19398f = textInputEditText2;
        this.f19399g = textInputEditText3;
        this.f19400h = textInputLayout2;
        this.f19401i = linearLayout;
        this.f19402j = linearLayout2;
        this.f19403k = coordinatorLayout2;
        this.f19404l = textInputLayout3;
        this.f19405m = relativeLayout;
        this.f19406n = switchCompat;
        this.f19407o = textView;
        this.f19408p = textView2;
        this.f19409q = textView3;
    }

    @NonNull
    public static e1 a(@NonNull View view) {
        View view2 = view;
        int i10 = m1.btnCancel;
        Button button = (Button) b.a(view2, i10);
        if (button != null) {
            i10 = m1.btnJoin;
            Button button2 = (Button) b.a(view2, i10);
            if (button2 != null) {
                i10 = m1.clubIdLayout;
                TextInputLayout textInputLayout = (TextInputLayout) b.a(view2, i10);
                if (textInputLayout != null) {
                    i10 = m1.etClubId;
                    TextInputEditText textInputEditText = (TextInputEditText) b.a(view2, i10);
                    if (textInputEditText != null) {
                        i10 = m1.etInviteCode;
                        TextInputEditText textInputEditText2 = (TextInputEditText) b.a(view2, i10);
                        if (textInputEditText2 != null) {
                            i10 = m1.etName;
                            TextInputEditText textInputEditText3 = (TextInputEditText) b.a(view2, i10);
                            if (textInputEditText3 != null) {
                                i10 = m1.inviteCodeLayout;
                                TextInputLayout textInputLayout2 = (TextInputLayout) b.a(view2, i10);
                                if (textInputLayout2 != null) {
                                    i10 = m1.llButtonLayout;
                                    LinearLayout linearLayout = (LinearLayout) b.a(view2, i10);
                                    if (linearLayout != null) {
                                        i10 = m1.llPrivacyLayout;
                                        LinearLayout linearLayout2 = (LinearLayout) b.a(view2, i10);
                                        if (linearLayout2 != null) {
                                            CoordinatorLayout coordinatorLayout = (CoordinatorLayout) view2;
                                            i10 = m1.nameLayout;
                                            TextInputLayout textInputLayout3 = (TextInputLayout) b.a(view2, i10);
                                            if (textInputLayout3 != null) {
                                                i10 = m1.rlTermsLayout;
                                                RelativeLayout relativeLayout = (RelativeLayout) b.a(view2, i10);
                                                if (relativeLayout != null) {
                                                    i10 = m1.sTerms;
                                                    SwitchCompat switchCompat = (SwitchCompat) b.a(view2, i10);
                                                    if (switchCompat != null) {
                                                        i10 = m1.tvPrivacyText;
                                                        TextView textView = (TextView) b.a(view2, i10);
                                                        if (textView != null) {
                                                            i10 = m1.tvTermsLabel;
                                                            TextView textView2 = (TextView) b.a(view2, i10);
                                                            if (textView2 != null) {
                                                                i10 = m1.tvTermsText;
                                                                TextView textView3 = (TextView) b.a(view2, i10);
                                                                if (textView3 != null) {
                                                                    return new e1(coordinatorLayout, button, button2, textInputLayout, textInputEditText, textInputEditText2, textInputEditText3, textInputLayout2, linearLayout, linearLayout2, coordinatorLayout, textInputLayout3, relativeLayout, switchCompat, textView, textView2, textView3);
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
    public static e1 c(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(o1.fragment_join_club, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    public CoordinatorLayout b() {
        return this.f19393a;
    }
}
