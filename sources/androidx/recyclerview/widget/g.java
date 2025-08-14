package androidx.recyclerview.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.annotation.NonNull;
import androidx.core.view.n0;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class g extends v {

    /* renamed from: s  reason: collision with root package name */
    private static TimeInterpolator f6380s;

    /* renamed from: h  reason: collision with root package name */
    private ArrayList<RecyclerView.f0> f6381h = new ArrayList<>();

    /* renamed from: i  reason: collision with root package name */
    private ArrayList<RecyclerView.f0> f6382i = new ArrayList<>();

    /* renamed from: j  reason: collision with root package name */
    private ArrayList<j> f6383j = new ArrayList<>();

    /* renamed from: k  reason: collision with root package name */
    private ArrayList<i> f6384k = new ArrayList<>();

    /* renamed from: l  reason: collision with root package name */
    ArrayList<ArrayList<RecyclerView.f0>> f6385l = new ArrayList<>();

    /* renamed from: m  reason: collision with root package name */
    ArrayList<ArrayList<j>> f6386m = new ArrayList<>();

    /* renamed from: n  reason: collision with root package name */
    ArrayList<ArrayList<i>> f6387n = new ArrayList<>();

    /* renamed from: o  reason: collision with root package name */
    ArrayList<RecyclerView.f0> f6388o = new ArrayList<>();

    /* renamed from: p  reason: collision with root package name */
    ArrayList<RecyclerView.f0> f6389p = new ArrayList<>();

    /* renamed from: q  reason: collision with root package name */
    ArrayList<RecyclerView.f0> f6390q = new ArrayList<>();

    /* renamed from: r  reason: collision with root package name */
    ArrayList<RecyclerView.f0> f6391r = new ArrayList<>();

    class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ArrayList f6392a;

        a(ArrayList arrayList) {
            this.f6392a = arrayList;
        }

        public void run() {
            Iterator it = this.f6392a.iterator();
            while (it.hasNext()) {
                j jVar = (j) it.next();
                g.this.T(jVar.f6426a, jVar.f6427b, jVar.f6428c, jVar.f6429d, jVar.f6430e);
            }
            this.f6392a.clear();
            g.this.f6386m.remove(this.f6392a);
        }
    }

    class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ArrayList f6394a;

        b(ArrayList arrayList) {
            this.f6394a = arrayList;
        }

        public void run() {
            Iterator it = this.f6394a.iterator();
            while (it.hasNext()) {
                g.this.S((i) it.next());
            }
            this.f6394a.clear();
            g.this.f6387n.remove(this.f6394a);
        }
    }

    class c implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ArrayList f6396a;

        c(ArrayList arrayList) {
            this.f6396a = arrayList;
        }

        public void run() {
            Iterator it = this.f6396a.iterator();
            while (it.hasNext()) {
                g.this.R((RecyclerView.f0) it.next());
            }
            this.f6396a.clear();
            g.this.f6385l.remove(this.f6396a);
        }
    }

    class d extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ RecyclerView.f0 f6398a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ ViewPropertyAnimator f6399b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ View f6400c;

        d(RecyclerView.f0 f0Var, ViewPropertyAnimator viewPropertyAnimator, View view) {
            this.f6398a = f0Var;
            this.f6399b = viewPropertyAnimator;
            this.f6400c = view;
        }

        public void onAnimationEnd(Animator animator) {
            this.f6399b.setListener((Animator.AnimatorListener) null);
            this.f6400c.setAlpha(1.0f);
            g.this.G(this.f6398a);
            g.this.f6390q.remove(this.f6398a);
            g.this.W();
        }

        public void onAnimationStart(Animator animator) {
            g.this.H(this.f6398a);
        }
    }

    class e extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ RecyclerView.f0 f6402a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ View f6403b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ ViewPropertyAnimator f6404c;

        e(RecyclerView.f0 f0Var, View view, ViewPropertyAnimator viewPropertyAnimator) {
            this.f6402a = f0Var;
            this.f6403b = view;
            this.f6404c = viewPropertyAnimator;
        }

        public void onAnimationCancel(Animator animator) {
            this.f6403b.setAlpha(1.0f);
        }

        public void onAnimationEnd(Animator animator) {
            this.f6404c.setListener((Animator.AnimatorListener) null);
            g.this.A(this.f6402a);
            g.this.f6388o.remove(this.f6402a);
            g.this.W();
        }

        public void onAnimationStart(Animator animator) {
            g.this.B(this.f6402a);
        }
    }

    class f extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ RecyclerView.f0 f6406a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f6407b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ View f6408c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ int f6409d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ ViewPropertyAnimator f6410e;

        f(RecyclerView.f0 f0Var, int i10, View view, int i11, ViewPropertyAnimator viewPropertyAnimator) {
            this.f6406a = f0Var;
            this.f6407b = i10;
            this.f6408c = view;
            this.f6409d = i11;
            this.f6410e = viewPropertyAnimator;
        }

        public void onAnimationCancel(Animator animator) {
            if (this.f6407b != 0) {
                this.f6408c.setTranslationX(0.0f);
            }
            if (this.f6409d != 0) {
                this.f6408c.setTranslationY(0.0f);
            }
        }

        public void onAnimationEnd(Animator animator) {
            this.f6410e.setListener((Animator.AnimatorListener) null);
            g.this.E(this.f6406a);
            g.this.f6389p.remove(this.f6406a);
            g.this.W();
        }

        public void onAnimationStart(Animator animator) {
            g.this.F(this.f6406a);
        }
    }

    /* renamed from: androidx.recyclerview.widget.g$g  reason: collision with other inner class name */
    class C0094g extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ i f6412a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ ViewPropertyAnimator f6413b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ View f6414c;

        C0094g(i iVar, ViewPropertyAnimator viewPropertyAnimator, View view) {
            this.f6412a = iVar;
            this.f6413b = viewPropertyAnimator;
            this.f6414c = view;
        }

        public void onAnimationEnd(Animator animator) {
            this.f6413b.setListener((Animator.AnimatorListener) null);
            this.f6414c.setAlpha(1.0f);
            this.f6414c.setTranslationX(0.0f);
            this.f6414c.setTranslationY(0.0f);
            g.this.C(this.f6412a.f6420a, true);
            g.this.f6391r.remove(this.f6412a.f6420a);
            g.this.W();
        }

        public void onAnimationStart(Animator animator) {
            g.this.D(this.f6412a.f6420a, true);
        }
    }

    class h extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ i f6416a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ ViewPropertyAnimator f6417b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ View f6418c;

        h(i iVar, ViewPropertyAnimator viewPropertyAnimator, View view) {
            this.f6416a = iVar;
            this.f6417b = viewPropertyAnimator;
            this.f6418c = view;
        }

        public void onAnimationEnd(Animator animator) {
            this.f6417b.setListener((Animator.AnimatorListener) null);
            this.f6418c.setAlpha(1.0f);
            this.f6418c.setTranslationX(0.0f);
            this.f6418c.setTranslationY(0.0f);
            g.this.C(this.f6416a.f6421b, false);
            g.this.f6391r.remove(this.f6416a.f6421b);
            g.this.W();
        }

        public void onAnimationStart(Animator animator) {
            g.this.D(this.f6416a.f6421b, false);
        }
    }

    private static class j {

        /* renamed from: a  reason: collision with root package name */
        public RecyclerView.f0 f6426a;

        /* renamed from: b  reason: collision with root package name */
        public int f6427b;

        /* renamed from: c  reason: collision with root package name */
        public int f6428c;

        /* renamed from: d  reason: collision with root package name */
        public int f6429d;

        /* renamed from: e  reason: collision with root package name */
        public int f6430e;

        j(RecyclerView.f0 f0Var, int i10, int i11, int i12, int i13) {
            this.f6426a = f0Var;
            this.f6427b = i10;
            this.f6428c = i11;
            this.f6429d = i12;
            this.f6430e = i13;
        }
    }

    private void U(RecyclerView.f0 f0Var) {
        View view = f0Var.itemView;
        ViewPropertyAnimator animate = view.animate();
        this.f6390q.add(f0Var);
        animate.setDuration(o()).alpha(0.0f).setListener(new d(f0Var, animate, view)).start();
    }

    private void X(List<i> list, RecyclerView.f0 f0Var) {
        for (int size = list.size() - 1; size >= 0; size--) {
            i iVar = list.get(size);
            if (Z(iVar, f0Var) && iVar.f6420a == null && iVar.f6421b == null) {
                list.remove(iVar);
            }
        }
    }

    private void Y(i iVar) {
        RecyclerView.f0 f0Var = iVar.f6420a;
        if (f0Var != null) {
            Z(iVar, f0Var);
        }
        RecyclerView.f0 f0Var2 = iVar.f6421b;
        if (f0Var2 != null) {
            Z(iVar, f0Var2);
        }
    }

    private boolean Z(i iVar, RecyclerView.f0 f0Var) {
        boolean z10 = false;
        if (iVar.f6421b == f0Var) {
            iVar.f6421b = null;
        } else if (iVar.f6420a != f0Var) {
            return false;
        } else {
            iVar.f6420a = null;
            z10 = true;
        }
        f0Var.itemView.setAlpha(1.0f);
        f0Var.itemView.setTranslationX(0.0f);
        f0Var.itemView.setTranslationY(0.0f);
        C(f0Var, z10);
        return true;
    }

    private void a0(RecyclerView.f0 f0Var) {
        if (f6380s == null) {
            f6380s = new ValueAnimator().getInterpolator();
        }
        f0Var.itemView.animate().setInterpolator(f6380s);
        j(f0Var);
    }

    /* access modifiers changed from: package-private */
    public void R(RecyclerView.f0 f0Var) {
        View view = f0Var.itemView;
        ViewPropertyAnimator animate = view.animate();
        this.f6388o.add(f0Var);
        animate.alpha(1.0f).setDuration(l()).setListener(new e(f0Var, view, animate)).start();
    }

    /* access modifiers changed from: package-private */
    public void S(i iVar) {
        View view;
        RecyclerView.f0 f0Var = iVar.f6420a;
        View view2 = null;
        if (f0Var == null) {
            view = null;
        } else {
            view = f0Var.itemView;
        }
        RecyclerView.f0 f0Var2 = iVar.f6421b;
        if (f0Var2 != null) {
            view2 = f0Var2.itemView;
        }
        if (view != null) {
            ViewPropertyAnimator duration = view.animate().setDuration(m());
            this.f6391r.add(iVar.f6420a);
            duration.translationX((float) (iVar.f6424e - iVar.f6422c));
            duration.translationY((float) (iVar.f6425f - iVar.f6423d));
            duration.alpha(0.0f).setListener(new C0094g(iVar, duration, view)).start();
        }
        if (view2 != null) {
            ViewPropertyAnimator animate = view2.animate();
            this.f6391r.add(iVar.f6421b);
            animate.translationX(0.0f).translationY(0.0f).setDuration(m()).alpha(1.0f).setListener(new h(iVar, animate, view2)).start();
        }
    }

    /* access modifiers changed from: package-private */
    public void T(RecyclerView.f0 f0Var, int i10, int i11, int i12, int i13) {
        View view = f0Var.itemView;
        int i14 = i12 - i10;
        int i15 = i13 - i11;
        if (i14 != 0) {
            view.animate().translationX(0.0f);
        }
        if (i15 != 0) {
            view.animate().translationY(0.0f);
        }
        ViewPropertyAnimator animate = view.animate();
        this.f6389p.add(f0Var);
        animate.setDuration(n()).setListener(new f(f0Var, i14, view, i15, animate)).start();
    }

    /* access modifiers changed from: package-private */
    public void V(List<RecyclerView.f0> list) {
        for (int size = list.size() - 1; size >= 0; size--) {
            list.get(size).itemView.animate().cancel();
        }
    }

    /* access modifiers changed from: package-private */
    public void W() {
        if (!p()) {
            i();
        }
    }

    public boolean g(@NonNull RecyclerView.f0 f0Var, @NonNull List<Object> list) {
        return !list.isEmpty() || super.g(f0Var, list);
    }

    @SuppressLint({"UnknownNullness"})
    public void j(RecyclerView.f0 f0Var) {
        View view = f0Var.itemView;
        view.animate().cancel();
        int size = this.f6383j.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            } else if (this.f6383j.get(size).f6426a == f0Var) {
                view.setTranslationY(0.0f);
                view.setTranslationX(0.0f);
                E(f0Var);
                this.f6383j.remove(size);
            }
        }
        X(this.f6384k, f0Var);
        if (this.f6381h.remove(f0Var)) {
            view.setAlpha(1.0f);
            G(f0Var);
        }
        if (this.f6382i.remove(f0Var)) {
            view.setAlpha(1.0f);
            A(f0Var);
        }
        for (int size2 = this.f6387n.size() - 1; size2 >= 0; size2--) {
            ArrayList arrayList = this.f6387n.get(size2);
            X(arrayList, f0Var);
            if (arrayList.isEmpty()) {
                this.f6387n.remove(size2);
            }
        }
        for (int size3 = this.f6386m.size() - 1; size3 >= 0; size3--) {
            ArrayList arrayList2 = this.f6386m.get(size3);
            int size4 = arrayList2.size() - 1;
            while (true) {
                if (size4 < 0) {
                    break;
                } else if (((j) arrayList2.get(size4)).f6426a == f0Var) {
                    view.setTranslationY(0.0f);
                    view.setTranslationX(0.0f);
                    E(f0Var);
                    arrayList2.remove(size4);
                    if (arrayList2.isEmpty()) {
                        this.f6386m.remove(size3);
                    }
                } else {
                    size4--;
                }
            }
        }
        for (int size5 = this.f6385l.size() - 1; size5 >= 0; size5--) {
            ArrayList arrayList3 = this.f6385l.get(size5);
            if (arrayList3.remove(f0Var)) {
                view.setAlpha(1.0f);
                A(f0Var);
                if (arrayList3.isEmpty()) {
                    this.f6385l.remove(size5);
                }
            }
        }
        this.f6390q.remove(f0Var);
        this.f6388o.remove(f0Var);
        this.f6391r.remove(f0Var);
        this.f6389p.remove(f0Var);
        W();
    }

    public void k() {
        int size = this.f6383j.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            j jVar = this.f6383j.get(size);
            View view = jVar.f6426a.itemView;
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            E(jVar.f6426a);
            this.f6383j.remove(size);
        }
        for (int size2 = this.f6381h.size() - 1; size2 >= 0; size2--) {
            G(this.f6381h.get(size2));
            this.f6381h.remove(size2);
        }
        int size3 = this.f6382i.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                break;
            }
            RecyclerView.f0 f0Var = this.f6382i.get(size3);
            f0Var.itemView.setAlpha(1.0f);
            A(f0Var);
            this.f6382i.remove(size3);
        }
        for (int size4 = this.f6384k.size() - 1; size4 >= 0; size4--) {
            Y(this.f6384k.get(size4));
        }
        this.f6384k.clear();
        if (p()) {
            for (int size5 = this.f6386m.size() - 1; size5 >= 0; size5--) {
                ArrayList arrayList = this.f6386m.get(size5);
                for (int size6 = arrayList.size() - 1; size6 >= 0; size6--) {
                    j jVar2 = (j) arrayList.get(size6);
                    View view2 = jVar2.f6426a.itemView;
                    view2.setTranslationY(0.0f);
                    view2.setTranslationX(0.0f);
                    E(jVar2.f6426a);
                    arrayList.remove(size6);
                    if (arrayList.isEmpty()) {
                        this.f6386m.remove(arrayList);
                    }
                }
            }
            for (int size7 = this.f6385l.size() - 1; size7 >= 0; size7--) {
                ArrayList arrayList2 = this.f6385l.get(size7);
                for (int size8 = arrayList2.size() - 1; size8 >= 0; size8--) {
                    RecyclerView.f0 f0Var2 = (RecyclerView.f0) arrayList2.get(size8);
                    f0Var2.itemView.setAlpha(1.0f);
                    A(f0Var2);
                    arrayList2.remove(size8);
                    if (arrayList2.isEmpty()) {
                        this.f6385l.remove(arrayList2);
                    }
                }
            }
            for (int size9 = this.f6387n.size() - 1; size9 >= 0; size9--) {
                ArrayList arrayList3 = this.f6387n.get(size9);
                for (int size10 = arrayList3.size() - 1; size10 >= 0; size10--) {
                    Y((i) arrayList3.get(size10));
                    if (arrayList3.isEmpty()) {
                        this.f6387n.remove(arrayList3);
                    }
                }
            }
            V(this.f6390q);
            V(this.f6389p);
            V(this.f6388o);
            V(this.f6391r);
            i();
        }
    }

    public boolean p() {
        if (!this.f6382i.isEmpty() || !this.f6384k.isEmpty() || !this.f6383j.isEmpty() || !this.f6381h.isEmpty() || !this.f6389p.isEmpty() || !this.f6390q.isEmpty() || !this.f6388o.isEmpty() || !this.f6391r.isEmpty() || !this.f6386m.isEmpty() || !this.f6385l.isEmpty() || !this.f6387n.isEmpty()) {
            return true;
        }
        return false;
    }

    public void u() {
        long j10;
        long j11;
        boolean z10 = !this.f6381h.isEmpty();
        boolean z11 = !this.f6383j.isEmpty();
        boolean z12 = !this.f6384k.isEmpty();
        boolean z13 = !this.f6382i.isEmpty();
        if (z10 || z11 || z13 || z12) {
            Iterator<RecyclerView.f0> it = this.f6381h.iterator();
            while (it.hasNext()) {
                U(it.next());
            }
            this.f6381h.clear();
            if (z11) {
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(this.f6383j);
                this.f6386m.add(arrayList);
                this.f6383j.clear();
                a aVar = new a(arrayList);
                if (z10) {
                    n0.o0(((j) arrayList.get(0)).f6426a.itemView, aVar, o());
                } else {
                    aVar.run();
                }
            }
            if (z12) {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.addAll(this.f6384k);
                this.f6387n.add(arrayList2);
                this.f6384k.clear();
                b bVar = new b(arrayList2);
                if (z10) {
                    n0.o0(((i) arrayList2.get(0)).f6420a.itemView, bVar, o());
                } else {
                    bVar.run();
                }
            }
            if (z13) {
                ArrayList arrayList3 = new ArrayList();
                arrayList3.addAll(this.f6382i);
                this.f6385l.add(arrayList3);
                this.f6382i.clear();
                c cVar = new c(arrayList3);
                if (z10 || z11 || z12) {
                    long j12 = 0;
                    if (z10) {
                        j10 = o();
                    } else {
                        j10 = 0;
                    }
                    if (z11) {
                        j11 = n();
                    } else {
                        j11 = 0;
                    }
                    if (z12) {
                        j12 = m();
                    }
                    n0.o0(((RecyclerView.f0) arrayList3.get(0)).itemView, cVar, j10 + Math.max(j11, j12));
                    return;
                }
                cVar.run();
            }
        }
    }

    @SuppressLint({"UnknownNullness"})
    public boolean w(RecyclerView.f0 f0Var) {
        a0(f0Var);
        f0Var.itemView.setAlpha(0.0f);
        this.f6382i.add(f0Var);
        return true;
    }

    @SuppressLint({"UnknownNullness"})
    public boolean x(RecyclerView.f0 f0Var, RecyclerView.f0 f0Var2, int i10, int i11, int i12, int i13) {
        if (f0Var == f0Var2) {
            return y(f0Var, i10, i11, i12, i13);
        }
        float translationX = f0Var.itemView.getTranslationX();
        float translationY = f0Var.itemView.getTranslationY();
        float alpha = f0Var.itemView.getAlpha();
        a0(f0Var);
        int i14 = (int) (((float) (i12 - i10)) - translationX);
        int i15 = (int) (((float) (i13 - i11)) - translationY);
        f0Var.itemView.setTranslationX(translationX);
        f0Var.itemView.setTranslationY(translationY);
        f0Var.itemView.setAlpha(alpha);
        if (f0Var2 != null) {
            a0(f0Var2);
            f0Var2.itemView.setTranslationX((float) (-i14));
            f0Var2.itemView.setTranslationY((float) (-i15));
            f0Var2.itemView.setAlpha(0.0f);
        }
        this.f6384k.add(new i(f0Var, f0Var2, i10, i11, i12, i13));
        return true;
    }

    @SuppressLint({"UnknownNullness"})
    public boolean y(RecyclerView.f0 f0Var, int i10, int i11, int i12, int i13) {
        View view = f0Var.itemView;
        int translationX = i10 + ((int) view.getTranslationX());
        int translationY = i11 + ((int) f0Var.itemView.getTranslationY());
        a0(f0Var);
        int i14 = i12 - translationX;
        int i15 = i13 - translationY;
        if (i14 == 0 && i15 == 0) {
            E(f0Var);
            return false;
        }
        if (i14 != 0) {
            view.setTranslationX((float) (-i14));
        }
        if (i15 != 0) {
            view.setTranslationY((float) (-i15));
        }
        this.f6383j.add(new j(f0Var, translationX, translationY, i12, i13));
        return true;
    }

    @SuppressLint({"UnknownNullness"})
    public boolean z(RecyclerView.f0 f0Var) {
        a0(f0Var);
        this.f6381h.add(f0Var);
        return true;
    }

    private static class i {

        /* renamed from: a  reason: collision with root package name */
        public RecyclerView.f0 f6420a;

        /* renamed from: b  reason: collision with root package name */
        public RecyclerView.f0 f6421b;

        /* renamed from: c  reason: collision with root package name */
        public int f6422c;

        /* renamed from: d  reason: collision with root package name */
        public int f6423d;

        /* renamed from: e  reason: collision with root package name */
        public int f6424e;

        /* renamed from: f  reason: collision with root package name */
        public int f6425f;

        private i(RecyclerView.f0 f0Var, RecyclerView.f0 f0Var2) {
            this.f6420a = f0Var;
            this.f6421b = f0Var2;
        }

        @SuppressLint({"UnknownNullness"})
        public String toString() {
            return "ChangeInfo{oldHolder=" + this.f6420a + ", newHolder=" + this.f6421b + ", fromX=" + this.f6422c + ", fromY=" + this.f6423d + ", toX=" + this.f6424e + ", toY=" + this.f6425f + '}';
        }

        i(RecyclerView.f0 f0Var, RecyclerView.f0 f0Var2, int i10, int i11, int i12, int i13) {
            this(f0Var, f0Var2);
            this.f6422c = i10;
            this.f6423d = i11;
            this.f6424e = i12;
            this.f6425f = i13;
        }
    }
}
