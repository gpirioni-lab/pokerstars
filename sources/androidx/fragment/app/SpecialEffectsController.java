package androidx.fragment.app;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.core.os.e;
import androidx.core.view.n0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public abstract class SpecialEffectsController {
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    public static final a f5619f = new a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final ViewGroup f5620a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final List<Operation> f5621b = new ArrayList();
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final List<Operation> f5622c = new ArrayList();

    /* renamed from: d  reason: collision with root package name */
    private boolean f5623d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f5624e;

    public static class Operation {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private b f5625a;
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private a f5626b;
        @NotNull

        /* renamed from: c  reason: collision with root package name */
        private final Fragment f5627c;
        @NotNull

        /* renamed from: d  reason: collision with root package name */
        private final List<Runnable> f5628d = new ArrayList();
        @NotNull

        /* renamed from: e  reason: collision with root package name */
        private final Set<e> f5629e = new LinkedHashSet();

        /* renamed from: f  reason: collision with root package name */
        private boolean f5630f;

        /* renamed from: g  reason: collision with root package name */
        private boolean f5631g;

        public enum a {
            NONE,
            ADDING,
            REMOVING
        }

        public enum b {
            REMOVED,
            VISIBLE,
            GONE,
            INVISIBLE;
            
            @NotNull
            public static final a Companion = null;

            public static final class a {
                private a() {
                }

                public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                @NotNull
                public final b a(@NotNull View view) {
                    boolean z10;
                    if (view.getAlpha() == 0.0f) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (!z10 || view.getVisibility() != 0) {
                        return b(view.getVisibility());
                    }
                    return b.INVISIBLE;
                }

                @NotNull
                public final b b(int i10) {
                    if (i10 == 0) {
                        return b.VISIBLE;
                    }
                    if (i10 == 4) {
                        return b.INVISIBLE;
                    }
                    if (i10 == 8) {
                        return b.GONE;
                    }
                    throw new IllegalArgumentException("Unknown visibility " + i10);
                }
            }

            /* renamed from: androidx.fragment.app.SpecialEffectsController$Operation$b$b  reason: collision with other inner class name */
            public /* synthetic */ class C0076b {

                /* renamed from: a  reason: collision with root package name */
                public static final /* synthetic */ int[] f5632a = null;

                /* JADX WARNING: Can't wrap try/catch for region: R(11:0|1|2|3|4|5|6|7|8|9|11) */
                /* JADX WARNING: Failed to process nested try/catch */
                /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
                /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
                /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0022 */
                static {
                    /*
                        androidx.fragment.app.SpecialEffectsController$Operation$b[] r0 = androidx.fragment.app.SpecialEffectsController.Operation.b.values()
                        int r0 = r0.length
                        int[] r0 = new int[r0]
                        androidx.fragment.app.SpecialEffectsController$Operation$b r1 = androidx.fragment.app.SpecialEffectsController.Operation.b.REMOVED     // Catch:{ NoSuchFieldError -> 0x0010 }
                        int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                        r2 = 1
                        r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
                    L_0x0010:
                        androidx.fragment.app.SpecialEffectsController$Operation$b r1 = androidx.fragment.app.SpecialEffectsController.Operation.b.VISIBLE     // Catch:{ NoSuchFieldError -> 0x0019 }
                        int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                        r2 = 2
                        r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
                    L_0x0019:
                        androidx.fragment.app.SpecialEffectsController$Operation$b r1 = androidx.fragment.app.SpecialEffectsController.Operation.b.GONE     // Catch:{ NoSuchFieldError -> 0x0022 }
                        int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                        r2 = 3
                        r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
                    L_0x0022:
                        androidx.fragment.app.SpecialEffectsController$Operation$b r1 = androidx.fragment.app.SpecialEffectsController.Operation.b.INVISIBLE     // Catch:{ NoSuchFieldError -> 0x002b }
                        int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x002b }
                        r2 = 4
                        r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x002b }
                    L_0x002b:
                        f5632a = r0
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.SpecialEffectsController.Operation.b.C0076b.<clinit>():void");
                }
            }

            static {
                Companion = new a((DefaultConstructorMarker) null);
            }

            @NotNull
            public static final b from(int i10) {
                return Companion.b(i10);
            }

            public final void applyState(@NotNull View view) {
                ViewGroup viewGroup;
                int i10 = C0076b.f5632a[ordinal()];
                if (i10 == 1) {
                    ViewParent parent = view.getParent();
                    if (parent instanceof ViewGroup) {
                        viewGroup = (ViewGroup) parent;
                    } else {
                        viewGroup = null;
                    }
                    if (viewGroup != null) {
                        if (FragmentManager.O0(2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: Removing view " + view + " from container " + viewGroup);
                        }
                        viewGroup.removeView(view);
                    }
                } else if (i10 == 2) {
                    if (FragmentManager.O0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to VISIBLE");
                    }
                    view.setVisibility(0);
                } else if (i10 == 3) {
                    if (FragmentManager.O0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to GONE");
                    }
                    view.setVisibility(8);
                } else if (i10 == 4) {
                    if (FragmentManager.O0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to INVISIBLE");
                    }
                    view.setVisibility(4);
                }
            }
        }

        public /* synthetic */ class c {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f5633a;

            /* JADX WARNING: Can't wrap try/catch for region: R(9:0|1|2|3|4|5|6|7|9) */
            /* JADX WARNING: Failed to process nested try/catch */
            /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
            /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
            static {
                /*
                    androidx.fragment.app.SpecialEffectsController$Operation$a[] r0 = androidx.fragment.app.SpecialEffectsController.Operation.a.values()
                    int r0 = r0.length
                    int[] r0 = new int[r0]
                    androidx.fragment.app.SpecialEffectsController$Operation$a r1 = androidx.fragment.app.SpecialEffectsController.Operation.a.ADDING     // Catch:{ NoSuchFieldError -> 0x0010 }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                    r2 = 1
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
                L_0x0010:
                    androidx.fragment.app.SpecialEffectsController$Operation$a r1 = androidx.fragment.app.SpecialEffectsController.Operation.a.REMOVING     // Catch:{ NoSuchFieldError -> 0x0019 }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                    r2 = 2
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
                L_0x0019:
                    androidx.fragment.app.SpecialEffectsController$Operation$a r1 = androidx.fragment.app.SpecialEffectsController.Operation.a.NONE     // Catch:{ NoSuchFieldError -> 0x0022 }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                    r2 = 3
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
                L_0x0022:
                    f5633a = r0
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.SpecialEffectsController.Operation.c.<clinit>():void");
            }
        }

        public Operation(@NotNull b bVar, @NotNull a aVar, @NotNull Fragment fragment, @NotNull e eVar) {
            this.f5625a = bVar;
            this.f5626b = aVar;
            this.f5627c = fragment;
            eVar.c(new c1(this));
        }

        /* access modifiers changed from: private */
        public static final void _init_$lambda$0(Operation operation) {
            operation.c();
        }

        public final void b(@NotNull Runnable runnable) {
            this.f5628d.add(runnable);
        }

        public final void c() {
            if (!this.f5630f) {
                this.f5630f = true;
                if (this.f5629e.isEmpty()) {
                    d();
                    return;
                }
                for (e a10 : z.W0(this.f5629e)) {
                    a10.a();
                }
            }
        }

        public void d() {
            if (!this.f5631g) {
                if (FragmentManager.O0(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: " + this + " has called complete.");
                }
                this.f5631g = true;
                for (Runnable run : this.f5628d) {
                    run.run();
                }
            }
        }

        public final void e(@NotNull e eVar) {
            if (this.f5629e.remove(eVar) && this.f5629e.isEmpty()) {
                d();
            }
        }

        @NotNull
        public final b f() {
            return this.f5625a;
        }

        @NotNull
        public final Fragment g() {
            return this.f5627c;
        }

        @NotNull
        public final a h() {
            return this.f5626b;
        }

        public final boolean i() {
            return this.f5630f;
        }

        public final boolean j() {
            return this.f5631g;
        }

        public final void k(@NotNull e eVar) {
            m();
            this.f5629e.add(eVar);
        }

        public final void l(@NotNull b bVar, @NotNull a aVar) {
            int i10 = c.f5633a[aVar.ordinal()];
            if (i10 != 1) {
                if (i10 == 2) {
                    if (FragmentManager.O0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: For fragment " + this.f5627c + " mFinalState = " + this.f5625a + " -> REMOVED. mLifecycleImpact  = " + this.f5626b + " to REMOVING.");
                    }
                    this.f5625a = b.REMOVED;
                    this.f5626b = a.REMOVING;
                } else if (i10 == 3 && this.f5625a != b.REMOVED) {
                    if (FragmentManager.O0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: For fragment " + this.f5627c + " mFinalState = " + this.f5625a + " -> " + bVar + '.');
                    }
                    this.f5625a = bVar;
                }
            } else if (this.f5625a == b.REMOVED) {
                if (FragmentManager.O0(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: For fragment " + this.f5627c + " mFinalState = REMOVED -> VISIBLE. mLifecycleImpact = " + this.f5626b + " to ADDING.");
                }
                this.f5625a = b.VISIBLE;
                this.f5626b = a.ADDING;
            }
        }

        public void m() {
        }

        @NotNull
        public String toString() {
            String hexString = Integer.toHexString(System.identityHashCode(this));
            return "Operation {" + hexString + "} {finalState = " + this.f5625a + " lifecycleImpact = " + this.f5626b + " fragment = " + this.f5627c + '}';
        }
    }

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final SpecialEffectsController a(@NotNull ViewGroup viewGroup, @NotNull FragmentManager fragmentManager) {
            return b(viewGroup, fragmentManager.G0());
        }

        @NotNull
        public final SpecialEffectsController b(@NotNull ViewGroup viewGroup, @NotNull d1 d1Var) {
            int i10 = j2.b.f11744b;
            Object tag = viewGroup.getTag(i10);
            if (tag instanceof SpecialEffectsController) {
                return (SpecialEffectsController) tag;
            }
            SpecialEffectsController a10 = d1Var.a(viewGroup);
            viewGroup.setTag(i10, a10);
            return a10;
        }
    }

    private static final class b extends Operation {
        @NotNull

        /* renamed from: h  reason: collision with root package name */
        private final p0 f5634h;

        public b(@NotNull Operation.b bVar, @NotNull Operation.a aVar, @NotNull p0 p0Var, @NotNull e eVar) {
            super(bVar, aVar, p0Var.k(), eVar);
            this.f5634h = p0Var;
        }

        public void d() {
            super.d();
            this.f5634h.m();
        }

        public void m() {
            boolean z10;
            if (h() == Operation.a.ADDING) {
                Fragment k10 = this.f5634h.k();
                View findFocus = k10.mView.findFocus();
                if (findFocus != null) {
                    k10.setFocusedView(findFocus);
                    if (FragmentManager.O0(2)) {
                        Log.v("FragmentManager", "requestFocus: Saved focused view " + findFocus + " for Fragment " + k10);
                    }
                }
                View requireView = g().requireView();
                if (requireView.getParent() == null) {
                    this.f5634h.b();
                    requireView.setAlpha(0.0f);
                }
                if (requireView.getAlpha() == 0.0f) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10 && requireView.getVisibility() == 0) {
                    requireView.setVisibility(4);
                }
                requireView.setAlpha(k10.getPostOnViewCreatedAlpha());
            } else if (h() == Operation.a.REMOVING) {
                Fragment k11 = this.f5634h.k();
                View requireView2 = k11.requireView();
                if (FragmentManager.O0(2)) {
                    Log.v("FragmentManager", "Clearing focus " + requireView2.findFocus() + " on view " + requireView2 + " for Fragment " + k11);
                }
                requireView2.clearFocus();
            }
        }
    }

    public /* synthetic */ class c {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f5635a;

        static {
            int[] iArr = new int[Operation.a.values().length];
            try {
                iArr[Operation.a.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f5635a = iArr;
        }
    }

    public SpecialEffectsController(@NotNull ViewGroup viewGroup) {
        this.f5620a = viewGroup;
    }

    private final void c(Operation.b bVar, Operation.a aVar, p0 p0Var) {
        synchronized (this.f5621b) {
            e eVar = new e();
            Operation l10 = l(p0Var.k());
            if (l10 != null) {
                l10.l(bVar, aVar);
                return;
            }
            b bVar2 = new b(bVar, aVar, p0Var, eVar);
            this.f5621b.add(bVar2);
            bVar2.b(new a1(this, bVar2));
            bVar2.b(new b1(this, bVar2));
            Unit unit = Unit.f39065a;
        }
    }

    /* access modifiers changed from: private */
    public static final void d(SpecialEffectsController specialEffectsController, b bVar) {
        if (specialEffectsController.f5621b.contains(bVar)) {
            bVar.f().applyState(bVar.g().mView);
        }
    }

    /* access modifiers changed from: private */
    public static final void e(SpecialEffectsController specialEffectsController, b bVar) {
        specialEffectsController.f5621b.remove(bVar);
        specialEffectsController.f5622c.remove(bVar);
    }

    private final Operation l(Fragment fragment) {
        T t10;
        boolean z10;
        Iterator<T> it = this.f5621b.iterator();
        while (true) {
            if (!it.hasNext()) {
                t10 = null;
                break;
            }
            t10 = it.next();
            Operation operation = (Operation) t10;
            if (!Intrinsics.a(operation.g(), fragment) || operation.i()) {
                z10 = false;
                continue;
            } else {
                z10 = true;
                continue;
            }
            if (z10) {
                break;
            }
        }
        return (Operation) t10;
    }

    private final Operation m(Fragment fragment) {
        T t10;
        boolean z10;
        Iterator<T> it = this.f5622c.iterator();
        while (true) {
            if (!it.hasNext()) {
                t10 = null;
                break;
            }
            t10 = it.next();
            Operation operation = (Operation) t10;
            if (!Intrinsics.a(operation.g(), fragment) || operation.i()) {
                z10 = false;
                continue;
            } else {
                z10 = true;
                continue;
            }
            if (z10) {
                break;
            }
        }
        return (Operation) t10;
    }

    @NotNull
    public static final SpecialEffectsController r(@NotNull ViewGroup viewGroup, @NotNull FragmentManager fragmentManager) {
        return f5619f.a(viewGroup, fragmentManager);
    }

    @NotNull
    public static final SpecialEffectsController s(@NotNull ViewGroup viewGroup, @NotNull d1 d1Var) {
        return f5619f.b(viewGroup, d1Var);
    }

    private final void u() {
        for (Operation next : this.f5621b) {
            if (next.h() == Operation.a.ADDING) {
                next.l(Operation.b.Companion.b(next.g().requireView().getVisibility()), Operation.a.NONE);
            }
        }
    }

    public final void f(@NotNull Operation.b bVar, @NotNull p0 p0Var) {
        if (FragmentManager.O0(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Enqueuing add operation for fragment " + p0Var.k());
        }
        c(bVar, Operation.a.ADDING, p0Var);
    }

    public final void g(@NotNull p0 p0Var) {
        if (FragmentManager.O0(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Enqueuing hide operation for fragment " + p0Var.k());
        }
        c(Operation.b.GONE, Operation.a.NONE, p0Var);
    }

    public final void h(@NotNull p0 p0Var) {
        if (FragmentManager.O0(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Enqueuing remove operation for fragment " + p0Var.k());
        }
        c(Operation.b.REMOVED, Operation.a.REMOVING, p0Var);
    }

    public final void i(@NotNull p0 p0Var) {
        if (FragmentManager.O0(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Enqueuing show operation for fragment " + p0Var.k());
        }
        c(Operation.b.VISIBLE, Operation.a.NONE, p0Var);
    }

    public abstract void j(@NotNull List<Operation> list, boolean z10);

    public final void k() {
        if (!this.f5624e) {
            if (!n0.Y(this.f5620a)) {
                n();
                this.f5623d = false;
                return;
            }
            synchronized (this.f5621b) {
                if (!this.f5621b.isEmpty()) {
                    List<Operation> V0 = z.V0(this.f5622c);
                    this.f5622c.clear();
                    for (Operation operation : V0) {
                        if (FragmentManager.O0(2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: Cancelling operation " + operation);
                        }
                        operation.c();
                        if (!operation.j()) {
                            this.f5622c.add(operation);
                        }
                    }
                    u();
                    List<Operation> V02 = z.V0(this.f5621b);
                    this.f5621b.clear();
                    this.f5622c.addAll(V02);
                    if (FragmentManager.O0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Executing pending operations");
                    }
                    for (Operation m10 : V02) {
                        m10.m();
                    }
                    j(V02, this.f5623d);
                    this.f5623d = false;
                    if (FragmentManager.O0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Finished executing pending operations");
                    }
                }
                Unit unit = Unit.f39065a;
            }
        }
    }

    public final void n() {
        String str;
        String str2;
        if (FragmentManager.O0(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Forcing all operations to complete");
        }
        boolean Y = n0.Y(this.f5620a);
        synchronized (this.f5621b) {
            u();
            for (Operation m10 : this.f5621b) {
                m10.m();
            }
            for (Operation operation : z.V0(this.f5622c)) {
                if (FragmentManager.O0(2)) {
                    if (Y) {
                        str2 = "";
                    } else {
                        str2 = "Container " + this.f5620a + " is not attached to window. ";
                    }
                    Log.v("FragmentManager", "SpecialEffectsController: " + str2 + "Cancelling running operation " + operation);
                }
                operation.c();
            }
            for (Operation operation2 : z.V0(this.f5621b)) {
                if (FragmentManager.O0(2)) {
                    if (Y) {
                        str = "";
                    } else {
                        str = "Container " + this.f5620a + " is not attached to window. ";
                    }
                    Log.v("FragmentManager", "SpecialEffectsController: " + str + "Cancelling pending operation " + operation2);
                }
                operation2.c();
            }
            Unit unit = Unit.f39065a;
        }
    }

    public final void o() {
        if (this.f5624e) {
            if (FragmentManager.O0(2)) {
                Log.v("FragmentManager", "SpecialEffectsController: Forcing postponed operations");
            }
            this.f5624e = false;
            k();
        }
    }

    public final Operation.a p(@NotNull p0 p0Var) {
        Operation.a aVar;
        int i10;
        Fragment k10 = p0Var.k();
        Operation l10 = l(k10);
        Operation.a aVar2 = null;
        if (l10 != null) {
            aVar = l10.h();
        } else {
            aVar = null;
        }
        Operation m10 = m(k10);
        if (m10 != null) {
            aVar2 = m10.h();
        }
        if (aVar == null) {
            i10 = -1;
        } else {
            i10 = c.f5635a[aVar.ordinal()];
        }
        if (i10 == -1 || i10 == 1) {
            return aVar2;
        }
        return aVar;
    }

    @NotNull
    public final ViewGroup q() {
        return this.f5620a;
    }

    public final void t() {
        boolean z10;
        Fragment fragment;
        Operation operation;
        boolean z11;
        synchronized (this.f5621b) {
            u();
            List<Operation> list = this.f5621b;
            ListIterator<Operation> listIterator = list.listIterator(list.size());
            while (true) {
                z10 = false;
                fragment = null;
                if (!listIterator.hasPrevious()) {
                    operation = null;
                    break;
                }
                operation = listIterator.previous();
                Operation operation2 = operation;
                Operation.b a10 = Operation.b.Companion.a(operation2.g().mView);
                Operation.b f10 = operation2.f();
                Operation.b bVar = Operation.b.VISIBLE;
                if (f10 != bVar || a10 == bVar) {
                    z11 = false;
                    continue;
                } else {
                    z11 = true;
                    continue;
                }
                if (z11) {
                    break;
                }
            }
            Operation operation3 = operation;
            if (operation3 != null) {
                fragment = operation3.g();
            }
            if (fragment != null) {
                z10 = fragment.isPostponed();
            }
            this.f5624e = z10;
            Unit unit = Unit.f39065a;
        }
    }

    public final void v(boolean z10) {
        this.f5623d = z10;
    }
}
