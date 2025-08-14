package jn;

import java.util.AbstractSet;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t0;
import org.jetbrains.annotations.NotNull;

public final class g<T> extends AbstractSet<T> {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public static final b f42420c = new b((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private Object f42421a;

    /* renamed from: b  reason: collision with root package name */
    private int f42422b;

    private static final class a<T> implements Iterator<T>, dl.a {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final Iterator<T> f42423a;

        public a(@NotNull T[] tArr) {
            this.f42423a = kotlin.jvm.internal.c.a(tArr);
        }

        @NotNull
        /* renamed from: b */
        public Void remove() {
            throw new UnsupportedOperationException();
        }

        public boolean hasNext() {
            return this.f42423a.hasNext();
        }

        public T next() {
            return this.f42423a.next();
        }
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final <T> g<T> a() {
            return new g<>((DefaultConstructorMarker) null);
        }

        @NotNull
        public final <T> g<T> b(@NotNull Collection<? extends T> collection) {
            g<T> gVar = new g<>((DefaultConstructorMarker) null);
            gVar.addAll(collection);
            return gVar;
        }
    }

    private static final class c<T> implements Iterator<T>, dl.a {

        /* renamed from: a  reason: collision with root package name */
        private final T f42424a;

        /* renamed from: b  reason: collision with root package name */
        private boolean f42425b = true;

        public c(T t10) {
            this.f42424a = t10;
        }

        @NotNull
        /* renamed from: b */
        public Void remove() {
            throw new UnsupportedOperationException();
        }

        public boolean hasNext() {
            return this.f42425b;
        }

        public T next() {
            if (this.f42425b) {
                this.f42425b = false;
                return this.f42424a;
            }
            throw new NoSuchElementException();
        }
    }

    private g() {
    }

    public /* synthetic */ g(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @NotNull
    public static final <T> g<T> b() {
        return f42420c.a();
    }

    /* JADX WARNING: type inference failed for: r0v10, types: [java.util.AbstractCollection, java.util.LinkedHashSet] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean add(T r5) {
        /*
            r4 = this;
            int r0 = r4.size()
            r1 = 1
            if (r0 != 0) goto L_0x000a
            r4.f42421a = r5
            goto L_0x0069
        L_0x000a:
            int r0 = r4.size()
            r2 = 0
            if (r0 != r1) goto L_0x0026
            java.lang.Object r0 = r4.f42421a
            boolean r0 = kotlin.jvm.internal.Intrinsics.a(r0, r5)
            if (r0 == 0) goto L_0x001a
            return r2
        L_0x001a:
            r0 = 2
            java.lang.Object[] r0 = new java.lang.Object[r0]
            java.lang.Object r3 = r4.f42421a
            r0[r2] = r3
            r0[r1] = r5
            r4.f42421a = r0
            goto L_0x0069
        L_0x0026:
            int r0 = r4.size()
            r3 = 5
            if (r0 >= r3) goto L_0x005c
            java.lang.Object r0 = r4.f42421a
            java.lang.Object[] r0 = (java.lang.Object[]) r0
            boolean r3 = kotlin.collections.m.z(r0, r5)
            if (r3 == 0) goto L_0x0038
            return r2
        L_0x0038:
            int r2 = r4.size()
            r3 = 4
            if (r2 != r3) goto L_0x004c
            int r2 = r0.length
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r0, r2)
            java.util.LinkedHashSet r0 = kotlin.collections.t0.f(r0)
            r0.add(r5)
            goto L_0x0059
        L_0x004c:
            int r2 = r4.size()
            int r2 = r2 + r1
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r0, r2)
            int r2 = r0.length
            int r2 = r2 - r1
            r0[r2] = r5
        L_0x0059:
            r4.f42421a = r0
            goto L_0x0069
        L_0x005c:
            java.lang.Object r0 = r4.f42421a
            java.util.Set r0 = kotlin.jvm.internal.t0.e(r0)
            boolean r5 = r0.add(r5)
            if (r5 != 0) goto L_0x0069
            return r2
        L_0x0069:
            int r5 = r4.size()
            int r5 = r5 + r1
            r4.d(r5)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: jn.g.add(java.lang.Object):boolean");
    }

    public int c() {
        return this.f42422b;
    }

    public void clear() {
        this.f42421a = null;
        d(0);
    }

    public boolean contains(Object obj) {
        if (size() == 0) {
            return false;
        }
        if (size() == 1) {
            return Intrinsics.a(this.f42421a, obj);
        }
        if (size() < 5) {
            return m.z((Object[]) this.f42421a, obj);
        }
        return ((Set) this.f42421a).contains(obj);
    }

    public void d(int i10) {
        this.f42422b = i10;
    }

    @NotNull
    public Iterator<T> iterator() {
        if (size() == 0) {
            return Collections.emptySet().iterator();
        }
        if (size() == 1) {
            return new c(this.f42421a);
        }
        if (size() < 5) {
            return new a((Object[]) this.f42421a);
        }
        return t0.e(this.f42421a).iterator();
    }

    public final /* bridge */ int size() {
        return c();
    }
}
