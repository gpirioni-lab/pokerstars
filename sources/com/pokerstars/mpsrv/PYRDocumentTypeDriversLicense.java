package com.pokerstars.mpsrv;

public enum PYRDocumentTypeDriversLicense {
    PYRDTDL_MinistryOfTransport((String) 1),
    PYRDTDL_VehicleRegistrationAuthority((String) 2),
    PYRDTDL_PoliceAuthorityPrefettura((String) 3);
    
    private final int swigValue;

    private static class SwigNext {
        /* access modifiers changed from: private */
        public static int next;

        private SwigNext() {
        }
    }

    public static PYRDocumentTypeDriversLicense swigToEnum(int i10) {
        PYRDocumentTypeDriversLicense[] pYRDocumentTypeDriversLicenseArr = (PYRDocumentTypeDriversLicense[]) PYRDocumentTypeDriversLicense.class.getEnumConstants();
        for (PYRDocumentTypeDriversLicense pYRDocumentTypeDriversLicense : pYRDocumentTypeDriversLicenseArr) {
            if (pYRDocumentTypeDriversLicense.swigValue == i10) {
                return pYRDocumentTypeDriversLicense;
            }
        }
        return pYRDocumentTypeDriversLicenseArr[0];
    }

    public final int swigValue() {
        return this.swigValue;
    }

    private PYRDocumentTypeDriversLicense(int i10) {
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }

    private PYRDocumentTypeDriversLicense(PYRDocumentTypeDriversLicense pYRDocumentTypeDriversLicense) {
        int i10 = pYRDocumentTypeDriversLicense.swigValue;
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }
}
