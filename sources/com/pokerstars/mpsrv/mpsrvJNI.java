package com.pokerstars.mpsrv;

import com.pokerstars.mpsrv.Authentication;
import com.pokerstars.mpsrv.Authorization;
import com.pokerstars.mpsrv.Cashier;
import com.pokerstars.mpsrv.Configuration;
import com.pokerstars.mpsrv.Logger;
import com.pokerstars.mpsrv.MapStringString;
import com.pokerstars.mpsrv.MapUserDataUpdateToString;
import com.pokerstars.mpsrv.Regulator;
import com.pokerstars.mpsrv.Subscription;
import com.pokerstars.mpsrv.UrlResolver;
import java.math.BigInteger;

public class mpsrvJNI {
    static {
        swig_module_init();
    }

    public static final native long AcceptanceCriterion_error_get(long j10, AcceptanceCriterion acceptanceCriterion);

    public static final native void AcceptanceCriterion_error_set(long j10, AcceptanceCriterion acceptanceCriterion, long j11, Error error);

    public static final native String AcceptanceCriterion_label_get(long j10, AcceptanceCriterion acceptanceCriterion);

    public static final native void AcceptanceCriterion_label_set(long j10, AcceptanceCriterion acceptanceCriterion, String str);

    public static final native int AcceptanceCriterion_type_get(long j10, AcceptanceCriterion acceptanceCriterion);

    public static final native void AcceptanceCriterion_type_set(long j10, AcceptanceCriterion acceptanceCriterion, int i10);

    public static final native boolean AcceptanceStatus_accepted_get(long j10, AcceptanceStatus acceptanceStatus);

    public static final native void AcceptanceStatus_accepted_set(long j10, AcceptanceStatus acceptanceStatus, boolean z10);

    public static final native long AcceptanceStatus_criteria_get(long j10, AcceptanceStatus acceptanceStatus);

    public static final native void AcceptanceStatus_criteria_set(long j10, AcceptanceStatus acceptanceStatus, long j11, VectorAcceptanceCriterion vectorAcceptanceCriterion);

    public static final native int ActionRequest_actionType_get(long j10, ActionRequest actionRequest);

    public static final native void ActionRequest_actionType_set(long j10, ActionRequest actionRequest, int i10);

    public static final native String ActionRequest_message_get(long j10, ActionRequest actionRequest);

    public static final native void ActionRequest_message_set(long j10, ActionRequest actionRequest, String str);

    public static final native long ActionRequest_payload_get(long j10, ActionRequest actionRequest);

    public static final native void ActionRequest_payload_set(long j10, ActionRequest actionRequest, long j11, VectorString vectorString);

    public static final native String ActionRequest_title_get(long j10, ActionRequest actionRequest);

    public static final native void ActionRequest_title_set(long j10, ActionRequest actionRequest, String str);

    public static final native void Analytics_reportInstallation(long j10, ReportInstallationData reportInstallationData);

    public static final native void Analytics_setGACID(String str);

    public static final native void Authentication_Listener_change_ownership(Authentication.Listener listener, long j10, boolean z10);

    public static final native void Authentication_Listener_director_connect(Authentication.Listener listener, long j10, boolean z10, boolean z11);

    public static final native void Authentication_Listener_onAccountValidationReminder(long j10, Authentication.Listener listener, String str, String str2, String str3, boolean z10);

    public static final native void Authentication_Listener_onAccountValidationReminderSwigExplicitListener(long j10, Authentication.Listener listener, String str, String str2, String str3, boolean z10);

    public static final native void Authentication_Listener_onActionRequested(long j10, Authentication.Listener listener, long j11, ActionRequest actionRequest);

    public static final native void Authentication_Listener_onActionRequestedSwigExplicitListener(long j10, Authentication.Listener listener, long j11, ActionRequest actionRequest);

    public static final native void Authentication_Listener_onActivateRsa(long j10, Authentication.Listener listener, long j11);

    public static final native void Authentication_Listener_onActivateRsaError(long j10, Authentication.Listener listener, long j11, Error error);

    public static final native void Authentication_Listener_onActivateRsaErrorSwigExplicitListener(long j10, Authentication.Listener listener, long j11, Error error);

    public static final native void Authentication_Listener_onActivateRsaSwigExplicitListener(long j10, Authentication.Listener listener, long j11);

    public static final native void Authentication_Listener_onAvcReminder(long j10, Authentication.Listener listener, long j11, boolean z10, String str, int i10);

    public static final native void Authentication_Listener_onAvcReminderSwigExplicitListener(long j10, Authentication.Listener listener, long j11, boolean z10, String str, int i10);

    public static final native void Authentication_Listener_onBduaError(long j10, Authentication.Listener listener, long j11, Error error);

    public static final native void Authentication_Listener_onBduaErrorSwigExplicitListener(long j10, Authentication.Listener listener, long j11, Error error);

    public static final native void Authentication_Listener_onBduaUpdated(long j10, Authentication.Listener listener, long j11, long j12, Bdua bdua);

    public static final native void Authentication_Listener_onBduaUpdatedSwigExplicitListener(long j10, Authentication.Listener listener, long j11, long j12, Bdua bdua);

    public static final native void Authentication_Listener_onCanCreateNewAccount(long j10, Authentication.Listener listener, long j11);

    public static final native void Authentication_Listener_onCanCreateNewAccountError(long j10, Authentication.Listener listener, long j11, Error error);

    public static final native void Authentication_Listener_onCanCreateNewAccountErrorSwigExplicitListener(long j10, Authentication.Listener listener, long j11, Error error);

    public static final native void Authentication_Listener_onCanCreateNewAccountSwigExplicitListener(long j10, Authentication.Listener listener, long j11);

    public static final native void Authentication_Listener_onChangeCustomPin(long j10, Authentication.Listener listener, long j11);

    public static final native void Authentication_Listener_onChangeCustomPinError(long j10, Authentication.Listener listener, long j11, Error error);

    public static final native void Authentication_Listener_onChangeCustomPinErrorSwigExplicitListener(long j10, Authentication.Listener listener, long j11, Error error);

    public static final native void Authentication_Listener_onChangeCustomPinSwigExplicitListener(long j10, Authentication.Listener listener, long j11);

    public static final native void Authentication_Listener_onChangePassword(long j10, Authentication.Listener listener, long j11);

    public static final native void Authentication_Listener_onChangePasswordError(long j10, Authentication.Listener listener, long j11, Error error);

    public static final native void Authentication_Listener_onChangePasswordErrorSwigExplicitListener(long j10, Authentication.Listener listener, long j11, Error error);

    public static final native void Authentication_Listener_onChangePasswordSwigExplicitListener(long j10, Authentication.Listener listener, long j11);

    public static final native void Authentication_Listener_onChangePinState(long j10, Authentication.Listener listener, long j11);

    public static final native void Authentication_Listener_onChangePinStateError(long j10, Authentication.Listener listener, long j11, Error error);

    public static final native void Authentication_Listener_onChangePinStateErrorSwigExplicitListener(long j10, Authentication.Listener listener, long j11, Error error);

    public static final native void Authentication_Listener_onChangePinStateSwigExplicitListener(long j10, Authentication.Listener listener, long j11);

    public static final native void Authentication_Listener_onChangeRsaState(long j10, Authentication.Listener listener, long j11);

    public static final native void Authentication_Listener_onChangeRsaStateError(long j10, Authentication.Listener listener, long j11, Error error);

    public static final native void Authentication_Listener_onChangeRsaStateErrorSwigExplicitListener(long j10, Authentication.Listener listener, long j11, Error error);

    public static final native void Authentication_Listener_onChangeRsaStateSwigExplicitListener(long j10, Authentication.Listener listener, long j11);

    public static final native void Authentication_Listener_onCheckEmail(long j10, Authentication.Listener listener, long j11);

    public static final native void Authentication_Listener_onCheckEmailError(long j10, Authentication.Listener listener, long j11, Error error);

    public static final native void Authentication_Listener_onCheckEmailErrorSwigExplicitListener(long j10, Authentication.Listener listener, long j11, Error error);

    public static final native void Authentication_Listener_onCheckEmailSwigExplicitListener(long j10, Authentication.Listener listener, long j11);

    public static final native void Authentication_Listener_onCheckUserName(long j10, Authentication.Listener listener, long j11);

    public static final native void Authentication_Listener_onCheckUserNameError(long j10, Authentication.Listener listener, long j11, Error error, long j12, VectorString vectorString);

    public static final native void Authentication_Listener_onCheckUserNameErrorSwigExplicitListener(long j10, Authentication.Listener listener, long j11, Error error, long j12, VectorString vectorString);

    public static final native void Authentication_Listener_onCheckUserNameSwigExplicitListener(long j10, Authentication.Listener listener, long j11);

    public static final native void Authentication_Listener_onClearStrongAuth(long j10, Authentication.Listener listener, long j11);

    public static final native void Authentication_Listener_onClearStrongAuthError(long j10, Authentication.Listener listener, long j11, Error error);

    public static final native void Authentication_Listener_onClearStrongAuthErrorSwigExplicitListener(long j10, Authentication.Listener listener, long j11, Error error);

    public static final native void Authentication_Listener_onClearStrongAuthSwigExplicitListener(long j10, Authentication.Listener listener, long j11);

    public static final native void Authentication_Listener_onConnectTwitch(long j10, Authentication.Listener listener, long j11);

    public static final native void Authentication_Listener_onConnectTwitchError(long j10, Authentication.Listener listener, long j11, Error error);

    public static final native void Authentication_Listener_onConnectTwitchErrorSwigExplicitListener(long j10, Authentication.Listener listener, long j11, Error error);

    public static final native void Authentication_Listener_onConnectTwitchSwigExplicitListener(long j10, Authentication.Listener listener, long j11);

    public static final native void Authentication_Listener_onCreateCustomPin(long j10, Authentication.Listener listener, long j11);

    public static final native void Authentication_Listener_onCreateCustomPinError(long j10, Authentication.Listener listener, long j11, Error error);

    public static final native void Authentication_Listener_onCreateCustomPinErrorSwigExplicitListener(long j10, Authentication.Listener listener, long j11, Error error);

    public static final native void Authentication_Listener_onCreateCustomPinSwigExplicitListener(long j10, Authentication.Listener listener, long j11);

    public static final native void Authentication_Listener_onCreateNewAccount(long j10, Authentication.Listener listener, long j11);

    public static final native void Authentication_Listener_onCreateNewAccountError(long j10, Authentication.Listener listener, long j11, Error error);

    public static final native void Authentication_Listener_onCreateNewAccountErrorSwigExplicitListener(long j10, Authentication.Listener listener, long j11, Error error);

    public static final native void Authentication_Listener_onCreateNewAccountSwigExplicitListener(long j10, Authentication.Listener listener, long j11);

    public static final native void Authentication_Listener_onIceDataUpdated(long j10, Authentication.Listener listener, long j11);

    public static final native void Authentication_Listener_onIceDataUpdatedSwigExplicitListener(long j10, Authentication.Listener listener, long j11);

    public static final native void Authentication_Listener_onLastLoginInfoError(long j10, Authentication.Listener listener, long j11, Error error);

    public static final native void Authentication_Listener_onLastLoginInfoErrorSwigExplicitListener(long j10, Authentication.Listener listener, long j11, Error error);

    public static final native void Authentication_Listener_onLastLoginInfoUpdated(long j10, Authentication.Listener listener, long j11, long j12, LastLoginInfo lastLoginInfo);

    public static final native void Authentication_Listener_onLastLoginInfoUpdatedSwigExplicitListener(long j10, Authentication.Listener listener, long j11, long j12, LastLoginInfo lastLoginInfo);

    public static final native void Authentication_Listener_onLicenseMismatch(long j10, Authentication.Listener listener, long j11, LicenseMismatchInfo licenseMismatchInfo);

    public static final native void Authentication_Listener_onLicenseMismatchSwigExplicitListener(long j10, Authentication.Listener listener, long j11, LicenseMismatchInfo licenseMismatchInfo);

    public static final native void Authentication_Listener_onLimitedModeChanged(long j10, Authentication.Listener listener);

    public static final native void Authentication_Listener_onLimitedModeChangedSwigExplicitListener(long j10, Authentication.Listener listener);

    public static final native void Authentication_Listener_onLogin(long j10, Authentication.Listener listener, long j11, String str);

    public static final native void Authentication_Listener_onLoginError(long j10, Authentication.Listener listener, long j11, Error error, int i10, String str);

    public static final native void Authentication_Listener_onLoginErrorSwigExplicitListener(long j10, Authentication.Listener listener, long j11, Error error, int i10, String str);

    public static final native void Authentication_Listener_onLoginSwigExplicitListener(long j10, Authentication.Listener listener, long j11, String str);

    public static final native void Authentication_Listener_onLogout(long j10, Authentication.Listener listener, long j11);

    public static final native void Authentication_Listener_onLogoutMessage(long j10, Authentication.Listener listener, long j11, String str, String str2);

    public static final native void Authentication_Listener_onLogoutMessageSwigExplicitListener(long j10, Authentication.Listener listener, long j11, String str, String str2);

    public static final native void Authentication_Listener_onLogoutSwigExplicitListener(long j10, Authentication.Listener listener, long j11);

    public static final native void Authentication_Listener_onLogoutValidationReminder(long j10, Authentication.Listener listener, long j11, String str, String str2, String str3);

    public static final native void Authentication_Listener_onLogoutValidationReminderSwigExplicitListener(long j10, Authentication.Listener listener, long j11, String str, String str2, String str3);

    public static final native void Authentication_Listener_onMarketingOptIn(long j10, Authentication.Listener listener, long j11);

    public static final native void Authentication_Listener_onMarketingOptInError(long j10, Authentication.Listener listener, long j11, Error error);

    public static final native void Authentication_Listener_onMarketingOptInErrorSwigExplicitListener(long j10, Authentication.Listener listener, long j11, Error error);

    public static final native void Authentication_Listener_onMarketingOptInSwigExplicitListener(long j10, Authentication.Listener listener, long j11);

    public static final native void Authentication_Listener_onMitIdUpdated(long j10, Authentication.Listener listener, String str);

    public static final native void Authentication_Listener_onMitIdUpdatedSwigExplicitListener(long j10, Authentication.Listener listener, String str);

    public static final native void Authentication_Listener_onMultiPurposeChestIssued(long j10, Authentication.Listener listener);

    public static final native void Authentication_Listener_onMultiPurposeChestIssuedSwigExplicitListener(long j10, Authentication.Listener listener);

    public static final native void Authentication_Listener_onParticipateInUpcomingLeaderBoardsError(long j10, Authentication.Listener listener, long j11, Error error);

    public static final native void Authentication_Listener_onParticipateInUpcomingLeaderBoardsErrorSwigExplicitListener(long j10, Authentication.Listener listener, long j11, Error error);

    public static final native void Authentication_Listener_onParticipateInUpcomingLeaderBoardsUpdated(long j10, Authentication.Listener listener, long j11, boolean z10);

    public static final native void Authentication_Listener_onParticipateInUpcomingLeaderBoardsUpdatedSwigExplicitListener(long j10, Authentication.Listener listener, long j11, boolean z10);

    public static final native void Authentication_Listener_onPlayerAvatarImageError(long j10, Authentication.Listener listener, long j11, Error error);

    public static final native void Authentication_Listener_onPlayerAvatarImageErrorSwigExplicitListener(long j10, Authentication.Listener listener, long j11, Error error);

    public static final native void Authentication_Listener_onPlayerAvatarImageUpdated(long j10, Authentication.Listener listener, long j11, long j12);

    public static final native void Authentication_Listener_onPlayerAvatarImageUpdatedSwigExplicitListener(long j10, Authentication.Listener listener, long j11, long j12);

    public static final native void Authentication_Listener_onPlayerBlacklistedNotify(long j10, Authentication.Listener listener, long j11, Error error, String str, String str2, boolean z10);

    public static final native void Authentication_Listener_onPlayerBlacklistedNotifySwigExplicitListener(long j10, Authentication.Listener listener, long j11, Error error, String str, String str2, boolean z10);

    public static final native void Authentication_Listener_onReactivateDormantAccount(long j10, Authentication.Listener listener, long j11);

    public static final native void Authentication_Listener_onReactivateDormantAccountError(long j10, Authentication.Listener listener, long j11, Error error);

    public static final native void Authentication_Listener_onReactivateDormantAccountErrorSwigExplicitListener(long j10, Authentication.Listener listener, long j11, Error error);

    public static final native void Authentication_Listener_onReactivateDormantAccountSwigExplicitListener(long j10, Authentication.Listener listener, long j11);

    public static final native void Authentication_Listener_onRecoverPin(long j10, Authentication.Listener listener, long j11);

    public static final native void Authentication_Listener_onRecoverPinError(long j10, Authentication.Listener listener, long j11, Error error);

    public static final native void Authentication_Listener_onRecoverPinErrorSwigExplicitListener(long j10, Authentication.Listener listener, long j11, Error error);

    public static final native void Authentication_Listener_onRecoverPinSwigExplicitListener(long j10, Authentication.Listener listener, long j11);

    public static final native void Authentication_Listener_onReportPlayerInactivityTimeout(long j10, Authentication.Listener listener, long j11);

    public static final native void Authentication_Listener_onReportPlayerInactivityTimeoutError(long j10, Authentication.Listener listener, long j11, Error error);

    public static final native void Authentication_Listener_onReportPlayerInactivityTimeoutErrorSwigExplicitListener(long j10, Authentication.Listener listener, long j11, Error error);

    public static final native void Authentication_Listener_onReportPlayerInactivityTimeoutSwigExplicitListener(long j10, Authentication.Listener listener, long j11);

    public static final native void Authentication_Listener_onRequestGameLimits(long j10, Authentication.Listener listener, long j11, long j12, RequestGameLimitsReply requestGameLimitsReply);

    public static final native void Authentication_Listener_onRequestGameLimitsSwigExplicitListener(long j10, Authentication.Listener listener, long j11, long j12, RequestGameLimitsReply requestGameLimitsReply);

    public static final native void Authentication_Listener_onResendMobileValidationCode(long j10, Authentication.Listener listener, long j11);

    public static final native void Authentication_Listener_onResendMobileValidationCodeError(long j10, Authentication.Listener listener, long j11, Error error);

    public static final native void Authentication_Listener_onResendMobileValidationCodeErrorSwigExplicitListener(long j10, Authentication.Listener listener, long j11, Error error);

    public static final native void Authentication_Listener_onResendMobileValidationCodeSwigExplicitListener(long j10, Authentication.Listener listener, long j11);

    public static final native void Authentication_Listener_onRevalidation(long j10, Authentication.Listener listener, long j11);

    public static final native void Authentication_Listener_onRevalidationError(long j10, Authentication.Listener listener, long j11, Error error);

    public static final native void Authentication_Listener_onRevalidationErrorSwigExplicitListener(long j10, Authentication.Listener listener, long j11, Error error);

    public static final native void Authentication_Listener_onRevalidationOptions(long j10, Authentication.Listener listener, long j11, long j12, RevalidationOptions revalidationOptions);

    public static final native void Authentication_Listener_onRevalidationOptionsError(long j10, Authentication.Listener listener, long j11, Error error);

    public static final native void Authentication_Listener_onRevalidationOptionsErrorSwigExplicitListener(long j10, Authentication.Listener listener, long j11, Error error);

    public static final native void Authentication_Listener_onRevalidationOptionsSwigExplicitListener(long j10, Authentication.Listener listener, long j11, long j12, RevalidationOptions revalidationOptions);

    public static final native void Authentication_Listener_onRevalidationSwigExplicitListener(long j10, Authentication.Listener listener, long j11);

    public static final native void Authentication_Listener_onSessionStartTimeError(long j10, Authentication.Listener listener, long j11, Error error);

    public static final native void Authentication_Listener_onSessionStartTimeErrorSwigExplicitListener(long j10, Authentication.Listener listener, long j11, Error error);

    public static final native void Authentication_Listener_onSessionStartTimeUpdated(long j10, Authentication.Listener listener, long j11);

    public static final native void Authentication_Listener_onSessionStartTimeUpdatedSwigExplicitListener(long j10, Authentication.Listener listener, long j11);

    public static final native void Authentication_Listener_onSessionStatus(long j10, Authentication.Listener listener, long j11, int i10, long j12, SessionStatus sessionStatus);

    public static final native void Authentication_Listener_onSessionStatusSwigExplicitListener(long j10, Authentication.Listener listener, long j11, int i10, long j12, SessionStatus sessionStatus);

    public static final native void Authentication_Listener_onSetAutoAcceptPriceChangesFlag(long j10, Authentication.Listener listener, long j11);

    public static final native void Authentication_Listener_onSetAutoAcceptPriceChangesFlagError(long j10, Authentication.Listener listener, long j11, Error error);

    public static final native void Authentication_Listener_onSetAutoAcceptPriceChangesFlagErrorSwigExplicitListener(long j10, Authentication.Listener listener, long j11, Error error);

    public static final native void Authentication_Listener_onSetAutoAcceptPriceChangesFlagSwigExplicitListener(long j10, Authentication.Listener listener, long j11);

    public static final native void Authentication_Listener_onSetGameLimits(long j10, Authentication.Listener listener, long j11, long j12, GameLimitsUpdateReply gameLimitsUpdateReply);

    public static final native void Authentication_Listener_onSetGameLimitsSwigExplicitListener(long j10, Authentication.Listener listener, long j11, long j12, GameLimitsUpdateReply gameLimitsUpdateReply);

    public static final native void Authentication_Listener_onSetOddsFormat(long j10, Authentication.Listener listener, long j11);

    public static final native void Authentication_Listener_onSetOddsFormatError(long j10, Authentication.Listener listener, long j11, Error error);

    public static final native void Authentication_Listener_onSetOddsFormatErrorSwigExplicitListener(long j10, Authentication.Listener listener, long j11, Error error);

    public static final native void Authentication_Listener_onSetOddsFormatSwigExplicitListener(long j10, Authentication.Listener listener, long j11);

    public static final native void Authentication_Listener_onShowInActiveLeaderBoardsError(long j10, Authentication.Listener listener, long j11, Error error);

    public static final native void Authentication_Listener_onShowInActiveLeaderBoardsErrorSwigExplicitListener(long j10, Authentication.Listener listener, long j11, Error error);

    public static final native void Authentication_Listener_onShowInActiveLeaderBoardsUpdated(long j10, Authentication.Listener listener, long j11);

    public static final native void Authentication_Listener_onShowInActiveLeaderBoardsUpdatedSwigExplicitListener(long j10, Authentication.Listener listener, long j11);

    public static final native void Authentication_Listener_onShowOfflineEvents(long j10, Authentication.Listener listener, long j11, OfflineEvents offlineEvents);

    public static final native void Authentication_Listener_onShowOfflineEventsSwigExplicitListener(long j10, Authentication.Listener listener, long j11, OfflineEvents offlineEvents);

    public static final native void Authentication_Listener_onStarsRewardInfoUpdated(long j10, Authentication.Listener listener, long j11, StarsRewardInfo starsRewardInfo);

    public static final native void Authentication_Listener_onStarsRewardInfoUpdatedSwigExplicitListener(long j10, Authentication.Listener listener, long j11, StarsRewardInfo starsRewardInfo);

    public static final native void Authentication_Listener_onStarsRewardOptIn(long j10, Authentication.Listener listener, long j11);

    public static final native void Authentication_Listener_onStarsRewardOptInError(long j10, Authentication.Listener listener, long j11, Error error);

    public static final native void Authentication_Listener_onStarsRewardOptInErrorSwigExplicitListener(long j10, Authentication.Listener listener, long j11, Error error);

    public static final native void Authentication_Listener_onStarsRewardOptInSwigExplicitListener(long j10, Authentication.Listener listener, long j11);

    public static final native void Authentication_Listener_onStrongAuthSecurityQuestions(long j10, Authentication.Listener listener, long j11, long j12, VectorString vectorString);

    public static final native void Authentication_Listener_onStrongAuthSecurityQuestionsError(long j10, Authentication.Listener listener, long j11, Error error);

    public static final native void Authentication_Listener_onStrongAuthSecurityQuestionsErrorSwigExplicitListener(long j10, Authentication.Listener listener, long j11, Error error);

    public static final native void Authentication_Listener_onStrongAuthSecurityQuestionsSwigExplicitListener(long j10, Authentication.Listener listener, long j11, long j12, VectorString vectorString);

    public static final native void Authentication_Listener_onUnsolicitedNotification(long j10, Authentication.Listener listener);

    public static final native void Authentication_Listener_onUnsolicitedNotificationSwigExplicitListener(long j10, Authentication.Listener listener);

    public static final native void Authentication_Listener_onUpdateUserData(long j10, Authentication.Listener listener, long j11);

    public static final native void Authentication_Listener_onUpdateUserDataError(long j10, Authentication.Listener listener, long j11, Error error);

    public static final native void Authentication_Listener_onUpdateUserDataErrorSwigExplicitListener(long j10, Authentication.Listener listener, long j11, Error error);

    public static final native void Authentication_Listener_onUpdateUserDataSwigExplicitListener(long j10, Authentication.Listener listener, long j11);

    public static final native void Authentication_Listener_onUserInfoError(long j10, Authentication.Listener listener, long j11, Error error);

    public static final native void Authentication_Listener_onUserInfoErrorSwigExplicitListener(long j10, Authentication.Listener listener, long j11, Error error);

    public static final native void Authentication_Listener_onUserInfoUpdated(long j10, Authentication.Listener listener, long j11, long j12, UserInfo userInfo);

    public static final native void Authentication_Listener_onUserInfoUpdatedSwigExplicitListener(long j10, Authentication.Listener listener, long j11, long j12, UserInfo userInfo);

    public static final native void Authentication_Listener_onValidateMobilePhone(long j10, Authentication.Listener listener, long j11);

    public static final native void Authentication_Listener_onValidateMobilePhoneError(long j10, Authentication.Listener listener, long j11, Error error);

    public static final native void Authentication_Listener_onValidateMobilePhoneErrorSwigExplicitListener(long j10, Authentication.Listener listener, long j11, Error error);

    public static final native void Authentication_Listener_onValidateMobilePhoneSwigExplicitListener(long j10, Authentication.Listener listener, long j11);

    public static final native void Authentication_Listener_onValidateRsaSerialNumber(long j10, Authentication.Listener listener, long j11);

