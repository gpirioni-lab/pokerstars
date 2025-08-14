package com.google.firebase.perf.session;

import android.content.Context;

public final /* synthetic */ class a implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SessionManager f17904a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Context f17905b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ PerfSession f17906c;

    public /* synthetic */ a(SessionManager sessionManager, Context context, PerfSession perfSession) {
        this.f17904a = sessionManager;
        this.f17905b = context;
        this.f17906c = perfSession;
    }

    public final void run() {
        this.f17904a.lambda$setApplicationContext$0(this.f17905b, this.f17906c);
    }
}
