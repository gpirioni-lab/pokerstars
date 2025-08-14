package com.pokerstars.mpbba.impl.components;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import com.pokerstars.mpbba.api.components.WebComponentsEnums;
import com.pokerstars.mpbba.impl.components.BaseWebViewContainer;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import com.pokerstars.mpbba.impl.utils.GenericDialogInfo;
import com.pokerstars.mpbba.impl.utils.LogUtils;
import com.pokerstars.mpbba.impl.utils.Notifications;
import com.pokerstars.mpbba.impl.utils.NotificationsBundleUtils;
import com.pokerstars.mpbba.impl.utils.ScreenUtils;
import com.pokerstars.mpsrv.Authentication;
import com.pokerstars.mpsrv.Configuration;
import com.pokerstars.mpsrv.Error;
import com.pokerstars.mpsrv.PYRLicenseConfigFeature;
import com.pokerstars.mpsrv.PYRWebClientDialogType;
import com.pokerstars.mpsrv.PYRWebTokenType;
import com.pokerstars.mpsrv.Translation;
import com.pokerstars.mpsrv.UserInfo;
import com.pokerstars.mpsrv.api.StringUtils;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;

public class RamWebViewContainer extends BaseWebViewContainer {
    private static final String BASE_RAM_TAG = "mp_ram_account";
    private boolean blockLogout;
    private boolean isSettingsScreen = false;
    private String payload;
    private int type = PYRWebClientDialogType.PYRW_Undefined.swigValue();
    private WebComponentsEnums.WebRamMode webRamMode;

