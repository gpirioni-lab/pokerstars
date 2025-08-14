package com.pokerstars.mf;

import android.os.Build;
import com.google.gson.JsonObject;
import com.pokerstars.mf.MfLobbyService;
import com.pokerstars.mpsrv.PYRLicense;
import com.pokerstars.mpsrv.mpsrvConstants;
import java.util.Iterator;
import java.util.Locale;
import java.util.Random;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import tf.q;
import we.p1;

public enum k1 {
    WEB_VIEW_VERIFICATION("withWebViewVerification", true, (String) null, false, 12, (boolean) null),
    GDPR("gdprV2", false, (String) null, false, 14, (boolean) null),
    SILENT_LOGIN("silo", false, (String) null, false, 14, (boolean) null),
    NPS("nps-widget", false, (String) null, false, 14, (boolean) null),
    CONTROL_CENTER("with_games_control_center", false, (String) null, false, 14, (boolean) null),
    SETTINGS_BETTING_BUTTONS("withSettingsBettingButtons", false, (String) null, false, 14, (boolean) null),
    RACES_COMPLETED_SUBSCRIPTIONS("withRacesCompletedSubscriptions", false, (String) null, false, 14, (boolean) null),
    ACCOUNT_CREATION_PLAY_MONEY_NOTIFICATION("withAccountCreationPlayMoneyNotification", false, (String) null, false, 14, (boolean) null),
    HAPTIC_FEEDBACK("withHapticFeedback", false, (String) null, false, 14, (boolean) null),
    UK_RACES_BANNER("withRacesPromoBanner.withUKRacesBanner", false, (String) null, false, 14, (boolean) null),
    ACMS_AUTO_REFRESH("acms.auto_refresh", false, (String) null, false, 14, (boolean) null),
    ADD_OOAC_QUERY_PARAM("with-add-ooac-query-param", true, (String) null, false, 12, (boolean) null),
    NATIVE_CHANGE_PASSWORD("native_pam_screens.change_password", false, (String) null, false, 14, (boolean) null),
    NEW_LAYOUT("withNewLayout", false, (String) null, false, 14, (boolean) null),
    IDP_CLIENT_LOGIN_FLOW((String) null, false, v.f31302l, false, 11, (boolean) null),
    WHATS_NEW("whatsnew", false, (String) null, false, 14, (boolean) null),
    GEO_SERVER_SPORTS_BRIDGE("geo_server_sports_bridge", true, (String) null, false, 12, (boolean) null),
    SAFER_GAMBLING_SIGNUP_MESSAGE("withSaferGamblingSignupMessage", false, (String) null, false, 14, (boolean) null),
    VIP("with-vip", false, (String) null, false, 14, (boolean) null),
    ONE_TRUST("one-trust", false, (String) null, false, 14, (boolean) null),
    KEEP_COOKIES("keep-cookies", false, (String) null, false, 14, (boolean) null),
    OK_HTTP_COOKIE_HANDLER("withOkHttpCookieHandler", false, (String) null, false, 14, (boolean) null),
    COUNTRY_CODE_VALIDATION("countryCodeValidation", true, (String) null, false, 12, (boolean) null),
    ALPEN("alpen", false, (String) null, false, 14, (boolean) null),
    SW_CASHIER("swc-cashier", false, (String) null, false, 14, (boolean) null),
    SW_DEPOSIT("swc-deposit", false, (String) null, false, 14, (boolean) null),
    SW_WITHDRAWAL("swc-withdrawal", false, (String) null, false, 14, (boolean) null),
    SW_TRANSACTION_HISTORY("swc-transaction-history", false, (String) null, false, 14, (boolean) null),
    SW_MANAGE_CURRENCY("swc-manage-currencies", false, (String) null, false, 14, (boolean) null),
    CHALLENGES_ON_TABLE("with_challenges_on_table", false, (String) null, false, 14, (boolean) null),
    VIDEO_CACHE("video_cache", true, (String) null, false, 4, (boolean) null),
    OPEN_GAME_AFTER_LOGIN("open_game_after_login", true, (String) null, false, 4, (boolean) null),
    CHECK_ITEM_ON_OPEN("check_item_on_open", true, (String) null, false, 4, (boolean) null),
    SIGNUP_MIGRATION("migration-signup", false, (String) null, false, 14, (boolean) null),
    UNICLIENT_USNJ_CASINO_FIX("uniclient-usnj-casino-fix", true, (String) null, false, 4, (boolean) null),
    RESPONSIBLE_GAMING_MESSAGE("responsible_gaming_message_widget", false, (String) null, false, 14, (boolean) null),
    BETSTARS_C2L_HACK("bsc2lhack", false, (String) null, false, 14, (boolean) null),
    POKER_PORTRAIT_SUPPORT("with-poker-portrait", true, (String) null, false, 12, (boolean) null),
    DEAL2_PORTRAIT_SUPPORT("with-deal2-portrait", true, (String) null, false, 12, (boolean) null),
    UNI_CLIENT_IP_LICENSE_SWITCH("withUniClientIpLicenseSwitch", true, (String) null, false, 12, (boolean) null),
    OVERLAY_LOTTIE_ANIMATION("withOverlayLottieAnimation", true, (String) null, false, 12, (boolean) null),
    VIEW_PREDICTIVE_ITEM_ANIMATION("withViewPredictiveItemAnimation", true, (String) null, false, 12, (boolean) null),
    AMERICAN_ODDS("withAmericanOdds", true, (String) null, false, 12, (boolean) null),
    WEB_HOME_GAMES("webHomeGamesLobby", false, (String) null, false, 14, (boolean) null),
    PIN_EFFECTS("pin-effects", true, (String) null, false, 12, (boolean) null),
    CAON_APP_AVAILABLE("caon_app_available", false, (String) null, false, 14, (boolean) null),
    CASINO_BONUS_GAME("casino-bonus-games", true, (String) null, false, 12, (boolean) null),
    SOTD_V2("withSOTDv2", false, (String) null, false, 14, (boolean) null),
    POKER_GAME_INFO("withPokerGameInfo", false, (String) null, false, 14, (boolean) null),
    DEEP_INFO("deep_touch_info", false, (String) null, false, 14, (boolean) null),
    RATE_MY_APP("rate_my_app", true, (String) null, false, 12, (boolean) null),
    BACK2LOBBY("back2lobby", false, (String) null, false, 14, (boolean) null),
    POKER_RE_REGISTER("poker_re_register", false, (String) null, false, 14, (boolean) null),
    HOME_GAMES_VISIBLE("homeGames", true, (String) null, false, 12, (boolean) null),
    CASINO_TAGS_ALL_CAPS("withCasinoTagsAllCaps", false, (String) null, false, 14, (boolean) null),
    IMGS_CASINO_SUPPORT("withImgsCasinoSupport", false, (String) null, false, 14, (boolean) null),
    RESPONSIVE_TABLET_ORIENTATION("responsive_tablet_orientation", false, (String) null, false, 14, (boolean) null),
    COUNTRY_FILTERING("countries", false, (String) null, false, 14, (boolean) null),
    LOBBY_HORIZONTAL_ANIMATIONS("lobbyHorizontalAnimations", false, (String) null, false, 14, (boolean) null),
    PERSONALIZED_LOBBY_MSG("personalizedLobbyMsg", l1.h(), (String) null, false, 12, (boolean) null),
    SINGLE_REEL_GAMES("singleReelGames", false, (String) null, false, 14, (boolean) null),
    SIDE_GAMES("withSideGames", false, (String) null, false, 14, (boolean) null),
    SPORTS_SECOND_TAP("withSportsSecondTap", false, (String) null, false, 14, (boolean) null),
    THE_HUB("withHub", false, (String) null, false, 14, (boolean) null),
    THE_DEAL_MINI_GAME("theDealMiniGame", true, (String) null, false, 12, (boolean) null),
    MINI_GAMES_SCREEN_ROTATION("minigames-screen-rotation", true, (String) null, false, 12, (boolean) null),
    DYNAMIC_POKER_CATEGORY_NAMES("dynamicpokercategorynames", false, (String) null, false, 14, (boolean) null),
    TRUST_ICON("trusticonV2", false, (String) null, false, 14, (boolean) null),
    MPC("mpc", false, (String) null, false, 14, (boolean) null),
    BIOMETRIC_LOGIN("biometric_login", false, (String) null, false, 14, (boolean) null),
    GAME_LOADED((String) null, false, g0.f31273l, false, 11, (boolean) null),
    GAME_LOADED_FALLBACK((String) null, false, p0.f31291l, false, 11, (boolean) null),
    PKR_SHOWDOWN_HEALTH_COUNTERS((String) null, false, q0.f31293l, false, 11, (boolean) null),
    GAME_LOADER_OVERLAY("withGameLoaderOverlay", true, (String) null, false, 12, (boolean) null),
    ICN_ANIMATED("icnanimated", false, (String) null, false, 14, (boolean) null),
    CAN_CREATE_ACCOUNT((String) null, false, r0.f31295l, false, 11, (boolean) null),
    SHOW_PLAY_MONEY_GAMES("showPlayMoneyGames", false, (String) null, false, 14, (boolean) null),
    PLP("plpv2", false, (String) null, false, 14, (boolean) null),
    LIVE_PERSON("withLivePerson", false, (String) null, false, 14, (boolean) null),
    RESET_TO_LOBBY_ON_LOGOUT("resetToLobbyOnLogout", true, (String) null, false, 4, (boolean) null),
    PENDING_COMMAND_TIMER("pending-command-timer", true, (String) null, false, 12, (boolean) null),
    TABLE_SPORTS_BUTTON("table_sports_visible", false, (String) null, false, 14, (boolean) null),
    TOURNEY_PUSH("tourney-push", true, (String) null, false, 12, (boolean) null),
    TRACKER_ENABLED("snowplow", false, (String) null, false, 14, (boolean) null),
    NG_PROXY("withNGProxy", false, (String) null, false, 14, (boolean) null),
    HIDDEN_STATUS_BAR_PMC("withHiddenStatusBarPMC", false, (String) null, false, 14, (boolean) null),
    AUTO_LOGOUT_REPORTING("withAutoLogoutReporting", false, (String) null, false, 14, (boolean) null),
    NEW_CASINO_ERROR_HANDLING("withNewCasinoErrorHandling", false, (String) null, false, 14, (boolean) null),
    LOAD_LOBBIES_WHEN_PRESENTED("withLoadLobbiesWhenPresented", false, (String) null, false, 14, (boolean) null),
    GOOGLE_TAG_MANAGER("gtm", false, (String) null, false, 14, (boolean) null),
    BLACKLIST_CHECK("withBlacklistCheck", false, (String) null, false, 14, (boolean) null),
    POKER_IN_PLAY_LEADERBOARD_VISIBLE("tournament-in-play-leaderboard-visibility", false, (String) null, false, 14, (boolean) null),
    POKER_IN_PLAY_PRIZES_VISIBLE("tournament-in-play-prizes-visibility", false, (String) null, false, 14, (boolean) null),
    MIGRATE_TO_POKER("migrate-to-poker", false, (String) null, false, 14, (boolean) null),
    ACCOUNT_CREATED_POP_UP("account_created_popup", false, s0.f31297l, false, 10, (boolean) null),
    SUMSUB("withSumSub", false, t0.f31299l, false, 10, (boolean) null),
    TABLE_SMOOTH_SCROLL("table_smooth_scroll", false, u0.f31301l, false, 10, (boolean) null),
    DEVICE_IN_LOTTIE_SOFTWARE_RENDERING_LIST("lottie_software_rendering_device_list", false, a.f31260l, false, 10, (boolean) null),
    DEVICE_IN_ONE_TRUST_DIALOG_SIZE_FIX_LIST("one_trust_dialog_size_fix_devices_list", false, b.f31262l, false, 10, (boolean) null),
    NATIVE_CHANGE_ADDRESS("native_pam_screens.change_address", false, c.f31264l, false, 10, (boolean) null),
    IDP("IDP", false, (String) null, false, 14, (boolean) null),
    ANDROID_IDP_CLIENT((String) null, false, d.f31266l, false, 11, (boolean) null),
    PYR_69010((String) null, false, e.f31268l, false, 11, (boolean) null),
    DYNAMIC_TAB_BAR("withDynamicTabbar", false, f.f31270l, false, 10, (boolean) null),
    US_DYNAMIC_TAB_BAR((String) null, false, g.f31272l, false, 11, (boolean) null),
    BDUA(mpsrvConstants.PYRErrorContextBdua, false, h.f31274l, false, 10, (boolean) null),
    LEGAL_FOOTER_WITH_SERVER_TIME((String) null, false, i.f31276l, false, 11, (boolean) null),
    CAN_PLAY_MOVIE((String) null, false, j.f31278l, false, 11, (boolean) null),
    LOBBY_BAR("lobbyBar", false, l.f31282l, false, 10, (boolean) null),
    PROMOTION_AND_REWARDS_COACH_MARK((String) null, false, m.f31284l, false, 11, (boolean) null),
    PROMOTION_AND_REWARDS((String) null, false, n.f31286l, false, 11, (boolean) null),
    AVATAR_PICKER((String) null, false, o.f31288l, false, 11, (boolean) null),
    BACK_TO_LOBBY((String) null, false, p.f31290l, false, 11, (boolean) null),
    LEGAL_AGE_REQUIREMENT("legalAgeFiltering", false, q.f31292l, false, 10, (boolean) null),
    SESSION_TIMER("session_timer", false, r.f31294l, false, 10, (boolean) null),
    UNI_CLIENT((String) null, false, s.f31296l, false, 11, (boolean) null),
    CAON_UNI_CLIENT((String) null, false, t.f31298l, false, 11, (boolean) null),
    IAP("in_app_purchases", false, u.f31300l, false, 10, (boolean) null),
    PLAY_MONEY_GAMES("pff", false, w.f31304l, false, 10, (boolean) null),
    POWER_PATH("withPowerPath", false, x.f31305l, false, 10, (boolean) null),
    CASINO_RACES("casino_races", false, y.f31306l, false, 10, (boolean) null),
    LIVE_CASINO_EVENTS("live_casino_tile_design", false, z.f31307l, false, 10, (boolean) null),
    CANADA_FIX((String) null, false, a0.f31261l, false, 11, (boolean) null),
    CANADA_LOCATION_RULE((String) null, false, b0.f31263l, false, 11, (boolean) null),
    CANADA_MT_RULE((String) null, false, c0.f31265l, false, 11, (boolean) null),
    PLP_PROMO((String) null, false, d0.f31267l, false, 11, (boolean) null),
    POKER_MOVIE_TILES((String) null, false, e0.f31269l, false, 11, (boolean) null),
    FREE_SPINS_PROMPT((String) null, false, f0.f31271l, false, 11, (boolean) null),
    FREE_SPINS_CLOSE_HANDLER((String) null, false, h0.f31275l, false, 11, (boolean) null),
    FREE_SPINS_DIRECT((String) null, false, i0.f31277l, false, 11, (boolean) null),
    CASINO_DISABLED((String) null, false, j0.f31279l, false, 11, (boolean) null),
    KICK_OFF_INFO_BUTTON("kickoff", false, k0.f31281l, false, 10, (boolean) null),
    TABLE_SWIPE("ng-pkr-table-swipe", false, l0.f31283l, false, 10, (boolean) null),
    SELF_HOSTED_2_PLAY_STORE((String) null, false, m0.f31285l, false, 11, (boolean) null),
    EXTERNAL_ACTIVITY_HANDLING("withExternalActivityHandling", false, n0.f31287l, false, 10, (boolean) null),
    WINNINGS_NOTIFICATION("withWinningsNotification", false, (String) null, false, 14, (boolean) null),
    GRAPH_QL_API("graphQL", false, (String) null, false, 14, (boolean) null),
    GEO_LOCATION_CHECK((String) null, false, o0.f31289l, false, 11, (boolean) null),
    OT_PERFORMANCE_CONSENT("performance_consent", false, (String) null, false, 14, (boolean) null),
    BRAND_MIGRATION_ENABLED("brandMigrationEnabled", false, (String) null, false, 14, (boolean) null),
    BRAND_MIGRATION_MAINTENANCE_ENABLED("brandMigrationMaintenanceEnabled", false, (String) null, false, 14, (boolean) null),
    POKER_LOBBY_RAPID_GAMES("pokerLobbyHasRapidGames", false, (String) null, false, 14, (boolean) null),
    FORCED_SHOW_RM_BALANCE("forcedShowRMBalance", false, (String) null, false, 14, (boolean) null),
    WS_SUBSCRIPTION_ENABLED("graphQL.wsSubscriptionEnabled", false, (String) null, false, 14, (boolean) null);
    
