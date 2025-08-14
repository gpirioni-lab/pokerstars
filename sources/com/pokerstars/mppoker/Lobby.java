package com.pokerstars.mppoker;

import androidx.annotation.NonNull;
import java.math.BigInteger;

public class Lobby {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    protected Lobby(long j10, boolean z10) {
        this.swigCMemOwn = z10;
        this.swigCPtr = j10;
    }

    public static VectorLobbyListInfo getBrandedLobbyInfo(PKRGameCategoryMask pKRGameCategoryMask) {
        return new VectorLobbyListInfo(mppokerJNI.Lobby_getBrandedLobbyInfo__SWIG_0(pKRGameCategoryMask.swigValue()), true);
    }

    protected static long getCPtr(Lobby lobby) {
        if (lobby == null) {
            return 0;
        }
        return lobby.swigCPtr;
    }

    public static VectorProgressivePlusInfo getProgressivePlusInfo() {
        return new VectorProgressivePlusInfo(mppokerJNI.Lobby_getProgressivePlusInfo(), true);
    }

    public static boolean isMainLobbyAvailable() {
        return mppokerJNI.Lobby_isMainLobbyAvailable();
    }

    public static boolean isRingGamesLobbyAvailable() {
        return mppokerJNI.Lobby_isRingGamesLobbyAvailable();
    }

    public static long openGame(@NonNull String str) {
        return mppokerJNI.Lobby_openGame(str);
    }

    public static long openSNGTournament(BigInteger bigInteger) {
        return mppokerJNI.Lobby_openSNGTournament(bigInteger);
    }

    public static long openTable(BigInteger bigInteger) {
        return mppokerJNI.Lobby_openTable(bigInteger);
    }

    public static long openTournament(BigInteger bigInteger) {
        return mppokerJNI.Lobby_openTournament(bigInteger);
    }

    public static long poolBlockPenaltyInSec(@NonNull PKRTableBuyInType pKRTableBuyInType) {
        return mppokerJNI.Lobby_poolBlockPenaltyInSec(pKRTableBuyInType.swigValue());
    }

    public static long requestBrandedLobbies() {
        return mppokerJNI.Lobby_requestBrandedLobbies();
    }

    public static long requestOpenCurrentTables(long j10) {
        return mppokerJNI.Lobby_requestOpenCurrentTables(j10);
    }

    public static long requestPlayersStats() {
        return mppokerJNI.Lobby_requestPlayersStats();
    }

    public static long requestTournamentTickets() {
        return mppokerJNI.Lobby_requestTournamentTickets();
    }

    public static long requestWizardData(WizardRequestData wizardRequestData) {
        return mppokerJNI.Lobby_requestWizardData(WizardRequestData.getCPtr(wizardRequestData), wizardRequestData);
    }

    protected static long swigRelease(Lobby lobby) {
        if (lobby == null) {
            return 0;
        }
        if (lobby.swigCMemOwn) {
            long j10 = lobby.swigCPtr;
            lobby.swigCMemOwn = false;
            lobby.delete();
            return j10;
        }
        throw new RuntimeException("Cannot release ownership as memory is not owned");
    }

    public static int translateGeoIpError(@NonNull PKRBuyInRegErrorCode pKRBuyInRegErrorCode) {
        return mppokerJNI.Lobby_translateGeoIpError(pKRBuyInRegErrorCode.swigValue());
    }

