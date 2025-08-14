package com.pokerstars.mpsrv;

public enum PYROddsFormat {
    PYRODF_Unknown((String) 0),
    PYRODF_Decimal((String) 1),
    PYRODF_Fractional((String) 2),
    PYRODF_American((String) 3);
    
    private final int swigValue;

    private static class SwigNext {
        /* access modifiers changed from: private */
        public static int next;

        private SwigNext() {
        }
    }

    public static PYROddsFormat swigToEnum(int i10) {
        PYROddsFormat[] pYROddsFormatArr = (PYROddsFormat[]) PYROddsFormat.class.getEnumConstants();
        for (PYROddsFormat pYROddsFormat : pYROddsFormatArr) {
            if (pYROddsFormat.swigValue == i10) {
                return pYROddsFormat;
            }
        }
        return pYROddsFormatArr[0];
    }

    public final int swigValue() {
        return this.swigValue;
    }

    private PYROddsFormat(int i10) {
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }

    private PYROddsFormat(PYROddsFormat pYROddsFormat) {
        int i10 = pYROddsFormat.swigValue;
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }
}
