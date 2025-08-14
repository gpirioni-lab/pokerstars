package com.pokerstars.mppoker;

import com.pokerstars.mppoker.BuyInProvider;
import com.pokerstars.mppoker.GameManager;
import com.pokerstars.mppoker.HomeGamesProvider;
import com.pokerstars.mppoker.ListProvider;
import com.pokerstars.mppoker.Lobby;
import com.pokerstars.mppoker.ProgressivePlusProvider;
import com.pokerstars.mppoker.Settings;
import com.pokerstars.mppoker.TournamentProvider;
import java.math.BigInteger;

public class mppokerJNI {
    static {
        swig_module_init();
    }

    public static final native long BuyInProvider_Info_availChips_get(long j10, BuyInProvider.Info info);

    public static final native void BuyInProvider_Info_availChips_set(long j10, BuyInProvider.Info info, long j11);

    public static final native long BuyInProvider_Info_balances_get(long j10, BuyInProvider.Info info);

    public static final native void BuyInProvider_Info_balances_set(long j10, BuyInProvider.Info info, long j11, VectorCurrencyBalance vectorCurrencyBalance);

    public static final native int BuyInProvider_Info_buyInMoneyInfo_get(long j10, BuyInProvider.Info info);

    public static final native void BuyInProvider_Info_buyInMoneyInfo_set(long j10, BuyInProvider.Info info, int i10);

    public static final native boolean BuyInProvider_Info_canBuyIn_get(long j10, BuyInProvider.Info info);

    public static final native void BuyInProvider_Info_canBuyIn_set(long j10, BuyInProvider.Info info, boolean z10);

    public static final native boolean BuyInProvider_Info_canLeave_get(long j10, BuyInProvider.Info info);

    public static final native void BuyInProvider_Info_canLeave_set(long j10, BuyInProvider.Info info, boolean z10);

    public static final native int BuyInProvider_Info_chipsQuantum_get(long j10, BuyInProvider.Info info);

    public static final native void BuyInProvider_Info_chipsQuantum_set(long j10, BuyInProvider.Info info, int i10);

    public static final native long BuyInProvider_Info_defaultBuyIn_get(long j10, BuyInProvider.Info info);

    public static final native void BuyInProvider_Info_defaultBuyIn_set(long j10, BuyInProvider.Info info, long j11);

    public static final native boolean BuyInProvider_Info_hasTicket_get(long j10, BuyInProvider.Info info);

    public static final native void BuyInProvider_Info_hasTicket_set(long j10, BuyInProvider.Info info, boolean z10);

    public static final native boolean BuyInProvider_Info_isFPP_get(long j10, BuyInProvider.Info info);

    public static final native void BuyInProvider_Info_isFPP_set(long j10, BuyInProvider.Info info, boolean z10);

    public static final native long BuyInProvider_Info_maxBuyIn_get(long j10, BuyInProvider.Info info);

    public static final native void BuyInProvider_Info_maxBuyIn_set(long j10, BuyInProvider.Info info, long j11);

    public static final native long BuyInProvider_Info_minBuyIn_get(long j10, BuyInProvider.Info info);

    public static final native void BuyInProvider_Info_minBuyIn_set(long j10, BuyInProvider.Info info, long j11);

    public static final native boolean BuyInProvider_Info_needTicket_get(long j10, BuyInProvider.Info info);

    public static final native void BuyInProvider_Info_needTicket_set(long j10, BuyInProvider.Info info, boolean z10);

    public static final native long BuyInProvider_Info_placeInList_get(long j10, BuyInProvider.Info info);

    public static final native void BuyInProvider_Info_placeInList_set(long j10, BuyInProvider.Info info, long j11);

    public static final native String BuyInProvider_Info_preBuyInMessage_get(long j10, BuyInProvider.Info info);

    public static final native void BuyInProvider_Info_preBuyInMessage_set(long j10, BuyInProvider.Info info, String str);

    public static final native long BuyInProvider_Info_ratHoleInSec_get(long j10, BuyInProvider.Info info);

    public static final native void BuyInProvider_Info_ratHoleInSec_set(long j10, BuyInProvider.Info info, long j11);

    public static final native int BuyInProvider_Info_tMoneyBalance_get(long j10, BuyInProvider.Info info);

    public static final native void BuyInProvider_Info_tMoneyBalance_set(long j10, BuyInProvider.Info info, int i10);

    public static final native long BuyInProvider_buyIn(long j10, BuyInProvider buyInProvider, long j11, String str);

    public static final native void BuyInProvider_change_ownership(BuyInProvider buyInProvider, long j10, boolean z10);

    public static final native void BuyInProvider_director_connect(BuyInProvider buyInProvider, long j10, boolean z10, boolean z11);

    public static final native String BuyInProvider_getExternalMiniGameUrlTag(long j10, BuyInProvider buyInProvider);

    public static final native long BuyInProvider_getGameItem(long j10, BuyInProvider buyInProvider);

    public static final native long BuyInProvider_getInfo(long j10, BuyInProvider buyInProvider);

    public static final native boolean BuyInProvider_isInfoReady(long j10, BuyInProvider buyInProvider);

    public static final native long BuyInProvider_leave(long j10, BuyInProvider buyInProvider);

    public static final native void BuyInProvider_onBuyIn(long j10, BuyInProvider buyInProvider, long j11, String str);

    public static final native void BuyInProvider_onBuyInError(long j10, BuyInProvider buyInProvider, long j11, Error error);

    public static final native void BuyInProvider_onBuyInErrorSwigExplicitBuyInProvider(long j10, BuyInProvider buyInProvider, long j11, Error error);

    public static final native void BuyInProvider_onBuyInSwigExplicitBuyInProvider(long j10, BuyInProvider buyInProvider, long j11, String str);

    public static final native void BuyInProvider_onExternalMiniGameUrlTagUpdated(long j10, BuyInProvider buyInProvider);

    public static final native void BuyInProvider_onExternalMiniGameUrlTagUpdatedSwigExplicitBuyInProvider(long j10, BuyInProvider buyInProvider);

    public static final native void BuyInProvider_onInfoUpdated(long j10, BuyInProvider buyInProvider);

    public static final native void BuyInProvider_onInfoUpdatedSwigExplicitBuyInProvider(long j10, BuyInProvider buyInProvider);

    public static final native void BuyInProvider_onLeave(long j10, BuyInProvider buyInProvider, long j11);

    public static final native void BuyInProvider_onLeaveError(long j10, BuyInProvider buyInProvider, long j11, Error error);

    public static final native void BuyInProvider_onLeaveErrorSwigExplicitBuyInProvider(long j10, BuyInProvider buyInProvider, long j11, Error error);

    public static final native void BuyInProvider_onLeaveSwigExplicitBuyInProvider(long j10, BuyInProvider buyInProvider, long j11);

    public static final native void BuyInProvider_onStartError(long j10, BuyInProvider buyInProvider, long j11, Error error);

    public static final native void BuyInProvider_onStartErrorSwigExplicitBuyInProvider(long j10, BuyInProvider buyInProvider, long j11, Error error);

    public static final native void BuyInProvider_onTableSeated(long j10, BuyInProvider buyInProvider);

    public static final native void BuyInProvider_onTableSeatedSwigExplicitBuyInProvider(long j10, BuyInProvider buyInProvider);

    public static final native void BuyInProvider_restartBuyin(long j10, BuyInProvider buyInProvider);

    public static final native long CurrencyBalance_chips_get(long j10, CurrencyBalance currencyBalance);

    public static final native void CurrencyBalance_chips_set(long j10, CurrencyBalance currencyBalance, long j11);

    public static final native String CurrencyBalance_currency_get(long j10, CurrencyBalance currencyBalance);

    public static final native void CurrencyBalance_currency_set(long j10, CurrencyBalance currencyBalance, String str);

    public static final native boolean Engine_handlePokerURL(String str);

    public static final native boolean Engine_start__SWIG_0(String str);

    public static final native boolean Engine_start__SWIG_1();

    public static final native void Engine_stop();

    public static final native short Error_code_get(long j10, Error error);

    public static final native void Error_code_set(long j10, Error error, short s10);

    public static final native boolean Error_getActionRequired(long j10, Error error);

    public static final native short Error_getErrCode(long j10, Error error);

    public static final native String Error_getErrStr(long j10, Error error);

    public static final native String Error_getErrTitle(long j10, Error error);

    public static final native long Error_getRequestId(long j10, Error error);

    public static final native String Error_message_get(long j10, Error error);

    public static final native void Error_message_set(long j10, Error error, String str);

    public static final native long Error_request_get(long j10, Error error);

    public static final native void Error_request_set(long j10, Error error, long j11);

    public static final native String Error_title_get(long j10, Error error);

    public static final native void Error_title_set(long j10, Error error, String str);

    public static final native long GameItem_amountOnHead_get(long j10, GameItem gameItem);

    public static final native void GameItem_amountOnHead_set(long j10, GameItem gameItem, long j11);

    public static final native long GameItem_ante_get(long j10, GameItem gameItem);

    public static final native void GameItem_ante_set(long j10, GameItem gameItem, long j11);

    public static final native boolean GameItem_areContentsTheSame(long j10, GameItem gameItem, long j11, GameItem gameItem2);

    public static final native boolean GameItem_areItemsTheSame(long j10, GameItem gameItem, long j11, GameItem gameItem2);

    public static final native long GameItem_awards_get(long j10, GameItem gameItem);

    public static final native void GameItem_awards_set(long j10, GameItem gameItem, long j11, VectorTournAward vectorTournAward);

    public static final native long GameItem_blinds_get(long j10, GameItem gameItem);

    public static final native void GameItem_blinds_set(long j10, GameItem gameItem, long j11, VectorInt64 vectorInt64);

    public static final native long GameItem_bounty_get(long j10, GameItem gameItem);

    public static final native void GameItem_bounty_set(long j10, GameItem gameItem, long j11);

    public static final native int GameItem_buyInType_get(long j10, GameItem gameItem);

    public static final native void GameItem_buyInType_set(long j10, GameItem gameItem, int i10);

    public static final native long GameItem_cap_get(long j10, GameItem gameItem);

    public static final native void GameItem_cap_set(long j10, GameItem gameItem, long j11);

    public static final native long GameItem_clubId_get(long j10, GameItem gameItem);

    public static final native void GameItem_clubId_set(long j10, GameItem gameItem, long j11);

    public static final native String GameItem_currency_get(long j10, GameItem gameItem);

    public static final native void GameItem_currency_set(long j10, GameItem gameItem, String str);

    public static final native String GameItem_customSpeedName_get(long j10, GameItem gameItem);

    public static final native void GameItem_customSpeedName_set(long j10, GameItem gameItem, String str);

    public static final native boolean GameItem_enabled_get(long j10, GameItem gameItem);

    public static final native void GameItem_enabled_set(long j10, GameItem gameItem, boolean z10);

    public static final native long GameItem_entrants_get(long j10, GameItem gameItem);

    public static final native void GameItem_entrants_set(long j10, GameItem gameItem, long j11);

    public static final native long GameItem_fppBuyIn_get(long j10, GameItem gameItem);

    public static final native void GameItem_fppBuyIn_set(long j10, GameItem gameItem, long j11);

    public static final native String GameItem_gameTypeName_get(long j10, GameItem gameItem);

    public static final native void GameItem_gameTypeName_set(long j10, GameItem gameItem, String str);

    public static final native int GameItem_gameType_get(long j10, GameItem gameItem);

    public static final native void GameItem_gameType_set(long j10, GameItem gameItem, int i10);

    public static final native int GameItem_handType_get(long j10, GameItem gameItem);

    public static final native void GameItem_handType_set(long j10, GameItem gameItem, int i10);

    public static final native boolean GameItem_hasVideoChat_get(long j10, GameItem gameItem);

    public static final native void GameItem_hasVideoChat_set(long j10, GameItem gameItem, boolean z10);

    public static final native long GameItem_hiBet_get(long j10, GameItem gameItem);

    public static final native void GameItem_hiBet_set(long j10, GameItem gameItem, long j11);

    public static final native boolean GameItem_isButtonBlind_get(long j10, GameItem gameItem);

    public static final native void GameItem_isButtonBlind_set(long j10, GameItem gameItem, boolean z10);

    public static final native boolean GameItem_isEarlyBird_get(long j10, GameItem gameItem);

    public static final native void GameItem_isEarlyBird_set(long j10, GameItem gameItem, boolean z10);

    public static final native boolean GameItem_isHiLo_get(long j10, GameItem gameItem);

    public static final native void GameItem_isHiLo_set(long j10, GameItem gameItem, boolean z10);

    public static final native boolean GameItem_isPlayMoney_get(long j10, GameItem gameItem);

    public static final native void GameItem_isPlayMoney_set(long j10, GameItem gameItem, boolean z10);

    public static final native boolean GameItem_isPoolBlocked_get(long j10, GameItem gameItem);

    public static final native void GameItem_isPoolBlocked_set(long j10, GameItem gameItem, boolean z10);

    public static final native boolean GameItem_isPwdProtected_get(long j10, GameItem gameItem);

    public static final native void GameItem_isPwdProtected_set(long j10, GameItem gameItem, boolean z10);

    public static final native boolean GameItem_isRegistrationOpen_get(long j10, GameItem gameItem);

    public static final native void GameItem_isRegistrationOpen_set(long j10, GameItem gameItem, boolean z10);

    public static final native boolean GameItem_isRestricted_get(long j10, GameItem gameItem);

    public static final native void GameItem_isRestricted_set(long j10, GameItem gameItem, boolean z10);

    public static final native boolean GameItem_isStealth_get(long j10, GameItem gameItem);

    public static final native void GameItem_isStealth_set(long j10, GameItem gameItem, boolean z10);

    public static final native boolean GameItem_isUserRegistered_get(long j10, GameItem gameItem);

    public static final native void GameItem_isUserRegistered_set(long j10, GameItem gameItem, boolean z10);

    public static final native boolean GameItem_isZoom_get(long j10, GameItem gameItem);

    public static final native void GameItem_isZoom_set(long j10, GameItem gameItem, boolean z10);

    public static final native long GameItem_lastEntryTime_get(long j10, GameItem gameItem);

    public static final native void GameItem_lastEntryTime_set(long j10, GameItem gameItem, long j11);

    public static final native long GameItem_lateRegEnds_get(long j10, GameItem gameItem);

    public static final native void GameItem_lateRegEnds_set(long j10, GameItem gameItem, long j11);

    public static final native long GameItem_loBet_get(long j10, GameItem gameItem);

    public static final native void GameItem_loBet_set(long j10, GameItem gameItem, long j11);

    public static final native long GameItem_maxBuyIn_get(long j10, GameItem gameItem);

    public static final native void GameItem_maxBuyIn_set(long j10, GameItem gameItem, long j11);

    public static final native long GameItem_maxPayout_get(long j10, GameItem gameItem);

    public static final native void GameItem_maxPayout_set(long j10, GameItem gameItem, long j11);

    public static final native short GameItem_maxPerTable_get(long j10, GameItem gameItem);

    public static final native void GameItem_maxPerTable_set(long j10, GameItem gameItem, short s10);

    public static final native long GameItem_maxPlayers_get(long j10, GameItem gameItem);

    public static final native void GameItem_maxPlayers_set(long j10, GameItem gameItem, long j11);

    public static final native long GameItem_maxWinToDisplay_get(long j10, GameItem gameItem);

    public static final native void GameItem_maxWinToDisplay_set(long j10, GameItem gameItem, long j11);

    public static final native long GameItem_minBuyIn_get(long j10, GameItem gameItem);

    public static final native void GameItem_minBuyIn_set(long j10, GameItem gameItem, long j11);

    public static final native short GameItem_minPerTable_get(long j10, GameItem gameItem);

    public static final native void GameItem_minPerTable_set(long j10, GameItem gameItem, short s10);

    public static final native long GameItem_minPlayers_get(long j10, GameItem gameItem);

    public static final native void GameItem_minPlayers_set(long j10, GameItem gameItem, long j11);

    public static final native String GameItem_mobileName_get(long j10, GameItem gameItem);

    public static final native void GameItem_mobileName_set(long j10, GameItem gameItem, String str);

    public static final native String GameItem_name_get(long j10, GameItem gameItem);

    public static final native void GameItem_name_set(long j10, GameItem gameItem, String str);

    public static final native int GameItem_numReentries_get(long j10, GameItem gameItem);

    public static final native void GameItem_numReentries_set(long j10, GameItem gameItem, int i10);

    public static final native int GameItem_potStructure_get(long j10, GameItem gameItem);

    public static final native void GameItem_potStructure_set(long j10, GameItem gameItem, int i10);

    public static final native BigInteger GameItem_primaryId_get(long j10, GameItem gameItem);

    public static final native void GameItem_primaryId_set(long j10, GameItem gameItem, BigInteger bigInteger);

    public static final native long GameItem_prizePool_get(long j10, GameItem gameItem);

    public static final native void GameItem_prizePool_set(long j10, GameItem gameItem, long j11);

    public static final native int GameItem_prizeUnit_get(long j10, GameItem gameItem);

    public static final native void GameItem_prizeUnit_set(long j10, GameItem gameItem, int i10);

    public static final native boolean GameItem_progressiveKnockout_get(long j10, GameItem gameItem);

    public static final native void GameItem_progressiveKnockout_set(long j10, GameItem gameItem, boolean z10);

    public static final native long GameItem_rake_get(long j10, GameItem gameItem);

    public static final native void GameItem_rake_set(long j10, GameItem gameItem, long j11);

    public static final native String GameItem_sagPromoBuyInAmount_get(long j10, GameItem gameItem);

    public static final native void GameItem_sagPromoBuyInAmount_set(long j10, GameItem gameItem, String str);

    public static final native String GameItem_sagPromoDescr_get(long j10, GameItem gameItem);

    public static final native void GameItem_sagPromoDescr_set(long j10, GameItem gameItem, String str);

    public static final native String GameItem_sagPromoPayoutAmount_get(long j10, GameItem gameItem);

    public static final native void GameItem_sagPromoPayoutAmount_set(long j10, GameItem gameItem, String str);

    public static final native String GameItem_sagPromoPayoutText_get(long j10, GameItem gameItem);

    public static final native void GameItem_sagPromoPayoutText_set(long j10, GameItem gameItem, String str);

    public static final native String GameItem_sagPromoPrizePoolDescr_get(long j10, GameItem gameItem);

    public static final native void GameItem_sagPromoPrizePoolDescr_set(long j10, GameItem gameItem, String str);

    public static final native String GameItem_sagPromoSpeed_get(long j10, GameItem gameItem);

    public static final native void GameItem_sagPromoSpeed_set(long j10, GameItem gameItem, String str);

    public static final native BigInteger GameItem_satelliteTargetId_get(long j10, GameItem gameItem);

    public static final native void GameItem_satelliteTargetId_set(long j10, GameItem gameItem, BigInteger bigInteger);

    public static final native String GameItem_satelliteTargetName_get(long j10, GameItem gameItem);

    public static final native void GameItem_satelliteTargetName_set(long j10, GameItem gameItem, String str);

    public static final native long GameItem_secondaryId_get(long j10, GameItem gameItem);

    public static final native void GameItem_secondaryId_set(long j10, GameItem gameItem, long j11);

    public static final native int GameItem_speed_get(long j10, GameItem gameItem);

    public static final native void GameItem_speed_set(long j10, GameItem gameItem, int i10);

    public static final native int GameItem_startDelayMinutes_get(long j10, GameItem gameItem);

    public static final native void GameItem_startDelayMinutes_set(long j10, GameItem gameItem, int i10);

    public static final native long GameItem_startTime_get(long j10, GameItem gameItem);

    public static final native void GameItem_startTime_set(long j10, GameItem gameItem, long j11);

    public static final native long GameItem_targetTournEntryNum_get(long j10, GameItem gameItem);

    public static final native void GameItem_targetTournEntryNum_set(long j10, GameItem gameItem, long j11);

    public static final native long GameItem_ticketNames_get(long j10, GameItem gameItem);

    public static final native void GameItem_ticketNames_set(long j10, GameItem gameItem, long j11, VectorString vectorString);

    public static final native String GameItem_toString(long j10, GameItem gameItem);

    public static final native String GameItem_tournGroupNameStr_get(long j10, GameItem gameItem);

    public static final native void GameItem_tournGroupNameStr_set(long j10, GameItem gameItem, String str);

    public static final native int GameItem_tournGroup_get(long j10, GameItem gameItem);

    public static final native void GameItem_tournGroup_set(long j10, GameItem gameItem, int i10);

    public static final native int GameItem_tournStatus_get(long j10, GameItem gameItem);

    public static final native void GameItem_tournStatus_set(long j10, GameItem gameItem, int i10);

    public static final native long GameItem_tournVariantFlags_get(long j10, GameItem gameItem);

    public static final native void GameItem_tournVariantFlags_set(long j10, GameItem gameItem, long j11);

    public static final native BigInteger GameItem_tournamentId_get(long j10, GameItem gameItem);

    public static final native void GameItem_tournamentId_set(long j10, GameItem gameItem, BigInteger bigInteger);

    public static final native int GameItem_type_get(long j10, GameItem gameItem);

    public static final native void GameItem_type_set(long j10, GameItem gameItem, int i10);

    public static final native boolean GameItem_userHasTicket_get(long j10, GameItem gameItem);

    public static final native void GameItem_userHasTicket_set(long j10, GameItem gameItem, boolean z10);

    public static final native long GameItem_variableAntes_get(long j10, GameItem gameItem);

    public static final native void GameItem_variableAntes_set(long j10, GameItem gameItem, long j11, VectorInt64 vectorInt64);

    public static final native int GameManager_Card_rank_get(long j10, GameManager.Card card);

    public static final native void GameManager_Card_rank_set(long j10, GameManager.Card card, int i10);

    public static final native int GameManager_Card_state_get(long j10, GameManager.Card card);

    public static final native void GameManager_Card_state_set(long j10, GameManager.Card card, int i10);

    public static final native int GameManager_Card_suit_get(long j10, GameManager.Card card);

    public static final native void GameManager_Card_suit_set(long j10, GameManager.Card card, int i10);

    public static final native void GameManager_Listener_change_ownership(GameManager.Listener listener, long j10, boolean z10);

    public static final native void GameManager_Listener_director_connect(GameManager.Listener listener, long j10, boolean z10, boolean z11);

    public static final native void GameManager_Listener_onExternalMiniGameUrlTagUpdated(long j10, GameManager.Listener listener, long j11);

    public static final native void GameManager_Listener_onExternalMiniGameUrlTagUpdatedSwigExplicitListener(long j10, GameManager.Listener listener, long j11);

    public static final native void GameManager_Listener_onGamblingTestRequested(long j10, GameManager.Listener listener);

    public static final native void GameManager_Listener_onGamblingTestRequestedSwigExplicitListener(long j10, GameManager.Listener listener);

    public static final native void GameManager_Listener_onGameActionRequired(long j10, GameManager.Listener listener, long j11, boolean z10);

    public static final native void GameManager_Listener_onGameActionRequiredSwigExplicitListener(long j10, GameManager.Listener listener, long j11, boolean z10);

    public static final native void GameManager_Listener_onGameAddOnOpen(long j10, GameManager.Listener listener, long j11, boolean z10);

    public static final native void GameManager_Listener_onGameAddOnOpenSwigExplicitListener(long j10, GameManager.Listener listener, long j11, boolean z10);

    public static final native void GameManager_Listener_onGameAddStacksOpen(long j10, GameManager.Listener listener, long j11, boolean z10);

    public static final native void GameManager_Listener_onGameAddStacksOpenSwigExplicitListener(long j10, GameManager.Listener listener, long j11, boolean z10);

    public static final native void GameManager_Listener_onGameCardsUpdated(long j10, GameManager.Listener listener, long j11, byte b10, long j12, VectorGameManagerCard vectorGameManagerCard);

    public static final native void GameManager_Listener_onGameCardsUpdatedSwigExplicitListener(long j10, GameManager.Listener listener, long j11, byte b10, long j12, VectorGameManagerCard vectorGameManagerCard);

    public static final native void GameManager_Listener_onGameClosed(long j10, GameManager.Listener listener, long j11);

    public static final native void GameManager_Listener_onGameClosedSwigExplicitListener(long j10, GameManager.Listener listener, long j11);

    public static final native void GameManager_Listener_onGameHideMessage(long j10, GameManager.Listener listener, long j11, long j12);

    public static final native void GameManager_Listener_onGameHideMessageSwigExplicitListener(long j10, GameManager.Listener listener, long j11, long j12);

    public static final native void GameManager_Listener_onGameItemUpdated(long j10, GameManager.Listener listener, long j11);

    public static final native void GameManager_Listener_onGameItemUpdatedSwigExplicitListener(long j10, GameManager.Listener listener, long j11);

    public static final native void GameManager_Listener_onGameOptionalThemesUpdated(long j10, GameManager.Listener listener, long j11);

    public static final native void GameManager_Listener_onGameOptionalThemesUpdatedSwigExplicitListener(long j10, GameManager.Listener listener, long j11);

    public static final native void GameManager_Listener_onGameRebuyOpen(long j10, GameManager.Listener listener, long j11, boolean z10);

    public static final native void GameManager_Listener_onGameRebuyOpenSwigExplicitListener(long j10, GameManager.Listener listener, long j11, boolean z10);

    public static final native void GameManager_Listener_onGameShowMessage(long j10, GameManager.Listener listener, long j11, long j12, GameManager.Message message);

    public static final native void GameManager_Listener_onGameShowMessageSwigExplicitListener(long j10, GameManager.Listener listener, long j11, long j12, GameManager.Message message);

    public static final native void GameManager_Listener_onGameShowdownRound(long j10, GameManager.Listener listener, long j11, boolean z10);

    public static final native void GameManager_Listener_onGameShowdownRoundSwigExplicitListener(long j10, GameManager.Listener listener, long j11, boolean z10);

    public static final native void GameManager_Listener_onGameTableBuyIn(long j10, GameManager.Listener listener, long j11, String str, boolean z10);

    public static final native void GameManager_Listener_onGameTableBuyInSwigExplicitListener(long j10, GameManager.Listener listener, long j11, String str, boolean z10);

    public static final native void GameManager_Listener_onGameUpdateMessage(long j10, GameManager.Listener listener, long j11, long j12, GameManager.Message message);

    public static final native void GameManager_Listener_onGameUpdateMessageSwigExplicitListener(long j10, GameManager.Listener listener, long j11, long j12, GameManager.Message message);

    public static final native void GameManager_Listener_onGeoLocationSitOut(long j10, GameManager.Listener listener, int i10, String str);

    public static final native void GameManager_Listener_onGeoLocationSitOutSwigExplicitListener(long j10, GameManager.Listener listener, int i10, String str);

    public static final native void GameManager_Listener_onLowFPSRequested(long j10, GameManager.Listener listener);

    public static final native void GameManager_Listener_onLowFPSRequestedSwigExplicitListener(long j10, GameManager.Listener listener);

    public static final native void GameManager_Listener_onResponsibleGamingRequested(long j10, GameManager.Listener listener);

    public static final native void GameManager_Listener_onResponsibleGamingRequestedSwigExplicitListener(long j10, GameManager.Listener listener);

    public static final native void GameManager_Listener_onSelfExclusionRequested(long j10, GameManager.Listener listener);

    public static final native void GameManager_Listener_onSelfExclusionRequestedSwigExplicitListener(long j10, GameManager.Listener listener);

    public static final native void GameManager_Listener_onSideGameUpdated(long j10, GameManager.Listener listener, long j11, boolean z10, boolean z11, String str, String str2, int i10, int i11);

    public static final native void GameManager_Listener_onSideGameUpdatedSwigExplicitListener(long j10, GameManager.Listener listener, long j11, boolean z10, boolean z11, String str, String str2, int i10, int i11);

    public static final native void GameManager_Listener_onUserActionReported(long j10, GameManager.Listener listener, long j11, String str, String str2, String str3, long j12);

    public static final native void GameManager_Listener_onUserActionReportedSwigExplicitListener(long j10, GameManager.Listener listener, long j11, String str, String str2, String str3, long j12);

    public static final native int GameManager_MessageAction_actionId_get(long j10, GameManager.MessageAction messageAction);

    public static final native void GameManager_MessageAction_actionId_set(long j10, GameManager.MessageAction messageAction, int i10);

    public static final native String GameManager_MessageAction_title_get(long j10, GameManager.MessageAction messageAction);

    public static final native void GameManager_MessageAction_title_set(long j10, GameManager.MessageAction messageAction, String str);

    public static final native long GameManager_Message_actions_get(long j10, GameManager.Message message);

    public static final native void GameManager_Message_actions_set(long j10, GameManager.Message message, long j11, VectorMessageAction vectorMessageAction);

    public static final native long GameManager_Message_expiresAt_get(long j10, GameManager.Message message);

    public static final native void GameManager_Message_expiresAt_set(long j10, GameManager.Message message, long j11);

    public static final native long GameManager_Message_messageId_get(long j10, GameManager.Message message);

    public static final native void GameManager_Message_messageId_set(long j10, GameManager.Message message, long j11);

    public static final native long GameManager_Message_texts_get(long j10, GameManager.Message message);

    public static final native void GameManager_Message_texts_set(long j10, GameManager.Message message, long j11, VectorString vectorString);

    public static final native long GameManager_Message_tournPlace_get(long j10, GameManager.Message message);

    public static final native void GameManager_Message_tournPlace_set(long j10, GameManager.Message message, long j11);

    public static final native int GameManager_Message_type_get(long j10, GameManager.Message message);

    public static final native void GameManager_Message_type_set(long j10, GameManager.Message message, int i10);

    public static final native void GameManager_addChips(long j10);

    public static final native void GameManager_addOn(long j10);

    public static final native void GameManager_addStacks(long j10);

    public static final native void GameManager_closeGame(long j10, boolean z10);

    public static final native void GameManager_dismissGameMessage(long j10, long j11, int i10);

    public static final native void GameManager_enableOptionalThemes(long j10, boolean z10);

    public static final native long GameManager_findGame(String str, boolean z10);

    public static final native String GameManager_getExternalMiniGameUrlTag(long j10);

    public static final native long GameManager_getGameItem(long j10);

    public static final native String GameManager_getGameTournamentDesc(long j10);

    public static final native long GameManager_getGames();

    public static final native boolean GameManager_hasOptionalThemes(long j10);

    public static final native boolean GameManager_isAddOnOpen(long j10);

    public static final native boolean GameManager_isAddStackOpen(long j10);

    public static final native boolean GameManager_isGameItemReady(long j10);

    public static final native boolean GameManager_isInteractive(long j10);

    public static final native boolean GameManager_isOptionalThemesEnabled(long j10);

    public static final native boolean GameManager_isPortraitThemeSupported(String str);

    public static final native boolean GameManager_isRebuyOpen(long j10);

    public static final native void GameManager_rebuy(long j10);

    public static final native void GameManager_setSoundVolume(long j10, float f10);

    public static final native void GameManager_showTournDealError(long j10, short s10, String str, String str2);

    public static final native void GameManager_sideGameToggle(long j10);

    public static final native boolean HomeGamesProvider_HgClubInfo_canLeave_get(long j10, HomeGamesProvider.HgClubInfo hgClubInfo);

    public static final native void HomeGamesProvider_HgClubInfo_canLeave_set(long j10, HomeGamesProvider.HgClubInfo hgClubInfo, boolean z10);

    public static final native String HomeGamesProvider_HgClubInfo_clubColor_get(long j10, HomeGamesProvider.HgClubInfo hgClubInfo);

    public static final native void HomeGamesProvider_HgClubInfo_clubColor_set(long j10, HomeGamesProvider.HgClubInfo hgClubInfo, String str);

    public static final native long HomeGamesProvider_HgClubInfo_clubId_get(long j10, HomeGamesProvider.HgClubInfo hgClubInfo);

    public static final native void HomeGamesProvider_HgClubInfo_clubId_set(long j10, HomeGamesProvider.HgClubInfo hgClubInfo, long j11);

    public static final native long HomeGamesProvider_HgClubInfo_clubImageId_get(long j10, HomeGamesProvider.HgClubInfo hgClubInfo);

    public static final native void HomeGamesProvider_HgClubInfo_clubImageId_set(long j10, HomeGamesProvider.HgClubInfo hgClubInfo, long j11);

    public static final native String HomeGamesProvider_HgClubInfo_clubName_get(long j10, HomeGamesProvider.HgClubInfo hgClubInfo);

    public static final native void HomeGamesProvider_HgClubInfo_clubName_set(long j10, HomeGamesProvider.HgClubInfo hgClubInfo, String str);

    public static final native boolean HomeGamesProvider_HgClubInfo_favoriteClub_get(long j10, HomeGamesProvider.HgClubInfo hgClubInfo);

    public static final native void HomeGamesProvider_HgClubInfo_favoriteClub_set(long j10, HomeGamesProvider.HgClubInfo hgClubInfo, boolean z10);

    public static final native long HomeGamesProvider_HgClubInfo_nbMembers_get(long j10, HomeGamesProvider.HgClubInfo hgClubInfo);

    public static final native void HomeGamesProvider_HgClubInfo_nbMembers_set(long j10, HomeGamesProvider.HgClubInfo hgClubInfo, long j11);

    public static final native int HomeGamesProvider_HgClubInfo_roleForUser_get(long j10, HomeGamesProvider.HgClubInfo hgClubInfo);

    public static final native void HomeGamesProvider_HgClubInfo_roleForUser_set(long j10, HomeGamesProvider.HgClubInfo hgClubInfo, int i10);

    public static final native void HomeGamesProvider_change_ownership(HomeGamesProvider homeGamesProvider, long j10, boolean z10);

    public static final native void HomeGamesProvider_director_connect(HomeGamesProvider homeGamesProvider, long j10, boolean z10, boolean z11);

    public static final native long HomeGamesProvider_getClubInfo(long j10, HomeGamesProvider homeGamesProvider);

    public static final native long HomeGamesProvider_joinHomeClub(long j10, HomeGamesProvider homeGamesProvider, long j11, String str, String str2);

    public static final native long HomeGamesProvider_leaveHomeClub(long j10, HomeGamesProvider homeGamesProvider, long j11);

    public static final native void HomeGamesProvider_onJoinHomeClub(long j10, HomeGamesProvider homeGamesProvider, long j11);

    public static final native void HomeGamesProvider_onJoinHomeClubError(long j10, HomeGamesProvider homeGamesProvider, long j11, Error error);

    public static final native void HomeGamesProvider_onJoinHomeClubErrorSwigExplicitHomeGamesProvider(long j10, HomeGamesProvider homeGamesProvider, long j11, Error error);

    public static final native void HomeGamesProvider_onJoinHomeClubSwigExplicitHomeGamesProvider(long j10, HomeGamesProvider homeGamesProvider, long j11);

