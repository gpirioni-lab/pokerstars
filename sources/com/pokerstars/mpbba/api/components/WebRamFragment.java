package com.pokerstars.mpbba.api.components;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.pokerstars.mpbba.api.components.WebComponentsEnums;
import com.pokerstars.mpbba.impl.components.WebRamFragmentImpl;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import com.pokerstars.mpbba.impl.utils.LogUtils;
import com.pokerstars.mpsrv.Authorization;
import com.pokerstars.mpsrv.Configuration;
import com.pokerstars.mpsrv.PYRLicense;
import com.pokerstars.mpsrv.PYRLicenseConfigFeature;
import com.pokerstars.mpsrv.Translation;
import com.pokerstars.mpsrv.mpsrvConstants;
import org.json.JSONException;
import org.json.JSONObject;

public class WebRamFragment extends WebRamFragmentImpl {

    /* renamed from: com.pokerstars.mpbba.api.components.WebRamFragment$1  reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$pokerstars$mpsrv$PYRLicense;

        static {
            int[] iArr = new int[PYRLicense.values().length];
            $SwitchMap$com$pokerstars$mpsrv$PYRLicense = iArr;
            try {
                iArr[PYRLicense.PYRL_USPA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    @NonNull
    public static Bundle addModeToBundle(@Nullable Bundle bundle, @NonNull WebComponentsEnums.WebRamMode webRamMode) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        bundle.putSerializable(WebRamFragmentImpl.MODE, webRamMode);
        return bundle;
    }

    @NonNull
    public static Bundle getBlockSelfExclusionLoginBundle(@NonNull JSONObject jSONObject) {
        String str;
        Bundle addModeToBundle = addModeToBundle((Bundle) null, WebComponentsEnums.WebRamMode.BLOCK_SELF_EXCLUSION_LOGIN);
        try {
            addModeToBundle.putString(WebRamFragmentImpl.PATH, jSONObject.getString(mpsrvConstants.PYRInfoParamPath));
            jSONObject.remove(mpsrvConstants.PYRInfoParamPath);
            jSONObject.put(mpsrvConstants.PYRInfoParamSelfExclusionEndTimestamp, Long.parseLong(jSONObject.getString(mpsrvConstants.PYRInfoParamSelfExclusionEndTimestamp)));
            if (Configuration.hasLicenseConfigFeature(PYRLicenseConfigFeature.PYRLCF_ShowSWBlockLogin)) {
                str = jSONObject.toString();
            } else {
                str = "{endtime:" + jSONObject.getLong(mpsrvConstants.PYRInfoParamSelfExclusionEndTimestamp) + StyleConstants.SpecialSymbols.PLACEHOLDER_END;
            }
            addModeToBundle.putString(WebRamFragmentImpl.PAYLOAD, str);
            addModeToBundle.putBoolean(WebRamFragmentImpl.AUTH, false);
            return addModeToBundle;
        } catch (JSONException e10) {
            LogUtils.logExceptionWithMessage(false, "getBlockSelfExclusionLoginBundle() failed", e10);
            return new Bundle();
        }
    }

    @NonNull
    public static Bundle getGenericSWBundle(@NonNull String str, long j10, boolean z10, boolean z11) {
        return getSWBundle(WebComponentsEnums.WebRamMode.GENERIC_SW, str, j10, z10, (String) null, z11);
    }

    @NonNull
    public static Bundle getSENotificationsBundle(@NonNull String str, long j10) {
        return getSWBundle(WebComponentsEnums.WebRamMode.GENERIC_SW, str, 0, false, "{'selfExclusionEndTimestamp':" + j10 + StyleConstants.SpecialSymbols.PLACEHOLDER_END, false);
    }

    @NonNull
    public static Bundle getSWBundle(@NonNull WebComponentsEnums.WebRamMode webRamMode, @NonNull String str, long j10, boolean z10, @Nullable String str2, boolean z11) {
        Bundle bundle = new Bundle();
        bundle.putSerializable(WebRamFragmentImpl.MODE, webRamMode);
        bundle.putString(WebRamFragmentImpl.PATH, str);
        bundle.putLong(WebRamFragmentImpl.DF_BITMAP, j10);
        bundle.putBoolean(WebRamFragmentImpl.AUTH, z10);
        if (z11) {
            WebRamFragmentImpl.addOnCloseOperation(bundle, WebComponentsEnums.RamOnCloseActions.RESUME_LOGOUT);
        }
        if (str2 != null) {
            bundle.putString(WebRamFragmentImpl.PAYLOAD, str2);
        }
        return bundle;
    }

    public WebRamFragment initAams() {
        initImpl(WebComponentsEnums.WebRamMode.AAMS);
        return this;
    }

    public WebRamFragment initAccountCasinoGameHistory() {
        initImpl(WebComponentsEnums.WebRamMode.CASINO_GAME_HISTORY_SETTINGS);
        return this;
    }

    public WebRamFragment initAccountDetailsAddress() {
        initImpl(WebComponentsEnums.WebRamMode.ADDRESS_SETTINGS);
        return this;
    }

    public WebRamFragment initAccountDetailsEmail() {
        initImpl(WebComponentsEnums.WebRamMode.EMAIL_SETTINGS);
        return this;
    }

    public WebRamFragment initAccountDetailsPassword() {
        initImpl(WebComponentsEnums.WebRamMode.PASSWORD_SETTINGS);
        return this;
    }

    public WebRamFragment initAccountDetailsPhone() {
        initImpl(WebComponentsEnums.WebRamMode.PHONE_SETTINGS);
        return this;
    }

    public WebRamFragment initAccountHandHistory() {
        initImpl(WebComponentsEnums.WebRamMode.HAND_HISTORY_SETTINGS);
        return this;
    }

    public WebRamFragment initAccountHistoryStatement() {
        initImpl(WebComponentsEnums.WebRamMode.ACCOUNT_HISTORY_SETTINGS);
        return this;
    }

    public WebRamFragment initAccountPlayingHistory() {
        initImpl(WebComponentsEnums.WebRamMode.PLAYING_HISTORY_SETTINGS);
        return this;
    }

    public WebRamFragment initAccountTournamentHistory() {
        initImpl(WebComponentsEnums.WebRamMode.TOURNAMENT_HISTORY_SETTINGS);
        return this;
    }

    public WebRamFragment initAccountTournamentMoney() {
        initImpl(WebComponentsEnums.WebRamMode.TOURNAMENT_MONEY);
        return this;
    }

    public WebRamFragment initAccumulatedBuyInLimits() {
        WebComponentsEnums.WebRamMode webRamMode;
        if (Authorization.isBuyinLimitEx()) {
            webRamMode = WebComponentsEnums.WebRamMode.ACCUMULATED_BUYIN_LIMITS;
        } else {
            webRamMode = WebComponentsEnums.WebRamMode.SEVEN_DAYS_ACCUMULATED_BUY_IN_LIMIT;
        }
        initImpl(webRamMode, (String) null, Translation.getAccumulatedBuyInLimitsTitle());
        return this;
    }

    public WebRamFragment initAuthenticatationNeeded() {
        initImpl(WebComponentsEnums.WebRamMode.ACCOUNT_REAUTHENTICATION_SETTINGS);
        return this;
    }

    public WebRamFragment initAutomaticWithdrawLimit() {
        initImpl(WebComponentsEnums.WebRamMode.AUTOMATIC_WITHDRAW_LIMIT);
        return this;
    }

    public WebRamFragment initAvcReminder(boolean z10, @Nullable String str) {
        initImpl(z10 ? WebComponentsEnums.WebRamMode.AVC_REMINDER_ON_LOGOUT : WebComponentsEnums.WebRamMode.AVC_REMINDER_ON_LOGIN, (String) null, str);
        return this;
    }

    public WebRamFragment initChangePassword() {
        initImpl(WebComponentsEnums.WebRamMode.CHANGE_PASSWORD_SETTINGS);
        return this;
    }

    public WebRamFragment initChestNotification() {
        initImpl(WebComponentsEnums.WebRamMode.CHEST_NOTIFICATION);
        return this;
    }

    public WebRamFragment initCompleteAccountVerification(@NonNull String str) {
        initImpl(WebComponentsEnums.WebRamMode.COMPLETE_ACCOUNT_VERIFICATION, str);
        return this;
    }

    public WebRamFragment initConfirmAccountDetails() {
        initImpl(WebComponentsEnums.WebRamMode.CONFIRM_ACCOUNT_DETAILS);
        return this;
    }

    public WebRamFragment initConnectedAccounts() {
        initImpl(WebComponentsEnums.WebRamMode.CONNECTED_ACCOUNTS);
        return this;
    }

    public WebRamFragment initCvlNotification(String str, String str2) {
        initImpl(WebComponentsEnums.WebRamMode.CVL_NOTIFICATION, str2, str);
        return this;
    }

    public WebRamFragment initDepositThreshold(String str) {
        initImpl(WebComponentsEnums.WebRamMode.DEPOSIT_THRESHOLD, str);
        return this;
    }

    public WebRamFragment initEmailVerification() {
        initImpl(WebComponentsEnums.WebRamMode.EMAIL_VERIFICATION);
        return this;
    }

    public WebRamFragment initEula(String str) {
        initImpl(WebComponentsEnums.WebRamMode.EULA_SETTINGS, str);
        return this;
    }

    public WebRamFragment initGenericScreen(int i10, boolean z10) {
        initImpl(i10, z10);
        return this;
    }

    public WebRamFragment initLoginHistory() {
        initImpl(WebComponentsEnums.WebRamMode.LOGIN_HISTORY);
        return this;
    }

    public WebRamFragment initLoginLimit(String str) {
        initImpl(WebComponentsEnums.WebRamMode.LOGIN_LIMIT, str);
        return this;
    }

    public WebRamFragment initLoginSecuritySettings() {
        initImpl(WebComponentsEnums.WebRamMode.LOGIN_SECURITY_SETTINGS);
        return this;
    }

    public WebRamFragment initOneTimePin() {
        initImpl(WebComponentsEnums.WebRamMode.ONE_TIME_PIN);
        return this;
    }

    public WebRamFragment initPendingFunds() {
        initImpl(WebComponentsEnums.WebRamMode.PENDING_FUNDS_SETTINGS);
        return this;
    }

    public WebRamFragment initQuickAccountCreation(String str) {
        initImpl(WebComponentsEnums.WebRamMode.QUICK_ACCOUNT_CREATION, "", str);
        return this;
    }

    @Nullable
    public WebRamFragment initRamMode(@NonNull WebComponentsEnums.WebRamMode webRamMode) {
        Bundle bundle = new Bundle();
        bundle.putSerializable(WebRamFragmentImpl.MODE, webRamMode);
        return initRamScreen(bundle);
    }

    @Nullable
    public WebRamFragment initRamScreen(@NonNull Bundle bundle) {
        if (initImpl(bundle)) {
            return this;
        }
        return null;
    }

    public WebRamFragment initResponsibleGamingHistoryAudit() {
        initImpl(WebComponentsEnums.WebRamMode.RESPONSIBLE_GAMING_HISTORY_AUDIT);
        return this;
    }

    public WebRamFragment initRestrictCasinoLimit() {
        initImpl(WebComponentsEnums.WebRamMode.RESTRICT_CASINO_LIMIT_SETTINGS);
        return this;
    }

    public WebRamFragment initRestrictCasinoSessionReminder(WebComponentsEnums.WebRamMode webRamMode) {
        if (AnonymousClass1.$SwitchMap$com$pokerstars$mpsrv$PYRLicense[Configuration.getSiteId().ordinal()] == 1) {
            webRamMode = WebComponentsEnums.WebRamMode.RESTRICT_CASINO_SESSION_REMINDER_SETTINGS_PA;
        }
        initImpl(webRamMode);
        return this;
    }

    public WebRamFragment initRestrictDeposit() {
        WebComponentsEnums.WebRamMode webRamMode;
        Configuration.getSiteId();
        if (Authorization.isDepositLimitEx()) {
            webRamMode = WebComponentsEnums.WebRamMode.RESTRICT_DEPOSIT_EXTENDED_SETTINGS;
        } else {
            webRamMode = WebComponentsEnums.WebRamMode.RESTRICT_DEPOSIT_LIMIT_SETTINGS;
        }
        initImpl(webRamMode);
        return this;
    }

    public WebRamFragment initRestrictLossLimit() {
        initImpl(WebComponentsEnums.WebRamMode.RESTRICT_LOSS_LIMIT);
        return this;
    }

    public WebRamFragment initRestrictMaxPlayingTimeLimits() {
        initImpl(WebComponentsEnums.WebRamMode.RESTRICT_MAX_PLAYING_TIME);
        return this;
    }

    public WebRamFragment initRestrictNumberOfLogins() {
        initImpl(WebComponentsEnums.WebRamMode.RESTRICT_NUMBER_OF_LOGINS);
        return this;
    }

    public WebRamFragment initRestrictPlayingTimeLimit() {
        initImpl(WebComponentsEnums.WebRamMode.RESTRICT_PLAYING_TIME);
        return this;
    }

    public WebRamFragment initRestrictPlayingTimeLimitExtended() {
        initImpl(WebComponentsEnums.WebRamMode.RESTRICT_PLAYING_TIME_EXTENDED);
        return this;
    }

    public WebRamFragment initRestrictPokerTableLimit() {
        initImpl(WebComponentsEnums.WebRamMode.RESTRICT_POKER_TABLE_LIMIT_SETTINGS);
        return this;
    }

    public WebRamFragment initRestrictPokerTournamentBuyIn() {
        initImpl(WebComponentsEnums.WebRamMode.RESTRICT_POKER_TOURNAMENT_BUY_IN_SETTINGS);
        return this;
    }

    public WebRamFragment initRestrictSpend() {
        initImpl(WebComponentsEnums.WebRamMode.RESTRICT_SPEND_LIMIT_SETTINGS);
        return this;
    }

    public WebRamFragment initRestrictSportLimit() {
        initImpl(WebComponentsEnums.WebRamMode.RESTRICT_SPORT_LIMIT_SETTINGS);
        return this;
    }

    public WebRamFragment initRestrictVolumeOfBets() {
        initImpl(WebComponentsEnums.WebRamMode.RESTRICT_VOLUME_OF_BETS);
        return this;
    }

    public WebRamFragment initRestrictWithdrawalCancellation() {
        initImpl(WebComponentsEnums.WebRamMode.RESTRICT_WITHDRAWAL_CANCELLATION);
        return this;
    }

    public WebRamFragment initRsaSecurityToken() {
        initImpl(WebComponentsEnums.WebRamMode.RSA_SECURITY_TOKEN);
        return this;
    }

    public WebRamFragment initSelfExclude() {
        initImpl(WebComponentsEnums.WebRamMode.SELF_EXCLUDE_SETTINGS);
        return this;
    }

    public WebRamFragment initSelfExclude24Hours() {
        initImpl(WebComponentsEnums.WebRamMode.SELF_EXCLUDE_24_HOURS_SETTINGS);
        return this;
    }

    public WebRamFragment initSessionSummaryNotificationSetting() {
        initImpl(WebComponentsEnums.WebRamMode.SESSION_SUMMARY_NOTIFICATION_SETTING);
        return this;
    }

    public WebRamFragment initSettingsCommunicationPrefs() {
        initImpl(WebComponentsEnums.WebRamMode.COMMUNICATION_PREFS_SETTINGS);
        return this;
    }

    public WebRamFragment initSettingsLanguage() {
        initImpl(WebComponentsEnums.WebRamMode.LANGUAGE_SETTINGS);
        return this;
    }

    public WebRamFragment initSettingsMultiCurrency() {
        initImpl(WebComponentsEnums.WebRamMode.MULTI_CURRENCY_SETTINGS);
        return this;
    }

    public WebRamFragment initSettingsPrivacy() {
        initImpl(WebComponentsEnums.WebRamMode.PRIVACY_SETTINGS);
        return this;
    }

    public WebRamFragment initSettingsStarCode() {
        initImpl(WebComponentsEnums.WebRamMode.STAR_CODE_SETTINGS);
        return this;
    }

    public WebRamFragment initSettingsStarPin() {
        initImpl(WebComponentsEnums.WebRamMode.STAR_PIN_SETTINGS);
        return this;
    }

    public WebRamFragment initSettingsTimeZone() {
        initImpl(WebComponentsEnums.WebRamMode.TIME_ZONE_SETTINGS);
        return this;
    }

    public WebRamFragment initSmsValidation() {
        initImpl(WebComponentsEnums.WebRamMode.SMS_VALIDATION);
        return this;
    }

    public WebRamFragment initTaxEvents() {
        initImpl(WebComponentsEnums.WebRamMode.TAX_EVENTS);
        return this;
    }

    public WebRamFragment initValueProposition(@NonNull String str) {
        initImpl(WebComponentsEnums.WebRamMode.VALUE_PROPOSITION, str);
        return this;
    }

    public WebRamFragment initVerifyAccount() {
        initImpl(WebComponentsEnums.WebRamMode.VERIFY_ACCOUNT, (String) null);
        return this;
    }

    public WebRamFragment initWeakPassword() {
        initImpl(WebComponentsEnums.WebRamMode.WEAK_PASSWORD);
        return this;
    }

    public WebRamFragment setUseStarsWebVersion() {
        setUseStarsWebVersionImpl();
        return this;
    }
}
