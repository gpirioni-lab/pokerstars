package com.pokerstars.casinog.views;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Build;
import android.os.CountDownTimer;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.AppCompatButton;
import androidx.fragment.app.Fragment;
import com.pokerstars.casinog.fragments.b8;
import com.pokerstars.mf.MfCashierServiceDelegate;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.e1;
import com.pokerstars.mf.f1;
import com.pokerstars.mf.g3;
import com.pokerstars.mf.z;
import com.pokerstars.mf.z2;
import com.pokerstars.mpbba.api.Navigator;
import com.pokerstars.mpbba.api.components.MessageBoxFragment;
import com.pokerstars.mpsrv.BalanceInfo;
import com.pokerstars.mpsrv.BalanceInfoEx;
import com.pokerstars.mpsrv.Configuration;
import com.pokerstars.mpsrv.RefillPlayMoneyInfo;
import com.pokerstars.mpsrv.RefillPlayMoneyResult;
import jf.a;
import jf.l;
import ld.f0;
import ld.j1;
import org.jetbrains.annotations.NotNull;
import tf.q;
import we.w1;
import ze.h0;
import ze.i0;

public final class RefillChipsButtonView extends AppCompatButton {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public CountDownTimer f30649a;

    /* renamed from: b  reason: collision with root package name */
    private MfCashierServiceDelegate f30650b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final Paint f30651c = new Paint();

    public static final class a extends CountDownTimer {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ RefillPlayMoneyResult f30652a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ RefillChipsButtonView f30653b;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(long j10, long j11, RefillPlayMoneyResult refillPlayMoneyResult, RefillChipsButtonView refillChipsButtonView) {
            super(j10, j11);
            this.f30652a = refillPlayMoneyResult;
            this.f30653b = refillChipsButtonView;
        }

        /* access modifiers changed from: private */
        public static final void b(RefillChipsButtonView refillChipsButtonView) {
            z.H();
            refillChipsButtonView.e();
        }

        public void onFinish() {
        }

        public void onTick(long j10) {
            long nextRefillTimeStamp = this.f30652a.getNextRefillTimeStamp() - Configuration.getServerTime();
            if (nextRefillTimeStamp <= 1) {
                f0.M.postDelayed(new i0(this.f30653b), 1000);
                cancel();
                this.f30653b.f30649a = null;
                nextRefillTimeStamp = 1;
            }
            this.f30653b.setText(z2.r("TXTCLI_Collect_inX_N0", w1.N(nextRefillTimeStamp, false, 2, (Object) null), (String) null, (String) null, (String) null, (String) null, 60, (Object) null));
        }
    }

    public static final class b implements a.C0674a {
        b() {
        }

        public void a() {
            a.C0674a.C0675a.a(this);
        }

        public void onCompleted() {
            z.f31853c.G();
        }
    }

    public static final class c extends MfCashierServiceDelegate {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ RefillChipsButtonView f30654a;