    public static final native void HomeGamesProvider_onLeaveHomeClub(long j10, HomeGamesProvider homeGamesProvider, long j11);

    public static final native void HomeGamesProvider_onLeaveHomeClubError(long j10, HomeGamesProvider homeGamesProvider, long j11, Error error);

    public static final native void HomeGamesProvider_onLeaveHomeClubErrorSwigExplicitHomeGamesProvider(long j10, HomeGamesProvider homeGamesProvider, long j11, Error error);

    public static final native void HomeGamesProvider_onLeaveHomeClubSwigExplicitHomeGamesProvider(long j10, HomeGamesProvider homeGamesProvider, long j11);

    public static final native void HomeGamesProvider_onUserClubsError(long j10, HomeGamesProvider homeGamesProvider, long j11, Error error);

    public static final native void HomeGamesProvider_onUserClubsErrorSwigExplicitHomeGamesProvider(long j10, HomeGamesProvider homeGamesProvider, long j11, Error error);

    public static final native void HomeGamesProvider_onUserClubsUpdated(long j10, HomeGamesProvider homeGamesProvider, long j11);

    public static final native void HomeGamesProvider_onUserClubsUpdatedSwigExplicitHomeGamesProvider(long j10, HomeGamesProvider homeGamesProvider, long j11);

    public static final native long HomeGamesProvider_requestUserClubs(long j10, HomeGamesProvider homeGamesProvider);

    public static final native void ListProvider_Filter_copyFrom(long j10, ListProvider.Filter filter, long j11, ListProvider.Filter filter2);

    public static final native void ListProvider_Filter_fromString(long j10, ListProvider.Filter filter, String str);

    public static final native long ListProvider_Filter_gameCategoryTypes_get(long j10, ListProvider.Filter filter);

    public static final native void ListProvider_Filter_gameCategoryTypes_set(long j10, ListProvider.Filter filter, long j11, VectorGameCategoryType vectorGameCategoryType);

    public static final native long ListProvider_Filter_gameSpeeds_get(long j10, ListProvider.Filter filter);

    public static final native void ListProvider_Filter_gameSpeeds_set(long j10, ListProvider.Filter filter, long j11, VectorTournSpeedTypes vectorTournSpeedTypes);

    public static final native long ListProvider_Filter_gameTypes_get(long j10, ListProvider.Filter filter);

    public static final native void ListProvider_Filter_gameTypes_set(long j10, ListProvider.Filter filter, long j11, VectorGameType vectorGameType);

    public static final native boolean ListProvider_Filter_ignoreEmptyFields_get(long j10, ListProvider.Filter filter);

    public static final native void ListProvider_Filter_ignoreEmptyFields_set(long j10, ListProvider.Filter filter, boolean z10);

    public static final native long ListProvider_Filter_maxBuyIn_get(long j10, ListProvider.Filter filter);

    public static final native void ListProvider_Filter_maxBuyIn_set(long j10, ListProvider.Filter filter, long j11);

    public static final native int ListProvider_Filter_maxNumberOfPlayers_get(long j10, ListProvider.Filter filter);

    public static final native void ListProvider_Filter_maxNumberOfPlayers_set(long j10, ListProvider.Filter filter, int i10);

    public static final native long ListProvider_Filter_maxTableSizeTypes_get(long j10, ListProvider.Filter filter);

    public static final native void ListProvider_Filter_maxTableSizeTypes_set(long j10, ListProvider.Filter filter, long j11, VectorMaxTableSizeType vectorMaxTableSizeType);

    public static final native long ListProvider_Filter_minBuyIn_get(long j10, ListProvider.Filter filter);

    public static final native void ListProvider_Filter_minBuyIn_set(long j10, ListProvider.Filter filter, long j11);

    public static final native int ListProvider_Filter_minNumberOfPlayers_get(long j10, ListProvider.Filter filter);

    public static final native void ListProvider_Filter_minNumberOfPlayers_set(long j10, ListProvider.Filter filter, int i10);

    public static final native long ListProvider_Filter_negateTournVariantTypes_get(long j10, ListProvider.Filter filter);

    public static final native void ListProvider_Filter_negateTournVariantTypes_set(long j10, ListProvider.Filter filter, long j11, VectorTournVariantType vectorTournVariantType);

    public static final native int ListProvider_Filter_startingWithin_get(long j10, ListProvider.Filter filter);

    public static final native void ListProvider_Filter_startingWithin_set(long j10, ListProvider.Filter filter, int i10);

    public static final native long ListProvider_Filter_tableHasAnteTypes_get(long j10, ListProvider.Filter filter);

    public static final native void ListProvider_Filter_tableHasAnteTypes_set(long j10, ListProvider.Filter filter, long j11, VectorTableHasAnteType vectorTableHasAnteType);

    public static final native long ListProvider_Filter_tableHasCapTypes_get(long j10, ListProvider.Filter filter);

    public static final native void ListProvider_Filter_tableHasCapTypes_set(long j10, ListProvider.Filter filter, long j11, VectorTableHasCapType vectorTableHasCapType);

    public static final native long ListProvider_Filter_tableVariantTypes_get(long j10, ListProvider.Filter filter);

    public static final native void ListProvider_Filter_tableVariantTypes_set(long j10, ListProvider.Filter filter, long j11, VectorTableVariantType vectorTableVariantType);

    public static final native String ListProvider_Filter_toString(long j10, ListProvider.Filter filter);

    public static final native long ListProvider_Filter_tournStateTypes_get(long j10, ListProvider.Filter filter);

    public static final native void ListProvider_Filter_tournStateTypes_set(long j10, ListProvider.Filter filter, long j11, VectorTournStateType vectorTournStateType);

    public static final native long ListProvider_Filter_tournVariantTypes_get(long j10, ListProvider.Filter filter);

    public static final native void ListProvider_Filter_tournVariantTypes_set(long j10, ListProvider.Filter filter, long j11, VectorTournVariantType vectorTournVariantType);

    public static final native long ListProvider_ItemListInfo_availableRanges_get(long j10, ListProvider.ItemListInfo itemListInfo);

    public static final native void ListProvider_ItemListInfo_availableRanges_set(long j10, ListProvider.ItemListInfo itemListInfo, long j11, ListProvider.Filter filter);

    public static final native long ListProvider_ItemListInfo_itemsCount_get(long j10, ListProvider.ItemListInfo itemListInfo);

    public static final native void ListProvider_ItemListInfo_itemsCount_set(long j10, ListProvider.ItemListInfo itemListInfo, long j11);

    public static final native long ListProvider_ItemListInfo_totalCount_get(long j10, ListProvider.ItemListInfo itemListInfo);

    public static final native void ListProvider_ItemListInfo_totalCount_set(long j10, ListProvider.ItemListInfo itemListInfo, long j11);

    public static final native void ListProvider_change_ownership(ListProvider listProvider, long j10, boolean z10);

    public static final native void ListProvider_clearItems(long j10, ListProvider listProvider);

    public static final native void ListProvider_director_connect(ListProvider listProvider, long j10, boolean z10, boolean z11);

    public static final native String ListProvider_getBuyInCurrency(long j10, ListProvider listProvider);

    public static final native long ListProvider_getGameItem(long j10, ListProvider listProvider, long j11);

    public static final native long ListProvider_getItemListInfo(long j10, ListProvider listProvider);

    public static final native long ListProvider_getItemsCount(long j10, ListProvider listProvider);

    public static final native String ListProvider_getTableDesc(long j10, ListProvider listProvider, long j11);

    public static final native long ListProvider_getTileItem(long j10, ListProvider listProvider, long j11);

    public static final native long ListProvider_getTotalCount(long j10, ListProvider listProvider);

    public static final native void ListProvider_onItemOpenError(long j10, ListProvider listProvider, long j11, Error error);

    public static final native void ListProvider_onItemOpenErrorSwigExplicitListProvider(long j10, ListProvider listProvider, long j11, Error error);

    public static final native void ListProvider_onItemOpened(long j10, ListProvider listProvider, long j11);

    public static final native void ListProvider_onItemOpenedSwigExplicitListProvider(long j10, ListProvider listProvider, long j11);

    public static final native void ListProvider_onItemsReloaded(long j10, ListProvider listProvider, long j11, long j12, ListProvider.ItemListInfo itemListInfo);

    public static final native void ListProvider_onItemsReloadedSwigExplicitListProvider(long j10, ListProvider listProvider, long j11, long j12, ListProvider.ItemListInfo itemListInfo);

    public static final native void ListProvider_onItemsUpdated(long j10, ListProvider listProvider, long j11, VectorUInt32 vectorUInt32);

    public static final native void ListProvider_onItemsUpdatedSwigExplicitListProvider(long j10, ListProvider listProvider, long j11, VectorUInt32 vectorUInt32);

    public static final native long ListProvider_openItem(long j10, ListProvider listProvider, long j11);

    public static final native long ListProvider_requestItems__SWIG_0(long j10, ListProvider listProvider, long j11);

    public static final native long ListProvider_requestItems__SWIG_1(long j10, ListProvider listProvider, long j11, long j12, ListProvider.Filter filter);

    public static final native String Lobby_BrandedLobbyData_imageResId_get(long j10, Lobby.BrandedLobbyData brandedLobbyData);

    public static final native void Lobby_BrandedLobbyData_imageResId_set(long j10, Lobby.BrandedLobbyData brandedLobbyData, String str);

    public static final native String Lobby_BrandedLobbyData_logoResId_get(long j10, Lobby.BrandedLobbyData brandedLobbyData);

    public static final native void Lobby_BrandedLobbyData_logoResId_set(long j10, Lobby.BrandedLobbyData brandedLobbyData, String str);

    public static final native int Lobby_BrandedLobbyData_tileListType_get(long j10, Lobby.BrandedLobbyData brandedLobbyData);

    public static final native void Lobby_BrandedLobbyData_tileListType_set(long j10, Lobby.BrandedLobbyData brandedLobbyData, int i10);

    public static final native String Lobby_BrandedLobbyData_title_get(long j10, Lobby.BrandedLobbyData brandedLobbyData);

    public static final native void Lobby_BrandedLobbyData_title_set(long j10, Lobby.BrandedLobbyData brandedLobbyData, String str);

    public static final native void Lobby_Listener_change_ownership(Lobby.Listener listener, long j10, boolean z10);

    public static final native void Lobby_Listener_director_connect(Lobby.Listener listener, long j10, boolean z10, boolean z11);

    public static final native void Lobby_Listener_onBrandedLobbiesUpdated(long j10, Lobby.Listener listener, long j11, long j12, VectorLobbyListInfo vectorLobbyListInfo);

    public static final native void Lobby_Listener_onBrandedLobbiesUpdatedSwigExplicitListener(long j10, Lobby.Listener listener, long j11, long j12, VectorLobbyListInfo vectorLobbyListInfo);

    public static final native void Lobby_Listener_onCurrentGamesUpdated(long j10, Lobby.Listener listener);

    public static final native void Lobby_Listener_onCurrentGamesUpdatedSwigExplicitListener(long j10, Lobby.Listener listener);

    public static final native void Lobby_Listener_onCurrentTablesOpened(long j10, Lobby.Listener listener, long j11, long j12, long j13);

    public static final native void Lobby_Listener_onCurrentTablesOpenedSwigExplicitListener(long j10, Lobby.Listener listener, long j11, long j12, long j13);

    public static final native void Lobby_Listener_onFailureTableConnection(long j10, Lobby.Listener listener, long j11, Error error);

    public static final native void Lobby_Listener_onFailureTableConnectionSwigExplicitListener(long j10, Lobby.Listener listener, long j11, Error error);

    public static final native void Lobby_Listener_onMainLobbyAvailability(long j10, Lobby.Listener listener);

    public static final native void Lobby_Listener_onMainLobbyAvailabilitySwigExplicitListener(long j10, Lobby.Listener listener);

    public static final native void Lobby_Listener_onOpenApplicationURL(long j10, Lobby.Listener listener, String str);

    public static final native void Lobby_Listener_onOpenApplicationURLSwigExplicitListener(long j10, Lobby.Listener listener, String str);

    public static final native void Lobby_Listener_onOpenBrandedLobby(long j10, Lobby.Listener listener, long j11, long j12, Lobby.BrandedLobbyData brandedLobbyData);

    public static final native void Lobby_Listener_onOpenBrandedLobbySwigExplicitListener(long j10, Lobby.Listener listener, long j11, long j12, Lobby.BrandedLobbyData brandedLobbyData);

    public static final native void Lobby_Listener_onOpenTable(long j10, Lobby.Listener listener, long j11, String str);

    public static final native void Lobby_Listener_onOpenTableBuyIn(long j10, Lobby.Listener listener, long j11, String str);

    public static final native void Lobby_Listener_onOpenTableBuyInSwigExplicitListener(long j10, Lobby.Listener listener, long j11, String str);

    public static final native void Lobby_Listener_onOpenTableSwigExplicitListener(long j10, Lobby.Listener listener, long j11, String str);

    public static final native void Lobby_Listener_onOpenTournament(long j10, Lobby.Listener listener, long j11, String str);

    public static final native void Lobby_Listener_onOpenTournamentError(long j10, Lobby.Listener listener, long j11, Error error);

    public static final native void Lobby_Listener_onOpenTournamentErrorSwigExplicitListener(long j10, Lobby.Listener listener, long j11, Error error);

    public static final native void Lobby_Listener_onOpenTournamentSwigExplicitListener(long j10, Lobby.Listener listener, long j11, String str);

    public static final native void Lobby_Listener_onPlayersStatsUpdated(long j10, Lobby.Listener listener, long j11, long j12, Lobby.PlayersStats playersStats);

    public static final native void Lobby_Listener_onPlayersStatsUpdatedSwigExplicitListener(long j10, Lobby.Listener listener, long j11, long j12, Lobby.PlayersStats playersStats);

    public static final native void Lobby_Listener_onPoolBlockStateUpdated(long j10, Lobby.Listener listener);

    public static final native void Lobby_Listener_onPoolBlockStateUpdatedSwigExplicitListener(long j10, Lobby.Listener listener);

    public static final native void Lobby_Listener_onProgressivePlusUpdated(long j10, Lobby.Listener listener);

    public static final native void Lobby_Listener_onProgressivePlusUpdatedSwigExplicitListener(long j10, Lobby.Listener listener);

    public static final native void Lobby_Listener_onRingGamesLobbyAvailability(long j10, Lobby.Listener listener);

    public static final native void Lobby_Listener_onRingGamesLobbyAvailabilitySwigExplicitListener(long j10, Lobby.Listener listener);

    public static final native void Lobby_Listener_onTournamentTickets(long j10, Lobby.Listener listener, long j11, long j12, VectorTournamentTicketInfo vectorTournamentTicketInfo);

    public static final native void Lobby_Listener_onTournamentTicketsError(long j10, Lobby.Listener listener, long j11, Error error);

    public static final native void Lobby_Listener_onTournamentTicketsErrorSwigExplicitListener(long j10, Lobby.Listener listener, long j11, Error error);

    public static final native void Lobby_Listener_onTournamentTicketsSwigExplicitListener(long j10, Lobby.Listener listener, long j11, long j12, VectorTournamentTicketInfo vectorTournamentTicketInfo);

    public static final native void Lobby_Listener_onWizardData(long j10, Lobby.Listener listener, long j11, long j12, VectorWizardItem vectorWizardItem);

    public static final native void Lobby_Listener_onWizardDataSwigExplicitListener(long j10, Lobby.Listener listener, long j11, long j12, VectorWizardItem vectorWizardItem);

    public static final native void Lobby_Listener_onWizardError(long j10, Lobby.Listener listener, long j11, Error error);

    public static final native void Lobby_Listener_onWizardErrorSwigExplicitListener(long j10, Lobby.Listener listener, long j11, Error error);

    public static final native String Lobby_LobbyListInfo_displayName_get(long j10, Lobby.LobbyListInfo lobbyListInfo);

    public static final native void Lobby_LobbyListInfo_displayName_set(long j10, Lobby.LobbyListInfo lobbyListInfo, String str);

    public static final native int Lobby_LobbyListInfo_gameCount_get(long j10, Lobby.LobbyListInfo lobbyListInfo);

    public static final native void Lobby_LobbyListInfo_gameCount_set(long j10, Lobby.LobbyListInfo lobbyListInfo, int i10);

    public static final native boolean Lobby_LobbyListInfo_hasGames_get(long j10, Lobby.LobbyListInfo lobbyListInfo);

    public static final native void Lobby_LobbyListInfo_hasGames_set(long j10, Lobby.LobbyListInfo lobbyListInfo, boolean z10);

    public static final native String Lobby_LobbyListInfo_listId_get(long j10, Lobby.LobbyListInfo lobbyListInfo);

    public static final native void Lobby_LobbyListInfo_listId_set(long j10, Lobby.LobbyListInfo lobbyListInfo, String str);

    public static final native long Lobby_PlayersStats_numTables_get(long j10, Lobby.PlayersStats playersStats);

    public static final native void Lobby_PlayersStats_numTables_set(long j10, Lobby.PlayersStats playersStats, long j11);

    public static final native long Lobby_PlayersStats_numTourns_get(long j10, Lobby.PlayersStats playersStats);

    public static final native void Lobby_PlayersStats_numTourns_set(long j10, Lobby.PlayersStats playersStats, long j11);

    public static final native long Lobby_PlayersStats_numUsers_get(long j10, Lobby.PlayersStats playersStats);

    public static final native void Lobby_PlayersStats_numUsers_set(long j10, Lobby.PlayersStats playersStats, long j11);

    public static final native String Lobby_TournamentTicketInfo_currency_get(long j10, Lobby.TournamentTicketInfo tournamentTicketInfo);

    public static final native void Lobby_TournamentTicketInfo_currency_set(long j10, Lobby.TournamentTicketInfo tournamentTicketInfo, String str);

    public static final native long Lobby_TournamentTicketInfo_expireAt_get(long j10, Lobby.TournamentTicketInfo tournamentTicketInfo);

    public static final native void Lobby_TournamentTicketInfo_expireAt_set(long j10, Lobby.TournamentTicketInfo tournamentTicketInfo, long j11);

    public static final native long Lobby_TournamentTicketInfo_issued_get(long j10, Lobby.TournamentTicketInfo tournamentTicketInfo);

    public static final native void Lobby_TournamentTicketInfo_issued_set(long j10, Lobby.TournamentTicketInfo tournamentTicketInfo, long j11);

    public static final native boolean Lobby_TournamentTicketInfo_multiTourn_get(long j10, Lobby.TournamentTicketInfo tournamentTicketInfo);

    public static final native void Lobby_TournamentTicketInfo_multiTourn_set(long j10, Lobby.TournamentTicketInfo tournamentTicketInfo, boolean z10);

    public static final native long Lobby_TournamentTicketInfo_pppNumber_get(long j10, Lobby.TournamentTicketInfo tournamentTicketInfo);

    public static final native void Lobby_TournamentTicketInfo_pppNumber_set(long j10, Lobby.TournamentTicketInfo tournamentTicketInfo, long j11);

    public static final native long Lobby_TournamentTicketInfo_price_get(long j10, Lobby.TournamentTicketInfo tournamentTicketInfo);

    public static final native void Lobby_TournamentTicketInfo_price_set(long j10, Lobby.TournamentTicketInfo tournamentTicketInfo, long j11);

    public static final native long Lobby_TournamentTicketInfo_ticketId_get(long j10, Lobby.TournamentTicketInfo tournamentTicketInfo);

    public static final native void Lobby_TournamentTicketInfo_ticketId_set(long j10, Lobby.TournamentTicketInfo tournamentTicketInfo, long j11);

    public static final native String Lobby_TournamentTicketInfo_ticketName_get(long j10, Lobby.TournamentTicketInfo tournamentTicketInfo);

    public static final native void Lobby_TournamentTicketInfo_ticketName_set(long j10, Lobby.TournamentTicketInfo tournamentTicketInfo, String str);

    public static final native long Lobby_TournamentTicketInfo_tournNumber_get(long j10, Lobby.TournamentTicketInfo tournamentTicketInfo);

    public static final native void Lobby_TournamentTicketInfo_tournNumber_set(long j10, Lobby.TournamentTicketInfo tournamentTicketInfo, long j11);

    public static final native long Lobby_WizardItem_count_get(long j10, Lobby.WizardItem wizardItem);

    public static final native void Lobby_WizardItem_count_set(long j10, Lobby.WizardItem wizardItem, long j11);

    public static final native int Lobby_WizardItem_getGameSpeed(long j10, Lobby.WizardItem wizardItem);

    public static final native int Lobby_WizardItem_getGameType(long j10, Lobby.WizardItem wizardItem);

    public static final native int Lobby_WizardItem_getNumberOfPlayers(long j10, Lobby.WizardItem wizardItem);

    public static final native int Lobby_WizardItem_getTableNumType(long j10, Lobby.WizardItem wizardItem);

    public static final native long Lobby_WizardItem_rawData_get(long j10, Lobby.WizardItem wizardItem);

    public static final native void Lobby_WizardItem_rawData_set(long j10, Lobby.WizardItem wizardItem, long j11);

    public static final native int Lobby_WizardItem_wizardFilterTypeToCount_get(long j10, Lobby.WizardItem wizardItem);

    public static final native void Lobby_WizardItem_wizardFilterTypeToCount_set(long j10, Lobby.WizardItem wizardItem, int i10);

    public static final native long Lobby_WizardRequestData_gameSpeeds_get(long j10, Lobby.WizardRequestData wizardRequestData);

    public static final native void Lobby_WizardRequestData_gameSpeeds_set(long j10, Lobby.WizardRequestData wizardRequestData, long j11, VectorTournSpeedTypes vectorTournSpeedTypes);

    public static final native long Lobby_WizardRequestData_gameTypes_get(long j10, Lobby.WizardRequestData wizardRequestData);

    public static final native void Lobby_WizardRequestData_gameTypes_set(long j10, Lobby.WizardRequestData wizardRequestData, long j11, VectorGameType vectorGameType);

    public static final native long Lobby_WizardRequestData_numberOfPlayers_get(long j10, Lobby.WizardRequestData wizardRequestData);

    public static final native void Lobby_WizardRequestData_numberOfPlayers_set(long j10, Lobby.WizardRequestData wizardRequestData, long j11, VectorUInt16 vectorUInt16);

    public static final native int Lobby_WizardRequestData_pmFilter_get(long j10, Lobby.WizardRequestData wizardRequestData);

    public static final native void Lobby_WizardRequestData_pmFilter_set(long j10, Lobby.WizardRequestData wizardRequestData, int i10);

    public static final native long Lobby_WizardRequestData_tableNumTypes_get(long j10, Lobby.WizardRequestData wizardRequestData);

    public static final native void Lobby_WizardRequestData_tableNumTypes_set(long j10, Lobby.WizardRequestData wizardRequestData, long j11, VectorWizardTableNumTypes vectorWizardTableNumTypes);

    public static final native int Lobby_WizardRequestData_wizardFilterTypeToCount_get(long j10, Lobby.WizardRequestData wizardRequestData);

    public static final native void Lobby_WizardRequestData_wizardFilterTypeToCount_set(long j10, Lobby.WizardRequestData wizardRequestData, int i10);

    public static final native int Lobby_WizardRequestData_wizardType_get(long j10, Lobby.WizardRequestData wizardRequestData);

    public static final native void Lobby_WizardRequestData_wizardType_set(long j10, Lobby.WizardRequestData wizardRequestData, int i10);

    public static final native long Lobby_getBrandedLobbyInfo__SWIG_0(int i10);

    public static final native long Lobby_getBrandedLobbyInfo__SWIG_1();

    public static final native long Lobby_getProgressivePlusInfo();

    public static final native boolean Lobby_isMainLobbyAvailable();

    public static final native boolean Lobby_isRingGamesLobbyAvailable();

    public static final native long Lobby_openGame(String str);

    public static final native long Lobby_openSNGTournament(BigInteger bigInteger);

    public static final native long Lobby_openTable(BigInteger bigInteger);

    public static final native long Lobby_openTournament(BigInteger bigInteger);

    public static final native long Lobby_poolBlockPenaltyInSec(int i10);

    public static final native long Lobby_requestBrandedLobbies();

    public static final native long Lobby_requestOpenCurrentTables(long j10);

    public static final native long Lobby_requestPlayersStats();

    public static final native long Lobby_requestTournamentTickets();

    public static final native long Lobby_requestWizardData(long j10, Lobby.WizardRequestData wizardRequestData);

    public static final native int Lobby_translateGeoIpError(int i10);

    public static final native int NGBuyIn_Cash_get();

    public static final native int NGBuyIn_FPP_get();

    public static final native int NGBuyIn_FreeRoll_get();

    public static final native int NGBuyIn_Last_get();

    public static final native int NGBuyIn_None_get();

    public static final native int NGCurrency_CAD_get();

    public static final native int NGCurrency_EUR_get();

    public static final native int NGCurrency_GBP_get();

    public static final native int NGCurrency_INR_get();

    public static final native int NGCurrency_Last_get();

    public static final native int NGCurrency_None_get();

    public static final native int NGCurrency_USD_get();

    public static final native int NGFilter_GameType_get();

    public static final native int NGFilter_Last_get();

    public static final native int NGFilter_Speed_get();

    public static final native int NGFilter_TableNum_get();

    public static final native int NGFilter_TableSize_get();

    public static final native int NGMaxTableSize_EightMax_get();

    public static final native int NGMaxTableSize_FiveMax_get();

    public static final native int NGMaxTableSize_FourMax_get();

    public static final native int NGMaxTableSize_Last_get();

    public static final native int NGMaxTableSize_NineMax_get();

    public static final native int NGMaxTableSize_SevenMax_get();

    public static final native int NGMaxTableSize_SixMax_get();

    public static final native int NGMaxTableSize_TenMax_get();

    public static final native int NGMaxTableSize_ThreeMax_get();

    public static final native int NGMaxTableSize_TwoMax_get();

    public static final native int NGSAGFlag_Last_get();

    public static final native int NGSAGFlag_Regular_get();

    public static final native int NGSAGFlag_SAGFlash_get();

    public static final native int NGTableHasAnte_Last_get();

    public static final native int NGTableHasAnte_No_get();

    public static final native int NGTableHasAnte_None_get();

    public static final native int NGTableHasAnte_Yes_get();

    public static final native int NGTableHasCap_Last_get();

    public static final native int NGTableHasCap_No_get();

    public static final native int NGTableHasCap_None_get();

    public static final native int NGTableHasCap_Yes_get();

    public static final native int NGTableNum_HeadToHead_get();

    public static final native int NGTableNum_Last_get();

    public static final native int NGTableNum_Multi_get();

    public static final native int NGTableNum_Single_get();

    public static final native int NGTableSort_Last_get();

    public static final native int NGTableSort_StakesAsc_get();

    public static final native int NGTableVariant_Last_get();

    public static final native int NGTableVariant_None_get();

    public static final native int NGTableVariant_Regular_get();

    public static final native int NGTableVariant_Stealth_get();

    public static final native int NGTournDisplay_Featured_get();

    public static final native int NGTournDisplay_Last_get();

    public static final native int NGTournDisplay_None_get();

    public static final native int NGTournDisplay_Regular_get();

    public static final native int NGTournSort_BuyInAsc_get();

    public static final native int NGTournSort_Last_get();

    public static final native int NGTournSort_StartTimeAsc_get();

    public static final native int NGTournSpeed_Hyper_get();

    public static final native int NGTournSpeed_Last_get();

    public static final native int NGTournSpeed_Regular_get();

    public static final native int NGTournSpeed_Slow_get();

    public static final native int NGTournSpeed_Turbo_get();

    public static final native int NGTournState_AllReg_get();

    public static final native int NGTournState_Announced_get();

    public static final native int NGTournState_Completed_get();

    public static final native int NGTournState_Last_get();

    public static final native int NGTournState_LateReg_get();

    public static final native int NGTournState_Running_get();

    public static final native int NGTournType_Last_get();

    public static final native int NGTournType_MTT_get();

    public static final native int NGTournType_None_get();

    public static final native int NGTournType_SNG_get();

    public static final native int NGTournVariant_Fifty50_get();

    public static final native int NGTournVariant_HighRoller_get();

    public static final native int NGTournVariant_Knockout_get();

    public static final native int NGTournVariant_Last_get();

    public static final native int NGTournVariant_LiveSatellite_get();

    public static final native int NGTournVariant_NStack_get();

    public static final native int NGTournVariant_None_get();

    public static final native int NGTournVariant_Phase_get();

    public static final native int NGTournVariant_ReEntry_get();

    public static final native int NGTournVariant_Rebuy_get();

    public static final native int NGTournVariant_Regular_get();

    public static final native int NGTournVariant_SAGFlash_get();

    public static final native int NGTournVariant_SAGMax_get();

    public static final native int NGTournVariant_Satellite_get();

    public static final native int NGTournVariant_Shootout_get();

    public static final native int NGTournVariant_Time_get();

    public static final native int NGTournVariant_WinTheButton_get();

    public static final native int NGTournVariant_Zoom_get();

    public static final native int NUM_NG_BUYIN_TYPES_get();

    public static final native int NUM_NG_CURRENCY_TYPES_get();

    public static final native int NUM_NG_SPEED_TYPES_get();

    public static final native int NUM_NG_TABLE_NUM_TYPES_get();

    public static final native int NUM_NG_TABLE_SIZE_TYPES_get();

    public static final native int NUM_NG_TABLE_VARIANT_TYPES_get();

    public static final native int NUM_NG_TOURN_TYPES_get();

    public static final native int NUM_NG_VARIANT_TYPES_get();

    public static final native int PKRAM_FullKO_get();

    public static final native int PKRAM_Full_get();

    public static final native int PKRAM_Off_get();

    public static final native int PKRAM_Simple_get();

    public static final native int PKRARIT_Double_get();

    public static final native int PKRARIT_Single_get();

    public static final native int PKRARIT_Whenever_get();

    public static final native int PKRART_InitialBuyin_get();

    public static final native int PKRART_TableMaximum_get();

    public static final native int PKRART_TableMinimum_get();

    public static final native int PKRART_XBigBetsOrBlinds_get();

    public static final native int PKRARW_FallUnderXBigBlinds_get();

    public static final native int PKRARW_FallUnderXInitialBuyInPercentage_get();

    public static final native int PKRARW_Off_get();

    public static final native int PKRARW_OutOfChips_get();

    public static final native int PKRAS_AnotherTournFpp_get();

    public static final native int PKRAS_AnotherTourn_get();

    public static final native int PKRAS_ChipsProportional_get();

    public static final native int PKRAS_MoneyAndAnotherTourn_get();

    public static final native int PKRAS_Money_get();

    public static final native int PKRAS_NextFlightTourn_get();

    public static final native int PKRAS_TournTickets_get();

    public static final native int PKRAS_Unknown_get();

    public static final native int PKRBBP_Postflop_First_get();

    public static final native int PKRBBP_Postflop_Fourth_get();

    public static final native int PKRBBP_Postflop_Second_get();

    public static final native int PKRBBP_Postflop_Third_get();

    public static final native int PKRBBP_Preflop_First_get();

    public static final native int PKRBBP_Preflop_Fourth_get();

    public static final native int PKRBBP_Preflop_Second_get();

    public static final native int PKRBBP_Preflop_Third_get();

    public static final native int PKRBBT_Max_get();

    public static final native int PKRBBT_Min_get();

    public static final native int PKRBBT_NumberOfBigBlinds_get();

    public static final native int PKRBBT_PercentageOfPot_get();

    public static final native int PKRBBT_Pot_get();

    public static final native int PKRBIREC_AMLSuspended_get();

    public static final native int PKRBIREC_AccountGenderNotSet_get();

    public static final native int PKRBIREC_Action_Not_Allowed_get();

    public static final native int PKRBIREC_AlreadyInWaitingList_get();

    public static final native int PKRBIREC_AlreadyRegistered_get();

    public static final native int PKRBIREC_BannedByRegulator_get();

    public static final native int PKRBIREC_Connectivity_get();

    public static final native int PKRBIREC_CountryRestricted_get();

    public static final native int PKRBIREC_Currency_get();

    public static final native int PKRBIREC_DailyLoginLimitReached_get();

    public static final native int PKRBIREC_DailyLoginTimeLimitIsClose_get();

    public static final native int PKRBIREC_EmailIsNotValidated_get();

    public static final native int PKRBIREC_EsRGLimitsNotSetShowPrompt_get();

    public static final native int PKRBIREC_FrNotAllowedSharedLiquidity_get();

    public static final native int PKRBIREC_FundsConversion_get();

    public static final native int PKRBIREC_GenderMismatch_get();

    public static final native int PKRBIREC_GeoIpExclusionBoundary_get();

    public static final native int PKRBIREC_GeoIpPending_get();

    public static final native int PKRBIREC_GeoIpRejected_get();

    public static final native int PKRBIREC_GeoIpSoftwareBlocked_get();

    public static final native int PKRBIREC_GeoIpUnknown_get();

    public static final native int PKRBIREC_GeoIpUsingProxy_get();

    public static final native int PKRBIREC_InsufficientFunds_get();

    public static final native int PKRBIREC_InsufficientPlaymoney_get();

    public static final native int PKRBIREC_InsufficientStarcoins_get();

    public static final native int PKRBIREC_InsufficientTickets_get();

    public static final native int PKRBIREC_ItemNotAvailable_get();

    public static final native int PKRBIREC_MonthlyLoginLimitReached_get();

    public static final native int PKRBIREC_MonthlyLoginTimeLimitIsClose_get();

    public static final native int PKRBIREC_MultiEntryFlight_get();

    public static final native int PKRBIREC_NeedAmlVerification_get();

    public static final native int PKRBIREC_NoSeatAvailable_get();

    public static final native int PKRBIREC_PoolBlocked_get();

    public static final native int PKRBIREC_RGBuyInAndDepositLimitNotSet_get();

    public static final native int PKRBIREC_RGBuyInLimitNotSet_get();

    public static final native int PKRBIREC_RGBuyInLimit_get();

    public static final native int PKRBIREC_RGDepositmitNotSet_get();

    public static final native int PKRBIREC_RGLossLimit_get();

    public static final native int PKRBIREC_RGSelfExcluded_get();

    public static final native int PKRBIREC_RGSpendLimit_get();

    public static final native int PKRBIREC_RGTableLimit_get();

    public static final native int PKRBIREC_RGWithdrawalLimitNotSet_get();

    public static final native int PKRBIREC_RMOKRequired_get();

    public static final native int PKRBIREC_SittingInProcess_get();

    public static final native int PKRBIREC_TournLimitExceeded_get();

    public static final native int PKRBIREC_VerticalGuardDecline_get();

    public static final native int PKRBIREC_WeeklyLoginLimitReached_get();

    public static final native int PKRBIREC_WeeklyLoginTimeLimitIsClose_get();

    public static final native int PKRBLIR_Bubble_get();

    public static final native int PKRBLIR_None_get();

