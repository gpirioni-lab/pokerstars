package kotlin.reflect.jvm.internal;

import java.lang.ref.WeakReference;
import org.jetbrains.annotations.NotNull;

final class h0 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final WeakReference<ClassLoader> f42623a;

    /* renamed from: b  reason: collision with root package name */
    private final int f42624b;

    /* renamed from: c  reason: collision with root package name */
    private ClassLoader f42625c;

    public h0(@NotNull ClassLoader classLoader) {
        this.f42623a = new WeakReference<>(classLoader);
        this.f42624b = System.identityHashCode(classLoader);
        this.f42625c = classLoader;
    }

    public final void a(ClassLoader classLoader) {
        this.f42625c = classLoader;
    }

    public boolean equals(Object obj) {
        return (obj instanceof h0) && this.f42623a.get() == ((h0) obj).f42623a.get();
    }

    public int hashCode() {
        return this.f42624b;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x000a, code lost:
        r0 = r0.toString();
     */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.String toString() {
        /*
            r1 = this;
            java.lang.ref.WeakReference<java.lang.ClassLoader> r0 = r1.f42623a
            java.lang.Object r0 = r0.get()
            java.lang.ClassLoader r0 = (java.lang.ClassLoader) r0
            if (r0 == 0) goto L_0x0010
            java.lang.String r0 = r0.toString()
            if (r0 != 0) goto L_0x0012
        L_0x0010:
            java.lang.String r0 = "<null>"
        L_0x0012:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.h0.toString():java.lang.String");
    }
}
