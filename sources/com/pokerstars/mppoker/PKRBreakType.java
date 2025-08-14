package com.pokerstars.mppoker;

public enum PKRBreakType {
    PKRBT_Unknown((String) mppokerJNI.PKRBT_Unknown_get()),
    PKRBT_EveryHour((String) mppokerJNI.PKRBT_EveryHour_get()),
    PKRBT_EveryEvenHour((String) mppokerJNI.PKRBT_EveryEvenHour_get()),
    PKRBT_EveryOddHour((String) mppokerJNI.PKRBT_EveryOddHour_get());
    
    private final int swigValue;

    private static class SwigNext {
        /* access modifiers changed from: private */
        public static int next;

        private SwigNext() {
        }
    }

    public static PKRBreakType swigToEnum(int i10) {
        PKRBreakType[] pKRBreakTypeArr = (PKRBreakType[]) PKRBreakType.class.getEnumConstants();
        for (PKRBreakType pKRBreakType : pKRBreakTypeArr) {
            if (pKRBreakType.swigValue == i10) {
                return pKRBreakType;
            }
        }
        return pKRBreakTypeArr[0];
    }

    public final int swigValue() {
        return this.swigValue;
    }

    private PKRBreakType(int i10) {
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }

    private PKRBreakType(PKRBreakType pKRBreakType) {
        int i10 = pKRBreakType.swigValue;
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }
}