    @NotNull
    private final Function0<Boolean> condition;
    private final boolean defaultValue;
    @NotNull
    private final String featureKey;
    private Boolean isDeviceInLottieSoftwareRenderingList;
    private final boolean notifyForMissingKey;

    static final class a extends kotlin.jvm.internal.t implements Function0<Boolean> {

        /* renamed from: l  reason: collision with root package name */
        public static final a f31260l = null;

        static {
            f31260l = new a();
        }

        a() {
            super(0);
        }

        public final Boolean invoke() {
            return Boolean.valueOf(k1.DEVICE_IN_LOTTIE_SOFTWARE_RENDERING_LIST.isDeviceInLottieSoftwareRenderingListCheck());
        }
    }

    static final class a0 extends kotlin.jvm.internal.t implements Function0<Boolean> {

        /* renamed from: l  reason: collision with root package name */
        public static final a0 f31261l = null;

        static {
            f31261l = new a0();
        }

        a0() {
            super(0);
        }

        public final Boolean invoke() {
            return Boolean.valueOf(k1.CANADA_FIX.withCanadaFix());
        }
    }

    static final class b extends kotlin.jvm.internal.t implements Function0<Boolean> {

        /* renamed from: l  reason: collision with root package name */
        public static final b f31262l = null;

        static {
            f31262l = new b();
        }

