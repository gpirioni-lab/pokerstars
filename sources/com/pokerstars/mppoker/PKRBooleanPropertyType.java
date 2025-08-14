package com.pokerstars.mppoker;

public enum PKRBooleanPropertyType {
    PKRBPT_Unknown((String) mppokerJNI.PKRBPT_Unknown_get()),
    PKRBPT_PlayMoneyLobby((String) mppokerJNI.PKRBPT_PlayMoneyLobby_get()),
    PKRBPT_HideFromSearch((String) mppokerJNI.PKRBPT_HideFromSearch_get()),
    PKRBPT_AutoUnregisterSNG((String) mppokerJNI.PKRBPT_AutoUnregisterSNG_get()),
    PKRBPT_ShowBetSliderShortcuts((String) mppokerJNI.PKRBPT_ShowBetSliderShortcuts_get()),
    PKRBPT_DealerMessages((String) mppokerJNI.PKRBPT_DealerMessages_get()),
    PKRBPT_PlayerMessages((String) mppokerJNI.PKRBPT_PlayerMessages_get()),
    PKRBPT_FourColorDeck((String) mppokerJNI.PKRBPT_FourColorDeck_get()),
    PKRBPT_AutoMuckHands((String) mppokerJNI.PKRBPT_AutoMuckHands_get()),
    PKRBPT_AskToWaitBBOnPMTables((String) mppokerJNI.PKRBPT_AskToWaitBBOnPMTables_get()),
    PKRBPT_TableAmbientSound((String) mppokerJNI.PKRBPT_TableAmbientSound_get()),
    PKRBPT_AutoRebuyCashGames((String) mppokerJNI.PKRBPT_AutoRebuyCashGames_get()),
    PKRBPT_AllInCashOutEnabled((String) mppokerJNI.PKRBPT_AllInCashOutEnabled_get()),
    PKRBPT_ShowStackInBBCashGames((String) mppokerJNI.PKRBPT_ShowStackInBBCashGames_get()),
    PKRBPT_ShowStackInBBTournaments((String) mppokerJNI.PKRBPT_ShowStackInBBTournaments_get()),
    PKRBPT_AutoAddOnInTourn((String) mppokerJNI.PKRBPT_AutoAddOnInTourn_get()),
    PKRBPT_AutoRebuyInTourn((String) mppokerJNI.PKRBPT_AutoRebuyInTourn_get()),
    PKRBPT_ThrowablesEnabled((String) mppokerJNI.PKRBPT_ThrowablesEnabled_get()),
    PKRBPT_TableAmbientAnimation((String) mppokerJNI.PKRBPT_TableAmbientAnimation_get()),
    PKRBPT_SideGameEnabled((String) mppokerJNI.PKRBPT_SideGameEnabled_get()),
    PKRBPT_ShowPrestige((String) mppokerJNI.PKRBPT_ShowPrestige_get()),
    PKRBPT_VideoChatEnabled((String) mppokerJNI.PKRBPT_VideoChatEnabled_get()),
    PKRBPT_ShowStackInBB((String) mppokerJNI.PKRBPT_ShowStackInBB_get()),
    PKRBPT_AutoSwitchTables((String) mppokerJNI.PKRBPT_AutoSwitchTables_get()),
    PKRBPT_FeltColorEnabled((String) mppokerJNI.PKRBPT_FeltColorEnabled_get()),
    PKRBPT_CardAnimation((String) mppokerJNI.PKRBPT_CardAnimation_get()),
    PKRBPT_CardSorting((String) mppokerJNI.PKRBPT_CardSorting_get()),
    PKRBPT_WinHandAnimation((String) mppokerJNI.PKRBPT_WinHandAnimation_get()),
    PKRBPT_RabbitHunt((String) mppokerJNI.PKRBPT_RabbitHunt_get());
    
    private final int swigValue;

    private static class SwigNext {
        /* access modifiers changed from: private */
        public static int next;

        private SwigNext() {
        }
    }

    public static PKRBooleanPropertyType swigToEnum(int i10) {
        PKRBooleanPropertyType[] pKRBooleanPropertyTypeArr = (PKRBooleanPropertyType[]) PKRBooleanPropertyType.class.getEnumConstants();
        for (PKRBooleanPropertyType pKRBooleanPropertyType : pKRBooleanPropertyTypeArr) {
            if (pKRBooleanPropertyType.swigValue == i10) {
                return pKRBooleanPropertyType;
            }
        }
        return pKRBooleanPropertyTypeArr[0];
    }

    public final int swigValue() {
        return this.swigValue;
    }

    private PKRBooleanPropertyType(int i10) {
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }

    private PKRBooleanPropertyType(PKRBooleanPropertyType pKRBooleanPropertyType) {
        int i10 = pKRBooleanPropertyType.swigValue;
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }
}
