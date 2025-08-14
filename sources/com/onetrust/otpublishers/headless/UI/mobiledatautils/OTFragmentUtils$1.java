package com.onetrust.otpublishers.headless.UI.mobiledatautils;

import androidx.annotation.NonNull;
import androidx.appcompat.app.n;
import androidx.lifecycle.m;
import androidx.lifecycle.s;
import androidx.lifecycle.v;

public class OTFragmentUtils$1 implements s {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ n f21439a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ androidx.fragment.app.s f21440b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f21441c;

    public OTFragmentUtils$1(n nVar, androidx.fragment.app.s sVar, String str) {
        this.f21439a = nVar;
        this.f21440b = sVar;
        this.f21441c = str;
    }

    public void k(@NonNull v vVar, @NonNull m.a aVar) {
        if (aVar.compareTo(m.a.ON_RESUME) == 0) {
            this.f21439a.show(this.f21440b.getSupportFragmentManager(), this.f21441c);
            this.f21440b.getLifecycle().d(this);
        }
    }
}
