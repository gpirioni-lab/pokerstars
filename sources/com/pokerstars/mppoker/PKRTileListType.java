package com.pokerstars.mppoker;

public enum PKRTileListType {
    PKRL_Unknown((String) mppokerJNI.PKRL_Unknown_get()),
    PKRL_AllGamesForTickets((String) mppokerJNI.PKRL_AllGamesForTickets_get()),
    PKRL_TournamentSatellites((String) mppokerJNI.PKRL_TournamentSatellites_get()),
    PKRL_HomeGames_All((String) mppokerJNI.PKRL_HomeGames_All_get()),
    PKRL_HomeGames_Mtt((String) mppokerJNI.PKRL_HomeGames_Mtt_get()),
    PKRL_HomeGames_Cash((String) mppokerJNI.PKRL_HomeGames_Cash_get()),
    PKRL_RecentlyPlayed_All((String) mppokerJNI.PKRL_RecentlyPlayed_All_get()),
    PKRL_RecentlyPlayed_Cash((String) mppokerJNI.PKRL_RecentlyPlayed_Cash_get()),
    PKRL_RecentlyPlayed_Sng((String) mppokerJNI.PKRL_RecentlyPlayed_Sng_get()),
    PKRL_RecentlyPlayed_Tourn((String) mppokerJNI.PKRL_RecentlyPlayed_Tourn_get()),
    PKRL_CurrentlyPlaying_All((String) mppokerJNI.PKRL_CurrentlyPlaying_All_get()),
    PKRL_CurrentlyPlaying_Cash((String) mppokerJNI.PKRL_CurrentlyPlaying_Cash_get()),
    PKRL_CurrentlyPlaying_SnG((String) mppokerJNI.PKRL_CurrentlyPlaying_SnG_get()),
    PKRL_CurrentlyPlaying_Mtt((String) mppokerJNI.PKRL_CurrentlyPlaying_Mtt_get()),
    PKRL_PPPEntries((String) mppokerJNI.PKRL_PPPEntries_get()),
    PKRL_CashNLHE((String) mppokerJNI.PKRL_CashNLHE_get()),
    PKRL_CashPLO((String) mppokerJNI.PKRL_CashPLO_get()),
    PKRL_CashCap((String) mppokerJNI.PKRL_CashCap_get()),
    PKRL_CashAnte((String) mppokerJNI.PKRL_CashAnte_get()),
    PKRL_CashZoomAll((String) mppokerJNI.PKRL_CashZoomAll_get()),
    PKRL_CashZoomHeadsUp((String) mppokerJNI.PKRL_CashZoomHeadsUp_get()),
    PKRL_CashZoomRegular((String) mppokerJNI.PKRL_CashZoomRegular_get()),
    PKRL_CashZoomNLHE((String) mppokerJNI.PKRL_CashZoomNLHE_get()),
    PKRL_CashZoomPLO((String) mppokerJNI.PKRL_CashZoomPLO_get()),
    PKRL_CashNewPlayers((String) mppokerJNI.PKRL_CashNewPlayers_get()),
    PKRL_CashAll((String) mppokerJNI.PKRL_CashAll_get()),
    PKRL_CashOther((String) mppokerJNI.PKRL_CashOther_get()),
    PKRL_CashMostPopular((String) mppokerJNI.PKRL_CashMostPopular_get()),
    PKRL_Cash6PlusNLHE((String) mppokerJNI.PKRL_Cash6PlusNLHE_get()),
    PKRL_CashDeepWaterNLHE((String) mppokerJNI.PKRL_CashDeepWaterNLHE_get()),
    PKRL_CashTempestNLHE((String) mppokerJNI.PKRL_CashTempestNLHE_get()),
    PKRL_CashSwapNLHE((String) mppokerJNI.PKRL_CashSwapNLHE_get()),
    PKRL_CashStealth((String) mppokerJNI.PKRL_CashStealth_get()),
    PKRL_CashPL6Omaha((String) mppokerJNI.PKRL_CashPL6Omaha_get()),
    PKRL_CashDrawAll((String) mppokerJNI.PKRL_CashDrawAll_get()),
    PKRL_SngNLHE((String) mppokerJNI.PKRL_SngNLHE_get()),
    PKRL_SngSingleTableNLHE((String) mppokerJNI.PKRL_SngSingleTableNLHE_get()),
    PKRL_SngMultiTableNLHE((String) mppokerJNI.PKRL_SngMultiTableNLHE_get()),
    PKRL_SngHeadsUpNLHE((String) mppokerJNI.PKRL_SngHeadsUpNLHE_get()),
    PKRL_SngPLO((String) mppokerJNI.PKRL_SngPLO_get()),
    PKRL_SagNLHE((String) mppokerJNI.PKRL_SagNLHE_get()),
    PKRL_SagOmaha((String) mppokerJNI.PKRL_SagOmaha_get()),
    PKRL_SagMax((String) mppokerJNI.PKRL_SagMax_get()),
    PKRL_SngKO((String) mppokerJNI.PKRL_SngKO_get()),
    PKRL_SngFifty50((String) mppokerJNI.PKRL_SngFifty50_get()),
    PKRL_SngSatellites((String) mppokerJNI.PKRL_SngSatellites_get()),
    PKRL_SngNewPlayers((String) mppokerJNI.PKRL_SngNewPlayers_get()),
    PKRL_SngAll((String) mppokerJNI.PKRL_SngAll_get()),
    PKRL_SngOther((String) mppokerJNI.PKRL_SngOther_get()),
    PKRL_SngHeadsUp((String) mppokerJNI.PKRL_SngHeadsUp_get()),
    PKRL_Sng6PlusNLHE((String) mppokerJNI.PKRL_Sng6PlusNLHE_get()),
    PKRL_SagFlashNLHE((String) mppokerJNI.PKRL_SagFlashNLHE_get()),
    PKRL_SngDrawAll((String) mppokerJNI.PKRL_SngDrawAll_get()),
    PKRL_MttUpcoming((String) mppokerJNI.PKRL_MttUpcoming_get()),
    PKRL_MttNLHE((String) mppokerJNI.PKRL_MttNLHE_get()),
    PKRL_MttPLO((String) mppokerJNI.PKRL_MttPLO_get()),
    PKRL_MttKO((String) mppokerJNI.PKRL_MttKO_get()),
    PKRL_MttRebuy((String) mppokerJNI.PKRL_MttRebuy_get()),
    PKRL_MttPhased((String) mppokerJNI.PKRL_MttPhased_get()),
    PKRL_MttTime((String) mppokerJNI.PKRL_MttTime_get()),
    PKRL_MttZoom((String) mppokerJNI.PKRL_MttZoom_get()),
    PKRL_MttSatellites((String) mppokerJNI.PKRL_MttSatellites_get()),
    PKRL_MttHeadsUp((String) mppokerJNI.PKRL_MttHeadsUp_get()),
    PKRL_MttShootout((String) mppokerJNI.PKRL_MttShootout_get()),
    PKRL_MttSplash((String) mppokerJNI.PKRL_MttSplash_get()),
    PKRL_MttBubbleRush((String) mppokerJNI.PKRL_MttBubbleRush_get()),
    PKRL_MttWinTheButton((String) mppokerJNI.PKRL_MttWinTheButton_get()),
    PKRL_MttMultistack((String) mppokerJNI.PKRL_MttMultistack_get()),
    PKRL_MttFeatured((String) mppokerJNI.PKRL_MttFeatured_get()),
    PKRL_MttNewPlayers((String) mppokerJNI.PKRL_MttNewPlayers_get()),
    PKRL_MttSaturday((String) mppokerJNI.PKRL_MttSaturday_get()),
    PKRL_MttSunday((String) mppokerJNI.PKRL_MttSunday_get()),
    PKRL_MttHots((String) mppokerJNI.PKRL_MttHots_get()),
    PKRL_MttBigs((String) mppokerJNI.PKRL_MttBigs_get()),
    PKRL_MttBounty((String) mppokerJNI.PKRL_MttBounty_get()),
    PKRL_MttOmania((String) mppokerJNI.PKRL_MttOmania_get()),
    PKRL_MttLiveSatellite((String) mppokerJNI.PKRL_MttLiveSatellite_get()),
    PKRL_MttSundayMillion((String) mppokerJNI.PKRL_MttSundayMillion_get()),
    PKRL_MttSundayStorm((String) mppokerJNI.PKRL_MttSundayStorm_get()),
    PKRL_MttWomens((String) mppokerJNI.PKRL_MttWomens_get()),
    PKRL_MttHighRollerClub((String) mppokerJNI.PKRL_MttHighRollerClub_get()),
    PKRL_Mtt6PlusNLHE((String) mppokerJNI.PKRL_Mtt6PlusNLHE_get()),
    PKRL_MttSCOOP((String) mppokerJNI.PKRL_MttSCOOP_get()),
    PKRL_MttBattleRoyale((String) mppokerJNI.PKRL_MttBattleRoyale_get()),
    PKRL_MttSuperTuesday((String) mppokerJNI.PKRL_MttSuperTuesday_get()),
    PKRL_MttWednesdayWTB((String) mppokerJNI.PKRL_MttWednesdayWTB_get()),
    PKRL_MttThursdayThrill((String) mppokerJNI.PKRL_MttThursdayThrill_get()),
    PKRL_MttFastFriday((String) mppokerJNI.PKRL_MttFastFriday_get()),
    PKRL_MttSaturdaySpeedway((String) mppokerJNI.PKRL_MttSaturdaySpeedway_get()),
    PKRL_MttWinterSeries((String) mppokerJNI.PKRL_MttWinterSeries_get()),
    PKRL_MttSummerSeries((String) mppokerJNI.PKRL_MttSummerSeries_get()),
    PKRL_MttPACOOP((String) mppokerJNI.PKRL_MttPACOOP_get()),
    PKRL_MttPASCOOP((String) mppokerJNI.PKRL_MttPASCOOP_get()),
    PKRL_MttNJCOOP((String) mppokerJNI.PKRL_MttNJCOOP_get()),
    PKRL_MttICOOP((String) mppokerJNI.PKRL_MttICOOP_get()),
    PKRL_MttSECOOP((String) mppokerJNI.PKRL_MttSECOOP_get()),
    PKRL_MttWCOOP((String) mppokerJNI.PKRL_MttWCOOP_get()),
    PKRL_MttDrawAll((String) mppokerJNI.PKRL_MttDrawAll_get()),
    PKRL_MttWednesdayStorm((String) mppokerJNI.PKRL_MttWednesdayStorm_get()),
    PKRL_MttFridayNightFight((String) mppokerJNI.PKRL_MttFridayNightFight_get()),
    PKRL_MttDeepStackSaturday((String) mppokerJNI.PKRL_MttDeepStackSaturday_get()),
    PKRL_MttSundayMillionDE((String) mppokerJNI.PKRL_MttSundayMillionDE_get()),
    PKRL_MttPowerPathSteps((String) mppokerJNI.PKRL_MttPowerPathSteps_get()),
    PKRL_MttPowerPathRedeem((String) mppokerJNI.PKRL_MttPowerPathRedeem_get()),
    PKRL_MttPCA((String) mppokerJNI.PKRL_MttPCA_get()),
    PKRL_MttPSPC((String) mppokerJNI.PKRL_MttPSPC_get()),
    PKRL_MttFallFest((String) mppokerJNI.PKRL_MttFallFest_get()),
    PKRL_MttMysteryBounty((String) mppokerJNI.PKRL_MttMysteryBounty_get()),
    PKRL_MttNAPTVegas((String) mppokerJNI.PKRL_MttNAPTVegas_get()),
    PKRL_MttEPTCyprus((String) mppokerJNI.PKRL_MttEPTCyprus_get()),
    PKRL_MttMidStakesMadness((String) mppokerJNI.PKRL_MttMidStakesMadness_get()),
    PKRL_MttSummerWeek((String) mppokerJNI.PKRL_MttSummerWeek_get()),
    PKRL_MttRedSpadePass((String) mppokerJNI.PKRL_MttRedSpadePass_get()),
    PKRL_MttSummerFestival((String) mppokerJNI.PKRL_MttSummerFestival_get()),
    PKRL_MttCarnival((String) mppokerJNI.PKRL_MttCarnival_get()),
    PKRL_MttIrishOpen((String) mppokerJNI.PKRL_MttIrishOpen_get()),
    PKRL_MttEPTParis((String) mppokerJNI.PKRL_MttEPTParis_get()),
    PKRL_MttNewYear((String) mppokerJNI.PKRL_MttNewYear_get()),
    PKRL_MttEureka((String) mppokerJNI.PKRL_MttEureka_get()),
    PKRL_MttFPS((String) mppokerJNI.PKRL_MttFPS_get()),
    PKRL_MttEPTLondon((String) mppokerJNI.PKRL_MttEPTLondon_get()),
    PKRL_MixedGamesUnder1((String) mppokerJNI.PKRL_MixedGamesUnder1_get()),
    PKRL_MixedGamesUnder5((String) mppokerJNI.PKRL_MixedGamesUnder5_get()),
    PKRL_MixedQuick((String) mppokerJNI.PKRL_MixedQuick_get()),
    PKRL_MttPromo1((String) mppokerJNI.PKRL_MttPromo1_get()),
    PKRL_MttPromo2((String) mppokerJNI.PKRL_MttPromo2_get()),
    PKRL_MttPromo3((String) mppokerJNI.PKRL_MttPromo3_get()),
    PKRL_MttPromo4((String) mppokerJNI.PKRL_MttPromo4_get()),
    PKRL_MttPromo5((String) mppokerJNI.PKRL_MttPromo5_get()),
    PKRL_MttPromo6((String) mppokerJNI.PKRL_MttPromo6_get()),
    PKRL_MttPromo7((String) mppokerJNI.PKRL_MttPromo7_get()),
    PKRL_MttPromo8((String) mppokerJNI.PKRL_MttPromo8_get()),
    PKRL_MttPromo9((String) mppokerJNI.PKRL_MttPromo9_get()),
    PKRL_MttPromo10((String) mppokerJNI.PKRL_MttPromo10_get()),
    PKRL_Shortcuts_Home((String) mppokerJNI.PKRL_Shortcuts_Home_get()),
    PKRL_Shortcuts_Cash((String) mppokerJNI.PKRL_Shortcuts_Cash_get()),
    PKRL_Shortcuts_SNG((String) mppokerJNI.PKRL_Shortcuts_SNG_get()),
    PKRL_Shortcuts_MTT((String) mppokerJNI.PKRL_Shortcuts_MTT_get());
    
    private final int swigValue;

    private static class SwigNext {
        /* access modifiers changed from: private */
        public static int next;

        private SwigNext() {
        }
    }

    public static PKRTileListType swigToEnum(int i10) {
        PKRTileListType[] pKRTileListTypeArr = (PKRTileListType[]) PKRTileListType.class.getEnumConstants();
        for (PKRTileListType pKRTileListType : pKRTileListTypeArr) {
            if (pKRTileListType.swigValue == i10) {
                return pKRTileListType;
            }
        }
        return pKRTileListTypeArr[0];
    }

    public final int swigValue() {
        return this.swigValue;
    }

    private PKRTileListType(int i10) {
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }

    private PKRTileListType(PKRTileListType pKRTileListType) {
        int i10 = pKRTileListType.swigValue;
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }
}