    public static final native void Authentication_Listener_onValidateRsaSerialNumberError(long j10, Authentication.Listener listener, long j11, Error error);

    public static final native void Authentication_Listener_onValidateRsaSerialNumberErrorSwigExplicitListener(long j10, Authentication.Listener listener, long j11, Error error);

    public static final native void Authentication_Listener_onValidateRsaSerialNumberSwigExplicitListener(long j10, Authentication.Listener listener, long j11);

    public static final native void Authentication_Listener_onWebAuthParamsError(long j10, Authentication.Listener listener, long j11, Error error, int i10);

    public static final native void Authentication_Listener_onWebAuthParamsErrorSwigExplicitListener(long j10, Authentication.Listener listener, long j11, Error error, int i10);

    public static final native void Authentication_Listener_onWebAuthParamsUpdated(long j10, Authentication.Listener listener, long j11, int i10, String str);

    public static final native void Authentication_Listener_onWebAuthParamsUpdatedSwigExplicitListener(long j10, Authentication.Listener listener, long j11, int i10, String str);

    public static final native void Authentication_Listener_onWebTokenError(long j10, Authentication.Listener listener, long j11, Error error, int i10);

    public static final native void Authentication_Listener_onWebTokenErrorSwigExplicitListener(long j10, Authentication.Listener listener, long j11, Error error, int i10);

    public static final native void Authentication_Listener_onWebTokenUpdated(long j10, Authentication.Listener listener, long j11, int i10, String str, String str2, String str3);

    public static final native void Authentication_Listener_onWebTokenUpdatedSwigExplicitListener(long j10, Authentication.Listener listener, long j11, int i10, String str, String str2, String str3);

    public static final native long Authentication_activateRsa(String str, String str2, String str3);

    public static final native long Authentication_canCreateNewAccount();

    public static final native void Authentication_cancelLogin();

    public static final native long Authentication_changeCustomPin(String str, String str2);

    public static final native long Authentication_changePassword(String str);

    public static final native long Authentication_changePinState(String str, int i10, String str2);

    public static final native long Authentication_changeRsaState(String str, String str2, int i10, String str3);

    public static final native long Authentication_checkEmail(String str);

    public static final native long Authentication_checkNationalDocument(String str, long j10, MapUserDataUpdateToString mapUserDataUpdateToString, long j11);

    public static final native long Authentication_checkPasswordStrength(String str, String str2, long j10);

    public static final native long Authentication_checkPinStrength(String str, long j10);

    public static final native long Authentication_checkStarsIdStrength(String str, long j10);

    public static final native long Authentication_checkUserName(String str);

    public static final native void Authentication_clearIceNumChanges();

    public static final native long Authentication_clearStrongAuth(long j10, VectorString vectorString, String str);

    public static final native long Authentication_connectTwitch(String str);

    public static final native long Authentication_createCustomPin(String str);

    public static final native long Authentication_createNewAccount(long j10, SignUpInfo signUpInfo, boolean z10);

    public static final native String Authentication_getAvcReminderInfo();

    public static final native String Authentication_getChestInfo();

    public static final native int Authentication_getDownloadSiteId();

    public static final native long Authentication_getIceNumChanges();

    public static final native int Authentication_getLimitedLoginMode();

    public static final native int Authentication_getMigrationTargetSiteId();

    public static final native String Authentication_getMitIdToken();

    public static final native long Authentication_getRevalidationOptions();

    public static final native int Authentication_getRsaStatus();

    public static final native long Authentication_getSessionStartTime();

    public static final native int Authentication_getStarsPinStatus();

    public static final native long Authentication_getStarsRewardInfo();

    public static final native long Authentication_getStrongAuthSecurityQuestions();

    public static final native String Authentication_getWebNotificationPayload();

    public static final native boolean Authentication_isLoggedIn();

    public static final native boolean Authentication_isReconnecting();

    public static final native long Authentication_login(String str, String str2);

    public static final native long Authentication_loginAuthExtra(String str, String str2, String str3, int i10, int i11, int i12);

    public static final native long Authentication_loginIDP(String str, String str2);

    public static final native long Authentication_loginOneTimePassword(String str, String str2, String str3, String str4);

    public static final native long Authentication_loginPin(String str, String str2, String str3);

    public static final native long Authentication_loginRSA(String str, String str2, String str3, String str4);

    public static final native long Authentication_loginSilent();

    public static final native long Authentication_marketingOptIn(boolean z10);

    public static final native long Authentication_maxNumCharsForUpdateType(int i10);

    public static final native long Authentication_participateInUpcomingLeaderBoards(boolean z10);

    public static final native long Authentication_reactivateDormantAccount();

    public static final native long Authentication_reconnectRSA(String str, String str2);

    public static final native long Authentication_recoverPin();

    public static final native long Authentication_relogin();

    public static final native long Authentication_reloginWithExtra(int i10, int i11, int i12);

    public static final native long Authentication_reportPlayerInactivityTimeout();

    public static final native long Authentication_requestBdua__SWIG_0(boolean z10);

    public static final native long Authentication_requestBdua__SWIG_1();

    public static final native long Authentication_requestGameLimits(long j10, VectorLimitType vectorLimitType);

    public static final native long Authentication_requestLastLoginInfo();

    public static final native long Authentication_requestLogout(boolean z10);

    public static final native void Authentication_requestSendRevalidationSms();

    public static final native long Authentication_requestSessionStatus();

    public static final native long Authentication_requestSessionTransfer();

    public static final native long Authentication_requestUserInfo__SWIG_0(boolean z10);

    public static final native long Authentication_requestUserInfo__SWIG_1();

    public static final native long Authentication_requestWebAuthParams(int i10, boolean z10);

    public static final native long Authentication_requestWebToken__SWIG_0(int i10, boolean z10);

    public static final native long Authentication_requestWebToken__SWIG_1(int i10);

    public static final native long Authentication_resendMobileValidationCode(boolean z10);

    public static final native long Authentication_resumeLogout();

    public static final native long Authentication_revalidateUserChallengeQuestions(long j10, VectorString vectorString);

    public static final native long Authentication_revalidateUserSMS(String str);

    public static final native void Authentication_sendAdminInfoReply();

    public static final native long Authentication_setAutoAcceptPriceChangesFlag(boolean z10);

    public static final native long Authentication_setGameLimits(long j10, VectorLimitInfo vectorLimitInfo);

    public static final native long Authentication_setOddsFormat(int i10);

    public static final native long Authentication_setPlayerAvatarImage(long j10);

    public static final native long Authentication_showInActiveLeaderBoards(boolean z10);

    public static final native long Authentication_starsRewardsOptIn(boolean z10);

    public static final native void Authentication_updateIDPToken(long j10, Error error, String str, boolean z10);

    public static final native void Authentication_updateMitIdToken(String str);

    public static final native void Authentication_updatePassword(String str);

    public static final native void Authentication_updatePin(String str);

    public static final native long Authentication_updateUserData__SWIG_0(long j10, MapUserDataUpdateToString mapUserDataUpdateToString, long j11, VectorUserDataUpdateErrorType vectorUserDataUpdateErrorType);

    public static final native long Authentication_updateUserData__SWIG_1(long j10, MapUserDataUpdateToString mapUserDataUpdateToString);

    public static final native void Authentication_updateWebTokens();

    public static final native boolean Authentication_useWebMigration();

    public static final native boolean Authentication_validateCurrentPin(String str);

    public static final native long Authentication_validateDocumentInfoDates(long j10, MapUserDataUpdateToString mapUserDataUpdateToString, long j11);

    public static final native long Authentication_validateMobilePhone(long j10);

    public static final native long Authentication_validateRsaSerialNumber(String str);

    public static final native void Authorization_Listener_change_ownership(Authorization.Listener listener, long j10, boolean z10);

    public static final native void Authorization_Listener_director_connect(Authorization.Listener listener, long j10, boolean z10, boolean z11);

    public static final native void Authorization_Listener_onFeatureListChanged(long j10, Authorization.Listener listener);

    public static final native void Authorization_Listener_onFeatureListChangedSwigExplicitListener(long j10, Authorization.Listener listener);

    public static final native void Authorization_Listener_onGeoLocationError(long j10, Authorization.Listener listener, int i10, String str);

    public static final native void Authorization_Listener_onGeoLocationErrorSwigExplicitListener(long j10, Authorization.Listener listener, int i10, String str);

    public static final native void Authorization_Listener_onGeoLocationPending(long j10, Authorization.Listener listener, String str);

    public static final native void Authorization_Listener_onGeoLocationPendingSwigExplicitListener(long j10, Authorization.Listener listener, String str);

    public static final native void Authorization_Listener_onGeoLocationSuccess(long j10, Authorization.Listener listener);

    public static final native void Authorization_Listener_onGeoLocationSuccessSwigExplicitListener(long j10, Authorization.Listener listener);

    public static final native void Authorization_Listener_onLocationPermissionMissing(long j10, Authorization.Listener listener, int i10);

    public static final native void Authorization_Listener_onLocationPermissionMissingSwigExplicitListener(long j10, Authorization.Listener listener, int i10);

    public static final native boolean Authorization_allowEmailLogin();

    public static final native boolean Authorization_canChangeTimeZone();

    public static final native void Authorization_geoLocationMissingPermissionDetected(int i10);

    public static final native int Authorization_getRewardType();

    public static final native boolean Authorization_hasLoginDateOfBirthExtra();

    public static final native boolean Authorization_hasSWClientFlag(int i10, long j10);

    public static final native boolean Authorization_isAccountCreationRMFVisible();

    public static final native boolean Authorization_isAccountHistoryStatementVisible();

    public static final native boolean Authorization_isBankIdSignupVisible();

    public static final native boolean Authorization_isBuyinLimitEx();

    public static final native boolean Authorization_isCasinoLimitsVisible();

    public static final native boolean Authorization_isCasinoLiveGamesVisible();

    public static final native boolean Authorization_isCasinoSessionReminderVisible();

    public static final native boolean Authorization_isCasinoVisible();

    public static final native boolean Authorization_isChestOpening2Enabled();

    public static final native boolean Authorization_isChestPageEnabled();

    public static final native boolean Authorization_isConnectedAccountsVisible();

    public static final native boolean Authorization_isCreateAccountCongratsPromoVisible();

    public static final native boolean Authorization_isCreateAccountMarketingOptInPreSelected();

    public static final native boolean Authorization_isCreateAccountMarketingOptInVisible();

    public static final native boolean Authorization_isDFSVisible();

    public static final native boolean Authorization_isDepositLimitEx();

    public static final native boolean Authorization_isDisableBuenosAiresFeatures();

    public static final native boolean Authorization_isFastDepositVisible();

    public static final native boolean Authorization_isFeatureVisible__SWIG_0(String str, boolean z10);

    public static final native boolean Authorization_isFeatureVisible__SWIG_1(String str);

    public static final native boolean Authorization_isFreeSpinsBonusesVisible();

    public static final native boolean Authorization_isFreemiumVisible();

    public static final native boolean Authorization_isGDPRConfirmStateNotRestrictedVisible();

    public static final native boolean Authorization_isGermanyWhiteListingEnabled();

    public static final native boolean Authorization_isICE2Enabled();

    public static final native boolean Authorization_isIceLeaderBoardVisible();

    public static final native boolean Authorization_isIceVisible();

    public static final native boolean Authorization_isInstantBonusesVisible();

    public static final native boolean Authorization_isMarketingPromoCodeFieldVisible();

    public static final native boolean Authorization_isMiniGameTicketsVisible();

    public static final native boolean Authorization_isMyStarsRewardsStoreVisible();

    public static final native boolean Authorization_isMyStarsTMoneyVisible();

    public static final native boolean Authorization_isMyStarsTournamnentTicketsVisible();

    public static final native boolean Authorization_isMyStarsVisible();

    public static final native boolean Authorization_isNewUkAgeVerificationFlowDisabled();

    public static final native boolean Authorization_isOneTimePinVisible();

    public static final native boolean Authorization_isPlayMoneyOnly();

    public static final native boolean Authorization_isRSAManagementVisible();

    public static final native boolean Authorization_isShowLastLoginInfoVisible();

    public static final native boolean Authorization_isSocialCasinoVisible();

    public static final native boolean Authorization_isSpendLimitVisible();

    public static final native boolean Authorization_isSportsLimitsVisible();

    public static final native boolean Authorization_isSportsOptionsVisible();

    public static final native boolean Authorization_isSportsVisible();

    public static final native boolean Authorization_isStarsWebDepositEnabled();

    public static final native boolean Authorization_isWebTargetedNewsVisible();

    public static final native void Authorization_missingLocationPermissionResolved();

    public static final native void Authorization_reportLocationData(String str, int i10);

    public static final native void Authorization_resetLastShownTime(String str);

    public static final native void Authorization_setMigrationDownloadPageVisibility(boolean z10);

    public static final native long AvatarGalleryCategory_imageIds_get(long j10, AvatarGalleryCategory avatarGalleryCategory);

    public static final native void AvatarGalleryCategory_imageIds_set(long j10, AvatarGalleryCategory avatarGalleryCategory, long j11, VectorUInt32 vectorUInt32);

    public static final native String AvatarGalleryCategory_name_get(long j10, AvatarGalleryCategory avatarGalleryCategory);

    public static final native void AvatarGalleryCategory_name_set(long j10, AvatarGalleryCategory avatarGalleryCategory, String str);

    public static final native long AvatarGalleryCategory_subcategories_get(long j10, AvatarGalleryCategory avatarGalleryCategory);

    public static final native void AvatarGalleryCategory_subcategories_set(long j10, AvatarGalleryCategory avatarGalleryCategory, long j11, VectorAvatarGalleryCategory vectorAvatarGalleryCategory);

    public static final native int AvatarGalleryCategory_type_get(long j10, AvatarGalleryCategory avatarGalleryCategory);

    public static final native void AvatarGalleryCategory_type_set(long j10, AvatarGalleryCategory avatarGalleryCategory, int i10);

    public static final native String AvatarGalleryImage_description_get(long j10, AvatarGalleryImage avatarGalleryImage);

    public static final native void AvatarGalleryImage_description_set(long j10, AvatarGalleryImage avatarGalleryImage, String str);

    public static final native long AvatarGalleryImage_imageId_get(long j10, AvatarGalleryImage avatarGalleryImage);

    public static final native void AvatarGalleryImage_imageId_set(long j10, AvatarGalleryImage avatarGalleryImage, long j11);

    public static final native long BalanceInfoEx_SWIGUpcast(long j10);

    public static final native int BalanceInfoEx_bonusCashCounter_get(long j10, BalanceInfoEx balanceInfoEx);

    public static final native void BalanceInfoEx_bonusCashCounter_set(long j10, BalanceInfoEx balanceInfoEx, int i10);

    public static final native int BalanceInfoEx_freeBetsTotal_get(long j10, BalanceInfoEx balanceInfoEx);

    public static final native void BalanceInfoEx_freeBetsTotal_set(long j10, BalanceInfoEx balanceInfoEx, int i10);

    public static final native int BalanceInfoEx_freeCardCounter_get(long j10, BalanceInfoEx balanceInfoEx);

    public static final native void BalanceInfoEx_freeCardCounter_set(long j10, BalanceInfoEx balanceInfoEx, int i10);

    public static final native int BalanceInfoEx_freeSpinsTotal_get(long j10, BalanceInfoEx balanceInfoEx);

    public static final native void BalanceInfoEx_freeSpinsTotal_set(long j10, BalanceInfoEx balanceInfoEx, int i10);

    public static final native boolean BalanceInfoEx_hasDepositedViaExternal_get(long j10, BalanceInfoEx balanceInfoEx);

    public static final native void BalanceInfoEx_hasDepositedViaExternal_set(long j10, BalanceInfoEx balanceInfoEx, boolean z10);

    public static final native int BalanceInfoEx_instantBonusCounter_get(long j10, BalanceInfoEx balanceInfoEx);

    public static final native void BalanceInfoEx_instantBonusCounter_set(long j10, BalanceInfoEx balanceInfoEx, int i10);

    public static final native int BalanceInfoEx_instantBonusTotal_get(long j10, BalanceInfoEx balanceInfoEx);

    public static final native void BalanceInfoEx_instantBonusTotal_set(long j10, BalanceInfoEx balanceInfoEx, int i10);

    public static final native int BalanceInfoEx_ispFreeBetsCounter_get(long j10, BalanceInfoEx balanceInfoEx);

    public static final native void BalanceInfoEx_ispFreeBetsCounter_set(long j10, BalanceInfoEx balanceInfoEx, int i10);

    public static final native long BalanceInfoEx_playMoneyAllocated_get(long j10, BalanceInfoEx balanceInfoEx);

    public static final native void BalanceInfoEx_playMoneyAllocated_set(long j10, BalanceInfoEx balanceInfoEx, long j11);

    public static final native int BalanceInfoEx_prizeGamesTotal_get(long j10, BalanceInfoEx balanceInfoEx);

    public static final native void BalanceInfoEx_prizeGamesTotal_set(long j10, BalanceInfoEx balanceInfoEx, int i10);

    public static final native long BalanceInfoEx_realMoneyAllocated_get(long j10, BalanceInfoEx balanceInfoEx);

    public static final native void BalanceInfoEx_realMoneyAllocated_set(long j10, BalanceInfoEx balanceInfoEx, long j11);

    public static final native int BalanceInfoEx_releaseBonusCounter_get(long j10, BalanceInfoEx balanceInfoEx);

    public static final native void BalanceInfoEx_releaseBonusCounter_set(long j10, BalanceInfoEx balanceInfoEx, int i10);

    public static final native String BalanceInfo_defaultCurrency_get(long j10, BalanceInfo balanceInfo);

    public static final native void BalanceInfo_defaultCurrency_set(long j10, BalanceInfo balanceInfo, String str);

    public static final native long BalanceInfo_fppBalance_get(long j10, BalanceInfo balanceInfo);

    public static final native void BalanceInfo_fppBalance_set(long j10, BalanceInfo balanceInfo, long j11);

    public static final native long BalanceInfo_playMoneyBalance_get(long j10, BalanceInfo balanceInfo);

    public static final native void BalanceInfo_playMoneyBalance_set(long j10, BalanceInfo balanceInfo, long j11);

    public static final native long BalanceInfo_realMoneyBalance_get(long j10, BalanceInfo balanceInfo);

    public static final native void BalanceInfo_realMoneyBalance_set(long j10, BalanceInfo balanceInfo, long j11);

    public static final native long BalanceInfo_tournMoneyBalance_get(long j10, BalanceInfo balanceInfo);

    public static final native void BalanceInfo_tournMoneyBalance_set(long j10, BalanceInfo balanceInfo, long j11);

    public static final native String BalanceInfo_tournMoneyCurrency_get(long j10, BalanceInfo balanceInfo);

    public static final native void BalanceInfo_tournMoneyCurrency_set(long j10, BalanceInfo balanceInfo, String str);

    public static final native long BalanceInfo_walletBalances_get(long j10, BalanceInfo balanceInfo);

    public static final native void BalanceInfo_walletBalances_set(long j10, BalanceInfo balanceInfo, long j11, VectorWalletBalance vectorWalletBalance);

    public static final native long BduaItem_type_get(long j10, BduaItem bduaItem);

    public static final native void BduaItem_type_set(long j10, BduaItem bduaItem, long j11);

    public static final native long BduaItem_value_get(long j10, BduaItem bduaItem);

    public static final native void BduaItem_value_set(long j10, BduaItem bduaItem, long j11);

    public static final native long Bdua_cvlTier_get(long j10, Bdua bdua);

    public static final native void Bdua_cvlTier_set(long j10, Bdua bdua, long j11);

    public static final native long Bdua_items_get(long j10, Bdua bdua);

    public static final native void Bdua_items_set(long j10, Bdua bdua, long j11, VectorBduaItem vectorBduaItem);

    public static final native void Cashier_Listener_change_ownership(Cashier.Listener listener, long j10, boolean z10);

    public static final native void Cashier_Listener_director_connect(Cashier.Listener listener, long j10, boolean z10, boolean z11);

    public static final native void Cashier_Listener_onBalanceExUpdated(long j10, Cashier.Listener listener, long j11, long j12, BalanceInfoEx balanceInfoEx);

    public static final native void Cashier_Listener_onBalanceExUpdatedError(long j10, Cashier.Listener listener, long j11, Error error);

    public static final native void Cashier_Listener_onBalanceExUpdatedErrorSwigExplicitListener(long j10, Cashier.Listener listener, long j11, Error error);

    public static final native void Cashier_Listener_onBalanceExUpdatedSwigExplicitListener(long j10, Cashier.Listener listener, long j11, long j12, BalanceInfoEx balanceInfoEx);

    public static final native void Cashier_Listener_onBalanceUpdated(long j10, Cashier.Listener listener, long j11, long j12, BalanceInfo balanceInfo);

    public static final native void Cashier_Listener_onBalanceUpdatedError(long j10, Cashier.Listener listener, long j11, Error error);

    public static final native void Cashier_Listener_onBalanceUpdatedErrorSwigExplicitListener(long j10, Cashier.Listener listener, long j11, Error error);

    public static final native void Cashier_Listener_onBalanceUpdatedSwigExplicitListener(long j10, Cashier.Listener listener, long j11, long j12, BalanceInfo balanceInfo);

    public static final native void Cashier_Listener_onFreeSpinsAcceptError(long j10, Cashier.Listener listener, long j11, Error error);

    public static final native void Cashier_Listener_onFreeSpinsAcceptErrorSwigExplicitListener(long j10, Cashier.Listener listener, long j11, Error error);

    public static final native void Cashier_Listener_onFreeSpinsAccepted(long j10, Cashier.Listener listener, long j11, boolean z10);

    public static final native void Cashier_Listener_onFreeSpinsAcceptedSwigExplicitListener(long j10, Cashier.Listener listener, long j11, boolean z10);

    public static final native void Cashier_Listener_onFreeSpinsAwarded(long j10, Cashier.Listener listener, int i10, String str, String str2);

    public static final native void Cashier_Listener_onFreeSpinsAwardedSwigExplicitListener(long j10, Cashier.Listener listener, int i10, String str, String str2);

    public static final native void Cashier_Listener_onFreeSpinsExpiring(long j10, Cashier.Listener listener, int i10, String str, String str2);

    public static final native void Cashier_Listener_onFreeSpinsExpiringSwigExplicitListener(long j10, Cashier.Listener listener, int i10, String str, String str2);

    public static final native void Cashier_Listener_onInstantBonuseAcceptError(long j10, Cashier.Listener listener, long j11, Error error);

    public static final native void Cashier_Listener_onInstantBonuseAcceptErrorSwigExplicitListener(long j10, Cashier.Listener listener, long j11, Error error);

    public static final native void Cashier_Listener_onInstantBonuseAccepted(long j10, Cashier.Listener listener, long j11, boolean z10);

    public static final native void Cashier_Listener_onInstantBonuseAcceptedSwigExplicitListener(long j10, Cashier.Listener listener, long j11, boolean z10);

    public static final native void Cashier_Listener_onInstantBonuseAwarded(long j10, Cashier.Listener listener, int i10, String str, String str2);

    public static final native void Cashier_Listener_onInstantBonuseAwardedSwigExplicitListener(long j10, Cashier.Listener listener, int i10, String str, String str2);

    public static final native void Cashier_Listener_onInstantBonuseCleared(long j10, Cashier.Listener listener, String str, String str2);

    public static final native void Cashier_Listener_onInstantBonuseClearedSwigExplicitListener(long j10, Cashier.Listener listener, String str, String str2);

    public static final native void Cashier_Listener_onInstantBonuseExpiring(long j10, Cashier.Listener listener, int i10, String str, String str2);

    public static final native void Cashier_Listener_onInstantBonuseExpiringSwigExplicitListener(long j10, Cashier.Listener listener, int i10, String str, String str2);

    public static final native void Cashier_Listener_onMiniGameTicketAcceptError(long j10, Cashier.Listener listener, long j11, Error error);

    public static final native void Cashier_Listener_onMiniGameTicketAcceptErrorSwigExplicitListener(long j10, Cashier.Listener listener, long j11, Error error);

    public static final native void Cashier_Listener_onMiniGameTicketAccepted(long j10, Cashier.Listener listener, long j11, boolean z10);

    public static final native void Cashier_Listener_onMiniGameTicketAcceptedSwigExplicitListener(long j10, Cashier.Listener listener, long j11, boolean z10);

    public static final native void Cashier_Listener_onMiniGameTicketAwarded(long j10, Cashier.Listener listener, BigInteger bigInteger, long j11, long j12, boolean z10, String str, String str2, String str3);

    public static final native void Cashier_Listener_onMiniGameTicketAwardedSwigExplicitListener(long j10, Cashier.Listener listener, BigInteger bigInteger, long j11, long j12, boolean z10, String str, String str2, String str3);

    public static final native void Cashier_Listener_onMiniGameTicketExpiring(long j10, Cashier.Listener listener, BigInteger bigInteger, String str, String str2);

    public static final native void Cashier_Listener_onMiniGameTicketExpiringSwigExplicitListener(long j10, Cashier.Listener listener, BigInteger bigInteger, String str, String str2);

    public static final native void Cashier_Listener_onRefillPlayMoneyError(long j10, Cashier.Listener listener, long j11, Error error);

    public static final native void Cashier_Listener_onRefillPlayMoneyErrorSwigExplicitListener(long j10, Cashier.Listener listener, long j11, Error error);

    public static final native void Cashier_Listener_onRefillPlayMoneyInfoError(long j10, Cashier.Listener listener, long j11, Error error);

    public static final native void Cashier_Listener_onRefillPlayMoneyInfoErrorSwigExplicitListener(long j10, Cashier.Listener listener, long j11, Error error);

    public static final native void Cashier_Listener_onRefillPlayMoneyInfoUpdated(long j10, Cashier.Listener listener, long j11, long j12, RefillPlayMoneyInfo refillPlayMoneyInfo);

    public static final native void Cashier_Listener_onRefillPlayMoneyInfoUpdatedSwigExplicitListener(long j10, Cashier.Listener listener, long j11, long j12, RefillPlayMoneyInfo refillPlayMoneyInfo);

    public static final native void Cashier_Listener_onRefillPlayMoneyUpdated(long j10, Cashier.Listener listener, long j11, long j12, RefillPlayMoneyResult refillPlayMoneyResult);

