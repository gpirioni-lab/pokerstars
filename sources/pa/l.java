package pa;

import android.view.View;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\bf\u0018\u0000 \u00022\u00020\u0001:\u0003\u0003\u0004\u0005¨\u0006\u0006"}, d2 = {"Lpa/l;", "", "e0", "a", "b", "c", "datepicker_release"}, k = 1, mv = {1, 4, 0})
public interface l {

    /* renamed from: e0  reason: collision with root package name */
    public static final a f27644e0 = a.f27645a;

    @Metadata(bv = {}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¨\u0006\b"}, d2 = {"Lpa/l$a;", "", "Ljava/util/Calendar;", "cal", "", "a", "<init>", "()V", "datepicker_release"}, k = 1, mv = {1, 4, 0})
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ a f27645a = new a();

        private a() {
        }

        public final long a(@NotNull Calendar calendar) {
            return Long.parseLong(new SimpleDateFormat("yyyyMMddHHmm", Locale.getDefault()).format(calendar.getTime()));
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lpa/l$b;", "", "<init>", "(Ljava/lang/String;I)V", "HIDDEN", "DISABLE", "SELECTABLE", "START", "END", "MIDDLE", "START_END_SAME", "datepicker_release"}, k = 1, mv = {1, 4, 0})
    public enum b {
        HIDDEN,
        DISABLE,
        SELECTABLE,
        START,
        END,
        MIDDLE,
        START_END_SAME
    }

    @Metadata(bv = {}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¨\u0006\b"}, d2 = {"Lpa/l$c;", "", "Landroid/view/View;", "view", "Ljava/util/Calendar;", "selectedDate", "", "a", "datepicker_release"}, k = 1, mv = {1, 4, 0})
    public interface c {
        void a(@NotNull View view, @NotNull Calendar calendar);
    }
}