        b() {
            super(0);
        }

        public final Boolean invoke() {
            return Boolean.valueOf(k1.DEVICE_IN_ONE_TRUST_DIALOG_SIZE_FIX_LIST.isDeviceInOneTrustDialogSizeFixList());
        }
    }

    static final class b0 extends kotlin.jvm.internal.t implements Function0<Boolean> {

        /* renamed from: l  reason: collision with root package name */
        public static final b0 f31263l = null;

        static {
            f31263l = new b0();
        }

        b0() {
            super(0);
        }

        public final Boolean invoke() {
            return Boolean.valueOf(k1.CANADA_LOCATION_RULE.withCanadaLocationRule());
        }
    }

    static final class c extends kotlin.jvm.internal.t implements Function0<Boolean> {

        /* renamed from: l  reason: collision with root package name */
        public static final c f31264l = null;

        static {
            f31264l = new c();
        }

        c() {
            super(0);
        }

        public final Boolean invoke() {
            return Boolean.valueOf(k1.NATIVE_CHANGE_ADDRESS.withNativeChangeAddress());
        }
    }

    static final class c0 extends kotlin.jvm.internal.t implements Function0<Boolean> {

        /* renamed from: l  reason: collision with root package name */
        public static final c0 f31265l = null;

        static {
            f31265l = new c0();
        }

