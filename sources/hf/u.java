package hf;

import androidx.fragment.app.Fragment;
import com.google.gson.JsonObject;
import com.pokerstars.mf.f4;
import com.pokerstars.mf.w1;
import com.pokerstars.mpsrv.Authentication;
import org.jetbrains.annotations.NotNull;

public final class u extends b {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final JsonObject f38655a;

    public u(@NotNull JsonObject jsonObject) {
        this.f38655a = jsonObject;
    }

    /* access modifiers changed from: protected */
    public void a(Fragment fragment) {
        int r10 = w1.r(this.f38655a, "d", -1);
        if (r10 == 0) {
            f4.f31157e.a().z("mfprefs_participate_on", true);
            Authentication.showInActiveLeaderBoards(true);
        } else if (r10 == 1) {
            f4.f31157e.a().z("mfprefs_participate_on", false);
            Authentication.showInActiveLeaderBoards(false);
        }
    }
}
