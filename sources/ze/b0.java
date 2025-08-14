package ze;

import android.content.Context;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.pokerstars.casinog.views.MfLottieAnimationView;
import com.pokerstars.casinog.views.d;
import com.pokerstars.mf.i9;
import com.pokerstars.mf.y7;
import kotlin.jvm.internal.DefaultConstructorMarker;
import ld.m1;
import ld.o1;
import ld.q1;
import org.jetbrains.annotations.NotNull;

public final class b0 extends FrameLayout {
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public static final a f40839d = new a((DefaultConstructorMarker) null);

    /* renamed from: e  reason: collision with root package name */
    private static final int f40840e = q1.validation_rule_valid_animation;

    /* renamed from: f  reason: collision with root package name */
    private static final int f40841f = q1.validation_rule_invalid_animation;

    /* renamed from: a  reason: collision with root package name */
    private i9 f40842a;

    /* renamed from: b  reason: collision with root package name */
    private TextView f40843b;

    /* renamed from: c  reason: collision with root package name */
    private MfLottieAnimationView f40844c;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public b0(@NotNull Context context, String str) {
        super(context);
        a(context, str);
    }

    private final void a(Context context, String str) {
        LayoutInflater.from(context).inflate(o1.validation_rule, this, true);
        this.f40843b = (TextView) findViewById(m1.tvRule);
        this.f40844c = (MfLottieAnimationView) findViewById(m1.lottie);
        if (str != null) {
            d.K(this, y7.f(str));
        }
    }

    public final void b(boolean z10) {
        boolean z11;
        int i10;
        i9 i9Var = this.f40842a;
        if (i9Var == null || z10 != i9Var.b()) {
            z11 = false;
        } else {
            z11 = true;
        }
        if (!z11) {
            i9 i9Var2 = this.f40842a;
            if (i9Var2 != null) {
                i9Var2.c(z10);
            }
            MfLottieAnimationView mfLottieAnimationView = this.f40844c;
            if (mfLottieAnimationView != null) {
                mfLottieAnimationView.setVisibility(0);
                mfLottieAnimationView.setRepeatMode(1);
                mfLottieAnimationView.setRepeatCount(0);
                if (z10) {
                    i10 = f40840e;
                } else {
                    i10 = f40841f;
                }
                mfLottieAnimationView.setAnimation(i10);
                mfLottieAnimationView.w();
            }
        }
    }

    public final i9 getValidationRule() {
        return this.f40842a;
    }

    public final void setValidationRule(i9 i9Var) {
        boolean z10;
        String str;
        TextView textView = this.f40843b;
        if (textView != null) {
            if (i9Var != null) {
                str = i9Var.a();
            } else {
                str = null;
            }
            textView.setText(str);
        }
        if (i9Var != null) {
            z10 = i9Var.b();
        } else {
            z10 = false;
        }
        b(z10);
        this.f40842a = i9Var;
    }
}