    public static final native void Cashier_Listener_onRefillPlayMoneyUpdatedSwigExplicitListener(long j10, Cashier.Listener listener, long j11, long j12, RefillPlayMoneyResult refillPlayMoneyResult);

    public static final native void Cashier_Listener_onRequestDepositLimits(long j10, Cashier.Listener listener, long j11, long j12, VectorLimitInfo vectorLimitInfo);

    public static final native void Cashier_Listener_onRequestDepositLimitsError(long j10, Cashier.Listener listener, long j11, Error error);

    public static final native void Cashier_Listener_onRequestDepositLimitsErrorSwigExplicitListener(long j10, Cashier.Listener listener, long j11, Error error);

    public static final native void Cashier_Listener_onRequestDepositLimitsSwigExplicitListener(long j10, Cashier.Listener listener, long j11, long j12, VectorLimitInfo vectorLimitInfo);

    public static final native void Cashier_Listener_onSaveNetDepositLimitChoice(long j10, Cashier.Listener listener, long j11);

    public static final native void Cashier_Listener_onSaveNetDepositLimitChoiceError(long j10, Cashier.Listener listener, long j11, Error error);

    public static final native void Cashier_Listener_onSaveNetDepositLimitChoiceErrorSwigExplicitListener(long j10, Cashier.Listener listener, long j11, Error error);

    public static final native void Cashier_Listener_onSaveNetDepositLimitChoiceSwigExplicitListener(long j10, Cashier.Listener listener, long j11);

    public static final native void Cashier_Listener_onSetDepositLimits(long j10, Cashier.Listener listener, long j11, long j12, VectorLimitInfoUpdateReply vectorLimitInfoUpdateReply);

    public static final native void Cashier_Listener_onSetDepositLimitsError(long j10, Cashier.Listener listener, long j11, Error error);

    public static final native void Cashier_Listener_onSetDepositLimitsErrorSwigExplicitListener(long j10, Cashier.Listener listener, long j11, Error error);

    public static final native void Cashier_Listener_onSetDepositLimitsSwigExplicitListener(long j10, Cashier.Listener listener, long j11, long j12, VectorLimitInfoUpdateReply vectorLimitInfoUpdateReply);

    public static final native void Cashier_Listener_onSetMultiCurrencyConvertOptions(long j10, Cashier.Listener listener, long j11);

    public static final native void Cashier_Listener_onSetMultiCurrencyConvertOptionsError(long j10, Cashier.Listener listener, long j11, Error error);

    public static final native void Cashier_Listener_onSetMultiCurrencyConvertOptionsErrorSwigExplicitListener(long j10, Cashier.Listener listener, long j11, Error error);

    public static final native void Cashier_Listener_onSetMultiCurrencyConvertOptionsSwigExplicitListener(long j10, Cashier.Listener listener, long j11);

    public static final native long Cashier_acceptFreeSpins(int i10, boolean z10);

    public static final native long Cashier_acceptInstantBonus(int i10, boolean z10);

    public static final native long Cashier_acceptMiniGameTicket(BigInteger bigInteger, boolean z10);

    public static final native long Cashier_convertMoney(long j10, int i10, int i11);

    public static final native int Cashier_getDefaultCurrency();

    public static final native long Cashier_requestBalance();

    public static final native long Cashier_requestBalanceEx();

    public static final native long Cashier_requestDepositLimits();

    public static final native long Cashier_requestRefillPlayMoney();

    public static final native long Cashier_requestRefillPlayMoneyInfo();

    public static final native long Cashier_saveNetDepositLimitChoice(int i10);

    public static final native long Cashier_setDepositLimits(long j10, VectorLimitInfo vectorLimitInfo);

    public static final native long Cashier_setMultiCurrencyConvertOptions(boolean z10, boolean z11);

    public static final native long ChallengeQuestion_id_get(long j10, ChallengeQuestion challengeQuestion);

    public static final native void ChallengeQuestion_id_set(long j10, ChallengeQuestion challengeQuestion, long j11);

    public static final native String ChallengeQuestion_question_get(long j10, ChallengeQuestion challengeQuestion);

    public static final native void ChallengeQuestion_question_set(long j10, ChallengeQuestion challengeQuestion, String str);

    public static final native String CityDescription_name_get(long j10, CityDescription cityDescription);

    public static final native void CityDescription_name_set(long j10, CityDescription cityDescription, String str);

    public static final native void Configuration_Listener_change_ownership(Configuration.Listener listener, long j10, boolean z10);

    public static final native void Configuration_Listener_director_connect(Configuration.Listener listener, long j10, boolean z10, boolean z11);

    public static final native void Configuration_Listener_onApplicationPause(long j10, Configuration.Listener listener);

    public static final native void Configuration_Listener_onApplicationPauseSwigExplicitListener(long j10, Configuration.Listener listener);

    public static final native void Configuration_Listener_onApplicationResume(long j10, Configuration.Listener listener);

    public static final native void Configuration_Listener_onApplicationResumeSwigExplicitListener(long j10, Configuration.Listener listener);

    public static final native void Configuration_Listener_onAvatarGalleryError(long j10, Configuration.Listener listener, long j11, Error error);

    public static final native void Configuration_Listener_onAvatarGalleryErrorSwigExplicitListener(long j10, Configuration.Listener listener, long j11, Error error);

    public static final native void Configuration_Listener_onAvatarGalleryUpdated(long j10, Configuration.Listener listener, long j11, long j12, VectorAvatarGalleryImage vectorAvatarGalleryImage, long j13, AvatarGalleryCategory avatarGalleryCategory);

    public static final native void Configuration_Listener_onAvatarGalleryUpdatedSwigExplicitListener(long j10, Configuration.Listener listener, long j11, long j12, VectorAvatarGalleryImage vectorAvatarGalleryImage, long j13, AvatarGalleryCategory avatarGalleryCategory);

    public static final native void Configuration_Listener_onConnectionLost(long j10, Configuration.Listener listener);

    public static final native void Configuration_Listener_onConnectionLostSwigExplicitListener(long j10, Configuration.Listener listener);

    public static final native void Configuration_Listener_onConnectionPause(long j10, Configuration.Listener listener);

    public static final native void Configuration_Listener_onConnectionPauseSwigExplicitListener(long j10, Configuration.Listener listener);

    public static final native void Configuration_Listener_onConnectionResume(long j10, Configuration.Listener listener);

    public static final native void Configuration_Listener_onConnectionResumeSwigExplicitListener(long j10, Configuration.Listener listener);

    public static final native void Configuration_Listener_onCountryCodeUpdated(long j10, Configuration.Listener listener, String str, String str2, String str3, String str4);

    public static final native void Configuration_Listener_onCountryCodeUpdatedSwigExplicitListener(long j10, Configuration.Listener listener, String str, String str2, String str3, String str4);

    public static final native void Configuration_Listener_onLobbyProtocolMismatch(long j10, Configuration.Listener listener);

    public static final native void Configuration_Listener_onLobbyProtocolMismatchSwigExplicitListener(long j10, Configuration.Listener listener);

    public static final native void Configuration_Listener_onModdedDeviceStatusUpdated(long j10, Configuration.Listener listener);

    public static final native void Configuration_Listener_onModdedDeviceStatusUpdatedSwigExplicitListener(long j10, Configuration.Listener listener);

    public static final native void Configuration_Listener_onShowCasinoUpdated(long j10, Configuration.Listener listener, boolean z10);

    public static final native void Configuration_Listener_onShowCasinoUpdatedSwigExplicitListener(long j10, Configuration.Listener listener, boolean z10);

    public static final native void Configuration_Listener_onShowSportsUpdated(long j10, Configuration.Listener listener, boolean z10);

    public static final native void Configuration_Listener_onShowSportsUpdatedSwigExplicitListener(long j10, Configuration.Listener listener, boolean z10);

    public static final native void Configuration_Listener_onSoundSettingUpdated(long j10, Configuration.Listener listener, boolean z10);

    public static final native void Configuration_Listener_onSoundSettingUpdatedSwigExplicitListener(long j10, Configuration.Listener listener, boolean z10);

    public static final native void Configuration_Listener_onSystemMaintenance(long j10, Configuration.Listener listener, long j11, Error error);

    public static final native void Configuration_Listener_onSystemMaintenanceSwigExplicitListener(long j10, Configuration.Listener listener, long j11, Error error);

    public static final native boolean Configuration_canShowCasino();

    public static final native boolean Configuration_canShowSports();

    public static final native long Configuration_generateNewRequestId();

    public static final native int Configuration_getBrand();

    public static final native String Configuration_getBrandName();

    public static final native int Configuration_getClientDevice();

    public static final native int Configuration_getClientOS();

    public static final native int Configuration_getClientPlatform();

    public static final native String Configuration_getClientPlatformStr();

    public static final native String Configuration_getCountryCode();

    public static final native String Configuration_getCurrentNetworkConnectionType();

    public static final native String Configuration_getDiscVolumeLabel();

    public static final native int Configuration_getDownloadSource();

    public static final native int Configuration_getEnvironment();

    public static final native String Configuration_getIceContext();

    public static final native String Configuration_getInstallId();

    public static final native String Configuration_getIpCountryCode();

    public static final native String Configuration_getIpRegion();

    public static final native long Configuration_getLicenceId();

    public static final native String Configuration_getLocaleCode__SWIG_0();

    public static final native String Configuration_getLocaleCode__SWIG_1(int i10);

    public static final native int Configuration_getLocaleFromSystemLocale(String str);

    public static final native String Configuration_getLogPath();

    public static final native String Configuration_getMacAddress();

    public static final native int Configuration_getModdedDeviceStatus();

    public static final native String Configuration_getPassword();

    public static final native int Configuration_getProductId();

    public static final native String Configuration_getRegion();

    public static final native long Configuration_getServerTime();

    public static final native String Configuration_getServerVersion();

    public static final native int Configuration_getSiteId();

    public static final native String Configuration_getSiteIdName();

    public static final native int Configuration_getTimeZone();

    public static final native int Configuration_getTimeZoneFromSystemTimeZone(long j10, long j11, boolean z10, String str);

    public static final native String Configuration_getUrlSchemeName();

    public static final native boolean Configuration_hasLicenseConfigFeature(int i10);

    public static final native boolean Configuration_isAppFeatureEnabled(int i10);

    public static final native boolean Configuration_isApplicationScheme(String str);

    public static final native boolean Configuration_isConnected();

    public static final native boolean Configuration_isInternalBuild();

    public static final native boolean Configuration_isSoundOn();

    public static final native void Configuration_kkndx();

    public static final native long Configuration_reconnect();

    public static final native long Configuration_requestAvatarGallery();

    public static final native void Configuration_setLocale(int i10);

    public static final native void Configuration_setShowCasino(boolean z10);

    public static final native void Configuration_setShowSports(boolean z10);

    public static final native void Configuration_setSound(boolean z10);

    public static final native void Configuration_setTimeZone(int i10);

    public static final native boolean Configuration_updateConfiguration(String str);

    public static final native boolean Configuration_withMitId();

    public static final native String CountryDescription_countryCode_get(long j10, CountryDescription countryDescription);

    public static final native void CountryDescription_countryCode_set(long j10, CountryDescription countryDescription, String str);

    public static final native String CountryDescription_name_get(long j10, CountryDescription countryDescription);

    public static final native void CountryDescription_name_set(long j10, CountryDescription countryDescription, String str);

    public static final native int Display_colorDepth_get(long j10, Display display);

    public static final native void Display_colorDepth_set(long j10, Display display, int i10);

    public static final native long Display_height_get(long j10, Display display);

    public static final native void Display_height_set(long j10, Display display, long j11);

    public static final native long Display_width_get(long j10, Display display);

    public static final native void Display_width_set(long j10, Display display, long j11);

    public static final native void Engine_connect();

    public static final native boolean Engine_isStarted();

    public static final native boolean Engine_start(long j10, Settings settings);

    public static final native void Engine_stop();

    public static final native String ErrorDetails_contextStr_get(long j10, ErrorDetails errorDetails);

    public static final native void ErrorDetails_contextStr_set(long j10, ErrorDetails errorDetails, String str);

    public static final native String ErrorDetails_errorStr_get(long j10, ErrorDetails errorDetails);

    public static final native void ErrorDetails_errorStr_set(long j10, ErrorDetails errorDetails, String str);

    public static final native String ErrorDetails_getContext(long j10, ErrorDetails errorDetails);

    public static final native String ErrorDetails_getError(long j10, ErrorDetails errorDetails);

    public static final native String ErrorDetails_getReason(long j10, ErrorDetails errorDetails);

    public static final native String ErrorDetails_reasonStr_get(long j10, ErrorDetails errorDetails);

    public static final native void ErrorDetails_reasonStr_set(long j10, ErrorDetails errorDetails, String str);

    public static final native boolean Error_action_get(long j10, Error error);

    public static final native void Error_action_set(long j10, Error error, boolean z10);

    public static final native void Error_addDefaultErrorDetails(long j10, Error error, String str, boolean z10);

    public static final native void Error_addErrorDetails__SWIG_0(long j10, Error error, long j11, ErrorDetails errorDetails);

    public static final native void Error_addErrorDetails__SWIG_1(long j10, Error error, String str, String str2, String str3, boolean z10);

    public static final native short Error_code_get(long j10, Error error);

    public static final native void Error_code_set(long j10, Error error, short s10);

    public static final native long Error_details_get(long j10, Error error);

    public static final native void Error_details_set(long j10, Error error, long j11, ErrorDetails errorDetails);

    public static final native boolean Error_getActionRequired(long j10, Error error);

    public static final native short Error_getErrCode(long j10, Error error);

    public static final native String Error_getErrStr(long j10, Error error);

    public static final native String Error_getErrTitle(long j10, Error error);

    public static final native long Error_getErrorDetails(long j10, Error error);

    public static final native long Error_getRequestId(long j10, Error error);

    public static final native long Error_info_get(long j10, Error error);

    public static final native void Error_info_set(long j10, Error error, long j11, MapStringString mapStringString);

    public static final native String Error_message_get(long j10, Error error);

    public static final native void Error_message_set(long j10, Error error, String str);

    public static final native long Error_request_get(long j10, Error error);

    public static final native void Error_request_set(long j10, Error error, long j11);

    public static final native String Error_title_get(long j10, Error error);

    public static final native void Error_title_set(long j10, Error error, String str);

    public static final native String Formatting_formatPlayMoney(long j10);

    public static final native String Formatting_formatPlayMoneyShort(long j10);

    public static final native String Formatting_formatRealMoney(long j10, String str);

    public static final native String Formatting_formatRealMoneyShort__SWIG_0(long j10, String str);

    public static final native String Formatting_formatRealMoneyShort__SWIG_1(String str, String str2);

    public static final native String Formatting_formatTimeDate(long j10, boolean z10, boolean z11, boolean z12);

    public static final native long GameLimitsUpdateReply_error_get(long j10, GameLimitsUpdateReply gameLimitsUpdateReply);

    public static final native void GameLimitsUpdateReply_error_set(long j10, GameLimitsUpdateReply gameLimitsUpdateReply, long j11, Error error);

    public static final native long GameLimitsUpdateReply_limits_get(long j10, GameLimitsUpdateReply gameLimitsUpdateReply);

    public static final native void GameLimitsUpdateReply_limits_set(long j10, GameLimitsUpdateReply gameLimitsUpdateReply, long j11, VectorLimitInfoUpdateReply vectorLimitInfoUpdateReply);

    public static final native boolean GeoComplyRequest_forceRequest_get(long j10, GeoComplyRequest geoComplyRequest);

    public static final native void GeoComplyRequest_forceRequest_set(long j10, GeoComplyRequest geoComplyRequest, boolean z10);

    public static final native String GeoComplyRequest_geolocationReason_get(long j10, GeoComplyRequest geoComplyRequest);

    public static final native void GeoComplyRequest_geolocationReason_set(long j10, GeoComplyRequest geoComplyRequest, String str);

    public static final native String GeoComplyRequest_license_get(long j10, GeoComplyRequest geoComplyRequest);

    public static final native void GeoComplyRequest_license_set(long j10, GeoComplyRequest geoComplyRequest, String str);

    public static final native String GeoComplyRequest_phone_get(long j10, GeoComplyRequest geoComplyRequest);

    public static final native void GeoComplyRequest_phone_set(long j10, GeoComplyRequest geoComplyRequest, String str);

    public static final native String GeoComplyRequest_sessionId_get(long j10, GeoComplyRequest geoComplyRequest);

    public static final native void GeoComplyRequest_sessionId_set(long j10, GeoComplyRequest geoComplyRequest, String str);

    public static final native String GeoComplyRequest_userId_get(long j10, GeoComplyRequest geoComplyRequest);

    public static final native void GeoComplyRequest_userId_set(long j10, GeoComplyRequest geoComplyRequest, String str);

    public static final native boolean GeoLocateResponse_isRequestPending_get(long j10, GeoLocateResponse geoLocateResponse);

    public static final native void GeoLocateResponse_isRequestPending_set(long j10, GeoLocateResponse geoLocateResponse, boolean z10);

    public static final native int GeoLocateResponse_locationPermissionMissing_get(long j10, GeoLocateResponse geoLocateResponse);

    public static final native void GeoLocateResponse_locationPermissionMissing_set(long j10, GeoLocateResponse geoLocateResponse, int i10);

    public static final native int GeoLocateResponse_retCode_get(long j10, GeoLocateResponse geoLocateResponse);

    public static final native void GeoLocateResponse_retCode_set(long j10, GeoLocateResponse geoLocateResponse, int i10);

    public static final native long LastLoginInfo_epochTime_get(long j10, LastLoginInfo lastLoginInfo);

    public static final native void LastLoginInfo_epochTime_set(long j10, LastLoginInfo lastLoginInfo, long j11);

    public static final native String LastLoginInfo_ip_get(long j10, LastLoginInfo lastLoginInfo);

    public static final native void LastLoginInfo_ip_set(long j10, LastLoginInfo lastLoginInfo, String str);

    public static final native String LastLoginInfo_message_get(long j10, LastLoginInfo lastLoginInfo);

    public static final native void LastLoginInfo_message_set(long j10, LastLoginInfo lastLoginInfo, String str);

    public static final native String LicenseMismatchInfo_countryCode_get(long j10, LicenseMismatchInfo licenseMismatchInfo);

    public static final native void LicenseMismatchInfo_countryCode_set(long j10, LicenseMismatchInfo licenseMismatchInfo, String str);

    public static final native int LicenseMismatchInfo_licenseId_get(long j10, LicenseMismatchInfo licenseMismatchInfo);

    public static final native void LicenseMismatchInfo_licenseId_set(long j10, LicenseMismatchInfo licenseMismatchInfo, int i10);

    public static final native String LicenseMismatchInfo_stateCode_get(long j10, LicenseMismatchInfo licenseMismatchInfo);

    public static final native void LicenseMismatchInfo_stateCode_set(long j10, LicenseMismatchInfo licenseMismatchInfo, String str);

    public static final native long LimitInfoUpdateReply_amount_get(long j10, LimitInfoUpdateReply limitInfoUpdateReply);

    public static final native void LimitInfoUpdateReply_amount_set(long j10, LimitInfoUpdateReply limitInfoUpdateReply, long j11);

    public static final native String LimitInfoUpdateReply_currency_get(long j10, LimitInfoUpdateReply limitInfoUpdateReply);

    public static final native void LimitInfoUpdateReply_currency_set(long j10, LimitInfoUpdateReply limitInfoUpdateReply, String str);

    public static final native long LimitInfoUpdateReply_currentAmount_get(long j10, LimitInfoUpdateReply limitInfoUpdateReply);

    public static final native void LimitInfoUpdateReply_currentAmount_set(long j10, LimitInfoUpdateReply limitInfoUpdateReply, long j11);

    public static final native long LimitInfoUpdateReply_enforceLimitDate_get(long j10, LimitInfoUpdateReply limitInfoUpdateReply);

    public static final native void LimitInfoUpdateReply_enforceLimitDate_set(long j10, LimitInfoUpdateReply limitInfoUpdateReply, long j11);

    public static final native long LimitInfoUpdateReply_error_get(long j10, LimitInfoUpdateReply limitInfoUpdateReply);

    public static final native void LimitInfoUpdateReply_error_set(long j10, LimitInfoUpdateReply limitInfoUpdateReply, long j11, Error error);

    public static final native String LimitInfoUpdateReply_info_get(long j10, LimitInfoUpdateReply limitInfoUpdateReply);

    public static final native void LimitInfoUpdateReply_info_set(long j10, LimitInfoUpdateReply limitInfoUpdateReply, String str);

    public static final native int LimitInfoUpdateReply_type_get(long j10, LimitInfoUpdateReply limitInfoUpdateReply);

    public static final native void LimitInfoUpdateReply_type_set(long j10, LimitInfoUpdateReply limitInfoUpdateReply, int i10);

    public static final native long LimitInfo_amount_get(long j10, LimitInfo limitInfo);

    public static final native void LimitInfo_amount_set(long j10, LimitInfo limitInfo, long j11);

    public static final native String LimitInfo_currency_get(long j10, LimitInfo limitInfo);

    public static final native void LimitInfo_currency_set(long j10, LimitInfo limitInfo, String str);

    public static final native long LimitInfo_enforceLimitDate_get(long j10, LimitInfo limitInfo);

    public static final native void LimitInfo_enforceLimitDate_set(long j10, LimitInfo limitInfo, long j11);

    public static final native long LimitInfo_maxLimit_get(long j10, LimitInfo limitInfo);

    public static final native void LimitInfo_maxLimit_set(long j10, LimitInfo limitInfo, long j11);

    public static final native long LimitInfo_minLimit_get(long j10, LimitInfo limitInfo);

    public static final native void LimitInfo_minLimit_set(long j10, LimitInfo limitInfo, long j11);

    public static final native int LimitInfo_type_get(long j10, LimitInfo limitInfo);

    public static final native void LimitInfo_type_set(long j10, LimitInfo limitInfo, int i10);

    public static final native void Logger_Listener_change_ownership(Logger.Listener listener, long j10, boolean z10);

    public static final native void Logger_Listener_director_connect(Logger.Listener listener, long j10, boolean z10, boolean z11);

    public static final native void Logger_Listener_onLogsSent(long j10, Logger.Listener listener, long j11);

    public static final native void Logger_Listener_onLogsSentError(long j10, Logger.Listener listener, long j11, Error error, long j12, SendLogsInfo sendLogsInfo);

    public static final native void Logger_Listener_onLogsSentErrorSwigExplicitListener(long j10, Logger.Listener listener, long j11, Error error, long j12, SendLogsInfo sendLogsInfo);

    public static final native void Logger_Listener_onLogsSentEx(long j10, Logger.Listener listener, long j11, String str);

    public static final native void Logger_Listener_onLogsSentExSwigExplicitListener(long j10, Logger.Listener listener, long j11, String str);

    public static final native void Logger_Listener_onLogsSentSwigExplicitListener(long j10, Logger.Listener listener, long j11);

    public static final native void Logger_log(boolean z10, String str);

    public static final native void Logger_logEvent(String str, String str2);

    public static final native void Logger_logTechSpecsInfo();

    public static final native void Logger_reportError(String str);

    public static final native long Logger_sendLogs__SWIG_0(String str, boolean z10);

    public static final native long Logger_sendLogs__SWIG_1(String str);

    public static final native long Logger_sendLogs__SWIG_2();

    public static final native String MapStringString_Iterator_getKey(long j10, MapStringString.Iterator iterator);

    public static final native long MapStringString_Iterator_getNextUnchecked(long j10, MapStringString.Iterator iterator);

    public static final native String MapStringString_Iterator_getValue(long j10, MapStringString.Iterator iterator);

    public static final native boolean MapStringString_Iterator_isNot(long j10, MapStringString.Iterator iterator, long j11, MapStringString.Iterator iterator2);

    public static final native void MapStringString_Iterator_setValue(long j10, MapStringString.Iterator iterator, String str);

    public static final native long MapStringString_begin(long j10, MapStringString mapStringString);

    public static final native void MapStringString_clear(long j10, MapStringString mapStringString);

    public static final native boolean MapStringString_containsImpl(long j10, MapStringString mapStringString, String str);

    public static final native long MapStringString_end(long j10, MapStringString mapStringString);

    public static final native long MapStringString_find(long j10, MapStringString mapStringString, String str);

    public static final native boolean MapStringString_isEmpty(long j10, MapStringString mapStringString);

    public static final native void MapStringString_putUnchecked(long j10, MapStringString mapStringString, String str, String str2);

    public static final native void MapStringString_removeUnchecked(long j10, MapStringString mapStringString, long j11, MapStringString.Iterator iterator);

    public static final native int MapStringString_sizeImpl(long j10, MapStringString mapStringString);

    public static final native int MapUserDataUpdateToString_Iterator_getKey(long j10, MapUserDataUpdateToString.Iterator iterator);

    public static final native long MapUserDataUpdateToString_Iterator_getNextUnchecked(long j10, MapUserDataUpdateToString.Iterator iterator);

    public static final native String MapUserDataUpdateToString_Iterator_getValue(long j10, MapUserDataUpdateToString.Iterator iterator);

    public static final native boolean MapUserDataUpdateToString_Iterator_isNot(long j10, MapUserDataUpdateToString.Iterator iterator, long j11, MapUserDataUpdateToString.Iterator iterator2);

    public static final native void MapUserDataUpdateToString_Iterator_setValue(long j10, MapUserDataUpdateToString.Iterator iterator, String str);

    public static final native long MapUserDataUpdateToString_begin(long j10, MapUserDataUpdateToString mapUserDataUpdateToString);

    public static final native void MapUserDataUpdateToString_clear(long j10, MapUserDataUpdateToString mapUserDataUpdateToString);

    public static final native boolean MapUserDataUpdateToString_containsImpl(long j10, MapUserDataUpdateToString mapUserDataUpdateToString, int i10);

    public static final native long MapUserDataUpdateToString_end(long j10, MapUserDataUpdateToString mapUserDataUpdateToString);

    public static final native long MapUserDataUpdateToString_find(long j10, MapUserDataUpdateToString mapUserDataUpdateToString, int i10);

    public static final native boolean MapUserDataUpdateToString_isEmpty(long j10, MapUserDataUpdateToString mapUserDataUpdateToString);

    public static final native void MapUserDataUpdateToString_putUnchecked(long j10, MapUserDataUpdateToString mapUserDataUpdateToString, int i10, String str);

