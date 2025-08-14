package androidx.collection;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

public final class b<E> implements Collection<E>, Set<E> {

    /* renamed from: e  reason: collision with root package name */
    private static final int[] f3188e = new int[0];

    /* renamed from: f  reason: collision with root package name */
    private static final Object[] f3189f = new Object[0];
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    private static Object[] f3190g;

    /* renamed from: h  reason: collision with root package name */
    private static int f3191h;
    @Nullable

    /* renamed from: i  reason: collision with root package name */
    private static Object[] f3192i;

    /* renamed from: j  reason: collision with root package name */
    private static int f3193j;

    /* renamed from: a  reason: collision with root package name */
    private int[] f3194a;

    /* renamed from: b  reason: collision with root package name */
    Object[] f3195b;

    /* renamed from: c  reason: collision with root package name */
    int f3196c;

    /* renamed from: d  reason: collision with root package name */
    private f<E, E> f3197d;

    class a extends f<E, E> {
        a() {
        }

        /* access modifiers changed from: protected */
        public void a() {
            b.this.clear();
        }

        /* access modifiers changed from: protected */
        public Object b(int i10, int i11) {
            return b.this.f3195b[i10];
        }

        /* access modifiers changed from: protected */
        public Map<E, E> c() {
            throw new UnsupportedOperationException("not a map");
        }

        /* access modifiers changed from: protected */
        public int d() {
            return b.this.f3196c;
        }

        /* access modifiers changed from: protected */
        public int e(Object obj) {
            return b.this.indexOf(obj);
        }

        /* access modifiers changed from: protected */
        public int f(Object obj) {
            return b.this.indexOf(obj);
        }

        /* access modifiers changed from: protected */
        public void g(E e10, E e11) {
            b.this.add(e10);
        }

        /* access modifiers changed from: protected */
        public void h(int i10) {
            b.this.h(i10);
        }

        /* access modifiers changed from: protected */
        public E i(int i10, E e10) {
            throw new UnsupportedOperationException("not a map");
        }
    }

    public b() {
        this(0);
    }

    private void b(int i10) {
        if (i10 == 8) {
            synchronized (b.class) {
                Object[] objArr = f3192i;
                if (objArr != null) {
                    this.f3195b = objArr;
                    f3192i = (Object[]) objArr[0];
                    this.f3194a = (int[]) objArr[1];
                    objArr[1] = null;
                    objArr[0] = null;
                    f3193j--;
                    return;
                }
            }
        } else if (i10 == 4) {
            synchronized (b.class) {
                Object[] objArr2 = f3190g;
                if (objArr2 != null) {
                    this.f3195b = objArr2;
                    f3190g = (Object[]) objArr2[0];
                    this.f3194a = (int[]) objArr2[1];
                    objArr2[1] = null;
                    objArr2[0] = null;
                    f3191h--;
                    return;
                }
            }
        }
        this.f3194a = new int[i10];
        this.f3195b = new Object[i10];
    }

    private static void d(int[] iArr, Object[] objArr, int i10) {
        if (iArr.length == 8) {
            synchronized (b.class) {
                if (f3193j < 10) {
                    objArr[0] = f3192i;
                    objArr[1] = iArr;
                    for (int i11 = i10 - 1; i11 >= 2; i11--) {
                        objArr[i11] = null;
                    }
                    f3192i = objArr;
                    f3193j++;
                }
            }
        } else if (iArr.length == 4) {
            synchronized (b.class) {
                if (f3191h < 10) {
                    objArr[0] = f3190g;
                    objArr[1] = iArr;
                    for (int i12 = i10 - 1; i12 >= 2; i12--) {
                        objArr[i12] = null;
                    }
                    f3190g = objArr;
                    f3191h++;
                }
            }
        }
    }

    private f<E, E> e() {
        if (this.f3197d == null) {
            this.f3197d = new a();
        }
        return this.f3197d;
    }

