package com.google.android.material.bottomsheet;

import android.view.View;
import androidx.core.view.accessibility.o;

public final /* synthetic */ class a implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ BottomSheetDragHandleView f17424a;

    public /* synthetic */ a(BottomSheetDragHandleView bottomSheetDragHandleView) {
        this.f17424a = bottomSheetDragHandleView;
    }

    public final boolean perform(View view, o.a aVar) {
        return this.f17424a.lambda$onBottomSheetStateChanged$0(view, aVar);
    }
}
