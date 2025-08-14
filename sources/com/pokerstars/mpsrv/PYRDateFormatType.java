package com.pokerstars.mpsrv;

public enum PYRDateFormatType {
    PYRDFT_DD((String) 1),
    PYRDFT_MM((String) 2),
    PYRDFT_YY((String) 3);
    
    private final int swigValue;

    private static class SwigNext {
        /* access modifiers changed from: private */
        public static int next;

        private SwigNext() {
        }
    }

    public static PYRDateFormatType swigToEnum(int i10) {
        PYRDateFormatType[] pYRDateFormatTypeArr = (PYRDateFormatType[]) PYRDateFormatType.class.getEnumConstants();
        for (PYRDateFormatType pYRDateFormatType : pYRDateFormatTypeArr) {
            if (pYRDateFormatType.swigValue == i10) {
                return pYRDateFormatType;
            }
        }
        return pYRDateFormatTypeArr[0];
    }

    public final int swigValue() {
        return this.swigValue;
    }

    private PYRDateFormatType(int i10) {
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }

    private PYRDateFormatType(PYRDateFormatType pYRDateFormatType) {
        int i10 = pYRDateFormatType.swigValue;
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }
}
