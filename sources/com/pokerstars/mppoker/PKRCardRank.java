package com.pokerstars.mppoker;

public enum PKRCardRank {
    PKRR_Unknown((String) mppokerJNI.PKRR_Unknown_get()),
    PKRR_2((String) mppokerJNI.PKRR_2_get()),
    PKRR_3((String) mppokerJNI.PKRR_3_get()),
    PKRR_4((String) mppokerJNI.PKRR_4_get()),
    PKRR_5((String) mppokerJNI.PKRR_5_get()),
    PKRR_6((String) mppokerJNI.PKRR_6_get()),
    PKRR_7((String) mppokerJNI.PKRR_7_get()),
    PKRR_8((String) mppokerJNI.PKRR_8_get()),
    PKRR_9((String) mppokerJNI.PKRR_9_get()),
    PKRR_T((String) mppokerJNI.PKRR_T_get()),
    PKRR_J((String) mppokerJNI.PKRR_J_get()),
    PKRR_Q((String) mppokerJNI.PKRR_Q_get()),
    PKRR_K((String) mppokerJNI.PKRR_K_get()),
    PKRR_A((String) mppokerJNI.PKRR_A_get());
    
    private final int swigValue;

    private static class SwigNext {
        /* access modifiers changed from: private */
        public static int next;

        private SwigNext() {
        }
    }

    public static PKRCardRank swigToEnum(int i10) {
        PKRCardRank[] pKRCardRankArr = (PKRCardRank[]) PKRCardRank.class.getEnumConstants();
        for (PKRCardRank pKRCardRank : pKRCardRankArr) {
            if (pKRCardRank.swigValue == i10) {
                return pKRCardRank;
            }
        }
        return pKRCardRankArr[0];
    }

    public final int swigValue() {
        return this.swigValue;
    }

    private PKRCardRank(int i10) {
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }

    private PKRCardRank(PKRCardRank pKRCardRank) {
        int i10 = pKRCardRank.swigValue;
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }
}
