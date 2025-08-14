package com.pokerstars.mppoker;

public enum PKRMessageActionType {
    PKRMA_ForceClose((String) mppokerJNI.PKRMA_ForceClose_get()),
    PKRMA_ReEntry((String) mppokerJNI.PKRMA_ReEntry_get()),
    PKRMA_Register((String) mppokerJNI.PKRMA_Register_get()),
    PKRMA_Dismiss((String) mppokerJNI.PKRMA_Dismiss_get()),
    PKRMA_OpenTournamentLobby((String) mppokerJNI.PKRMA_OpenTournamentLobby_get());
    
    private final int swigValue;

    private static class SwigNext {
        /* access modifiers changed from: private */
        public static int next;

        private SwigNext() {
        }
    }

    public static PKRMessageActionType swigToEnum(int i10) {
        PKRMessageActionType[] pKRMessageActionTypeArr = (PKRMessageActionType[]) PKRMessageActionType.class.getEnumConstants();
        for (PKRMessageActionType pKRMessageActionType : pKRMessageActionTypeArr) {
            if (pKRMessageActionType.swigValue == i10) {
                return pKRMessageActionType;
            }
        }
        return pKRMessageActionTypeArr[0];
    }

    public final int swigValue() {
        return this.swigValue;
    }

    private PKRMessageActionType(int i10) {
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }

    private PKRMessageActionType(PKRMessageActionType pKRMessageActionType) {
        int i10 = pKRMessageActionType.swigValue;
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }
}