    /* renamed from: com.pokerstars.mpbba.impl.components.RamWebViewContainer$1  reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$pokerstars$mpbba$api$components$WebComponentsEnums$WebRamMode;

        /* JADX WARNING: Can't wrap try/catch for region: R(56:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|16|17|18|19|20|21|22|23|24|25|26|27|28|29|30|31|32|33|34|35|36|37|38|39|40|41|42|43|44|45|46|47|48|49|50|51|52|53|54|(3:55|56|58)) */
        /* JADX WARNING: Can't wrap try/catch for region: R(58:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|16|17|18|19|20|21|22|23|24|25|26|27|28|29|30|31|32|33|34|35|36|37|38|39|40|41|42|43|44|45|46|47|48|49|50|51|52|53|54|55|56|58) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x003e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x0049 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x0054 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:17:0x0060 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:19:0x006c */
        /* JADX WARNING: Missing exception handler attribute for start block: B:21:0x0078 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:23:0x0084 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:25:0x0090 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:27:0x009c */
        /* JADX WARNING: Missing exception handler attribute for start block: B:29:0x00a8 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:31:0x00b4 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:33:0x00c0 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:35:0x00cc */
        /* JADX WARNING: Missing exception handler attribute for start block: B:37:0x00d8 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:39:0x00e4 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:41:0x00f0 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:43:0x00fc */
        /* JADX WARNING: Missing exception handler attribute for start block: B:45:0x0108 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:47:0x0114 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:49:0x0120 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:51:0x012c */
        /* JADX WARNING: Missing exception handler attribute for start block: B:53:0x0138 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:55:0x0144 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                com.pokerstars.mpbba.api.components.WebComponentsEnums$WebRamMode[] r0 = com.pokerstars.mpbba.api.components.WebComponentsEnums.WebRamMode.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                $SwitchMap$com$pokerstars$mpbba$api$components$WebComponentsEnums$WebRamMode = r0
                com.pokerstars.mpbba.api.components.WebComponentsEnums$WebRamMode r1 = com.pokerstars.mpbba.api.components.WebComponentsEnums.WebRamMode.EULA_SETTINGS     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = $SwitchMap$com$pokerstars$mpbba$api$components$WebComponentsEnums$WebRamMode     // Catch:{ NoSuchFieldError -> 0x001d }
                com.pokerstars.mpbba.api.components.WebComponentsEnums$WebRamMode r1 = com.pokerstars.mpbba.api.components.WebComponentsEnums.WebRamMode.CHANGE_PASSWORD_SETTINGS     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = $SwitchMap$com$pokerstars$mpbba$api$components$WebComponentsEnums$WebRamMode     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.pokerstars.mpbba.api.components.WebComponentsEnums$WebRamMode r1 = com.pokerstars.mpbba.api.components.WebComponentsEnums.WebRamMode.SMS_VALIDATION     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = $SwitchMap$com$pokerstars$mpbba$api$components$WebComponentsEnums$WebRamMode     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.pokerstars.mpbba.api.components.WebComponentsEnums$WebRamMode r1 = com.pokerstars.mpbba.api.components.WebComponentsEnums.WebRamMode.WEAK_PASSWORD     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = $SwitchMap$com$pokerstars$mpbba$api$components$WebComponentsEnums$WebRamMode     // Catch:{ NoSuchFieldError -> 0x003e }
                com.pokerstars.mpbba.api.components.WebComponentsEnums$WebRamMode r1 = com.pokerstars.mpbba.api.components.WebComponentsEnums.WebRamMode.DEPOSIT_THRESHOLD     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = $SwitchMap$com$pokerstars$mpbba$api$components$WebComponentsEnums$WebRamMode     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.pokerstars.mpbba.api.components.WebComponentsEnums$WebRamMode r1 = com.pokerstars.mpbba.api.components.WebComponentsEnums.WebRamMode.QUICK_ACCOUNT_CREATION     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = $SwitchMap$com$pokerstars$mpbba$api$components$WebComponentsEnums$WebRamMode     // Catch:{ NoSuchFieldError -> 0x0054 }
                com.pokerstars.mpbba.api.components.WebComponentsEnums$WebRamMode r1 = com.pokerstars.mpbba.api.components.WebComponentsEnums.WebRamMode.GENERIC     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                int[] r0 = $SwitchMap$com$pokerstars$mpbba$api$components$WebComponentsEnums$WebRamMode     // Catch:{ NoSuchFieldError -> 0x0060 }
                com.pokerstars.mpbba.api.components.WebComponentsEnums$WebRamMode r1 = com.pokerstars.mpbba.api.components.WebComponentsEnums.WebRamMode.AVC_REMINDER_ON_LOGIN     // Catch:{ NoSuchFieldError -> 0x0060 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0060 }
                r2 = 8
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0060 }
            L_0x0060:
                int[] r0 = $SwitchMap$com$pokerstars$mpbba$api$components$WebComponentsEnums$WebRamMode     // Catch:{ NoSuchFieldError -> 0x006c }
                com.pokerstars.mpbba.api.components.WebComponentsEnums$WebRamMode r1 = com.pokerstars.mpbba.api.components.WebComponentsEnums.WebRamMode.AVC_REMINDER_ON_LOGOUT     // Catch:{ NoSuchFieldError -> 0x006c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x006c }
                r2 = 9
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x006c }
            L_0x006c:
                int[] r0 = $SwitchMap$com$pokerstars$mpbba$api$components$WebComponentsEnums$WebRamMode     // Catch:{ NoSuchFieldError -> 0x0078 }
                com.pokerstars.mpbba.api.components.WebComponentsEnums$WebRamMode r1 = com.pokerstars.mpbba.api.components.WebComponentsEnums.WebRamMode.SELF_EXCLUDE_SETTINGS     // Catch:{ NoSuchFieldError -> 0x0078 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0078 }
                r2 = 10
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0078 }
            L_0x0078:
                int[] r0 = $SwitchMap$com$pokerstars$mpbba$api$components$WebComponentsEnums$WebRamMode     // Catch:{ NoSuchFieldError -> 0x0084 }
                com.pokerstars.mpbba.api.components.WebComponentsEnums$WebRamMode r1 = com.pokerstars.mpbba.api.components.WebComponentsEnums.WebRamMode.SELF_EXCLUDE_24_HOURS_SETTINGS     // Catch:{ NoSuchFieldError -> 0x0084 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0084 }
                r2 = 11
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0084 }
            L_0x0084:
                int[] r0 = $SwitchMap$com$pokerstars$mpbba$api$components$WebComponentsEnums$WebRamMode     // Catch:{ NoSuchFieldError -> 0x0090 }
                com.pokerstars.mpbba.api.components.WebComponentsEnums$WebRamMode r1 = com.pokerstars.mpbba.api.components.WebComponentsEnums.WebRamMode.VALIDATE_AVC     // Catch:{ NoSuchFieldError -> 0x0090 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0090 }
                r2 = 12
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0090 }
            L_0x0090:
                int[] r0 = $SwitchMap$com$pokerstars$mpbba$api$components$WebComponentsEnums$WebRamMode     // Catch:{ NoSuchFieldError -> 0x009c }
                com.pokerstars.mpbba.api.components.WebComponentsEnums$WebRamMode r1 = com.pokerstars.mpbba.api.components.WebComponentsEnums.WebRamMode.PHONE_SETTINGS     // Catch:{ NoSuchFieldError -> 0x009c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x009c }
                r2 = 13
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x009c }
            L_0x009c:
                int[] r0 = $SwitchMap$com$pokerstars$mpbba$api$components$WebComponentsEnums$WebRamMode     // Catch:{ NoSuchFieldError -> 0x00a8 }
                com.pokerstars.mpbba.api.components.WebComponentsEnums$WebRamMode r1 = com.pokerstars.mpbba.api.components.WebComponentsEnums.WebRamMode.ADDRESS_SETTINGS     // Catch:{ NoSuchFieldError -> 0x00a8 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00a8 }
                r2 = 14
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00a8 }
            L_0x00a8:
                int[] r0 = $SwitchMap$com$pokerstars$mpbba$api$components$WebComponentsEnums$WebRamMode     // Catch:{ NoSuchFieldError -> 0x00b4 }
                com.pokerstars.mpbba.api.components.WebComponentsEnums$WebRamMode r1 = com.pokerstars.mpbba.api.components.WebComponentsEnums.WebRamMode.EMAIL_SETTINGS     // Catch:{ NoSuchFieldError -> 0x00b4 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00b4 }
                r2 = 15
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00b4 }
            L_0x00b4:
                int[] r0 = $SwitchMap$com$pokerstars$mpbba$api$components$WebComponentsEnums$WebRamMode     // Catch:{ NoSuchFieldError -> 0x00c0 }
                com.pokerstars.mpbba.api.components.WebComponentsEnums$WebRamMode r1 = com.pokerstars.mpbba.api.components.WebComponentsEnums.WebRamMode.EXCHANGE_LOSS_LIMITS     // Catch:{ NoSuchFieldError -> 0x00c0 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00c0 }
                r2 = 16
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00c0 }
            L_0x00c0:
                int[] r0 = $SwitchMap$com$pokerstars$mpbba$api$components$WebComponentsEnums$WebRamMode     // Catch:{ NoSuchFieldError -> 0x00cc }
                com.pokerstars.mpbba.api.components.WebComponentsEnums$WebRamMode r1 = com.pokerstars.mpbba.api.components.WebComponentsEnums.WebRamMode.CONFIRM_ACCOUNT_DETAILS     // Catch:{ NoSuchFieldError -> 0x00cc }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00cc }
                r2 = 17
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00cc }
            L_0x00cc:
                int[] r0 = $SwitchMap$com$pokerstars$mpbba$api$components$WebComponentsEnums$WebRamMode     // Catch:{ NoSuchFieldError -> 0x00d8 }
                com.pokerstars.mpbba.api.components.WebComponentsEnums$WebRamMode r1 = com.pokerstars.mpbba.api.components.WebComponentsEnums.WebRamMode.VALUE_PROPOSITION     // Catch:{ NoSuchFieldError -> 0x00d8 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00d8 }
                r2 = 18
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00d8 }
            L_0x00d8:
                int[] r0 = $SwitchMap$com$pokerstars$mpbba$api$components$WebComponentsEnums$WebRamMode     // Catch:{ NoSuchFieldError -> 0x00e4 }
                com.pokerstars.mpbba.api.components.WebComponentsEnums$WebRamMode r1 = com.pokerstars.mpbba.api.components.WebComponentsEnums.WebRamMode.AML_VERIFIED     // Catch:{ NoSuchFieldError -> 0x00e4 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00e4 }
                r2 = 19
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00e4 }
            L_0x00e4:
                int[] r0 = $SwitchMap$com$pokerstars$mpbba$api$components$WebComponentsEnums$WebRamMode     // Catch:{ NoSuchFieldError -> 0x00f0 }
                com.pokerstars.mpbba.api.components.WebComponentsEnums$WebRamMode r1 = com.pokerstars.mpbba.api.components.WebComponentsEnums.WebRamMode.SIGN_UP     // Catch:{ NoSuchFieldError -> 0x00f0 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00f0 }
                r2 = 20
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00f0 }
            L_0x00f0:
                int[] r0 = $SwitchMap$com$pokerstars$mpbba$api$components$WebComponentsEnums$WebRamMode     // Catch:{ NoSuchFieldError -> 0x00fc }
                com.pokerstars.mpbba.api.components.WebComponentsEnums$WebRamMode r1 = com.pokerstars.mpbba.api.components.WebComponentsEnums.WebRamMode.FORGOT_PASSWORD     // Catch:{ NoSuchFieldError -> 0x00fc }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00fc }
                r2 = 21
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00fc }
            L_0x00fc:
                int[] r0 = $SwitchMap$com$pokerstars$mpbba$api$components$WebComponentsEnums$WebRamMode     // Catch:{ NoSuchFieldError -> 0x0108 }
                com.pokerstars.mpbba.api.components.WebComponentsEnums$WebRamMode r1 = com.pokerstars.mpbba.api.components.WebComponentsEnums.WebRamMode.BLOCK_SELF_EXCLUSION_LOGIN     // Catch:{ NoSuchFieldError -> 0x0108 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0108 }
                r2 = 22
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0108 }
            L_0x0108:
                int[] r0 = $SwitchMap$com$pokerstars$mpbba$api$components$WebComponentsEnums$WebRamMode     // Catch:{ NoSuchFieldError -> 0x0114 }
                com.pokerstars.mpbba.api.components.WebComponentsEnums$WebRamMode r1 = com.pokerstars.mpbba.api.components.WebComponentsEnums.WebRamMode.LOGIN_LIMIT     // Catch:{ NoSuchFieldError -> 0x0114 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0114 }
                r2 = 23
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0114 }
            L_0x0114:
                int[] r0 = $SwitchMap$com$pokerstars$mpbba$api$components$WebComponentsEnums$WebRamMode     // Catch:{ NoSuchFieldError -> 0x0120 }
                com.pokerstars.mpbba.api.components.WebComponentsEnums$WebRamMode r1 = com.pokerstars.mpbba.api.components.WebComponentsEnums.WebRamMode.CVL_NOTIFICATION     // Catch:{ NoSuchFieldError -> 0x0120 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0120 }
                r2 = 24
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0120 }
            L_0x0120:
                int[] r0 = $SwitchMap$com$pokerstars$mpbba$api$components$WebComponentsEnums$WebRamMode     // Catch:{ NoSuchFieldError -> 0x012c }
                com.pokerstars.mpbba.api.components.WebComponentsEnums$WebRamMode r1 = com.pokerstars.mpbba.api.components.WebComponentsEnums.WebRamMode.PENDING_FUNDS_SETTINGS     // Catch:{ NoSuchFieldError -> 0x012c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x012c }
                r2 = 25
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x012c }
            L_0x012c:
                int[] r0 = $SwitchMap$com$pokerstars$mpbba$api$components$WebComponentsEnums$WebRamMode     // Catch:{ NoSuchFieldError -> 0x0138 }
                com.pokerstars.mpbba.api.components.WebComponentsEnums$WebRamMode r1 = com.pokerstars.mpbba.api.components.WebComponentsEnums.WebRamMode.PASSWORD_SETTINGS     // Catch:{ NoSuchFieldError -> 0x0138 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0138 }
                r2 = 26
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0138 }
            L_0x0138:
                int[] r0 = $SwitchMap$com$pokerstars$mpbba$api$components$WebComponentsEnums$WebRamMode     // Catch:{ NoSuchFieldError -> 0x0144 }
                com.pokerstars.mpbba.api.components.WebComponentsEnums$WebRamMode r1 = com.pokerstars.mpbba.api.components.WebComponentsEnums.WebRamMode.STAR_PIN_SETTINGS     // Catch:{ NoSuchFieldError -> 0x0144 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0144 }
                r2 = 27
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0144 }
            L_0x0144:
                int[] r0 = $SwitchMap$com$pokerstars$mpbba$api$components$WebComponentsEnums$WebRamMode     // Catch:{ NoSuchFieldError -> 0x0150 }
                com.pokerstars.mpbba.api.components.WebComponentsEnums$WebRamMode r1 = com.pokerstars.mpbba.api.components.WebComponentsEnums.WebRamMode.COMPLETE_ACCOUNT_VERIFICATION     // Catch:{ NoSuchFieldError -> 0x0150 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0150 }
                r2 = 28
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0150 }
            L_0x0150:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.pokerstars.mpbba.impl.components.RamWebViewContainer.AnonymousClass1.<clinit>():void");
        }
    }

    protected RamWebViewContainer() {
    }

    public static RamWebViewContainer getRamWebViewContainer(WebComponentsEnums.WebRamMode webRamMode2) {
        return getRamWebViewContainer(webRamMode2, PYRWebClientDialogType.PYRW_Undefined.swigValue(), false, (String) null);
    }

    private void handleAvcResult(String str) {
        boolean z10;
        boolean equalsIgnoreCase = WebComponentsConstants.BBA_RESULT_ACCEPTED.equalsIgnoreCase(str);
        boolean equalsIgnoreCase2 = WebComponentsConstants.BBA_RESULT_FIRST_TIME.equalsIgnoreCase(str);
        boolean equalsIgnoreCase3 = WebComponentsConstants.BBA_RESULT_RESENT.equalsIgnoreCase(str);
        if (this.webRamMode == WebComponentsEnums.WebRamMode.AVC_REMINDER_ON_LOGOUT) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (equalsIgnoreCase || equalsIgnoreCase2 || equalsIgnoreCase3) {
            Bundle bundle = new Bundle();
            bundle.putBooleanArray(Notifications.PARAMS_KEY, new boolean[]{equalsIgnoreCase2, equalsIgnoreCase3, z10});
            closeWebScreen();
            notifyPresentationRequest(Notifications.PresentationActions.AVC_RESULT, bundle, false);
            if (!z10) {
                BaseWebViewContainer.requestUserInfo(true);
            }
        }
    }

    private void handleOpenIce(String str) {
        String str2;
        String[] splitPath = WebViewScreenUtils.splitPath(str);
        if (splitPath.length > 2) {
            str2 = splitPath[2];
        } else {
            str2 = null;
        }
        Bundle bundle = new Bundle();
        bundle.putString(Notifications.PARAMS_KEY, str2);
        closeWebScreen();
        notifyPresentationRequest(Notifications.PresentationActions.OPEN_ICE, bundle, false);
    }

    private void handleOpenVip(String str) {
        String str2;
        String[] splitPath = WebViewScreenUtils.splitPath(str);
        if (splitPath.length > 2) {
            str2 = splitPath[2];
        } else {
            str2 = null;
        }
        Bundle bundle = new Bundle();
        bundle.putString(Notifications.PARAMS_KEY, str2);
        notifyPresentationRequest(Notifications.PresentationActions.OPEN_VIP, bundle, true);
    }

    private boolean handleResult(@NonNull String str) {
        String str2;
        String[] splitPath = WebViewScreenUtils.splitPath(str);
        if (splitPath.length >= 3) {
            str2 = splitPath[2];
        } else {
            str2 = null;
        }
        if (str2 != null) {
            int i10 = AnonymousClass1.$SwitchMap$com$pokerstars$mpbba$api$components$WebComponentsEnums$WebRamMode[this.webRamMode.ordinal()];
            if (i10 != 1) {
                if (!(i10 == 2 || i10 == 4)) {
                    if (i10 == 8 || i10 == 9) {
                        handleAvcResult(str2);
                        return true;
                    }
                    switch (i10) {
                        case 25:
                            if (WebComponentsConstants.BBA_RESULT_EMAIL_NOT_VERIFIED.equalsIgnoreCase(str2)) {
                                closeWebScreen();
                                notifyPresentationRequest(Notifications.PresentationActions.EMAIL_NOT_VERIFIED, (Bundle) null, false);
                                return true;
                            } else if (WebComponentsConstants.BBA_RESULT_IGNORE.equalsIgnoreCase(str2) || WebComponentsConstants.BBA_RESULT_REJECTED.equalsIgnoreCase(str2)) {
                                closeWebScreen();
                                return true;
                            } else if (WebComponentsConstants.BBA_RESULT_ACCEPTED.equalsIgnoreCase(str2)) {
                                closeWebScreen();
                                notifyPresentationRequest(Notifications.PresentationActions.WEB_RMF, (Bundle) null, false);
                                return true;
                            }
                            break;
                        case 26:
                            break;
                        case 27:
                            Authentication.updatePin(str2);
                            closeWebScreen();
                            return true;
                    }
                }
                Authentication.updatePassword(str2);
                closeWebScreen();
                return true;
            } else if (WebComponentsConstants.BBA_RESULT_ACCEPTED.equalsIgnoreCase(str2)) {
                closeWebScreen();
                Authentication.relogin();
                return true;
            }
        }
        return false;
    }

    private void handleSignUp(String str) {
        String substring = str.substring(11);
        String[] split = substring.split("/");
        if (split.length == 2) {
            try {
                String decode = URLDecoder.decode(split[0], WebComponentsConstants.UTF_8);
                String decode2 = URLDecoder.decode(split[1], WebComponentsConstants.UTF_8);
                WebComponentVisualInterface webComponentVisualInterface = this.webComponentVisualInterface;
                if (webComponentVisualInterface != null) {
                    webComponentVisualInterface.onPerformLogin(decode, decode2);
                }
            } catch (UnsupportedEncodingException e10) {
                LogUtils.logExceptionWithMessage(true, "RamWebViewContainer.handleSignUp() failed parsing user & password from " + substring, e10);
            }
        }
    }

    private boolean isRequiredUpdateOnClose() {
        WebComponentsEnums.WebRamMode webRamMode2 = this.webRamMode;
        if (webRamMode2 == WebComponentsEnums.WebRamMode.GENERIC) {
            GenericDialogInfo genericDialogInfo = ScreenUtils.Companion.getGenericScreensInfo().get(Integer.valueOf(this.type));
            if (genericDialogInfo == null || !genericDialogInfo.getUpdateUserInfo()) {
                return false;
            }
            return true;
        } else if (webRamMode2 != WebComponentsEnums.WebRamMode.COMPLETE_ACCOUNT_VERIFICATION) {
            return true;
        } else {
            return false;
        }
    }

    private boolean needsAuth() {
        switch (AnonymousClass1.$SwitchMap$com$pokerstars$mpbba$api$components$WebComponentsEnums$WebRamMode[this.webRamMode.ordinal()]) {
            case 20:
            case 21:
            case 22:
                return false;
            default:
                return true;
        }
    }

    private void requestInstallId() {
        executeCommand(String.format(WebComponentsConstants.INSTALL_ID_COMMAND_FORMAT, new Object[]{Configuration.getInstallId()}));
    }

    /* access modifiers changed from: protected */
    public boolean closeOnBackPressed() {
        return true;
    }

