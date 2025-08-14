package com.google.firebase.messaging;

import com.google.android.gms.tasks.Task;
import com.google.firebase.messaging.RequestDeduplicator;
import com.google.firebase.messaging.Store;

public final /* synthetic */ class o implements RequestDeduplicator.GetTokenRequest {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ FirebaseMessaging f17878a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f17879b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Store.Token f17880c;

    public /* synthetic */ o(FirebaseMessaging firebaseMessaging, String str, Store.Token token) {
        this.f17878a = firebaseMessaging;
        this.f17879b = str;
        this.f17880c = token;
    }

    public final Task start() {
        return this.f17878a.lambda$blockingGetToken$10(this.f17879b, this.f17880c);
    }
}
