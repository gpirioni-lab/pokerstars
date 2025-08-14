package la;

import android.content.Context;
import android.os.Build;
import ga.j;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import ka.c;
import ka.d;
import ka.f;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import sk.z;

@Metadata(bv = {}, d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b*\u0010+J\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J2\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00022\u0018\u0010\f\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\bH\u0002J\u001e\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0005J\u001e\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0005J\u000e\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0011JP\u0010\u001b\u001a\u0012\u0012\u0004\u0012\u00020\u00190\u0018j\b\u0012\u0004\u0012\u00020\u0019`\u001a2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\t2\u0018\u0010\f\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\bJ\u0014\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\t0\n2\u0006\u0010\u0006\u001a\u00020\u0005J\u000e\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0006\u001a\u00020\u0005J\u0016\u0010!\u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\u0002J\u0016\u0010\"\u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\u0002R\"\u0010)\u001a\u00020#8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(¨\u0006,"}, d2 = {"Lla/a;", "", "Ljava/util/Calendar;", "calendar", "k", "Landroid/content/Context;", "context", "currentDay", "", "", "", "Lka/c;", "visibleAppointmentDays", "", "j", "format", "c", "", "f", "time", "b", "startDate", "endDate", "firstDayOfTheWeek", "Ljava/util/ArrayList;", "Lka/f;", "Lkotlin/collections/ArrayList;", "a", "d", "Ljava/util/Locale;", "e", "one", "second", "i", "h", "", "I", "g", "()I", "l", "(I)V", "weekOffset", "<init>", "()V", "AppointmentScheduler_release"}, k = 1, mv = {1, 4, 0})
public final class a {

    /* renamed from: a  reason: collision with root package name */
    private static int f26489a = 1;

    /* renamed from: b  reason: collision with root package name */
    public static final a f26490b = new a();

    private a() {
    }

    private final boolean j(Context context, Calendar calendar, Map<String, ? extends List<c>> map) {
        return map.containsKey(new SimpleDateFormat(context.getResources().getString(j.lp_appointment_available_date_format), e(context)).format(calendar.getTime()));
    }

    private final Calendar k(Calendar calendar) {
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        return calendar;
    }

    @NotNull
    public final ArrayList<f> a(@NotNull Context context, @NotNull Calendar calendar, @NotNull Calendar calendar2, @NotNull String str, @NotNull Map<String, ? extends List<c>> map) {
        int i10;
        Calendar calendar3 = calendar;
        Calendar calendar4 = calendar2;
        if (Intrinsics.a(str, "mon")) {
            i10 = 2;
        } else {
            i10 = 1;
        }
        while (calendar3.get(7) != i10) {
            calendar3.add(5, -1);
        }
        Object clone = calendar.clone();
        if (clone != null) {
            Calendar calendar5 = (Calendar) clone;
            Object clone2 = calendar5.clone();
            if (clone2 != null) {
                Calendar k10 = k((Calendar) clone2);
                ArrayList<f> arrayList = new ArrayList<>();
                while (!calendar5.after(calendar4)) {
                    ArrayList arrayList2 = new ArrayList();
                    int i11 = 6;
                    int i12 = 0;
                    while (i12 <= i11) {
                        Object clone3 = k10.clone();
                        if (clone3 != null) {
                            Calendar calendar6 = (Calendar) clone3;
                            arrayList2.add(new d(calendar6, j(context, calendar6, map)));
                            k10.add(5, 1);
                            if (k10.after(calendar4)) {
                                while (k10.get(7) != i10) {
                                    Object clone4 = k10.clone();
                                    if (clone4 != null) {
                                        arrayList2.add(new d((Calendar) clone4, false));
                                        k10.add(5, 1);
                                    } else {
                                        throw new z("null cannot be cast to non-null type java.util.Calendar");
                                    }
                                }
                                arrayList.add(new f((ArrayList<d>) arrayList2));
                                return arrayList;
                            }
                            i12++;
                            i11 = 6;
                        } else {
                            throw new z("null cannot be cast to non-null type java.util.Calendar");
                        }
                    }
                    Context context2 = context;
                    Map<String, ? extends List<c>> map2 = map;
                    arrayList.add(new f((ArrayList<d>) arrayList2));
                    Object clone5 = k10.clone();
                    if (clone5 != null) {
                        calendar5 = (Calendar) clone5;
                    } else {
                        throw new z("null cannot be cast to non-null type java.util.Calendar");
                    }
                }
                return arrayList;
            }
            throw new z("null cannot be cast to non-null type java.util.Calendar");
        }
        throw new z("null cannot be cast to non-null type java.util.Calendar");
    }

    @NotNull
    public final Calendar b(long j10) {
        Calendar instance = Calendar.getInstance();
        instance.setTimeInMillis(j10);
        return instance;
    }

    @NotNull
    public final String c(@NotNull Calendar calendar, @NotNull String str, @NotNull Context context) {
        return new SimpleDateFormat(str, e(context)).format(calendar.getTime());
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
    public final String f(long j10, @NotNull String str, @NotNull Context context) {
        String format = new SimpleDateFormat(str, e(context)).format(Long.valueOf(j10));
        Locale e10 = e(context);
        if (format != null) {
            return format.toLowerCase(e10);
        }
        throw new z("null cannot be cast to non-null type java.lang.String");
    }

    public final int g() {
        return f26489a;
    }

    public final boolean h(@NotNull Calendar calendar, @NotNull Calendar calendar2) {
        if (!i(calendar, calendar2) || calendar.get(5) != calendar2.get(5)) {
            return false;
        }
        return true;
    }

    public final boolean i(@NotNull Calendar calendar, @NotNull Calendar calendar2) {
        if (calendar.get(1) == calendar2.get(1) && calendar.get(2) == calendar2.get(2)) {
            return true;
        }
        return false;
    }

    public final void l(int i10) {
        f26489a = i10;
    }
}