    public boolean closeOnNonLoggedInResume() {
        return needsAuth();
    }

    /* access modifiers changed from: protected */
    public String composeAuthTokenCommand(String str) {
        return String.format(WebComponentsConstants.AUTH_COMMAND_FORMAT, new Object[]{str});
    }

    public PYRWebTokenType getTokenType() {
        if (needsAuth()) {
            return PYRWebTokenType.PYRT_RationalWebServices;
        }
        return null;
    }

    /* access modifiers changed from: protected */
    public String getWebTag() {
        String str;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("mp_ram_account?ramlink=");
        sb2.append(this.webRamMode.getRamLink());
        if (this.webRamMode == WebComponentsEnums.WebRamMode.GENERIC) {
            str = "&mode=" + this.type + "&menu=" + (this.isSettingsScreen ? 1 : 0);
        } else {
            str = "";
        }
        sb2.append(str);
        return sb2.toString();
    }

    /* access modifiers changed from: protected */
    public void handleContactSupportMessage(@NonNull String str) {
        String str2;
        String[] splitPath = WebViewScreenUtils.splitPath(str);
        if (splitPath.length > 2) {
            str2 = splitPath[2];
        } else {
            str2 = null;
        }
        notifyPresentationRequestWithParam(Notifications.PresentationActions.CONTACT_SUPPORT, str2, true);
    }

