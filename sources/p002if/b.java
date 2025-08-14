package p002if;

import android.webkit.URLUtil;
import androidx.fragment.app.Fragment;
import ce.c1;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.gson.JsonObject;
import com.pokerstars.mf.MfLobbyService;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.v6;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.y6;
import com.pokerstars.mpsrv.Authentication;
import hf.i;
import org.jetbrains.annotations.NotNull;
import we.p1;

/* renamed from: if.b  reason: invalid package */
public final class b {
    public final void a(@NotNull JsonObject jsonObject, @NotNull v6 v6Var, Fragment fragment) {
        String str;
        boolean z10;
        String str2;
        JsonObject h22 = MfLobbyService.n1().h2("races_terms");
        String z11 = w1.z(h22, "uri");
        String z12 = w1.z(h22, "sn");
        if (p1.u(z12)) {
            str = y6.n(z12);
        } else {
            str = "sn.gai.dontsend";
        }
        if (URLUtil.isValidUrl(z11)) {
            if (MfRAMService.R1().n2().booleanValue() || !Authentication.isLoggedIn()) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (z10) {
                str2 = SessionDescription.SUPPORTED_SDP_VERSION;
            } else {
                str2 = IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE;
            }
            i.C(c1.S1(z11 + "?ng_tcraces=" + str2, v6Var.e(), str, 102), v6Var, fragment, jsonObject, this);
        }
    }
}
