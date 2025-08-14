package cf;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.text.SpannableString;
import android.text.style.RelativeSizeSpan;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.ExoPlayer;
import com.pokerstars.casinog.fragments.x7;
import com.pokerstars.mf.MfCashierServiceDelegate;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.b2;
import com.pokerstars.mf.f1;
import com.pokerstars.mf.k1;
import com.pokerstars.mf.l1;
import com.pokerstars.mf.poker.MfPokerSettingsDelegate;
import com.pokerstars.mf.w2;
import com.pokerstars.mf.z;
import com.pokerstars.mf.z2;
import com.pokerstars.mpsrv.BalanceInfo;
import com.pokerstars.mpsrv.BalanceInfoEx;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ld.f0;
import ld.m1;
import le.a0;
import org.jetbrains.annotations.NotNull;
import we.g0;
import we.p1;

public final class c4 extends u4 {
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    public static final a f29503l = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public final TextView f29504g;
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private final b f29505h = new b(this);
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    private final c f29506i = new c(this);

    /* renamed from: j  reason: collision with root package name */
    private final d f29507j;
    /* access modifiers changed from: private */

    /* renamed from: k  reason: collision with root package name */
    public AnimatorSet f29508k;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static final class b extends MfCashierServiceDelegate {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ c4 f29509a;

        b(c4 c4Var) {
            this.f29509a = c4Var;
        }

        public void d(@NotNull BalanceInfo balanceInfo) {
            this.f29509a.L();
        }
    }

    public static final class c extends w2 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ c4 f29510a;

        c(c4 c4Var) {
            this.f29510a = c4Var;
        }