    public boolean loadInitialURLWithToken() {
        return needsAuth();
    }

    public void login(@NonNull String str) {
        super.login(str);
        int i10 = AnonymousClass1.$SwitchMap$com$pokerstars$mpbba$api$components$WebComponentsEnums$WebRamMode[this.webRamMode.ordinal()];
        if (i10 == 1) {
            executeCommand(String.format(WebComponentsConstants.EULA_OPTION_COMMAND_FORMAT, new Object[]{this.payload}));
        } else if (i10 == 2) {
            executeCommand(String.format(WebComponentsConstants.TMP_PASSWORD_COMMAND_FORMAT, new Object[]{Configuration.getPassword()}));
        } else if (i10 == 5) {
            executeCommand(String.format(WebComponentsConstants.DEPOSIT_THRESHOLD_COMMAND_FORMAT, new Object[]{this.payload}));
        } else if (i10 == 18) {
            executeCommand(String.format(WebComponentsConstants.VALUE_PROPOSITION_COMMAND_FORMAT, new Object[]{this.payload}));
        } else if (i10 == 28) {
            executeCommand(String.format(WebComponentsConstants.COMPLETE_ACCOUNT_VERIFICATION_COMMAND_FORMAT, new Object[]{this.payload}));
        } else if (i10 == 8 || i10 == 9) {
            executeCommand(String.format(WebComponentsConstants.AVC_REMINDER_COMMAND_FORMAT, new Object[]{Authentication.getAvcReminderInfo()}));
        }
    }

