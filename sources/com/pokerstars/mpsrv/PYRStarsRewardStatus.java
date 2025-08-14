package com.pokerstars.mpsrv;

public enum PYRStarsRewardStatus {
    PYRRS_Unknown((String) 0),
    PYRRS_NotOptedIn((String) 1),
    PYRRS_OptedIn((String) 2),
    PYRRS_Excluded((String) 3);
    
    private final int swigValue;

    private static class SwigNext {
        /* access modifiers changed from: private */
        public static int next;

        private SwigNext() {
        }
    }

    public static PYRStarsRewardStatus swigToEnum(int i10) {
        PYRStarsRewardStatus[] pYRStarsRewardStatusArr = (PYRStarsRewardStatus[]) PYRStarsRewardStatus.class.getEnumConstants();
        for (PYRStarsRewardStatus pYRStarsRewardStatus : pYRStarsRewardStatusArr) {
            if (pYRStarsRewardStatus.swigValue == i10) {
                return pYRStarsRewardStatus;
            }
        }
        return pYRStarsRewardStatusArr[0];
    }

    public final int swigValue() {
        return this.swigValue;
    }

    private PYRStarsRewardStatus(int i10) {
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }

    private PYRStarsRewardStatus(PYRStarsRewardStatus pYRStarsRewardStatus) {
        int i10 = pYRStarsRewardStatus.swigValue;
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }
}
