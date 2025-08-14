package com.pokerstars.mf;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.google.gson.JsonObject;
import com.pokerstars.casinog.fragments.e7;
import com.pokerstars.mpbba.api.Navigator;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import hf.i;
import hf.u0;
import java.util.HashMap;
import java.util.Locale;
import tf.e;
import tf.h;
import tf.m;
import tf.q;
import we.b2;
import we.g0;
import we.j;
import we.p1;
import zf.p;

public class y6 {

    /* renamed from: a  reason: collision with root package name */
    public static final String f31842a = b2.a();

    /* renamed from: b  reason: collision with root package name */
    public static final String f31843b = b2.a();

    /* renamed from: c  reason: collision with root package name */
    private static final y6 f31844c = new y6();

    /* renamed from: d  reason: collision with root package name */
    private static HashMap<String, v6> f31845d = new HashMap<>();

    /* renamed from: e  reason: collision with root package name */
    private static HashMap<String, String> f31846e = new HashMap<>();

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f31847a;

        /* JADX WARNING: Can't wrap try/catch for region: R(12:0|1|2|3|4|5|6|7|8|9|10|12) */
        /* JADX WARNING: Code restructure failed: missing block: B:13:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                com.pokerstars.mf.y6$b[] r0 = com.pokerstars.mf.y6.b.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f31847a = r0
                com.pokerstars.mf.y6$b r1 = com.pokerstars.mf.y6.b.WIDE_DIALOG     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f31847a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.pokerstars.mf.y6$b r1 = com.pokerstars.mf.y6.b.DIALOG     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f31847a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.pokerstars.mf.y6$b r1 = com.pokerstars.mf.y6.b.MODAL     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f31847a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.pokerstars.mf.y6$b r1 = com.pokerstars.mf.y6.b.OVERLAY     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f31847a     // Catch:{ NoSuchFieldError -> 0x003e }
                com.pokerstars.mf.y6$b r1 = com.pokerstars.mf.y6.b.PUSHED     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.pokerstars.mf.y6.a.<clinit>():void");
        }
    }

    public enum b {
        PUSHED("pushed"),
        MODAL("modal"),
        DIALOG(StyleConstants.StyleNames.DIALOG),
        WIDE_DIALOG("widedialog"),
        OVERLAY("overlay"),
        ADAPT("adapt");
        

        /* renamed from: id  reason: collision with root package name */
        public final String f31848id;

        private b(String str) {
            this.f31848id = str;
        }

