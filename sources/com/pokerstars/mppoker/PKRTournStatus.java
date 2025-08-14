package com.pokerstars.mppoker;

public enum PKRTournStatus {
    PKRTS_Unknown((String) mppokerJNI.PKRTS_Unknown_get()),
    PKRTS_Published((String) mppokerJNI.PKRTS_Published_get()),
    PKRTS_SeatsAvail((String) mppokerJNI.PKRTS_SeatsAvail_get()),
    PKRTS_Started((String) mppokerJNI.PKRTS_Started_get()),
    PKRTS_Closed((String) mppokerJNI.PKRTS_Closed_get()),
    PKRTS_Cancelled((String) mppokerJNI.PKRTS_Cancelled_get()),
    PKRTS_RegistrationPaused((String) mppokerJNI.PKRTS_RegistrationPaused_get());
    
    private final int swigValue;

    private static class SwigNext {
        /* access modifiers changed from: private */
        public static int next;

        private SwigNext() {
        }
    }

    public static PKRTournStatus swigToEnum(int i10) {
        PKRTournStatus[] pKRTournStatusArr = (PKRTournStatus[]) PKRTournStatus.class.getEnumConstants();
        for (PKRTournStatus pKRTournStatus : pKRTournStatusArr) {
            if (pKRTournStatus.swigValue == i10) {
                return pKRTournStatus;
            }
        }
        return pKRTournStatusArr[0];
    }

    public final int swigValue() {
        return this.swigValue;
    }

    private PKRTournStatus(int i10) {
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }

    private PKRTournStatus(PKRTournStatus pKRTournStatus) {
        int i10 = pKRTournStatus.swigValue;
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }
}
