package de;

import cf.o;
import com.google.gson.JsonArray;
import com.pokerstars.mf.MfLobbyService;
import com.pokerstars.mf.MfRAMService;
import org.jetbrains.annotations.NotNull;

public abstract class m extends h {
    @NotNull
    /* renamed from: F1 */
    public JsonArray p1() {
        String str;
        if (MfRAMService.R1().Y2()) {
            str = "poker-real-money-migration";
        } else if (MfRAMService.R1().P3()) {
            str = "poker-play-money";
        } else {
            str = "poker-real-money";
        }
        return MfLobbyService.n1().p0(str, o1());
    }

    public void onDestroyView() {
        for (o p10 : this.f24990a0) {
            p10.p();
        }
        this.f24990a0.clear();
        super.onDestroyView();
    }

    @NotNull
    public String q1() {
        return "poker-lobby-style";
    }
}