    public static final native int PKRBLIR_NumPlayers_get();

    public static final native int PKRBLIR_PercentPlayers_get();

    public static final native int PKRBLIR_Unknown_get();

    public static final native int PKRBMI_EnoughMoneyInOtherCurrencies_get();

    public static final native int PKRBMI_EnoughMoney_get();

    public static final native int PKRBMI_NotEnoughMoney_get();

    public static final native int PKRBMI_Unknown_get();

    public static final native int PKRBPT_AllInCashOutEnabled_get();

    public static final native int PKRBPT_AskToWaitBBOnPMTables_get();

    public static final native int PKRBPT_AutoAddOnInTourn_get();

    public static final native int PKRBPT_AutoMuckHands_get();

    public static final native int PKRBPT_AutoRebuyCashGames_get();

    public static final native int PKRBPT_AutoRebuyInTourn_get();

    public static final native int PKRBPT_AutoSwitchTables_get();

    public static final native int PKRBPT_AutoUnregisterSNG_get();

    public static final native int PKRBPT_CardAnimation_get();

    public static final native int PKRBPT_CardSorting_get();

    public static final native int PKRBPT_DealerMessages_get();

    public static final native int PKRBPT_FeltColorEnabled_get();

    public static final native int PKRBPT_FourColorDeck_get();

    public static final native int PKRBPT_HideFromSearch_get();

    public static final native int PKRBPT_PlayMoneyLobby_get();

    public static final native int PKRBPT_PlayerMessages_get();

    public static final native int PKRBPT_RabbitHunt_get();

    public static final native int PKRBPT_ShowBetSliderShortcuts_get();

    public static final native int PKRBPT_ShowPrestige_get();

    public static final native int PKRBPT_ShowStackInBBCashGames_get();

    public static final native int PKRBPT_ShowStackInBBTournaments_get();

    public static final native int PKRBPT_ShowStackInBB_get();

    public static final native int PKRBPT_SideGameEnabled_get();

    public static final native int PKRBPT_TableAmbientAnimation_get();

    public static final native int PKRBPT_TableAmbientSound_get();

    public static final native int PKRBPT_ThrowablesEnabled_get();

    public static final native int PKRBPT_Unknown_get();

    public static final native int PKRBPT_VideoChatEnabled_get();

    public static final native int PKRBPT_WinHandAnimation_get();

    public static final native int PKRBRI_Hand_get();

    public static final native int PKRBRI_Minute_get();

    public static final native int PKRBRI_Unknown_get();

    public static final native int PKRBT_EveryEvenHour_get();

    public static final native int PKRBT_EveryHour_get();

    public static final native int PKRBT_EveryOddHour_get();

    public static final native int PKRBT_Unknown_get();

    public static final native int PKRCS_CashedOut_get();

    public static final native int PKRCS_Discardable_get();

    public static final native int PKRCS_FoldedButShown_get();

    public static final native int PKRCS_Folded_get();

    public static final native int PKRCS_Normal_get();

    public static final native int PKRCS_Selectable_get();

    public static final native int PKRC_Clubs_get();

    public static final native int PKRC_Diamonds_get();

    public static final native int PKRC_Hearts_get();

    public static final native int PKRC_Spades_get();

    public static final native int PKRC_Unknown_get();

    public static final native int PKRGCM_All_get();

    public static final native int PKRGCM_Cash_get();

    public static final native int PKRGCM_MTT_get();

    public static final native int PKRGCM_Other_get();

    public static final native int PKRGCM_SNG_get();

    public static final native int PKRGC_Cash_get();

    public static final native int PKRGC_MTT_get();

    public static final native int PKRGC_PPP_get();

    public static final native int PKRGC_SAG_get();

    public static final native int PKRGC_SFN_get();

    public static final native int PKRGC_SNG_get();

    public static final native int PKRGC_Table_get();

    public static final native int PKRGC_Zoom_get();

    public static final native int PKRGQ_High_get();

    public static final native int PKRGQ_Low_get();

    public static final native int PKRGQ_Medium_get();

    public static final native int PKRG_6PlusHoldemNL_get();

    public static final native int PKRG_7StudHL_get();

    public static final native int PKRG_7Stud_get();

    public static final native int PKRG_DeepWaterHoldemNL_get();

    public static final native int PKRG_EightGame_get();

    public static final native int PKRG_HORSE_get();

    public static final native int PKRG_HOSE_get();

    public static final native int PKRG_Limit27SingleDraw_get();

    public static final native int PKRG_Limit27TripleDraw_get();

    public static final native int PKRG_Limit5CardDraw_get();

    public static final native int PKRG_Limit5OmahaHL_get();

    public static final native int PKRG_LimitBadugi_get();

    public static final native int PKRG_LimitCourchevelHL_get();

    public static final native int PKRG_LimitHoldem_get();

    public static final native int PKRG_LimitOmahaHL_get();

    public static final native int PKRG_LimitOmaha_get();

    public static final native int PKRG_MixedHoldem_get();

    public static final native int PKRG_MixedOmahaHL_get();

    public static final native int PKRG_MixedOmaha_get();

    public static final native int PKRG_NL27SingleDraw_get();

    public static final native int PKRG_NL27TripleDraw_get();

    public static final native int PKRG_NL5CardDraw_get();

    public static final native int PKRG_NL5OmahaHL_get();

    public static final native int PKRG_NL5Omaha_get();

    public static final native int PKRG_NLBadugi_get();

    public static final native int PKRG_NLCourchevelHL_get();

    public static final native int PKRG_NLCourchevel_get();

    public static final native int PKRG_NLFusion_get();

    public static final native int PKRG_NLHoldem_PLOmaha_get();

    public static final native int PKRG_NLHoldem_get();

    public static final native int PKRG_NLOmahaHL_get();

    public static final native int PKRG_NLOmaha_get();

    public static final native int PKRG_NLShowtimeHoldem_get();

    public static final native int PKRG_NLSplitHoldem_get();

    public static final native int PKRG_NLSwapHoldem_get();

    public static final native int PKRG_None_get();

    public static final native int PKRG_NotUsed_get();

    public static final native int PKRG_PL27SingleDraw_get();

    public static final native int PKRG_PL27TripleDraw_get();

    public static final native int PKRG_PL5CardDraw_get();

    public static final native int PKRG_PL5OmahaHL_get();

    public static final native int PKRG_PL5Omaha_get();

    public static final native int PKRG_PL6Omaha_get();

    public static final native int PKRG_PLBadugi_get();

    public static final native int PKRG_PLCourchevelHL_get();

    public static final native int PKRG_PLCourchevel_get();

    public static final native int PKRG_PLDeepWaterOmaha_get();

    public static final native int PKRG_PLFusion_get();

    public static final native int PKRG_PLHoldem_PLOmaha_get();

    public static final native int PKRG_PLHoldem_get();

    public static final native int PKRG_PLOmahaHL_get();

    public static final native int PKRG_PLOmaha_get();

    public static final native int PKRG_PLShowtimeOmaha_get();

    public static final native int PKRG_PLSplitOmaha_get();

    public static final native int PKRG_Razz_get();

    public static final native int PKRG_TempestHoldemNL_get();

    public static final native int PKRG_TripleStud_get();

    public static final native int PKRHWT_Feed_get();

    public static final native int PKRHWT_Twitch_get();

    public static final native int PKRH_3Draw27_get();

    public static final native int PKRH_3DrawA5_get();

    public static final native int PKRH_5Omaha_get();

    public static final native int PKRH_Badugi_get();

    public static final native int PKRH_Courchevel_get();

    public static final native int PKRH_DeepWaterHoldem_get();

    public static final native int PKRH_DeepWaterOmaha_get();

    public static final native int PKRH_Draw_get();

    public static final native int PKRH_EightGame_get();

    public static final native int PKRH_Fusion_get();

    public static final native int PKRH_HoldemMixed_get();

    public static final native int PKRH_HoldemNlOmaha_get();

    public static final native int PKRH_HoldemOmahaPl_get();

    public static final native int PKRH_Holdem_get();

    public static final native int PKRH_Horse_get();

    public static final native int PKRH_Hose_get();

    public static final native int PKRH_OmahaHiLoMixed_get();

    public static final native int PKRH_OmahaMixed_get();

    public static final native int PKRH_Omaha_get();

    public static final native int PKRH_PL6Omaha_get();

    public static final native int PKRH_Razz_get();

    public static final native int PKRH_ShowtimeHoldem_get();

    public static final native int PKRH_ShowtimeOmaha_get();

    public static final native int PKRH_SingleDraw27_get();

    public static final native int PKRH_SixPlusHoldem_get();

    public static final native int PKRH_SplitHoldem_get();

    public static final native int PKRH_SplitOmaha_get();

    public static final native int PKRH_Stud_get();

    public static final native int PKRH_SwapHoldem_get();

    public static final native int PKRH_TempestHoldem_get();

    public static final native int PKRH_TripleStud_get();

    public static final native int PKRH_Unknown_get();

    public static final native int PKRIPT_RignGameMedianPM_get();

    public static final native int PKRIPT_RignGameMedianRM_get();

    public static final native int PKRIPT_SitAndGoMedianPM_get();

    public static final native int PKRIPT_SitAndGoMedianRM_get();

    public static final native int PKRIPT_TournamentMedianPM_get();

    public static final native int PKRIPT_TournamentMedianRM_get();

    public static final native int PKRIPT_Unknown_get();

    public static final native int PKRIT_ProgressivePlus_get();

    public static final native int PKRIT_RingGame_get();

    public static final native int PKRIT_SitAndGo_get();

    public static final native int PKRIT_SpinAndGo_get();

    public static final native int PKRIT_Table_get();

    public static final native int PKRIT_Tournament_get();

    public static final native int PKRIT_Unknown_get();

    public static final native int PKRI_Image_get();

    public static final native int PKRI_LabelOne_get();

    public static final native int PKRI_LabelTwo_get();

    public static final native int PKRI_TextBold_get();

    public static final native int PKRI_TextLargeBold_get();

    public static final native int PKRI_TextLarge_get();

    public static final native int PKRI_Text_get();

    public static final native int PKRI_Unknown_get();

    public static final native int PKRL_AllGamesForTickets_get();

    public static final native int PKRL_Cash6PlusNLHE_get();

    public static final native int PKRL_CashAll_get();

    public static final native int PKRL_CashAnte_get();

    public static final native int PKRL_CashCap_get();

    public static final native int PKRL_CashDeepWaterNLHE_get();

    public static final native int PKRL_CashDrawAll_get();

    public static final native int PKRL_CashMostPopular_get();

    public static final native int PKRL_CashNLHE_get();

    public static final native int PKRL_CashNewPlayers_get();

    public static final native int PKRL_CashOther_get();

    public static final native int PKRL_CashPL6Omaha_get();

    public static final native int PKRL_CashPLO_get();

    public static final native int PKRL_CashStealth_get();

    public static final native int PKRL_CashSwapNLHE_get();

    public static final native int PKRL_CashTempestNLHE_get();

    public static final native int PKRL_CashZoomAll_get();

    public static final native int PKRL_CashZoomHeadsUp_get();

    public static final native int PKRL_CashZoomNLHE_get();

    public static final native int PKRL_CashZoomPLO_get();

    public static final native int PKRL_CashZoomRegular_get();

    public static final native int PKRL_CurrentlyPlaying_All_get();

    public static final native int PKRL_CurrentlyPlaying_Cash_get();

    public static final native int PKRL_CurrentlyPlaying_Mtt_get();

    public static final native int PKRL_CurrentlyPlaying_SnG_get();

    public static final native int PKRL_HomeGames_All_get();

    public static final native int PKRL_HomeGames_Cash_get();

    public static final native int PKRL_HomeGames_Mtt_get();

    public static final native int PKRL_MixedGamesUnder1_get();

    public static final native int PKRL_MixedGamesUnder5_get();

    public static final native int PKRL_MixedQuick_get();

    public static final native int PKRL_Mtt6PlusNLHE_get();

    public static final native int PKRL_MttBattleRoyale_get();

    public static final native int PKRL_MttBigs_get();

    public static final native int PKRL_MttBounty_get();

    public static final native int PKRL_MttBubbleRush_get();

    public static final native int PKRL_MttCarnival_get();

    public static final native int PKRL_MttDeepStackSaturday_get();

    public static final native int PKRL_MttDrawAll_get();

    public static final native int PKRL_MttEPTCyprus_get();

    public static final native int PKRL_MttEPTLondon_get();

    public static final native int PKRL_MttEPTParis_get();

    public static final native int PKRL_MttEureka_get();

    public static final native int PKRL_MttFPS_get();

    public static final native int PKRL_MttFallFest_get();

    public static final native int PKRL_MttFastFriday_get();

    public static final native int PKRL_MttFeatured_get();

    public static final native int PKRL_MttFridayNightFight_get();

    public static final native int PKRL_MttHeadsUp_get();

    public static final native int PKRL_MttHighRollerClub_get();

    public static final native int PKRL_MttHots_get();

    public static final native int PKRL_MttICOOP_get();

    public static final native int PKRL_MttIrishOpen_get();

    public static final native int PKRL_MttKO_get();

    public static final native int PKRL_MttLiveSatellite_get();

    public static final native int PKRL_MttMidStakesMadness_get();

    public static final native int PKRL_MttMultistack_get();

    public static final native int PKRL_MttMysteryBounty_get();

    public static final native int PKRL_MttNAPTVegas_get();

    public static final native int PKRL_MttNJCOOP_get();

    public static final native int PKRL_MttNLHE_get();

    public static final native int PKRL_MttNewPlayers_get();

    public static final native int PKRL_MttNewYear_get();

    public static final native int PKRL_MttOmania_get();

    public static final native int PKRL_MttPACOOP_get();

    public static final native int PKRL_MttPASCOOP_get();

    public static final native int PKRL_MttPCA_get();

    public static final native int PKRL_MttPLO_get();

    public static final native int PKRL_MttPSPC_get();

    public static final native int PKRL_MttPhased_get();

    public static final native int PKRL_MttPowerPathRedeem_get();

    public static final native int PKRL_MttPowerPathSteps_get();

    public static final native int PKRL_MttPromo10_get();

    public static final native int PKRL_MttPromo1_get();

    public static final native int PKRL_MttPromo2_get();

    public static final native int PKRL_MttPromo3_get();

    public static final native int PKRL_MttPromo4_get();

    public static final native int PKRL_MttPromo5_get();

    public static final native int PKRL_MttPromo6_get();

    public static final native int PKRL_MttPromo7_get();

    public static final native int PKRL_MttPromo8_get();

    public static final native int PKRL_MttPromo9_get();

    public static final native int PKRL_MttRebuy_get();

    public static final native int PKRL_MttRedSpadePass_get();

    public static final native int PKRL_MttSCOOP_get();

    public static final native int PKRL_MttSECOOP_get();

    public static final native int PKRL_MttSatellites_get();

    public static final native int PKRL_MttSaturdaySpeedway_get();

    public static final native int PKRL_MttSaturday_get();

    public static final native int PKRL_MttShootout_get();

    public static final native int PKRL_MttSplash_get();

    public static final native int PKRL_MttSummerFestival_get();

    public static final native int PKRL_MttSummerSeries_get();

    public static final native int PKRL_MttSummerWeek_get();

    public static final native int PKRL_MttSundayMillionDE_get();

    public static final native int PKRL_MttSundayMillion_get();

    public static final native int PKRL_MttSundayStorm_get();

    public static final native int PKRL_MttSunday_get();

    public static final native int PKRL_MttSuperTuesday_get();

    public static final native int PKRL_MttThursdayThrill_get();

    public static final native int PKRL_MttTime_get();

    public static final native int PKRL_MttUpcoming_get();

    public static final native int PKRL_MttWCOOP_get();

    public static final native int PKRL_MttWednesdayStorm_get();

    public static final native int PKRL_MttWednesdayWTB_get();

    public static final native int PKRL_MttWinTheButton_get();

    public static final native int PKRL_MttWinterSeries_get();

    public static final native int PKRL_MttWomens_get();

    public static final native int PKRL_MttZoom_get();

    public static final native int PKRL_PPPEntries_get();

    public static final native int PKRL_RecentlyPlayed_All_get();

    public static final native int PKRL_RecentlyPlayed_Cash_get();

    public static final native int PKRL_RecentlyPlayed_Sng_get();

    public static final native int PKRL_RecentlyPlayed_Tourn_get();

    public static final native int PKRL_SagFlashNLHE_get();

    public static final native int PKRL_SagMax_get();

    public static final native int PKRL_SagNLHE_get();

    public static final native int PKRL_SagOmaha_get();

    public static final native int PKRL_Shortcuts_Cash_get();

    public static final native int PKRL_Shortcuts_Home_get();

    public static final native int PKRL_Shortcuts_MTT_get();

    public static final native int PKRL_Shortcuts_SNG_get();

    public static final native int PKRL_Sng6PlusNLHE_get();

    public static final native int PKRL_SngAll_get();

    public static final native int PKRL_SngDrawAll_get();

    public static final native int PKRL_SngFifty50_get();

    public static final native int PKRL_SngHeadsUpNLHE_get();

    public static final native int PKRL_SngHeadsUp_get();

    public static final native int PKRL_SngKO_get();

    public static final native int PKRL_SngMultiTableNLHE_get();

    public static final native int PKRL_SngNLHE_get();

    public static final native int PKRL_SngNewPlayers_get();

    public static final native int PKRL_SngOther_get();

    public static final native int PKRL_SngPLO_get();

    public static final native int PKRL_SngSatellites_get();

    public static final native int PKRL_SngSingleTableNLHE_get();

    public static final native int PKRL_TournamentSatellites_get();

    public static final native int PKRL_Unknown_get();

    public static final native int PKRMA_Dismiss_get();

    public static final native int PKRMA_ForceClose_get();

    public static final native int PKRMA_OpenTournamentLobby_get();

    public static final native int PKRMA_ReEntry_get();

    public static final native int PKRMA_Register_get();

    public static final native int PKRMBT_InTheMoney_get();

    public static final native int PKRMBT_LateRegClosed_get();

    public static final native int PKRMBT_None_get();

    public static final native int PKRMBT_Phased_get();

    public static final native int PKRMBT_RemainingPlayersNumber_get();

    public static final native int PKRMBT_RemainingPlayersPct_get();

    public static final native int PKRMTP_Lvls_get();

    public static final native int PKRMTP_Money_get();

    public static final native int PKRMTP_None_get();

    public static final native int PKRMTP_Plrs_get();

    public static final native int PKRMTP_Time_get();

    public static final native int PKRM_AMLSuspended_get();

    public static final native int PKRM_Error_get();

    public static final native int PKRM_GeoComply_get();

    public static final native int PKRM_Info_get();

    public static final native int PKRM_TournKick_get();

    public static final native int PKRM_Unknown_get();

    public static final native int PKRM_Warning_get();

    public static final native int PKRPMF_Default_get();

    public static final native int PKRPMF_PlayMoney_get();

    public static final native int PKRPMF_RealMoney_get();

    public static final native int PKRPPPES_InUse_get();

    public static final native int PKRPPPES_Inactive_get();

    public static final native int PKRPPPES_Ready_get();

    public static final native int PKRPS_Limit_get();

    public static final native int PKRPS_MultiGameMixed_get();

    public static final native int PKRPS_NoLimit_get();

    public static final native int PKRPS_PotLimit_get();

    public static final native int PKRPS_PotNoLimit_get();

    public static final native int PKRPS_Unknown_get();

    public static final native int PKRPU_Fpp_get();

    public static final native int PKRPU_PM_get();

    public static final native int PKRPU_PackagePlus_get();

    public static final native int PKRPU_Package_get();

    public static final native int PKRPU_RM_get();

    public static final native int PKRPU_SeatPlus_get();

    public static final native int PKRPU_Seat_get();

    public static final native int PKRPU_TicketPlus_get();

    public static final native int PKRPU_Ticket_get();

    public static final native int PKRPU_Unknown_get();

    public static final native int PKRRIT_Always_get();

    public static final native int PKRRIT_ByTableOff_get();

    public static final native int PKRRIT_ByTableOn_get();

    public static final native int PKRRIT_Never_get();

    public static final native int PKRR_2_get();

    public static final native int PKRR_3_get();

    public static final native int PKRR_4_get();

    public static final native int PKRR_5_get();

    public static final native int PKRR_6_get();

    public static final native int PKRR_7_get();

    public static final native int PKRR_8_get();

    public static final native int PKRR_9_get();

    public static final native int PKRR_A_get();

    public static final native int PKRR_J_get();

    public static final native int PKRR_K_get();

    public static final native int PKRR_Q_get();

    public static final native int PKRR_T_get();

    public static final native int PKRR_Unknown_get();

    public static final native int PKRSGS_Highlighted_get();

    public static final native int PKRSGS_Loss_get();

    public static final native int PKRSGS_Regular_get();

    public static final native int PKRSGS_Start_get();

    public static final native int PKRSG_CardMatch_get();

    public static final native int PKRSG_None_get();

    public static final native int PKRSG_PokerExternalContent_get();

    public static final native int PKRSG_PokerSideBet_get();

    public static final native int PKRSG_SuitRace_get();

    public static final native int PKRSVT_AllInCashOut_get();

    public static final native int PKRSVT_AutoAddOnTournaments_get();

    public static final native int PKRSVT_AutoRebuyCashGames_get();

    public static final native int PKRSVT_AutoRebuyTournaments_get();

    public static final native int PKRSVT_CardSortSetting_get();

    public static final native int PKRSVT_DeepWaterHoldem_get();

    public static final native int PKRSVT_DeepWaterOmaha_get();

    public static final native int PKRSVT_EarlyBird_get();

    public static final native int PKRSVT_Fusion_get();

    public static final native int PKRSVT_HomeGames_get();

    public static final native int PKRSVT_Hub_get();

    public static final native int PKRSVT_LevelUpWithLex_get();

    public static final native int PKRSVT_ProgressivePlus_get();

    public static final native int PKRSVT_RabbitHunt_get();

    public static final native int PKRSVT_SAGFlash_get();

    public static final native int PKRSVT_ShowPrestige_get();

    public static final native int PKRSVT_ShowStackInBB_get();

    public static final native int PKRSVT_ShowtimeHoldem_get();

    public static final native int PKRSVT_ShowtimeOmaha_get();

    public static final native int PKRSVT_SplitHoldem_get();

    public static final native int PKRSVT_SplitOmaha_get();

    public static final native int PKRSVT_SundayMillionDESatellite_get();

    public static final native int PKRSVT_Swap_get();

    public static final native int PKRSVT_Tempest_get();

    public static final native int PKRSVT_Throwables_get();

    public static final native int PKRSVT_TimeOnTable_get();

    public static final native int PKRSVT_VideoChat_get();

    public static final native int PKRSVT_WinHandAnimation_get();

    public static final native int PKRS_CashGames_get();

    public static final native int PKRS_Home_get();

    public static final native int PKRS_SitAndGo_get();

    public static final native int PKRS_Tournaments_get();

    public static final native int PKRS_Unknown_get();

    public static final native int PKRTBT_Always_get();

    public static final native int PKRTBT_CashTable_get();

    public static final native int PKRTBT_HomeGameTable_get();

    public static final native int PKRTBT_HomeGameTourn_get();

    public static final native int PKRTBT_Never_get();

    public static final native int PKRTBT_PPPEntry_get();

    public static final native int PKRTBT_SAG_get();

    public static final native int PKRTBT_SNG_Regen_get();

    public static final native int PKRTBT_SeatFinder_get();

    public static final native int PKRTBT_TableType_get();

    public static final native int PKRTBT_Unknown_get();

    public static final native int PKRTBT_WhenInvested_get();

    public static final native int PKRTBT_ZoomTable_get();

    public static final native int PKRTBT_Zoom_get();

    public static final native int PKRTGT_20_20_get();

    public static final native int PKRTGT_30_30_KO_get();

    public static final native int PKRTGT_30_30_get();

    public static final native int PKRTGT_50_50_Series_get();

    public static final native int PKRTGT_50_50_get();

    public static final native int PKRTGT_6Max_Club_get();

    public static final native int PKRTGT_APPTJeju_get();

    public static final native int PKRTGT_APPT_Korea_get();

    public static final native int PKRTGT_APPT_Macau_get();

    public static final native int PKRTGT_APPT_Manila_get();

    public static final native int PKRTGT_APPT_get();

    public static final native int PKRTGT_Afternoon_on_Stars_get();

    public static final native int PKRTGT_All_In_Shootout_get();

    public static final native int PKRTGT_BSOP_get();

    public static final native int PKRTGT_Battle_Royale_get();

    public static final native int PKRTGT_Blowout_Series_get();

    public static final native int PKRTGT_BountyBuilderSeries_get();

    public static final native int PKRTGT_BountyBuilders_get();

    public static final native int PKRTGT_BubbleRush_get();

    public static final native int PKRTGT_CardsChat_Freeroll_get();

    public static final native int PKRTGT_Carnaval_Series_get();

    public static final native int PKRTGT_CarnivalSeries_get();

    public static final native int PKRTGT_Carnival_get();

    public static final native int PKRTGT_Change_Up_get();

    public static final native int PKRTGT_Daily500_get();

    public static final native int PKRTGT_DailyMarathon_get();

    public static final native int PKRTGT_Deepstack_Saturday_get();

    public static final native int PKRTGT_DoubleDuece_get();

    public static final native int PKRTGT_EPT_Barcelona_get();

    public static final native int PKRTGT_EPT_Cyprus_get();

    public static final native int PKRTGT_EPT_London_get();

    public static final native int PKRTGT_EPT_Monte_Carlo_get();

    public static final native int PKRTGT_EPT_Online_get();

    public static final native int PKRTGT_EPT_Paris_get();

    public static final native int PKRTGT_EPT_Prague_get();

    public static final native int PKRTGT_EPT_Sochi_get();

    public static final native int PKRTGT_EPT_get();

    public static final native int PKRTGT_El_Clasico_get();

    public static final native int PKRTGT_Eureka_get();

    public static final native int PKRTGT_FPS_get();

    public static final native int PKRTGT_Fall_Fest_get();

    public static final native int PKRTGT_FastFriday_get();

    public static final native int PKRTGT_FatThursday_get();

    public static final native int PKRTGT_Fat_Tuesday_get();

    public static final native int PKRTGT_Fifty50_get();

    public static final native int PKRTGT_Football_Phase_get();

    public static final native int PKRTGT_FreerollSeries_get();

    public static final native int PKRTGT_Freeroll_get();

    public static final native int PKRTGT_Friday_Night_Fight_get();

    public static final native int PKRTGT_Full_KO_get();

    public static final native int PKRTGT_Galactic_Series_get();

    public static final native int PKRTGT_Half_Price_Sunday_get();

    public static final native int PKRTGT_HighRollers_get();

    public static final native int PKRTGT_High_Roller_Club_get();

    public static final native int PKRTGT_Hook_get();

    public static final native int PKRTGT_ICOOP_get();

    public static final native int PKRTGT_IMIN_Freeroll_get();

    public static final native int PKRTGT_INCOOP_get();

    public static final native int PKRTGT_INSCOOP_get();

    public static final native int PKRTGT_Irish_Open_get();

    public static final native int PKRTGT_Jab_get();

    public static final native int PKRTGT_JumboShrimp_get();

    public static final native int PKRTGT_KO_Fever_get();

    public static final native int PKRTGT_KO_Sunday_get();

    public static final native int PKRTGT_Knockouts_get();

    public static final native int PKRTGT_Lex_Live_get();

    public static final native int PKRTGT_Live_Satellites_get();

    public static final native int PKRTGT_MEGASTACK_Belgium_get();

    public static final native int PKRTGT_MEGASTACK_Dublin_get();

    public static final native int PKRTGT_MEGASTACK_France_get();

    public static final native int PKRTGT_MEGASTACK_GujanMestras_get();

    public static final native int PKRTGT_MEGASTACK_Italy_get();

    public static final native int PKRTGT_MEGASTACK_Le_Grande_Motte_get();

    public static final native int PKRTGT_MEGASTACK_London_get();

    public static final native int PKRTGT_MEGASTACK_Namur_get();

    public static final native int PKRTGT_MEGASTACK_Sanremo_get();

    public static final native int PKRTGT_MEGASTACK_UK_Ireland_get();

    public static final native int PKRTGT_MICOOP_get();

    public static final native int PKRTGT_MISCOOP_get();

    public static final native int PKRTGT_MIWCOOP_get();

    public static final native int PKRTGT_Macau_Poker_Cup_get();

    public static final native int PKRTGT_MicroMadness_get();

    public static final native int PKRTGT_MicroMillions_Marathon_get();

    public static final native int PKRTGT_MicroMillions_get();

    public static final native int PKRTGT_Micro_Series_get();

    public static final native int PKRTGT_Mid_Stakes_Madness_get();

    public static final native int PKRTGT_Midstake_Madness_get();

    public static final native int PKRTGT_Monday_6Max_get();

    public static final native int PKRTGT_Moonlight_Express_get();

    public static final native int PKRTGT_MultiStack_get();

    public static final native int PKRTGT_Mystery_Bounty_get();

    public static final native int PKRTGT_NAPT_Vegas_get();

    public static final native int PKRTGT_NJCOOP_get();

    public static final native int PKRTGT_NJSCOOP_get();

    public static final native int PKRTGT_NJWCOOP_get();

    public static final native int PKRTGT_New_Year_get();

    public static final native int PKRTGT_Night_On_Stars_get();

    public static final native int PKRTGT_Nightly_Stars_get();

    public static final native int PKRTGT_None_get();

    public static final native int PKRTGT_ONCOOP_get();

    public static final native int PKRTGT_O_Clasico_get();

    public static final native int PKRTGT_Omania_get();

    public static final native int PKRTGT_PACOOP_get();

    public static final native int PKRTGT_PASCOOP_get();

    public static final native int PKRTGT_PATHMTT2_get();

    public static final native int PKRTGT_PATHMTT3_get();

    public static final native int PKRTGT_PATHMTT4_get();

    public static final native int PKRTGT_PATHSNG2_get();

    public static final native int PKRTGT_PAWCOOP_get();

    public static final native int PKRTGT_PCA_get();

    public static final native int PKRTGT_PRESEASON_get();

    public static final native int PKRTGT_PSPC_get();

    public static final native int PKRTGT_PacificRimSpecial_get();

    public static final native int PKRTGT_Phased_get();

    public static final native int PKRTGT_PokerStars_MEGASTACK_get();

    public static final native int PKRTGT_Power_Path_Redeem_get();

    public static final native int PKRTGT_Promo10_get();

    public static final native int PKRTGT_Promo1_get();

    public static final native int PKRTGT_Promo2_get();

    public static final native int PKRTGT_Promo3_get();

    public static final native int PKRTGT_Promo4_get();

    public static final native int PKRTGT_Promo5_get();

    public static final native int PKRTGT_Promo6_get();

    public static final native int PKRTGT_Promo7_get();

    public static final native int PKRTGT_Promo8_get();

    public static final native int PKRTGT_Promo9_get();

    public static final native int PKRTGT_Red_Spade_Pass_get();

    public static final native int PKRTGT_SCOOP_get();

    public static final native int PKRTGT_SECOOP_get();

    public static final native int PKRTGT_SaturdayDuel_get();

    public static final native int PKRTGT_SaturdayEliminator_get();

    public static final native int PKRTGT_SaturdayKO_get();

    public static final native int PKRTGT_SaturdayMicro_get();

    public static final native int PKRTGT_SaturdayRebuy_get();

    public static final native int PKRTGT_SaturdayScuffle_get();

    public static final native int PKRTGT_SaturdaySlam_get();

    public static final native int PKRTGT_SaturdaySpeedway_get();

    public static final native int PKRTGT_SaturdaySpider_get();

    public static final native int PKRTGT_SaturdaySplash_get();

    public static final native int PKRTGT_Saturday_Line_Up_get();

    public static final native int PKRTGT_Saturday_Showdown_get();

    public static final native int PKRTGT_Shootouts_get();

    public static final native int PKRTGT_Splash_get();

    public static final native int PKRTGT_Stadium_Series_get();

    public static final native int PKRTGT_Summer_Festival_get();

    public static final native int PKRTGT_Summer_Series_get();

    public static final native int PKRTGT_Summer_Week_get();

    public static final native int PKRTGT_Sunday500_get();

    public static final native int PKRTGT_SundayBillion_get();

    public static final native int PKRTGT_SundayCooldown_get();

    public static final native int PKRTGT_SundayHORSE_get();

    public static final native int PKRTGT_SundayHighRoller_get();

    public static final native int PKRTGT_SundayKickoff_get();

    public static final native int PKRTGT_SundayMarathon_get();

    public static final native int PKRTGT_SundayMillion_get();

    public static final native int PKRTGT_SundayRebuy_get();

    public static final native int PKRTGT_SundayShowdown_get();

    public static final native int PKRTGT_SundaySlam_get();

    public static final native int PKRTGT_SundaySpecial_get();

    public static final native int PKRTGT_SundayStack_get();

    public static final native int PKRTGT_SundayStarter_get();

    public static final native int PKRTGT_SundayStorm_get();

    public static final native int PKRTGT_SundaySupersonic_get();

    public static final native int PKRTGT_SundayWarmUp_get();

    public static final native int PKRTGT_SundayWrapUp_get();

    public static final native int PKRTGT_Sunday_6Max_get();

    public static final native int PKRTGT_Sunday_Brawl_get();

    public static final native int PKRTGT_Sunday_Challenge_get();

    public static final native int PKRTGT_Sunday_Evening_get();

    public static final native int PKRTGT_Sunday_Full_KO_get();

    public static final native int PKRTGT_Sunday_Majors_get();

    public static final native int PKRTGT_Sunday_Micro_get();

    public static final native int PKRTGT_Sunday_Million_Anniversary_get();

    public static final native int PKRTGT_Sunday_Million_DE_Satellite_get();

    public static final native int PKRTGT_Sunday_Mini_get();

    public static final native int PKRTGT_Sunday_Omaha_HiLo_get();

    public static final native int PKRTGT_Sunday_Omaha_get();

    public static final native int PKRTGT_Sunday_Rumble_get();

    public static final native int PKRTGT_Sunday_Special_Knockout_get();

    public static final native int PKRTGT_Sunday_Stackosaurus_get();

    public static final native int PKRTGT_Sunday_Storm_Anniversary_get();

    public static final native int PKRTGT_Sunday_Storm_Rebuy_get();

    public static final native int PKRTGT_Sunday_Titan_get();

    public static final native int PKRTGT_Sunday_Zoom_get();

    public static final native int PKRTGT_SuperStack_get();

    public static final native int PKRTGT_SuperTuesday_get();

    public static final native int PKRTGT_Super_Monday_6th_Sense_get();

    public static final native int PKRTGT_Super_Monday_Bigger_get();

