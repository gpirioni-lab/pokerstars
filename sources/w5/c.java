package w5;

import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import n6.j;

final class c {

    /* renamed from: a  reason: collision with root package name */
    private final Map<String, a> f15971a = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    private final b f15972b = new b();

    private static class a {

        /* renamed from: a  reason: collision with root package name */
        final Lock f15973a = new ReentrantLock();

        /* renamed from: b  reason: collision with root package name */
        int f15974b;

        a() {
        }
    }

    private static class b {

        /* renamed from: a  reason: collision with root package name */
        private final Queue<a> f15975a = new ArrayDeque();

        b() {
        }

        /* access modifiers changed from: package-private */
        public a a() {
            a poll;
            synchronized (this.f15975a) {
                poll = this.f15975a.poll();
            }
            if (poll == null) {
                return new a();
            }
            return poll;
        }

        /* access modifiers changed from: package-private */
        public void b(a aVar) {
            synchronized (this.f15975a) {
                if (this.f15975a.size() < 10) {
                    this.f15975a.offer(aVar);
                }
            }
        }
    }

    c() {
    }

    /* access modifiers changed from: package-private */
    public void a(String str) {
        a aVar;
        synchronized (this) {
            aVar = this.f15971a.get(str);
            if (aVar == null) {
                aVar = this.f15972b.a();
                this.f15971a.put(str, aVar);
            }
            aVar.f15974b++;
        }
        aVar.f15973a.lock();
    }

    /* access modifiers changed from: package-private */
    public void b(String str) {
        a aVar;
        synchronized (this) {
            aVar = (a) j.d(this.f15971a.get(str));
            int i10 = aVar.f15974b;
            if (i10 >= 1) {
                int i11 = i10 - 1;
                aVar.f15974b = i11;
                if (i11 == 0) {
                    a remove = this.f15971a.remove(str);
                    if (remove.equals(aVar)) {
                        this.f15972b.b(remove);
                    } else {
                        throw new IllegalStateException("Removed the wrong lock, expected to remove: " + aVar + ", but actually removed: " + remove + ", safeKey: " + str);
                    }
                }
            } else {
                throw new IllegalStateException("Cannot release a lock that is not held, safeKey: " + str + ", interestedThreads: " + aVar.f15974b);
            }
        }
        aVar.f15973a.unlock();
    }
}