        @NonNull
        public static b from(@NonNull String str) {
            String lowerCase = p1.C(str).toLowerCase(Locale.ROOT);
            lowerCase.hashCode();
            char c10 = 65535;
            switch (lowerCase.hashCode()) {
                case -2120613413:
                    if (lowerCase.equals("widedialog")) {
                        c10 = 0;
                        break;
                    }
                    break;
                case -1332085432:
                    if (lowerCase.equals(StyleConstants.StyleNames.DIALOG)) {
                        c10 = 1;
                        break;
                    }
                    break;
                case -1091287984:
                    if (lowerCase.equals("overlay")) {
                        c10 = 2;
                        break;
                    }
                    break;
                case -976921287:
                    if (lowerCase.equals("pushed")) {
                        c10 = 3;
                        break;
                    }
                    break;
                case 0:
                    if (lowerCase.equals("")) {
                        c10 = 4;
                        break;
                    }
                    break;
                case 92657442:
                    if (lowerCase.equals("adapt")) {
                        c10 = 5;
                        break;
                    }
                    break;
                case 104069805:
                    if (lowerCase.equals("modal")) {
                        c10 = 6;
                        break;
                    }
                    break;
            }
            switch (c10) {
                case 0:
                    return WIDE_DIALOG;
                case 1:
                    return DIALOG;
                case 2:
                    return OVERLAY;
                case 3:
                case 4:
                    break;
                case 5:
                    return ADAPT;
                case 6:
                    return MODAL;
                default:
                    j.f(false);
                    break;
            }
            return PUSHED;
        }
    }

    static {
        c(new v6("sn.sports", 0, 4));
        c(new v6("sn.sports-a.z", 0, 4));
        c(new v6("sn.sports-your.bets", 0, 4));
        c(new v6("sn.casino", 0, 4));
        c(new v6("sn.casino.lobbybar", 0, 4));
        c(new v6("sn.casinoraces.lobby", 0, 4));
        c(new v6("sn.casinoraces.leaderboard", 0, 4));
        c(new v6("sn.prompt-races-terms", 0, 4));
        c(new v6("sn.races-select-game", 1, 4));
        c(new v6("sn.vegas", 0, 4));
        c(new v6("sn.poker", 0, 4));
        c(new v6("sn.avatar-main-screen", 0, 4));
        c(new v6("sn.games.control.center", 1, 4));
        c(new v6("sn.casino.game.card", 0, 4));
        c(new v6("sn.casino.game.info", 0, 4));
        c(new v6("sn.casino.game.details", 0, 4));
        c(new v6("sn.signup", 2, 4));
        c(new v6("sn.native.signup", 2, 4));
        c(new v6("sn.native.signup.countries", 2, 4));
        c(new v6("sn.native.signup.provinces", 2, 4));
        c(new v6("sn.native.signup.states", 2, 4));
        c(new v6("sn.join.club", 1, 4));
        c(new v6("sn.native.wizard.signup.page1", 2, 4));
        c(new v6("sn.native.wizard.signup.page2", 2, 4));
        c(new v6("sn.native.wizard.signup.page3", 2, 4));
        c(new v6("sn.account", 0, 4));
        c(new v6("sn.mystars", 1, 4));
        c(new v6("sn.promo.rewards", 1, 4));
        c(new v6("sn.settings", 0, 4));
        c(new v6("sn.sports-settings", 0, 4));
        c(new v6("sn.pre-login", 2, 4));
        c(new v6("sn.login", 2, 4));
        c(new v6("sn.pin-prompt", 0, 4));
        c(new v6("sn.temporary-pin-prompt", 0, 4));
        c(new v6("sn.login.switch.user", 2, 4));
        c(new v6("sn.prompt-confirm-state", 0, 4));
        c(new v6("sn.prompt-unsupported-state", 0, 4));
        c(new v6("sn.prompt-migrate-state", 0, 4));
        c(new v6("sn.prompt-multi-state", 0, 4));
        c(new v6("sn.unsupported-play-store-state", 0, 4));
        c(new v6("sn.caon_unsupported_province", 0, 4));
        c(new v6("sn.rsatoken-prompt", 0, 4));
        c(new v6("sn.rsatoken-native-landing", 0, 4));
        c(new v6("sn.rsatoken-action", 0, 4));
        c(new v6("sn.dob-prompt", 0, 4));
        c(new v6("sn.fingerprint.activation", 0, 4));
        c(new v6("sn.fingerprint.enrollment", 0, 4));
        c(new v6("sn.ice", 1, 4));
        c(new v6("sn.leaderboards", 1, 4));
        c(new v6("sn.homegames", 1, 4));
        c(new v6("sn.homegames-web", 1, 4));
        c(new v6("sn.poker-powerpath", 1, 4));
        c(new v6("sn.home-games-cash", 1, 4));
        c(new v6("sn.home-games-mtt", 1, 4));
        c(new v6("sn.social-casino", 1, 4));
        c(new v6("sn.prompt-panic-info", 0, 4));
        c(new v6("sn.prompt-panic-acknowledgement", 0, 4));
        c(new v6("sn.whatsnew", 0, 4));
        c(new v6("sn.update", 0, 4));
        c(new v6("sn.migrate-playstore", 0, 4));
        c(new v6("sn.migrate-to-poker", 0, 4));
        c(new v6("sn.prompt-justify-geo-location", 0, 4));
        c(new v6("sn.burger-menu", 0, 4));
        c(new v6("sn.aux-burger", 0, 4));
        c(new v6("sn.help", 0, 4));
        c(new v6("sn.help-center", 0, 4));
        c(new v6("sn.close_account", 1, 4));
        c(new v6("sn.share-app", 0, 4));
        c(new v6("sn.feedback", 0, 4));
        c(new v6("sn.newgames", 0, 4));
        c(new v6("sn.see-more-games", 0, 4));
        c(new v6("sn.sendlogs", 0, 4));
        c(new v6("sn.deposit-postlogin", 1, 4));
        c(new v6("sn.revalidation", 1, 4));
        c(new v6("sn.revalidation.questions", 1, 4));
        c(new v6("sn.revalidation.sms", 1, 4));
        c(new v6("sn.account-strong-auth", 1, 4));
        c(new v6("sn.vip", 1, 4));
        c(new v6("sn.instant.bonus", 1, 4));
        c(new v6("sn.release.bonus", 1, 4));
        c(new v6("sn.instant.mgtickets", 1, 4));
        c(new v6("sn.instant.spins", 1, 4));
        c(new v6("sn.sports.bonus.cash", 1, 4));
        c(new v6("sn.contact.support", 0, 4));
        c(new v6("sn.live_person", 0, 4));
        c(new v6("sn.live_person_auth", 1, 4));
        c(new v6("sn.contact.live-support", 0, 4));
        c(new v6("sn.casino.bonus.game", 1, 4));
        c(new v6("sn.sports.freebets", 1, 4));
        c(new v6("sn.change.language", 1, 4));
        c(new v6("sn.change.timezone", 1, 4));
        c(new v6("sn.change.coms.prefs", 1, 4));
        c(new v6("sn.change.mcp", 1, 4));
        c(new v6("sn.playing.history", 1, 4));
        c(new v6("sn.casino.history", 1, 4));
        c(new v6("sn.account.history.statement", 1, 4));
        c(new v6("sn.activity.summary.report", 1, 4));
        c(new v6("sn.async-confirm-account-details", 1, 4));
        c(new v6("sn.change.deposit.limits", 33, 4));
        c(new v6("sn.cross.operator.deposit.limits", 33, 4));
        c(new v6("sn.net.deposit.limits", 33, 4));
        c(new v6("sn.playing.balance.limit", 33, 4));
        c(new v6("sn.login-history", 33, 4));
        c(new v6("sn.restrict-volume-of-bets", 33, 4));
        c(new v6("sn.restrict-playing-time-limit", 33, 4));
        c(new v6("sn.restrict-playing-timelimit-extended", 33, 4));
        c(new v6("sn.restrict-loss-limit", 33, 4));
        c(new v6("sn.restrict-number-of-logins", 33, 4));
        c(new v6("sn.restrict-daily-login-time", 33, 4));
        c(new v6("sn.change.exclusion", 33, 4));
        c(new v6("sn.change.exclusion_se24h", 33, 4));
        c(new v6("sn.automaticwithdrawlimit", 33, 4));
        c(new v6("sn.change.casino.limits", 33, 4));
        c(new v6("sn.change.poker.table.limits", 33, 4));
        c(new v6("sn.change.tourney.buyin.limits", 33, 4));
        c(new v6("sn.change.sports.limits", 33, 4));
        c(new v6("sn.exchange.loss.limits", 33, 4));
        c(new v6("sn.casino.session.reminder.notification", 33, 4));
        c(new v6("sn.casino.session.reminder", 33, 4));
        c(new v6("sn.eula-info", 0, -1, "mc_eula"));
        c(new v6("sn.eula-complaints", 0, -1));
        c(new v6("sn.privacypolicy", 0, -1, "mc_privacy"));
        c(new v6("sn.privacy-banner", 0, 4));
        c(new v6("sn.privacy-center", 0, 4));
        c(new v6("sn.online-gaming-regulation", 0, 4));
        c(new v6("sn.homegamesterms", 0, -1, "home-games-terms"));
        c(new v6("sn.security-account-balances", 0, -1, "mc_rg_account_balance_security"));
        c(new v6("sn.responsiblegaming", 0, -1, "mc_responsible"));
        c(new v6("sn.faq", 0, -1, "mc_faq"));
        c(new v6("sn.about", 0, -1, "mc_about"));
        c(new v6("sn.casinorules", 0, -1, "mc_casino_rules"));
        c(new v6("sn.sportsrules", 0, -1, "help_games_sports_rules"));
        c(new v6("sn.poker-rules", 0, -1, "mc_poker_rules"));
        c(new v6("sn.exchange-rules", 0, -1, "mc_exchange_rules"));
        c(new v6("sn.cookiepolicy", 0, -1, "mc_cookie_policy"));
        c(new v6("sn.game-help", 0, 4, "ng_uspa_games_help"));
        c(new v6("sn.poker-commission", 0, -1, "mc_rake_structure"));
        c(new v6("sn.player-guide", 0, -1, "mc_guide"));
        c(new v6("sn.chest.opening", 9, 4));
        c(new v6("sn.chest.opening.game", 9, 4));
        c(new v6("sn.chests", 1, 4));
        c(new v6("sn.tournament.tickets", 1, 4));
        c(new v6("sn.tournament.ticket.detail", 1, 4));
        c(new v6("sn.prompt-no-tickets", 1, 4));
        c(new v6("sn.mpc-issued", 1, 4));
        c(new v6("sn.starsrewards.optin", 1, 4));
        c(new v6("sn.starsrewards.info", 1, 4));
        c(new v6("sn.starsrewards.details", 1, 4));
        c(new v6("sn.starsrewards.game", 1, 4));
        c(new v6("sn.rmf", 1, 4));
        c(new v6("sn.accept.eula", 1, 4));
        c(new v6("sn.pending.funds", 1, 4));
        c(new v6("sn.cashier", 33, 4));
        c(new v6("sn.deposit", 33, 4));
        c(new v6("sn.freemium", 1, 4));
        c(new v6("sn.cashout", 1, 4));
        c(new v6("sn.transaction-history", 1, 4));
        c(new v6("sn.balances", 33, 4));
        c(new v6("sn.manage-currencies", 33, 4));
        c(new v6("sn.product-page", 0, 4));
        c(new v6("sn.rate-app-store", 0, 4));
        c(new v6("sn.games.search", 0, 4));
        c(new v6("sn.change.balance.privacy", 1, 4));
        c(new v6("sn.change.address", 1, 4));
        c(new v6("sn.change.email", 1, 4));
        c(new v6("sn.change.phone", 1, 4));
        c(new v6("sn.change.pass", 1, 4));
        c(new v6("sn.reset.pass", 1, 4));
        c(new v6("sn.connected.accounts", 1, 4));
        c(new v6("sn.forgot.pass", 2, 4));
        c(new v6("sn.change.starspin", 1, 4));
        c(new v6("sn.pin-disable", 1, 4));
        c(new v6("sn.restrict-max-playing-time", 1, 4));
        c(new v6("sn.one-time-pin", 1, 4));
        c(new v6("sn.session-summary-notification", 1, 4));
        c(new v6("sn.sms-validation", 1, 4));
        c(new v6("sn.avc-validation", 1, 4));
        c(new v6("sn.tax-events", 1, 4));
        c(new v6("sn.login-security-settings", 1, 4));
        c(new v6("sn.rg-history-audit", 1, 4));
        c(new v6("sn.restrict-withdrawal-cancellation", 1, 4));
        c(new v6("sn.quick-account-migration", 1, 4));
        c(new v6("sn.restrict-spend", 1, 4));
        c(new v6("sn.verify-email", 1, 4));
        c(new v6("sn.occupation", 1, 4));
        c(new v6("sn.verify-account-idscan", 1, 4));
        c(new v6("sn.verify-account", 1, 4));
        c(new v6("sn.verify-account-complete", 1, 4));
        c(new v6("sn.rsa-security-token", 1, 4));
        c(new v6("sn.block-self-exclusion-login", 0, 4));
        c(new v6("sn.enter.starscode", 1, 4));
        c(new v6("sn.external-web-page", 0, 4));
        c(new v6("sn.game", 33, 4));
        c(new v6("sn.buyin", 1, 4));
        c(new v6("sn.buyin-tourn", 1, 4));
        c(new v6("sn.confirm-limits", 1, 4));
        c(new v6("sn.weak-password", 1, 4));
        c(new v6("sn.odds", 1, 4));
        c(new v6("sn.the-deal", 1, 0));
        c(new v6("sn.the-rail", 0, 0));
        c(new v6("sn.stars-crm-post-login", 1, 0));
        c(new v6("sn.aams", 1, 4));
        c(new v6("sn.seven-day-accu-buyin-limit", 1, 4));
        c(new v6("sn.accumulated-buyin-limit", 1, 4));
        c(new v6("sn.hand-playing-history", 1, 4));
        c(new v6("sn.set-gaming-limits", 1, 4));
        c(new v6("sn.tourn-playing-history", 1, 4));
        c(new v6("sn.tourn-money", 1, 4));
        c(new v6("sn.menu-history", 1, 4));
        c(new v6("sn.menu-responsible-gaming", 0, 4));
        c(new v6("sn.menu-personal-details", 1, 4));
        c(new v6("sn.menu-login-security", 1, 4));
        c(new v6("sn.menu-help", 0, 4));
        c(new v6("sn.settings-business-events", 0, 4));
        c(new v6("sn.games-automation", 1, 4));
        c(new v6("sn.settings-general", 1, 4));
        c(new v6("sn.settings-poker", 1, 4));
        c(new v6("sn.settings-privacy", 1, 4));
        c(new v6("sn.settings-leaderboards", 1, 4));
        c(new v6("sn.settings-app-information", 0, 4));
        c(new v6("sn.settings-announcements", 1, 4));
        c(new v6("sn.settings-run-it-twice", 1, 4));
        c(new v6("sn.settings-betting-buttons", 1, 4));
        c(new v6("sn.settings-time-bank", 1, 4));
        c(new v6("sn.wizard", 0, 4));
        c(new v6("sn.wizard-cash-games", 0, 4));
        c(new v6("sn.wizard-sit-n-go", 0, 4));
        c(new v6("sn.branded.lobby", 1, 4));
        c(new v6("sn.branded.lobby/wizard-results", 0, 4));
        c(new v6("sn.branded.lobby/search-mtt", 0, 4));
        c(new v6("sn.branded.filter", 0, 4));
        c(new v6("sn.all-games-filter-", 0, 4));
        c(new v6("sn.all-games-", 0, 4));
        c(new v6("sn.tournament.detail", 1, 4, true, (String) null));
        c(new v6("sn.tournament.info", 1, 4));
        c(new v6("sn.tournament.prizes", 1, 4));
        c(new v6("sn.tournament.prizeshorizontal", 1, 4));
        c(new v6("sn.tournament.rebuy", 1, 4));
        c(new v6("sn.tournament.add-on", 1, 4));
        c(new v6("sn.tournament.blinds", 1, 4));
        c(new v6("sn.tournament.inplayhorizontal", 1, 4));
        c(new v6("sn.tournament.inplayvertical", 1, 4));
        c(new v6("sn.native.signup.bank-id-option", 0, 4));
        c(new v6("sn.bank-id-validation", 32, 4));
        c(new v6("sn.poker-progressive", 1, 4));
        c(new v6("sn.progressive-plus-info", 1, 4));
        c(new v6("sn.sag-tetris-info", 1, 4));
        c(new v6("sn.web-info", 1, 4));
        c(new v6("sn.poker-game-info", 1, 4));
        c(new v6("sn.prompt-fsb-play-or-not", 1, 4));
        c(new v6("sn.prompt-migrate-success", 0, 4));
        c(new v6("sn.prompt-migrate-source-app", 0, 4));
        c(new v6("sn.prompt-migrate-ruso", 0, 4));
        c(new v6("sn.set-poker-playing-time-limit", 1, 4));
        c(new v6("sn.set-poker-playing-time-limit-settings", 1, 4));
        c(new v6("sn.responsible-gaming-message", 0, 4));
        c(new v6("sn.restrict-time-between-logins", 1, 4));
        c(new v6("sn.cross-operator-inactive-status", 1, 4));
        c(new v6("sn.web-reality-check", 0, 4));
        c(new v6("sn.session-summary", 1, 4));
        c(new v6("sn.env-switch", 0, 4));
        c(new v6("sn.test-crash-reporting", 0, 4));
        c(new v6("sn.migration", 0, 4));
        f31846e.put("sn.mystars", "{i18n.TXTCLI_My_Stars}");
        f31846e.put("sn.account", "{i18n.TXTMOB_Settings_X_Tools}");
        f31846e.put("sn.settings", l1.g("poker") ? "{i18n.TXTCLI_Settings}" : "{i18n.TXTCLI_Tools}");
        f31846e.put("sn.sports-settings", "{i18n.TXTCLI_Account}");
        f31846e.put("sn.login", "{i18n.TXTCLI_Login}");
        f31846e.put("sn.pin-prompt", "PIN");
        f31846e.put("sn.temporary-pin-prompt", "Temporary PIN");
        f31846e.put("sn.login.switch.user", "{i18n.TXTMOB_Switch_Account}");
        f31846e.put("sn.rsatoken-prompt", "RSA Token");
        f31846e.put("sn.rsatoken-native-landing", "RSA Token");
        f31846e.put("sn.rsatoken-action", "Activate RSA Token");
        f31846e.put("sn.dob-prompt", "{i18n.TXTCLI_Date_of_Birth_Verification}");
        f31846e.put("sn.fingerprint.activation", "Fingerprint activation");
        f31846e.put("sn.fingerprint.enrollment", "Fingerprint enrollment");
        f31846e.put("sn.revalidation", "{i18n.TXTCLI_Additional_Authentication_Need_ELL}");
        f31846e.put("sn.revalidation.questions", "{i18n.TXTCLI_Security_Questions}");
        f31846e.put("sn.revalidation.sms", "{i18n.TXTCLI_Enter_SMS_Validation_Code}");
        f31846e.put("sn.account-strong-auth", "{i18n.TXTCLI_Additional_Authentication_Need_ELL}");
        f31846e.put("sn.feedback", "{i18n.TXTMOB_Feedback}");
        f31846e.put("sn.whatsnew", "{i18n.TXTCLI_New_Features}");
        f31846e.put("sn.newgames", "{i18n.TXTCLI_New}");
        f31846e.put("sn.sendlogs", "{i18n.TXTCLI_Send_Log_Files_to_Support}");
        f31846e.put("sn.change.address", "{i18n.TXTCLI_Change_Address}");
        f31846e.put("sn.change.email", "{i18n.TXTCLI_Change_Email}");
        f31846e.put("sn.change.phone", "{i18n.TXTCLI_Change_Phone_number}");
        f31846e.put("sn.change.pass", "{i18n.TXTCLI_Change_Password}");
        f31846e.put("sn.reset.pass", "{i18n.TXTCLI_Reset_Password}");
        f31846e.put("sn.connected.accounts", "{i18n.TXTCLI_Connected_Accounts}");
        f31846e.put("sn.signup", "{i18n.TXTCLI_Create_Account}");
        f31846e.put("sn.join.club", "{i18n.TXTCLI_Join_a_club}");
        f31846e.put("sn.native.signup", "{i18n.TXTCLI_Create_Account}");
        f31846e.put("sn.native.signup.countries", "{i18n.TXTMOB_Select_Country}");
        f31846e.put("sn.native.signup.provinces", "{i18n.TXTCLI_State___Province}");
        f31846e.put("sn.native.signup.states", "{i18n.TXTCLI_State_territory}");
        f31846e.put("sn.r2d.county", "County");
        f31846e.put("sn.r2d.signup_countries", "{i18n.TXTMOB_Select_Country}");
        f31846e.put("sn.r2d.sms_phonecodes", "{i18n.TXTMOB_Select_Country}");
        f31846e.put("sn.r2d.country_of_birth", "{i18n.TXTMOB_Select_Country}");
        f31846e.put("sn.r2d.region_of_birth", q.l() instanceof m ? "{i18n.TXTMOB_Select_Department}" : "{i18n.TXTMOB_Select_Province}");
        f31846e.put("sn.r2d.city_of_birth", "{i18n.TXTMOB_Select_City}");
        f31846e.put("sn.r2d.city", "{i18n.TXTMOB_Select_City}");
        f31846e.put("sn.r2d.document_type", "{i18n.TXTMOB_Select_Document_Type}");
        f31846e.put("sn.r2d.issuing_authority", "{i18n.TXTMOB_Select_Issuing_Authority}");
        f31846e.put("sn.r2d.challenge_question1", "{i18n.TXTWCL_Question_N0}1");
        f31846e.put("sn.r2d.challenge_question2", "{i18n.TXTWCL_Question_N0}2");
        f31846e.put("sn.forgot.pass", "{i18n.TXTCLI_Forgot_Password}");
        f31846e.put("sn.change.starspin", "{i18n.TXTCLI_Change_PokerStars_PIN}");
        f31846e.put("sn.restrict-max-playing-time", "{i18n.TXTCLI_Restrict_Login_time}");
        f31846e.put("sn.one-time-pin", "{i18n.TXTCLI_One_Time_PIN}");
        f31846e.put("sn.session-summary-notification", "{i18n.TXTCLI_Session_Summary_Notification}");
        f31846e.put("sn.sms-validation", "{i18n.TXTCLI_SMS_Validation}");
        f31846e.put("sn.avc-validation", "{i18n.TXTCLI_Validate_AVC}");
        f31846e.put("sn.tax-events", "{i18n.TXTCLI_My_Tax_Events}");
        f31846e.put("sn.login-security-settings", "{i18n.TXTCLI_Login_Security_Settings}");
        f31846e.put("sn.rg-history-audit", "{i18n.TXTCLI_Responsible_Gaming_History_Aud_ELL}");
        f31846e.put("sn.restrict-withdrawal-cancellation", "{i18n.TXTCLI_Restrict_Cashout_Cancellation}");
        f31846e.put("sn.restrict-spend", "{i18n.TXTCLI_Restrict_Spend_Limit}");
        f31846e.put("sn.verify-email", "{i18n.TXTCLI_Confirm_your_email}");
        f31846e.put("sn.occupation", "{i18n.TXTWCL_Occupation}");
        f31846e.put("sn.verify-account-idscan", "{i18n.TXTCLI_Verify_My_Account}");
        f31846e.put("sn.verify-account", "{i18n.TXTCLI_Verify_My_Account}");
        f31846e.put("sn.verify-account-complete", "{i18n.TXTCLI_Verify_My_Account}");
        f31846e.put("sn.rsa-security-token", "{i18n.TXTCLI_RSA_Security_Token}");
        f31846e.put("sn.block-self-exclusion-login", "{i18n.TXTCLI_Self_Exclusion}");
        f31846e.put("sn.enter.starscode", "{i18n.TXTCLI_Enter_Star_Code}");
        f31846e.put("sn.change.language", "{i18n.TXTCLI_Email___Live_Support_Language}");
        f31846e.put("sn.change.timezone", "{i18n.TXTCLI_Time_Zone}");
        f31846e.put("sn.change.coms.prefs", "{i18n.TXTCLI_Communication_Preferences}");
        f31846e.put("sn.change.mcp", "{i18n.TXTMOB_Auto_Convert_Currencies}");
        f31846e.put("sn.playing.history", q.l() instanceof h ? "{i18n.TXTMOB_Account_History_Audit}" : "{i18n.TXTCLI_Playing_History}");
        f31846e.put("sn.casino.history", "{i18n.TXTCLI_Casino_Game_History}");
        f31846e.put("sn.account.history.statement", "{i18n.TXTCLI_Account_History_Statement}");
        f31846e.put("sn.activity.summary.report", "{i18n.TXTMOB_Activity_Summary_Report}");
        f31846e.put("sn.async-confirm-account-details", "{i18n.TXTCLI_Your_Account_Details}");
        f31846e.put("sn.change.deposit.limits", q.l() instanceof e ? "{i18n.TXTWCL_Responsible_Gaming_Limits}" : "{i18n.TXTCLI_Restrict_Deposit_Limit}");
        f31846e.put("sn.cross.operator.deposit.limits", "{i18n.TXTCLI_Cross_Operator_Deposit_Limit}");
        f31846e.put("sn.net.deposit.limits", "{i18n.TXTWCL_Net_Deposit_Limit_4}");
        f31846e.put("sn.playing.balance.limit", "{i18n.TXTCLI_Playing_Balance_Limit}");
        f31846e.put("sn.login-history", "{i18n.TXTCLI_Login_History}");
        f31846e.put("sn.restrict-volume-of-bets", "{i18n.TXTCLI_Restrict_Volume_of_Bets_X_Net__ELL}");
        f31846e.put("sn.restrict-playing-time-limit", "{i18n.TXTCLI_Restrict_Playing_Time}");
        f31846e.put("sn.restrict-playing-timelimit-extended", "{i18n.TXTCLI_Restrict_Playing_Time}");
        f31846e.put("sn.restrict-loss-limit", "{i18n.TXTCLI_Accumulated_Loss_Limit}");
        f31846e.put("sn.restrict-number-of-logins", "{i18n.TXTCLI_Restrict_Number_of_Logins}");
        f31846e.put("sn.restrict-daily-login-time", "{i18n.TXTCLI_Restrict_Daily_Login_Time}");
        f31846e.put("sn.change.exclusion", "{i18n.TXTCLI_Take_A_Break_From_Playing}");
        f31846e.put("sn.change.exclusion_se24h", "{i18n.TXTCLI_Responsible_Gaming}");
        f31846e.put("sn.automaticwithdrawlimit", "{i18n.TXTCLI_Automatic_Withdrawal_Limit}");
        f31846e.put("sn.change.casino.limits", "{i18n.TXTMOB_Casino_Bet_Limits}");
        f31846e.put("sn.change.poker.table.limits", "{i18n.TXTCLI_Restrict_Table_Limit}");
        f31846e.put("sn.change.tourney.buyin.limits", "{i18n.TXTCLI_Restrict_Tournament_Buy_In_Lim_ELL}");
        f31846e.put("sn.change.sports.limits", "{i18n.TXTCLI_Restrict_Sports_Stake_Limit}");
        f31846e.put("sn.exchange.loss.limits", "{i18n.TXTCLI_Exchange_Loss_Limits}");
        f31846e.put("sn.casino.session.reminder.notification", q.l().m());
        f31846e.put("sn.casino.session.reminder", q.l().m());
        f31846e.put("sn.leaderboards", "{i18n.TXTCLI_Leader_Boards}");
        f31846e.put("sn.vip", "{i18n.TXTCLI_Rewards_Store}");
        f31846e.put("sn.casino.bonus.game", "{i18n.TXTCLI_Game}");
        f31846e.put("sn.instant.bonus", "{i18n.TXTCLI_Instant_Bonuses}");
        f31846e.put("sn.release.bonus", "{i18n.TXTCLI_Bonuses}");
        f31846e.put("sn.instant.spins", "{i18n.TXTCLI_Free_Spins}");
        f31846e.put("sn.instant.mgtickets", "{i18n.TXTCLI_Prize_Games}");
        f31846e.put("sn.sports.bonus.cash", "{i18n.TXTCLI_Sports_Bonus_Cash}");
        f31846e.put("sn.contact.support", "{i18n.TXTCLI_Contact_Support}");
        f31846e.put("sn.sports.freebets", "{i18n.TXTCLI_Free_Bets}");
        f31846e.put("sn.eula-info", "{i18n.TXTCLI_EULA}");
        f31846e.put("sn.privacypolicy", "{i18n.TXTCLI_Privacy_Policy}");
        f31846e.put("sn.responsiblegaming", "{i18n.TXTCLI_Responsible_Gaming}");
        f31846e.put("sn.faq", "{i18n.TXTCLI_FAQ}");
        f31846e.put("sn.about", "{i18n.TXTCLI_About}");
        f31846e.put("sn.casinorules", "{i18n.TXTMOB_Casino_Game_Rules}");
        f31846e.put("sn.sportsrules", "{i18n.TXTMOB_Sports_Rules}");
        f31846e.put("sn.poker-rules", "{i18n.TXTCLI_Game_Rules}");
        f31846e.put("sn.exchange-rules", "{i18n.TXTMOB_Exchange_Rules}");
        f31846e.put("sn.cookiepolicy", "{i18n.TXTCLI_Cookie_Policy}");
        f31846e.put("sn.online-gaming-regulation", "{i18n.TXTMOB_Online_Gaming_Regulation}");
        f31846e.put("sn.security-account-balances", "{i18n.TXTMOB_Security_of_Account_Balances}");
        f31846e.put("sn.eula-complaints", "{i18n.TXTMOB_Complaints_Policy}");
        f31846e.put("sn.poker-commission", "{i18n.TXTMOB_Our_Commission}");
        f31846e.put("sn.player-guide", "{i18n.TXTCLI_Player_Guide}");
        f31846e.put("sn.chest.opening", "{i18n.TXTCLI_Open_Chest}");
        f31846e.put("sn.chest.opening.game", "{i18n.TXTCLI_Open_Chest}");
        f31846e.put("sn.chests", "{i18n.TXTCLI_Chests}");
        f31846e.put("sn.tournament.tickets", "{i18n.TXTCLI_Tournament_Tickets}");
        f31846e.put("sn.mpc-issued", "{i18n.TXTCLI_CongratulationsX}");
        f31846e.put("sn.starsrewards.optin", "{i18n.TXTCLI_My_Stars} Opt In");
        f31846e.put("sn.starsrewards.info", "{i18n.TXTCLI_My_Stars} {i18n.TXTCLI_Information}");
        f31846e.put("sn.starsrewards.details", "{i18n.TXTCLI_My_Stars}");
        f31846e.put("sn.rmf", "{i18n.TXTCLI_Personal_details_required}");
        f31846e.put("sn.accept.eula", "{i18n.TXTMOB_Terms_of_Service}");
        f31846e.put("sn.pending.funds", "{i18n.TXTCLI_Pending_Funds}");
        f31846e.put("sn.cashier", "{i18n.TXTCLI_Cashier}");
        f31846e.put("sn.freemium", "{i18n.TXTCLI_Buy_Chips}");
        f31846e.put("sn.cashout", "{i18n.TXTCLI_Cash_Out}");
        f31846e.put("sn.deposit", "{i18n.TXTCLI_Deposit}");
        f31846e.put("sn.transaction-history", "{i18n.TXTCLI_Transaction_History}");
        f31846e.put("sn.balances", "{i18n.TXTCLI_Your_account_balance}");
        f31846e.put("sn.manage-currencies", "TXTWCL_Manage_Currencies}");
        f31846e.put("sn.rate-app-store", "{i18n.TXTMOB_Rate_PokerStars}");
        f31846e.put("sn.product-page", "");
        f31846e.put("sn.sports", "{i18n.TXTCLI_Sports");
        f31846e.put("sn.sports-a.z", "{i18n.TXTCLI_Sports");
        f31846e.put("sn.sports-your.bets", "{i18n.TXTCLI_Sports");
        f31846e.put("sn.pse", "{i18n.TXTCLI_Sports");
        f31846e.put("sn.vegas", "{i18n.TXTCLI_Vegas}");
        f31846e.put("sn.casino", "{i18n.TXTCLI_Casino}");
        f31846e.put("sn.social-casino", "{i18n.TXTCLI_Casino}");
        f31846e.put("sn.casino.lobbybar", "{i18n.TXTCLI_Casino}");
        f31846e.put("sn.casinoraces.lobby", "{i18n.casino_races}");
        f31846e.put("sn.casinoraces.myraces", "{i18n.casino_races}");
        f31846e.put("sn.casinoraces.completed", "{i18n.casino_races}");
        f31846e.put("sn.casinoraces.next", "{i18n.casino_races}");
        f31846e.put("sn.races-select-game", "{i18n.TXTACL_Pick_Your_Game}");
        f31846e.put("sn.poker", "{i18n.TXTCLI_Poker}");
        f31846e.put("sn.ice", "{i18n.TXTMOB_Challenges}");
        f31846e.put("sn.external-web-page", "");
        f31846e.put("sn.confirm-limits", "{i18n.TXTCLI_Approve_Responsible_Gaming_Lim_ELL}");
        f31846e.put("sn.weak-password", "{i18n.TXTCLI_New_Password}");
        f31846e.put("sn.odds", "{i18n.TXTCLI_Sports_Preferences}");
        f31846e.put("sn.the-deal", "{i18n.TXTCLI_The_Deal}");
        f31846e.put("sn.the-rail", "{i18n.TXTCLI_The_Rail}");
        f31846e.put("sn.aams", "{i18n.TXTCLI_AAMS_History}");
        f31846e.put("sn.seven-day-accu-buyin-limit", "{i18n.TXTCLI_7_day_Accumulated_Buy_In_Limit}");
        f31846e.put("sn.accumulated-buyin-limit", "{i18n.TXTCLI_Accumulated_Maximum_Gambling_L_ELL}");
        f31846e.put("sn.hand-playing-history", "{i18n.TXTCLI_Hand_History}");
        f31846e.put("sn.tourn-playing-history", "{i18n.TXTCLI_Tournament_History}");
        f31846e.put("sn.tourn-money", "{i18n.TXTCLI_Tournament_Money}");
        f31846e.put("sn.set-gaming-limits", "{i18n.TXTCLI_Set_gaming_limits}");
        f31846e.put("sn.menu-help", "{i18n.TXTCLI_Help}");
        f31846e.put("sn.settings-business-events", "Business Events");
        f31846e.put("sn.menu-history", "{i18n.TXTCLI_History}");
        f31846e.put("sn.menu-login-security", "{i18n.TXTMOB_Login_X_Security}");
        f31846e.put("sn.menu-personal-details", q.l() instanceof e ? "{i18n.TXTWCL_Personal_Details}" : "{i18n.TXTCLI_Account_Holder_Details}");
        f31846e.put("sn.menu-responsible-gaming", "{i18n.TXTCLI_Responsible_Gaming}");
        f31846e.put("sn.settings-general", "{i18n.TXTCLI_General}");
        f31846e.put("sn.settings-poker", "{i18n.TXTCLI_Poker}");
        f31846e.put("sn.settings-privacy", "{i18n.TXTCLI_Privacy}");
        f31846e.put("sn.settings-leaderboards", "{i18n.TXTCLI_Leader_Boards}");
        f31846e.put("sn.settings-app-information", "{i18n.TXTCLI_Information}");
        f31846e.put("sn.settings-announcements", "{i18n.TXTCLI_Announcements}");
        f31846e.put("sn.settings-run-it-twice", "{i18n.TXTCLI_Run_it_twice}");
        f31846e.put("sn.settings-betting-buttons", "Preset betting amounts");
        f31846e.put("sn.settings-time-bank", "{i18n.TXTCLI_Automatically_Trigger_the_Time_ELL}");
        f31846e.put("sn.tournament.detail", "{i18n.TXTCLI_Tournament}");
        f31846e.put("sn.tournament.info", "{i18n.TXTCLI_Information}");
        f31846e.put("sn.tournament.prizes", "{i18n.TXTCLI_Prizes}");
        f31846e.put("sn.tournament.prizeshorizontal", "{i18n.TXTCLI_Prizes}");
        f31846e.put("sn.tournament.rebuy", "{i18n.TXTCLI_Rebuy}");
        f31846e.put("sn.tournament.add-on", "{i18n.TXTCLI_Add_on}");
        f31846e.put("sn.tournament.blinds", "{i18n.TXTCLI_Blinds_Structure}");
        f31846e.put("sn.tournament.inplayvertical", "{i18n.TXTCLI_In_Play}");
        f31846e.put("sn.tournament.inplayhorizontal", "{i18n.TXTCLI_In_Play}");
        f31846e.put("sn.branded.lobby/wizard-results", "{i18n.TXTCLI_Filter_Results}");
        f31846e.put("sn.branded.lobby/search-mtt", "{i18n.TXTMOB_Search_Tournaments}");
        f31846e.put("sn.branded.filter", "{i18n.TXTCLI_Filters}");
        f31846e.put("sn.restrict-time-between-logins", "{i18n.TXTCLI_Restrict_Time_Between_Logins}");
        f31846e.put("sn.live_person", "{i18n.TXTCLI_Message_Us}");
        f31846e.put("sn.live_person_auth", "{i18n.TXTCLI_Message_Us}");
        f31846e.put("sn.contact.live-support", "{i18n.TXTCLI_Message_Us}");
        f31846e.put("sn.session-summary", "Session Summary");
        f31846e.put("sn.env-switch", "Setup");
        f31846e.put("sn.test-crash-reporting", "Test Crash Reporting");
        f31846e.put("sn.games-automation", "Casino Auto Testing");
    }

    private y6() {
    }

    private static void c(@NonNull v6 v6Var) {
        if (j.e(v6Var, f31845d)) {
            f31845d.put(v6Var.d(), v6Var);
        }
    }

    @NonNull
    public static y6 d() {
        return f31844c;
    }

    @NonNull
    public static String f(@Nullable String str) {
        if (p1.u(str)) {
            String str2 = f31846e.get(str);
            if (p1.u(str2)) {
                JsonObject jsonObject = new JsonObject();
                jsonObject.addProperty("d", str2);
                p.k(jsonObject, true, true);
                return p1.C(w1.z(jsonObject, "d"));
            }
        }
        return "";
    }

    @Nullable
    public static String g(@Nullable String str, @NonNull b bVar, @Nullable String str2) {
        if (p1.u(str2)) {
            return str2;
        }
        int i10 = a.f31847a[bVar.ordinal()];
        if (!(i10 == 1 || i10 == 2 || i10 == 3)) {
            if (i10 == 4 || i10 == 5) {
                return str;
            }
            j.f(false);
        }
        if (g0.F()) {
            return "@wide-screen-dialog";
        }
        return "@wide-screen-dialog-no-navigation-bar";
    }

    public static boolean h(@Nullable String str) {
        return str != null && str.startsWith("sn.");
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void i(JsonObject jsonObject, String str) {
        Fragment r10 = g3.r();
        if (r10 instanceof de.h) {
            u0.E(jsonObject, str);
        }
        i.j().g(r10, jsonObject);
    }

    @NonNull
    public static String k(@NonNull String str) {
        return str.replace("sn.", "");
    }

    public static void l(@NonNull String str, @NonNull b bVar, @Nullable String str2) {
        m(str, bVar, str2, false);
    }

    public static void m(@NonNull String str, @NonNull b bVar, @Nullable String str2, boolean z10) {
        boolean z11;
        boolean z12;
        Fragment r10 = g3.r();
        boolean z13 = r10 instanceof e7;
        boolean z14 = false;
        if (z10 || z13) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z11 && g0.D() && z13) {
            if (g0.D()) {
                bVar = b.MODAL;
            } else {
                bVar = b.DIALOG;
            }
        }
        JsonObject J = u0.J(str, bVar);
        if (!g0.F() || !p1.u(str2)) {
            z12 = false;
        } else {
            z12 = true;
        }
        if (z12 && (z13 || (r10 instanceof de.h))) {
            u0.E(J, str2);
        }
        if (z11 && z10 && !z13 && r10 != null && !(r10 instanceof de.h)) {
            z14 = true;
        }
        if (z14) {
            g3.f(r10, Navigator.AnimationType.SYMMETRIC, new w6(J, str2));
        } else {
            i.j().g(r10, J);
        }
    }

    @NonNull
    public static String n(@NonNull String str) {
        if (j.f(p1.u(str)) && !str.startsWith("sn.")) {
            str = "sn." + str;
        }
        return p1.C(str);
    }

    @Nullable
    public v6 e(@Nullable String str) {
        if (p1.u(str)) {
            return f31845d.get(str);
        }
        return null;
    }
}
