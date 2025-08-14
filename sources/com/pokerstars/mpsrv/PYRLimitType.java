package com.pokerstars.mpsrv;

public enum PYRLimitType {
    PYRLT_Undefined((String) -1),
    PYRLT_DailyDepositLimit((String) 0),
    PYRLT_WeeklyDepositLimit((String) 1),
    PYRLT_MonthlyDepositLimit((String) 2),
    PYRLT_DailyLoginLimit((String) 3),
    PYRLT_WeeklyLoginLimit((String) 4),
    PYRLT_MonthlyLoginLimit((String) 5),
    PYRLT_AutoWithdrawalLimit((String) 6),
    PYRLT_DailyNetDepositLimit((String) 7),
    PYRLT_MonthlyNetDepositLimit((String) 8),
    PYRLT_SportAccumulatedLimit((String) 9),
    PYRLT_PokerTimeLimit((String) 10),
    PYRLT_PokerAccumulatedBuyIn((String) 11);
    
    private final int swigValue;

    private static class SwigNext {
        /* access modifiers changed from: private */
        public static int next;

        private SwigNext() {
        }
    }

    public static PYRLimitType swigToEnum(int i10) {
        PYRLimitType[] pYRLimitTypeArr = (PYRLimitType[]) PYRLimitType.class.getEnumConstants();
        for (PYRLimitType pYRLimitType : pYRLimitTypeArr) {
            if (pYRLimitType.swigValue == i10) {
                return pYRLimitType;
            }
        }
        return pYRLimitTypeArr[0];
    }

    public final int swigValue() {
        return this.swigValue;
    }

    private PYRLimitType(int i10) {
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }

    private PYRLimitType(PYRLimitType pYRLimitType) {
        int i10 = pYRLimitType.swigValue;
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }
}
