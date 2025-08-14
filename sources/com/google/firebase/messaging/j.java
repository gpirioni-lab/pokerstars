package com.google.firebase.messaging;

import com.google.firebase.iid.internal.FirebaseInstanceIdInternal;

public final /* synthetic */ class j implements FirebaseInstanceIdInternal.NewTokenListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ FirebaseMessaging f17873a;

    public /* synthetic */ j(FirebaseMessaging firebaseMessaging) {
        this.f17873a = firebaseMessaging;
    }

    public final void onNewToken(String str) {
        this.f17873a.lambda$new$0(str);
    }
}
