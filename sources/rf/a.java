package rf;

import android.net.Uri;
import com.pokerstars.mf.d1;
import com.pokerstars.mf.deeplinks.pse.MfPseLobbyServiceDelegate;
import org.jetbrains.annotations.NotNull;

public final class a extends nf.a<MfPseLobbyServiceDelegate> {
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public static final a f39663d = new a();

    private a() {
    }

    @NotNull
    public String d(@NotNull String str) {
        return r.L(str, "exchange/customer", "exchange/#/customer", false, 4, (Object) null);
    }

    @NotNull
    public String e() {
        return "exchange/customer";
    }

    public void h(@NotNull Exception exc, @NotNull Uri uri) {
        d1.g(exc, "MfPseLobbyService: attempt to process deep link \"" + uri + "\" failed.");
    }
}
