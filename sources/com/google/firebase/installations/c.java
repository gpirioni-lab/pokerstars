package com.google.firebase.installations;

public final /* synthetic */ class c implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ FirebaseInstallations f17837a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f17838b;

    public /* synthetic */ c(FirebaseInstallations firebaseInstallations, boolean z10) {
        this.f17837a = firebaseInstallations;
        this.f17838b = z10;
    }

    public final void run() {
        this.f17837a.lambda$getToken$2(this.f17838b);
    }
}
