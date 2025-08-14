package fe;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import com.pokerstars.casinog.views.PinView;
import com.pokerstars.mpsrv.Authentication;
import com.pokerstars.mpsrv.Configuration;
import com.pokerstars.mpsrv.PYRPinAction;
import com.pokerstars.mpsrv.PYRPinStatus;
import com.pokerstars.mpsrv.Translation;
import fe.b;
import fe.i;
import java.util.List;
import ld.f0;
import ld.m1;
import ld.o1;
import org.jetbrains.annotations.NotNull;
import we.i2;
import we.j;
import we.m0;

public class f extends b {
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final i.d f25337g;

    /* renamed from: h  reason: collision with root package name */
    private View f25338h;

    /* renamed from: i  reason: collision with root package name */
    private EditText f25339i;

    /* renamed from: j  reason: collision with root package name */
    private PinView f25340j;

    /* renamed from: k  reason: collision with root package name */
    private Button f25341k;

    /* renamed from: l  reason: collision with root package name */
    private boolean f25342l;

    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f25343a;

        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        static {
            /*
                fe.i$d[] r0 = fe.i.d.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                fe.i$d r1 = fe.i.d.CHANGE_PIN_CONFIRM     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                fe.i$d r1 = fe.i.d.CHANGE_PIN_STATE     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                f25343a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: fe.f.a.<clinit>():void");
        }
    }

    public f(@NotNull i.d dVar) {
        super("change-pin-confirm-current-info-style");
        this.f25337g = dVar;
    }

    /* access modifiers changed from: private */
    public static final void B(f fVar) {
        View view = fVar.f25338h;
        if (view != null) {
            view.requestFocus();
        }
        PinView pinView = fVar.f25340j;
        if (pinView != null) {
            pinView.r();
        }
        i2.f28687a.t(fVar.f25339i);
    }

    private final void C() {
        Button button = this.f25341k;
        if (button != null) {
            button.setOnClickListener(new e(this));
        }
    }

    /* access modifiers changed from: private */
    public static final void D(f fVar, View view) {
        fVar.H();
    }

    private final void E(TextView textView) {
        if (textView != null) {
            m0.j(m0.f28724a, textView, h(), "TXTCLI_If_you_have_forgotten_your_PIN_ELL", "pokerstars://recover_pin", (String) null, (String) null, (String) null, (String) null, 240, (Object) null);
        }
    }

    /* access modifiers changed from: private */
    public static final void G(f fVar, View view, boolean z10) {
        PinView pinView;
        if (z10 && (pinView = fVar.f25340j) != null) {
            pinView.r();
        }
    }

    public final void F() {
        PinView pinView = this.f25340j;
        if (pinView != null) {
            pinView.setupViews(6);
            pinView.setListener(new b.a.C0366b(this.f25341k));
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0015, code lost:
        if (r0 == true) goto L_0x0019;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void H() {
        /*
            r7 = this;
            com.pokerstars.casinog.views.PinView r0 = r7.f25340j
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L_0x0018
            java.lang.String r0 = r0.getPin()
            if (r0 == 0) goto L_0x0018
            int r0 = r0.length()
            if (r0 <= 0) goto L_0x0014
            r0 = 1
            goto L_0x0015
        L_0x0014:
            r0 = 0
        L_0x0015:
            if (r0 != r1) goto L_0x0018
            goto L_0x0019
        L_0x0018:
            r1 = 0
        L_0x0019:
            if (r1 == 0) goto L_0x0037
            boolean r0 = r7.f25342l
            if (r0 == 0) goto L_0x0025
            fe.b$a r0 = fe.b.f25326c
            r0.d(r7)
            goto L_0x004f
        L_0x0025:
            android.widget.EditText r0 = r7.f25339i
            if (r0 == 0) goto L_0x002e
            android.text.Editable r0 = r0.getText()
            goto L_0x002f
        L_0x002e:
            r0 = 0
        L_0x002f:
            java.lang.String r0 = java.lang.String.valueOf(r0)
            r7.q(r0)
            goto L_0x004f
        L_0x0037:
            fe.i r1 = r7.h()
            if (r1 == 0) goto L_0x004f
            java.lang.String r0 = "TXTMOB_Your_PIN_must_be_at_least_4_di_ELL"
            java.lang.String r2 = com.pokerstars.mpsrv.Translation.translate(r0)
            java.lang.String r0 = "TXTMOB_Invalid_PIN"
            java.lang.String r3 = com.pokerstars.mpsrv.Translation.translate(r0)
            r4 = 0
            r5 = 4
            r6 = 0
            fe.i.z1(r1, r2, r3, r4, r5, r6)
        L_0x004f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: fe.f.H():void");
    }

    public void g(boolean z10) {
        int i10;
        View view = this.f25338h;
        if (view != null) {
            if (z10) {
                i10 = 8;
            } else {
                i10 = 0;
            }
            view.setVisibility(i10);
        }
        this.f25342l = z10;
        if (z10) {
            PinView pinView = this.f25340j;
            if (pinView != null) {
                PinView.u(pinView, 0, 1, (Object) null);
                return;
            }
            return;
        }
        b.v(this, 0, 1, (Object) null);
    }

    /* access modifiers changed from: protected */
    public EditText i() {
        return this.f25339i;
    }

    public boolean j() {
        PinView pinView = this.f25340j;
        if (pinView != null) {
            return pinView.getPinVisible();
        }
        return false;
    }

    public View m(@NotNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        b.a.C0365a b10 = b.f25326c.b();
        if (b10 != null) {
            b10.b(this);
        }
        return layoutInflater.inflate(o1.fragment_change_pin_confirm_current_info, viewGroup, false);
    }

    public void n() {
        this.f25338h = null;
        this.f25339i = null;
        this.f25340j = null;
        this.f25341k = null;
    }

    public void p() {
        PinView pinView = this.f25340j;
        if (pinView != null) {
            PinView.u(pinView, 0, 1, (Object) null);
        }
    }

    public void q(String str) {
        i h10;
        String str2;
        boolean z10;
        String str3;
        PYRPinAction pYRPinAction;
        if (str != null && (h10 = h()) != null) {
            PinView pinView = this.f25340j;
            if (pinView == null || (str2 = pinView.getPin()) == null) {
                str2 = "";
            }
            if (str2.length() > 3) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10 || !Authentication.validateCurrentPin(str2)) {
                if (z10) {
                    str3 = "TXTCLI_The_PIN_you_have_entered_is_in_ELL";
                } else {
                    str3 = "TXTMOB_Your_PIN_must_be_at_least_4_di_ELL";
                }
                i.z1(h10, Translation.translate(str3), Translation.translate("TXTMOB_Invalid_PIN"), (List) null, 4, (Object) null);
            } else if (h10.C1(str)) {
                int i10 = a.f25343a[this.f25337g.ordinal()];
                if (i10 == 1) {
                    i.f25346j0.e(str2);
                    t(i.d.CHANGE_PIN_NEW);
                } else if (i10 != 2) {
                    String name = this.f25337g.name();
                    j.a("ChangePinConfirmCurrentInfoViewHolder.validateInput() Wrong stage " + name, new Throwable());
                } else {
                    if (Authentication.getStarsPinStatus() == PYRPinStatus.PYRPS_EnabledStarsPin) {
                        pYRPinAction = PYRPinAction.PYRPA_Disable;
                    } else {
                        pYRPinAction = PYRPinAction.PYRPA_Enable;
                    }
                    h10.l1(str2, pYRPinAction, Configuration.getPassword());
                }
            } else {
                i.z1(h10, Translation.translate("TXTWCL_Please_enter_the_correct_passw_ELL"), Translation.translate("TXTCLI_Invalid_Password"), (List) null, 4, (Object) null);
            }
        }
    }

    public void u(long j10) {
        f0.M.postDelayed(new c(this), j10);
    }

    public void w(boolean z10) {
        PinView pinView = this.f25340j;
        if (pinView != null) {
            pinView.I(z10);
        }
    }

    public void x(@NotNull View view) {
        this.f25338h = view.findViewById(m1.current_password_layout);
        this.f25339i = (EditText) view.findViewById(m1.current_password_edit_text);
        this.f25340j = (PinView) view.findViewById(m1.stars_pin_digits_layout);
        this.f25341k = (Button) view.findViewById(m1.submit_button);
        F();
        C();
        View view2 = this.f25338h;
        boolean z10 = false;
        if (view2 != null && view2.getVisibility() == 0) {
            z10 = true;
        }
        if (z10) {
            b.v(this, 0, 1, (Object) null);
        } else {
            PinView pinView = this.f25340j;
            if (pinView != null) {
                PinView.u(pinView, 0, 1, (Object) null);
            }
        }
        E((TextView) view.findViewById(m1.under_pin_layout_text));
        EditText editText = this.f25339i;
        if (editText != null) {
            editText.setOnFocusChangeListener(new d(this));
        }
    }
}