    public void onConnectTwitch(long j10) {
        if (this.webRamMode == WebComponentsEnums.WebRamMode.CONNECTED_ACCOUNTS) {
            reloadWebPage();
        }
    }

    public void onConnectTwitchError(@NonNull Error error) {
        if (this.webRamMode == WebComponentsEnums.WebRamMode.CONNECTED_ACCOUNTS) {
            onError(error);
        }
    }

    /* access modifiers changed from: protected */
    public void onUserInfoUpdated(long j10, UserInfo userInfo) {
        executeCommand(String.format(WebComponentsConstants.UPDATE_USER_INFO_COMMAND_FORMAT, new Object[]{userInfo.getUserFlagsJson()}));
    }

    /* access modifiers changed from: protected */
    public void processJavaScriptMessage(@NonNull String str, @NonNull String str2) {
        if (isValidJScriptMsgHandler(str2)) {
            if (WebComponentsConstants.BBA_LOADING_OFF.equalsIgnoreCase(str)) {
                switch (AnonymousClass1.$SwitchMap$com$pokerstars$mpbba$api$components$WebComponentsEnums$WebRamMode[this.webRamMode.ordinal()]) {
                    case 22:
                        executeCommand(String.format(WebComponentsConstants.BLOCK_SELF_EXCLUSION_LOGIN_COMMAND_FORMAT, new Object[]{this.payload}));
                        break;
                    case 23:
                        executeCommand(String.format(WebComponentsConstants.LOGIN_LIMIT_COMMAND_FORMAT, new Object[]{this.payload}));
                        break;
                    case 24:
                        executeCommand(String.format(WebComponentsConstants.CVL_NOTIFICATION_COMMAND_FORMAT, new Object[]{this.payload}));
                        break;
                }
                handleLoadingOff();
                return;
            } else if (WebComponentsConstants.BBA_LOGOUT.equalsIgnoreCase(str)) {
                WebComponentsEnums.WebRamMode webRamMode2 = WebComponentsEnums.WebRamMode.AVC_REMINDER_ON_LOGOUT;
                WebComponentsEnums.WebRamMode webRamMode3 = this.webRamMode;
                if (webRamMode2 == webRamMode3) {
                    Authentication.resumeLogout();
                    closeWebScreen();
                    return;
                } else if (WebComponentsEnums.WebRamMode.SELF_EXCLUDE_SETTINGS != webRamMode3 || !Configuration.hasLicenseConfigFeature(PYRLicenseConfigFeature.PYRLCF_ShowMsgOnSELogout)) {
                    Authentication.requestLogout(true);
                    return;
                } else {
                    Bundle bundle = new Bundle();
                    String translate = Translation.translate("TXTCLI_Self_Exclusion");
                    bundle.putSerializable(Notifications.PARAMS_KEY, new NotificationsBundleUtils.LogOutAndShowMessage(translate, Translation.translate("TXTCLI_YouXre_self_excludedX_This_mea_ELL") + StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX + Translation.translate("TXTCLI_YouXll_be_able_to_request_to_r_ELL")));
                    Notifications.notifyPresentationRequest(Notifications.PresentationActions.LOGOUT_AND_SHOW_MESSAGE, bundle, (Fragment) null);
                    return;
                }
            } else if (WebComponentsConstants.BBA_REQUEST_AUTH_TOKEN.equalsIgnoreCase(str)) {
                requestAuthToken(true);
                return;
            } else if (WebComponentsConstants.BBA_CLOSE.equalsIgnoreCase(str)) {
                WebComponentsEnums.WebRamMode webRamMode4 = WebComponentsEnums.WebRamMode.AVC_REMINDER_ON_LOGOUT;
                WebComponentsEnums.WebRamMode webRamMode5 = this.webRamMode;
                if (webRamMode4 == webRamMode5) {
                    Authentication.resumeLogout();
                } else if (WebComponentsEnums.WebRamMode.SMS_VALIDATION == webRamMode5) {
                    Authentication.relogin();
                } else if (needsAuth() && isRequiredUpdateOnClose()) {
                    BaseWebViewContainer.requestUserInfo(true);
                }
                closeWebScreen();
                return;
            } else {
                String safeToLowerCase = StringUtils.safeToLowerCase(str);
                if (safeToLowerCase.startsWith(WebComponentsConstants.BBA_RESULT) && handleResult(str)) {
                    return;
                }
                if (safeToLowerCase.startsWith(WebComponentsConstants.BBA_CONTACT_SUPPORT)) {
                    handleContactSupportMessage(str);
                    return;
                } else if (str.startsWith(WebComponentsConstants.BBA_SET_SIZE)) {
                    handleSetSize(WebViewScreenUtils.splitPath(str), 2);
                    return;
                } else if (WebComponentsConstants.BBA_REQUEST_INSTALL_ID.equalsIgnoreCase(str)) {
                    requestInstallId();
                    return;
                } else if (safeToLowerCase.startsWith(WebComponentsConstants.BBA_SIGNUP_PREFIX)) {
                    handleSignUp(str);
                    closeWebScreen();
                    return;
                } else if (safeToLowerCase.startsWith(WebComponentsConstants.BBA_OPEN_VIP)) {
                    handleOpenVip(str);
                    return;
                } else if (WebComponentsConstants.BBA_REQUEST_USER_INFO.equalsIgnoreCase(str)) {
                    BaseWebViewContainer.requestUserInfo(true);
                    return;
                } else if (WebComponentsConstants.BBA_OPEN_STARS_PIN.equalsIgnoreCase(str)) {
                    closeWebScreen();
                    notifyPresentationRequest(Notifications.PresentationActions.OPEN_STARS_PIN, (Bundle) null, false);
                    return;
                } else if (WebComponentsConstants.BBA_OPEN_ONE_TIME_PIN.equalsIgnoreCase(str)) {
                    closeWebScreen();
                    notifyPresentationRequest(Notifications.PresentationActions.OPEN_ONE_TIME_PIN, (Bundle) null, false);
                    return;
                } else if (WebComponentsConstants.BBA_REQUEST_CHEST_INFO.equalsIgnoreCase(str)) {
                    executeCommand(String.format(WebComponentsConstants.SET_CHEST_INFO_COMMAND_FORMAT, new Object[]{Authentication.getChestInfo()}));
                    return;
                } else if (WebComponentsConstants.BBA_OPEN_CHEST.equalsIgnoreCase(str)) {
                    closeWebScreen();
                    notifyPresentationRequest(Notifications.PresentationActions.OPEN_CHEST_WITH_ID, (Bundle) null, false);
                    return;
                } else if (WebComponentsConstants.BBA_OPEN_MULTI_PURPOSE_CHEST_LIST.equalsIgnoreCase(str)) {
                    closeWebScreen();
                    notifyPresentationRequest(Notifications.PresentationActions.OPEN_STARS_REWARDS_CHESTS_LIST, (Bundle) null, false);
                    return;
                } else if (safeToLowerCase.startsWith(WebComponentsConstants.BBA_OPEN_ICE)) {
                    handleOpenIce(str);
                    return;
                } else if (WebComponentsConstants.BBA_OPEN_STARS_REWARDS_INFO.equalsIgnoreCase(str)) {
                    closeWebScreen();
                    notifyPresentationRequest(Notifications.PresentationActions.STARS_REWARDS_INFO, (Bundle) null, false);
                    return;
                } else if (WebComponentsConstants.BBA_OPEN_ACCOUNT_MIGRATION.equalsIgnoreCase(str)) {
                    closeWebScreen();
                    notifyPresentationRequest(Notifications.PresentationActions.MIGRATION, (Bundle) null, false);
                    return;
                } else if (WebComponentsConstants.BBA_OPEN_SIGN_UP.equalsIgnoreCase(str)) {
                    closeWebScreen();
                    notifyPresentationRequest(Notifications.PresentationActions.SIGN_UP, (Bundle) null, false);
                    return;
                } else if (WebComponentsConstants.BBA_OPEN_TWITCH.equalsIgnoreCase(str)) {
                    notifyPresentationRequest(Notifications.PresentationActions.OPEN_TWITCH, (Bundle) null, true);
                    return;
                } else if (WebComponentsConstants.BBA_CASHIER_CASHOUT.equalsIgnoreCase(str)) {
                    notifyPresentationRequest(Notifications.PresentationActions.CASHIER_CASHOUT, new Bundle(), true);
                    return;
                } else if (WebComponentsConstants.BBA_BLOCK_LOGOUT.equalsIgnoreCase(str)) {
                    this.blockLogout = true;
                }
            }
        }
        super.processJavaScriptMessage(str, str2);
    }

