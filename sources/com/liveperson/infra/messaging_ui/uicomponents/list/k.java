package com.liveperson.infra.messaging_ui.uicomponents.list;

import com.liveperson.infra.messaging_ui.uicomponents.list.n;

public final /* synthetic */ class k implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ n.a f18279a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f18280b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ long f18281c;

    public /* synthetic */ k(n.a aVar, String str, long j10) {
        this.f18279a = aVar;
        this.f18280b = str;
        this.f18281c = j10;
    }

    public final void run() {
        this.f18279a.Q(this.f18280b, this.f18281c);
    }
}