    public static final native void MapUserDataUpdateToString_removeUnchecked(long j10, MapUserDataUpdateToString mapUserDataUpdateToString, long j11, MapUserDataUpdateToString.Iterator iterator);

    public static final native int MapUserDataUpdateToString_sizeImpl(long j10, MapUserDataUpdateToString mapUserDataUpdateToString);

    public static final native int MiniGameInfo_miniGameType_get(long j10, MiniGameInfo miniGameInfo);

    public static final native void MiniGameInfo_miniGameType_set(long j10, MiniGameInfo miniGameInfo, int i10);

    public static final native String MiniGameInfo_tag_get(long j10, MiniGameInfo miniGameInfo);

    public static final native void MiniGameInfo_tag_set(long j10, MiniGameInfo miniGameInfo, String str);

    public static final native long OfflineEvents_accountUpdates_get(long j10, OfflineEvents offlineEvents);

    public static final native void OfflineEvents_accountUpdates_set(long j10, OfflineEvents offlineEvents, long j11, VectorString vectorString);

    public static final native String OfflineEvents_subTitle_get(long j10, OfflineEvents offlineEvents);

    public static final native void OfflineEvents_subTitle_set(long j10, OfflineEvents offlineEvents, String str);

    public static final native String OfflineEvents_title_get(long j10, OfflineEvents offlineEvents);

    public static final native void OfflineEvents_title_set(long j10, OfflineEvents offlineEvents, String str);

    public static final native long OfflineEvents_transactions_get(long j10, OfflineEvents offlineEvents);

    public static final native void OfflineEvents_transactions_set(long j10, OfflineEvents offlineEvents, long j11, VectorString vectorString);

    public static final native long RefillPlayMoneyInfo_allowedForPeriod_get(long j10, RefillPlayMoneyInfo refillPlayMoneyInfo);

    public static final native void RefillPlayMoneyInfo_allowedForPeriod_set(long j10, RefillPlayMoneyInfo refillPlayMoneyInfo, long j11);

    public static final native long RefillPlayMoneyInfo_currentAllowed_get(long j10, RefillPlayMoneyInfo refillPlayMoneyInfo);

    public static final native void RefillPlayMoneyInfo_currentAllowed_set(long j10, RefillPlayMoneyInfo refillPlayMoneyInfo, long j11);

    public static final native long RefillPlayMoneyInfo_nextRefillTimeStamp_get(long j10, RefillPlayMoneyInfo refillPlayMoneyInfo);

    public static final native void RefillPlayMoneyInfo_nextRefillTimeStamp_set(long j10, RefillPlayMoneyInfo refillPlayMoneyInfo, long j11);

    public static final native int RefillPlayMoneyInfo_periodSec_get(long j10, RefillPlayMoneyInfo refillPlayMoneyInfo);

    public static final native void RefillPlayMoneyInfo_periodSec_set(long j10, RefillPlayMoneyInfo refillPlayMoneyInfo, int i10);

    public static final native long RefillPlayMoneyInfo_targetRefillAmnt_get(long j10, RefillPlayMoneyInfo refillPlayMoneyInfo);

    public static final native void RefillPlayMoneyInfo_targetRefillAmnt_set(long j10, RefillPlayMoneyInfo refillPlayMoneyInfo, long j11);

    public static final native long RefillPlayMoneyResult_SWIGUpcast(long j10);

    public static final native long RefillPlayMoneyResult_refillAmount_get(long j10, RefillPlayMoneyResult refillPlayMoneyResult);

    public static final native void RefillPlayMoneyResult_refillAmount_set(long j10, RefillPlayMoneyResult refillPlayMoneyResult, long j11);

    public static final native int RefillPlayMoneyResult_status_get(long j10, RefillPlayMoneyResult refillPlayMoneyResult);

    public static final native void RefillPlayMoneyResult_status_set(long j10, RefillPlayMoneyResult refillPlayMoneyResult, int i10);

    public static final native long RefillPlayMoneyResult_updatedBalance_get(long j10, RefillPlayMoneyResult refillPlayMoneyResult);

    public static final native void RefillPlayMoneyResult_updatedBalance_set(long j10, RefillPlayMoneyResult refillPlayMoneyResult, long j11);

    public static final native long RegionDescription_SWIGUpcast(long j10);

    public static final native String RegionDescription_regionCode_get(long j10, RegionDescription regionDescription);

    public static final native void RegionDescription_regionCode_set(long j10, RegionDescription regionDescription, String str);

    public static final native void Regulator_Listener_change_ownership(Regulator.Listener listener, long j10, boolean z10);

    public static final native void Regulator_Listener_director_connect(Regulator.Listener listener, long j10, boolean z10, boolean z11);

    public static final native void Regulator_Listener_onGetAvailableChallengeQuestions(long j10, Regulator.Listener listener, long j11, long j12, VectorChallengeQuestion vectorChallengeQuestion);

    public static final native void Regulator_Listener_onGetAvailableChallengeQuestionsError(long j10, Regulator.Listener listener, long j11, Error error);

    public static final native void Regulator_Listener_onGetAvailableChallengeQuestionsErrorSwigExplicitListener(long j10, Regulator.Listener listener, long j11, Error error);

    public static final native void Regulator_Listener_onGetAvailableChallengeQuestionsSwigExplicitListener(long j10, Regulator.Listener listener, long j11, long j12, VectorChallengeQuestion vectorChallengeQuestion);

    public static final native void Regulator_Listener_onPanicSelfExcludeError(long j10, Regulator.Listener listener, long j11, Error error);

    public static final native void Regulator_Listener_onPanicSelfExcludeErrorSwigExplicitListener(long j10, Regulator.Listener listener, long j11, Error error);

    public static final native void Regulator_Listener_onPanicSelfExcluded(long j10, Regulator.Listener listener, long j11, int i10);

    public static final native void Regulator_Listener_onPanicSelfExcludedSwigExplicitListener(long j10, Regulator.Listener listener, long j11, int i10);

    public static final native void Regulator_Listener_onPeriodicSessionReminderSwigExplicitListener__SWIG_0(long j10, Regulator.Listener listener, String str, String str2, String str3, String str4);

    public static final native void Regulator_Listener_onPeriodicSessionReminderSwigExplicitListener__SWIG_1(long j10, Regulator.Listener listener, String str);

    public static final native void Regulator_Listener_onPeriodicSessionReminder__SWIG_0(long j10, Regulator.Listener listener, String str, String str2, String str3, String str4);

    public static final native void Regulator_Listener_onPeriodicSessionReminder__SWIG_1(long j10, Regulator.Listener listener, String str);

    public static final native void Regulator_Listener_onRequestReinstateAccount(long j10, Regulator.Listener listener, long j11);

    public static final native void Regulator_Listener_onRequestReinstateAccountError(long j10, Regulator.Listener listener, long j11, Error error);

    public static final native void Regulator_Listener_onRequestReinstateAccountErrorSwigExplicitListener(long j10, Regulator.Listener listener, long j11, Error error);

    public static final native void Regulator_Listener_onRequestReinstateAccountSwigExplicitListener(long j10, Regulator.Listener listener, long j11);

    public static final native void Regulator_Listener_onSetChangePasswordReminder(long j10, Regulator.Listener listener, long j11);

    public static final native void Regulator_Listener_onSetChangePasswordReminderError(long j10, Regulator.Listener listener, long j11, Error error);

    public static final native void Regulator_Listener_onSetChangePasswordReminderErrorSwigExplicitListener(long j10, Regulator.Listener listener, long j11, Error error);

    public static final native void Regulator_Listener_onSetChangePasswordReminderSwigExplicitListener(long j10, Regulator.Listener listener, long j11);

    public static final native void Regulator_Listener_onSrvActionRequest(long j10, Regulator.Listener listener, int i10, long j11);

    public static final native void Regulator_Listener_onSrvActionRequestError(long j10, Regulator.Listener listener, int i10, long j11, Error error);

    public static final native void Regulator_Listener_onSrvActionRequestErrorSwigExplicitListener(long j10, Regulator.Listener listener, int i10, long j11, Error error);

    public static final native void Regulator_Listener_onSrvActionRequestSwigExplicitListener(long j10, Regulator.Listener listener, int i10, long j11);

    public static final native boolean Regulator_checkAccountValidationMessageOnOpenGame();

    public static final native void Regulator_forceShowAccountValidationReminder();

    public static final native int Regulator_getAMLNudgeStatus();

    public static final native int Regulator_getAMLStatus();

    public static final native long Regulator_getAvailableChallengeQuestions();

    public static final native int Regulator_getLegalAge();

    public static final native long Regulator_getLoginLimitTime();

    public static final native boolean Regulator_isAMLVerifyAccountCTAVisible();

    public static final native boolean Regulator_isAMLVerifyAccountVisible();

    public static final native boolean Regulator_isAutomaticWithdrawalLimitVisible();

    public static final native boolean Regulator_isDepositLimitsVisible();

    public static final native boolean Regulator_isDutchRestricted();

    public static final native boolean Regulator_isEmailVerified();

    public static final native boolean Regulator_isLimitedConnection();

    public static final native boolean Regulator_isLoginLimitTimerVisible();

    public static final native boolean Regulator_isMigrationModeActive();

    public static final native boolean Regulator_isNetDepositLimitVisible();

    public static final native boolean Regulator_isPanicButtonVisible();

    public static final native boolean Regulator_isPeriodicSessionReminderVisible();

    public static final native boolean Regulator_isPokerLimitVisible();

    public static final native boolean Regulator_isReloginRequested();

    public static final native boolean Regulator_isRestrictDailyLoginTimeVisible();

    public static final native boolean Regulator_isRestrictLossLimitVisible();

    public static final native boolean Regulator_isRestrictNumberOfLoginsVisible();

    public static final native boolean Regulator_isRestrictPlayingTimeExtendedVisible();

    public static final native boolean Regulator_isRestrictTimeBetweenLoginsVisible();

    public static final native boolean Regulator_isRestrictVolumeOfBetVisible();

    public static final native boolean Regulator_isServerTimeVisible();

    public static final native boolean Regulator_isSessionSummaryOnLogoutVisible();

    public static final native boolean Regulator_isSessionTimerVisible();

    public static final native boolean Regulator_isTaxEventsVisible();

    public static final native boolean Regulator_isUserAMLSuspended();

    public static final native boolean Regulator_isValidateAVCVisible();

    public static final native boolean Regulator_isVerifyAccountCTAVisible();

    public static final native boolean Regulator_isWebRMFReloginRequired(String str);

    public static final native long Regulator_requestPanicSelfExclusion();

    public static final native long Regulator_requestReinstateAccount(int i10);

    public static final native long Regulator_requestSrvAction(int i10);

    public static final native long Regulator_setChangePasswordReminder(boolean z10);

    public static final native boolean Regulator_showEmailVerificationBeforeCashier();

    public static final native boolean Regulator_showStateListForRegistration(String str);

    public static final native String ReportInstallationData_amsMid_get(long j10, ReportInstallationData reportInstallationData);

    public static final native void ReportInstallationData_amsMid_set(long j10, ReportInstallationData reportInstallationData, String str);

    public static final native String ReportInstallationData_appPackageName_get(long j10, ReportInstallationData reportInstallationData);

    public static final native void ReportInstallationData_appPackageName_set(long j10, ReportInstallationData reportInstallationData, String str);

    public static final native String ReportInstallationData_appsFlyerDeviceID_get(long j10, ReportInstallationData reportInstallationData);

    public static final native void ReportInstallationData_appsFlyerDeviceID_set(long j10, ReportInstallationData reportInstallationData, String str);

    public static final native String ReportInstallationData_clickTime_get(long j10, ReportInstallationData reportInstallationData);

    public static final native void ReportInstallationData_clickTime_set(long j10, ReportInstallationData reportInstallationData, String str);

    public static final native String ReportInstallationData_googleClickID_get(long j10, ReportInstallationData reportInstallationData);

    public static final native void ReportInstallationData_googleClickID_set(long j10, ReportInstallationData reportInstallationData, String str);

    public static final native String ReportInstallationData_signalID_get(long j10, ReportInstallationData reportInstallationData);

    public static final native void ReportInstallationData_signalID_set(long j10, ReportInstallationData reportInstallationData, String str);

    public static final native long RequestGameLimitsReply_error_get(long j10, RequestGameLimitsReply requestGameLimitsReply);

    public static final native void RequestGameLimitsReply_error_set(long j10, RequestGameLimitsReply requestGameLimitsReply, long j11, Error error);

    public static final native long RequestGameLimitsReply_limits_get(long j10, RequestGameLimitsReply requestGameLimitsReply);

    public static final native void RequestGameLimitsReply_limits_set(long j10, RequestGameLimitsReply requestGameLimitsReply, long j11, VectorLimitInfo vectorLimitInfo);

    public static final native long RevalidationOptions_challengeQuestions_get(long j10, RevalidationOptions revalidationOptions);

    public static final native void RevalidationOptions_challengeQuestions_set(long j10, RevalidationOptions revalidationOptions, long j11, VectorString vectorString);

    public static final native String RevalidationOptions_phoneMask_get(long j10, RevalidationOptions revalidationOptions);

    public static final native void RevalidationOptions_phoneMask_set(long j10, RevalidationOptions revalidationOptions, String str);

    public static final native long RevalidationOptions_revalidationMethods_get(long j10, RevalidationOptions revalidationOptions);

    public static final native void RevalidationOptions_revalidationMethods_set(long j10, RevalidationOptions revalidationOptions, long j11, VectorRevalidationMethod vectorRevalidationMethod);

    public static final native String SendLogsInfo_archivePath_get(long j10, SendLogsInfo sendLogsInfo);

    public static final native void SendLogsInfo_archivePath_set(long j10, SendLogsInfo sendLogsInfo, String str);

    public static final native String SendLogsInfo_attachmentName_get(long j10, SendLogsInfo sendLogsInfo);

    public static final native void SendLogsInfo_attachmentName_set(long j10, SendLogsInfo sendLogsInfo, String str);

    public static final native String SendLogsInfo_mailTo_get(long j10, SendLogsInfo sendLogsInfo);

    public static final native void SendLogsInfo_mailTo_set(long j10, SendLogsInfo sendLogsInfo, String str);

    public static final native String SendLogsInfo_message_get(long j10, SendLogsInfo sendLogsInfo);

    public static final native void SendLogsInfo_message_set(long j10, SendLogsInfo sendLogsInfo, String str);

    public static final native String SendLogsInfo_subject_get(long j10, SendLogsInfo sendLogsInfo);

    public static final native void SendLogsInfo_subject_set(long j10, SendLogsInfo sendLogsInfo, String str);

    public static final native long SessionStatus_balance_get(long j10, SessionStatus sessionStatus);

    public static final native void SessionStatus_balance_set(long j10, SessionStatus sessionStatus, long j11);

    public static final native String SessionStatus_currency_get(long j10, SessionStatus sessionStatus);

    public static final native void SessionStatus_currency_set(long j10, SessionStatus sessionStatus, String str);

    public static final native long SessionStatus_limits_get(long j10, SessionStatus sessionStatus);

    public static final native void SessionStatus_limits_set(long j10, SessionStatus sessionStatus, long j11, VectorLimitInfo vectorLimitInfo);

    public static final native long SessionStatus_loss_get(long j10, SessionStatus sessionStatus);

    public static final native void SessionStatus_loss_set(long j10, SessionStatus sessionStatus, long j11);

    public static final native boolean SessionStatus_sessionStatusBalancesAvailable_get(long j10, SessionStatus sessionStatus);

    public static final native void SessionStatus_sessionStatusBalancesAvailable_set(long j10, SessionStatus sessionStatus, boolean z10);

    public static final native long SessionStatus_wager_get(long j10, SessionStatus sessionStatus);

    public static final native void SessionStatus_wager_set(long j10, SessionStatus sessionStatus, long j11);

    public static final native long SessionStatus_win_get(long j10, SessionStatus sessionStatus);

    public static final native void SessionStatus_win_set(long j10, SessionStatus sessionStatus, long j11);

    public static final native String Settings_appDomainName_get(long j10, Settings settings);

    public static final native void Settings_appDomainName_set(long j10, Settings settings, String str);

    public static final native long Settings_appFeatures_get(long j10, Settings settings);

    public static final native void Settings_appFeatures_set(long j10, Settings settings, long j11);

    public static final native String Settings_baseTranslationsPath_get(long j10, Settings settings);

    public static final native void Settings_baseTranslationsPath_set(long j10, Settings settings, String str);

    public static final native int Settings_brand_get(long j10, Settings settings);

    public static final native void Settings_brand_set(long j10, Settings settings, int i10);

    public static final native int Settings_clientType_get(long j10, Settings settings);

    public static final native void Settings_clientType_set(long j10, Settings settings, int i10);

    public static final native boolean Settings_connect_get(long j10, Settings settings);

    public static final native void Settings_connect_set(long j10, Settings settings, boolean z10);

    public static final native boolean Settings_dealJackpotsEnabled_get(long j10, Settings settings);

    public static final native void Settings_dealJackpotsEnabled_set(long j10, Settings settings, boolean z10);

    public static final native int Settings_downloadSource_get(long j10, Settings settings);

    public static final native void Settings_downloadSource_set(long j10, Settings settings, int i10);

    public static final native int Settings_environment_get(long j10, Settings settings);

    public static final native void Settings_environment_set(long j10, Settings settings, int i10);

    public static final native boolean Settings_internalBuild_get(long j10, Settings settings);

    public static final native void Settings_internalBuild_set(long j10, Settings settings, boolean z10);

    public static final native int Settings_license_get(long j10, Settings settings);

    public static final native void Settings_license_set(long j10, Settings settings, int i10);

    public static final native int Settings_locale_get(long j10, Settings settings);

    public static final native void Settings_locale_set(long j10, Settings settings, int i10);

    public static final native long Settings_portP_get(long j10, Settings settings);

    public static final native void Settings_portP_set(long j10, Settings settings, long j11);

    public static final native long Settings_portR_get(long j10, Settings settings);

    public static final native void Settings_portR_set(long j10, Settings settings, long j11);

    public static final native int Settings_productId_get(long j10, Settings settings);

    public static final native void Settings_productId_set(long j10, Settings settings, int i10);

    public static final native String Settings_ramUrl_get(long j10, Settings settings);

    public static final native void Settings_ramUrl_set(long j10, Settings settings, String str);

    public static final native String Settings_referenceDomainName_get(long j10, Settings settings);

    public static final native void Settings_referenceDomainName_set(long j10, Settings settings, String str);

    public static final native String Settings_starsDomainName_get(long j10, Settings settings);

    public static final native void Settings_starsDomainName_set(long j10, Settings settings, String str);

    public static final native int Settings_timeZone_get(long j10, Settings settings);

    public static final native void Settings_timeZone_set(long j10, Settings settings, int i10);

    public static final native String Settings_translationFileName_get(long j10, Settings settings);

    public static final native void Settings_translationFileName_set(long j10, Settings settings, String str);

    public static final native long Settings_urlSchemeNames_get(long j10, Settings settings);

    public static final native void Settings_urlSchemeNames_set(long j10, Settings settings, long j11, VectorString vectorString);

    public static final native boolean Settings_useExternalReporting_get(long j10, Settings settings);

    public static final native void Settings_useExternalReporting_set(long j10, Settings settings, boolean z10);

    public static final native long Settings_webUrlOverrides_get(long j10, Settings settings);

    public static final native void Settings_webUrlOverrides_set(long j10, Settings settings, long j11, MapStringString mapStringString);

    public static final native boolean Settings_withPoker_get(long j10, Settings settings);

    public static final native void Settings_withPoker_set(long j10, Settings settings, boolean z10);

    public static final native String SignUpInfo_countryCode_get(long j10, SignUpInfo signUpInfo);

    public static final native void SignUpInfo_countryCode_set(long j10, SignUpInfo signUpInfo, String str);

    public static final native long SignUpInfo_dateOfBirthDay_get(long j10, SignUpInfo signUpInfo);

    public static final native void SignUpInfo_dateOfBirthDay_set(long j10, SignUpInfo signUpInfo, long j11);

    public static final native long SignUpInfo_dateOfBirthMonth_get(long j10, SignUpInfo signUpInfo);

    public static final native void SignUpInfo_dateOfBirthMonth_set(long j10, SignUpInfo signUpInfo, long j11);

    public static final native long SignUpInfo_dateOfBirthYear_get(long j10, SignUpInfo signUpInfo);

    public static final native void SignUpInfo_dateOfBirthYear_set(long j10, SignUpInfo signUpInfo, long j11);

    public static final native String SignUpInfo_email_get(long j10, SignUpInfo signUpInfo);

    public static final native void SignUpInfo_email_set(long j10, SignUpInfo signUpInfo, String str);

    public static final native long SignUpInfo_nationalDocumentType_get(long j10, SignUpInfo signUpInfo);

    public static final native void SignUpInfo_nationalDocumentType_set(long j10, SignUpInfo signUpInfo, long j11);

    public static final native String SignUpInfo_nationalDocument_get(long j10, SignUpInfo signUpInfo);

    public static final native void SignUpInfo_nationalDocument_set(long j10, SignUpInfo signUpInfo, String str);

    public static final native String SignUpInfo_password_get(long j10, SignUpInfo signUpInfo);

    public static final native void SignUpInfo_password_set(long j10, SignUpInfo signUpInfo, String str);

    public static final native String SignUpInfo_promoCode_get(long j10, SignUpInfo signUpInfo);

    public static final native void SignUpInfo_promoCode_set(long j10, SignUpInfo signUpInfo, String str);

    public static final native String SignUpInfo_stateCode_get(long j10, SignUpInfo signUpInfo);

    public static final native void SignUpInfo_stateCode_set(long j10, SignUpInfo signUpInfo, String str);

    public static final native boolean SignUpInfo_subcribeToOffers_get(long j10, SignUpInfo signUpInfo);

    public static final native void SignUpInfo_subcribeToOffers_set(long j10, SignUpInfo signUpInfo, boolean z10);

    public static final native String SignUpInfo_userId_get(long j10, SignUpInfo signUpInfo);

    public static final native void SignUpInfo_userId_set(long j10, SignUpInfo signUpInfo, String str);

    public static final native boolean SrvAppDelegate_areVoiceCallsSupported(long j10, SrvAppDelegate srvAppDelegate);

    public static final native void SrvAppDelegate_change_ownership(SrvAppDelegate srvAppDelegate, long j10, boolean z10);

    public static final native boolean SrvAppDelegate_createLogcatFile(long j10, SrvAppDelegate srvAppDelegate);

    public static final native void SrvAppDelegate_director_connect(SrvAppDelegate srvAppDelegate, long j10, boolean z10, boolean z11);

    public static final native String SrvAppDelegate_formatDateTimeWithSecTZ(long j10, SrvAppDelegate srvAppDelegate, String str);

    public static final native void SrvAppDelegate_geoLocationMissingPermissionDetected(long j10, SrvAppDelegate srvAppDelegate, int i10);

    public static final native long SrvAppDelegate_getAppInstallTime(long j10, SrvAppDelegate srvAppDelegate);

    public static final native String SrvAppDelegate_getAppName(long j10, SrvAppDelegate srvAppDelegate);

    public static final native String SrvAppDelegate_getAppVersion(long j10, SrvAppDelegate srvAppDelegate);

    public static final native Object SrvAppDelegate_getAssetManager(long j10, SrvAppDelegate srvAppDelegate);

    public static final native byte[] SrvAppDelegate_getBytesForFile(long j10, SrvAppDelegate srvAppDelegate, String str);

    public static final native String SrvAppDelegate_getCachePath(long j10, SrvAppDelegate srvAppDelegate);

    public static final native int SrvAppDelegate_getConnectionStatus(long j10, SrvAppDelegate srvAppDelegate);

    public static final native String SrvAppDelegate_getCurrentNetworkConnectionType(long j10, SrvAppDelegate srvAppDelegate);

    public static final native String SrvAppDelegate_getCurrentNetworkConnectionTypeSubName(long j10, SrvAppDelegate srvAppDelegate);

    public static final native String SrvAppDelegate_getDeviceBatch(long j10, SrvAppDelegate srvAppDelegate);

    public static final native String SrvAppDelegate_getDeviceModel(long j10, SrvAppDelegate srvAppDelegate);

    public static final native String SrvAppDelegate_getDeviceModelName(long j10, SrvAppDelegate srvAppDelegate);

    public static final native long SrvAppDelegate_getDisplays(long j10, SrvAppDelegate srvAppDelegate);

    public static final native String SrvAppDelegate_getHttpsProxy(long j10, SrvAppDelegate srvAppDelegate);

    public static final native int SrvAppDelegate_getInteger(long j10, SrvAppDelegate srvAppDelegate, String str, int i10);

    public static final native String SrvAppDelegate_getKbdLanguage(long j10, SrvAppDelegate srvAppDelegate);

    public static final native String SrvAppDelegate_getLogcatFileName(long j10, SrvAppDelegate srvAppDelegate);

    public static final native String SrvAppDelegate_getMachineId(long j10, SrvAppDelegate srvAppDelegate);

    public static final native String SrvAppDelegate_getMake(long j10, SrvAppDelegate srvAppDelegate);

    public static final native String SrvAppDelegate_getModel(long j10, SrvAppDelegate srvAppDelegate);

    public static final native String SrvAppDelegate_getNetworkCarrierName(long j10, SrvAppDelegate srvAppDelegate);

    public static final native long SrvAppDelegate_getOSInstallTime(long j10, SrvAppDelegate srvAppDelegate);

    public static final native String SrvAppDelegate_getOSLanguage(long j10, SrvAppDelegate srvAppDelegate);

    public static final native String SrvAppDelegate_getOSVersion(long j10, SrvAppDelegate srvAppDelegate);

    public static final native String SrvAppDelegate_getOsBrand(long j10, SrvAppDelegate srvAppDelegate);

    public static final native long SrvAppDelegate_getPhysicalMemory(long j10, SrvAppDelegate srvAppDelegate);

    public static final native double SrvAppDelegate_getScreenSize(long j10, SrvAppDelegate srvAppDelegate);

    public static final native String SrvAppDelegate_getString(long j10, SrvAppDelegate srvAppDelegate, String str);

    public static final native String SrvAppDelegate_getSystemLocale(long j10, SrvAppDelegate srvAppDelegate);

