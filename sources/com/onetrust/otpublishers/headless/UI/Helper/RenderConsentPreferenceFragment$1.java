package com.onetrust.otpublishers.headless.UI.Helper;

import androidx.annotation.NonNull;
import androidx.lifecycle.m;
import androidx.lifecycle.s;
import androidx.lifecycle.v;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import u.j1;

public class RenderConsentPreferenceFragment$1 implements s {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ j1 f21437a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ androidx.fragment.app.s f21438b;

    public RenderConsentPreferenceFragment$1(j1 j1Var, androidx.fragment.app.s sVar) {
        this.f21437a = j1Var;
        this.f21438b = sVar;
    }

    public void k(@NonNull v vVar, @NonNull m.a aVar) {
        if (aVar.compareTo(m.a.ON_RESUME) == 0) {
            this.f21437a.show(this.f21438b.getSupportFragmentManager(), OTFragmentTags.OT_UC_PURPOSES_FRAGMENT_TAG);
            this.f21438b.getLifecycle().d(this);
        }
    }
}
