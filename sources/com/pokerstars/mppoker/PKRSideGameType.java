package com.pokerstars.mppoker;

public enum PKRSideGameType {
    PKRSG_None((String) mppokerJNI.PKRSG_None_get()),
    PKRSG_CardMatch((String) mppokerJNI.PKRSG_CardMatch_get()),
    PKRSG_SuitRace((String) mppokerJNI.PKRSG_SuitRace_get()),
    PKRSG_PokerSideBet((String) mppokerJNI.PKRSG_PokerSideBet_get()),
    PKRSG_PokerExternalContent((String) mppokerJNI.PKRSG_PokerExternalContent_get());
    
    private final int swigValue;

    private static class SwigNext {
        /* access modifiers changed from: private */
        public static int next;

        private SwigNext() {
        }
    }

    public static PKRSideGameType swigToEnum(int i10) {
        PKRSideGameType[] pKRSideGameTypeArr = (PKRSideGameType[]) PKRSideGameType.class.getEnumConstants();
        for (PKRSideGameType pKRSideGameType : pKRSideGameTypeArr) {
            if (pKRSideGameType.swigValue == i10) {
                return pKRSideGameType;
            }
        }
        return pKRSideGameTypeArr[0];
    }

    public final int swigValue() {
        return this.swigValue;
    }

    private PKRSideGameType(int i10) {
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }

    private PKRSideGameType(PKRSideGameType pKRSideGameType) {
        int i10 = pKRSideGameType.swigValue;
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }
}
