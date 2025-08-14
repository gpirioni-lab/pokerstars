package com.pokerstars.mpsrv;

public enum PYRGeoLocationError {
    PYRGLE_None((String) 0),
    PYRGLE_OutsideAllowedArea((String) 1),
    PYRGLE_Proxy((String) 2),
    PYRGLE_ForbiddenSoftware((String) 3),
    PYRGLE_UnknownLocation((String) 4),
    PYRGLE_InExclusionBoundary((String) 5);
    
    private final int swigValue;

    private static class SwigNext {
        /* access modifiers changed from: private */
        public static int next;

        private SwigNext() {
        }
    }

    public static PYRGeoLocationError swigToEnum(int i10) {
        PYRGeoLocationError[] pYRGeoLocationErrorArr = (PYRGeoLocationError[]) PYRGeoLocationError.class.getEnumConstants();
        for (PYRGeoLocationError pYRGeoLocationError : pYRGeoLocationErrorArr) {
            if (pYRGeoLocationError.swigValue == i10) {
                return pYRGeoLocationError;
            }
        }
        return pYRGeoLocationErrorArr[0];
    }

    public final int swigValue() {
        return this.swigValue;
    }

    private PYRGeoLocationError(int i10) {
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }

    private PYRGeoLocationError(PYRGeoLocationError pYRGeoLocationError) {
        int i10 = pYRGeoLocationError.swigValue;
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }
}
