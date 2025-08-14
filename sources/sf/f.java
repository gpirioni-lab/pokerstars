package sf;

import com.pokerstars.mpsrv.UserInfo;
import kotlin.jvm.internal.Intrinsics;

public final class f {
    public static final boolean a(UserInfo userInfo) {
        return e(userInfo, "FR");
    }

    public static final boolean b(UserInfo userInfo) {
        return e(userInfo, "DE");
    }

    public static final boolean c(UserInfo userInfo) {
        return e(userInfo, "IE");
    }

    public static final boolean d(UserInfo userInfo) {
        return e(userInfo, "IT");
    }

    private static final boolean e(UserInfo userInfo, String str) {
        return userInfo != null && Intrinsics.a(str, userInfo.getCountryCode());
    }
}
