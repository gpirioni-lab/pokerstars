package com.pokerstars.mpsrv;

public enum PYRAccountValidationEventType {
    PYRAVE_None((String) 0),
    PYRAVE_WaitDocs((String) 1),
    PYRAVE_WaitBA((String) 2),
    PYRAVE_SuspendedByDocs((String) 3),
    PYRAVE_SuspendedByBA((String) 4),
    PYRAVE_ClosedByDocs((String) 5),
    PYRAVE_WaitAvc((String) 6),
    PYRAVE_SuspendedByAvc((String) 7),
    PYRAVE_ClosedByAvc((String) 8),
    PYRAVE_DocsMismatch((String) 9),
    PYRAVE_DocsMismatchCorrected((String) 10);
    
    private final int swigValue;

    private static class SwigNext {
        /* access modifiers changed from: private */
        public static int next;

        private SwigNext() {
        }
    }

    public static PYRAccountValidationEventType swigToEnum(int i10) {
        PYRAccountValidationEventType[] pYRAccountValidationEventTypeArr = (PYRAccountValidationEventType[]) PYRAccountValidationEventType.class.getEnumConstants();
        for (PYRAccountValidationEventType pYRAccountValidationEventType : pYRAccountValidationEventTypeArr) {
            if (pYRAccountValidationEventType.swigValue == i10) {
                return pYRAccountValidationEventType;
            }
        }
        return pYRAccountValidationEventTypeArr[0];
    }

    public final int swigValue() {
        return this.swigValue;
    }

    private PYRAccountValidationEventType(int i10) {
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }

    private PYRAccountValidationEventType(PYRAccountValidationEventType pYRAccountValidationEventType) {
        int i10 = pYRAccountValidationEventType.swigValue;
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }
}