    public static final native int PKRTGT_Super_Monday_Hot_BigStack_Turbo_get();

    public static final native int PKRTGT_Super_Monday_Midnight_Express_get();

    public static final native int PKRTGT_Super_Monday_Night_on_Stars_get();

    public static final native int PKRTGT_Super_Monday_Omaha_get();

    public static final native int PKRTGT_Super_Monday_Uppercut_get();

    public static final native int PKRTGT_Super_Monday_get();

    public static final native int PKRTGT_Super_Thursday_6th_Sense_get();

    public static final native int PKRTGT_Super_Thursday_Bigger_get();

    public static final native int PKRTGT_Super_Thursday_Hot_BigStack_Turbo_get();

    public static final native int PKRTGT_Super_Thursday_Midnight_Express_get();

    public static final native int PKRTGT_Super_Thursday_Night_on_Stars_get();

    public static final native int PKRTGT_Super_Thursday_Omaha_get();

    public static final native int PKRTGT_Super_Thursday_Storm_get();

    public static final native int PKRTGT_Super_Thursday_Uppercut_get();

    public static final native int PKRTGT_Super_Thursday_get();

    public static final native int PKRTGT_TRIO_Series_get();

    public static final native int PKRTGT_TheDailyBigs_get();

    public static final native int PKRTGT_TheHotTurbos_get();

    public static final native int PKRTGT_The_Storm_Rebuy_get();

    public static final native int PKRTGT_ThursdayThrill_get();

    public static final native int PKRTGT_TimeTourneys_get();

    public static final native int PKRTGT_TripleThreat_get();

    public static final native int PKRTGT_TurboSeries_get();

    public static final native int PKRTGT_UKIPT_get();

    public static final native int PKRTGT_Ultra_KO_get();

    public static final native int PKRTGT_Uppercut_get();

    public static final native int PKRTGT_WCOOP_get();

    public static final native int PKRTGT_Wednesday_Storm_get();

    public static final native int PKRTGT_Wednesday_WTB_get();

    public static final native int PKRTGT_WinTheButton_get();

    public static final native int PKRTGT_Winter_Series_get();

    public static final native int PKRTGT_Women_Event_get();

    public static final native int PKRTGT_Women_Saturday_Heads_Up_get();

    public static final native int PKRTGT_WomensSunday_get();

    public static final native int PKRTGT_lobbygroup10_get();

    public static final native int PKRTGT_lobbygroup1_get();

    public static final native int PKRTGT_lobbygroup2_get();

    public static final native int PKRTGT_lobbygroup3_get();

    public static final native int PKRTGT_lobbygroup4_get();

    public static final native int PKRTGT_lobbygroup5_get();

    public static final native int PKRTGT_lobbygroup6_get();

    public static final native int PKRTGT_lobbygroup7_get();

    public static final native int PKRTGT_lobbygroup8_get();

    public static final native int PKRTGT_lobbygroup9_get();

    public static final native int PKRTGT_sagpromo10_get();

    public static final native int PKRTGT_sagpromo1_get();

    public static final native int PKRTGT_sagpromo2_get();

    public static final native int PKRTGT_sagpromo3_get();

    public static final native int PKRTGT_sagpromo4_get();

    public static final native int PKRTGT_sagpromo5_get();

    public static final native int PKRTGT_sagpromo6_get();

    public static final native int PKRTGT_sagpromo7_get();

    public static final native int PKRTGT_sagpromo8_get();

    public static final native int PKRTGT_sagpromo9_get();

    public static final native int PKRTP_None_get();

    public static final native int PKRTP_PayoutClassic_get();

    public static final native int PKRTP_PayoutProportional_get();

    public static final native int PKRTP_PayoutRefund_get();

    public static final native int PKRTS_Cancelled_get();

    public static final native int PKRTS_Closed_get();

    public static final native int PKRTS_Published_get();

    public static final native int PKRTS_RegistrationPaused_get();

    public static final native int PKRTS_SeatsAvail_get();

    public static final native int PKRTS_Started_get();

    public static final native int PKRTS_Unknown_get();

    public static final native int PKRTT_None_get();

    public static final native int PKRTT_StopBasedOnLevel_get();

    public static final native int PKRTT_StopBasedOnMinutes_get();

    public static final native int PKRTV_GenderFemale_get();

    public static final native int PKRTV_GenderMale_get();

    public static final native int PKRTV_HighRoller_get();

    public static final native int PKRTV_Knockout_get();

    public static final native int PKRTV_MysteryBounty_get();

    public static final native int PKRTV_OnDemand_get();

    public static final native int PKRTV_Phase_get();

    public static final native int PKRTV_ProgressivePlus_get();

    public static final native int PKRTV_Rebuy_get();

    public static final native int PKRTV_Regular_get();

    public static final native int PKRTV_Satellite_get();

    public static final native int PKRTV_SitAndGo_get();

    public static final native int PKRTV_SpinAndGoFlash_get();

    public static final native int PKRTV_SpinAndGoMax_get();

    public static final native int PKRTV_SpinAndGo_get();

    public static final native int PKRTV_TicketOrBuyin_get();

    public static final native int PKRTV_Time_get();

    public static final native int PKRTV_Unknown_get();

    public static final native int PKRTV_WinTheButton_get();

    public static final native int PKRTV_Zoom_get();

    public static final native int PKRT_Game_get();

    public static final native int PKRT_Shortcut_get();

    public static final native int PKRT_Unknown_get();

    public static final native int PKRWIZ_Sng_get();

    public static final native int PKRWIZ_Table_get();

    public static final native int PKRWIZ_Tournament_get();

    public static final native int PKRWIZ_Unknown_get();

    public static final native int PKReHrMemberRoleAdmin_get();

    public static final native int PKReHrMemberRoleApplied_get();

    public static final native int PKReHrMemberRoleFounder_get();

    public static final native int PKReHrMemberRoleGuest_get();

    public static final native int PKReHrMemberRoleMember_get();

    public static final native int PKReHrMemberRoleObserver_get();

    public static final native int PKReHrMemberRoleShadowFounder_get();

    public static final native int PKReHrMemberRoleSuspended_get();

    public static final native String ProgressivePlusInfo_currency_get(long j10, ProgressivePlusInfo progressivePlusInfo);

    public static final native void ProgressivePlusInfo_currency_set(long j10, ProgressivePlusInfo progressivePlusInfo, String str);

    public static final native String ProgressivePlusInfo_displayName_get(long j10, ProgressivePlusInfo progressivePlusInfo);

    public static final native void ProgressivePlusInfo_displayName_set(long j10, ProgressivePlusInfo progressivePlusInfo, String str);

    public static final native String ProgressivePlusInfo_gameName_get(long j10, ProgressivePlusInfo progressivePlusInfo);

    public static final native void ProgressivePlusInfo_gameName_set(long j10, ProgressivePlusInfo progressivePlusInfo, String str);

    public static final native int ProgressivePlusInfo_gameType_get(long j10, ProgressivePlusInfo progressivePlusInfo);

    public static final native void ProgressivePlusInfo_gameType_set(long j10, ProgressivePlusInfo progressivePlusInfo, int i10);

    public static final native int ProgressivePlusInfo_handType_get(long j10, ProgressivePlusInfo progressivePlusInfo);

    public static final native void ProgressivePlusInfo_handType_set(long j10, ProgressivePlusInfo progressivePlusInfo, int i10);

    public static final native boolean ProgressivePlusInfo_isHiLo_get(long j10, ProgressivePlusInfo progressivePlusInfo);

    public static final native void ProgressivePlusInfo_isHiLo_set(long j10, ProgressivePlusInfo progressivePlusInfo, boolean z10);

    public static final native boolean ProgressivePlusInfo_isPaused_get(long j10, ProgressivePlusInfo progressivePlusInfo);

    public static final native void ProgressivePlusInfo_isPaused_set(long j10, ProgressivePlusInfo progressivePlusInfo, boolean z10);

    public static final native boolean ProgressivePlusInfo_isPlayMoney_get(long j10, ProgressivePlusInfo progressivePlusInfo);

    public static final native void ProgressivePlusInfo_isPlayMoney_set(long j10, ProgressivePlusInfo progressivePlusInfo, boolean z10);

    public static final native int ProgressivePlusInfo_maxEntriesPerPlayer_get(long j10, ProgressivePlusInfo progressivePlusInfo);

    public static final native void ProgressivePlusInfo_maxEntriesPerPlayer_set(long j10, ProgressivePlusInfo progressivePlusInfo, int i10);

    public static final native int ProgressivePlusInfo_potStructure_get(long j10, ProgressivePlusInfo progressivePlusInfo);

    public static final native void ProgressivePlusInfo_potStructure_set(long j10, ProgressivePlusInfo progressivePlusInfo, int i10);

    public static final native long ProgressivePlusInfo_pppId_get(long j10, ProgressivePlusInfo progressivePlusInfo);

    public static final native void ProgressivePlusInfo_pppId_set(long j10, ProgressivePlusInfo progressivePlusInfo, long j11);

    public static final native boolean ProgressivePlusInfo_regOpen_get(long j10, ProgressivePlusInfo progressivePlusInfo);

    public static final native void ProgressivePlusInfo_regOpen_set(long j10, ProgressivePlusInfo progressivePlusInfo, boolean z10);

    public static final native long ProgressivePlusInfo_seqId_get(long j10, ProgressivePlusInfo progressivePlusInfo);

    public static final native void ProgressivePlusInfo_seqId_set(long j10, ProgressivePlusInfo progressivePlusInfo, long j11);

    public static final native long ProgressivePlusInfo_winnerCashoutThreshold_get(long j10, ProgressivePlusInfo progressivePlusInfo);

    public static final native void ProgressivePlusInfo_winnerCashoutThreshold_set(long j10, ProgressivePlusInfo progressivePlusInfo, long j11);

    public static final native long ProgressivePlusProvider_BuyInTierInfo_buyInTierId_get(long j10, ProgressivePlusProvider.BuyInTierInfo buyInTierInfo);

    public static final native void ProgressivePlusProvider_BuyInTierInfo_buyInTierId_set(long j10, ProgressivePlusProvider.BuyInTierInfo buyInTierInfo, long j11);

    public static final native long ProgressivePlusProvider_BuyInTierInfo_buyIn_get(long j10, ProgressivePlusProvider.BuyInTierInfo buyInTierInfo);

    public static final native void ProgressivePlusProvider_BuyInTierInfo_buyIn_set(long j10, ProgressivePlusProvider.BuyInTierInfo buyInTierInfo, long j11);

    public static final native boolean ProgressivePlusProvider_BuyInTierInfo_isDefault_get(long j10, ProgressivePlusProvider.BuyInTierInfo buyInTierInfo);

    public static final native void ProgressivePlusProvider_BuyInTierInfo_isDefault_set(long j10, ProgressivePlusProvider.BuyInTierInfo buyInTierInfo, boolean z10);

    public static final native long ProgressivePlusProvider_BuyInTierInfo_rake_get(long j10, ProgressivePlusProvider.BuyInTierInfo buyInTierInfo);

    public static final native void ProgressivePlusProvider_BuyInTierInfo_rake_set(long j10, ProgressivePlusProvider.BuyInTierInfo buyInTierInfo, long j11);

    public static final native boolean ProgressivePlusProvider_BuyInTierInfo_userHasTicket_get(long j10, ProgressivePlusProvider.BuyInTierInfo buyInTierInfo);

    public static final native void ProgressivePlusProvider_BuyInTierInfo_userHasTicket_set(long j10, ProgressivePlusProvider.BuyInTierInfo buyInTierInfo, boolean z10);

    public static final native BigInteger ProgressivePlusProvider_FeaturedFinisher_cashoutAmount_get(long j10, ProgressivePlusProvider.FeaturedFinisher featuredFinisher);

    public static final native void ProgressivePlusProvider_FeaturedFinisher_cashoutAmount_set(long j10, ProgressivePlusProvider.FeaturedFinisher featuredFinisher, BigInteger bigInteger);

    public static final native BigInteger ProgressivePlusProvider_FeaturedFinisher_totalKOAmount_get(long j10, ProgressivePlusProvider.FeaturedFinisher featuredFinisher);

    public static final native void ProgressivePlusProvider_FeaturedFinisher_totalKOAmount_set(long j10, ProgressivePlusProvider.FeaturedFinisher featuredFinisher, BigInteger bigInteger);

    public static final native String ProgressivePlusProvider_FeaturedFinisher_userId_get(long j10, ProgressivePlusProvider.FeaturedFinisher featuredFinisher);

    public static final native void ProgressivePlusProvider_FeaturedFinisher_userId_set(long j10, ProgressivePlusProvider.FeaturedFinisher featuredFinisher, String str);

    public static final native BigInteger ProgressivePlusProvider_FeaturedKO_knockedOutPlayerValue_get(long j10, ProgressivePlusProvider.FeaturedKO featuredKO);

    public static final native void ProgressivePlusProvider_FeaturedKO_knockedOutPlayerValue_set(long j10, ProgressivePlusProvider.FeaturedKO featuredKO, BigInteger bigInteger);

    public static final native BigInteger ProgressivePlusProvider_FeaturedKO_koTime_t_get(long j10, ProgressivePlusProvider.FeaturedKO featuredKO);

    public static final native void ProgressivePlusProvider_FeaturedKO_koTime_t_set(long j10, ProgressivePlusProvider.FeaturedKO featuredKO, BigInteger bigInteger);

    public static final native String ProgressivePlusProvider_FeaturedKO_userId_get(long j10, ProgressivePlusProvider.FeaturedKO featuredKO);

    public static final native void ProgressivePlusProvider_FeaturedKO_userId_set(long j10, ProgressivePlusProvider.FeaturedKO featuredKO, String str);

    public static final native BigInteger ProgressivePlusProvider_FeaturedKO_winAmount_get(long j10, ProgressivePlusProvider.FeaturedKO featuredKO);

    public static final native void ProgressivePlusProvider_FeaturedKO_winAmount_set(long j10, ProgressivePlusProvider.FeaturedKO featuredKO, BigInteger bigInteger);

    public static final native long ProgressivePlusProvider_Featured_featuredFinishers_get(long j10, ProgressivePlusProvider.Featured featured);

    public static final native void ProgressivePlusProvider_Featured_featuredFinishers_set(long j10, ProgressivePlusProvider.Featured featured, long j11, VectorProgressivePlusFeaturedFinisher vectorProgressivePlusFeaturedFinisher);

    public static final native long ProgressivePlusProvider_Featured_featuredKOs_get(long j10, ProgressivePlusProvider.Featured featured);

    public static final native void ProgressivePlusProvider_Featured_featuredKOs_set(long j10, ProgressivePlusProvider.Featured featured, long j11, VectorProgressivePlusFeaturedKO vectorProgressivePlusFeaturedKO);

    public static final native long ProgressivePlusProvider_Featured_koHallOfFame_get(long j10, ProgressivePlusProvider.Featured featured);

    public static final native void ProgressivePlusProvider_Featured_koHallOfFame_set(long j10, ProgressivePlusProvider.Featured featured, long j11, VectorProgressivePlusFeaturedKO vectorProgressivePlusFeaturedKO);

    public static final native long ProgressivePlusProvider_ProgressivePlusEntry_amountEarned_get(long j10, ProgressivePlusProvider.ProgressivePlusEntry progressivePlusEntry);

    public static final native void ProgressivePlusProvider_ProgressivePlusEntry_amountEarned_set(long j10, ProgressivePlusProvider.ProgressivePlusEntry progressivePlusEntry, long j11);

    public static final native long ProgressivePlusProvider_ProgressivePlusEntry_amountOnHead_get(long j10, ProgressivePlusProvider.ProgressivePlusEntry progressivePlusEntry);

    public static final native void ProgressivePlusProvider_ProgressivePlusEntry_amountOnHead_set(long j10, ProgressivePlusProvider.ProgressivePlusEntry progressivePlusEntry, long j11);

    public static final native long ProgressivePlusProvider_ProgressivePlusEntry_buyInTierId_get(long j10, ProgressivePlusProvider.ProgressivePlusEntry progressivePlusEntry);

    public static final native void ProgressivePlusProvider_ProgressivePlusEntry_buyInTierId_set(long j10, ProgressivePlusProvider.ProgressivePlusEntry progressivePlusEntry, long j11);

    public static final native boolean ProgressivePlusProvider_ProgressivePlusEntry_canUnregister_get(long j10, ProgressivePlusProvider.ProgressivePlusEntry progressivePlusEntry);

    public static final native void ProgressivePlusProvider_ProgressivePlusEntry_canUnregister_set(long j10, ProgressivePlusProvider.ProgressivePlusEntry progressivePlusEntry, boolean z10);

    public static final native BigInteger ProgressivePlusProvider_ProgressivePlusEntry_pppEntryId_get(long j10, ProgressivePlusProvider.ProgressivePlusEntry progressivePlusEntry);

    public static final native void ProgressivePlusProvider_ProgressivePlusEntry_pppEntryId_set(long j10, ProgressivePlusProvider.ProgressivePlusEntry progressivePlusEntry, BigInteger bigInteger);

    public static final native int ProgressivePlusProvider_ProgressivePlusEntry_status_get(long j10, ProgressivePlusProvider.ProgressivePlusEntry progressivePlusEntry);

    public static final native void ProgressivePlusProvider_ProgressivePlusEntry_status_set(long j10, ProgressivePlusProvider.ProgressivePlusEntry progressivePlusEntry, int i10);

    public static final native BigInteger ProgressivePlusProvider_ProgressivePlusEntry_tournId_get(long j10, ProgressivePlusProvider.ProgressivePlusEntry progressivePlusEntry);

    public static final native void ProgressivePlusProvider_ProgressivePlusEntry_tournId_set(long j10, ProgressivePlusProvider.ProgressivePlusEntry progressivePlusEntry, BigInteger bigInteger);

    public static final native void ProgressivePlusProvider_change_ownership(ProgressivePlusProvider progressivePlusProvider, long j10, boolean z10);

    public static final native long ProgressivePlusProvider_continuePlay(long j10, ProgressivePlusProvider progressivePlusProvider, BigInteger bigInteger);

    public static final native void ProgressivePlusProvider_director_connect(ProgressivePlusProvider progressivePlusProvider, long j10, boolean z10, boolean z11);

    public static final native long ProgressivePlusProvider_getBuyInTierInfo(long j10, ProgressivePlusProvider progressivePlusProvider);

    public static final native String ProgressivePlusProvider_getDescription(long j10, ProgressivePlusProvider progressivePlusProvider);

    public static final native long ProgressivePlusProvider_getEntries(long j10, ProgressivePlusProvider progressivePlusProvider);

    public static final native long ProgressivePlusProvider_getFeatured(long j10, ProgressivePlusProvider progressivePlusProvider);

    public static final native long ProgressivePlusProvider_getInfo(long j10, ProgressivePlusProvider progressivePlusProvider);

    public static final native long ProgressivePlusProvider_getPersonalBests(long j10, ProgressivePlusProvider progressivePlusProvider);

    public static final native String ProgressivePlusProvider_getTableDesc(long j10, ProgressivePlusProvider progressivePlusProvider, BigInteger bigInteger);

    public static final native void ProgressivePlusProvider_onContinuePlay(long j10, ProgressivePlusProvider progressivePlusProvider, long j11);

    public static final native void ProgressivePlusProvider_onContinuePlayError(long j10, ProgressivePlusProvider progressivePlusProvider, long j11, Error error);

    public static final native void ProgressivePlusProvider_onContinuePlayErrorSwigExplicitProgressivePlusProvider(long j10, ProgressivePlusProvider progressivePlusProvider, long j11, Error error);

    public static final native void ProgressivePlusProvider_onContinuePlaySwigExplicitProgressivePlusProvider(long j10, ProgressivePlusProvider progressivePlusProvider, long j11);

    public static final native void ProgressivePlusProvider_onEntriesError(long j10, ProgressivePlusProvider progressivePlusProvider, long j11, Error error);

    public static final native void ProgressivePlusProvider_onEntriesErrorSwigExplicitProgressivePlusProvider(long j10, ProgressivePlusProvider progressivePlusProvider, long j11, Error error);

    public static final native void ProgressivePlusProvider_onEntriesUpdated(long j10, ProgressivePlusProvider progressivePlusProvider, long j11);

    public static final native void ProgressivePlusProvider_onEntriesUpdatedSwigExplicitProgressivePlusProvider(long j10, ProgressivePlusProvider progressivePlusProvider, long j11);

    public static final native void ProgressivePlusProvider_onFeaturedUpdated(long j10, ProgressivePlusProvider progressivePlusProvider);

    public static final native void ProgressivePlusProvider_onFeaturedUpdatedSwigExplicitProgressivePlusProvider(long j10, ProgressivePlusProvider progressivePlusProvider);

    public static final native void ProgressivePlusProvider_onInfoUpdated(long j10, ProgressivePlusProvider progressivePlusProvider);

    public static final native void ProgressivePlusProvider_onInfoUpdatedSwigExplicitProgressivePlusProvider(long j10, ProgressivePlusProvider progressivePlusProvider);

    public static final native void ProgressivePlusProvider_onPausePlay(long j10, ProgressivePlusProvider progressivePlusProvider, long j11);

    public static final native void ProgressivePlusProvider_onPausePlayError(long j10, ProgressivePlusProvider progressivePlusProvider, long j11, Error error);

    public static final native void ProgressivePlusProvider_onPausePlayErrorSwigExplicitProgressivePlusProvider(long j10, ProgressivePlusProvider progressivePlusProvider, long j11, Error error);

    public static final native void ProgressivePlusProvider_onPausePlaySwigExplicitProgressivePlusProvider(long j10, ProgressivePlusProvider progressivePlusProvider, long j11);

    public static final native void ProgressivePlusProvider_onUnregisterError(long j10, ProgressivePlusProvider progressivePlusProvider, long j11, Error error);

    public static final native void ProgressivePlusProvider_onUnregisterErrorSwigExplicitProgressivePlusProvider(long j10, ProgressivePlusProvider progressivePlusProvider, long j11, Error error);

    public static final native void ProgressivePlusProvider_onUnregistered(long j10, ProgressivePlusProvider progressivePlusProvider, long j11);

    public static final native void ProgressivePlusProvider_onUnregisteredSwigExplicitProgressivePlusProvider(long j10, ProgressivePlusProvider progressivePlusProvider, long j11);

    public static final native long ProgressivePlusProvider_pausePlay(long j10, ProgressivePlusProvider progressivePlusProvider, BigInteger bigInteger);

    public static final native long ProgressivePlusProvider_requestEntries(long j10, ProgressivePlusProvider progressivePlusProvider);

    public static final native long ProgressivePlusProvider_startBuyin(long j10, ProgressivePlusProvider progressivePlusProvider, long j11);

    public static final native long ProgressivePlusProvider_unregister(long j10, ProgressivePlusProvider progressivePlusProvider, BigInteger bigInteger);

    public static final native int RestrictedTo_Female_get();

    public static final native int RestrictedTo_Last_get();

    public static final native int RestrictedTo_Male_get();

    public static final native int RestrictedTo_None_get();

    public static final native long Settings_AutoRebuyCashGames_autoRebuyFLToValue_get(long j10, Settings.AutoRebuyCashGames autoRebuyCashGames);

    public static final native void Settings_AutoRebuyCashGames_autoRebuyFLToValue_set(long j10, Settings.AutoRebuyCashGames autoRebuyCashGames, long j11);

    public static final native int Settings_AutoRebuyCashGames_autoRebuyFLTo_get(long j10, Settings.AutoRebuyCashGames autoRebuyCashGames);

    public static final native void Settings_AutoRebuyCashGames_autoRebuyFLTo_set(long j10, Settings.AutoRebuyCashGames autoRebuyCashGames, int i10);

    public static final native long Settings_AutoRebuyCashGames_autoRebuyFLWhenValue_get(long j10, Settings.AutoRebuyCashGames autoRebuyCashGames);

    public static final native void Settings_AutoRebuyCashGames_autoRebuyFLWhenValue_set(long j10, Settings.AutoRebuyCashGames autoRebuyCashGames, long j11);

    public static final native int Settings_AutoRebuyCashGames_autoRebuyFLWhen_get(long j10, Settings.AutoRebuyCashGames autoRebuyCashGames);

    public static final native void Settings_AutoRebuyCashGames_autoRebuyFLWhen_set(long j10, Settings.AutoRebuyCashGames autoRebuyCashGames, int i10);

    public static final native long Settings_AutoRebuyCashGames_autoRebuyNLToValue_get(long j10, Settings.AutoRebuyCashGames autoRebuyCashGames);

    public static final native void Settings_AutoRebuyCashGames_autoRebuyNLToValue_set(long j10, Settings.AutoRebuyCashGames autoRebuyCashGames, long j11);

    public static final native int Settings_AutoRebuyCashGames_autoRebuyNLTo_get(long j10, Settings.AutoRebuyCashGames autoRebuyCashGames);

    public static final native void Settings_AutoRebuyCashGames_autoRebuyNLTo_set(long j10, Settings.AutoRebuyCashGames autoRebuyCashGames, int i10);

    public static final native long Settings_AutoRebuyCashGames_autoRebuyNLWhenValue_get(long j10, Settings.AutoRebuyCashGames autoRebuyCashGames);

    public static final native void Settings_AutoRebuyCashGames_autoRebuyNLWhenValue_set(long j10, Settings.AutoRebuyCashGames autoRebuyCashGames, long j11);

    public static final native int Settings_AutoRebuyCashGames_autoRebuyNLWhen_get(long j10, Settings.AutoRebuyCashGames autoRebuyCashGames);

    public static final native void Settings_AutoRebuyCashGames_autoRebuyNLWhen_set(long j10, Settings.AutoRebuyCashGames autoRebuyCashGames, int i10);

    public static final native int Settings_BettingButton_type_get(long j10, Settings.BettingButton bettingButton);

    public static final native void Settings_BettingButton_type_set(long j10, Settings.BettingButton bettingButton, int i10);

    public static final native float Settings_BettingButton_value_get(long j10, Settings.BettingButton bettingButton);

    public static final native void Settings_BettingButton_value_set(long j10, Settings.BettingButton bettingButton, float f10);

    public static final native void Settings_Listener_change_ownership(Settings.Listener listener, long j10, boolean z10);

    public static final native void Settings_Listener_director_connect(Settings.Listener listener, long j10, boolean z10, boolean z11);

    public static final native void Settings_Listener_onAnimationUpdated(long j10, Settings.Listener listener);

    public static final native void Settings_Listener_onAnimationUpdatedSwigExplicitListener(long j10, Settings.Listener listener);

    public static final native void Settings_Listener_onAutoRebuyCashGamesUpdated(long j10, Settings.Listener listener);

    public static final native void Settings_Listener_onAutoRebuyCashGamesUpdatedSwigExplicitListener(long j10, Settings.Listener listener);

    public static final native void Settings_Listener_onAutoRebuyInTournUpdated(long j10, Settings.Listener listener);

    public static final native void Settings_Listener_onAutoRebuyInTournUpdatedSwigExplicitListener(long j10, Settings.Listener listener);

    public static final native void Settings_Listener_onBettingButtonUpdated(long j10, Settings.Listener listener, int i10);

    public static final native void Settings_Listener_onBettingButtonUpdatedSwigExplicitListener(long j10, Settings.Listener listener, int i10);

    public static final native void Settings_Listener_onBooleanUpdated(long j10, Settings.Listener listener, int i10);

    public static final native void Settings_Listener_onBooleanUpdatedSwigExplicitListener(long j10, Settings.Listener listener, int i10);

    public static final native void Settings_Listener_onGraphicsQualityUpdated(long j10, Settings.Listener listener);

    public static final native void Settings_Listener_onGraphicsQualityUpdatedSwigExplicitListener(long j10, Settings.Listener listener);

    public static final native void Settings_Listener_onInt64Updated(long j10, Settings.Listener listener, int i10);

    public static final native void Settings_Listener_onInt64UpdatedSwigExplicitListener(long j10, Settings.Listener listener, int i10);

    public static final native void Settings_Listener_onRunItTwiceUpdated(long j10, Settings.Listener listener);

    public static final native void Settings_Listener_onRunItTwiceUpdatedSwigExplicitListener(long j10, Settings.Listener listener);

    public static final native void Settings_Listener_onSetMultiCurrencyConvertOptions(long j10, Settings.Listener listener, long j11);

    public static final native void Settings_Listener_onSetMultiCurrencyConvertOptionsError(long j10, Settings.Listener listener, long j11, Error error);

    public static final native void Settings_Listener_onSetMultiCurrencyConvertOptionsErrorSwigExplicitListener(long j10, Settings.Listener listener, long j11, Error error);

    public static final native void Settings_Listener_onSetMultiCurrencyConvertOptionsSwigExplicitListener(long j10, Settings.Listener listener, long j11);

    public static final native void Settings_Listener_onSettingValueReported(long j10, Settings.Listener listener, String str, String str2, String str3, long j11);

    public static final native void Settings_Listener_onSettingValueReportedSwigExplicitListener(long j10, Settings.Listener listener, String str, String str2, String str3, long j11);

    public static final native void Settings_Listener_onTimeBankTriggerOptionUpdated(long j10, Settings.Listener listener);

    public static final native void Settings_Listener_onTimeBankTriggerOptionUpdatedSwigExplicitListener(long j10, Settings.Listener listener);

    public static final native void Settings_Listener_onVisibilityUpdated(long j10, Settings.Listener listener, int i10);

    public static final native void Settings_Listener_onVisibilityUpdatedSwigExplicitListener(long j10, Settings.Listener listener, int i10);

    public static final native int Settings_getAnimationMode();

    public static final native long Settings_getAutoRebuyCashGames();

    public static final native int Settings_getAutoRebuyTypeInTourn();

    public static final native long Settings_getBettingButton(int i10);

    public static final native boolean Settings_getBoolean(int i10);

    public static final native int Settings_getGraphicsQuality();

    public static final native long Settings_getInt64(int i10);

    public static final native int Settings_getRunItTwice();

    public static final native int Settings_getTimeBankTriggerOption();

    public static final native boolean Settings_isConvertBuyIn();

    public static final native boolean Settings_isConvertWinnings();

    public static final native boolean Settings_isEnabled(int i10);

    public static final native boolean Settings_isProgressivePlusVisible();

    public static final native boolean Settings_isShowResponsibleGamingLink(boolean z10);

    public static final native boolean Settings_isShowTimeOnTable();

    public static final native boolean Settings_isVisible(int i10);

    public static final native void Settings_resetBettingButtons();

    public static final native void Settings_setAnimationMode(int i10);

    public static final native void Settings_setAutoRebuyCashGames(long j10, Settings.AutoRebuyCashGames autoRebuyCashGames);

    public static final native void Settings_setAutoRebuyTypeInTourn(int i10);

    public static final native void Settings_setBettingButton(long j10, Settings.BettingButton bettingButton, int i10);

    public static final native void Settings_setBoolean(int i10, boolean z10);

    public static final native void Settings_setCameraPermission(boolean z10);

    public static final native void Settings_setGraphicsQuality(int i10);

    public static final native void Settings_setInt64(int i10, long j10);

    public static final native void Settings_setMicrophonePermission(boolean z10);

    public static final native long Settings_setMultiCurrencyConvertOptions(boolean z10, boolean z11);

    public static final native void Settings_setRunItTwice(int i10);

    public static final native void Settings_setTimeBankTriggerOption(int i10);

    public static void SwigDirector_BuyInProvider_onBuyIn(BuyInProvider buyInProvider, long j10, String str) {
        buyInProvider.onBuyIn(j10, str);
    }

    public static void SwigDirector_BuyInProvider_onBuyInError(BuyInProvider buyInProvider, long j10) {
        buyInProvider.onBuyInError(new Error(j10, true));
    }

    public static void SwigDirector_BuyInProvider_onExternalMiniGameUrlTagUpdated(BuyInProvider buyInProvider) {
        buyInProvider.onExternalMiniGameUrlTagUpdated();
    }

    public static void SwigDirector_BuyInProvider_onInfoUpdated(BuyInProvider buyInProvider) {
        buyInProvider.onInfoUpdated();
    }

    public static void SwigDirector_BuyInProvider_onLeave(BuyInProvider buyInProvider, long j10) {
        buyInProvider.onLeave(j10);
    }

    public static void SwigDirector_BuyInProvider_onLeaveError(BuyInProvider buyInProvider, long j10) {
        buyInProvider.onLeaveError(new Error(j10, true));
    }

    public static void SwigDirector_BuyInProvider_onStartError(BuyInProvider buyInProvider, long j10) {
        buyInProvider.onStartError(new Error(j10, true));
    }

    public static void SwigDirector_BuyInProvider_onTableSeated(BuyInProvider buyInProvider) {
        buyInProvider.onTableSeated();
    }

    public static void SwigDirector_GameManager_Listener_onExternalMiniGameUrlTagUpdated(GameManager.Listener listener, long j10) {
        listener.onExternalMiniGameUrlTagUpdated(j10);
    }

    public static void SwigDirector_GameManager_Listener_onGamblingTestRequested(GameManager.Listener listener) {
        listener.onGamblingTestRequested();
    }

    public static void SwigDirector_GameManager_Listener_onGameActionRequired(GameManager.Listener listener, long j10, boolean z10) {
        listener.onGameActionRequired(j10, z10);
    }

    public static void SwigDirector_GameManager_Listener_onGameAddOnOpen(GameManager.Listener listener, long j10, boolean z10) {
        listener.onGameAddOnOpen(j10, z10);
    }

    public static void SwigDirector_GameManager_Listener_onGameAddStacksOpen(GameManager.Listener listener, long j10, boolean z10) {
        listener.onGameAddStacksOpen(j10, z10);
    }

    public static void SwigDirector_GameManager_Listener_onGameCardsUpdated(GameManager.Listener listener, long j10, byte b10, long j11) {
        listener.onGameCardsUpdated(j10, b10, new VectorGameManagerCard(j11, true));
    }

    public static void SwigDirector_GameManager_Listener_onGameClosed(GameManager.Listener listener, long j10) {
        listener.onGameClosed(j10);
    }

    public static void SwigDirector_GameManager_Listener_onGameHideMessage(GameManager.Listener listener, long j10, long j11) {
        listener.onGameHideMessage(j10, j11);
    }

    public static void SwigDirector_GameManager_Listener_onGameItemUpdated(GameManager.Listener listener, long j10) {
        listener.onGameItemUpdated(j10);
    }

    public static void SwigDirector_GameManager_Listener_onGameOptionalThemesUpdated(GameManager.Listener listener, long j10) {
        listener.onGameOptionalThemesUpdated(j10);
    }

    public static void SwigDirector_GameManager_Listener_onGameRebuyOpen(GameManager.Listener listener, long j10, boolean z10) {
        listener.onGameRebuyOpen(j10, z10);
    }

