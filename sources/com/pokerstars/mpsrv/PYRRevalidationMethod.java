package com.pokerstars.mpsrv;

public enum PYRRevalidationMethod {
    PYRRV_None((String) 0),
    PYRRV_ChallengeQuestions((String) 1),
    PYRRV_SMS((String) 2);
    
    private final int swigValue;

    private static class SwigNext {
        /* access modifiers changed from: private */
        public static int next;

        private SwigNext() {
        }
    }

    public static PYRRevalidationMethod swigToEnum(int i10) {
        PYRRevalidationMethod[] pYRRevalidationMethodArr = (PYRRevalidationMethod[]) PYRRevalidationMethod.class.getEnumConstants();
        for (PYRRevalidationMethod pYRRevalidationMethod : pYRRevalidationMethodArr) {
            if (pYRRevalidationMethod.swigValue == i10) {
                return pYRRevalidationMethod;
            }
        }
        return pYRRevalidationMethodArr[0];
    }

    public final int swigValue() {
        return this.swigValue;
    }

    private PYRRevalidationMethod(int i10) {
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }

    private PYRRevalidationMethod(PYRRevalidationMethod pYRRevalidationMethod) {
        int i10 = pYRRevalidationMethod.swigValue;
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }
}
