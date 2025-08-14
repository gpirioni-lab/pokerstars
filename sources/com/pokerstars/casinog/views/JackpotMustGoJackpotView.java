package com.pokerstars.casinog.views;

import ae.k3;
import android.content.Context;
import android.graphics.drawable.TransitionDrawable;
import android.os.CountDownTimer;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.pokerstars.mf.a3;
import com.pokerstars.mf.f;
import com.pokerstars.mf.y7;
import com.pokerstars.mf.z2;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s0;
import kotlin.jvm.internal.t;
import ld.j1;
import ld.k1;
import le.e0;
import le.f0;
import le.s;
import org.jetbrains.annotations.NotNull;
import sk.r;
import tf.q;
import we.w1;

public final class JackpotMustGoJackpotView extends ConstraintLayout {
    @NotNull

    /* renamed from: t  reason: collision with root package name */
    public static final a f30539t = new a((DefaultConstructorMarker) null);

    /* renamed from: l  reason: collision with root package name */
    private s f30540l;
    /* access modifiers changed from: private */

    /* renamed from: m  reason: collision with root package name */
    public k3 f30541m = k3.b(LayoutInflater.from(getContext()), this, true);

    /* renamed from: n  reason: collision with root package name */
    private boolean f30542n;

    /* renamed from: o  reason: collision with root package name */
    private boolean f30543o;

    /* renamed from: p  reason: collision with root package name */
    private CountDownTimer f30544p;

    /* renamed from: q  reason: collision with root package name */
    private TransitionDrawable f30545q;

    /* renamed from: r  reason: collision with root package name */
    private boolean f30546r = true;
    @NotNull

    /* renamed from: s  reason: collision with root package name */
    private final Runnable f30547s = new a(this);

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f30548a;