    public static final native int SrvAppDelegate_getTimeOffsetMinutes(long j10, SrvAppDelegate srvAppDelegate);

    public static final native int SrvAppDelegate_getTimeZoneFromSystem(long j10, SrvAppDelegate srvAppDelegate);

    public static final native String SrvAppDelegate_getTimeZoneFullName(long j10, SrvAppDelegate srvAppDelegate);

    public static final native String SrvAppDelegate_getTimeZoneString(long j10, SrvAppDelegate srvAppDelegate);

    public static final native void SrvAppDelegate_invoke(long j10, SrvAppDelegate srvAppDelegate);

    public static final native boolean SrvAppDelegate_isEmulator(long j10, SrvAppDelegate srvAppDelegate);

    public static final native boolean SrvAppDelegate_isLimitedAdvertisingTracking(long j10, SrvAppDelegate srvAppDelegate);

    public static final native boolean SrvAppDelegate_isTabletDevice(long j10, SrvAppDelegate srvAppDelegate);

    public static final native String SrvAppDelegate_loadProfile(long j10, SrvAppDelegate srvAppDelegate);

    public static final native void SrvAppDelegate_logEvent(long j10, SrvAppDelegate srvAppDelegate, String str, String str2);

    public static final native void SrvAppDelegate_logFormattedInfo(long j10, SrvAppDelegate srvAppDelegate, String str, String str2);

    public static final native void SrvAppDelegate_notifyApplicationPause(long j10, SrvAppDelegate srvAppDelegate);

    public static final native void SrvAppDelegate_notifyApplicationResume(long j10, SrvAppDelegate srvAppDelegate);

    public static final native void SrvAppDelegate_performDeviceModdedCheck(long j10, SrvAppDelegate srvAppDelegate);

    public static final native void SrvAppDelegate_postInvoke(long j10, SrvAppDelegate srvAppDelegate);

    public static final native void SrvAppDelegate_remove(long j10, SrvAppDelegate srvAppDelegate, String str);

    public static final native void SrvAppDelegate_reportError(long j10, SrvAppDelegate srvAppDelegate, String str);

    public static final native void SrvAppDelegate_reportLocationData__SWIG_0(long j10, SrvAppDelegate srvAppDelegate, String str);

    public static final native void SrvAppDelegate_reportLocationData__SWIG_1(long j10, SrvAppDelegate srvAppDelegate, String str, int i10);

    public static final native void SrvAppDelegate_saveProfile(long j10, SrvAppDelegate srvAppDelegate, String str);

    public static final native void SrvAppDelegate_setDeviceProbablyRooted(long j10, SrvAppDelegate srvAppDelegate, boolean z10);

    public static final native void SrvAppDelegate_setInteger(long j10, SrvAppDelegate srvAppDelegate, String str, int i10);

    public static final native void SrvAppDelegate_setString(long j10, SrvAppDelegate srvAppDelegate, String str, String str2);

    public static final native void SrvDelegate_change_ownership(SrvDelegate srvDelegate, long j10, boolean z10);

    public static final native void SrvDelegate_director_connect(SrvDelegate srvDelegate, long j10, boolean z10, boolean z11);

    public static final native void SrvDelegate_emulateGeoComply(long j10, SrvDelegate srvDelegate, long j11, GeoComplyRequest geoComplyRequest);

    public static final native void SrvDelegate_emulateGeoComplySwigExplicitSrvDelegate(long j10, SrvDelegate srvDelegate, long j11, GeoComplyRequest geoComplyRequest);

    public static final native boolean SrvDelegate_getAppCfgBool(long j10, SrvDelegate srvDelegate, String str, boolean z10);

    public static final native boolean SrvDelegate_getAppCfgBoolSwigExplicitSrvDelegate(long j10, SrvDelegate srvDelegate, String str, boolean z10);

    public static final native long SrvDelegate_getAppCfgLong(long j10, SrvDelegate srvDelegate, String str, long j11);

    public static final native long SrvDelegate_getAppCfgLongSwigExplicitSrvDelegate(long j10, SrvDelegate srvDelegate, String str, long j11);

    public static final native String SrvDelegate_getAppCfgString(long j10, SrvDelegate srvDelegate, String str, String str2);

    public static final native String SrvDelegate_getAppCfgStringSwigExplicitSrvDelegate(long j10, SrvDelegate srvDelegate, String str, String str2);

    public static final native String SrvDelegate_getAppName(long j10, SrvDelegate srvDelegate);

    public static final native String SrvDelegate_getAppNameSwigExplicitSrvDelegate(long j10, SrvDelegate srvDelegate);

    public static final native String SrvDelegate_getConfigIni(long j10, SrvDelegate srvDelegate);

    public static final native String SrvDelegate_getConfigIniSwigExplicitSrvDelegate(long j10, SrvDelegate srvDelegate);

    public static final native int SrvDelegate_getConnectionStatus(long j10, SrvDelegate srvDelegate);

    public static final native int SrvDelegate_getConnectionStatusSwigExplicitSrvDelegate(long j10, SrvDelegate srvDelegate);

    public static final native String SrvDelegate_getCustomHrefTagUrl(long j10, SrvDelegate srvDelegate, String str);

    public static final native String SrvDelegate_getCustomHrefTagUrlSwigExplicitSrvDelegate(long j10, SrvDelegate srvDelegate, String str);

    public static final native boolean SrvDelegate_isVegasTranslationBrandActive(long j10, SrvDelegate srvDelegate);

    public static final native boolean SrvDelegate_isVegasTranslationBrandActiveSwigExplicitSrvDelegate(long j10, SrvDelegate srvDelegate);

    public static final native String SrvDelegate_overrideUrl(long j10, SrvDelegate srvDelegate, String str, String str2);

    public static final native String SrvDelegate_overrideUrlSwigExplicitSrvDelegate(long j10, SrvDelegate srvDelegate, String str, String str2);

    public static final native void SrvDelegate_reportErrorDetails(long j10, SrvDelegate srvDelegate, long j11, Error error);

    public static final native void SrvDelegate_reportErrorDetailsSwigExplicitSrvDelegate(long j10, SrvDelegate srvDelegate, long j11, Error error);

    public static final native long SrvDelegate_requestGeoLocate(long j10, SrvDelegate srvDelegate, long j11, GeoComplyRequest geoComplyRequest);

    public static final native long SrvDelegate_requestGeoLocateSwigExplicitSrvDelegate(long j10, SrvDelegate srvDelegate, long j11, GeoComplyRequest geoComplyRequest);

    public static final native int SrvDelegate_transformResolverBrand(long j10, SrvDelegate srvDelegate, String str, int i10);

    public static final native int SrvDelegate_transformResolverBrandSwigExplicitSrvDelegate(long j10, SrvDelegate srvDelegate, String str, int i10);

    public static final native String SrvDelegate_transformTag(long j10, SrvDelegate srvDelegate, String str);

    public static final native String SrvDelegate_transformTagSwigExplicitSrvDelegate(long j10, SrvDelegate srvDelegate, String str);

    public static final native long StarsRewardInfo_barProgress_get(long j10, StarsRewardInfo starsRewardInfo);

    public static final native void StarsRewardInfo_barProgress_set(long j10, StarsRewardInfo starsRewardInfo, long j11);

    public static final native long StarsRewardInfo_barTarget_get(long j10, StarsRewardInfo starsRewardInfo);

    public static final native void StarsRewardInfo_barTarget_set(long j10, StarsRewardInfo starsRewardInfo, long j11);

    public static final native long StarsRewardInfo_starsRewardCount_get(long j10, StarsRewardInfo starsRewardInfo);

    public static final native void StarsRewardInfo_starsRewardCount_set(long j10, StarsRewardInfo starsRewardInfo, long j11);

    public static final native int StarsRewardInfo_starsRewardStatus_get(long j10, StarsRewardInfo starsRewardInfo);

    public static final native void StarsRewardInfo_starsRewardStatus_set(long j10, StarsRewardInfo starsRewardInfo, int i10);

    public static final native void Subscription_Listener_change_ownership(Subscription.Listener listener, long j10, boolean z10);

    public static final native void Subscription_Listener_director_connect(Subscription.Listener listener, long j10, boolean z10, boolean z11);

    public static final native void Subscription_Listener_onMilestoneCounterUpdated(long j10, Subscription.Listener listener, String str);

    public static final native void Subscription_Listener_onMilestoneCounterUpdatedSwigExplicitListener(long j10, Subscription.Listener listener, String str);

    public static final native void Subscription_Listener_onMilestoneStatusUpdated(long j10, Subscription.Listener listener, long j11, String str, String str2, String str3);

    public static final native void Subscription_Listener_onMilestoneStatusUpdatedSwigExplicitListener(long j10, Subscription.Listener listener, long j11, String str, String str2, String str3);

    public static final native void Subscription_Listener_onTheDealJackpotChange(long j10, Subscription.Listener listener, long j11, int i10, int i11);

    public static final native void Subscription_Listener_onTheDealJackpotChangeSwigExplicitListener(long j10, Subscription.Listener listener, long j11, int i10, int i11);

    public static final native void Subscription_Listener_onTheDealMiniGameVisiblilityChanged(long j10, Subscription.Listener listener, boolean z10);

    public static final native void Subscription_Listener_onTheDealMiniGameVisiblilityChangedSwigExplicitListener(long j10, Subscription.Listener listener, boolean z10);

    public static final native String Subscription_getMilestoneCounter();

    public static final native long Subscription_getMiniGameResolverTag__SWIG_0(long j10);

    public static final native long Subscription_getMiniGameResolverTag__SWIG_1(String str, String str2, String str3);

    public static final native long Subscription_getTheDealMiniGameDefaultInfo();

    public static final native boolean Subscription_isTheDealMiniGameVisible();

    public static final native void Subscription_requestTheDealJackpotData();

    public static void SwigDirector_Authentication_Listener_onAccountValidationReminder(Authentication.Listener listener, String str, String str2, String str3, boolean z10) {
        listener.onAccountValidationReminder(str, str2, str3, z10);
    }

    public static void SwigDirector_Authentication_Listener_onActionRequested(Authentication.Listener listener, long j10) {
        listener.onActionRequested(new ActionRequest(j10, true));
    }

    public static void SwigDirector_Authentication_Listener_onActivateRsa(Authentication.Listener listener, long j10) {
        listener.onActivateRsa(j10);
    }

    public static void SwigDirector_Authentication_Listener_onActivateRsaError(Authentication.Listener listener, long j10) {
        listener.onActivateRsaError(new Error(j10, true));
    }

    public static void SwigDirector_Authentication_Listener_onAvcReminder(Authentication.Listener listener, long j10, boolean z10, String str, int i10) {
        listener.onAvcReminder(j10, z10, str, PYRAccountValidationEventType.swigToEnum(i10));
    }

    public static void SwigDirector_Authentication_Listener_onBduaError(Authentication.Listener listener, long j10) {
        listener.onBduaError(new Error(j10, true));
    }

    public static void SwigDirector_Authentication_Listener_onBduaUpdated(Authentication.Listener listener, long j10, long j11) {
        listener.onBduaUpdated(j10, new Bdua(j11, true));
    }

    public static void SwigDirector_Authentication_Listener_onCanCreateNewAccount(Authentication.Listener listener, long j10) {
        listener.onCanCreateNewAccount(j10);
    }

    public static void SwigDirector_Authentication_Listener_onCanCreateNewAccountError(Authentication.Listener listener, long j10) {
        listener.onCanCreateNewAccountError(new Error(j10, true));
    }

    public static void SwigDirector_Authentication_Listener_onChangeCustomPin(Authentication.Listener listener, long j10) {
        listener.onChangeCustomPin(j10);
    }

    public static void SwigDirector_Authentication_Listener_onChangeCustomPinError(Authentication.Listener listener, long j10) {
        listener.onChangeCustomPinError(new Error(j10, true));
    }

    public static void SwigDirector_Authentication_Listener_onChangePassword(Authentication.Listener listener, long j10) {
        listener.onChangePassword(j10);
    }

    public static void SwigDirector_Authentication_Listener_onChangePasswordError(Authentication.Listener listener, long j10) {
        listener.onChangePasswordError(new Error(j10, true));
    }

    public static void SwigDirector_Authentication_Listener_onChangePinState(Authentication.Listener listener, long j10) {
        listener.onChangePinState(j10);
    }

    public static void SwigDirector_Authentication_Listener_onChangePinStateError(Authentication.Listener listener, long j10) {
        listener.onChangePinStateError(new Error(j10, true));
    }

    public static void SwigDirector_Authentication_Listener_onChangeRsaState(Authentication.Listener listener, long j10) {
        listener.onChangeRsaState(j10);
    }

    public static void SwigDirector_Authentication_Listener_onChangeRsaStateError(Authentication.Listener listener, long j10) {
        listener.onChangeRsaStateError(new Error(j10, true));
    }

    public static void SwigDirector_Authentication_Listener_onCheckEmail(Authentication.Listener listener, long j10) {
        listener.onCheckEmail(j10);
    }

    public static void SwigDirector_Authentication_Listener_onCheckEmailError(Authentication.Listener listener, long j10) {
        listener.onCheckEmailError(new Error(j10, true));
    }

    public static void SwigDirector_Authentication_Listener_onCheckUserName(Authentication.Listener listener, long j10) {
        listener.onCheckUserName(j10);
    }

    public static void SwigDirector_Authentication_Listener_onCheckUserNameError(Authentication.Listener listener, long j10, long j11) {
        listener.onCheckUserNameError(new Error(j10, true), new VectorString(j11, true));
    }

    public static void SwigDirector_Authentication_Listener_onClearStrongAuth(Authentication.Listener listener, long j10) {
        listener.onClearStrongAuth(j10);
    }

    public static void SwigDirector_Authentication_Listener_onClearStrongAuthError(Authentication.Listener listener, long j10) {
        listener.onClearStrongAuthError(new Error(j10, true));
    }

    public static void SwigDirector_Authentication_Listener_onConnectTwitch(Authentication.Listener listener, long j10) {
        listener.onConnectTwitch(j10);
    }

    public static void SwigDirector_Authentication_Listener_onConnectTwitchError(Authentication.Listener listener, long j10) {
        listener.onConnectTwitchError(new Error(j10, true));
    }

    public static void SwigDirector_Authentication_Listener_onCreateCustomPin(Authentication.Listener listener, long j10) {
        listener.onCreateCustomPin(j10);
    }

    public static void SwigDirector_Authentication_Listener_onCreateCustomPinError(Authentication.Listener listener, long j10) {
        listener.onCreateCustomPinError(new Error(j10, true));
    }

    public static void SwigDirector_Authentication_Listener_onCreateNewAccount(Authentication.Listener listener, long j10) {
        listener.onCreateNewAccount(j10);
    }

    public static void SwigDirector_Authentication_Listener_onCreateNewAccountError(Authentication.Listener listener, long j10) {
        listener.onCreateNewAccountError(new Error(j10, true));
    }

    public static void SwigDirector_Authentication_Listener_onIceDataUpdated(Authentication.Listener listener, long j10) {
        listener.onIceDataUpdated(j10);
    }

    public static void SwigDirector_Authentication_Listener_onLastLoginInfoError(Authentication.Listener listener, long j10) {
        listener.onLastLoginInfoError(new Error(j10, true));
    }

    public static void SwigDirector_Authentication_Listener_onLastLoginInfoUpdated(Authentication.Listener listener, long j10, long j11) {
        listener.onLastLoginInfoUpdated(j10, new LastLoginInfo(j11, true));
    }

    public static void SwigDirector_Authentication_Listener_onLicenseMismatch(Authentication.Listener listener, long j10) {
        listener.onLicenseMismatch(new LicenseMismatchInfo(j10, true));
    }

    public static void SwigDirector_Authentication_Listener_onLimitedModeChanged(Authentication.Listener listener) {
        listener.onLimitedModeChanged();
    }

    public static void SwigDirector_Authentication_Listener_onLogin(Authentication.Listener listener, long j10, String str) {
        listener.onLogin(j10, str);
    }

    public static void SwigDirector_Authentication_Listener_onLoginError(Authentication.Listener listener, long j10, int i10, String str) {
        listener.onLoginError(new Error(j10, true), PYRLoginAction.swigToEnum(i10), str);
    }

    public static void SwigDirector_Authentication_Listener_onLogout(Authentication.Listener listener, long j10) {
        listener.onLogout(j10);
    }

    public static void SwigDirector_Authentication_Listener_onLogoutMessage(Authentication.Listener listener, long j10, String str, String str2) {
        listener.onLogoutMessage(j10, str, str2);
    }

    public static void SwigDirector_Authentication_Listener_onLogoutValidationReminder(Authentication.Listener listener, long j10, String str, String str2, String str3) {
        listener.onLogoutValidationReminder(j10, str, str2, str3);
    }

    public static void SwigDirector_Authentication_Listener_onMarketingOptIn(Authentication.Listener listener, long j10) {
        listener.onMarketingOptIn(j10);
    }

    public static void SwigDirector_Authentication_Listener_onMarketingOptInError(Authentication.Listener listener, long j10) {
        listener.onMarketingOptInError(new Error(j10, true));
    }

    public static void SwigDirector_Authentication_Listener_onMitIdUpdated(Authentication.Listener listener, String str) {
        listener.onMitIdUpdated(str);
    }

    public static void SwigDirector_Authentication_Listener_onMultiPurposeChestIssued(Authentication.Listener listener) {
        listener.onMultiPurposeChestIssued();
    }

    public static void SwigDirector_Authentication_Listener_onParticipateInUpcomingLeaderBoardsError(Authentication.Listener listener, long j10) {
        listener.onParticipateInUpcomingLeaderBoardsError(new Error(j10, true));
    }

    public static void SwigDirector_Authentication_Listener_onParticipateInUpcomingLeaderBoardsUpdated(Authentication.Listener listener, long j10, boolean z10) {
        listener.onParticipateInUpcomingLeaderBoardsUpdated(j10, z10);
    }

    public static void SwigDirector_Authentication_Listener_onPlayerAvatarImageError(Authentication.Listener listener, long j10) {
        listener.onPlayerAvatarImageError(new Error(j10, true));
    }

    public static void SwigDirector_Authentication_Listener_onPlayerAvatarImageUpdated(Authentication.Listener listener, long j10, long j11) {
        listener.onPlayerAvatarImageUpdated(j10, j11);
    }

    public static void SwigDirector_Authentication_Listener_onPlayerBlacklistedNotify(Authentication.Listener listener, long j10, String str, String str2, boolean z10) {
        listener.onPlayerBlacklistedNotify(new Error(j10, true), str, str2, z10);
    }

    public static void SwigDirector_Authentication_Listener_onReactivateDormantAccount(Authentication.Listener listener, long j10) {
        listener.onReactivateDormantAccount(j10);
    }

    public static void SwigDirector_Authentication_Listener_onReactivateDormantAccountError(Authentication.Listener listener, long j10) {
        listener.onReactivateDormantAccountError(new Error(j10, true));
    }

    public static void SwigDirector_Authentication_Listener_onRecoverPin(Authentication.Listener listener, long j10) {
        listener.onRecoverPin(j10);
    }

    public static void SwigDirector_Authentication_Listener_onRecoverPinError(Authentication.Listener listener, long j10) {
        listener.onRecoverPinError(new Error(j10, true));
    }

    public static void SwigDirector_Authentication_Listener_onReportPlayerInactivityTimeout(Authentication.Listener listener, long j10) {
        listener.onReportPlayerInactivityTimeout(j10);
    }

    public static void SwigDirector_Authentication_Listener_onReportPlayerInactivityTimeoutError(Authentication.Listener listener, long j10) {
        listener.onReportPlayerInactivityTimeoutError(new Error(j10, true));
    }

    public static void SwigDirector_Authentication_Listener_onRequestGameLimits(Authentication.Listener listener, long j10, long j11) {
        listener.onRequestGameLimits(j10, new RequestGameLimitsReply(j11, false));
    }

    public static void SwigDirector_Authentication_Listener_onResendMobileValidationCode(Authentication.Listener listener, long j10) {
        listener.onResendMobileValidationCode(j10);
    }

    public static void SwigDirector_Authentication_Listener_onResendMobileValidationCodeError(Authentication.Listener listener, long j10) {
        listener.onResendMobileValidationCodeError(new Error(j10, true));
    }

    public static void SwigDirector_Authentication_Listener_onRevalidation(Authentication.Listener listener, long j10) {
        listener.onRevalidation(j10);
    }

    public static void SwigDirector_Authentication_Listener_onRevalidationError(Authentication.Listener listener, long j10) {
        listener.onRevalidationError(new Error(j10, true));
    }

    public static void SwigDirector_Authentication_Listener_onRevalidationOptions(Authentication.Listener listener, long j10, long j11) {
        listener.onRevalidationOptions(j10, new RevalidationOptions(j11, true));
    }

    public static void SwigDirector_Authentication_Listener_onRevalidationOptionsError(Authentication.Listener listener, long j10) {
        listener.onRevalidationOptionsError(new Error(j10, true));
    }

    public static void SwigDirector_Authentication_Listener_onSessionStartTimeError(Authentication.Listener listener, long j10) {
        listener.onSessionStartTimeError(new Error(j10, true));
    }

    public static void SwigDirector_Authentication_Listener_onSessionStartTimeUpdated(Authentication.Listener listener, long j10) {
        listener.onSessionStartTimeUpdated(j10);
    }

    public static void SwigDirector_Authentication_Listener_onSessionStatus(Authentication.Listener listener, long j10, int i10, long j11) {
        listener.onSessionStatus(j10, PYRRequestTrigger.swigToEnum(i10), new SessionStatus(j11, true));
    }

    public static void SwigDirector_Authentication_Listener_onSetAutoAcceptPriceChangesFlag(Authentication.Listener listener, long j10) {
        listener.onSetAutoAcceptPriceChangesFlag(j10);
    }

    public static void SwigDirector_Authentication_Listener_onSetAutoAcceptPriceChangesFlagError(Authentication.Listener listener, long j10) {
        listener.onSetAutoAcceptPriceChangesFlagError(new Error(j10, true));
    }

    public static void SwigDirector_Authentication_Listener_onSetGameLimits(Authentication.Listener listener, long j10, long j11) {
        listener.onSetGameLimits(j10, new GameLimitsUpdateReply(j11, false));
    }

    public static void SwigDirector_Authentication_Listener_onSetOddsFormat(Authentication.Listener listener, long j10) {
        listener.onSetOddsFormat(j10);
    }

    public static void SwigDirector_Authentication_Listener_onSetOddsFormatError(Authentication.Listener listener, long j10) {
        listener.onSetOddsFormatError(new Error(j10, true));
    }

    public static void SwigDirector_Authentication_Listener_onShowInActiveLeaderBoardsError(Authentication.Listener listener, long j10) {
        listener.onShowInActiveLeaderBoardsError(new Error(j10, true));
    }

    public static void SwigDirector_Authentication_Listener_onShowInActiveLeaderBoardsUpdated(Authentication.Listener listener, long j10) {
        listener.onShowInActiveLeaderBoardsUpdated(j10);
    }

    public static void SwigDirector_Authentication_Listener_onShowOfflineEvents(Authentication.Listener listener, long j10) {
        listener.onShowOfflineEvents(new OfflineEvents(j10, true));
    }

    public static void SwigDirector_Authentication_Listener_onStarsRewardInfoUpdated(Authentication.Listener listener, long j10) {
        listener.onStarsRewardInfoUpdated(new StarsRewardInfo(j10, false));
    }

    public static void SwigDirector_Authentication_Listener_onStarsRewardOptIn(Authentication.Listener listener, long j10) {
        listener.onStarsRewardOptIn(j10);
    }

    public static void SwigDirector_Authentication_Listener_onStarsRewardOptInError(Authentication.Listener listener, long j10) {
        listener.onStarsRewardOptInError(new Error(j10, true));
    }

    public static void SwigDirector_Authentication_Listener_onStrongAuthSecurityQuestions(Authentication.Listener listener, long j10, long j11) {
        listener.onStrongAuthSecurityQuestions(j10, new VectorString(j11, true));
    }

    public static void SwigDirector_Authentication_Listener_onStrongAuthSecurityQuestionsError(Authentication.Listener listener, long j10) {
        listener.onStrongAuthSecurityQuestionsError(new Error(j10, true));
    }

    public static void SwigDirector_Authentication_Listener_onUnsolicitedNotification(Authentication.Listener listener) {
        listener.onUnsolicitedNotification();
    }

    public static void SwigDirector_Authentication_Listener_onUpdateUserData(Authentication.Listener listener, long j10) {
        listener.onUpdateUserData(j10);
    }

    public static void SwigDirector_Authentication_Listener_onUpdateUserDataError(Authentication.Listener listener, long j10) {
        listener.onUpdateUserDataError(new Error(j10, true));
    }

    public static void SwigDirector_Authentication_Listener_onUserInfoError(Authentication.Listener listener, long j10) {
        listener.onUserInfoError(new Error(j10, true));
    }

    public static void SwigDirector_Authentication_Listener_onUserInfoUpdated(Authentication.Listener listener, long j10, long j11) {
        listener.onUserInfoUpdated(j10, new UserInfo(j11, true));
    }

    public static void SwigDirector_Authentication_Listener_onValidateMobilePhone(Authentication.Listener listener, long j10) {
        listener.onValidateMobilePhone(j10);
    }

    public static void SwigDirector_Authentication_Listener_onValidateMobilePhoneError(Authentication.Listener listener, long j10) {
        listener.onValidateMobilePhoneError(new Error(j10, true));
    }

    public static void SwigDirector_Authentication_Listener_onValidateRsaSerialNumber(Authentication.Listener listener, long j10) {
        listener.onValidateRsaSerialNumber(j10);
    }

    public static void SwigDirector_Authentication_Listener_onValidateRsaSerialNumberError(Authentication.Listener listener, long j10) {
        listener.onValidateRsaSerialNumberError(new Error(j10, true));
    }

    public static void SwigDirector_Authentication_Listener_onWebAuthParamsError(Authentication.Listener listener, long j10, int i10) {
        listener.onWebAuthParamsError(new Error(j10, true), PYRWebTokenType.swigToEnum(i10));
    }

    public static void SwigDirector_Authentication_Listener_onWebAuthParamsUpdated(Authentication.Listener listener, long j10, int i10, String str) {
        listener.onWebAuthParamsUpdated(j10, PYRWebTokenType.swigToEnum(i10), str);
    }

