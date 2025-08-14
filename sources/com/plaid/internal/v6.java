package com.plaid.internal;

import aj.b;
import aj.d;
import android.app.Application;
import android.content.SharedPreferences;
import com.plaid.link.Plaid;
import java.util.Arrays;
import java.util.UUID;
import qk.a;

public final class v6 implements b<dh> {

    /* renamed from: a  reason: collision with root package name */
    public final a6 f23447a;

    /* renamed from: b  reason: collision with root package name */
    public final a<Application> f23448b;

    /* renamed from: c  reason: collision with root package name */
    public final a<od> f23449c;

    /* renamed from: d  reason: collision with root package name */
    public final a<y4> f23450d;

    public v6(a6 a6Var, a<Application> aVar, a<od> aVar2, a<y4> aVar3) {
        this.f23447a = a6Var;
        this.f23448b = aVar;
        this.f23449c = aVar2;
        this.f23450d = aVar3;
    }

    public Object get() {
        boolean z10;
        a6 a6Var = this.f23447a;
        Application application = this.f23448b.get();
        y4 y4Var = this.f23450d.get();
        a6Var.getClass();
        cb cbVar = cb.f21610a;
        String version_name = Plaid.getVERSION_NAME();
        String a10 = this.f23449c.get().a();
        SharedPreferences sharedPreferences = application.getSharedPreferences("link_persistent_uuid", 0);
        String string = sharedPreferences.getString("link_persistent_uuid", "");
        if (string == null || string.length() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            string = UUID.randomUUID().toString();
            sharedPreferences.edit().putString("link_persistent_uuid", string).apply();
        }
        return (dh) d.e(new dh(cbVar, version_name, a10, string, application.getPackageName(), String.format("intent://redirect/#Intent;scheme=plaid;package=%s;end;", Arrays.copyOf(new Object[]{application.getApplicationContext().getPackageName()}, 1)), application.getPackageManager(), new z5(y4Var)));
    }
}
