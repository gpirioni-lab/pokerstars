package com.google.firebase.perf.util;

import android.view.View;
import android.view.ViewTreeObserver;

public final /* synthetic */ class a implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ FirstDrawDoneListener f17934a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ View f17935b;

    public /* synthetic */ a(FirstDrawDoneListener firstDrawDoneListener, View view) {
        this.f17934a = firstDrawDoneListener;
        this.f17935b = view;
    }

    public final void onGlobalLayout() {
        this.f17934a.lambda$onDraw$0(this.f17935b);
    }
}
