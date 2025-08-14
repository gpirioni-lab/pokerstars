package tn;

import cl.n;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.h;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import ln.e1;
import ln.g3;
import ln.m;
import ln.o;
import ln.p;
import org.jetbrains.annotations.NotNull;
import qn.e0;

public class i<R> extends m implements c<R>, j, g3 {
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f46549f = AtomicReferenceFieldUpdater.newUpdater(i.class, Object.class, RemoteConfigConstants.ResponseFieldKey.STATE);
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final CoroutineContext f46550a;

    /* renamed from: b  reason: collision with root package name */
    private List<i<R>.a> f46551b = new ArrayList(2);

    /* renamed from: c  reason: collision with root package name */
    private Object f46552c;

    /* renamed from: d  reason: collision with root package name */
    private int f46553d = -1;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public Object f46554e = k.f46572e;
    private volatile Object state = k.f46569b;

    public final class a {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public final Object f46555a;
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private final n<Object, j<?>, Object, Unit> f46556b;
        @NotNull

        /* renamed from: c  reason: collision with root package name */
        private final n<Object, Object, Object, Object> f46557c;

        /* renamed from: d  reason: collision with root package name */
        private final Object f46558d;
        @NotNull

        /* renamed from: e  reason: collision with root package name */
        private final Object f46559e;

        /* renamed from: f  reason: collision with root package name */
        public final n<j<?>, Object, Object, Function1<Throwable, Unit>> f46560f;

        /* renamed from: g  reason: collision with root package name */
        public Object f46561g;

        /* renamed from: h  reason: collision with root package name */
        public int f46562h = -1;

        public a(@NotNull Object obj, @NotNull n<Object, ? super j<?>, Object, Unit> nVar, @NotNull n<Object, Object, Object, ? extends Object> nVar2, Object obj2, @NotNull Object obj3, n<? super j<?>, Object, Object, ? extends Function1<? super Throwable, Unit>> nVar3) {
            this.f46555a = obj;
            this.f46556b = nVar;
            this.f46557c = nVar2;
            this.f46558d = obj2;
            this.f46559e = obj3;
            this.f46560f = nVar3;
        }

        public final Function1<Throwable, Unit> a(@NotNull j<?> jVar, Object obj) {
            n<j<?>, Object, Object, Function1<Throwable, Unit>> nVar = this.f46560f;
            if (nVar != null) {
                return nVar.invoke(jVar, this.f46558d, obj);
            }
            return null;
        }

        public final void b() {
            Object obj = this.f46561g;
            i<R> iVar = i.this;
            e1 e1Var = null;
            if (obj instanceof e0) {
                ((e0) obj).o(this.f46562h, (Throwable) null, iVar.getContext());
                return;
            }
            if (obj instanceof e1) {
                e1Var = (e1) obj;
            }
            if (e1Var != null) {
                e1Var.dispose();
            }
        }

        public final Object c(Object obj, @NotNull d<? super R> dVar) {
            Object obj2 = this.f46559e;
            if (this.f46558d == k.i()) {
                return ((Function1) obj2).invoke(dVar);
            }
            return ((Function2) obj2).invoke(obj, dVar);
        }

        public final Object d(Object obj) {
            return this.f46557c.invoke(this.f46555a, this.f46558d, obj);
        }

        public final boolean e(@NotNull i<R> iVar) {
            this.f46556b.invoke(this.f46555a, iVar, this.f46558d);
            if (iVar.f46554e == k.f46572e) {
                return true;
            }
            return false;
        }
    }

    @f(c = "kotlinx.coroutines.selects.SelectImplementation", f = "Select.kt", l = {431, 434}, m = "doSelectSuspend")
    static final class b extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: q  reason: collision with root package name */
        Object f46564q;

        /* renamed from: r  reason: collision with root package name */
        /* synthetic */ Object f46565r;

        /* renamed from: s  reason: collision with root package name */
        final /* synthetic */ i<R> f46566s;

