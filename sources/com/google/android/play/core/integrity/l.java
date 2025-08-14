package com.google.android.play.core.integrity;

import android.content.Context;

final class l {

    /* renamed from: a  reason: collision with root package name */
    private static j f17558a;

    static synchronized j a(Context context) {
        j jVar;
        synchronized (l.class) {
            if (f17558a == null) {
                h hVar = new h((g) null);
                Context applicationContext = context.getApplicationContext();
                if (applicationContext != null) {
                    context = applicationContext;
                }
                hVar.a(context);
                f17558a = hVar.b();
            }
            jVar = f17558a;
        }
        return jVar;
    }
}
