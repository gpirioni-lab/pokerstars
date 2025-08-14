package ag;

import com.pokerstars.mpsrv.Configuration;
import com.pokerstars.mpsrv.mpsrvConstants;
import org.jetbrains.annotations.NotNull;

public final class u {
    public static final boolean a(long j10, long j11) {
        long serverTime = Configuration.getServerTime();
        long j12 = j10 + j11;
        if (j11 > 0) {
            if (j10 <= serverTime && serverTime <= j12) {
                return true;
            }
        }
        return false;
    }

    @NotNull
    public static final String b(@NotNull String str, long j10) {
        boolean z10 = false;
        try {
            if (r.R(str, "<=", false, 2, (Object) null)) {
                if (Long.parseLong(str.substring(2)) >= j10) {
                    z10 = true;
                }
                return String.valueOf(z10);
            } else if (r.R(str, "<", false, 2, (Object) null)) {
                if (Long.parseLong(str.substring(1)) > j10) {
                    z10 = true;
                }
                return String.valueOf(z10);
            } else if (r.R(str, ">=", false, 2, (Object) null)) {
                if (Long.parseLong(str.substring(2)) <= j10) {
                    z10 = true;
                }
                return String.valueOf(z10);
            } else if (r.R(str, ">", false, 2, (Object) null)) {
                if (Long.parseLong(str.substring(1)) < j10) {
                    z10 = true;
                }
                return String.valueOf(z10);
            } else {
                if (Long.parseLong(str) == j10) {
                    z10 = true;
                }
                return String.valueOf(z10);
            }
        } catch (NumberFormatException unused) {
            return mpsrvConstants.PYRC2LFalse;
        }
    }
}
