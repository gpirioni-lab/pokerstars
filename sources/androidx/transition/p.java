package androidx.transition;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.n0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

public class p {

    /* renamed from: a  reason: collision with root package name */
    private static n f6998a = new b();

    /* renamed from: b  reason: collision with root package name */
    private static ThreadLocal<WeakReference<androidx.collection.a<ViewGroup, ArrayList<n>>>> f6999b = new ThreadLocal<>();

    /* renamed from: c  reason: collision with root package name */
    static ArrayList<ViewGroup> f7000c = new ArrayList<>();

    private static class a implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

        /* renamed from: a  reason: collision with root package name */
        n f7001a;

        /* renamed from: b  reason: collision with root package name */
        ViewGroup f7002b;

        /* renamed from: androidx.transition.p$a$a  reason: collision with other inner class name */
        class C0106a extends o {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ androidx.collection.a f7003a;

            C0106a(androidx.collection.a aVar) {
                this.f7003a = aVar;
            }

            public void onTransitionEnd(@NonNull n nVar) {
                ((ArrayList) this.f7003a.get(a.this.f7002b)).remove(nVar);
                nVar.removeListener(this);
            }
        }

        a(n nVar, ViewGroup viewGroup) {
            this.f7001a = nVar;
            this.f7002b = viewGroup;
        }

        private void a() {
            this.f7002b.getViewTreeObserver().removeOnPreDrawListener(this);
            this.f7002b.removeOnAttachStateChangeListener(this);
        }

        public boolean onPreDraw() {
            a();
            if (!p.f7000c.remove(this.f7002b)) {
                return true;
            }
            androidx.collection.a<ViewGroup, ArrayList<n>> c10 = p.c();
            ArrayList arrayList = c10.get(this.f7002b);
            ArrayList arrayList2 = null;
            if (arrayList == null) {
                arrayList = new ArrayList();
                c10.put(this.f7002b, arrayList);
            } else if (arrayList.size() > 0) {
                arrayList2 = new ArrayList(arrayList);
            }
            arrayList.add(this.f7001a);
            this.f7001a.addListener(new C0106a(c10));
            this.f7001a.captureValues(this.f7002b, false);
            if (arrayList2 != null) {
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    ((n) it.next()).resume(this.f7002b);
                }
            }
            this.f7001a.playTransition(this.f7002b);
            return true;
        }

        public void onViewAttachedToWindow(View view) {
        }

        public void onViewDetachedFromWindow(View view) {
            a();
            p.f7000c.remove(this.f7002b);
            ArrayList arrayList = p.c().get(this.f7002b);
            if (arrayList != null && arrayList.size() > 0) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((n) it.next()).resume(this.f7002b);
                }
            }
            this.f7001a.clearValues(true);
        }
    }

    public static void a(@NonNull ViewGroup viewGroup) {
        b(viewGroup, (n) null);
    }

    public static void b(@NonNull ViewGroup viewGroup, @Nullable n nVar) {
        if (!f7000c.contains(viewGroup) && n0.Z(viewGroup)) {
            f7000c.add(viewGroup);
            if (nVar == null) {
                nVar = f6998a;
            }
            n clone = nVar.clone();
            e(viewGroup, clone);
            l.c(viewGroup, (l) null);
            d(viewGroup, clone);
        }
    }

    static androidx.collection.a<ViewGroup, ArrayList<n>> c() {
        androidx.collection.a<ViewGroup, ArrayList<n>> aVar;
        WeakReference weakReference = f6999b.get();
        if (weakReference != null && (aVar = (androidx.collection.a) weakReference.get()) != null) {
            return aVar;
        }
        androidx.collection.a<ViewGroup, ArrayList<n>> aVar2 = new androidx.collection.a<>();
        f6999b.set(new WeakReference(aVar2));
        return aVar2;
    }

    private static void d(ViewGroup viewGroup, n nVar) {
        if (nVar != null && viewGroup != null) {
            a aVar = new a(nVar, viewGroup);
            viewGroup.addOnAttachStateChangeListener(aVar);
            viewGroup.getViewTreeObserver().addOnPreDrawListener(aVar);
        }
    }

    private static void e(ViewGroup viewGroup, n nVar) {
        ArrayList arrayList = c().get(viewGroup);
        if (arrayList != null && arrayList.size() > 0) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((n) it.next()).pause(viewGroup);
            }
        }
        if (nVar != null) {
            nVar.captureValues(viewGroup, true);
        }
        l b10 = l.b(viewGroup);
        if (b10 != null) {
            b10.a();
        }
    }
}
