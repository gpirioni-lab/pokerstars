package com.pokerstars.mpsrv;

public enum PYRNetDepositLimitUserChoice {
    PYRNDLC_Undefined((String) 0),
    PYRNDLC_Dismiss((String) 1),
    PYRNDLC_Keep((String) 2),
    PYRNDLC_Remove((String) 3);
    
    private final int swigValue;

    private static class SwigNext {
        /* access modifiers changed from: private */
        public static int next;

        private SwigNext() {
        }
    }

    public static PYRNetDepositLimitUserChoice swigToEnum(int i10) {
        PYRNetDepositLimitUserChoice[] pYRNetDepositLimitUserChoiceArr = (PYRNetDepositLimitUserChoice[]) PYRNetDepositLimitUserChoice.class.getEnumConstants();
        for (PYRNetDepositLimitUserChoice pYRNetDepositLimitUserChoice : pYRNetDepositLimitUserChoiceArr) {
            if (pYRNetDepositLimitUserChoice.swigValue == i10) {
                return pYRNetDepositLimitUserChoice;
            }
        }
        return pYRNetDepositLimitUserChoiceArr[0];
    }

    public final int swigValue() {
        return this.swigValue;
    }

    private PYRNetDepositLimitUserChoice(int i10) {
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }

    private PYRNetDepositLimitUserChoice(PYRNetDepositLimitUserChoice pYRNetDepositLimitUserChoice) {
        int i10 = pYRNetDepositLimitUserChoice.swigValue;
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }
}
