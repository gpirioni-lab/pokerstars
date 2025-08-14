package de;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.h0;

public final /* synthetic */ class o implements FragmentManager.n {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ p f25060a;

    public /* synthetic */ o(p pVar) {
        this.f25060a = pVar;
    }

    public /* synthetic */ void a(Fragment fragment, boolean z10) {
        h0.a(this, fragment, z10);
    }

    public /* synthetic */ void b(Fragment fragment, boolean z10) {
        h0.b(this, fragment, z10);
    }

    public final void onBackStackChanged() {
        p.s1(this.f25060a);
    }
}
