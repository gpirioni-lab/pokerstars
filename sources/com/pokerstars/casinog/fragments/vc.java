package com.pokerstars.casinog.fragments;

import ae.g2;
import android.view.View;
import android.widget.AdapterView;
import com.pokerstars.casinog.fragments.tc;

public final /* synthetic */ class vc implements AdapterView.OnItemClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ g2 f24657a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ tc f24658b;

    public /* synthetic */ vc(g2 g2Var, tc tcVar) {
        this.f24657a = g2Var;
        this.f24658b = tcVar;
    }

    public final void onItemClick(AdapterView adapterView, View view, int i10, long j10) {
        tc.d.g0(this.f24657a, this.f24658b, adapterView, view, i10, j10);
    }
}
