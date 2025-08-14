package com.pokerstars.mpsrv;

import com.plaid.internal.f;

public enum PYRUserFlags {
    PYRFLG_EmailVerified((String) 1),
    PYRFLG_NickNameChecked((String) 2),
    PYRFLG_ImageChecked((String) 3),
    PYRFLG_RealMoneyOk((String) 4),
    PYRFLG_CashBanned((String) 5),
    PYRFLG_AccountClosed((String) 6),
    PYRFLG_EmailBounced((String) 7),
    PYRFLG_IsAffiliate((String) 8),
    PYRFLG_FirstDeposit((String) 9),
    PYRFLG_Unused1((String) 10),
    PYRFLG_BarredForReturn((String) 11),
    PYRFLG_HasRelated((String) 12),
    PYRFLG_AgeVerified((String) 13),
    PYRFLG_UsedSelfExclusion((String) 14),
    PYRFLG_HasMrmcAccount((String) 15),
    PYRFLG_HasWireAccount((String) 16),
    PYRFLG_HasIndividualLimits((String) 17),
    PYRFLG_HasUnclearedDeposits((String) 18),
    PYRFLG_IntelliPokerRegistered((String) 19),
    PYRFLG_RMPlayerDepositTransfer((String) 20),
    PYRFLG_AuthVerified((String) 21),
    PYRFLG_HoldCashout((String) 22),
    PYRFLG_HasFirstTransfer((String) 23),
    PYRFLG_IpAddrIsExempt((String) 24),
    PYRFLG_HasTableLimit((String) 25),
    PYRFLG_HasNonUsdAccount((String) 26),
    PYRFLG_RsaRequired((String) 27),
    PYRFLG_InGracePeriod_obsolete((String) 28),
    PYRFLG_PastGracePeriod_obsolete((String) 29),
    PYRFLG_PspRequired((String) 30),
    PYRFLG_LimitedLogin((String) 31),
    PYRFLG_Unused2((String) 32),
    PYRFLG_PspGenerated((String) 33),
    PYRFLG_RsaActivated((String) 34),
    PYRFLG_AccountConverted((String) 35),
    PYRFLG_HasNonPmBalance((String) 36),
    PYRFLG_AutoConvertBuyIn((String) 37),
    PYRFLG_AutoConvertWinnings((String) 38),
    PYRFLG_HasSuperRelated((String) 39),
    PYRFLG_HasTournLimit((String) 40),
    PYRFLG_NeedWelcomeEmail((String) 41),
    PYRFLG_HasPlayingTimeLimit((String) 42),
    PYRFLG_VerifiedByRegulator_NEVER_USED((String) 43),
    PYRFLG_PlayingTimeLimitReached((String) 44),
    PYRFLG_PepWatchScreenedAndValid((String) 45),
    PYRFLG_HomeGamesPlayer((String) 46),
    PYRFLG_PlayedRMGame((String) 47),
    PYRFLG_HasPendingGameLimit((String) 48),
    PYRFLG_MobileVerified((String) 49),
    PYRFLG_HasActiveFastDeposit((String) 50),
    PYRFLG_ItKeepRmMoneyOk((String) 51),
    PYRFLG_AdminCreatedAcct((String) 52),
    PYRFLG_HasRmNokHeldDeposit((String) 53),
    PYRFLG_LicenseVersionMask1((String) 54),
    PYRFLG_LicenseVersionMask2((String) 55),
    PYRFLG_HasTTicketsTotalCalculated((String) 56),
    PYRFLG_ItSuspendedClosed((String) 57),
    PYRFLG_HasPendingDepositLimit((String) 58),
    PYRFLG_SubsequentAccount((String) 59),
    PYRFLG_UserIsArchived((String) 60),
    PYRFLG_BannedByRegulator((String) 61),
    PYRFLG_VppMinimumEarnedInternal((String) 62),
    PYRFLG_SmsValidationForNewInstallId((String) 63),
    PYRFLG_NewInstallIdForSmsDetected((String) 64),
    PYRFLG_AffiliatePaid((String) 65),
    PYRFLG_HasFullTiltPairedAccount((String) 66),
    PYRFLG_SmsMarketingFlag((String) 67),
    PYRFLG_NoSMSPasswordReset((String) 68),
    PYRFLG_GuestAccount((String) 69),
    PYRFLG_HasDepositAttempt((String) 70),
    PYRFLG_BoughtPMchips((String) 71),
    PYRFLG_StrongAuthReqd((String) 72),
    PYRFLG_NoLoginEmailNotification((String) 73),
    PYRFLG_HasBuyinLimitEx((String) 74),
    PYRFLG_UserHasDummyEmail((String) 75),
    PYRFLG_HasCasinoGameLimit((String) 76),
    PYRFLG_PlayedRMCasinoGame((String) 77),
    PYRFLG_HasChallengeQuestions((String) 78),
    PYRFLG_DormantByAutomation((String) 79),
    PYRFLG_AccountRevalidationReqd((String) 80),
    PYRFLG_HasSportsStakeLimit((String) 81),
    PYRFLG_EmailAutoValidated((String) 82),
    PYRFLG_EmailAlwaysValidate((String) 83),
    PYRFLG_EmailUnauthorized((String) 84),
    PYRFLG_AutoAddress((String) 85),
    PYRFLG_HideCasinoGames((String) 86),
    PYRFLG_CreatedFromVirtualMachine((String) 87),
    PYRFLG_DormantAccount((String) 88),
    PYRFLG_Obsolete((String) 89),
    PYRFLG_HasSportsAccumulatedLimit((String) 90),
    PYRFLG_RateMobileApp((String) 91),
    PYRFLG_HasPokerDuelLimit((String) 92),
    PYRFLG_DfsFirstUsage((String) 93),
    PYRFLG_FppOneTime2016Increase((String) 94),
    PYRFLG_NemIdAuthenticated((String) 95),
    PYRFLG_Unused3((String) 96),
    PYRFLG_FtConversionDone((String) 97),
    PYRFLG_FtKYCTrustedUser((String) 98),
    PYRFLG_FirstSportsBetUser((String) 99),
    PYRFLG_HasExtendedRelated((String) 100),
    PYRFLG_HasRollbackHistoryCalculated((String) 101),
    PYRFLG_HasRollbackHistory((String) 102),
    PYRFLG_CustomerDueDiligence((String) 103),
    PYRFLG_HadValidatedPaymentMethod((String) 104),
    PYRFLG_HasLossLimit((String) 105),
    PYRFLG_HasSpendLimit((String) 106),
    PYRFLG_HasSportsLossLimit((String) 107),
    PYRFLG_HasSportsSpendLimit((String) 108),
    PYRFLG_HasLoginTotalLimit((String) 109),
    PYRFLG_CvlOptedIn((String) 110),
    PYRFLG_CvlExcluded((String) 111),
    PYRFLG_FiscalCodeVerified((String) 112),
    PYRFLG_LicenseMobileVerified((String) 113),
    PYRFLG_TempPINFromFailedLogins((String) 114),
    PYRFLG_RegisteredInRegulator((String) 115),
    PYRFLG_GDPRready((String) 116),
    PYRFLG_TempPINFromNewDevice((String) 117),
    PYRFLG_KYCCompleted((String) 118),
    PYRFLG_FraudulentAccount((String) 119),
    PYRFLG_TempPINFromAdminMassAssign((String) 120),
    PYRFLG_GenerateTempPinOnEachLogin((String) 121),
    PYRFLG_PlayedRmLiveCasinoGame((String) 122),
    PYRFLG_AcctCreatedByPerfectPick((String) 123),
    PYRFLG_MarketBlackList((String) 124),
    PYRFLG_HasLoginCoolOffLimit((String) 125),
    PYRFLG_HasSideBetsLimit((String) 126),
    PYRFLG_Security3DSTrigger((String) 127),
    PYRFLG_OccupationVerified((String) 128),
    PYRFLG_PwdResetCodeGenerated((String) 129),
    PYRFLG_LoginBlockedGeoIpRule((String) 130),
    PYRFLG_ValuePropMessageDisplayed((String) 131),
    PYRFLG_AntiMoneyLaundryVerified((String) 132),
    PYRFLG_AmlDocsInProgress((String) 133),
    PYRFLG_AmlSuspended((String) 134),
    PYRFLG_AmlDepositThresholdReached((String) 135),
    PYRFLG_HasLongSessionCoolOffLimit((String) 136),
    PYRFLG_ShowAMLVerifiedModal((String) 137),
    PYRFLG_ShowSelfExclusionExpiredDialog((String) 138),
    PYRFLG_PermanentBlacklisted((String) 139),
    PYRFLG_IdVerified((String) f.SDK_ASSET_ICON_ALERT_ERROR_RED_VALUE),
    PYRFLG_LivenessVerified((String) f.SDK_ASSET_CONNECTIVITY_DOWN_ILLUSTRATION_VALUE),
    PYRFLG_AutoAcceptPriceChanges((String) 142),
    PYRFLG_KycRequired((String) f.SDK_ASSET_ICON_ALERT_ERROR_BLACK_VALUE),
    PYRFLG_VerifiedForMarketing((String) f.SDK_ASSET_ILLUSTRATION_PLAID_OVERLAY_BANK_VALUE),
    PYRFLG_HasPsExLossLimit((String) f.SDK_ASSET_ILLUSTRATION_PLAID_OVERLAY_ACCOUNT_VALUE),
    PYRFLG_HasNetDepositLimit((String) f.SDK_ASSET_ILLUSTRATION_PLAID_OVERLAY_PERSON_VALUE),
    PYRFLG_EverHadElevatedRiskLevel((String) f.SDK_ASSET_HEADER_UNDER_CONSTRUCTION_VALUE),
    PYRFLG_HasEwlActivity((String) f.SDK_ASSET_ICON_CHECKMARK_GREEN_SQUARE_CASH_VALUE),
    PYRFLG_AddressVerified((String) f.SDK_ASSET_ILLUSTRATION_SDK_EMPTY_SVG_VALUE),
    PYRFLG_IntensiveGaming((String) f.SDK_ASSET_ILLUSTRATION_SDK_NAVBAR_PLAID_LOGO_VALUE),
    PYRFLG_PendingAccountReinstate((String) 151),
    PYRFLG_PromoBanCoolOffPeriodActive((String) 152);
    
    private final int swigValue;

    private static class SwigNext {
        /* access modifiers changed from: private */
        public static int next;

        private SwigNext() {
        }
    }

    public static PYRUserFlags swigToEnum(int i10) {
        PYRUserFlags[] pYRUserFlagsArr = (PYRUserFlags[]) PYRUserFlags.class.getEnumConstants();
        for (PYRUserFlags pYRUserFlags : pYRUserFlagsArr) {
            if (pYRUserFlags.swigValue == i10) {
                return pYRUserFlags;
            }
        }
        return pYRUserFlagsArr[0];
    }

    public final int swigValue() {
        return this.swigValue;
    }

    private PYRUserFlags(int i10) {
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }

    private PYRUserFlags(PYRUserFlags pYRUserFlags) {
        int i10 = pYRUserFlags.swigValue;
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }
}
