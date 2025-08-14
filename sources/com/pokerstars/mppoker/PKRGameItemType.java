package com.pokerstars.mppoker;

public enum PKRGameItemType {
    PKRIT_Unknown((String) mppokerJNI.PKRIT_Unknown_get()),
    PKRIT_RingGame((String) mppokerJNI.PKRIT_RingGame_get()),
    PKRIT_SitAndGo((String) mppokerJNI.PKRIT_SitAndGo_get()),
    PKRIT_Tournament((String) mppokerJNI.PKRIT_Tournament_get()),
    PKRIT_SpinAndGo((String) mppokerJNI.PKRIT_SpinAndGo_get()),
    PKRIT_Table((String) mppokerJNI.PKRIT_Table_get()),
    PKRIT_ProgressivePlus((String) mppokerJNI.PKRIT_ProgressivePlus_get());
    
    private final int swigValue;

    private static class SwigNext {
        /* access modifiers changed from: private */
        public static int next;

        private SwigNext() {
        }
    }

    public static PKRGameItemType swigToEnum(int i10) {
        PKRGameItemType[] pKRGameItemTypeArr = (PKRGameItemType[]) PKRGameItemType.class.getEnumConstants();
        for (PKRGameItemType pKRGameItemType : pKRGameItemTypeArr) {
            if (pKRGameItemType.swigValue == i10) {
                return pKRGameItemType;
            }
        }
        return pKRGameItemTypeArr[0];
    }

    public final int swigValue() {
        return this.swigValue;
    }

    private PKRGameItemType(int i10) {
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }

    private PKRGameItemType(PKRGameItemType pKRGameItemType) {
        int i10 = pKRGameItemType.swigValue;
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }
}
