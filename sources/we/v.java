package we;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.pokerstars.mf.MfLobbyService;
import com.pokerstars.mf.l1;
import com.pokerstars.mf.w;
import com.pokerstars.mf.w1;
import java.text.Collator;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import ld.f0;
import org.jetbrains.annotations.NotNull;
import tf.q;

public final class v {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final v f28792a = new v();

    private v() {
    }

    public final int a(@NotNull String str, @NotNull String str2) {
        Collator instance = Collator.getInstance(new Locale(f0.D0()));
        instance.setStrength(0);
        return instance.compare(a.f(str), a.f(str2));
    }

    @NotNull
    public final List<String> b() {
        JsonObject u10 = w1.u(MfLobbyService.n1().u0(), l1.f().toLowerCase(Locale.getDefault()));
        String str = "de";
        if (!Intrinsics.a(str, w.f31753h)) {
            str = q.f39874p0.c().o();
        }
        JsonArray<JsonElement> n10 = w1.n(u10, str);
        ArrayList arrayList = new ArrayList(s.u(n10, 10));
        for (JsonElement O : n10) {
            arrayList.add(w1.O(O, ""));
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object next : arrayList) {
            if (p1.u((String) next)) {
                arrayList2.add(next);
            }
        }
        return arrayList2;
    }
}
