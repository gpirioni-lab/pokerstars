package de;

import ae.n0;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;
import java.util.ArrayList;

public final /* synthetic */ class t implements TabLayoutMediator.TabConfigurationStrategy {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ArrayList f25106a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ x f25107b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ n0 f25108c;

    public /* synthetic */ t(ArrayList arrayList, x xVar, n0 n0Var) {
        this.f25106a = arrayList;
        this.f25107b = xVar;
        this.f25108c = n0Var;
    }

    public final void onConfigureTab(TabLayout.Tab tab, int i10) {
        x.l2(this.f25106a, this.f25107b, this.f25108c, tab, i10);
    }
}
