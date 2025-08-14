package com.pokerstars.mppoker;

public enum PKRBettingButtonPosition {
    PKRBBP_Preflop_First((String) mppokerJNI.PKRBBP_Preflop_First_get()),
    PKRBBP_Preflop_Second((String) mppokerJNI.PKRBBP_Preflop_Second_get()),
    PKRBBP_Preflop_Third((String) mppokerJNI.PKRBBP_Preflop_Third_get()),
    PKRBBP_Preflop_Fourth((String) mppokerJNI.PKRBBP_Preflop_Fourth_get()),
    PKRBBP_Postflop_First((String) mppokerJNI.PKRBBP_Postflop_First_get()),
    PKRBBP_Postflop_Second((String) mppokerJNI.PKRBBP_Postflop_Second_get()),
    PKRBBP_Postflop_Third((String) mppokerJNI.PKRBBP_Postflop_Third_get()),
    PKRBBP_Postflop_Fourth((String) mppokerJNI.PKRBBP_Postflop_Fourth_get());
    
    private final int swigValue;

    private static class SwigNext {
        /* access modifiers changed from: private */
        public static int next;

        private SwigNext() {
        }
    }

    public static PKRBettingButtonPosition swigToEnum(int i10) {
        PKRBettingButtonPosition[] pKRBettingButtonPositionArr = (PKRBettingButtonPosition[]) PKRBettingButtonPosition.class.getEnumConstants();
        for (PKRBettingButtonPosition pKRBettingButtonPosition : pKRBettingButtonPositionArr) {
            if (pKRBettingButtonPosition.swigValue == i10) {
                return pKRBettingButtonPosition;
            }
        }
        return pKRBettingButtonPositionArr[0];
    }

    public final int swigValue() {
        return this.swigValue;
    }

    private PKRBettingButtonPosition(int i10) {
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }

    private PKRBettingButtonPosition(PKRBettingButtonPosition pKRBettingButtonPosition) {
        int i10 = pKRBettingButtonPosition.swigValue;
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }
}