        c0() {
            super(0);
        }

        public final Boolean invoke() {
            return Boolean.valueOf(k1.CANADA_MT_RULE.withCanadaMTRule());
        }
    }

    static final class d extends kotlin.jvm.internal.t implements Function0<Boolean> {

        /* renamed from: l  reason: collision with root package name */
        public static final d f31266l = null;

        static {
            f31266l = new d();
        }

        d() {
            super(0);
        }

        public final Boolean invoke() {
            return Boolean.valueOf(k1.ANDROID_IDP_CLIENT.withAndroidIDPClient());
        }
    }

    static final class d0 extends kotlin.jvm.internal.t implements Function0<Boolean> {

        /* renamed from: l  reason: collision with root package name */
        public static final d0 f31267l = null;

        static {
            f31267l = new d0();
        }

        d0() {
            super(0);
        }

        public final Boolean invoke() {
            return Boolean.valueOf(k1.PLP_PROMO.withPLPPromo());
        }
    }

    static final class e extends kotlin.jvm.internal.t implements Function0<Boolean> {

        /* renamed from: l  reason: collision with root package name */
        public static final e f31268l = null;

        static {
            f31268l = new e();
        }

        e() {
            super(0);
        }

        public final Boolean invoke() {
            return Boolean.valueOf(k1.PYR_69010.withPYR69010());
        }
    }

    static final class e0 extends kotlin.jvm.internal.t implements Function0<Boolean> {

        /* renamed from: l  reason: collision with root package name */
        public static final e0 f31269l = null;

        static {
            f31269l = new e0();
        }

        e0() {
            super(0);
        }

        public final Boolean invoke() {
            return Boolean.valueOf(k1.POKER_MOVIE_TILES.withPokerMovieTiles());
        }
    }

    static final class f extends kotlin.jvm.internal.t implements Function0<Boolean> {

        /* renamed from: l  reason: collision with root package name */
        public static final f f31270l = null;

        static {
            f31270l = new f();
        }

        f() {
            super(0);
        }

        public final Boolean invoke() {
            return Boolean.valueOf(k1.DYNAMIC_TAB_BAR.withDynamicTabBar());
        }
    }

    static final class f0 extends kotlin.jvm.internal.t implements Function0<Boolean> {

        /* renamed from: l  reason: collision with root package name */
        public static final f0 f31271l = null;

        static {
            f31271l = new f0();
        }

        f0() {
            super(0);
        }

        public final Boolean invoke() {
            return Boolean.valueOf(k1.FREE_SPINS_PROMPT.withFreeSpinsPrompt());
        }
    }

    static final class g extends kotlin.jvm.internal.t implements Function0<Boolean> {

        /* renamed from: l  reason: collision with root package name */
        public static final g f31272l = null;

        static {
            f31272l = new g();
        }

        g() {
            super(0);
        }

        public final Boolean invoke() {
            return Boolean.valueOf(k1.US_DYNAMIC_TAB_BAR.withUSDynamicTabBar());
        }
    }

    static final class g0 extends kotlin.jvm.internal.t implements Function0<Boolean> {

        /* renamed from: l  reason: collision with root package name */
        public static final g0 f31273l = null;

        static {
            f31273l = new g0();
        }

        g0() {
            super(0);
        }

        public final Boolean invoke() {
            return Boolean.valueOf(k1.GAME_LOADED.withGameLoaded());
        }
    }

    static final class h extends kotlin.jvm.internal.t implements Function0<Boolean> {

        /* renamed from: l  reason: collision with root package name */
        public static final h f31274l = null;

        static {
            f31274l = new h();
        }

        h() {
            super(0);
        }

        public final Boolean invoke() {
            return Boolean.valueOf(k1.BDUA.withBdua());
        }
    }

    static final class h0 extends kotlin.jvm.internal.t implements Function0<Boolean> {

        /* renamed from: l  reason: collision with root package name */
        public static final h0 f31275l = null;

        static {
            f31275l = new h0();
        }

        h0() {
            super(0);
        }

        public final Boolean invoke() {
            return Boolean.valueOf(k1.FREE_SPINS_CLOSE_HANDLER.withFreeSpinsCloseHandler());
        }
    }

    static final class i extends kotlin.jvm.internal.t implements Function0<Boolean> {

        /* renamed from: l  reason: collision with root package name */
        public static final i f31276l = null;

        static {
            f31276l = new i();
        }

        i() {
            super(0);
        }

        public final Boolean invoke() {
            return Boolean.valueOf(k1.LEGAL_FOOTER_WITH_SERVER_TIME.isLegalFooterWithServerTime());
        }
    }

    static final class i0 extends kotlin.jvm.internal.t implements Function0<Boolean> {

        /* renamed from: l  reason: collision with root package name */
        public static final i0 f31277l = null;

        static {
            f31277l = new i0();
        }

        i0() {
            super(0);
        }

        public final Boolean invoke() {
            return Boolean.valueOf(k1.FREE_SPINS_DIRECT.withFreeSpinsDirect());
        }
    }

