package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseBooleanArray;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.view.menu.i;
import androidx.appcompat.view.menu.l;
import androidx.appcompat.view.menu.m;
import androidx.appcompat.view.menu.n;
import androidx.appcompat.view.menu.p;
import androidx.appcompat.view.menu.r;
import androidx.appcompat.widget.ActionMenuView;
import androidx.core.view.b;
import java.util.ArrayList;

class c extends androidx.appcompat.view.menu.b implements b.a {
    C0018c A;
    private b B;
    final f C = new f();
    int D;

    /* renamed from: k  reason: collision with root package name */
    d f1222k;

    /* renamed from: l  reason: collision with root package name */
    private Drawable f1223l;

    /* renamed from: m  reason: collision with root package name */
    private boolean f1224m;

    /* renamed from: n  reason: collision with root package name */
    private boolean f1225n;

    /* renamed from: o  reason: collision with root package name */
    private boolean f1226o;

    /* renamed from: p  reason: collision with root package name */
    private int f1227p;

    /* renamed from: q  reason: collision with root package name */
    private int f1228q;

    /* renamed from: r  reason: collision with root package name */
    private int f1229r;

    /* renamed from: s  reason: collision with root package name */
    private boolean f1230s;

    /* renamed from: t  reason: collision with root package name */
    private boolean f1231t;

    /* renamed from: u  reason: collision with root package name */
    private boolean f1232u;

    /* renamed from: v  reason: collision with root package name */
    private boolean f1233v;

    /* renamed from: w  reason: collision with root package name */
    private int f1234w;

    /* renamed from: x  reason: collision with root package name */
    private final SparseBooleanArray f1235x = new SparseBooleanArray();

    /* renamed from: y  reason: collision with root package name */
    e f1236y;

    /* renamed from: z  reason: collision with root package name */
    a f1237z;

    private class a extends l {
        public a(Context context, r rVar, View view) {
            super(context, rVar, view, false, c0.a.f8220l);
            if (!((i) rVar.getItem()).l()) {
                View view2 = c.this.f1222k;
                f(view2 == null ? (View) c.this.f874i : view2);
            }
            j(c.this.C);
        }

        /* access modifiers changed from: protected */
        public void e() {
            c cVar = c.this;
            cVar.f1237z = null;
            cVar.D = 0;
            super.e();
        }
    }

    private class b extends ActionMenuItemView.b {
        b() {
        }

        public p a() {
            a aVar = c.this.f1237z;
            if (aVar != null) {
                return aVar.c();
            }
            return null;
        }
    }

    /* renamed from: androidx.appcompat.widget.c$c  reason: collision with other inner class name */
    private class C0018c implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        private e f1240a;

        public C0018c(e eVar) {
            this.f1240a = eVar;
        }

