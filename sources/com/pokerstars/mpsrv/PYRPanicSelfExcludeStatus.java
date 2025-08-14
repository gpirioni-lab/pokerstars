package com.pokerstars.mpsrv;

public enum PYRPanicSelfExcludeStatus {
    PYRPSE_StatusNone((String) 0),
    PYRPSE_StatusSelfExcluded((String) 1),
    PYRPSE_StatusBanned((String) 2);
    
    private final int swigValue;

    private static class SwigNext {
        /* access modifiers changed from: private */
        public static int next;

        private SwigNext() {
        }
    }

    public static PYRPanicSelfExcludeStatus swigToEnum(int i10) {
        PYRPanicSelfExcludeStatus[] pYRPanicSelfExcludeStatusArr = (PYRPanicSelfExcludeStatus[]) PYRPanicSelfExcludeStatus.class.getEnumConstants();
        for (PYRPanicSelfExcludeStatus pYRPanicSelfExcludeStatus : pYRPanicSelfExcludeStatusArr) {
            if (pYRPanicSelfExcludeStatus.swigValue == i10) {
                return pYRPanicSelfExcludeStatus;
            }
        }
        return pYRPanicSelfExcludeStatusArr[0];
    }

    public final int swigValue() {
        return this.swigValue;
    }

    private PYRPanicSelfExcludeStatus(int i10) {
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }

    private PYRPanicSelfExcludeStatus(PYRPanicSelfExcludeStatus pYRPanicSelfExcludeStatus) {
        int i10 = pYRPanicSelfExcludeStatus.swigValue;
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }
}
