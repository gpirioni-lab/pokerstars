package com.pokerstars.mpsrv;

public enum PYRPinAction {
    PYRPA_Disable((String) 0),
    PYRPA_Enable((String) 1);
    
    private final int swigValue;

    private static class SwigNext {
        /* access modifiers changed from: private */
        public static int next;

        private SwigNext() {
        }
    }

    public static PYRPinAction swigToEnum(int i10) {
        PYRPinAction[] pYRPinActionArr = (PYRPinAction[]) PYRPinAction.class.getEnumConstants();
        for (PYRPinAction pYRPinAction : pYRPinActionArr) {
            if (pYRPinAction.swigValue == i10) {
                return pYRPinAction;
            }
        }
        return pYRPinActionArr[0];
    }

    public final int swigValue() {
        return this.swigValue;
    }

    private PYRPinAction(int i10) {
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }

    private PYRPinAction(PYRPinAction pYRPinAction) {
        int i10 = pYRPinAction.swigValue;
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }
}
