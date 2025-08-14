package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.view.menu.m;
import androidx.appcompat.widget.s1;
import androidx.appcompat.widget.v1;
import androidx.core.view.e;
import androidx.core.view.n0;
import c0.g;
import java.util.ArrayList;
import java.util.List;

final class d extends k implements View.OnKeyListener, PopupWindow.OnDismissListener {
    private static final int B = g.f8315e;
    boolean A;

    /* renamed from: b  reason: collision with root package name */
    private final Context f879b;

    /* renamed from: c  reason: collision with root package name */
    private final int f880c;

    /* renamed from: d  reason: collision with root package name */
    private final int f881d;

    /* renamed from: e  reason: collision with root package name */
    private final int f882e;

    /* renamed from: f  reason: collision with root package name */
    private final boolean f883f;

    /* renamed from: g  reason: collision with root package name */
    final Handler f884g;

    /* renamed from: h  reason: collision with root package name */
    private final List<g> f885h = new ArrayList();

    /* renamed from: i  reason: collision with root package name */
    final List<C0016d> f886i = new ArrayList();

    /* renamed from: j  reason: collision with root package name */
    final ViewTreeObserver.OnGlobalLayoutListener f887j = new a();

    /* renamed from: k  reason: collision with root package name */
    private final View.OnAttachStateChangeListener f888k = new b();

    /* renamed from: l  reason: collision with root package name */
    private final s1 f889l = new c();

    /* renamed from: m  reason: collision with root package name */
    private int f890m = 0;

    /* renamed from: n  reason: collision with root package name */
    private int f891n = 0;

    /* renamed from: o  reason: collision with root package name */
    private View f892o;

    /* renamed from: p  reason: collision with root package name */
    View f893p;

    /* renamed from: q  reason: collision with root package name */
    private int f894q;

    /* renamed from: r  reason: collision with root package name */
    private boolean f895r;

    /* renamed from: s  reason: collision with root package name */
    private boolean f896s;

    /* renamed from: t  reason: collision with root package name */
    private int f897t;

    /* renamed from: u  reason: collision with root package name */
    private int f898u;

    /* renamed from: v  reason: collision with root package name */
    private boolean f899v;

    /* renamed from: w  reason: collision with root package name */
    private boolean f900w;

    /* renamed from: x  reason: collision with root package name */
    private m.a f901x;

    /* renamed from: y  reason: collision with root package name */
    ViewTreeObserver f902y;

    /* renamed from: z  reason: collision with root package name */
    private PopupWindow.OnDismissListener f903z;

    class a implements ViewTreeObserver.OnGlobalLayoutListener {
        a() {
        }

        public void onGlobalLayout() {
            if (d.this.a() && d.this.f886i.size() > 0 && !d.this.f886i.get(0).f911a.z()) {
                View view = d.this.f893p;
                if (view == null || !view.isShown()) {
                    d.this.dismiss();
                    return;
                }
                for (C0016d dVar : d.this.f886i) {
                    dVar.f911a.show();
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
            ViewTreeObserver viewTreeObserver = d.this.f902y;
            if (viewTreeObserver != null) {
                if (!viewTreeObserver.isAlive()) {
                    d.this.f902y = view.getViewTreeObserver();
                }
                d dVar = d.this;
                dVar.f902y.removeGlobalOnLayoutListener(dVar.f887j);
            }
            view.removeOnAttachStateChangeListener(this);
        }
    }

    class c implements s1 {

        class a implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ C0016d f907a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ MenuItem f908b;

            /* renamed from: c  reason: collision with root package name */
            final /* synthetic */ g f909c;

            a(C0016d dVar, MenuItem menuItem, g gVar) {
                this.f907a = dVar;
                this.f908b = menuItem;
                this.f909c = gVar;
            }

            public void run() {
                C0016d dVar = this.f907a;
                if (dVar != null) {
                    d.this.A = true;
                    dVar.f912b.close(false);
                    d.this.A = false;
                }
                if (this.f908b.isEnabled() && this.f908b.hasSubMenu()) {
                    this.f909c.performItemAction(this.f908b, 4);
                }
            }
        }

        c() {
        }

        public void c(@NonNull g gVar, @NonNull MenuItem menuItem) {
            C0016d dVar = null;
            d.this.f884g.removeCallbacksAndMessages((Object) null);
            int size = d.this.f886i.size();
            int i10 = 0;
            while (true) {
                if (i10 >= size) {
                    i10 = -1;
                    break;
                } else if (gVar == d.this.f886i.get(i10).f912b) {
                    break;
                } else {
                    i10++;
                }
            }
            if (i10 != -1) {
                int i11 = i10 + 1;
                if (i11 < d.this.f886i.size()) {
                    dVar = d.this.f886i.get(i11);
                }
                d.this.f884g.postAtTime(new a(dVar, menuItem, gVar), gVar, SystemClock.uptimeMillis() + 200);
            }
        }

        public void m(@NonNull g gVar, @NonNull MenuItem menuItem) {
            d.this.f884g.removeCallbacksAndMessages(gVar);
        }
    }

