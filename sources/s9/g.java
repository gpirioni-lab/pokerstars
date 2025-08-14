package s9;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;

public class g {

    /* renamed from: a  reason: collision with root package name */
    private static Calendar f27879a = Calendar.getInstance();

    public static long a(long j10) {
        if (j10 >= 0) {
            if (j10 >= 9223372036854775805L) {
                j10 = System.currentTimeMillis();
            }
            Calendar instance = Calendar.getInstance(c0.b().e());
            instance.setTimeInMillis(j10);
            instance.set(11, 0);
            instance.set(12, 0);
            instance.set(13, 0);
            instance.set(14, 0);
            return instance.getTimeInMillis();
        }
        throw new IllegalArgumentException("Negative timeStamp " + j10);
    }

    public static DateFormat b(String str, int i10, int i11) {
        Locale e10 = c0.b().e();
        if (!TextUtils.isEmpty(str)) {
            return new SimpleDateFormat(str, e10);
        }
        return DateFormat.getDateTimeInstance(i10, i11, e10);
    }

    public static String c(long j10) {
        if (j10 >= 0) {
            return new SimpleDateFormat("mm:ss", Locale.getDefault()).format(new Date(j10));
        }
        throw new IllegalArgumentException("Negative durationInMilliseconds " + j10);
    }

    public static String d(String str, int i10, long j10) {
        DateFormat dateFormat;
        Locale e10 = c0.b().e();
        if (!TextUtils.isEmpty(str)) {
            dateFormat = new SimpleDateFormat(str, e10);
        } else {
            dateFormat = DateFormat.getDateInstance(i10, e10);
        }
        return dateFormat.format(new Date(j10));
    }

    public static String e(@Nullable String str, int i10, long j10) {
        return g(str, i10).format(new Date(j10));
    }

    public static String f(@Nullable String str, int i10, long j10, @Nullable String str2) {
        DateFormat g10 = g(str, i10);
        if (!TextUtils.isEmpty(str2)) {
            g10.setTimeZone(TimeZone.getTimeZone(str2));
        }
        return g10.format(new Date(j10));
    }

    private static DateFormat g(String str, int i10) {
        Locale e10 = c0.b().e();
        if (!TextUtils.isEmpty(str)) {
            return new SimpleDateFormat(str, e10);
        }
        return DateFormat.getTimeInstance(i10, e10);
    }

    public static boolean h(long j10) {
        return System.currentTimeMillis() - 86400000 < j10;
    }

    public static boolean i(long j10) {
        Calendar instance = Calendar.getInstance();
        Calendar instance2 = Calendar.getInstance();
        instance2.setTimeInMillis(j10);
        if (instance.get(1) == instance2.get(1) && instance.get(2) == instance2.get(2) && instance.get(5) == instance2.get(5)) {
            return true;
        }
        return false;
    }

    public static boolean j(long j10) {
        f27879a.setTimeInMillis(j10);
        int i10 = f27879a.get(1);
        int i11 = f27879a.get(2);
        int i12 = f27879a.get(5);
        f27879a.clear();
        f27879a.setTimeInMillis(System.currentTimeMillis());
        f27879a.add(5, 1);
        int i13 = f27879a.get(1);
        int i14 = f27879a.get(2);
        int i15 = f27879a.get(5);
        f27879a.clear();
        if (i10 == i13 && i11 == i14 && i12 == i15) {
            return true;
        }
        return false;
    }

    public static boolean k(long j10) {
        f27879a.setTimeInMillis(j10);
        int i10 = f27879a.get(1);
        int i11 = f27879a.get(2);
        int i12 = f27879a.get(5);
        f27879a.clear();
        f27879a.setTimeInMillis(System.currentTimeMillis());
        f27879a.add(5, -1);
        int i13 = f27879a.get(1);
        int i14 = f27879a.get(2);
        int i15 = f27879a.get(5);
        f27879a.clear();
        if (i10 == i13 && i11 == i14 && i12 == i15) {
            return true;
        }
        return false;
    }
}
