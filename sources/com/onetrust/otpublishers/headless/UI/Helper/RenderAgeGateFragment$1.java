package com.onetrust.otpublishers.headless.UI.Helper;

import androidx.annotation.NonNull;
import androidx.lifecycle.m;
import androidx.lifecycle.s;
import androidx.lifecycle.v;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import u.c;

public class RenderAgeGateFragment$1 implements s {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ c f21435a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ androidx.fragment.app.s f21436b;

    public RenderAgeGateFragment$1(c cVar, androidx.fragment.app.s sVar) {
        this.f21435a = cVar;
        this.f21436b = sVar;
    }

    public void k(@NonNull v vVar, @NonNull m.a aVar) {
        if (aVar.compareTo(m.a.ON_RESUME) == 0) {
            this.f21435a.show(this.f21436b.getSupportFragmentManager(), OTFragmentTags.OT_AGE_GATE_FRAGMENT_TAG);
            this.f21436b.getLifecycle().d(this);
        }
    }
}