    public static void SwigDirector_GameManager_Listener_onGameShowMessage(GameManager.Listener listener, long j10, long j11) {
        listener.onGameShowMessage(j10, new GameManager.Message(j11, true));
    }

    public static void SwigDirector_GameManager_Listener_onGameShowdownRound(GameManager.Listener listener, long j10, boolean z10) {
        listener.onGameShowdownRound(j10, z10);
    }

    public static void SwigDirector_GameManager_Listener_onGameTableBuyIn(GameManager.Listener listener, long j10, String str, boolean z10) {
        listener.onGameTableBuyIn(j10, str, z10);
    }

    public static void SwigDirector_GameManager_Listener_onGameUpdateMessage(GameManager.Listener listener, long j10, long j11) {
        listener.onGameUpdateMessage(j10, new GameManager.Message(j11, true));
    }

    public static void SwigDirector_GameManager_Listener_onGeoLocationSitOut(GameManager.Listener listener, int i10, String str) {
        listener.onGeoLocationSitOut(i10, str);
    }

    public static void SwigDirector_GameManager_Listener_onLowFPSRequested(GameManager.Listener listener) {
        listener.onLowFPSRequested();
    }

    public static void SwigDirector_GameManager_Listener_onResponsibleGamingRequested(GameManager.Listener listener) {
        listener.onResponsibleGamingRequested();
    }

    public static void SwigDirector_GameManager_Listener_onSelfExclusionRequested(GameManager.Listener listener) {
        listener.onSelfExclusionRequested();
    }

    public static void SwigDirector_GameManager_Listener_onSideGameUpdated(GameManager.Listener listener, long j10, boolean z10, boolean z11, String str, String str2, int i10, int i11) {
        listener.onSideGameUpdated(j10, z10, z11, str, str2, PKRSideGameType.swigToEnum(i10), PKRSideGameStatusType.swigToEnum(i11));
    }

    public static void SwigDirector_GameManager_Listener_onUserActionReported(GameManager.Listener listener, long j10, String str, String str2, String str3, long j11) {
        listener.onUserActionReported(j10, str, str2, str3, j11);
    }

    public static void SwigDirector_HomeGamesProvider_onJoinHomeClub(HomeGamesProvider homeGamesProvider, long j10) {
        homeGamesProvider.onJoinHomeClub(j10);
    }

    public static void SwigDirector_HomeGamesProvider_onJoinHomeClubError(HomeGamesProvider homeGamesProvider, long j10) {
        homeGamesProvider.onJoinHomeClubError(new Error(j10, true));
    }

    public static void SwigDirector_HomeGamesProvider_onLeaveHomeClub(HomeGamesProvider homeGamesProvider, long j10) {
        homeGamesProvider.onLeaveHomeClub(j10);
    }

    public static void SwigDirector_HomeGamesProvider_onLeaveHomeClubError(HomeGamesProvider homeGamesProvider, long j10) {
        homeGamesProvider.onLeaveHomeClubError(new Error(j10, true));
    }

    public static void SwigDirector_HomeGamesProvider_onUserClubsError(HomeGamesProvider homeGamesProvider, long j10) {
        homeGamesProvider.onUserClubsError(new Error(j10, true));
    }

    public static void SwigDirector_HomeGamesProvider_onUserClubsUpdated(HomeGamesProvider homeGamesProvider, long j10) {
        homeGamesProvider.onUserClubsUpdated(j10);
    }

    public static void SwigDirector_ListProvider_onItemOpenError(ListProvider listProvider, long j10) {
        listProvider.onItemOpenError(new Error(j10, true));
    }

    public static void SwigDirector_ListProvider_onItemOpened(ListProvider listProvider, long j10) {
        listProvider.onItemOpened(j10);
    }

    public static void SwigDirector_ListProvider_onItemsReloaded(ListProvider listProvider, long j10, long j11) {
        listProvider.onItemsReloaded(j10, new ListProvider.ItemListInfo(j11, true));
    }

    public static void SwigDirector_ListProvider_onItemsUpdated(ListProvider listProvider, long j10) {
        listProvider.onItemsUpdated(new VectorUInt32(j10, true));
    }

    public static void SwigDirector_Lobby_Listener_onBrandedLobbiesUpdated(Lobby.Listener listener, long j10, long j11) {
        listener.onBrandedLobbiesUpdated(j10, new VectorLobbyListInfo(j11, true));
    }

    public static void SwigDirector_Lobby_Listener_onCurrentGamesUpdated(Lobby.Listener listener) {
        listener.onCurrentGamesUpdated();
    }

    public static void SwigDirector_Lobby_Listener_onCurrentTablesOpened(Lobby.Listener listener, long j10, long j11, long j12) {
        listener.onCurrentTablesOpened(j10, j11, j12);
    }

    public static void SwigDirector_Lobby_Listener_onFailureTableConnection(Lobby.Listener listener, long j10) {
        listener.onFailureTableConnection(new Error(j10, true));
    }

    public static void SwigDirector_Lobby_Listener_onMainLobbyAvailability(Lobby.Listener listener) {
        listener.onMainLobbyAvailability();
    }

    public static void SwigDirector_Lobby_Listener_onOpenApplicationURL(Lobby.Listener listener, String str) {
        listener.onOpenApplicationURL(str);
    }

    public static void SwigDirector_Lobby_Listener_onOpenBrandedLobby(Lobby.Listener listener, long j10, long j11) {
        listener.onOpenBrandedLobby(j10, new Lobby.BrandedLobbyData(j11, true));
    }

    public static void SwigDirector_Lobby_Listener_onOpenTable(Lobby.Listener listener, long j10, String str) {
        listener.onOpenTable(j10, str);
    }

    public static void SwigDirector_Lobby_Listener_onOpenTableBuyIn(Lobby.Listener listener, long j10, String str) {
        listener.onOpenTableBuyIn(j10, str);
    }

    public static void SwigDirector_Lobby_Listener_onOpenTournament(Lobby.Listener listener, long j10, String str) {
        listener.onOpenTournament(j10, str);
    }

    public static void SwigDirector_Lobby_Listener_onOpenTournamentError(Lobby.Listener listener, long j10) {
        listener.onOpenTournamentError(new Error(j10, true));
    }

    public static void SwigDirector_Lobby_Listener_onPlayersStatsUpdated(Lobby.Listener listener, long j10, long j11) {
        listener.onPlayersStatsUpdated(j10, new Lobby.PlayersStats(j11, true));
    }

    public static void SwigDirector_Lobby_Listener_onPoolBlockStateUpdated(Lobby.Listener listener) {
        listener.onPoolBlockStateUpdated();
    }

    public static void SwigDirector_Lobby_Listener_onProgressivePlusUpdated(Lobby.Listener listener) {
        listener.onProgressivePlusUpdated();
    }

    public static void SwigDirector_Lobby_Listener_onRingGamesLobbyAvailability(Lobby.Listener listener) {
        listener.onRingGamesLobbyAvailability();
    }

    public static void SwigDirector_Lobby_Listener_onTournamentTickets(Lobby.Listener listener, long j10, long j11) {
        listener.onTournamentTickets(j10, new VectorTournamentTicketInfo(j11, true));
    }

    public static void SwigDirector_Lobby_Listener_onTournamentTicketsError(Lobby.Listener listener, long j10) {
        listener.onTournamentTicketsError(new Error(j10, true));
    }

    public static void SwigDirector_Lobby_Listener_onWizardData(Lobby.Listener listener, long j10, long j11) {
        listener.onWizardData(j10, new VectorWizardItem(j11, true));
    }

    public static void SwigDirector_Lobby_Listener_onWizardError(Lobby.Listener listener, long j10) {
        listener.onWizardError(new Error(j10, true));
    }

    public static void SwigDirector_ProgressivePlusProvider_onContinuePlay(ProgressivePlusProvider progressivePlusProvider, long j10) {
        progressivePlusProvider.onContinuePlay(j10);
    }

    public static void SwigDirector_ProgressivePlusProvider_onContinuePlayError(ProgressivePlusProvider progressivePlusProvider, long j10) {
        progressivePlusProvider.onContinuePlayError(new Error(j10, true));
    }

    public static void SwigDirector_ProgressivePlusProvider_onEntriesError(ProgressivePlusProvider progressivePlusProvider, long j10) {
        progressivePlusProvider.onEntriesError(new Error(j10, true));
    }

    public static void SwigDirector_ProgressivePlusProvider_onEntriesUpdated(ProgressivePlusProvider progressivePlusProvider, long j10) {
        progressivePlusProvider.onEntriesUpdated(j10);
    }

    public static void SwigDirector_ProgressivePlusProvider_onFeaturedUpdated(ProgressivePlusProvider progressivePlusProvider) {
        progressivePlusProvider.onFeaturedUpdated();
    }

    public static void SwigDirector_ProgressivePlusProvider_onInfoUpdated(ProgressivePlusProvider progressivePlusProvider) {
        progressivePlusProvider.onInfoUpdated();
    }

    public static void SwigDirector_ProgressivePlusProvider_onPausePlay(ProgressivePlusProvider progressivePlusProvider, long j10) {
        progressivePlusProvider.onPausePlay(j10);
    }

    public static void SwigDirector_ProgressivePlusProvider_onPausePlayError(ProgressivePlusProvider progressivePlusProvider, long j10) {
        progressivePlusProvider.onPausePlayError(new Error(j10, true));
    }

    public static void SwigDirector_ProgressivePlusProvider_onUnregisterError(ProgressivePlusProvider progressivePlusProvider, long j10) {
        progressivePlusProvider.onUnregisterError(new Error(j10, true));
    }

    public static void SwigDirector_ProgressivePlusProvider_onUnregistered(ProgressivePlusProvider progressivePlusProvider, long j10) {
        progressivePlusProvider.onUnregistered(j10);
    }

    public static void SwigDirector_Settings_Listener_onAnimationUpdated(Settings.Listener listener) {
        listener.onAnimationUpdated();
    }

    public static void SwigDirector_Settings_Listener_onAutoRebuyCashGamesUpdated(Settings.Listener listener) {
        listener.onAutoRebuyCashGamesUpdated();
    }

    public static void SwigDirector_Settings_Listener_onAutoRebuyInTournUpdated(Settings.Listener listener) {
        listener.onAutoRebuyInTournUpdated();
    }

    public static void SwigDirector_Settings_Listener_onBettingButtonUpdated(Settings.Listener listener, int i10) {
        listener.onBettingButtonUpdated(PKRBettingButtonPosition.swigToEnum(i10));
    }

    public static void SwigDirector_Settings_Listener_onBooleanUpdated(Settings.Listener listener, int i10) {
        listener.onBooleanUpdated(PKRBooleanPropertyType.swigToEnum(i10));
    }

    public static void SwigDirector_Settings_Listener_onGraphicsQualityUpdated(Settings.Listener listener) {
        listener.onGraphicsQualityUpdated();
    }

    public static void SwigDirector_Settings_Listener_onInt64Updated(Settings.Listener listener, int i10) {
        listener.onInt64Updated(PKRInt64PropertyType.swigToEnum(i10));
    }

    public static void SwigDirector_Settings_Listener_onRunItTwiceUpdated(Settings.Listener listener) {
        listener.onRunItTwiceUpdated();
    }

    public static void SwigDirector_Settings_Listener_onSetMultiCurrencyConvertOptions(Settings.Listener listener, long j10) {
        listener.onSetMultiCurrencyConvertOptions(j10);
    }

    public static void SwigDirector_Settings_Listener_onSetMultiCurrencyConvertOptionsError(Settings.Listener listener, long j10) {
        listener.onSetMultiCurrencyConvertOptionsError(new Error(j10, true));
    }

    public static void SwigDirector_Settings_Listener_onSettingValueReported(Settings.Listener listener, String str, String str2, String str3, long j10) {
        listener.onSettingValueReported(str, str2, str3, j10);
    }

    public static void SwigDirector_Settings_Listener_onTimeBankTriggerOptionUpdated(Settings.Listener listener) {
        listener.onTimeBankTriggerOptionUpdated();
    }

    public static void SwigDirector_Settings_Listener_onVisibilityUpdated(Settings.Listener listener, int i10) {
        listener.onVisibilityUpdated(PKRFeatureVisibilityType.swigToEnum(i10));
    }

    public static void SwigDirector_TournamentProvider_onBuyInInfoError(TournamentProvider tournamentProvider, long j10) {
        tournamentProvider.onBuyInInfoError(new Error(j10, true));
    }

    public static void SwigDirector_TournamentProvider_onBuyInInfoUpdated(TournamentProvider tournamentProvider, long j10, long j11) {
        tournamentProvider.onBuyInInfoUpdated(j10, new TournamentProvider.BuyInInfo(j11, true));
    }

    public static void SwigDirector_TournamentProvider_onCurrentPlayerUpdated(TournamentProvider tournamentProvider) {
        tournamentProvider.onCurrentPlayerUpdated();
    }

    public static void SwigDirector_TournamentProvider_onEntriesError(TournamentProvider tournamentProvider, long j10) {
        tournamentProvider.onEntriesError(new Error(j10, true));
    }

    public static void SwigDirector_TournamentProvider_onEntriesUpdated(TournamentProvider tournamentProvider, long j10) {
        tournamentProvider.onEntriesUpdated(j10);
    }

    public static void SwigDirector_TournamentProvider_onInfoUpdated(TournamentProvider tournamentProvider) {
        tournamentProvider.onInfoUpdated();
    }

    public static void SwigDirector_TournamentProvider_onObserveTableError(TournamentProvider tournamentProvider, long j10) {
        tournamentProvider.onObserveTableError(new Error(j10, true));
    }

    public static void SwigDirector_TournamentProvider_onPlayerInfoError(TournamentProvider tournamentProvider, long j10) {
        tournamentProvider.onPlayerInfoError(new Error(j10, true));
    }

    public static void SwigDirector_TournamentProvider_onPlayerInfoUpdated__SWIG_0(TournamentProvider tournamentProvider, long j10) {
        tournamentProvider.onPlayerInfoUpdated(j10);
    }

    public static void SwigDirector_TournamentProvider_onPlayerInfoUpdated__SWIG_1(TournamentProvider tournamentProvider, long j10, long j11) {
        tournamentProvider.onPlayerInfoUpdated(j10, new TournamentProvider.PlayerInfo(j11, true));
    }

    public static void SwigDirector_TournamentProvider_onPlayerListUpdated(TournamentProvider tournamentProvider) {
        tournamentProvider.onPlayerListUpdated();
    }

    public static void SwigDirector_TournamentProvider_onRegistedIn(TournamentProvider tournamentProvider, long j10, String str) {
        tournamentProvider.onRegistedIn(j10, str);
    }

    public static void SwigDirector_TournamentProvider_onRegisterInError(TournamentProvider tournamentProvider, long j10) {
        tournamentProvider.onRegisterInError(new Error(j10, true));
    }

    public static void SwigDirector_TournamentProvider_onSitAtTable(TournamentProvider tournamentProvider, long j10) {
        tournamentProvider.onSitAtTable(j10);
    }

    public static void SwigDirector_TournamentProvider_onSitAtTableError(TournamentProvider tournamentProvider, long j10) {
        tournamentProvider.onSitAtTableError(new Error(j10, true));
    }

    public static void SwigDirector_TournamentProvider_onStructureInfoUpdated(TournamentProvider tournamentProvider, long j10) {
        tournamentProvider.onStructureInfoUpdated(j10);
    }

    public static void SwigDirector_TournamentProvider_onTableListUpdated(TournamentProvider tournamentProvider) {
        tournamentProvider.onTableListUpdated();
    }

    public static void SwigDirector_TournamentProvider_onTablePlayerListUpdated(TournamentProvider tournamentProvider) {
        tournamentProvider.onTablePlayerListUpdated();
    }

    public static void SwigDirector_TournamentProvider_onUnregisterError(TournamentProvider tournamentProvider, long j10) {
        tournamentProvider.onUnregisterError(new Error(j10, true));
    }

    public static void SwigDirector_TournamentProvider_onUnregistered(TournamentProvider tournamentProvider, long j10) {
        tournamentProvider.onUnregistered(j10);
    }

    public static void SwigDirector_WebWidgetProvider_executeJS(WebWidgetProvider webWidgetProvider, String str) {
        webWidgetProvider.executeJS(str);
    }

    public static void SwigDirector_WebWidgetProvider_loadURL(WebWidgetProvider webWidgetProvider, String str) {
        webWidgetProvider.loadURL(str);
    }

    public static final native int TileElement_type_get(long j10, TileElement tileElement);

    public static final native void TileElement_type_set(long j10, TileElement tileElement, int i10);

    public static final native String TileElement_value_get(long j10, TileElement tileElement);

    public static final native void TileElement_value_set(long j10, TileElement tileElement, String str);

    public static final native String TileItem_background_get(long j10, TileItem tileItem);

    public static final native void TileItem_background_set(long j10, TileItem tileItem, String str);

    public static final native long TileItem_bottomLeftItems_get(long j10, TileItem tileItem);

    public static final native void TileItem_bottomLeftItems_set(long j10, TileItem tileItem, long j11, VectorTileElement vectorTileElement);

    public static final native long TileItem_bottomRightItems_get(long j10, TileItem tileItem);

    public static final native void TileItem_bottomRightItems_set(long j10, TileItem tileItem, long j11, VectorTileElement vectorTileElement);

    public static final native String TileItem_image_get(long j10, TileItem tileItem);

    public static final native void TileItem_image_set(long j10, TileItem tileItem, String str);

    public static final native long TileItem_items_get(long j10, TileItem tileItem);

    public static final native void TileItem_items_set(long j10, TileItem tileItem, long j11, VectorVectorTileElement vectorVectorTileElement);

    public static final native String TileItem_title_get(long j10, TileItem tileItem);

    public static final native void TileItem_title_set(long j10, TileItem tileItem, String str);

    public static final native long TileItem_topLeftItems_get(long j10, TileItem tileItem);

    public static final native void TileItem_topLeftItems_set(long j10, TileItem tileItem, long j11, VectorTileElement vectorTileElement);

    public static final native long TileItem_topRightItems_get(long j10, TileItem tileItem);

    public static final native void TileItem_topRightItems_set(long j10, TileItem tileItem, long j11, VectorTileElement vectorTileElement);

    public static final native int TileItem_type_get(long j10, TileItem tileItem);

    public static final native void TileItem_type_set(long j10, TileItem tileItem, int i10);

    public static final native long TileItem_updateInterval_get(long j10, TileItem tileItem);

    public static final native void TileItem_updateInterval_set(long j10, TileItem tileItem, long j11);

    public static final native long TournAward_amount_get(long j10, TournAward tournAward);

    public static final native void TournAward_amount_set(long j10, TournAward tournAward, long j11);

    public static final native String TournAward_customPrize_get(long j10, TournAward tournAward);

    public static final native void TournAward_customPrize_set(long j10, TournAward tournAward, String str);

    public static final native boolean TournAward_isEqual(long j10, TournAward tournAward, long j11, TournAward tournAward2);

    public static final native boolean TournAward_targetTournEntry_get(long j10, TournAward tournAward);

    public static final native void TournAward_targetTournEntry_set(long j10, TournAward tournAward, boolean z10);

    public static final native String TournAward_ticketName_get(long j10, TournAward tournAward);

    public static final native void TournAward_ticketName_set(long j10, TournAward tournAward, String str);

    public static final native long TournamentProvider_BubbleRule_threshold_get(long j10, TournamentProvider.BubbleRule bubbleRule);

    public static final native void TournamentProvider_BubbleRule_threshold_set(long j10, TournamentProvider.BubbleRule bubbleRule, long j11);

    public static final native long TournamentProvider_BubbleRule_timings_get(long j10, TournamentProvider.BubbleRule bubbleRule);

    public static final native void TournamentProvider_BubbleRule_timings_set(long j10, TournamentProvider.BubbleRule bubbleRule, long j11, VectorUInt32 vectorUInt32);

    public static final native int TournamentProvider_BubbleRule_type_get(long j10, TournamentProvider.BubbleRule bubbleRule);

    public static final native void TournamentProvider_BubbleRule_type_set(long j10, TournamentProvider.BubbleRule bubbleRule, int i10);

    public static final native long TournamentProvider_BuyInInfo_availChips_get(long j10, TournamentProvider.BuyInInfo buyInInfo);

    public static final native void TournamentProvider_BuyInInfo_availChips_set(long j10, TournamentProvider.BuyInInfo buyInInfo, long j11);

    public static final native long TournamentProvider_BuyInInfo_balances_get(long j10, TournamentProvider.BuyInInfo buyInInfo);

    public static final native void TournamentProvider_BuyInInfo_balances_set(long j10, TournamentProvider.BuyInInfo buyInInfo, long j11, VectorCurrencyBalance vectorCurrencyBalance);

    public static final native int TournamentProvider_BuyInInfo_buyInMoneyInfo_get(long j10, TournamentProvider.BuyInInfo buyInInfo);

    public static final native void TournamentProvider_BuyInInfo_buyInMoneyInfo_set(long j10, TournamentProvider.BuyInInfo buyInInfo, int i10);

    public static final native boolean TournamentProvider_BuyInInfo_hasTicket_get(long j10, TournamentProvider.BuyInInfo buyInInfo);

    public static final native void TournamentProvider_BuyInInfo_hasTicket_set(long j10, TournamentProvider.BuyInInfo buyInInfo, boolean z10);

    public static final native boolean TournamentProvider_BuyInInfo_limitImposed_get(long j10, TournamentProvider.BuyInInfo buyInInfo);

    public static final native void TournamentProvider_BuyInInfo_limitImposed_set(long j10, TournamentProvider.BuyInInfo buyInInfo, boolean z10);

    public static final native boolean TournamentProvider_BuyInInfo_needTicket_get(long j10, TournamentProvider.BuyInInfo buyInInfo);

    public static final native void TournamentProvider_BuyInInfo_needTicket_set(long j10, TournamentProvider.BuyInInfo buyInInfo, boolean z10);

    public static final native String TournamentProvider_BuyInInfo_preRegMessage_get(long j10, TournamentProvider.BuyInInfo buyInInfo);

    public static final native void TournamentProvider_BuyInInfo_preRegMessage_set(long j10, TournamentProvider.BuyInInfo buyInInfo, String str);

    public static final native int TournamentProvider_BuyInInfo_spendAmount_get(long j10, TournamentProvider.BuyInInfo buyInInfo);

    public static final native void TournamentProvider_BuyInInfo_spendAmount_set(long j10, TournamentProvider.BuyInInfo buyInInfo, int i10);

    public static final native int TournamentProvider_BuyInInfo_spendLimit_get(long j10, TournamentProvider.BuyInInfo buyInInfo);

    public static final native void TournamentProvider_BuyInInfo_spendLimit_set(long j10, TournamentProvider.BuyInInfo buyInInfo, int i10);

    public static final native int TournamentProvider_BuyInInfo_tMoneyBalance_get(long j10, TournamentProvider.BuyInInfo buyInInfo);

    public static final native void TournamentProvider_BuyInInfo_tMoneyBalance_set(long j10, TournamentProvider.BuyInInfo buyInInfo, int i10);

    public static final native BigInteger TournamentProvider_Entry_entryId_get(long j10, TournamentProvider.Entry entry);

    public static final native void TournamentProvider_Entry_entryId_set(long j10, TournamentProvider.Entry entry, BigInteger bigInteger);

    public static final native long TournamentProvider_Info_anteNext_get(long j10, TournamentProvider.Info info);

    public static final native void TournamentProvider_Info_anteNext_set(long j10, TournamentProvider.Info info, long j11);

    public static final native long TournamentProvider_Info_ante_get(long j10, TournamentProvider.Info info);

    public static final native void TournamentProvider_Info_ante_set(long j10, TournamentProvider.Info info, long j11);

    public static final native boolean TournamentProvider_Info_areAwardsFinal_get(long j10, TournamentProvider.Info info);

    public static final native void TournamentProvider_Info_areAwardsFinal_set(long j10, TournamentProvider.Info info, boolean z10);

    public static final native long TournamentProvider_Info_avgStack_get(long j10, TournamentProvider.Info info);

    public static final native void TournamentProvider_Info_avgStack_set(long j10, TournamentProvider.Info info, long j11);

    public static final native int TournamentProvider_Info_awardScheme_get(long j10, TournamentProvider.Info info);

    public static final native void TournamentProvider_Info_awardScheme_set(long j10, TournamentProvider.Info info, int i10);

    public static final native long TournamentProvider_Info_awards_get(long j10, TournamentProvider.Info info);

    public static final native void TournamentProvider_Info_awards_set(long j10, TournamentProvider.Info info, long j11, VectorTournAward vectorTournAward);

    public static final native boolean TournamentProvider_Info_blitzMode_get(long j10, TournamentProvider.Info info);

    public static final native void TournamentProvider_Info_blitzMode_set(long j10, TournamentProvider.Info info, boolean z10);

    public static final native long TournamentProvider_Info_blitzNormalDealingThreshold_get(long j10, TournamentProvider.Info info);

    public static final native void TournamentProvider_Info_blitzNormalDealingThreshold_set(long j10, TournamentProvider.Info info, long j11);

    public static final native long TournamentProvider_Info_bountyPrizePool_get(long j10, TournamentProvider.Info info);

    public static final native void TournamentProvider_Info_bountyPrizePool_set(long j10, TournamentProvider.Info info, long j11);

    public static final native long TournamentProvider_Info_bounty_get(long j10, TournamentProvider.Info info);

    public static final native void TournamentProvider_Info_bounty_set(long j10, TournamentProvider.Info info, long j11);

    public static final native int TournamentProvider_Info_breakType_get(long j10, TournamentProvider.Info info);

    public static final native void TournamentProvider_Info_breakType_set(long j10, TournamentProvider.Info info, int i10);

    public static final native long TournamentProvider_Info_bringInNext_get(long j10, TournamentProvider.Info info);

    public static final native void TournamentProvider_Info_bringInNext_set(long j10, TournamentProvider.Info info, long j11);

    public static final native long TournamentProvider_Info_bringin_get(long j10, TournamentProvider.Info info);

    public static final native void TournamentProvider_Info_bringin_set(long j10, TournamentProvider.Info info, long j11);

    public static final native int TournamentProvider_Info_bubbleRuleIntervalType_get(long j10, TournamentProvider.Info info);

    public static final native void TournamentProvider_Info_bubbleRuleIntervalType_set(long j10, TournamentProvider.Info info, int i10);

    public static final native long TournamentProvider_Info_buyIn_get(long j10, TournamentProvider.Info info);

    public static final native void TournamentProvider_Info_buyIn_set(long j10, TournamentProvider.Info info, long j11);

    public static final native boolean TournamentProvider_Info_canRegister_get(long j10, TournamentProvider.Info info);

    public static final native void TournamentProvider_Info_canRegister_set(long j10, TournamentProvider.Info info, boolean z10);

    public static final native short TournamentProvider_Info_currBlindsLevel_get(long j10, TournamentProvider.Info info);

    public static final native void TournamentProvider_Info_currBlindsLevel_set(long j10, TournamentProvider.Info info, short s10);

    public static final native long TournamentProvider_Info_currPlayers_get(long j10, TournamentProvider.Info info);

    public static final native void TournamentProvider_Info_currPlayers_set(long j10, TournamentProvider.Info info, long j11);

    public static final native String TournamentProvider_Info_currency_get(long j10, TournamentProvider.Info info);

    public static final native void TournamentProvider_Info_currency_set(long j10, TournamentProvider.Info info, String str);

    public static final native long TournamentProvider_Info_currentBreakStop_get(long j10, TournamentProvider.Info info);

    public static final native void TournamentProvider_Info_currentBreakStop_set(long j10, TournamentProvider.Info info, long j11);

    public static final native String TournamentProvider_Info_customSpeedName_get(long j10, TournamentProvider.Info info);

    public static final native void TournamentProvider_Info_customSpeedName_set(long j10, TournamentProvider.Info info, String str);

    public static final native String TournamentProvider_Info_descrMessage_get(long j10, TournamentProvider.Info info);

    public static final native void TournamentProvider_Info_descrMessage_set(long j10, TournamentProvider.Info info, String str);

    public static final native long TournamentProvider_Info_entrants_get(long j10, TournamentProvider.Info info);

    public static final native void TournamentProvider_Info_entrants_set(long j10, TournamentProvider.Info info, long j11);

    public static final native long TournamentProvider_Info_finishedTime_get(long j10, TournamentProvider.Info info);

    public static final native void TournamentProvider_Info_finishedTime_set(long j10, TournamentProvider.Info info, long j11);

    public static final native long TournamentProvider_Info_flightAlreadyPaid_get(long j10, TournamentProvider.Info info);

    public static final native void TournamentProvider_Info_flightAlreadyPaid_set(long j10, TournamentProvider.Info info, long j11);

    public static final native long TournamentProvider_Info_fppBuyIn_get(long j10, TournamentProvider.Info info);

    public static final native void TournamentProvider_Info_fppBuyIn_set(long j10, TournamentProvider.Info info, long j11);

    public static final native String TournamentProvider_Info_gameTypeName_get(long j10, TournamentProvider.Info info);

    public static final native void TournamentProvider_Info_gameTypeName_set(long j10, TournamentProvider.Info info, String str);

    public static final native int TournamentProvider_Info_gameType_get(long j10, TournamentProvider.Info info);

    public static final native void TournamentProvider_Info_gameType_set(long j10, TournamentProvider.Info info, int i10);

    public static final native long TournamentProvider_Info_guaranteedPrizePool_get(long j10, TournamentProvider.Info info);

    public static final native void TournamentProvider_Info_guaranteedPrizePool_set(long j10, TournamentProvider.Info info, long j11);

    public static final native int TournamentProvider_Info_handType_get(long j10, TournamentProvider.Info info);

    public static final native void TournamentProvider_Info_handType_set(long j10, TournamentProvider.Info info, int i10);

    public static final native boolean TournamentProvider_Info_hasNextBlindsLevel_get(long j10, TournamentProvider.Info info);

    public static final native void TournamentProvider_Info_hasNextBlindsLevel_set(long j10, TournamentProvider.Info info, boolean z10);

    public static final native long TournamentProvider_Info_hiBet_get(long j10, TournamentProvider.Info info);

    public static final native void TournamentProvider_Info_hiBet_set(long j10, TournamentProvider.Info info, long j11);

    public static final native long TournamentProvider_Info_highBetNext_get(long j10, TournamentProvider.Info info);

    public static final native void TournamentProvider_Info_highBetNext_set(long j10, TournamentProvider.Info info, long j11);

    public static final native long TournamentProvider_Info_initChips_get(long j10, TournamentProvider.Info info);

    public static final native void TournamentProvider_Info_initChips_set(long j10, TournamentProvider.Info info, long j11);

    public static final native boolean TournamentProvider_Info_isButtonBlind_get(long j10, TournamentProvider.Info info);

    public static final native void TournamentProvider_Info_isButtonBlind_set(long j10, TournamentProvider.Info info, boolean z10);

    public static final native boolean TournamentProvider_Info_isHiLo_get(long j10, TournamentProvider.Info info);

    public static final native void TournamentProvider_Info_isHiLo_set(long j10, TournamentProvider.Info info, boolean z10);

    public static final native boolean TournamentProvider_Info_isLateRegistrationOpen_get(long j10, TournamentProvider.Info info);

    public static final native void TournamentProvider_Info_isLateRegistrationOpen_set(long j10, TournamentProvider.Info info, boolean z10);

    public static final native boolean TournamentProvider_Info_isPhaseFlightFinal_get(long j10, TournamentProvider.Info info);

    public static final native void TournamentProvider_Info_isPhaseFlightFinal_set(long j10, TournamentProvider.Info info, boolean z10);

    public static final native boolean TournamentProvider_Info_isPlayMoney_get(long j10, TournamentProvider.Info info);

    public static final native void TournamentProvider_Info_isPlayMoney_set(long j10, TournamentProvider.Info info, boolean z10);

    public static final native boolean TournamentProvider_Info_isPwdProtected_get(long j10, TournamentProvider.Info info);

    public static final native void TournamentProvider_Info_isPwdProtected_set(long j10, TournamentProvider.Info info, boolean z10);

    public static final native boolean TournamentProvider_Info_isReentryOpen_get(long j10, TournamentProvider.Info info);

    public static final native void TournamentProvider_Info_isReentryOpen_set(long j10, TournamentProvider.Info info, boolean z10);

    public static final native boolean TournamentProvider_Info_isRestricted_get(long j10, TournamentProvider.Info info);

    public static final native void TournamentProvider_Info_isRestricted_set(long j10, TournamentProvider.Info info, boolean z10);

    public static final native boolean TournamentProvider_Info_isUserRegistered_get(long j10, TournamentProvider.Info info);

    public static final native void TournamentProvider_Info_isUserRegistered_set(long j10, TournamentProvider.Info info, boolean z10);

    public static final native int TournamentProvider_Info_lateRegDelta_get(long j10, TournamentProvider.Info info);

    public static final native void TournamentProvider_Info_lateRegDelta_set(long j10, TournamentProvider.Info info, int i10);

    public static final native long TournamentProvider_Info_lateRegEnds_get(long j10, TournamentProvider.Info info);

    public static final native void TournamentProvider_Info_lateRegEnds_set(long j10, TournamentProvider.Info info, long j11);

    public static final native long TournamentProvider_Info_loBet_get(long j10, TournamentProvider.Info info);

    public static final native void TournamentProvider_Info_loBet_set(long j10, TournamentProvider.Info info, long j11);

    public static final native long TournamentProvider_Info_lowBetNext_get(long j10, TournamentProvider.Info info);

    public static final native void TournamentProvider_Info_lowBetNext_set(long j10, TournamentProvider.Info info, long j11);

    public static final native long TournamentProvider_Info_maxBounty_get(long j10, TournamentProvider.Info info);

    public static final native void TournamentProvider_Info_maxBounty_set(long j10, TournamentProvider.Info info, long j11);

    public static final native long TournamentProvider_Info_maxChips_get(long j10, TournamentProvider.Info info);

    public static final native void TournamentProvider_Info_maxChips_set(long j10, TournamentProvider.Info info, long j11);

    public static final native short TournamentProvider_Info_maxPerTable_get(long j10, TournamentProvider.Info info);

    public static final native void TournamentProvider_Info_maxPerTable_set(long j10, TournamentProvider.Info info, short s10);

    public static final native long TournamentProvider_Info_maxPlayers_get(long j10, TournamentProvider.Info info);

    public static final native void TournamentProvider_Info_maxPlayers_set(long j10, TournamentProvider.Info info, long j11);

    public static final native long TournamentProvider_Info_maxStack_get(long j10, TournamentProvider.Info info);

    public static final native void TournamentProvider_Info_maxStack_set(long j10, TournamentProvider.Info info, long j11);

    public static final native long TournamentProvider_Info_minPlayers_get(long j10, TournamentProvider.Info info);

    public static final native void TournamentProvider_Info_minPlayers_set(long j10, TournamentProvider.Info info, long j11);

