package se;

import com.plaid.internal.f;

public enum h1 {
    noError(0, ""),
    unknownError(-1, ""),
    sysErr(1, "Unknown system error"),
    inputErr(2, "Invalid input"),
    busyErr(3, "System is busy"),
    shutdownErr(4, "System is shutting down"),
    authErr(5, "Authentication failed"),
    nosessionErr(6, "Session is not found or has been closed"),
    obsoleteErr(7, "Selected game is no longer available"),
    sessionAithErr(8, "Session is not authenticated"),
    sessionClosedErr(9, "Session has been closed"),
    timeoutErr(10, "Request timed out"),
    gameinactionErr(11, "Selected game is being played already"),
    interruptedgameErr(12, "Selected game had been interrupted and should be restored first"),
    gameunavailable(13, "Requested game temporarily unavailable"),
    slotLimitExceeded(14, "Slot game limit is exceeded"),
    concurrLogin(15, "Concurrent login attempt"),
    requestHandHistory(16, "request hand history error"),
    invalidEmail(17, "Client email addess  is not validated"),
    handHistoryError(18, "Hand history request failed"),
    multiPlatformLogin(19, "User session has been closed by new log-in"),
    noCountry(20, "This Game is not available in your location"),
    incompatiblePlatform(21, "Unable to launch this game from your device"),
    requestIncompatiblePlatform(22, "You have an unfinished game on a different device"),
    otherFSBInProgress(23, "Only one Free Spins session can be played at a time"),
    IGTinterruptedgameErr(24, "There is an unfinished game of the same type on the %0 platform. Please complete the unfinished game first before you continue"),
    requestIncompatibleApp(25, "Cannot start another game because you are already playing a slot game"),
    requestUFGIncompatibleApp(26, "Cannot start another game because you have an unfinished game"),
    raceAlreadyPlaying(27, "You are already participating in a race. You can only be in one race at a time"),
    raceMaxPlayers(28, "The maximum number of players for this race has been reached"),
    raceRegistrationClosed(29, "Registration is now closed for the race"),
    racePlayAlreadyReg(30, "Player is already registered for the race"),
    raceRegNotOpen(31, "Something unexpected occurred and we cannot register you for this race at this time"),
    raceCancelled(32, "The race has been cancelled"),
    raceAborted(33, "The race is finished"),
    raceNotFound(34, "Something unexpected happened and we are unable to launch the race"),
    unabletoJoinErr(35, "You are currently playing %0. You must close the game before you can join your race."),
    raceFinished(36, "The race is finished"),
    userBanned(37, "You are banned by regulator"),
    raceLeaderPageNotFound(38, "An error occurred with your action"),
    hasplayothergame(39, "You can only play one game in a race at a time. Please close any open game window for this race first and select your new game for this race. If you see this error again, please wait for a few minutes and try again."),
    needToVerifyAccount(40, "We need to verify your account with your ID documents before you can play.<br/>Already sent us your ID details? We'll let you know as soon as they've been verified."),
    exhaustedDailyTime(41, "Please note that you have exhausted your daily playing time allowance and cannot participate in any new real money Poker or Casino games, nor place any wagers on virtual events, until after your session interval has been renewed."),
    exhaustedWeeklyTime(42, "Please note that you have exhausted your weekly playing time allowance and cannot participate in any new real money Poker or Casino games, nor place any wagers on virtual events, until after your session interval has been renewed."),
    exhaustedMonthlyTime(43, "Please note that you have exhausted your monthly playing time allowance and cannot participate in any new real money Poker or Casino games, nor place any wagers on virtual events, until after your session interval has been renewed."),
    promoBan(44, "you can't participate in Races at this time. You must have been registered for at least 30 days and be a verified player before you can participate in Races."),
    raceCountryRestriction(45, "We're sorry, the race you selected is not available to players registered in the country"),
    accessRestricted(46, "Your access has been restricted"),
    betExceedsLimit(47, "Bet exceeds Limit"),
    cannotAccess(48, "You cannot access another game"),
    noSessionLimitIsSet(49, "No Session limit is set by the player, player is prompted to set session limits"),
    loginToPlay(101, "Please log in to play a game"),
    cannotLaunchGame(102, "An unexpected error occurred and we were unable to launch your game"),
    loggedOnOtherDev(103, "We are unable log you in because you are already logged in on another device"),
    gamesBlocked(200, "Casino games are blocked on your Stars Account"),
    privilegesRevoked(209, "Your playing privileges have been revoked"),
    cannotConfirmLocation(210, "We are unable to confirm your current location"),
    emailNotValidated(211, "the Email address on file (%0) has not been validated"),
    searchStringTooShort(f.SDK_ASSET_ICON_OVERRIDE_VALUE, "Search string is too short"),
    accountSelfExclusion(300, "Your [#?AccountBrand#] Account is currently under self-exclusion"),
    selfImposedLimit(301, "Previously, you set a session limit to restrict your playing time. You have now reached that self-imposed limit"),
    dailySpendLimit(302, "You have reached your daily spend limit"),
    weeklySpendLimit(303, "You have reached your weekly spend limit"),
    monthlySpendLimit(304, "You have reached your monthly spend limit"),
    ukgc(10000, "UKGC Terms not accepted");
    
    private final String errMsg;
    private final int value;

    private h1(int i10, String str) {
        this.value = i10;
        this.errMsg = str;
    }

    public String getErrorMsg() {
        return this.errMsg;
    }

    public int getValue() {
        return this.value;
    }
}
