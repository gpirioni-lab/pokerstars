package com.google.firebase;

import android.content.Context;
import com.google.firebase.inject.Provider;

public final /* synthetic */ class a implements Provider {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ FirebaseApp f17722a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Context f17723b;

    public /* synthetic */ a(FirebaseApp firebaseApp, Context context) {
        this.f17722a = firebaseApp;
        this.f17723b = context;
    }

    public final Object get() {
        return this.f17722a.lambda$new$0(this.f17723b);
    }
}
