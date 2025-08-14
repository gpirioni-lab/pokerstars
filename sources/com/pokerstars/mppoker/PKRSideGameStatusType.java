package com.pokerstars.mppoker;

public enum PKRSideGameStatusType {
    PKRSGS_Regular((String) mppokerJNI.PKRSGS_Regular_get()),
    PKRSGS_Start((String) mppokerJNI.PKRSGS_Start_get()),
    PKRSGS_Loss((String) mppokerJNI.PKRSGS_Loss_get()),
    PKRSGS_Highlighted((String) mppokerJNI.PKRSGS_Highlighted_get());
    
    private final int swigValue;

    private static class SwigNext {
        /* access modifiers changed from: private */
        public static int next;

        private SwigNext() {
        }
    }

    public static PKRSideGameStatusType swigToEnum(int i10) {
        PKRSideGameStatusType[] pKRSideGameStatusTypeArr = (PKRSideGameStatusType[]) PKRSideGameStatusType.class.getEnumConstants();
        for (PKRSideGameStatusType pKRSideGameStatusType : pKRSideGameStatusTypeArr) {
            if (pKRSideGameStatusType.swigValue == i10) {
                return pKRSideGameStatusType;
            }
        }
        return pKRSideGameStatusTypeArr[0];
    }

    public final int swigValue() {
        return this.swigValue;
    }

    private PKRSideGameStatusType(int i10) {
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }

    private PKRSideGameStatusType(PKRSideGameStatusType pKRSideGameStatusType) {
        int i10 = pKRSideGameStatusType.swigValue;
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }
}
