package com.pokerstars.mppoker;

import androidx.annotation.NonNull;

public class GameManager {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    protected GameManager(long j10, boolean z10) {
        this.swigCMemOwn = z10;
        this.swigCPtr = j10;
    }

    public static void addChips(long j10) {
        mppokerJNI.GameManager_addChips(j10);
    }

    public static void addOn(long j10) {
        mppokerJNI.GameManager_addOn(j10);
    }

    public static void addStacks(long j10) {
        mppokerJNI.GameManager_addStacks(j10);
    }

    public static void closeGame(long j10, boolean z10) {
        mppokerJNI.GameManager_closeGame(j10, z10);
    }

    public static void dismissGameMessage(long j10, long j11, int i10) {
        mppokerJNI.GameManager_dismissGameMessage(j10, j11, i10);
    }

    public static void enableOptionalThemes(long j10, boolean z10) {
        mppokerJNI.GameManager_enableOptionalThemes(j10, z10);
    }

    public static long findGame(@NonNull String str, boolean z10) {
        return mppokerJNI.GameManager_findGame(str, z10);
    }

    protected static long getCPtr(GameManager gameManager) {
        if (gameManager == null) {
            return 0;
        }
        return gameManager.swigCPtr;
    }

    public static String getExternalMiniGameUrlTag(long j10) {
        return mppokerJNI.GameManager_getExternalMiniGameUrlTag(j10);
    }

    @NonNull
    public static GameItem getGameItem(long j10) {
        return new GameItem(mppokerJNI.GameManager_getGameItem(j10), true);
    }

    public static String getGameTournamentDesc(long j10) {
        return mppokerJNI.GameManager_getGameTournamentDesc(j10);
    }

    public static VectorInt64 getGames() {
        return new VectorInt64(mppokerJNI.GameManager_getGames(), true);
    }

    public static boolean hasOptionalThemes(long j10) {
        return mppokerJNI.GameManager_hasOptionalThemes(j10);
    }

    public static boolean isAddOnOpen(long j10) {
        return mppokerJNI.GameManager_isAddOnOpen(j10);
    }

    public static boolean isAddStackOpen(long j10) {
        return mppokerJNI.GameManager_isAddStackOpen(j10);
    }

    public static boolean isGameItemReady(long j10) {
        return mppokerJNI.GameManager_isGameItemReady(j10);
    }

    public static boolean isInteractive(long j10) {
        return mppokerJNI.GameManager_isInteractive(j10);
    }

    public static boolean isOptionalThemesEnabled(long j10) {
        return mppokerJNI.GameManager_isOptionalThemesEnabled(j10);
    }

    public static boolean isPortraitThemeSupported(@NonNull String str) {
        return mppokerJNI.GameManager_isPortraitThemeSupported(str);
    }

    public static boolean isRebuyOpen(long j10) {
        return mppokerJNI.GameManager_isRebuyOpen(j10);
    }

    public static void rebuy(long j10) {
        mppokerJNI.GameManager_rebuy(j10);
    }

    public static void setSoundVolume(long j10, float f10) {
        mppokerJNI.GameManager_setSoundVolume(j10, f10);
    }

    public static void showTournDealError(long j10, short s10, @NonNull String str, @NonNull String str2) {
        mppokerJNI.GameManager_showTournDealError(j10, s10, str, str2);
    }

    public static void sideGameToggle(long j10) {
        mppokerJNI.GameManager_sideGameToggle(j10);
    }

    protected static long swigRelease(GameManager gameManager) {
        if (gameManager == null) {
            return 0;
        }
        if (gameManager.swigCMemOwn) {
            long j10 = gameManager.swigCPtr;
            gameManager.swigCMemOwn = false;
            gameManager.delete();
            return j10;
        }
        throw new RuntimeException("Cannot release ownership as memory is not owned");
    }

