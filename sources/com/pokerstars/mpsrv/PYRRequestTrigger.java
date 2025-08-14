package com.pokerstars.mpsrv;

public enum PYRRequestTrigger {
    PYRRTR_Undefined((String) -1),
    PYRRTR_Explicit((String) 0),
    PYRRTR_OnLogin((String) 1),
    PYRRTR_OnLogout((String) 2);
    
    private final int swigValue;

    private static class SwigNext {
        /* access modifiers changed from: private */
        public static int next;

        private SwigNext() {
        }
    }

    public static PYRRequestTrigger swigToEnum(int i10) {
        PYRRequestTrigger[] pYRRequestTriggerArr = (PYRRequestTrigger[]) PYRRequestTrigger.class.getEnumConstants();
        for (PYRRequestTrigger pYRRequestTrigger : pYRRequestTriggerArr) {
            if (pYRRequestTrigger.swigValue == i10) {
                return pYRRequestTrigger;
            }
        }
        return pYRRequestTriggerArr[0];
    }

    public final int swigValue() {
        return this.swigValue;
    }

    private PYRRequestTrigger(int i10) {
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }

    private PYRRequestTrigger(PYRRequestTrigger pYRRequestTrigger) {
        int i10 = pYRRequestTrigger.swigValue;
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }
}
