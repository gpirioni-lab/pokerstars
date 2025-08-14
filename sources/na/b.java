package na;

import android.content.Context;
import android.os.Build;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0016\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004J\u001e\u0010\t\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004J\u0016\u0010\n\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004J\u000e\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bJ,\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u00112\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004J\u001c\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00112\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u0002J\u0014\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00060\u00112\u0006\u0010\u0005\u001a\u00020\u0004J\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00060\u00112\u0006\u0010\u0005\u001a\u00020\u0004J\u000e\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0005\u001a\u00020\u0004¨\u0006\u001b"}, d2 = {"Lna/b;", "", "Ljava/util/Calendar;", "calendar", "Landroid/content/Context;", "context", "", "c", "format", "b", "h", "", "time", "a", "minDate", "maxDate", "currentDate", "", "g", "", "i", "f", "d", "Ljava/util/Locale;", "e", "<init>", "()V", "datepicker_release"}, k = 1, mv = {1, 4, 0})
public final class b {

    /* renamed from: a  reason: collision with root package name */
    public static final b f27147a = new b();

    private b() {
    }

    @NotNull
    public final Calendar a(long j10) {
        Calendar instance = Calendar.getInstance();
        instance.setTimeInMillis(j10);
        return instance;
    }

    @NotNull
    public final String b(@NotNull Calendar calendar, @NotNull String str, @NotNull Context context) {
        return new SimpleDateFormat(str, e(context)).format(calendar.getTime());
    }

    @NotNull
    public final String c(@NotNull Calendar calendar, @NotNull Context context) {
        return new SimpleDateFormat("EEEE", e(context)).format(calendar.getTime());
    }

    @NotNull
    public final List<String> d(@NotNull Context context) {
        ArrayList arrayList = new ArrayList();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEEEE", e(context));
        Integer[] numArr = {1, 2, 3, 4, 5, 6, 7};
        Calendar instance = Calendar.getInstance();
        for (int i10 = 0; i10 < 7; i10++) {
            instance.set(7, numArr[i10].intValue());
            arrayList.add(simpleDateFormat.format(instance.getTime()));
        }
        return arrayList;
    }

    @NotNull
    public final Locale e(@NotNull Context context) {
        if (Build.VERSION.SDK_INT >= 24) {
            return context.getResources().getConfiguration().getLocales().get(0);
        }
        return context.getResources().getConfiguration().locale;
    }

    @NotNull
    public final List<String> f(@NotNull Context context) {
        ArrayList arrayList = new ArrayList();
        Calendar instance = Calendar.getInstance();
        instance.set(2, 0);
        for (int i10 = 0; i10 <= 11; i10++) {
            arrayList.add(h(instance, context));
            instance.add(2, 1);
        }
        return arrayList;
    }

    @NotNull
    public final List<String> g(@NotNull Calendar calendar, @NotNull Calendar calendar2, @NotNull Calendar calendar3, @NotNull Context context) {
        ArrayList arrayList = new ArrayList();
        if (calendar.get(1) == calendar2.get(1)) {
            int i10 = calendar.get(2);
            while (i10 <= calendar2.get(2)) {
                Integer valueOf = Integer.valueOf(i10);
                i10++;
                arrayList.add(valueOf);
            }
        } else if (calendar.get(1) == calendar3.get(1)) {
            int i11 = calendar.get(2);
            while (i11 <= 11) {
                Integer valueOf2 = Integer.valueOf(i11);
                i11++;
                arrayList.add(valueOf2);
            }
        } else if (calendar2.get(1) != calendar3.get(1)) {
            return f(context);
        } else {
            int i12 = 0;
            while (i12 <= calendar2.get(2)) {
                Integer valueOf3 = Integer.valueOf(i12);
                i12++;
                arrayList.add(valueOf3);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        List<String> f10 = f(context);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(f10.get(((Integer) it.next()).intValue()));
        }
        return arrayList2;
    }

    @NotNull
    public final String h(@NotNull Calendar calendar, @NotNull Context context) {
        return new SimpleDateFormat("MMMM", e(context)).format(calendar.getTime());
    }

    @NotNull
    public final List<Integer> i(@NotNull Calendar calendar, @NotNull Calendar calendar2) {
        ArrayList arrayList = new ArrayList();
        int i10 = calendar.get(1);
        while (i10 <= calendar2.get(1)) {
            Integer valueOf = Integer.valueOf(i10);
            i10++;
            arrayList.add(valueOf);
        }
        return arrayList;
    }
}
