package com.pokerstars.mppoker;

public enum PKRMessageType {
    PKRM_Unknown((String) mppokerJNI.PKRM_Unknown_get()),
    PKRM_Error((String) mppokerJNI.PKRM_Error_get()),
    PKRM_Warning((String) mppokerJNI.PKRM_Warning_get()),
    PKRM_Info((String) mppokerJNI.PKRM_Info_get()),
    PKRM_TournKick((String) mppokerJNI.PKRM_TournKick_get()),
    PKRM_AMLSuspended((String) mppokerJNI.PKRM_AMLSuspended_get()),
    PKRM_GeoComply((String) mppokerJNI.PKRM_GeoComply_get());
    
    private final int swigValue;

    private static class SwigNext {
        /* access modifiers changed from: private */
        public static int next;

        private SwigNext() {
        }
    }

    public static PKRMessageType swigToEnum(int i10) {
        PKRMessageType[] pKRMessageTypeArr = (PKRMessageType[]) PKRMessageType.class.getEnumConstants();
        for (PKRMessageType pKRMessageType : pKRMessageTypeArr) {
            if (pKRMessageType.swigValue == i10) {
                return pKRMessageType;
            }
        }
        return pKRMessageTypeArr[0];
    }

    public final int swigValue() {
        return this.swigValue;
    }

    private PKRMessageType(int i10) {
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }

    private PKRMessageType(PKRMessageType pKRMessageType) {
        int i10 = pKRMessageType.swigValue;
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }
}
