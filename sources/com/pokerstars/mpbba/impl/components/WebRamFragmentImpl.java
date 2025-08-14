package com.pokerstars.mpbba.impl.components;

import android.os.Bundle;
import android.text.TextUtils;
import android.util.JsonReader;
import android.util.JsonToken;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.pokerstars.mpbba.api.NavigationBarDelegate;
import com.pokerstars.mpbba.api.TranslationHelper;
import com.pokerstars.mpbba.api.components.WebComponentsEnums;
import com.pokerstars.mpbba.api.utils.BundleCompat;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import com.pokerstars.mpbba.impl.utils.GenericDialogInfo;
import com.pokerstars.mpbba.impl.utils.LogUtils;
import com.pokerstars.mpbba.impl.utils.ScreenUtils;
import com.pokerstars.mpsrv.Configuration;
import com.pokerstars.mpsrv.PYRWebClientDialogType;
import com.pokerstars.mpsrv.Translation;
import com.pokerstars.mpsrv.impl.Log;
import java.io.IOException;
import java.io.StringReader;

public abstract class WebRamFragmentImpl extends BaseWebScreen {
    public static final String AUTH = "RamScreen_AUTH";
    public static final String DF_BITMAP = "RamScreen_DF_BITMAP";
    public static final String IS_SETTINGS_PRESENTATION_SCREEN = "RamScreen_IS_SETTINGS_PRESENTATION_SCREEN";
    public static final String MODE = "RamScreen_MODE";
    public static final String ON_CLOSE_ACTIONS = "RamScreen_onCloseActions";
    public static final String PATH = "RamScreen_PATH";
    public static final String PAYLOAD = "RamScreen_PAYLOAD";
    public static final int SCREEN_LOADED_DEFAULT_DELAYED_DISMISSAL = 2000;
    public static final String SCREEN_LOADED_DISMISSAL_DELAY = "RamScreen_screenLoadedDismissalDelay";
    public static final String SCREEN_LOADED_DISMISSAL_DELAYED = "RamScreen_screenLoadedDismissalDelayed";
    public static final String TITLE = "RamScreen_TITLE";
    public static final String TYPE = "RamScreen_TYPE";
    public static final String USE_SW = "RamScreen_USE_SW";
    private final NavigationBarDelegate navigationBarDelegate = new NavigationBarDelegate.BasicNavigationBarDelegate() {
        private String titleTag;

        private String buildTitleTag() {
            JsonReader jsonReader;
            if (AnonymousClass2.$SwitchMap$com$pokerstars$mpbba$api$components$WebComponentsEnums$WebRamMode[WebRamFragmentImpl.this.getMode().ordinal()] == 10) {
                String z02 = WebRamFragmentImpl.this.getPayload();
                try {
                    jsonReader = new JsonReader(new StringReader(z02));
                    jsonReader.beginObject();
                    while (jsonReader.hasNext()) {
                        if (!SessionDescription.ATTR_TYPE.equals(jsonReader.nextName()) || jsonReader.peek() != JsonToken.NUMBER) {
                            jsonReader.skipValue();
                        } else if (jsonReader.nextInt() == 2) {
                            jsonReader.close();
                            return "TXTCLI_Annual_Acknowledgement_Request";
                        }
                    }
                    jsonReader.endObject();
                    jsonReader.close();
                } catch (IOException unused) {
                    Log.log(Log.Level.FAIL, "BBA", "Failed to read json payload %s", z02);
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            return WebRamFragmentImpl.this.getMode().getTitleTranslationTag();
            throw th;
        }

        @Nullable
        public String getTitleText() {
            String A0 = WebRamFragmentImpl.this.getTitle();
            if (A0 != null) {
                return TranslationHelper.translate(A0, new String[0]);
            }
            if (this.titleTag == null) {
                this.titleTag = buildTitleTag();
            }
            return Translation.translate(this.titleTag);
        }
    };

    /* renamed from: com.pokerstars.mpbba.impl.components.WebRamFragmentImpl$2  reason: invalid class name */
    static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] $SwitchMap$com$pokerstars$mpbba$api$components$WebComponentsEnums$WebRamMode;

        /* JADX WARNING: Can't wrap try/catch for region: R(20:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|16|17|18|(3:19|20|22)) */
        /* JADX WARNING: Can't wrap try/catch for region: R(22:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|16|17|18|19|20|22) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x003e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x0049 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x0054 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:17:0x0060 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:19:0x006c */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                com.pokerstars.mpbba.api.components.WebComponentsEnums$WebRamMode[] r0 = com.pokerstars.mpbba.api.components.WebComponentsEnums.WebRamMode.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                $SwitchMap$com$pokerstars$mpbba$api$components$WebComponentsEnums$WebRamMode = r0
                com.pokerstars.mpbba.api.components.WebComponentsEnums$WebRamMode r1 = com.pokerstars.mpbba.api.components.WebComponentsEnums.WebRamMode.PHONE_SETTINGS     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = $SwitchMap$com$pokerstars$mpbba$api$components$WebComponentsEnums$WebRamMode     // Catch:{ NoSuchFieldError -> 0x001d }
                com.pokerstars.mpbba.api.components.WebComponentsEnums$WebRamMode r1 = com.pokerstars.mpbba.api.components.WebComponentsEnums.WebRamMode.ADDRESS_SETTINGS     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = $SwitchMap$com$pokerstars$mpbba$api$components$WebComponentsEnums$WebRamMode     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.pokerstars.mpbba.api.components.WebComponentsEnums$WebRamMode r1 = com.pokerstars.mpbba.api.components.WebComponentsEnums.WebRamMode.EMAIL_SETTINGS     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = $SwitchMap$com$pokerstars$mpbba$api$components$WebComponentsEnums$WebRamMode     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.pokerstars.mpbba.api.components.WebComponentsEnums$WebRamMode r1 = com.pokerstars.mpbba.api.components.WebComponentsEnums.WebRamMode.GENERIC     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = $SwitchMap$com$pokerstars$mpbba$api$components$WebComponentsEnums$WebRamMode     // Catch:{ NoSuchFieldError -> 0x003e }
                com.pokerstars.mpbba.api.components.WebComponentsEnums$WebRamMode r1 = com.pokerstars.mpbba.api.components.WebComponentsEnums.WebRamMode.GENERIC_SW     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = $SwitchMap$com$pokerstars$mpbba$api$components$WebComponentsEnums$WebRamMode     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.pokerstars.mpbba.api.components.WebComponentsEnums$WebRamMode r1 = com.pokerstars.mpbba.api.components.WebComponentsEnums.WebRamMode.OCCUPATION     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = $SwitchMap$com$pokerstars$mpbba$api$components$WebComponentsEnums$WebRamMode     // Catch:{ NoSuchFieldError -> 0x0054 }
                com.pokerstars.mpbba.api.components.WebComponentsEnums$WebRamMode r1 = com.pokerstars.mpbba.api.components.WebComponentsEnums.WebRamMode.ACTIVITY_SUMMARY_REPORT     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                int[] r0 = $SwitchMap$com$pokerstars$mpbba$api$components$WebComponentsEnums$WebRamMode     // Catch:{ NoSuchFieldError -> 0x0060 }
                com.pokerstars.mpbba.api.components.WebComponentsEnums$WebRamMode r1 = com.pokerstars.mpbba.api.components.WebComponentsEnums.WebRamMode.NET_DEPOSIT_LIMIT     // Catch:{ NoSuchFieldError -> 0x0060 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0060 }
                r2 = 8
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0060 }
            L_0x0060:
                int[] r0 = $SwitchMap$com$pokerstars$mpbba$api$components$WebComponentsEnums$WebRamMode     // Catch:{ NoSuchFieldError -> 0x006c }
                com.pokerstars.mpbba.api.components.WebComponentsEnums$WebRamMode r1 = com.pokerstars.mpbba.api.components.WebComponentsEnums.WebRamMode.BLOCK_SELF_EXCLUSION_LOGIN     // Catch:{ NoSuchFieldError -> 0x006c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x006c }
                r2 = 9
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x006c }
            L_0x006c:
                int[] r0 = $SwitchMap$com$pokerstars$mpbba$api$components$WebComponentsEnums$WebRamMode     // Catch:{ NoSuchFieldError -> 0x0078 }
                com.pokerstars.mpbba.api.components.WebComponentsEnums$WebRamMode r1 = com.pokerstars.mpbba.api.components.WebComponentsEnums.WebRamMode.DEPOSIT_THRESHOLD     // Catch:{ NoSuchFieldError -> 0x0078 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0078 }
                r2 = 10
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0078 }
            L_0x0078:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.pokerstars.mpbba.impl.components.WebRamFragmentImpl.AnonymousClass2.<clinit>():void");
        }
    }

    @NonNull
    private Bundle getArgumentsBundle() {
        Bundle arguments = getArguments();
        if (arguments == null) {
            return new Bundle();
        }
        return arguments;
    }

    private long getDFBitMap() {
        return getArguments().getLong(DF_BITMAP);
    }

    /* access modifiers changed from: private */
    @NonNull
    public WebComponentsEnums.WebRamMode getMode() {
        return (WebComponentsEnums.WebRamMode) BundleCompat.getSerializable(getArguments(), MODE, WebComponentsEnums.WebRamMode.class, WebComponentsEnums.WebRamMode.UNKNOWN);
    }

    @Nullable
    private String getPath() {
        return getArguments().getString(PATH);
    }

    /* access modifiers changed from: private */
    @Nullable
    public String getPayload() {
        return getArguments().getString(PAYLOAD);
    }

    /* access modifiers changed from: private */
    @Nullable
    public String getTitle() {
        if (!hasWebViewTitle()) {
            return getArguments().getString(TITLE);
        }
        BaseWebViewContainer baseWebViewContainer = this.webViewContainer;
        if (baseWebViewContainer != null) {
            return baseWebViewContainer.getWebViewTitle();
        }
        return null;
    }

    private int getType() {
        return getArguments().getInt(TYPE);
    }

    private boolean hasAuth() {
        return getArguments().getBoolean(AUTH, true);
    }

    private boolean isSettingPresentationScreen() {
        return getArguments().getBoolean(IS_SETTINGS_PRESENTATION_SCREEN);
    }

    private static int ordinalToShift(@NonNull WebComponentsEnums.RamOnCloseActions ramOnCloseActions) {
        int ordinal = ramOnCloseActions.ordinal();
        if (ordinal > 0) {
            return 1 << (ordinal - 1);
        }
        return 0;
    }

    private int screenLoadedDismissalDelay() {
        return getArguments().getInt(SCREEN_LOADED_DISMISSAL_DELAY, 2000);
    }

    private boolean screenLoadedDismissalDelayed() {
        return getArguments().getBoolean(SCREEN_LOADED_DISMISSAL_DELAYED, false);
    }

    public WebRamFragmentImpl addOnCloseOperation(@NonNull WebComponentsEnums.RamOnCloseActions ramOnCloseActions) {
        if (ramOnCloseActions != WebComponentsEnums.RamOnCloseActions.NONE) {
            Bundle argumentsBundle = getArgumentsBundle();
            addOnCloseOperation(argumentsBundle, ramOnCloseActions);
            setArguments(argumentsBundle);
        }
        return this;
    }

    public NavigationBarDelegate getNavigationBarDelegate() {
        return this.navigationBarDelegate;
    }

    @NonNull
    public String getScreenName() {
        String str;
        int i10 = AnonymousClass2.$SwitchMap$com$pokerstars$mpbba$api$components$WebComponentsEnums$WebRamMode[getMode().ordinal()];
        if (i10 == 4) {
            GenericDialogInfo genericDialogInfo = ScreenUtils.Companion.getGenericScreensInfo().get(Integer.valueOf(getType()));
            if (genericDialogInfo != null) {
                if (isSettingPresentationScreen()) {
                    str = genericDialogInfo.getScreenIdForSettings();
                } else {
                    str = genericDialogInfo.getScreenId();
                }
                if (!TextUtils.isEmpty(str)) {
                    return str;
                }
            }
        } else if (i10 == 5) {
            return getMode().getScreenName() + getPath();
        }
        return getMode().getScreenName();
    }

    public String getStyleName() {
        return StyleConstants.StyleNames.PLATFORM_SCREEN_BIG_DIALOG_STYLE;
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x0091, code lost:
        if (r1.equals("/embedded/modal/notifications/merged-occupation") == false) goto L_0x0068;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.pokerstars.mpbba.impl.components.BaseWebViewContainer getWebViewContainer() {
        /*
            r9 = this;
            com.pokerstars.mpbba.api.components.WebComponentsEnums$WebRamMode r0 = r9.getMode()
            com.pokerstars.mpsrv.PYRSwissURLType r1 = r0.getSwissURLType()
            com.pokerstars.mpsrv.PYRLicense r2 = com.pokerstars.mpsrv.Configuration.getSiteId()
            com.pokerstars.mpsrv.PYRLicense r3 = com.pokerstars.mpsrv.PYRLicense.PYRL_CH
            if (r2 != r3) goto L_0x0019
            com.pokerstars.mpsrv.PYRSwissURLType r2 = com.pokerstars.mpsrv.PYRSwissURLType.PYRSUT_None
            if (r1 == r2) goto L_0x0019
            com.pokerstars.mpbba.impl.components.SwissStarsWebContainer r0 = com.pokerstars.mpbba.impl.components.SwissStarsWebContainer.getSwissStarsWebContainer(r1)
            return r0
        L_0x0019:
            java.lang.String r1 = r0.getSwPath()
            int[] r2 = com.pokerstars.mpbba.impl.components.WebRamFragmentImpl.AnonymousClass2.$SwitchMap$com$pokerstars$mpbba$api$components$WebComponentsEnums$WebRamMode
            int r3 = r0.ordinal()
            r2 = r2[r3]
            r3 = 0
            r4 = 1
            switch(r2) {
                case 5: goto L_0x0044;
                case 6: goto L_0x0044;
                case 7: goto L_0x0044;
                case 8: goto L_0x0044;
                case 9: goto L_0x003d;
                default: goto L_0x002a;
            }
        L_0x002a:
            android.os.Bundle r2 = r9.getArguments()
            java.lang.String r5 = "RamScreen_USE_SW"
            boolean r2 = r2.getBoolean(r5)
            if (r2 == 0) goto L_0x0046
            boolean r2 = android.text.TextUtils.isEmpty(r1)
            if (r2 != 0) goto L_0x0046
            goto L_0x0044
        L_0x003d:
            com.pokerstars.mpsrv.PYRLicenseConfigFeature r2 = com.pokerstars.mpsrv.PYRLicenseConfigFeature.PYRLCF_ShowSWBlockLogin
            boolean r2 = com.pokerstars.mpsrv.Configuration.hasLicenseConfigFeature(r2)
            goto L_0x0047
        L_0x0044:
            r2 = 1
            goto L_0x0047
        L_0x0046:
            r2 = 0
        L_0x0047:
            if (r2 == 0) goto L_0x00cb
            java.lang.String r2 = r9.getPath()
            if (r2 != 0) goto L_0x0050
            goto L_0x0051
        L_0x0050:
            r1 = r2
        L_0x0051:
            boolean r2 = android.text.TextUtils.isEmpty(r1)
            if (r2 == 0) goto L_0x005d
            com.pokerstars.mpbba.impl.components.BaseWebViewContainer r0 = new com.pokerstars.mpbba.impl.components.BaseWebViewContainer
            r0.<init>()
            return r0
        L_0x005d:
            r1.hashCode()
            r2 = -1
            int r5 = r1.hashCode()
            switch(r5) {
                case -1968138259: goto L_0x008b;
                case -1639511520: goto L_0x0080;
                case -792429427: goto L_0x0075;
                case 1777507994: goto L_0x006a;
                default: goto L_0x0068;
            }
        L_0x0068:
            r3 = -1
            goto L_0x0094
        L_0x006a:
            java.lang.String r3 = "/embedded/modal/auth/login/eula"
            boolean r3 = r1.equals(r3)
            if (r3 != 0) goto L_0x0073
            goto L_0x0068
        L_0x0073:
            r3 = 3
            goto L_0x0094
        L_0x0075:
            java.lang.String r3 = "/embedded/modal/notifications/occupation-attestation"
            boolean r3 = r1.equals(r3)
            if (r3 != 0) goto L_0x007e
            goto L_0x0068
        L_0x007e:
            r3 = 2
            goto L_0x0094
        L_0x0080:
            java.lang.String r3 = "/embedded/modal/notifications/forced-occupation"
            boolean r3 = r1.equals(r3)
            if (r3 != 0) goto L_0x0089
            goto L_0x0068
        L_0x0089:
            r3 = 1
            goto L_0x0094
        L_0x008b:
            java.lang.String r4 = "/embedded/modal/notifications/merged-occupation"
            boolean r4 = r1.equals(r4)
            if (r4 != 0) goto L_0x0094
            goto L_0x0068
        L_0x0094:
            switch(r3) {
                case 0: goto L_0x00a7;
                case 1: goto L_0x00a7;
                case 2: goto L_0x00a7;
                case 3: goto L_0x0098;
                default: goto L_0x0097;
            }
        L_0x0097:
            goto L_0x00ac
        L_0x0098:
            com.pokerstars.mpbba.impl.components.StarsWebEulaContainer$Companion r0 = com.pokerstars.mpbba.impl.components.StarsWebEulaContainer.Companion
            boolean r2 = r9.screenLoadedDismissalDelayed()
            int r3 = r9.screenLoadedDismissalDelay()
            com.pokerstars.mpbba.impl.components.StarsWebEulaContainer r0 = r0.getStarsWebEulaContainer(r1, r2, r3)
            return r0
        L_0x00a7:
            com.pokerstars.mpbba.api.components.WebComponentsEnums$RamOnCloseActions r2 = com.pokerstars.mpbba.api.components.WebComponentsEnums.RamOnCloseActions.UPDATE_USER_INFO
            r9.addOnCloseOperation(r2)
        L_0x00ac:
            long r2 = r9.getDFBitMap()
            java.lang.String r4 = r9.getPayload()
            boolean r5 = r9.hasAuth()
            boolean r6 = r9.screenLoadedDismissalDelayed()
            int r7 = r9.screenLoadedDismissalDelay()
            com.pokerstars.mpbba.api.components.WebComponentsEnums$RamOnCloseActions r8 = com.pokerstars.mpbba.api.components.WebComponentsEnums.RamOnCloseActions.RESUME_LOGOUT
            boolean r8 = r9.hasRamOnCloseAction(r8)
            com.pokerstars.mpbba.impl.components.StarsWebAccountManagementContainer r0 = com.pokerstars.mpbba.impl.components.StarsWebAccountManagementContainer.getAccountManagementContainer(r0, r1, r2, r4, r5, r6, r7, r8)
            return r0
        L_0x00cb:
            com.pokerstars.mpbba.api.PlatformApplication r1 = com.pokerstars.mpbba.api.PlatformApplication.getInstance()
            java.lang.String r2 = r9.getScreenName()
            r1.reportRamWebViewContainerCreated(r2)
            int r1 = r9.getType()
            boolean r2 = r9.isSettingPresentationScreen()
            java.lang.String r3 = r9.getPayload()
            com.pokerstars.mpbba.impl.components.RamWebViewContainer r0 = com.pokerstars.mpbba.impl.components.RamWebViewContainer.getRamWebViewContainer(r0, r1, r2, r3)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pokerstars.mpbba.impl.components.WebRamFragmentImpl.getWebViewContainer():com.pokerstars.mpbba.impl.components.BaseWebViewContainer");
    }

    public boolean hasRamOnCloseAction(@NonNull WebComponentsEnums.RamOnCloseActions ramOnCloseActions) {
        if ((ordinalToShift(ramOnCloseActions) & getArgumentsBundle().getInt(ON_CLOSE_ACTIONS, 0)) != 0) {
            return true;
        }
        return false;
    }

    /* access modifiers changed from: protected */
    public boolean hasWebViewTitle() {
        int i10 = AnonymousClass2.$SwitchMap$com$pokerstars$mpbba$api$components$WebComponentsEnums$WebRamMode[getMode().ordinal()];
        return i10 == 4 || i10 == 5;
    }

    /* access modifiers changed from: protected */
    public void init(@NonNull Bundle bundle, @NonNull WebComponentsEnums.WebRamMode webRamMode, @Nullable String str) {
        setArguments(bundle);
    }

    public void initImpl(@NonNull WebComponentsEnums.WebRamMode webRamMode) {
        initImpl(webRamMode, (String) null);
    }

    public void onWebViewTitleUpdated() {
        if (hasWebViewTitle()) {
            updateNavigationElements();
        }
    }

    /* access modifiers changed from: protected */
    public void setUseStarsWebVersionImpl() {
        Bundle argumentsBundle = getArgumentsBundle();
        argumentsBundle.putBoolean(USE_SW, true);
        setArguments(argumentsBundle);
    }

    public void initImpl(@NonNull WebComponentsEnums.WebRamMode webRamMode, @Nullable String str) {
        initImpl(webRamMode, str, (String) null, PYRWebClientDialogType.PYRW_Undefined.swigValue(), false);
    }

    public void initImpl(int i10, boolean z10) {
        initImpl(WebComponentsEnums.WebRamMode.GENERIC, (String) null, (String) null, i10, z10);
    }

    public void initImpl(@NonNull WebComponentsEnums.WebRamMode webRamMode, @Nullable String str, @Nullable String str2) {
        initImpl(webRamMode, str, str2, PYRWebClientDialogType.PYRW_Undefined.swigValue(), false);
    }

    public static void addOnCloseOperation(@NonNull Bundle bundle, @NonNull WebComponentsEnums.RamOnCloseActions ramOnCloseActions) {
        bundle.putInt(ON_CLOSE_ACTIONS, ordinalToShift(ramOnCloseActions) | bundle.getInt(ON_CLOSE_ACTIONS, 0));
    }

    public void initImpl(@NonNull WebComponentsEnums.WebRamMode webRamMode, @Nullable String str, @Nullable String str2, int i10, boolean z10) {
        Bundle argumentsBundle = getArgumentsBundle();
        argumentsBundle.putSerializable(MODE, webRamMode);
        argumentsBundle.putString(PAYLOAD, str);
        argumentsBundle.putString(TITLE, str2);
        argumentsBundle.putInt(TYPE, i10);
        argumentsBundle.putBoolean(IS_SETTINGS_PRESENTATION_SCREEN, z10);
        initImpl(argumentsBundle);
    }

    public boolean initImpl(@NonNull Bundle bundle) {
        int i10;
        WebComponentsEnums.WebRamMode webRamMode = (WebComponentsEnums.WebRamMode) BundleCompat.getSerializable(bundle, MODE, WebComponentsEnums.WebRamMode.class);
        if (webRamMode == null) {
            LogUtils.logException(true, new Throwable("Cannot init WebRamFragmentImpl without ram mode"));
            return false;
        }
        if (Configuration.withMitId() && ((i10 = AnonymousClass2.$SwitchMap$com$pokerstars$mpbba$api$components$WebComponentsEnums$WebRamMode[webRamMode.ordinal()]) == 1 || i10 == 2 || i10 == 3)) {
            bundle.putBoolean(USE_SW, true);
            addOnCloseOperation(bundle, WebComponentsEnums.RamOnCloseActions.UPDATE_USER_INFO);
        }
        init(bundle, webRamMode, bundle.getString(TITLE));
        return true;
    }
}
