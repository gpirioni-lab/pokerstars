package com.pokerstars.mpsrv;

public enum PYRPlayMoneyRefillStatus {
    PYRR_Undefined((String) -1),
    PYRR_Succeeded((String) 1),
    PYRR_AllowenceExceeded((String) 2),
    PYRR_GreaterThanTarget((String) 3);
    
    private final int swigValue;

    private static class SwigNext {
        /* access modifiers changed from: private */
        public static int next;

        private SwigNext() {
        }
    }

    public static PYRPlayMoneyRefillStatus swigToEnum(int i10) {
        PYRPlayMoneyRefillStatus[] pYRPlayMoneyRefillStatusArr = (PYRPlayMoneyRefillStatus[]) PYRPlayMoneyRefillStatus.class.getEnumConstants();
        for (PYRPlayMoneyRefillStatus pYRPlayMoneyRefillStatus : pYRPlayMoneyRefillStatusArr) {
            if (pYRPlayMoneyRefillStatus.swigValue == i10) {
                return pYRPlayMoneyRefillStatus;
            }
        }
        return pYRPlayMoneyRefillStatusArr[0];
    }

    public final int swigValue() {
        return this.swigValue;
    }

    private PYRPlayMoneyRefillStatus(int i10) {
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }

    private PYRPlayMoneyRefillStatus(PYRPlayMoneyRefillStatus pYRPlayMoneyRefillStatus) {
        int i10 = pYRPlayMoneyRefillStatus.swigValue;
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }
}
