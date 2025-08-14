package com.pokerstars.mpsrv;

import com.plaid.internal.f;

public enum PYRUserPrivileges {
    PYRPRV_Play((String) 1),
    PYRPRV_Chat((String) 2),
    PYRPRV_ShowImage((String) 3),
    PYRPRV_ChangeImage((String) 4),
    PYRPRV_TimeoutAllIn((String) 5),
    PYRPRV_NoMailList((String) 6),
    PYRPRV_DontShowWhere((String) 7),
    PYRPRV_Admin((String) 8),
    PYRPRV_Duplicate((String) 9),
    PYRPRV_BonusAfterCashout((String) 10),
    PYRPRV_ChatMask1((String) 11),
    PYRPRV_ChatMask2((String) 12),
    PYRPRV_ChatMask3((String) 13),
    PYRPRV_Vip((String) 14),
    PYRPRV_EarlyCashout((String) 15),
    PYRPRV_NoAutoBan((String) 16),
    PYRPRV_HighRoller((String) 17),
    PYRPRV_TransferVerified((String) 18),
    PYRPRV_HidePersonalInfo((String) 19),
    PYRPRV_RollbackOverride((String) 20),
    PYRPRV_RequestTourn((String) 21),
    PYRPRV_NoCityChange((String) 22),
    PYRPRV_TMoneyTrader((String) 23),
    PYRPRV_VipTest((String) 24),
    PYRPRV_SuperHighRoller((String) 25),
    PYRPRV_DoNotSendTournWinnerEmail((String) 26),
    PYRPRV_SelfExcluded((String) 27),
    PYRPRV_TestCashier((String) 28),
    PYRPRV_InstaClearCashout((String) 29),
    PYRPRV_NotSpendUncleared((String) 30),
    PYRPRV_BypassVelocityControl((String) 31),
    PYRPRV_NoBanByCountry((String) 32),
    PYRPRV_HideUserInfo((String) 33),
    PYRPRV_NotQualifiedFirstTransfer((String) 34),
    PYRPRV_ShowVipStatusToOthers((String) 35),
    PYRPRV_CannotSendTransfer((String) 36),
    PYRPRV_CannotReceiveTransfer((String) 37),
    PYRPRV_IgnoreMicroTransfers((String) 38),
    PYRPRV_Reserved6((String) 39),
    PYRPRV_Reserved7((String) 40),
    PYRPRV_TransferAffiliate((String) 41),
    PYRPRV_PSRelated((String) 42),
    PYRPRV_CanRegisterMCTourns((String) 43),
    PYRPRV_CannotAddCurrencyAccount((String) 44),
    PYRPRV_MultiCurrBetaTester((String) 45),
    PYRPRV_AffiliateDoNotPay((String) 46),
    PYRPRV_TeamPro((String) 47),
    PYRPRV_NoSelfPLI((String) 48),
    PYRPRV_PermanentClosuse((String) 49),
    PYRPRV_ExcludeStellarReward((String) 50),
    PYRPRV_OneTimeBypassConvLimits((String) 51),
    PYRPRV_HeadsUpTablesNotAllowed((String) 52),
    PYRPRV_ShowNoChatTooltip((String) 53),
    PYRPRV_NoHighRiskRestriction((String) 54),
    PYRPRV_AlwaysHighRiskRestriction((String) 55),
    PYRPRV_ExemptFrom3DSecure((String) 56),
    PYRPRV_BypassIpBlocking((String) 57),
    PYRPRV_BetaTester((String) 58),
    PYRPRV_CannotJoinHGClub((String) 59),
    PYRPRV_CannotCreateHGClub((String) 60),
    PYRPRV_HGShadowFounder((String) 61),
    PYRPRV_HGNoEmails((String) 62),
    PYRPRV_SafeDepositMode((String) 63),
    PYRPRV_NoTableLimitIncrease((String) 64),
    PYRPRV_NoTournLimitIncrease((String) 65),
    PYRPRV_NoDepositLimitIncrease((String) 66),
    PYRPRV_MobileMarketingMessages((String) 67),
    PYRPRV_NoFastDeposit((String) 68),
    PYRPRV_LinkEmailToAccount((String) 69),
    PYRPRV_ChatMask4((String) 70),
    PYRPRV_ChatMask5((String) 71),
    PYRPRV_ChatMask6((String) 72),
    PYRPRV_Unused1((String) 73),
    PYRPRV_DontShowPersonalInfo((String) 74),
    PYRPRV_Unused2((String) 75),
    PYRPRV_NoPotLimitOmahaCashGames((String) 76),
    PYRPRV_NoZoomGames((String) 77),
    PYRPRV_NoHeadsUpSitNGo((String) 78),
    PYRPRV_NoHyperTurboSitNGo((String) 79),
    PYRPRV_SuspendRM((String) 80),
    PYRPRV_NoSMSPasswordReset((String) 81),
    PYRPRV_NoAutomatedUnregister((String) 82),
    PYRPRV_HideMobileIconToOthers((String) 83),
    PYRPRV_BizAccount((String) 84),
    PYRPRV_NoAutoImageChange((String) 85),
    PYRPRV_AffiliateDNPP((String) 86),
    PYRPRV_AffiliateDNPC((String) 87),
    PYRPRV_NoLiveAssistance((String) 88),
    PYRPRV_NoSagTourns((String) 89),
    PYRPRV_NoCasinoLimitIncrease((String) 90),
    PYRPRV_NoCasinoPlay((String) 91),
    PYRPRV_NoPwdChangeReminder((String) 92),
    PYRPRV_NoSetupCQPrompt((String) 93),
    PYRPRV_NjTesting((String) 94),
    PYRPRV_ChatTempBannedByACM((String) 95),
    PYRPRV_Unused3((String) 96),
    PYRPRV_NoMailListPoker((String) 97),
    PYRPRV_NoMailListCasino((String) 98),
    PYRPRV_NoMailListSports((String) 99),
    PYRPRV_NoSportsLimitIncrease((String) 100),
    PYRPRV_NoSportsPlay((String) 101),
    PYRPRV_NoHTML5Client((String) 102),
    PYRPRV_NoLeaderBoard((String) 103),
    PYRPRV_NoSurveyInvites((String) 104),
    PYRPRV_FppBundles((String) 105),
    PYRPRV_CasinoVIP((String) 106),
    PYRPRV_NoDFSPlay((String) 107),
    PYRPRV_Unused4((String) 108),
    PYRPRV_Unused5((String) 109),
    PYRPRV_NoCashoutCancellation((String) 110),
    PYRPRV_SportsVip((String) 111),
    PYRPRV_NoSuggestedDeposit((String) 112),
    PYRPRV_NoUpsell((String) 113),
    PYRPRV_NoSportsBonus((String) 114),
    PYRPRV_PokerPremiumPlayer((String) 115),
    PYRPRV_CasinoPremiumPlayer((String) 116),
    PYRPRV_SportsPremiumPlayer((String) 117),
    PYRPRV_BadBeatCutoff((String) 118),
    PYRPRV_NoKOTourns((String) 119),
    PYRPRV_PMPremiumPlayer((String) 120),
    PYRPRV_BypassNAC2((String) 121),
    PYRPRV_BlockPMPurchase((String) 122),
    PYRPRV_DoNotPayBonus((String) 123),
    PYRPRV_BypassMAAAutoActions((String) 124),
    PYRPRV_NoPowerUpPlay((String) 125),
    PYRPRV_IncidentReportFiled((String) 126),
    PYRPRV_NoSportLiveAlert((String) 127),
    PYRPRV_NoUnfoldCashGames((String) 128),
    PYRPRV_BypassOTP((String) 129),
    PYRPRV_NoAllInCashout((String) 130),
    PYRPRV_NoSideBets((String) 131),
    PYRPRV_PspcDisplay((String) 132),
    PYRPRV_StaffPlayAccount((String) 133),
    PYRPRV_SportTrader((String) 134),
    PYRPRV_UsesCompetitor((String) 135),
    PYRPRV_NoWithdrawal((String) 136),
    PYRPRV_ExtRegulator((String) 137),
    PYRPRV_NoPlayTimeIncrease((String) 138),
    PYRPRV_NoLossLimitIncrease((String) 139),
    PYRPRV_NoEwlSportsPlay((String) f.SDK_ASSET_ICON_ALERT_ERROR_RED_VALUE);
    
    private final int swigValue;

    private static class SwigNext {
        /* access modifiers changed from: private */
        public static int next;

        private SwigNext() {
        }
    }

    public static PYRUserPrivileges swigToEnum(int i10) {
        PYRUserPrivileges[] pYRUserPrivilegesArr = (PYRUserPrivileges[]) PYRUserPrivileges.class.getEnumConstants();
        for (PYRUserPrivileges pYRUserPrivileges : pYRUserPrivilegesArr) {
            if (pYRUserPrivileges.swigValue == i10) {
                return pYRUserPrivileges;
            }
        }
        return pYRUserPrivilegesArr[0];
    }

    public final int swigValue() {
        return this.swigValue;
    }

    private PYRUserPrivileges(int i10) {
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }

    private PYRUserPrivileges(PYRUserPrivileges pYRUserPrivileges) {
        int i10 = pYRUserPrivileges.swigValue;
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }
}