    public static void SwigDirector_Authentication_Listener_onWebTokenError(Authentication.Listener listener, long j10, int i10) {
        listener.onWebTokenError(new Error(j10, true), PYRWebTokenType.swigToEnum(i10));
    }

    public static void SwigDirector_Authentication_Listener_onWebTokenUpdated(Authentication.Listener listener, long j10, int i10, String str, String str2, String str3) {
        listener.onWebTokenUpdated(j10, PYRWebTokenType.swigToEnum(i10), str, str2, str3);
    }

    public static void SwigDirector_Authorization_Listener_onFeatureListChanged(Authorization.Listener listener) {
        listener.onFeatureListChanged();
    }

    public static void SwigDirector_Authorization_Listener_onGeoLocationError(Authorization.Listener listener, int i10, String str) {
        listener.onGeoLocationError(PYRGeoLocationError.swigToEnum(i10), str);
    }

    public static void SwigDirector_Authorization_Listener_onGeoLocationPending(Authorization.Listener listener, String str) {
        listener.onGeoLocationPending(str);
    }

    public static void SwigDirector_Authorization_Listener_onGeoLocationSuccess(Authorization.Listener listener) {
        listener.onGeoLocationSuccess();
    }

    public static void SwigDirector_Authorization_Listener_onLocationPermissionMissing(Authorization.Listener listener, int i10) {
        listener.onLocationPermissionMissing(PYRLocationPermissionMissing.swigToEnum(i10));
    }

    public static void SwigDirector_Cashier_Listener_onBalanceExUpdated(Cashier.Listener listener, long j10, long j11) {
        listener.onBalanceExUpdated(j10, new BalanceInfoEx(j11, true));
    }

    public static void SwigDirector_Cashier_Listener_onBalanceExUpdatedError(Cashier.Listener listener, long j10) {
        listener.onBalanceExUpdatedError(new Error(j10, true));
    }

    public static void SwigDirector_Cashier_Listener_onBalanceUpdated(Cashier.Listener listener, long j10, long j11) {
        listener.onBalanceUpdated(j10, new BalanceInfo(j11, true));
    }

    public static void SwigDirector_Cashier_Listener_onBalanceUpdatedError(Cashier.Listener listener, long j10) {
        listener.onBalanceUpdatedError(new Error(j10, true));
    }

    public static void SwigDirector_Cashier_Listener_onFreeSpinsAcceptError(Cashier.Listener listener, long j10) {
        listener.onFreeSpinsAcceptError(new Error(j10, true));
    }

    public static void SwigDirector_Cashier_Listener_onFreeSpinsAccepted(Cashier.Listener listener, long j10, boolean z10) {
        listener.onFreeSpinsAccepted(j10, z10);
    }

    public static void SwigDirector_Cashier_Listener_onFreeSpinsAwarded(Cashier.Listener listener, int i10, String str, String str2) {
        listener.onFreeSpinsAwarded(i10, str, str2);
    }

    public static void SwigDirector_Cashier_Listener_onFreeSpinsExpiring(Cashier.Listener listener, int i10, String str, String str2) {
        listener.onFreeSpinsExpiring(i10, str, str2);
    }

    public static void SwigDirector_Cashier_Listener_onInstantBonuseAcceptError(Cashier.Listener listener, long j10) {
        listener.onInstantBonuseAcceptError(new Error(j10, true));
    }

    public static void SwigDirector_Cashier_Listener_onInstantBonuseAccepted(Cashier.Listener listener, long j10, boolean z10) {
        listener.onInstantBonuseAccepted(j10, z10);
    }

    public static void SwigDirector_Cashier_Listener_onInstantBonuseAwarded(Cashier.Listener listener, int i10, String str, String str2) {
        listener.onInstantBonuseAwarded(i10, str, str2);
    }

    public static void SwigDirector_Cashier_Listener_onInstantBonuseCleared(Cashier.Listener listener, String str, String str2) {
        listener.onInstantBonuseCleared(str, str2);
    }

    public static void SwigDirector_Cashier_Listener_onInstantBonuseExpiring(Cashier.Listener listener, int i10, String str, String str2) {
        listener.onInstantBonuseExpiring(i10, str, str2);
    }

    public static void SwigDirector_Cashier_Listener_onMiniGameTicketAcceptError(Cashier.Listener listener, long j10) {
        listener.onMiniGameTicketAcceptError(new Error(j10, true));
    }

    public static void SwigDirector_Cashier_Listener_onMiniGameTicketAccepted(Cashier.Listener listener, long j10, boolean z10) {
        listener.onMiniGameTicketAccepted(j10, z10);
    }

    public static void SwigDirector_Cashier_Listener_onMiniGameTicketAwarded(Cashier.Listener listener, BigInteger bigInteger, long j10, long j11, boolean z10, String str, String str2, String str3) {
        listener.onMiniGameTicketAwarded(bigInteger, j10, j11, z10, str, str2, str3);
    }

    public static void SwigDirector_Cashier_Listener_onMiniGameTicketExpiring(Cashier.Listener listener, BigInteger bigInteger, String str, String str2) {
        listener.onMiniGameTicketExpiring(bigInteger, str, str2);
    }

    public static void SwigDirector_Cashier_Listener_onRefillPlayMoneyError(Cashier.Listener listener, long j10) {
        listener.onRefillPlayMoneyError(new Error(j10, true));
    }

    public static void SwigDirector_Cashier_Listener_onRefillPlayMoneyInfoError(Cashier.Listener listener, long j10) {
        listener.onRefillPlayMoneyInfoError(new Error(j10, true));
    }

    public static void SwigDirector_Cashier_Listener_onRefillPlayMoneyInfoUpdated(Cashier.Listener listener, long j10, long j11) {
        listener.onRefillPlayMoneyInfoUpdated(j10, new RefillPlayMoneyInfo(j11, true));
    }

    public static void SwigDirector_Cashier_Listener_onRefillPlayMoneyUpdated(Cashier.Listener listener, long j10, long j11) {
        listener.onRefillPlayMoneyUpdated(j10, new RefillPlayMoneyResult(j11, true));
    }

    public static void SwigDirector_Cashier_Listener_onRequestDepositLimits(Cashier.Listener listener, long j10, long j11) {
        listener.onRequestDepositLimits(j10, new VectorLimitInfo(j11, false));
    }

    public static void SwigDirector_Cashier_Listener_onRequestDepositLimitsError(Cashier.Listener listener, long j10) {
        listener.onRequestDepositLimitsError(new Error(j10, true));
    }

    public static void SwigDirector_Cashier_Listener_onSaveNetDepositLimitChoice(Cashier.Listener listener, long j10) {
        listener.onSaveNetDepositLimitChoice(j10);
    }

    public static void SwigDirector_Cashier_Listener_onSaveNetDepositLimitChoiceError(Cashier.Listener listener, long j10) {
        listener.onSaveNetDepositLimitChoiceError(new Error(j10, true));
    }

    public static void SwigDirector_Cashier_Listener_onSetDepositLimits(Cashier.Listener listener, long j10, long j11) {
        listener.onSetDepositLimits(j10, new VectorLimitInfoUpdateReply(j11, false));
    }

    public static void SwigDirector_Cashier_Listener_onSetDepositLimitsError(Cashier.Listener listener, long j10) {
        listener.onSetDepositLimitsError(new Error(j10, true));
    }

    public static void SwigDirector_Cashier_Listener_onSetMultiCurrencyConvertOptions(Cashier.Listener listener, long j10) {
        listener.onSetMultiCurrencyConvertOptions(j10);
    }

    public static void SwigDirector_Cashier_Listener_onSetMultiCurrencyConvertOptionsError(Cashier.Listener listener, long j10) {
        listener.onSetMultiCurrencyConvertOptionsError(new Error(j10, true));
    }

    public static void SwigDirector_Configuration_Listener_onApplicationPause(Configuration.Listener listener) {
        listener.onApplicationPause();
    }

    public static void SwigDirector_Configuration_Listener_onApplicationResume(Configuration.Listener listener) {
        listener.onApplicationResume();
    }

    public static void SwigDirector_Configuration_Listener_onAvatarGalleryError(Configuration.Listener listener, long j10) {
        listener.onAvatarGalleryError(new Error(j10, true));
    }

    public static void SwigDirector_Configuration_Listener_onAvatarGalleryUpdated(Configuration.Listener listener, long j10, long j11, long j12) {
        listener.onAvatarGalleryUpdated(j10, new VectorAvatarGalleryImage(j11, true), new AvatarGalleryCategory(j12, true));
    }

    public static void SwigDirector_Configuration_Listener_onConnectionLost(Configuration.Listener listener) {
        listener.onConnectionLost();
    }

    public static void SwigDirector_Configuration_Listener_onConnectionPause(Configuration.Listener listener) {
        listener.onConnectionPause();
    }

    public static void SwigDirector_Configuration_Listener_onConnectionResume(Configuration.Listener listener) {
        listener.onConnectionResume();
    }

    public static void SwigDirector_Configuration_Listener_onCountryCodeUpdated(Configuration.Listener listener, String str, String str2, String str3, String str4) {
        listener.onCountryCodeUpdated(str, str2, str3, str4);
    }

    public static void SwigDirector_Configuration_Listener_onLobbyProtocolMismatch(Configuration.Listener listener) {
        listener.onLobbyProtocolMismatch();
    }

    public static void SwigDirector_Configuration_Listener_onModdedDeviceStatusUpdated(Configuration.Listener listener) {
        listener.onModdedDeviceStatusUpdated();
    }

    public static void SwigDirector_Configuration_Listener_onShowCasinoUpdated(Configuration.Listener listener, boolean z10) {
        listener.onShowCasinoUpdated(z10);
    }

    public static void SwigDirector_Configuration_Listener_onShowSportsUpdated(Configuration.Listener listener, boolean z10) {
        listener.onShowSportsUpdated(z10);
    }

    public static void SwigDirector_Configuration_Listener_onSoundSettingUpdated(Configuration.Listener listener, boolean z10) {
        listener.onSoundSettingUpdated(z10);
    }

    public static void SwigDirector_Configuration_Listener_onSystemMaintenance(Configuration.Listener listener, long j10) {
        listener.onSystemMaintenance(new Error(j10, true));
    }

    public static void SwigDirector_Logger_Listener_onLogsSent(Logger.Listener listener, long j10) {
        listener.onLogsSent(j10);
    }

    public static void SwigDirector_Logger_Listener_onLogsSentError(Logger.Listener listener, long j10, long j11) {
        listener.onLogsSentError(new Error(j10, true), new SendLogsInfo(j11, true));
    }

    public static void SwigDirector_Logger_Listener_onLogsSentEx(Logger.Listener listener, long j10, String str) {
        listener.onLogsSentEx(j10, str);
    }

    public static void SwigDirector_Regulator_Listener_onGetAvailableChallengeQuestions(Regulator.Listener listener, long j10, long j11) {
        listener.onGetAvailableChallengeQuestions(j10, new VectorChallengeQuestion(j11, false));
    }

    public static void SwigDirector_Regulator_Listener_onGetAvailableChallengeQuestionsError(Regulator.Listener listener, long j10) {
        listener.onGetAvailableChallengeQuestionsError(new Error(j10, true));
    }

    public static void SwigDirector_Regulator_Listener_onPanicSelfExcludeError(Regulator.Listener listener, long j10) {
        listener.onPanicSelfExcludeError(new Error(j10, true));
    }

    public static void SwigDirector_Regulator_Listener_onPanicSelfExcluded(Regulator.Listener listener, long j10, int i10) {
        listener.onPanicSelfExcluded(j10, PYRPanicSelfExcludeStatus.swigToEnum(i10));
    }

    public static void SwigDirector_Regulator_Listener_onPeriodicSessionReminder__SWIG_0(Regulator.Listener listener, String str, String str2, String str3, String str4) {
        listener.onPeriodicSessionReminder(str, str2, str3, str4);
    }

    public static void SwigDirector_Regulator_Listener_onPeriodicSessionReminder__SWIG_1(Regulator.Listener listener, String str) {
        listener.onPeriodicSessionReminder(str);
    }

    public static void SwigDirector_Regulator_Listener_onRequestReinstateAccount(Regulator.Listener listener, long j10) {
        listener.onRequestReinstateAccount(j10);
    }

    public static void SwigDirector_Regulator_Listener_onRequestReinstateAccountError(Regulator.Listener listener, long j10) {
        listener.onRequestReinstateAccountError(new Error(j10, true));
    }

    public static void SwigDirector_Regulator_Listener_onSetChangePasswordReminder(Regulator.Listener listener, long j10) {
        listener.onSetChangePasswordReminder(j10);
    }

    public static void SwigDirector_Regulator_Listener_onSetChangePasswordReminderError(Regulator.Listener listener, long j10) {
        listener.onSetChangePasswordReminderError(new Error(j10, true));
    }

    public static void SwigDirector_Regulator_Listener_onSrvActionRequest(Regulator.Listener listener, int i10, long j10) {
        listener.onSrvActionRequest(PYRSrvActionRequestType.swigToEnum(i10), j10);
    }

    public static void SwigDirector_Regulator_Listener_onSrvActionRequestError(Regulator.Listener listener, int i10, long j10) {
        listener.onSrvActionRequestError(PYRSrvActionRequestType.swigToEnum(i10), new Error(j10, true));
    }

    public static boolean SwigDirector_SrvAppDelegate_areVoiceCallsSupported(SrvAppDelegate srvAppDelegate) {
        return srvAppDelegate.areVoiceCallsSupported();
    }

    public static boolean SwigDirector_SrvAppDelegate_createLogcatFile(SrvAppDelegate srvAppDelegate) {
        return srvAppDelegate.createLogcatFile();
    }

    public static String SwigDirector_SrvAppDelegate_formatDateTimeWithSecTZ(SrvAppDelegate srvAppDelegate, String str) {
        return srvAppDelegate.formatDateTimeWithSecTZ(str);
    }

    public static long SwigDirector_SrvAppDelegate_getAppInstallTime(SrvAppDelegate srvAppDelegate) {
        return srvAppDelegate.getAppInstallTime();
    }

    public static String SwigDirector_SrvAppDelegate_getAppName(SrvAppDelegate srvAppDelegate) {
        return srvAppDelegate.getAppName();
    }

    public static String SwigDirector_SrvAppDelegate_getAppVersion(SrvAppDelegate srvAppDelegate) {
        return srvAppDelegate.getAppVersion();
    }

    public static Object SwigDirector_SrvAppDelegate_getAssetManager(SrvAppDelegate srvAppDelegate) {
        return srvAppDelegate.getAssetManager();
    }

    public static byte[] SwigDirector_SrvAppDelegate_getBytesForFile(SrvAppDelegate srvAppDelegate, String str) {
        return srvAppDelegate.getBytesForFile(str);
    }

    public static String SwigDirector_SrvAppDelegate_getCachePath(SrvAppDelegate srvAppDelegate) {
        return srvAppDelegate.getCachePath();
    }

    public static int SwigDirector_SrvAppDelegate_getConnectionStatus(SrvAppDelegate srvAppDelegate) {
        return srvAppDelegate.getConnectionStatus().swigValue();
    }

    public static String SwigDirector_SrvAppDelegate_getCurrentNetworkConnectionType(SrvAppDelegate srvAppDelegate) {
        return srvAppDelegate.getCurrentNetworkConnectionType();
    }

    public static String SwigDirector_SrvAppDelegate_getCurrentNetworkConnectionTypeSubName(SrvAppDelegate srvAppDelegate) {
        return srvAppDelegate.getCurrentNetworkConnectionTypeSubName();
    }

    public static String SwigDirector_SrvAppDelegate_getDeviceBatch(SrvAppDelegate srvAppDelegate) {
        return srvAppDelegate.getDeviceBatch();
    }

    public static String SwigDirector_SrvAppDelegate_getDeviceModel(SrvAppDelegate srvAppDelegate) {
        return srvAppDelegate.getDeviceModel();
    }

    public static String SwigDirector_SrvAppDelegate_getDeviceModelName(SrvAppDelegate srvAppDelegate) {
        return srvAppDelegate.getDeviceModelName();
    }

    public static long SwigDirector_SrvAppDelegate_getDisplays(SrvAppDelegate srvAppDelegate) {
        return VectorDisplay.getCPtr(srvAppDelegate.getDisplays());
    }

    public static String SwigDirector_SrvAppDelegate_getHttpsProxy(SrvAppDelegate srvAppDelegate) {
        return srvAppDelegate.getHttpsProxy();
    }

    public static int SwigDirector_SrvAppDelegate_getInteger(SrvAppDelegate srvAppDelegate, String str, int i10) {
        return srvAppDelegate.getInteger(str, i10);
    }

    public static String SwigDirector_SrvAppDelegate_getKbdLanguage(SrvAppDelegate srvAppDelegate) {
        return srvAppDelegate.getKbdLanguage();
    }

    public static String SwigDirector_SrvAppDelegate_getLogcatFileName(SrvAppDelegate srvAppDelegate) {
        return srvAppDelegate.getLogcatFileName();
    }

    public static String SwigDirector_SrvAppDelegate_getMachineId(SrvAppDelegate srvAppDelegate) {
        return srvAppDelegate.getMachineId();
    }

    public static String SwigDirector_SrvAppDelegate_getMake(SrvAppDelegate srvAppDelegate) {
        return srvAppDelegate.getMake();
    }

    public static String SwigDirector_SrvAppDelegate_getModel(SrvAppDelegate srvAppDelegate) {
        return srvAppDelegate.getModel();
    }

    public static String SwigDirector_SrvAppDelegate_getNetworkCarrierName(SrvAppDelegate srvAppDelegate) {
        return srvAppDelegate.getNetworkCarrierName();
    }

    public static long SwigDirector_SrvAppDelegate_getOSInstallTime(SrvAppDelegate srvAppDelegate) {
        return srvAppDelegate.getOSInstallTime();
    }

    public static String SwigDirector_SrvAppDelegate_getOSLanguage(SrvAppDelegate srvAppDelegate) {
        return srvAppDelegate.getOSLanguage();
    }

    public static String SwigDirector_SrvAppDelegate_getOSVersion(SrvAppDelegate srvAppDelegate) {
        return srvAppDelegate.getOSVersion();
    }

    public static String SwigDirector_SrvAppDelegate_getOsBrand(SrvAppDelegate srvAppDelegate) {
        return srvAppDelegate.getOsBrand();
    }

    public static long SwigDirector_SrvAppDelegate_getPhysicalMemory(SrvAppDelegate srvAppDelegate) {
        return srvAppDelegate.getPhysicalMemory();
    }

    public static double SwigDirector_SrvAppDelegate_getScreenSize(SrvAppDelegate srvAppDelegate) {
        return srvAppDelegate.getScreenSize();
    }

    public static String SwigDirector_SrvAppDelegate_getString(SrvAppDelegate srvAppDelegate, String str) {
        return srvAppDelegate.getString(str);
    }

    public static String SwigDirector_SrvAppDelegate_getSystemLocale(SrvAppDelegate srvAppDelegate) {
        return srvAppDelegate.getSystemLocale();
    }

    public static int SwigDirector_SrvAppDelegate_getTimeOffsetMinutes(SrvAppDelegate srvAppDelegate) {
        return srvAppDelegate.getTimeOffsetMinutes();
    }

    public static int SwigDirector_SrvAppDelegate_getTimeZoneFromSystem(SrvAppDelegate srvAppDelegate) {
        return srvAppDelegate.getTimeZoneFromSystem().swigValue();
    }

    public static String SwigDirector_SrvAppDelegate_getTimeZoneFullName(SrvAppDelegate srvAppDelegate) {
        return srvAppDelegate.getTimeZoneFullName();
    }

    public static String SwigDirector_SrvAppDelegate_getTimeZoneString(SrvAppDelegate srvAppDelegate) {
        return srvAppDelegate.getTimeZoneString();
    }

    public static boolean SwigDirector_SrvAppDelegate_isEmulator(SrvAppDelegate srvAppDelegate) {
        return srvAppDelegate.isEmulator();
    }

    public static boolean SwigDirector_SrvAppDelegate_isLimitedAdvertisingTracking(SrvAppDelegate srvAppDelegate) {
        return srvAppDelegate.isLimitedAdvertisingTracking();
    }

    public static boolean SwigDirector_SrvAppDelegate_isTabletDevice(SrvAppDelegate srvAppDelegate) {
        return srvAppDelegate.isTabletDevice();
    }

    public static String SwigDirector_SrvAppDelegate_loadProfile(SrvAppDelegate srvAppDelegate) {
        return srvAppDelegate.loadProfile();
    }

    public static void SwigDirector_SrvAppDelegate_logEvent(SrvAppDelegate srvAppDelegate, String str, String str2) {
        srvAppDelegate.logEvent(str, str2);
    }

    public static void SwigDirector_SrvAppDelegate_logFormattedInfo(SrvAppDelegate srvAppDelegate, String str, String str2) {
        srvAppDelegate.logFormattedInfo(str, str2);
    }

    public static void SwigDirector_SrvAppDelegate_performDeviceModdedCheck(SrvAppDelegate srvAppDelegate) {
        srvAppDelegate.performDeviceModdedCheck();
    }

    public static void SwigDirector_SrvAppDelegate_postInvoke(SrvAppDelegate srvAppDelegate) {
        srvAppDelegate.postInvoke();
    }

    public static void SwigDirector_SrvAppDelegate_remove(SrvAppDelegate srvAppDelegate, String str) {
        srvAppDelegate.remove(str);
    }

    public static void SwigDirector_SrvAppDelegate_reportError(SrvAppDelegate srvAppDelegate, String str) {
        srvAppDelegate.reportError(str);
    }

    public static void SwigDirector_SrvAppDelegate_saveProfile(SrvAppDelegate srvAppDelegate, String str) {
        srvAppDelegate.saveProfile(str);
    }

    public static void SwigDirector_SrvAppDelegate_setInteger(SrvAppDelegate srvAppDelegate, String str, int i10) {
        srvAppDelegate.setInteger(str, i10);
    }

    public static void SwigDirector_SrvAppDelegate_setString(SrvAppDelegate srvAppDelegate, String str, String str2) {
        srvAppDelegate.setString(str, str2);
    }

    public static void SwigDirector_SrvDelegate_emulateGeoComply(SrvDelegate srvDelegate, long j10) {
        srvDelegate.emulateGeoComply(new GeoComplyRequest(j10, true));
    }

    public static boolean SwigDirector_SrvDelegate_getAppCfgBool(SrvDelegate srvDelegate, String str, boolean z10) {
        return srvDelegate.getAppCfgBool(str, z10);
    }

    public static long SwigDirector_SrvDelegate_getAppCfgLong(SrvDelegate srvDelegate, String str, long j10) {
        return srvDelegate.getAppCfgLong(str, j10);
    }

    public static String SwigDirector_SrvDelegate_getAppCfgString(SrvDelegate srvDelegate, String str, String str2) {
        return srvDelegate.getAppCfgString(str, str2);
    }

    public static String SwigDirector_SrvDelegate_getAppName(SrvDelegate srvDelegate) {
        return srvDelegate.getAppName();
    }

    public static String SwigDirector_SrvDelegate_getConfigIni(SrvDelegate srvDelegate) {
        return srvDelegate.getConfigIni();
    }

    public static int SwigDirector_SrvDelegate_getConnectionStatus(SrvDelegate srvDelegate) {
        return srvDelegate.getConnectionStatus().swigValue();
    }

    public static String SwigDirector_SrvDelegate_getCustomHrefTagUrl(SrvDelegate srvDelegate, String str) {
        return srvDelegate.getCustomHrefTagUrl(str);
    }

    public static boolean SwigDirector_SrvDelegate_isVegasTranslationBrandActive(SrvDelegate srvDelegate) {
        return srvDelegate.isVegasTranslationBrandActive();
    }

    public static String SwigDirector_SrvDelegate_overrideUrl(SrvDelegate srvDelegate, String str, String str2) {
        return srvDelegate.overrideUrl(str, str2);
    }

    public static void SwigDirector_SrvDelegate_reportErrorDetails(SrvDelegate srvDelegate, long j10) {
        srvDelegate.reportErrorDetails(new Error(j10, false));
    }

    public static long SwigDirector_SrvDelegate_requestGeoLocate(SrvDelegate srvDelegate, long j10) {
        return GeoLocateResponse.getCPtr(srvDelegate.requestGeoLocate(new GeoComplyRequest(j10, true)));
    }

    public static int SwigDirector_SrvDelegate_transformResolverBrand(SrvDelegate srvDelegate, String str, int i10) {
        return srvDelegate.transformResolverBrand(str, PYRBrand.swigToEnum(i10)).swigValue();
    }

    public static String SwigDirector_SrvDelegate_transformTag(SrvDelegate srvDelegate, String str) {
        return srvDelegate.transformTag(str);
    }

    public static void SwigDirector_Subscription_Listener_onMilestoneCounterUpdated(Subscription.Listener listener, String str) {
        listener.onMilestoneCounterUpdated(str);
    }

    public static void SwigDirector_Subscription_Listener_onMilestoneStatusUpdated(Subscription.Listener listener, long j10, String str, String str2, String str3) {
        listener.onMilestoneStatusUpdated(j10, str, str2, str3);
    }

    public static void SwigDirector_Subscription_Listener_onTheDealJackpotChange(Subscription.Listener listener, long j10, int i10, int i11) {
        listener.onTheDealJackpotChange(j10, i10, i11);
    }

    public static void SwigDirector_Subscription_Listener_onTheDealMiniGameVisiblilityChanged(Subscription.Listener listener, boolean z10) {
        listener.onTheDealMiniGameVisiblilityChanged(z10);
    }

    public static void SwigDirector_UrlResolver_Listener_onUrlResolved(UrlResolver.Listener listener, long j10, String str) {
        listener.onUrlResolved(j10, str);
    }

    public static void SwigDirector_UrlResolver_Listener_onUrlResolvedError(UrlResolver.Listener listener, long j10) {
        listener.onUrlResolvedError(new Error(j10, true));
    }

    public static final native long Translation_cities(String str, String str2);

    public static final native long Translation_countries();

    public static final native String Translation_getAMLSuspendedError();

    public static final native String Translation_getAccumulatedBuyInLimitsTitle();

    public static final native String Translation_getBannedByRegulatorMessage();

    public static final native String Translation_getDateOfBirthLoginMessage();

