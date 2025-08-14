package com.pokerstars.mppoker;

public enum PKRFeatureVisibilityType {
    PKRSVT_AllInCashOut((String) mppokerJNI.PKRSVT_AllInCashOut_get()),
    PKRSVT_ShowStackInBB((String) mppokerJNI.PKRSVT_ShowStackInBB_get()),
    PKRSVT_Throwables((String) mppokerJNI.PKRSVT_Throwables_get()),
    PKRSVT_SAGFlash((String) mppokerJNI.PKRSVT_SAGFlash_get()),
    PKRSVT_DeepWaterHoldem((String) mppokerJNI.PKRSVT_DeepWaterHoldem_get()),
    PKRSVT_Tempest((String) mppokerJNI.PKRSVT_Tempest_get()),
    PKRSVT_Swap((String) mppokerJNI.PKRSVT_Swap_get()),
    PKRSVT_ProgressivePlus((String) mppokerJNI.PKRSVT_ProgressivePlus_get()),
    PKRSVT_Fusion((String) mppokerJNI.PKRSVT_Fusion_get()),
    PKRSVT_ShowtimeHoldem((String) mppokerJNI.PKRSVT_ShowtimeHoldem_get()),
    PKRSVT_ShowtimeOmaha((String) mppokerJNI.PKRSVT_ShowtimeOmaha_get()),
    PKRSVT_SplitHoldem((String) mppokerJNI.PKRSVT_SplitHoldem_get()),
    PKRSVT_SplitOmaha((String) mppokerJNI.PKRSVT_SplitOmaha_get()),
    PKRSVT_EarlyBird((String) mppokerJNI.PKRSVT_EarlyBird_get()),
    PKRSVT_DeepWaterOmaha((String) mppokerJNI.PKRSVT_DeepWaterOmaha_get()),
    PKRSVT_LevelUpWithLex((String) mppokerJNI.PKRSVT_LevelUpWithLex_get()),
    PKRSVT_ShowPrestige((String) mppokerJNI.PKRSVT_ShowPrestige_get()),
    PKRSVT_AutoRebuyCashGames((String) mppokerJNI.PKRSVT_AutoRebuyCashGames_get()),
    PKRSVT_AutoRebuyTournaments((String) mppokerJNI.PKRSVT_AutoRebuyTournaments_get()),
    PKRSVT_AutoAddOnTournaments((String) mppokerJNI.PKRSVT_AutoAddOnTournaments_get()),
    PKRSVT_VideoChat((String) mppokerJNI.PKRSVT_VideoChat_get()),
    PKRSVT_SundayMillionDESatellite((String) mppokerJNI.PKRSVT_SundayMillionDESatellite_get()),
    PKRSVT_CardSortSetting((String) mppokerJNI.PKRSVT_CardSortSetting_get()),
    PKRSVT_WinHandAnimation((String) mppokerJNI.PKRSVT_WinHandAnimation_get()),
    PKRSVT_RabbitHunt((String) mppokerJNI.PKRSVT_RabbitHunt_get()),
    PKRSVT_TimeOnTable((String) mppokerJNI.PKRSVT_TimeOnTable_get()),
    PKRSVT_HomeGames((String) mppokerJNI.PKRSVT_HomeGames_get()),
    PKRSVT_Hub((String) mppokerJNI.PKRSVT_Hub_get());
    
    private final int swigValue;

    private static class SwigNext {
        /* access modifiers changed from: private */
        public static int next;

        private SwigNext() {
        }
    }

    public static PKRFeatureVisibilityType swigToEnum(int i10) {
        PKRFeatureVisibilityType[] pKRFeatureVisibilityTypeArr = (PKRFeatureVisibilityType[]) PKRFeatureVisibilityType.class.getEnumConstants();
        for (PKRFeatureVisibilityType pKRFeatureVisibilityType : pKRFeatureVisibilityTypeArr) {
            if (pKRFeatureVisibilityType.swigValue == i10) {
                return pKRFeatureVisibilityType;
            }
        }
        return pKRFeatureVisibilityTypeArr[0];
    }

    public final int swigValue() {
        return this.swigValue;
    }

    private PKRFeatureVisibilityType(int i10) {
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }

    private PKRFeatureVisibilityType(PKRFeatureVisibilityType pKRFeatureVisibilityType) {
        int i10 = pKRFeatureVisibilityType.swigValue;
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }
}
