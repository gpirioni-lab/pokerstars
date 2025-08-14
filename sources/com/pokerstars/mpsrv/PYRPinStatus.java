package com.pokerstars.mpsrv;

public enum PYRPinStatus {
    PYRPS_Unknown((String) 0),
    PYRPS_NotCreated((String) 1),
    PYRPS_Created((String) 2),
    PYRPS_EnabledRSA((String) 3),
    PYRPS_EnabledTempPin((String) 4),
    PYRPS_EnabledStarsPin((String) 5);
    
    private final int swigValue;

    private static class SwigNext {
        /* access modifiers changed from: private */
        public static int next;

        private SwigNext() {
        }
    }

    public static PYRPinStatus swigToEnum(int i10) {
        PYRPinStatus[] pYRPinStatusArr = (PYRPinStatus[]) PYRPinStatus.class.getEnumConstants();
        for (PYRPinStatus pYRPinStatus : pYRPinStatusArr) {
            if (pYRPinStatus.swigValue == i10) {
                return pYRPinStatus;
            }
        }
        return pYRPinStatusArr[0];
    }

    public final int swigValue() {
        return this.swigValue;
    }

    private PYRPinStatus(int i10) {
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }

    private PYRPinStatus(PYRPinStatus pYRPinStatus) {
        int i10 = pYRPinStatus.swigValue;
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }
}
