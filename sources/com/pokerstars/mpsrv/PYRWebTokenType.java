package com.pokerstars.mpsrv;

public enum PYRWebTokenType {
    PYRT_None((String) 0),
    PYRT_Sportsbook((String) 6),
    PYRT_WebAccountService((String) 7),
    PYRT_RationalWebServices((String) 9),
    PYRT_IDP((String) 20);
    
    private final int swigValue;

    private static class SwigNext {
        /* access modifiers changed from: private */
        public static int next;

        private SwigNext() {
        }
    }

    public static PYRWebTokenType swigToEnum(int i10) {
        PYRWebTokenType[] pYRWebTokenTypeArr = (PYRWebTokenType[]) PYRWebTokenType.class.getEnumConstants();
        for (PYRWebTokenType pYRWebTokenType : pYRWebTokenTypeArr) {
            if (pYRWebTokenType.swigValue == i10) {
                return pYRWebTokenType;
            }
        }
        return pYRWebTokenTypeArr[0];
    }

    public final int swigValue() {
        return this.swigValue;
    }

    private PYRWebTokenType(int i10) {
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }

    private PYRWebTokenType(PYRWebTokenType pYRWebTokenType) {
        int i10 = pYRWebTokenType.swigValue;
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }
}
