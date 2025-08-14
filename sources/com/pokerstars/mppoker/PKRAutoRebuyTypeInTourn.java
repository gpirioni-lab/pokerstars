package com.pokerstars.mppoker;

public enum PKRAutoRebuyTypeInTourn {
    PKRARIT_Whenever((String) mppokerJNI.PKRARIT_Whenever_get()),
    PKRARIT_Single((String) mppokerJNI.PKRARIT_Single_get()),
    PKRARIT_Double((String) mppokerJNI.PKRARIT_Double_get());
    
    private final int swigValue;

    private static class SwigNext {
        /* access modifiers changed from: private */
        public static int next;

        private SwigNext() {
        }
    }

    public static PKRAutoRebuyTypeInTourn swigToEnum(int i10) {
        PKRAutoRebuyTypeInTourn[] pKRAutoRebuyTypeInTournArr = (PKRAutoRebuyTypeInTourn[]) PKRAutoRebuyTypeInTourn.class.getEnumConstants();
        for (PKRAutoRebuyTypeInTourn pKRAutoRebuyTypeInTourn : pKRAutoRebuyTypeInTournArr) {
            if (pKRAutoRebuyTypeInTourn.swigValue == i10) {
                return pKRAutoRebuyTypeInTourn;
            }
        }
        return pKRAutoRebuyTypeInTournArr[0];
    }

    public final int swigValue() {
        return this.swigValue;
    }

    private PKRAutoRebuyTypeInTourn(int i10) {
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }

    private PKRAutoRebuyTypeInTourn(PKRAutoRebuyTypeInTourn pKRAutoRebuyTypeInTourn) {
        int i10 = pKRAutoRebuyTypeInTourn.swigValue;
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }
}