        public void run() {
            if (c.this.f868c != null) {
                c.this.f868c.changeMenuMode();
            }
            View view = (View) c.this.f874i;
            if (!(view == null || view.getWindowToken() == null || !this.f1240a.m())) {
                c.this.f1236y = this.f1240a;
            }
            c.this.A = null;
        }
    }

    private class d extends AppCompatImageView implements ActionMenuView.a {

        class a extends n1 {

            /* renamed from: j  reason: collision with root package name */
            final /* synthetic */ c f1243j;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            a(View view, c cVar) {
                super(view);
                this.f1243j = cVar;
            }

            public p b() {
                e eVar = c.this.f1236y;
                if (eVar == null) {
                    return null;
                }
                return eVar.c();
            }

            public boolean c() {
                c.this.C();
                return true;
            }

            public boolean d() {
                c cVar = c.this;
                if (cVar.A != null) {
                    return false;
                }
                cVar.t();
                return true;
            }
        }

        public d(Context context) {
            super(context, (AttributeSet) null, c0.a.f8219k);
            setClickable(true);
            setFocusable(true);
            setVisibility(0);
            setEnabled(true);
            o2.a(this, getContentDescription());
            setOnTouchListener(new a(this, c.this));
        }

        public boolean a() {
            return false;
        }

        public boolean b() {
            return false;
        }

        public boolean performClick() {
            if (super.performClick()) {
                return true;
            }
            playSoundEffect(0);
            c.this.C();
            return true;
        }

        /* access modifiers changed from: protected */
        public boolean setFrame(int i10, int i11, int i12, int i13) {
            boolean frame = super.setFrame(i10, i11, i12, i13);
            Drawable drawable = getDrawable();
            Drawable background = getBackground();
            if (!(drawable == null || background == null)) {
                int width = getWidth();
                int height = getHeight();
                int max = Math.max(width, height) / 2;
                int paddingLeft = (width + (getPaddingLeft() - getPaddingRight())) / 2;
                int paddingTop = (height + (getPaddingTop() - getPaddingBottom())) / 2;
                androidx.core.graphics.drawable.a.l(background, paddingLeft - max, paddingTop - max, paddingLeft + max, paddingTop + max);
            }
            return frame;
        }
    }

    private class e extends l {
        public e(Context context, androidx.appcompat.view.menu.g gVar, View view, boolean z10) {
            super(context, gVar, view, z10, c0.a.f8220l);
            h(8388613);
            j(c.this.C);
        }

        /* access modifiers changed from: protected */
        public void e() {
            if (c.this.f868c != null) {
                c.this.f868c.close();
            }
            c.this.f1236y = null;
            super.e();
        }
    }

    private class f implements m.a {
        f() {
        }

        public boolean a(@NonNull androidx.appcompat.view.menu.g gVar) {
            if (gVar == c.this.f868c) {
                return false;
            }
            c.this.D = ((r) gVar).getItem().getItemId();
            m.a e10 = c.this.e();
            if (e10 != null) {
                return e10.a(gVar);
            }
            return false;
        }

        public void onCloseMenu(@NonNull androidx.appcompat.view.menu.g gVar, boolean z10) {
            if (gVar instanceof r) {
                gVar.getRootMenu().close(false);
            }
            m.a e10 = c.this.e();
            if (e10 != null) {
                e10.onCloseMenu(gVar, z10);
            }
        }
    }

    @SuppressLint({"BanParcelableUsage"})
    private static class g implements Parcelable {
        public static final Parcelable.Creator<g> CREATOR = new a();

        /* renamed from: a  reason: collision with root package name */
        public int f1247a;

        class a implements Parcelable.Creator<g> {
            a() {
            }

            /* renamed from: a */
            public g createFromParcel(Parcel parcel) {
                return new g(parcel);
            }

            /* renamed from: b */
            public g[] newArray(int i10) {
                return new g[i10];
            }
        }

        g() {
        }

        public int describeContents() {
            return 0;
        }

        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeInt(this.f1247a);
        }

        g(Parcel parcel) {
            this.f1247a = parcel.readInt();
        }
    }

    public c(Context context) {
        super(context, c0.g.f8313c, c0.g.f8312b);
    }

    private View r(MenuItem menuItem) {
        ViewGroup viewGroup = (ViewGroup) this.f874i;
        if (viewGroup == null) {
            return null;
        }
        int childCount = viewGroup.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = viewGroup.getChildAt(i10);
            if ((childAt instanceof n.a) && ((n.a) childAt).getItemData() == menuItem) {
                return childAt;
            }
        }
        return null;
    }

    public void A(Drawable drawable) {
        d dVar = this.f1222k;
        if (dVar != null) {
            dVar.setImageDrawable(drawable);
            return;
        }
        this.f1224m = true;
        this.f1223l = drawable;
    }

    public void B(boolean z10) {
        this.f1225n = z10;
        this.f1226o = true;
    }

    public boolean C() {
        androidx.appcompat.view.menu.g gVar;
        if (!this.f1225n || w() || (gVar = this.f868c) == null || this.f874i == null || this.A != null || gVar.getNonActionItems().isEmpty()) {
            return false;
        }
        C0018c cVar = new C0018c(new e(this.f867b, this.f868c, this.f1222k, true));
        this.A = cVar;
        ((View) this.f874i).post(cVar);
        return true;
    }

    public void b(i iVar, n.a aVar) {
        aVar.initialize(iVar, 0);
        ActionMenuItemView actionMenuItemView = (ActionMenuItemView) aVar;
        actionMenuItemView.setItemInvoker((ActionMenuView) this.f874i);
        if (this.B == null) {
            this.B = new b();
        }
        actionMenuItemView.setPopupCallback(this.B);
    }

    public boolean d(ViewGroup viewGroup, int i10) {
        if (viewGroup.getChildAt(i10) == this.f1222k) {
            return false;
        }
        return super.d(viewGroup, i10);
    }

    public View f(i iVar, View view, ViewGroup viewGroup) {
        int i10;
        View actionView = iVar.getActionView();
        if (actionView == null || iVar.j()) {
            actionView = super.f(iVar, view, viewGroup);
        }
        if (iVar.isActionViewExpanded()) {
            i10 = 8;
        } else {
            i10 = 0;
        }
        actionView.setVisibility(i10);
        ActionMenuView actionMenuView = (ActionMenuView) viewGroup;
        ViewGroup.LayoutParams layoutParams = actionView.getLayoutParams();
        if (!actionMenuView.checkLayoutParams(layoutParams)) {
            actionView.setLayoutParams(actionMenuView.generateLayoutParams(layoutParams));
        }
        return actionView;
    }

    public boolean flagActionItems() {
        int i10;
        ArrayList<i> arrayList;
        int i11;
        int i12;
        int i13;
        boolean z10;
        boolean z11;
        c cVar = this;
        androidx.appcompat.view.menu.g gVar = cVar.f868c;
        View view = null;
        int i14 = 0;
        if (gVar != null) {
            arrayList = gVar.getVisibleItems();
            i10 = arrayList.size();
        } else {
            arrayList = null;
            i10 = 0;
        }
        int i15 = cVar.f1229r;
        int i16 = cVar.f1228q;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        ViewGroup viewGroup = (ViewGroup) cVar.f874i;
        boolean z12 = false;
        int i17 = 0;
        int i18 = 0;
        for (int i19 = 0; i19 < i10; i19++) {
            i iVar = arrayList.get(i19);
            if (iVar.o()) {
                i17++;
            } else if (iVar.n()) {
                i18++;
            } else {
                z12 = true;
            }
            if (cVar.f1233v && iVar.isActionViewExpanded()) {
                i15 = 0;
            }
        }
        if (cVar.f1225n && (z12 || i18 + i17 > i15)) {
            i15--;
        }
        int i20 = i15 - i17;
        SparseBooleanArray sparseBooleanArray = cVar.f1235x;
        sparseBooleanArray.clear();
        if (cVar.f1231t) {
            int i21 = cVar.f1234w;
            i11 = i16 / i21;
            i12 = i21 + ((i16 % i21) / i11);
        } else {
            i12 = 0;
            i11 = 0;
        }
        int i22 = 0;
        int i23 = 0;
        while (i22 < i10) {
            i iVar2 = arrayList.get(i22);
            if (iVar2.o()) {
                View f10 = cVar.f(iVar2, view, viewGroup);
                if (cVar.f1231t) {
                    i11 -= ActionMenuView.l(f10, i12, i11, makeMeasureSpec, i14);
                } else {
                    f10.measure(makeMeasureSpec, makeMeasureSpec);
                }
                int measuredWidth = f10.getMeasuredWidth();
                i16 -= measuredWidth;
                if (i23 == 0) {
                    i23 = measuredWidth;
                }
                int groupId = iVar2.getGroupId();
                if (groupId != 0) {
                    sparseBooleanArray.put(groupId, true);
                }
                iVar2.u(true);
                i13 = i10;
            } else if (iVar2.n()) {
                int groupId2 = iVar2.getGroupId();
                boolean z13 = sparseBooleanArray.get(groupId2);
                if ((i20 > 0 || z13) && i16 > 0 && (!cVar.f1231t || i11 > 0)) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                boolean z14 = z10;
                i13 = i10;
                if (z10) {
                    View f11 = cVar.f(iVar2, (View) null, viewGroup);
                    if (cVar.f1231t) {
                        int l10 = ActionMenuView.l(f11, i12, i11, makeMeasureSpec, 0);
                        i11 -= l10;
                        if (l10 == 0) {
                            z14 = false;
                        }
                    } else {
                        f11.measure(makeMeasureSpec, makeMeasureSpec);
                    }
                    boolean z15 = z14;
                    int measuredWidth2 = f11.getMeasuredWidth();
                    i16 -= measuredWidth2;
                    if (i23 == 0) {
                        i23 = measuredWidth2;
                    }
                    if (!cVar.f1231t ? i16 + i23 <= 0 : i16 < 0) {
                        z11 = false;
                    } else {
                        z11 = true;
                    }
                    z10 = z15 & z11;
                }
                if (z10 && groupId2 != 0) {
                    sparseBooleanArray.put(groupId2, true);
                } else if (z13) {
                    sparseBooleanArray.put(groupId2, false);
                    int i24 = 0;
                    while (i24 < i22) {
                        i iVar3 = arrayList.get(i24);
                        if (iVar3.getGroupId() == groupId2) {
                            if (iVar3.l()) {
                                i20++;
                            }
                            iVar3.u(false);
                        }
                        i24++;
                    }
                }
                if (z10) {
                    i20--;
                }
                iVar2.u(z10);
            } else {
                i13 = i10;
                iVar2.u(false);
                i22++;
                view = null;
                cVar = this;
                i10 = i13;
                i14 = 0;
            }
            i22++;
            view = null;
            cVar = this;
            i10 = i13;
            i14 = 0;
        }
        return true;
    }

    public n g(ViewGroup viewGroup) {
        n nVar = this.f874i;
        n g10 = super.g(viewGroup);
        if (nVar != g10) {
            ((ActionMenuView) g10).setPresenter(this);
        }
        return g10;
    }

    public boolean i(int i10, i iVar) {
        return iVar.l();
    }

    public void initForMenu(@NonNull Context context, @Nullable androidx.appcompat.view.menu.g gVar) {
        super.initForMenu(context, gVar);
        Resources resources = context.getResources();
        androidx.appcompat.view.a b10 = androidx.appcompat.view.a.b(context);
        if (!this.f1226o) {
            this.f1225n = b10.h();
        }
        if (!this.f1232u) {
            this.f1227p = b10.c();
        }
        if (!this.f1230s) {
            this.f1229r = b10.d();
        }
        int i10 = this.f1227p;
        if (this.f1225n) {
            if (this.f1222k == null) {
                d dVar = new d(this.f866a);
                this.f1222k = dVar;
                if (this.f1224m) {
                    dVar.setImageDrawable(this.f1223l);
                    this.f1223l = null;
                    this.f1224m = false;
                }
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                this.f1222k.measure(makeMeasureSpec, makeMeasureSpec);
            }
            i10 -= this.f1222k.getMeasuredWidth();
        } else {
            this.f1222k = null;
        }
        this.f1228q = i10;
        this.f1234w = (int) (resources.getDisplayMetrics().density * 56.0f);
    }

    public void onCloseMenu(androidx.appcompat.view.menu.g gVar, boolean z10) {
        q();
        super.onCloseMenu(gVar, z10);
    }

    public void onRestoreInstanceState(Parcelable parcelable) {
        int i10;
        MenuItem findItem;
        if ((parcelable instanceof g) && (i10 = ((g) parcelable).f1247a) > 0 && (findItem = this.f868c.findItem(i10)) != null) {
            onSubMenuSelected((r) findItem.getSubMenu());
        }
    }

    public Parcelable onSaveInstanceState() {
        g gVar = new g();
        gVar.f1247a = this.D;
        return gVar;
    }

    public boolean onSubMenuSelected(r rVar) {
        boolean z10 = false;
        if (!rVar.hasVisibleItems()) {
            return false;
        }
        r rVar2 = rVar;
        while (rVar2.getParentMenu() != this.f868c) {
            rVar2 = (r) rVar2.getParentMenu();
        }
        View r10 = r(rVar2.getItem());
        if (r10 == null) {
            return false;
        }
        this.D = rVar.getItem().getItemId();
        int size = rVar.size();
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                break;
            }
            MenuItem item = rVar.getItem(i10);
            if (item.isVisible() && item.getIcon() != null) {
                z10 = true;
                break;
            }
            i10++;
        }
        a aVar = new a(this.f867b, rVar, r10);
        this.f1237z = aVar;
        aVar.g(z10);
        this.f1237z.k();
        super.onSubMenuSelected(rVar);
        return true;
    }

    public boolean q() {
        return t() | u();
    }

    public Drawable s() {
        d dVar = this.f1222k;
        if (dVar != null) {
            return dVar.getDrawable();
        }
        if (this.f1224m) {
            return this.f1223l;
        }
        return null;
    }

    public boolean t() {
        n nVar;
        C0018c cVar = this.A;
        if (cVar == null || (nVar = this.f874i) == null) {
            e eVar = this.f1236y;
            if (eVar == null) {
                return false;
            }
            eVar.b();
            return true;
        }
        ((View) nVar).removeCallbacks(cVar);
        this.A = null;
        return true;
    }

    public boolean u() {
        a aVar = this.f1237z;
        if (aVar == null) {
            return false;
        }
        aVar.b();
        return true;
    }

    public void updateMenuView(boolean z10) {
        ArrayList<i> arrayList;
        n nVar;
        super.updateMenuView(z10);
        ((View) this.f874i).requestLayout();
        androidx.appcompat.view.menu.g gVar = this.f868c;
        boolean z11 = false;
        if (gVar != null) {
            ArrayList<i> actionItems = gVar.getActionItems();
            int size = actionItems.size();
            for (int i10 = 0; i10 < size; i10++) {
                androidx.core.view.b a10 = actionItems.get(i10).a();
                if (a10 != null) {
                    a10.i(this);
                }
            }
        }
        androidx.appcompat.view.menu.g gVar2 = this.f868c;
        if (gVar2 != null) {
            arrayList = gVar2.getNonActionItems();
        } else {
            arrayList = null;
        }
        if (this.f1225n && arrayList != null) {
            int size2 = arrayList.size();
            if (size2 == 1) {
                z11 = !arrayList.get(0).isActionViewExpanded();
            } else if (size2 > 0) {
                z11 = true;
            }
        }
        if (z11) {
            if (this.f1222k == null) {
                this.f1222k = new d(this.f866a);
            }
            ViewGroup viewGroup = (ViewGroup) this.f1222k.getParent();
            if (viewGroup != this.f874i) {
                if (viewGroup != null) {
                    viewGroup.removeView(this.f1222k);
                }
                ActionMenuView actionMenuView = (ActionMenuView) this.f874i;
                actionMenuView.addView(this.f1222k, actionMenuView.f());
            }
        } else {
            d dVar = this.f1222k;
            if (dVar != null && dVar.getParent() == (nVar = this.f874i)) {
                ((ViewGroup) nVar).removeView(this.f1222k);
            }
        }
        ((ActionMenuView) this.f874i).setOverflowReserved(this.f1225n);
    }

    public boolean v() {
        return this.A != null || w();
    }

    public boolean w() {
        e eVar = this.f1236y;
        return eVar != null && eVar.d();
    }

    public void x(Configuration configuration) {
        if (!this.f1230s) {
            this.f1229r = androidx.appcompat.view.a.b(this.f867b).d();
        }
        androidx.appcompat.view.menu.g gVar = this.f868c;
        if (gVar != null) {
            gVar.onItemsChanged(true);
        }
    }

    public void y(boolean z10) {
        this.f1233v = z10;
    }

    public void z(ActionMenuView actionMenuView) {
        this.f874i = actionMenuView;
        actionMenuView.initialize(this.f868c);
    }
}
