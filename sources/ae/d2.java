package ae;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import j3.a;
import j3.b;
import ld.m1;
import ld.o1;

public final class d2 implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f19360a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final RelativeLayout f19361b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ImageButton f19362c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ProgressBar f19363d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ConstraintLayout f19364e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final Button f19365f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final ImageView f19366g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f19367h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final EditText f19368i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TextView f19369j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final ConstraintLayout f19370k;

    private d2(@NonNull ConstraintLayout constraintLayout, @NonNull RelativeLayout relativeLayout, @NonNull ImageButton imageButton, @NonNull ProgressBar progressBar, @NonNull ConstraintLayout constraintLayout2, @NonNull Button button, @NonNull ImageView imageView, @NonNull TextView textView, @NonNull EditText editText, @NonNull TextView textView2, @NonNull ConstraintLayout constraintLayout3) {
        this.f19360a = constraintLayout;
        this.f19361b = relativeLayout;
        this.f19362c = imageButton;
        this.f19363d = progressBar;
        this.f19364e = constraintLayout2;
        this.f19365f = button;
        this.f19366g = imageView;
        this.f19367h = textView;
        this.f19368i = editText;
        this.f19369j = textView2;
        this.f19370k = constraintLayout3;
    }

    @NonNull
    public static d2 a(@NonNull View view) {
        int i10 = m1.bodyLayout;
        RelativeLayout relativeLayout = (RelativeLayout) b.a(view, i10);
        if (relativeLayout != null) {
            i10 = m1.f26676y2;
            ImageButton imageButton = (ImageButton) b.a(view, i10);
            if (imageButton != null) {
                i10 = m1.loading_spinner;
                ProgressBar progressBar = (ProgressBar) b.a(view, i10);
                if (progressBar != null) {
                    ConstraintLayout constraintLayout = (ConstraintLayout) view;
                    i10 = m1.sendButton;
                    Button button = (Button) b.a(view, i10);
                    if (button != null) {
                        i10 = m1.sendLogBadges;
                        ImageView imageView = (ImageView) b.a(view, i10);
                        if (imageView != null) {
                            i10 = m1.textInfo;
                            TextView textView = (TextView) b.a(view, i10);
                            if (textView != null) {
                                i10 = m1.textInput;
                                EditText editText = (EditText) b.a(view, i10);
                                if (editText != null) {
                                    i10 = m1.textTitle;
                                    TextView textView2 = (TextView) b.a(view, i10);
                                    if (textView2 != null) {
                                        i10 = m1.titleLayout;
                                        ConstraintLayout constraintLayout2 = (ConstraintLayout) b.a(view, i10);
                                        if (constraintLayout2 != null) {
                                            return new d2(constraintLayout, relativeLayout, imageButton, progressBar, constraintLayout, button, imageView, textView, editText, textView2, constraintLayout2);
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
    public static d2 c(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(o1.fragment_send_logs, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    public ConstraintLayout b() {
        return this.f19360a;
    }
}
