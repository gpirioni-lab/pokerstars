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
import com.google.android.material.textfield.TextInputEditText;
import j3.a;
import j3.b;
import ld.m1;
import ld.o1;

public final class i2 implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ScrollView f19651a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f19652b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ScrollView f19653c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final Button f19654d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final LinearLayout f19655e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f19656f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextInputEditText f19657g;

    private i2(@NonNull ScrollView scrollView, @NonNull TextView textView, @NonNull ScrollView scrollView2, @NonNull Button button, @NonNull LinearLayout linearLayout, @NonNull TextView textView2, @NonNull TextInputEditText textInputEditText) {
        this.f19651a = scrollView;
        this.f19652b = textView;
        this.f19653c = scrollView2;
        this.f19654d = button;
        this.f19655e = linearLayout;
        this.f19656f = textView2;
        this.f19657g = textInputEditText;
    }

    @NonNull
    public static i2 a(@NonNull View view) {
        int i10 = m1.infoLabel;
        TextView textView = (TextView) b.a(view, i10);
        if (textView != null) {
            ScrollView scrollView = (ScrollView) view;
            i10 = m1.proceed;
            Button button = (Button) b.a(view, i10);
            if (button != null) {
                i10 = m1.questionsList;
                LinearLayout linearLayout = (LinearLayout) b.a(view, i10);
                if (linearLayout != null) {
                    i10 = m1.ssnLabel;
                    TextView textView2 = (TextView) b.a(view, i10);
                    if (textView2 != null) {
                        i10 = m1.ssnValue;
                        TextInputEditText textInputEditText = (TextInputEditText) b.a(view, i10);
                        if (textInputEditText != null) {
                            return new i2(scrollView, textView, scrollView, button, linearLayout, textView2, textInputEditText);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static i2 c(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(o1.fragment_strong_auth, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    public ScrollView b() {
        return this.f19651a;
    }
}
