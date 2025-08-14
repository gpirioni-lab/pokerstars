package androidx.appcompat.view.menu;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import androidx.appcompat.view.menu.n;
import java.util.ArrayList;

public class f extends BaseAdapter {

    /* renamed from: a  reason: collision with root package name */
    g f926a;

    /* renamed from: b  reason: collision with root package name */
    private int f927b = -1;

    /* renamed from: c  reason: collision with root package name */
    private boolean f928c;

    /* renamed from: d  reason: collision with root package name */
    private final boolean f929d;

    /* renamed from: e  reason: collision with root package name */
    private final LayoutInflater f930e;

    /* renamed from: f  reason: collision with root package name */
    private final int f931f;

    public f(g gVar, LayoutInflater layoutInflater, boolean z10, int i10) {
        this.f929d = z10;
        this.f930e = layoutInflater;
        this.f926a = gVar;
        this.f931f = i10;
        a();
    }

    /* access modifiers changed from: package-private */
    public void a() {
        i expandedItem = this.f926a.getExpandedItem();
        if (expandedItem != null) {
            ArrayList<i> nonActionItems = this.f926a.getNonActionItems();
            int size = nonActionItems.size();
            for (int i10 = 0; i10 < size; i10++) {
                if (nonActionItems.get(i10) == expandedItem) {
                    this.f927b = i10;
                    return;
                }
            }
        }
        this.f927b = -1;
    }

    public g b() {
        return this.f926a;
    }

    /* renamed from: c */
    public i getItem(int i10) {
        ArrayList<i> arrayList;
        if (this.f929d) {
            arrayList = this.f926a.getNonActionItems();
        } else {
            arrayList = this.f926a.getVisibleItems();
        }
        int i11 = this.f927b;
        if (i11 >= 0 && i10 >= i11) {
            i10++;
        }
        return arrayList.get(i10);
    }

    public void d(boolean z10) {
        this.f928c = z10;
    }

    public int getCount() {
        ArrayList<i> arrayList;
        if (this.f929d) {
            arrayList = this.f926a.getNonActionItems();
        } else {
            arrayList = this.f926a.getVisibleItems();
        }
        if (this.f927b < 0) {
            return arrayList.size();
        }
        return arrayList.size() - 1;
    }

    public long getItemId(int i10) {
        return (long) i10;
    }

    public View getView(int i10, View view, ViewGroup viewGroup) {
        int i11;
        boolean z10;
        if (view == null) {
            view = this.f930e.inflate(this.f931f, viewGroup, false);
        }
        int groupId = getItem(i10).getGroupId();
        int i12 = i10 - 1;
        if (i12 >= 0) {
            i11 = getItem(i12).getGroupId();
        } else {
            i11 = groupId;
        }
        ListMenuItemView listMenuItemView = (ListMenuItemView) view;
        if (!this.f926a.isGroupDividerEnabled() || groupId == i11) {
            z10 = false;
        } else {
            z10 = true;
        }
        listMenuItemView.setGroupDividerEnabled(z10);
        n.a aVar = (n.a) view;
        if (this.f928c) {
            listMenuItemView.setForceShowIcon(true);
        }
        aVar.initialize(getItem(i10), 0);
        return view;
    }

    public void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
