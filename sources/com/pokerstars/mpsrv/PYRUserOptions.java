package com.pokerstars.mpsrv;

public enum PYRUserOptions {
    PYROPT_Obsolete1((String) 1),
    PYROPT_Obsolete2((String) 2),
    PYROPT_EnableEnterMarketingCode((String) 4),
    PYROPT_SecurityQuestionsEnabled((String) 8),
    PYROPT_SecurityQuestionsTooManyWrongGuesses((String) 16),
    PYROPT_FastDepositEnabled((String) 32),
    PYROPT_CasinoEnabled((String) 64),
    PYROPT_BgNewRmfEnabled((String) 128),
    PYROPT_CashinBlocked((String) 256),
    PYROPT_BalanceBelowThreshold((String) 512);
    
    private final int swigValue;

    private static class SwigNext {
        /* access modifiers changed from: private */
        public static int next;

        private SwigNext() {
        }
    }

    public static PYRUserOptions swigToEnum(int i10) {
        PYRUserOptions[] pYRUserOptionsArr = (PYRUserOptions[]) PYRUserOptions.class.getEnumConstants();
        for (PYRUserOptions pYRUserOptions : pYRUserOptionsArr) {
            if (pYRUserOptions.swigValue == i10) {
                return pYRUserOptions;
            }
        }
        return pYRUserOptionsArr[0];
    }

    public final int swigValue() {
        return this.swigValue;
    }

    private PYRUserOptions(int i10) {
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }

    private PYRUserOptions(PYRUserOptions pYRUserOptions) {
        int i10 = pYRUserOptions.swigValue;
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }
}
