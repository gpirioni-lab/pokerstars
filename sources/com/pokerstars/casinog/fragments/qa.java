package com.pokerstars.casinog.fragments;

import ae.q1;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.text.method.DigitsKeyListener;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import com.pokerstars.casinog.fragments.o7;
import com.pokerstars.mf.g3;
import com.pokerstars.mf.poker.MfPokerSettingsDelegate;
import com.pokerstars.mf.t6;
import com.pokerstars.mf.y7;
import com.pokerstars.mf.z2;
import com.pokerstars.mpbba.api.Navigator;
import com.pokerstars.mpbba.api.ScreenType;
import com.pokerstars.mpbba.api.components.MessageBoxFragment;
import com.pokerstars.mppoker.PKRBettingButtonPosition;
import com.pokerstars.mppoker.PKRBettingButtonType;
import com.pokerstars.mppoker.Settings;
import com.pokerstars.mpsrv.mpsrvConstants;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import ld.k1;
import ld.m1;
import org.jetbrains.annotations.NotNull;
import sk.m;
import sk.r;
import we.i2;

public final class qa extends r {
    @NotNull

    /* renamed from: j0  reason: collision with root package name */
    public static final a f24365j0 = new a((DefaultConstructorMarker) null);
    private q1 Z;

    /* renamed from: a0  reason: collision with root package name */
    private MfPokerSettingsDelegate f24366a0;
    @NotNull

    /* renamed from: f0  reason: collision with root package name */
    private final m f24367f0 = o.a(c.f24373l);

    /* renamed from: g0  reason: collision with root package name */
    private boolean f24368g0 = true;
    @NotNull

    /* renamed from: h0  reason: collision with root package name */
    private PKRBettingButtonPosition f24369h0 = PKRBettingButtonPosition.PKRBBP_Preflop_First;
    @NotNull

