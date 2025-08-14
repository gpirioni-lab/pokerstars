package ln;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

public final /* synthetic */ class y2 implements ThreadFactory {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f43845a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f43846b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ AtomicInteger f43847c;

    public /* synthetic */ y2(int i10, String str, AtomicInteger atomicInteger) {
        this.f43845a = i10;
        this.f43846b = str;
        this.f43847c = atomicInteger;
    }

    public final Thread newThread(Runnable runnable) {
        return z2.c(this.f43845a, this.f43846b, this.f43847c, runnable);
    }
}
