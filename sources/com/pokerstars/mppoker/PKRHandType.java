package com.pokerstars.mppoker;

public enum PKRHandType {
    PKRH_Unknown((String) mppokerJNI.PKRH_Unknown_get()),
    PKRH_Badugi((String) mppokerJNI.PKRH_Badugi_get()),
    PKRH_Holdem((String) mppokerJNI.PKRH_Holdem_get()),
    PKRH_5Omaha((String) mppokerJNI.PKRH_5Omaha_get()),
    PKRH_Omaha((String) mppokerJNI.PKRH_Omaha_get()),
    PKRH_Draw((String) mppokerJNI.PKRH_Draw_get()),
    PKRH_SingleDraw27((String) mppokerJNI.PKRH_SingleDraw27_get()),
    PKRH_Stud((String) mppokerJNI.PKRH_Stud_get()),
    PKRH_Razz((String) mppokerJNI.PKRH_Razz_get()),
    PKRH_3Draw27((String) mppokerJNI.PKRH_3Draw27_get()),
    PKRH_3DrawA5((String) mppokerJNI.PKRH_3DrawA5_get()),
    PKRH_Courchevel((String) mppokerJNI.PKRH_Courchevel_get()),
    PKRH_PL6Omaha((String) mppokerJNI.PKRH_PL6Omaha_get()),
    PKRH_SplitHoldem((String) mppokerJNI.PKRH_SplitHoldem_get()),
    PKRH_SplitOmaha((String) mppokerJNI.PKRH_SplitOmaha_get()),
    PKRH_ShowtimeHoldem((String) mppokerJNI.PKRH_ShowtimeHoldem_get()),
    PKRH_ShowtimeOmaha((String) mppokerJNI.PKRH_ShowtimeOmaha_get()),
    PKRH_Fusion((String) mppokerJNI.PKRH_Fusion_get()),
    PKRH_SixPlusHoldem((String) mppokerJNI.PKRH_SixPlusHoldem_get()),
    PKRH_DeepWaterHoldem((String) mppokerJNI.PKRH_DeepWaterHoldem_get()),
    PKRH_DeepWaterOmaha((String) mppokerJNI.PKRH_DeepWaterOmaha_get()),
    PKRH_SwapHoldem((String) mppokerJNI.PKRH_SwapHoldem_get()),
    PKRH_TempestHoldem((String) mppokerJNI.PKRH_TempestHoldem_get()),
    PKRH_Hose((String) mppokerJNI.PKRH_Hose_get()),
    PKRH_Horse((String) mppokerJNI.PKRH_Horse_get()),
    PKRH_EightGame((String) mppokerJNI.PKRH_EightGame_get()),
    PKRH_HoldemMixed((String) mppokerJNI.PKRH_HoldemMixed_get()),
    PKRH_OmahaHiLoMixed((String) mppokerJNI.PKRH_OmahaHiLoMixed_get()),
    PKRH_HoldemOmahaPl((String) mppokerJNI.PKRH_HoldemOmahaPl_get()),
    PKRH_TripleStud((String) mppokerJNI.PKRH_TripleStud_get()),
    PKRH_HoldemNlOmaha((String) mppokerJNI.PKRH_HoldemNlOmaha_get()),
    PKRH_OmahaMixed((String) mppokerJNI.PKRH_OmahaMixed_get());
    
    private final int swigValue;

    private static class SwigNext {
        /* access modifiers changed from: private */
        public static int next;

        private SwigNext() {
        }
    }

    public static PKRHandType swigToEnum(int i10) {
        PKRHandType[] pKRHandTypeArr = (PKRHandType[]) PKRHandType.class.getEnumConstants();
        for (PKRHandType pKRHandType : pKRHandTypeArr) {
            if (pKRHandType.swigValue == i10) {
                return pKRHandType;
            }
        }
        return pKRHandTypeArr[0];
    }

    public final int swigValue() {
        return this.swigValue;
    }

    private PKRHandType(int i10) {
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }

    private PKRHandType(PKRHandType pKRHandType) {
        int i10 = pKRHandType.swigValue;
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }
}