        public /* synthetic */ class a {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f30655a;

            /* JADX WARNING: Can't wrap try/catch for region: R(11:0|1|2|3|4|5|6|7|8|9|11) */
            /* JADX WARNING: Failed to process nested try/catch */
            /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
            /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
            /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0022 */
            static {
                /*
                    com.pokerstars.mpsrv.PYRPlayMoneyRefillStatus[] r0 = com.pokerstars.mpsrv.PYRPlayMoneyRefillStatus.values()
                    int r0 = r0.length
                    int[] r0 = new int[r0]
                    com.pokerstars.mpsrv.PYRPlayMoneyRefillStatus r1 = com.pokerstars.mpsrv.PYRPlayMoneyRefillStatus.PYRR_Undefined     // Catch:{ NoSuchFieldError -> 0x0010 }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                    r2 = 1
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
                L_0x0010:
                    com.pokerstars.mpsrv.PYRPlayMoneyRefillStatus r1 = com.pokerstars.mpsrv.PYRPlayMoneyRefillStatus.PYRR_Succeeded     // Catch:{ NoSuchFieldError -> 0x0019 }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                    r2 = 2
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
                L_0x0019:
                    com.pokerstars.mpsrv.PYRPlayMoneyRefillStatus r1 = com.pokerstars.mpsrv.PYRPlayMoneyRefillStatus.PYRR_AllowenceExceeded     // Catch:{ NoSuchFieldError -> 0x0022 }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                    r2 = 3
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
                L_0x0022:
                    com.pokerstars.mpsrv.PYRPlayMoneyRefillStatus r1 = com.pokerstars.mpsrv.PYRPlayMoneyRefillStatus.PYRR_GreaterThanTarget     // Catch:{ NoSuchFieldError -> 0x002b }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x002b }
                    r2 = 4
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x002b }
                L_0x002b:
                    f30655a = r0
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.pokerstars.casinog.views.RefillChipsButtonView.c.a.<clinit>():void");
            }
        }

        c(RefillChipsButtonView refillChipsButtonView) {
            this.f30654a = refillChipsButtonView;
        }

        public void c(@NotNull BalanceInfoEx balanceInfoEx) {
            this.f30654a.e();
        }

        public void d(@NotNull BalanceInfo balanceInfo) {
            this.f30654a.e();
        }

        public void r(@NotNull RefillPlayMoneyInfo refillPlayMoneyInfo) {
            this.f30654a.e();
        }

        public void s(@NotNull RefillPlayMoneyResult refillPlayMoneyResult) {
            String str;
            int i10 = a.f30655a[refillPlayMoneyResult.getStatus().ordinal()];
            String str2 = "sn.gai.dontsend";
            if (i10 == 2) {
                str = z2.r("TXTCLI_N0_play_chips_have_been_added__ELL", f1.l(refillPlayMoneyResult.getRefillAmount(), e1.PLAY, 0, 0, (q) null, false, 48, (Object) null), (String) null, (String) null, (String) null, (String) null, 60, (Object) null);
                str2 = "sn.chips-reloaded";
            } else if (i10 == 3) {
                str = z2.r("TXTMOB_Reloading_of_play_chips_is_not_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
            } else if (i10 != 4) {
                str = null;
            } else {
                str = z2.r("TXTMOB_Reloading_of_play_chips_is_not_ELL_1", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
            }
            if (str != null) {
                this.f30654a.g(str, str2);
            }
            this.f30654a.e();
        }
    }

    public RefillChipsButtonView(@NotNull Context context) {
        super(context);
    }

    /* access modifiers changed from: private */
    public final void e() {
        boolean z10;
        RefillPlayMoneyResult z11 = z.f31853c.z();
        if (z11.getCurrentAllowed() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        setEnabled(!z10);
        if (!z10) {
            CountDownTimer countDownTimer = this.f30649a;
            if (countDownTimer != null) {
                countDownTimer.cancel();
            }
            this.f30649a = null;
            setClickable(true);
            setText(z2.r("TXTCLI_Free_Chips", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
        } else if (this.f30649a == null) {
            a aVar = new a(31536000000L, 1000, z11, this);
            this.f30649a = aVar;
            aVar.start();
        }
    }

    /* access modifiers changed from: private */
    public static final void f(RefillChipsButtonView refillChipsButtonView, View view) {
        if (MfRAMService.R1().B3()) {
            sd.c.f28159a.q("sn.chips-reloaded");
            z.f31853c.G();
        } else {
            l.f38944o.a().Q(false, new b());
        }
        refillChipsButtonView.setClickable(false);
    }

    /* access modifiers changed from: private */
    public final void g(String str, String str2) {
        g3.K(b8.I0(new b8(), z2.r("TXTCLI_Top_Up_Play_Money_Chips", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), str, str2, true, (MessageBoxFragment.AlertScreenButton) null, 0, 48, (Object) null), (Fragment) null, Navigator.AnimationType.FADE_IN_OUT, (Navigator.OnCompletedListener) null);
    }

    /* access modifiers changed from: protected */
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        e();
        setOnClickListener(new h0(this));
        this.f30650b = new c(this);
    }

    /* access modifiers changed from: protected */
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        MfCashierServiceDelegate mfCashierServiceDelegate = this.f30650b;
        if (mfCashierServiceDelegate != null) {
            mfCashierServiceDelegate.b();
            this.f30650b = null;
        }
        setOnClickListener((View.OnClickListener) null);
    }

    /* access modifiers changed from: protected */
    public void onDraw(@NotNull Canvas canvas) {
        super.onDraw(canvas);
        if (isEnabled() && Build.VERSION.SDK_INT < 23) {
            this.f30651c.setColor(androidx.core.content.a.getColor(getContext(), j1.starsRed));
            canvas.drawCircle(((float) getWidth()) - 26.0f, 18.0f, 18.0f, this.f30651c);
        }
    }

    public RefillChipsButtonView(@NotNull Context context, @NotNull AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
