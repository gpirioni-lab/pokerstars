package com.pokerstars.mf;

import com.google.gson.JsonObject;
import com.pokerstars.mpbba.api.Navigator;
import ld.f0;

public final /* synthetic */ class w6 implements Navigator.OnCompletedListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ JsonObject f31780a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f31781b;

    public /* synthetic */ w6(JsonObject jsonObject, String str) {
        this.f31780a = jsonObject;
        this.f31781b = str;
    }

    public final void onCompleted(Navigator.ActionResult actionResult) {
        f0.M.post(new x6(this.f31780a, this.f31781b));
    }
}
