package com.pokerstars.mpbba.api.components;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.pokerstars.mpbba.impl.components.StarsWebBonusesContainer;
import com.pokerstars.mpbba.impl.components.WebComponentsConstants;
import com.pokerstars.mpbba.mpbbaConstants;
import com.pokerstars.mpsrv.PYRSwissURLType;

public class WebComponentsEnums {

    public enum RamOnCloseActions {
        NONE,
        UPDATE_USER_INFO,
        RESUME_LOGOUT
    }

    public enum StarsRewardsWidgetMode {
        LOBBY("MPA3"),
        BAR("BAR"),
        DETAILS("DETAILS");
        
        private final String param;

        private StarsRewardsWidgetMode(String str) {
            this.param = str;
        }

        public String getParam() {
            return this.param;
        }
    }

    public enum WebBonusesMode {
        INSTANT_BONUSES("instant-bonuses", "TXTCLI_Instant_Bonuses", mpbbaConstants.PYRScreenId_BonusesPage, false),
        MINI_GAMES_TICKETS("mini-game-tickets", "TXTMOB_Prize_Game_Tickets", mpbbaConstants.PYRScreenId_MiniGameTickets, false),
        FREE_SPINS_BONUSES("free-spins-bonuses", "TXTCLI_Free_Spins", mpbbaConstants.PYRScreenId_SpinBonuses, false),
        RELEASE_BONUSES(StarsWebBonusesContainer.BONUSE_HOME_TAG, "TXTCLI_Bonuses", mpbbaConstants.PYRScreenId_ReleaseBonuses, true),
        SPORTS_BONUS_CASH("cashbonus", "TXTCLI_Sports_Bonus_Cash", mpbbaConstants.PYRScreenId_SportsBonusCash, true),
        SPORTS_FREE_BETS("ispfreebets", "TXTCLI_Free_Bets", mpbbaConstants.PYRScreenId_SportsFreeBets, true);
        
        private final String screenName;
        private final boolean supportSW;
        private final String tag;
        private final String titleTranslationTag;

        private WebBonusesMode(String str, String str2, String str3, boolean z10) {
            this.tag = str;
            this.titleTranslationTag = str2;
            this.screenName = str3;
            this.supportSW = z10;
        }

        public String getScreenName() {
            return this.screenName;
        }

        public String getTag() {
            return this.tag;
        }

        public String getTitleTranslationTag() {
            return this.titleTranslationTag;
        }

        public boolean isSupportSW() {
            return this.supportSW;
        }
    }

    public enum WebCashierMode {
        HOME("wc2fe_home", "swc_cashier", mpbbaConstants.PYRScreenId_Cashier2Home, r6),
        DEPOSIT("wc2fe_deposit", "swc_deposit", mpbbaConstants.PYRScreenId_Cashier2Deposit, PYRSwissURLType.PYRSUT_QuickDeposit),
        CASHOUT("wc2fe_cashout", "swc_withdrawal", mpbbaConstants.PYRScreenId_Cashier2Cashout, r6),
        BALANCES("wc2fe_balance", (int) null, mpbbaConstants.PYRScreenId_Cashier2Balances, r6),
        PLAYMONEY("wc2fe_playmoney", (int) null, mpbbaConstants.PYRScreenId_Cashier2PlayMoney, (String) null),
        BANK_ID_VALIDATION("open_bankid_validation", (int) null, mpbbaConstants.PYRScreenId_Cashier2BankIdValidation, (String) null),
        HISTORY("wc2fe_history", "swc_transaction_history", mpbbaConstants.PYRScreenId_Cashier2History, r8),
        MANAGE_CURRENCIES("wc2fe_manage_currencies", "swc_currency_management", mpbbaConstants.PYRScreenId_Cashier2ManageCurrencies, (String) null),
        R2D_DEPOSIT("", "swc_deposit", mpbbaConstants.PYRScreenId_Cashier2Deposit, (String) null),
        RM_FORM("web-real-money-form", (int) null, mpbbaConstants.PYRScreenId_RMF, (String) null);
        
        @NonNull
        final String screenName;
        @Nullable
        final String swResolverTag;
        @Nullable
        final PYRSwissURLType swissURLType;
        @NonNull
        final String token;

        private WebCashierMode(@NonNull String str, @Nullable String str2, @NonNull String str3, @Nullable PYRSwissURLType pYRSwissURLType) {
            this.token = str;
            this.swResolverTag = str2;
            this.screenName = str3;
            this.swissURLType = pYRSwissURLType;
        }

