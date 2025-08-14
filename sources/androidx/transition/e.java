package androidx.transition;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.fragment.app.v0;
import androidx.transition.n;
import java.util.ArrayList;
import java.util.List;

@SuppressLint({"RestrictedApi"})
public class e extends v0 {

    class a extends n.f {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Rect f6948a;

        a(Rect rect) {
            this.f6948a = rect;
        }

        public Rect a(@NonNull n nVar) {
            return this.f6948a;
        }
    }

    class b implements n.g {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ View f6950a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ ArrayList f6951b;

        b(View view, ArrayList arrayList) {
            this.f6950a = view;
            this.f6951b = arrayList;
        }

        public void onTransitionCancel(@NonNull n nVar) {
        }

        public void onTransitionEnd(@NonNull n nVar) {
            nVar.removeListener(this);
            this.f6950a.setVisibility(8);
            int size = this.f6951b.size();
            for (int i10 = 0; i10 < size; i10++) {
                ((View) this.f6951b.get(i10)).setVisibility(0);
            }
        }

        public void onTransitionPause(@NonNull n nVar) {
        }

        public void onTransitionResume(@NonNull n nVar) {
        }

        public void onTransitionStart(@NonNull n nVar) {
        }
    }

    class c extends o {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Object f6953a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ ArrayList f6954b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ Object f6955c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ ArrayList f6956d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ Object f6957e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ ArrayList f6958f;

        c(Object obj, ArrayList arrayList, Object obj2, ArrayList arrayList2, Object obj3, ArrayList arrayList3) {
            this.f6953a = obj;
            this.f6954b = arrayList;
            this.f6955c = obj2;
            this.f6956d = arrayList2;
            this.f6957e = obj3;
            this.f6958f = arrayList3;
        }

        public void onTransitionEnd(@NonNull n nVar) {
            nVar.removeListener(this);
        }

        public void onTransitionStart(@NonNull n nVar) {
            Object obj = this.f6953a;
            if (obj != null) {
                e.this.w(obj, this.f6954b, (ArrayList<View>) null);
            }
            Object obj2 = this.f6955c;
            if (obj2 != null) {
                e.this.w(obj2, this.f6956d, (ArrayList<View>) null);
            }
            Object obj3 = this.f6957e;
            if (obj3 != null) {
                e.this.w(obj3, this.f6958f, (ArrayList<View>) null);
            }
        }
    }

    class d extends n.f {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Rect f6960a;

        d(Rect rect) {
            this.f6960a = rect;
        }

        public Rect a(@NonNull n nVar) {
            Rect rect = this.f6960a;
            if (rect == null || rect.isEmpty()) {
                return null;
            }
            return this.f6960a;
        }
    }

    private static boolean v(n nVar) {
        if (!v0.i(nVar.getTargetIds()) || !v0.i(nVar.getTargetNames()) || !v0.i(nVar.getTargetTypes())) {
            return true;
        }
        return false;
    }

    public void a(Object obj, View view) {
        if (obj != null) {
            ((n) obj).addTarget(view);
        }
    }

    public void b(Object obj, ArrayList<View> arrayList) {
        n nVar = (n) obj;
        if (nVar != null) {
            int i10 = 0;
            if (nVar instanceof r) {
                r rVar = (r) nVar;
                int k10 = rVar.k();
                while (i10 < k10) {
                    b(rVar.j(i10), arrayList);
                    i10++;
                }
            } else if (!v(nVar) && v0.i(nVar.getTargets())) {
                int size = arrayList.size();
                while (i10 < size) {
                    nVar.addTarget(arrayList.get(i10));
                    i10++;
                }
            }
        }
    }

    public void c(ViewGroup viewGroup, Object obj) {
        p.b(viewGroup, (n) obj);
    }

    public boolean e(Object obj) {
        return obj instanceof n;
    }

    public Object f(Object obj) {
        if (obj != null) {
            return ((n) obj).clone();
        }
        return null;
    }

    public Object j(Object obj, Object obj2, Object obj3) {
        n nVar = (n) obj;
        n nVar2 = (n) obj2;
        n nVar3 = (n) obj3;
        if (nVar != null && nVar2 != null) {
            nVar = new r().h(nVar).h(nVar2).t(1);
        } else if (nVar == null) {
            if (nVar2 != null) {
                nVar = nVar2;
            } else {
                nVar = null;
            }
        }
        if (nVar3 == null) {
            return nVar;
        }
        r rVar = new r();
        if (nVar != null) {
            rVar.h(nVar);
        }
        rVar.h(nVar3);
        return rVar;
    }

    public Object k(Object obj, Object obj2, Object obj3) {
        r rVar = new r();
        if (obj != null) {
            rVar.h((n) obj);
        }
        if (obj2 != null) {
            rVar.h((n) obj2);
        }
        if (obj3 != null) {
            rVar.h((n) obj3);
        }
        return rVar;
    }

    public void m(Object obj, View view, ArrayList<View> arrayList) {
        ((n) obj).addListener(new b(view, arrayList));
    }

    public void n(Object obj, Object obj2, ArrayList<View> arrayList, Object obj3, ArrayList<View> arrayList2, Object obj4, ArrayList<View> arrayList3) {
        ((n) obj).addListener(new c(obj2, arrayList, obj3, arrayList2, obj4, arrayList3));
    }

    public void o(Object obj, Rect rect) {
        if (obj != null) {
            ((n) obj).setEpicenterCallback(new d(rect));
        }
    }

    public void p(Object obj, View view) {
        if (view != null) {
            Rect rect = new Rect();
            h(view, rect);
            ((n) obj).setEpicenterCallback(new a(rect));
        }
    }

    public void s(Object obj, View view, ArrayList<View> arrayList) {
        r rVar = (r) obj;
        List<View> targets = rVar.getTargets();
        targets.clear();
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            v0.d(targets, arrayList.get(i10));
        }
        targets.add(view);
        arrayList.add(view);
        b(rVar, arrayList);
    }

    public void t(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2) {
        r rVar = (r) obj;
        if (rVar != null) {
            rVar.getTargets().clear();
            rVar.getTargets().addAll(arrayList2);
            w(rVar, arrayList, arrayList2);
        }
    }

    public Object u(Object obj) {
        if (obj == null) {
            return null;
        }
        r rVar = new r();
        rVar.h((n) obj);
        return rVar;
    }

    public void w(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2) {
        int i10;
        n nVar = (n) obj;
        int i11 = 0;
        if (nVar instanceof r) {
            r rVar = (r) nVar;
            int k10 = rVar.k();
            while (i11 < k10) {
                w(rVar.j(i11), arrayList, arrayList2);
                i11++;
            }
        } else if (!v(nVar)) {
            List<View> targets = nVar.getTargets();
            if (targets.size() == arrayList.size() && targets.containsAll(arrayList)) {
                if (arrayList2 == null) {
                    i10 = 0;
                } else {
                    i10 = arrayList2.size();
                }
                while (i11 < i10) {
                    nVar.addTarget(arrayList2.get(i11));
                    i11++;
                }
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    nVar.removeTarget(arrayList.get(size));
                }
            }
        }
    }
}