    public static final native long TournamentProvider_Info_minStack_get(long j10, TournamentProvider.Info info);

    public static final native void TournamentProvider_Info_minStack_set(long j10, TournamentProvider.Info info, long j11);

    public static final native String TournamentProvider_Info_mobileName_get(long j10, TournamentProvider.Info info);

    public static final native void TournamentProvider_Info_mobileName_set(long j10, TournamentProvider.Info info, String str);

    public static final native long TournamentProvider_Info_multidayDayInfo_get(long j10, TournamentProvider.Info info);

    public static final native void TournamentProvider_Info_multidayDayInfo_set(long j10, TournamentProvider.Info info, long j11, VectorMultidayTourn vectorMultidayTourn);

    public static final native int TournamentProvider_Info_multidayIndex_get(long j10, TournamentProvider.Info info);

    public static final native void TournamentProvider_Info_multidayIndex_set(long j10, TournamentProvider.Info info, int i10);

    public static final native int TournamentProvider_Info_mysteryBountyParam_get(long j10, TournamentProvider.Info info);

    public static final native void TournamentProvider_Info_mysteryBountyParam_set(long j10, TournamentProvider.Info info, int i10);

    public static final native int TournamentProvider_Info_mysteryBountyType_get(long j10, TournamentProvider.Info info);

    public static final native void TournamentProvider_Info_mysteryBountyType_set(long j10, TournamentProvider.Info info, int i10);

    public static final native String TournamentProvider_Info_name_get(long j10, TournamentProvider.Info info);

    public static final native void TournamentProvider_Info_name_set(long j10, TournamentProvider.Info info, String str);

    public static final native long TournamentProvider_Info_nextBreak_get(long j10, TournamentProvider.Info info);

    public static final native void TournamentProvider_Info_nextBreak_set(long j10, TournamentProvider.Info info, long j11);

    public static final native long TournamentProvider_Info_nextLevelStart_get(long j10, TournamentProvider.Info info);

    public static final native void TournamentProvider_Info_nextLevelStart_set(long j10, TournamentProvider.Info info, long j11);

    public static final native int TournamentProvider_Info_numAddons_get(long j10, TournamentProvider.Info info);

    public static final native void TournamentProvider_Info_numAddons_set(long j10, TournamentProvider.Info info, int i10);

    public static final native int TournamentProvider_Info_numRebuys_get(long j10, TournamentProvider.Info info);

    public static final native void TournamentProvider_Info_numRebuys_set(long j10, TournamentProvider.Info info, int i10);

    public static final native int TournamentProvider_Info_potStructure_get(long j10, TournamentProvider.Info info);

    public static final native void TournamentProvider_Info_potStructure_set(long j10, TournamentProvider.Info info, int i10);

    public static final native long TournamentProvider_Info_prizePool_get(long j10, TournamentProvider.Info info);

    public static final native void TournamentProvider_Info_prizePool_set(long j10, TournamentProvider.Info info, long j11);

    public static final native int TournamentProvider_Info_prizeUnit_get(long j10, TournamentProvider.Info info);

    public static final native void TournamentProvider_Info_prizeUnit_set(long j10, TournamentProvider.Info info, int i10);

    public static final native short TournamentProvider_Info_progressiveKnockout_get(long j10, TournamentProvider.Info info);

    public static final native void TournamentProvider_Info_progressiveKnockout_set(long j10, TournamentProvider.Info info, short s10);

    public static final native long TournamentProvider_Info_rake_get(long j10, TournamentProvider.Info info);

    public static final native void TournamentProvider_Info_rake_set(long j10, TournamentProvider.Info info, long j11);

    public static final native int TournamentProvider_Info_reEntryAllowed_get(long j10, TournamentProvider.Info info);

    public static final native void TournamentProvider_Info_reEntryAllowed_set(long j10, TournamentProvider.Info info, int i10);

    public static final native int TournamentProvider_Info_reentryDelta_get(long j10, TournamentProvider.Info info);

    public static final native void TournamentProvider_Info_reentryDelta_set(long j10, TournamentProvider.Info info, int i10);

    public static final native long TournamentProvider_Info_reentryEnds_get(long j10, TournamentProvider.Info info);

    public static final native void TournamentProvider_Info_reentryEnds_set(long j10, TournamentProvider.Info info, long j11);

    public static final native long TournamentProvider_Info_regStarts_get(long j10, TournamentProvider.Info info);

    public static final native void TournamentProvider_Info_regStarts_set(long j10, TournamentProvider.Info info, long j11);

    public static final native int TournamentProvider_Info_satelliteCount_get(long j10, TournamentProvider.Info info);

    public static final native void TournamentProvider_Info_satelliteCount_set(long j10, TournamentProvider.Info info, int i10);

    public static final native BigInteger TournamentProvider_Info_satelliteTargetId_get(long j10, TournamentProvider.Info info);

    public static final native void TournamentProvider_Info_satelliteTargetId_set(long j10, TournamentProvider.Info info, BigInteger bigInteger);

    public static final native String TournamentProvider_Info_satelliteTargetName_get(long j10, TournamentProvider.Info info);

    public static final native void TournamentProvider_Info_satelliteTargetName_set(long j10, TournamentProvider.Info info, String str);

    public static final native long TournamentProvider_Info_smallBlindNext_get(long j10, TournamentProvider.Info info);

    public static final native void TournamentProvider_Info_smallBlindNext_set(long j10, TournamentProvider.Info info, long j11);

    public static final native long TournamentProvider_Info_smallBlind_get(long j10, TournamentProvider.Info info);

    public static final native void TournamentProvider_Info_smallBlind_set(long j10, TournamentProvider.Info info, long j11);

    public static final native int TournamentProvider_Info_speed_get(long j10, TournamentProvider.Info info);

    public static final native void TournamentProvider_Info_speed_set(long j10, TournamentProvider.Info info, int i10);

    public static final native int TournamentProvider_Info_startDelayMinutes_get(long j10, TournamentProvider.Info info);

    public static final native void TournamentProvider_Info_startDelayMinutes_set(long j10, TournamentProvider.Info info, int i10);

    public static final native long TournamentProvider_Info_startTime_get(long j10, TournamentProvider.Info info);

    public static final native void TournamentProvider_Info_startTime_set(long j10, TournamentProvider.Info info, long j11);

    public static final native long TournamentProvider_Info_targetTournEntryNum_get(long j10, TournamentProvider.Info info);

    public static final native void TournamentProvider_Info_targetTournEntryNum_set(long j10, TournamentProvider.Info info, long j11);

    public static final native long TournamentProvider_Info_ticketNames_get(long j10, TournamentProvider.Info info);

    public static final native void TournamentProvider_Info_ticketNames_set(long j10, TournamentProvider.Info info, long j11, VectorString vectorString);

    public static final native long TournamentProvider_Info_timeBank_get(long j10, TournamentProvider.Info info);

    public static final native void TournamentProvider_Info_timeBank_set(long j10, TournamentProvider.Info info, long j11);

    public static final native int TournamentProvider_Info_timedTournLevelsOrMinutes_get(long j10, TournamentProvider.Info info);

    public static final native void TournamentProvider_Info_timedTournLevelsOrMinutes_set(long j10, TournamentProvider.Info info, int i10);

    public static final native int TournamentProvider_Info_timedTournPayoutStructure_get(long j10, TournamentProvider.Info info);

    public static final native void TournamentProvider_Info_timedTournPayoutStructure_set(long j10, TournamentProvider.Info info, int i10);

    public static final native short TournamentProvider_Info_timedTournPlayersPercent_get(long j10, TournamentProvider.Info info);

    public static final native void TournamentProvider_Info_timedTournPlayersPercent_set(long j10, TournamentProvider.Info info, short s10);

    public static final native long TournamentProvider_Info_timedTournPlayersThreshold_get(long j10, TournamentProvider.Info info);

    public static final native void TournamentProvider_Info_timedTournPlayersThreshold_set(long j10, TournamentProvider.Info info, long j11);

    public static final native int TournamentProvider_Info_timedTournType_get(long j10, TournamentProvider.Info info);

    public static final native void TournamentProvider_Info_timedTournType_set(long j10, TournamentProvider.Info info, int i10);

    public static final native long TournamentProvider_Info_totalAddons_get(long j10, TournamentProvider.Info info);

    public static final native void TournamentProvider_Info_totalAddons_set(long j10, TournamentProvider.Info info, long j11);

    public static final native long TournamentProvider_Info_totalDays_get(long j10, TournamentProvider.Info info);

    public static final native void TournamentProvider_Info_totalDays_set(long j10, TournamentProvider.Info info, long j11);

    public static final native long TournamentProvider_Info_totalRebuys_get(long j10, TournamentProvider.Info info);

    public static final native void TournamentProvider_Info_totalRebuys_set(long j10, TournamentProvider.Info info, long j11);

    public static final native long TournamentProvider_Info_totalReentries_get(long j10, TournamentProvider.Info info);

    public static final native void TournamentProvider_Info_totalReentries_set(long j10, TournamentProvider.Info info, long j11);

    public static final native int TournamentProvider_Info_tournGroup_get(long j10, TournamentProvider.Info info);

    public static final native void TournamentProvider_Info_tournGroup_set(long j10, TournamentProvider.Info info, int i10);

    public static final native int TournamentProvider_Info_tournStatus_get(long j10, TournamentProvider.Info info);

    public static final native void TournamentProvider_Info_tournStatus_set(long j10, TournamentProvider.Info info, int i10);

    public static final native long TournamentProvider_Info_tournVariantFlags_get(long j10, TournamentProvider.Info info);

    public static final native void TournamentProvider_Info_tournVariantFlags_set(long j10, TournamentProvider.Info info, long j11);

    public static final native BigInteger TournamentProvider_Info_tournamentId_get(long j10, TournamentProvider.Info info);

    public static final native void TournamentProvider_Info_tournamentId_set(long j10, TournamentProvider.Info info, BigInteger bigInteger);

    public static final native boolean TournamentProvider_Info_userCanSitAtTable_get(long j10, TournamentProvider.Info info);

    public static final native void TournamentProvider_Info_userCanSitAtTable_set(long j10, TournamentProvider.Info info, boolean z10);

    public static final native boolean TournamentProvider_Info_userCanUnregister_get(long j10, TournamentProvider.Info info);

    public static final native void TournamentProvider_Info_userCanUnregister_set(long j10, TournamentProvider.Info info, boolean z10);

    public static final native long TournamentProvider_Level_addTimeBank_get(long j10, TournamentProvider.Level level);

    public static final native void TournamentProvider_Level_addTimeBank_set(long j10, TournamentProvider.Level level, long j11);

    public static final native long TournamentProvider_Level_ante_get(long j10, TournamentProvider.Level level);

    public static final native void TournamentProvider_Level_ante_set(long j10, TournamentProvider.Level level, long j11);

    public static final native long TournamentProvider_Level_bringIn_get(long j10, TournamentProvider.Level level);

    public static final native void TournamentProvider_Level_bringIn_set(long j10, TournamentProvider.Level level, long j11);

    public static final native int TournamentProvider_Level_handType_get(long j10, TournamentProvider.Level level);

    public static final native void TournamentProvider_Level_handType_set(long j10, TournamentProvider.Level level, int i10);

    public static final native long TournamentProvider_Level_highBet_get(long j10, TournamentProvider.Level level);

    public static final native void TournamentProvider_Level_highBet_set(long j10, TournamentProvider.Level level, long j11);

    public static final native boolean TournamentProvider_Level_isAllIn_get(long j10, TournamentProvider.Level level);

    public static final native void TournamentProvider_Level_isAllIn_set(long j10, TournamentProvider.Level level, boolean z10);

    public static final native boolean TournamentProvider_Level_isHiLo_get(long j10, TournamentProvider.Level level);

    public static final native void TournamentProvider_Level_isHiLo_set(long j10, TournamentProvider.Level level, boolean z10);

    public static final native boolean TournamentProvider_Level_isMultiGame_get(long j10, TournamentProvider.Level level);

    public static final native void TournamentProvider_Level_isMultiGame_set(long j10, TournamentProvider.Level level, boolean z10);

    public static final native long TournamentProvider_Level_lowBet_get(long j10, TournamentProvider.Level level);

    public static final native void TournamentProvider_Level_lowBet_set(long j10, TournamentProvider.Level level, long j11);

    public static final native int TournamentProvider_Level_potStructure_get(long j10, TournamentProvider.Level level);

    public static final native void TournamentProvider_Level_potStructure_set(long j10, TournamentProvider.Level level, int i10);

    public static final native long TournamentProvider_Level_smallBlind_get(long j10, TournamentProvider.Level level);

    public static final native void TournamentProvider_Level_smallBlind_set(long j10, TournamentProvider.Level level, long j11);

    public static final native long TournamentProvider_Level_time_get(long j10, TournamentProvider.Level level);

    public static final native void TournamentProvider_Level_time_set(long j10, TournamentProvider.Level level, long j11);

    public static final native long TournamentProvider_MultidayTourn_dayOneStopValue_get(long j10, TournamentProvider.MultidayTourn multidayTourn);

    public static final native void TournamentProvider_MultidayTourn_dayOneStopValue_set(long j10, TournamentProvider.MultidayTourn multidayTourn, long j11);

    public static final native long TournamentProvider_MultidayTourn_dayTwoStart_get(long j10, TournamentProvider.MultidayTourn multidayTourn);

    public static final native void TournamentProvider_MultidayTourn_dayTwoStart_set(long j10, TournamentProvider.MultidayTourn multidayTourn, long j11);

    public static final native int TournamentProvider_MultidayTourn_props_get(long j10, TournamentProvider.MultidayTourn multidayTourn);

    public static final native void TournamentProvider_MultidayTourn_props_set(long j10, TournamentProvider.MultidayTourn multidayTourn, int i10);

    public static final native long TournamentProvider_PlayerInfo_bountyCollected_get(long j10, TournamentProvider.PlayerInfo playerInfo);

    public static final native void TournamentProvider_PlayerInfo_bountyCollected_set(long j10, TournamentProvider.PlayerInfo playerInfo, long j11);

    public static final native long TournamentProvider_PlayerInfo_bountyOnHead_get(long j10, TournamentProvider.PlayerInfo playerInfo);

    public static final native void TournamentProvider_PlayerInfo_bountyOnHead_set(long j10, TournamentProvider.PlayerInfo playerInfo, long j11);

    public static final native long TournamentProvider_PlayerInfo_chips_get(long j10, TournamentProvider.PlayerInfo playerInfo);

    public static final native void TournamentProvider_PlayerInfo_chips_set(long j10, TournamentProvider.PlayerInfo playerInfo, long j11);

    public static final native long TournamentProvider_PlayerInfo_place_get(long j10, TournamentProvider.PlayerInfo playerInfo);

    public static final native void TournamentProvider_PlayerInfo_place_set(long j10, TournamentProvider.PlayerInfo playerInfo, long j11);

    public static final native String TournamentProvider_Player_bounty_get(long j10, TournamentProvider.Player player);

    public static final native void TournamentProvider_Player_bounty_set(long j10, TournamentProvider.Player player, String str);

    public static final native String TournamentProvider_Player_chipsOrPrize_get(long j10, TournamentProvider.Player player);

    public static final native void TournamentProvider_Player_chipsOrPrize_set(long j10, TournamentProvider.Player player, String str);

    public static final native String TournamentProvider_Player_countryCode_get(long j10, TournamentProvider.Player player);

    public static final native void TournamentProvider_Player_countryCode_set(long j10, TournamentProvider.Player player, String str);

    public static final native long TournamentProvider_Player_knockouts_get(long j10, TournamentProvider.Player player);

    public static final native void TournamentProvider_Player_knockouts_set(long j10, TournamentProvider.Player player, long j11);

    public static final native String TournamentProvider_Player_name_get(long j10, TournamentProvider.Player player);

    public static final native void TournamentProvider_Player_name_set(long j10, TournamentProvider.Player player, String str);

    public static final native String TournamentProvider_Player_rank_get(long j10, TournamentProvider.Player player);

    public static final native void TournamentProvider_Player_rank_set(long j10, TournamentProvider.Player player, String str);

    public static final native long TournamentProvider_StructureInfo_addonChips_get(long j10, TournamentProvider.StructureInfo structureInfo);

    public static final native void TournamentProvider_StructureInfo_addonChips_set(long j10, TournamentProvider.StructureInfo structureInfo, long j11);

    public static final native long TournamentProvider_StructureInfo_addonFppPrice_get(long j10, TournamentProvider.StructureInfo structureInfo);

    public static final native void TournamentProvider_StructureInfo_addonFppPrice_set(long j10, TournamentProvider.StructureInfo structureInfo, long j11);

    public static final native long TournamentProvider_StructureInfo_addonMaxChips_get(long j10, TournamentProvider.StructureInfo structureInfo);

    public static final native void TournamentProvider_StructureInfo_addonMaxChips_set(long j10, TournamentProvider.StructureInfo structureInfo, long j11);

    public static final native long TournamentProvider_StructureInfo_addonPrice_get(long j10, TournamentProvider.StructureInfo structureInfo);

    public static final native void TournamentProvider_StructureInfo_addonPrice_set(long j10, TournamentProvider.StructureInfo structureInfo, long j11);

    public static final native long TournamentProvider_StructureInfo_addonRake_get(long j10, TournamentProvider.StructureInfo structureInfo);

    public static final native void TournamentProvider_StructureInfo_addonRake_set(long j10, TournamentProvider.StructureInfo structureInfo, long j11);

    public static final native long TournamentProvider_StructureInfo_bubbleRules_get(long j10, TournamentProvider.StructureInfo structureInfo);

    public static final native void TournamentProvider_StructureInfo_bubbleRules_set(long j10, TournamentProvider.StructureInfo structureInfo, long j11, VectorTournamentProviderBubbleRule vectorTournamentProviderBubbleRule);

    public static final native int TournamentProvider_StructureInfo_currentBubbleRuleIdx_get(long j10, TournamentProvider.StructureInfo structureInfo);

    public static final native void TournamentProvider_StructureInfo_currentBubbleRuleIdx_set(long j10, TournamentProvider.StructureInfo structureInfo, int i10);

    public static final native long TournamentProvider_StructureInfo_levels_get(long j10, TournamentProvider.StructureInfo structureInfo);

    public static final native void TournamentProvider_StructureInfo_levels_set(long j10, TournamentProvider.StructureInfo structureInfo, long j11, VectorTournamentProviderLevel vectorTournamentProviderLevel);

    public static final native long TournamentProvider_StructureInfo_rebuyChips_get(long j10, TournamentProvider.StructureInfo structureInfo);

    public static final native void TournamentProvider_StructureInfo_rebuyChips_set(long j10, TournamentProvider.StructureInfo structureInfo, long j11);

    public static final native long TournamentProvider_StructureInfo_rebuyEnd_get(long j10, TournamentProvider.StructureInfo structureInfo);

    public static final native void TournamentProvider_StructureInfo_rebuyEnd_set(long j10, TournamentProvider.StructureInfo structureInfo, long j11);

    public static final native long TournamentProvider_StructureInfo_rebuyFppPrice_get(long j10, TournamentProvider.StructureInfo structureInfo);

    public static final native void TournamentProvider_StructureInfo_rebuyFppPrice_set(long j10, TournamentProvider.StructureInfo structureInfo, long j11);

    public static final native long TournamentProvider_StructureInfo_rebuyMaxChips_get(long j10, TournamentProvider.StructureInfo structureInfo);

    public static final native void TournamentProvider_StructureInfo_rebuyMaxChips_set(long j10, TournamentProvider.StructureInfo structureInfo, long j11);

    public static final native long TournamentProvider_StructureInfo_rebuyPrice_get(long j10, TournamentProvider.StructureInfo structureInfo);

    public static final native void TournamentProvider_StructureInfo_rebuyPrice_set(long j10, TournamentProvider.StructureInfo structureInfo, long j11);

    public static final native long TournamentProvider_StructureInfo_rebuyRake_get(long j10, TournamentProvider.StructureInfo structureInfo);

    public static final native void TournamentProvider_StructureInfo_rebuyRake_set(long j10, TournamentProvider.StructureInfo structureInfo, long j11);

    public static final native long TournamentProvider_TablePlayer_chips_get(long j10, TournamentProvider.TablePlayer tablePlayer);

    public static final native void TournamentProvider_TablePlayer_chips_set(long j10, TournamentProvider.TablePlayer tablePlayer, long j11);

    public static final native String TournamentProvider_TablePlayer_nickName_get(long j10, TournamentProvider.TablePlayer tablePlayer);

    public static final native void TournamentProvider_TablePlayer_nickName_set(long j10, TournamentProvider.TablePlayer tablePlayer, String str);

    public static final native short TournamentProvider_TablePlayer_position_get(long j10, TournamentProvider.TablePlayer tablePlayer);

    public static final native void TournamentProvider_TablePlayer_position_set(long j10, TournamentProvider.TablePlayer tablePlayer, short s10);

    public static final native long TournamentProvider_Table_maxStack_get(long j10, TournamentProvider.Table table);

    public static final native void TournamentProvider_Table_maxStack_set(long j10, TournamentProvider.Table table, long j11);

    public static final native long TournamentProvider_Table_minStack_get(long j10, TournamentProvider.Table table);

    public static final native void TournamentProvider_Table_minStack_set(long j10, TournamentProvider.Table table, long j11);

    public static final native String TournamentProvider_Table_name_get(long j10, TournamentProvider.Table table);

    public static final native void TournamentProvider_Table_name_set(long j10, TournamentProvider.Table table, String str);

    public static final native long TournamentProvider_Table_players_get(long j10, TournamentProvider.Table table);

    public static final native void TournamentProvider_Table_players_set(long j10, TournamentProvider.Table table, long j11);

    public static final native void TournamentProvider_change_ownership(TournamentProvider tournamentProvider, long j10, boolean z10);

    public static final native void TournamentProvider_director_connect(TournamentProvider tournamentProvider, long j10, boolean z10, boolean z11);

    public static final native int TournamentProvider_getCurrentPlayerIndex(long j10, TournamentProvider tournamentProvider);

    public static final native long TournamentProvider_getEntries(long j10, TournamentProvider tournamentProvider);

    public static final native long TournamentProvider_getInfo(long j10, TournamentProvider tournamentProvider);

    public static final native long TournamentProvider_getPlayer(long j10, TournamentProvider tournamentProvider, long j11);

    public static final native long TournamentProvider_getPlayerInfo(long j10, TournamentProvider tournamentProvider);

    public static final native long TournamentProvider_getPlayerListSize(long j10, TournamentProvider tournamentProvider);

    public static final native long TournamentProvider_getStructureInfo(long j10, TournamentProvider tournamentProvider);

    public static final native long TournamentProvider_getTable(long j10, TournamentProvider tournamentProvider, long j11);

    public static final native long TournamentProvider_getTableListSize(long j10, TournamentProvider tournamentProvider);

    public static final native long TournamentProvider_getTablePlayer(long j10, TournamentProvider tournamentProvider, long j11);

    public static final native long TournamentProvider_getTablePlayerListSize(long j10, TournamentProvider tournamentProvider);

    public static final native boolean TournamentProvider_isEntriesReady(long j10, TournamentProvider tournamentProvider);

    public static final native boolean TournamentProvider_isInfoReady(long j10, TournamentProvider tournamentProvider);

    public static final native boolean TournamentProvider_isPlayerInfoReady(long j10, TournamentProvider tournamentProvider);

    public static final native boolean TournamentProvider_isPlayerListReady(long j10, TournamentProvider tournamentProvider);

    public static final native boolean TournamentProvider_isStructureInfoReady(long j10, TournamentProvider tournamentProvider);

    public static final native boolean TournamentProvider_isTableListReady(long j10, TournamentProvider tournamentProvider);

    public static final native boolean TournamentProvider_isTablePlayerListReady(long j10, TournamentProvider tournamentProvider);

    public static final native long TournamentProvider_observeTable(long j10, TournamentProvider tournamentProvider, long j11);

    public static final native void TournamentProvider_onBuyInInfoError(long j10, TournamentProvider tournamentProvider, long j11, Error error);

    public static final native void TournamentProvider_onBuyInInfoErrorSwigExplicitTournamentProvider(long j10, TournamentProvider tournamentProvider, long j11, Error error);

    public static final native void TournamentProvider_onBuyInInfoUpdated(long j10, TournamentProvider tournamentProvider, long j11, long j12, TournamentProvider.BuyInInfo buyInInfo);

    public static final native void TournamentProvider_onBuyInInfoUpdatedSwigExplicitTournamentProvider(long j10, TournamentProvider tournamentProvider, long j11, long j12, TournamentProvider.BuyInInfo buyInInfo);

    public static final native void TournamentProvider_onCurrentPlayerUpdated(long j10, TournamentProvider tournamentProvider);

    public static final native void TournamentProvider_onCurrentPlayerUpdatedSwigExplicitTournamentProvider(long j10, TournamentProvider tournamentProvider);

    public static final native void TournamentProvider_onEntriesError(long j10, TournamentProvider tournamentProvider, long j11, Error error);

    public static final native void TournamentProvider_onEntriesErrorSwigExplicitTournamentProvider(long j10, TournamentProvider tournamentProvider, long j11, Error error);

    public static final native void TournamentProvider_onEntriesUpdated(long j10, TournamentProvider tournamentProvider, long j11);

    public static final native void TournamentProvider_onEntriesUpdatedSwigExplicitTournamentProvider(long j10, TournamentProvider tournamentProvider, long j11);

    public static final native void TournamentProvider_onInfoUpdated(long j10, TournamentProvider tournamentProvider);

    public static final native void TournamentProvider_onInfoUpdatedSwigExplicitTournamentProvider(long j10, TournamentProvider tournamentProvider);

    public static final native void TournamentProvider_onObserveTableError(long j10, TournamentProvider tournamentProvider, long j11, Error error);

    public static final native void TournamentProvider_onObserveTableErrorSwigExplicitTournamentProvider(long j10, TournamentProvider tournamentProvider, long j11, Error error);

    public static final native void TournamentProvider_onPlayerInfoError(long j10, TournamentProvider tournamentProvider, long j11, Error error);

    public static final native void TournamentProvider_onPlayerInfoErrorSwigExplicitTournamentProvider(long j10, TournamentProvider tournamentProvider, long j11, Error error);

    public static final native void TournamentProvider_onPlayerInfoUpdatedSwigExplicitTournamentProvider__SWIG_0(long j10, TournamentProvider tournamentProvider, long j11);

    public static final native void TournamentProvider_onPlayerInfoUpdatedSwigExplicitTournamentProvider__SWIG_1(long j10, TournamentProvider tournamentProvider, long j11, long j12, TournamentProvider.PlayerInfo playerInfo);

    public static final native void TournamentProvider_onPlayerInfoUpdated__SWIG_0(long j10, TournamentProvider tournamentProvider, long j11);

    public static final native void TournamentProvider_onPlayerInfoUpdated__SWIG_1(long j10, TournamentProvider tournamentProvider, long j11, long j12, TournamentProvider.PlayerInfo playerInfo);

    public static final native void TournamentProvider_onPlayerListUpdated(long j10, TournamentProvider tournamentProvider);

    public static final native void TournamentProvider_onPlayerListUpdatedSwigExplicitTournamentProvider(long j10, TournamentProvider tournamentProvider);

    public static final native void TournamentProvider_onRegistedIn(long j10, TournamentProvider tournamentProvider, long j11, String str);

    public static final native void TournamentProvider_onRegistedInSwigExplicitTournamentProvider(long j10, TournamentProvider tournamentProvider, long j11, String str);

    public static final native void TournamentProvider_onRegisterInError(long j10, TournamentProvider tournamentProvider, long j11, Error error);

    public static final native void TournamentProvider_onRegisterInErrorSwigExplicitTournamentProvider(long j10, TournamentProvider tournamentProvider, long j11, Error error);

    public static final native void TournamentProvider_onSitAtTable(long j10, TournamentProvider tournamentProvider, long j11);

    public static final native void TournamentProvider_onSitAtTableError(long j10, TournamentProvider tournamentProvider, long j11, Error error);

    public static final native void TournamentProvider_onSitAtTableErrorSwigExplicitTournamentProvider(long j10, TournamentProvider tournamentProvider, long j11, Error error);

    public static final native void TournamentProvider_onSitAtTableSwigExplicitTournamentProvider(long j10, TournamentProvider tournamentProvider, long j11);

    public static final native void TournamentProvider_onStructureInfoUpdated(long j10, TournamentProvider tournamentProvider, long j11);

    public static final native void TournamentProvider_onStructureInfoUpdatedSwigExplicitTournamentProvider(long j10, TournamentProvider tournamentProvider, long j11);

    public static final native void TournamentProvider_onTableListUpdated(long j10, TournamentProvider tournamentProvider);

    public static final native void TournamentProvider_onTableListUpdatedSwigExplicitTournamentProvider(long j10, TournamentProvider tournamentProvider);

    public static final native void TournamentProvider_onTablePlayerListUpdated(long j10, TournamentProvider tournamentProvider);

    public static final native void TournamentProvider_onTablePlayerListUpdatedSwigExplicitTournamentProvider(long j10, TournamentProvider tournamentProvider);

    public static final native void TournamentProvider_onUnregisterError(long j10, TournamentProvider tournamentProvider, long j11, Error error);

    public static final native void TournamentProvider_onUnregisterErrorSwigExplicitTournamentProvider(long j10, TournamentProvider tournamentProvider, long j11, Error error);

    public static final native void TournamentProvider_onUnregistered(long j10, TournamentProvider tournamentProvider, long j11);

    public static final native void TournamentProvider_onUnregisteredSwigExplicitTournamentProvider(long j10, TournamentProvider tournamentProvider, long j11);

    public static final native long TournamentProvider_registerIn(long j10, TournamentProvider tournamentProvider, String str);

    public static final native long TournamentProvider_requestBuyInInfo(long j10, TournamentProvider tournamentProvider);

    public static final native long TournamentProvider_requestBuyInInfoMultiEntry(long j10, TournamentProvider tournamentProvider);

    public static final native long TournamentProvider_requestEntries(long j10, TournamentProvider tournamentProvider);

    public static final native long TournamentProvider_requestPlayerInfo__SWIG_0(long j10, TournamentProvider tournamentProvider);

    public static final native long TournamentProvider_requestPlayerInfo__SWIG_1(long j10, TournamentProvider tournamentProvider, BigInteger bigInteger);

    public static final native long TournamentProvider_requestStructureInfo(long j10, TournamentProvider tournamentProvider);

    public static final native long TournamentProvider_sitAtTable__SWIG_0(long j10, TournamentProvider tournamentProvider);

    public static final native long TournamentProvider_sitAtTable__SWIG_1(long j10, TournamentProvider tournamentProvider, BigInteger bigInteger);

    public static final native void TournamentProvider_subscribePlayerList(long j10, TournamentProvider tournamentProvider, long j11);

    public static final native void TournamentProvider_subscribeTableList(long j10, TournamentProvider tournamentProvider, long j11);

    public static final native void TournamentProvider_subscribeTablePlayerList(long j10, TournamentProvider tournamentProvider, long j11, long j12);

    public static final native long TournamentProvider_unregister__SWIG_0(long j10, TournamentProvider tournamentProvider);

    public static final native long TournamentProvider_unregister__SWIG_1(long j10, TournamentProvider tournamentProvider, BigInteger bigInteger);

    public static final native void TournamentProvider_unsubscribePlayerList(long j10, TournamentProvider tournamentProvider);

    public static final native void TournamentProvider_unsubscribeTableList(long j10, TournamentProvider tournamentProvider);

    public static final native void TournamentProvider_unsubscribeTablePlayerList(long j10, TournamentProvider tournamentProvider);

    public static final native long VectorBuyInTierInfo_capacity(long j10, VectorBuyInTierInfo vectorBuyInTierInfo);

    public static final native void VectorBuyInTierInfo_clear(long j10, VectorBuyInTierInfo vectorBuyInTierInfo);

    public static final native void VectorBuyInTierInfo_doAdd__SWIG_0(long j10, VectorBuyInTierInfo vectorBuyInTierInfo, long j11, ProgressivePlusProvider.BuyInTierInfo buyInTierInfo);

    public static final native void VectorBuyInTierInfo_doAdd__SWIG_1(long j10, VectorBuyInTierInfo vectorBuyInTierInfo, int i10, long j11, ProgressivePlusProvider.BuyInTierInfo buyInTierInfo);

    public static final native long VectorBuyInTierInfo_doGet(long j10, VectorBuyInTierInfo vectorBuyInTierInfo, int i10);

    public static final native long VectorBuyInTierInfo_doRemove(long j10, VectorBuyInTierInfo vectorBuyInTierInfo, int i10);

    public static final native void VectorBuyInTierInfo_doRemoveRange(long j10, VectorBuyInTierInfo vectorBuyInTierInfo, int i10, int i11);

    public static final native long VectorBuyInTierInfo_doSet(long j10, VectorBuyInTierInfo vectorBuyInTierInfo, int i10, long j11, ProgressivePlusProvider.BuyInTierInfo buyInTierInfo);

    public static final native int VectorBuyInTierInfo_doSize(long j10, VectorBuyInTierInfo vectorBuyInTierInfo);

    public static final native boolean VectorBuyInTierInfo_isEmpty(long j10, VectorBuyInTierInfo vectorBuyInTierInfo);

    public static final native void VectorBuyInTierInfo_reserve(long j10, VectorBuyInTierInfo vectorBuyInTierInfo, long j11);

    public static final native long VectorCurrencyBalance_capacity(long j10, VectorCurrencyBalance vectorCurrencyBalance);

    public static final native void VectorCurrencyBalance_clear(long j10, VectorCurrencyBalance vectorCurrencyBalance);

    public static final native void VectorCurrencyBalance_doAdd__SWIG_0(long j10, VectorCurrencyBalance vectorCurrencyBalance, long j11, CurrencyBalance currencyBalance);

    public static final native void VectorCurrencyBalance_doAdd__SWIG_1(long j10, VectorCurrencyBalance vectorCurrencyBalance, int i10, long j11, CurrencyBalance currencyBalance);

    public static final native long VectorCurrencyBalance_doGet(long j10, VectorCurrencyBalance vectorCurrencyBalance, int i10);

    public static final native long VectorCurrencyBalance_doRemove(long j10, VectorCurrencyBalance vectorCurrencyBalance, int i10);

    public static final native void VectorCurrencyBalance_doRemoveRange(long j10, VectorCurrencyBalance vectorCurrencyBalance, int i10, int i11);

    public static final native long VectorCurrencyBalance_doSet(long j10, VectorCurrencyBalance vectorCurrencyBalance, int i10, long j11, CurrencyBalance currencyBalance);

    public static final native int VectorCurrencyBalance_doSize(long j10, VectorCurrencyBalance vectorCurrencyBalance);

