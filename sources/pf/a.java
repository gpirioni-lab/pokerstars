package pf;

import android.net.Uri;
import androidx.fragment.app.Fragment;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.d1;
import com.pokerstars.mf.deeplinks.isp.MfIspLobbyServiceDelegate;
import com.pokerstars.mpbba.api.utils.UrlUtils;
import nf.d;
import org.jetbrains.annotations.NotNull;
import we.q;

public final class a extends nf.a<MfIspLobbyServiceDelegate> {
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public static final a f39427d = new a();

    private a() {
    }

    private final boolean l(String str) {
        return r.R(str, "sportsisp", false, 2, (Object) null);
    }

    @NotNull
    public String d(@NotNull String str) {
        return (String) q.a(s.O0(str, new String[]{"sportsisp/"}, false, 0, 6, (Object) null), "");
    }

    @NotNull
    public String e() {
        return "sportsisp";
    }

    public void h(@NotNull Exception exc, @NotNull Uri uri) {
        d1.g(exc, "MfISPLobbyService: Attempt to process deep link \"" + uri + "\" failed.");
    }

    public final boolean k(@NotNull String str) {
        if (!MfRAMService.R1().x3() || !l(str)) {
            return false;
        }
        String h10 = tf.q.f39874p0.c().h();
        return d.f39372a.t(UrlUtils.safeParseUri("MfISPLobbyService", h10 + "://" + str), (Fragment) null);
    }
}