    static final class j extends kotlin.jvm.internal.t implements Function0<Boolean> {

        /* renamed from: l  reason: collision with root package name */
        public static final j f31278l = null;

        static {
            f31278l = new j();
        }

        j() {
            super(0);
        }

        public final Boolean invoke() {
            return Boolean.valueOf(k1.CAN_PLAY_MOVIE.canPlayMovie());
        }
    }

    static final class j0 extends kotlin.jvm.internal.t implements Function0<Boolean> {

        /* renamed from: l  reason: collision with root package name */
        public static final j0 f31279l = null;

        static {
            f31279l = new j0();
        }

        j0() {
            super(0);
        }

        public final Boolean invoke() {
            return Boolean.valueOf(k1.CASINO_DISABLED.isCasinoDisabled());
        }
    }

    static final class k extends kotlin.jvm.internal.t implements Function0 {

        /* renamed from: l  reason: collision with root package name */
        public static final k f31280l = null;

        static {
            f31280l = new k();
        }

        k() {
            super(0);
        }

        /* renamed from: b */
        public final Void invoke() {
            return null;
        }
    }

    static final class k0 extends kotlin.jvm.internal.t implements Function0<Boolean> {

        /* renamed from: l  reason: collision with root package name */
        public static final k0 f31281l = null;

        static {
            f31281l = new k0();
        }

        k0() {
            super(0);
        }

        public final Boolean invoke() {
            return Boolean.valueOf(k1.KICK_OFF_INFO_BUTTON.withKickOffInfoButton());
        }
    }

    static final class l extends kotlin.jvm.internal.t implements Function0<Boolean> {

        /* renamed from: l  reason: collision with root package name */
        public static final l f31282l = null;

        static {
            f31282l = new l();
        }

        l() {
            super(0);
        }

        public final Boolean invoke() {
            return Boolean.valueOf(k1.LOBBY_BAR.withLobbyBar());
        }
    }

    static final class l0 extends kotlin.jvm.internal.t implements Function0<Boolean> {

        /* renamed from: l  reason: collision with root package name */
        public static final l0 f31283l = null;

        static {
            f31283l = new l0();
        }

        l0() {
            super(0);
        }

        public final Boolean invoke() {
            return Boolean.valueOf(k1.TABLE_SWIPE.withTableSwipe());
        }
    }

    static final class m extends kotlin.jvm.internal.t implements Function0<Boolean> {

        /* renamed from: l  reason: collision with root package name */
        public static final m f31284l = null;

        static {
            f31284l = new m();
        }

        m() {
            super(0);
        }

        public final Boolean invoke() {
            return Boolean.valueOf(k1.PROMOTION_AND_REWARDS_COACH_MARK.withPromotionAndRewardsCoachMark());
        }
    }

    static final class m0 extends kotlin.jvm.internal.t implements Function0<Boolean> {

        /* renamed from: l  reason: collision with root package name */
        public static final m0 f31285l = null;

        static {
            f31285l = new m0();
        }

        m0() {
            super(0);
        }

        public final Boolean invoke() {
            return Boolean.valueOf(k1.SELF_HOSTED_2_PLAY_STORE.isSelfHosted2PlayStore());
        }
    }

    static final class n extends kotlin.jvm.internal.t implements Function0<Boolean> {

        /* renamed from: l  reason: collision with root package name */
        public static final n f31286l = null;

        static {
            f31286l = new n();
        }

        n() {
            super(0);
        }

        public final Boolean invoke() {
            return Boolean.valueOf(k1.PROMOTION_AND_REWARDS.withPromotionAndRewards());
        }
    }

    static final class n0 extends kotlin.jvm.internal.t implements Function0<Boolean> {

        /* renamed from: l  reason: collision with root package name */
        public static final n0 f31287l = null;

        static {
            f31287l = new n0();
        }

        n0() {
            super(0);
        }

        public final Boolean invoke() {
            return Boolean.valueOf(k1.EXTERNAL_ACTIVITY_HANDLING.withExternalActivityHandling());
        }
    }

    static final class o extends kotlin.jvm.internal.t implements Function0<Boolean> {

        /* renamed from: l  reason: collision with root package name */
        public static final o f31288l = null;

        static {
            f31288l = new o();
        }

        o() {
            super(0);
        }

        public final Boolean invoke() {
            return Boolean.valueOf(k1.AVATAR_PICKER.withAvatarPicker());
        }
    }

    static final class o0 extends kotlin.jvm.internal.t implements Function0<Boolean> {

        /* renamed from: l  reason: collision with root package name */
        public static final o0 f31289l = null;

        static {
            f31289l = new o0();
        }

        o0() {
            super(0);
        }

        public final Boolean invoke() {
            return Boolean.valueOf(k1.GEO_LOCATION_CHECK.withGeolocationCheck());
        }
    }

    static final class p extends kotlin.jvm.internal.t implements Function0<Boolean> {

        /* renamed from: l  reason: collision with root package name */
        public static final p f31290l = null;

        static {
            f31290l = new p();
        }

        p() {
            super(0);
        }

        public final Boolean invoke() {
            return Boolean.valueOf(k1.BACK_TO_LOBBY.withBackToLobby());
        }
    }

    static final class p0 extends kotlin.jvm.internal.t implements Function0<Boolean> {

        /* renamed from: l  reason: collision with root package name */
        public static final p0 f31291l = null;

        static {
            f31291l = new p0();
        }

        p0() {
            super(0);
        }

        public final Boolean invoke() {
            return Boolean.valueOf(k1.GAME_LOADED_FALLBACK.withGameLoadedFallback());
        }
    }

    static final class q extends kotlin.jvm.internal.t implements Function0<Boolean> {

        /* renamed from: l  reason: collision with root package name */
        public static final q f31292l = null;

        static {
            f31292l = new q();
        }

        q() {
            super(0);
        }

        public final Boolean invoke() {
            return Boolean.valueOf(k1.LEGAL_AGE_REQUIREMENT.withLegalAgeRequirement());
        }
    }

    static final class q0 extends kotlin.jvm.internal.t implements Function0<Boolean> {

