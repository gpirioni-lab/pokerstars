package jf;

import android.os.Bundle;
import com.pokerstars.mf.MfRAMService;
import ee.b;
import jf.a;

public final class m extends a {

    /* renamed from: c  reason: collision with root package name */
    private final String f38980c;

    /* renamed from: d  reason: collision with root package name */
    private final String f38981d;

    /* renamed from: e  reason: collision with root package name */
    private final String f38982e;

    public m(String str, String str2, String str3, a.C0674a aVar) {
        super(aVar);
        this.f38980c = str;
        this.f38981d = str2;
        this.f38982e = str3;
    }

    public void finish() {
        super.finish();
        MfRAMService.R1().l1();
    }

    public void m() {
        Bundle bundle = new Bundle();
        bundle.putString("starsId", this.f38980c);
        bundle.putString("password", this.f38981d);
        bundle.putString("pin", this.f38982e);
        b.S.h(b.a.MODE_DATE_OF_BIRTH, bundle);
    }

    public boolean o(boolean z10) {
        l.f38944o.a().z0(new u(z10, l()), false);
        return true;
    }

    public boolean p() {
        l.f38944o.a().z0(new x(l()), false);
        return true;
    }
}