    public synchronized void delete() {
        long j10 = this.swigCPtr;
        if (j10 != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                mppokerJNI.delete_Lobby(j10);
            }
            this.swigCPtr = 0;
        }
    }

    /* access modifiers changed from: protected */
    public void finalize() {
        delete();
    }

    public static VectorLobbyListInfo getBrandedLobbyInfo() {
        return new VectorLobbyListInfo(mppokerJNI.Lobby_getBrandedLobbyInfo__SWIG_1(), true);
    }

    public static class BrandedLobbyData {
        protected transient boolean swigCMemOwn;
        private transient long swigCPtr;

        protected BrandedLobbyData(long j10, boolean z10) {
            this.swigCMemOwn = z10;
            this.swigCPtr = j10;
        }

        protected static long getCPtr(BrandedLobbyData brandedLobbyData) {
            if (brandedLobbyData == null) {
                return 0;
            }
            return brandedLobbyData.swigCPtr;
        }

        protected static long swigRelease(BrandedLobbyData brandedLobbyData) {
            if (brandedLobbyData == null) {
                return 0;
            }
            if (brandedLobbyData.swigCMemOwn) {
                long j10 = brandedLobbyData.swigCPtr;
                brandedLobbyData.swigCMemOwn = false;
                brandedLobbyData.delete();
                return j10;
            }
            throw new RuntimeException("Cannot release ownership as memory is not owned");
        }

        public synchronized void delete() {
            long j10 = this.swigCPtr;
            if (j10 != 0) {
                if (this.swigCMemOwn) {
                    this.swigCMemOwn = false;
                    mppokerJNI.delete_Lobby_BrandedLobbyData(j10);
                }
                this.swigCPtr = 0;
            }
        }

        /* access modifiers changed from: protected */
        public void finalize() {
            delete();
        }

        @NonNull
        public String getImageResId() {
            return mppokerJNI.Lobby_BrandedLobbyData_imageResId_get(this.swigCPtr, this);
        }

        @NonNull
        public String getLogoResId() {
            return mppokerJNI.Lobby_BrandedLobbyData_logoResId_get(this.swigCPtr, this);
        }

        @NonNull
        public PKRTileListType getTileListType() {
            return PKRTileListType.swigToEnum(mppokerJNI.Lobby_BrandedLobbyData_tileListType_get(this.swigCPtr, this));
        }

        @NonNull
        public String getTitle() {
            return mppokerJNI.Lobby_BrandedLobbyData_title_get(this.swigCPtr, this);
        }

        public void setImageResId(@NonNull String str) {
            mppokerJNI.Lobby_BrandedLobbyData_imageResId_set(this.swigCPtr, this, str);
        }

        public void setLogoResId(@NonNull String str) {
            mppokerJNI.Lobby_BrandedLobbyData_logoResId_set(this.swigCPtr, this, str);
        }

        public void setTileListType(@NonNull PKRTileListType pKRTileListType) {
            mppokerJNI.Lobby_BrandedLobbyData_tileListType_set(this.swigCPtr, this, pKRTileListType.swigValue());
        }

        public void setTitle(@NonNull String str) {
            mppokerJNI.Lobby_BrandedLobbyData_title_set(this.swigCPtr, this, str);
        }

        public BrandedLobbyData() {
            this(mppokerJNI.new_Lobby_BrandedLobbyData(), true);
        }
    }

    public static class Listener {
        protected transient boolean swigCMemOwn;
        private transient long swigCPtr;

        protected Listener(long j10, boolean z10) {
            this.swigCMemOwn = z10;
            this.swigCPtr = j10;
        }

        protected static long getCPtr(Listener listener) {
            if (listener == null) {
                return 0;
            }
            return listener.swigCPtr;
        }

        protected static long swigRelease(Listener listener) {
            if (listener == null) {
                return 0;
            }
            if (listener.swigCMemOwn) {
                long j10 = listener.swigCPtr;
                listener.swigCMemOwn = false;
                listener.delete();
                return j10;
            }
            throw new RuntimeException("Cannot release ownership as memory is not owned");
        }

        public synchronized void delete() {
            long j10 = this.swigCPtr;
            if (j10 != 0) {
                if (this.swigCMemOwn) {
                    this.swigCMemOwn = false;
                    mppokerJNI.delete_Lobby_Listener(j10);
                }
                this.swigCPtr = 0;
            }
        }

        /* access modifiers changed from: protected */
        public void finalize() {
            delete();
        }

        public void onBrandedLobbiesUpdated(long j10, VectorLobbyListInfo vectorLobbyListInfo) {
            if (getClass() == Listener.class) {
                mppokerJNI.Lobby_Listener_onBrandedLobbiesUpdated(this.swigCPtr, this, j10, VectorLobbyListInfo.getCPtr(vectorLobbyListInfo), vectorLobbyListInfo);
                return;
            }
            mppokerJNI.Lobby_Listener_onBrandedLobbiesUpdatedSwigExplicitListener(this.swigCPtr, this, j10, VectorLobbyListInfo.getCPtr(vectorLobbyListInfo), vectorLobbyListInfo);
        }

        public void onCurrentGamesUpdated() {
            if (getClass() == Listener.class) {
                mppokerJNI.Lobby_Listener_onCurrentGamesUpdated(this.swigCPtr, this);
            } else {
                mppokerJNI.Lobby_Listener_onCurrentGamesUpdatedSwigExplicitListener(this.swigCPtr, this);
            }
        }

        public void onCurrentTablesOpened(long j10, long j11, long j12) {
            if (getClass() == Listener.class) {
                mppokerJNI.Lobby_Listener_onCurrentTablesOpened(this.swigCPtr, this, j10, j11, j12);
            } else {
                mppokerJNI.Lobby_Listener_onCurrentTablesOpenedSwigExplicitListener(this.swigCPtr, this, j10, j11, j12);
            }
        }

        public void onFailureTableConnection(@NonNull Error error) {
            if (getClass() == Listener.class) {
                mppokerJNI.Lobby_Listener_onFailureTableConnection(this.swigCPtr, this, Error.getCPtr(error), error);
                return;
            }
            mppokerJNI.Lobby_Listener_onFailureTableConnectionSwigExplicitListener(this.swigCPtr, this, Error.getCPtr(error), error);
        }

        public void onMainLobbyAvailability() {
            if (getClass() == Listener.class) {
                mppokerJNI.Lobby_Listener_onMainLobbyAvailability(this.swigCPtr, this);
            } else {
                mppokerJNI.Lobby_Listener_onMainLobbyAvailabilitySwigExplicitListener(this.swigCPtr, this);
            }
        }

        public void onOpenApplicationURL(@NonNull String str) {
            if (getClass() == Listener.class) {
                mppokerJNI.Lobby_Listener_onOpenApplicationURL(this.swigCPtr, this, str);
            } else {
                mppokerJNI.Lobby_Listener_onOpenApplicationURLSwigExplicitListener(this.swigCPtr, this, str);
            }
        }

        public void onOpenBrandedLobby(long j10, @NonNull BrandedLobbyData brandedLobbyData) {
            if (getClass() == Listener.class) {
                mppokerJNI.Lobby_Listener_onOpenBrandedLobby(this.swigCPtr, this, j10, BrandedLobbyData.getCPtr(brandedLobbyData), brandedLobbyData);
                return;
            }
            mppokerJNI.Lobby_Listener_onOpenBrandedLobbySwigExplicitListener(this.swigCPtr, this, j10, BrandedLobbyData.getCPtr(brandedLobbyData), brandedLobbyData);
        }

        public void onOpenTable(long j10, @NonNull String str) {
            if (getClass() == Listener.class) {
                mppokerJNI.Lobby_Listener_onOpenTable(this.swigCPtr, this, j10, str);
            } else {
                mppokerJNI.Lobby_Listener_onOpenTableSwigExplicitListener(this.swigCPtr, this, j10, str);
            }
        }

        public void onOpenTableBuyIn(long j10, @NonNull String str) {
            if (getClass() == Listener.class) {
                mppokerJNI.Lobby_Listener_onOpenTableBuyIn(this.swigCPtr, this, j10, str);
            } else {
                mppokerJNI.Lobby_Listener_onOpenTableBuyInSwigExplicitListener(this.swigCPtr, this, j10, str);
            }
        }

        public void onOpenTournament(long j10, @NonNull String str) {
            if (getClass() == Listener.class) {
                mppokerJNI.Lobby_Listener_onOpenTournament(this.swigCPtr, this, j10, str);
            } else {
                mppokerJNI.Lobby_Listener_onOpenTournamentSwigExplicitListener(this.swigCPtr, this, j10, str);
            }
        }

        public void onOpenTournamentError(@NonNull Error error) {
            if (getClass() == Listener.class) {
                mppokerJNI.Lobby_Listener_onOpenTournamentError(this.swigCPtr, this, Error.getCPtr(error), error);
                return;
            }
            mppokerJNI.Lobby_Listener_onOpenTournamentErrorSwigExplicitListener(this.swigCPtr, this, Error.getCPtr(error), error);
        }

        public void onPlayersStatsUpdated(long j10, @NonNull PlayersStats playersStats) {
            if (getClass() == Listener.class) {
                mppokerJNI.Lobby_Listener_onPlayersStatsUpdated(this.swigCPtr, this, j10, PlayersStats.getCPtr(playersStats), playersStats);
                return;
            }
            mppokerJNI.Lobby_Listener_onPlayersStatsUpdatedSwigExplicitListener(this.swigCPtr, this, j10, PlayersStats.getCPtr(playersStats), playersStats);
        }

        public void onPoolBlockStateUpdated() {
            if (getClass() == Listener.class) {
                mppokerJNI.Lobby_Listener_onPoolBlockStateUpdated(this.swigCPtr, this);
            } else {
                mppokerJNI.Lobby_Listener_onPoolBlockStateUpdatedSwigExplicitListener(this.swigCPtr, this);
            }
        }

        public void onProgressivePlusUpdated() {
            if (getClass() == Listener.class) {
                mppokerJNI.Lobby_Listener_onProgressivePlusUpdated(this.swigCPtr, this);
            } else {
                mppokerJNI.Lobby_Listener_onProgressivePlusUpdatedSwigExplicitListener(this.swigCPtr, this);
            }
        }

        public void onRingGamesLobbyAvailability() {
            if (getClass() == Listener.class) {
                mppokerJNI.Lobby_Listener_onRingGamesLobbyAvailability(this.swigCPtr, this);
            } else {
                mppokerJNI.Lobby_Listener_onRingGamesLobbyAvailabilitySwigExplicitListener(this.swigCPtr, this);
            }
        }

        public void onTournamentTickets(long j10, VectorTournamentTicketInfo vectorTournamentTicketInfo) {
            if (getClass() == Listener.class) {
                mppokerJNI.Lobby_Listener_onTournamentTickets(this.swigCPtr, this, j10, VectorTournamentTicketInfo.getCPtr(vectorTournamentTicketInfo), vectorTournamentTicketInfo);
                return;
            }
            mppokerJNI.Lobby_Listener_onTournamentTicketsSwigExplicitListener(this.swigCPtr, this, j10, VectorTournamentTicketInfo.getCPtr(vectorTournamentTicketInfo), vectorTournamentTicketInfo);
        }

        public void onTournamentTicketsError(@NonNull Error error) {
            if (getClass() == Listener.class) {
                mppokerJNI.Lobby_Listener_onTournamentTicketsError(this.swigCPtr, this, Error.getCPtr(error), error);
                return;
            }
            mppokerJNI.Lobby_Listener_onTournamentTicketsErrorSwigExplicitListener(this.swigCPtr, this, Error.getCPtr(error), error);
        }

        public void onWizardData(long j10, VectorWizardItem vectorWizardItem) {
            if (getClass() == Listener.class) {
                mppokerJNI.Lobby_Listener_onWizardData(this.swigCPtr, this, j10, VectorWizardItem.getCPtr(vectorWizardItem), vectorWizardItem);
                return;
            }
            mppokerJNI.Lobby_Listener_onWizardDataSwigExplicitListener(this.swigCPtr, this, j10, VectorWizardItem.getCPtr(vectorWizardItem), vectorWizardItem);
        }

        public void onWizardError(@NonNull Error error) {
            if (getClass() == Listener.class) {
                mppokerJNI.Lobby_Listener_onWizardError(this.swigCPtr, this, Error.getCPtr(error), error);
                return;
            }
            mppokerJNI.Lobby_Listener_onWizardErrorSwigExplicitListener(this.swigCPtr, this, Error.getCPtr(error), error);
        }

        /* access modifiers changed from: protected */
        public void swigDirectorDisconnect() {
            this.swigCMemOwn = false;
            delete();
        }

        public void swigReleaseOwnership() {
            this.swigCMemOwn = false;
            mppokerJNI.Lobby_Listener_change_ownership(this, this.swigCPtr, false);
        }

        public void swigTakeOwnership() {
            this.swigCMemOwn = true;
            mppokerJNI.Lobby_Listener_change_ownership(this, this.swigCPtr, true);
        }

        public Listener() {
            this(mppokerJNI.new_Lobby_Listener(), true);
            mppokerJNI.Lobby_Listener_director_connect(this, this.swigCPtr, true, true);
        }
    }

    public static class LobbyListInfo {
        protected transient boolean swigCMemOwn;
        private transient long swigCPtr;

        protected LobbyListInfo(long j10, boolean z10) {
            this.swigCMemOwn = z10;
            this.swigCPtr = j10;
        }

        protected static long getCPtr(LobbyListInfo lobbyListInfo) {
            if (lobbyListInfo == null) {
                return 0;
            }
            return lobbyListInfo.swigCPtr;
        }

        protected static long swigRelease(LobbyListInfo lobbyListInfo) {
            if (lobbyListInfo == null) {
                return 0;
            }
            if (lobbyListInfo.swigCMemOwn) {
                long j10 = lobbyListInfo.swigCPtr;
                lobbyListInfo.swigCMemOwn = false;
                lobbyListInfo.delete();
                return j10;
            }
            throw new RuntimeException("Cannot release ownership as memory is not owned");
        }

        public synchronized void delete() {
            long j10 = this.swigCPtr;
            if (j10 != 0) {
                if (this.swigCMemOwn) {
                    this.swigCMemOwn = false;
                    mppokerJNI.delete_Lobby_LobbyListInfo(j10);
                }
                this.swigCPtr = 0;
            }
        }

        /* access modifiers changed from: protected */
        public void finalize() {
            delete();
        }

        @NonNull
        public String getDisplayName() {
            return mppokerJNI.Lobby_LobbyListInfo_displayName_get(this.swigCPtr, this);
        }

        public int getGameCount() {
            return mppokerJNI.Lobby_LobbyListInfo_gameCount_get(this.swigCPtr, this);
        }

        public boolean getHasGames() {
            return mppokerJNI.Lobby_LobbyListInfo_hasGames_get(this.swigCPtr, this);
        }

        @NonNull
        public String getListId() {
            return mppokerJNI.Lobby_LobbyListInfo_listId_get(this.swigCPtr, this);
        }

        public void setDisplayName(@NonNull String str) {
            mppokerJNI.Lobby_LobbyListInfo_displayName_set(this.swigCPtr, this, str);
        }

        public void setGameCount(int i10) {
            mppokerJNI.Lobby_LobbyListInfo_gameCount_set(this.swigCPtr, this, i10);
        }

        public void setHasGames(boolean z10) {
            mppokerJNI.Lobby_LobbyListInfo_hasGames_set(this.swigCPtr, this, z10);
        }

        public void setListId(@NonNull String str) {
            mppokerJNI.Lobby_LobbyListInfo_listId_set(this.swigCPtr, this, str);
        }

        public LobbyListInfo() {
            this(mppokerJNI.new_Lobby_LobbyListInfo(), true);
        }
    }

    public static class PlayersStats {
        protected transient boolean swigCMemOwn;
        private transient long swigCPtr;

        protected PlayersStats(long j10, boolean z10) {
            this.swigCMemOwn = z10;
            this.swigCPtr = j10;
        }

        protected static long getCPtr(PlayersStats playersStats) {
            if (playersStats == null) {
                return 0;
            }
            return playersStats.swigCPtr;
        }

        protected static long swigRelease(PlayersStats playersStats) {
            if (playersStats == null) {
                return 0;
            }
            if (playersStats.swigCMemOwn) {
                long j10 = playersStats.swigCPtr;
                playersStats.swigCMemOwn = false;
                playersStats.delete();
                return j10;
            }
            throw new RuntimeException("Cannot release ownership as memory is not owned");
        }

        public synchronized void delete() {
            long j10 = this.swigCPtr;
            if (j10 != 0) {
                if (this.swigCMemOwn) {
                    this.swigCMemOwn = false;
                    mppokerJNI.delete_Lobby_PlayersStats(j10);
                }
                this.swigCPtr = 0;
            }
        }

        /* access modifiers changed from: protected */
        public void finalize() {
            delete();
        }

        public long getNumTables() {
            return mppokerJNI.Lobby_PlayersStats_numTables_get(this.swigCPtr, this);
        }

        public long getNumTourns() {
            return mppokerJNI.Lobby_PlayersStats_numTourns_get(this.swigCPtr, this);
        }

        public long getNumUsers() {
            return mppokerJNI.Lobby_PlayersStats_numUsers_get(this.swigCPtr, this);
        }

        public void setNumTables(long j10) {
            mppokerJNI.Lobby_PlayersStats_numTables_set(this.swigCPtr, this, j10);
        }

        public void setNumTourns(long j10) {
            mppokerJNI.Lobby_PlayersStats_numTourns_set(this.swigCPtr, this, j10);
        }

        public void setNumUsers(long j10) {
            mppokerJNI.Lobby_PlayersStats_numUsers_set(this.swigCPtr, this, j10);
        }

        public PlayersStats() {
            this(mppokerJNI.new_Lobby_PlayersStats(), true);
        }
    }

    public static class TournamentTicketInfo {
        protected transient boolean swigCMemOwn;
        private transient long swigCPtr;

        protected TournamentTicketInfo(long j10, boolean z10) {
            this.swigCMemOwn = z10;
            this.swigCPtr = j10;
        }

        protected static long getCPtr(TournamentTicketInfo tournamentTicketInfo) {
            if (tournamentTicketInfo == null) {
                return 0;
            }
            return tournamentTicketInfo.swigCPtr;
        }

        protected static long swigRelease(TournamentTicketInfo tournamentTicketInfo) {
            if (tournamentTicketInfo == null) {
                return 0;
            }
            if (tournamentTicketInfo.swigCMemOwn) {
                long j10 = tournamentTicketInfo.swigCPtr;
                tournamentTicketInfo.swigCMemOwn = false;
                tournamentTicketInfo.delete();
                return j10;
            }
            throw new RuntimeException("Cannot release ownership as memory is not owned");
        }

        public synchronized void delete() {
            long j10 = this.swigCPtr;
            if (j10 != 0) {
                if (this.swigCMemOwn) {
                    this.swigCMemOwn = false;
                    mppokerJNI.delete_Lobby_TournamentTicketInfo(j10);
                }
                this.swigCPtr = 0;
            }
        }

        /* access modifiers changed from: protected */
        public void finalize() {
            delete();
        }

        @NonNull
        public String getCurrency() {
            return mppokerJNI.Lobby_TournamentTicketInfo_currency_get(this.swigCPtr, this);
        }

        public long getExpireAt() {
            return mppokerJNI.Lobby_TournamentTicketInfo_expireAt_get(this.swigCPtr, this);
        }

        public long getIssued() {
            return mppokerJNI.Lobby_TournamentTicketInfo_issued_get(this.swigCPtr, this);
        }

        public boolean getMultiTourn() {
            return mppokerJNI.Lobby_TournamentTicketInfo_multiTourn_get(this.swigCPtr, this);
        }

        public long getPppNumber() {
            return mppokerJNI.Lobby_TournamentTicketInfo_pppNumber_get(this.swigCPtr, this);
        }

        public long getPrice() {
            return mppokerJNI.Lobby_TournamentTicketInfo_price_get(this.swigCPtr, this);
        }

        public long getTicketId() {
            return mppokerJNI.Lobby_TournamentTicketInfo_ticketId_get(this.swigCPtr, this);
        }

        @NonNull
        public String getTicketName() {
            return mppokerJNI.Lobby_TournamentTicketInfo_ticketName_get(this.swigCPtr, this);
        }

        public long getTournNumber() {
            return mppokerJNI.Lobby_TournamentTicketInfo_tournNumber_get(this.swigCPtr, this);
        }

        public void setCurrency(@NonNull String str) {
            mppokerJNI.Lobby_TournamentTicketInfo_currency_set(this.swigCPtr, this, str);
        }

        public void setExpireAt(long j10) {
            mppokerJNI.Lobby_TournamentTicketInfo_expireAt_set(this.swigCPtr, this, j10);
        }

        public void setIssued(long j10) {
            mppokerJNI.Lobby_TournamentTicketInfo_issued_set(this.swigCPtr, this, j10);
        }

        public void setMultiTourn(boolean z10) {
            mppokerJNI.Lobby_TournamentTicketInfo_multiTourn_set(this.swigCPtr, this, z10);
        }

        public void setPppNumber(long j10) {
            mppokerJNI.Lobby_TournamentTicketInfo_pppNumber_set(this.swigCPtr, this, j10);
        }

        public void setPrice(long j10) {
            mppokerJNI.Lobby_TournamentTicketInfo_price_set(this.swigCPtr, this, j10);
        }

        public void setTicketId(long j10) {
            mppokerJNI.Lobby_TournamentTicketInfo_ticketId_set(this.swigCPtr, this, j10);
        }

        public void setTicketName(@NonNull String str) {
            mppokerJNI.Lobby_TournamentTicketInfo_ticketName_set(this.swigCPtr, this, str);
        }

        public void setTournNumber(long j10) {
            mppokerJNI.Lobby_TournamentTicketInfo_tournNumber_set(this.swigCPtr, this, j10);
        }

        public TournamentTicketInfo() {
            this(mppokerJNI.new_Lobby_TournamentTicketInfo(), true);
        }
    }

    public static class WizardItem {
        protected transient boolean swigCMemOwn;
        private transient long swigCPtr;

        protected WizardItem(long j10, boolean z10) {
            this.swigCMemOwn = z10;
            this.swigCPtr = j10;
        }

        protected static long getCPtr(WizardItem wizardItem) {
            if (wizardItem == null) {
                return 0;
            }
            return wizardItem.swigCPtr;
        }

        protected static long swigRelease(WizardItem wizardItem) {
            if (wizardItem == null) {
                return 0;
            }
            if (wizardItem.swigCMemOwn) {
                long j10 = wizardItem.swigCPtr;
                wizardItem.swigCMemOwn = false;
                wizardItem.delete();
                return j10;
            }
            throw new RuntimeException("Cannot release ownership as memory is not owned");
        }

        public synchronized void delete() {
            long j10 = this.swigCPtr;
            if (j10 != 0) {
                if (this.swigCMemOwn) {
                    this.swigCMemOwn = false;
                    mppokerJNI.delete_Lobby_WizardItem(j10);
                }
                this.swigCPtr = 0;
            }
        }

        /* access modifiers changed from: protected */
        public void finalize() {
            delete();
        }

        public long getCount() {
            return mppokerJNI.Lobby_WizardItem_count_get(this.swigCPtr, this);
        }

        public NGTournSpeedTypes getGameSpeed() {
            return NGTournSpeedTypes.swigToEnum(mppokerJNI.Lobby_WizardItem_getGameSpeed(this.swigCPtr, this));
        }

        public PKRGameType getGameType() {
            return PKRGameType.swigToEnum(mppokerJNI.Lobby_WizardItem_getGameType(this.swigCPtr, this));
        }

        public int getNumberOfPlayers() {
            return mppokerJNI.Lobby_WizardItem_getNumberOfPlayers(this.swigCPtr, this);
        }

        public long getRawData() {
            return mppokerJNI.Lobby_WizardItem_rawData_get(this.swigCPtr, this);
        }

        public NGTableNumTypes getTableNumType() {
            return NGTableNumTypes.swigToEnum(mppokerJNI.Lobby_WizardItem_getTableNumType(this.swigCPtr, this));
        }

        @NonNull
        public NGFilterTypes getWizardFilterTypeToCount() {
            return NGFilterTypes.swigToEnum(mppokerJNI.Lobby_WizardItem_wizardFilterTypeToCount_get(this.swigCPtr, this));
        }

        public void setCount(long j10) {
            mppokerJNI.Lobby_WizardItem_count_set(this.swigCPtr, this, j10);
        }

        public void setRawData(long j10) {
            mppokerJNI.Lobby_WizardItem_rawData_set(this.swigCPtr, this, j10);
        }

        public void setWizardFilterTypeToCount(@NonNull NGFilterTypes nGFilterTypes) {
            mppokerJNI.Lobby_WizardItem_wizardFilterTypeToCount_set(this.swigCPtr, this, nGFilterTypes.swigValue());
        }

        public WizardItem() {
            this(mppokerJNI.new_Lobby_WizardItem(), true);
        }
    }

    public static class WizardRequestData {
        protected transient boolean swigCMemOwn;
        private transient long swigCPtr;

        protected WizardRequestData(long j10, boolean z10) {
            this.swigCMemOwn = z10;
            this.swigCPtr = j10;
        }

        protected static long getCPtr(WizardRequestData wizardRequestData) {
            if (wizardRequestData == null) {
                return 0;
            }
            return wizardRequestData.swigCPtr;
        }

        protected static long swigRelease(WizardRequestData wizardRequestData) {
            if (wizardRequestData == null) {
                return 0;
            }
            if (wizardRequestData.swigCMemOwn) {
                long j10 = wizardRequestData.swigCPtr;
                wizardRequestData.swigCMemOwn = false;
                wizardRequestData.delete();
                return j10;
            }
            throw new RuntimeException("Cannot release ownership as memory is not owned");
        }

        public synchronized void delete() {
            long j10 = this.swigCPtr;
            if (j10 != 0) {
                if (this.swigCMemOwn) {
                    this.swigCMemOwn = false;
                    mppokerJNI.delete_Lobby_WizardRequestData(j10);
                }
                this.swigCPtr = 0;
            }
        }

        /* access modifiers changed from: protected */
        public void finalize() {
            delete();
        }

        public VectorTournSpeedTypes getGameSpeeds() {
            long Lobby_WizardRequestData_gameSpeeds_get = mppokerJNI.Lobby_WizardRequestData_gameSpeeds_get(this.swigCPtr, this);
            if (Lobby_WizardRequestData_gameSpeeds_get == 0) {
                return null;
            }
            return new VectorTournSpeedTypes(Lobby_WizardRequestData_gameSpeeds_get, false);
        }

        public VectorGameType getGameTypes() {
            long Lobby_WizardRequestData_gameTypes_get = mppokerJNI.Lobby_WizardRequestData_gameTypes_get(this.swigCPtr, this);
            if (Lobby_WizardRequestData_gameTypes_get == 0) {
                return null;
            }
            return new VectorGameType(Lobby_WizardRequestData_gameTypes_get, false);
        }

        public VectorUInt16 getNumberOfPlayers() {
            long Lobby_WizardRequestData_numberOfPlayers_get = mppokerJNI.Lobby_WizardRequestData_numberOfPlayers_get(this.swigCPtr, this);
            if (Lobby_WizardRequestData_numberOfPlayers_get == 0) {
                return null;
            }
            return new VectorUInt16(Lobby_WizardRequestData_numberOfPlayers_get, false);
        }

        @NonNull
        public PKRPMFilter getPmFilter() {
            return PKRPMFilter.swigToEnum(mppokerJNI.Lobby_WizardRequestData_pmFilter_get(this.swigCPtr, this));
        }

        public VectorWizardTableNumTypes getTableNumTypes() {
            long Lobby_WizardRequestData_tableNumTypes_get = mppokerJNI.Lobby_WizardRequestData_tableNumTypes_get(this.swigCPtr, this);
            if (Lobby_WizardRequestData_tableNumTypes_get == 0) {
                return null;
            }
            return new VectorWizardTableNumTypes(Lobby_WizardRequestData_tableNumTypes_get, false);
        }

        @NonNull
        public NGFilterTypes getWizardFilterTypeToCount() {
            return NGFilterTypes.swigToEnum(mppokerJNI.Lobby_WizardRequestData_wizardFilterTypeToCount_get(this.swigCPtr, this));
        }

        @NonNull
        public PKRWizardType getWizardType() {
            return PKRWizardType.swigToEnum(mppokerJNI.Lobby_WizardRequestData_wizardType_get(this.swigCPtr, this));
        }

        public void setGameSpeeds(VectorTournSpeedTypes vectorTournSpeedTypes) {
            mppokerJNI.Lobby_WizardRequestData_gameSpeeds_set(this.swigCPtr, this, VectorTournSpeedTypes.getCPtr(vectorTournSpeedTypes), vectorTournSpeedTypes);
        }

        public void setGameTypes(VectorGameType vectorGameType) {
            mppokerJNI.Lobby_WizardRequestData_gameTypes_set(this.swigCPtr, this, VectorGameType.getCPtr(vectorGameType), vectorGameType);
        }

        public void setNumberOfPlayers(VectorUInt16 vectorUInt16) {
            mppokerJNI.Lobby_WizardRequestData_numberOfPlayers_set(this.swigCPtr, this, VectorUInt16.getCPtr(vectorUInt16), vectorUInt16);
        }

        public void setPmFilter(@NonNull PKRPMFilter pKRPMFilter) {
            mppokerJNI.Lobby_WizardRequestData_pmFilter_set(this.swigCPtr, this, pKRPMFilter.swigValue());
        }

        public void setTableNumTypes(VectorWizardTableNumTypes vectorWizardTableNumTypes) {
            mppokerJNI.Lobby_WizardRequestData_tableNumTypes_set(this.swigCPtr, this, VectorWizardTableNumTypes.getCPtr(vectorWizardTableNumTypes), vectorWizardTableNumTypes);
        }

        public void setWizardFilterTypeToCount(@NonNull NGFilterTypes nGFilterTypes) {
            mppokerJNI.Lobby_WizardRequestData_wizardFilterTypeToCount_set(this.swigCPtr, this, nGFilterTypes.swigValue());
        }

        public void setWizardType(@NonNull PKRWizardType pKRWizardType) {
            mppokerJNI.Lobby_WizardRequestData_wizardType_set(this.swigCPtr, this, pKRWizardType.swigValue());
        }

        public WizardRequestData() {
            this(mppokerJNI.new_Lobby_WizardRequestData(), true);
        }
    }

    public Lobby() {
        this(mppokerJNI.new_Lobby(), true);
    }
}
