package cf;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.text.Editable;
import android.text.InputFilter;
import android.text.SpannableString;
import android.text.style.StyleSpan;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.s;
import be.l;
import com.google.android.gms.auth.api.phone.SmsRetriever;
import com.google.android.gms.common.api.Status;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.google.gson.JsonObject;
import com.google.i18n.phonenumbers.PhoneNumberUtil;
import com.google.i18n.phonenumbers.Phonenumber;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.a1;
import com.pokerstars.mf.g3;
import com.pokerstars.mf.j4;
import com.pokerstars.mf.y7;
import com.pokerstars.mf.z2;
import com.pokerstars.mpbba.api.Navigator;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import com.pokerstars.mpsrv.Authentication;
import com.pokerstars.mpsrv.Error;
import com.pokerstars.mpsrv.PYRErrCodes;
import com.pokerstars.mpsrv.PYRUserFlags;
import com.pokerstars.mpsrv.UserInfo;
import ge.m;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import ld.m1;
import le.j0;
import le.l0;
import org.jetbrains.annotations.NotNull;
import we.i2;
import we.p1;
import we.w1;
import wf.h0;
import wf.n0;
import wf.r0;

public final class v7 extends i0 {
    private CountDownTimer A;

    /* renamed from: l  reason: collision with root package name */
    private final ConstraintLayout f30131l;

    /* renamed from: m  reason: collision with root package name */
    private final LinearLayoutCompat f30132m;

    /* renamed from: n  reason: collision with root package name */
    private final TextView f30133n;

    /* renamed from: o  reason: collision with root package name */
    private final TextInputLayout f30134o;

    /* renamed from: p  reason: collision with root package name */
    private final TextInputEditText f30135p;
    @NotNull

    /* renamed from: q  reason: collision with root package name */
    private final r0 f30136q;

    /* renamed from: r  reason: collision with root package name */
    private final TextInputLayout f30137r;

    /* renamed from: s  reason: collision with root package name */
    private final TextInputEditText f30138s;
    @NotNull

    /* renamed from: t  reason: collision with root package name */
    private final r0 f30139t;

    /* renamed from: u  reason: collision with root package name */
    private final TextView f30140u;
    @NotNull

