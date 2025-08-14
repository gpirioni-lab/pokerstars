package com.pokerstars.mppoker;

public enum PKRCardState {
    PKRCS_Normal((String) mppokerJNI.PKRCS_Normal_get()),
    PKRCS_Discardable((String) mppokerJNI.PKRCS_Discardable_get()),
    PKRCS_Selectable((String) mppokerJNI.PKRCS_Selectable_get()),
    PKRCS_Folded((String) mppokerJNI.PKRCS_Folded_get()),
    PKRCS_FoldedButShown((String) mppokerJNI.PKRCS_FoldedButShown_get()),
    PKRCS_CashedOut((String) mppokerJNI.PKRCS_CashedOut_get());
    
    private final int swigValue;

    private static class SwigNext {
        /* access modifiers changed from: private */
        public static int next;

        private SwigNext() {
        }
    }

    public static PKRCardState swigToEnum(int i10) {
        PKRCardState[] pKRCardStateArr = (PKRCardState[]) PKRCardState.class.getEnumConstants();
        for (PKRCardState pKRCardState : pKRCardStateArr) {
            if (pKRCardState.swigValue == i10) {
                return pKRCardState;
            }
        }
        return pKRCardStateArr[0];
    }

    public final int swigValue() {
        return this.swigValue;
    }

    private PKRCardState(int i10) {
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }

    private PKRCardState(PKRCardState pKRCardState) {
        int i10 = pKRCardState.swigValue;
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }
}
