package pa;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u0016\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002\u001a\u0010\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0000\u001a\u0016\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u0000\u001a\u0016\u0010\r\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u0000¨\u0006\u000e"}, d2 = {"Ljava/util/Calendar;", "date", "Lpa/a;", "dateTiming", "", "d", "calendar", "", "c", "one", "second", "", "b", "a", "datepicker_release"}, k = 2, mv = {1, 4, 0})
public final class f {
    public static final boolean a(@NotNull Calendar calendar, @NotNull Calendar calendar2) {
        if (!b(calendar, calendar2) || calendar.get(5) != calendar2.get(5)) {
            return false;
        }
        return true;
    }

    public static final boolean b(@NotNull Calendar calendar, @NotNull Calendar calendar2) {
        if (calendar.get(1) == calendar2.get(1) && calendar.get(2) == calendar2.get(2)) {
            return true;
        }
        return false;
    }

    @NotNull
    public static final String c(Calendar calendar) {
        if (calendar != null) {
            return new SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault()).format(calendar.getTime());
        }
        return "null";
    }

    public static final void d(@NotNull Calendar calendar, @NotNull a aVar) {
        int i10 = e.f27640a[aVar.ordinal()];
        if (i10 == 1) {
            calendar.set(11, 0);
            calendar.set(12, 0);
            calendar.set(13, 0);
            calendar.set(14, 0);
        } else if (i10 != 2) {
            calendar.set(11, 0);
            calendar.set(12, 0);
            calendar.set(13, 0);
            calendar.set(14, 0);
        } else {
            calendar.set(11, 23);
            calendar.set(12, 59);
            calendar.set(13, 59);
            calendar.set(14, 999);
        }
    }
}
