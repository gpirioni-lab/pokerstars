package com.pokerstars.mpsrv;

public enum PYRRegulatorAccValEventType {
    PYRRAV_Unknown((String) -1),
    PYRRAV_None((String) 0),
    PYRRAV_WaitDocs((String) 1),
    PYRRAV_WaitBA((String) 2),
    PYRRAV_SuspendedByDocs((String) 3),
    PYRRAV_SuspendedByBA((String) 4),
    PYRRAV_ClosedByDocs((String) 5),
    PYRRAV_WaitAvc((String) 6),
    PYRRAV_SuspendedByAvc((String) 7),
    PYRRAV_ClosedByAvc((String) 8),
    PYRRAV_DocsMismatch((String) 9),
    PYRRAV_DocsMismatchCorrected((String) 10),
    PYRRAV_WaitAnnAtt((String) 11),
    PYRRAV_SuspendedByAnnAtt((String) 12);
    
    private final int swigValue;

    private static class SwigNext {
        /* access modifiers changed from: private */
        public static int next;

        private SwigNext() {
        }
    }

    public static PYRRegulatorAccValEventType swigToEnum(int i10) {
        PYRRegulatorAccValEventType[] pYRRegulatorAccValEventTypeArr = (PYRRegulatorAccValEventType[]) PYRRegulatorAccValEventType.class.getEnumConstants();
        for (PYRRegulatorAccValEventType pYRRegulatorAccValEventType : pYRRegulatorAccValEventTypeArr) {
            if (pYRRegulatorAccValEventType.swigValue == i10) {
                return pYRRegulatorAccValEventType;
            }
        }
        return pYRRegulatorAccValEventTypeArr[0];
    }

    public final int swigValue() {
        return this.swigValue;
    }

    private PYRRegulatorAccValEventType(int i10) {
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }

    private PYRRegulatorAccValEventType(PYRRegulatorAccValEventType pYRRegulatorAccValEventType) {
        int i10 = pYRRegulatorAccValEventType.swigValue;
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }
}
