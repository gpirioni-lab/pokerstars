package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Resources;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.view.menu.m;
import androidx.appcompat.widget.v1;
import androidx.core.view.n0;
import c0.d;
import c0.g;

final class q extends k implements PopupWindow.OnDismissListener, View.OnKeyListener {

    /* renamed from: v  reason: collision with root package name */
    private static final int f989v = g.f8323m;

    /* renamed from: b  reason: collision with root package name */
    private final Context f990b;

    /* renamed from: c  reason: collision with root package name */
    private final g f991c;

    /* renamed from: d  reason: collision with root package name */
    private final f f992d;

    /* renamed from: e  reason: collision with root package name */
    private final boolean f993e;

    /* renamed from: f  reason: collision with root package name */
    private final int f994f;

    /* renamed from: g  reason: collision with root package name */
    private final int f995g;

    /* renamed from: h  reason: collision with root package name */
    private final int f996h;

    /* renamed from: i  reason: collision with root package name */
    final v1 f997i;

    /* renamed from: j  reason: collision with root package name */
    final ViewTreeObserver.OnGlobalLayoutListener f998j = new a();

    /* renamed from: k  reason: collision with root package name */
    private final View.OnAttachStateChangeListener f999k = new b();

    /* renamed from: l  reason: collision with root package name */
    private PopupWindow.OnDismissListener f1000l;

    /* renamed from: m  reason: collision with root package name */
    private View f1001m;

    /* renamed from: n  reason: collision with root package name */
    View f1002n;

    /* renamed from: o  reason: collision with root package name */
    private m.a f1003o;

    /* renamed from: p  reason: collision with root package name */
    ViewTreeObserver f1004p;

    /* renamed from: q  reason: collision with root package name */
    private boolean f1005q;

    /* renamed from: r  reason: collision with root package name */
    private boolean f1006r;

    /* renamed from: s  reason: collision with root package name */
    private int f1007s;

    /* renamed from: t  reason: collision with root package name */
    private int f1008t = 0;

    /* renamed from: u  reason: collision with root package name */
    private boolean f1009u;

    class a implements ViewTreeObserver.OnGlobalLayoutListener {
        a() {
        }

        public void onGlobalLayout() {
            if (q.this.a() && !q.this.f997i.z()) {
                View view = q.this.f1002n;
                if (view == null || !view.isShown()) {
                    q.this.dismiss();
                } else {
                    q.this.f997i.show();
                }
            }
        }
    }

    class b implements View.OnAttachStateChangeListener {
        b() {
        }

        public void onViewAttachedToWindow(View view) {
        }

        public void onViewDetachedFromWindow(View view) {
            ViewTreeObserver viewTreeObserver = q.this.f1004p;
            if (viewTreeObserver != null) {
                if (!viewTreeObserver.isAlive()) {
                    q.this.f1004p = view.getViewTreeObserver();
                }
                q qVar = q.this;
                qVar.f1004p.removeGlobalOnLayoutListener(qVar.f998j);
            }
            view.removeOnAttachStateChangeListener(this);
        }
    }

