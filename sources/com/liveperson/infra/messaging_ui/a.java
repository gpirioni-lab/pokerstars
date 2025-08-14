package com.liveperson.infra.messaging_ui;

import com.liveperson.infra.d;
import com.liveperson.infra.messaging_ui.ConversationActivity;

public final /* synthetic */ class a implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ConversationActivity.a f18089a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ k7.a f18090b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ d f18091c;

    public /* synthetic */ a(ConversationActivity.a aVar, k7.a aVar2, d dVar) {
        this.f18089a = aVar;
        this.f18090b = aVar2;
        this.f18091c = dVar;
    }

    public final void run() {
        this.f18089a.d(this.f18090b, this.f18091c);
    }
}
