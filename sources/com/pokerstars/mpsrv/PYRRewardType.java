package com.pokerstars.mpsrv;

public enum PYRRewardType {
    PYRRT_Unknown((String) 0),
    PYRRT_Stars((String) 2);
    
    private final int swigValue;

    private static class SwigNext {
        /* access modifiers changed from: private */
        public static int next;

        private SwigNext() {
        }
    }

    public static PYRRewardType swigToEnum(int i10) {
        PYRRewardType[] pYRRewardTypeArr = (PYRRewardType[]) PYRRewardType.class.getEnumConstants();
        for (PYRRewardType pYRRewardType : pYRRewardTypeArr) {
            if (pYRRewardType.swigValue == i10) {
                return pYRRewardType;
            }
        }
        return pYRRewardTypeArr[0];
    }

    public final int swigValue() {
        return this.swigValue;
    }

    private PYRRewardType(int i10) {
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }

    private PYRRewardType(PYRRewardType pYRRewardType) {
        int i10 = pYRRewardType.swigValue;
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }
}
