package com.ngapp;

import android.app.Application;
import android.content.Context;
import com.pokerstars.mpsrv.impl.ApplicationDelegate;
import ff.b;
import ff.c;
import gf.i;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import pc.a;
import uc.g;
import xc.d;

public final class NgApp extends Application implements ApplicationDelegate {

    /* renamed from: a  reason: collision with root package name */
    private a f21156a;

    private final b a() {
        a aVar = r1;
        a aVar2 = new a(this);
        kc.b b10 = kc.b.f26461i.b(this);
        kc.b bVar = b10;
        kc.a aVar3 = kc.a.f26458p;
        rc.a aVar4 = rc.a.f27796a;
        oc.b bVar2 = r5;
        oc.b bVar3 = new oc.b();
        wc.a aVar5 = wc.a.f28576a;
        nc.b bVar4 = r5;
        nc.b bVar5 = new nc.b(this);
        nc.a aVar6 = r5;
        nc.a aVar7 = new nc.a();
        g gVar = r5;
        g gVar2 = new g();
        vc.a aVar8 = r6;
        vc.a aVar9 = new vc.a(this, aVar2);
        d dVar = r8;
        d dVar2 = new d();
        com.ngapp.dependencies.liveperson.b bVar6 = com.ngapp.dependencies.liveperson.b.f21182a;
        kc.a aVar10 = aVar3;
        com.ngapp.dependencies.onetrust.a aVar11 = new com.ngapp.dependencies.onetrust.a(aVar2, b10);
        kc.b bVar7 = b10;
        mc.b bVar8 = r1;
        mc.b bVar9 = new mc.b(this, bVar7);
        qc.d dVar3 = qc.d.f27733a;
        lc.a aVar12 = r1;
        lc.a aVar13 = new lc.a();
        return new b(aVar10, aVar4, bVar2, aVar8, dVar, aVar5, bVar6, bVar4, aVar6, aVar, gVar, bVar8, aVar11, bVar, (i) null, dVar3, aVar12, 16384, (DefaultConstructorMarker) null);
    }

    @NotNull
    public Context getApplicationContext() {
        return this;
    }

    @NotNull
    public Application getApplicationInstance() {
        return this;
    }

    public void onApplicationRestart() {
        a aVar = this.f21156a;
        if (aVar == null) {
            aVar = null;
        }
        aVar.onApplicationRestart();
    }

    public void onCreate() {
        this.f21156a = a.R.a();
        c.f38411a.a(this, a());
        ic.c.f26169a.d();
        super.onCreate();
    }

    public void onLowMemory() {
        a aVar = this.f21156a;
        if (aVar == null) {
            aVar = null;
        }
        aVar.onLowMemory();
        super.onLowMemory();
    }

    public void onTrimMemory(int i10) {
        a aVar = this.f21156a;
        if (aVar == null) {
            aVar = null;
        }
        aVar.onTrimMemory(i10);
        super.onTrimMemory(i10);
    }
}
