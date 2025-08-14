package com.pokerstars.mpsrv;

public enum PYRDocumentTypeNationalIdentityCard {
    PYRDTNIC_CouncilTownHall((String) 1);
    
    private final int swigValue;

    private static class SwigNext {
        /* access modifiers changed from: private */
        public static int next;

        private SwigNext() {
        }
    }

    public static PYRDocumentTypeNationalIdentityCard swigToEnum(int i10) {
        PYRDocumentTypeNationalIdentityCard[] pYRDocumentTypeNationalIdentityCardArr = (PYRDocumentTypeNationalIdentityCard[]) PYRDocumentTypeNationalIdentityCard.class.getEnumConstants();
        for (PYRDocumentTypeNationalIdentityCard pYRDocumentTypeNationalIdentityCard : pYRDocumentTypeNationalIdentityCardArr) {
            if (pYRDocumentTypeNationalIdentityCard.swigValue == i10) {
                return pYRDocumentTypeNationalIdentityCard;
            }
        }
        return pYRDocumentTypeNationalIdentityCardArr[0];
    }

    public final int swigValue() {
        return this.swigValue;
    }

    private PYRDocumentTypeNationalIdentityCard(int i10) {
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }

    private PYRDocumentTypeNationalIdentityCard(PYRDocumentTypeNationalIdentityCard pYRDocumentTypeNationalIdentityCard) {
        int i10 = pYRDocumentTypeNationalIdentityCard.swigValue;
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }
}