    public static final native String Translation_getEmailValidationWarning();

    public static final native String Translation_getGamblingProblemWarningMessage();

    public static final native String Translation_getMigrationWarning();

    public static final native String Translation_getPeriodicReminderSettingItem();

    public static final native String Translation_getPlayingGameWarningMessage();

    public static final native String Translation_getStrongAuthMessage();

    public static final native String Translation_parseTags(String str);

    public static final native String Translation_rawTranslate(String str);

    public static final native long Translation_regions(String str);

    public static final native String Translation_translate__SWIG_0(String str, String str2, String str3, String str4, String str5, String str6);

    public static final native String Translation_translate__SWIG_1(String str, String str2, String str3, String str4, String str5);

    public static final native String Translation_translate__SWIG_2(String str, String str2, String str3, String str4);

    public static final native String Translation_translate__SWIG_3(String str, String str2, String str3);

    public static final native String Translation_translate__SWIG_4(String str, String str2);

    public static final native String Translation_translate__SWIG_5(String str);

    public static final native void UrlResolver_Listener_change_ownership(UrlResolver.Listener listener, long j10, boolean z10);

    public static final native void UrlResolver_Listener_director_connect(UrlResolver.Listener listener, long j10, boolean z10, boolean z11);

    public static final native void UrlResolver_Listener_onUrlResolved(long j10, UrlResolver.Listener listener, long j11, String str);

    public static final native void UrlResolver_Listener_onUrlResolvedError(long j10, UrlResolver.Listener listener, long j11, Error error);

    public static final native void UrlResolver_Listener_onUrlResolvedErrorSwigExplicitListener(long j10, UrlResolver.Listener listener, long j11, Error error);

    public static final native void UrlResolver_Listener_onUrlResolvedSwigExplicitListener(long j10, UrlResolver.Listener listener, long j11, String str);

    public static final native long UrlResolver_resolveIdScanURL();

    public static final native long UrlResolver_resolveMitIdURL();

    public static final native long UrlResolver_resolveUrlWithToken__SWIG_0(String str, int i10, String str2, String str3);

    public static final native long UrlResolver_resolveUrlWithToken__SWIG_1(String str, int i10, String str2);

    public static final native long UrlResolver_resolveUrlWithToken__SWIG_2(String str, int i10);

    public static final native long UrlResolver_resolveUrl__SWIG_0(String str, String str2, String str3);

    public static final native long UrlResolver_resolveUrl__SWIG_1(String str, String str2);

    public static final native long UrlResolver_resolveUrl__SWIG_2(String str);

    public static final native long UrlResolver_resolveUrl__SWIG_3(int i10);

    public static final native long UserInfo_accountRegistrationDate_get(long j10, UserInfo userInfo);

    public static final native void UserInfo_accountRegistrationDate_set(long j10, UserInfo userInfo, long j11);

    public static final native String UserInfo_addr2_get(long j10, UserInfo userInfo);

    public static final native void UserInfo_addr2_set(long j10, UserInfo userInfo, String str);

    public static final native String UserInfo_birthName_get(long j10, UserInfo userInfo);

    public static final native void UserInfo_birthName_set(long j10, UserInfo userInfo, String str);

    public static final native long UserInfo_challengeQuestionId1_get(long j10, UserInfo userInfo);

    public static final native void UserInfo_challengeQuestionId1_set(long j10, UserInfo userInfo, long j11);

    public static final native long UserInfo_challengeQuestionId2_get(long j10, UserInfo userInfo);

    public static final native void UserInfo_challengeQuestionId2_set(long j10, UserInfo userInfo, long j11);

    public static final native String UserInfo_citizenship_get(long j10, UserInfo userInfo);

    public static final native void UserInfo_citizenship_set(long j10, UserInfo userInfo, String str);

    public static final native String UserInfo_cityOfBirth_get(long j10, UserInfo userInfo);

    public static final native void UserInfo_cityOfBirth_set(long j10, UserInfo userInfo, String str);

    public static final native String UserInfo_city_get(long j10, UserInfo userInfo);

    public static final native void UserInfo_city_set(long j10, UserInfo userInfo, String str);

    public static final native String UserInfo_countryCode_get(long j10, UserInfo userInfo);

    public static final native void UserInfo_countryCode_set(long j10, UserInfo userInfo, String str);

    public static final native String UserInfo_countryOfBirth_get(long j10, UserInfo userInfo);

    public static final native void UserInfo_countryOfBirth_set(long j10, UserInfo userInfo, String str);

    public static final native long UserInfo_dateOfBirth_get(long j10, UserInfo userInfo);

    public static final native void UserInfo_dateOfBirth_set(long j10, UserInfo userInfo, long j11);

    public static final native long UserInfo_documentExpiryDate_get(long j10, UserInfo userInfo);

    public static final native void UserInfo_documentExpiryDate_set(long j10, UserInfo userInfo, long j11);

    public static final native long UserInfo_documentIssueDate_get(long j10, UserInfo userInfo);

    public static final native void UserInfo_documentIssueDate_set(long j10, UserInfo userInfo, long j11);

    public static final native int UserInfo_documentIssuingAuthority_get(long j10, UserInfo userInfo);

    public static final native void UserInfo_documentIssuingAuthority_set(long j10, UserInfo userInfo, int i10);

    public static final native String UserInfo_documentNumber_get(long j10, UserInfo userInfo);

    public static final native void UserInfo_documentNumber_set(long j10, UserInfo userInfo, String str);

    public static final native String UserInfo_documentPlaceOfIssue_get(long j10, UserInfo userInfo);

    public static final native void UserInfo_documentPlaceOfIssue_set(long j10, UserInfo userInfo, String str);

    public static final native int UserInfo_documentType_get(long j10, UserInfo userInfo);

    public static final native void UserInfo_documentType_set(long j10, UserInfo userInfo, int i10);

    public static final native String UserInfo_emailLocaleCode_get(long j10, UserInfo userInfo);

    public static final native void UserInfo_emailLocaleCode_set(long j10, UserInfo userInfo, String str);

    public static final native String UserInfo_email_get(long j10, UserInfo userInfo);

    public static final native void UserInfo_email_set(long j10, UserInfo userInfo, String str);

    public static final native long UserInfo_eulaSignedDate_get(long j10, UserInfo userInfo);

    public static final native void UserInfo_eulaSignedDate_set(long j10, UserInfo userInfo, long j11);

    public static final native boolean UserInfo_firstDeposit_get(long j10, UserInfo userInfo);

    public static final native void UserInfo_firstDeposit_set(long j10, UserInfo userInfo, boolean z10);

    public static final native String UserInfo_firstName_get(long j10, UserInfo userInfo);

    public static final native void UserInfo_firstName_set(long j10, UserInfo userInfo, String str);

    public static final native long UserInfo_flags1_get(long j10, UserInfo userInfo);

    public static final native void UserInfo_flags1_set(long j10, UserInfo userInfo, long j11);

    public static final native BigInteger UserInfo_flags2_get(long j10, UserInfo userInfo);

    public static final native void UserInfo_flags2_set(long j10, UserInfo userInfo, BigInteger bigInteger);

    public static final native BigInteger UserInfo_flags3_get(long j10, UserInfo userInfo);

    public static final native void UserInfo_flags3_set(long j10, UserInfo userInfo, BigInteger bigInteger);

    public static final native String UserInfo_gender_get(long j10, UserInfo userInfo);

    public static final native void UserInfo_gender_set(long j10, UserInfo userInfo, String str);

    public static final native boolean UserInfo_getAutoAcceptPrice(long j10, UserInfo userInfo);

    public static final native String UserInfo_getStringValue(long j10, UserInfo userInfo, int i10);

    public static final native boolean UserInfo_hasSuspendRMReasons(long j10, UserInfo userInfo, int i10);

    public static final native boolean UserInfo_hasUserFlag(long j10, UserInfo userInfo, int i10);

    public static final native boolean UserInfo_hasUserOption(long j10, UserInfo userInfo, int i10);

    public static final native boolean UserInfo_hasUserPrivileges(long j10, UserInfo userInfo, int i10);

    public static final native String UserInfo_houseNumber_get(long j10, UserInfo userInfo);

    public static final native void UserInfo_houseNumber_set(long j10, UserInfo userInfo, String str);

    public static final native long UserInfo_imageId_get(long j10, UserInfo userInfo);

    public static final native void UserInfo_imageId_set(long j10, UserInfo userInfo, long j11);

    public static final native boolean UserInfo_isAgeVerified_get(long j10, UserInfo userInfo);

    public static final native void UserInfo_isAgeVerified_set(long j10, UserInfo userInfo, boolean z10);

    public static final native boolean UserInfo_isBannedByRegulator_get(long j10, UserInfo userInfo);

    public static final native void UserInfo_isBannedByRegulator_set(long j10, UserInfo userInfo, boolean z10);

    public static final native boolean UserInfo_isCasinoVIP_get(long j10, UserInfo userInfo);

    public static final native void UserInfo_isCasinoVIP_set(long j10, UserInfo userInfo, boolean z10);

    public static final native boolean UserInfo_isRealMoneyOk_get(long j10, UserInfo userInfo);

    public static final native void UserInfo_isRealMoneyOk_set(long j10, UserInfo userInfo, boolean z10);

    public static final native boolean UserInfo_isSelfExcluded_get(long j10, UserInfo userInfo);

    public static final native void UserInfo_isSelfExcluded_set(long j10, UserInfo userInfo, boolean z10);

    public static final native boolean UserInfo_isSportsVIP_get(long j10, UserInfo userInfo);

    public static final native void UserInfo_isSportsVIP_set(long j10, UserInfo userInfo, boolean z10);

    public static final native boolean UserInfo_isVIP_get(long j10, UserInfo userInfo);

    public static final native void UserInfo_isVIP_set(long j10, UserInfo userInfo, boolean z10);

    public static final native String UserInfo_lastName_get(long j10, UserInfo userInfo);

    public static final native void UserInfo_lastName_set(long j10, UserInfo userInfo, String str);

    public static final native String UserInfo_mobilePhone_get(long j10, UserInfo userInfo);

    public static final native void UserInfo_mobilePhone_set(long j10, UserInfo userInfo, String str);

    public static final native String UserInfo_nationalDocument_get(long j10, UserInfo userInfo);

    public static final native void UserInfo_nationalDocument_set(long j10, UserInfo userInfo, String str);

    public static final native int UserInfo_netDepositLimitGroup_get(long j10, UserInfo userInfo);

    public static final native void UserInfo_netDepositLimitGroup_set(long j10, UserInfo userInfo, int i10);

    public static final native int UserInfo_oddsFormat_get(long j10, UserInfo userInfo);

    public static final native void UserInfo_oddsFormat_set(long j10, UserInfo userInfo, int i10);

    public static final native boolean UserInfo_participateInUpcomingLeaderBoards_get(long j10, UserInfo userInfo);

    public static final native void UserInfo_participateInUpcomingLeaderBoards_set(long j10, UserInfo userInfo, boolean z10);

    public static final native String UserInfo_phone_get(long j10, UserInfo userInfo);

    public static final native void UserInfo_phone_set(long j10, UserInfo userInfo, String str);

    public static final native long UserInfo_privileges1_get(long j10, UserInfo userInfo);

    public static final native void UserInfo_privileges1_set(long j10, UserInfo userInfo, long j11);

    public static final native BigInteger UserInfo_privileges2_get(long j10, UserInfo userInfo);

    public static final native void UserInfo_privileges2_set(long j10, UserInfo userInfo, BigInteger bigInteger);

    public static final native BigInteger UserInfo_privileges3_get(long j10, UserInfo userInfo);

    public static final native void UserInfo_privileges3_set(long j10, UserInfo userInfo, BigInteger bigInteger);

    public static final native String UserInfo_profession_get(long j10, UserInfo userInfo);

    public static final native void UserInfo_profession_set(long j10, UserInfo userInfo, String str);

    public static final native int UserInfo_regAccValEventType_get(long j10, UserInfo userInfo);

    public static final native void UserInfo_regAccValEventType_set(long j10, UserInfo userInfo, int i10);

    public static final native String UserInfo_stateCode_get(long j10, UserInfo userInfo);

    public static final native void UserInfo_stateCode_set(long j10, UserInfo userInfo, String str);

    public static final native String UserInfo_stateOfBirth_get(long j10, UserInfo userInfo);

    public static final native void UserInfo_stateOfBirth_set(long j10, UserInfo userInfo, String str);

    public static final native String UserInfo_streetName_get(long j10, UserInfo userInfo);

    public static final native void UserInfo_streetName_set(long j10, UserInfo userInfo, String str);

    public static final native String UserInfo_street_get(long j10, UserInfo userInfo);

    public static final native void UserInfo_street_set(long j10, UserInfo userInfo, String str);

    public static final native long UserInfo_suspendRMReasons_get(long j10, UserInfo userInfo);

    public static final native void UserInfo_suspendRMReasons_set(long j10, UserInfo userInfo, long j11);

    public static final native String UserInfo_userFlagsJson_get(long j10, UserInfo userInfo);

    public static final native void UserInfo_userFlagsJson_set(long j10, UserInfo userInfo, String str);

    public static final native String UserInfo_userId_get(long j10, UserInfo userInfo);

    public static final native void UserInfo_userId_set(long j10, UserInfo userInfo, String str);

    public static final native long UserInfo_userIntId_get(long j10, UserInfo userInfo);

    public static final native void UserInfo_userIntId_set(long j10, UserInfo userInfo, long j11);

    public static final native long UserInfo_userOptions_get(long j10, UserInfo userInfo);

    public static final native void UserInfo_userOptions_set(long j10, UserInfo userInfo, long j11);

    public static final native String UserInfo_webId_get(long j10, UserInfo userInfo);

    public static final native void UserInfo_webId_set(long j10, UserInfo userInfo, String str);

    public static final native String UserInfo_zipCode_get(long j10, UserInfo userInfo);

    public static final native void UserInfo_zipCode_set(long j10, UserInfo userInfo, String str);

    public static final native long VectorAcceptanceCriterion_capacity(long j10, VectorAcceptanceCriterion vectorAcceptanceCriterion);

    public static final native void VectorAcceptanceCriterion_clear(long j10, VectorAcceptanceCriterion vectorAcceptanceCriterion);

    public static final native void VectorAcceptanceCriterion_doAdd__SWIG_0(long j10, VectorAcceptanceCriterion vectorAcceptanceCriterion, long j11, AcceptanceCriterion acceptanceCriterion);

    public static final native void VectorAcceptanceCriterion_doAdd__SWIG_1(long j10, VectorAcceptanceCriterion vectorAcceptanceCriterion, int i10, long j11, AcceptanceCriterion acceptanceCriterion);

    public static final native long VectorAcceptanceCriterion_doGet(long j10, VectorAcceptanceCriterion vectorAcceptanceCriterion, int i10);

    public static final native long VectorAcceptanceCriterion_doRemove(long j10, VectorAcceptanceCriterion vectorAcceptanceCriterion, int i10);

    public static final native void VectorAcceptanceCriterion_doRemoveRange(long j10, VectorAcceptanceCriterion vectorAcceptanceCriterion, int i10, int i11);

    public static final native long VectorAcceptanceCriterion_doSet(long j10, VectorAcceptanceCriterion vectorAcceptanceCriterion, int i10, long j11, AcceptanceCriterion acceptanceCriterion);

    public static final native int VectorAcceptanceCriterion_doSize(long j10, VectorAcceptanceCriterion vectorAcceptanceCriterion);

    public static final native boolean VectorAcceptanceCriterion_isEmpty(long j10, VectorAcceptanceCriterion vectorAcceptanceCriterion);

    public static final native void VectorAcceptanceCriterion_reserve(long j10, VectorAcceptanceCriterion vectorAcceptanceCriterion, long j11);

    public static final native long VectorAvatarGalleryCategory_capacity(long j10, VectorAvatarGalleryCategory vectorAvatarGalleryCategory);

    public static final native void VectorAvatarGalleryCategory_clear(long j10, VectorAvatarGalleryCategory vectorAvatarGalleryCategory);

    public static final native void VectorAvatarGalleryCategory_doAdd__SWIG_0(long j10, VectorAvatarGalleryCategory vectorAvatarGalleryCategory, long j11, AvatarGalleryCategory avatarGalleryCategory);

    public static final native void VectorAvatarGalleryCategory_doAdd__SWIG_1(long j10, VectorAvatarGalleryCategory vectorAvatarGalleryCategory, int i10, long j11, AvatarGalleryCategory avatarGalleryCategory);

    public static final native long VectorAvatarGalleryCategory_doGet(long j10, VectorAvatarGalleryCategory vectorAvatarGalleryCategory, int i10);

    public static final native long VectorAvatarGalleryCategory_doRemove(long j10, VectorAvatarGalleryCategory vectorAvatarGalleryCategory, int i10);

    public static final native void VectorAvatarGalleryCategory_doRemoveRange(long j10, VectorAvatarGalleryCategory vectorAvatarGalleryCategory, int i10, int i11);

    public static final native long VectorAvatarGalleryCategory_doSet(long j10, VectorAvatarGalleryCategory vectorAvatarGalleryCategory, int i10, long j11, AvatarGalleryCategory avatarGalleryCategory);

    public static final native int VectorAvatarGalleryCategory_doSize(long j10, VectorAvatarGalleryCategory vectorAvatarGalleryCategory);

    public static final native boolean VectorAvatarGalleryCategory_isEmpty(long j10, VectorAvatarGalleryCategory vectorAvatarGalleryCategory);

    public static final native void VectorAvatarGalleryCategory_reserve(long j10, VectorAvatarGalleryCategory vectorAvatarGalleryCategory, long j11);

    public static final native long VectorAvatarGalleryImage_capacity(long j10, VectorAvatarGalleryImage vectorAvatarGalleryImage);

    public static final native void VectorAvatarGalleryImage_clear(long j10, VectorAvatarGalleryImage vectorAvatarGalleryImage);

    public static final native void VectorAvatarGalleryImage_doAdd__SWIG_0(long j10, VectorAvatarGalleryImage vectorAvatarGalleryImage, long j11, AvatarGalleryImage avatarGalleryImage);

    public static final native void VectorAvatarGalleryImage_doAdd__SWIG_1(long j10, VectorAvatarGalleryImage vectorAvatarGalleryImage, int i10, long j11, AvatarGalleryImage avatarGalleryImage);

    public static final native long VectorAvatarGalleryImage_doGet(long j10, VectorAvatarGalleryImage vectorAvatarGalleryImage, int i10);

    public static final native long VectorAvatarGalleryImage_doRemove(long j10, VectorAvatarGalleryImage vectorAvatarGalleryImage, int i10);

    public static final native void VectorAvatarGalleryImage_doRemoveRange(long j10, VectorAvatarGalleryImage vectorAvatarGalleryImage, int i10, int i11);

    public static final native long VectorAvatarGalleryImage_doSet(long j10, VectorAvatarGalleryImage vectorAvatarGalleryImage, int i10, long j11, AvatarGalleryImage avatarGalleryImage);

    public static final native int VectorAvatarGalleryImage_doSize(long j10, VectorAvatarGalleryImage vectorAvatarGalleryImage);

    public static final native boolean VectorAvatarGalleryImage_isEmpty(long j10, VectorAvatarGalleryImage vectorAvatarGalleryImage);

    public static final native void VectorAvatarGalleryImage_reserve(long j10, VectorAvatarGalleryImage vectorAvatarGalleryImage, long j11);

    public static final native long VectorBduaItem_capacity(long j10, VectorBduaItem vectorBduaItem);

    public static final native void VectorBduaItem_clear(long j10, VectorBduaItem vectorBduaItem);

    public static final native void VectorBduaItem_doAdd__SWIG_0(long j10, VectorBduaItem vectorBduaItem, long j11, BduaItem bduaItem);

    public static final native void VectorBduaItem_doAdd__SWIG_1(long j10, VectorBduaItem vectorBduaItem, int i10, long j11, BduaItem bduaItem);

    public static final native long VectorBduaItem_doGet(long j10, VectorBduaItem vectorBduaItem, int i10);

    public static final native long VectorBduaItem_doRemove(long j10, VectorBduaItem vectorBduaItem, int i10);

    public static final native void VectorBduaItem_doRemoveRange(long j10, VectorBduaItem vectorBduaItem, int i10, int i11);

    public static final native long VectorBduaItem_doSet(long j10, VectorBduaItem vectorBduaItem, int i10, long j11, BduaItem bduaItem);

    public static final native int VectorBduaItem_doSize(long j10, VectorBduaItem vectorBduaItem);

    public static final native boolean VectorBduaItem_isEmpty(long j10, VectorBduaItem vectorBduaItem);

    public static final native void VectorBduaItem_reserve(long j10, VectorBduaItem vectorBduaItem, long j11);

    public static final native long VectorChallengeQuestion_capacity(long j10, VectorChallengeQuestion vectorChallengeQuestion);

    public static final native void VectorChallengeQuestion_clear(long j10, VectorChallengeQuestion vectorChallengeQuestion);

    public static final native void VectorChallengeQuestion_doAdd__SWIG_0(long j10, VectorChallengeQuestion vectorChallengeQuestion, long j11, ChallengeQuestion challengeQuestion);

    public static final native void VectorChallengeQuestion_doAdd__SWIG_1(long j10, VectorChallengeQuestion vectorChallengeQuestion, int i10, long j11, ChallengeQuestion challengeQuestion);

    public static final native long VectorChallengeQuestion_doGet(long j10, VectorChallengeQuestion vectorChallengeQuestion, int i10);

    public static final native long VectorChallengeQuestion_doRemove(long j10, VectorChallengeQuestion vectorChallengeQuestion, int i10);

    public static final native void VectorChallengeQuestion_doRemoveRange(long j10, VectorChallengeQuestion vectorChallengeQuestion, int i10, int i11);

    public static final native long VectorChallengeQuestion_doSet(long j10, VectorChallengeQuestion vectorChallengeQuestion, int i10, long j11, ChallengeQuestion challengeQuestion);

    public static final native int VectorChallengeQuestion_doSize(long j10, VectorChallengeQuestion vectorChallengeQuestion);

    public static final native boolean VectorChallengeQuestion_isEmpty(long j10, VectorChallengeQuestion vectorChallengeQuestion);

    public static final native void VectorChallengeQuestion_reserve(long j10, VectorChallengeQuestion vectorChallengeQuestion, long j11);

    public static final native long VectorCityDescription_capacity(long j10, VectorCityDescription vectorCityDescription);

    public static final native void VectorCityDescription_clear(long j10, VectorCityDescription vectorCityDescription);

    public static final native void VectorCityDescription_doAdd__SWIG_0(long j10, VectorCityDescription vectorCityDescription, long j11, CityDescription cityDescription);

    public static final native void VectorCityDescription_doAdd__SWIG_1(long j10, VectorCityDescription vectorCityDescription, int i10, long j11, CityDescription cityDescription);

    public static final native long VectorCityDescription_doGet(long j10, VectorCityDescription vectorCityDescription, int i10);

    public static final native long VectorCityDescription_doRemove(long j10, VectorCityDescription vectorCityDescription, int i10);

    public static final native void VectorCityDescription_doRemoveRange(long j10, VectorCityDescription vectorCityDescription, int i10, int i11);

    public static final native long VectorCityDescription_doSet(long j10, VectorCityDescription vectorCityDescription, int i10, long j11, CityDescription cityDescription);

    public static final native int VectorCityDescription_doSize(long j10, VectorCityDescription vectorCityDescription);

    public static final native boolean VectorCityDescription_isEmpty(long j10, VectorCityDescription vectorCityDescription);

    public static final native void VectorCityDescription_reserve(long j10, VectorCityDescription vectorCityDescription, long j11);

    public static final native long VectorCountryDescription_capacity(long j10, VectorCountryDescription vectorCountryDescription);

    public static final native void VectorCountryDescription_clear(long j10, VectorCountryDescription vectorCountryDescription);

    public static final native void VectorCountryDescription_doAdd__SWIG_0(long j10, VectorCountryDescription vectorCountryDescription, long j11, CountryDescription countryDescription);

    public static final native void VectorCountryDescription_doAdd__SWIG_1(long j10, VectorCountryDescription vectorCountryDescription, int i10, long j11, CountryDescription countryDescription);

    public static final native long VectorCountryDescription_doGet(long j10, VectorCountryDescription vectorCountryDescription, int i10);

    public static final native long VectorCountryDescription_doRemove(long j10, VectorCountryDescription vectorCountryDescription, int i10);

    public static final native void VectorCountryDescription_doRemoveRange(long j10, VectorCountryDescription vectorCountryDescription, int i10, int i11);

    public static final native long VectorCountryDescription_doSet(long j10, VectorCountryDescription vectorCountryDescription, int i10, long j11, CountryDescription countryDescription);

    public static final native int VectorCountryDescription_doSize(long j10, VectorCountryDescription vectorCountryDescription);

    public static final native boolean VectorCountryDescription_isEmpty(long j10, VectorCountryDescription vectorCountryDescription);

    public static final native void VectorCountryDescription_reserve(long j10, VectorCountryDescription vectorCountryDescription, long j11);

    public static final native long VectorDisplay_capacity(long j10, VectorDisplay vectorDisplay);

    public static final native void VectorDisplay_clear(long j10, VectorDisplay vectorDisplay);

    public static final native void VectorDisplay_doAdd__SWIG_0(long j10, VectorDisplay vectorDisplay, long j11, Display display);

    public static final native void VectorDisplay_doAdd__SWIG_1(long j10, VectorDisplay vectorDisplay, int i10, long j11, Display display);

    public static final native long VectorDisplay_doGet(long j10, VectorDisplay vectorDisplay, int i10);

    public static final native long VectorDisplay_doRemove(long j10, VectorDisplay vectorDisplay, int i10);

    public static final native void VectorDisplay_doRemoveRange(long j10, VectorDisplay vectorDisplay, int i10, int i11);

    public static final native long VectorDisplay_doSet(long j10, VectorDisplay vectorDisplay, int i10, long j11, Display display);

    public static final native int VectorDisplay_doSize(long j10, VectorDisplay vectorDisplay);

    public static final native boolean VectorDisplay_isEmpty(long j10, VectorDisplay vectorDisplay);

    public static final native void VectorDisplay_reserve(long j10, VectorDisplay vectorDisplay, long j11);

