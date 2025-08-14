package com.google.android.play.integrity.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;

public abstract class i extends b implements j {
    public i() {
        super("com.google.android.play.core.integrity.protocol.IIntegrityServiceCallback");
    }

    /* access modifiers changed from: protected */
    public final boolean a(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
        if (i10 != 2) {
            return false;
        }
        c.b(parcel);
        b((Bundle) c.a(parcel, Bundle.CREATOR));
        return true;
    }
}
