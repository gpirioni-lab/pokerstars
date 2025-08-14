package com.pokerstars.mpsrv;

public enum PYRDocumentTypePassport {
    PYRDTP_PoliceAuthorityQuestura((String) 1);
    
    private final int swigValue;

    private static class SwigNext {
        /* access modifiers changed from: private */
        public static int next;

        private SwigNext() {
        }
    }

    public static PYRDocumentTypePassport swigToEnum(int i10) {
        PYRDocumentTypePassport[] pYRDocumentTypePassportArr = (PYRDocumentTypePassport[]) PYRDocumentTypePassport.class.getEnumConstants();
        for (PYRDocumentTypePassport pYRDocumentTypePassport : pYRDocumentTypePassportArr) {
            if (pYRDocumentTypePassport.swigValue == i10) {
                return pYRDocumentTypePassport;
            }
        }
        return pYRDocumentTypePassportArr[0];
    }

    public final int swigValue() {
        return this.swigValue;
    }

    private PYRDocumentTypePassport(int i10) {
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }

    private PYRDocumentTypePassport(PYRDocumentTypePassport pYRDocumentTypePassport) {
        int i10 = pYRDocumentTypePassport.swigValue;
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }
}
