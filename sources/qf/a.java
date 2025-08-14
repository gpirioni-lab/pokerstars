package qf;

import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.reflect.TypeToken;
import com.pokerstars.mf.MfLobbyService;
import com.pokerstars.mf.b2;
import com.pokerstars.mf.k1;
import com.pokerstars.mpbba.api.utils.UrlUtils;
import com.pokerstars.mpbba.impl.utils.Notifications;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

public final class a {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final a f39488a = new a();
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static final HashMap<String, String> f39489b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private static final HashMap<String, String> f39490c;

    /* renamed from: qf.a$a  reason: collision with other inner class name */
    public static final class C0693a extends TypeToken<HashMap<String, String>> {
        C0693a() {
        }
    }

    static {
        HashMap<String, String> hashMap = (HashMap) new Gson().fromJson((JsonElement) MfLobbyService.n1().F1(), new C0693a().getType());
        f39489b = hashMap;
        HashMap<String, String> hashMap2 = new HashMap<>();
        for (Map.Entry entry : hashMap.entrySet()) {
            hashMap2.put(entry.getValue(), entry.getKey());
        }
        f39490c = hashMap2;
    }

    private a() {
    }

    public final Uri a(@NotNull Uri uri) {
        String str;
        String a12 = s.a1(uri.toString(), "://", (String) null, 2, (Object) null);
        if (!s.W(a12, "prhub", false, 2, (Object) null) || (str = f39490c.get(a12)) == null) {
            return null;
        }
        String scheme = uri.getScheme();
        return UrlUtils.safeParseUri("convertPnrToOldDeeplink()", scheme + "://" + str);
    }

    public final boolean b(@NotNull String str) {
        boolean z10;
        boolean z11;
        Uri safeParseUri = UrlUtils.safeParseUri("PromoRewardsService", str.toLowerCase(Locale.ROOT));
        String host = safeParseUri.getHost();
        if (host == null || host.length() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            return false;
        }
        String str2 = safeParseUri.getHost() + safeParseUri.getPath();
        if (!f39490c.containsKey(str2) && !f39489b.containsKey(str2)) {
            return false;
        }
        if (!r.R(str2, "prhub", false, 2, (Object) null)) {
            str2 = f39489b.get(str2);
        }
        if (str2 != null) {
            if (str2.length() == 0) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (z11) {
                return false;
            }
            Bundle bundle = new Bundle();
            for (String queryParameter : safeParseUri.getQueryParameterNames()) {
                str2 = str2 + "/" + safeParseUri.getQueryParameter(queryParameter);
            }
            bundle.putString("SW_NAVIGATION_SCREEN", String.format("{\"reference\":\"://%s\"}", Arrays.copyOf(new Object[]{str2}, 1)));
            Notifications.notify(Notifications.NotificationType.PNR_NAVIGATION, bundle, (Fragment) null);
        }
        return true;
    }

    public final boolean c() {
        boolean on2 = k1.PROMOTION_AND_REWARDS.on();
        boolean z10 = !b2.A();
        if (!on2 || !z10) {
            return false;
        }
        return true;
    }
}