        /* renamed from: l  reason: collision with root package name */
        public static final q0 f31293l = null;

        static {
            f31293l = new q0();
        }

        q0() {
            super(0);
        }

        public final Boolean invoke() {
            return Boolean.valueOf(k1.PKR_SHOWDOWN_HEALTH_COUNTERS.withPKRShowdownHealthCounters());
        }
    }

    static final class r extends kotlin.jvm.internal.t implements Function0<Boolean> {

        /* renamed from: l  reason: collision with root package name */
        public static final r f31294l = null;

        static {
            f31294l = new r();
        }

        r() {
            super(0);
        }

        public final Boolean invoke() {
            return Boolean.valueOf(k1.SESSION_TIMER.withSessionTimer());
        }
    }

    static final class r0 extends kotlin.jvm.internal.t implements Function0<Boolean> {

        /* renamed from: l  reason: collision with root package name */
        public static final r0 f31295l = null;

        static {
            f31295l = new r0();
        }

        r0() {
            super(0);
        }

        public final Boolean invoke() {
            return Boolean.valueOf(k1.CAN_CREATE_ACCOUNT.canCreateAccount());
        }
    }

    static final class s extends kotlin.jvm.internal.t implements Function0<Boolean> {

        /* renamed from: l  reason: collision with root package name */
        public static final s f31296l = null;

        static {
            f31296l = new s();
        }

        s() {
            super(0);
        }

        public final Boolean invoke() {
            return Boolean.valueOf(k1.UNI_CLIENT.isWithUniClient());
        }
    }

    static final class s0 extends kotlin.jvm.internal.t implements Function0<Boolean> {

        /* renamed from: l  reason: collision with root package name */
        public static final s0 f31297l = null;

        static {
            f31297l = new s0();
        }

        s0() {
            super(0);
        }

        public final Boolean invoke() {
            return Boolean.valueOf(k1.ACCOUNT_CREATED_POP_UP.withAccountCreatedPopUp());
        }
    }

    static final class t extends kotlin.jvm.internal.t implements Function0<Boolean> {

        /* renamed from: l  reason: collision with root package name */
        public static final t f31298l = null;

        static {
            f31298l = new t();
        }

        t() {
            super(0);
        }

        public final Boolean invoke() {
            return Boolean.valueOf(k1.CAON_UNI_CLIENT.isWithCAONUniClient());
        }
    }

    static final class t0 extends kotlin.jvm.internal.t implements Function0<Boolean> {

        /* renamed from: l  reason: collision with root package name */
        public static final t0 f31299l = null;

        static {
            f31299l = new t0();
        }

        t0() {
            super(0);
        }

        public final Boolean invoke() {
            return Boolean.valueOf(k1.SUMSUB.withSumSub());
        }
    }

    static final class u extends kotlin.jvm.internal.t implements Function0<Boolean> {

        /* renamed from: l  reason: collision with root package name */
        public static final u f31300l = null;

        static {
            f31300l = new u();
        }

        u() {
            super(0);
        }

        public final Boolean invoke() {
            return Boolean.valueOf(k1.IAP.withIAP());
        }
    }

    static final class u0 extends kotlin.jvm.internal.t implements Function0<Boolean> {

        /* renamed from: l  reason: collision with root package name */
        public static final u0 f31301l = null;

        static {
            f31301l = new u0();
        }

        u0() {
            super(0);
        }

        public final Boolean invoke() {
            return Boolean.valueOf(k1.TABLE_SMOOTH_SCROLL.withTableSmoothScroll());
        }
    }

    static final class v extends kotlin.jvm.internal.t implements Function0<Boolean> {

        /* renamed from: l  reason: collision with root package name */
        public static final v f31302l = null;

        static {
            f31302l = new v();
        }

        v() {
            super(0);
        }

        public final Boolean invoke() {
            return Boolean.valueOf(k1.IDP_CLIENT_LOGIN_FLOW.withIDPClientLoginFlow());
        }
    }

    static final class v0 extends kotlin.jvm.internal.t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ String f31303l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        v0(String str) {
            super(0);
            this.f31303l = str;
        }

