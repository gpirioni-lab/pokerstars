package com.pokerstars.casinog.fragments;

import android.location.Location;
import com.google.android.gms.tasks.OnSuccessListener;
import com.pokerstars.casinog.fragments.n2;

public final /* synthetic */ class o2 implements OnSuccessListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ n2.b f24305a;

    public /* synthetic */ o2(n2.b bVar) {
        this.f24305a = bVar;
    }

    public final void onSuccess(Object obj) {
        this.f24305a.i((Location) obj);
    }
}
