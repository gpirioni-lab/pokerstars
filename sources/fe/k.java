package fe;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import com.pokerstars.casinog.views.PinView;
import com.pokerstars.mpsrv.AcceptanceStatus;
import com.pokerstars.mpsrv.Authentication;
import com.pokerstars.mpsrv.Configuration;
import fe.b;
import fe.i;
import ld.m1;
import ld.o1;
import org.jetbrains.annotations.NotNull;
import we.j;

public final class k extends b {

    /* renamed from: g  reason: collision with root package name */
    private PinView f25366g;

    /* renamed from: h  reason: collision with root package name */
    private Button f25367h;

    public k() {
        super("pin-change-set-new-pin-style");
    }

    /* access modifiers changed from: private */
    public static final void A(k kVar, View view) {
        kVar.C();
    }

    private final void z() {
        Button button = this.f25367h;
        if (button != null) {
            button.setOnClickListener(new j(this));
        }
    }

    public final void B() {
        PinView pinView = this.f25366g;
        if (pinView != null) {
            pinView.setupViews(6);
            pinView.setListener(new b.a.C0366b(this.f25367h));
        }
    }

    public void C() {
        String str;
        i.b bVar = i.f25346j0;
        j.d(bVar.b(), "Missing PIN Something went very wrong");
        String b10 = bVar.b();
        if (b10 != null) {
            PinView pinView = this.f25366g;
            if (pinView == null || (str = pinView.getPin()) == null) {
                str = "";
            }
            AcceptanceStatus checkPinStrength = Authentication.checkPinStrength(str, Configuration.generateNewRequestId());
            boolean accepted = checkPinStrength.getAccepted();
            i h10 = h();
            if (h10 == null) {
                return;
            }
            if (accepted) {
                h10.k1(b10, str);
            } else {
                h10.w1(checkPinStrength);
            }
        }
    }

    public View m(@NotNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(o1.fragment_set_new_pin, viewGroup, false);
    }

    public void n() {
        this.f25366g = null;
        this.f25367h = null;
    }

    public void x(@NotNull View view) {
        this.f25366g = (PinView) view.findViewById(m1.stars_pin_digits_layout);
        this.f25367h = (Button) view.findViewById(m1.submit_button);
        View findViewById = view.findViewById(m1.current_password_layout);
        if (findViewById != null) {
            findViewById.setVisibility(8);
        }
        B();
        z();
        PinView pinView = this.f25366g;
        if (pinView != null) {
            PinView.u(pinView, 0, 1, (Object) null);
        }
    }
}
