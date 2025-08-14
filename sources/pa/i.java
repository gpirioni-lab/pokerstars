package pa;

import java.util.Calendar;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001:\u0001\u0010J\u001a\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002H&J\n\u0010\u0007\u001a\u0004\u0018\u00010\u0002H&J\n\u0010\b\u001a\u0004\u0018\u00010\u0002H&J\u000e\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\tH&J\u0010\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0002H&J\u0010\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u0002H&¨\u0006\u0011"}, d2 = {"Lpa/i;", "", "Ljava/util/Calendar;", "startDate", "endDate", "", "b", "c", "e", "", "d", "date", "", "f", "selectedDate", "Lpa/i$a;", "a", "datepicker_release"}, k = 1, mv = {1, 4, 0})
public interface i {

    @Metadata(bv = {}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lpa/i$a;", "", "<init>", "(Ljava/lang/String;I)V", "UNKNOWN", "START_DATE", "LAST_DATE", "START_END_SAME", "IN_SELECTED_RANGE", "datepicker_release"}, k = 1, mv = {1, 4, 0})
    public enum a {
        UNKNOWN,
        START_DATE,
        LAST_DATE,
        START_END_SAME,
        IN_SELECTED_RANGE
    }

    @NotNull
    a a(@NotNull Calendar calendar);

    void b(@NotNull Calendar calendar, Calendar calendar2);

    Calendar c();

    @NotNull
    List<Calendar> d();

    Calendar e();

    boolean f(@NotNull Calendar calendar);
}
