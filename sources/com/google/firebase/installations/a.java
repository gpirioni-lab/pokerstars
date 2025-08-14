package com.google.firebase.installations;

public final /* synthetic */ class a implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ FirebaseInstallations f17834a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f17835b;

    public /* synthetic */ a(FirebaseInstallations firebaseInstallations, boolean z10) {
        this.f17834a = firebaseInstallations;
        this.f17835b = z10;
    }

    public final void run() {
        this.f17834a.lambda$doRegistrationOrRefresh$3(this.f17835b);
    }
}