        @NotNull
        public final String invoke() {
            String str = this.f31303l;
            return "Lottie Software Rendering\nDevice " + str + " has been tagged for Software Rendering";
        }
    }

    static final class w extends kotlin.jvm.internal.t implements Function0<Boolean> {

        /* renamed from: l  reason: collision with root package name */
        public static final w f31304l = null;

        static {
            f31304l = new w();
        }

        w() {
            super(0);
        }

        public final Boolean invoke() {
            return Boolean.valueOf(k1.PLAY_MONEY_GAMES.withPlayMoneyGames());
        }
    }

    static final class x extends kotlin.jvm.internal.t implements Function0<Boolean> {

        /* renamed from: l  reason: collision with root package name */
        public static final x f31305l = null;

        static {
            f31305l = new x();
        }

        x() {
            super(0);
        }

        public final Boolean invoke() {
            return Boolean.valueOf(k1.POWER_PATH.withPowerPath());
        }
    }

    static final class y extends kotlin.jvm.internal.t implements Function0<Boolean> {

        /* renamed from: l  reason: collision with root package name */
        public static final y f31306l = null;

        static {
            f31306l = new y();
        }

        y() {
            super(0);
        }

        public final Boolean invoke() {
            return Boolean.valueOf(k1.CASINO_RACES.withCasinoRaces());
        }
    }

    static final class z extends kotlin.jvm.internal.t implements Function0<Boolean> {

        /* renamed from: l  reason: collision with root package name */
        public static final z f31307l = null;

        static {
            f31307l = new z();
        }

        z() {
            super(0);
        }

        public final Boolean invoke() {
            return Boolean.valueOf(k1.LIVE_CASINO_EVENTS.withLiveCasinoEvents());
        }
    }

    private k1(String str, boolean z10, Function0<Boolean> function0, boolean z11) {
        this.featureKey = str;
        this.defaultValue = z10;
        this.condition = function0;
        this.notifyForMissingKey = z11;
    }

    /* access modifiers changed from: private */
    public final boolean canCreateAccount() {
        return w1.p(b2.f31001a.b(), "account.create", true);
    }

    /* access modifiers changed from: private */
    public final boolean canPlayMovie() {
        MfLobbyService n12 = MfLobbyService.n1();
        if (withMp4Tiles()) {
            int i10 = n12.f30738k + 1;
            n12.f30738k = i10;
            if (i10 > n12.f30739l || new Random().nextInt(100) % n12.f30737j.c() != 0 || !n12.l2(n12.f30737j.d(), n12.f30737j.a())) {
                return false;
            }
            return true;
        }
        return false;
    }

    private final MfLobbyService.o getCanadaGeoRuleMode() {
        String E = p1.E(w1.z(w1.u(b2.f31001a.b(), "canada_fix"), "mode"), "location");
        if (Intrinsics.a(E, "mt")) {
            return MfLobbyService.o.kGRM_MT;
        }
        if (Intrinsics.a(E, "both")) {
            return MfLobbyService.o.kGRM_Both;
        }
        return MfLobbyService.o.kGRM_Location;
    }

    /* access modifiers changed from: private */
    public final boolean isCasinoDisabled() {
        return w1.p(w1.u(b2.f31001a.b(), "casinoDisabled"), "on", false);
    }

    /* access modifiers changed from: private */
    public final boolean isDeviceInLottieSoftwareRenderingListCheck() {
        Boolean bool = this.isDeviceInLottieSoftwareRenderingList;
        if (bool != null) {
            return bool.booleanValue();
        }
        JsonObject u10 = w1.u(b2.f31001a.b(), this.featureKey);
        String str = Build.MANUFACTURER;
        String str2 = Build.MODEL;
        String[] y10 = w1.y(u10, str);
        if (y10 != null) {
            Iterator a10 = kotlin.jvm.internal.c.a(y10);
            while (a10.hasNext()) {
                if (r.B(str2, (String) a10.next(), true)) {
                    a3.J(a3.f30956a, this, (f) null, (e) null, (f[]) null, new v0(str2), 7, (Object) null);
                    this.isDeviceInLottieSoftwareRenderingList = Boolean.TRUE;
                    return true;
                }
            }
        }
        this.isDeviceInLottieSoftwareRenderingList = Boolean.FALSE;
        return false;
    }

    /* access modifiers changed from: private */
    public final boolean isDeviceInOneTrustDialogSizeFixList() {
        String[] y10;
        boolean z10;
        b2 b2Var = b2.f31001a;
        String[] y11 = w1.y(b2Var.b(), this.featureKey, "androidSdkVersions");
        if (y11 == null || !m.z(y11, String.valueOf(Build.VERSION.SDK_INT)) || (y10 = w1.y(w1.v(b2Var.b(), this.featureKey, "manufacturers"), Build.MANUFACTURER)) == null) {
            return false;
        }
        if (y10.length == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            return true;
        }
        String str = Build.MODEL;
        for (String B : y10) {
            if (r.B(B, str, true)) {
                return true;
            }
        }
        return false;
    }

    /* access modifiers changed from: private */
    public final boolean isLegalFooterWithServerTime() {
        return w1.I(b2.q("native_legal_footer", "server-time", false, 4, (Object) null), true);
    }

    /* access modifiers changed from: private */
    public final boolean isSelfHosted2PlayStore() {
        boolean a10 = we.q0.a();
        if (!we.q0.e() || !a10 || !b2.h("selfHosted2playStore")) {
            return false;
        }
        return true;
    }

    /* access modifiers changed from: private */
    public final boolean isWithCAONUniClient() {
        if (tf.q.f39874p0.c().n().size() <= 1 || tf.q.f39879u0.J() != PYRLicense.PYRL_CAON) {
            return false;
        }
        return true;
    }

    /* access modifiers changed from: private */
    public final boolean isWithUniClient() {
        tf.q c10 = tf.q.f39874p0.c();
        if (c10.n().size() > 1 && (c10 instanceof tf.z)) {
            return true;
        }
        if (!(c10 instanceof tf.z) || !we.q0.d()) {
            return false;
        }
        return true;
    }

    /* access modifiers changed from: private */
    public final boolean withAccountCreatedPopUp() {
        if (!j4.f31247a.V()) {
            q.a aVar = tf.q.f39874p0;
            if (!(aVar.c() instanceof tf.f) && !(aVar.c() instanceof tf.l)) {
                return b2.h(this.featureKey);
            }
            if (r.B(MfRAMService.R1().q2().c(), "RU", true) || !b2.h(this.featureKey)) {
                return false;
            }
            return true;
        }
        return false;
    }

    /* access modifiers changed from: private */
    public final boolean withAndroidIDPClient() {
        b2 b2Var = b2.f31001a;
        return w1.p(b2Var.b(), "IDP.on", false) && !w1.p(b2Var.b(), "IDP.platformImpl", false);
    }

    /* access modifiers changed from: private */
    public final boolean withAvatarPicker() {
        return b2.g(b2.f31001a.c(), "poker_config.withAvatarPicker", false);
    }

    /* access modifiers changed from: private */
    public final boolean withBackToLobby() {
        return l1.i();
    }

    /* access modifiers changed from: private */
    public final boolean withBdua() {
        return MfRAMService.R1().P4() && b2.g(b2.f31001a.c(), this.featureKey, false);
    }

    /* access modifiers changed from: private */
    public final boolean withCanadaFix() {
        if (!b2.k("canada_fix", false, false, 4, (Object) null) || !MfRAMService.R1().g3()) {
            return false;
        }
        return true;
    }

    /* access modifiers changed from: private */
    public final boolean withCanadaLocationRule() {
        return getCanadaGeoRuleMode() == MfLobbyService.o.kGRM_Location || getCanadaGeoRuleMode() == MfLobbyService.o.kGRM_Both;
    }

    /* access modifiers changed from: private */
    public final boolean withCanadaMTRule() {
        return getCanadaGeoRuleMode() == MfLobbyService.o.kGRM_MT || getCanadaGeoRuleMode() == MfLobbyService.o.kGRM_Both;
    }

    /* access modifiers changed from: private */
    public final boolean withCasinoRaces() {
        return MfRAMService.R1().O4() && b2.k(this.featureKey, false, false, 4, (Object) null);
    }

    /* access modifiers changed from: private */
    public final boolean withDynamicTabBar() {
        return b2.k(this.featureKey, false, false, 4, (Object) null) || withUSDynamicTabBar();
    }

    /* access modifiers changed from: private */
    public final boolean withExternalActivityHandling() {
        boolean k10 = b2.k(this.featureKey, false, false, 4, (Object) null);
        f4 a10 = f4.f31157e.a();
        if (f4.k(a10, "mfprefs_ext_act_help", false, 2, (Object) null) != k10) {
            a10.z("mfprefs_ext_act_help", k10);
        }
        return k10;
    }

    /* access modifiers changed from: private */
    public final boolean withFreeSpinsCloseHandler() {
        return w1.p(b2.f31001a.b(), "auto-fsb.closeHandler", false);
    }

    /* access modifiers changed from: private */
    public final boolean withFreeSpinsDirect() {
        return w1.p(b2.f31001a.b(), "auto-fsb.direct", false);
    }

    /* access modifiers changed from: private */
    public final boolean withFreeSpinsPrompt() {
        return w1.p(b2.f31001a.b(), "auto-fsb.withPrompt", false);
    }

    /* access modifiers changed from: private */
    public final boolean withGameLoaded() {
        return w1.p(b2.f31001a.b(), "ugc.withGameLoaded", false);
    }

    /* access modifiers changed from: private */
    public final boolean withGameLoadedFallback() {
        return w1.p(b2.f31001a.b(), "ugc.withGameLoadedFallback", false);
    }

    /* access modifiers changed from: private */
    public final boolean withGeolocationCheck() {
        return (we.q0.d() && COUNTRY_FILTERING.on()) || b2.h("hardwareLocationCheck");
    }

    /* access modifiers changed from: private */
    public final boolean withIAP() {
        return b2.h(this.featureKey) && MfRAMService.R1().s3();
    }

    /* access modifiers changed from: private */
    public final boolean withIDPClientLoginFlow() {
        return w1.p(b2.f31001a.b(), "IDP.useJWTGuard", false);
    }

    /* access modifiers changed from: private */
    public final boolean withKickOffInfoButton() {
        return w1.p(w1.u(b2.f31001a.b(), this.featureKey), "info", true);
    }

    /* access modifiers changed from: private */
    public final boolean withLegalAgeRequirement() {
        return w1.I(b2.p(b2.f31001a.b(), this.featureKey, tf.q.f39874p0.c().o().toLowerCase(Locale.ROOT), false, 8, (Object) null), false);
    }

    /* access modifiers changed from: private */
    public final boolean withLiveCasinoEvents() {
        if (le.e.Companion.a(w1.z(b2.f31001a.b(), this.featureKey)) == le.e.LIVE_CASINO) {
            return true;
        }
        return false;
    }

    /* access modifiers changed from: private */
    public final boolean withLobbyBar() {
        return w1.I(b2.q("lobbyBar", (String) null, false, 4, (Object) null), false);
    }

    private final boolean withMp4Tiles() {
        return w1.I(b2.q(this.featureKey, (String) null, false, 4, (Object) null), false);
    }

    /* access modifiers changed from: private */
    public final boolean withNativeChangeAddress() {
        return j4.f31247a.T() && b2.k(this.featureKey, false, false, 4, (Object) null);
    }

    /* access modifiers changed from: private */
    public final boolean withPKRShowdownHealthCounters() {
        return w1.p(b2.f31001a.b(), "healthCounters.pkrShowdown", false);
    }

    /* access modifiers changed from: private */
    public final boolean withPLPPromo() {
        return w1.I(b2.q("plpv2", "promo", false, 4, (Object) null), false);
    }

    /* access modifiers changed from: private */
    public final boolean withPYR69010() {
        return w1.I(b2.q("project", "69010", false, 4, (Object) null), true);
    }

    /* access modifiers changed from: private */
    public final boolean withPlayMoneyGames() {
        return b2.g(b2.f31001a.c(), this.featureKey, false);
    }

    /* access modifiers changed from: private */
    public final boolean withPokerMovieTiles() {
        return w1.I(b2.q("mp4-tiles", "poker", false, 4, (Object) null), true);
    }

    /* access modifiers changed from: private */
    public final boolean withPowerPath() {
        return MfRAMService.R1().P4() && b2.k(this.featureKey, false, false, 4, (Object) null) && v1.m();
    }

    /* access modifiers changed from: private */
    public final boolean withPromotionAndRewards() {
        return p002if.a.f38733a.a() || v1.g();
    }

    /* access modifiers changed from: private */
    public final boolean withPromotionAndRewardsCoachMark() {
        return MfRAMService.R1().B3() && withPromotionAndRewards();
    }

    /* access modifiers changed from: private */
    public final boolean withSessionTimer() {
        return w1.I(b2.q(this.featureKey, (String) null, false, 4, (Object) null), true);
    }

    /* access modifiers changed from: private */
    public final boolean withSumSub() {
        return b2.k(this.featureKey, false, false, 4, (Object) null) && v1.k();
    }

    /* access modifiers changed from: private */
    public final boolean withTableSmoothScroll() {
        if (Build.VERSION.SDK_INT >= 31) {
            return false;
        }
        return b2.k(this.featureKey, true, false, 4, (Object) null);
    }

    /* access modifiers changed from: private */
    public final boolean withTableSwipe() {
        return Build.VERSION.SDK_INT != 25 && v1.c(this.featureKey, true);
    }

    /* access modifiers changed from: private */
    public final boolean withUSDynamicTabBar() {
        tf.q c10 = tf.q.f39874p0.c();
        if (!(c10 instanceof tf.z) || !c10.D0()) {
            return false;
        }
        return true;
    }

    public final boolean off() {
        return !on();
    }

    public final boolean on() {
        Boolean invoke = this.condition.invoke();
        if (invoke == null) {
            return b2.j(this.featureKey, this.defaultValue, this.notifyForMissingKey);
        }
        return b2.f31001a.a(name(), invoke.booleanValue());
    }
}
