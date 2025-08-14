package androidx.fragment.app;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.graphics.Rect;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.core.app.q1;
import androidx.core.view.k0;
import androidx.core.view.k2;
import androidx.core.view.n0;
import androidx.fragment.app.SpecialEffectsController;
import androidx.fragment.app.t;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import sk.y;

public final class k extends SpecialEffectsController {

    private static final class a extends b {

        /* renamed from: c  reason: collision with root package name */
        private final boolean f5700c;

        /* renamed from: d  reason: collision with root package name */
        private boolean f5701d;

        /* renamed from: e  reason: collision with root package name */
        private t.a f5702e;

        public a(@NotNull SpecialEffectsController.Operation operation, @NotNull androidx.core.os.e eVar, boolean z10) {
            super(operation, eVar);
            this.f5700c = z10;
        }

        public final t.a e(@NotNull Context context) {
            boolean z10;
            if (this.f5701d) {
                return this.f5702e;
            }
            Fragment g10 = b().g();
            if (b().f() == SpecialEffectsController.Operation.b.VISIBLE) {
                z10 = true;
            } else {
                z10 = false;
            }
            t.a b10 = t.b(context, g10, z10, this.f5700c);
            this.f5702e = b10;
            this.f5701d = true;
            return b10;
        }
    }

    private static class b {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final SpecialEffectsController.Operation f5703a;
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private final androidx.core.os.e f5704b;

        public b(@NotNull SpecialEffectsController.Operation operation, @NotNull androidx.core.os.e eVar) {
            this.f5703a = operation;
            this.f5704b = eVar;
        }

        public final void a() {
            this.f5703a.e(this.f5704b);
        }

        @NotNull
        public final SpecialEffectsController.Operation b() {
            return this.f5703a;
        }

        @NotNull
        public final androidx.core.os.e c() {
            return this.f5704b;
        }

        public final boolean d() {
            SpecialEffectsController.Operation.b bVar;
            SpecialEffectsController.Operation.b a10 = SpecialEffectsController.Operation.b.Companion.a(this.f5703a.g().mView);
            SpecialEffectsController.Operation.b f10 = this.f5703a.f();
            if (a10 == f10 || (a10 != (bVar = SpecialEffectsController.Operation.b.VISIBLE) && f10 != bVar)) {
                return true;
            }
            return false;
        }
    }

    private static final class c extends b {

        /* renamed from: c  reason: collision with root package name */
        private final Object f5705c;

        /* renamed from: d  reason: collision with root package name */
        private final boolean f5706d;

        /* renamed from: e  reason: collision with root package name */
        private final Object f5707e;

        public c(@NotNull SpecialEffectsController.Operation operation, @NotNull androidx.core.os.e eVar, boolean z10, boolean z11) {
            super(operation, eVar);
            Object obj;
            boolean z12;
            Object obj2;
            SpecialEffectsController.Operation.b f10 = operation.f();
            SpecialEffectsController.Operation.b bVar = SpecialEffectsController.Operation.b.VISIBLE;
            if (f10 == bVar) {
                Fragment g10 = operation.g();
                if (z10) {
                    obj = g10.getReenterTransition();
                } else {
                    obj = g10.getEnterTransition();
                }
            } else {
                Fragment g11 = operation.g();
                if (z10) {
                    obj = g11.getReturnTransition();
                } else {
                    obj = g11.getExitTransition();
                }
            }
            this.f5705c = obj;
            if (operation.f() != bVar) {
                z12 = true;
            } else if (z10) {
                z12 = operation.g().getAllowReturnTransitionOverlap();
            } else {
                z12 = operation.g().getAllowEnterTransitionOverlap();
            }
            this.f5706d = z12;
            if (!z11) {
                obj2 = null;
            } else if (z10) {
                obj2 = operation.g().getSharedElementReturnTransition();
            } else {
                obj2 = operation.g().getSharedElementEnterTransition();
            }
            this.f5707e = obj2;
        }