        /* renamed from: t  reason: collision with root package name */
        int f46567t;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(i<R> iVar, d<? super b> dVar) {
            super(dVar);
            this.f46566s = iVar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f46565r = obj;
            this.f46567t |= Integer.MIN_VALUE;
            return this.f46566s.v(this);
        }
    }

    public i(@NotNull CoroutineContext coroutineContext) {
        this.f46550a = coroutineContext;
    }

    /* access modifiers changed from: private */
    public final void A(Object obj) {
        i<R>.a w10 = w(obj);
        w10.f46561g = null;
        w10.f46562h = -1;
        y(w10, true);
    }

    private final int C(Object obj, Object obj2) {
        boolean z10;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f46549f;
            Object obj3 = atomicReferenceFieldUpdater.get(this);
            if (obj3 instanceof o) {
                i<R>.a w10 = w(obj);
                if (w10 == null) {
                    continue;
                } else {
                    Function1<Throwable, Unit> a10 = w10.a(this, obj2);
                    if (androidx.concurrent.futures.b.a(atomicReferenceFieldUpdater, this, obj3, w10)) {
                        this.f46554e = obj2;
                        if (k.j((o) obj3, a10)) {
                            return 0;
                        }
                        this.f46554e = null;
                        return 2;
                    }
                }
            } else {
                if (Intrinsics.a(obj3, k.f46570c)) {
                    z10 = true;
                } else {
                    z10 = obj3 instanceof a;
                }
                if (z10) {
                    return 3;
                }
                if (Intrinsics.a(obj3, k.f46571d)) {
                    return 2;
                }
                if (Intrinsics.a(obj3, k.f46569b)) {
                    if (androidx.concurrent.futures.b.a(atomicReferenceFieldUpdater, this, obj3, q.e(obj))) {
                        return 1;
                    }
                } else if (!(obj3 instanceof List)) {
                    throw new IllegalStateException(("Unexpected state: " + obj3).toString());
                } else if (androidx.concurrent.futures.b.a(atomicReferenceFieldUpdater, this, obj3, z.D0((Collection) obj3, obj))) {
                    return 1;
                }
            }
        }
    }

    private final Object D(d<? super Unit> dVar) {
        p pVar = new p(c.d(dVar), 1);
        pVar.C();
        AtomicReferenceFieldUpdater l10 = f46549f;
        while (true) {
            Object obj = l10.get(this);
            if (obj == k.f46569b) {
                if (androidx.concurrent.futures.b.a(f46549f, this, obj, pVar)) {
                    pVar.e(this);
                    break;
                }
            } else if (obj instanceof List) {
                if (androidx.concurrent.futures.b.a(f46549f, this, obj, k.f46569b)) {
                    List list = (List) obj;
                    for (Object n10 : (Iterable) obj) {
                        A(n10);
                    }
                }
            } else if (obj instanceof a) {
                pVar.h(Unit.f39065a, ((a) obj).a(this, this.f46554e));
            } else {
                throw new IllegalStateException(("unexpected state: " + obj).toString());
            }
        }
        Object z10 = pVar.z();
        if (z10 == d.f()) {
            h.c(dVar);
        }
        if (z10 == d.f()) {
            return z10;
        }
        return Unit.f39065a;
    }

    private final void o(Object obj) {
        boolean z10;
        List<i<R>.a> list = this.f46551b;
        boolean z11 = false;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (((a) it.next()).f46555a == obj) {
                    z10 = true;
                    continue;
                } else {
                    z10 = false;
                    continue;
                }
                if (z10) {
                    break;
                }
            }
        }
        z11 = true;
        if (!z11) {
            throw new IllegalStateException(("Cannot use select clauses on the same object: " + obj).toString());
        }
    }

    private final void q(i<R>.a aVar) {
        List<i<R>.a> list = this.f46551b;
        if (list != null) {
            for (i<R>.a aVar2 : list) {
                if (aVar2 != aVar) {
                    aVar2.b();
                }
            }
            f46549f.set(this, k.f46570c);
            this.f46554e = k.f46572e;
            this.f46551b = null;
        }
    }

    private final Object r(d<? super R> dVar) {
        a aVar = (a) f46549f.get(this);
        Object obj = this.f46554e;
        q(aVar);
        return aVar.c(aVar.d(obj), dVar);
    }

    static /* synthetic */ <R> Object t(i<R> iVar, d<? super R> dVar) {
        if (iVar.x()) {
            return iVar.r(dVar);
        }
        return iVar.v(dVar);
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x003c  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0056 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x0057 A[PHI: r6 
      PHI: (r6v2 java.lang.Object) = (r6v4 java.lang.Object), (r6v1 java.lang.Object) binds: [B:19:0x0054, B:10:0x0028] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0024  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object v(kotlin.coroutines.d<? super R> r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof tn.i.b
            if (r0 == 0) goto L_0x0013
            r0 = r6
            tn.i$b r0 = (tn.i.b) r0
            int r1 = r0.f46567t
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f46567t = r1
            goto L_0x0018
        L_0x0013:
            tn.i$b r0 = new tn.i$b
            r0.<init>(r5, r6)
        L_0x0018:
            java.lang.Object r6 = r0.f46565r
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f46567t
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L_0x003c
            if (r2 == r4) goto L_0x0034
            if (r2 != r3) goto L_0x002c
            sk.u.b(r6)
            goto L_0x0057
        L_0x002c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L_0x0034:
            java.lang.Object r2 = r0.f46564q
            tn.i r2 = (tn.i) r2
            sk.u.b(r6)
            goto L_0x004b
        L_0x003c:
            sk.u.b(r6)
            r0.f46564q = r5
            r0.f46567t = r4
            java.lang.Object r6 = r5.D(r0)
            if (r6 != r1) goto L_0x004a
            return r1
        L_0x004a:
            r2 = r5
        L_0x004b:
            r6 = 0
            r0.f46564q = r6
            r0.f46567t = r3
            java.lang.Object r6 = r2.r(r0)
            if (r6 != r1) goto L_0x0057
            return r1
        L_0x0057:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: tn.i.v(kotlin.coroutines.d):java.lang.Object");
    }

    private final i<R>.a w(Object obj) {
        boolean z10;
        List<i<R>.a> list = this.f46551b;
        T t10 = null;
        if (list == null) {
            return null;
        }
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            T next = it.next();
            if (((a) next).f46555a == obj) {
                z10 = true;
                continue;
            } else {
                z10 = false;
                continue;
            }
            if (z10) {
                t10 = next;
                break;
            }
        }
        i<R>.a aVar = (a) t10;
        if (aVar != null) {
            return aVar;
        }
        throw new IllegalStateException(("Clause with object " + obj + " is not found").toString());
    }

    private final boolean x() {
        return f46549f.get(this) instanceof a;
    }

    public static /* synthetic */ void z(i iVar, a aVar, boolean z10, int i10, Object obj) {
        if (obj == null) {
            if ((i10 & 1) != 0) {
                z10 = false;
            }
            iVar.y(aVar, z10);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: register");
    }

    @NotNull
    public final l B(@NotNull Object obj, Object obj2) {
        return k.a(C(obj, obj2));
    }

    public void a(@NotNull e1 e1Var) {
        this.f46552c = e1Var;
    }

    public void b(Object obj) {
        this.f46554e = obj;
    }

    public void c(@NotNull e0<?> e0Var, int i10) {
        this.f46552c = e0Var;
        this.f46553d = i10;
    }

    public void e(@NotNull d dVar, @NotNull Function1<? super d<? super R>, ? extends Object> function1) {
        z(this, new a(dVar.d(), dVar.a(), dVar.c(), k.i(), function1, dVar.b()), false, 1, (Object) null);
    }

    public boolean f(@NotNull Object obj, Object obj2) {
        return C(obj, obj2) == 0;
    }

    @NotNull
    public CoroutineContext getContext() {
        return this.f46550a;
    }

    public <Q> void h(@NotNull f<? extends Q> fVar, @NotNull Function2<? super Q, ? super d<? super R>, ? extends Object> function2) {
        z(this, new a(fVar.d(), fVar.a(), fVar.c(), (Object) null, function2, fVar.b()), false, 1, (Object) null);
    }

    public void i(Throwable th2) {
        Object obj;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f46549f;
        do {
            obj = atomicReferenceFieldUpdater.get(this);
            if (obj == k.f46570c) {
                return;
            }
        } while (!androidx.concurrent.futures.b.a(atomicReferenceFieldUpdater, this, obj, k.f46571d));
        List<i<R>.a> list = this.f46551b;
        if (list != null) {
            for (a b10 : list) {
                b10.b();
            }
            this.f46554e = k.f46572e;
            this.f46551b = null;
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        i((Throwable) obj);
        return Unit.f39065a;
    }

    public Object s(@NotNull d<? super R> dVar) {
        return t(this, dVar);
    }

    public final void y(@NotNull i<R>.a aVar, boolean z10) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f46549f;
        if (!(atomicReferenceFieldUpdater.get(this) instanceof a)) {
            if (!z10) {
                o(aVar.f46555a);
            }
            if (aVar.e(this)) {
                if (!z10) {
                    this.f46551b.add(aVar);
                }
                aVar.f46561g = this.f46552c;
                aVar.f46562h = this.f46553d;
                this.f46552c = null;
                this.f46553d = -1;
                return;
            }
            atomicReferenceFieldUpdater.set(this, aVar);
        }
    }
}
