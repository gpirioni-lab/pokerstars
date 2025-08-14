package g3;

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import java.util.concurrent.atomic.AtomicInteger;

public final class a {

    /* renamed from: a  reason: collision with root package name */
    private final String f11500a;

    /* renamed from: b  reason: collision with root package name */
    private final AtomicInteger f11501b = new AtomicInteger(0);

    /* renamed from: c  reason: collision with root package name */
    private final boolean f11502c;

    /* renamed from: d  reason: collision with root package name */
    private volatile f3.a f11503d;

    /* renamed from: e  reason: collision with root package name */
    private volatile long f11504e = 0;

    /* renamed from: f  reason: collision with root package name */
    private volatile long f11505f = 0;

    public a(String str, boolean z10) {
        if (!TextUtils.isEmpty(str)) {
            this.f11500a = str;
            this.f11502c = z10;
            return;
        }
        throw new IllegalArgumentException("resourceName cannot be empty or null!");
    }

    public void a() {
        int decrementAndGet = this.f11501b.decrementAndGet();
        if (decrementAndGet == 0) {
            if (this.f11503d != null) {
                this.f11503d.a();
            }
            this.f11505f = SystemClock.uptimeMillis();
        }
        if (this.f11502c) {
            if (decrementAndGet == 0) {
                String str = this.f11500a;
                long j10 = this.f11505f - this.f11504e;
                Log.i("CountingIdlingResource", "Resource: " + str + " went idle! (Time spent not idle: " + j10 + ")");
            } else {
                String str2 = this.f11500a;
                Log.i("CountingIdlingResource", "Resource: " + str2 + " in-use-count decremented to: " + decrementAndGet);
            }
        }
        if (decrementAndGet <= -1) {
            throw new IllegalStateException("Counter has been corrupted! counterVal=" + decrementAndGet);
        }
    }

    public void b() {
        int andIncrement = this.f11501b.getAndIncrement();
        if (andIncrement == 0) {
            this.f11504e = SystemClock.uptimeMillis();
        }
        if (this.f11502c) {
            String str = this.f11500a;
            Log.i("CountingIdlingResource", "Resource: " + str + " in-use-count incremented to: " + (andIncrement + 1));
        }
    }

    public boolean c() {
        return this.f11501b.get() == 0;
    }
}
