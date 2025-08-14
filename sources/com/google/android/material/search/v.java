package com.google.android.material.search;

public final /* synthetic */ class v implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SearchView f17509a;

    public /* synthetic */ v(SearchView searchView) {
        this.f17509a = searchView;
    }

    public final void run() {
        this.f17509a.requestFocusAndShowKeyboardIfNeeded();
    }
}
