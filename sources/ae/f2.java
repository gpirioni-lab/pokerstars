package ae;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import j3.a;
import j3.b;
import ld.m1;
import ld.o1;

public final class f2 implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ScrollView f19456a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f19457b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final Button f19458c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ImageView f19459d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ScrollView f19460e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f19461f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f19462g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f19463h;

    private f2(@NonNull ScrollView scrollView, @NonNull Button button, @NonNull Button button2, @NonNull ImageView imageView, @NonNull ScrollView scrollView2, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3) {
        this.f19456a = scrollView;
        this.f19457b = button;
        this.f19458c = button2;
        this.f19459d = imageView;
        this.f19460e = scrollView2;
        this.f19461f = textView;
        this.f19462g = textView2;
        this.f19463h = textView3;
    }

    @NonNull
    public static f2 a(@NonNull View view) {
        int i10 = m1.btnContinueWithoutBankId;
        Button button = (Button) b.a(view, i10);
        if (button != null) {
            i10 = m1.btnSignUpWithBankId;
            Button button2 = (Button) b.a(view, i10);
            if (button2 != null) {
                i10 = m1.ivBankIdLogo;
                ImageView imageView = (ImageView) b.a(view, i10);
                if (imageView != null) {
                    ScrollView scrollView = (ScrollView) view;
                    i10 = m1.tvAlreadyHaveAccount;
                    TextView textView = (TextView) b.a(view, i10);
                    if (textView != null) {
                        i10 = m1.tvDescription;
                        TextView textView2 = (TextView) b.a(view, i10);
                        if (textView2 != null) {
                            i10 = m1.tvLogin;
                            TextView textView3 = (TextView) b.a(view, i10);
                            if (textView3 != null) {
                                return new f2(scrollView, button, button2, imageView, scrollView, textView, textView2, textView3);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static f2 c(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(o1.fragment_sign_up_bank_id, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    public ScrollView b() {
        return this.f19456a;
    }
}