    public static final native boolean VectorCurrencyBalance_isEmpty(long j10, VectorCurrencyBalance vectorCurrencyBalance);

    public static final native void VectorCurrencyBalance_reserve(long j10, VectorCurrencyBalance vectorCurrencyBalance, long j11);

    public static final native long VectorGameCategoryType_capacity(long j10, VectorGameCategoryType vectorGameCategoryType);

    public static final native void VectorGameCategoryType_clear(long j10, VectorGameCategoryType vectorGameCategoryType);

    public static final native void VectorGameCategoryType_doAdd__SWIG_0(long j10, VectorGameCategoryType vectorGameCategoryType, int i10);

    public static final native void VectorGameCategoryType_doAdd__SWIG_1(long j10, VectorGameCategoryType vectorGameCategoryType, int i10, int i11);

    public static final native int VectorGameCategoryType_doGet(long j10, VectorGameCategoryType vectorGameCategoryType, int i10);

    public static final native int VectorGameCategoryType_doRemove(long j10, VectorGameCategoryType vectorGameCategoryType, int i10);

    public static final native void VectorGameCategoryType_doRemoveRange(long j10, VectorGameCategoryType vectorGameCategoryType, int i10, int i11);

    public static final native int VectorGameCategoryType_doSet(long j10, VectorGameCategoryType vectorGameCategoryType, int i10, int i11);

    public static final native int VectorGameCategoryType_doSize(long j10, VectorGameCategoryType vectorGameCategoryType);

    public static final native boolean VectorGameCategoryType_isEmpty(long j10, VectorGameCategoryType vectorGameCategoryType);

    public static final native void VectorGameCategoryType_reserve(long j10, VectorGameCategoryType vectorGameCategoryType, long j11);

    public static final native long VectorGameManagerCard_capacity(long j10, VectorGameManagerCard vectorGameManagerCard);

    public static final native void VectorGameManagerCard_clear(long j10, VectorGameManagerCard vectorGameManagerCard);

    public static final native void VectorGameManagerCard_doAdd__SWIG_0(long j10, VectorGameManagerCard vectorGameManagerCard, long j11, GameManager.Card card);

    public static final native void VectorGameManagerCard_doAdd__SWIG_1(long j10, VectorGameManagerCard vectorGameManagerCard, int i10, long j11, GameManager.Card card);

    public static final native long VectorGameManagerCard_doGet(long j10, VectorGameManagerCard vectorGameManagerCard, int i10);

    public static final native long VectorGameManagerCard_doRemove(long j10, VectorGameManagerCard vectorGameManagerCard, int i10);

    public static final native void VectorGameManagerCard_doRemoveRange(long j10, VectorGameManagerCard vectorGameManagerCard, int i10, int i11);

    public static final native long VectorGameManagerCard_doSet(long j10, VectorGameManagerCard vectorGameManagerCard, int i10, long j11, GameManager.Card card);

    public static final native int VectorGameManagerCard_doSize(long j10, VectorGameManagerCard vectorGameManagerCard);

    public static final native boolean VectorGameManagerCard_isEmpty(long j10, VectorGameManagerCard vectorGameManagerCard);

    public static final native void VectorGameManagerCard_reserve(long j10, VectorGameManagerCard vectorGameManagerCard, long j11);

    public static final native long VectorGameType_capacity(long j10, VectorGameType vectorGameType);

    public static final native void VectorGameType_clear(long j10, VectorGameType vectorGameType);

    public static final native void VectorGameType_doAdd__SWIG_0(long j10, VectorGameType vectorGameType, int i10);

    public static final native void VectorGameType_doAdd__SWIG_1(long j10, VectorGameType vectorGameType, int i10, int i11);

    public static final native int VectorGameType_doGet(long j10, VectorGameType vectorGameType, int i10);

    public static final native int VectorGameType_doRemove(long j10, VectorGameType vectorGameType, int i10);

    public static final native void VectorGameType_doRemoveRange(long j10, VectorGameType vectorGameType, int i10, int i11);

    public static final native int VectorGameType_doSet(long j10, VectorGameType vectorGameType, int i10, int i11);

    public static final native int VectorGameType_doSize(long j10, VectorGameType vectorGameType);

    public static final native boolean VectorGameType_isEmpty(long j10, VectorGameType vectorGameType);

    public static final native void VectorGameType_reserve(long j10, VectorGameType vectorGameType, long j11);

    public static final native long VectorHomeGameClubInfo_capacity(long j10, VectorHomeGameClubInfo vectorHomeGameClubInfo);

    public static final native void VectorHomeGameClubInfo_clear(long j10, VectorHomeGameClubInfo vectorHomeGameClubInfo);

    public static final native void VectorHomeGameClubInfo_doAdd__SWIG_0(long j10, VectorHomeGameClubInfo vectorHomeGameClubInfo, long j11, HomeGamesProvider.HgClubInfo hgClubInfo);

    public static final native void VectorHomeGameClubInfo_doAdd__SWIG_1(long j10, VectorHomeGameClubInfo vectorHomeGameClubInfo, int i10, long j11, HomeGamesProvider.HgClubInfo hgClubInfo);

    public static final native long VectorHomeGameClubInfo_doGet(long j10, VectorHomeGameClubInfo vectorHomeGameClubInfo, int i10);

    public static final native long VectorHomeGameClubInfo_doRemove(long j10, VectorHomeGameClubInfo vectorHomeGameClubInfo, int i10);

    public static final native void VectorHomeGameClubInfo_doRemoveRange(long j10, VectorHomeGameClubInfo vectorHomeGameClubInfo, int i10, int i11);

    public static final native long VectorHomeGameClubInfo_doSet(long j10, VectorHomeGameClubInfo vectorHomeGameClubInfo, int i10, long j11, HomeGamesProvider.HgClubInfo hgClubInfo);

    public static final native int VectorHomeGameClubInfo_doSize(long j10, VectorHomeGameClubInfo vectorHomeGameClubInfo);

    public static final native boolean VectorHomeGameClubInfo_isEmpty(long j10, VectorHomeGameClubInfo vectorHomeGameClubInfo);

    public static final native void VectorHomeGameClubInfo_reserve(long j10, VectorHomeGameClubInfo vectorHomeGameClubInfo, long j11);

    public static final native long VectorInt64_capacity(long j10, VectorInt64 vectorInt64);

    public static final native void VectorInt64_clear(long j10, VectorInt64 vectorInt64);

    public static final native void VectorInt64_doAdd__SWIG_0(long j10, VectorInt64 vectorInt64, long j11);

    public static final native void VectorInt64_doAdd__SWIG_1(long j10, VectorInt64 vectorInt64, int i10, long j11);

    public static final native long VectorInt64_doGet(long j10, VectorInt64 vectorInt64, int i10);

    public static final native long VectorInt64_doRemove(long j10, VectorInt64 vectorInt64, int i10);

    public static final native void VectorInt64_doRemoveRange(long j10, VectorInt64 vectorInt64, int i10, int i11);

    public static final native long VectorInt64_doSet(long j10, VectorInt64 vectorInt64, int i10, long j11);

    public static final native int VectorInt64_doSize(long j10, VectorInt64 vectorInt64);

    public static final native boolean VectorInt64_isEmpty(long j10, VectorInt64 vectorInt64);

    public static final native void VectorInt64_reserve(long j10, VectorInt64 vectorInt64, long j11);

    public static final native long VectorLobbyListInfo_capacity(long j10, VectorLobbyListInfo vectorLobbyListInfo);

    public static final native void VectorLobbyListInfo_clear(long j10, VectorLobbyListInfo vectorLobbyListInfo);

    public static final native void VectorLobbyListInfo_doAdd__SWIG_0(long j10, VectorLobbyListInfo vectorLobbyListInfo, long j11, Lobby.LobbyListInfo lobbyListInfo);

    public static final native void VectorLobbyListInfo_doAdd__SWIG_1(long j10, VectorLobbyListInfo vectorLobbyListInfo, int i10, long j11, Lobby.LobbyListInfo lobbyListInfo);

    public static final native long VectorLobbyListInfo_doGet(long j10, VectorLobbyListInfo vectorLobbyListInfo, int i10);

    public static final native long VectorLobbyListInfo_doRemove(long j10, VectorLobbyListInfo vectorLobbyListInfo, int i10);

    public static final native void VectorLobbyListInfo_doRemoveRange(long j10, VectorLobbyListInfo vectorLobbyListInfo, int i10, int i11);

    public static final native long VectorLobbyListInfo_doSet(long j10, VectorLobbyListInfo vectorLobbyListInfo, int i10, long j11, Lobby.LobbyListInfo lobbyListInfo);

    public static final native int VectorLobbyListInfo_doSize(long j10, VectorLobbyListInfo vectorLobbyListInfo);

    public static final native boolean VectorLobbyListInfo_isEmpty(long j10, VectorLobbyListInfo vectorLobbyListInfo);

    public static final native void VectorLobbyListInfo_reserve(long j10, VectorLobbyListInfo vectorLobbyListInfo, long j11);

    public static final native long VectorMaxTableSizeType_capacity(long j10, VectorMaxTableSizeType vectorMaxTableSizeType);

    public static final native void VectorMaxTableSizeType_clear(long j10, VectorMaxTableSizeType vectorMaxTableSizeType);

    public static final native void VectorMaxTableSizeType_doAdd__SWIG_0(long j10, VectorMaxTableSizeType vectorMaxTableSizeType, int i10);

    public static final native void VectorMaxTableSizeType_doAdd__SWIG_1(long j10, VectorMaxTableSizeType vectorMaxTableSizeType, int i10, int i11);

    public static final native int VectorMaxTableSizeType_doGet(long j10, VectorMaxTableSizeType vectorMaxTableSizeType, int i10);

    public static final native int VectorMaxTableSizeType_doRemove(long j10, VectorMaxTableSizeType vectorMaxTableSizeType, int i10);

    public static final native void VectorMaxTableSizeType_doRemoveRange(long j10, VectorMaxTableSizeType vectorMaxTableSizeType, int i10, int i11);

    public static final native int VectorMaxTableSizeType_doSet(long j10, VectorMaxTableSizeType vectorMaxTableSizeType, int i10, int i11);

    public static final native int VectorMaxTableSizeType_doSize(long j10, VectorMaxTableSizeType vectorMaxTableSizeType);

    public static final native boolean VectorMaxTableSizeType_isEmpty(long j10, VectorMaxTableSizeType vectorMaxTableSizeType);

    public static final native void VectorMaxTableSizeType_reserve(long j10, VectorMaxTableSizeType vectorMaxTableSizeType, long j11);

    public static final native long VectorMessageAction_capacity(long j10, VectorMessageAction vectorMessageAction);

    public static final native void VectorMessageAction_clear(long j10, VectorMessageAction vectorMessageAction);

    public static final native void VectorMessageAction_doAdd__SWIG_0(long j10, VectorMessageAction vectorMessageAction, long j11, GameManager.MessageAction messageAction);

    public static final native void VectorMessageAction_doAdd__SWIG_1(long j10, VectorMessageAction vectorMessageAction, int i10, long j11, GameManager.MessageAction messageAction);

    public static final native long VectorMessageAction_doGet(long j10, VectorMessageAction vectorMessageAction, int i10);

    public static final native long VectorMessageAction_doRemove(long j10, VectorMessageAction vectorMessageAction, int i10);

    public static final native void VectorMessageAction_doRemoveRange(long j10, VectorMessageAction vectorMessageAction, int i10, int i11);

    public static final native long VectorMessageAction_doSet(long j10, VectorMessageAction vectorMessageAction, int i10, long j11, GameManager.MessageAction messageAction);

    public static final native int VectorMessageAction_doSize(long j10, VectorMessageAction vectorMessageAction);

    public static final native boolean VectorMessageAction_isEmpty(long j10, VectorMessageAction vectorMessageAction);

    public static final native void VectorMessageAction_reserve(long j10, VectorMessageAction vectorMessageAction, long j11);

    public static final native long VectorMultidayTourn_capacity(long j10, VectorMultidayTourn vectorMultidayTourn);

    public static final native void VectorMultidayTourn_clear(long j10, VectorMultidayTourn vectorMultidayTourn);

    public static final native void VectorMultidayTourn_doAdd__SWIG_0(long j10, VectorMultidayTourn vectorMultidayTourn, long j11, TournamentProvider.MultidayTourn multidayTourn);

    public static final native void VectorMultidayTourn_doAdd__SWIG_1(long j10, VectorMultidayTourn vectorMultidayTourn, int i10, long j11, TournamentProvider.MultidayTourn multidayTourn);

    public static final native long VectorMultidayTourn_doGet(long j10, VectorMultidayTourn vectorMultidayTourn, int i10);

    public static final native long VectorMultidayTourn_doRemove(long j10, VectorMultidayTourn vectorMultidayTourn, int i10);

    public static final native void VectorMultidayTourn_doRemoveRange(long j10, VectorMultidayTourn vectorMultidayTourn, int i10, int i11);

    public static final native long VectorMultidayTourn_doSet(long j10, VectorMultidayTourn vectorMultidayTourn, int i10, long j11, TournamentProvider.MultidayTourn multidayTourn);

    public static final native int VectorMultidayTourn_doSize(long j10, VectorMultidayTourn vectorMultidayTourn);

    public static final native boolean VectorMultidayTourn_isEmpty(long j10, VectorMultidayTourn vectorMultidayTourn);

    public static final native void VectorMultidayTourn_reserve(long j10, VectorMultidayTourn vectorMultidayTourn, long j11);

    public static final native long VectorProgressivePlusEntry_capacity(long j10, VectorProgressivePlusEntry vectorProgressivePlusEntry);

    public static final native void VectorProgressivePlusEntry_clear(long j10, VectorProgressivePlusEntry vectorProgressivePlusEntry);

    public static final native void VectorProgressivePlusEntry_doAdd__SWIG_0(long j10, VectorProgressivePlusEntry vectorProgressivePlusEntry, long j11, ProgressivePlusProvider.ProgressivePlusEntry progressivePlusEntry);

    public static final native void VectorProgressivePlusEntry_doAdd__SWIG_1(long j10, VectorProgressivePlusEntry vectorProgressivePlusEntry, int i10, long j11, ProgressivePlusProvider.ProgressivePlusEntry progressivePlusEntry);

    public static final native long VectorProgressivePlusEntry_doGet(long j10, VectorProgressivePlusEntry vectorProgressivePlusEntry, int i10);

    public static final native long VectorProgressivePlusEntry_doRemove(long j10, VectorProgressivePlusEntry vectorProgressivePlusEntry, int i10);

    public static final native void VectorProgressivePlusEntry_doRemoveRange(long j10, VectorProgressivePlusEntry vectorProgressivePlusEntry, int i10, int i11);

    public static final native long VectorProgressivePlusEntry_doSet(long j10, VectorProgressivePlusEntry vectorProgressivePlusEntry, int i10, long j11, ProgressivePlusProvider.ProgressivePlusEntry progressivePlusEntry);

    public static final native int VectorProgressivePlusEntry_doSize(long j10, VectorProgressivePlusEntry vectorProgressivePlusEntry);

    public static final native boolean VectorProgressivePlusEntry_isEmpty(long j10, VectorProgressivePlusEntry vectorProgressivePlusEntry);

    public static final native void VectorProgressivePlusEntry_reserve(long j10, VectorProgressivePlusEntry vectorProgressivePlusEntry, long j11);

    public static final native long VectorProgressivePlusFeaturedFinisher_capacity(long j10, VectorProgressivePlusFeaturedFinisher vectorProgressivePlusFeaturedFinisher);

    public static final native void VectorProgressivePlusFeaturedFinisher_clear(long j10, VectorProgressivePlusFeaturedFinisher vectorProgressivePlusFeaturedFinisher);

    public static final native void VectorProgressivePlusFeaturedFinisher_doAdd__SWIG_0(long j10, VectorProgressivePlusFeaturedFinisher vectorProgressivePlusFeaturedFinisher, long j11, ProgressivePlusProvider.FeaturedFinisher featuredFinisher);

    public static final native void VectorProgressivePlusFeaturedFinisher_doAdd__SWIG_1(long j10, VectorProgressivePlusFeaturedFinisher vectorProgressivePlusFeaturedFinisher, int i10, long j11, ProgressivePlusProvider.FeaturedFinisher featuredFinisher);

    public static final native long VectorProgressivePlusFeaturedFinisher_doGet(long j10, VectorProgressivePlusFeaturedFinisher vectorProgressivePlusFeaturedFinisher, int i10);

    public static final native long VectorProgressivePlusFeaturedFinisher_doRemove(long j10, VectorProgressivePlusFeaturedFinisher vectorProgressivePlusFeaturedFinisher, int i10);

    public static final native void VectorProgressivePlusFeaturedFinisher_doRemoveRange(long j10, VectorProgressivePlusFeaturedFinisher vectorProgressivePlusFeaturedFinisher, int i10, int i11);

    public static final native long VectorProgressivePlusFeaturedFinisher_doSet(long j10, VectorProgressivePlusFeaturedFinisher vectorProgressivePlusFeaturedFinisher, int i10, long j11, ProgressivePlusProvider.FeaturedFinisher featuredFinisher);

    public static final native int VectorProgressivePlusFeaturedFinisher_doSize(long j10, VectorProgressivePlusFeaturedFinisher vectorProgressivePlusFeaturedFinisher);

    public static final native boolean VectorProgressivePlusFeaturedFinisher_isEmpty(long j10, VectorProgressivePlusFeaturedFinisher vectorProgressivePlusFeaturedFinisher);

    public static final native void VectorProgressivePlusFeaturedFinisher_reserve(long j10, VectorProgressivePlusFeaturedFinisher vectorProgressivePlusFeaturedFinisher, long j11);

    public static final native long VectorProgressivePlusFeaturedKO_capacity(long j10, VectorProgressivePlusFeaturedKO vectorProgressivePlusFeaturedKO);

    public static final native void VectorProgressivePlusFeaturedKO_clear(long j10, VectorProgressivePlusFeaturedKO vectorProgressivePlusFeaturedKO);

    public static final native void VectorProgressivePlusFeaturedKO_doAdd__SWIG_0(long j10, VectorProgressivePlusFeaturedKO vectorProgressivePlusFeaturedKO, long j11, ProgressivePlusProvider.FeaturedKO featuredKO);

    public static final native void VectorProgressivePlusFeaturedKO_doAdd__SWIG_1(long j10, VectorProgressivePlusFeaturedKO vectorProgressivePlusFeaturedKO, int i10, long j11, ProgressivePlusProvider.FeaturedKO featuredKO);

    public static final native long VectorProgressivePlusFeaturedKO_doGet(long j10, VectorProgressivePlusFeaturedKO vectorProgressivePlusFeaturedKO, int i10);

    public static final native long VectorProgressivePlusFeaturedKO_doRemove(long j10, VectorProgressivePlusFeaturedKO vectorProgressivePlusFeaturedKO, int i10);

    public static final native void VectorProgressivePlusFeaturedKO_doRemoveRange(long j10, VectorProgressivePlusFeaturedKO vectorProgressivePlusFeaturedKO, int i10, int i11);

    public static final native long VectorProgressivePlusFeaturedKO_doSet(long j10, VectorProgressivePlusFeaturedKO vectorProgressivePlusFeaturedKO, int i10, long j11, ProgressivePlusProvider.FeaturedKO featuredKO);

    public static final native int VectorProgressivePlusFeaturedKO_doSize(long j10, VectorProgressivePlusFeaturedKO vectorProgressivePlusFeaturedKO);

    public static final native boolean VectorProgressivePlusFeaturedKO_isEmpty(long j10, VectorProgressivePlusFeaturedKO vectorProgressivePlusFeaturedKO);

    public static final native void VectorProgressivePlusFeaturedKO_reserve(long j10, VectorProgressivePlusFeaturedKO vectorProgressivePlusFeaturedKO, long j11);

    public static final native long VectorProgressivePlusInfo_capacity(long j10, VectorProgressivePlusInfo vectorProgressivePlusInfo);

    public static final native void VectorProgressivePlusInfo_clear(long j10, VectorProgressivePlusInfo vectorProgressivePlusInfo);

    public static final native void VectorProgressivePlusInfo_doAdd__SWIG_0(long j10, VectorProgressivePlusInfo vectorProgressivePlusInfo, long j11, ProgressivePlusInfo progressivePlusInfo);

    public static final native void VectorProgressivePlusInfo_doAdd__SWIG_1(long j10, VectorProgressivePlusInfo vectorProgressivePlusInfo, int i10, long j11, ProgressivePlusInfo progressivePlusInfo);

    public static final native long VectorProgressivePlusInfo_doGet(long j10, VectorProgressivePlusInfo vectorProgressivePlusInfo, int i10);

    public static final native long VectorProgressivePlusInfo_doRemove(long j10, VectorProgressivePlusInfo vectorProgressivePlusInfo, int i10);

    public static final native void VectorProgressivePlusInfo_doRemoveRange(long j10, VectorProgressivePlusInfo vectorProgressivePlusInfo, int i10, int i11);

    public static final native long VectorProgressivePlusInfo_doSet(long j10, VectorProgressivePlusInfo vectorProgressivePlusInfo, int i10, long j11, ProgressivePlusInfo progressivePlusInfo);

    public static final native int VectorProgressivePlusInfo_doSize(long j10, VectorProgressivePlusInfo vectorProgressivePlusInfo);

    public static final native boolean VectorProgressivePlusInfo_isEmpty(long j10, VectorProgressivePlusInfo vectorProgressivePlusInfo);

    public static final native void VectorProgressivePlusInfo_reserve(long j10, VectorProgressivePlusInfo vectorProgressivePlusInfo, long j11);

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

    public static final native long VectorTableHasAnteType_capacity(long j10, VectorTableHasAnteType vectorTableHasAnteType);

    public static final native void VectorTableHasAnteType_clear(long j10, VectorTableHasAnteType vectorTableHasAnteType);

    public static final native void VectorTableHasAnteType_doAdd__SWIG_0(long j10, VectorTableHasAnteType vectorTableHasAnteType, int i10);

    public static final native void VectorTableHasAnteType_doAdd__SWIG_1(long j10, VectorTableHasAnteType vectorTableHasAnteType, int i10, int i11);

    public static final native int VectorTableHasAnteType_doGet(long j10, VectorTableHasAnteType vectorTableHasAnteType, int i10);

    public static final native int VectorTableHasAnteType_doRemove(long j10, VectorTableHasAnteType vectorTableHasAnteType, int i10);

    public static final native void VectorTableHasAnteType_doRemoveRange(long j10, VectorTableHasAnteType vectorTableHasAnteType, int i10, int i11);

    public static final native int VectorTableHasAnteType_doSet(long j10, VectorTableHasAnteType vectorTableHasAnteType, int i10, int i11);

    public static final native int VectorTableHasAnteType_doSize(long j10, VectorTableHasAnteType vectorTableHasAnteType);

    public static final native boolean VectorTableHasAnteType_isEmpty(long j10, VectorTableHasAnteType vectorTableHasAnteType);

    public static final native void VectorTableHasAnteType_reserve(long j10, VectorTableHasAnteType vectorTableHasAnteType, long j11);

    public static final native long VectorTableHasCapType_capacity(long j10, VectorTableHasCapType vectorTableHasCapType);

    public static final native void VectorTableHasCapType_clear(long j10, VectorTableHasCapType vectorTableHasCapType);

    public static final native void VectorTableHasCapType_doAdd__SWIG_0(long j10, VectorTableHasCapType vectorTableHasCapType, int i10);

    public static final native void VectorTableHasCapType_doAdd__SWIG_1(long j10, VectorTableHasCapType vectorTableHasCapType, int i10, int i11);

    public static final native int VectorTableHasCapType_doGet(long j10, VectorTableHasCapType vectorTableHasCapType, int i10);

    public static final native int VectorTableHasCapType_doRemove(long j10, VectorTableHasCapType vectorTableHasCapType, int i10);

    public static final native void VectorTableHasCapType_doRemoveRange(long j10, VectorTableHasCapType vectorTableHasCapType, int i10, int i11);

    public static final native int VectorTableHasCapType_doSet(long j10, VectorTableHasCapType vectorTableHasCapType, int i10, int i11);

    public static final native int VectorTableHasCapType_doSize(long j10, VectorTableHasCapType vectorTableHasCapType);

    public static final native boolean VectorTableHasCapType_isEmpty(long j10, VectorTableHasCapType vectorTableHasCapType);

    public static final native void VectorTableHasCapType_reserve(long j10, VectorTableHasCapType vectorTableHasCapType, long j11);

    public static final native long VectorTableVariantType_capacity(long j10, VectorTableVariantType vectorTableVariantType);

    public static final native void VectorTableVariantType_clear(long j10, VectorTableVariantType vectorTableVariantType);

    public static final native void VectorTableVariantType_doAdd__SWIG_0(long j10, VectorTableVariantType vectorTableVariantType, int i10);

    public static final native void VectorTableVariantType_doAdd__SWIG_1(long j10, VectorTableVariantType vectorTableVariantType, int i10, int i11);

    public static final native int VectorTableVariantType_doGet(long j10, VectorTableVariantType vectorTableVariantType, int i10);

    public static final native int VectorTableVariantType_doRemove(long j10, VectorTableVariantType vectorTableVariantType, int i10);

    public static final native void VectorTableVariantType_doRemoveRange(long j10, VectorTableVariantType vectorTableVariantType, int i10, int i11);

    public static final native int VectorTableVariantType_doSet(long j10, VectorTableVariantType vectorTableVariantType, int i10, int i11);

    public static final native int VectorTableVariantType_doSize(long j10, VectorTableVariantType vectorTableVariantType);

    public static final native boolean VectorTableVariantType_isEmpty(long j10, VectorTableVariantType vectorTableVariantType);

    public static final native void VectorTableVariantType_reserve(long j10, VectorTableVariantType vectorTableVariantType, long j11);

    public static final native long VectorTileElement_capacity(long j10, VectorTileElement vectorTileElement);

    public static final native void VectorTileElement_clear(long j10, VectorTileElement vectorTileElement);

    public static final native void VectorTileElement_doAdd__SWIG_0(long j10, VectorTileElement vectorTileElement, long j11, TileElement tileElement);

    public static final native void VectorTileElement_doAdd__SWIG_1(long j10, VectorTileElement vectorTileElement, int i10, long j11, TileElement tileElement);

    public static final native long VectorTileElement_doGet(long j10, VectorTileElement vectorTileElement, int i10);

    public static final native long VectorTileElement_doRemove(long j10, VectorTileElement vectorTileElement, int i10);

    public static final native void VectorTileElement_doRemoveRange(long j10, VectorTileElement vectorTileElement, int i10, int i11);

    public static final native long VectorTileElement_doSet(long j10, VectorTileElement vectorTileElement, int i10, long j11, TileElement tileElement);

    public static final native int VectorTileElement_doSize(long j10, VectorTileElement vectorTileElement);

    public static final native boolean VectorTileElement_isEmpty(long j10, VectorTileElement vectorTileElement);

    public static final native void VectorTileElement_reserve(long j10, VectorTileElement vectorTileElement, long j11);

    public static final native long VectorTournAward_capacity(long j10, VectorTournAward vectorTournAward);

    public static final native void VectorTournAward_clear(long j10, VectorTournAward vectorTournAward);

    public static final native void VectorTournAward_doAdd__SWIG_0(long j10, VectorTournAward vectorTournAward, long j11, TournAward tournAward);

    public static final native void VectorTournAward_doAdd__SWIG_1(long j10, VectorTournAward vectorTournAward, int i10, long j11, TournAward tournAward);

    public static final native long VectorTournAward_doGet(long j10, VectorTournAward vectorTournAward, int i10);

    public static final native long VectorTournAward_doRemove(long j10, VectorTournAward vectorTournAward, int i10);

    public static final native void VectorTournAward_doRemoveRange(long j10, VectorTournAward vectorTournAward, int i10, int i11);

    public static final native long VectorTournAward_doSet(long j10, VectorTournAward vectorTournAward, int i10, long j11, TournAward tournAward);

    public static final native int VectorTournAward_doSize(long j10, VectorTournAward vectorTournAward);

    public static final native boolean VectorTournAward_isEmpty(long j10, VectorTournAward vectorTournAward);

    public static final native void VectorTournAward_reserve(long j10, VectorTournAward vectorTournAward, long j11);

    public static final native long VectorTournSpeedTypes_capacity(long j10, VectorTournSpeedTypes vectorTournSpeedTypes);

    public static final native void VectorTournSpeedTypes_clear(long j10, VectorTournSpeedTypes vectorTournSpeedTypes);

    public static final native void VectorTournSpeedTypes_doAdd__SWIG_0(long j10, VectorTournSpeedTypes vectorTournSpeedTypes, int i10);

    public static final native void VectorTournSpeedTypes_doAdd__SWIG_1(long j10, VectorTournSpeedTypes vectorTournSpeedTypes, int i10, int i11);

    public static final native int VectorTournSpeedTypes_doGet(long j10, VectorTournSpeedTypes vectorTournSpeedTypes, int i10);

    public static final native int VectorTournSpeedTypes_doRemove(long j10, VectorTournSpeedTypes vectorTournSpeedTypes, int i10);

    public static final native void VectorTournSpeedTypes_doRemoveRange(long j10, VectorTournSpeedTypes vectorTournSpeedTypes, int i10, int i11);

    public static final native int VectorTournSpeedTypes_doSet(long j10, VectorTournSpeedTypes vectorTournSpeedTypes, int i10, int i11);

    public static final native int VectorTournSpeedTypes_doSize(long j10, VectorTournSpeedTypes vectorTournSpeedTypes);

    public static final native boolean VectorTournSpeedTypes_isEmpty(long j10, VectorTournSpeedTypes vectorTournSpeedTypes);

    public static final native void VectorTournSpeedTypes_reserve(long j10, VectorTournSpeedTypes vectorTournSpeedTypes, long j11);

    public static final native long VectorTournStateType_capacity(long j10, VectorTournStateType vectorTournStateType);

    public static final native void VectorTournStateType_clear(long j10, VectorTournStateType vectorTournStateType);

    public static final native void VectorTournStateType_doAdd__SWIG_0(long j10, VectorTournStateType vectorTournStateType, int i10);

    public static final native void VectorTournStateType_doAdd__SWIG_1(long j10, VectorTournStateType vectorTournStateType, int i10, int i11);

    public static final native int VectorTournStateType_doGet(long j10, VectorTournStateType vectorTournStateType, int i10);

    public static final native int VectorTournStateType_doRemove(long j10, VectorTournStateType vectorTournStateType, int i10);

    public static final native void VectorTournStateType_doRemoveRange(long j10, VectorTournStateType vectorTournStateType, int i10, int i11);

    public static final native int VectorTournStateType_doSet(long j10, VectorTournStateType vectorTournStateType, int i10, int i11);

    public static final native int VectorTournStateType_doSize(long j10, VectorTournStateType vectorTournStateType);

    public static final native boolean VectorTournStateType_isEmpty(long j10, VectorTournStateType vectorTournStateType);

    public static final native void VectorTournStateType_reserve(long j10, VectorTournStateType vectorTournStateType, long j11);

    public static final native long VectorTournVariantType_capacity(long j10, VectorTournVariantType vectorTournVariantType);

    public static final native void VectorTournVariantType_clear(long j10, VectorTournVariantType vectorTournVariantType);

    public static final native void VectorTournVariantType_doAdd__SWIG_0(long j10, VectorTournVariantType vectorTournVariantType, int i10);

    public static final native void VectorTournVariantType_doAdd__SWIG_1(long j10, VectorTournVariantType vectorTournVariantType, int i10, int i11);

    public static final native int VectorTournVariantType_doGet(long j10, VectorTournVariantType vectorTournVariantType, int i10);

    public static final native int VectorTournVariantType_doRemove(long j10, VectorTournVariantType vectorTournVariantType, int i10);

    public static final native void VectorTournVariantType_doRemoveRange(long j10, VectorTournVariantType vectorTournVariantType, int i10, int i11);

    public static final native int VectorTournVariantType_doSet(long j10, VectorTournVariantType vectorTournVariantType, int i10, int i11);

    public static final native int VectorTournVariantType_doSize(long j10, VectorTournVariantType vectorTournVariantType);

    public static final native boolean VectorTournVariantType_isEmpty(long j10, VectorTournVariantType vectorTournVariantType);

    public static final native void VectorTournVariantType_reserve(long j10, VectorTournVariantType vectorTournVariantType, long j11);

    public static final native long VectorTournamentEntry_capacity(long j10, VectorTournamentEntry vectorTournamentEntry);

    public static final native void VectorTournamentEntry_clear(long j10, VectorTournamentEntry vectorTournamentEntry);

    public static final native void VectorTournamentEntry_doAdd__SWIG_0(long j10, VectorTournamentEntry vectorTournamentEntry, long j11, TournamentProvider.Entry entry);

    public static final native void VectorTournamentEntry_doAdd__SWIG_1(long j10, VectorTournamentEntry vectorTournamentEntry, int i10, long j11, TournamentProvider.Entry entry);

    public static final native long VectorTournamentEntry_doGet(long j10, VectorTournamentEntry vectorTournamentEntry, int i10);

    public static final native long VectorTournamentEntry_doRemove(long j10, VectorTournamentEntry vectorTournamentEntry, int i10);

    public static final native void VectorTournamentEntry_doRemoveRange(long j10, VectorTournamentEntry vectorTournamentEntry, int i10, int i11);

    public static final native long VectorTournamentEntry_doSet(long j10, VectorTournamentEntry vectorTournamentEntry, int i10, long j11, TournamentProvider.Entry entry);

    public static final native int VectorTournamentEntry_doSize(long j10, VectorTournamentEntry vectorTournamentEntry);

    public static final native boolean VectorTournamentEntry_isEmpty(long j10, VectorTournamentEntry vectorTournamentEntry);

    public static final native void VectorTournamentEntry_reserve(long j10, VectorTournamentEntry vectorTournamentEntry, long j11);

    public static final native long VectorTournamentPlayer_capacity(long j10, VectorTournamentPlayer vectorTournamentPlayer);

    public static final native void VectorTournamentPlayer_clear(long j10, VectorTournamentPlayer vectorTournamentPlayer);

    public static final native void VectorTournamentPlayer_doAdd__SWIG_0(long j10, VectorTournamentPlayer vectorTournamentPlayer, long j11, TournamentProvider.Player player);

    public static final native void VectorTournamentPlayer_doAdd__SWIG_1(long j10, VectorTournamentPlayer vectorTournamentPlayer, int i10, long j11, TournamentProvider.Player player);

    public static final native long VectorTournamentPlayer_doGet(long j10, VectorTournamentPlayer vectorTournamentPlayer, int i10);

    public static final native long VectorTournamentPlayer_doRemove(long j10, VectorTournamentPlayer vectorTournamentPlayer, int i10);

