package com.pokerstars.mpbba.impl.utils;

import android.app.Activity;
import com.android.billingclient.api.b;
import com.android.billingclient.api.d;
import com.android.billingclient.api.f;
import com.pokerstars.mpbba.impl.utils.BillingManager;
import java.util.Collections;

public final /* synthetic */ class a implements BillingManager.BillingLibraryOperation {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Activity f32042a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ f f32043b;

    public /* synthetic */ a(Activity activity, f fVar) {
        this.f32042a = activity;
        this.f32043b = fVar;
    }

    public final void perform(b bVar) {
        bVar.e(this.f32042a, d.a().b(Collections.singletonList(d.b.a().b(this.f32043b).a())).a());
    }
}
