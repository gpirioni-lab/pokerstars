package com.pokerstars.mpsrv;

public enum PYRAccountReinstateType {
    PYRART_SelfExclusion((String) 0),
    PYRART_BanByRegulator((String) 1);
    
    private final int swigValue;

    private static class SwigNext {
        /* access modifiers changed from: private */
        public static int next;

        private SwigNext() {
        }
    }

    public static PYRAccountReinstateType swigToEnum(int i10) {
        PYRAccountReinstateType[] pYRAccountReinstateTypeArr = (PYRAccountReinstateType[]) PYRAccountReinstateType.class.getEnumConstants();
        for (PYRAccountReinstateType pYRAccountReinstateType : pYRAccountReinstateTypeArr) {
            if (pYRAccountReinstateType.swigValue == i10) {
                return pYRAccountReinstateType;
            }
        }
        return pYRAccountReinstateTypeArr[0];
    }

    public final int swigValue() {
        return this.swigValue;
    }

    private PYRAccountReinstateType(int i10) {
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }

    private PYRAccountReinstateType(PYRAccountReinstateType pYRAccountReinstateType) {
        int i10 = pYRAccountReinstateType.swigValue;
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }
}