    private int f(Object obj, int i10) {
        int i11 = this.f3196c;
        if (i11 == 0) {
            return -1;
        }
        int a10 = c.a(this.f3194a, i11, i10);
        if (a10 < 0 || obj.equals(this.f3195b[a10])) {
            return a10;
        }
        int i12 = a10 + 1;
        while (i12 < i11 && this.f3194a[i12] == i10) {
            if (obj.equals(this.f3195b[i12])) {
                return i12;
            }
            i12++;
        }
        int i13 = a10 - 1;
        while (i13 >= 0 && this.f3194a[i13] == i10) {
            if (obj.equals(this.f3195b[i13])) {
                return i13;
            }
            i13--;
        }
        return ~i12;
    }

    private int g() {
        int i10 = this.f3196c;
        if (i10 == 0) {
            return -1;
        }
        int a10 = c.a(this.f3194a, i10, 0);
        if (a10 < 0 || this.f3195b[a10] == null) {
            return a10;
        }
        int i11 = a10 + 1;
        while (i11 < i10 && this.f3194a[i11] == 0) {
            if (this.f3195b[i11] == null) {
                return i11;
            }
            i11++;
        }
        int i12 = a10 - 1;
        while (i12 >= 0 && this.f3194a[i12] == 0) {
            if (this.f3195b[i12] == null) {
                return i12;
            }
            i12--;
        }
        return ~i11;
    }

    public boolean add(@Nullable E e10) {
        int i10;
        int i11;
        if (e10 == null) {
            i11 = g();
            i10 = 0;
        } else {
            int hashCode = e10.hashCode();
            i10 = hashCode;
            i11 = f(e10, hashCode);
        }
        if (i11 >= 0) {
            return false;
        }
        int i12 = ~i11;
        int i13 = this.f3196c;
        int[] iArr = this.f3194a;
        if (i13 >= iArr.length) {
            int i14 = 4;
            if (i13 >= 8) {
                i14 = (i13 >> 1) + i13;
            } else if (i13 >= 4) {
                i14 = 8;
            }
            Object[] objArr = this.f3195b;
            b(i14);
            int[] iArr2 = this.f3194a;
            if (iArr2.length > 0) {
                System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                System.arraycopy(objArr, 0, this.f3195b, 0, objArr.length);
            }
            d(iArr, objArr, this.f3196c);
        }
        int i15 = this.f3196c;
        if (i12 < i15) {
            int[] iArr3 = this.f3194a;
            int i16 = i12 + 1;
            System.arraycopy(iArr3, i12, iArr3, i16, i15 - i12);
            Object[] objArr2 = this.f3195b;
            System.arraycopy(objArr2, i12, objArr2, i16, this.f3196c - i12);
        }
        this.f3194a[i12] = i10;
        this.f3195b[i12] = e10;
        this.f3196c++;
        return true;
    }

    public boolean addAll(@NonNull Collection<? extends E> collection) {
        c(this.f3196c + collection.size());
        boolean z10 = false;
        for (Object add : collection) {
            z10 |= add(add);
        }
        return z10;
    }

    public void c(int i10) {
        int[] iArr = this.f3194a;
        if (iArr.length < i10) {
            Object[] objArr = this.f3195b;
            b(i10);
            int i11 = this.f3196c;
            if (i11 > 0) {
                System.arraycopy(iArr, 0, this.f3194a, 0, i11);
                System.arraycopy(objArr, 0, this.f3195b, 0, this.f3196c);
            }
            d(iArr, objArr, this.f3196c);
        }
    }

    public void clear() {
        int i10 = this.f3196c;
        if (i10 != 0) {
            d(this.f3194a, this.f3195b, i10);
            this.f3194a = f3188e;
            this.f3195b = f3189f;
            this.f3196c = 0;
        }
    }

    public boolean contains(@Nullable Object obj) {
        return indexOf(obj) >= 0;
    }

