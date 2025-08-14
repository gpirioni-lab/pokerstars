package com.liveperson.infra.messaging_ui.uicomponents.list;

import com.liveperson.infra.messaging_ui.uicomponents.list.n;
import gb.u3;

public final /* synthetic */ class m implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ n.a f18283a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f18284b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ u3 f18285c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ long f18286d;

    public /* synthetic */ m(n.a aVar, String str, u3 u3Var, long j10) {
        this.f18283a = aVar;
        this.f18284b = str;
        this.f18285c = u3Var;
        this.f18286d = j10;
    }

    public final void run() {
        this.f18283a.M(this.f18284b, this.f18285c, this.f18286d);
    }
}
