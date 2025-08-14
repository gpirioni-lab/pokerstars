package v5;

import android.util.Log;
import androidx.annotation.Nullable;
import java.util.HashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;
import n6.j;

public final class i implements b {

    /* renamed from: a  reason: collision with root package name */
    private final g<a, Object> f15895a = new g<>();

    /* renamed from: b  reason: collision with root package name */
    private final b f15896b = new b();

    /* renamed from: c  reason: collision with root package name */
    private final Map<Class<?>, NavigableMap<Integer, Integer>> f15897c = new HashMap();

    /* renamed from: d  reason: collision with root package name */
    private final Map<Class<?>, a<?>> f15898d = new HashMap();

    /* renamed from: e  reason: collision with root package name */
    private final int f15899e;

    /* renamed from: f  reason: collision with root package name */
    private int f15900f;

    private static final class a implements l {

        /* renamed from: a  reason: collision with root package name */
        private final b f15901a;

        /* renamed from: b  reason: collision with root package name */
        int f15902b;

        /* renamed from: c  reason: collision with root package name */
        private Class<?> f15903c;

        a(b bVar) {
            this.f15901a = bVar;
        }

        public void a() {
            this.f15901a.c(this);
        }

        /* access modifiers changed from: package-private */
        public void b(int i10, Class<?> cls) {
            this.f15902b = i10;
            this.f15903c = cls;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (this.f15902b == aVar.f15902b && this.f15903c == aVar.f15903c) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            int i10;
            int i11 = this.f15902b * 31;
            Class<?> cls = this.f15903c;
            if (cls != null) {
                i10 = cls.hashCode();
            } else {
                i10 = 0;
            }
            return i11 + i10;
        }

        public String toString() {
            return "Key{size=" + this.f15902b + "array=" + this.f15903c + '}';
        }
    }

    private static final class b extends c<a> {
        b() {
        }

        /* access modifiers changed from: protected */
        /* renamed from: d */
        public a a() {
            return new a(this);
        }

        /* access modifiers changed from: package-private */
        public a e(int i10, Class<?> cls) {
            a aVar = (a) b();
            aVar.b(i10, cls);
            return aVar;
        }
    }

    public i(int i10) {
        this.f15899e = i10;
    }

    private void b(int i10, Class<?> cls) {
        NavigableMap<Integer, Integer> l10 = l(cls);
        Integer num = l10.get(Integer.valueOf(i10));
        if (num == null) {
            throw new NullPointerException("Tried to decrement empty size, size: " + i10 + ", this: " + this);
        } else if (num.intValue() == 1) {
            l10.remove(Integer.valueOf(i10));
        } else {
            l10.put(Integer.valueOf(i10), Integer.valueOf(num.intValue() - 1));
        }
    }

    private void c() {
        g(this.f15899e);
    }

    private void g(int i10) {
        while (this.f15900f > i10) {
            Object f10 = this.f15895a.f();
            j.d(f10);
            a h10 = h(f10);
            this.f15900f -= h10.b(f10) * h10.a();
            b(h10.b(f10), f10.getClass());
            if (Log.isLoggable(h10.getTag(), 2)) {
                Log.v(h10.getTag(), "evicted: " + h10.b(f10));
            }
        }
    }

    private <T> a<T> h(T t10) {
        return i(t10.getClass());
    }

    private <T> a<T> i(Class<T> cls) {
        a<T> aVar = this.f15898d.get(cls);
        if (aVar == null) {
            if (cls.equals(int[].class)) {
                aVar = new h();
            } else if (cls.equals(byte[].class)) {
                aVar = new f();
            } else {
                throw new IllegalArgumentException("No array pool found for: " + cls.getSimpleName());
            }
            this.f15898d.put(cls, aVar);
        }
        return aVar;
    }

    @Nullable
    private <T> T j(a aVar) {
        return this.f15895a.a(aVar);
    }

    private <T> T k(a aVar, Class<T> cls) {
        a<T> i10 = i(cls);
        T j10 = j(aVar);
        if (j10 != null) {
            this.f15900f -= i10.b(j10) * i10.a();
            b(i10.b(j10), cls);
        }
        if (j10 != null) {
            return j10;
        }
        if (Log.isLoggable(i10.getTag(), 2)) {
            Log.v(i10.getTag(), "Allocated " + aVar.f15902b + " bytes");
        }
        return i10.newArray(aVar.f15902b);
    }

    private NavigableMap<Integer, Integer> l(Class<?> cls) {
        NavigableMap<Integer, Integer> navigableMap = this.f15897c.get(cls);
        if (navigableMap != null) {
            return navigableMap;
        }
        TreeMap treeMap = new TreeMap();
        this.f15897c.put(cls, treeMap);
        return treeMap;
    }

    private boolean m() {
        int i10 = this.f15900f;
        return i10 == 0 || this.f15899e / i10 >= 2;
    }

    private boolean n(int i10) {
        return i10 <= this.f15899e / 2;
    }

    private boolean o(int i10, Integer num) {
        return num != null && (m() || num.intValue() <= i10 * 8);
    }

    public synchronized void a(int i10) {
        if (i10 >= 40) {
            try {
                d();
            } catch (Throwable th2) {
                throw th2;
            }
        } else if (i10 >= 20 || i10 == 15) {
            g(this.f15899e / 2);
        }
    }

    public synchronized void d() {
        g(0);
    }

    public synchronized <T> T e(int i10, Class<T> cls) {
        a aVar;
        Integer ceilingKey = l(cls).ceilingKey(Integer.valueOf(i10));
        if (o(i10, ceilingKey)) {
            aVar = this.f15896b.e(ceilingKey.intValue(), cls);
        } else {
            aVar = this.f15896b.e(i10, cls);
        }
        return k(aVar, cls);
    }

    public synchronized <T> T f(int i10, Class<T> cls) {
        return k(this.f15896b.e(i10, cls), cls);
    }

    public synchronized <T> void put(T t10) {
        Class<?> cls = t10.getClass();
        a<?> i10 = i(cls);
        int b10 = i10.b(t10);
        int a10 = i10.a() * b10;
        if (n(a10)) {
            a e10 = this.f15896b.e(b10, cls);
            this.f15895a.d(e10, t10);
            NavigableMap<Integer, Integer> l10 = l(cls);
            Integer num = l10.get(Integer.valueOf(e10.f15902b));
            Integer valueOf = Integer.valueOf(e10.f15902b);
            int i11 = 1;
            if (num != null) {
                i11 = 1 + num.intValue();
            }
            l10.put(valueOf, Integer.valueOf(i11));
            this.f15900f += a10;
            c();
        }
    }
}
