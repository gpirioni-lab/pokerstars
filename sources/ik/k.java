package ik;

import androidx.camera.view.h;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Properties;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

public final class k {

    /* renamed from: a  reason: collision with root package name */
    public static final boolean f38824a;

    /* renamed from: b  reason: collision with root package name */
    public static final int f38825b;

    /* renamed from: c  reason: collision with root package name */
    static final AtomicReference<ScheduledExecutorService> f38826c = new AtomicReference<>();

    /* renamed from: d  reason: collision with root package name */
    static final Map<ScheduledThreadPoolExecutor, Object> f38827d = new ConcurrentHashMap();

    static final class a {

        /* renamed from: a  reason: collision with root package name */
        boolean f38828a;

        /* renamed from: b  reason: collision with root package name */
        int f38829b;

        a() {
        }

        /* access modifiers changed from: package-private */
        public void a(Properties properties) {
            if (properties.containsKey("rx2.purge-enabled")) {
                this.f38828a = Boolean.parseBoolean(properties.getProperty("rx2.purge-enabled"));
            } else {
                this.f38828a = true;
            }
            if (!this.f38828a || !properties.containsKey("rx2.purge-period-seconds")) {
                this.f38829b = 1;
                return;
            }
            try {
                this.f38829b = Integer.parseInt(properties.getProperty("rx2.purge-period-seconds"));
            } catch (NumberFormatException unused) {
                this.f38829b = 1;
            }
        }
    }

    static final class b implements Runnable {
        b() {
        }

        public void run() {
            Iterator it = new ArrayList(k.f38827d.keySet()).iterator();
            while (it.hasNext()) {
                ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = (ScheduledThreadPoolExecutor) it.next();
                if (scheduledThreadPoolExecutor.isShutdown()) {
                    k.f38827d.remove(scheduledThreadPoolExecutor);
                } else {
                    scheduledThreadPoolExecutor.purge();
                }
            }
        }
    }

    static {
        Properties properties = System.getProperties();
        a aVar = new a();
        aVar.a(properties);
        f38824a = aVar.f38828a;
        f38825b = aVar.f38829b;
        b();
    }

    public static ScheduledExecutorService a(ThreadFactory threadFactory) {
        ScheduledExecutorService newScheduledThreadPool = Executors.newScheduledThreadPool(1, threadFactory);
        c(f38824a, newScheduledThreadPool);
        return newScheduledThreadPool;
    }

    public static void b() {
        d(f38824a);
    }

    static void c(boolean z10, ScheduledExecutorService scheduledExecutorService) {
        if (z10 && (scheduledExecutorService instanceof ScheduledThreadPoolExecutor)) {
            f38827d.put((ScheduledThreadPoolExecutor) scheduledExecutorService, scheduledExecutorService);
        }
    }

    static void d(boolean z10) {
        if (z10) {
            while (true) {
                AtomicReference<ScheduledExecutorService> atomicReference = f38826c;
                ScheduledExecutorService scheduledExecutorService = atomicReference.get();
                if (scheduledExecutorService == null) {
                    ScheduledExecutorService newScheduledThreadPool = Executors.newScheduledThreadPool(1, new g("RxSchedulerPurge"));
                    if (h.a(atomicReference, scheduledExecutorService, newScheduledThreadPool)) {
                        b bVar = new b();
                        int i10 = f38825b;
                        newScheduledThreadPool.scheduleAtFixedRate(bVar, (long) i10, (long) i10, TimeUnit.SECONDS);
                        return;
                    }
                    newScheduledThreadPool.shutdownNow();
                } else {
                    return;
                }
            }
        }
    }
}
