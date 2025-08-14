package com.pokerstars.mpsrv;

public enum PYRLoginAction {
    PYRLA_None((String) 0),
    PYRLA_RequestPin((String) 1),
    PYRLA_RequestPinTemp((String) 2),
    PYRLA_RequestDateOfBirth((String) 3),
    PYRLA_InvalidDateOfBirth((String) 4),
    PYRLA_RequestRSA((String) 5),
    PYRLA_RequestRevalidation((String) 6),
    PYRLA_ForceCashout((String) 7),
    PYRLA_RequestExternalAuth((String) 8),
    PYRLA_SessionTransferRequired((String) 9),
    PYRLA_ShowAlertErrorMessage((String) 10),
    PYRLA_RequestStrongAuth((String) 11),
    PYRLA_LicenseMismatch((String) 12),
    PYRLA_BlockSelfExclusion((String) 13),
    PYRLA_MitId((String) 14),
    PYRLA_RequestPinTempSMS((String) 15);
    
    private final int swigValue;

    private static class SwigNext {
        /* access modifiers changed from: private */
        public static int next;

        private SwigNext() {
        }
    }

    public static PYRLoginAction swigToEnum(int i10) {
        PYRLoginAction[] pYRLoginActionArr = (PYRLoginAction[]) PYRLoginAction.class.getEnumConstants();
        for (PYRLoginAction pYRLoginAction : pYRLoginActionArr) {
            if (pYRLoginAction.swigValue == i10) {
                return pYRLoginAction;
            }
        }
        return pYRLoginActionArr[0];
    }

    public final int swigValue() {
        return this.swigValue;
    }

    private PYRLoginAction(int i10) {
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }

    private PYRLoginAction(PYRLoginAction pYRLoginAction) {
        int i10 = pYRLoginAction.swigValue;
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }
}
