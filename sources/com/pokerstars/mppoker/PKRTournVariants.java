package com.pokerstars.mppoker;

public enum PKRTournVariants {
    PKRTV_Unknown((String) mppokerJNI.PKRTV_Unknown_get()),
    PKRTV_Regular((String) mppokerJNI.PKRTV_Regular_get()),
    PKRTV_Rebuy((String) mppokerJNI.PKRTV_Rebuy_get()),
    PKRTV_Knockout((String) mppokerJNI.PKRTV_Knockout_get()),
    PKRTV_Phase((String) mppokerJNI.PKRTV_Phase_get()),
    PKRTV_Time((String) mppokerJNI.PKRTV_Time_get()),
    PKRTV_Zoom((String) mppokerJNI.PKRTV_Zoom_get()),
    PKRTV_Satellite((String) mppokerJNI.PKRTV_Satellite_get()),
    PKRTV_SitAndGo((String) mppokerJNI.PKRTV_SitAndGo_get()),
    PKRTV_SpinAndGo((String) mppokerJNI.PKRTV_SpinAndGo_get()),
    PKRTV_SpinAndGoMax((String) mppokerJNI.PKRTV_SpinAndGoMax_get()),
    PKRTV_TicketOrBuyin((String) mppokerJNI.PKRTV_TicketOrBuyin_get()),
    PKRTV_OnDemand((String) mppokerJNI.PKRTV_OnDemand_get()),
    PKRTV_SpinAndGoFlash((String) mppokerJNI.PKRTV_SpinAndGoFlash_get()),
    PKRTV_ProgressivePlus((String) mppokerJNI.PKRTV_ProgressivePlus_get()),
    PKRTV_HighRoller((String) mppokerJNI.PKRTV_HighRoller_get()),
    PKRTV_GenderMale((String) mppokerJNI.PKRTV_GenderMale_get()),
    PKRTV_GenderFemale((String) mppokerJNI.PKRTV_GenderFemale_get()),
    PKRTV_WinTheButton((String) mppokerJNI.PKRTV_WinTheButton_get()),
    PKRTV_MysteryBounty((String) mppokerJNI.PKRTV_MysteryBounty_get());
    
    private final int swigValue;

    private static class SwigNext {
        /* access modifiers changed from: private */
        public static int next;

        private SwigNext() {
        }
    }

    public static PKRTournVariants swigToEnum(int i10) {
        PKRTournVariants[] pKRTournVariantsArr = (PKRTournVariants[]) PKRTournVariants.class.getEnumConstants();
        for (PKRTournVariants pKRTournVariants : pKRTournVariantsArr) {
            if (pKRTournVariants.swigValue == i10) {
                return pKRTournVariants;
            }
        }
        return pKRTournVariantsArr[0];
    }

    public final int swigValue() {
        return this.swigValue;
    }

    private PKRTournVariants(int i10) {
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }

    private PKRTournVariants(PKRTournVariants pKRTournVariants) {
        int i10 = pKRTournVariants.swigValue;
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }
}
