package ik;

import java.util.concurrent.ThreadFactory;
import rj.m;

public final class e extends m {

    /* renamed from: c  reason: collision with root package name */
    private static final g f38812c = new g("RxNewThreadScheduler", Math.max(1, Math.min(10, Integer.getInteger("rx2.newthread-priority", 5).intValue())));

    /* renamed from: b  reason: collision with root package name */
    final ThreadFactory f38813b;

    public e() {
        this(f38812c);
    }

    public m.c a() {
        return new f(this.f38813b);
    }

    public e(ThreadFactory threadFactory) {
        this.f38813b = threadFactory;
    }
}
