package com.geocomply.security;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

public interface values extends IInterface {

    /* renamed from: com.geocomply.security.values$values  reason: collision with other inner class name */
    public static abstract class C0134values extends Binder implements values {

        /* renamed from: com.geocomply.security.values$values$values  reason: collision with other inner class name */
        static class C0135values implements values {
            private IBinder values;

            C0135values(IBinder iBinder) {
                this.values = iBinder;
            }

            public final String BuildConfig(String str) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.geocomply.security.IIsolatedService");
                    obtain.writeString(str);
                    this.values.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readString();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            public final IBinder asBinder() {
                return this.values;
            }
        }

        public C0134values() {
            attachInterface(this, "com.geocomply.security.IIsolatedService");
        }

        public IBinder asBinder() {
            return this;
        }

        public boolean onTransact(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
            if (i10 > 0 && i10 <= 16777215) {
                parcel.enforceInterface("com.geocomply.security.IIsolatedService");
            }
            if (i10 == 1598968902) {
                parcel2.writeString("com.geocomply.security.IIsolatedService");
                return true;
            } else if (i10 != 1) {
                return super.onTransact(i10, parcel, parcel2, i11);
            } else {
                String BuildConfig = BuildConfig(parcel.readString());
                parcel2.writeNoException();
                parcel2.writeString(BuildConfig);
                return true;
            }
        }
    }

    String BuildConfig(String str) throws RemoteException;
}