    /* renamed from: androidx.appcompat.view.menu.d$d  reason: collision with other inner class name */
    private static class C0016d {

        /* renamed from: a  reason: collision with root package name */
        public final v1 f911a;

        /* renamed from: b  reason: collision with root package name */
        public final g f912b;

        /* renamed from: c  reason: collision with root package name */
        public final int f913c;

        public C0016d(@NonNull v1 v1Var, @NonNull g gVar, int i10) {
            this.f911a = v1Var;
            this.f912b = gVar;
            this.f913c = i10;
        }

        public ListView a() {
            return this.f911a.n();
        }
    }

    public d(@NonNull Context context, @NonNull View view, int i10, int i11, boolean z10) {
        this.f879b = context;
        this.f892o = view;
        this.f881d = i10;
        this.f882e = i11;
        this.f883f = z10;
        this.f899v = false;
        this.f894q = u();
        Resources resources = context.getResources();
        this.f880c = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(c0.d.f8247d));
        this.f884g = new Handler();
    }

    private v1 q() {
        v1 v1Var = new v1(this.f879b, (AttributeSet) null, this.f881d, this.f882e);
        v1Var.S(this.f889l);
        v1Var.J(this);
        v1Var.I(this);
        v1Var.B(this.f892o);
        v1Var.E(this.f891n);
        v1Var.H(true);
        v1Var.G(2);
        return v1Var;
    }

