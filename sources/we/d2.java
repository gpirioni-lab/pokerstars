package we;

import androidx.core.util.e;
import com.pokerstars.mpsrv.Authentication;
import com.pokerstars.mpsrv.PYRUserDataUpdateType;
import org.jetbrains.annotations.NotNull;

public final class d2 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final d2 f28646a = new d2();

    /* renamed from: b  reason: collision with root package name */
    private static final int f28647b = ((int) Authentication.maxNumCharsForUpdateType(PYRUserDataUpdateType.PYRUPD_Email));

    private d2() {
    }

    public static final <T> T b(Object obj) {
        return obj;
    }

    public final int a(@NotNull String str) {
        boolean z10;
        if (str.length() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            return 1;
        }
        if (!e.f4679j.matcher(str).matches() || str.length() > f28647b) {
            return 2;
        }
        return 0;
    }
}
