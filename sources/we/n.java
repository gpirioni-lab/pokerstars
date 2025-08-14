package we;

import android.net.Uri;
import android.webkit.URLUtil;
import com.google.gson.JsonElement;
import com.pokerstars.mf.MfLobbyService;
import com.pokerstars.mf.a1;
import com.pokerstars.mf.g9;
import com.pokerstars.mf.m3;
import com.pokerstars.mf.o3;
import com.pokerstars.mf.w1;
import com.pokerstars.mpbba.api.utils.UrlUtils;
import com.pokerstars.mpsrv.Error;
import com.pokerstars.mpsrv.PYRWebTokenType;
import nf.d;
import org.jetbrains.annotations.NotNull;

public final class n {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final n f28733a = new n();

    public static final class a implements a1 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f28734a;

        a(String str) {
            this.f28734a = str;
        }

        public void a(Object obj, Object obj2, Error error) {
            if (g9.o(error, obj2)) {
                Uri safeParseUri = UrlUtils.safeParseUri("CasinoRacesUtils", String.valueOf(obj2));
                String path = safeParseUri.getPath();
                String str = this.f28734a;
                String builder = safeParseUri.buildUpon().path(path + str).toString();
                if (URLUtil.isValidUrl(builder)) {
                    d.o(builder);
                }
            }
        }
    }

    private n() {
    }

    public final String a(@NotNull mf.a aVar) {
        boolean z10;
        String str;
        JsonElement jsonElement;
        m3 o10;
        boolean u10 = aVar.u();
        boolean z11 = false;
        if (aVar.b().size() > 1 || u10) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            if (u10) {
                str = aVar.d();
            } else {
                o3 j10 = aVar.j();
                if (j10 == null || (o10 = j10.o()) == null) {
                    jsonElement = null;
                } else {
                    jsonElement = o10.a();
                }
                str = w1.z(jsonElement, "icnRace");
            }
            if (u10) {
                if (str == null || str.length() == 0) {
                    z11 = true;
                }
                if (z11) {
                    str = w1.A(MfLobbyService.n1().t0(), "casino_races", "ldIcon");
                }
            }
        } else {
            str = null;
        }
        if (str != null) {
            return n0.e(str, (String) null, 2, (Object) null);
        }
        return null;
    }

    public final void b(@NotNull String str) {
        g9.n().x("prm_casino_base_url", PYRWebTokenType.PYRT_None, new a(str));
    }
}
