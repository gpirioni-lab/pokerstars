package x4;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

public class g implements ThreadFactory {

    /* renamed from: d  reason: collision with root package name */
    private static final AtomicInteger f16137d = new AtomicInteger(1);

    /* renamed from: a  reason: collision with root package name */
    private final ThreadGroup f16138a;

    /* renamed from: b  reason: collision with root package name */
    private final AtomicInteger f16139b = new AtomicInteger(1);

    /* renamed from: c  reason: collision with root package name */
    private final String f16140c;

    public g() {
        ThreadGroup threadGroup;
        SecurityManager securityManager = System.getSecurityManager();
        if (securityManager == null) {
            threadGroup = Thread.currentThread().getThreadGroup();
        } else {
            threadGroup = securityManager.getThreadGroup();
        }
        this.f16138a = threadGroup;
        this.f16140c = "lottie-" + f16137d.getAndIncrement() + "-thread-";
    }

    public Thread newThread(Runnable runnable) {
        ThreadGroup threadGroup = this.f16138a;
        Thread thread = new Thread(threadGroup, runnable, this.f16140c + this.f16139b.getAndIncrement(), 0);
        thread.setDaemon(false);
        thread.setPriority(10);
        return thread;
    }
}
