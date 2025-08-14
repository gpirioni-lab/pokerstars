package com.pokerstars.mpsrv;

public enum PYRWebClientDialogType {
    PYRW_Undefined((String) 0),
    PYRW_SetPokerPlayingTimeLimit((String) 1),
    PYRW_SelfExcluded((String) 2),
    PYRW_SelfExclusionExpired((String) 3);
    
    private final int swigValue;

    private static class SwigNext {
        /* access modifiers changed from: private */
        public static int next;

        private SwigNext() {
        }
    }

    public static PYRWebClientDialogType swigToEnum(int i10) {
        PYRWebClientDialogType[] pYRWebClientDialogTypeArr = (PYRWebClientDialogType[]) PYRWebClientDialogType.class.getEnumConstants();
        for (PYRWebClientDialogType pYRWebClientDialogType : pYRWebClientDialogTypeArr) {
            if (pYRWebClientDialogType.swigValue == i10) {
                return pYRWebClientDialogType;
            }
        }
        return pYRWebClientDialogTypeArr[0];
    }

    public final int swigValue() {
        return this.swigValue;
    }

    private PYRWebClientDialogType(int i10) {
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }

    private PYRWebClientDialogType(PYRWebClientDialogType pYRWebClientDialogType) {
        int i10 = pYRWebClientDialogType.swigValue;
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }
}
