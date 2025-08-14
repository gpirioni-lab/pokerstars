package com.pokerstars.mpsrv;

public enum PYRSuspendRMReasons {
    PYRSRMR_None((String) 0),
    PYRSRMR_Default((String) 1),
    PYRSRMR_DocVerification((String) 2),
    PYRSRMR_AddrVerification((String) 8),
    PYRSRMR_DepositCheck((String) 16);
    
    private final int swigValue;

    private static class SwigNext {
        /* access modifiers changed from: private */
        public static int next;

        private SwigNext() {
        }
    }

    public static PYRSuspendRMReasons swigToEnum(int i10) {
        PYRSuspendRMReasons[] pYRSuspendRMReasonsArr = (PYRSuspendRMReasons[]) PYRSuspendRMReasons.class.getEnumConstants();
        for (PYRSuspendRMReasons pYRSuspendRMReasons : pYRSuspendRMReasonsArr) {
            if (pYRSuspendRMReasons.swigValue == i10) {
                return pYRSuspendRMReasons;
            }
        }
        return pYRSuspendRMReasonsArr[0];
    }

    public final int swigValue() {
        return this.swigValue;
    }

    private PYRSuspendRMReasons(int i10) {
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }

    private PYRSuspendRMReasons(PYRSuspendRMReasons pYRSuspendRMReasons) {
        int i10 = pYRSuspendRMReasons.swigValue;
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }
}
