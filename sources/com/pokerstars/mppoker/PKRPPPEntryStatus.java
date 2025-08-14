package com.pokerstars.mppoker;

public enum PKRPPPEntryStatus {
    PKRPPPES_Inactive((String) mppokerJNI.PKRPPPES_Inactive_get()),
    PKRPPPES_Ready((String) mppokerJNI.PKRPPPES_Ready_get()),
    PKRPPPES_InUse((String) mppokerJNI.PKRPPPES_InUse_get());
    
    private final int swigValue;

    private static class SwigNext {
        /* access modifiers changed from: private */
        public static int next;

        private SwigNext() {
        }
    }

    public static PKRPPPEntryStatus swigToEnum(int i10) {
        PKRPPPEntryStatus[] pKRPPPEntryStatusArr = (PKRPPPEntryStatus[]) PKRPPPEntryStatus.class.getEnumConstants();
        for (PKRPPPEntryStatus pKRPPPEntryStatus : pKRPPPEntryStatusArr) {
            if (pKRPPPEntryStatus.swigValue == i10) {
                return pKRPPPEntryStatus;
            }
        }
        return pKRPPPEntryStatusArr[0];
    }

    public final int swigValue() {
        return this.swigValue;
    }

    private PKRPPPEntryStatus(int i10) {
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }

    private PKRPPPEntryStatus(PKRPPPEntryStatus pKRPPPEntryStatus) {
        int i10 = pKRPPPEntryStatus.swigValue;
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }
}
