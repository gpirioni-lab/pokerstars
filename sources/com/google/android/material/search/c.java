package com.google.android.material.search;

import android.view.View;
import com.google.android.material.appbar.AppBarLayout;

public final /* synthetic */ class c implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SearchBarAnimationHelper f17486a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SearchBar f17487b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ View f17488c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ AppBarLayout f17489d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ boolean f17490e;

    public /* synthetic */ c(SearchBarAnimationHelper searchBarAnimationHelper, SearchBar searchBar, View view, AppBarLayout appBarLayout, boolean z10) {
        this.f17486a = searchBarAnimationHelper;
        this.f17487b = searchBar;
        this.f17488c = view;
        this.f17489d = appBarLayout;
        this.f17490e = z10;
    }

    public final void run() {
        this.f17486a.lambda$startExpandAnimation$0(this.f17487b, this.f17488c, this.f17489d, this.f17490e);
    }
}
