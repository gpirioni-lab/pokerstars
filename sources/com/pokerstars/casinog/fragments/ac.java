package com.pokerstars.casinog.fragments;

import ae.b0;
import ae.e2;
import ae.p4;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import com.google.gson.JsonObject;
import com.pokerstars.casinog.views.d;
import com.pokerstars.mf.e1;
import com.pokerstars.mf.f1;
import com.pokerstars.mf.g3;
import com.pokerstars.mf.t6;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.y6;
import com.pokerstars.mf.y7;
import com.pokerstars.mpbba.api.Navigator;
import com.pokerstars.mpsrv.LimitInfo;
import com.pokerstars.mpsrv.PYRLimitType;
import com.pokerstars.mpsrv.PYRRequestTrigger;
import com.pokerstars.mpsrv.SessionStatus;
import com.pokerstars.mpsrv.Translation;
import hf.i;
import hf.u0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import ld.f0;
import org.jetbrains.annotations.NotNull;
import tf.q;
import we.g0;

public final class ac extends q {
    @NotNull
    public static final a S = new a((DefaultConstructorMarker) null);
    private final SessionStatus O;
    private final PYRRequestTrigger P;
    private final boolean Q;
    private e2 R;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ ac b(a aVar, SessionStatus sessionStatus, PYRRequestTrigger pYRRequestTrigger, boolean z10, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                pYRRequestTrigger = null;
            }
            if ((i10 & 4) != 0) {
                z10 = false;
            }
            return aVar.a(sessionStatus, pYRRequestTrigger, z10);
        }

        @NotNull
        public final ac a(@NotNull SessionStatus sessionStatus, PYRRequestTrigger pYRRequestTrigger, boolean z10) {
            return new ac(sessionStatus, pYRRequestTrigger, z10);
        }
    }

    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f23860a;

        /* JADX WARNING: Can't wrap try/catch for region: R(17:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|17) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x0034 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x003d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0022 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x002b */
        static {
            /*
                com.pokerstars.mpsrv.PYRLimitType[] r0 = com.pokerstars.mpsrv.PYRLimitType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.pokerstars.mpsrv.PYRLimitType r1 = com.pokerstars.mpsrv.PYRLimitType.PYRLT_DailyDepositLimit     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                com.pokerstars.mpsrv.PYRLimitType r1 = com.pokerstars.mpsrv.PYRLimitType.PYRLT_WeeklyDepositLimit     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                com.pokerstars.mpsrv.PYRLimitType r1 = com.pokerstars.mpsrv.PYRLimitType.PYRLT_MonthlyDepositLimit     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                com.pokerstars.mpsrv.PYRLimitType r1 = com.pokerstars.mpsrv.PYRLimitType.PYRLT_DailyLoginLimit     // Catch:{ NoSuchFieldError -> 0x002b }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x002b }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x002b }
            L_0x002b:
                com.pokerstars.mpsrv.PYRLimitType r1 = com.pokerstars.mpsrv.PYRLimitType.PYRLT_WeeklyLoginLimit     // Catch:{ NoSuchFieldError -> 0x0034 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0034 }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0034 }
            L_0x0034:
                com.pokerstars.mpsrv.PYRLimitType r1 = com.pokerstars.mpsrv.PYRLimitType.PYRLT_MonthlyLoginLimit     // Catch:{ NoSuchFieldError -> 0x003d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003d }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003d }
            L_0x003d:
                com.pokerstars.mpsrv.PYRLimitType r1 = com.pokerstars.mpsrv.PYRLimitType.PYRLT_AutoWithdrawalLimit     // Catch:{ NoSuchFieldError -> 0x0046 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0046 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0046 }
            L_0x0046:
                f23860a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.pokerstars.casinog.fragments.ac.b.<clinit>():void");
        }
    }

    public ac(SessionStatus sessionStatus, PYRRequestTrigger pYRRequestTrigger, boolean z10) {
        this.O = sessionStatus;
        this.P = pYRRequestTrigger;
        this.Q = z10;
    }

    private final void I0() {
        dismiss();
        JsonObject I = u0.I("sn.menu-history");
        I.addProperty("title", "TXTCLI_History");
        if (g0.F()) {
            I.addProperty("mode", y6.b.DIALOG.f31848id);
        }
        i.j().g((Fragment) null, I);
    }

    /* access modifiers changed from: private */
    public static final void J0(ac acVar, View view) {
        acVar.dismiss();
    }

    /* access modifiers changed from: private */
    public static final void K0(ac acVar, View view) {
        acVar.dismiss();
    }

    /* access modifiers changed from: private */
    public static final void L0(ac acVar, View view) {
        acVar.I0();
    }

    /* access modifiers changed from: private */
    public static final void M0(ac acVar, View view) {
        acVar.I0();
    }

    public final void dismiss() {
        g3.h(this, Navigator.AnimationType.SYMMETRIC, (Navigator.OnCompletedListener) null, 4, (Object) null);
    }

    @NotNull
    public String i0() {
        return "sn.session-summary";
    }

    public boolean isTabBarVisible() {
        return false;
    }

    public boolean onBackPressed() {
        dismiss();
        return super.onBackPressed();
    }

    public View onCreateView(@NotNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        JsonObject L = w1.L(y7.e().h("session_summary-style"));
        e2 c10 = e2.c(layoutInflater, viewGroup, false);
        this.R = c10;
        if (c10 != null) {
            d.K(c10.b(), L);
        }
        e2 e2Var = this.R;
        if (e2Var != null) {
            return e2Var.b();
        }
        return null;
    }

    public void onDestroyView() {
        this.R = null;
        super.onDestroyView();
    }

    public void onSaveInstanceState(@NotNull Bundle bundle) {
        boolean z10;
        e2 e2Var = this.R;
        if (e2Var != null) {
            if (e2Var.f19411b.f19235b.getVisibility() == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            bundle.putBoolean("current_session_info_view_visibility", z10);
            bundle.putString("info_amount_balance_text", e2Var.f19411b.f19236c.getText().toString());
            bundle.putString("info_amount_wagers_text", e2Var.f19411b.f19238e.getText().toString());
            bundle.putString("info_amount_win_text", e2Var.f19411b.f19239f.getText().toString());
            bundle.putString("info_amount_loss_text", e2Var.f19411b.f19237d.getText().toString());
            bundle.putString("info_amount_win_loss_text", e2Var.f19411b.f19240g.getText().toString());
            bundle.putString("info_amount_daily_deposit_limits_text", e2Var.f19417h.f20034e.getText().toString());
            bundle.putString("info_amount_weekly_deposit_limits_text", e2Var.f19417h.f20038i.getText().toString());
            bundle.putString("info_amount_monthly_deposit_limits_text", e2Var.f19417h.f20036g.getText().toString());
            bundle.putString("info_amount_daily_login_time_limits_text", e2Var.f19417h.f20035f.getText().toString());
            bundle.putString("info_amount_weekly_login_time_limits_text", e2Var.f19417h.f20039j.getText().toString());
            bundle.putString("info_amount_monthly_login_time_limits_text", e2Var.f19417h.f20037h.getText().toString());
            bundle.putString("info_amount_withdrawal_limits_text", e2Var.f19417h.f20040k.getText().toString());
        }
        super.onSaveInstanceState(bundle);
    }

    public void onViewCreated(@NotNull View view, Bundle bundle) {
        int i10;
        int i11;
        int i12;
        Bundle bundle2 = bundle;
        super.onViewCreated(view, bundle);
        e2 e2Var = this.R;
        if (e2Var != null) {
            if (g0.F() && !(g3.r() instanceof x7)) {
                int e10 = g0.e(f0.y0(), 50.0f);
                e2Var.f19416g.setPadding(e10, e10, e10, e10);
            }
            ConstraintLayout constraintLayout = e2Var.f19417h.f20031b;
            if (q.f39874p0.c().z()) {
                i10 = 8;
            } else {
                i10 = 0;
            }
            constraintLayout.setVisibility(i10);
            SessionStatus sessionStatus = this.O;
            if (sessionStatus != null) {
                if (sessionStatus.getSessionStatusBalancesAvailable()) {
                    b0 b0Var = e2Var.f19411b;
                    b0Var.f19235b.setVisibility(0);
                    TextView textView = b0Var.f19236c;
                    long balance = this.O.getBalance();
                    e1.a aVar = e1.Companion;
                    textView.setText(f1.l(balance, aVar.a(this.O.getCurrency()), 1, 0, (q) null, false, 56, (Object) null));
                    b0Var.f19238e.setText(f1.l(this.O.getWager(), aVar.a(this.O.getCurrency()), 1, 0, (q) null, false, 56, (Object) null));
                    b0Var.f19239f.setText(f1.l(this.O.getWin(), aVar.a(this.O.getCurrency()), 1, 0, (q) null, false, 56, (Object) null));
                    b0Var.f19237d.setText(f1.l(this.O.getLoss(), aVar.a(this.O.getCurrency()), 1, 0, (q) null, false, 56, (Object) null));
                    b0Var.f19240g.setText(f1.l(this.O.getWin() - this.O.getLoss(), aVar.a(this.O.getCurrency()), 1, 0, (q) null, false, 56, (Object) null));
                } else {
                    e2Var.f19411b.f19235b.setVisibility(8);
                }
                if (this.O.getLimits().size() != 0) {
                    for (LimitInfo limitInfo : this.O.getLimits()) {
                        p4 p4Var = e2Var.f19417h;
                        PYRLimitType type = limitInfo.getType();
                        if (type == null) {
                            i12 = -1;
                        } else {
                            i12 = b.f23860a[type.ordinal()];
                        }
                        switch (i12) {
                            case 1:
                                p4Var.f20034e.setText(f1.l(limitInfo.getAmount(), e1.Companion.a(limitInfo.getCurrency()), 0, 0, (q) null, false, 56, (Object) null));
                                break;
                            case 2:
                                p4Var.f20038i.setText(f1.l(limitInfo.getAmount(), e1.Companion.a(limitInfo.getCurrency()), 0, 0, (q) null, false, 56, (Object) null));
                                break;
                            case 3:
                                p4Var.f20036g.setText(f1.l(limitInfo.getAmount(), e1.Companion.a(limitInfo.getCurrency()), 0, 0, (q) null, false, 56, (Object) null));
                                break;
                            case 4:
                                p4Var.f20035f.setText(Translation.translate("TXTCLI_N0_hours", String.valueOf(limitInfo.getAmount() / ((long) 60))));
                                break;
                            case 5:
                                p4Var.f20039j.setText(Translation.translate("TXTCLI_N0_hours", String.valueOf(limitInfo.getAmount() / ((long) 60))));
                                break;
                            case 6:
                                p4Var.f20037h.setText(Translation.translate("TXTCLI_N0_hours", String.valueOf(limitInfo.getAmount() / ((long) 60))));
                                break;
                            case 7:
                                p4Var.f20040k.setText(f1.l(limitInfo.getAmount(), e1.Companion.a(limitInfo.getCurrency()), 1, 0, (q) null, false, 56, (Object) null));
                                break;
                        }
                    }
                }
            } else if (bundle2 != null) {
                ConstraintLayout constraintLayout2 = e2Var.f19411b.f19235b;
                if (bundle2.getBoolean("current_session_info_view_visibility", false)) {
                    i11 = 0;
                } else {
                    i11 = 8;
                }
                constraintLayout2.setVisibility(i11);
                e2Var.f19411b.f19236c.setText(bundle2.getString("info_amount_balance_text", ""));
                e2Var.f19411b.f19238e.setText(bundle2.getString("info_amount_wagers_text", ""));
                e2Var.f19411b.f19239f.setText(bundle2.getString("info_amount_win_text", ""));
                e2Var.f19411b.f19237d.setText(bundle2.getString("info_amount_loss_text", ""));
                e2Var.f19411b.f19240g.setText(bundle2.getString("info_amount_win_loss_text", ""));
                e2Var.f19417h.f20034e.setText(bundle2.getString("info_amount_daily_deposit_limits_text", ""));
                e2Var.f19417h.f20038i.setText(bundle2.getString("info_amount_weekly_deposit_limits_text", ""));
                e2Var.f19417h.f20036g.setText(bundle2.getString("info_amount_monthly_deposit_limits_text", ""));
                e2Var.f19417h.f20035f.setText(bundle2.getString("info_amount_daily_login_time_limits_text", ""));
                e2Var.f19417h.f20039j.setText(bundle2.getString("info_amount_weekly_login_time_limits_text", ""));
                e2Var.f19417h.f20037h.setText(bundle2.getString("info_amount_monthly_login_time_limits_text", ""));
                e2Var.f19417h.f20040k.setText(bundle2.getString("info_amount_withdrawal_limits_text", ""));
            }
            PYRRequestTrigger pYRRequestTrigger = this.P;
            if (pYRRequestTrigger == PYRRequestTrigger.PYRRTR_OnLogin || pYRRequestTrigger == PYRRequestTrigger.PYRRTR_OnLogout || this.Q) {
                ImageButton imageButton = e2Var.f19414e;
                imageButton.setVisibility(0);
                imageButton.setOnClickListener(new wb(this));
            } else {
                e2Var.f19414e.setVisibility(8);
                e2Var.f19416g.setOnClickListener(new xb(this));
            }
            e2Var.f19412c.setOnClickListener(new yb(this));
            e2Var.f19413d.setOnClickListener(new zb(this));
            if (this.P == PYRRequestTrigger.PYRRTR_OnLogout) {
                e2Var.f19412c.setVisibility(8);
                e2Var.f19413d.setVisibility(8);
            }
        }
    }

    /* access modifiers changed from: protected */
    public t6 z0() {
        return null;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ac(SessionStatus sessionStatus, PYRRequestTrigger pYRRequestTrigger, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(sessionStatus, (i10 & 2) != 0 ? null : pYRRequestTrigger, (i10 & 4) != 0 ? false : z10);
    }

    public ac() {
        this((SessionStatus) null, (PYRRequestTrigger) null, false, 6, (DefaultConstructorMarker) null);
    }
}
