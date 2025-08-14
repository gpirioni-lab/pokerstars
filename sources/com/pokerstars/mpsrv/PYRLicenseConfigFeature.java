package com.pokerstars.mpsrv;

public enum PYRLicenseConfigFeature {
    PYRLCF_None((String) 0),
    PYRLCF_RSAEncryption((String) 1),
    PYRLCF_SelfExclusionForceCashout((String) 2),
    PYRLCF_ShowLastLoginInfo((String) 3),
    PYRLCF_LifeTimeDepositLimit((String) 4),
    PYRLCF_ForceCasinoReminderSettings((String) 5),
    PYRLCF_HasLastLoginIp((String) 6),
    PYRLCF_CanChangeTimeZone((String) 7),
    PYRLCF_IsPlayMoneyOnly((String) 8),
    PYRLCF_HasCasinoSessionReminder((String) 9),
    PYRLCF_HasFastDeposit((String) 10),
    PYRLCF_HasBonusesAndRewards((String) 11),
    PYRLCF_ShowMigrationMessageForNewUser((String) 12),
    PYRLCF_ShowCreateAccountMarketingOptIn((String) 13),
    PYRLCF_ShowSessionTimeOnLogout((String) 14),
    PYRLCF_ShowSessionMoneyInPlay((String) 15),
    PYRLCF_ShowSessionWinLost((String) 16),
    PYRLCF_ShowSessionWinnings((String) 17),
    PYRLCF_ShowGamblingProblemWarning((String) 18),
    PYRLCF_ShowGamingSessionMessage((String) 19),
    PYRLCF_ShowAccountHistoryStatement((String) 20),
    PYRLCF_ShowRSAManagement((String) 21),
    PYRLCF_ShowGDPRConfirmStateNotRestricted((String) 22),
    PYRLCF_ShowBonusTermsAndConditions((String) 23),
    PYRLCF_ShowSessionPastYearWinLoss((String) 24),
    PYRLCF_ShowSpendLimit((String) 25),
    PYRLCF_ContactOperatorSupport((String) 26),
    PYRLCF_ShowGameSummary((String) 27),
    PYRLCF_DoNotUsePhaseWordForFlight((String) 28),
    PYRLCF_ShowSessionTimer((String) 29),
    PYRLCF_ShowServerTime((String) 30),
    PYRLCF_ShowSessionReminderMessage((String) 31),
    PYRLCF_ShowRestrictVolumeOfBets((String) 32),
    PYRLCF_ShowRestrictNumberOfLogins((String) 33),
    PYRLCF_ShowSessionSummaryNotification((String) 34),
    PYRLCF_DeprecatedCheckGreekUserLegalAge((String) 35),
    PYRLCF_ShowDepositLimits((String) 36),
    PYRLCF_BuyInLimitEx((String) 37),
    PYRLCF_DepositLimitEx((String) 38),
    PYRLCF_TaxEvents((String) 39),
    PYRLCF_AutomaticWithdrawalLimit((String) 40),
    PYRLCF_NewUkAgeVerificationFlow((String) 41),
    PYRLCF_Using7DayAccumlatedLimits((String) 42),
    PYRLCF_LimitedConnectionOnMigration((String) 43),
    PYRLCF_DisablePropSubscrByDefault((String) 44),
    PYRLCF_CheckLogoutInfo((String) 45),
    PYRLCF_HasCashierUserInfo((String) 46),
    PYRLCF_ShowLastIp((String) 47),
    PYRLCF_ShowRestrictPlayingTimeExtended((String) 48),
    PYRLCF_ShowRestrictLossLimit((String) 49),
    PYRLCF_ShowPokerLimit((String) 50),
    PYRLCF_ShowWinLostDetailsInSessionReminder((String) 51),
    PYRLCF_GermanUsersPanicButtonVisible((String) 52),
    PYRLCF_ShowValidateAVC((String) 54),
    PYRLCF_Show24HoursSessionReminder((String) 55),
    PYRLCF_ShowRestrictTimeBetweenLogins((String) 56),
    PYRLCF_ShowRestrictDailyLoginTime((String) 57),
    PYRLCF_ShowLoginLimitTimer((String) 58),
    PYRLCF_HasLoginDateOfBirthExtra((String) 59),
    PYRLCF_UseScopedAppSettings((String) 60),
    PYRLCF_WebLogin((String) 61),
    PYRLCF_SwissWebScreens((String) 62),
    PYRLCF_PopulationRegister((String) 63),
    PYRLCF_PlayerLimitsReminder((String) 64),
    PYRLCF_SessionStatus((String) 65),
    PYRLCF_WeeklyMonthlyDailyLoginLimit((String) 66),
    PYRLCF_StrongChangePassword((String) 67),
    PYRLCF_ShowMsgOnSELogout((String) 68),
    PYRLCF_ShowSWBlockLogin((String) 69),
    PYRLCF_DailyDepositLimit((String) 70),
    PYRLCF_WeeklyDepositLimit((String) 71),
    PYRLCF_MonthlyDepositLimit((String) 72),
    PYRLCF_RMFDepositLimit((String) 73),
    PYRLCF_IDScanOnAccountValidation((String) 74),
    PYRLCF_NetDepositLimit((String) 75),
    PYRLCF_MitId((String) 76),
    PYRLCF_CNP((String) 77),
    PYRLCF_RMFExternalValidation((String) 78),
    PYRLCF_RMFPlaceOfBirthInfo((String) 79),
    PYRLCF_RMFPlaceOfBirthInfoShort((String) 80),
    PYRLCF_RMFDocumentInfo((String) 81),
    PYRLCF_ShowAccValEventFromRegulator((String) 82),
    PYRLCF_ShowDocumentExpiryDate((String) 83),
    PYRLCF_NoIssuingAuthorityInDocuments((String) 84),
    PYRLCF_FiscalCode((String) 85),
    PYRLCF_WinsLossesInfoOnLogin((String) 86),
    PYRLCF_ReportPlayerInactivityTimeout((String) 87),
    PYRLCF_LogoutWhenBanned((String) 88),
    PYRLCF_NationalDocument((String) 89),
    PYRLCF_StarsWebPeriodicSessionReminder((String) 90);
    
    private final int swigValue;

    private static class SwigNext {
        /* access modifiers changed from: private */
        public static int next;

        private SwigNext() {
        }
    }

    public static PYRLicenseConfigFeature swigToEnum(int i10) {
        PYRLicenseConfigFeature[] pYRLicenseConfigFeatureArr = (PYRLicenseConfigFeature[]) PYRLicenseConfigFeature.class.getEnumConstants();
        for (PYRLicenseConfigFeature pYRLicenseConfigFeature : pYRLicenseConfigFeatureArr) {
            if (pYRLicenseConfigFeature.swigValue == i10) {
                return pYRLicenseConfigFeature;
            }
        }
        return pYRLicenseConfigFeatureArr[0];
    }

    public final int swigValue() {
        return this.swigValue;
    }

    private PYRLicenseConfigFeature(int i10) {
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }

    private PYRLicenseConfigFeature(PYRLicenseConfigFeature pYRLicenseConfigFeature) {
        int i10 = pYRLicenseConfigFeature.swigValue;
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }
}
