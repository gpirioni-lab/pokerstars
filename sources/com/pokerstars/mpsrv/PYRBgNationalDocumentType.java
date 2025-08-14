package com.pokerstars.mpsrv;

public enum PYRBgNationalDocumentType {
    PYRBGNDT_Undefined((String) 0),
    PYRBGNDT_UCN((String) 1),
    PYRBGNDT_PNF((String) 2),
    PYRBGNDT_PIN((String) 3);
    
    private final int swigValue;

    private static class SwigNext {
        /* access modifiers changed from: private */
        public static int next;

        private SwigNext() {
        }
    }

    public static PYRBgNationalDocumentType swigToEnum(int i10) {
        PYRBgNationalDocumentType[] pYRBgNationalDocumentTypeArr = (PYRBgNationalDocumentType[]) PYRBgNationalDocumentType.class.getEnumConstants();
        for (PYRBgNationalDocumentType pYRBgNationalDocumentType : pYRBgNationalDocumentTypeArr) {
            if (pYRBgNationalDocumentType.swigValue == i10) {
                return pYRBgNationalDocumentType;
            }
        }
        return pYRBgNationalDocumentTypeArr[0];
    }

    public final int swigValue() {
        return this.swigValue;
    }

    private PYRBgNationalDocumentType(int i10) {
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }

    private PYRBgNationalDocumentType(PYRBgNationalDocumentType pYRBgNationalDocumentType) {
        int i10 = pYRBgNationalDocumentType.swigValue;
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }
}
