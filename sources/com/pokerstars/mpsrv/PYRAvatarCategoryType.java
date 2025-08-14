package com.pokerstars.mpsrv;

public enum PYRAvatarCategoryType {
    PYRAGT_None((String) 0),
    PYRAGT_Gallery((String) 1),
    PYRAGT_ApprovedCustom((String) 2);
    
    private final int swigValue;

    private static class SwigNext {
        /* access modifiers changed from: private */
        public static int next;

        private SwigNext() {
        }
    }

    public static PYRAvatarCategoryType swigToEnum(int i10) {
        PYRAvatarCategoryType[] pYRAvatarCategoryTypeArr = (PYRAvatarCategoryType[]) PYRAvatarCategoryType.class.getEnumConstants();
        for (PYRAvatarCategoryType pYRAvatarCategoryType : pYRAvatarCategoryTypeArr) {
            if (pYRAvatarCategoryType.swigValue == i10) {
                return pYRAvatarCategoryType;
            }
        }
        return pYRAvatarCategoryTypeArr[0];
    }

    public final int swigValue() {
        return this.swigValue;
    }

    private PYRAvatarCategoryType(int i10) {
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }

    private PYRAvatarCategoryType(PYRAvatarCategoryType pYRAvatarCategoryType) {
        int i10 = pYRAvatarCategoryType.swigValue;
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }
}
