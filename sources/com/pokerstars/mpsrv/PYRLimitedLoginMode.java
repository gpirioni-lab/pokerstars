package com.pokerstars.mpsrv;

public enum PYRLimitedLoginMode {
    PYRLLM_LoggedOut((String) 0),
    PYRLLM_Normal((String) 1),
    PYRLLM_LimitedSMS((String) 2),
    PYRLLM_LimitedEula((String) 3);
    
    private final int swigValue;

    private static class SwigNext {
        /* access modifiers changed from: private */
        public static int next;

        private SwigNext() {
        }
    }

    public static PYRLimitedLoginMode swigToEnum(int i10) {
        PYRLimitedLoginMode[] pYRLimitedLoginModeArr = (PYRLimitedLoginMode[]) PYRLimitedLoginMode.class.getEnumConstants();
        for (PYRLimitedLoginMode pYRLimitedLoginMode : pYRLimitedLoginModeArr) {
            if (pYRLimitedLoginMode.swigValue == i10) {
                return pYRLimitedLoginMode;
            }
        }
        return pYRLimitedLoginModeArr[0];
    }

    public final int swigValue() {
        return this.swigValue;
    }

    private PYRLimitedLoginMode(int i10) {
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }

    private PYRLimitedLoginMode(PYRLimitedLoginMode pYRLimitedLoginMode) {
        int i10 = pYRLimitedLoginMode.swigValue;
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }
}
