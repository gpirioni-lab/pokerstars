package com.pokerstars.mpsrv;

public enum PYRMiniGameType {
    PYRMT_None((String) 0),
    PYRMT_TheDeal((String) 1),
    PYRMT_SingleReel((String) 2),
    PYRMT_PickAnObject((String) 3),
    PYRMT_BonusWheel((String) 4),
    PYRMT_FixedPrize((String) 5),
    PYRMT_MatchDayMillions((String) 6),
    PYRMT_TheDeal2((String) 7);
    
    private final int swigValue;

    private static class SwigNext {
        /* access modifiers changed from: private */
        public static int next;

        private SwigNext() {
        }
    }

    public static PYRMiniGameType swigToEnum(int i10) {
        PYRMiniGameType[] pYRMiniGameTypeArr = (PYRMiniGameType[]) PYRMiniGameType.class.getEnumConstants();
        for (PYRMiniGameType pYRMiniGameType : pYRMiniGameTypeArr) {
            if (pYRMiniGameType.swigValue == i10) {
                return pYRMiniGameType;
            }
        }
        return pYRMiniGameTypeArr[0];
    }

    public final int swigValue() {
        return this.swigValue;
    }

    private PYRMiniGameType(int i10) {
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }

    private PYRMiniGameType(PYRMiniGameType pYRMiniGameType) {
        int i10 = pYRMiniGameType.swigValue;
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }
}
