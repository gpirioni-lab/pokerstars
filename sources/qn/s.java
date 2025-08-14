package qn;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.c0;
import ln.q0;
import org.jetbrains.annotations.NotNull;

public class s {
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f45887a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static final AtomicReferenceFieldUpdater f45888b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private static final AtomicReferenceFieldUpdater f45889c;
    private volatile Object _next = this;
    private volatile Object _prev = this;
    private volatile Object _removedRef;

    public static abstract class a extends b<s> {
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        public final s f45890b;

        /* renamed from: c  reason: collision with root package name */
        public s f45891c;

        public a(@NotNull s sVar) {
            this.f45890b = sVar;
        }

        /* renamed from: e */
        public void b(@NotNull s sVar, Object obj) {
            boolean z10;
            s sVar2;
            if (obj == null) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                sVar2 = this.f45890b;
            } else {
                sVar2 = this.f45891c;
            }
            if (sVar2 != null && androidx.concurrent.futures.b.a(s.f45887a, sVar, this, sVar2) && z10) {
                this.f45890b.j(this.f45891c);
            }
        }
    }

    /* synthetic */ class b extends c0 {
        b(Object obj) {
            super(obj, q0.class, "classSimpleName", "getClassSimpleName(Ljava/lang/Object;)Ljava/lang/String;", 1);
        }

        public Object get() {
            return q0.a(this.receiver);
        }
    }

    static {
        Class<Object> cls = Object.class;
        Class<s> cls2 = s.class;
        f45887a = AtomicReferenceFieldUpdater.newUpdater(cls2, cls, "_next");
        f45888b = AtomicReferenceFieldUpdater.newUpdater(cls2, cls, "_prev");
        f45889c = AtomicReferenceFieldUpdater.newUpdater(cls2, cls, "_removedRef");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v0, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v3, resolved type: qn.s} */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0042, code lost:
        if (androidx.concurrent.futures.b.a(r4, r3, r2, ((qn.b0) r5).f45840a) != false) goto L_0x0045;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final qn.s h(qn.a0 r9) {
        /*
            r8 = this;
        L_0x0000:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = f45888b
            java.lang.Object r0 = r0.get(r8)
            qn.s r0 = (qn.s) r0
            r1 = 0
            r2 = r0
        L_0x000a:
            r3 = r1
        L_0x000b:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r4 = f45887a
            java.lang.Object r5 = r4.get(r2)
            if (r5 != r8) goto L_0x0020
            if (r0 != r2) goto L_0x0016
            return r2
        L_0x0016:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = f45888b
            boolean r0 = androidx.concurrent.futures.b.a(r1, r8, r0, r2)
            if (r0 != 0) goto L_0x001f
            goto L_0x0000
        L_0x001f:
            return r2
        L_0x0020:
            boolean r6 = r8.o()
            if (r6 == 0) goto L_0x0027
            return r1
        L_0x0027:
            if (r5 != r9) goto L_0x002a
            return r2
        L_0x002a:
            boolean r6 = r5 instanceof qn.a0
            if (r6 == 0) goto L_0x0034
            qn.a0 r5 = (qn.a0) r5
            r5.a(r2)
            goto L_0x0000
        L_0x0034:
            boolean r6 = r5 instanceof qn.b0
            if (r6 == 0) goto L_0x0050
            if (r3 == 0) goto L_0x0047
            qn.b0 r5 = (qn.b0) r5
            qn.s r5 = r5.f45840a
            boolean r2 = androidx.concurrent.futures.b.a(r4, r3, r2, r5)
            if (r2 != 0) goto L_0x0045
            goto L_0x0000
        L_0x0045:
            r2 = r3
            goto L_0x000a
        L_0x0047:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r4 = f45888b
            java.lang.Object r2 = r4.get(r2)
            qn.s r2 = (qn.s) r2
            goto L_0x000b
        L_0x0050:
            r3 = r5
            qn.s r3 = (qn.s) r3
            r7 = r3
            r3 = r2
            r2 = r7
            goto L_0x000b
        */
        throw new UnsupportedOperationException("Method not decompiled: qn.s.h(qn.a0):qn.s");
    }

    private final s i(s sVar) {
        while (sVar.o()) {
            sVar = (s) f45888b.get(sVar);
        }
        return sVar;
    }

    /* access modifiers changed from: private */
    public final void j(s sVar) {
        s sVar2;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f45888b;
        do {
            sVar2 = (s) atomicReferenceFieldUpdater.get(sVar);
            if (k() != sVar) {
                return;
            }
        } while (!androidx.concurrent.futures.b.a(f45888b, sVar, sVar2, this));
        if (o()) {
            sVar.h((a0) null);
        }
    }

    private final b0 s() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f45889c;
        b0 b0Var = (b0) atomicReferenceFieldUpdater.get(this);
        if (b0Var != null) {
            return b0Var;
        }
        b0 b0Var2 = new b0(this);
        atomicReferenceFieldUpdater.lazySet(this, b0Var2);
        return b0Var2;
    }

    public final boolean f(@NotNull s sVar) {
        f45888b.lazySet(sVar, this);
        f45887a.lazySet(sVar, this);
        while (k() == this) {
            if (androidx.concurrent.futures.b.a(f45887a, this, this, sVar)) {
                sVar.j(this);
                return true;
            }
        }
        return false;
    }

    @NotNull
    public final Object k() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f45887a;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (!(obj instanceof a0)) {
                return obj;
            }
            ((a0) obj).a(this);
        }
    }

    @NotNull
    public final s l() {
        return r.b(k());
    }

    @NotNull
    public final s n() {
        s h10 = h((a0) null);
        return h10 == null ? i((s) f45888b.get(this)) : h10;
    }

    public boolean o() {
        return k() instanceof b0;
    }

    public boolean q() {
        return r() == null;
    }

    public final s r() {
        Object k10;
        s sVar;
        do {
            k10 = k();
            if (k10 instanceof b0) {
                return ((b0) k10).f45840a;
            }
            if (k10 == this) {
                return (s) k10;
            }
            sVar = (s) k10;
        } while (!androidx.concurrent.futures.b.a(f45887a, this, k10, sVar.s()));
        sVar.h((a0) null);
        return null;
    }

    public final int t(@NotNull s sVar, @NotNull s sVar2, @NotNull a aVar) {
        f45888b.lazySet(sVar, this);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f45887a;
        atomicReferenceFieldUpdater.lazySet(sVar, sVar2);
        aVar.f45891c = sVar2;
        if (!androidx.concurrent.futures.b.a(atomicReferenceFieldUpdater, this, sVar2, aVar)) {
            return 0;
        }
        if (aVar.a(this) == null) {
            return 1;
        }
        return 2;
    }

    @NotNull
    public String toString() {
        return new b(this) + '@' + q0.b(this);
    }
}
