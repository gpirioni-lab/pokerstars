package ik;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;

public final class g extends AtomicLong implements ThreadFactory {
    private static final long serialVersionUID = -7789753024099756196L;

    /* renamed from: a  reason: collision with root package name */
    final String f38816a;

    /* renamed from: b  reason: collision with root package name */
    final int f38817b;

    /* renamed from: c  reason: collision with root package name */
    final boolean f38818c;

    static final class a extends Thread {
        a(Runnable runnable, String str) {
            super(runnable, str);
        }
    }

    public g(String str) {
        this(str, 5, false);
    }

    public Thread newThread(Runnable runnable) {
        Thread thread;
        String str = this.f38816a + '-' + incrementAndGet();
        if (this.f38818c) {
            thread = new a(runnable, str);
        } else {
            thread = new Thread(runnable, str);
        }
        thread.setPriority(this.f38817b);
        thread.setDaemon(true);
        return thread;
    }

    public String toString() {
        return "RxThreadFactory[" + this.f38816a + "]";
    }

    public g(String str, int i10) {
        this(str, i10, false);
    }

    public g(String str, int i10, boolean z10) {
        this.f38816a = str;
        this.f38817b = i10;
        this.f38818c = z10;
    }
}
