package com.google.android.material.sidesheet;

public final /* synthetic */ class b implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SideSheetBehavior f17517a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f17518b;

    public /* synthetic */ b(SideSheetBehavior sideSheetBehavior, int i10) {
        this.f17517a = sideSheetBehavior;
        this.f17518b = i10;
    }

    public final void run() {
        this.f17517a.lambda$setState$0(this.f17518b);
    }
}
