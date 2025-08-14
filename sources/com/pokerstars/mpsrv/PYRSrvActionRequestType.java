package com.pokerstars.mpsrv;

public enum PYRSrvActionRequestType {
    PYRSA_NoAction((String) 0),
    PYRSA_LugasLongSessionAck((String) 1);
    
    private final int swigValue;

    private static class SwigNext {
        /* access modifiers changed from: private */
        public static int next;

        private SwigNext() {
        }
    }

    public static PYRSrvActionRequestType swigToEnum(int i10) {
        PYRSrvActionRequestType[] pYRSrvActionRequestTypeArr = (PYRSrvActionRequestType[]) PYRSrvActionRequestType.class.getEnumConstants();
        for (PYRSrvActionRequestType pYRSrvActionRequestType : pYRSrvActionRequestTypeArr) {
            if (pYRSrvActionRequestType.swigValue == i10) {
                return pYRSrvActionRequestType;
            }
        }
        return pYRSrvActionRequestTypeArr[0];
    }

    public final int swigValue() {
        return this.swigValue;
    }

    private PYRSrvActionRequestType(int i10) {
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }

    private PYRSrvActionRequestType(PYRSrvActionRequestType pYRSrvActionRequestType) {
        int i10 = pYRSrvActionRequestType.swigValue;
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }
}
