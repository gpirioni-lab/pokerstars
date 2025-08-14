package com.pokerstars.mpsrv;

public enum PYRModdedDeviceStatus {
    PYRMD_Unknown((String) 0),
    PYRMD_Pending((String) 1),
    PYRMD_Yes((String) 2),
    PYRMD_No((String) 3);
    
    private final int swigValue;

    private static class SwigNext {
        /* access modifiers changed from: private */
        public static int next;

        private SwigNext() {
        }
    }

    public static PYRModdedDeviceStatus swigToEnum(int i10) {
        PYRModdedDeviceStatus[] pYRModdedDeviceStatusArr = (PYRModdedDeviceStatus[]) PYRModdedDeviceStatus.class.getEnumConstants();
        for (PYRModdedDeviceStatus pYRModdedDeviceStatus : pYRModdedDeviceStatusArr) {
            if (pYRModdedDeviceStatus.swigValue == i10) {
                return pYRModdedDeviceStatus;
            }
        }
        return pYRModdedDeviceStatusArr[0];
    }

    public final int swigValue() {
        return this.swigValue;
    }

    private PYRModdedDeviceStatus(int i10) {
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }

    private PYRModdedDeviceStatus(PYRModdedDeviceStatus pYRModdedDeviceStatus) {
        int i10 = pYRModdedDeviceStatus.swigValue;
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }
}
