package com.pokerstars.mppoker;

public enum PKRInt64PropertyType {
    PKRIPT_Unknown((String) mppokerJNI.PKRIPT_Unknown_get()),
    PKRIPT_TournamentMedianRM((String) mppokerJNI.PKRIPT_TournamentMedianRM_get()),
    PKRIPT_TournamentMedianPM((String) mppokerJNI.PKRIPT_TournamentMedianPM_get()),
    PKRIPT_SitAndGoMedianRM((String) mppokerJNI.PKRIPT_SitAndGoMedianRM_get()),
    PKRIPT_SitAndGoMedianPM((String) mppokerJNI.PKRIPT_SitAndGoMedianPM_get()),
    PKRIPT_RignGameMedianRM((String) mppokerJNI.PKRIPT_RignGameMedianRM_get()),
    PKRIPT_RignGameMedianPM((String) mppokerJNI.PKRIPT_RignGameMedianPM_get());
    
    private final int swigValue;

    private static class SwigNext {
        /* access modifiers changed from: private */
        public static int next;

        private SwigNext() {
        }
    }

    public static PKRInt64PropertyType swigToEnum(int i10) {
        PKRInt64PropertyType[] pKRInt64PropertyTypeArr = (PKRInt64PropertyType[]) PKRInt64PropertyType.class.getEnumConstants();
        for (PKRInt64PropertyType pKRInt64PropertyType : pKRInt64PropertyTypeArr) {
            if (pKRInt64PropertyType.swigValue == i10) {
                return pKRInt64PropertyType;
            }
        }
        return pKRInt64PropertyTypeArr[0];
    }

    public final int swigValue() {
        return this.swigValue;
    }

    private PKRInt64PropertyType(int i10) {
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }

    private PKRInt64PropertyType(PKRInt64PropertyType pKRInt64PropertyType) {
        int i10 = pKRInt64PropertyType.swigValue;
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }
}
