package com.pokerstars.mppoker;

public enum PKRGameCategoryMask {
    PKRGCM_All((String) mppokerJNI.PKRGCM_All_get()),
    PKRGCM_Cash((String) mppokerJNI.PKRGCM_Cash_get()),
    PKRGCM_SNG((String) mppokerJNI.PKRGCM_SNG_get()),
    PKRGCM_MTT((String) mppokerJNI.PKRGCM_MTT_get()),
    PKRGCM_Other((String) mppokerJNI.PKRGCM_Other_get());
    
    private final int swigValue;

    private static class SwigNext {
        /* access modifiers changed from: private */
        public static int next;

        private SwigNext() {
        }
    }

    public static PKRGameCategoryMask swigToEnum(int i10) {
        PKRGameCategoryMask[] pKRGameCategoryMaskArr = (PKRGameCategoryMask[]) PKRGameCategoryMask.class.getEnumConstants();
        for (PKRGameCategoryMask pKRGameCategoryMask : pKRGameCategoryMaskArr) {
            if (pKRGameCategoryMask.swigValue == i10) {
                return pKRGameCategoryMask;
            }
        }
        return pKRGameCategoryMaskArr[0];
    }

    public final int swigValue() {
        return this.swigValue;
    }

    private PKRGameCategoryMask(int i10) {
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }

    private PKRGameCategoryMask(PKRGameCategoryMask pKRGameCategoryMask) {
        int i10 = pKRGameCategoryMask.swigValue;
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }
}