    public boolean shouldClose() {
        switch (AnonymousClass1.$SwitchMap$com$pokerstars$mpbba$api$components$WebComponentsEnums$WebRamMode[this.webRamMode.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                Authentication.requestLogout(true);
                break;
            case 7:
                GenericDialogInfo genericDialogInfo = ScreenUtils.Companion.getGenericScreensInfo().get(Integer.valueOf(this.type));
                if (genericDialogInfo != null) {
                    if (!this.isSettingsScreen && !this.blockLogout && genericDialogInfo.getRebootOnCancel()) {
                        Authentication.requestLogout(true);
                        break;
                    } else if (genericDialogInfo.getSendCustomCloseMsg() && getState() == BaseWebViewContainer.State.LOADED) {
                        executeCommand(String.format(WebComponentsConstants.GENERIC_SCREEN_CLOSE_COMMAND, new Object[]{"{mode:" + this.type + ",menu:" + (this.isSettingsScreen ? 1 : 0) + StyleConstants.SpecialSymbols.PLACEHOLDER_END}));
                        return false;
                    }
                } else {
                    return true;
                }
                break;
            case 8:
                if (getState() == BaseWebViewContainer.State.LOADED) {
                    executeCommand(WebComponentsConstants.CLOSE_AVC);
                    return false;
                }
                break;
            case 9:
                Authentication.resumeLogout();
                break;
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
                BaseWebViewContainer.requestUserInfo(true);
                break;
            case 17:
                if (getState() == BaseWebViewContainer.State.LOADED) {
                    executeCommand(WebComponentsConstants.CANCEL_ACCOUNT_DETAILS_COMMAND);
                    return false;
                }
                break;
            case 18:
                if (getState() == BaseWebViewContainer.State.LOADED) {
                    executeCommand(WebComponentsConstants.VALUE_PROPOSITION_CLOSE_COMMAND);
                    return false;
                }
                break;
            case 19:
                if (getState() == BaseWebViewContainer.State.LOADED) {
                    executeCommand(WebComponentsConstants.ACCOUNT_VERIFIED_CLOSE_COMMAND);
                    return false;
                }
                break;
        }
        return true;
    }

    /* access modifiers changed from: protected */
    public boolean shouldSetStateToLoadedWhenPageLoadFinished() {
        return false;
    }

    public static RamWebViewContainer getRamWebViewContainer(WebComponentsEnums.WebRamMode webRamMode2, int i10, boolean z10, String str) {
        RamWebViewContainer ramWebViewContainer = new RamWebViewContainer();
        ramWebViewContainer.webRamMode = webRamMode2;
        ramWebViewContainer.type = i10;
        ramWebViewContainer.isSettingsScreen = z10;
        ramWebViewContainer.payload = str;
        return ramWebViewContainer;
    }
}