        private final v0 f(Object obj) {
            if (obj == null) {
                return null;
            }
            v0 v0Var = t0.f5802b;
            if (v0Var != null && v0Var.e(obj)) {
                return v0Var;
            }
            v0 v0Var2 = t0.f5803c;
            if (v0Var2 != null && v0Var2.e(obj)) {
                return v0Var2;
            }
            throw new IllegalArgumentException("Transition " + obj + " for fragment " + b().g() + " is not a valid framework Transition or AndroidX Transition");
        }

        public final v0 e() {
            boolean z10;
            v0 f10 = f(this.f5705c);
            v0 f11 = f(this.f5707e);
            if (f10 == null || f11 == null || f10 == f11) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10) {
                throw new IllegalArgumentException(("Mixing framework transitions and AndroidX transitions is not allowed. Fragment " + b().g() + " returned Transition " + this.f5705c + " which uses a different Transition  type than its shared element transition " + this.f5707e).toString());
            } else if (f10 == null) {
                return f11;
            } else {
                return f10;
            }
        }

        public final Object g() {
            return this.f5707e;
        }

        public final Object h() {
            return this.f5705c;
        }

        public final boolean i() {
            return this.f5707e != null;
        }

        public final boolean j() {
            return this.f5706d;
        }
    }

    static final class d extends kotlin.jvm.internal.t implements Function1<Map.Entry<String, View>, Boolean> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ Collection<String> f5708l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        d(Collection<String> collection) {
            super(1);
            this.f5708l = collection;
        }

        @NotNull
        /* renamed from: a */
        public final Boolean invoke(@NotNull Map.Entry<String, View> entry) {
            return Boolean.valueOf(z.X(this.f5708l, n0.O(entry.getValue())));
        }
    }

    public static final class e extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ k f5709a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ View f5710b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ boolean f5711c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ SpecialEffectsController.Operation f5712d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ a f5713e;

        e(k kVar, View view, boolean z10, SpecialEffectsController.Operation operation, a aVar) {
            this.f5709a = kVar;
            this.f5710b = view;
            this.f5711c = z10;
            this.f5712d = operation;
            this.f5713e = aVar;
        }

        public void onAnimationEnd(@NotNull Animator animator) {
            this.f5709a.q().endViewTransition(this.f5710b);
            if (this.f5711c) {
                this.f5712d.f().applyState(this.f5710b);
            }
            this.f5713e.a();
            if (FragmentManager.O0(2)) {
                Log.v("FragmentManager", "Animator from operation " + this.f5712d + " has ended.");
            }
        }
    }

    public static final class f implements Animation.AnimationListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ SpecialEffectsController.Operation f5714a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ k f5715b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ View f5716c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ a f5717d;

        f(SpecialEffectsController.Operation operation, k kVar, View view, a aVar) {
            this.f5714a = operation;
            this.f5715b = kVar;
            this.f5716c = view;
            this.f5717d = aVar;
        }

        /* access modifiers changed from: private */
        public static final void b(k kVar, View view, a aVar) {
            kVar.q().endViewTransition(view);
            aVar.a();
        }

        public void onAnimationEnd(@NotNull Animation animation) {
            this.f5715b.q().post(new l(this.f5715b, this.f5716c, this.f5717d));
            if (FragmentManager.O0(2)) {
                Log.v("FragmentManager", "Animation from operation " + this.f5714a + " has ended.");
            }
        }

        public void onAnimationRepeat(@NotNull Animation animation) {
        }

        public void onAnimationStart(@NotNull Animation animation) {
            if (FragmentManager.O0(2)) {
                Log.v("FragmentManager", "Animation from operation " + this.f5714a + " has reached onAnimationStart.");
            }
        }
    }

    public k(@NotNull ViewGroup viewGroup) {
        super(viewGroup);
    }

    private final void D(SpecialEffectsController.Operation operation) {
        operation.f().applyState(operation.g().mView);
    }

    private final void E(ArrayList<View> arrayList, View view) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (!k2.a(viewGroup)) {
                int childCount = viewGroup.getChildCount();
                for (int i10 = 0; i10 < childCount; i10++) {
                    View childAt = viewGroup.getChildAt(i10);
                    if (childAt.getVisibility() == 0) {
                        E(arrayList, childAt);
                    }
                }
            } else if (!arrayList.contains(view)) {
                arrayList.add(view);
            }
        } else if (!arrayList.contains(view)) {
            arrayList.add(view);
        }
    }

    /* access modifiers changed from: private */
    public static final void F(List list, SpecialEffectsController.Operation operation, k kVar) {
        if (list.contains(operation)) {
            list.remove(operation);
            kVar.D(operation);
        }
    }

    private final void G(Map<String, View> map, View view) {
        String O = n0.O(view);
        if (O != null) {
            map.put(O, view);
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = viewGroup.getChildAt(i10);
                if (childAt.getVisibility() == 0) {
                    G(map, childAt);
                }
            }
        }
    }

    private final void H(androidx.collection.a<String, View> aVar, Collection<String> collection) {
        boolean unused = w.I(aVar.entrySet(), new d(collection));
    }

    private final void I(List<a> list, List<SpecialEffectsController.Operation> list2, boolean z10, Map<SpecialEffectsController.Operation, Boolean> map) {
        boolean z11;
        Context context = q().getContext();
        ArrayList<a> arrayList = new ArrayList<>();
        boolean z12 = false;
        for (a next : list) {
            if (next.d()) {
                next.a();
            } else {
                t.a e10 = next.e(context);
                if (e10 == null) {
                    next.a();
                } else {
                    Animator animator = e10.f5795b;
                    if (animator == null) {
                        arrayList.add(next);
                    } else {
                        SpecialEffectsController.Operation b10 = next.b();
                        Fragment g10 = b10.g();
                        if (Intrinsics.a(map.get(b10), Boolean.TRUE)) {
                            if (FragmentManager.O0(2)) {
                                Log.v("FragmentManager", "Ignoring Animator set on " + g10 + " as this Fragment was involved in a Transition.");
                            }
                            next.a();
                        } else {
                            if (b10.f() == SpecialEffectsController.Operation.b.GONE) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            List<SpecialEffectsController.Operation> list3 = list2;
                            if (z11) {
                                list3.remove(b10);
                            }
                            View view = g10.mView;
                            q().startViewTransition(view);
                            e eVar = r0;
                            View view2 = view;
                            boolean z13 = z11;
                            SpecialEffectsController.Operation operation = b10;
                            Animator animator2 = animator;
                            e eVar2 = new e(this, view2, z13, b10, next);
                            animator2.addListener(eVar2);
                            animator2.setTarget(view2);
                            animator2.start();
                            if (FragmentManager.O0(2)) {
                                Log.v("FragmentManager", "Animator from operation " + operation + " has started.");
                            }
                            next.c().c(new i(animator2, operation));
                            z12 = true;
                        }
                    }
                }
            }
            Map<SpecialEffectsController.Operation, Boolean> map2 = map;
        }
        for (a aVar : arrayList) {
            SpecialEffectsController.Operation b11 = aVar.b();
            Fragment g11 = b11.g();
            if (z10) {
                if (FragmentManager.O0(2)) {
                    Log.v("FragmentManager", "Ignoring Animation set on " + g11 + " as Animations cannot run alongside Transitions.");
                }
                aVar.a();
            } else if (z12) {
                if (FragmentManager.O0(2)) {
                    Log.v("FragmentManager", "Ignoring Animation set on " + g11 + " as Animations cannot run alongside Animators.");
                }
                aVar.a();
            } else {
                View view3 = g11.mView;
                t.a e11 = aVar.e(context);
                if (e11 != null) {
                    Animation animation = e11.f5794a;
                    if (animation != null) {
                        if (b11.f() != SpecialEffectsController.Operation.b.REMOVED) {
                            view3.startAnimation(animation);
                            aVar.a();
                        } else {
                            q().startViewTransition(view3);
                            t.b bVar = new t.b(animation, q(), view3);
                            bVar.setAnimationListener(new f(b11, this, view3, aVar));
                            view3.startAnimation(bVar);
                            if (FragmentManager.O0(2)) {
                                Log.v("FragmentManager", "Animation from operation " + b11 + " has started.");
                            }
                        }
                        aVar.c().c(new j(view3, this, aVar, b11));
                    } else {
                        throw new IllegalStateException("Required value was null.".toString());
                    }
                } else {
                    throw new IllegalStateException("Required value was null.".toString());
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void J(Animator animator, SpecialEffectsController.Operation operation) {
        animator.end();
        if (FragmentManager.O0(2)) {
            Log.v("FragmentManager", "Animator from operation " + operation + " has been canceled.");
        }
    }

    /* access modifiers changed from: private */
    public static final void K(View view, k kVar, a aVar, SpecialEffectsController.Operation operation) {
        view.clearAnimation();
        kVar.q().endViewTransition(view);
        aVar.a();
        if (FragmentManager.O0(2)) {
            Log.v("FragmentManager", "Animation from operation " + operation + " has been cancelled.");
        }
    }

    private final Map<SpecialEffectsController.Operation, Boolean> L(List<c> list, List<SpecialEffectsController.Operation> list2, boolean z10, SpecialEffectsController.Operation operation, SpecialEffectsController.Operation operation2) {
        v0 v0Var;
        View view;
        Object obj;
        View view2;
        Object obj2;
        ArrayList arrayList;
        SpecialEffectsController.Operation operation3;
        LinkedHashMap linkedHashMap;
        Object obj3;
        Object obj4;
        View view3;
        Rect rect;
        Rect rect2;
        Pair pair;
        Object obj5;
        Object obj6;
        View view4;
        Rect rect3;
        View view5;
        View view6;
        String b10;
        k kVar = this;
        boolean z11 = z10;
        SpecialEffectsController.Operation operation4 = operation;
        SpecialEffectsController.Operation operation5 = operation2;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        ArrayList arrayList2 = new ArrayList();
        for (T next : list) {
            if (!((c) next).d()) {
                arrayList2.add(next);
            }
        }
        ArrayList<c> arrayList3 = new ArrayList<>();
        for (Object next2 : arrayList2) {
            if (((c) next2).e() != null) {
                arrayList3.add(next2);
            }
        }
        v0 v0Var2 = null;
        for (c cVar : arrayList3) {
            v0 e10 = cVar.e();
            if (v0Var == null || e10 == v0Var) {
                v0Var2 = e10;
            } else {
                throw new IllegalArgumentException(("Mixing framework transitions and AndroidX transitions is not allowed. Fragment " + cVar.b().g() + " returned Transition " + cVar.h() + " which uses a different Transition type than other Fragments.").toString());
            }
        }
        if (v0Var == null) {
            for (c next3 : list) {
                linkedHashMap2.put(next3.b(), Boolean.FALSE);
                next3.a();
            }
            return linkedHashMap2;
        }
        View view7 = new View(q().getContext());
        Rect rect4 = new Rect();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        androidx.collection.a aVar = new androidx.collection.a();
        View view8 = null;
        Object obj7 = null;
        boolean z12 = false;
        for (c next4 : list) {
            if (!next4.i() || operation4 == null || operation5 == null) {
                rect2 = rect4;
                view7 = view7;
                arrayList5 = arrayList5;
                arrayList4 = arrayList4;
                linkedHashMap2 = linkedHashMap2;
                view8 = view8;
                aVar = aVar;
            } else {
                Object u10 = v0Var.u(v0Var.f(next4.g()));
                ArrayList<String> sharedElementSourceNames = operation2.g().getSharedElementSourceNames();
                ArrayList<String> sharedElementSourceNames2 = operation.g().getSharedElementSourceNames();
                View view9 = view8;
                ArrayList<String> sharedElementTargetNames = operation.g().getSharedElementTargetNames();
                LinkedHashMap linkedHashMap3 = linkedHashMap2;
                int size = sharedElementTargetNames.size();
                View view10 = view7;
                Rect rect5 = rect4;
                int i10 = 0;
                while (i10 < size) {
                    int i11 = size;
                    int indexOf = sharedElementSourceNames.indexOf(sharedElementTargetNames.get(i10));
                    if (indexOf != -1) {
                        sharedElementSourceNames.set(indexOf, sharedElementSourceNames2.get(i10));
                    }
                    i10++;
                    size = i11;
                }
                ArrayList<String> sharedElementTargetNames2 = operation2.g().getSharedElementTargetNames();
                if (!z11) {
                    pair = y.a(operation.g().getExitTransitionCallback(), operation2.g().getEnterTransitionCallback());
                } else {
                    pair = y.a(operation.g().getEnterTransitionCallback(), operation2.g().getExitTransitionCallback());
                }
                q1 q1Var = (q1) pair.a();
                q1 q1Var2 = (q1) pair.b();
                int size2 = sharedElementSourceNames.size();
                int i12 = 0;
                while (i12 < size2) {
                    aVar.put(sharedElementSourceNames.get(i12), sharedElementTargetNames2.get(i12));
                    i12++;
                    size2 = size2;
                    v0Var = v0Var;
                }
                v0 v0Var3 = v0Var;
                if (FragmentManager.O0(2)) {
                    Log.v("FragmentManager", ">>> entering view names <<<");
                    for (Iterator<String> it = sharedElementTargetNames2.iterator(); it.hasNext(); it = it) {
                        Log.v("FragmentManager", "Name: " + it.next());
                    }
                    Log.v("FragmentManager", ">>> exiting view names <<<");
                    for (Iterator<String> it2 = sharedElementSourceNames.iterator(); it2.hasNext(); it2 = it2) {
                        Log.v("FragmentManager", "Name: " + it2.next());
                    }
                }
                androidx.collection.a aVar2 = new androidx.collection.a();
                kVar.G(aVar2, operation.g().mView);
                aVar2.o(sharedElementSourceNames);
                if (q1Var != null) {
                    if (FragmentManager.O0(2)) {
                        Log.v("FragmentManager", "Executing exit callback for operation " + operation4);
                    }
                    q1Var.d(sharedElementSourceNames, aVar2);
                    int size3 = sharedElementSourceNames.size() - 1;
                    if (size3 >= 0) {
                        while (true) {
                            int i13 = size3 - 1;
                            String str = sharedElementSourceNames.get(size3);
                            View view11 = (View) aVar2.get(str);
                            if (view11 == null) {
                                aVar.remove(str);
                                obj5 = u10;
                            } else {
                                obj5 = u10;
                                if (!Intrinsics.a(str, n0.O(view11))) {
                                    aVar.put(n0.O(view11), (String) aVar.remove(str));
                                }
                            }
                            if (i13 < 0) {
                                break;
                            }
                            size3 = i13;
                            u10 = obj5;
                        }
                    } else {
                        obj5 = u10;
                    }
                } else {
                    obj5 = u10;
                    aVar.o(aVar2.keySet());
                }
                androidx.collection.a aVar3 = new androidx.collection.a();
                kVar.G(aVar3, operation2.g().mView);
                aVar3.o(sharedElementTargetNames2);
                aVar3.o(aVar.values());
                if (q1Var2 != null) {
                    if (FragmentManager.O0(2)) {
                        Log.v("FragmentManager", "Executing enter callback for operation " + operation5);
                    }
                    q1Var2.d(sharedElementTargetNames2, aVar3);
                    int size4 = sharedElementTargetNames2.size() - 1;
                    if (size4 >= 0) {
                        while (true) {
                            int i14 = size4 - 1;
                            String str2 = sharedElementTargetNames2.get(size4);
                            View view12 = (View) aVar3.get(str2);
                            if (view12 == null) {
                                String b11 = t0.b(aVar, str2);
                                if (b11 != null) {
                                    aVar.remove(b11);
                                }
                            } else if (!Intrinsics.a(str2, n0.O(view12)) && (b10 = t0.b(aVar, str2)) != null) {
                                aVar.put(b10, n0.O(view12));
                            }
                            if (i14 < 0) {
                                break;
                            }
                            size4 = i14;
                        }
                    }
                } else {
                    t0.d(aVar, aVar3);
                }
                kVar.H(aVar2, aVar.keySet());
                kVar.H(aVar3, aVar.values());
                if (aVar.isEmpty()) {
                    arrayList4.clear();
                    arrayList5.clear();
                    rect4 = rect5;
                    view8 = view9;
                    linkedHashMap2 = linkedHashMap3;
                    view7 = view10;
                    v0Var = v0Var3;
                    obj7 = null;
                } else {
                    t0.a(operation2.g(), operation.g(), z11, aVar2, true);
                    k0.a(q(), new e(operation5, operation4, z11, aVar3));
                    arrayList4.addAll(aVar2.values());
                    if (!sharedElementSourceNames.isEmpty()) {
                        view4 = (View) aVar2.get(sharedElementSourceNames.get(0));
                        obj6 = obj5;
                        v0Var = v0Var3;
                        v0Var.p(obj6, view4);
                    } else {
                        obj6 = obj5;
                        v0Var = v0Var3;
                        view4 = view9;
                    }
                    arrayList5.addAll(aVar3.values());
                    if (!(!sharedElementTargetNames2.isEmpty()) || (view6 = (View) aVar3.get(sharedElementTargetNames2.get(0))) == null) {
                        rect3 = rect5;
                        view5 = view10;
                    } else {
                        rect3 = rect5;
                        k0.a(q(), new f(v0Var, view6, rect3));
                        view5 = view10;
                        z12 = true;
                    }
                    v0Var.s(obj6, view5, arrayList4);
                    obj7 = obj6;
                    ArrayList arrayList6 = arrayList5;
                    rect2 = rect3;
                    v0Var.n(obj7, (Object) null, (ArrayList<View>) null, (Object) null, (ArrayList<View>) null, obj6, arrayList6);
                    Boolean bool = Boolean.TRUE;
                    LinkedHashMap linkedHashMap4 = linkedHashMap3;
                    linkedHashMap4.put(operation4, bool);
                    linkedHashMap4.put(operation5, bool);
                    view8 = view4;
                    arrayList5 = arrayList6;
                    arrayList4 = arrayList4;
                    aVar = aVar;
                    view7 = view5;
                    linkedHashMap2 = linkedHashMap4;
                }
            }
            rect4 = rect2;
        }
        View view13 = view8;
        androidx.collection.a aVar4 = aVar;
        ArrayList arrayList7 = arrayList5;
        ArrayList arrayList8 = arrayList4;
        Rect rect6 = rect4;
        LinkedHashMap linkedHashMap5 = linkedHashMap2;
        View view14 = view7;
        ArrayList arrayList9 = new ArrayList();
        Iterator<c> it3 = list.iterator();
        Object obj8 = null;
        Object obj9 = null;
        while (it3.hasNext()) {
            c next5 = it3.next();
            if (next5.d()) {
                linkedHashMap5.put(next5.b(), Boolean.FALSE);
                next5.a();
            } else {
                Object f10 = v0Var.f(next5.h());
                SpecialEffectsController.Operation b12 = next5.b();
                boolean z13 = obj7 != null && (b12 == operation4 || b12 == operation5);
                if (f10 != null) {
                    LinkedHashMap linkedHashMap6 = linkedHashMap5;
                    ArrayList arrayList10 = new ArrayList();
                    Iterator<c> it4 = it3;
                    kVar.E(arrayList10, b12.g().mView);
                    if (z13) {
                        if (b12 == operation4) {
                            arrayList10.removeAll(z.X0(arrayList8));
                        } else {
                            arrayList10.removeAll(z.X0(arrayList7));
                        }
                    }
                    if (arrayList10.isEmpty()) {
                        v0Var.a(f10, view14);
                        view = view14;
                        obj = obj7;
                        obj4 = obj8;
                        obj3 = obj9;
                        arrayList = arrayList10;
                        view2 = view13;
                        linkedHashMap = linkedHashMap6;
                        operation3 = b12;
                        obj2 = f10;
                        List<SpecialEffectsController.Operation> list3 = list2;
                    } else {
                        v0Var.b(f10, arrayList10);
                        SpecialEffectsController.Operation operation6 = b12;
                        view2 = view13;
                        obj = obj7;
                        Object obj10 = f10;
                        obj4 = obj8;
                        view = view14;
                        obj3 = obj9;
                        ArrayList arrayList11 = arrayList10;
                        linkedHashMap = linkedHashMap6;
                        v0Var.n(f10, f10, arrayList10, (Object) null, (ArrayList<View>) null, (Object) null, (ArrayList<View>) null);
                        if (operation6.f() == SpecialEffectsController.Operation.b.GONE) {
                            operation3 = operation6;
                            list2.remove(operation3);
                            arrayList = arrayList11;
                            ArrayList arrayList12 = new ArrayList(arrayList);
                            arrayList12.remove(operation3.g().mView);
                            obj2 = obj10;
                            v0Var.m(obj2, operation3.g().mView, arrayList12);
                            k0.a(q(), new g(arrayList));
                        } else {
                            List<SpecialEffectsController.Operation> list4 = list2;
                            operation3 = operation6;
                            obj2 = obj10;
                            arrayList = arrayList11;
                        }
                    }
                    if (operation3.f() == SpecialEffectsController.Operation.b.VISIBLE) {
                        arrayList9.addAll(arrayList);
                        rect = rect6;
                        if (z12) {
                            v0Var.o(obj2, rect);
                        }
                        view3 = view2;
                    } else {
                        rect = rect6;
                        view3 = view2;
                        v0Var.p(obj2, view3);
                    }
                    linkedHashMap.put(operation3, Boolean.TRUE);
                    if (next5.j()) {
                        obj9 = v0Var.k(obj3, obj2, (Object) null);
                    } else {
                        obj4 = v0Var.k(obj4, obj2, (Object) null);
                        obj9 = obj3;
                    }
                    linkedHashMap5 = linkedHashMap;
                    rect6 = rect;
                    view13 = view3;
                    obj7 = obj;
                    view14 = view;
                    it3 = it4;
                    obj8 = obj4;
                    kVar = this;
                } else if (!z13) {
                    linkedHashMap5.put(b12, Boolean.FALSE);
                    next5.a();
                }
            }
        }
        LinkedHashMap linkedHashMap7 = linkedHashMap5;
        Object obj11 = obj7;
        Object j10 = v0Var.j(obj9, obj8, obj11);
        if (j10 == null) {
            return linkedHashMap7;
        }
        ArrayList<c> arrayList13 = new ArrayList<>();
        for (T next6 : list) {
            if (!((c) next6).d()) {
                arrayList13.add(next6);
            }
        }
        for (c cVar2 : arrayList13) {
            Object h10 = cVar2.h();
            SpecialEffectsController.Operation b13 = cVar2.b();
            boolean z14 = obj11 != null && (b13 == operation4 || b13 == operation5);
            if (h10 != null || z14) {
                if (!n0.Z(q())) {
                    if (FragmentManager.O0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Container " + q() + " has not been laid out. Completing operation " + b13);
                    }
                    cVar2.a();
                } else {
                    v0Var.q(cVar2.b().g(), j10, cVar2.c(), new h(cVar2, b13));
                }
            }
        }
        if (!n0.Z(q())) {
            return linkedHashMap7;
        }
        t0.e(arrayList9, 4);
        ArrayList<String> l10 = v0Var.l(arrayList7);
        if (FragmentManager.O0(2)) {
            Log.v("FragmentManager", ">>>>> Beginning transition <<<<<");
            Log.v("FragmentManager", ">>>>> SharedElementFirstOutViews <<<<<");
            Iterator it5 = arrayList8.iterator();
            while (it5.hasNext()) {
                View view15 = (View) it5.next();
                Log.v("FragmentManager", "View: " + view15 + " Name: " + n0.O(view15));
            }
            Log.v("FragmentManager", ">>>>> SharedElementLastInViews <<<<<");
            Iterator it6 = arrayList7.iterator();
            while (it6.hasNext()) {
                View view16 = (View) it6.next();
                Log.v("FragmentManager", "View: " + view16 + " Name: " + n0.O(view16));
            }
        }
        v0Var.c(q(), j10);
        v0Var.r(q(), arrayList8, arrayList7, l10, aVar4);
        t0.e(arrayList9, 0);
        v0Var.t(obj11, arrayList8, arrayList7);
        return linkedHashMap7;
    }

    /* access modifiers changed from: private */
    public static final void M(v0 v0Var, View view, Rect rect) {
        v0Var.h(view, rect);
    }

    /* access modifiers changed from: private */
    public static final void N(ArrayList arrayList) {
        t0.e(arrayList, 4);
    }

    /* access modifiers changed from: private */
    public static final void O(c cVar, SpecialEffectsController.Operation operation) {
        cVar.a();
        if (FragmentManager.O0(2)) {
            Log.v("FragmentManager", "Transition for operation " + operation + " has completed");
        }
    }

    /* access modifiers changed from: private */
    public static final void P(SpecialEffectsController.Operation operation, SpecialEffectsController.Operation operation2, boolean z10, androidx.collection.a aVar) {
        t0.a(operation.g(), operation2.g(), z10, aVar, false);
    }

    private final void Q(List<? extends SpecialEffectsController.Operation> list) {
        Fragment g10 = ((SpecialEffectsController.Operation) z.t0(list)).g();
        for (SpecialEffectsController.Operation operation : list) {
            operation.g().mAnimationInfo.f5544c = g10.mAnimationInfo.f5544c;
            operation.g().mAnimationInfo.f5545d = g10.mAnimationInfo.f5545d;
            operation.g().mAnimationInfo.f5546e = g10.mAnimationInfo.f5546e;
            operation.g().mAnimationInfo.f5547f = g10.mAnimationInfo.f5547f;
        }
    }

    public void j(@NotNull List<? extends SpecialEffectsController.Operation> list, boolean z10) {
        SpecialEffectsController.Operation operation;
        T t10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14 = z10;
        Iterator<T> it = list.iterator();
        while (true) {
            operation = null;
            if (!it.hasNext()) {
                t10 = null;
                break;
            }
            t10 = it.next();
            SpecialEffectsController.Operation operation2 = (SpecialEffectsController.Operation) t10;
            SpecialEffectsController.Operation.b a10 = SpecialEffectsController.Operation.b.Companion.a(operation2.g().mView);
            SpecialEffectsController.Operation.b bVar = SpecialEffectsController.Operation.b.VISIBLE;
            if (a10 != bVar || operation2.f() == bVar) {
                z13 = false;
                continue;
            } else {
                z13 = true;
                continue;
            }
            if (z13) {
                break;
            }
        }
        SpecialEffectsController.Operation operation3 = (SpecialEffectsController.Operation) t10;
        ListIterator<? extends SpecialEffectsController.Operation> listIterator = list.listIterator(list.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                break;
            }
            Object previous = listIterator.previous();
            SpecialEffectsController.Operation operation4 = (SpecialEffectsController.Operation) previous;
            SpecialEffectsController.Operation.b a11 = SpecialEffectsController.Operation.b.Companion.a(operation4.g().mView);
            SpecialEffectsController.Operation.b bVar2 = SpecialEffectsController.Operation.b.VISIBLE;
            if (a11 == bVar2 || operation4.f() != bVar2) {
                z12 = false;
                continue;
            } else {
                z12 = true;
                continue;
            }
            if (z12) {
                operation = previous;
                break;
            }
        }
        SpecialEffectsController.Operation operation5 = operation;
        if (FragmentManager.O0(2)) {
            Log.v("FragmentManager", "Executing operations from " + operation3 + " to " + operation5);
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        List<SpecialEffectsController.Operation> V0 = z.V0(list);
        Q(list);
        for (SpecialEffectsController.Operation operation6 : list) {
            androidx.core.os.e eVar = new androidx.core.os.e();
            operation6.k(eVar);
            arrayList.add(new a(operation6, eVar, z14));
            androidx.core.os.e eVar2 = new androidx.core.os.e();
            operation6.k(eVar2);
            if (!z14 ? operation6 != operation5 : operation6 != operation3) {
                z11 = false;
            } else {
                z11 = true;
            }
            arrayList2.add(new c(operation6, eVar2, z14, z11));
            operation6.b(new d(V0, operation6, this));
        }
        Map<SpecialEffectsController.Operation, Boolean> L = L(arrayList2, V0, z10, operation3, operation5);
        I(arrayList, V0, L.containsValue(Boolean.TRUE), L);
        for (SpecialEffectsController.Operation D : V0) {
            D(D);
        }
        V0.clear();
        if (FragmentManager.O0(2)) {
            Log.v("FragmentManager", "Completed executing operations from " + operation3 + " to " + operation5);
        }
    }
}
