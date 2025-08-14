package com.pokerstars.mppoker;

public enum PKRGameType {
    PKRG_None((String) mppokerJNI.PKRG_None_get()),
    PKRG_NLHoldem((String) mppokerJNI.PKRG_NLHoldem_get()),
    PKRG_PLOmaha((String) mppokerJNI.PKRG_PLOmaha_get()),
    PKRG_NotUsed((String) mppokerJNI.PKRG_NotUsed_get()),
    PKRG_HORSE((String) mppokerJNI.PKRG_HORSE_get()),
    PKRG_HOSE((String) mppokerJNI.PKRG_HOSE_get()),
    PKRG_NLHoldem_PLOmaha((String) mppokerJNI.PKRG_NLHoldem_PLOmaha_get()),
    PKRG_PLHoldem_PLOmaha((String) mppokerJNI.PKRG_PLHoldem_PLOmaha_get()),
    PKRG_MixedHoldem((String) mppokerJNI.PKRG_MixedHoldem_get()),
    PKRG_MixedOmahaHL((String) mppokerJNI.PKRG_MixedOmahaHL_get()),
    PKRG_MixedOmaha((String) mppokerJNI.PKRG_MixedOmaha_get()),
    PKRG_TripleStud((String) mppokerJNI.PKRG_TripleStud_get()),
    PKRG_LimitHoldem((String) mppokerJNI.PKRG_LimitHoldem_get()),
    PKRG_PLHoldem((String) mppokerJNI.PKRG_PLHoldem_get()),
    PKRG_NLOmaha((String) mppokerJNI.PKRG_NLOmaha_get()),
    PKRG_LimitOmaha((String) mppokerJNI.PKRG_LimitOmaha_get()),
    PKRG_NLOmahaHL((String) mppokerJNI.PKRG_NLOmahaHL_get()),
    PKRG_PLOmahaHL((String) mppokerJNI.PKRG_PLOmahaHL_get()),
    PKRG_LimitOmahaHL((String) mppokerJNI.PKRG_LimitOmahaHL_get()),
    PKRG_PL5Omaha((String) mppokerJNI.PKRG_PL5Omaha_get()),
    PKRG_NL5Omaha((String) mppokerJNI.PKRG_NL5Omaha_get()),
    PKRG_NL5OmahaHL((String) mppokerJNI.PKRG_NL5OmahaHL_get()),
    PKRG_PL5OmahaHL((String) mppokerJNI.PKRG_PL5OmahaHL_get()),
    PKRG_Limit5OmahaHL((String) mppokerJNI.PKRG_Limit5OmahaHL_get()),
    PKRG_NLCourchevel((String) mppokerJNI.PKRG_NLCourchevel_get()),
    PKRG_PLCourchevel((String) mppokerJNI.PKRG_PLCourchevel_get()),
    PKRG_NLCourchevelHL((String) mppokerJNI.PKRG_NLCourchevelHL_get()),
    PKRG_PLCourchevelHL((String) mppokerJNI.PKRG_PLCourchevelHL_get()),
    PKRG_LimitCourchevelHL((String) mppokerJNI.PKRG_LimitCourchevelHL_get()),
    PKRG_7Stud((String) mppokerJNI.PKRG_7Stud_get()),
    PKRG_7StudHL((String) mppokerJNI.PKRG_7StudHL_get()),
    PKRG_Razz((String) mppokerJNI.PKRG_Razz_get()),
    PKRG_6PlusHoldemNL((String) mppokerJNI.PKRG_6PlusHoldemNL_get()),
    PKRG_TempestHoldemNL((String) mppokerJNI.PKRG_TempestHoldemNL_get()),
    PKRG_DeepWaterHoldemNL((String) mppokerJNI.PKRG_DeepWaterHoldemNL_get()),
    PKRG_NLSplitHoldem((String) mppokerJNI.PKRG_NLSplitHoldem_get()),
    PKRG_PLSplitOmaha((String) mppokerJNI.PKRG_PLSplitOmaha_get()),
    PKRG_NLShowtimeHoldem((String) mppokerJNI.PKRG_NLShowtimeHoldem_get()),
    PKRG_PLShowtimeOmaha((String) mppokerJNI.PKRG_PLShowtimeOmaha_get()),
    PKRG_PLFusion((String) mppokerJNI.PKRG_PLFusion_get()),
    PKRG_NLSwapHoldem((String) mppokerJNI.PKRG_NLSwapHoldem_get()),
    PKRG_PL6Omaha((String) mppokerJNI.PKRG_PL6Omaha_get()),
    PKRG_NLFusion((String) mppokerJNI.PKRG_NLFusion_get()),
    PKRG_PLDeepWaterOmaha((String) mppokerJNI.PKRG_PLDeepWaterOmaha_get()),
    PKRG_Limit5CardDraw((String) mppokerJNI.PKRG_Limit5CardDraw_get()),
    PKRG_PL5CardDraw((String) mppokerJNI.PKRG_PL5CardDraw_get()),
    PKRG_NL5CardDraw((String) mppokerJNI.PKRG_NL5CardDraw_get()),
    PKRG_Limit27TripleDraw((String) mppokerJNI.PKRG_Limit27TripleDraw_get()),
    PKRG_PL27TripleDraw((String) mppokerJNI.PKRG_PL27TripleDraw_get()),
    PKRG_NL27TripleDraw((String) mppokerJNI.PKRG_NL27TripleDraw_get()),
    PKRG_LimitBadugi((String) mppokerJNI.PKRG_LimitBadugi_get()),
    PKRG_PLBadugi((String) mppokerJNI.PKRG_PLBadugi_get()),
    PKRG_NLBadugi((String) mppokerJNI.PKRG_NLBadugi_get()),
    PKRG_EightGame((String) mppokerJNI.PKRG_EightGame_get()),
    PKRG_Limit27SingleDraw((String) mppokerJNI.PKRG_Limit27SingleDraw_get()),
    PKRG_PL27SingleDraw((String) mppokerJNI.PKRG_PL27SingleDraw_get()),
    PKRG_NL27SingleDraw((String) mppokerJNI.PKRG_NL27SingleDraw_get());
    
    private final int swigValue;

    private static class SwigNext {
        /* access modifiers changed from: private */
        public static int next;

        private SwigNext() {
        }
    }

    public static PKRGameType swigToEnum(int i10) {
        PKRGameType[] pKRGameTypeArr = (PKRGameType[]) PKRGameType.class.getEnumConstants();
        for (PKRGameType pKRGameType : pKRGameTypeArr) {
            if (pKRGameType.swigValue == i10) {
                return pKRGameType;
            }
        }
        return pKRGameTypeArr[0];
    }

    public final int swigValue() {
        return this.swigValue;
    }

    private PKRGameType(int i10) {
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }

    private PKRGameType(PKRGameType pKRGameType) {
        int i10 = pKRGameType.swigValue;
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }
}
