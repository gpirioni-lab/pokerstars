package com.enhance.gameservice;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

public interface IGameTuningService extends IInterface {

    public static class Default implements IGameTuningService {
        public IBinder asBinder() {
            return null;
        }

        public int boostUp(int i10) throws RemoteException {
            return 0;
        }

        public int getAbstractTemperature() throws RemoteException {
            return 0;
        }

        public int setFramePerSecond(int i10) throws RemoteException {
            return 0;
        }

        public int setGamePowerSaving(boolean z10) throws RemoteException {
            return 0;
        }

        public int setPreferredResolution(int i10) throws RemoteException {
            return 0;
        }
    }

    public static abstract class Stub extends Binder implements IGameTuningService {
        private static final String DESCRIPTOR = "com.enhance.gameservice.IGameTuningService";
        static final int TRANSACTION_boostUp = 3;
        static final int TRANSACTION_getAbstractTemperature = 4;
        static final int TRANSACTION_setFramePerSecond = 2;
        static final int TRANSACTION_setGamePowerSaving = 5;
        static final int TRANSACTION_setPreferredResolution = 1;

        private static class Proxy implements IGameTuningService {
            public static IGameTuningService sDefaultImpl;
            private IBinder mRemote;

            Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            public IBinder asBinder() {
                return this.mRemote;
            }

            public int boostUp(int i10) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeInt(i10);
                    if (!this.mRemote.transact(3, obtain, obtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().boostUp(i10);
                    }
                    obtain2.readException();
                    int readInt = obtain2.readInt();
                    obtain2.recycle();
                    obtain.recycle();
                    return readInt;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            public int getAbstractTemperature() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(4, obtain, obtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getAbstractTemperature();
                    }
                    obtain2.readException();
                    int readInt = obtain2.readInt();
                    obtain2.recycle();
                    obtain.recycle();
                    return readInt;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            public String getInterfaceDescriptor() {
                return Stub.DESCRIPTOR;
            }

            public int setFramePerSecond(int i10) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeInt(i10);
                    if (!this.mRemote.transact(2, obtain, obtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().setFramePerSecond(i10);
                    }
                    obtain2.readException();
                    int readInt = obtain2.readInt();
                    obtain2.recycle();
                    obtain.recycle();
                    return readInt;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            public int setGamePowerSaving(boolean z10) throws RemoteException {
                int i10;
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (z10) {
                        i10 = 1;
                    } else {
                        i10 = 0;
                    }
                    obtain.writeInt(i10);
                    if (!this.mRemote.transact(5, obtain, obtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().setGamePowerSaving(z10);
                    }
                    obtain2.readException();
                    int readInt = obtain2.readInt();
                    obtain2.recycle();
                    obtain.recycle();
                    return readInt;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            public int setPreferredResolution(int i10) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeInt(i10);
                    if (!this.mRemote.transact(1, obtain, obtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().setPreferredResolution(i10);
                    }
                    obtain2.readException();
                    int readInt = obtain2.readInt();
                    obtain2.recycle();
                    obtain.recycle();
                    return readInt;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, DESCRIPTOR);
        }

        public static IGameTuningService asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(DESCRIPTOR);
            if (queryLocalInterface == null || !(queryLocalInterface instanceof IGameTuningService)) {
                return new Proxy(iBinder);
            }
            return (IGameTuningService) queryLocalInterface;
        }

        public static IGameTuningService getDefaultImpl() {
            return Proxy.sDefaultImpl;
        }

        public static boolean setDefaultImpl(IGameTuningService iGameTuningService) {
            if (Proxy.sDefaultImpl != null) {
                throw new IllegalStateException("setDefaultImpl() called twice");
            } else if (iGameTuningService == null) {
                return false;
            } else {
                Proxy.sDefaultImpl = iGameTuningService;
                return true;
            }
        }

        public IBinder asBinder() {
            return this;
        }

        public boolean onTransact(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
            boolean z10;
            if (i10 == 1) {
                parcel.enforceInterface(DESCRIPTOR);
                int preferredResolution = setPreferredResolution(parcel.readInt());
                parcel2.writeNoException();
                parcel2.writeInt(preferredResolution);
                return true;
            } else if (i10 == 2) {
                parcel.enforceInterface(DESCRIPTOR);
                int framePerSecond = setFramePerSecond(parcel.readInt());
                parcel2.writeNoException();
                parcel2.writeInt(framePerSecond);
                return true;
            } else if (i10 == 3) {
                parcel.enforceInterface(DESCRIPTOR);
                int boostUp = boostUp(parcel.readInt());
                parcel2.writeNoException();
                parcel2.writeInt(boostUp);
                return true;
            } else if (i10 == 4) {
                parcel.enforceInterface(DESCRIPTOR);
                int abstractTemperature = getAbstractTemperature();
                parcel2.writeNoException();
                parcel2.writeInt(abstractTemperature);
                return true;
            } else if (i10 == 5) {
                parcel.enforceInterface(DESCRIPTOR);
                if (parcel.readInt() != 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                int gamePowerSaving = setGamePowerSaving(z10);
                parcel2.writeNoException();
                parcel2.writeInt(gamePowerSaving);
                return true;
            } else if (i10 != 1598968902) {
                return super.onTransact(i10, parcel, parcel2, i11);
            } else {
                parcel2.writeString(DESCRIPTOR);
                return true;
            }
        }
    }

    int boostUp(int i10) throws RemoteException;

    int getAbstractTemperature() throws RemoteException;

    int setFramePerSecond(int i10) throws RemoteException;

    int setGamePowerSaving(boolean z10) throws RemoteException;

    int setPreferredResolution(int i10) throws RemoteException;
}
