package androidx.appcompat.view.menu;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.view.menu.m;
import androidx.appcompat.view.menu.n;
import java.util.ArrayList;

public abstract class b implements m {

    /* renamed from: a  reason: collision with root package name */
    protected Context f866a;

    /* renamed from: b  reason: collision with root package name */
    protected Context f867b;

    /* renamed from: c  reason: collision with root package name */
    protected g f868c;

    /* renamed from: d  reason: collision with root package name */
    protected LayoutInflater f869d;

    /* renamed from: e  reason: collision with root package name */
    protected LayoutInflater f870e;

    /* renamed from: f  reason: collision with root package name */
    private m.a f871f;

    /* renamed from: g  reason: collision with root package name */
    private int f872g;

    /* renamed from: h  reason: collision with root package name */
    private int f873h;

    /* renamed from: i  reason: collision with root package name */
    protected n f874i;

    /* renamed from: j  reason: collision with root package name */
    private int f875j;

    public b(Context context, int i10, int i11) {
        this.f866a = context;
        this.f869d = LayoutInflater.from(context);
        this.f872g = i10;
        this.f873h = i11;
    }

    /* access modifiers changed from: protected */
    public void a(View view, int i10) {
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        if (viewGroup != null) {
            viewGroup.removeView(view);
        }
        ((ViewGroup) this.f874i).addView(view, i10);
    }

    public abstract void b(i iVar, n.a aVar);

    public n.a c(ViewGroup viewGroup) {
        return (n.a) this.f869d.inflate(this.f873h, viewGroup, false);
    }

    public boolean collapseItemActionView(g gVar, i iVar) {
        return false;
    }

    /* access modifiers changed from: protected */
    public boolean d(ViewGroup viewGroup, int i10) {
        viewGroup.removeViewAt(i10);
        return true;
    }

    public m.a e() {
        return this.f871f;
    }

    public boolean expandItemActionView(g gVar, i iVar) {
        return false;
    }

    public View f(i iVar, View view, ViewGroup viewGroup) {
        n.a aVar;
        if (view instanceof n.a) {
            aVar = (n.a) view;
        } else {
            aVar = c(viewGroup);
        }
        b(iVar, aVar);
        return (View) aVar;
    }

    public n g(ViewGroup viewGroup) {
        if (this.f874i == null) {
            n nVar = (n) this.f869d.inflate(this.f872g, viewGroup, false);
            this.f874i = nVar;
            nVar.initialize(this.f868c);
            updateMenuView(true);
        }
        return this.f874i;
    }

    public int getId() {
        return this.f875j;
    }

    public void h(int i10) {
        this.f875j = i10;
    }

    public abstract boolean i(int i10, i iVar);

    public void initForMenu(Context context, g gVar) {
        this.f867b = context;
        this.f870e = LayoutInflater.from(context);
        this.f868c = gVar;
    }

    public void onCloseMenu(g gVar, boolean z10) {
        m.a aVar = this.f871f;
        if (aVar != null) {
            aVar.onCloseMenu(gVar, z10);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x000e, code lost:
        return false;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean onSubMenuSelected(androidx.appcompat.view.menu.r r2) {
        /*
            r1 = this;
            androidx.appcompat.view.menu.m$a r0 = r1.f871f
            if (r0 == 0) goto L_0x000e
            if (r2 == 0) goto L_0x0007
            goto L_0x0009
        L_0x0007:
            androidx.appcompat.view.menu.g r2 = r1.f868c
        L_0x0009:
            boolean r2 = r0.a(r2)
            return r2
        L_0x000e:
            r2 = 0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.view.menu.b.onSubMenuSelected(androidx.appcompat.view.menu.r):boolean");
    }

    public void setCallback(m.a aVar) {
        this.f871f = aVar;
    }

    public void updateMenuView(boolean z10) {
        i iVar;
        ViewGroup viewGroup = (ViewGroup) this.f874i;
        if (viewGroup != null) {
            g gVar = this.f868c;
            int i10 = 0;
            if (gVar != null) {
                gVar.flagActionItems();
                ArrayList<i> visibleItems = this.f868c.getVisibleItems();
                int size = visibleItems.size();
                int i11 = 0;
                for (int i12 = 0; i12 < size; i12++) {
                    i iVar2 = visibleItems.get(i12);
                    if (i(i11, iVar2)) {
                        View childAt = viewGroup.getChildAt(i11);
                        if (childAt instanceof n.a) {
                            iVar = ((n.a) childAt).getItemData();
                        } else {
                            iVar = null;
                        }
                        View f10 = f(iVar2, childAt, viewGroup);
                        if (iVar2 != iVar) {
                            f10.setPressed(false);
                            f10.jumpDrawablesToCurrentState();
                        }
                        if (f10 != childAt) {
                            a(f10, i11);
                        }
                        i11++;
                    }
                }
                i10 = i11;
            }
            while (i10 < viewGroup.getChildCount()) {
                if (!d(viewGroup, i10)) {
                    i10++;
                }
            }
        }
    }
}