    /* renamed from: i0  reason: collision with root package name */
    private final View.OnClickListener f24370i0 = new ea(this);

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final qa a() {
            return new qa();
        }
    }

    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f24371a;

        /* renamed from: b  reason: collision with root package name */
        public static final /* synthetic */ int[] f24372b;

        /* JADX WARNING: Can't wrap try/catch for region: R(29:0|(2:1|2)|3|(2:5|6)|7|(2:9|10)|11|(2:13|14)|15|17|18|19|20|21|22|23|24|25|27|28|29|30|31|32|33|34|(2:35|36)|37|39) */
        /* JADX WARNING: Can't wrap try/catch for region: R(30:0|(2:1|2)|3|(2:5|6)|7|9|10|11|(2:13|14)|15|17|18|19|20|21|22|23|24|25|27|28|29|30|31|32|33|34|(2:35|36)|37|39) */
        /* JADX WARNING: Can't wrap try/catch for region: R(32:0|1|2|3|(2:5|6)|7|9|10|11|(2:13|14)|15|17|18|19|20|21|22|23|24|25|27|28|29|30|31|32|33|34|35|36|37|39) */
        /* JADX WARNING: Can't wrap try/catch for region: R(33:0|1|2|3|(2:5|6)|7|9|10|11|13|14|15|17|18|19|20|21|22|23|24|25|27|28|29|30|31|32|33|34|35|36|37|39) */
        /* JADX WARNING: Can't wrap try/catch for region: R(34:0|1|2|3|5|6|7|9|10|11|13|14|15|17|18|19|20|21|22|23|24|25|27|28|29|30|31|32|33|34|35|36|37|39) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:19:0x0034 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:21:0x003d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:23:0x0046 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:29:0x0061 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:31:0x0069 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:33:0x0071 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:35:0x0079 */
        static {
            /*
                com.pokerstars.mppoker.PKRBettingButtonPosition[] r0 = com.pokerstars.mppoker.PKRBettingButtonPosition.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                r1 = 1
                com.pokerstars.mppoker.PKRBettingButtonPosition r2 = com.pokerstars.mppoker.PKRBettingButtonPosition.PKRBBP_Preflop_First     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r0[r2] = r1     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                r2 = 2
                com.pokerstars.mppoker.PKRBettingButtonPosition r3 = com.pokerstars.mppoker.PKRBettingButtonPosition.PKRBBP_Preflop_Second     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r0[r3] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                r3 = 3
                com.pokerstars.mppoker.PKRBettingButtonPosition r4 = com.pokerstars.mppoker.PKRBettingButtonPosition.PKRBBP_Preflop_Third     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r0[r4] = r3     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                r4 = 4
                com.pokerstars.mppoker.PKRBettingButtonPosition r5 = com.pokerstars.mppoker.PKRBettingButtonPosition.PKRBBP_Preflop_Fourth     // Catch:{ NoSuchFieldError -> 0x002b }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x002b }
                r0[r5] = r4     // Catch:{ NoSuchFieldError -> 0x002b }
            L_0x002b:
                r5 = 5
                com.pokerstars.mppoker.PKRBettingButtonPosition r6 = com.pokerstars.mppoker.PKRBettingButtonPosition.PKRBBP_Postflop_First     // Catch:{ NoSuchFieldError -> 0x0034 }
                int r6 = r6.ordinal()     // Catch:{ NoSuchFieldError -> 0x0034 }
                r0[r6] = r5     // Catch:{ NoSuchFieldError -> 0x0034 }
            L_0x0034:
                com.pokerstars.mppoker.PKRBettingButtonPosition r6 = com.pokerstars.mppoker.PKRBettingButtonPosition.PKRBBP_Postflop_Second     // Catch:{ NoSuchFieldError -> 0x003d }
                int r6 = r6.ordinal()     // Catch:{ NoSuchFieldError -> 0x003d }
                r7 = 6
                r0[r6] = r7     // Catch:{ NoSuchFieldError -> 0x003d }
            L_0x003d:
                com.pokerstars.mppoker.PKRBettingButtonPosition r6 = com.pokerstars.mppoker.PKRBettingButtonPosition.PKRBBP_Postflop_Third     // Catch:{ NoSuchFieldError -> 0x0046 }
                int r6 = r6.ordinal()     // Catch:{ NoSuchFieldError -> 0x0046 }
                r7 = 7
                r0[r6] = r7     // Catch:{ NoSuchFieldError -> 0x0046 }
            L_0x0046:
                com.pokerstars.mppoker.PKRBettingButtonPosition r6 = com.pokerstars.mppoker.PKRBettingButtonPosition.PKRBBP_Postflop_Fourth     // Catch:{ NoSuchFieldError -> 0x0050 }
                int r6 = r6.ordinal()     // Catch:{ NoSuchFieldError -> 0x0050 }
                r7 = 8
                r0[r6] = r7     // Catch:{ NoSuchFieldError -> 0x0050 }
            L_0x0050:
                f24371a = r0
                com.pokerstars.mppoker.PKRBettingButtonType[] r0 = com.pokerstars.mppoker.PKRBettingButtonType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.pokerstars.mppoker.PKRBettingButtonType r6 = com.pokerstars.mppoker.PKRBettingButtonType.PKRBBT_Min     // Catch:{ NoSuchFieldError -> 0x0061 }
                int r6 = r6.ordinal()     // Catch:{ NoSuchFieldError -> 0x0061 }
                r0[r6] = r1     // Catch:{ NoSuchFieldError -> 0x0061 }
            L_0x0061:
                com.pokerstars.mppoker.PKRBettingButtonType r1 = com.pokerstars.mppoker.PKRBettingButtonType.PKRBBT_Max     // Catch:{ NoSuchFieldError -> 0x0069 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0069 }
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0069 }
            L_0x0069:
                com.pokerstars.mppoker.PKRBettingButtonType r1 = com.pokerstars.mppoker.PKRBettingButtonType.PKRBBT_Pot     // Catch:{ NoSuchFieldError -> 0x0071 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0071 }
                r0[r1] = r3     // Catch:{ NoSuchFieldError -> 0x0071 }
            L_0x0071:
                com.pokerstars.mppoker.PKRBettingButtonType r1 = com.pokerstars.mppoker.PKRBettingButtonType.PKRBBT_NumberOfBigBlinds     // Catch:{ NoSuchFieldError -> 0x0079 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0079 }
                r0[r1] = r4     // Catch:{ NoSuchFieldError -> 0x0079 }
            L_0x0079:
                com.pokerstars.mppoker.PKRBettingButtonType r1 = com.pokerstars.mppoker.PKRBettingButtonType.PKRBBT_PercentageOfPot     // Catch:{ NoSuchFieldError -> 0x0081 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0081 }
                r0[r1] = r5     // Catch:{ NoSuchFieldError -> 0x0081 }
            L_0x0081:
                f24372b = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.pokerstars.casinog.fragments.qa.b.<clinit>():void");
        }
    }

    static final class c extends t implements Function0<DecimalFormat> {

        /* renamed from: l  reason: collision with root package name */
        public static final c f24373l = new c();

        c() {
            super(0);
        }

        @NotNull
        /* renamed from: b */
        public final DecimalFormat invoke() {
            return new DecimalFormat("0.#", DecimalFormatSymbols.getInstance(Locale.getDefault()));
        }
    }

    public static final class d implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ q1 f24374a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ qa f24375b;

        d(q1 q1Var, qa qaVar) {
            this.f24374a = q1Var;
            this.f24375b = qaVar;
        }

        public void afterTextChanged(@NotNull Editable editable) {
            String obj;
            String L;
            int i10 = 0;
            Float f10 = null;
            if (s.W(editable.toString(), ".", false, 2, (Object) null) || s.W(editable.toString(), ",", false, 2, (Object) null)) {
                this.f24374a.f20084h.setKeyListener(DigitsKeyListener.getInstance("0123456789"));
            } else {
                this.f24374a.f20084h.setKeyListener(DigitsKeyListener.getInstance("0123456789,."));
            }
            Editable text = this.f24374a.f20084h.getText();
            if (!(text == null || (obj = text.toString()) == null || (L = r.L(obj, ",", ".", false, 4, (Object) null)) == null)) {
                f10 = p.o(L);
            }
            if (f10 != null) {
                TextView textView = this.f24374a.f20090n;
                if (f10.floatValue() > 4.0f || f10.floatValue() < 1.0f) {
                    this.f24375b.S1("@pkr-button-option-input-error-style", this.f24374a.f20084h);
                    this.f24375b.T1("@pkr-button-option-error-text-style", this.f24374a.f20089m);
                } else {
                    this.f24375b.S1("@pkr-button-option-input-style", this.f24374a.f20084h);
                    this.f24375b.T1("@pkr-button-option-focused-text-style", this.f24374a.f20089m);
                    i10 = 8;
                }
                textView.setVisibility(i10);
            }
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    public static final class e implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ q1 f24376a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ qa f24377b;

        e(q1 q1Var, qa qaVar) {
            this.f24376a = q1Var;
            this.f24377b = qaVar;
        }

        public void afterTextChanged(@NotNull Editable editable) {
            Float o10 = p.o(this.f24376a.f20085i.getText().toString());
            if (o10 != null) {
                TextView textView = this.f24376a.f20095s;
                int i10 = 0;
                if (o10.floatValue() > 400.0f || o10.floatValue() < 1.0f) {
                    this.f24377b.S1("@pkr-button-option-input-error-style", this.f24376a.f20085i);
                    this.f24377b.T1("@pkr-button-option-error-text-style", this.f24376a.f20094r);
                } else {
                    this.f24377b.S1("@pkr-button-option-input-style", this.f24376a.f20085i);
                    this.f24377b.T1("@pkr-button-option-focused-text-style", this.f24376a.f20094r);
                    i10 = 8;
                }
                textView.setVisibility(i10);
            }
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    public static final class f extends MfPokerSettingsDelegate {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ qa f24378a;

        public /* synthetic */ class a {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f24379a;

            /* JADX WARNING: Can't wrap try/catch for region: R(19:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|16|17|19) */
            /* JADX WARNING: Failed to process nested try/catch */
            /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x0034 */
            /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x003d */
            /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x0046 */
            /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
            /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
            /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0022 */
            /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x002b */
            static {
                /*
                    com.pokerstars.mppoker.PKRBettingButtonPosition[] r0 = com.pokerstars.mppoker.PKRBettingButtonPosition.values()
                    int r0 = r0.length
                    int[] r0 = new int[r0]
                    com.pokerstars.mppoker.PKRBettingButtonPosition r1 = com.pokerstars.mppoker.PKRBettingButtonPosition.PKRBBP_Preflop_First     // Catch:{ NoSuchFieldError -> 0x0010 }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                    r2 = 1
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
                L_0x0010:
                    com.pokerstars.mppoker.PKRBettingButtonPosition r1 = com.pokerstars.mppoker.PKRBettingButtonPosition.PKRBBP_Preflop_Second     // Catch:{ NoSuchFieldError -> 0x0019 }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                    r2 = 2
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
                L_0x0019:
                    com.pokerstars.mppoker.PKRBettingButtonPosition r1 = com.pokerstars.mppoker.PKRBettingButtonPosition.PKRBBP_Preflop_Third     // Catch:{ NoSuchFieldError -> 0x0022 }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                    r2 = 3
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
                L_0x0022:
                    com.pokerstars.mppoker.PKRBettingButtonPosition r1 = com.pokerstars.mppoker.PKRBettingButtonPosition.PKRBBP_Preflop_Fourth     // Catch:{ NoSuchFieldError -> 0x002b }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x002b }
                    r2 = 4
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x002b }
                L_0x002b:
                    com.pokerstars.mppoker.PKRBettingButtonPosition r1 = com.pokerstars.mppoker.PKRBettingButtonPosition.PKRBBP_Postflop_First     // Catch:{ NoSuchFieldError -> 0x0034 }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0034 }
                    r2 = 5
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0034 }
                L_0x0034:
                    com.pokerstars.mppoker.PKRBettingButtonPosition r1 = com.pokerstars.mppoker.PKRBettingButtonPosition.PKRBBP_Postflop_Second     // Catch:{ NoSuchFieldError -> 0x003d }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003d }
                    r2 = 6
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003d }
                L_0x003d:
                    com.pokerstars.mppoker.PKRBettingButtonPosition r1 = com.pokerstars.mppoker.PKRBettingButtonPosition.PKRBBP_Postflop_Third     // Catch:{ NoSuchFieldError -> 0x0046 }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0046 }
                    r2 = 7
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0046 }
                L_0x0046:
                    com.pokerstars.mppoker.PKRBettingButtonPosition r1 = com.pokerstars.mppoker.PKRBettingButtonPosition.PKRBBP_Postflop_Fourth     // Catch:{ NoSuchFieldError -> 0x0050 }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0050 }
                    r2 = 8
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0050 }
                L_0x0050:
                    f24379a = r0
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.pokerstars.casinog.fragments.qa.f.a.<clinit>():void");
            }
        }

        f(qa qaVar) {
            this.f24378a = qaVar;
        }

        public void c(@NotNull PKRBettingButtonPosition pKRBettingButtonPosition) {
            q1 y12 = this.f24378a.y1();
            if (y12 != null) {
                qa qaVar = this.f24378a;
                Settings.BettingButton bettingButton = Settings.getBettingButton(pKRBettingButtonPosition);
                switch (a.f24379a[pKRBettingButtonPosition.ordinal()]) {
                    case 1:
                        if (qaVar.A1()) {
                            qaVar.R1(bettingButton, y12.f20080d);
                            break;
                        }
                        break;
                    case 2:
                        if (qaVar.A1()) {
                            qaVar.R1(bettingButton, y12.f20081e);
                            break;
                        }
                        break;
                    case 3:
                        if (qaVar.A1()) {
                            qaVar.R1(bettingButton, y12.f20082f);
                            break;
                        }
                        break;
                    case 4:
                        if (qaVar.A1()) {
                            qaVar.R1(bettingButton, y12.f20083g);
                            break;
                        }
                        break;
                    case 5:
                        if (!qaVar.A1()) {
                            qaVar.R1(bettingButton, y12.f20080d);
                            break;
                        }
                        break;
                    case 6:
                        if (!qaVar.A1()) {
                            qaVar.R1(bettingButton, y12.f20081e);
                            break;
                        }
                        break;
                    case 7:
                        if (!qaVar.A1()) {
                            qaVar.R1(bettingButton, y12.f20082f);
                            break;
                        }
                        break;
                    case 8:
                        if (!qaVar.A1()) {
                            qaVar.R1(bettingButton, y12.f20083g);
                            break;
                        }
                        break;
                }
                qaVar.W1(qaVar.B1());
            }
        }
    }

    @NotNull
    public static final qa D1() {
        return f24365j0.a();
    }

    /* access modifiers changed from: private */
    public static final void E1(qa qaVar, q1 q1Var, View view, boolean z10) {
        if (z10) {
            TextView C1 = qaVar.C1();
            if (C1 != null) {
                C1.setText("-");
            }
            i2.f28687a.t(view);
        } else if (!q1Var.f20084h.hasFocus()) {
            qaVar.V1();
        }
    }

    /* access modifiers changed from: private */
    public static final boolean F1(q1 q1Var, qa qaVar, TextView textView, int i10, KeyEvent keyEvent) {
        Float f10;
        String obj;
        Editable text = q1Var.f20085i.getText();
        if (text == null || (obj = text.toString()) == null) {
            f10 = null;
        } else {
            f10 = p.o(obj);
        }
        if (i10 != 6 || q1Var.f20095s.getVisibility() != 8 || f10 == null) {
            return true;
        }
        Settings.BettingButton bettingButton = Settings.getBettingButton(qaVar.f24369h0);
        bettingButton.setType(PKRBettingButtonType.PKRBBT_PercentageOfPot);
        bettingButton.setValue(f10.floatValue());
        Settings.setBettingButton(bettingButton, qaVar.f24369h0);
        qaVar.t1();
        return true;
    }

    /* access modifiers changed from: private */
    public static final void G1(q1 q1Var, View view) {
        q1Var.f20084h.requestFocus();
    }

    /* access modifiers changed from: private */
    public static final void H1(qa qaVar, q1 q1Var, View view, boolean z10) {
        if (z10) {
            TextView C1 = qaVar.C1();
            if (C1 != null) {
                C1.setText("-");
            }
            i2.f28687a.t(view);
        } else if (!q1Var.f20085i.hasFocus()) {
            qaVar.V1();
        }
    }

    /* access modifiers changed from: private */
    public static final boolean I1(q1 q1Var, qa qaVar, TextView textView, int i10, KeyEvent keyEvent) {
        Float f10;
        String obj;
        String L;
        Editable text = q1Var.f20084h.getText();
        if (text == null || (obj = text.toString()) == null || (L = r.L(obj, ",", ".", false, 4, (Object) null)) == null) {
            f10 = null;
        } else {
            f10 = p.o(L);
        }
        if (i10 != 6 || q1Var.f20090n.getVisibility() != 8 || f10 == null) {
            return true;
        }
        Settings.BettingButton bettingButton = Settings.getBettingButton(qaVar.f24369h0);
        bettingButton.setType(PKRBettingButtonType.PKRBBT_NumberOfBigBlinds);
        bettingButton.setValue(f10.floatValue());
        Settings.setBettingButton(bettingButton, qaVar.f24369h0);
        qaVar.t1();
        return true;
    }

    /* access modifiers changed from: private */
    public static final void J1(qa qaVar, View view) {
        qaVar.U1(true);
    }

    /* access modifiers changed from: private */
    public static final void K1(qa qaVar, View view) {
        qaVar.U1(false);
    }

    /* access modifiers changed from: private */
    public static final void L1(qa qaVar, q1 q1Var, View view) {
        PKRBettingButtonPosition pKRBettingButtonPosition;
        if (qaVar.f24368g0) {
            pKRBettingButtonPosition = PKRBettingButtonPosition.PKRBBP_Preflop_First;
        } else {
            pKRBettingButtonPosition = PKRBettingButtonPosition.PKRBBP_Postflop_First;
        }
        qaVar.W1(pKRBettingButtonPosition);
        view.setSelected(true);
        qaVar.s1(q1Var.f20081e, q1Var.f20082f, q1Var.f20083g);
    }

    /* access modifiers changed from: private */
    public static final void M1(qa qaVar, q1 q1Var, View view) {
        PKRBettingButtonPosition pKRBettingButtonPosition;
        if (qaVar.f24368g0) {
            pKRBettingButtonPosition = PKRBettingButtonPosition.PKRBBP_Preflop_Second;
        } else {
            pKRBettingButtonPosition = PKRBettingButtonPosition.PKRBBP_Postflop_Second;
        }
        qaVar.W1(pKRBettingButtonPosition);
        view.setSelected(true);
        qaVar.s1(q1Var.f20080d, q1Var.f20082f, q1Var.f20083g);
    }

    /* access modifiers changed from: private */
    public static final void N1(qa qaVar, q1 q1Var, View view) {
        PKRBettingButtonPosition pKRBettingButtonPosition;
        if (qaVar.f24368g0) {
            pKRBettingButtonPosition = PKRBettingButtonPosition.PKRBBP_Preflop_Third;
        } else {
            pKRBettingButtonPosition = PKRBettingButtonPosition.PKRBBP_Postflop_Third;
        }
        qaVar.W1(pKRBettingButtonPosition);
        view.setSelected(true);
        qaVar.s1(q1Var.f20080d, q1Var.f20081e, q1Var.f20083g);
    }

    /* access modifiers changed from: private */
    public static final void O1(qa qaVar, q1 q1Var, View view) {
        PKRBettingButtonPosition pKRBettingButtonPosition;
        if (qaVar.f24368g0) {
            pKRBettingButtonPosition = PKRBettingButtonPosition.PKRBBP_Preflop_Fourth;
        } else {
            pKRBettingButtonPosition = PKRBettingButtonPosition.PKRBBP_Postflop_Fourth;
        }
        qaVar.W1(pKRBettingButtonPosition);
        view.setSelected(true);
        qaVar.s1(q1Var.f20080d, q1Var.f20081e, q1Var.f20082f);
    }

    /* access modifiers changed from: private */
    public static final void P1(q1 q1Var, View view) {
        q1Var.f20085i.requestFocus();
    }

    /* access modifiers changed from: private */
    public static final void Q1(qa qaVar, View view) {
        PKRBettingButtonType pKRBettingButtonType;
        Settings.BettingButton bettingButton = Settings.getBettingButton(qaVar.f24369h0);
        bettingButton.setValue(0.0f);
        int id2 = view.getId();
        if (id2 == m1.tvMin) {
            pKRBettingButtonType = PKRBettingButtonType.PKRBBT_Min;
        } else if (id2 == m1.tvMax) {
            pKRBettingButtonType = PKRBettingButtonType.PKRBBT_Max;
        } else if (id2 == m1.tvPot) {
            pKRBettingButtonType = PKRBettingButtonType.PKRBBT_Pot;
        } else {
            pKRBettingButtonType = PKRBettingButtonType.PKRBBT_Min;
        }
        bettingButton.setType(pKRBettingButtonType);
        qaVar.t1();
        Settings.setBettingButton(bettingButton, qaVar.f24369h0);
    }

    /* access modifiers changed from: private */
    public final void R1(Settings.BettingButton bettingButton, TextView textView) {
        int i10;
        String str;
        PKRBettingButtonType type = bettingButton.getType();
        if (type == null) {
            i10 = -1;
        } else {
            i10 = b.f24372b[type.ordinal()];
        }
        if (i10 == -1) {
            str = "";
        } else if (i10 == 1) {
            str = z2.f31909a.i();
        } else if (i10 == 2) {
            str = z2.f31909a.g();
        } else if (i10 == 3) {
            str = z2.r("TXTCLI_Pot", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
        } else if (i10 == 4) {
            str = z2.r("TXTCLI_N0_BB", z1().format(Float.valueOf(bettingButton.getValue())), (String) null, (String) null, (String) null, (String) null, 60, (Object) null);
        } else if (i10 == 5) {
            str = ((int) bettingButton.getValue()) + "%";
        } else {
            throw new r();
        }
        textView.setText(str);
    }

    /* access modifiers changed from: private */
    public final void S1(String str, EditText... editTextArr) {
        for (EditText editText : editTextArr) {
            if (!Intrinsics.a(editText.getTag(), str)) {
                com.pokerstars.casinog.views.d.h(editText, y7.f(str));
                editText.setTag(str);
            }
        }
    }

    /* access modifiers changed from: private */
    public final void T1(String str, TextView... textViewArr) {
        for (TextView textView : textViewArr) {
            if (!Intrinsics.a(textView.getTag(), str)) {
                com.pokerstars.casinog.views.d.h(textView, y7.f(str));
                textView.setTag(str);
            }
        }
    }

    private final void V1() {
        q1 q1Var = this.Z;
        if (q1Var == null) {
            return;
        }
        if (this.f24368g0) {
            R1(Settings.getBettingButton(PKRBettingButtonPosition.PKRBBP_Preflop_First), q1Var.f20080d);
            R1(Settings.getBettingButton(PKRBettingButtonPosition.PKRBBP_Preflop_Second), q1Var.f20081e);
            R1(Settings.getBettingButton(PKRBettingButtonPosition.PKRBBP_Preflop_Third), q1Var.f20082f);
            R1(Settings.getBettingButton(PKRBettingButtonPosition.PKRBBP_Preflop_Fourth), q1Var.f20083g);
            return;
        }
        R1(Settings.getBettingButton(PKRBettingButtonPosition.PKRBBP_Postflop_First), q1Var.f20080d);
        R1(Settings.getBettingButton(PKRBettingButtonPosition.PKRBBP_Postflop_Second), q1Var.f20081e);
        R1(Settings.getBettingButton(PKRBettingButtonPosition.PKRBBP_Postflop_Third), q1Var.f20082f);
        R1(Settings.getBettingButton(PKRBettingButtonPosition.PKRBBP_Postflop_Fourth), q1Var.f20083g);
    }

    /* access modifiers changed from: private */
    public final void W1(PKRBettingButtonPosition pKRBettingButtonPosition) {
        int i10;
        TextView textView;
        float f10;
        boolean z10;
        int i11;
        q1 q1Var = this.Z;
        if (q1Var != null) {
            int i12 = 8;
            if (this.f24369h0 != pKRBettingButtonPosition) {
                this.f24369h0 = pKRBettingButtonPosition;
                t1();
                q1Var.f20085i.getText().clear();
                q1Var.f20095s.setVisibility(8);
                q1Var.f20084h.getText().clear();
                q1Var.f20090n.setVisibility(8);
            }
            Settings.BettingButton bettingButton = Settings.getBettingButton(this.f24369h0);
            if (this.f24368g0) {
                i12 = 0;
            }
            q1Var.f20084h.setVisibility(i12);
            q1Var.f20089m.setVisibility(i12);
            q1Var.f20096t.setVisibility(i12);
            q1Var.f20085i.setSelected(false);
            q1Var.f20084h.setSelected(false);
            T1("@pkr-button-option-default-text-style", q1Var.f20092p, q1Var.f20091o, q1Var.f20093q, q1Var.f20094r, q1Var.f20089m);
            S1("@pkr-button-option-input-style", q1Var.f20085i, q1Var.f20084h);
            PKRBettingButtonType type = bettingButton.getType();
            if (type == null) {
                i10 = -1;
            } else {
                i10 = b.f24372b[type.ordinal()];
            }
            if (i10 == -1) {
                textView = null;
            } else if (i10 == 1) {
                textView = q1Var.f20092p;
            } else if (i10 == 2) {
                textView = q1Var.f20091o;
            } else if (i10 == 3) {
                textView = q1Var.f20093q;
            } else if (i10 == 4) {
                q1Var.f20084h.setSelected(true);
                float value = bettingButton.getValue();
                Float o10 = p.o(q1Var.f20084h.getText().toString());
                if (o10 != null) {
                    f10 = o10.floatValue();
                } else {
                    f10 = 0.0f;
                }
                if (f10 == value) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (!z10) {
                    q1Var.f20084h.setText(z1().format(Float.valueOf(value)), TextView.BufferType.EDITABLE);
                }
                textView = q1Var.f20089m;
            } else if (i10 == 5) {
                q1Var.f20085i.setSelected(true);
                int value2 = (int) bettingButton.getValue();
                Integer q10 = q.q(q1Var.f20085i.getText().toString());
                if (q10 != null) {
                    i11 = q10.intValue();
                } else {
                    i11 = 0;
                }
                if (i11 != value2) {
                    q1Var.f20085i.setText(String.valueOf(value2), TextView.BufferType.EDITABLE);
                }
                textView = q1Var.f20094r;
            } else {
                throw new r();
            }
            if (textView != null) {
                T1("@pkr-button-option-selected-text-style", textView);
            }
        }
    }

    private final void s1(TextView... textViewArr) {
        for (TextView selected : textViewArr) {
            selected.setSelected(false);
        }
    }

    private final void t1() {
        q1 q1Var = this.Z;
        if (q1Var != null) {
            i2.l(q1Var.f20085i);
            q1Var.f20085i.clearFocus();
            q1Var.f20084h.clearFocus();
        }
    }

    private final View u1() {
        ImageView imageView = new ImageView(getContext());
        imageView.setImageResource(k1.ic_reset_settings);
        imageView.setOnClickListener(new da(this));
        return imageView;
    }

    /* access modifiers changed from: private */
    public static final void v1(qa qaVar, View view) {
        o7 o7Var = new o7();
        o7.b bVar = new o7.b();
        bVar.setTitle(z2.r("TXTMOB_Reset_Defaults", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
        bVar.l(z2.r("TXTMOB_This_resets_the_betting_option_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
        bVar.setButtons(r.m(new MessageBoxFragment.AlertScreenButton(z2.f31909a.b(), mpsrvConstants.PYRBEButtonNameCancel, new fa()), new MessageBoxFragment.AlertScreenButton(z2.r("TXTCLI_Reset", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), "reset", new ga(qaVar))));
        bVar.p("@betting-button-reset-confirmation-style");
        bVar.k(true);
        bVar.q(true);
        bVar.setAutoDismissOnLogout(true);
        bVar.setScreenName("sn.prompt-reset-betting-buttons");
        Navigator.PresentationRequest presentationRequest = new Navigator.PresentationRequest(ScreenType.DIALOG, o7.X0(o7Var, bVar, (String) null, 2, (Object) null), Navigator.AnimationType.FADE_IN_OUT, (Navigator.OnCompletedListener) null, (Class) null, (Object) null, 32, (DefaultConstructorMarker) null);
        presentationRequest.setParentFragment(qaVar);
        g3.w(presentationRequest);
    }

    /* access modifiers changed from: private */
    public static final void w1() {
    }

    /* access modifiers changed from: private */
    public static final void x1(qa qaVar) {
        q1 q1Var = qaVar.Z;
        if (q1Var != null) {
            qaVar.t1();
            q1Var.f20085i.getText().clear();
            q1Var.f20084h.getText().clear();
            q1Var.f20095s.setVisibility(8);
            q1Var.f20090n.setVisibility(8);
        }
        Settings.resetBettingButtons();
    }

    public final boolean A1() {
        return this.f24368g0;
    }

    @NotNull
    public final PKRBettingButtonPosition B1() {
        return this.f24369h0;
    }

    public final TextView C1() {
        switch (b.f24371a[this.f24369h0.ordinal()]) {
            case 1:
            case 5:
                q1 q1Var = this.Z;
                if (q1Var != null) {
                    return q1Var.f20080d;
                }
                return null;
            case 2:
            case 6:
                q1 q1Var2 = this.Z;
                if (q1Var2 != null) {
                    return q1Var2.f20081e;
                }
                return null;
            case 3:
            case 7:
                q1 q1Var3 = this.Z;
                if (q1Var3 != null) {
                    return q1Var3.f20082f;
                }
                return null;
            case 4:
            case 8:
                q1 q1Var4 = this.Z;
                if (q1Var4 != null) {
                    return q1Var4.f20083g;
                }
                return null;
            default:
                throw new r();
        }
    }

    public final void U1(boolean z10) {
        PKRBettingButtonPosition pKRBettingButtonPosition;
        if (this.f24368g0 != z10) {
            this.f24368g0 = z10;
            q1 q1Var = this.Z;
            if (q1Var != null) {
                q1Var.f20088l.setSelected(z10);
                q1Var.f20087k.setSelected(!z10);
                V1();
                switch (b.f24371a[this.f24369h0.ordinal()]) {
                    case 1:
                        pKRBettingButtonPosition = PKRBettingButtonPosition.PKRBBP_Postflop_First;
                        break;
                    case 2:
                        pKRBettingButtonPosition = PKRBettingButtonPosition.PKRBBP_Postflop_Second;
                        break;
                    case 3:
                        pKRBettingButtonPosition = PKRBettingButtonPosition.PKRBBP_Postflop_Third;
                        break;
                    case 4:
                        pKRBettingButtonPosition = PKRBettingButtonPosition.PKRBBP_Postflop_Fourth;
                        break;
                    case 5:
                        pKRBettingButtonPosition = PKRBettingButtonPosition.PKRBBP_Preflop_First;
                        break;
                    case 6:
                        pKRBettingButtonPosition = PKRBettingButtonPosition.PKRBBP_Preflop_Second;
                        break;
                    case 7:
                        pKRBettingButtonPosition = PKRBettingButtonPosition.PKRBBP_Preflop_Third;
                        break;
                    case 8:
                        pKRBettingButtonPosition = PKRBettingButtonPosition.PKRBBP_Preflop_Fourth;
                        break;
                    default:
                        throw new r();
                }
                W1(pKRBettingButtonPosition);
            }
        }
    }

    public List<View> getLeftButtons() {
        return null;
    }

    @NotNull
    public List<View> getRightButtons() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(u1());
        return arrayList;
    }

    @NotNull
    public String getTitleText() {
        return z2.r("TXTMOB_Preset_betting_amounts", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
    }

    @NotNull
    public String i0() {
        return "sn.settings-betting-buttons";
    }

    @NotNull
    public View onCreateView(@NotNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        q1 c10 = q1.c(layoutInflater, viewGroup, false);
        this.Z = c10;
        return c10.b();
    }

    public void onDestroyView() {
        MfPokerSettingsDelegate mfPokerSettingsDelegate = this.f24366a0;
        if (mfPokerSettingsDelegate != null) {
            mfPokerSettingsDelegate.b();
        }
        this.f24366a0 = null;
        this.Z = null;
        super.onDestroyView();
    }

    public void onViewCreated(@NotNull View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        com.pokerstars.casinog.views.d.K(view, y7.f("pkr-betting-buttons-style"));
        q1 q1Var = this.Z;
        if (q1Var != null) {
            q1Var.f20088l.setSelected(this.f24368g0);
            q1Var.f20087k.setSelected(!this.f24368g0);
            q1Var.f20088l.setOnClickListener(new aa(this));
            q1Var.f20087k.setOnClickListener(new ja(this));
            q1Var.f20080d.setSelected(true);
            V1();
            q1Var.f20080d.setOnClickListener(new ka(this, q1Var));
            q1Var.f20081e.setOnClickListener(new la(this, q1Var));
            q1Var.f20082f.setOnClickListener(new ma(this, q1Var));
            q1Var.f20083g.setOnClickListener(new na(this, q1Var));
            q1Var.f20092p.setOnClickListener(this.f24370i0);
            TextView textView = q1Var.f20092p;
            z2 z2Var = z2.f31909a;
            textView.setText(z2Var.i());
            q1Var.f20091o.setOnClickListener(this.f24370i0);
            q1Var.f20091o.setText(z2Var.g());
            q1Var.f20093q.setOnClickListener(this.f24370i0);
            q1Var.f20093q.setText(z2.r("TXTCLI_Pot", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
            q1Var.f20094r.setOnClickListener(new oa(q1Var));
            q1Var.f20094r.setText(z2.r("TXTCLI_NN_of_Pot", "", (String) null, (String) null, (String) null, (String) null, 60, (Object) null));
            q1Var.f20085i.setOnFocusChangeListener(new pa(this, q1Var));
            q1Var.f20085i.addTextChangedListener(new e(q1Var, this));
            q1Var.f20085i.setOnEditorActionListener(new ba(q1Var, this));
            q1Var.f20089m.setOnClickListener(new ca(q1Var));
            q1Var.f20089m.setText(z2.r("TXTCLI_Big_Blinds", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
            q1Var.f20084h.setOnFocusChangeListener(new ha(this, q1Var));
            q1Var.f20084h.addTextChangedListener(new d(q1Var, this));
            q1Var.f20084h.setOnEditorActionListener(new ia(q1Var, this));
        }
        W1(this.f24369h0);
        this.f24366a0 = new f(this);
    }

    public final q1 y1() {
        return this.Z;
    }

    /* access modifiers changed from: protected */
    public t6 z0() {
        return null;
    }

    @NotNull
    public final DecimalFormat z1() {
        return (DecimalFormat) this.f24367f0.getValue();
    }
}
