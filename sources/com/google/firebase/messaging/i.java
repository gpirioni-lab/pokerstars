package com.google.firebase.messaging;

import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.firebase.messaging.Store;

public final /* synthetic */ class i implements SuccessContinuation {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ FirebaseMessaging f17870a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f17871b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Store.Token f17872c;

    public /* synthetic */ i(FirebaseMessaging firebaseMessaging, String str, Store.Token token) {
        this.f17870a = firebaseMessaging;
        this.f17871b = str;
        this.f17872c = token;
    }

    public final Task then(Object obj) {
        return this.f17870a.lambda$blockingGetToken$9(this.f17871b, this.f17872c, (String) obj);
    }
}
