package com.pokerstars.mppoker;

public enum PKRTableBuyInType {
    PKRTBT_Unknown((String) mppokerJNI.PKRTBT_Unknown_get()),
    PKRTBT_TableType((String) mppokerJNI.PKRTBT_TableType_get()),
    PKRTBT_SeatFinder((String) mppokerJNI.PKRTBT_SeatFinder_get()),
    PKRTBT_Zoom((String) mppokerJNI.PKRTBT_Zoom_get()),
    PKRTBT_SNG_Regen((String) mppokerJNI.PKRTBT_SNG_Regen_get()),
    PKRTBT_SAG((String) mppokerJNI.PKRTBT_SAG_get()),
    PKRTBT_CashTable((String) mppokerJNI.PKRTBT_CashTable_get()),
    PKRTBT_ZoomTable((String) mppokerJNI.PKRTBT_ZoomTable_get()),
    PKRTBT_PPPEntry((String) mppokerJNI.PKRTBT_PPPEntry_get()),
    PKRTBT_HomeGameTable((String) mppokerJNI.PKRTBT_HomeGameTable_get()),
    PKRTBT_HomeGameTourn((String) mppokerJNI.PKRTBT_HomeGameTourn_get());
    
    private final int swigValue;

    private static class SwigNext {
        /* access modifiers changed from: private */
        public static int next;

        private SwigNext() {
        }
    }

    public static PKRTableBuyInType swigToEnum(int i10) {
        PKRTableBuyInType[] pKRTableBuyInTypeArr = (PKRTableBuyInType[]) PKRTableBuyInType.class.getEnumConstants();
        for (PKRTableBuyInType pKRTableBuyInType : pKRTableBuyInTypeArr) {
            if (pKRTableBuyInType.swigValue == i10) {
                return pKRTableBuyInType;
            }
        }
        return pKRTableBuyInTypeArr[0];
    }

    public final int swigValue() {
        return this.swigValue;
    }

    private PKRTableBuyInType(int i10) {
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }

    private PKRTableBuyInType(PKRTableBuyInType pKRTableBuyInType) {
        int i10 = pKRTableBuyInType.swigValue;
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }
}