    /* renamed from: v  reason: collision with root package name */
    private final String f30141v = z2.r("TXTMOB_Resend_code_in_N0", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: w  reason: collision with root package name */
    public final String f30142w = z2.r("TXTMOB_Resend_sms_failedX_Please_try__ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: x  reason: collision with root package name */
    public final c f30143x = new c(this);
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: y  reason: collision with root package name */
    public a f30144y = a.NO_PHONE_NUMBER;

    /* renamed from: z  reason: collision with root package name */
    private Authentication.Listener f30145z;

    private enum a {
        NO_PHONE_NUMBER,
        CODE_SUBMISSION,
        WAITING_FOR_CONFIRMATION,
        FINISHED
    }

    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f30146a;

        /* JADX WARNING: Can't wrap try/catch for region: R(11:0|1|2|3|4|5|6|7|8|9|11) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0022 */
        static {
            /*
                cf.v7$a[] r0 = cf.v7.a.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                cf.v7$a r1 = cf.v7.a.NO_PHONE_NUMBER     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                cf.v7$a r1 = cf.v7.a.CODE_SUBMISSION     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                cf.v7$a r1 = cf.v7.a.WAITING_FOR_CONFIRMATION     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                cf.v7$a r1 = cf.v7.a.FINISHED     // Catch:{ NoSuchFieldError -> 0x002b }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x002b }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x002b }
            L_0x002b:
                f30146a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: cf.v7.b.<clinit>():void");
        }
    }

    public static final class c extends BroadcastReceiver {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ v7 f30147a;

        c(v7 v7Var) {
            this.f30147a = v7Var;
        }

        public void onReceive(@NotNull Context context, @NotNull Intent intent) {
            this.f30147a.y0(intent);
        }
    }

    public static final class d implements a1 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ View f30148a;

        public static final class a implements Navigator.OnCompletedListener {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ View f30149a;

            a(View view) {
                this.f30149a = view;
            }

            public void onCompleted(@NotNull Navigator.ActionResult actionResult) {
                this.f30149a.setEnabled(true);
            }
        }

        d(View view) {
            this.f30148a = view;
        }

        public void a(Object obj, Object obj2, Error error) {
            g3.F(l.f20647h0.a(), Navigator.AnimationType.DEFAULT, new a(this.f30148a));
        }
    }

    public static final class e extends ue.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ v7 f30150a;

        e(v7 v7Var) {
            this.f30150a = v7Var;
        }

        public void a(@NotNull String str) {
            TextInputLayout q02 = this.f30150a.q0();
            if (q02 != null) {
                this.f30150a.R(q02, z2.r("TXTCLI_Phone_Number", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), true);
            }
            this.f30150a.B0();
            j0 t22 = MfRAMService.R1().t2();
            if (t22 != null) {
                this.f30150a.H0(str, t22);
            }
        }
    }

    public static final class f extends ue.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ v7 f30151a;

        f(v7 v7Var) {
            this.f30151a = v7Var;
        }

        public void a(@NotNull String str) {
            TextInputLayout r02 = this.f30151a.r0();
            if (r02 != null) {
                this.f30151a.R(r02, z2.r("TXTWCL_Enter_code", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), true);
            }
            l0 w10 = this.f30151a.w();
            if (w10 != null) {
                w10.R0(q.s(str));
            }
        }
    }

    public static final class g extends Authentication.Listener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ v7 f30152a;

        g(v7 v7Var) {
            this.f30152a = v7Var;
        }

        private final void a() {
            this.f30152a.n0();
            m z10 = this.f30152a.z();
            if (z10 != null) {
                z10.i(false);
            }
        }

        public void onResendMobileValidationCode(long j10) {
            super.onResendMobileValidationCode(j10);
            this.f30152a.f30144y = a.CODE_SUBMISSION;
            this.f30152a.F0();
            a();
        }

        public void onResendMobileValidationCodeError(@NotNull Error error) {
            super.onResendMobileValidationCodeError(error);
            this.f30152a.f30144y = a.CODE_SUBMISSION;
            we.h.j(this.f30152a.f30142w, (Fragment) null, true, (Runnable) null, (List) null, 0, (String) null, 120, (Object) null);
            a();
        }

        public void onUpdateUserData(long j10) {
            a aVar;
            super.onUpdateUserData(j10);
            v7 v7Var = this.f30152a;
            if (j4.f31247a.Z()) {
                aVar = a.CODE_SUBMISSION;
            } else {
                aVar = a.FINISHED;
            }
            v7Var.f30144y = aVar;
            if (this.f30152a.f30144y == a.CODE_SUBMISSION) {
                this.f30152a.F0();
            } else {
                m z10 = this.f30152a.z();
                if (z10 != null) {
                    z10.d();
                }
            }
            a();
        }

        public void onUpdateUserDataError(@NotNull Error error) {
            super.onUpdateUserDataError(error);
            this.f30152a.f30144y = a.NO_PHONE_NUMBER;
            TextInputLayout q02 = this.f30152a.q0();
            if (q02 != null) {
                this.f30152a.R(q02, z2.r("TXTWCL_Invalid_phone_number", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), false);
            }
            if (error.getCode() == PYRErrCodes.PYRERR_UserMobileAlreadyExists.swigValue()) {
                we.h.j(error.getMessage(), (Fragment) null, true, (Runnable) null, (List) null, 0, (String) null, 120, (Object) null);
            }
            a();
        }

        public void onValidateMobilePhone(long j10) {
            super.onValidateMobilePhone(j10);
            this.f30152a.f30144y = a.FINISHED;
            TextInputLayout r02 = this.f30152a.r0();
            if (r02 != null) {
                r02.setEnabled(false);
            }
            this.f30152a.u0();
            m z10 = this.f30152a.z();
            if (z10 != null) {
                z10.d();
            }
            this.f30152a.G0();
            a();
        }

        public void onValidateMobilePhoneError(@NotNull Error error) {
            super.onValidateMobilePhoneError(error);
            this.f30152a.f30144y = a.CODE_SUBMISSION;
            TextInputLayout r02 = this.f30152a.r0();
            if (r02 != null) {
                this.f30152a.R(r02, z2.r("TXTWCL_Code_is_invalid", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), false);
            }
            this.f30152a.G0();
            a();
        }
    }

    static final class h extends t implements Function1<Void, Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ v7 f30153l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        h(v7 v7Var) {
            super(1);
            this.f30153l = v7Var;
        }

        public final void a(Void voidR) {
            s activity;
            s activity2;
            IntentFilter intentFilter = new IntentFilter(SmsRetriever.SMS_RETRIEVED_ACTION);
            if (Build.VERSION.SDK_INT >= 33) {
                Fragment u10 = this.f30153l.u();
                if (u10 != null && (activity2 = u10.getActivity()) != null) {
                    activity2.registerReceiver(this.f30153l.f30143x, intentFilter, 2);
                    return;
                }
                return;
            }
            Fragment u11 = this.f30153l.u();
            if (u11 != null && (activity = u11.getActivity()) != null) {
                activity.registerReceiver(this.f30153l.f30143x, intentFilter);
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((Void) obj);
            return Unit.f39065a;
        }
    }

    public static final class i extends CountDownTimer {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ v7 f30154a;

        public static final class a implements a1 {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ v7 f30155a;

            a(v7 v7Var) {
                this.f30155a = v7Var;
            }

            public void a(Object obj, Object obj2, Error error) {
                TextInputEditText p02 = this.f30155a.p0();
                if (p02 != null) {
                    p02.setText("");
                }
                m z10 = this.f30155a.z();
                if (z10 != null) {
                    z10.i(true);
                }
                this.f30155a.f30144y = a.WAITING_FOR_CONFIRMATION;
                this.f30155a.m0();
                Authentication.resendMobileValidationCode(true);
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        i(v7 v7Var, long j10) {
            super(j10, 1000);
            this.f30154a = v7Var;
        }

        private final void b() {
            TextView s02 = this.f30154a.s0();
            if (s02 != null) {
                v7 v7Var = this.f30154a;
                com.pokerstars.casinog.views.d.h(s02, y7.f("@r2d-sms-validation-widget-resend-link-style"));
                s02.setText(z2.r("TXTCLI_Resend_Code", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
                s02.setOnClickListener(new w7(s02, v7Var));
            }
        }

        /* access modifiers changed from: private */
        public static final void c(TextView textView, v7 v7Var, View view) {
            we.i.f28681a.d(textView, new a(v7Var));
        }

        public void onFinish() {
            b();
        }

        public void onTick(long j10) {
            if (j10 > 1000) {
                TextView s02 = this.f30154a.s0();
                if (s02 != null) {
                    s02.setText(this.f30154a.o0(j10), TextView.BufferType.SPANNABLE);
                    return;
                }
                return;
            }
            b();
        }
    }

    public v7(@NotNull View view, String str, @NotNull Fragment fragment) {
        super(view, str, fragment);
        this.f30131l = (ConstraintLayout) view.findViewById(m1.clPhoneView);
        this.f30132m = (LinearLayoutCompat) view.findViewById(m1.llContainer);
        this.f30133n = (TextView) view.findViewById(m1.tvPhoneCode);
        this.f30134o = (TextInputLayout) view.findViewById(m1.tilMobileNumber);
        TextInputEditText textInputEditText = (TextInputEditText) view.findViewById(m1.etMobileNumber);
        this.f30135p = textInputEditText;
        this.f30136q = new r0(textInputEditText);
        this.f30137r = (TextInputLayout) view.findViewById(m1.tilValidationCode);
        TextInputEditText textInputEditText2 = (TextInputEditText) view.findViewById(m1.etValidationCode);
        this.f30138s = textInputEditText2;
        this.f30139t = new r0(textInputEditText2);
        this.f30140u = (TextView) view.findViewById(m1.tvResendValidationCode);
    }

    /* access modifiers changed from: private */
    public static final void A0(Function1 function1, Object obj) {
        function1.invoke(obj);
    }

    /* access modifiers changed from: private */
    public final void B0() {
        this.f30144y = a.NO_PHONE_NUMBER;
        TextInputLayout textInputLayout = this.f30137r;
        if (textInputLayout != null) {
            textInputLayout.setEnabled(true);
        }
        TextInputEditText textInputEditText = this.f30138s;
        if (textInputEditText != null) {
            textInputEditText.setText("");
        }
        v0();
    }

    private final void C0() {
        m z10 = z();
        if (z10 != null) {
            z10.i(true);
        }
        m0();
        Authentication.updateUserData(n0.f40665a.k(w()));
    }

    private final void D0() {
        long j10;
        Long K;
        m z10 = z();
        if (z10 != null) {
            z10.i(true);
        }
        m0();
        l0 w10 = w();
        if (w10 == null || (K = w10.K()) == null) {
            j10 = 0;
        } else {
            j10 = K.longValue();
        }
        Authentication.validateMobilePhone(j10);
    }

    private final void E0() {
        CountDownTimer countDownTimer = this.A;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        this.A = new i(this, j4.f31247a.A()).start();
        TextView textView = this.f30140u;
        if (textView != null) {
            we.i.f28681a.b(textView);
            com.pokerstars.casinog.views.d.h(textView, y7.f("@r2d-sms-validation-widget-resend-text-style"));
            textView.setOnClickListener((View.OnClickListener) null);
        }
    }

    /* access modifiers changed from: private */
    public final void F0() {
        we.i.f28681a.b(this.f30137r);
        E0();
        TextInputEditText textInputEditText = this.f30138s;
        if (textInputEditText != null) {
            textInputEditText.requestFocus();
        }
        z0();
        m z10 = z();
        if (z10 != null) {
            z10.j();
        }
    }

    /* access modifiers changed from: private */
    public final void G0() {
        s activity;
        try {
            Fragment u10 = u();
            if (u10 != null && (activity = u10.getActivity()) != null) {
                activity.unregisterReceiver(this.f30143x);
            }
        } catch (Exception unused) {
        }
    }

    /* access modifiers changed from: private */
    public final void H0(String str, j0 j0Var) {
        String str2;
        String str3;
        String q12;
        String a12;
        try {
            PhoneNumberUtil instance = PhoneNumberUtil.getInstance();
            StringBuilder sb2 = new StringBuilder();
            int length = str.length();
            for (int i10 = 0; i10 < length; i10++) {
                char charAt = str.charAt(i10);
                if (Character.isDigit(charAt)) {
                    sb2.append(charAt);
                }
            }
            String format = instance.format(instance.parse(sb2.toString(), j0Var.c()), PhoneNumberUtil.PhoneNumberFormat.INTERNATIONAL);
            if (format == null || (a12 = s.a1(format, j0Var.d(), (String) null, 2, (Object) null)) == null || (str2 = s.p1(a12).toString()) == null) {
                str2 = "";
            }
            String c10 = j0Var.c();
            h0 h0Var = h0.f40645a;
            if (Intrinsics.a(c10, h0Var.f()) && s.W(str2, h0Var.e(), false, 2, (Object) null) && s.a1(str2, h0Var.e(), (String) null, 2, (Object) null).length() == 3) {
                str2 = s.a1(str2, h0Var.e(), (String) null, 2, (Object) null);
            }
            TextInputEditText textInputEditText = this.f30135p;
            if (textInputEditText != null && !Intrinsics.a(String.valueOf(textInputEditText.getText()), str2)) {
                textInputEditText.setText(str2);
                textInputEditText.setSelection(str2.length());
            }
            l0 w10 = w();
            if (w10 != null) {
                if (format == null || (q12 = s.q1(format, '+')) == null) {
                    str3 = null;
                } else {
                    StringBuilder sb3 = new StringBuilder();
                    int length2 = q12.length();
                    for (int i11 = 0; i11 < length2; i11++) {
                        char charAt2 = q12.charAt(i11);
                        if (Character.isDigit(charAt2)) {
                            sb3.append(charAt2);
                        }
                    }
                    str3 = sb3.toString();
                }
                w10.Q0(str3);
            }
        } catch (Exception unused) {
            l0 w11 = w();
            if (w11 != null) {
                w11.Q0((String) null);
            }
        }
    }

    private final void I0() {
        CharSequence charSequence;
        j0 j0Var;
        MfRAMService R1 = MfRAMService.R1();
        if (R1.t2() == null) {
            h0 h0Var = h0.f40645a;
            Phonenumber.PhoneNumber i10 = h0Var.i(p1.C(t0()));
            if (i10 != null) {
                j0Var = h0Var.c(i10);
            } else {
                j0Var = h0Var.d(R1.G2());
            }
            R1.x6(j0Var);
        }
        j0 t22 = R1.t2();
        if (t22 != null) {
            String L = r.L(t22.d(), "+", "", false, 4, (Object) null);
            TextView textView = this.f30133n;
            if (textView != null) {
                charSequence = textView.getText();
            } else {
                charSequence = null;
            }
            if (!Intrinsics.a(L, charSequence)) {
                B0();
                TextView textView2 = this.f30133n;
                if (textView2 != null) {
                    textView2.setText(L);
                }
                TextInputEditText textInputEditText = this.f30135p;
                if (textInputEditText != null) {
                    textInputEditText.setText("");
                }
                TextInputEditText textInputEditText2 = this.f30135p;
                if (textInputEditText2 != null) {
                    textInputEditText2.requestFocus();
                }
            }
        }
    }

    private final boolean J0() {
        Editable editable;
        String str;
        TextInputEditText textInputEditText = this.f30135p;
        String str2 = null;
        if (textInputEditText != null) {
            editable = textInputEditText.getText();
        } else {
            editable = null;
        }
        if (!p1.u(String.valueOf(editable))) {
            TextInputLayout textInputLayout = this.f30134o;
            if (textInputLayout != null) {
                R(textInputLayout, z2.r("TXTMOB_Field_cannot_be_empty", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), false);
            }
            return false;
        }
        j0 t22 = MfRAMService.R1().t2();
        if (t22 == null || (str = t22.c()) == null) {
            str = MfRAMService.R1().G2();
        }
        PhoneNumberUtil instance = PhoneNumberUtil.getInstance();
        try {
            l0 w10 = w();
            if (w10 != null) {
                str2 = w10.J();
            }
            if (instance.isValidNumberForRegion(instance.parse(p1.C(str2), str), str)) {
                return true;
            }
            TextInputLayout textInputLayout2 = this.f30134o;
            if (textInputLayout2 != null) {
                R(textInputLayout2, z2.r("TXTWCL_Invalid_phone_number", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), false);
            }
            return false;
        } catch (Exception unused) {
            TextInputLayout textInputLayout3 = this.f30134o;
            if (textInputLayout3 != null) {
                R(textInputLayout3, z2.r("TXTWCL_Invalid_phone_number", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), false);
            }
            return false;
        }
    }

    private final boolean K0() {
        Long l10;
        String str;
        l0 w10 = w();
        Editable editable = null;
        if (w10 != null) {
            l10 = w10.K();
        } else {
            l10 = null;
        }
        boolean z10 = true;
        if (l10 != null) {
            return true;
        }
        TextInputEditText textInputEditText = this.f30138s;
        if (textInputEditText != null) {
            editable = textInputEditText.getText();
        }
        if (editable != null && !r.E(editable)) {
            z10 = false;
        }
        TextInputLayout textInputLayout = this.f30137r;
        if (textInputLayout != null) {
            if (z10) {
                str = "TXTMOB_Field_cannot_be_empty";
            } else {
                str = "TXTWCL_Code_is_invalid";
            }
            R(textInputLayout, z2.r(str, (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), false);
        }
        return false;
    }

    /* access modifiers changed from: private */
    public static final void k0(View view) {
        view.setEnabled(false);
        we.i.f28681a.d(view, new d(view));
    }

    /* access modifiers changed from: private */
    public static final void l0(TextInputEditText textInputEditText, View view, boolean z10) {
        if (z10) {
            textInputEditText.setHint(z2.r("TXTCLI_Phone_Number", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
            i2.f28687a.t(view);
            return;
        }
        textInputEditText.setHint("");
    }

    /* access modifiers changed from: private */
    public final void m0() {
        this.f30145z = new g(this);
    }

    /* access modifiers changed from: private */
    public final void n0() {
        Authentication.Listener listener = this.f30145z;
        if (listener != null) {
            listener.delete();
        }
        this.f30145z = null;
    }

    /* access modifiers changed from: private */
    public final SpannableString o0(long j10) {
        String r10 = w1.f28803a.r(j10);
        String str = this.f30141v + StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX + r10;
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new StyleSpan(1), s.l0(str, r10, 0, false, 6, (Object) null), str.length(), 33);
        return spannableString;
    }

    private final String t0() {
        UserInfo F2 = MfRAMService.R1().F2();
        if (F2 != null) {
            return F2.getMobilePhone();
        }
        return null;
    }

    /* access modifiers changed from: private */
    public final void u0() {
        we.i.f28681a.c(this.f30140u);
        CountDownTimer countDownTimer = this.A;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        this.A = null;
    }

    private final void v0() {
        we.i.f28681a.c(this.f30137r);
        u0();
        TextInputEditText textInputEditText = this.f30138s;
        if (textInputEditText != null) {
            textInputEditText.setText("");
        }
        m z10 = z();
        if (z10 != null) {
            z10.j();
        }
    }

    private final boolean w0() {
        UserInfo F2 = MfRAMService.R1().F2();
        if (F2 != null) {
            return F2.hasUserFlag(PYRUserFlags.PYRFLG_LicenseMobileVerified);
        }
        return false;
    }

    private final void x0() {
        j0 c10;
        h0 h0Var = h0.f40645a;
        Phonenumber.PhoneNumber i10 = h0Var.i(p1.C(t0()));
        if (i10 != null && (c10 = h0Var.c(i10)) != null) {
            H0(String.valueOf(i10.getNationalNumber()), c10);
        }
    }

    /* access modifiers changed from: private */
    public final void y0(Intent intent) {
        Object obj;
        Intent intent2;
        m z10;
        if (Intrinsics.a(SmsRetriever.SMS_RETRIEVED_ACTION, intent.getAction())) {
            Bundle extras = intent.getExtras();
            if (extras != null) {
                obj = extras.get("com.google.android.gms.auth.api.phone.EXTRA_STATUS");
            } else {
                obj = null;
            }
            if (((Status) obj).getStatusCode() == 0 && (intent2 = (Intent) extras.getParcelable(SmsRetriever.EXTRA_CONSENT_INTENT)) != null && (z10 = z()) != null) {
                z10.h(intent2);
            }
        }
    }

    private final void z0() {
        Context context;
        Fragment u10 = u();
        if (u10 != null && (context = u10.getContext()) != null) {
            SmsRetriever.getClient(context).startSmsUserConsent((String) null).addOnSuccessListener(new u7(new h(this)));
        }
    }

    public void H(@NotNull androidx.activity.result.a aVar) {
        String str;
        if (-1 == aVar.b()) {
            Intent a10 = aVar.a();
            if (a10 != null) {
                str = a10.getStringExtra(SmsRetriever.EXTRA_SMS_MESSAGE);
            } else {
                str = null;
            }
            String b10 = h0.f40645a.b(str);
            if (b10 != null) {
                TextInputEditText textInputEditText = this.f30138s;
                if (textInputEditText != null) {
                    textInputEditText.setText(b10);
                }
                T();
            }
        }
    }

    public boolean I() {
        a aVar = this.f30144y;
        if (aVar == a.NO_PHONE_NUMBER) {
            TextInputEditText textInputEditText = this.f30135p;
            if (textInputEditText != null) {
                textInputEditText.requestFocus();
            }
            i2.f28687a.t(this.f30135p);
            return true;
        } else if (aVar != a.CODE_SUBMISSION) {
            return super.I();
        } else {
            TextInputEditText textInputEditText2 = this.f30138s;
            if (textInputEditText2 != null) {
                textInputEditText2.requestFocus();
            }
            i2.f28687a.t(this.f30138s);
            return true;
        }
    }

    @NotNull
    public List<r0> O() {
        boolean z10 = true;
        List<r0> p10 = r.p(this.f30136q);
        TextInputLayout textInputLayout = this.f30137r;
        if (textInputLayout == null || textInputLayout.getVisibility() != 0) {
            z10 = false;
        }
        if (z10) {
            p10.add(this.f30139t);
        }
        return p10;
    }

    public boolean T() {
        m z10;
        int i10 = b.f30146a[this.f30144y.ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 4 || (z10 = z()) == null) {
                    return false;
                }
                z10.d();
                return false;
            } else if (!K0()) {
                return false;
            } else {
                this.f30144y = a.WAITING_FOR_CONFIRMATION;
                D0();
                return false;
            }
        } else if (!J0()) {
            return false;
        } else {
            this.f30144y = a.WAITING_FOR_CONFIRMATION;
            C0();
            return false;
        }
    }

    public void m(@NotNull JsonObject jsonObject, int i10) {
        a aVar;
        super.m(jsonObject, i10);
        x0();
        if (w0()) {
            aVar = a.FINISHED;
        } else {
            aVar = a.NO_PHONE_NUMBER;
        }
        this.f30144y = aVar;
        LinearLayoutCompat linearLayoutCompat = this.f30132m;
        if (linearLayoutCompat != null) {
            linearLayoutCompat.setOnClickListener(new s7());
        }
        TextInputEditText textInputEditText = this.f30135p;
        if (textInputEditText != null) {
            textInputEditText.setFilters((InputFilter[]) new InputFilter.LengthFilter[]{new InputFilter.LengthFilter(j4.f31247a.x())});
            textInputEditText.addTextChangedListener(new e(this));
            textInputEditText.setOnFocusChangeListener(new t7(textInputEditText));
        }
        I0();
        TextInputEditText textInputEditText2 = this.f30138s;
        if (textInputEditText2 != null) {
            textInputEditText2.addTextChangedListener(new f(this));
        }
        TextView textView = this.f30140u;
        if (textView != null) {
            textView.setText("");
            textView.setVisibility(8);
        }
    }

    public final TextInputEditText p0() {
        return this.f30138s;
    }

    @NotNull
    public String q() {
        return "sn.r2d.sms";
    }

    public final TextInputLayout q0() {
        return this.f30134o;
    }

    public final TextInputLayout r0() {
        return this.f30137r;
    }

    public void s(boolean z10) {
        if (z10) {
            sd.a.h(q());
            sd.c.f28159a.C(q());
            I0();
        }
    }

    public final TextView s0() {
        return this.f30140u;
    }

    public void t() {
        super.t();
        n0();
        G0();
        CountDownTimer countDownTimer = this.A;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        this.A = null;
    }
}
