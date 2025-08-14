package com.pokerstars.mpsrv;

public enum PYRSwissURLType {
    PYRSUT_None((String) 0),
    PYRSUT_Login((String) 1),
    PYRSUT_WebCashier((String) 2),
    PYRSUT_QuickDeposit((String) 3),
    PYRSUT_SupportChat((String) 4),
    PYRSUT_SupportForm((String) 5),
    PYRSUT_Migration((String) 6),
    PYRSUT_Signup((String) 7),
    PYRSUT_CommPreferences((String) 8),
    PYRSUT_DepositLimits((String) 9),
    PYRSUT_PersonalDetails((String) 10),
    PYRSUT_SubmitDocuments((String) 11),
    PYRSUT_ResponsibleGaming((String) 12);
    
    private final int swigValue;

    private static class SwigNext {
        /* access modifiers changed from: private */
        public static int next;

        private SwigNext() {
        }
    }

    public static PYRSwissURLType swigToEnum(int i10) {
        PYRSwissURLType[] pYRSwissURLTypeArr = (PYRSwissURLType[]) PYRSwissURLType.class.getEnumConstants();
        for (PYRSwissURLType pYRSwissURLType : pYRSwissURLTypeArr) {
            if (pYRSwissURLType.swigValue == i10) {
                return pYRSwissURLType;
            }
        }
        return pYRSwissURLTypeArr[0];
    }

    public final int swigValue() {
        return this.swigValue;
    }

    private PYRSwissURLType(int i10) {
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }

    private PYRSwissURLType(PYRSwissURLType pYRSwissURLType) {
        int i10 = pYRSwissURLType.swigValue;
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }
}