    public boolean containsAll(@NonNull Collection<?> collection) {
        for (Object contains : collection) {
            if (!contains(contains)) {
                return false;
            }
        }
        return true;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            if (size() != set.size()) {
                return false;
            }
            int i10 = 0;
            while (i10 < this.f3196c) {
                try {
                    if (!set.contains(i(i10))) {
                        return false;
                    }
                    i10++;
                } catch (ClassCastException | NullPointerException unused) {
                }
            }
            return true;
        }
        return false;
    }

    public E h(int i10) {
        E[] eArr = this.f3195b;
        E e10 = eArr[i10];
        int i11 = this.f3196c;
        if (i11 <= 1) {
            d(this.f3194a, eArr, i11);
            this.f3194a = f3188e;
            this.f3195b = f3189f;
            this.f3196c = 0;
        } else {
            int[] iArr = this.f3194a;
            int i12 = 8;
            if (iArr.length <= 8 || i11 >= iArr.length / 3) {
                int i13 = i11 - 1;
                this.f3196c = i13;
                if (i10 < i13) {
                    int i14 = i10 + 1;
                    System.arraycopy(iArr, i14, iArr, i10, i13 - i10);
                    Object[] objArr = this.f3195b;
                    System.arraycopy(objArr, i14, objArr, i10, this.f3196c - i10);
                }
                this.f3195b[this.f3196c] = null;
            } else {
                if (i11 > 8) {
                    i12 = i11 + (i11 >> 1);
                }
                b(i12);
                this.f3196c--;
                if (i10 > 0) {
                    System.arraycopy(iArr, 0, this.f3194a, 0, i10);
                    System.arraycopy(eArr, 0, this.f3195b, 0, i10);
                }
                int i15 = this.f3196c;
                if (i10 < i15) {
                    int i16 = i10 + 1;
                    System.arraycopy(iArr, i16, this.f3194a, i10, i15 - i10);
                    System.arraycopy(eArr, i16, this.f3195b, i10, this.f3196c - i10);
                }
            }
        }
        return e10;
    }

    public int hashCode() {
        int[] iArr = this.f3194a;
        int i10 = this.f3196c;
        int i11 = 0;
        for (int i12 = 0; i12 < i10; i12++) {
            i11 += iArr[i12];
        }
        return i11;
    }

    @Nullable
    public E i(int i10) {
        return this.f3195b[i10];
    }

    public int indexOf(@Nullable Object obj) {
        return obj == null ? g() : f(obj, obj.hashCode());
    }

    public boolean isEmpty() {
        return this.f3196c <= 0;
    }

    public Iterator<E> iterator() {
        return e().m().iterator();
    }

    public boolean remove(@Nullable Object obj) {
        int indexOf = indexOf(obj);
        if (indexOf < 0) {
            return false;
        }
        h(indexOf);
        return true;
    }

    public boolean removeAll(@NonNull Collection<?> collection) {
        boolean z10 = false;
        for (Object remove : collection) {
            z10 |= remove(remove);
        }
        return z10;
    }

    public boolean retainAll(@NonNull Collection<?> collection) {
        boolean z10 = false;
        for (int i10 = this.f3196c - 1; i10 >= 0; i10--) {
            if (!collection.contains(this.f3195b[i10])) {
                h(i10);
                z10 = true;
            }
        }
        return z10;
    }

    public int size() {
        return this.f3196c;
    }

    @NonNull
    public Object[] toArray() {
        int i10 = this.f3196c;
        Object[] objArr = new Object[i10];
        System.arraycopy(this.f3195b, 0, objArr, 0, i10);
        return objArr;
    }

    public String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder(this.f3196c * 14);
        sb2.append('{');
        for (int i10 = 0; i10 < this.f3196c; i10++) {
            if (i10 > 0) {
                sb2.append(", ");
            }
            Object i11 = i(i10);
            if (i11 != this) {
                sb2.append(i11);
            } else {
                sb2.append("(this Set)");
            }
        }
        sb2.append('}');
        return sb2.toString();
    }

    public b(int i10) {
        if (i10 == 0) {
            this.f3194a = f3188e;
            this.f3195b = f3189f;
        } else {
            b(i10);
        }
        this.f3196c = 0;
    }

    @NonNull
    public <T> T[] toArray(@NonNull T[] tArr) {
        if (tArr.length < this.f3196c) {
            tArr = (Object[]) Array.newInstance(tArr.getClass().getComponentType(), this.f3196c);
        }
        System.arraycopy(this.f3195b, 0, tArr, 0, this.f3196c);
        int length = tArr.length;
        int i10 = this.f3196c;
        if (length > i10) {
            tArr[i10] = null;
        }
        return tArr;
    }
}
