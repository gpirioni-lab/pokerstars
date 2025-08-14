package com.plaid.internal;

import aj.b;
import aj.d;
import android.os.Build;
import com.plaid.internal.kd;
import com.plaid.link.Plaid;
import com.plaid.link.R;
import qk.a;

public final class ed implements b<kd> {

    /* renamed from: a  reason: collision with root package name */
    public final wc f22112a;

    /* renamed from: b  reason: collision with root package name */
    public final a<od> f22113b;

    public ed(wc wcVar, a<od> aVar) {
        this.f22112a = wcVar;
        this.f22113b = aVar;
    }

    public Object get() {
        String str;
        wc wcVar = this.f22112a;
        od odVar = this.f22113b.get();
        wcVar.getClass();
        kd.a aVar = kd.f22643e;
        String a10 = odVar.a();
        if (a10 != null) {
            str = odVar.f23004a.getString(R.string.plaid_user_agent_string_format_react_native, new Object[]{a10, Plaid.getVERSION_NAME(), odVar.f23004a.getPackageName(), String.valueOf(Build.VERSION.SDK_INT)});
        } else {
            str = odVar.f23004a.getString(R.string.plaid_user_agent_string_format_android, new Object[]{Plaid.getVERSION_NAME(), odVar.f23004a.getPackageName(), String.valueOf(Build.VERSION.SDK_INT)});
        }
        return (kd) d.e(aVar.a(false, str));
    }
}
