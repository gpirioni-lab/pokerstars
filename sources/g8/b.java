package g8;

import android.content.Context;
import android.text.format.DateUtils;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import s9.g;
import y7.y;

@Metadata(bv = {}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0012\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001*\n\u0010\u0006\"\u00020\u00052\u00020\u0005¨\u0006\u0007"}, d2 = {"Landroid/content/Context;", "", "timestamp", "", "a", "Ls9/g;", "LPDateUtils", "messaging_ui_release"}, k = 2, mv = {1, 6, 0})
public final class b {
    @NotNull
    public static final String a(@NotNull Context context, long j10) {
        if (DateUtils.isToday(j10)) {
            return context.getResources().getString(y.lp_today);
        }
        if (g.k(j10)) {
            return context.getResources().getString(y.lp_yesterday);
        }
        return g.d(context.getResources().getString(y.lp_date_format), 3, j10);
    }
}
