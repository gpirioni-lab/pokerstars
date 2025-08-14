package kotlin.collections;

import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class h<E> extends e<E> {
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public static final a f39088d = new a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private static final Object[] f39089e = new Object[0];

    /* renamed from: a  reason: collision with root package name */
    private int f39090a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private Object[] f39091b = f39089e;

    /* renamed from: c  reason: collision with root package name */
    private int f39092c;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int a(int i10, int i11) {
            int i12 = i10 + (i10 >> 1);
            if (i12 - i11 < 0) {
                i12 = i11;
            }
            return i12 - 2147483639 > 0 ? i11 > 2147483639 ? Integer.MAX_VALUE : 2147483639 : i12;
        }
    }

    private final void d(int i10, Collection<? extends E> collection) {
        Iterator<? extends E> it = collection.iterator();
        int length = this.f39091b.length;
        while (i10 < length && it.hasNext()) {
            this.f39091b[i10] = it.next();
            i10++;
        }
        int i11 = this.f39090a;
        for (int i12 = 0; i12 < i11 && it.hasNext(); i12++) {
            this.f39091b[i12] = it.next();
        }
        this.f39092c = size() + collection.size();
    }

    private final void e(int i10) {
        Object[] objArr = new Object[i10];
        Object[] objArr2 = this.f39091b;
        Object[] unused = l.f(objArr2, objArr, 0, this.f39090a, objArr2.length);
        Object[] objArr3 = this.f39091b;
        int length = objArr3.length;
        int i11 = this.f39090a;
        Object[] unused2 = l.f(objArr3, objArr, length - i11, 0, i11);
        this.f39090a = 0;
        this.f39091b = objArr;
    }

    private final int f(int i10) {
        return i10 == 0 ? m.K(this.f39091b) : i10 - 1;
    }

    private final void g(int i10) {
        if (i10 >= 0) {
            Object[] objArr = this.f39091b;
            if (i10 > objArr.length) {
                if (objArr == f39089e) {
                    this.f39091b = new Object[m.d(i10, 10)];
                } else {
                    e(f39088d.a(objArr.length, i10));
                }
            }
        } else {
            throw new IllegalStateException("Deque is too big.");
        }
    }

    private final int h(int i10) {
        if (i10 == m.K(this.f39091b)) {
            return 0;
        }
        return i10 + 1;
    }

    private final int i(int i10) {
        return i10 < 0 ? i10 + this.f39091b.length : i10;
    }

    private final int j(int i10) {
        Object[] objArr = this.f39091b;
        return i10 >= objArr.length ? i10 - objArr.length : i10;
    }

    public boolean add(E e10) {
        addLast(e10);
        return true;
    }

    public boolean addAll(@NotNull Collection<? extends E> collection) {
        if (collection.isEmpty()) {
            return false;
        }
        g(size() + collection.size());
        d(j(this.f39090a + size()), collection);
        return true;
    }

    public final void addFirst(E e10) {
        g(size() + 1);
        int f10 = f(this.f39090a);
        this.f39090a = f10;
        this.f39091b[f10] = e10;
        this.f39092c = size() + 1;
    }

    public final void addLast(E e10) {
        g(size() + 1);
        this.f39091b[j(this.f39090a + size())] = e10;
        this.f39092c = size() + 1;
    }

    public int b() {
        return this.f39092c;
    }

    public E c(int i10) {
        c.f39074a.b(i10, size());
        if (i10 == r.l(this)) {
            return removeLast();
        }
        if (i10 == 0) {
            return removeFirst();
        }
        int j10 = j(this.f39090a + i10);
        E e10 = this.f39091b[j10];
        if (i10 < (size() >> 1)) {
            int i11 = this.f39090a;
            if (j10 >= i11) {
                Object[] objArr = this.f39091b;
                Object[] unused = l.f(objArr, objArr, i11 + 1, i11, j10);
            } else {
                Object[] objArr2 = this.f39091b;
                Object[] unused2 = l.f(objArr2, objArr2, 1, 0, j10);
                Object[] objArr3 = this.f39091b;
                objArr3[0] = objArr3[objArr3.length - 1];
                int i12 = this.f39090a;
                Object[] unused3 = l.f(objArr3, objArr3, i12 + 1, i12, objArr3.length - 1);
            }
            Object[] objArr4 = this.f39091b;
            int i13 = this.f39090a;
            objArr4[i13] = null;
            this.f39090a = h(i13);
        } else {
            int j11 = j(this.f39090a + r.l(this));
            if (j10 <= j11) {
                Object[] objArr5 = this.f39091b;
                Object[] unused4 = l.f(objArr5, objArr5, j10, j10 + 1, j11 + 1);
            } else {
                Object[] objArr6 = this.f39091b;
                Object[] unused5 = l.f(objArr6, objArr6, j10, j10 + 1, objArr6.length);
                Object[] objArr7 = this.f39091b;
                objArr7[objArr7.length - 1] = objArr7[0];
                Object[] unused6 = l.f(objArr7, objArr7, 0, 1, j11 + 1);
            }
            this.f39091b[j11] = null;
        }
        this.f39092c = size() - 1;
        return e10;
    }

    public void clear() {
        int j10 = j(this.f39090a + size());
        int i10 = this.f39090a;
        if (i10 < j10) {
            l.l(this.f39091b, null, i10, j10);
        } else if (!isEmpty()) {
            Object[] objArr = this.f39091b;
            l.l(objArr, null, this.f39090a, objArr.length);
            l.l(this.f39091b, null, 0, j10);
        }
        this.f39090a = 0;
        this.f39092c = 0;
    }

    public boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public E get(int i10) {
        c.f39074a.b(i10, size());
        return this.f39091b[j(this.f39090a + i10)];
    }

    public int indexOf(Object obj) {
        int i10;
        int j10 = j(this.f39090a + size());
        int i11 = this.f39090a;
        if (i11 < j10) {
            while (i11 < j10) {
                if (Intrinsics.a(obj, this.f39091b[i11])) {
                    i10 = this.f39090a;
                } else {
                    i11++;
                }
            }
            return -1;
        } else if (i11 < j10) {
            return -1;
        } else {
            int length = this.f39091b.length;
            while (true) {
                if (i11 >= length) {
                    int i12 = 0;
                    while (i12 < j10) {
                        if (Intrinsics.a(obj, this.f39091b[i12])) {
                            i11 = i12 + this.f39091b.length;
                            i10 = this.f39090a;
                        } else {
                            i12++;
                        }
                    }
                    return -1;
                } else if (Intrinsics.a(obj, this.f39091b[i11])) {
                    i10 = this.f39090a;
                    break;
                } else {
                    i11++;
                }
            }
        }
        return i11 - i10;
    }

    public boolean isEmpty() {
        return size() == 0;
    }

    public final E k() {
        if (isEmpty()) {
            return null;
        }
        return removeFirst();
    }

    public final E l() {
        if (isEmpty()) {
            return null;
        }
        return removeLast();
    }

    public int lastIndexOf(Object obj) {
        int i10;
        int i11;
        int j10 = j(this.f39090a + size());
        int i12 = this.f39090a;
        if (i12 < j10) {
            i10 = j10 - 1;
            if (i12 <= i10) {
                while (!Intrinsics.a(obj, this.f39091b[i10])) {
                    if (i10 != i12) {
                        i10--;
                    }
                }
                i11 = this.f39090a;
            }
            return -1;
        }
        if (i12 > j10) {
            int i13 = j10 - 1;
            while (true) {
                if (-1 >= i13) {
                    int K = m.K(this.f39091b);
                    int i14 = this.f39090a;
                    if (i14 <= K) {
                        while (!Intrinsics.a(obj, this.f39091b[i10])) {
                            if (i10 != i14) {
                                K = i10 - 1;
                            }
                        }
                        i11 = this.f39090a;
                    }
                } else if (Intrinsics.a(obj, this.f39091b[i13])) {
                    i10 = i13 + this.f39091b.length;
                    i11 = this.f39090a;
                    break;
                } else {
                    i13--;
                }
            }
        }
        return -1;
        return i10 - i11;
    }

    public boolean remove(Object obj) {
        int indexOf = indexOf(obj);
        if (indexOf == -1) {
            return false;
        }
        remove(indexOf);
        return true;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v1, resolved type: boolean} */
    /* JADX WARNING: type inference failed for: r1v0 */
    /* JADX WARNING: type inference failed for: r1v2 */
    /* JADX WARNING: type inference failed for: r1v3, types: [int] */
    /* JADX WARNING: type inference failed for: r1v4 */
    /* JADX WARNING: type inference failed for: r1v6 */
    /* JADX WARNING: type inference failed for: r1v9 */
    /* JADX WARNING: type inference failed for: r1v10 */
    /* JADX WARNING: type inference failed for: r1v12 */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean removeAll(@org.jetbrains.annotations.NotNull java.util.Collection<? extends java.lang.Object> r12) {
        /*
            r11 = this;
            boolean r0 = r11.isEmpty()
            r1 = 0
            if (r0 != 0) goto L_0x0091
            java.lang.Object[] r0 = r11.f39091b
            int r0 = r0.length
            r2 = 1
            if (r0 != 0) goto L_0x000f
            r0 = 1
            goto L_0x0010
        L_0x000f:
            r0 = 0
        L_0x0010:
            if (r0 == 0) goto L_0x0014
            goto L_0x0091
        L_0x0014:
            int r0 = r11.f39090a
            int r3 = r11.size()
            int r0 = r0 + r3
            int r0 = r11.j(r0)
            int r3 = r11.f39090a
            r4 = 0
            if (r3 >= r0) goto L_0x0044
            r5 = r3
        L_0x0025:
            if (r3 >= r0) goto L_0x003e
            java.lang.Object[] r6 = r11.f39091b
            r6 = r6[r3]
            boolean r7 = r12.contains(r6)
            r7 = r7 ^ r2
            if (r7 == 0) goto L_0x003a
            java.lang.Object[] r7 = r11.f39091b
            int r8 = r5 + 1
            r7[r5] = r6
            r5 = r8
            goto L_0x003b
        L_0x003a:
            r1 = 1
        L_0x003b:
            int r3 = r3 + 1
            goto L_0x0025
        L_0x003e:
            java.lang.Object[] r12 = r11.f39091b
            kotlin.collections.l.l(r12, r4, r5, r0)
            goto L_0x0086
        L_0x0044:
            java.lang.Object[] r5 = r11.f39091b
            int r5 = r5.length
            r6 = r3
            r7 = 0
        L_0x0049:
            if (r3 >= r5) goto L_0x0064
            java.lang.Object[] r8 = r11.f39091b
            r9 = r8[r3]
            r8[r3] = r4
            boolean r8 = r12.contains(r9)
            r8 = r8 ^ r2
            if (r8 == 0) goto L_0x0060
            java.lang.Object[] r8 = r11.f39091b
            int r10 = r6 + 1
            r8[r6] = r9
            r6 = r10
            goto L_0x0061
        L_0x0060:
            r7 = 1
        L_0x0061:
            int r3 = r3 + 1
            goto L_0x0049
        L_0x0064:
            int r3 = r11.j(r6)
            r5 = r3
        L_0x0069:
            if (r1 >= r0) goto L_0x0085
            java.lang.Object[] r3 = r11.f39091b
            r6 = r3[r1]
            r3[r1] = r4
            boolean r3 = r12.contains(r6)
            r3 = r3 ^ r2
            if (r3 == 0) goto L_0x0081
            java.lang.Object[] r3 = r11.f39091b
            r3[r5] = r6
            int r5 = r11.h(r5)
            goto L_0x0082
        L_0x0081:
            r7 = 1
        L_0x0082:
            int r1 = r1 + 1
            goto L_0x0069
        L_0x0085:
            r1 = r7
        L_0x0086:
            if (r1 == 0) goto L_0x0091
            int r12 = r11.f39090a
            int r5 = r5 - r12
            int r12 = r11.i(r5)
            r11.f39092c = r12
        L_0x0091:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.collections.h.removeAll(java.util.Collection):boolean");
    }

    public final E removeFirst() {
        if (!isEmpty()) {
            E[] eArr = this.f39091b;
            int i10 = this.f39090a;
            E e10 = eArr[i10];
            eArr[i10] = null;
            this.f39090a = h(i10);
            this.f39092c = size() - 1;
            return e10;
        }
        throw new NoSuchElementException("ArrayDeque is empty.");
    }

    public final E removeLast() {
        if (!isEmpty()) {
            int j10 = j(this.f39090a + r.l(this));
            E[] eArr = this.f39091b;
            E e10 = eArr[j10];
            eArr[j10] = null;
            this.f39092c = size() - 1;
            return e10;
        }
        throw new NoSuchElementException("ArrayDeque is empty.");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v1, resolved type: boolean} */
    /* JADX WARNING: type inference failed for: r1v0 */
    /* JADX WARNING: type inference failed for: r1v2 */
    /* JADX WARNING: type inference failed for: r1v3, types: [int] */
    /* JADX WARNING: type inference failed for: r1v4 */
    /* JADX WARNING: type inference failed for: r1v6 */
    /* JADX WARNING: type inference failed for: r1v9 */
    /* JADX WARNING: type inference failed for: r1v10 */
    /* JADX WARNING: type inference failed for: r1v12 */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean retainAll(@org.jetbrains.annotations.NotNull java.util.Collection<? extends java.lang.Object> r12) {
        /*
            r11 = this;
            boolean r0 = r11.isEmpty()
            r1 = 0
            if (r0 != 0) goto L_0x008e
            java.lang.Object[] r0 = r11.f39091b
            int r0 = r0.length
            r2 = 1
            if (r0 != 0) goto L_0x000f
            r0 = 1
            goto L_0x0010
        L_0x000f:
            r0 = 0
        L_0x0010:
            if (r0 == 0) goto L_0x0014
            goto L_0x008e
        L_0x0014:
            int r0 = r11.f39090a
            int r3 = r11.size()
            int r0 = r0 + r3
            int r0 = r11.j(r0)
            int r3 = r11.f39090a
            r4 = 0
            if (r3 >= r0) goto L_0x0043
            r5 = r3
        L_0x0025:
            if (r3 >= r0) goto L_0x003d
            java.lang.Object[] r6 = r11.f39091b
            r6 = r6[r3]
            boolean r7 = r12.contains(r6)
            if (r7 == 0) goto L_0x0039
            java.lang.Object[] r7 = r11.f39091b
            int r8 = r5 + 1
            r7[r5] = r6
            r5 = r8
            goto L_0x003a
        L_0x0039:
            r1 = 1
        L_0x003a:
            int r3 = r3 + 1
            goto L_0x0025
        L_0x003d:
            java.lang.Object[] r12 = r11.f39091b
            kotlin.collections.l.l(r12, r4, r5, r0)
            goto L_0x0083
        L_0x0043:
            java.lang.Object[] r5 = r11.f39091b
            int r5 = r5.length
            r6 = r3
            r7 = 0
        L_0x0048:
            if (r3 >= r5) goto L_0x0062
            java.lang.Object[] r8 = r11.f39091b
            r9 = r8[r3]
            r8[r3] = r4
            boolean r8 = r12.contains(r9)
            if (r8 == 0) goto L_0x005e
            java.lang.Object[] r8 = r11.f39091b
            int r10 = r6 + 1
            r8[r6] = r9
            r6 = r10
            goto L_0x005f
        L_0x005e:
            r7 = 1
        L_0x005f:
            int r3 = r3 + 1
            goto L_0x0048
        L_0x0062:
            int r3 = r11.j(r6)
            r5 = r3
        L_0x0067:
            if (r1 >= r0) goto L_0x0082
            java.lang.Object[] r3 = r11.f39091b
            r6 = r3[r1]
            r3[r1] = r4
            boolean r3 = r12.contains(r6)
            if (r3 == 0) goto L_0x007e
            java.lang.Object[] r3 = r11.f39091b
            r3[r5] = r6
            int r5 = r11.h(r5)
            goto L_0x007f
        L_0x007e:
            r7 = 1
        L_0x007f:
            int r1 = r1 + 1
            goto L_0x0067
        L_0x0082:
            r1 = r7
        L_0x0083:
            if (r1 == 0) goto L_0x008e
            int r12 = r11.f39090a
            int r5 = r5 - r12
            int r12 = r11.i(r5)
            r11.f39092c = r12
        L_0x008e:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.collections.h.retainAll(java.util.Collection):boolean");
    }

    public E set(int i10, E e10) {
        c.f39074a.b(i10, size());
        int j10 = j(this.f39090a + i10);
        E[] eArr = this.f39091b;
        E e11 = eArr[j10];
        eArr[j10] = e10;
        return e11;
    }

    @NotNull
    public <T> T[] toArray(@NotNull T[] tArr) {
        if (tArr.length < size()) {
            tArr = j.a(tArr, size());
        }
        int j10 = j(this.f39090a + size());
        int i10 = this.f39090a;
        if (i10 < j10) {
            Object[] unused = l.h(this.f39091b, tArr, 0, i10, j10, 2, (Object) null);
        } else if (!isEmpty()) {
            Object[] objArr = this.f39091b;
            Object[] unused2 = l.f(objArr, tArr, 0, this.f39090a, objArr.length);
            Object[] objArr2 = this.f39091b;
            Object[] unused3 = l.f(objArr2, tArr, objArr2.length - this.f39090a, 0, j10);
        }
        if (tArr.length > size()) {
            tArr[size()] = null;
        }
        return tArr;
    }

    public void add(int i10, E e10) {
        c.f39074a.c(i10, size());
        if (i10 == size()) {
            addLast(e10);
        } else if (i10 == 0) {
            addFirst(e10);
        } else {
            g(size() + 1);
            int j10 = j(this.f39090a + i10);
            if (i10 < ((size() + 1) >> 1)) {
                int f10 = f(j10);
                int f11 = f(this.f39090a);
                int i11 = this.f39090a;
                if (f10 >= i11) {
                    Object[] objArr = this.f39091b;
                    objArr[f11] = objArr[i11];
                    Object[] unused = l.f(objArr, objArr, i11, i11 + 1, f10 + 1);
                } else {
                    Object[] objArr2 = this.f39091b;
                    Object[] unused2 = l.f(objArr2, objArr2, i11 - 1, i11, objArr2.length);
                    Object[] objArr3 = this.f39091b;
                    objArr3[objArr3.length - 1] = objArr3[0];
                    Object[] unused3 = l.f(objArr3, objArr3, 0, 1, f10 + 1);
                }
                this.f39091b[f10] = e10;
                this.f39090a = f11;
            } else {
                int j11 = j(this.f39090a + size());
                if (j10 < j11) {
                    Object[] objArr4 = this.f39091b;
                    Object[] unused4 = l.f(objArr4, objArr4, j10 + 1, j10, j11);
                } else {
                    Object[] objArr5 = this.f39091b;
                    Object[] unused5 = l.f(objArr5, objArr5, 1, 0, j11);
                    Object[] objArr6 = this.f39091b;
                    objArr6[0] = objArr6[objArr6.length - 1];
                    Object[] unused6 = l.f(objArr6, objArr6, j10 + 1, j10, objArr6.length - 1);
                }
                this.f39091b[j10] = e10;
            }
            this.f39092c = size() + 1;
        }
    }

    public boolean addAll(int i10, @NotNull Collection<? extends E> collection) {
        c.f39074a.c(i10, size());
        if (collection.isEmpty()) {
            return false;
        }
        if (i10 == size()) {
            return addAll(collection);
        }
        g(size() + collection.size());
        int j10 = j(this.f39090a + size());
        int j11 = j(this.f39090a + i10);
        int size = collection.size();
        if (i10 < ((size() + 1) >> 1)) {
            int i11 = this.f39090a;
            int i12 = i11 - size;
            if (j11 < i11) {
                Object[] objArr = this.f39091b;
                Object[] unused = l.f(objArr, objArr, i12, i11, objArr.length);
                if (size >= j11) {
                    Object[] objArr2 = this.f39091b;
                    Object[] unused2 = l.f(objArr2, objArr2, objArr2.length - size, 0, j11);
                } else {
                    Object[] objArr3 = this.f39091b;
                    Object[] unused3 = l.f(objArr3, objArr3, objArr3.length - size, 0, size);
                    Object[] objArr4 = this.f39091b;
                    Object[] unused4 = l.f(objArr4, objArr4, 0, size, j11);
                }
            } else if (i12 >= 0) {
                Object[] objArr5 = this.f39091b;
                Object[] unused5 = l.f(objArr5, objArr5, i12, i11, j11);
            } else {
                Object[] objArr6 = this.f39091b;
                i12 += objArr6.length;
                int i13 = j11 - i11;
                int length = objArr6.length - i12;
                if (length >= i13) {
                    Object[] unused6 = l.f(objArr6, objArr6, i12, i11, j11);
                } else {
                    Object[] unused7 = l.f(objArr6, objArr6, i12, i11, i11 + length);
                    Object[] objArr7 = this.f39091b;
                    Object[] unused8 = l.f(objArr7, objArr7, 0, this.f39090a + length, j11);
                }
            }
            this.f39090a = i12;
            d(i(j11 - size), collection);
        } else {
            int i14 = j11 + size;
            if (j11 < j10) {
                int i15 = size + j10;
                Object[] objArr8 = this.f39091b;
                if (i15 <= objArr8.length) {
                    Object[] unused9 = l.f(objArr8, objArr8, i14, j11, j10);
                } else if (i14 >= objArr8.length) {
                    Object[] unused10 = l.f(objArr8, objArr8, i14 - objArr8.length, j11, j10);
                } else {
                    int length2 = j10 - (i15 - objArr8.length);
                    Object[] unused11 = l.f(objArr8, objArr8, 0, length2, j10);
                    Object[] objArr9 = this.f39091b;
                    Object[] unused12 = l.f(objArr9, objArr9, i14, j11, length2);
                }
            } else {
                Object[] objArr10 = this.f39091b;
                Object[] unused13 = l.f(objArr10, objArr10, size, 0, j10);
                Object[] objArr11 = this.f39091b;
                if (i14 >= objArr11.length) {
                    Object[] unused14 = l.f(objArr11, objArr11, i14 - objArr11.length, j11, objArr11.length);
                } else {
                    Object[] unused15 = l.f(objArr11, objArr11, 0, objArr11.length - size, objArr11.length);
                    Object[] objArr12 = this.f39091b;
                    Object[] unused16 = l.f(objArr12, objArr12, i14, j11, objArr12.length - size);
                }
            }
            d(j11, collection);
        }
        return true;
    }

    @NotNull
    public Object[] toArray() {
        return toArray(new Object[size()]);
    }
}