    public synchronized void delete() {
        long j10 = this.swigCPtr;
        if (j10 != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                mppokerJNI.delete_GameManager(j10);
            }
            this.swigCPtr = 0;
        }
    }

    /* access modifiers changed from: protected */
    public void finalize() {
        delete();
    }

    public static class Card {
        protected transient boolean swigCMemOwn;
        private transient long swigCPtr;

        protected Card(long j10, boolean z10) {
            this.swigCMemOwn = z10;
            this.swigCPtr = j10;
        }

        protected static long getCPtr(Card card) {
            if (card == null) {
                return 0;
            }
            return card.swigCPtr;
        }

        protected static long swigRelease(Card card) {
            if (card == null) {
                return 0;
            }
            if (card.swigCMemOwn) {
                long j10 = card.swigCPtr;
                card.swigCMemOwn = false;
                card.delete();
                return j10;
            }
            throw new RuntimeException("Cannot release ownership as memory is not owned");
        }

        public synchronized void delete() {
            long j10 = this.swigCPtr;
            if (j10 != 0) {
                if (this.swigCMemOwn) {
                    this.swigCMemOwn = false;
                    mppokerJNI.delete_GameManager_Card(j10);
                }
                this.swigCPtr = 0;
            }
        }

        /* access modifiers changed from: protected */
        public void finalize() {
            delete();
        }

        @NonNull
        public PKRCardRank getRank() {
            return PKRCardRank.swigToEnum(mppokerJNI.GameManager_Card_rank_get(this.swigCPtr, this));
        }

        public PKRCardState getState() {
            return PKRCardState.swigToEnum(mppokerJNI.GameManager_Card_state_get(this.swigCPtr, this));
        }

        @NonNull
        public PKRCardSuit getSuit() {
            return PKRCardSuit.swigToEnum(mppokerJNI.GameManager_Card_suit_get(this.swigCPtr, this));
        }

        public void setRank(@NonNull PKRCardRank pKRCardRank) {
            mppokerJNI.GameManager_Card_rank_set(this.swigCPtr, this, pKRCardRank.swigValue());
        }

        public void setState(PKRCardState pKRCardState) {
            mppokerJNI.GameManager_Card_state_set(this.swigCPtr, this, pKRCardState.swigValue());
        }

        public void setSuit(@NonNull PKRCardSuit pKRCardSuit) {
            mppokerJNI.GameManager_Card_suit_set(this.swigCPtr, this, pKRCardSuit.swigValue());
        }

        public Card() {
            this(mppokerJNI.new_GameManager_Card(), true);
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
                    mppokerJNI.delete_GameManager_Listener(j10);
                }
                this.swigCPtr = 0;
            }
        }

        /* access modifiers changed from: protected */
        public void finalize() {
            delete();
        }

        public void onExternalMiniGameUrlTagUpdated(long j10) {
            if (getClass() == Listener.class) {
                mppokerJNI.GameManager_Listener_onExternalMiniGameUrlTagUpdated(this.swigCPtr, this, j10);
            } else {
                mppokerJNI.GameManager_Listener_onExternalMiniGameUrlTagUpdatedSwigExplicitListener(this.swigCPtr, this, j10);
            }
        }

        public void onGamblingTestRequested() {
            if (getClass() == Listener.class) {
                mppokerJNI.GameManager_Listener_onGamblingTestRequested(this.swigCPtr, this);
            } else {
                mppokerJNI.GameManager_Listener_onGamblingTestRequestedSwigExplicitListener(this.swigCPtr, this);
            }
        }

        public void onGameActionRequired(long j10, boolean z10) {
            if (getClass() == Listener.class) {
                mppokerJNI.GameManager_Listener_onGameActionRequired(this.swigCPtr, this, j10, z10);
            } else {
                mppokerJNI.GameManager_Listener_onGameActionRequiredSwigExplicitListener(this.swigCPtr, this, j10, z10);
            }
        }

        public void onGameAddOnOpen(long j10, boolean z10) {
            if (getClass() == Listener.class) {
                mppokerJNI.GameManager_Listener_onGameAddOnOpen(this.swigCPtr, this, j10, z10);
            } else {
                mppokerJNI.GameManager_Listener_onGameAddOnOpenSwigExplicitListener(this.swigCPtr, this, j10, z10);
            }
        }

        public void onGameAddStacksOpen(long j10, boolean z10) {
            if (getClass() == Listener.class) {
                mppokerJNI.GameManager_Listener_onGameAddStacksOpen(this.swigCPtr, this, j10, z10);
            } else {
                mppokerJNI.GameManager_Listener_onGameAddStacksOpenSwigExplicitListener(this.swigCPtr, this, j10, z10);
            }
        }

        public void onGameCardsUpdated(long j10, byte b10, VectorGameManagerCard vectorGameManagerCard) {
            if (getClass() == Listener.class) {
                mppokerJNI.GameManager_Listener_onGameCardsUpdated(this.swigCPtr, this, j10, b10, VectorGameManagerCard.getCPtr(vectorGameManagerCard), vectorGameManagerCard);
                return;
            }
            mppokerJNI.GameManager_Listener_onGameCardsUpdatedSwigExplicitListener(this.swigCPtr, this, j10, b10, VectorGameManagerCard.getCPtr(vectorGameManagerCard), vectorGameManagerCard);
        }

        public void onGameClosed(long j10) {
            if (getClass() == Listener.class) {
                mppokerJNI.GameManager_Listener_onGameClosed(this.swigCPtr, this, j10);
            } else {
                mppokerJNI.GameManager_Listener_onGameClosedSwigExplicitListener(this.swigCPtr, this, j10);
            }
        }

        public void onGameHideMessage(long j10, long j11) {
            if (getClass() == Listener.class) {
                mppokerJNI.GameManager_Listener_onGameHideMessage(this.swigCPtr, this, j10, j11);
            } else {
                mppokerJNI.GameManager_Listener_onGameHideMessageSwigExplicitListener(this.swigCPtr, this, j10, j11);
            }
        }

        public void onGameItemUpdated(long j10) {
            if (getClass() == Listener.class) {
                mppokerJNI.GameManager_Listener_onGameItemUpdated(this.swigCPtr, this, j10);
            } else {
                mppokerJNI.GameManager_Listener_onGameItemUpdatedSwigExplicitListener(this.swigCPtr, this, j10);
            }
        }

        public void onGameOptionalThemesUpdated(long j10) {
            if (getClass() == Listener.class) {
                mppokerJNI.GameManager_Listener_onGameOptionalThemesUpdated(this.swigCPtr, this, j10);
            } else {
                mppokerJNI.GameManager_Listener_onGameOptionalThemesUpdatedSwigExplicitListener(this.swigCPtr, this, j10);
            }
        }

        public void onGameRebuyOpen(long j10, boolean z10) {
            if (getClass() == Listener.class) {
                mppokerJNI.GameManager_Listener_onGameRebuyOpen(this.swigCPtr, this, j10, z10);
            } else {
                mppokerJNI.GameManager_Listener_onGameRebuyOpenSwigExplicitListener(this.swigCPtr, this, j10, z10);
            }
        }

        public void onGameShowMessage(long j10, @NonNull Message message) {
            if (getClass() == Listener.class) {
                mppokerJNI.GameManager_Listener_onGameShowMessage(this.swigCPtr, this, j10, Message.getCPtr(message), message);
                return;
            }
            mppokerJNI.GameManager_Listener_onGameShowMessageSwigExplicitListener(this.swigCPtr, this, j10, Message.getCPtr(message), message);
        }

        public void onGameShowdownRound(long j10, boolean z10) {
            if (getClass() == Listener.class) {
                mppokerJNI.GameManager_Listener_onGameShowdownRound(this.swigCPtr, this, j10, z10);
            } else {
                mppokerJNI.GameManager_Listener_onGameShowdownRoundSwigExplicitListener(this.swigCPtr, this, j10, z10);
            }
        }

        public void onGameTableBuyIn(long j10, @NonNull String str, boolean z10) {
            if (getClass() == Listener.class) {
                mppokerJNI.GameManager_Listener_onGameTableBuyIn(this.swigCPtr, this, j10, str, z10);
            } else {
                mppokerJNI.GameManager_Listener_onGameTableBuyInSwigExplicitListener(this.swigCPtr, this, j10, str, z10);
            }
        }

        public void onGameUpdateMessage(long j10, @NonNull Message message) {
            if (getClass() == Listener.class) {
                mppokerJNI.GameManager_Listener_onGameUpdateMessage(this.swigCPtr, this, j10, Message.getCPtr(message), message);
                return;
            }
            mppokerJNI.GameManager_Listener_onGameUpdateMessageSwigExplicitListener(this.swigCPtr, this, j10, Message.getCPtr(message), message);
        }

        public void onGeoLocationSitOut(int i10, @NonNull String str) {
            if (getClass() == Listener.class) {
                mppokerJNI.GameManager_Listener_onGeoLocationSitOut(this.swigCPtr, this, i10, str);
            } else {
                mppokerJNI.GameManager_Listener_onGeoLocationSitOutSwigExplicitListener(this.swigCPtr, this, i10, str);
            }
        }

        public void onLowFPSRequested() {
            if (getClass() == Listener.class) {
                mppokerJNI.GameManager_Listener_onLowFPSRequested(this.swigCPtr, this);
            } else {
                mppokerJNI.GameManager_Listener_onLowFPSRequestedSwigExplicitListener(this.swigCPtr, this);
            }
        }

        public void onResponsibleGamingRequested() {
            if (getClass() == Listener.class) {
                mppokerJNI.GameManager_Listener_onResponsibleGamingRequested(this.swigCPtr, this);
            } else {
                mppokerJNI.GameManager_Listener_onResponsibleGamingRequestedSwigExplicitListener(this.swigCPtr, this);
            }
        }

        public void onSelfExclusionRequested() {
            if (getClass() == Listener.class) {
                mppokerJNI.GameManager_Listener_onSelfExclusionRequested(this.swigCPtr, this);
            } else {
                mppokerJNI.GameManager_Listener_onSelfExclusionRequestedSwigExplicitListener(this.swigCPtr, this);
            }
        }

        public void onSideGameUpdated(long j10, boolean z10, boolean z11, @NonNull String str, @NonNull String str2, PKRSideGameType pKRSideGameType, PKRSideGameStatusType pKRSideGameStatusType) {
            if (getClass() == Listener.class) {
                mppokerJNI.GameManager_Listener_onSideGameUpdated(this.swigCPtr, this, j10, z10, z11, str, str2, pKRSideGameType.swigValue(), pKRSideGameStatusType.swigValue());
                return;
            }
            mppokerJNI.GameManager_Listener_onSideGameUpdatedSwigExplicitListener(this.swigCPtr, this, j10, z10, z11, str, str2, pKRSideGameType.swigValue(), pKRSideGameStatusType.swigValue());
        }

        public void onUserActionReported(long j10, @NonNull String str, @NonNull String str2, @NonNull String str3, long j11) {
            if (getClass() == Listener.class) {
                mppokerJNI.GameManager_Listener_onUserActionReported(this.swigCPtr, this, j10, str, str2, str3, j11);
            } else {
                mppokerJNI.GameManager_Listener_onUserActionReportedSwigExplicitListener(this.swigCPtr, this, j10, str, str2, str3, j11);
            }
        }

        /* access modifiers changed from: protected */
        public void swigDirectorDisconnect() {
            this.swigCMemOwn = false;
            delete();
        }

        public void swigReleaseOwnership() {
            this.swigCMemOwn = false;
            mppokerJNI.GameManager_Listener_change_ownership(this, this.swigCPtr, false);
        }

        public void swigTakeOwnership() {
            this.swigCMemOwn = true;
            mppokerJNI.GameManager_Listener_change_ownership(this, this.swigCPtr, true);
        }

        public Listener() {
            this(mppokerJNI.new_GameManager_Listener(), true);
            mppokerJNI.GameManager_Listener_director_connect(this, this.swigCPtr, true, true);
        }
    }

    public static class Message {
        protected transient boolean swigCMemOwn;
        private transient long swigCPtr;

        protected Message(long j10, boolean z10) {
            this.swigCMemOwn = z10;
            this.swigCPtr = j10;
        }

        protected static long getCPtr(Message message) {
            if (message == null) {
                return 0;
            }
            return message.swigCPtr;
        }

        protected static long swigRelease(Message message) {
            if (message == null) {
                return 0;
            }
            if (message.swigCMemOwn) {
                long j10 = message.swigCPtr;
                message.swigCMemOwn = false;
                message.delete();
                return j10;
            }
            throw new RuntimeException("Cannot release ownership as memory is not owned");
        }

        public synchronized void delete() {
            long j10 = this.swigCPtr;
            if (j10 != 0) {
                if (this.swigCMemOwn) {
                    this.swigCMemOwn = false;
                    mppokerJNI.delete_GameManager_Message(j10);
                }
                this.swigCPtr = 0;
            }
        }

        /* access modifiers changed from: protected */
        public void finalize() {
            delete();
        }

        public VectorMessageAction getActions() {
            long GameManager_Message_actions_get = mppokerJNI.GameManager_Message_actions_get(this.swigCPtr, this);
            if (GameManager_Message_actions_get == 0) {
                return null;
            }
            return new VectorMessageAction(GameManager_Message_actions_get, false);
        }

        public long getExpiresAt() {
            return mppokerJNI.GameManager_Message_expiresAt_get(this.swigCPtr, this);
        }

        public long getMessageId() {
            return mppokerJNI.GameManager_Message_messageId_get(this.swigCPtr, this);
        }

        public VectorString getTexts() {
            long GameManager_Message_texts_get = mppokerJNI.GameManager_Message_texts_get(this.swigCPtr, this);
            if (GameManager_Message_texts_get == 0) {
                return null;
            }
            return new VectorString(GameManager_Message_texts_get, false);
        }

        public long getTournPlace() {
            return mppokerJNI.GameManager_Message_tournPlace_get(this.swigCPtr, this);
        }

        @NonNull
        public PKRMessageType getType() {
            return PKRMessageType.swigToEnum(mppokerJNI.GameManager_Message_type_get(this.swigCPtr, this));
        }

        public void setActions(VectorMessageAction vectorMessageAction) {
            mppokerJNI.GameManager_Message_actions_set(this.swigCPtr, this, VectorMessageAction.getCPtr(vectorMessageAction), vectorMessageAction);
        }

        public void setExpiresAt(long j10) {
            mppokerJNI.GameManager_Message_expiresAt_set(this.swigCPtr, this, j10);
        }

        public void setMessageId(long j10) {
            mppokerJNI.GameManager_Message_messageId_set(this.swigCPtr, this, j10);
        }

        public void setTexts(VectorString vectorString) {
            mppokerJNI.GameManager_Message_texts_set(this.swigCPtr, this, VectorString.getCPtr(vectorString), vectorString);
        }

        public void setTournPlace(long j10) {
            mppokerJNI.GameManager_Message_tournPlace_set(this.swigCPtr, this, j10);
        }

        public void setType(@NonNull PKRMessageType pKRMessageType) {
            mppokerJNI.GameManager_Message_type_set(this.swigCPtr, this, pKRMessageType.swigValue());
        }

        public Message() {
            this(mppokerJNI.new_GameManager_Message(), true);
        }
    }

    public static class MessageAction {
        protected transient boolean swigCMemOwn;
        private transient long swigCPtr;

        protected MessageAction(long j10, boolean z10) {
            this.swigCMemOwn = z10;
            this.swigCPtr = j10;
        }

        protected static long getCPtr(MessageAction messageAction) {
            if (messageAction == null) {
                return 0;
            }
            return messageAction.swigCPtr;
        }

        protected static long swigRelease(MessageAction messageAction) {
            if (messageAction == null) {
                return 0;
            }
            if (messageAction.swigCMemOwn) {
                long j10 = messageAction.swigCPtr;
                messageAction.swigCMemOwn = false;
                messageAction.delete();
                return j10;
            }
            throw new RuntimeException("Cannot release ownership as memory is not owned");
        }

        public synchronized void delete() {
            long j10 = this.swigCPtr;
            if (j10 != 0) {
                if (this.swigCMemOwn) {
                    this.swigCMemOwn = false;
                    mppokerJNI.delete_GameManager_MessageAction(j10);
                }
                this.swigCPtr = 0;
            }
        }

        /* access modifiers changed from: protected */
        public void finalize() {
            delete();
        }

        @NonNull
        public PKRMessageActionType getActionId() {
            return PKRMessageActionType.swigToEnum(mppokerJNI.GameManager_MessageAction_actionId_get(this.swigCPtr, this));
        }

        @NonNull
        public String getTitle() {
            return mppokerJNI.GameManager_MessageAction_title_get(this.swigCPtr, this);
        }

        public void setActionId(@NonNull PKRMessageActionType pKRMessageActionType) {
            mppokerJNI.GameManager_MessageAction_actionId_set(this.swigCPtr, this, pKRMessageActionType.swigValue());
        }

        public void setTitle(@NonNull String str) {
            mppokerJNI.GameManager_MessageAction_title_set(this.swigCPtr, this, str);
        }

        public MessageAction() {
            this(mppokerJNI.new_GameManager_MessageAction(), true);
        }
    }

    public GameManager() {
        this(mppokerJNI.new_GameManager(), true);
    }
}
