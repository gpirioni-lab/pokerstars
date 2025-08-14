package com.pokerstars.mpsrv;

public enum PYRLocationPermissionMissing {
    PYRLPM_None((String) 0),
    PYRLPM_LocationPermission((String) 1),
    PYRLPM_LocationTurnedOff((String) 2),
    PYRLPM_BluetoothTurnedOff((String) 3);
    
    private final int swigValue;

    private static class SwigNext {
        /* access modifiers changed from: private */
        public static int next;

        private SwigNext() {
        }
    }

    public static PYRLocationPermissionMissing swigToEnum(int i10) {
        PYRLocationPermissionMissing[] pYRLocationPermissionMissingArr = (PYRLocationPermissionMissing[]) PYRLocationPermissionMissing.class.getEnumConstants();
        for (PYRLocationPermissionMissing pYRLocationPermissionMissing : pYRLocationPermissionMissingArr) {
            if (pYRLocationPermissionMissing.swigValue == i10) {
                return pYRLocationPermissionMissing;
            }
        }
        return pYRLocationPermissionMissingArr[0];
    }

    public final int swigValue() {
        return this.swigValue;
    }

    private PYRLocationPermissionMissing(int i10) {
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }

    private PYRLocationPermissionMissing(PYRLocationPermissionMissing pYRLocationPermissionMissing) {
        int i10 = pYRLocationPermissionMissing.swigValue;
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }
}
