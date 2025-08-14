package com.pokerstars.mppoker;

public enum PKRGameCategoryType {
    PKRGC_Cash((String) mppokerJNI.PKRGC_Cash_get()),
    PKRGC_MTT((String) mppokerJNI.PKRGC_MTT_get()),
    PKRGC_SNG((String) mppokerJNI.PKRGC_SNG_get()),
    PKRGC_SAG((String) mppokerJNI.PKRGC_SAG_get()),
    PKRGC_Zoom((String) mppokerJNI.PKRGC_Zoom_get()),
    PKRGC_SFN((String) mppokerJNI.PKRGC_SFN_get()),
    PKRGC_Table((String) mppokerJNI.PKRGC_Table_get()),
    PKRGC_PPP((String) mppokerJNI.PKRGC_PPP_get());
    
    private final int swigValue;

    private static class SwigNext {
        /* access modifiers changed from: private */
        public static int next;

        private SwigNext() {
        }
    }

    public static PKRGameCategoryType swigToEnum(int i10) {
        PKRGameCategoryType[] pKRGameCategoryTypeArr = (PKRGameCategoryType[]) PKRGameCategoryType.class.getEnumConstants();
        for (PKRGameCategoryType pKRGameCategoryType : pKRGameCategoryTypeArr) {
            if (pKRGameCategoryType.swigValue == i10) {
                return pKRGameCategoryType;
            }
        }
        return pKRGameCategoryTypeArr[0];
    }

    public final int swigValue() {
        return this.swigValue;
    }

    private PKRGameCategoryType(int i10) {
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }

    private PKRGameCategoryType(PKRGameCategoryType pKRGameCategoryType) {
        int i10 = pKRGameCategoryType.swigValue;
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }
}