    public q(Context context, g gVar, View view, int i10, int i11, boolean z10) {
        this.f990b = context;
        this.f991c = gVar;
        this.f993e = z10;
        this.f992d = new f(gVar, LayoutInflater.from(context), z10, f989v);
        this.f995g = i10;
        this.f996h = i11;
        Resources resources = context.getResources();
        this.f994f = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(d.f8247d));
        this.f1001m = view;
        this.f997i = new v1(context, (AttributeSet) null, i10, i11);
        gVar.addMenuPresenter(this, context);
    }

    private boolean q() {
        View view;
        boolean z10;
        if (a()) {
            return true;
        }
        if (this.f1005q || (view = this.f1001m) == null) {
            return false;
        }
        this.f1002n = view;
        this.f997i.I(this);
        this.f997i.J(this);
        this.f997i.H(true);
        View view2 = this.f1002n;
        if (this.f1004p == null) {
            z10 = true;
        } else {
            z10 = false;
        }
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        this.f1004p = viewTreeObserver;
        if (z10) {
            viewTreeObserver.addOnGlobalLayoutListener(this.f998j);
        }
        view2.addOnAttachStateChangeListener(this.f999k);
        this.f997i.B(view2);
        this.f997i.E(this.f1008t);
        if (!this.f1006r) {
            this.f1007s = k.e(this.f992d, (ViewGroup) null, this.f990b, this.f994f);
            this.f1006r = true;
        }
        this.f997i.D(this.f1007s);
        this.f997i.G(2);
        this.f997i.F(d());
        this.f997i.show();
        ListView n10 = this.f997i.n();
        n10.setOnKeyListener(this);
        if (this.f1009u && this.f991c.getHeaderTitle() != null) {
            FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(this.f990b).inflate(g.f8322l, n10, false);
            TextView textView = (TextView) frameLayout.findViewById(16908310);
            if (textView != null) {
                textView.setText(this.f991c.getHeaderTitle());
            }
            frameLayout.setEnabled(false);
            n10.addHeaderView(frameLayout, (Object) null, false);
        }
        this.f997i.l(this.f992d);
        this.f997i.show();
        return true;
    }

    public boolean a() {
        return !this.f1005q && this.f997i.a();
    }

    public void b(g gVar) {
    }

    public void dismiss() {
        if (a()) {
            this.f997i.dismiss();
        }
    }

    public void f(View view) {
        this.f1001m = view;
    }

    public boolean flagActionItems() {
        return false;
    }

    public void h(boolean z10) {
        this.f992d.d(z10);
    }

    public void i(int i10) {
        this.f1008t = i10;
    }

    public void j(int i10) {
        this.f997i.d(i10);
    }

    public void k(PopupWindow.OnDismissListener onDismissListener) {
        this.f1000l = onDismissListener;
    }

    public void l(boolean z10) {
        this.f1009u = z10;
    }

    public void m(int i10) {
        this.f997i.h(i10);
    }

    public ListView n() {
        return this.f997i.n();
    }

    public void onCloseMenu(g gVar, boolean z10) {
        if (gVar == this.f991c) {
            dismiss();
            m.a aVar = this.f1003o;
            if (aVar != null) {
                aVar.onCloseMenu(gVar, z10);
            }
        }
    }

    public void onDismiss() {
        this.f1005q = true;
        this.f991c.close();
        ViewTreeObserver viewTreeObserver = this.f1004p;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                this.f1004p = this.f1002n.getViewTreeObserver();
            }
            this.f1004p.removeGlobalOnLayoutListener(this.f998j);
            this.f1004p = null;
        }
        this.f1002n.removeOnAttachStateChangeListener(this.f999k);
        PopupWindow.OnDismissListener onDismissListener = this.f1000l;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    public boolean onKey(View view, int i10, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i10 != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    public void onRestoreInstanceState(Parcelable parcelable) {
    }

    public Parcelable onSaveInstanceState() {
        return null;
    }

    public boolean onSubMenuSelected(r rVar) {
        if (rVar.hasVisibleItems()) {
            l lVar = new l(this.f990b, rVar, this.f1002n, this.f993e, this.f995g, this.f996h);
            lVar.j(this.f1003o);
            lVar.g(k.o(rVar));
            lVar.i(this.f1000l);
            this.f1000l = null;
            this.f991c.close(false);
            int b10 = this.f997i.b();
            int k10 = this.f997i.k();
            if ((Gravity.getAbsoluteGravity(this.f1008t, n0.F(this.f1001m)) & 7) == 5) {
                b10 += this.f1001m.getWidth();
            }
            if (lVar.n(b10, k10)) {
                m.a aVar = this.f1003o;
                if (aVar == null) {
                    return true;
                }
                aVar.a(rVar);
                return true;
            }
        }
        return false;
    }

    public void setCallback(m.a aVar) {
        this.f1003o = aVar;
    }

    public void show() {
        if (!q()) {
            throw new IllegalStateException("StandardMenuPopup cannot be used without an anchor");
        }
    }

    public void updateMenuView(boolean z10) {
        this.f1006r = false;
        f fVar = this.f992d;
        if (fVar != null) {
            fVar.notifyDataSetChanged();
        }
    }
}
