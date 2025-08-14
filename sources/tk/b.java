package tk;

import java.io.NotSerializableException;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import kotlin.collections.c;
import kotlin.collections.e;
import kotlin.collections.h;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class b<E> extends e<E> implements RandomAccess, Serializable {
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private static final a f40013g = new a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private static final b f40014h;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public E[] f40015a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public int f40016b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public int f40017c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f40018d;

    /* renamed from: e  reason: collision with root package name */
    private final b<E> f40019e;

    /* renamed from: f  reason: collision with root package name */
    private final b<E> f40020f;

    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* renamed from: tk.b$b  reason: collision with other inner class name */
    private static final class C0697b<E> implements ListIterator<E>, dl.a {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final b<E> f40021a;

        /* renamed from: b  reason: collision with root package name */
        private int f40022b;

        /* renamed from: c  reason: collision with root package name */
        private int f40023c = -1;

        public C0697b(@NotNull b<E> bVar, int i10) {
            this.f40021a = bVar;
            this.f40022b = i10;
        }

        public void add(E e10) {
            b<E> bVar = this.f40021a;
            int i10 = this.f40022b;
            this.f40022b = i10 + 1;
            bVar.add(i10, e10);
            this.f40023c = -1;
        }

        public boolean hasNext() {
            return this.f40022b < this.f40021a.f40017c;
        }

        public boolean hasPrevious() {
            return this.f40022b > 0;
        }

        public E next() {
            if (this.f40022b < this.f40021a.f40017c) {
                int i10 = this.f40022b;
                this.f40022b = i10 + 1;
                this.f40023c = i10;
                return this.f40021a.f40015a[this.f40021a.f40016b + this.f40023c];
            }
            throw new NoSuchElementException();
        }

        public int nextIndex() {
            return this.f40022b;
        }

        public E previous() {
            int i10 = this.f40022b;
            if (i10 > 0) {
                int i11 = i10 - 1;
                this.f40022b = i11;
                this.f40023c = i11;
                return this.f40021a.f40015a[this.f40021a.f40016b + this.f40023c];
            }
            throw new NoSuchElementException();
        }

        public int previousIndex() {
            return this.f40022b - 1;
        }

        public void remove() {
            boolean z10;
            int i10 = this.f40023c;
            if (i10 != -1) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                this.f40021a.remove(i10);
                this.f40022b = this.f40023c;
                this.f40023c = -1;
                return;
            }
            throw new IllegalStateException("Call next() or previous() before removing element from the iterator.".toString());
        }

        public void set(E e10) {
            boolean z10;
            int i10 = this.f40023c;
            if (i10 != -1) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                this.f40021a.set(i10, e10);
                return;
            }
            throw new IllegalStateException("Call next() or previous() before replacing element from the iterator.".toString());
        }
    }

    static {
        b bVar = new b(0);
        bVar.f40018d = true;
        f40014h = bVar;
    }

    private b(E[] eArr, int i10, int i11, boolean z10, b<E> bVar, b<E> bVar2) {
        this.f40015a = eArr;
        this.f40016b = i10;
        this.f40017c = i11;
        this.f40018d = z10;
        this.f40019e = bVar;
        this.f40020f = bVar2;
    }

    private final void g(int i10, Collection<? extends E> collection, int i11) {
        b<E> bVar = this.f40019e;
        if (bVar != null) {
            bVar.g(i10, collection, i11);
            this.f40015a = this.f40019e.f40015a;
            this.f40017c += i11;
            return;
        }
        o(i10, i11);
        Iterator<? extends E> it = collection.iterator();
        for (int i12 = 0; i12 < i11; i12++) {
            this.f40015a[i10 + i12] = it.next();
        }
    }

    private final void h(int i10, E e10) {
        b<E> bVar = this.f40019e;
        if (bVar != null) {
            bVar.h(i10, e10);
            this.f40015a = this.f40019e.f40015a;
            this.f40017c++;
            return;
        }
        o(i10, 1);
        this.f40015a[i10] = e10;
    }

    private final void j() {
        if (q()) {
            throw new UnsupportedOperationException();
        }
    }

    private final boolean k(List<?> list) {
        return c.h(this.f40015a, this.f40016b, this.f40017c, list);
    }

    private final void l(int i10) {
        if (this.f40019e != null) {
            throw new IllegalStateException();
        } else if (i10 >= 0) {
            E[] eArr = this.f40015a;
            if (i10 > eArr.length) {
                this.f40015a = c.e(this.f40015a, h.f39088d.a(eArr.length, i10));
            }
        } else {
            throw new OutOfMemoryError();
        }
    }

    private final void n(int i10) {
        l(this.f40017c + i10);
    }

    private final void o(int i10, int i11) {
        n(i11);
        E[] eArr = this.f40015a;
        Object[] unused = l.f(eArr, eArr, i10 + i11, i10, this.f40016b + this.f40017c);
        this.f40017c += i11;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0004, code lost:
        r0 = r1.f40020f;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final boolean q() {
        /*
            r1 = this;
            boolean r0 = r1.f40018d
            if (r0 != 0) goto L_0x000f
            tk.b<E> r0 = r1.f40020f
            if (r0 == 0) goto L_0x000d
            boolean r0 = r0.f40018d
            if (r0 == 0) goto L_0x000d
            goto L_0x000f
        L_0x000d:
            r0 = 0
            goto L_0x0010
        L_0x000f:
            r0 = 1
        L_0x0010:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: tk.b.q():boolean");
    }

    private final E r(int i10) {
        b<E> bVar = this.f40019e;
        if (bVar != null) {
            this.f40017c--;
            return bVar.r(i10);
        }
        E[] eArr = this.f40015a;
        E e10 = eArr[i10];
        Object[] unused = l.f(eArr, eArr, i10, i10 + 1, this.f40016b + this.f40017c);
        c.f(this.f40015a, (this.f40016b + this.f40017c) - 1);
        this.f40017c--;
        return e10;
    }

    private final void s(int i10, int i11) {
        b<E> bVar = this.f40019e;
        if (bVar != null) {
            bVar.s(i10, i11);
        } else {
            E[] eArr = this.f40015a;
            Object[] unused = l.f(eArr, eArr, i10, i10 + i11, this.f40017c);
            E[] eArr2 = this.f40015a;
            int i12 = this.f40017c;
            c.g(eArr2, i12 - i11, i12);
        }
        this.f40017c -= i11;
    }

    private final int t(int i10, int i11, Collection<? extends E> collection, boolean z10) {
        b<E> bVar = this.f40019e;
        if (bVar != null) {
            int t10 = bVar.t(i10, i11, collection, z10);
            this.f40017c -= t10;
            return t10;
        }
        int i12 = 0;
        int i13 = 0;
        while (i12 < i11) {
            int i14 = i10 + i12;
            if (collection.contains(this.f40015a[i14]) == z10) {
                E[] eArr = this.f40015a;
                i12++;
                eArr[i13 + i10] = eArr[i14];
                i13++;
            } else {
                i12++;
            }
        }
        int i15 = i11 - i13;
        E[] eArr2 = this.f40015a;
        Object[] unused = l.f(eArr2, eArr2, i10 + i13, i11 + i10, this.f40017c);
        E[] eArr3 = this.f40015a;
        int i16 = this.f40017c;
        c.g(eArr3, i16 - i15, i16);
        this.f40017c -= i15;
        return i15;
    }

    private final Object writeReplace() {
        if (q()) {
            return new h(this, 0);
        }
        throw new NotSerializableException("The list cannot be serialized while it is being built.");
    }

    public boolean add(E e10) {
        j();
        h(this.f40016b + this.f40017c, e10);
        return true;
    }

    public boolean addAll(@NotNull Collection<? extends E> collection) {
        j();
        int size = collection.size();
        g(this.f40016b + this.f40017c, collection, size);
        return size > 0;
    }

    public int b() {
        return this.f40017c;
    }

    public E c(int i10) {
        j();
        c.f39074a.b(i10, this.f40017c);
        return r(this.f40016b + i10);
    }

    public void clear() {
        j();
        s(this.f40016b, this.f40017c);
    }

    public boolean equals(Object obj) {
        return obj == this || ((obj instanceof List) && k((List) obj));
    }

    public E get(int i10) {
        c.f39074a.b(i10, this.f40017c);
        return this.f40015a[this.f40016b + i10];
    }

    public int hashCode() {
        return c.i(this.f40015a, this.f40016b, this.f40017c);
    }

    @NotNull
    public final List<E> i() {
        if (this.f40019e == null) {
            j();
            this.f40018d = true;
            if (this.f40017c > 0) {
                return this;
            }
            return f40014h;
        }
        throw new IllegalStateException();
    }

    public int indexOf(Object obj) {
        for (int i10 = 0; i10 < this.f40017c; i10++) {
            if (Intrinsics.a(this.f40015a[this.f40016b + i10], obj)) {
                return i10;
            }
        }
        return -1;
    }

    public boolean isEmpty() {
        return this.f40017c == 0;
    }

    @NotNull
    public Iterator<E> iterator() {
        return new C0697b(this, 0);
    }

    public int lastIndexOf(Object obj) {
        for (int i10 = this.f40017c - 1; i10 >= 0; i10--) {
            if (Intrinsics.a(this.f40015a[this.f40016b + i10], obj)) {
                return i10;
            }
        }
        return -1;
    }

    @NotNull
    public ListIterator<E> listIterator() {
        return new C0697b(this, 0);
    }

    public boolean remove(Object obj) {
        j();
        int indexOf = indexOf(obj);
        if (indexOf >= 0) {
            remove(indexOf);
        }
        if (indexOf >= 0) {
            return true;
        }
        return false;
    }

    public boolean removeAll(@NotNull Collection<? extends Object> collection) {
        j();
        if (t(this.f40016b, this.f40017c, collection, false) > 0) {
            return true;
        }
        return false;
    }

    public boolean retainAll(@NotNull Collection<? extends Object> collection) {
        j();
        if (t(this.f40016b, this.f40017c, collection, true) > 0) {
            return true;
        }
        return false;
    }

    public E set(int i10, E e10) {
        j();
        c.f39074a.b(i10, this.f40017c);
        E[] eArr = this.f40015a;
        int i11 = this.f40016b;
        E e11 = eArr[i11 + i10];
        eArr[i11 + i10] = e10;
        return e11;
    }

    @NotNull
    public List<E> subList(int i10, int i11) {
        b<E> bVar;
        c.f39074a.d(i10, i11, this.f40017c);
        E[] eArr = this.f40015a;
        int i12 = this.f40016b + i10;
        int i13 = i11 - i10;
        boolean z10 = this.f40018d;
        b<E> bVar2 = this.f40020f;
        if (bVar2 == null) {
            bVar = this;
        } else {
            bVar = bVar2;
        }
        return new b(eArr, i12, i13, z10, this, bVar);
    }

    @NotNull
    public <T> T[] toArray(@NotNull T[] tArr) {
        int length = tArr.length;
        int i10 = this.f40017c;
        if (length < i10) {
            E[] eArr = this.f40015a;
            int i11 = this.f40016b;
            return Arrays.copyOfRange(eArr, i11, i10 + i11, tArr.getClass());
        }
        E[] eArr2 = this.f40015a;
        int i12 = this.f40016b;
        Object[] unused = l.f(eArr2, tArr, 0, i12, i10 + i12);
        int length2 = tArr.length;
        int i13 = this.f40017c;
        if (length2 > i13) {
            tArr[i13] = null;
        }
        return tArr;
    }

    @NotNull
    public String toString() {
        return c.j(this.f40015a, this.f40016b, this.f40017c);
    }

    @NotNull
    public ListIterator<E> listIterator(int i10) {
        c.f39074a.c(i10, this.f40017c);
        return new C0697b(this, i10);
    }

    public void add(int i10, E e10) {
        j();
        c.f39074a.c(i10, this.f40017c);
        h(this.f40016b + i10, e10);
    }

    public boolean addAll(int i10, @NotNull Collection<? extends E> collection) {
        j();
        c.f39074a.c(i10, this.f40017c);
        int size = collection.size();
        g(this.f40016b + i10, collection, size);
        return size > 0;
    }

    @NotNull
    public Object[] toArray() {
        E[] eArr = this.f40015a;
        int i10 = this.f40016b;
        return l.j(eArr, i10, this.f40017c + i10);
    }

    public b() {
        this(10);
    }

    public b(int i10) {
        this(c.d(i10), 0, 0, false, (b) null, (b) null);
    }
}