    public static final native long VectorLimitInfoUpdateReply_capacity(long j10, VectorLimitInfoUpdateReply vectorLimitInfoUpdateReply);

    public static final native void VectorLimitInfoUpdateReply_clear(long j10, VectorLimitInfoUpdateReply vectorLimitInfoUpdateReply);

    public static final native void VectorLimitInfoUpdateReply_doAdd__SWIG_0(long j10, VectorLimitInfoUpdateReply vectorLimitInfoUpdateReply, long j11, LimitInfoUpdateReply limitInfoUpdateReply);

    public static final native void VectorLimitInfoUpdateReply_doAdd__SWIG_1(long j10, VectorLimitInfoUpdateReply vectorLimitInfoUpdateReply, int i10, long j11, LimitInfoUpdateReply limitInfoUpdateReply);

    public static final native long VectorLimitInfoUpdateReply_doGet(long j10, VectorLimitInfoUpdateReply vectorLimitInfoUpdateReply, int i10);

    public static final native long VectorLimitInfoUpdateReply_doRemove(long j10, VectorLimitInfoUpdateReply vectorLimitInfoUpdateReply, int i10);

    public static final native void VectorLimitInfoUpdateReply_doRemoveRange(long j10, VectorLimitInfoUpdateReply vectorLimitInfoUpdateReply, int i10, int i11);

    public static final native long VectorLimitInfoUpdateReply_doSet(long j10, VectorLimitInfoUpdateReply vectorLimitInfoUpdateReply, int i10, long j11, LimitInfoUpdateReply limitInfoUpdateReply);

    public static final native int VectorLimitInfoUpdateReply_doSize(long j10, VectorLimitInfoUpdateReply vectorLimitInfoUpdateReply);

    public static final native boolean VectorLimitInfoUpdateReply_isEmpty(long j10, VectorLimitInfoUpdateReply vectorLimitInfoUpdateReply);

    public static final native void VectorLimitInfoUpdateReply_reserve(long j10, VectorLimitInfoUpdateReply vectorLimitInfoUpdateReply, long j11);

    public static final native long VectorLimitInfo_capacity(long j10, VectorLimitInfo vectorLimitInfo);

    public static final native void VectorLimitInfo_clear(long j10, VectorLimitInfo vectorLimitInfo);

    public static final native void VectorLimitInfo_doAdd__SWIG_0(long j10, VectorLimitInfo vectorLimitInfo, long j11, LimitInfo limitInfo);

    public static final native void VectorLimitInfo_doAdd__SWIG_1(long j10, VectorLimitInfo vectorLimitInfo, int i10, long j11, LimitInfo limitInfo);

    public static final native long VectorLimitInfo_doGet(long j10, VectorLimitInfo vectorLimitInfo, int i10);

    public static final native long VectorLimitInfo_doRemove(long j10, VectorLimitInfo vectorLimitInfo, int i10);

    public static final native void VectorLimitInfo_doRemoveRange(long j10, VectorLimitInfo vectorLimitInfo, int i10, int i11);

    public static final native long VectorLimitInfo_doSet(long j10, VectorLimitInfo vectorLimitInfo, int i10, long j11, LimitInfo limitInfo);

    public static final native int VectorLimitInfo_doSize(long j10, VectorLimitInfo vectorLimitInfo);

    public static final native boolean VectorLimitInfo_isEmpty(long j10, VectorLimitInfo vectorLimitInfo);

    public static final native void VectorLimitInfo_reserve(long j10, VectorLimitInfo vectorLimitInfo, long j11);

    public static final native long VectorLimitType_capacity(long j10, VectorLimitType vectorLimitType);

    public static final native void VectorLimitType_clear(long j10, VectorLimitType vectorLimitType);

    public static final native void VectorLimitType_doAdd__SWIG_0(long j10, VectorLimitType vectorLimitType, int i10);

    public static final native void VectorLimitType_doAdd__SWIG_1(long j10, VectorLimitType vectorLimitType, int i10, int i11);

    public static final native int VectorLimitType_doGet(long j10, VectorLimitType vectorLimitType, int i10);

    public static final native int VectorLimitType_doRemove(long j10, VectorLimitType vectorLimitType, int i10);

    public static final native void VectorLimitType_doRemoveRange(long j10, VectorLimitType vectorLimitType, int i10, int i11);

    public static final native int VectorLimitType_doSet(long j10, VectorLimitType vectorLimitType, int i10, int i11);

    public static final native int VectorLimitType_doSize(long j10, VectorLimitType vectorLimitType);

    public static final native boolean VectorLimitType_isEmpty(long j10, VectorLimitType vectorLimitType);

    public static final native void VectorLimitType_reserve(long j10, VectorLimitType vectorLimitType, long j11);

    public static final native long VectorRegionDescription_capacity(long j10, VectorRegionDescription vectorRegionDescription);

    public static final native void VectorRegionDescription_clear(long j10, VectorRegionDescription vectorRegionDescription);

    public static final native void VectorRegionDescription_doAdd__SWIG_0(long j10, VectorRegionDescription vectorRegionDescription, long j11, RegionDescription regionDescription);

    public static final native void VectorRegionDescription_doAdd__SWIG_1(long j10, VectorRegionDescription vectorRegionDescription, int i10, long j11, RegionDescription regionDescription);

    public static final native long VectorRegionDescription_doGet(long j10, VectorRegionDescription vectorRegionDescription, int i10);

    public static final native long VectorRegionDescription_doRemove(long j10, VectorRegionDescription vectorRegionDescription, int i10);

    public static final native void VectorRegionDescription_doRemoveRange(long j10, VectorRegionDescription vectorRegionDescription, int i10, int i11);

    public static final native long VectorRegionDescription_doSet(long j10, VectorRegionDescription vectorRegionDescription, int i10, long j11, RegionDescription regionDescription);

    public static final native int VectorRegionDescription_doSize(long j10, VectorRegionDescription vectorRegionDescription);

    public static final native boolean VectorRegionDescription_isEmpty(long j10, VectorRegionDescription vectorRegionDescription);

    public static final native void VectorRegionDescription_reserve(long j10, VectorRegionDescription vectorRegionDescription, long j11);

    public static final native long VectorRevalidationMethod_capacity(long j10, VectorRevalidationMethod vectorRevalidationMethod);

    public static final native void VectorRevalidationMethod_clear(long j10, VectorRevalidationMethod vectorRevalidationMethod);

    public static final native void VectorRevalidationMethod_doAdd__SWIG_0(long j10, VectorRevalidationMethod vectorRevalidationMethod, int i10);

    public static final native void VectorRevalidationMethod_doAdd__SWIG_1(long j10, VectorRevalidationMethod vectorRevalidationMethod, int i10, int i11);

    public static final native int VectorRevalidationMethod_doGet(long j10, VectorRevalidationMethod vectorRevalidationMethod, int i10);

    public static final native int VectorRevalidationMethod_doRemove(long j10, VectorRevalidationMethod vectorRevalidationMethod, int i10);

    public static final native void VectorRevalidationMethod_doRemoveRange(long j10, VectorRevalidationMethod vectorRevalidationMethod, int i10, int i11);

    public static final native int VectorRevalidationMethod_doSet(long j10, VectorRevalidationMethod vectorRevalidationMethod, int i10, int i11);

    public static final native int VectorRevalidationMethod_doSize(long j10, VectorRevalidationMethod vectorRevalidationMethod);

    public static final native boolean VectorRevalidationMethod_isEmpty(long j10, VectorRevalidationMethod vectorRevalidationMethod);

    public static final native void VectorRevalidationMethod_reserve(long j10, VectorRevalidationMethod vectorRevalidationMethod, long j11);

    public static final native long VectorString_capacity(long j10, VectorString vectorString);

    public static final native void VectorString_clear(long j10, VectorString vectorString);

    public static final native void VectorString_doAdd__SWIG_0(long j10, VectorString vectorString, String str);

    public static final native void VectorString_doAdd__SWIG_1(long j10, VectorString vectorString, int i10, String str);

    public static final native String VectorString_doGet(long j10, VectorString vectorString, int i10);

    public static final native String VectorString_doRemove(long j10, VectorString vectorString, int i10);

    public static final native void VectorString_doRemoveRange(long j10, VectorString vectorString, int i10, int i11);

    public static final native String VectorString_doSet(long j10, VectorString vectorString, int i10, String str);

    public static final native int VectorString_doSize(long j10, VectorString vectorString);

    public static final native boolean VectorString_isEmpty(long j10, VectorString vectorString);

    public static final native void VectorString_reserve(long j10, VectorString vectorString, long j11);

    public static final native long VectorUInt32_capacity(long j10, VectorUInt32 vectorUInt32);

    public static final native void VectorUInt32_clear(long j10, VectorUInt32 vectorUInt32);

    public static final native void VectorUInt32_doAdd__SWIG_0(long j10, VectorUInt32 vectorUInt32, long j11);

    public static final native void VectorUInt32_doAdd__SWIG_1(long j10, VectorUInt32 vectorUInt32, int i10, long j11);

    public static final native long VectorUInt32_doGet(long j10, VectorUInt32 vectorUInt32, int i10);

    public static final native long VectorUInt32_doRemove(long j10, VectorUInt32 vectorUInt32, int i10);

    public static final native void VectorUInt32_doRemoveRange(long j10, VectorUInt32 vectorUInt32, int i10, int i11);

    public static final native long VectorUInt32_doSet(long j10, VectorUInt32 vectorUInt32, int i10, long j11);

    public static final native int VectorUInt32_doSize(long j10, VectorUInt32 vectorUInt32);

    public static final native boolean VectorUInt32_isEmpty(long j10, VectorUInt32 vectorUInt32);

    public static final native void VectorUInt32_reserve(long j10, VectorUInt32 vectorUInt32, long j11);

    public static final native long VectorUserDataUpdateErrorType_capacity(long j10, VectorUserDataUpdateErrorType vectorUserDataUpdateErrorType);

    public static final native void VectorUserDataUpdateErrorType_clear(long j10, VectorUserDataUpdateErrorType vectorUserDataUpdateErrorType);

    public static final native void VectorUserDataUpdateErrorType_doAdd__SWIG_0(long j10, VectorUserDataUpdateErrorType vectorUserDataUpdateErrorType, int i10);

    public static final native void VectorUserDataUpdateErrorType_doAdd__SWIG_1(long j10, VectorUserDataUpdateErrorType vectorUserDataUpdateErrorType, int i10, int i11);

    public static final native int VectorUserDataUpdateErrorType_doGet(long j10, VectorUserDataUpdateErrorType vectorUserDataUpdateErrorType, int i10);

    public static final native int VectorUserDataUpdateErrorType_doRemove(long j10, VectorUserDataUpdateErrorType vectorUserDataUpdateErrorType, int i10);

    public static final native void VectorUserDataUpdateErrorType_doRemoveRange(long j10, VectorUserDataUpdateErrorType vectorUserDataUpdateErrorType, int i10, int i11);

    public static final native int VectorUserDataUpdateErrorType_doSet(long j10, VectorUserDataUpdateErrorType vectorUserDataUpdateErrorType, int i10, int i11);

    public static final native int VectorUserDataUpdateErrorType_doSize(long j10, VectorUserDataUpdateErrorType vectorUserDataUpdateErrorType);

    public static final native boolean VectorUserDataUpdateErrorType_isEmpty(long j10, VectorUserDataUpdateErrorType vectorUserDataUpdateErrorType);

    public static final native void VectorUserDataUpdateErrorType_reserve(long j10, VectorUserDataUpdateErrorType vectorUserDataUpdateErrorType, long j11);

    public static final native long VectorWalletBalance_capacity(long j10, VectorWalletBalance vectorWalletBalance);

    public static final native void VectorWalletBalance_clear(long j10, VectorWalletBalance vectorWalletBalance);

    public static final native void VectorWalletBalance_doAdd__SWIG_0(long j10, VectorWalletBalance vectorWalletBalance, long j11, WalletBalance walletBalance);

    public static final native void VectorWalletBalance_doAdd__SWIG_1(long j10, VectorWalletBalance vectorWalletBalance, int i10, long j11, WalletBalance walletBalance);

    public static final native long VectorWalletBalance_doGet(long j10, VectorWalletBalance vectorWalletBalance, int i10);

    public static final native long VectorWalletBalance_doRemove(long j10, VectorWalletBalance vectorWalletBalance, int i10);

    public static final native void VectorWalletBalance_doRemoveRange(long j10, VectorWalletBalance vectorWalletBalance, int i10, int i11);

    public static final native long VectorWalletBalance_doSet(long j10, VectorWalletBalance vectorWalletBalance, int i10, long j11, WalletBalance walletBalance);

    public static final native int VectorWalletBalance_doSize(long j10, VectorWalletBalance vectorWalletBalance);

    public static final native boolean VectorWalletBalance_isEmpty(long j10, VectorWalletBalance vectorWalletBalance);

    public static final native void VectorWalletBalance_reserve(long j10, VectorWalletBalance vectorWalletBalance, long j11);

    public static final native long WalletBalance_balance_get(long j10, WalletBalance walletBalance);

    public static final native void WalletBalance_balance_set(long j10, WalletBalance walletBalance, long j11);

    public static final native String WalletBalance_currency_get(long j10, WalletBalance walletBalance);

    public static final native void WalletBalance_currency_set(long j10, WalletBalance walletBalance, String str);

    public static final native void delete_AcceptanceCriterion(long j10);

    public static final native void delete_AcceptanceStatus(long j10);

    public static final native void delete_ActionRequest(long j10);

    public static final native void delete_Analytics(long j10);

    public static final native void delete_Authentication(long j10);

    public static final native void delete_Authentication_Listener(long j10);

    public static final native void delete_Authorization(long j10);

    public static final native void delete_Authorization_Listener(long j10);

    public static final native void delete_AvatarGalleryCategory(long j10);

    public static final native void delete_AvatarGalleryImage(long j10);

    public static final native void delete_BalanceInfo(long j10);

    public static final native void delete_BalanceInfoEx(long j10);

    public static final native void delete_Bdua(long j10);

    public static final native void delete_BduaItem(long j10);

    public static final native void delete_Cashier(long j10);

    public static final native void delete_Cashier_Listener(long j10);

    public static final native void delete_ChallengeQuestion(long j10);

    public static final native void delete_CityDescription(long j10);

    public static final native void delete_Configuration(long j10);

    public static final native void delete_Configuration_Listener(long j10);

    public static final native void delete_CountryDescription(long j10);

    public static final native void delete_Display(long j10);

    public static final native void delete_Engine(long j10);

    public static final native void delete_Error(long j10);

    public static final native void delete_ErrorDetails(long j10);

    public static final native void delete_Formatting(long j10);

    public static final native void delete_GameLimitsUpdateReply(long j10);

    public static final native void delete_GeoComplyRequest(long j10);

    public static final native void delete_GeoLocateResponse(long j10);

    public static final native void delete_LastLoginInfo(long j10);

    public static final native void delete_LicenseMismatchInfo(long j10);

    public static final native void delete_LimitInfo(long j10);

    public static final native void delete_LimitInfoUpdateReply(long j10);

    public static final native void delete_Logger(long j10);

    public static final native void delete_Logger_Listener(long j10);

    public static final native void delete_MapStringString(long j10);

    public static final native void delete_MapStringString_Iterator(long j10);

    public static final native void delete_MapUserDataUpdateToString(long j10);

    public static final native void delete_MapUserDataUpdateToString_Iterator(long j10);

    public static final native void delete_MiniGameInfo(long j10);

    public static final native void delete_OfflineEvents(long j10);

    public static final native void delete_RefillPlayMoneyInfo(long j10);

    public static final native void delete_RefillPlayMoneyResult(long j10);

    public static final native void delete_RegionDescription(long j10);

    public static final native void delete_Regulator(long j10);

    public static final native void delete_Regulator_Listener(long j10);

    public static final native void delete_ReportInstallationData(long j10);

    public static final native void delete_RequestGameLimitsReply(long j10);

    public static final native void delete_RevalidationOptions(long j10);

    public static final native void delete_SendLogsInfo(long j10);

    public static final native void delete_SessionStatus(long j10);

    public static final native void delete_Settings(long j10);

    public static final native void delete_SignUpInfo(long j10);

    public static final native void delete_SrvAppDelegate(long j10);

    public static final native void delete_SrvDelegate(long j10);

    public static final native void delete_StarsRewardInfo(long j10);

    public static final native void delete_Subscription(long j10);

    public static final native void delete_Subscription_Listener(long j10);

    public static final native void delete_Translation(long j10);

    public static final native void delete_UrlResolver(long j10);

    public static final native void delete_UrlResolver_Listener(long j10);

    public static final native void delete_UserInfo(long j10);

    public static final native void delete_VectorAcceptanceCriterion(long j10);

    public static final native void delete_VectorAvatarGalleryCategory(long j10);

    public static final native void delete_VectorAvatarGalleryImage(long j10);

    public static final native void delete_VectorBduaItem(long j10);

    public static final native void delete_VectorChallengeQuestion(long j10);

    public static final native void delete_VectorCityDescription(long j10);

    public static final native void delete_VectorCountryDescription(long j10);

    public static final native void delete_VectorDisplay(long j10);

    public static final native void delete_VectorLimitInfo(long j10);

    public static final native void delete_VectorLimitInfoUpdateReply(long j10);

    public static final native void delete_VectorLimitType(long j10);

    public static final native void delete_VectorRegionDescription(long j10);

    public static final native void delete_VectorRevalidationMethod(long j10);

    public static final native void delete_VectorString(long j10);

    public static final native void delete_VectorUInt32(long j10);

    public static final native void delete_VectorUserDataUpdateErrorType(long j10);

    public static final native void delete_VectorWalletBalance(long j10);

    public static final native void delete_WalletBalance(long j10);

    public static final native long new_AcceptanceCriterion();

    public static final native long new_AcceptanceStatus__SWIG_0(boolean z10);

    public static final native long new_AcceptanceStatus__SWIG_1();

    public static final native long new_ActionRequest__SWIG_0();

    public static final native long new_ActionRequest__SWIG_1(int i10);

    public static final native long new_ActionRequest__SWIG_2(int i10, String str, String str2);

    public static final native long new_ActionRequest__SWIG_3(int i10, String str);

    public static final native long new_Analytics();

    public static final native long new_Authentication();

    public static final native long new_Authentication_Listener();

    public static final native long new_Authorization();

    public static final native long new_Authorization_Listener();

    public static final native long new_AvatarGalleryCategory();

    public static final native long new_AvatarGalleryImage();

    public static final native long new_BalanceInfo();

    public static final native long new_BalanceInfoEx();

    public static final native long new_Bdua();

    public static final native long new_BduaItem();

    public static final native long new_Cashier();

    public static final native long new_Cashier_Listener();

    public static final native long new_ChallengeQuestion();

    public static final native long new_CityDescription(String str);

    public static final native long new_Configuration();

    public static final native long new_Configuration_Listener();

    public static final native long new_CountryDescription(String str, String str2);

    public static final native long new_Display();

    public static final native long new_Engine();

    public static final native long new_ErrorDetails__SWIG_0();

    public static final native long new_ErrorDetails__SWIG_1(String str, String str2, String str3);

    public static final native long new_Error__SWIG_0();

    public static final native long new_Error__SWIG_1(short s10, String str);

    public static final native long new_Error__SWIG_2(short s10, String str, long j10);

    public static final native long new_Formatting();

    public static final native long new_GameLimitsUpdateReply();

    public static final native long new_GeoComplyRequest();

    public static final native long new_GeoLocateResponse();

    public static final native long new_LastLoginInfo();

    public static final native long new_LicenseMismatchInfo();

    public static final native long new_LimitInfoUpdateReply();

    public static final native long new_LimitInfo__SWIG_0();

    public static final native long new_LimitInfo__SWIG_1(int i10, long j10, String str);

    public static final native long new_Logger();

    public static final native long new_Logger_Listener();

    public static final native long new_MapStringString__SWIG_0();

    public static final native long new_MapStringString__SWIG_1(long j10, MapStringString mapStringString);

    public static final native long new_MapUserDataUpdateToString__SWIG_0();

    public static final native long new_MapUserDataUpdateToString__SWIG_1(long j10, MapUserDataUpdateToString mapUserDataUpdateToString);

    public static final native long new_MiniGameInfo();

    public static final native long new_OfflineEvents();

    public static final native long new_RefillPlayMoneyInfo();

    public static final native long new_RefillPlayMoneyResult();

    public static final native long new_RegionDescription(String str, String str2, String str3);

    public static final native long new_Regulator();

    public static final native long new_Regulator_Listener();

    public static final native long new_ReportInstallationData();

    public static final native long new_RequestGameLimitsReply();

    public static final native long new_RevalidationOptions();

    public static final native long new_SendLogsInfo();

    public static final native long new_SessionStatus();

    public static final native long new_Settings();

    public static final native long new_SignUpInfo();

    public static final native long new_SrvAppDelegate();

    public static final native long new_SrvDelegate();

    public static final native long new_StarsRewardInfo();

    public static final native long new_Subscription();

    public static final native long new_Subscription_Listener();

    public static final native long new_Translation();

    public static final native long new_UrlResolver();

    public static final native long new_UrlResolver_Listener();

    public static final native long new_UserInfo();

    public static final native long new_VectorAcceptanceCriterion__SWIG_0();

    public static final native long new_VectorAcceptanceCriterion__SWIG_1(long j10, VectorAcceptanceCriterion vectorAcceptanceCriterion);

    public static final native long new_VectorAcceptanceCriterion__SWIG_2(int i10, long j10, AcceptanceCriterion acceptanceCriterion);

    public static final native long new_VectorAvatarGalleryCategory__SWIG_0();

    public static final native long new_VectorAvatarGalleryCategory__SWIG_1(long j10, VectorAvatarGalleryCategory vectorAvatarGalleryCategory);

    public static final native long new_VectorAvatarGalleryCategory__SWIG_2(int i10, long j10, AvatarGalleryCategory avatarGalleryCategory);

    public static final native long new_VectorAvatarGalleryImage__SWIG_0();

    public static final native long new_VectorAvatarGalleryImage__SWIG_1(long j10, VectorAvatarGalleryImage vectorAvatarGalleryImage);

    public static final native long new_VectorAvatarGalleryImage__SWIG_2(int i10, long j10, AvatarGalleryImage avatarGalleryImage);

    public static final native long new_VectorBduaItem__SWIG_0();

    public static final native long new_VectorBduaItem__SWIG_1(long j10, VectorBduaItem vectorBduaItem);

    public static final native long new_VectorBduaItem__SWIG_2(int i10, long j10, BduaItem bduaItem);

    public static final native long new_VectorChallengeQuestion__SWIG_0();

    public static final native long new_VectorChallengeQuestion__SWIG_1(long j10, VectorChallengeQuestion vectorChallengeQuestion);

    public static final native long new_VectorChallengeQuestion__SWIG_2(int i10, long j10, ChallengeQuestion challengeQuestion);

    public static final native long new_VectorCityDescription__SWIG_0();

    public static final native long new_VectorCityDescription__SWIG_1(long j10, VectorCityDescription vectorCityDescription);

    public static final native long new_VectorCityDescription__SWIG_2(int i10, long j10, CityDescription cityDescription);

    public static final native long new_VectorCountryDescription__SWIG_0();

    public static final native long new_VectorCountryDescription__SWIG_1(long j10, VectorCountryDescription vectorCountryDescription);

    public static final native long new_VectorCountryDescription__SWIG_2(int i10, long j10, CountryDescription countryDescription);

    public static final native long new_VectorDisplay__SWIG_0();

    public static final native long new_VectorDisplay__SWIG_1(long j10, VectorDisplay vectorDisplay);

    public static final native long new_VectorDisplay__SWIG_2(int i10, long j10, Display display);

    public static final native long new_VectorLimitInfoUpdateReply__SWIG_0();

    public static final native long new_VectorLimitInfoUpdateReply__SWIG_1(long j10, VectorLimitInfoUpdateReply vectorLimitInfoUpdateReply);

    public static final native long new_VectorLimitInfoUpdateReply__SWIG_2(int i10, long j10, LimitInfoUpdateReply limitInfoUpdateReply);

    public static final native long new_VectorLimitInfo__SWIG_0();

    public static final native long new_VectorLimitInfo__SWIG_1(long j10, VectorLimitInfo vectorLimitInfo);

    public static final native long new_VectorLimitInfo__SWIG_2(int i10, long j10, LimitInfo limitInfo);

    public static final native long new_VectorLimitType__SWIG_0();

    public static final native long new_VectorLimitType__SWIG_1(long j10, VectorLimitType vectorLimitType);

    public static final native long new_VectorLimitType__SWIG_2(int i10, int i11);

    public static final native long new_VectorRegionDescription__SWIG_0();

    public static final native long new_VectorRegionDescription__SWIG_1(long j10, VectorRegionDescription vectorRegionDescription);

    public static final native long new_VectorRegionDescription__SWIG_2(int i10, long j10, RegionDescription regionDescription);

    public static final native long new_VectorRevalidationMethod__SWIG_0();

    public static final native long new_VectorRevalidationMethod__SWIG_1(long j10, VectorRevalidationMethod vectorRevalidationMethod);

    public static final native long new_VectorRevalidationMethod__SWIG_2(int i10, int i11);

    public static final native long new_VectorString__SWIG_0();

    public static final native long new_VectorString__SWIG_1(long j10, VectorString vectorString);

    public static final native long new_VectorString__SWIG_2(int i10, String str);

    public static final native long new_VectorUInt32__SWIG_0();

    public static final native long new_VectorUInt32__SWIG_1(long j10, VectorUInt32 vectorUInt32);

    public static final native long new_VectorUInt32__SWIG_2(int i10, long j10);

    public static final native long new_VectorUserDataUpdateErrorType__SWIG_0();

    public static final native long new_VectorUserDataUpdateErrorType__SWIG_1(long j10, VectorUserDataUpdateErrorType vectorUserDataUpdateErrorType);

    public static final native long new_VectorUserDataUpdateErrorType__SWIG_2(int i10, int i11);

    public static final native long new_VectorWalletBalance__SWIG_0();

    public static final native long new_VectorWalletBalance__SWIG_1(long j10, VectorWalletBalance vectorWalletBalance);

    public static final native long new_VectorWalletBalance__SWIG_2(int i10, long j10, WalletBalance walletBalance);

    public static final native long new_WalletBalance();

    private static final native void swig_module_init();
}
