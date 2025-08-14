package com.pokerstars.mpsrv;

public enum PYRDepositLimitError {
    PYRDLE_InvalidInputCurrency((String) -1);
    
    private final int swigValue;

    private static class SwigNext {
        /* access modifiers changed from: private */
        public static int next;

        private SwigNext() {
        }
    }

    public static PYRDepositLimitError swigToEnum(int i10) {
        PYRDepositLimitError[] pYRDepositLimitErrorArr = (PYRDepositLimitError[]) PYRDepositLimitError.class.getEnumConstants();
        for (PYRDepositLimitError pYRDepositLimitError : pYRDepositLimitErrorArr) {
            if (pYRDepositLimitError.swigValue == i10) {
                return pYRDepositLimitError;
            }
        }
        return pYRDepositLimitErrorArr[0];
    }

    public final int swigValue() {
        return this.swigValue;
    }

    private PYRDepositLimitError(int i10) {
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }

    private PYRDepositLimitError(PYRDepositLimitError pYRDepositLimitError) {
        int i10 = pYRDepositLimitError.swigValue;
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }
}