        @NonNull
        public String getScreenName() {
            return this.screenName;
        }

        @Nullable
        public String getSwResolverTag() {
            return this.swResolverTag;
        }

        @Nullable
        public PYRSwissURLType getSwissURLType() {
            return this.swissURLType;
        }

        @NonNull
        public String getToken() {
            return this.token;
        }
    }

    public enum WebRamMode {
        UNKNOWN("", (int) null, "", mpbbaConstants.PYRScreenId_Unknown, r7),
        PHONE_SETTINGS("phone", "/embedded/account/details/phone", "TXTCLI_Phone", mpbbaConstants.PYRScreenId_Phone, r7),
        ADDRESS_SETTINGS("address", "/embedded/account/details/address", "TXTCLI_Address", mpbbaConstants.PYRScreenId_Address, r7),
        EMAIL_SETTINGS("email", "/embedded/account/details/email", "TXTCLI_Email", mpbbaConstants.PYRScreenId_Email, r7),
        PASSWORD_SETTINGS("password", "TXTCLI_Password", mpbbaConstants.PYRScreenId_PasswordSettings, r6),
        STAR_PIN_SETTINGS("starsPin", "TXTCLI_PokerStars_PIN", mpbbaConstants.PYRScreenId_StarsPin, r6),
        LANGUAGE_SETTINGS("language", "TXTCLI_Language", mpbbaConstants.PYRScreenId_Language, r6),
        TIME_ZONE_SETTINGS("timezone", "TXTCLI_Time_Zone", mpbbaConstants.PYRScreenId_TimeZone, r6),
        PRIVACY_SETTINGS("privacy", "TXTCLI_Privacy", mpbbaConstants.PYRScreenId_Privacy, r6),
        COMMUNICATION_PREFS_SETTINGS("communication", "TXTCLI_Communication_Preferences", mpbbaConstants.PYRScreenId_CommunicationPrefs, PYRSwissURLType.PYRSUT_CommPreferences),
        MULTI_CURRENCY_SETTINGS("multiCurrency", "TXTCLI_Multi_Currency", mpbbaConstants.PYRScreenId_MultiCurrency, r6),
        STAR_CODE_SETTINGS("starCode", "TXTCLI_Star_Code", mpbbaConstants.PYRScreenId_StarCode, r6),
        PLAYING_HISTORY_SETTINGS("playingHistoryAudit", "TXTCLI_Playing_History", mpbbaConstants.PYRScreenId_PlayingHistory, r6),
        HAND_HISTORY_SETTINGS("handHistory", "TXTCLI_Hand_History", mpbbaConstants.PYRScreenId_HandHistory, r6),
        TOURNAMENT_HISTORY_SETTINGS("tourHistory", "TXTCLI_Tournament_History", mpbbaConstants.PYRScreenId_TournHistory, r6),
        TOURNAMENT_MONEY("tourMoney", "TXTCLI_Tournament_Money", mpbbaConstants.PYRScreenId_TournMoney, r6),
        ACCOUNT_HISTORY_SETTINGS("accountHistoryStatement", "TXTCLI_Account_History_Statement", mpbbaConstants.PYRScreenId_AccountHistoryStatement, r6),
        CASINO_GAME_HISTORY_SETTINGS("casinoHandHistory", "TXTCLI_Casino_Game_History", mpbbaConstants.PYRScreenId_CasinoGameHistory, r6),
        RESTRICT_DEPOSIT_LIMIT_SETTINGS("restrictDepositLimit", "TXTCLI_Restrict_Deposit_Limit", mpbbaConstants.PYRScreenId_RestrictDepositLimit, PYRSwissURLType.PYRSUT_DepositLimits),
        RESTRICT_SPEND_LIMIT_SETTINGS("restrictSpendLimit", "TXTCLI_Restrict_Spend_Limit", mpbbaConstants.PYRScreenId_RestrictSpendLimit, r6),
        RESTRICT_DEPOSIT_EXTENDED_SETTINGS("restrictDepositExtended", "TXTCLI_Restrict_Deposit_Limit", mpbbaConstants.PYRScreenId_RestrictDepositLimit, r6),
        SELF_EXCLUDE_SETTINGS("selfExclude", "TXTCLI_Take_A_Break_From_Playing", mpbbaConstants.PYRScreenId_SelfExclude, r30),
        SELF_EXCLUDE_24_HOURS_SETTINGS("selfExcludeSE24", "TXTCLI_Responsible_Gaming", mpbbaConstants.PYRScreenId_SelfExclude24Hours, r30),
        RESTRICT_CASINO_LIMIT_SETTINGS("restrictCasinoLimit", "TXTCLI_Restrict_Casino_Limit", mpbbaConstants.PYRScreenId_RestrictCasinoLimit, r6),
        RESTRICT_SPORT_LIMIT_SETTINGS("restrictSportsStateLimit", "TXTCLI_Restrict_Sports_Stake_Limit", mpbbaConstants.PYRScreenId_RestrictSportLimit, r6),
        RESTRICT_POKER_TABLE_LIMIT_SETTINGS("restrictPokerTableLimit", "TXTCLI_Restrict_Table_Limit", mpbbaConstants.PYRScreenId_RestrictPokerTableLimit, r6),
        RESTRICT_POKER_TOURNAMENT_BUY_IN_SETTINGS("restrictPokerTournamentBuyInLimit", "TXTCLI_Restrict_Tournament_Buy_In_Lim_ELL", mpbbaConstants.PYRScreenId_RestrictPokerTournamentBuyIn, r6),
        EULA_SETTINGS("eula", WebComponentsConstants.SW_EULA_PATH, "TXTMOB_Terms_of_Service", mpbbaConstants.PYRScreenId_Eula, r7),
        PENDING_FUNDS_SETTINGS("pendingFunds", "TXTCLI_Pending_Funds", mpbbaConstants.PYRScreenId_PendingFunds, r6),
        CHANGE_PASSWORD_SETTINGS("changeTmpPassword", "TXTCLI_Change_Password", mpbbaConstants.PYRScreenId_ChangePassword, r6),
        RESTRICT_CASINO_SESSION_REMINDER_SETTINGS("casinoSessionReminder", "TXTCLI_Casino_Session_Reminder", mpbbaConstants.PYRScreenId_RestrictCasinoSessionReminder, r6),
        CASINO_SESSION_REMINDER_SETTINGS_ACCOUNT("casinoSessionReminder", "TXTCLI_Casino_Session_Reminder", mpbbaConstants.PYRScreenId_RestrictCasinoSessionReminderAccount, r6),
        RESTRICT_CASINO_SESSION_REMINDER_SETTINGS_PA("casinoSessionReminder", "TXTCLI_Session_Reminder", mpbbaConstants.PYRScreenId_RestrictCasinoSessionReminder, r6),
        ACCOUNT_REAUTHENTICATION_SETTINGS("reAuth", "TXTMOB_Authentication_Needed", mpbbaConstants.PYRScreenId_AccountReauthentication, r6),
        SIGN_UP("join", "TXTCLI_Sign_Up", mpbbaConstants.PYRScreenId_SignUp, r6),
        FORGOT_PASSWORD("forgot", "TXTCLI_Forgot_Password", mpbbaConstants.PYRScreenId_ForgotPassword, r6),
        LOGIN_LIMIT("loginLimit", "TXTCLI_Approve_Responsible_Gaming_Lim_ELL", mpbbaConstants.PYRScreenId_LoginLimit, r6),
        WEAK_PASSWORD("passwordESRM", "TXTCLI_Change_Password", mpbbaConstants.PYRScreenId_WeakPassword, r6),
        AAMS("aams", "TXTCLI_AAMS_History", mpbbaConstants.PYRScreenId_Aams, r6),
        SEVEN_DAYS_ACCUMULATED_BUY_IN_LIMIT("betLimit", "", mpbbaConstants.PYRScreenId_SevenDaysAccumulatedBuyInLimit, r6),
        RSA_SECURITY_TOKEN("rsa", "TXTCLI_RSA_Security_Token", mpbbaConstants.PYRScreenId_RsaSecurityToken, r6),
        CHEST_NOTIFICATION("multiPurposeChests", "TXTCLI_Chest_Announcement", mpbbaConstants.PYRScreenId_ChestNotification, r6),
        AUTOMATIC_WITHDRAW_LIMIT("spendingLimit", "TXTCLI_Automatic_Withdrawal_Limit", mpbbaConstants.PYRScreenId_AutomaticWithdrawLimit, r6),
        RESTRICT_PLAYING_TIME("restrictPlayingTime", "TXTCLI_Restrict_Playing_Time", mpbbaConstants.PYRScreenId_RestrictPlayingTime, r6),
        RESTRICT_MAX_PLAYING_TIME("restrictLoginTimes", "TXTCLI_Restrict_Login_time", mpbbaConstants.PYRScreenId_RestrictMaxPlayingTime, r6),
        ACCUMULATED_BUYIN_LIMITS("buyInLimits", "", mpbbaConstants.PYRScreenId_AccumulatedBuyInLimits, r6),
        ONE_TIME_PIN("oneTimePin", "TXTCLI_One_Time_PIN", mpbbaConstants.PYRScreenId_OneTimePin, r6),
        SESSION_SUMMARY_NOTIFICATION_SETTING("sessionSummaryNotificationSetting", "TXTCLI_Session_Summary_Notification", mpbbaConstants.PYRScreenId_SessionSummaryNotificationSetting, r6),
        SMS_VALIDATION("smsValidation", "TXTCLI_SMS_Validation", mpbbaConstants.PYRScreenId_SmsValidation, r6),
        TAX_EVENTS("taxEvents", "TXTCLI_My_Tax_Events", mpbbaConstants.PYRScreenId_TaxEvents, r6),
        LOGIN_SECURITY_SETTINGS("loginSec", "TXTCLI_Login_Security_Settings", mpbbaConstants.PYRScreenId_LoginSecuritySettings, r6),
        RESPONSIBLE_GAMING_HISTORY_AUDIT("responsibleGamingHistoryAudit", "TXTCLI_Responsible_Gaming_History_Aud_ELL", mpbbaConstants.PYRScreenId_ResponsibleGamingHistoryAudit, r6),
        DEPOSIT_THRESHOLD("depositThreshold", "TXTCLI_Initial_Acknowledgement_Reques_ELL", mpbbaConstants.PYRScreenId_DepositThreshold, r6),
        AVC_REMINDER_ON_LOGIN("avc", "TXTCLI_AVC_code_validation", mpbbaConstants.PYRScreenId_AVCReminderOnLogin, r6),
        AVC_REMINDER_ON_LOGOUT("avc", "TXTCLI_AVC_code_validation", mpbbaConstants.PYRScreenId_AVCReminderOnLogout, r6),
        RESTRICT_WITHDRAWAL_CANCELLATION("restrictWithdrawalCancellation", "TXTCLI_Restrict_Cashout_Cancellation", mpbbaConstants.PYRScreenId_RestrictWithdrawalCancellation, r6),
        CVL_NOTIFICATION("tierUpDownChest", "", mpbbaConstants.PYRScreenId_CvlNotification, r6),
        RESTRICT_VOLUME_OF_BETS("restrictVolume", "TXTCLI_Restrict_Volume_of_Bets_X_Net__ELL", mpbbaConstants.PYRScreenId_RestrictVolumeOfBets, r6),
        RESTRICT_NUMBER_OF_LOGINS("restrictAccount", "TXTCLI_Restrict_Number_of_Logins", mpbbaConstants.PYRScreenId_RestrictLoginLimits, r6),
        EMAIL_VERIFICATION("validateEmail", "TXTCLI_Confirm_your_email", mpbbaConstants.PYRScreenId_EmailVerification, r6),
        LOGIN_HISTORY("loginHistory", "TXTCLI_Login_History", mpbbaConstants.PYRScreenId_LoginHistory, r6),
        CONNECTED_ACCOUNTS("connectedAccounts", "TXTCLI_Connected_Accounts", mpbbaConstants.PYRScreenId_ConnectedAccounts, r6),
        CONFIRM_ACCOUNT_DETAILS("confirmAccountDetails", "TXTCLI_Your_Account_Details", mpbbaConstants.PYRScreenId_ConfirmAccountDetails, r6),
        VALUE_PROPOSITION("displayValueProposition", "TXTCLI_Self_Exclusion", mpbbaConstants.PYRScreenId_ValueProposition, r30),
        QUICK_ACCOUNT_CREATION("quickAccountCreation", "", mpbbaConstants.PYRScreenId_QuickAccountCreation, r6),
        COMPLETE_ACCOUNT_VERIFICATION("completeAccountVerification", "TXTCLI_Verify_Account", mpbbaConstants.PYRScreenId_CompleteAccountVerification, r6),
        VERIFY_ACCOUNT("verifyAccount", "TXTCLI_Verify_Account", mpbbaConstants.PYRScreenId_VerifyAccount, r6),
        RESTRICT_PLAYING_TIME_EXTENDED("restrictPlayingTimeExtended", "TXTCLI_Restrict_Playing_Time", mpbbaConstants.PYRScreenId_RestrictPlayingTimeExtended, r6),
        BLOCK_SELF_EXCLUSION_LOGIN("blockSELogin", "TXTCLI_Welcome", mpbbaConstants.PYRScreenId_BlockSelfExclusionLogin, r6),
        RESTRICT_LOSS_LIMIT("restrictLossLimit", "TXTCLI_Accumulated_Loss_Limit", mpbbaConstants.PYRScreenId_RestrictLossLimit, r6),
        RESTRICT_DAILY_LOGIN_TIME("restrictLoginTime", "TXTCLI_Restrict_Daily_Login_Time", mpbbaConstants.PYRScreenId_RestrictDailyLoginTime, r6),
        RESTRICT_TIME_BETWEEN_LOGIN("restrictTimeBetweenLogins", "TXTCLI_Restrict_Time_Between_Logins", mpbbaConstants.PYRScreenId_RestrictTimeBetweenLogins, r6),
        GENERIC("generic", "", mpbbaConstants.PYRScreenId_UnknownWebClientDialog, r6),
        VALIDATE_AVC("validateavc", "TXTCLI_Validate_AVC", mpbbaConstants.PYRScreenId_ValidateAVC, r6),
        AML_VERIFIED("accountVerified", "TXTCLI_Documents_verified", mpbbaConstants.PYRScreenId_AMLVerified, r6),
        PERSONAL_DETAILS("", "TXTWCL_Personal_Details", mpbbaConstants.PYRScreenId_PersonalDetails, PYRSwissURLType.PYRSUT_PersonalDetails),
        EXCHANGE_LOSS_LIMITS("restrictExchangeLossLimit", "TXTCLI_Exchange_Loss_Limits", mpbbaConstants.PYRScreenId_ExchangeLossLimits, r6),
        OCCUPATION("TXTWCL_Occupation", "/embedded/account/details/occupation", mpbbaConstants.PYRScreenId_Occupation),
        ACTIVITY_SUMMARY_REPORT("TXTMOB_Activity_Summary_Report", "/embedded/modal/account/responsible/activity-summary-report", mpbbaConstants.PYRScreenId_ActivitySummaryReport),
        NET_DEPOSIT_LIMIT("TXTCLI_Net_Deposit_Limit", "/embedded/account/responsible/net-deposit-limit", mpbbaConstants.PYRScreenId_NetDepositLimit),
        GENERIC_SW("", (int) null, mpbbaConstants.PYRScreenId_SWAccountManagement);
        
