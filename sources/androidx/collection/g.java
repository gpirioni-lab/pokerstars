package androidx.collection;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ConcurrentModificationException;
import java.util.Map;

public class g<K, V> {
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    static Object[] f3222d;

    /* renamed from: e  reason: collision with root package name */
    static int f3223e;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    static Object[] f3224f;

    /* renamed from: g  reason: collision with root package name */
    static int f3225g;

    /* renamed from: a  reason: collision with root package name */
    int[] f3226a;

    /* renamed from: b  reason: collision with root package name */
    Object[] f3227b;

    /* renamed from: c  reason: collision with root package name */
    int f3228c;

    public g() {
        this.f3226a = c.f3199a;
        this.f3227b = c.f3201c;
        this.f3228c = 0;
    }

    private void a(int i10) {
        Class<g> cls = g.class;
        if (i10 == 8) {
            synchronized (cls) {
                Object[] objArr = f3224f;
                if (objArr != null) {
                    this.f3227b = objArr;
                    f3224f = (Object[]) objArr[0];
                    this.f3226a = (int[]) objArr[1];
                    objArr[1] = null;
                    objArr[0] = null;
                    f3225g--;
                    return;
                }
            }
        } else if (i10 == 4) {
            synchronized (cls) {
                Object[] objArr2 = f3222d;
                if (objArr2 != null) {
                    this.f3227b = objArr2;
                    f3222d = (Object[]) objArr2[0];
                    this.f3226a = (int[]) objArr2[1];
                    objArr2[1] = null;
                    objArr2[0] = null;
                    f3223e--;
                    return;
                }
            }
        }
        this.f3226a = new int[i10];
        this.f3227b = new Object[(i10 << 1)];
    }

    private static int b(int[] iArr, int i10, int i11) {
        try {
            return c.a(iArr, i10, i11);
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }

    private static void d(int[] iArr, Object[] objArr, int i10) {
        Class<g> cls = g.class;
        if (iArr.length == 8) {
            synchronized (cls) {
                if (f3225g < 10) {
                    objArr[0] = f3224f;
                    objArr[1] = iArr;
                    for (int i11 = (i10 << 1) - 1; i11 >= 2; i11--) {
                        objArr[i11] = null;
                    }
                    f3224f = objArr;
                    f3225g++;
                }
            }
        } else if (iArr.length == 4) {
            synchronized (cls) {
                if (f3223e < 10) {
                    objArr[0] = f3222d;
                    objArr[1] = iArr;
                    for (int i12 = (i10 << 1) - 1; i12 >= 2; i12--) {
                        objArr[i12] = null;
                    }
                    f3222d = objArr;
                    f3223e++;
                }
            }
        }
    }

    public void c(int i10) {
        int i11 = this.f3228c;
        int[] iArr = this.f3226a;
        if (iArr.length < i10) {
            Object[] objArr = this.f3227b;
            a(i10);
            if (this.f3228c > 0) {
                System.arraycopy(iArr, 0, this.f3226a, 0, i11);
                System.arraycopy(objArr, 0, this.f3227b, 0, i11 << 1);
            }
            d(iArr, objArr, i11);
        }
        if (this.f3228c != i11) {
            throw new ConcurrentModificationException();
        }
    }

    public void clear() {
        int i10 = this.f3228c;
        if (i10 > 0) {
            int[] iArr = this.f3226a;
            Object[] objArr = this.f3227b;
            this.f3226a = c.f3199a;
            this.f3227b = c.f3201c;
            this.f3228c = 0;
            d(iArr, objArr, i10);
        }
        if (this.f3228c > 0) {
            throw new ConcurrentModificationException();
        }
    }

    public boolean containsKey(@Nullable Object obj) {
        return f(obj) >= 0;
    }

    public boolean containsValue(Object obj) {
        return h(obj) >= 0;
    }

    /* access modifiers changed from: package-private */
    public int e(Object obj, int i10) {
        int i11 = this.f3228c;
        if (i11 == 0) {
            return -1;
        }
        int b10 = b(this.f3226a, i11, i10);
        if (b10 < 0 || obj.equals(this.f3227b[b10 << 1])) {
            return b10;
        }
        int i12 = b10 + 1;
        while (i12 < i11 && this.f3226a[i12] == i10) {
            if (obj.equals(this.f3227b[i12 << 1])) {
                return i12;
            }
            i12++;
        }
        int i13 = b10 - 1;
        while (i13 >= 0 && this.f3226a[i13] == i10) {
            if (obj.equals(this.f3227b[i13 << 1])) {
                return i13;
            }
            i13--;
        }
        return ~i12;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof g) {
            g gVar = (g) obj;
            if (size() != gVar.size()) {
                return false;
            }
            int i10 = 0;
            while (i10 < this.f3228c) {
                try {
                    Object i11 = i(i10);
                    Object m10 = m(i10);
                    Object obj2 = gVar.get(i11);
                    if (m10 == null) {
                        if (obj2 != null || !gVar.containsKey(i11)) {
                            return false;
                        }
                    } else if (!m10.equals(obj2)) {
                        return false;
                    }
                    i10++;
                } catch (ClassCastException | NullPointerException unused) {
                    return false;
                }
            }
            return true;
        }
        if (obj instanceof Map) {
            Map map = (Map) obj;
            if (size() != map.size()) {
                return false;
            }
            int i12 = 0;
            while (i12 < this.f3228c) {
                try {
                    Object i13 = i(i12);
                    Object m11 = m(i12);
                    Object obj3 = map.get(i13);
                    if (m11 == null) {
                        if (obj3 != null || !map.containsKey(i13)) {
                            return false;
                        }
                    } else if (!m11.equals(obj3)) {
                        return false;
                    }
                    i12++;
                } catch (ClassCastException | NullPointerException unused2) {
                }
            }
            return true;
        }
        return false;
    }

