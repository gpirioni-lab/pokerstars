package s9;

import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;
import w7.b;

public class v0 {

    /* renamed from: a  reason: collision with root package name */
    private static volatile AtomicLong f27950a;

    /* renamed from: b  reason: collision with root package name */
    private static b f27951b = b.e();

    public static String a() {
        return UUID.randomUUID().toString();
    }

    public static long b() {
        if (f27950a == null) {
            synchronized (v0.class) {
                if (f27950a == null) {
                    f27950a = new AtomicLong(f27951b.g("unique_key", "UniqueID", 0));
                }
            }
        }
        long incrementAndGet = f27950a.incrementAndGet();
        f27951b.m("unique_key", "UniqueID", incrementAndGet);
        return incrementAndGet;
    }
}