    public static final native void VectorTournamentPlayer_doRemoveRange(long j10, VectorTournamentPlayer vectorTournamentPlayer, int i10, int i11);

    public static final native long VectorTournamentPlayer_doSet(long j10, VectorTournamentPlayer vectorTournamentPlayer, int i10, long j11, TournamentProvider.Player player);

    public static final native int VectorTournamentPlayer_doSize(long j10, VectorTournamentPlayer vectorTournamentPlayer);

    public static final native boolean VectorTournamentPlayer_isEmpty(long j10, VectorTournamentPlayer vectorTournamentPlayer);

    public static final native void VectorTournamentPlayer_reserve(long j10, VectorTournamentPlayer vectorTournamentPlayer, long j11);

    public static final native long VectorTournamentProviderBubbleRule_capacity(long j10, VectorTournamentProviderBubbleRule vectorTournamentProviderBubbleRule);

    public static final native void VectorTournamentProviderBubbleRule_clear(long j10, VectorTournamentProviderBubbleRule vectorTournamentProviderBubbleRule);

    public static final native void VectorTournamentProviderBubbleRule_doAdd__SWIG_0(long j10, VectorTournamentProviderBubbleRule vectorTournamentProviderBubbleRule, long j11, TournamentProvider.BubbleRule bubbleRule);

    public static final native void VectorTournamentProviderBubbleRule_doAdd__SWIG_1(long j10, VectorTournamentProviderBubbleRule vectorTournamentProviderBubbleRule, int i10, long j11, TournamentProvider.BubbleRule bubbleRule);

    public static final native long VectorTournamentProviderBubbleRule_doGet(long j10, VectorTournamentProviderBubbleRule vectorTournamentProviderBubbleRule, int i10);

    public static final native long VectorTournamentProviderBubbleRule_doRemove(long j10, VectorTournamentProviderBubbleRule vectorTournamentProviderBubbleRule, int i10);

    public static final native void VectorTournamentProviderBubbleRule_doRemoveRange(long j10, VectorTournamentProviderBubbleRule vectorTournamentProviderBubbleRule, int i10, int i11);

    public static final native long VectorTournamentProviderBubbleRule_doSet(long j10, VectorTournamentProviderBubbleRule vectorTournamentProviderBubbleRule, int i10, long j11, TournamentProvider.BubbleRule bubbleRule);

    public static final native int VectorTournamentProviderBubbleRule_doSize(long j10, VectorTournamentProviderBubbleRule vectorTournamentProviderBubbleRule);

    public static final native boolean VectorTournamentProviderBubbleRule_isEmpty(long j10, VectorTournamentProviderBubbleRule vectorTournamentProviderBubbleRule);

    public static final native void VectorTournamentProviderBubbleRule_reserve(long j10, VectorTournamentProviderBubbleRule vectorTournamentProviderBubbleRule, long j11);

    public static final native long VectorTournamentProviderLevel_capacity(long j10, VectorTournamentProviderLevel vectorTournamentProviderLevel);

    public static final native void VectorTournamentProviderLevel_clear(long j10, VectorTournamentProviderLevel vectorTournamentProviderLevel);

    public static final native void VectorTournamentProviderLevel_doAdd__SWIG_0(long j10, VectorTournamentProviderLevel vectorTournamentProviderLevel, long j11, TournamentProvider.Level level);

    public static final native void VectorTournamentProviderLevel_doAdd__SWIG_1(long j10, VectorTournamentProviderLevel vectorTournamentProviderLevel, int i10, long j11, TournamentProvider.Level level);

    public static final native long VectorTournamentProviderLevel_doGet(long j10, VectorTournamentProviderLevel vectorTournamentProviderLevel, int i10);

    public static final native long VectorTournamentProviderLevel_doRemove(long j10, VectorTournamentProviderLevel vectorTournamentProviderLevel, int i10);

    public static final native void VectorTournamentProviderLevel_doRemoveRange(long j10, VectorTournamentProviderLevel vectorTournamentProviderLevel, int i10, int i11);

    public static final native long VectorTournamentProviderLevel_doSet(long j10, VectorTournamentProviderLevel vectorTournamentProviderLevel, int i10, long j11, TournamentProvider.Level level);

    public static final native int VectorTournamentProviderLevel_doSize(long j10, VectorTournamentProviderLevel vectorTournamentProviderLevel);

    public static final native boolean VectorTournamentProviderLevel_isEmpty(long j10, VectorTournamentProviderLevel vectorTournamentProviderLevel);

    public static final native void VectorTournamentProviderLevel_reserve(long j10, VectorTournamentProviderLevel vectorTournamentProviderLevel, long j11);

    public static final native long VectorTournamentTicketInfo_capacity(long j10, VectorTournamentTicketInfo vectorTournamentTicketInfo);

    public static final native void VectorTournamentTicketInfo_clear(long j10, VectorTournamentTicketInfo vectorTournamentTicketInfo);

    public static final native void VectorTournamentTicketInfo_doAdd__SWIG_0(long j10, VectorTournamentTicketInfo vectorTournamentTicketInfo, long j11, Lobby.TournamentTicketInfo tournamentTicketInfo);

    public static final native void VectorTournamentTicketInfo_doAdd__SWIG_1(long j10, VectorTournamentTicketInfo vectorTournamentTicketInfo, int i10, long j11, Lobby.TournamentTicketInfo tournamentTicketInfo);

    public static final native long VectorTournamentTicketInfo_doGet(long j10, VectorTournamentTicketInfo vectorTournamentTicketInfo, int i10);

    public static final native long VectorTournamentTicketInfo_doRemove(long j10, VectorTournamentTicketInfo vectorTournamentTicketInfo, int i10);

    public static final native void VectorTournamentTicketInfo_doRemoveRange(long j10, VectorTournamentTicketInfo vectorTournamentTicketInfo, int i10, int i11);

    public static final native long VectorTournamentTicketInfo_doSet(long j10, VectorTournamentTicketInfo vectorTournamentTicketInfo, int i10, long j11, Lobby.TournamentTicketInfo tournamentTicketInfo);

    public static final native int VectorTournamentTicketInfo_doSize(long j10, VectorTournamentTicketInfo vectorTournamentTicketInfo);

    public static final native boolean VectorTournamentTicketInfo_isEmpty(long j10, VectorTournamentTicketInfo vectorTournamentTicketInfo);

    public static final native void VectorTournamentTicketInfo_reserve(long j10, VectorTournamentTicketInfo vectorTournamentTicketInfo, long j11);

    public static final native long VectorUInt16_capacity(long j10, VectorUInt16 vectorUInt16);

    public static final native void VectorUInt16_clear(long j10, VectorUInt16 vectorUInt16);

    public static final native void VectorUInt16_doAdd__SWIG_0(long j10, VectorUInt16 vectorUInt16, int i10);

    public static final native void VectorUInt16_doAdd__SWIG_1(long j10, VectorUInt16 vectorUInt16, int i10, int i11);

    public static final native int VectorUInt16_doGet(long j10, VectorUInt16 vectorUInt16, int i10);

    public static final native int VectorUInt16_doRemove(long j10, VectorUInt16 vectorUInt16, int i10);

    public static final native void VectorUInt16_doRemoveRange(long j10, VectorUInt16 vectorUInt16, int i10, int i11);

    public static final native int VectorUInt16_doSet(long j10, VectorUInt16 vectorUInt16, int i10, int i11);

    public static final native int VectorUInt16_doSize(long j10, VectorUInt16 vectorUInt16);

    public static final native boolean VectorUInt16_isEmpty(long j10, VectorUInt16 vectorUInt16);

    public static final native void VectorUInt16_reserve(long j10, VectorUInt16 vectorUInt16, long j11);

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

    public static final native long VectorVectorTileElement_capacity(long j10, VectorVectorTileElement vectorVectorTileElement);

    public static final native void VectorVectorTileElement_clear(long j10, VectorVectorTileElement vectorVectorTileElement);

    public static final native void VectorVectorTileElement_doAdd__SWIG_0(long j10, VectorVectorTileElement vectorVectorTileElement, long j11, VectorTileElement vectorTileElement);

    public static final native void VectorVectorTileElement_doAdd__SWIG_1(long j10, VectorVectorTileElement vectorVectorTileElement, int i10, long j11, VectorTileElement vectorTileElement);

    public static final native long VectorVectorTileElement_doGet(long j10, VectorVectorTileElement vectorVectorTileElement, int i10);

    public static final native long VectorVectorTileElement_doRemove(long j10, VectorVectorTileElement vectorVectorTileElement, int i10);

    public static final native void VectorVectorTileElement_doRemoveRange(long j10, VectorVectorTileElement vectorVectorTileElement, int i10, int i11);

    public static final native long VectorVectorTileElement_doSet(long j10, VectorVectorTileElement vectorVectorTileElement, int i10, long j11, VectorTileElement vectorTileElement);

    public static final native int VectorVectorTileElement_doSize(long j10, VectorVectorTileElement vectorVectorTileElement);

    public static final native boolean VectorVectorTileElement_isEmpty(long j10, VectorVectorTileElement vectorVectorTileElement);

    public static final native void VectorVectorTileElement_reserve(long j10, VectorVectorTileElement vectorVectorTileElement, long j11);

    public static final native long VectorWizardItem_capacity(long j10, VectorWizardItem vectorWizardItem);

    public static final native void VectorWizardItem_clear(long j10, VectorWizardItem vectorWizardItem);

    public static final native void VectorWizardItem_doAdd__SWIG_0(long j10, VectorWizardItem vectorWizardItem, long j11, Lobby.WizardItem wizardItem);

    public static final native void VectorWizardItem_doAdd__SWIG_1(long j10, VectorWizardItem vectorWizardItem, int i10, long j11, Lobby.WizardItem wizardItem);

    public static final native long VectorWizardItem_doGet(long j10, VectorWizardItem vectorWizardItem, int i10);

    public static final native long VectorWizardItem_doRemove(long j10, VectorWizardItem vectorWizardItem, int i10);

    public static final native void VectorWizardItem_doRemoveRange(long j10, VectorWizardItem vectorWizardItem, int i10, int i11);

    public static final native long VectorWizardItem_doSet(long j10, VectorWizardItem vectorWizardItem, int i10, long j11, Lobby.WizardItem wizardItem);

    public static final native int VectorWizardItem_doSize(long j10, VectorWizardItem vectorWizardItem);

    public static final native boolean VectorWizardItem_isEmpty(long j10, VectorWizardItem vectorWizardItem);

    public static final native void VectorWizardItem_reserve(long j10, VectorWizardItem vectorWizardItem, long j11);

    public static final native long VectorWizardRequestData_capacity(long j10, VectorWizardRequestData vectorWizardRequestData);

    public static final native void VectorWizardRequestData_clear(long j10, VectorWizardRequestData vectorWizardRequestData);

    public static final native void VectorWizardRequestData_doAdd__SWIG_0(long j10, VectorWizardRequestData vectorWizardRequestData, long j11, Lobby.WizardRequestData wizardRequestData);

    public static final native void VectorWizardRequestData_doAdd__SWIG_1(long j10, VectorWizardRequestData vectorWizardRequestData, int i10, long j11, Lobby.WizardRequestData wizardRequestData);

    public static final native long VectorWizardRequestData_doGet(long j10, VectorWizardRequestData vectorWizardRequestData, int i10);

    public static final native long VectorWizardRequestData_doRemove(long j10, VectorWizardRequestData vectorWizardRequestData, int i10);

    public static final native void VectorWizardRequestData_doRemoveRange(long j10, VectorWizardRequestData vectorWizardRequestData, int i10, int i11);

    public static final native long VectorWizardRequestData_doSet(long j10, VectorWizardRequestData vectorWizardRequestData, int i10, long j11, Lobby.WizardRequestData wizardRequestData);

    public static final native int VectorWizardRequestData_doSize(long j10, VectorWizardRequestData vectorWizardRequestData);

    public static final native boolean VectorWizardRequestData_isEmpty(long j10, VectorWizardRequestData vectorWizardRequestData);

    public static final native void VectorWizardRequestData_reserve(long j10, VectorWizardRequestData vectorWizardRequestData, long j11);

    public static final native long VectorWizardTableNumTypes_capacity(long j10, VectorWizardTableNumTypes vectorWizardTableNumTypes);

    public static final native void VectorWizardTableNumTypes_clear(long j10, VectorWizardTableNumTypes vectorWizardTableNumTypes);

    public static final native void VectorWizardTableNumTypes_doAdd__SWIG_0(long j10, VectorWizardTableNumTypes vectorWizardTableNumTypes, int i10);

    public static final native void VectorWizardTableNumTypes_doAdd__SWIG_1(long j10, VectorWizardTableNumTypes vectorWizardTableNumTypes, int i10, int i11);

    public static final native int VectorWizardTableNumTypes_doGet(long j10, VectorWizardTableNumTypes vectorWizardTableNumTypes, int i10);

    public static final native int VectorWizardTableNumTypes_doRemove(long j10, VectorWizardTableNumTypes vectorWizardTableNumTypes, int i10);

    public static final native void VectorWizardTableNumTypes_doRemoveRange(long j10, VectorWizardTableNumTypes vectorWizardTableNumTypes, int i10, int i11);

    public static final native int VectorWizardTableNumTypes_doSet(long j10, VectorWizardTableNumTypes vectorWizardTableNumTypes, int i10, int i11);

    public static final native int VectorWizardTableNumTypes_doSize(long j10, VectorWizardTableNumTypes vectorWizardTableNumTypes);

    public static final native boolean VectorWizardTableNumTypes_isEmpty(long j10, VectorWizardTableNumTypes vectorWizardTableNumTypes);

    public static final native void VectorWizardTableNumTypes_reserve(long j10, VectorWizardTableNumTypes vectorWizardTableNumTypes, long j11);

    public static final native void WebWidgetProvider_change_ownership(WebWidgetProvider webWidgetProvider, long j10, boolean z10);

    public static final native void WebWidgetProvider_director_connect(WebWidgetProvider webWidgetProvider, long j10, boolean z10, boolean z11);

    public static final native void WebWidgetProvider_executeJS(long j10, WebWidgetProvider webWidgetProvider, String str);

    public static final native void WebWidgetProvider_executeJSSwigExplicitWebWidgetProvider(long j10, WebWidgetProvider webWidgetProvider, String str);

    public static final native String WebWidgetProvider_getInitialJS(long j10, WebWidgetProvider webWidgetProvider);

    public static final native String WebWidgetProvider_getInitialURL(long j10, WebWidgetProvider webWidgetProvider);

    public static final native long WebWidgetProvider_getSupportedBridges(long j10, WebWidgetProvider webWidgetProvider);

    public static final native void WebWidgetProvider_loadURL(long j10, WebWidgetProvider webWidgetProvider, String str);

    public static final native void WebWidgetProvider_loadURLSwigExplicitWebWidgetProvider(long j10, WebWidgetProvider webWidgetProvider, String str);

    public static final native void WebWidgetProvider_postMessage(long j10, WebWidgetProvider webWidgetProvider, String str, String str2);

    public static final native boolean WebWidgetProvider_processURL(long j10, WebWidgetProvider webWidgetProvider, String str);

    public static final native void WebWidgetProvider_requestURL(long j10, WebWidgetProvider webWidgetProvider);

    public static final native void delete_BuyInProvider(long j10);

    public static final native void delete_BuyInProvider_Info(long j10);

    public static final native void delete_CurrencyBalance(long j10);

    public static final native void delete_Engine(long j10);

    public static final native void delete_Error(long j10);

    public static final native void delete_GameItem(long j10);

    public static final native void delete_GameManager(long j10);

    public static final native void delete_GameManager_Card(long j10);

    public static final native void delete_GameManager_Listener(long j10);

    public static final native void delete_GameManager_Message(long j10);

    public static final native void delete_GameManager_MessageAction(long j10);

    public static final native void delete_HomeGamesProvider(long j10);

    public static final native void delete_HomeGamesProvider_HgClubInfo(long j10);

    public static final native void delete_ListProvider(long j10);

    public static final native void delete_ListProvider_Filter(long j10);

    public static final native void delete_ListProvider_ItemListInfo(long j10);

    public static final native void delete_Lobby(long j10);

    public static final native void delete_Lobby_BrandedLobbyData(long j10);

    public static final native void delete_Lobby_Listener(long j10);

    public static final native void delete_Lobby_LobbyListInfo(long j10);

    public static final native void delete_Lobby_PlayersStats(long j10);

    public static final native void delete_Lobby_TournamentTicketInfo(long j10);

    public static final native void delete_Lobby_WizardItem(long j10);

    public static final native void delete_Lobby_WizardRequestData(long j10);

    public static final native void delete_ProgressivePlusInfo(long j10);

    public static final native void delete_ProgressivePlusProvider(long j10);

    public static final native void delete_ProgressivePlusProvider_BuyInTierInfo(long j10);

    public static final native void delete_ProgressivePlusProvider_Featured(long j10);

    public static final native void delete_ProgressivePlusProvider_FeaturedFinisher(long j10);

    public static final native void delete_ProgressivePlusProvider_FeaturedKO(long j10);

    public static final native void delete_ProgressivePlusProvider_ProgressivePlusEntry(long j10);

    public static final native void delete_Settings(long j10);

    public static final native void delete_Settings_AutoRebuyCashGames(long j10);

    public static final native void delete_Settings_BettingButton(long j10);

    public static final native void delete_Settings_Listener(long j10);

    public static final native void delete_TileElement(long j10);

    public static final native void delete_TileItem(long j10);

    public static final native void delete_TournAward(long j10);

    public static final native void delete_TournamentProvider(long j10);

    public static final native void delete_TournamentProvider_BubbleRule(long j10);

    public static final native void delete_TournamentProvider_BuyInInfo(long j10);

    public static final native void delete_TournamentProvider_Entry(long j10);

    public static final native void delete_TournamentProvider_Info(long j10);

    public static final native void delete_TournamentProvider_Level(long j10);

    public static final native void delete_TournamentProvider_MultidayTourn(long j10);

    public static final native void delete_TournamentProvider_Player(long j10);

    public static final native void delete_TournamentProvider_PlayerInfo(long j10);

    public static final native void delete_TournamentProvider_StructureInfo(long j10);

    public static final native void delete_TournamentProvider_Table(long j10);

    public static final native void delete_TournamentProvider_TablePlayer(long j10);

    public static final native void delete_VectorBuyInTierInfo(long j10);

    public static final native void delete_VectorCurrencyBalance(long j10);

    public static final native void delete_VectorGameCategoryType(long j10);

    public static final native void delete_VectorGameManagerCard(long j10);

    public static final native void delete_VectorGameType(long j10);

    public static final native void delete_VectorHomeGameClubInfo(long j10);

    public static final native void delete_VectorInt64(long j10);

    public static final native void delete_VectorLobbyListInfo(long j10);

    public static final native void delete_VectorMaxTableSizeType(long j10);

    public static final native void delete_VectorMessageAction(long j10);

    public static final native void delete_VectorMultidayTourn(long j10);

    public static final native void delete_VectorProgressivePlusEntry(long j10);

    public static final native void delete_VectorProgressivePlusFeaturedFinisher(long j10);

    public static final native void delete_VectorProgressivePlusFeaturedKO(long j10);

    public static final native void delete_VectorProgressivePlusInfo(long j10);

    public static final native void delete_VectorString(long j10);

    public static final native void delete_VectorTableHasAnteType(long j10);

    public static final native void delete_VectorTableHasCapType(long j10);

    public static final native void delete_VectorTableVariantType(long j10);

    public static final native void delete_VectorTileElement(long j10);

    public static final native void delete_VectorTournAward(long j10);

    public static final native void delete_VectorTournSpeedTypes(long j10);

    public static final native void delete_VectorTournStateType(long j10);

    public static final native void delete_VectorTournVariantType(long j10);

    public static final native void delete_VectorTournamentEntry(long j10);

    public static final native void delete_VectorTournamentPlayer(long j10);

    public static final native void delete_VectorTournamentProviderBubbleRule(long j10);

    public static final native void delete_VectorTournamentProviderLevel(long j10);

    public static final native void delete_VectorTournamentTicketInfo(long j10);

    public static final native void delete_VectorUInt16(long j10);

    public static final native void delete_VectorUInt32(long j10);

    public static final native void delete_VectorVectorTileElement(long j10);

    public static final native void delete_VectorWizardItem(long j10);

    public static final native void delete_VectorWizardRequestData(long j10);

    public static final native void delete_VectorWizardTableNumTypes(long j10);

    public static final native void delete_WebWidgetProvider(long j10);

    public static final native long new_BuyInProvider(String str);

    public static final native long new_BuyInProvider_Info();

    public static final native long new_CurrencyBalance();

    public static final native long new_Engine();

    public static final native long new_Error__SWIG_0();

    public static final native long new_Error__SWIG_1(short s10, String str);

    public static final native long new_Error__SWIG_2(short s10, String str, long j10);

    public static final native long new_GameItem();

    public static final native long new_GameManager();

    public static final native long new_GameManager_Card();

    public static final native long new_GameManager_Listener();

    public static final native long new_GameManager_Message();

    public static final native long new_GameManager_MessageAction();

    public static final native long new_HomeGamesProvider();

    public static final native long new_HomeGamesProvider_HgClubInfo();

    public static final native long new_ListProvider_Filter();

    public static final native long new_ListProvider_ItemListInfo();

    public static final native long new_ListProvider__SWIG_0(int i10, boolean z10, int i11);

    public static final native long new_ListProvider__SWIG_1(int i10, boolean z10);

    public static final native long new_ListProvider__SWIG_2(int i10);

    public static final native long new_ListProvider__SWIG_3(long j10, VectorString vectorString);

    public static final native long new_ListProvider__SWIG_4(long j10, Lobby.WizardRequestData wizardRequestData);

    public static final native long new_ListProvider__SWIG_5(String str);

    public static final native long new_ListProvider__SWIG_6(String str, boolean z10, int i10);

    public static final native long new_ListProvider__SWIG_7(int i10, BigInteger bigInteger);

    public static final native long new_Lobby();

    public static final native long new_Lobby_BrandedLobbyData();

    public static final native long new_Lobby_Listener();

    public static final native long new_Lobby_LobbyListInfo();

    public static final native long new_Lobby_PlayersStats();

    public static final native long new_Lobby_TournamentTicketInfo();

    public static final native long new_Lobby_WizardItem();

    public static final native long new_Lobby_WizardRequestData();

    public static final native long new_ProgressivePlusInfo();

    public static final native long new_ProgressivePlusProvider(long j10);

    public static final native long new_ProgressivePlusProvider_BuyInTierInfo();

    public static final native long new_ProgressivePlusProvider_Featured();

    public static final native long new_ProgressivePlusProvider_FeaturedFinisher();

    public static final native long new_ProgressivePlusProvider_FeaturedKO();

    public static final native long new_ProgressivePlusProvider_ProgressivePlusEntry();

    public static final native long new_Settings();

    public static final native long new_Settings_AutoRebuyCashGames();

    public static final native long new_Settings_BettingButton();

    public static final native long new_Settings_Listener();

    public static final native long new_TileElement__SWIG_0();

    public static final native long new_TileElement__SWIG_1(int i10, String str);

    public static final native long new_TileItem();

    public static final native long new_TournAward();

    public static final native long new_TournamentProvider(String str);

    public static final native long new_TournamentProvider_BubbleRule();

    public static final native long new_TournamentProvider_BuyInInfo();

    public static final native long new_TournamentProvider_Entry();

    public static final native long new_TournamentProvider_Info();

    public static final native long new_TournamentProvider_Level();

    public static final native long new_TournamentProvider_MultidayTourn();

    public static final native long new_TournamentProvider_Player();

    public static final native long new_TournamentProvider_PlayerInfo();

    public static final native long new_TournamentProvider_StructureInfo();

    public static final native long new_TournamentProvider_Table();

    public static final native long new_TournamentProvider_TablePlayer();

    public static final native long new_VectorBuyInTierInfo__SWIG_0();

    public static final native long new_VectorBuyInTierInfo__SWIG_1(long j10, VectorBuyInTierInfo vectorBuyInTierInfo);

    public static final native long new_VectorBuyInTierInfo__SWIG_2(int i10, long j10, ProgressivePlusProvider.BuyInTierInfo buyInTierInfo);

    public static final native long new_VectorCurrencyBalance__SWIG_0();

    public static final native long new_VectorCurrencyBalance__SWIG_1(long j10, VectorCurrencyBalance vectorCurrencyBalance);

    public static final native long new_VectorCurrencyBalance__SWIG_2(int i10, long j10, CurrencyBalance currencyBalance);

    public static final native long new_VectorGameCategoryType__SWIG_0();

    public static final native long new_VectorGameCategoryType__SWIG_1(long j10, VectorGameCategoryType vectorGameCategoryType);

    public static final native long new_VectorGameCategoryType__SWIG_2(int i10, int i11);

    public static final native long new_VectorGameManagerCard__SWIG_0();

    public static final native long new_VectorGameManagerCard__SWIG_1(long j10, VectorGameManagerCard vectorGameManagerCard);

    public static final native long new_VectorGameManagerCard__SWIG_2(int i10, long j10, GameManager.Card card);

    public static final native long new_VectorGameType__SWIG_0();

    public static final native long new_VectorGameType__SWIG_1(long j10, VectorGameType vectorGameType);

    public static final native long new_VectorGameType__SWIG_2(int i10, int i11);

    public static final native long new_VectorHomeGameClubInfo__SWIG_0();

    public static final native long new_VectorHomeGameClubInfo__SWIG_1(long j10, VectorHomeGameClubInfo vectorHomeGameClubInfo);

    public static final native long new_VectorHomeGameClubInfo__SWIG_2(int i10, long j10, HomeGamesProvider.HgClubInfo hgClubInfo);

    public static final native long new_VectorInt64__SWIG_0();

    public static final native long new_VectorInt64__SWIG_1(long j10, VectorInt64 vectorInt64);

    public static final native long new_VectorInt64__SWIG_2(int i10, long j10);

    public static final native long new_VectorLobbyListInfo__SWIG_0();

    public static final native long new_VectorLobbyListInfo__SWIG_1(long j10, VectorLobbyListInfo vectorLobbyListInfo);

    public static final native long new_VectorLobbyListInfo__SWIG_2(int i10, long j10, Lobby.LobbyListInfo lobbyListInfo);

    public static final native long new_VectorMaxTableSizeType__SWIG_0();

    public static final native long new_VectorMaxTableSizeType__SWIG_1(long j10, VectorMaxTableSizeType vectorMaxTableSizeType);

    public static final native long new_VectorMaxTableSizeType__SWIG_2(int i10, int i11);

    public static final native long new_VectorMessageAction__SWIG_0();

    public static final native long new_VectorMessageAction__SWIG_1(long j10, VectorMessageAction vectorMessageAction);

    public static final native long new_VectorMessageAction__SWIG_2(int i10, long j10, GameManager.MessageAction messageAction);

    public static final native long new_VectorMultidayTourn__SWIG_0();

    public static final native long new_VectorMultidayTourn__SWIG_1(long j10, VectorMultidayTourn vectorMultidayTourn);

    public static final native long new_VectorMultidayTourn__SWIG_2(int i10, long j10, TournamentProvider.MultidayTourn multidayTourn);

    public static final native long new_VectorProgressivePlusEntry__SWIG_0();

    public static final native long new_VectorProgressivePlusEntry__SWIG_1(long j10, VectorProgressivePlusEntry vectorProgressivePlusEntry);

    public static final native long new_VectorProgressivePlusEntry__SWIG_2(int i10, long j10, ProgressivePlusProvider.ProgressivePlusEntry progressivePlusEntry);

    public static final native long new_VectorProgressivePlusFeaturedFinisher__SWIG_0();

    public static final native long new_VectorProgressivePlusFeaturedFinisher__SWIG_1(long j10, VectorProgressivePlusFeaturedFinisher vectorProgressivePlusFeaturedFinisher);

    public static final native long new_VectorProgressivePlusFeaturedFinisher__SWIG_2(int i10, long j10, ProgressivePlusProvider.FeaturedFinisher featuredFinisher);

    public static final native long new_VectorProgressivePlusFeaturedKO__SWIG_0();

    public static final native long new_VectorProgressivePlusFeaturedKO__SWIG_1(long j10, VectorProgressivePlusFeaturedKO vectorProgressivePlusFeaturedKO);

    public static final native long new_VectorProgressivePlusFeaturedKO__SWIG_2(int i10, long j10, ProgressivePlusProvider.FeaturedKO featuredKO);

    public static final native long new_VectorProgressivePlusInfo__SWIG_0();

    public static final native long new_VectorProgressivePlusInfo__SWIG_1(long j10, VectorProgressivePlusInfo vectorProgressivePlusInfo);

    public static final native long new_VectorProgressivePlusInfo__SWIG_2(int i10, long j10, ProgressivePlusInfo progressivePlusInfo);

    public static final native long new_VectorString__SWIG_0();

    public static final native long new_VectorString__SWIG_1(long j10, VectorString vectorString);

    public static final native long new_VectorString__SWIG_2(int i10, String str);

    public static final native long new_VectorTableHasAnteType__SWIG_0();

    public static final native long new_VectorTableHasAnteType__SWIG_1(long j10, VectorTableHasAnteType vectorTableHasAnteType);

    public static final native long new_VectorTableHasAnteType__SWIG_2(int i10, int i11);

    public static final native long new_VectorTableHasCapType__SWIG_0();

    public static final native long new_VectorTableHasCapType__SWIG_1(long j10, VectorTableHasCapType vectorTableHasCapType);

    public static final native long new_VectorTableHasCapType__SWIG_2(int i10, int i11);

    public static final native long new_VectorTableVariantType__SWIG_0();

    public static final native long new_VectorTableVariantType__SWIG_1(long j10, VectorTableVariantType vectorTableVariantType);

    public static final native long new_VectorTableVariantType__SWIG_2(int i10, int i11);

    public static final native long new_VectorTileElement__SWIG_0();

    public static final native long new_VectorTileElement__SWIG_1(long j10, VectorTileElement vectorTileElement);

    public static final native long new_VectorTileElement__SWIG_2(int i10, long j10, TileElement tileElement);

    public static final native long new_VectorTournAward__SWIG_0();

    public static final native long new_VectorTournAward__SWIG_1(long j10, VectorTournAward vectorTournAward);

    public static final native long new_VectorTournAward__SWIG_2(int i10, long j10, TournAward tournAward);

    public static final native long new_VectorTournSpeedTypes__SWIG_0();

    public static final native long new_VectorTournSpeedTypes__SWIG_1(long j10, VectorTournSpeedTypes vectorTournSpeedTypes);

    public static final native long new_VectorTournSpeedTypes__SWIG_2(int i10, int i11);

    public static final native long new_VectorTournStateType__SWIG_0();

    public static final native long new_VectorTournStateType__SWIG_1(long j10, VectorTournStateType vectorTournStateType);

    public static final native long new_VectorTournStateType__SWIG_2(int i10, int i11);

    public static final native long new_VectorTournVariantType__SWIG_0();

    public static final native long new_VectorTournVariantType__SWIG_1(long j10, VectorTournVariantType vectorTournVariantType);

    public static final native long new_VectorTournVariantType__SWIG_2(int i10, int i11);

    public static final native long new_VectorTournamentEntry__SWIG_0();

    public static final native long new_VectorTournamentEntry__SWIG_1(long j10, VectorTournamentEntry vectorTournamentEntry);

    public static final native long new_VectorTournamentEntry__SWIG_2(int i10, long j10, TournamentProvider.Entry entry);

    public static final native long new_VectorTournamentPlayer__SWIG_0();

    public static final native long new_VectorTournamentPlayer__SWIG_1(long j10, VectorTournamentPlayer vectorTournamentPlayer);

    public static final native long new_VectorTournamentPlayer__SWIG_2(int i10, long j10, TournamentProvider.Player player);

    public static final native long new_VectorTournamentProviderBubbleRule__SWIG_0();

    public static final native long new_VectorTournamentProviderBubbleRule__SWIG_1(long j10, VectorTournamentProviderBubbleRule vectorTournamentProviderBubbleRule);

    public static final native long new_VectorTournamentProviderBubbleRule__SWIG_2(int i10, long j10, TournamentProvider.BubbleRule bubbleRule);

    public static final native long new_VectorTournamentProviderLevel__SWIG_0();

    public static final native long new_VectorTournamentProviderLevel__SWIG_1(long j10, VectorTournamentProviderLevel vectorTournamentProviderLevel);

    public static final native long new_VectorTournamentProviderLevel__SWIG_2(int i10, long j10, TournamentProvider.Level level);

    public static final native long new_VectorTournamentTicketInfo__SWIG_0();

    public static final native long new_VectorTournamentTicketInfo__SWIG_1(long j10, VectorTournamentTicketInfo vectorTournamentTicketInfo);

    public static final native long new_VectorTournamentTicketInfo__SWIG_2(int i10, long j10, Lobby.TournamentTicketInfo tournamentTicketInfo);

    public static final native long new_VectorUInt16__SWIG_0();

    public static final native long new_VectorUInt16__SWIG_1(long j10, VectorUInt16 vectorUInt16);

    public static final native long new_VectorUInt16__SWIG_2(int i10, int i11);

    public static final native long new_VectorUInt32__SWIG_0();

    public static final native long new_VectorUInt32__SWIG_1(long j10, VectorUInt32 vectorUInt32);

    public static final native long new_VectorUInt32__SWIG_2(int i10, long j10);

    public static final native long new_VectorVectorTileElement__SWIG_0();

    public static final native long new_VectorVectorTileElement__SWIG_1(long j10, VectorVectorTileElement vectorVectorTileElement);

    public static final native long new_VectorVectorTileElement__SWIG_2(int i10, long j10, VectorTileElement vectorTileElement);

    public static final native long new_VectorWizardItem__SWIG_0();

    public static final native long new_VectorWizardItem__SWIG_1(long j10, VectorWizardItem vectorWizardItem);

    public static final native long new_VectorWizardItem__SWIG_2(int i10, long j10, Lobby.WizardItem wizardItem);

    public static final native long new_VectorWizardRequestData__SWIG_0();

    public static final native long new_VectorWizardRequestData__SWIG_1(long j10, VectorWizardRequestData vectorWizardRequestData);

    public static final native long new_VectorWizardRequestData__SWIG_2(int i10, long j10, Lobby.WizardRequestData wizardRequestData);

    public static final native long new_VectorWizardTableNumTypes__SWIG_0();

    public static final native long new_VectorWizardTableNumTypes__SWIG_1(long j10, VectorWizardTableNumTypes vectorWizardTableNumTypes);

    public static final native long new_VectorWizardTableNumTypes__SWIG_2(int i10, int i11);

    public static final native long new_WebWidgetProvider__SWIG_0(int i10);

    public static final native long new_WebWidgetProvider__SWIG_1(String str);

    private static final native void swig_module_init();
}
