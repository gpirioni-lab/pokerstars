package com.pokerstars.mppoker;

public enum PKRCardSuit {
    PKRC_Unknown((String) mppokerJNI.PKRC_Unknown_get()),
    PKRC_Spades((String) mppokerJNI.PKRC_Spades_get()),
    PKRC_Hearts((String) mppokerJNI.PKRC_Hearts_get()),
    PKRC_Diamonds((String) mppokerJNI.PKRC_Diamonds_get()),
    PKRC_Clubs((String) mppokerJNI.PKRC_Clubs_get());
    
    private final int swigValue;

    private static class SwigNext {
        /* access modifiers changed from: private */
        public static int next;

        private SwigNext() {
        }
    }

    public static PKRCardSuit swigToEnum(int i10) {
        PKRCardSuit[] pKRCardSuitArr = (PKRCardSuit[]) PKRCardSuit.class.getEnumConstants();
        for (PKRCardSuit pKRCardSuit : pKRCardSuitArr) {
            if (pKRCardSuit.swigValue == i10) {
                return pKRCardSuit;
            }
        }
        return pKRCardSuitArr[0];
    }

    public final int swigValue() {
        return this.swigValue;
    }

    private PKRCardSuit(int i10) {
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }

    private PKRCardSuit(PKRCardSuit pKRCardSuit) {
        int i10 = pKRCardSuit.swigValue;
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }
}
