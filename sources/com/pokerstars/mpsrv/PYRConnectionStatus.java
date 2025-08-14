package com.pokerstars.mpsrv;

public enum PYRConnectionStatus {
    PYRCS_Unknown((String) -1),
    PYRCS_NotReachable((String) 0),
    PYRCS_ReachableViaWWAN((String) 1),
    PYRCS_ReachableViaWiFi((String) 2);
    
    private final int swigValue;

    private static class SwigNext {
        /* access modifiers changed from: private */
        public static int next;

        private SwigNext() {
        }
    }

    public static PYRConnectionStatus swigToEnum(int i10) {
        PYRConnectionStatus[] pYRConnectionStatusArr = (PYRConnectionStatus[]) PYRConnectionStatus.class.getEnumConstants();
        for (PYRConnectionStatus pYRConnectionStatus : pYRConnectionStatusArr) {
            if (pYRConnectionStatus.swigValue == i10) {
                return pYRConnectionStatus;
            }
        }
        return pYRConnectionStatusArr[0];
    }

    public final int swigValue() {
        return this.swigValue;
    }

    private PYRConnectionStatus(int i10) {
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }

    private PYRConnectionStatus(PYRConnectionStatus pYRConnectionStatus) {
        int i10 = pYRConnectionStatus.swigValue;
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }
}
