package androidx.constraintlayout.motion.widget;

import android.graphics.Rect;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import androidx.constraintlayout.motion.widget.u;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.d;
import androidx.constraintlayout.widget.j;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

public class v {

    /* renamed from: a  reason: collision with root package name */
    private final p f3628a;

    /* renamed from: b  reason: collision with root package name */
    private ArrayList<u> f3629b = new ArrayList<>();

    /* renamed from: c  reason: collision with root package name */
    private HashSet<View> f3630c;

    /* renamed from: d  reason: collision with root package name */
    private String f3631d = "ViewTransitionController";

    /* renamed from: e  reason: collision with root package name */
    ArrayList<u.b> f3632e;

    /* renamed from: f  reason: collision with root package name */
    ArrayList<u.b> f3633f = new ArrayList<>();

    class a implements j.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ u f3634a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f3635b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ boolean f3636c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ int f3637d;

        a(u uVar, int i10, boolean z10, int i11) {
            this.f3634a = uVar;
            this.f3635b = i10;
            this.f3636c = z10;
            this.f3637d = i11;
        }
    }

    public v(p pVar) {
        this.f3628a = pVar;
    }

    private void e(u uVar, boolean z10) {
        ConstraintLayout.getSharedValues().a(uVar.h(), new a(uVar, uVar.h(), z10, uVar.g()));
    }

    private void i(u uVar, View... viewArr) {
        int currentState = this.f3628a.getCurrentState();
        if (uVar.f3594e == 2) {
            uVar.c(this, this.f3628a, currentState, (d) null, viewArr);
        } else if (currentState == -1) {
            String str = this.f3631d;
            Log.w(str, "No support for ViewTransition within transition yet. Currently: " + this.f3628a.toString());
        } else {
            d p10 = this.f3628a.p(currentState);
            if (p10 != null) {
                uVar.c(this, this.f3628a, currentState, p10, viewArr);
            }
        }
    }

    public void a(u uVar) {
        this.f3629b.add(uVar);
        this.f3630c = null;
        if (uVar.i() == 4) {
            e(uVar, true);
        } else if (uVar.i() == 5) {
            e(uVar, false);
        }
    }

    /* access modifiers changed from: package-private */
    public void b(u.b bVar) {
        if (this.f3632e == null) {
            this.f3632e = new ArrayList<>();
        }
        this.f3632e.add(bVar);
    }

    /* access modifiers changed from: package-private */
    public void c() {
        ArrayList<u.b> arrayList = this.f3632e;
        if (arrayList != null) {
            Iterator<u.b> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().a();
            }
            this.f3632e.removeAll(this.f3633f);
            this.f3633f.clear();
            if (this.f3632e.isEmpty()) {
                this.f3632e = null;
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void d() {
        this.f3628a.invalidate();
    }

    /* access modifiers changed from: package-private */
    public void f(u.b bVar) {
        this.f3633f.add(bVar);
    }

    /* access modifiers changed from: package-private */
    public void g(MotionEvent motionEvent) {
        u uVar;
        int currentState = this.f3628a.getCurrentState();
        if (currentState != -1) {
            if (this.f3630c == null) {
                this.f3630c = new HashSet<>();
                Iterator<u> it = this.f3629b.iterator();
                while (it.hasNext()) {
                    u next = it.next();
                    int childCount = this.f3628a.getChildCount();
                    for (int i10 = 0; i10 < childCount; i10++) {
                        View childAt = this.f3628a.getChildAt(i10);
                        if (next.k(childAt)) {
                            childAt.getId();
                            this.f3630c.add(childAt);
                        }
                    }
                }
            }
            float x10 = motionEvent.getX();
            float y10 = motionEvent.getY();
            Rect rect = new Rect();
            int action = motionEvent.getAction();
            ArrayList<u.b> arrayList = this.f3632e;
            if (arrayList != null && !arrayList.isEmpty()) {
                Iterator<u.b> it2 = this.f3632e.iterator();
                while (it2.hasNext()) {
                    it2.next().d(action, x10, y10);
                }
            }
            if (action == 0 || action == 1) {
                d p10 = this.f3628a.p(currentState);
                Iterator<u> it3 = this.f3629b.iterator();
                while (it3.hasNext()) {
                    u next2 = it3.next();
                    if (next2.m(action)) {
                        Iterator<View> it4 = this.f3630c.iterator();
                        while (it4.hasNext()) {
                            View next3 = it4.next();
                            if (next2.k(next3)) {
                                next3.getHitRect(rect);
                                if (rect.contains((int) x10, (int) y10)) {
                                    uVar = next2;
                                    next2.c(this, this.f3628a, currentState, p10, next3);
                                } else {
                                    uVar = next2;
                                }
                                next2 = uVar;
                            }
                        }
                    }
                }
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void h(int i10, View... viewArr) {
        ArrayList arrayList = new ArrayList();
        Iterator<u> it = this.f3629b.iterator();
        u uVar = null;
        while (it.hasNext()) {
            u next = it.next();
            if (next.e() == i10) {
                for (View view : viewArr) {
                    if (next.d(view)) {
                        arrayList.add(view);
                    }
                }
                if (!arrayList.isEmpty()) {
                    i(next, (View[]) arrayList.toArray(new View[0]));
                    arrayList.clear();
                }
                uVar = next;
            }
        }
        if (uVar == null) {
            Log.e(this.f3631d, " Could not find ViewTransition");
        }
    }
}
