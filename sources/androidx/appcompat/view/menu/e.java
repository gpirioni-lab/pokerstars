package androidx.appcompat.view.menu;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.ListAdapter;
import androidx.appcompat.view.menu.m;
import androidx.appcompat.view.menu.n;
import c0.g;
import java.util.ArrayList;

public class e implements m, AdapterView.OnItemClickListener {

    /* renamed from: a  reason: collision with root package name */
    Context f914a;

    /* renamed from: b  reason: collision with root package name */
    LayoutInflater f915b;

    /* renamed from: c  reason: collision with root package name */
    g f916c;

    /* renamed from: d  reason: collision with root package name */
    ExpandedMenuView f917d;

    /* renamed from: e  reason: collision with root package name */
    int f918e;

    /* renamed from: f  reason: collision with root package name */
    int f919f;

    /* renamed from: g  reason: collision with root package name */
    int f920g;

    /* renamed from: h  reason: collision with root package name */
    private m.a f921h;

    /* renamed from: i  reason: collision with root package name */
    a f922i;

    /* renamed from: j  reason: collision with root package name */
    private int f923j;

    private class a extends BaseAdapter {

        /* renamed from: a  reason: collision with root package name */
        private int f924a = -1;

        public a() {
            a();
        }

        /* access modifiers changed from: package-private */
        public void a() {
            i expandedItem = e.this.f916c.getExpandedItem();
            if (expandedItem != null) {
                ArrayList<i> nonActionItems = e.this.f916c.getNonActionItems();
                int size = nonActionItems.size();
                for (int i10 = 0; i10 < size; i10++) {
                    if (nonActionItems.get(i10) == expandedItem) {
                        this.f924a = i10;
                        return;
                    }
                }
            }
            this.f924a = -1;
        }

        /* renamed from: b */
        public i getItem(int i10) {
            ArrayList<i> nonActionItems = e.this.f916c.getNonActionItems();
            int i11 = i10 + e.this.f918e;
            int i12 = this.f924a;
            if (i12 >= 0 && i11 >= i12) {
                i11++;
            }
            return nonActionItems.get(i11);
        }

        public int getCount() {
            int size = e.this.f916c.getNonActionItems().size() - e.this.f918e;
            if (this.f924a < 0) {
                return size;
            }
            return size - 1;
        }

        public long getItemId(int i10) {
            return (long) i10;
        }

        public View getView(int i10, View view, ViewGroup viewGroup) {
            if (view == null) {
                e eVar = e.this;
                view = eVar.f915b.inflate(eVar.f920g, viewGroup, false);
            }
            ((n.a) view).initialize(getItem(i10), 0);
            return view;
        }

        public void notifyDataSetChanged() {
            a();
            super.notifyDataSetChanged();
        }
    }

    public e(Context context, int i10) {
        this(i10, 0);
        this.f914a = context;
        this.f915b = LayoutInflater.from(context);
    }

    public ListAdapter a() {
        if (this.f922i == null) {
            this.f922i = new a();
        }
        return this.f922i;
    }

    public n b(ViewGroup viewGroup) {
        if (this.f917d == null) {
            this.f917d = (ExpandedMenuView) this.f915b.inflate(g.f8317g, viewGroup, false);
            if (this.f922i == null) {
                this.f922i = new a();
            }
            this.f917d.setAdapter(this.f922i);
            this.f917d.setOnItemClickListener(this);
        }
        return this.f917d;
    }

    public void c(Bundle bundle) {
        SparseArray sparseParcelableArray = bundle.getSparseParcelableArray("android:menu:list");
        if (sparseParcelableArray != null) {
            this.f917d.restoreHierarchyState(sparseParcelableArray);
        }
    }

    public boolean collapseItemActionView(g gVar, i iVar) {
        return false;
    }

    public void d(Bundle bundle) {
        SparseArray sparseArray = new SparseArray();
        ExpandedMenuView expandedMenuView = this.f917d;
        if (expandedMenuView != null) {
            expandedMenuView.saveHierarchyState(sparseArray);
        }
        bundle.putSparseParcelableArray("android:menu:list", sparseArray);
    }

    public boolean expandItemActionView(g gVar, i iVar) {
        return false;
    }

    public boolean flagActionItems() {
        return false;
    }

    public int getId() {
        return this.f923j;
    }

    public void initForMenu(Context context, g gVar) {
        if (this.f919f != 0) {
            ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, this.f919f);
            this.f914a = contextThemeWrapper;
            this.f915b = LayoutInflater.from(contextThemeWrapper);
        } else if (this.f914a != null) {
            this.f914a = context;
            if (this.f915b == null) {
                this.f915b = LayoutInflater.from(context);
            }
        }
        this.f916c = gVar;
        a aVar = this.f922i;
        if (aVar != null) {
            aVar.notifyDataSetChanged();
        }
    }

    public void onCloseMenu(g gVar, boolean z10) {
        m.a aVar = this.f921h;
        if (aVar != null) {
            aVar.onCloseMenu(gVar, z10);
        }
    }

    public void onItemClick(AdapterView<?> adapterView, View view, int i10, long j10) {
        this.f916c.performItemAction(this.f922i.getItem(i10), this, 0);
    }

    public void onRestoreInstanceState(Parcelable parcelable) {
        c((Bundle) parcelable);
    }

    public Parcelable onSaveInstanceState() {
        if (this.f917d == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        d(bundle);
        return bundle;
    }

    public boolean onSubMenuSelected(r rVar) {
        if (!rVar.hasVisibleItems()) {
            return false;
        }
        new h(rVar).c((IBinder) null);
        m.a aVar = this.f921h;
        if (aVar == null) {
            return true;
        }
        aVar.a(rVar);
        return true;
    }

    public void setCallback(m.a aVar) {
        this.f921h = aVar;
    }

    public void updateMenuView(boolean z10) {
        a aVar = this.f922i;
        if (aVar != null) {
            aVar.notifyDataSetChanged();
        }
    }

    public e(int i10, int i11) {
        this.f920g = i10;
        this.f919f = i11;
    }
}
