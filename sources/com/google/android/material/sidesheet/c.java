package com.google.android.material.sidesheet;

import android.view.View;
import androidx.core.view.accessibility.o;

public final /* synthetic */ class c implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SideSheetBehavior f17519a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f17520b;

    public /* synthetic */ c(SideSheetBehavior sideSheetBehavior, int i10) {
        this.f17519a = sideSheetBehavior;
        this.f17520b = i10;
    }

    public final boolean perform(View view, o.a aVar) {
        return this.f17519a.lambda$createAccessibilityViewCommandForState$1(this.f17520b, view, aVar);
    }
}