    public int f(@Nullable Object obj) {
        return obj == null ? g() : e(obj, obj.hashCode());
    }

    /* access modifiers changed from: package-private */
    public int g() {
        int i10 = this.f3228c;
        if (i10 == 0) {
            return -1;
        }
        int b10 = b(this.f3226a, i10, 0);
        if (b10 < 0 || this.f3227b[b10 << 1] == null) {
            return b10;
        }
        int i11 = b10 + 1;
        while (i11 < i10 && this.f3226a[i11] == 0) {
            if (this.f3227b[i11 << 1] == null) {
                return i11;
            }
            i11++;
        }
        int i12 = b10 - 1;
        while (i12 >= 0 && this.f3226a[i12] == 0) {
            if (this.f3227b[i12 << 1] == null) {
                return i12;
            }
            i12--;
        }
        return ~i11;
    }

    @Nullable
    public V get(Object obj) {
        return getOrDefault(obj, (Object) null);
    }

    public V getOrDefault(Object obj, V v10) {
        int f10 = f(obj);
        if (f10 >= 0) {
            return this.f3227b[(f10 << 1) + 1];
        }
        return v10;
    }

    /* access modifiers changed from: package-private */
    public int h(Object obj) {
        int i10 = this.f3228c * 2;
        Object[] objArr = this.f3227b;
        if (obj == null) {
            for (int i11 = 1; i11 < i10; i11 += 2) {
                if (objArr[i11] == null) {
                    return i11 >> 1;
                }
            }
            return -1;
        }
        for (int i12 = 1; i12 < i10; i12 += 2) {
            if (obj.equals(objArr[i12])) {
                return i12 >> 1;
            }
        }
        return -1;
    }

    public int hashCode() {
        int i10;
        int[] iArr = this.f3226a;
        Object[] objArr = this.f3227b;
        int i11 = this.f3228c;
        int i12 = 1;
        int i13 = 0;
        int i14 = 0;
        while (i13 < i11) {
            Object obj = objArr[i12];
            int i15 = iArr[i13];
            if (obj == null) {
                i10 = 0;
            } else {
                i10 = obj.hashCode();
            }
            i14 += i10 ^ i15;
            i13++;
            i12 += 2;
        }
        return i14;
    }

    public K i(int i10) {
        return this.f3227b[i10 << 1];
    }

    public boolean isEmpty() {
        return this.f3228c <= 0;
    }

    public void j(@NonNull g<? extends K, ? extends V> gVar) {
        int i10 = gVar.f3228c;
        c(this.f3228c + i10);
        if (this.f3228c != 0) {
            for (int i11 = 0; i11 < i10; i11++) {
                put(gVar.i(i11), gVar.m(i11));
            }
        } else if (i10 > 0) {
            System.arraycopy(gVar.f3226a, 0, this.f3226a, 0, i10);
            System.arraycopy(gVar.f3227b, 0, this.f3227b, 0, i10 << 1);
            this.f3228c = i10;
        }
    }

    public V k(int i10) {
        V[] vArr = this.f3227b;
        int i11 = i10 << 1;
        V v10 = vArr[i11 + 1];
        int i12 = this.f3228c;
        int i13 = 0;
        if (i12 <= 1) {
            d(this.f3226a, vArr, i12);
            this.f3226a = c.f3199a;
            this.f3227b = c.f3201c;
        } else {
            int i14 = i12 - 1;
            int[] iArr = this.f3226a;
            int i15 = 8;
            if (iArr.length <= 8 || i12 >= iArr.length / 3) {
                if (i10 < i14) {
                    int i16 = i10 + 1;
                    int i17 = i14 - i10;
                    System.arraycopy(iArr, i16, iArr, i10, i17);
                    Object[] objArr = this.f3227b;
                    System.arraycopy(objArr, i16 << 1, objArr, i11, i17 << 1);
                }
                Object[] objArr2 = this.f3227b;
                int i18 = i14 << 1;
                objArr2[i18] = null;
                objArr2[i18 + 1] = null;
            } else {
                if (i12 > 8) {
                    i15 = i12 + (i12 >> 1);
                }
                a(i15);
                if (i12 == this.f3228c) {
                    if (i10 > 0) {
                        System.arraycopy(iArr, 0, this.f3226a, 0, i10);
                        System.arraycopy(vArr, 0, this.f3227b, 0, i11);
                    }
                    if (i10 < i14) {
                        int i19 = i10 + 1;
                        int i20 = i14 - i10;
                        System.arraycopy(iArr, i19, this.f3226a, i10, i20);
                        System.arraycopy(vArr, i19 << 1, this.f3227b, i11, i20 << 1);
                    }
                } else {
                    throw new ConcurrentModificationException();
                }
            }
            i13 = i14;
        }
        if (i12 == this.f3228c) {
            this.f3228c = i13;
            return v10;
        }
        throw new ConcurrentModificationException();
    }