        /* JADX WARNING: Can't wrap try/catch for region: R(9:0|1|2|3|4|5|6|7|9) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
        static {
            /*
                le.s[] r0 = le.s.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                le.s r1 = le.s.SUPER     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                le.s r1 = le.s.HOURLY     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                le.s r1 = le.s.DAILY     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                f30548a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.pokerstars.casinog.views.JackpotMustGoJackpotView.b.<clinit>():void");
        }
    }

    static final class c extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        public static final c f30549l = new c();

        c() {
            super(0);
        }

        @NotNull
        public final String invoke() {
            return "was won today before new race started";
        }
    }

    static final class d extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        public static final d f30550l = new d();

        d() {
            super(0);
        }

        @NotNull
        public final String invoke() {
            return "was won yesterday after new race started";
        }
    }

    public static final class e extends CountDownTimer {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ JackpotMustGoJackpotView f30551a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        e(long j10, JackpotMustGoJackpotView jackpotMustGoJackpotView) {
            super(j10, 1000);
            this.f30551a = jackpotMustGoJackpotView;
        }

        public void onFinish() {
        }

        public void onTick(long j10) {
            s0 s0Var = s0.f39155a;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            String format = String.format("%02d:%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(timeUnit.toHours(j10)), Long.valueOf(timeUnit.toMinutes(j10) % TimeUnit.HOURS.toMinutes(1)), Long.valueOf(timeUnit.toSeconds(j10) % TimeUnit.MINUTES.toSeconds(1))}, 3));
            k3 a10 = this.f30551a.f30541m;
            if (a10 != null) {
                a10.f19776f.setVisibility(0);
                TextView textView = a10.f19775e;
                String r10 = z2.r("TXTMOB_Must_Pay_Before", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
                textView.setText(r10 + StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX);
                a10.f19774d.setText(format);
            }
        }
    }

    public JackpotMustGoJackpotView(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    private final boolean e() {
        boolean z10;
        if (!this.f30542n && q.f39874p0.c().v()) {
            int i10 = Calendar.getInstance(TimeZone.getTimeZone("utc")).get(11);
            if (19 > i10 || i10 >= 22) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (z10) {
                return true;
            }
        }
        return false;
    }

    private final boolean f(Calendar calendar, Calendar calendar2) {
        if (!(calendar2 == null || calendar == null)) {
            if (calendar.get(2) < calendar2.get(2) && calendar2.get(11) >= 22) {
                return true;
            }
            if (calendar.get(6) == calendar2.get(6) && calendar2.get(11) < 21) {
                a3.v(a3.f30956a, this, f.MUST_GO_JACKPOT, (com.pokerstars.mf.e) null, (f[]) null, c.f30549l, 6, (Object) null);
                return true;
            } else if (calendar2.before(calendar2) && calendar2.get(11) > 21) {
                a3.v(a3.f30956a, this, f.MUST_GO_JACKPOT, (com.pokerstars.mf.e) null, (f[]) null, d.f30550l, 6, (Object) null);
                return true;
            }
        }
        return false;
    }

    private final boolean g(Calendar calendar, Calendar calendar2) {
        return (calendar2 == null || calendar == null || calendar.get(11) != calendar2.get(11)) ? false : true;
    }

    private final boolean h() {
        s sVar = this.f30540l;
        if (sVar == null) {
            sVar = null;
        }
        int i10 = b.f30548a[sVar.ordinal()];
        if (i10 == 1) {
            return false;
        }
        if (i10 != 2) {
            if (i10 == 3) {
                return e();
            }
            throw new r();
        } else if (!this.f30542n) {
            return true;
        } else {
            return false;
        }
    }

    private final boolean i(s sVar, f0 f0Var) {
        String str;
        String str2;
        w1 w1Var = w1.f28803a;
        if (f0Var != null) {
            str = f0Var.a();
        } else {
            str = null;
        }
        Calendar o10 = w1.o(w1Var, str, "yyyy-MM-dd HH:mm:ss", (Locale) null, 4, (Object) null);
        if (f0Var != null) {
            str2 = f0Var.c();
        } else {
            str2 = null;
        }
        Calendar o11 = w1.o(w1Var, str2, "yyyy-MM-dd HH:mm:ss", (Locale) null, 4, (Object) null);
        int i10 = b.f30548a[sVar.ordinal()];
        if (i10 == 1) {
            return false;
        }
        if (i10 == 2) {
            return g(o11, o10);
        }
        if (i10 == 3) {
            return f(o11, o10);
        }
        throw new r();
    }

    private final void j(String str, String str2, f0 f0Var) {
        LinearLayoutCompat linearLayoutCompat;
        String str3;
        k3 k3Var = this.f30541m;
        String str4 = null;
        if (k3Var != null) {
            linearLayoutCompat = k3Var.f19772b;
        } else {
            linearLayoutCompat = null;
        }
        if (linearLayoutCompat != null) {
            linearLayoutCompat.setVisibility(0);
        }
        if (this.f30542n) {
            k3 k3Var2 = this.f30541m;
            if (k3Var2 != null) {
                k3Var2.f19775e.setText(z2.r("TXTMOB_Next_Jackpot", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null) + ": ");
                TextView textView = k3Var2.f19774d;
                s0 s0Var = s0.f39155a;
                textView.setText(String.format("%s%s", Arrays.copyOf(new Object[]{str, str2}, 2)));
                k3Var2.f19776f.setVisibility(8);
            }
            CountDownTimer countDownTimer = this.f30544p;
            if (countDownTimer != null) {
                countDownTimer.cancel();
            }
            this.f30544p = null;
        } else if (this.f30544p == null) {
            w1 w1Var = w1.f28803a;
            if (f0Var != null) {
                str3 = f0Var.b();
            } else {
                str3 = null;
            }
            long q10 = w1.q(w1Var, str3, "yyyy-MM-dd HH:mm:ss", (Locale) null, 4, (Object) null);
            if (f0Var != null) {
                str4 = f0Var.a();
            }
            long q11 = w1.q(w1Var, str4, "yyyy-MM-dd HH:mm:ss", (Locale) null, 4, (Object) null);
            if (q10 != 0 && q11 != 0 && q10 > q11) {
                this.f30544p = new e(q10 - q11, this).start();
            }
        }
    }

    private final int k(boolean z10, boolean z11) {
        if (z10) {
            return k1.must_go_jackpot_background_won;
        }
        if (z11) {
            return k1.must_go_jackpot_background_hot_animation;
        }
        return k1.must_go_jackpot_background;
    }

    private final void l() {
        Object obj;
        ConstraintLayout constraintLayout;
        TransitionDrawable transitionDrawable = null;
        if (!this.f30543o) {
            ld.f0.M.removeCallbacks(this.f30547s);
            this.f30545q = null;
        } else if (this.f30545q == null) {
            k3 k3Var = this.f30541m;
            if (k3Var == null || (constraintLayout = k3Var.f19779i) == null) {
                obj = null;
            } else {
                obj = constraintLayout.getBackground();
            }
            if (obj instanceof TransitionDrawable) {
                transitionDrawable = (TransitionDrawable) obj;
            }
            this.f30545q = transitionDrawable;
            ld.f0.M.post(this.f30547s);
        }
    }

    private final void n(String str, String str2, String str3) {
        Long l10;
        String str4;
        long j10;
        int i10;
        String str5;
        k3 k3Var = this.f30541m;
        if (k3Var != null) {
            if (!this.f30542n) {
                str = str2;
            }
            if (this.f30546r && str != null) {
                double parseDouble = Double.parseDouble(str);
                if (parseDouble > 200.0d) {
                    parseDouble -= (double) 200;
                }
                long j11 = (long) (parseDouble * ((double) 100));
                TextView textView = k3Var.f19773c;
                if (str3 == null) {
                    str5 = "";
                } else {
                    str5 = str3;
                }
                ag.e.a(textView, str5, j11, 14000);
            }
            if (str != null) {
                l10 = Long.valueOf((long) (Double.parseDouble(str) * ((double) 100)));
            } else {
                l10 = null;
            }
            TextView textView2 = k3Var.f19773c;
            if (str3 == null) {
                str4 = "";
            } else {
                str4 = str3;
            }
            if (l10 != null) {
                j10 = l10.longValue();
            } else {
                j10 = 0;
            }
            ag.e.a(textView2, str4, j10, 14000);
            TextView textView3 = k3Var.f19773c;
            if (this.f30542n) {
                i10 = -1;
            } else {
                i10 = androidx.core.content.a.getColor(getContext(), j1.must_go_jackpot_amount_yellow);
            }
            textView3.setTextColor(i10);
        }
    }

    @NotNull
    public final Runnable getHotAnimationTask() {
        return this.f30547s;
    }

    public final TransitionDrawable getHotTransition() {
        return this.f30545q;
    }

    public final void m(@NotNull s sVar) {
        ImageView imageView;
        int i10;
        this.f30540l = sVar;
        d.K(this, com.pokerstars.mf.w1.L(y7.e().h("must-go-jackpot-jackpots-style")));
        k3 k3Var = this.f30541m;
        if (k3Var != null && (imageView = k3Var.f19777g) != null) {
            int i11 = b.f30548a[sVar.ordinal()];
            if (i11 == 1) {
                i10 = k1.super_jackpot;
            } else if (i11 == 2) {
                i10 = k1.hourly_jackpot;
            } else if (i11 == 3) {
                i10 = k1.daily_drop_jackpot;
            } else {
                throw new r();
            }
            imageView.setImageResource(i10);
        }
    }

    public final void o(e0 e0Var) {
        TextView textView;
        ConstraintLayout constraintLayout;
        int i10;
        if (e0Var != null) {
            s sVar = this.f30540l;
            s sVar2 = null;
            if (sVar == null) {
                sVar = null;
            }
            this.f30542n = i(sVar, e0Var.f());
            this.f30543o = h();
            k3 k3Var = this.f30541m;
            if (k3Var != null) {
                textView = k3Var.f19778h;
            } else {
                textView = null;
            }
            if (textView != null) {
                if (this.f30542n) {
                    i10 = 0;
                } else {
                    i10 = 8;
                }
                textView.setVisibility(i10);
            }
            k3 k3Var2 = this.f30541m;
            if (!(k3Var2 == null || (constraintLayout = k3Var2.f19779i) == null)) {
                constraintLayout.setBackgroundResource(k(this.f30542n, this.f30543o));
            }
            l();
            n(e0Var.d(), e0Var.a(), e0Var.b());
            s sVar3 = this.f30540l;
            if (sVar3 != null) {
                sVar2 = sVar3;
            }
            if (sVar2 != s.SUPER) {
                j(e0Var.c(), e0Var.e(), e0Var.f());
            }
            this.f30546r = false;
        }
    }

    /* access modifiers changed from: protected */
    public void onDetachedFromWindow() {
        CountDownTimer countDownTimer = this.f30544p;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        this.f30544p = null;
        super.onDetachedFromWindow();
    }

    public final void setFirstUpdate(boolean z10) {
        this.f30546r = z10;
    }

    public final void setHotTransition(TransitionDrawable transitionDrawable) {
        this.f30545q = transitionDrawable;
    }
}
