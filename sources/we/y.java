package we;

import java.util.Date;
import org.jetbrains.annotations.NotNull;
import qe.e;

public final class y {
    public static final long a(@NotNull Date date, @NotNull Date date2) {
        long j10 = (long) 1000;
        return ((date.getTime() / j10) - (date2.getTime() / j10)) / ((long) 86400);
    }

    public static final boolean b(@NotNull e eVar, @NotNull String str, int i10) {
        boolean z10;
        String substring = str.substring(0, i10);
        Character y12 = u.y1(substring);
        if (y12 == null || !Character.isDigit(y12.charValue())) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10) {
            return false;
        }
        try {
            eVar.a().parse(s.I0(eVar.e(), s.e0(substring), substring).toString());
            return false;
        } catch (Exception unused) {
            return true;
        }
    }

    public static final long c(@NotNull Date date, @NotNull Date date2) {
        return a(date, date2) / ((long) 365);
    }
}
