package com.liveperson.infra.messaging_ui.uicomponents.list;

import com.liveperson.infra.messaging_ui.uicomponents.list.n;
import java.util.ArrayList;

public final /* synthetic */ class f implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ n.a f18268a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ArrayList f18269b;

    public /* synthetic */ f(n.a aVar, ArrayList arrayList) {
        this.f18268a = aVar;
        this.f18269b = arrayList;
    }

    public final void run() {
        this.f18268a.N(this.f18269b);
    }
}