        @NonNull
        private final String ramLink;
        @NonNull
        private final String screenName;
        @Nullable
        private String swPath;
        @NonNull
        private final PYRSwissURLType swissURLType;
        @NonNull
        private final String titleTranslationTag;

        private WebRamMode(@NonNull String str, @Nullable String str2, @NonNull String str3, @NonNull String str4, @NonNull PYRSwissURLType pYRSwissURLType) {
            this.ramLink = str;
            this.titleTranslationTag = str3;
            this.screenName = str4;
            this.swissURLType = pYRSwissURLType;
            this.swPath = str2;
        }

        @NonNull
        public String getRamLink() {
            return this.ramLink;
        }

        @NonNull
        public String getScreenName() {
            return this.screenName;
        }

        @Nullable
        public String getSwPath() {
            return this.swPath;
        }

        @NonNull
        public PYRSwissURLType getSwissURLType() {
            return this.swissURLType;
        }

        @NonNull
        public String getTitleTranslationTag() {
            return this.titleTranslationTag;
        }

        private WebRamMode(@NonNull String str, @NonNull String str2, @NonNull String str3, @NonNull PYRSwissURLType pYRSwissURLType) {
            this.swPath = null;
            this.ramLink = str;
            this.titleTranslationTag = str2;
            this.screenName = str3;
            this.swissURLType = pYRSwissURLType;
        }

        private WebRamMode(@NonNull String str, @Nullable String str2, @NonNull String str3) {
            this(r9, r10, "", str2, str, str3, PYRSwissURLType.PYRSUT_None);
        }
    }
}
