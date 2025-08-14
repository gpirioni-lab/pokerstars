package com.urbanairship.job;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.urbanairship.util.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

public class RateLimiter {

    /* renamed from: a  reason: collision with root package name */
    private final Clock f37437a;

    /* renamed from: b  reason: collision with root package name */
    private final Map<String, List<Long>> f37438b;

    /* renamed from: c  reason: collision with root package name */
    private final Map<String, a> f37439c;

    /* renamed from: d  reason: collision with root package name */
    private final Object f37440d;

    public enum LimitStatus {
        OVER,
        UNDER
    }

    public static final class Status {

        /* renamed from: a  reason: collision with root package name */
        private final LimitStatus f37441a;

        /* renamed from: b  reason: collision with root package name */
        private final long f37442b;

        @VisibleForTesting
        public Status(@NonNull LimitStatus limitStatus, long j10) {
            this.f37441a = limitStatus;
            this.f37442b = j10;
        }

        public LimitStatus getLimitStatus() {
            return this.f37441a;
        }

        public long getNextAvailable(@NonNull TimeUnit timeUnit) {
            return timeUnit.convert(this.f37442b, TimeUnit.MILLISECONDS);
        }
    }

    private static final class a {

        /* renamed from: a  reason: collision with root package name */
        final long f37443a;

        /* renamed from: b  reason: collision with root package name */
        final int f37444b;

        a(int i10, long j10) {
            this.f37444b = i10;
            this.f37443a = j10;
        }
    }

    public RateLimiter() {
        this(Clock.DEFAULT_CLOCK);
    }

    private void a(@NonNull List<Long> list, @NonNull a aVar, long j10) {
        Iterator it = new ArrayList(list).iterator();
        while (it.hasNext()) {
            long longValue = ((Long) it.next()).longValue();
            if (j10 >= aVar.f37443a + longValue) {
                list.remove(Long.valueOf(longValue));
            }
        }
    }

    public void setLimit(@NonNull String str, int i10, long j10, @NonNull TimeUnit timeUnit) {
        synchronized (this.f37440d) {
            this.f37439c.put(str, new a(i10, timeUnit.toMillis(j10)));
            this.f37438b.put(str, new ArrayList());
        }
    }

    @Nullable
    public Status status(@NonNull String str) {
        synchronized (this.f37440d) {
            List list = this.f37438b.get(str);
            a aVar = this.f37439c.get(str);
            long currentTimeMillis = this.f37437a.currentTimeMillis();
            if (list != null) {
                if (aVar != null) {
                    a(list, aVar, currentTimeMillis);
                    if (list.size() >= aVar.f37444b) {
                        Status status = new Status(LimitStatus.OVER, aVar.f37443a - (currentTimeMillis - ((Long) list.get(list.size() - aVar.f37444b)).longValue()));
                        return status;
                    }
                    Status status2 = new Status(LimitStatus.UNDER, 0);
                    return status2;
                }
            }
            return null;
        }
    }

    public void track(@NonNull String str) {
        synchronized (this.f37440d) {
            List list = this.f37438b.get(str);
            a aVar = this.f37439c.get(str);
            long currentTimeMillis = this.f37437a.currentTimeMillis();
            if (!(list == null || aVar == null)) {
                list.add(Long.valueOf(currentTimeMillis));
                a(list, aVar, currentTimeMillis);
            }
        }
    }

    @VisibleForTesting
    public RateLimiter(Clock clock) {
        this.f37438b = new HashMap();
        this.f37439c = new HashMap();
        this.f37440d = new Object();
        this.f37437a = clock;
    }
}
