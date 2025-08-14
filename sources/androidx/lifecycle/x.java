package androidx.lifecycle;

import android.annotation.SuppressLint;
import androidx.lifecycle.m;
import h0.c;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

public class x extends m {
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    public static final a f6004j = new a((DefaultConstructorMarker) null);

    /* renamed from: b  reason: collision with root package name */
    private final boolean f6005b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private i0.a<u, b> f6006c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private m.b f6007d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final WeakReference<v> f6008e;

    /* renamed from: f  reason: collision with root package name */
    private int f6009f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f6010g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f6011h;
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    private ArrayList<m.b> f6012i;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final m.b a(@NotNull m.b bVar, m.b bVar2) {
            return (bVar2 == null || bVar2.compareTo(bVar) >= 0) ? bVar : bVar2;
        }
    }

    public static final class b {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private m.b f6013a;
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private s f6014b;

        public b(u uVar, @NotNull m.b bVar) {
            this.f6014b = a0.f(uVar);
            this.f6013a = bVar;
        }

        public final void a(v vVar, @NotNull m.a aVar) {
            m.b targetState = aVar.getTargetState();
            this.f6013a = x.f6004j.a(this.f6013a, targetState);
            this.f6014b.k(vVar, aVar);
            this.f6013a = targetState;
        }

        @NotNull
        public final m.b b() {
            return this.f6013a;
        }
    }

    private x(v vVar, boolean z10) {
        this.f6005b = z10;
        this.f6006c = new i0.a<>();
        this.f6007d = m.b.INITIALIZED;
        this.f6012i = new ArrayList<>();
        this.f6008e = new WeakReference<>(vVar);
    }

    private final void e(v vVar) {
        Iterator<Map.Entry<u, b>> descendingIterator = this.f6006c.descendingIterator();
        while (descendingIterator.hasNext() && !this.f6011h) {
            Map.Entry next = descendingIterator.next();
            u uVar = (u) next.getKey();
            b bVar = (b) next.getValue();
            while (bVar.b().compareTo(this.f6007d) > 0 && !this.f6011h && this.f6006c.contains(uVar)) {
                m.a a10 = m.a.Companion.a(bVar.b());
                if (a10 != null) {
                    n(a10.getTargetState());
                    bVar.a(vVar, a10);
                    m();
                } else {
                    throw new IllegalStateException("no event down from " + bVar.b());
                }
            }
        }
    }

    private final m.b f(u uVar) {
        m.b bVar;
        b value;
        Map.Entry<u, b> i10 = this.f6006c.i(uVar);
        m.b bVar2 = null;
        if (i10 == null || (value = i10.getValue()) == null) {
            bVar = null;
        } else {
            bVar = value.b();
        }
        if (!this.f6012i.isEmpty()) {
            ArrayList<m.b> arrayList = this.f6012i;
            bVar2 = arrayList.get(arrayList.size() - 1);
        }
        a aVar = f6004j;
        return aVar.a(aVar.a(this.f6007d, bVar), bVar2);
    }

    @SuppressLint({"RestrictedApi"})
    private final void g(String str) {
        if (this.f6005b && !c.g().b()) {
            throw new IllegalStateException(("Method " + str + " must be called on the main thread").toString());
        }
    }

    private final void h(v vVar) {
        i0.b<K, V>.d d10 = this.f6006c.d();
        while (d10.hasNext() && !this.f6011h) {
            Map.Entry entry = (Map.Entry) d10.next();
            u uVar = (u) entry.getKey();
            b bVar = (b) entry.getValue();
            while (bVar.b().compareTo(this.f6007d) < 0 && !this.f6011h && this.f6006c.contains(uVar)) {
                n(bVar.b());
                m.a c10 = m.a.Companion.c(bVar.b());
                if (c10 != null) {
                    bVar.a(vVar, c10);
                    m();
                } else {
                    throw new IllegalStateException("no event up from " + bVar.b());
                }
            }
        }
    }

    private final boolean j() {
        if (this.f6006c.size() == 0) {
            return true;
        }
        m.b b10 = this.f6006c.b().getValue().b();
        m.b b11 = this.f6006c.e().getValue().b();
        if (b10 == b11 && this.f6007d == b11) {
            return true;
        }
        return false;
    }

    private final void l(m.b bVar) {
        boolean z10;
        m.b bVar2 = this.f6007d;
        if (bVar2 != bVar) {
            if (bVar2 == m.b.INITIALIZED && bVar == m.b.DESTROYED) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (z10) {
                this.f6007d = bVar;
                if (this.f6010g || this.f6009f != 0) {
                    this.f6011h = true;
                    return;
                }
                this.f6010g = true;
                p();
                this.f6010g = false;
                if (this.f6007d == m.b.DESTROYED) {
                    this.f6006c = new i0.a<>();
                    return;
                }
                return;
            }
            throw new IllegalStateException(("no event down from " + this.f6007d + " in component " + this.f6008e.get()).toString());
        }
    }

    private final void m() {
        ArrayList<m.b> arrayList = this.f6012i;
        arrayList.remove(arrayList.size() - 1);
    }

    private final void n(m.b bVar) {
        this.f6012i.add(bVar);
    }

    private final void p() {
        v vVar = this.f6008e.get();
        if (vVar != null) {
            while (!j()) {
                this.f6011h = false;
                if (this.f6007d.compareTo(this.f6006c.b().getValue().b()) < 0) {
                    e(vVar);
                }
                Map.Entry<u, b> e10 = this.f6006c.e();
                if (!this.f6011h && e10 != null && this.f6007d.compareTo(e10.getValue().b()) > 0) {
                    h(vVar);
                }
            }
            this.f6011h = false;
            return;
        }
        throw new IllegalStateException("LifecycleOwner of this LifecycleRegistry is already garbage collected. It is too late to change lifecycle state.");
    }

    public void a(@NotNull u uVar) {
        v vVar;
        boolean z10;
        g("addObserver");
        m.b bVar = this.f6007d;
        m.b bVar2 = m.b.DESTROYED;
        if (bVar != bVar2) {
            bVar2 = m.b.INITIALIZED;
        }
        b bVar3 = new b(uVar, bVar2);
        if (this.f6006c.g(uVar, bVar3) == null && (vVar = this.f6008e.get()) != null) {
            if (this.f6009f != 0 || this.f6010g) {
                z10 = true;
            } else {
                z10 = false;
            }
            m.b f10 = f(uVar);
            this.f6009f++;
            while (bVar3.b().compareTo(f10) < 0 && this.f6006c.contains(uVar)) {
                n(bVar3.b());
                m.a c10 = m.a.Companion.c(bVar3.b());
                if (c10 != null) {
                    bVar3.a(vVar, c10);
                    m();
                    f10 = f(uVar);
                } else {
                    throw new IllegalStateException("no event up from " + bVar3.b());
                }
            }
            if (!z10) {
                p();
            }
            this.f6009f--;
        }
    }

    @NotNull
    public m.b b() {
        return this.f6007d;
    }

    public void d(@NotNull u uVar) {
        g("removeObserver");
        this.f6006c.h(uVar);
    }

    public void i(@NotNull m.a aVar) {
        g("handleLifecycleEvent");
        l(aVar.getTargetState());
    }

    public void k(@NotNull m.b bVar) {
        g("markState");
        o(bVar);
    }

    public void o(@NotNull m.b bVar) {
        g("setCurrentState");
        l(bVar);
    }

    public x(@NotNull v vVar) {
        this(vVar, true);
    }
}
