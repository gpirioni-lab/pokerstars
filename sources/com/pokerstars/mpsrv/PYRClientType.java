package com.pokerstars.mpsrv;

public enum PYRClientType {
    PYRC_Unknown((String) 0),
    PYRC_Poker((String) 1),
    PYRC_Sportsbook((String) 1024),
    PYRC_Casino((String) 4096),
    PYRC_DFS((String) 262144);
    
    private final int swigValue;

    private static class SwigNext {
        /* access modifiers changed from: private */
        public static int next;

        private SwigNext() {
        }
    }

    public static PYRClientType swigToEnum(int i10) {
        PYRClientType[] pYRClientTypeArr = (PYRClientType[]) PYRClientType.class.getEnumConstants();
        for (PYRClientType pYRClientType : pYRClientTypeArr) {
            if (pYRClientType.swigValue == i10) {
                return pYRClientType;
            }
        }
        return pYRClientTypeArr[0];
    }

    public final int swigValue() {
        return this.swigValue;
    }

    private PYRClientType(int i10) {
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }

    private PYRClientType(PYRClientType pYRClientType) {
        int i10 = pYRClientType.swigValue;
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }
}
