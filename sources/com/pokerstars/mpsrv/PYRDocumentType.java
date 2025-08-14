package com.pokerstars.mpsrv;

public enum PYRDocumentType {
    PYRDT_None((String) 0),
    PYRDT_NationalIdentityCard((String) 1),
    PYRDT_DriversLicense((String) 2),
    PYRDT_Passport((String) 3),
    PYRDT_PersonalCardPubEmployees((String) 4),
    PYRDT_PersonalCardPubEmployeesFam((String) 5),
    PYRDT_GunLicense((String) 6),
    PYRDT_Other((String) 10);
    
    private final int swigValue;

    private static class SwigNext {
        /* access modifiers changed from: private */
        public static int next;

        private SwigNext() {
        }
    }

    public static PYRDocumentType swigToEnum(int i10) {
        PYRDocumentType[] pYRDocumentTypeArr = (PYRDocumentType[]) PYRDocumentType.class.getEnumConstants();
        for (PYRDocumentType pYRDocumentType : pYRDocumentTypeArr) {
            if (pYRDocumentType.swigValue == i10) {
                return pYRDocumentType;
            }
        }
        return pYRDocumentTypeArr[0];
    }

    public final int swigValue() {
        return this.swigValue;
    }

    private PYRDocumentType(int i10) {
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }

    private PYRDocumentType(PYRDocumentType pYRDocumentType) {
        int i10 = pYRDocumentType.swigValue;
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }
}
