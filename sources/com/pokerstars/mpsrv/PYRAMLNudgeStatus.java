package com.pokerstars.mpsrv;

public enum PYRAMLNudgeStatus {
    PYRA_Hidden((String) 0),
    PYRA_VisibleThresholdReached((String) 1),
    PYRA_VisibleSuspended((String) 2);
    
    private final int swigValue;

    private static class SwigNext {
        /* access modifiers changed from: private */
        public static int next;

        private SwigNext() {
        }
    }

    public static PYRAMLNudgeStatus swigToEnum(int i10) {
        PYRAMLNudgeStatus[] pYRAMLNudgeStatusArr = (PYRAMLNudgeStatus[]) PYRAMLNudgeStatus.class.getEnumConstants();
        for (PYRAMLNudgeStatus pYRAMLNudgeStatus : pYRAMLNudgeStatusArr) {
            if (pYRAMLNudgeStatus.swigValue == i10) {
                return pYRAMLNudgeStatus;
            }
        }
        return pYRAMLNudgeStatusArr[0];
    }

    public final int swigValue() {
        return this.swigValue;
    }

    private PYRAMLNudgeStatus(int i10) {
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }

    private PYRAMLNudgeStatus(PYRAMLNudgeStatus pYRAMLNudgeStatus) {
        int i10 = pYRAMLNudgeStatus.swigValue;
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }
}
