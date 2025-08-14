package n6;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

public class g<T, Y> {

    /* renamed from: a  reason: collision with root package name */
    private final Map<T, Y> f12944a = new LinkedHashMap(100, 0.75f, true);

    /* renamed from: b  reason: collision with root package name */
    private final long f12945b;

    /* renamed from: c  reason: collision with root package name */
    private long f12946c;

    /* renamed from: d  reason: collision with root package name */
    private long f12947d;

    public g(long j10) {
        this.f12945b = j10;
        this.f12946c = j10;
    }

    private void f() {
        m(this.f12946c);
    }

    public void d() {
        m(0);
    }

    @Nullable
    public synchronized Y g(@NonNull T t10) {
        return this.f12944a.get(t10);
    }

    public synchronized long h() {
        return this.f12946c;
    }

    /* access modifiers changed from: protected */
    public int i(@Nullable Y y10) {
        return 1;
    }

    /* access modifiers changed from: protected */
    public void j(@NonNull T t10, @Nullable Y y10) {
    }

    @Nullable
    public synchronized Y k(@NonNull T t10, @Nullable Y y10) {
        long i10 = (long) i(y10);
        if (i10 >= this.f12946c) {
            j(t10, y10);
            return null;
        }
        if (y10 != null) {
            this.f12947d += i10;
        }
        Y put = this.f12944a.put(t10, y10);
        if (put != null) {
            this.f12947d -= (long) i(put);
            if (!put.equals(y10)) {
                j(t10, put);
            }
        }
        f();
        return put;
    }

    @Nullable
    public synchronized Y l(@NonNull T t10) {
        Y remove;
        remove = this.f12944a.remove(t10);
        if (remove != null) {
            this.f12947d -= (long) i(remove);
        }
        return remove;
    }

    /* access modifiers changed from: protected */
    public synchronized void m(long j10) {
        while (this.f12947d > j10) {
            Iterator<Map.Entry<T, Y>> it = this.f12944a.entrySet().iterator();
            Map.Entry next = it.next();
            Object value = next.getValue();
            this.f12947d -= (long) i(value);
            Object key = next.getKey();
            it.remove();
            j(key, value);
        }
    }
}