    private int r(@NonNull g gVar) {
        int size = this.f886i.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (gVar == this.f886i.get(i10).f912b) {
                return i10;
            }
        }
        return -1;
    }

    private MenuItem s(@NonNull g gVar, @NonNull g gVar2) {
        int size = gVar.size();
        for (int i10 = 0; i10 < size; i10++) {
            MenuItem item = gVar.getItem(i10);
            if (item.hasSubMenu() && gVar2 == item.getSubMenu()) {
                return item;
            }
        }
        return null;
    }

    @Nullable
    private View t(@NonNull C0016d dVar, @NonNull g gVar) {
        int i10;
        f fVar;
        int firstVisiblePosition;
        MenuItem s10 = s(dVar.f912b, gVar);
        if (s10 == null) {
            return null;
        }
        ListView a10 = dVar.a();
        ListAdapter adapter = a10.getAdapter();
        int i11 = 0;
        if (adapter instanceof HeaderViewListAdapter) {
            HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
            i10 = headerViewListAdapter.getHeadersCount();
            fVar = (f) headerViewListAdapter.getWrappedAdapter();
        } else {
            fVar = (f) adapter;
            i10 = 0;
        }
        int count = fVar.getCount();
        while (true) {
            if (i11 >= count) {
                i11 = -1;
                break;
            } else if (s10 == fVar.getItem(i11)) {
                break;
            } else {
                i11++;
            }
        }
        if (i11 != -1 && (firstVisiblePosition = (i11 + i10) - a10.getFirstVisiblePosition()) >= 0 && firstVisiblePosition < a10.getChildCount()) {
            return a10.getChildAt(firstVisiblePosition);
        }
        return null;
    }

    private int u() {
        return n0.F(this.f892o) == 1 ? 0 : 1;
    }

    private int v(int i10) {
        List<C0016d> list = this.f886i;
        ListView a10 = list.get(list.size() - 1).a();
        int[] iArr = new int[2];
        a10.getLocationOnScreen(iArr);
        Rect rect = new Rect();
        this.f893p.getWindowVisibleDisplayFrame(rect);
        if (this.f894q == 1) {
            if (iArr[0] + a10.getWidth() + i10 > rect.right) {
                return 0;
            }
            return 1;
        } else if (iArr[0] - i10 < 0) {
            return 1;
        } else {
            return 0;
        }
    }

    private void w(@NonNull g gVar) {
        View view;
        C0016d dVar;
        boolean z10;
        int i10;
        int i11;
        int i12;
        LayoutInflater from = LayoutInflater.from(this.f879b);
        f fVar = new f(gVar, from, this.f883f, B);
        if (!a() && this.f899v) {
            fVar.d(true);
        } else if (a()) {
            fVar.d(k.o(gVar));
        }
        int e10 = k.e(fVar, (ViewGroup) null, this.f879b, this.f880c);
        v1 q10 = q();
        q10.l(fVar);
        q10.D(e10);
        q10.E(this.f891n);
        if (this.f886i.size() > 0) {
            List<C0016d> list = this.f886i;
            dVar = list.get(list.size() - 1);
            view = t(dVar, gVar);
        } else {
            dVar = null;
            view = null;
        }
        if (view != null) {
            q10.T(false);
            q10.Q((Object) null);
            int v10 = v(e10);
            if (v10 == 1) {
                z10 = true;
            } else {
                z10 = false;
            }
            this.f894q = v10;
            if (Build.VERSION.SDK_INT >= 26) {
                q10.B(view);
                i11 = 0;
                i10 = 0;
            } else {
                int[] iArr = new int[2];
                this.f892o.getLocationOnScreen(iArr);
                int[] iArr2 = new int[2];
                view.getLocationOnScreen(iArr2);
                if ((this.f891n & 7) == 5) {
                    iArr[0] = iArr[0] + this.f892o.getWidth();
                    iArr2[0] = iArr2[0] + view.getWidth();
                }
                i10 = iArr2[0] - iArr[0];
                i11 = iArr2[1] - iArr[1];
            }
            if ((this.f891n & 5) != 5) {
                if (z10) {
                    e10 = view.getWidth();
                }
                i12 = i10 - e10;
                q10.d(i12);
                q10.L(true);
                q10.h(i11);
            } else if (!z10) {
                e10 = view.getWidth();
                i12 = i10 - e10;
                q10.d(i12);
                q10.L(true);
                q10.h(i11);
            }
            i12 = i10 + e10;
            q10.d(i12);
            q10.L(true);
            q10.h(i11);
        } else {
            if (this.f895r) {
                q10.d(this.f897t);
            }
            if (this.f896s) {
                q10.h(this.f898u);
            }
            q10.F(d());
        }
        this.f886i.add(new C0016d(q10, gVar, this.f894q));
        q10.show();
        ListView n10 = q10.n();
        n10.setOnKeyListener(this);
        if (dVar == null && this.f900w && gVar.getHeaderTitle() != null) {
            FrameLayout frameLayout = (FrameLayout) from.inflate(g.f8322l, n10, false);
            frameLayout.setEnabled(false);
            ((TextView) frameLayout.findViewById(16908310)).setText(gVar.getHeaderTitle());
            n10.addHeaderView(frameLayout, (Object) null, false);
            q10.show();
        }
    }

    public boolean a() {
        return this.f886i.size() > 0 && this.f886i.get(0).f911a.a();
    }

    public void b(g gVar) {
        gVar.addMenuPresenter(this, this.f879b);
        if (a()) {
            w(gVar);
        } else {
            this.f885h.add(gVar);
        }
    }

    /* access modifiers changed from: protected */
    public boolean c() {
        return false;
    }

    public void dismiss() {
        int size = this.f886i.size();
        if (size > 0) {
            C0016d[] dVarArr = (C0016d[]) this.f886i.toArray(new C0016d[size]);
            for (int i10 = size - 1; i10 >= 0; i10--) {
                C0016d dVar = dVarArr[i10];
                if (dVar.f911a.a()) {
                    dVar.f911a.dismiss();
                }
            }
        }
    }

    public void f(@NonNull View view) {
        if (this.f892o != view) {
            this.f892o = view;
            this.f891n = e.b(this.f890m, n0.F(view));
        }
    }

    public boolean flagActionItems() {
        return false;
    }

    public void h(boolean z10) {
        this.f899v = z10;
    }

    public void i(int i10) {
        if (this.f890m != i10) {
            this.f890m = i10;
            this.f891n = e.b(i10, n0.F(this.f892o));
        }
    }

    public void j(int i10) {
        this.f895r = true;
        this.f897t = i10;
    }

    public void k(PopupWindow.OnDismissListener onDismissListener) {
        this.f903z = onDismissListener;
    }

    public void l(boolean z10) {
        this.f900w = z10;
    }

    public void m(int i10) {
        this.f896s = true;
        this.f898u = i10;
    }

    public ListView n() {
        if (this.f886i.isEmpty()) {
            return null;
        }
        List<C0016d> list = this.f886i;
        return list.get(list.size() - 1).a();
    }

    public void onCloseMenu(g gVar, boolean z10) {
        int r10 = r(gVar);
        if (r10 >= 0) {
            int i10 = r10 + 1;
            if (i10 < this.f886i.size()) {
                this.f886i.get(i10).f912b.close(false);
            }
            C0016d remove = this.f886i.remove(r10);
            remove.f912b.removeMenuPresenter(this);
            if (this.A) {
                remove.f911a.R((Object) null);
                remove.f911a.C(0);
            }
            remove.f911a.dismiss();
            int size = this.f886i.size();
            if (size > 0) {
                this.f894q = this.f886i.get(size - 1).f913c;
            } else {
                this.f894q = u();
            }
            if (size == 0) {
                dismiss();
                m.a aVar = this.f901x;
                if (aVar != null) {
                    aVar.onCloseMenu(gVar, true);
                }
                ViewTreeObserver viewTreeObserver = this.f902y;
                if (viewTreeObserver != null) {
                    if (viewTreeObserver.isAlive()) {
                        this.f902y.removeGlobalOnLayoutListener(this.f887j);
                    }
                    this.f902y = null;
                }
                this.f893p.removeOnAttachStateChangeListener(this.f888k);
                this.f903z.onDismiss();
            } else if (z10) {
                this.f886i.get(0).f912b.close(false);
            }
        }
    }

    public void onDismiss() {
        C0016d dVar;
        int size = this.f886i.size();
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                dVar = null;
                break;
            }
            dVar = this.f886i.get(i10);
            if (!dVar.f911a.a()) {
                break;
            }
            i10++;
        }
        if (dVar != null) {
            dVar.f912b.close(false);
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
        for (C0016d next : this.f886i) {
            if (rVar == next.f912b) {
                next.a().requestFocus();
                return true;
            }
        }
        if (!rVar.hasVisibleItems()) {
            return false;
        }
        b(rVar);
        m.a aVar = this.f901x;
        if (aVar != null) {
            aVar.a(rVar);
        }
        return true;
    }

    public void setCallback(m.a aVar) {
        this.f901x = aVar;
    }

    public void show() {
        boolean z10;
        if (!a()) {
            for (g w10 : this.f885h) {
                w(w10);
            }
            this.f885h.clear();
            View view = this.f892o;
            this.f893p = view;
            if (view != null) {
                if (this.f902y == null) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
                this.f902y = viewTreeObserver;
                if (z10) {
                    viewTreeObserver.addOnGlobalLayoutListener(this.f887j);
                }
                this.f893p.addOnAttachStateChangeListener(this.f888k);
            }
        }
    }

    public void updateMenuView(boolean z10) {
        for (C0016d a10 : this.f886i) {
            k.p(a10.a().getAdapter()).notifyDataSetChanged();
        }
    }
}