        public void i() {
            this.f29510a.L();
        }
    }

    public static final class d extends MfPokerSettingsDelegate {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ c4 f29511a;

        d(c4 c4Var) {
            this.f29511a = c4Var;
        }

        public void d(boolean z10) {
            this.f29511a.L();
        }
    }

    public static final class e extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ c4 f29512a;

        e(c4 c4Var) {
            this.f29512a = c4Var;
        }

        /* access modifiers changed from: private */
        public static final void b(c4 c4Var) {
            AnimatorSet E;
            Fragment u10 = c4Var.u();
            boolean z10 = true;
            if (u10 == null || !u10.isVisible()) {
                z10 = false;
            }
            if (z10 && (E = c4Var.f29508k) != null) {
                E.start();
            }
        }

        public void onAnimationEnd(@NotNull Animator animator) {
            String str;
            CharSequence charSequence;
            TextView G;
            CharSequence text;
            if (z.f31853c.o().getRealMoneyBalance() <= 99) {
                String str2 = null;
                if (b2.k("with_new_cashier_look", false, false, 4, (Object) null)) {
                    str = z2.f31909a.c();
                } else {
                    str = z2.f31909a.c().toUpperCase(Locale.ROOT);
                }
                TextView G2 = this.f29512a.f29504g;
                if (G2 != null) {
                    charSequence = G2.getText();
                } else {
                    charSequence = null;
                }
                if (!(!p1.u(charSequence) || (G = this.f29512a.f29504g) == null || (text = G.getText()) == null)) {
                    str2 = text.toString();
                }
                if (Intrinsics.a(str, str2)) {
                    long unused = this.f29512a.M();
                } else {
                    TextView G3 = this.f29512a.f29504g;
                    if (G3 != null) {
                        G3.setText(str);
                    }
                }
                f0.M.postDelayed(new d4(this.f29512a), C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
                return;
            }
            long unused2 = this.f29512a.M();
        }
    }

    public static final class f extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ c4 f29513a;

        f(c4 c4Var) {
            this.f29513a = c4Var;
        }

        /* access modifiers changed from: private */
        public static final void b(c4 c4Var) {
            AnimatorSet E;
            Fragment u10 = c4Var.u();
            boolean z10 = true;
            if (u10 == null || !u10.isVisible()) {
                z10 = false;
            }
            if (z10 && (E = c4Var.f29508k) != null) {
                E.start();
            }
        }

        public void onAnimationEnd(@NotNull Animator animator) {
            f0.M.postDelayed(new e4(this.f29513a), ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS);
        }
    }

    public c4(@NotNull View view, @NotNull String str, @NotNull Fragment fragment) {
        super(view, str, fragment, true);
        d dVar;
        this.f29504g = (TextView) view.findViewById(m1.navbar_textview);
        if (MfRAMService.R1().P4()) {
            dVar = new d(this);
        } else {
            dVar = null;
        }
        this.f29507j = dVar;
    }

    private final void J(boolean z10) {
        if (!z10) {
            AnimatorSet animatorSet = this.f29508k;
            if (animatorSet != null) {
                animatorSet.cancel();
                this.f29508k = null;
            }
            TextView textView = this.f29504g;
            if (textView != null) {
                textView.setScaleY(1.0f);
            }
            M();
        } else if (this.f29508k == null) {
            AnimatorSet animatorSet2 = new AnimatorSet();
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.f29504g, "scaleY", new float[]{0.9f});
            ofFloat.setDuration(100);
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.f29504g, "scaleY", new float[]{1.0f});
            ofFloat2.setDuration(200);
            animatorSet2.playSequentially(new Animator[]{ofFloat, ofFloat2});
            animatorSet2.addListener(new e(this));
            animatorSet2.start();
            this.f29508k = animatorSet2;
        }
    }

    private final void K(boolean z10) {
        if (!z10) {
            AnimatorSet animatorSet = this.f29508k;
            if (animatorSet != null) {
                animatorSet.cancel();
                this.f29508k = null;
            }
            TextView textView = this.f29504g;
            if (textView != null) {
                textView.setScaleX(1.0f);
                textView.setScaleY(1.0f);
            }
        } else if (this.f29508k == null) {
            AnimatorSet animatorSet2 = new AnimatorSet();
            ObjectAnimator ofPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(this.f29504g, new PropertyValuesHolder[]{PropertyValuesHolder.ofFloat("scaleX", new float[]{1.2f}), PropertyValuesHolder.ofFloat("scaleY", new float[]{1.2f})});
            ObjectAnimator ofPropertyValuesHolder2 = ObjectAnimator.ofPropertyValuesHolder(this.f29504g, new PropertyValuesHolder[]{PropertyValuesHolder.ofFloat("scaleX", new float[]{1.0f}), PropertyValuesHolder.ofFloat("scaleY", new float[]{1.0f})});
            ofPropertyValuesHolder.setDuration(100);
            ofPropertyValuesHolder2.setDuration(200);
            animatorSet2.playSequentially(new Animator[]{ofPropertyValuesHolder, ofPropertyValuesHolder2});
            animatorSet2.addListener(new f(this));
            animatorSet2.setStartDelay(1000);
            animatorSet2.start();
            this.f29508k = animatorSet2;
        }
    }

    /* access modifiers changed from: private */
    public final void L() {
        boolean z10;
        if (M() <= 99) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (g0.F() && uf.e.f40058a.h()) {
            return;
        }
        if (l1.i()) {
            K(z10);
        } else {
            J(z10);
        }
    }

    /* access modifiers changed from: private */
    public final long M() {
        BalanceInfoEx o10 = z.f31853c.o();
        boolean f10 = x7.A0.f();
        TextView textView = this.f29504g;
        if (textView != null) {
            textView.setText(f1.h(o10, !f10, (Set) null, (Set) null, 2, 12, (Object) null));
        }
        if (k1.NEW_LAYOUT.on()) {
            CharSequence h10 = f1.h(o10, !f10, (Set) null, (Set) null, 0, 28, (Object) null);
            List O0 = s.O0(h10, new String[]{"."}, false, 0, 6, (Object) null);
            SpannableString spannableString = new SpannableString(h10);
            spannableString.setSpan(new RelativeSizeSpan(1.5f), 0, ((String) z.h0(O0)).length(), 33);
            TextView textView2 = this.f29504g;
            if (textView2 != null) {
                textView2.setText(spannableString);
            }
        }
        if (f10) {
            return o10.getPlayMoneyBalance();
        }
        return o10.getRealMoneyBalance();
    }

    public void n(@NotNull a0 a0Var) {
        super.n(a0Var);
        L();
    }
}