    public V l(int i10, V v10) {
        int i11 = (i10 << 1) + 1;
        V[] vArr = this.f3227b;
        V v11 = vArr[i11];
        vArr[i11] = v10;
        return v11;
    }

    public V m(int i10) {
        return this.f3227b[(i10 << 1) + 1];
    }

    @Nullable
    public V put(K k10, V v10) {
        int i10;
        int i11;
        int i12 = this.f3228c;
        if (k10 == null) {
            i11 = g();
            i10 = 0;
        } else {
            int hashCode = k10.hashCode();
            i10 = hashCode;
            i11 = e(k10, hashCode);
        }
        if (i11 >= 0) {
            int i13 = (i11 << 1) + 1;
            V[] vArr = this.f3227b;
            V v11 = vArr[i13];
            vArr[i13] = v10;
            return v11;
        }
        int i14 = ~i11;
        int[] iArr = this.f3226a;
        if (i12 >= iArr.length) {
            int i15 = 4;
            if (i12 >= 8) {
                i15 = (i12 >> 1) + i12;
            } else if (i12 >= 4) {
                i15 = 8;
            }
            Object[] objArr = this.f3227b;
            a(i15);
            if (i12 == this.f3228c) {
                int[] iArr2 = this.f3226a;
                if (iArr2.length > 0) {
                    System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                    System.arraycopy(objArr, 0, this.f3227b, 0, objArr.length);
                }
                d(iArr, objArr, i12);
            } else {
                throw new ConcurrentModificationException();
            }
        }
        if (i14 < i12) {
            int[] iArr3 = this.f3226a;
            int i16 = i14 + 1;
            System.arraycopy(iArr3, i14, iArr3, i16, i12 - i14);
            Object[] objArr2 = this.f3227b;
            System.arraycopy(objArr2, i14 << 1, objArr2, i16 << 1, (this.f3228c - i14) << 1);
        }
        int i17 = this.f3228c;
        if (i12 == i17) {
            int[] iArr4 = this.f3226a;
            if (i14 < iArr4.length) {
                iArr4[i14] = i10;
                Object[] objArr3 = this.f3227b;
                int i18 = i14 << 1;
                objArr3[i18] = k10;
                objArr3[i18 + 1] = v10;
                this.f3228c = i17 + 1;
                return null;
            }
        }
        throw new ConcurrentModificationException();
    }

    @Nullable
    public V putIfAbsent(K k10, V v10) {
        V v11 = get(k10);
        if (v11 == null) {
            return put(k10, v10);
        }
        return v11;
    }

    @Nullable
    public V remove(Object obj) {
        int f10 = f(obj);
        if (f10 >= 0) {
            return k(f10);
        }
        return null;
    }

    @Nullable
    public V replace(K k10, V v10) {
        int f10 = f(k10);
        if (f10 >= 0) {
            return l(f10, v10);
        }
        return null;
    }

    public int size() {
        return this.f3228c;
    }

    public String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder(this.f3228c * 28);
        sb2.append('{');
        for (int i10 = 0; i10 < this.f3228c; i10++) {
            if (i10 > 0) {
                sb2.append(", ");
            }
            Object i11 = i(i10);
            if (i11 != this) {
                sb2.append(i11);
            } else {
                sb2.append("(this Map)");
            }
            sb2.append('=');
            Object m10 = m(i10);
            if (m10 != this) {
                sb2.append(m10);
            } else {
                sb2.append("(this Map)");
            }
        }
        sb2.append('}');
        return sb2.toString();
    }

    public boolean remove(Object obj, Object obj2) {
        int f10 = f(obj);
        if (f10 < 0) {
            return false;
        }
        Object m10 = m(f10);
        if (obj2 != m10 && (obj2 == null || !obj2.equals(m10))) {
            return false;
        }
        k(f10);
        return true;
    }

    public boolean replace(K k10, V v10, V v11) {
        int f10 = f(k10);
        if (f10 < 0) {
            return false;
        }
        V m10 = m(f10);
        if (m10 != v10 && (v10 == null || !v10.equals(m10))) {
            return false;
        }
        l(f10, v11);
        return true;
    }

    public g(int i10) {
        if (i10 == 0) {
            this.f3226a = c.f3199a;
            this.f3227b = c.f3201c;
        } else {
            a(i10);
        }
        this.f3228c = 0;
    }

    public g(g<K, V> gVar) {
        this();
        if (gVar != null) {
            j(gVar);
        }
    }
}
