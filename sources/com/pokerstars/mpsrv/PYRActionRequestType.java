package com.pokerstars.mpsrv;

public enum PYRActionRequestType {
    PYRA_NoActionRequired((String) 0),
    PYRA_AccountRevalidation((String) 1),
    PYRA_SelfExcludedNotice((String) 2),
    PYRA_EmailValidation((String) 3),
    PYRA_EULA((String) 4),
    PYRA_PendingFunds((String) 5),
    PYRA_RealMoneyForm((String) 6),
    PYRA_ChangePassword((String) 7),
    PYRA_Message((String) 8),
    PYRA_MigrationWizard((String) 10),
    PYRA_CasinoLimitSettings((String) 11),
    PYRA_CasinoSessionReminderSettings((String) 12),
    PYRA_SelfExclusionForceCashout((String) 13),
    PYRA_ForceCashout((String) 14),
    PYRA_GeoIpError((String) 15),
    PYRA_Relogin((String) 16),
    PYRA_LifeTimeDepositLimitDialog((String) 17),
    PYRA_ForceClientLogout((String) 18),
    PYRA_AdminInfoMessage((String) 19),
    PYRA_ConfirmLimits((String) 20),
    PYRA_DocumentVerification((String) 21),
    PYRA_WebMigration((String) 23),
    PYRA_SMS_Validation((String) 24),
    PYRA_WeakPassword((String) 25),
    PYRA_AccountStrongAuth((String) 26),
    PYRA_AgeVerification((String) 27),
    PYRA_CvlNotification((String) 28),
    PYRA_RGReminder((String) 29),
    PYRA_DataIntegrityCheck((String) 30),
    PYRA_MigrationWithAccountCreation((String) 31),
    PYRA_ForceAccountCreation((String) 32),
    PYRA_MigrationDownload((String) 33),
    PYRA_ReactivateDormantAccount((String) 34),
    PYRA_BannedByRegualator((String) 35),
    PYRA_ConfirmAccountDetails((String) 36),
    PYRA_ValueProposition((String) 37),
    PYRA_CompleteAccountVerification((String) 38),
    PYRA_ShowRAMViaGenericMode((String) 39),
    PYRA_AMLVerified((String) 40),
    PYRA_AccountSummary((String) 41),
    PYRA_PreventLogin((String) 42),
    PYRA_LogoutAndShowMessage((String) 43),
    PYRA_ShowSWViaGenericMode((String) 44),
    PYRA_SENotification((String) 45),
    PYRA_ChangePasswordReminder((String) 46),
    PYRA_VerifyWithdrawalMethod((String) 47),
    PYRA_ShowUkaYoungUserDialog((String) 48),
    PYRA_ShowReinstateDialog((String) 49),
    PYRA_LugasActiveNotification((String) 50);
    
    private final int swigValue;

    private static class SwigNext {
        /* access modifiers changed from: private */
        public static int next;

        private SwigNext() {
        }
    }

    public static PYRActionRequestType swigToEnum(int i10) {
        PYRActionRequestType[] pYRActionRequestTypeArr = (PYRActionRequestType[]) PYRActionRequestType.class.getEnumConstants();
        for (PYRActionRequestType pYRActionRequestType : pYRActionRequestTypeArr) {
            if (pYRActionRequestType.swigValue == i10) {
                return pYRActionRequestType;
            }
        }
        return pYRActionRequestTypeArr[0];
    }

    public final int swigValue() {
        return this.swigValue;
    }

    private PYRActionRequestType(int i10) {
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }

    private PYRActionRequestType(PYRActionRequestType pYRActionRequestType) {
        int i10 = pYRActionRequestType.swigValue;
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }
}
