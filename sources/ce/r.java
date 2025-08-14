package ce;

import android.app.Dialog;
import android.os.Bundle;
import android.widget.Toast;
import com.pokerstars.casinog.fragments.o7;
import com.pokerstars.mf.MfLobbyService;
import com.pokerstars.mf.z2;
import com.pokerstars.mpbba.api.components.MessageBoxFragment;
import com.pokerstars.mpsrv.Error;
import com.pokerstars.mpsrv.PYRSrvActionRequestType;
import com.pokerstars.mpsrv.Regulator;
import com.pokerstars.mpsrv.mpsrvConstants;
import ld.f0;
import org.jetbrains.annotations.NotNull;
import we.g0;

public final class r extends o7 {
    /* access modifiers changed from: private */
    public int P;
    private o7.b Q;
    private Regulator.Listener R;
    @NotNull
    private final String S = z2.r("TXTCLI_Something_went_wrongX_please_t_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);

    public static final class a extends Regulator.Listener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ r f20782a;

        a(r rVar) {
            this.f20782a = rVar;
        }

        public void onSrvActionRequest(PYRSrvActionRequestType pYRSrvActionRequestType, long j10) {
            this.f20782a.dismissAllowingStateLoss();
        }

        public void onSrvActionRequestError(PYRSrvActionRequestType pYRSrvActionRequestType, @NotNull Error error) {
            r rVar = this.f20782a;
            rVar.P = rVar.P + 1;
            if (this.f20782a.P == 3) {
                this.f20782a.P = 0;
                this.f20782a.dismissAllowingStateLoss();
                return;
            }
            this.f20782a.Z0(true);
            Toast.makeText(f0.y0(), this.f20782a.e1(), 0).show();
        }
    }

    private final void d1() {
        this.R = new a(this);
    }

    /* access modifiers changed from: private */
    public static final void f1() {
        Regulator.requestSrvAction(PYRSrvActionRequestType.PYRSA_LugasLongSessionAck);
    }

    private final boolean g1() {
        return !g0.D() || g0.z();
    }

    @NotNull
    public final String e1() {
        return this.S;
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        o7.b bVar = new o7.b();
        bVar.setTitle(z2.r("TXTCLI_Active_Session_Reminder", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
        StringBuilder sb2 = new StringBuilder();
        String Z0 = MfLobbyService.n1().Z0();
        if (Z0 == null) {
            Z0 = "";
        }
        sb2.append(z2.r("TXTCLI_You_have_been_playing_for_N0_m_ELL", Z0, (String) null, (String) null, (String) null, (String) null, 60, (Object) null));
        sb2.append(10);
        sb2.append(10);
        sb2.append(z2.r("TXTCLI_If_you_are_playing_Vegas_games_ELL_2", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
        sb2.append(10);
        sb2.append(10);
        sb2.append(z2.r("TXTWCL_Learn_more_about_Xa_hrefXXN0XX_ELL", "{{#resolve}}mc_responsible{{/resolve}}", (String) null, (String) null, (String) null, (String) null, 60, (Object) null));
        sb2.append(10);
        bVar.n(sb2.toString());
        bVar.setButtons(q.e(new MessageBoxFragment.AlertScreenButton(z2.r("TXTCLI_Okay", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), mpsrvConstants.PYRBEButtonNameOk, new q())));
        bVar.p("@lugas-minutes-of-activity-dialog-style");
        bVar.k(false);
        bVar.q(false);
        bVar.m(false);
        bVar.s(g1());
        this.Q = bVar;
        o7.X0(this, bVar, (String) null, 2, (Object) null);
        d1();
    }

    @NotNull
    public Dialog onCreateDialog(Bundle bundle) {
        o7.b bVar = this.Q;
        if (bVar == null) {
            bVar = null;
        }
        bVar.s(g1());
        return super.onCreateDialog(bundle);
    }

    public void onDestroy() {
        Regulator.Listener listener = this.R;
        if (listener != null) {
            listener.delete();
        }
        this.R = null;
        super.onDestroy();
    }
}
