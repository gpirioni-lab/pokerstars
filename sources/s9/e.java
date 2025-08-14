package s9;

public class e {

    /* renamed from: a  reason: collision with root package name */
    private static Long f27871a;

    public static long a(long j10) {
        Long l10 = f27871a;
        return j10 + (l10 == null ? 0 : l10.longValue());
    }

    public static long b() {
        return a(System.currentTimeMillis());
    }

    public static void c(long j10) {
        f27871a = Long.valueOf(j10);
    }
}
