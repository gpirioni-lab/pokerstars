package com.google.android.play.integrity.internal;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

public class a implements IInterface {

    /* renamed from: a  reason: collision with root package name */
    private final IBinder f17579a;

    /* renamed from: b  reason: collision with root package name */
    private final String f17580b = "com.google.android.play.core.integrity.protocol.IIntegrityService";

    protected a(IBinder iBinder, String str) {
        this.f17579a = iBinder;
    }

    /* access modifiers changed from: protected */
    public final Parcel a() {
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(this.f17580b);
        return obtain;
    }

    public final IBinder asBinder() {
        return this.f17579a;
    }

    /* access modifiers changed from: protected */
    public final void b(int i10, Parcel parcel) throws RemoteException {
        try {
            this.f17579a.transact(2, parcel, (Parcel) null, 1);
        } finally {
            parcel.recycle();
        }
    }
}
