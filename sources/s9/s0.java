package s9;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import u7.c;

public class s0 {

    /* renamed from: a  reason: collision with root package name */
    private static ScheduledThreadPoolExecutor f27941a;

    /* renamed from: b  reason: collision with root package name */
    private static ExecutorService f27942b;

    public static void a(Runnable runnable) {
        c();
        f27942b.execute(runnable);
    }

    public static void b(Runnable runnable, long j10) {
        if (j10 == 0) {
            a(runnable);
            return;
        }
        d();
        f27941a.schedule(runnable, j10, TimeUnit.MILLISECONDS);
    }

    private static void c() {
        if (f27942b == null) {
            f27942b = Executors.newFixedThreadPool(5);
        }
    }

    private static void d() {
        if (f27941a == null) {
            ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1);
            f27941a = scheduledThreadPoolExecutor;
            scheduledThreadPoolExecutor.setKeepAliveTime(60, TimeUnit.SECONDS);
        }
    }

    public static void e() {
        try {
            if (f27941a != null) {
                c cVar = c.f17176a;
                cVar.a("ThreadPoolExecutor", "Start killing mScheduledExecutor");
                f27941a.shutdown();
                f27941a.awaitTermination(1, TimeUnit.SECONDS);
                f27941a.shutdownNow();
                cVar.a("ThreadPoolExecutor", "Finished killing mScheduledExecutor");
            }
            if (f27942b != null) {
                c cVar2 = c.f17176a;
                cVar2.a("ThreadPoolExecutor", "Start killing mExecutor");
                f27942b.shutdown();
                f27942b.awaitTermination(1, TimeUnit.SECONDS);
                f27942b.shutdownNow();
                cVar2.a("ThreadPoolExecutor", "Finished killing mExecutor");
            }
        } catch (InterruptedException e10) {
            c.f17176a.q("ThreadPoolExecutor", "Error killing Executors", e10);
        } catch (Throwable th2) {
            f27941a = null;
            f27942b = null;
            throw th2;
        }
        f27941a = null;
        f27942b = null;
    }
}
