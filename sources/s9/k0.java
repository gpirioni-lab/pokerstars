package s9;

import java.lang.Thread;
import java.util.Arrays;
import r7.a;
import u7.c;

public class k0 implements Thread.UncaughtExceptionHandler {

    /* renamed from: b  reason: collision with root package name */
    private static k0 f27900b;

    /* renamed from: c  reason: collision with root package name */
    private static long f27901c;

    /* renamed from: a  reason: collision with root package name */
    private final Thread.UncaughtExceptionHandler f27902a;

    private k0(Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
        this.f27902a = uncaughtExceptionHandler;
    }

    private static String a(Throwable th2) {
        return Arrays.toString(th2.getStackTrace());
    }

    public static k0 b(Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
        synchronized ("SDKUncaughtExceptionHandler") {
            if (f27900b == null) {
                f27900b = new k0(uncaughtExceptionHandler);
            }
        }
        return f27900b;
    }

    private boolean c(Throwable th2) {
        return a(th2).contains("com.liveperson");
    }

    public void uncaughtException(Thread thread, Throwable th2) {
        if (c(th2)) {
            try {
                if (System.currentTimeMillis() - f27901c < 5000) {
                    c cVar = c.f17176a;
                    cVar.e("SDKUncaughtExceptionHandler: LOOP! " + thread.getName(), a.ERR_0000002C, "Uncaught Exception!!", th2);
                    return;
                }
                f27901c = System.currentTimeMillis();
                c cVar2 = c.f17176a;
                cVar2.e("SDKUncaughtExceptionHandler: " + thread.getName(), a.ERR_0000002D, "Uncaught Exception!!", th2);
            } catch (Exception e10) {
                c.f17176a.e("SDKUncaughtExceptionHandler", a.ERR_0000002E, "Exception while processing Uncaught Exception!!", e10);
            }
        }
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f27902a;
        if (uncaughtExceptionHandler != null) {
            uncaughtExceptionHandler.uncaughtException(thread, th2);
        }
    }
}
