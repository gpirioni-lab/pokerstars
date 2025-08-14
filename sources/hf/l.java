package hf;

import ag.f;
import androidx.fragment.app.Fragment;
import com.google.gson.JsonObject;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.w1;
import com.pokerstars.mpbba.impl.components.WebComponentsConstants;
import com.pokerstars.mppoker.GameManager;
import com.pokerstars.mpsrv.MiniGameInfo;
import org.jetbrains.annotations.NotNull;
import vf.k0;
import we.p1;

public final class l extends b {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final JsonObject f38620a;

    public l(@NotNull JsonObject jsonObject) {
        this.f38620a = jsonObject;
    }

    /* access modifiers changed from: protected */
    public void a(Fragment fragment) {
        String z10 = w1.z(this.f38620a, "d");
        if (z10 == null || !p1.u(z10)) {
            z10 = null;
        }
        if (z10 != null) {
            switch (z10.hashCode()) {
                case -1350922115:
                    if (z10.equals("theDeal")) {
                        k0.u((MiniGameInfo) null);
                        break;
                    }
                    break;
                case -686255903:
                    if (z10.equals("casinoLobby")) {
                        k0.Y();
                        break;
                    }
                    break;
                case 94110251:
                    if (z10.equals("buyin")) {
                        k0 k0Var = k0.f40255a;
                        if (k0Var.y() != 0) {
                            GameManager.addChips(k0Var.y());
                            break;
                        }
                    }
                    break;
                case 102846135:
                    if (z10.equals(WebComponentsConstants.LEAVE)) {
                        MfRAMService.R1().j1(w1.z(this.f38620a, "context"));
                        break;
                    }
                    break;
                case 264436631:
                    if (z10.equals("sportsLobby")) {
                        k0.b0();
                        break;
                    }
                    break;
                case 531959920:
                    if (z10.equals("challenges")) {
                        i.j().J("sn.ice");
                        break;
                    }
                    break;
                case 984359773:
                    if (z10.equals("pokerLobby")) {
                        k0.a0();
                        break;
                    }
                    break;
                case 1100650276:
                    if (z10.equals("rewards")) {
                        f.f29178a.a();
                        break;
                    }
                    break;
                case 1439868555:
                    if (z10.equals("back2lobby")) {
                        k0.X();
                        break;
                    }
                    break;
            }
        }
        i.f(this.f38620a);
    }
}
