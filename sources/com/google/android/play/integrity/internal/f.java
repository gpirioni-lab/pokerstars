package com.google.android.play.integrity.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

public final class f extends a implements h {
    f(IBinder iBinder) {
        super(iBinder, "com.google.android.play.core.integrity.protocol.IIntegrityService");
    }

    public final void c(Bundle bundle, j jVar) throws RemoteException {
        Parcel a10 = a();
        c.c(a10, bundle);
        c.d(a10, jVar);
        b(2, a10);
    }
}
