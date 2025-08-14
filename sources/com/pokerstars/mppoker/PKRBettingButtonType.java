package com.pokerstars.mppoker;

public enum PKRBettingButtonType {
    PKRBBT_Min((String) mppokerJNI.PKRBBT_Min_get()),
    PKRBBT_Max((String) mppokerJNI.PKRBBT_Max_get()),
    PKRBBT_Pot((String) mppokerJNI.PKRBBT_Pot_get()),
    PKRBBT_NumberOfBigBlinds((String) mppokerJNI.PKRBBT_NumberOfBigBlinds_get()),
    PKRBBT_PercentageOfPot((String) mppokerJNI.PKRBBT_PercentageOfPot_get());
    
    private final int swigValue;

    private static class SwigNext {
        /* access modifiers changed from: private */
        public static int next;

        private SwigNext() {
        }
    }

    public static PKRBettingButtonType swigToEnum(int i10) {
        PKRBettingButtonType[] pKRBettingButtonTypeArr = (PKRBettingButtonType[]) PKRBettingButtonType.class.getEnumConstants();
        for (PKRBettingButtonType pKRBettingButtonType : pKRBettingButtonTypeArr) {
            if (pKRBettingButtonType.swigValue == i10) {
                return pKRBettingButtonType;
            }
        }
        return pKRBettingButtonTypeArr[0];
    }

    public final int swigValue() {
        return this.swigValue;
    }

    private PKRBettingButtonType(int i10) {
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }

    private PKRBettingButtonType(PKRBettingButtonType pKRBettingButtonType) {
        int i10 = pKRBettingButtonType.swigValue;
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }
}
