package com.pokerstars.mppoker;

import androidx.annotation.NonNull;
import java.math.BigInteger;

public class TournamentProvider {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    protected TournamentProvider(long j10, boolean z10) {
        this.swigCMemOwn = z10;
        this.swigCPtr = j10;
    }

    protected static long getCPtr(TournamentProvider tournamentProvider) {
        if (tournamentProvider == null) {
            return 0;
        }
        return tournamentProvider.swigCPtr;
    }

    protected static long swigRelease(TournamentProvider tournamentProvider) {
        if (tournamentProvider == null) {
            return 0;
        }
        if (tournamentProvider.swigCMemOwn) {
            long j10 = tournamentProvider.swigCPtr;
            tournamentProvider.swigCMemOwn = false;
            tournamentProvider.delete();
            return j10;
        }
        throw new RuntimeException("Cannot release ownership as memory is not owned");
    }

    public synchronized void delete() {
        long j10 = this.swigCPtr;
        if (j10 != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                mppokerJNI.delete_TournamentProvider(j10);
            }
            this.swigCPtr = 0;
        }
    }

    /* access modifiers changed from: protected */
    public void finalize() {
        delete();
    }

    public int getCurrentPlayerIndex() {
        return mppokerJNI.TournamentProvider_getCurrentPlayerIndex(this.swigCPtr, this);
    }

    public VectorTournamentEntry getEntries() {
        return new VectorTournamentEntry(mppokerJNI.TournamentProvider_getEntries(this.swigCPtr, this), true);
    }

    @NonNull
    public Info getInfo() {
        return new Info(mppokerJNI.TournamentProvider_getInfo(this.swigCPtr, this), true);
    }

    public Player getPlayer(long j10) {
        return new Player(mppokerJNI.TournamentProvider_getPlayer(this.swigCPtr, this, j10), true);
    }

    @NonNull
    public PlayerInfo getPlayerInfo() {
        return new PlayerInfo(mppokerJNI.TournamentProvider_getPlayerInfo(this.swigCPtr, this), true);
    }

    public long getPlayerListSize() {
        return mppokerJNI.TournamentProvider_getPlayerListSize(this.swigCPtr, this);
    }

    @NonNull
    public StructureInfo getStructureInfo() {
        return new StructureInfo(mppokerJNI.TournamentProvider_getStructureInfo(this.swigCPtr, this), true);
    }

    public Table getTable(long j10) {
        return new Table(mppokerJNI.TournamentProvider_getTable(this.swigCPtr, this, j10), true);
    }

    public long getTableListSize() {
        return mppokerJNI.TournamentProvider_getTableListSize(this.swigCPtr, this);
    }

    public TablePlayer getTablePlayer(long j10) {
        return new TablePlayer(mppokerJNI.TournamentProvider_getTablePlayer(this.swigCPtr, this, j10), true);
    }

    public long getTablePlayerListSize() {
        return mppokerJNI.TournamentProvider_getTablePlayerListSize(this.swigCPtr, this);
    }

    public boolean isEntriesReady() {
        return mppokerJNI.TournamentProvider_isEntriesReady(this.swigCPtr, this);
    }

    public boolean isInfoReady() {
        return mppokerJNI.TournamentProvider_isInfoReady(this.swigCPtr, this);
    }

    public boolean isPlayerInfoReady() {
        return mppokerJNI.TournamentProvider_isPlayerInfoReady(this.swigCPtr, this);
    }

    public boolean isPlayerListReady() {
        return mppokerJNI.TournamentProvider_isPlayerListReady(this.swigCPtr, this);
    }

    public boolean isStructureInfoReady() {
        return mppokerJNI.TournamentProvider_isStructureInfoReady(this.swigCPtr, this);
    }

    public boolean isTableListReady() {
        return mppokerJNI.TournamentProvider_isTableListReady(this.swigCPtr, this);
    }

    public boolean isTablePlayerListReady() {
        return mppokerJNI.TournamentProvider_isTablePlayerListReady(this.swigCPtr, this);
    }

    public long observeTable(long j10) {
        return mppokerJNI.TournamentProvider_observeTable(this.swigCPtr, this, j10);
    }

    public void onBuyInInfoError(@NonNull Error error) {
        if (getClass() == TournamentProvider.class) {
            mppokerJNI.TournamentProvider_onBuyInInfoError(this.swigCPtr, this, Error.getCPtr(error), error);
            return;
        }
        mppokerJNI.TournamentProvider_onBuyInInfoErrorSwigExplicitTournamentProvider(this.swigCPtr, this, Error.getCPtr(error), error);
    }

    public void onBuyInInfoUpdated(long j10, @NonNull BuyInInfo buyInInfo) {
        if (getClass() == TournamentProvider.class) {
            mppokerJNI.TournamentProvider_onBuyInInfoUpdated(this.swigCPtr, this, j10, BuyInInfo.getCPtr(buyInInfo), buyInInfo);
            return;
        }
        mppokerJNI.TournamentProvider_onBuyInInfoUpdatedSwigExplicitTournamentProvider(this.swigCPtr, this, j10, BuyInInfo.getCPtr(buyInInfo), buyInInfo);
    }

    public void onCurrentPlayerUpdated() {
        if (getClass() == TournamentProvider.class) {
            mppokerJNI.TournamentProvider_onCurrentPlayerUpdated(this.swigCPtr, this);
        } else {
            mppokerJNI.TournamentProvider_onCurrentPlayerUpdatedSwigExplicitTournamentProvider(this.swigCPtr, this);
        }
    }

    public void onEntriesError(@NonNull Error error) {
        if (getClass() == TournamentProvider.class) {
            mppokerJNI.TournamentProvider_onEntriesError(this.swigCPtr, this, Error.getCPtr(error), error);
            return;
        }
        mppokerJNI.TournamentProvider_onEntriesErrorSwigExplicitTournamentProvider(this.swigCPtr, this, Error.getCPtr(error), error);
    }

    public void onEntriesUpdated(long j10) {
        if (getClass() == TournamentProvider.class) {
            mppokerJNI.TournamentProvider_onEntriesUpdated(this.swigCPtr, this, j10);
        } else {
            mppokerJNI.TournamentProvider_onEntriesUpdatedSwigExplicitTournamentProvider(this.swigCPtr, this, j10);
        }
    }

    public void onInfoUpdated() {
        if (getClass() == TournamentProvider.class) {
            mppokerJNI.TournamentProvider_onInfoUpdated(this.swigCPtr, this);
        } else {
            mppokerJNI.TournamentProvider_onInfoUpdatedSwigExplicitTournamentProvider(this.swigCPtr, this);
        }
    }

    public void onObserveTableError(@NonNull Error error) {
        if (getClass() == TournamentProvider.class) {
            mppokerJNI.TournamentProvider_onObserveTableError(this.swigCPtr, this, Error.getCPtr(error), error);
            return;
        }
        mppokerJNI.TournamentProvider_onObserveTableErrorSwigExplicitTournamentProvider(this.swigCPtr, this, Error.getCPtr(error), error);
    }

    public void onPlayerInfoError(@NonNull Error error) {
        if (getClass() == TournamentProvider.class) {
            mppokerJNI.TournamentProvider_onPlayerInfoError(this.swigCPtr, this, Error.getCPtr(error), error);
            return;
        }
        mppokerJNI.TournamentProvider_onPlayerInfoErrorSwigExplicitTournamentProvider(this.swigCPtr, this, Error.getCPtr(error), error);
    }

    public void onPlayerInfoUpdated(long j10) {
        if (getClass() == TournamentProvider.class) {
            mppokerJNI.TournamentProvider_onPlayerInfoUpdated__SWIG_0(this.swigCPtr, this, j10);
        } else {
            mppokerJNI.TournamentProvider_onPlayerInfoUpdatedSwigExplicitTournamentProvider__SWIG_0(this.swigCPtr, this, j10);
        }
    }

    public void onPlayerListUpdated() {
        if (getClass() == TournamentProvider.class) {
            mppokerJNI.TournamentProvider_onPlayerListUpdated(this.swigCPtr, this);
        } else {
            mppokerJNI.TournamentProvider_onPlayerListUpdatedSwigExplicitTournamentProvider(this.swigCPtr, this);
        }
    }

    public void onRegistedIn(long j10, @NonNull String str) {
        if (getClass() == TournamentProvider.class) {
            mppokerJNI.TournamentProvider_onRegistedIn(this.swigCPtr, this, j10, str);
        } else {
            mppokerJNI.TournamentProvider_onRegistedInSwigExplicitTournamentProvider(this.swigCPtr, this, j10, str);
        }
    }

    public void onRegisterInError(@NonNull Error error) {
        if (getClass() == TournamentProvider.class) {
            mppokerJNI.TournamentProvider_onRegisterInError(this.swigCPtr, this, Error.getCPtr(error), error);
            return;
        }
        mppokerJNI.TournamentProvider_onRegisterInErrorSwigExplicitTournamentProvider(this.swigCPtr, this, Error.getCPtr(error), error);
    }

    public void onSitAtTable(long j10) {
        if (getClass() == TournamentProvider.class) {
            mppokerJNI.TournamentProvider_onSitAtTable(this.swigCPtr, this, j10);
        } else {
            mppokerJNI.TournamentProvider_onSitAtTableSwigExplicitTournamentProvider(this.swigCPtr, this, j10);
        }
    }

    public void onSitAtTableError(@NonNull Error error) {
        if (getClass() == TournamentProvider.class) {
            mppokerJNI.TournamentProvider_onSitAtTableError(this.swigCPtr, this, Error.getCPtr(error), error);
            return;
        }
        mppokerJNI.TournamentProvider_onSitAtTableErrorSwigExplicitTournamentProvider(this.swigCPtr, this, Error.getCPtr(error), error);
    }

    public void onStructureInfoUpdated(long j10) {
        if (getClass() == TournamentProvider.class) {
            mppokerJNI.TournamentProvider_onStructureInfoUpdated(this.swigCPtr, this, j10);
        } else {
            mppokerJNI.TournamentProvider_onStructureInfoUpdatedSwigExplicitTournamentProvider(this.swigCPtr, this, j10);
        }
    }

    public void onTableListUpdated() {
        if (getClass() == TournamentProvider.class) {
            mppokerJNI.TournamentProvider_onTableListUpdated(this.swigCPtr, this);
        } else {
            mppokerJNI.TournamentProvider_onTableListUpdatedSwigExplicitTournamentProvider(this.swigCPtr, this);
        }
    }

    public void onTablePlayerListUpdated() {
        if (getClass() == TournamentProvider.class) {
            mppokerJNI.TournamentProvider_onTablePlayerListUpdated(this.swigCPtr, this);
        } else {
            mppokerJNI.TournamentProvider_onTablePlayerListUpdatedSwigExplicitTournamentProvider(this.swigCPtr, this);
        }
    }

    public void onUnregisterError(@NonNull Error error) {
        if (getClass() == TournamentProvider.class) {
            mppokerJNI.TournamentProvider_onUnregisterError(this.swigCPtr, this, Error.getCPtr(error), error);
            return;
        }
        mppokerJNI.TournamentProvider_onUnregisterErrorSwigExplicitTournamentProvider(this.swigCPtr, this, Error.getCPtr(error), error);
    }

    public void onUnregistered(long j10) {
        if (getClass() == TournamentProvider.class) {
            mppokerJNI.TournamentProvider_onUnregistered(this.swigCPtr, this, j10);
        } else {
            mppokerJNI.TournamentProvider_onUnregisteredSwigExplicitTournamentProvider(this.swigCPtr, this, j10);
        }
    }

    public long registerIn(@NonNull String str) {
        return mppokerJNI.TournamentProvider_registerIn(this.swigCPtr, this, str);
    }

    public long requestBuyInInfo() {
        return mppokerJNI.TournamentProvider_requestBuyInInfo(this.swigCPtr, this);
    }

    public long requestBuyInInfoMultiEntry() {
        return mppokerJNI.TournamentProvider_requestBuyInInfoMultiEntry(this.swigCPtr, this);
    }

    public long requestEntries() {
        return mppokerJNI.TournamentProvider_requestEntries(this.swigCPtr, this);
    }

    public long requestPlayerInfo() {
        return mppokerJNI.TournamentProvider_requestPlayerInfo__SWIG_0(this.swigCPtr, this);
    }

    public long requestStructureInfo() {
        return mppokerJNI.TournamentProvider_requestStructureInfo(this.swigCPtr, this);
    }

    public long sitAtTable() {
        return mppokerJNI.TournamentProvider_sitAtTable__SWIG_0(this.swigCPtr, this);
    }

    public void subscribePlayerList(long j10) {
        mppokerJNI.TournamentProvider_subscribePlayerList(this.swigCPtr, this, j10);
    }

    public void subscribeTableList(long j10) {
        mppokerJNI.TournamentProvider_subscribeTableList(this.swigCPtr, this, j10);
    }

    public void subscribeTablePlayerList(long j10, long j11) {
        mppokerJNI.TournamentProvider_subscribeTablePlayerList(this.swigCPtr, this, j10, j11);
    }

    /* access modifiers changed from: protected */
    public void swigDirectorDisconnect() {
        this.swigCMemOwn = false;
        delete();
    }

    public void swigReleaseOwnership() {
        this.swigCMemOwn = false;
        mppokerJNI.TournamentProvider_change_ownership(this, this.swigCPtr, false);
    }

    public void swigTakeOwnership() {
        this.swigCMemOwn = true;
        mppokerJNI.TournamentProvider_change_ownership(this, this.swigCPtr, true);
    }

    public long unregister() {
        return mppokerJNI.TournamentProvider_unregister__SWIG_0(this.swigCPtr, this);
    }

    public void unsubscribePlayerList() {
        mppokerJNI.TournamentProvider_unsubscribePlayerList(this.swigCPtr, this);
    }

    public void unsubscribeTableList() {
        mppokerJNI.TournamentProvider_unsubscribeTableList(this.swigCPtr, this);
    }

    public void unsubscribeTablePlayerList() {
        mppokerJNI.TournamentProvider_unsubscribeTablePlayerList(this.swigCPtr, this);
    }

    public void onPlayerInfoUpdated(long j10, @NonNull PlayerInfo playerInfo) {
        if (getClass() == TournamentProvider.class) {
            mppokerJNI.TournamentProvider_onPlayerInfoUpdated__SWIG_1(this.swigCPtr, this, j10, PlayerInfo.getCPtr(playerInfo), playerInfo);
            return;
        }
        mppokerJNI.TournamentProvider_onPlayerInfoUpdatedSwigExplicitTournamentProvider__SWIG_1(this.swigCPtr, this, j10, PlayerInfo.getCPtr(playerInfo), playerInfo);
    }

    public long requestPlayerInfo(BigInteger bigInteger) {
        return mppokerJNI.TournamentProvider_requestPlayerInfo__SWIG_1(this.swigCPtr, this, bigInteger);
    }

    public long sitAtTable(BigInteger bigInteger) {
        return mppokerJNI.TournamentProvider_sitAtTable__SWIG_1(this.swigCPtr, this, bigInteger);
    }

    public long unregister(BigInteger bigInteger) {
        return mppokerJNI.TournamentProvider_unregister__SWIG_1(this.swigCPtr, this, bigInteger);
    }

    public static class BubbleRule {
        protected transient boolean swigCMemOwn;
        private transient long swigCPtr;

        protected BubbleRule(long j10, boolean z10) {
            this.swigCMemOwn = z10;
            this.swigCPtr = j10;
        }

        protected static long getCPtr(BubbleRule bubbleRule) {
            if (bubbleRule == null) {
                return 0;
            }
            return bubbleRule.swigCPtr;
        }

        protected static long swigRelease(BubbleRule bubbleRule) {
            if (bubbleRule == null) {
                return 0;
            }
            if (bubbleRule.swigCMemOwn) {
                long j10 = bubbleRule.swigCPtr;
                bubbleRule.swigCMemOwn = false;
                bubbleRule.delete();
                return j10;
            }
            throw new RuntimeException("Cannot release ownership as memory is not owned");
        }

        public synchronized void delete() {
            long j10 = this.swigCPtr;
            if (j10 != 0) {
                if (this.swigCMemOwn) {
                    this.swigCMemOwn = false;
                    mppokerJNI.delete_TournamentProvider_BubbleRule(j10);
                }
                this.swigCPtr = 0;
            }
        }

        /* access modifiers changed from: protected */
        public void finalize() {
            delete();
        }

        public long getThreshold() {
            return mppokerJNI.TournamentProvider_BubbleRule_threshold_get(this.swigCPtr, this);
        }

        public VectorUInt32 getTimings() {
            long TournamentProvider_BubbleRule_timings_get = mppokerJNI.TournamentProvider_BubbleRule_timings_get(this.swigCPtr, this);
            if (TournamentProvider_BubbleRule_timings_get == 0) {
                return null;
            }
            return new VectorUInt32(TournamentProvider_BubbleRule_timings_get, false);
        }

        @NonNull
        public PKRBlindLevelIntervalRuleType getType() {
            return PKRBlindLevelIntervalRuleType.swigToEnum(mppokerJNI.TournamentProvider_BubbleRule_type_get(this.swigCPtr, this));
        }

        public void setThreshold(long j10) {
            mppokerJNI.TournamentProvider_BubbleRule_threshold_set(this.swigCPtr, this, j10);
        }

        public void setTimings(VectorUInt32 vectorUInt32) {
            mppokerJNI.TournamentProvider_BubbleRule_timings_set(this.swigCPtr, this, VectorUInt32.getCPtr(vectorUInt32), vectorUInt32);
        }

        public void setType(@NonNull PKRBlindLevelIntervalRuleType pKRBlindLevelIntervalRuleType) {
            mppokerJNI.TournamentProvider_BubbleRule_type_set(this.swigCPtr, this, pKRBlindLevelIntervalRuleType.swigValue());
        }

        public BubbleRule() {
            this(mppokerJNI.new_TournamentProvider_BubbleRule(), true);
        }
    }

    public static class BuyInInfo {
        protected transient boolean swigCMemOwn;
        private transient long swigCPtr;

        protected BuyInInfo(long j10, boolean z10) {
            this.swigCMemOwn = z10;
            this.swigCPtr = j10;
        }

        protected static long getCPtr(BuyInInfo buyInInfo) {
            if (buyInInfo == null) {
                return 0;
            }
            return buyInInfo.swigCPtr;
        }

        protected static long swigRelease(BuyInInfo buyInInfo) {
            if (buyInInfo == null) {
                return 0;
            }
            if (buyInInfo.swigCMemOwn) {
                long j10 = buyInInfo.swigCPtr;
                buyInInfo.swigCMemOwn = false;
                buyInInfo.delete();
                return j10;
            }
            throw new RuntimeException("Cannot release ownership as memory is not owned");
        }

        public synchronized void delete() {
            long j10 = this.swigCPtr;
            if (j10 != 0) {
                if (this.swigCMemOwn) {
                    this.swigCMemOwn = false;
                    mppokerJNI.delete_TournamentProvider_BuyInInfo(j10);
                }
                this.swigCPtr = 0;
            }
        }

        /* access modifiers changed from: protected */
        public void finalize() {
            delete();
        }

        public long getAvailChips() {
            return mppokerJNI.TournamentProvider_BuyInInfo_availChips_get(this.swigCPtr, this);
        }

        public VectorCurrencyBalance getBalances() {
            long TournamentProvider_BuyInInfo_balances_get = mppokerJNI.TournamentProvider_BuyInInfo_balances_get(this.swigCPtr, this);
            if (TournamentProvider_BuyInInfo_balances_get == 0) {
                return null;
            }
            return new VectorCurrencyBalance(TournamentProvider_BuyInInfo_balances_get, false);
        }

        public PKRBuyInMoneyInfo getBuyInMoneyInfo() {
            return PKRBuyInMoneyInfo.swigToEnum(mppokerJNI.TournamentProvider_BuyInInfo_buyInMoneyInfo_get(this.swigCPtr, this));
        }

        public boolean getHasTicket() {
            return mppokerJNI.TournamentProvider_BuyInInfo_hasTicket_get(this.swigCPtr, this);
        }

        public boolean getLimitImposed() {
            return mppokerJNI.TournamentProvider_BuyInInfo_limitImposed_get(this.swigCPtr, this);
        }

        public boolean getNeedTicket() {
            return mppokerJNI.TournamentProvider_BuyInInfo_needTicket_get(this.swigCPtr, this);
        }

        @NonNull
        public String getPreRegMessage() {
            return mppokerJNI.TournamentProvider_BuyInInfo_preRegMessage_get(this.swigCPtr, this);
        }

        public int getSpendAmount() {
            return mppokerJNI.TournamentProvider_BuyInInfo_spendAmount_get(this.swigCPtr, this);
        }

        public int getSpendLimit() {
            return mppokerJNI.TournamentProvider_BuyInInfo_spendLimit_get(this.swigCPtr, this);
        }

        public int getTMoneyBalance() {
            return mppokerJNI.TournamentProvider_BuyInInfo_tMoneyBalance_get(this.swigCPtr, this);
        }

        public void setAvailChips(long j10) {
            mppokerJNI.TournamentProvider_BuyInInfo_availChips_set(this.swigCPtr, this, j10);
        }

        public void setBalances(VectorCurrencyBalance vectorCurrencyBalance) {
            mppokerJNI.TournamentProvider_BuyInInfo_balances_set(this.swigCPtr, this, VectorCurrencyBalance.getCPtr(vectorCurrencyBalance), vectorCurrencyBalance);
        }

        public void setBuyInMoneyInfo(PKRBuyInMoneyInfo pKRBuyInMoneyInfo) {
            mppokerJNI.TournamentProvider_BuyInInfo_buyInMoneyInfo_set(this.swigCPtr, this, pKRBuyInMoneyInfo.swigValue());
        }

        public void setHasTicket(boolean z10) {
            mppokerJNI.TournamentProvider_BuyInInfo_hasTicket_set(this.swigCPtr, this, z10);
        }

        public void setLimitImposed(boolean z10) {
            mppokerJNI.TournamentProvider_BuyInInfo_limitImposed_set(this.swigCPtr, this, z10);
        }

        public void setNeedTicket(boolean z10) {
            mppokerJNI.TournamentProvider_BuyInInfo_needTicket_set(this.swigCPtr, this, z10);
        }

        public void setPreRegMessage(@NonNull String str) {
            mppokerJNI.TournamentProvider_BuyInInfo_preRegMessage_set(this.swigCPtr, this, str);
        }

        public void setSpendAmount(int i10) {
            mppokerJNI.TournamentProvider_BuyInInfo_spendAmount_set(this.swigCPtr, this, i10);
        }

        public void setSpendLimit(int i10) {
            mppokerJNI.TournamentProvider_BuyInInfo_spendLimit_set(this.swigCPtr, this, i10);
        }

        public void setTMoneyBalance(int i10) {
            mppokerJNI.TournamentProvider_BuyInInfo_tMoneyBalance_set(this.swigCPtr, this, i10);
        }

        public BuyInInfo() {
            this(mppokerJNI.new_TournamentProvider_BuyInInfo(), true);
        }
    }

    public static class Entry {
        protected transient boolean swigCMemOwn;
        private transient long swigCPtr;

        protected Entry(long j10, boolean z10) {
            this.swigCMemOwn = z10;
            this.swigCPtr = j10;
        }

        protected static long getCPtr(Entry entry) {
            if (entry == null) {
                return 0;
            }
            return entry.swigCPtr;
        }

        protected static long swigRelease(Entry entry) {
            if (entry == null) {
                return 0;
            }
            if (entry.swigCMemOwn) {
                long j10 = entry.swigCPtr;
                entry.swigCMemOwn = false;
                entry.delete();
                return j10;
            }
            throw new RuntimeException("Cannot release ownership as memory is not owned");
        }

        public synchronized void delete() {
            long j10 = this.swigCPtr;
            if (j10 != 0) {
                if (this.swigCMemOwn) {
                    this.swigCMemOwn = false;
                    mppokerJNI.delete_TournamentProvider_Entry(j10);
                }
                this.swigCPtr = 0;
            }
        }

        /* access modifiers changed from: protected */
        public void finalize() {
            delete();
        }

        public BigInteger getEntryId() {
            return mppokerJNI.TournamentProvider_Entry_entryId_get(this.swigCPtr, this);
        }

        public void setEntryId(BigInteger bigInteger) {
            mppokerJNI.TournamentProvider_Entry_entryId_set(this.swigCPtr, this, bigInteger);
        }

        public Entry() {
            this(mppokerJNI.new_TournamentProvider_Entry(), true);
        }
    }

    public static class Info {
        protected transient boolean swigCMemOwn;
        private transient long swigCPtr;

        protected Info(long j10, boolean z10) {
            this.swigCMemOwn = z10;
            this.swigCPtr = j10;
        }

        protected static long getCPtr(Info info) {
            if (info == null) {
                return 0;
            }
            return info.swigCPtr;
        }

        protected static long swigRelease(Info info) {
            if (info == null) {
                return 0;
            }
            if (info.swigCMemOwn) {
                long j10 = info.swigCPtr;
                info.swigCMemOwn = false;
                info.delete();
                return j10;
            }
            throw new RuntimeException("Cannot release ownership as memory is not owned");
        }

        public synchronized void delete() {
            long j10 = this.swigCPtr;
            if (j10 != 0) {
                if (this.swigCMemOwn) {
                    this.swigCMemOwn = false;
                    mppokerJNI.delete_TournamentProvider_Info(j10);
                }
                this.swigCPtr = 0;
            }
        }

        /* access modifiers changed from: protected */
        public void finalize() {
            delete();
        }

        public long getAnte() {
            return mppokerJNI.TournamentProvider_Info_ante_get(this.swigCPtr, this);
        }

        public long getAnteNext() {
            return mppokerJNI.TournamentProvider_Info_anteNext_get(this.swigCPtr, this);
        }

        public boolean getAreAwardsFinal() {
            return mppokerJNI.TournamentProvider_Info_areAwardsFinal_get(this.swigCPtr, this);
        }

        public long getAvgStack() {
            return mppokerJNI.TournamentProvider_Info_avgStack_get(this.swigCPtr, this);
        }

        @NonNull
        public PKRAwardScheme getAwardScheme() {
            return PKRAwardScheme.swigToEnum(mppokerJNI.TournamentProvider_Info_awardScheme_get(this.swigCPtr, this));
        }

        public VectorTournAward getAwards() {
            long TournamentProvider_Info_awards_get = mppokerJNI.TournamentProvider_Info_awards_get(this.swigCPtr, this);
            if (TournamentProvider_Info_awards_get == 0) {
                return null;
            }
            return new VectorTournAward(TournamentProvider_Info_awards_get, false);
        }

        public boolean getBlitzMode() {
            return mppokerJNI.TournamentProvider_Info_blitzMode_get(this.swigCPtr, this);
        }

        public long getBlitzNormalDealingThreshold() {
            return mppokerJNI.TournamentProvider_Info_blitzNormalDealingThreshold_get(this.swigCPtr, this);
        }

        public long getBounty() {
            return mppokerJNI.TournamentProvider_Info_bounty_get(this.swigCPtr, this);
        }

        public long getBountyPrizePool() {
            return mppokerJNI.TournamentProvider_Info_bountyPrizePool_get(this.swigCPtr, this);
        }

        @NonNull
        public PKRBreakType getBreakType() {
            return PKRBreakType.swigToEnum(mppokerJNI.TournamentProvider_Info_breakType_get(this.swigCPtr, this));
        }

        public long getBringInNext() {
            return mppokerJNI.TournamentProvider_Info_bringInNext_get(this.swigCPtr, this);
        }

        public long getBringin() {
            return mppokerJNI.TournamentProvider_Info_bringin_get(this.swigCPtr, this);
        }

        @NonNull
        public PKRBubbleRuleIntervalType getBubbleRuleIntervalType() {
            return PKRBubbleRuleIntervalType.swigToEnum(mppokerJNI.TournamentProvider_Info_bubbleRuleIntervalType_get(this.swigCPtr, this));
        }

        public long getBuyIn() {
            return mppokerJNI.TournamentProvider_Info_buyIn_get(this.swigCPtr, this);
        }

        public boolean getCanRegister() {
            return mppokerJNI.TournamentProvider_Info_canRegister_get(this.swigCPtr, this);
        }

        public short getCurrBlindsLevel() {
            return mppokerJNI.TournamentProvider_Info_currBlindsLevel_get(this.swigCPtr, this);
        }

        public long getCurrPlayers() {
            return mppokerJNI.TournamentProvider_Info_currPlayers_get(this.swigCPtr, this);
        }

        @NonNull
        public String getCurrency() {
            return mppokerJNI.TournamentProvider_Info_currency_get(this.swigCPtr, this);
        }

        public long getCurrentBreakStop() {
            return mppokerJNI.TournamentProvider_Info_currentBreakStop_get(this.swigCPtr, this);
        }

        @NonNull
        public String getCustomSpeedName() {
            return mppokerJNI.TournamentProvider_Info_customSpeedName_get(this.swigCPtr, this);
        }

        @NonNull
        public String getDescrMessage() {
            return mppokerJNI.TournamentProvider_Info_descrMessage_get(this.swigCPtr, this);
        }

        public long getEntrants() {
            return mppokerJNI.TournamentProvider_Info_entrants_get(this.swigCPtr, this);
        }

        public long getFinishedTime() {
            return mppokerJNI.TournamentProvider_Info_finishedTime_get(this.swigCPtr, this);
        }

        public long getFlightAlreadyPaid() {
            return mppokerJNI.TournamentProvider_Info_flightAlreadyPaid_get(this.swigCPtr, this);
        }

        public long getFppBuyIn() {
            return mppokerJNI.TournamentProvider_Info_fppBuyIn_get(this.swigCPtr, this);
        }

        public PKRGameType getGameType() {
            return PKRGameType.swigToEnum(mppokerJNI.TournamentProvider_Info_gameType_get(this.swigCPtr, this));
        }

        @NonNull
        public String getGameTypeName() {
            return mppokerJNI.TournamentProvider_Info_gameTypeName_get(this.swigCPtr, this);
        }

        public long getGuaranteedPrizePool() {
            return mppokerJNI.TournamentProvider_Info_guaranteedPrizePool_get(this.swigCPtr, this);
        }

        @NonNull
        public PKRHandType getHandType() {
            return PKRHandType.swigToEnum(mppokerJNI.TournamentProvider_Info_handType_get(this.swigCPtr, this));
        }

        public boolean getHasNextBlindsLevel() {
            return mppokerJNI.TournamentProvider_Info_hasNextBlindsLevel_get(this.swigCPtr, this);
        }

        public long getHiBet() {
            return mppokerJNI.TournamentProvider_Info_hiBet_get(this.swigCPtr, this);
        }

        public long getHighBetNext() {
            return mppokerJNI.TournamentProvider_Info_highBetNext_get(this.swigCPtr, this);
        }

        public long getInitChips() {
            return mppokerJNI.TournamentProvider_Info_initChips_get(this.swigCPtr, this);
        }

        public boolean getIsButtonBlind() {
            return mppokerJNI.TournamentProvider_Info_isButtonBlind_get(this.swigCPtr, this);
        }

        public boolean getIsHiLo() {
            return mppokerJNI.TournamentProvider_Info_isHiLo_get(this.swigCPtr, this);
        }

        public boolean getIsLateRegistrationOpen() {
            return mppokerJNI.TournamentProvider_Info_isLateRegistrationOpen_get(this.swigCPtr, this);
        }

        public boolean getIsPhaseFlightFinal() {
            return mppokerJNI.TournamentProvider_Info_isPhaseFlightFinal_get(this.swigCPtr, this);
        }

        public boolean getIsPlayMoney() {
            return mppokerJNI.TournamentProvider_Info_isPlayMoney_get(this.swigCPtr, this);
        }

        public boolean getIsPwdProtected() {
            return mppokerJNI.TournamentProvider_Info_isPwdProtected_get(this.swigCPtr, this);
        }

        public boolean getIsReentryOpen() {
            return mppokerJNI.TournamentProvider_Info_isReentryOpen_get(this.swigCPtr, this);
        }

        public boolean getIsRestricted() {
            return mppokerJNI.TournamentProvider_Info_isRestricted_get(this.swigCPtr, this);
        }

        public boolean getIsUserRegistered() {
            return mppokerJNI.TournamentProvider_Info_isUserRegistered_get(this.swigCPtr, this);
        }

        public int getLateRegDelta() {
            return mppokerJNI.TournamentProvider_Info_lateRegDelta_get(this.swigCPtr, this);
        }

        public long getLateRegEnds() {
            return mppokerJNI.TournamentProvider_Info_lateRegEnds_get(this.swigCPtr, this);
        }

        public long getLoBet() {
            return mppokerJNI.TournamentProvider_Info_loBet_get(this.swigCPtr, this);
        }

        public long getLowBetNext() {
            return mppokerJNI.TournamentProvider_Info_lowBetNext_get(this.swigCPtr, this);
        }

        public long getMaxBounty() {
            return mppokerJNI.TournamentProvider_Info_maxBounty_get(this.swigCPtr, this);
        }

        public long getMaxChips() {
            return mppokerJNI.TournamentProvider_Info_maxChips_get(this.swigCPtr, this);
        }

        public short getMaxPerTable() {
            return mppokerJNI.TournamentProvider_Info_maxPerTable_get(this.swigCPtr, this);
        }

        public long getMaxPlayers() {
            return mppokerJNI.TournamentProvider_Info_maxPlayers_get(this.swigCPtr, this);
        }

        public long getMaxStack() {
            return mppokerJNI.TournamentProvider_Info_maxStack_get(this.swigCPtr, this);
        }

        public long getMinPlayers() {
            return mppokerJNI.TournamentProvider_Info_minPlayers_get(this.swigCPtr, this);
        }

        public long getMinStack() {
            return mppokerJNI.TournamentProvider_Info_minStack_get(this.swigCPtr, this);
        }

        @NonNull
        public String getMobileName() {
            return mppokerJNI.TournamentProvider_Info_mobileName_get(this.swigCPtr, this);
        }

        public VectorMultidayTourn getMultidayDayInfo() {
            long TournamentProvider_Info_multidayDayInfo_get = mppokerJNI.TournamentProvider_Info_multidayDayInfo_get(this.swigCPtr, this);
            if (TournamentProvider_Info_multidayDayInfo_get == 0) {
                return null;
            }
            return new VectorMultidayTourn(TournamentProvider_Info_multidayDayInfo_get, false);
        }

        public int getMultidayIndex() {
            return mppokerJNI.TournamentProvider_Info_multidayIndex_get(this.swigCPtr, this);
        }

        public int getMysteryBountyParam() {
            return mppokerJNI.TournamentProvider_Info_mysteryBountyParam_get(this.swigCPtr, this);
        }

        public PKRMysteryBountyType getMysteryBountyType() {
            return PKRMysteryBountyType.swigToEnum(mppokerJNI.TournamentProvider_Info_mysteryBountyType_get(this.swigCPtr, this));
        }

        @NonNull
        public String getName() {
            return mppokerJNI.TournamentProvider_Info_name_get(this.swigCPtr, this);
        }

        public long getNextBreak() {
            return mppokerJNI.TournamentProvider_Info_nextBreak_get(this.swigCPtr, this);
        }

        public long getNextLevelStart() {
            return mppokerJNI.TournamentProvider_Info_nextLevelStart_get(this.swigCPtr, this);
        }

        public int getNumAddons() {
            return mppokerJNI.TournamentProvider_Info_numAddons_get(this.swigCPtr, this);
        }

        public int getNumRebuys() {
            return mppokerJNI.TournamentProvider_Info_numRebuys_get(this.swigCPtr, this);
        }

        @NonNull
        public PKRPotStructure getPotStructure() {
            return PKRPotStructure.swigToEnum(mppokerJNI.TournamentProvider_Info_potStructure_get(this.swigCPtr, this));
        }

        public long getPrizePool() {
            return mppokerJNI.TournamentProvider_Info_prizePool_get(this.swigCPtr, this);
        }

        @NonNull
        public PKRPrizeUnit getPrizeUnit() {
            return PKRPrizeUnit.swigToEnum(mppokerJNI.TournamentProvider_Info_prizeUnit_get(this.swigCPtr, this));
        }

        public short getProgressiveKnockout() {
            return mppokerJNI.TournamentProvider_Info_progressiveKnockout_get(this.swigCPtr, this);
        }

        public long getRake() {
            return mppokerJNI.TournamentProvider_Info_rake_get(this.swigCPtr, this);
        }

        public int getReEntryAllowed() {
            return mppokerJNI.TournamentProvider_Info_reEntryAllowed_get(this.swigCPtr, this);
        }

        public int getReentryDelta() {
            return mppokerJNI.TournamentProvider_Info_reentryDelta_get(this.swigCPtr, this);
        }

        public long getReentryEnds() {
            return mppokerJNI.TournamentProvider_Info_reentryEnds_get(this.swigCPtr, this);
        }

        public long getRegStarts() {
            return mppokerJNI.TournamentProvider_Info_regStarts_get(this.swigCPtr, this);
        }

        public int getSatelliteCount() {
            return mppokerJNI.TournamentProvider_Info_satelliteCount_get(this.swigCPtr, this);
        }

        public BigInteger getSatelliteTargetId() {
            return mppokerJNI.TournamentProvider_Info_satelliteTargetId_get(this.swigCPtr, this);
        }

        @NonNull
        public String getSatelliteTargetName() {
            return mppokerJNI.TournamentProvider_Info_satelliteTargetName_get(this.swigCPtr, this);
        }

        public long getSmallBlind() {
            return mppokerJNI.TournamentProvider_Info_smallBlind_get(this.swigCPtr, this);
        }

        public long getSmallBlindNext() {
            return mppokerJNI.TournamentProvider_Info_smallBlindNext_get(this.swigCPtr, this);
        }

        public NGTournSpeedTypes getSpeed() {
            return NGTournSpeedTypes.swigToEnum(mppokerJNI.TournamentProvider_Info_speed_get(this.swigCPtr, this));
        }

        public int getStartDelayMinutes() {
            return mppokerJNI.TournamentProvider_Info_startDelayMinutes_get(this.swigCPtr, this);
        }

        public long getStartTime() {
            return mppokerJNI.TournamentProvider_Info_startTime_get(this.swigCPtr, this);
        }

        public long getTargetTournEntryNum() {
            return mppokerJNI.TournamentProvider_Info_targetTournEntryNum_get(this.swigCPtr, this);
        }

        public VectorString getTicketNames() {
            long TournamentProvider_Info_ticketNames_get = mppokerJNI.TournamentProvider_Info_ticketNames_get(this.swigCPtr, this);
            if (TournamentProvider_Info_ticketNames_get == 0) {
                return null;
            }
            return new VectorString(TournamentProvider_Info_ticketNames_get, false);
        }

        public long getTimeBank() {
            return mppokerJNI.TournamentProvider_Info_timeBank_get(this.swigCPtr, this);
        }

        public int getTimedTournLevelsOrMinutes() {
            return mppokerJNI.TournamentProvider_Info_timedTournLevelsOrMinutes_get(this.swigCPtr, this);
        }

        @NonNull
        public PKRTimedTournPayoutStructure getTimedTournPayoutStructure() {
            return PKRTimedTournPayoutStructure.swigToEnum(mppokerJNI.TournamentProvider_Info_timedTournPayoutStructure_get(this.swigCPtr, this));
        }

        public short getTimedTournPlayersPercent() {
            return mppokerJNI.TournamentProvider_Info_timedTournPlayersPercent_get(this.swigCPtr, this);
        }

        public long getTimedTournPlayersThreshold() {
            return mppokerJNI.TournamentProvider_Info_timedTournPlayersThreshold_get(this.swigCPtr, this);
        }

        @NonNull
        public PKRTimedTournType getTimedTournType() {
            return PKRTimedTournType.swigToEnum(mppokerJNI.TournamentProvider_Info_timedTournType_get(this.swigCPtr, this));
        }

        public long getTotalAddons() {
            return mppokerJNI.TournamentProvider_Info_totalAddons_get(this.swigCPtr, this);
        }

        public long getTotalDays() {
            return mppokerJNI.TournamentProvider_Info_totalDays_get(this.swigCPtr, this);
        }

        public long getTotalRebuys() {
            return mppokerJNI.TournamentProvider_Info_totalRebuys_get(this.swigCPtr, this);
        }

        public long getTotalReentries() {
            return mppokerJNI.TournamentProvider_Info_totalReentries_get(this.swigCPtr, this);
        }

        @NonNull
        public PKRTournGroupTypes getTournGroup() {
            return PKRTournGroupTypes.swigToEnum(mppokerJNI.TournamentProvider_Info_tournGroup_get(this.swigCPtr, this));
        }

        @NonNull
        public PKRTournStatus getTournStatus() {
            return PKRTournStatus.swigToEnum(mppokerJNI.TournamentProvider_Info_tournStatus_get(this.swigCPtr, this));
        }

        public long getTournVariantFlags() {
            return mppokerJNI.TournamentProvider_Info_tournVariantFlags_get(this.swigCPtr, this);
        }

        public BigInteger getTournamentId() {
            return mppokerJNI.TournamentProvider_Info_tournamentId_get(this.swigCPtr, this);
        }

        public boolean getUserCanSitAtTable() {
            return mppokerJNI.TournamentProvider_Info_userCanSitAtTable_get(this.swigCPtr, this);
        }

        public boolean getUserCanUnregister() {
            return mppokerJNI.TournamentProvider_Info_userCanUnregister_get(this.swigCPtr, this);
        }

        public void setAnte(long j10) {
            mppokerJNI.TournamentProvider_Info_ante_set(this.swigCPtr, this, j10);
        }

        public void setAnteNext(long j10) {
            mppokerJNI.TournamentProvider_Info_anteNext_set(this.swigCPtr, this, j10);
        }

        public void setAreAwardsFinal(boolean z10) {
            mppokerJNI.TournamentProvider_Info_areAwardsFinal_set(this.swigCPtr, this, z10);
        }

        public void setAvgStack(long j10) {
            mppokerJNI.TournamentProvider_Info_avgStack_set(this.swigCPtr, this, j10);
        }

        public void setAwardScheme(@NonNull PKRAwardScheme pKRAwardScheme) {
            mppokerJNI.TournamentProvider_Info_awardScheme_set(this.swigCPtr, this, pKRAwardScheme.swigValue());
        }

        public void setAwards(VectorTournAward vectorTournAward) {
            mppokerJNI.TournamentProvider_Info_awards_set(this.swigCPtr, this, VectorTournAward.getCPtr(vectorTournAward), vectorTournAward);
        }

        public void setBlitzMode(boolean z10) {
            mppokerJNI.TournamentProvider_Info_blitzMode_set(this.swigCPtr, this, z10);
        }

        public void setBlitzNormalDealingThreshold(long j10) {
            mppokerJNI.TournamentProvider_Info_blitzNormalDealingThreshold_set(this.swigCPtr, this, j10);
        }

        public void setBounty(long j10) {
            mppokerJNI.TournamentProvider_Info_bounty_set(this.swigCPtr, this, j10);
        }

        public void setBountyPrizePool(long j10) {
            mppokerJNI.TournamentProvider_Info_bountyPrizePool_set(this.swigCPtr, this, j10);
        }

        public void setBreakType(@NonNull PKRBreakType pKRBreakType) {
            mppokerJNI.TournamentProvider_Info_breakType_set(this.swigCPtr, this, pKRBreakType.swigValue());
        }

        public void setBringInNext(long j10) {
            mppokerJNI.TournamentProvider_Info_bringInNext_set(this.swigCPtr, this, j10);
        }

        public void setBringin(long j10) {
            mppokerJNI.TournamentProvider_Info_bringin_set(this.swigCPtr, this, j10);
        }

        public void setBubbleRuleIntervalType(@NonNull PKRBubbleRuleIntervalType pKRBubbleRuleIntervalType) {
            mppokerJNI.TournamentProvider_Info_bubbleRuleIntervalType_set(this.swigCPtr, this, pKRBubbleRuleIntervalType.swigValue());
        }

        public void setBuyIn(long j10) {
            mppokerJNI.TournamentProvider_Info_buyIn_set(this.swigCPtr, this, j10);
        }

        public void setCanRegister(boolean z10) {
            mppokerJNI.TournamentProvider_Info_canRegister_set(this.swigCPtr, this, z10);
        }

        public void setCurrBlindsLevel(short s10) {
            mppokerJNI.TournamentProvider_Info_currBlindsLevel_set(this.swigCPtr, this, s10);
        }

        public void setCurrPlayers(long j10) {
            mppokerJNI.TournamentProvider_Info_currPlayers_set(this.swigCPtr, this, j10);
        }

        public void setCurrency(@NonNull String str) {
            mppokerJNI.TournamentProvider_Info_currency_set(this.swigCPtr, this, str);
        }

        public void setCurrentBreakStop(long j10) {
            mppokerJNI.TournamentProvider_Info_currentBreakStop_set(this.swigCPtr, this, j10);
        }

        public void setCustomSpeedName(@NonNull String str) {
            mppokerJNI.TournamentProvider_Info_customSpeedName_set(this.swigCPtr, this, str);
        }

        public void setDescrMessage(@NonNull String str) {
            mppokerJNI.TournamentProvider_Info_descrMessage_set(this.swigCPtr, this, str);
        }

        public void setEntrants(long j10) {
            mppokerJNI.TournamentProvider_Info_entrants_set(this.swigCPtr, this, j10);
        }

        public void setFinishedTime(long j10) {
            mppokerJNI.TournamentProvider_Info_finishedTime_set(this.swigCPtr, this, j10);
        }

        public void setFlightAlreadyPaid(long j10) {
            mppokerJNI.TournamentProvider_Info_flightAlreadyPaid_set(this.swigCPtr, this, j10);
        }

        public void setFppBuyIn(long j10) {
            mppokerJNI.TournamentProvider_Info_fppBuyIn_set(this.swigCPtr, this, j10);
        }

        public void setGameType(PKRGameType pKRGameType) {
            mppokerJNI.TournamentProvider_Info_gameType_set(this.swigCPtr, this, pKRGameType.swigValue());
        }

        public void setGameTypeName(@NonNull String str) {
            mppokerJNI.TournamentProvider_Info_gameTypeName_set(this.swigCPtr, this, str);
        }

        public void setGuaranteedPrizePool(long j10) {
            mppokerJNI.TournamentProvider_Info_guaranteedPrizePool_set(this.swigCPtr, this, j10);
        }

        public void setHandType(@NonNull PKRHandType pKRHandType) {
            mppokerJNI.TournamentProvider_Info_handType_set(this.swigCPtr, this, pKRHandType.swigValue());
        }

        public void setHasNextBlindsLevel(boolean z10) {
            mppokerJNI.TournamentProvider_Info_hasNextBlindsLevel_set(this.swigCPtr, this, z10);
        }

        public void setHiBet(long j10) {
            mppokerJNI.TournamentProvider_Info_hiBet_set(this.swigCPtr, this, j10);
        }

        public void setHighBetNext(long j10) {
            mppokerJNI.TournamentProvider_Info_highBetNext_set(this.swigCPtr, this, j10);
        }

        public void setInitChips(long j10) {
            mppokerJNI.TournamentProvider_Info_initChips_set(this.swigCPtr, this, j10);
        }

        public void setIsButtonBlind(boolean z10) {
            mppokerJNI.TournamentProvider_Info_isButtonBlind_set(this.swigCPtr, this, z10);
        }

        public void setIsHiLo(boolean z10) {
            mppokerJNI.TournamentProvider_Info_isHiLo_set(this.swigCPtr, this, z10);
        }

        public void setIsLateRegistrationOpen(boolean z10) {
            mppokerJNI.TournamentProvider_Info_isLateRegistrationOpen_set(this.swigCPtr, this, z10);
        }

        public void setIsPhaseFlightFinal(boolean z10) {
            mppokerJNI.TournamentProvider_Info_isPhaseFlightFinal_set(this.swigCPtr, this, z10);
        }

        public void setIsPlayMoney(boolean z10) {
            mppokerJNI.TournamentProvider_Info_isPlayMoney_set(this.swigCPtr, this, z10);
        }

        public void setIsPwdProtected(boolean z10) {
            mppokerJNI.TournamentProvider_Info_isPwdProtected_set(this.swigCPtr, this, z10);
        }

        public void setIsReentryOpen(boolean z10) {
            mppokerJNI.TournamentProvider_Info_isReentryOpen_set(this.swigCPtr, this, z10);
        }

        public void setIsRestricted(boolean z10) {
            mppokerJNI.TournamentProvider_Info_isRestricted_set(this.swigCPtr, this, z10);
        }

        public void setIsUserRegistered(boolean z10) {
            mppokerJNI.TournamentProvider_Info_isUserRegistered_set(this.swigCPtr, this, z10);
        }

        public void setLateRegDelta(int i10) {
            mppokerJNI.TournamentProvider_Info_lateRegDelta_set(this.swigCPtr, this, i10);
        }

        public void setLateRegEnds(long j10) {
            mppokerJNI.TournamentProvider_Info_lateRegEnds_set(this.swigCPtr, this, j10);
        }

        public void setLoBet(long j10) {
            mppokerJNI.TournamentProvider_Info_loBet_set(this.swigCPtr, this, j10);
        }

        public void setLowBetNext(long j10) {
            mppokerJNI.TournamentProvider_Info_lowBetNext_set(this.swigCPtr, this, j10);
        }

        public void setMaxBounty(long j10) {
            mppokerJNI.TournamentProvider_Info_maxBounty_set(this.swigCPtr, this, j10);
        }

        public void setMaxChips(long j10) {
            mppokerJNI.TournamentProvider_Info_maxChips_set(this.swigCPtr, this, j10);
        }

        public void setMaxPerTable(short s10) {
            mppokerJNI.TournamentProvider_Info_maxPerTable_set(this.swigCPtr, this, s10);
        }

        public void setMaxPlayers(long j10) {
            mppokerJNI.TournamentProvider_Info_maxPlayers_set(this.swigCPtr, this, j10);
        }

        public void setMaxStack(long j10) {
            mppokerJNI.TournamentProvider_Info_maxStack_set(this.swigCPtr, this, j10);
        }

        public void setMinPlayers(long j10) {
            mppokerJNI.TournamentProvider_Info_minPlayers_set(this.swigCPtr, this, j10);
        }

        public void setMinStack(long j10) {
            mppokerJNI.TournamentProvider_Info_minStack_set(this.swigCPtr, this, j10);
        }

        public void setMobileName(@NonNull String str) {
            mppokerJNI.TournamentProvider_Info_mobileName_set(this.swigCPtr, this, str);
        }

        public void setMultidayDayInfo(VectorMultidayTourn vectorMultidayTourn) {
            mppokerJNI.TournamentProvider_Info_multidayDayInfo_set(this.swigCPtr, this, VectorMultidayTourn.getCPtr(vectorMultidayTourn), vectorMultidayTourn);
        }

        public void setMultidayIndex(int i10) {
            mppokerJNI.TournamentProvider_Info_multidayIndex_set(this.swigCPtr, this, i10);
        }

        public void setMysteryBountyParam(int i10) {
            mppokerJNI.TournamentProvider_Info_mysteryBountyParam_set(this.swigCPtr, this, i10);
        }

        public void setMysteryBountyType(PKRMysteryBountyType pKRMysteryBountyType) {
            mppokerJNI.TournamentProvider_Info_mysteryBountyType_set(this.swigCPtr, this, pKRMysteryBountyType.swigValue());
        }

        public void setName(@NonNull String str) {
            mppokerJNI.TournamentProvider_Info_name_set(this.swigCPtr, this, str);
        }

        public void setNextBreak(long j10) {
            mppokerJNI.TournamentProvider_Info_nextBreak_set(this.swigCPtr, this, j10);
        }

        public void setNextLevelStart(long j10) {
            mppokerJNI.TournamentProvider_Info_nextLevelStart_set(this.swigCPtr, this, j10);
        }

        public void setNumAddons(int i10) {
            mppokerJNI.TournamentProvider_Info_numAddons_set(this.swigCPtr, this, i10);
        }

        public void setNumRebuys(int i10) {
            mppokerJNI.TournamentProvider_Info_numRebuys_set(this.swigCPtr, this, i10);
        }

        public void setPotStructure(@NonNull PKRPotStructure pKRPotStructure) {
            mppokerJNI.TournamentProvider_Info_potStructure_set(this.swigCPtr, this, pKRPotStructure.swigValue());
        }

        public void setPrizePool(long j10) {
            mppokerJNI.TournamentProvider_Info_prizePool_set(this.swigCPtr, this, j10);
        }

        public void setPrizeUnit(@NonNull PKRPrizeUnit pKRPrizeUnit) {
            mppokerJNI.TournamentProvider_Info_prizeUnit_set(this.swigCPtr, this, pKRPrizeUnit.swigValue());
        }

        public void setProgressiveKnockout(short s10) {
            mppokerJNI.TournamentProvider_Info_progressiveKnockout_set(this.swigCPtr, this, s10);
        }

        public void setRake(long j10) {
            mppokerJNI.TournamentProvider_Info_rake_set(this.swigCPtr, this, j10);
        }

        public void setReEntryAllowed(int i10) {
            mppokerJNI.TournamentProvider_Info_reEntryAllowed_set(this.swigCPtr, this, i10);
        }

        public void setReentryDelta(int i10) {
            mppokerJNI.TournamentProvider_Info_reentryDelta_set(this.swigCPtr, this, i10);
        }

        public void setReentryEnds(long j10) {
            mppokerJNI.TournamentProvider_Info_reentryEnds_set(this.swigCPtr, this, j10);
        }

        public void setRegStarts(long j10) {
            mppokerJNI.TournamentProvider_Info_regStarts_set(this.swigCPtr, this, j10);
        }

        public void setSatelliteCount(int i10) {
            mppokerJNI.TournamentProvider_Info_satelliteCount_set(this.swigCPtr, this, i10);
        }

        public void setSatelliteTargetId(BigInteger bigInteger) {
            mppokerJNI.TournamentProvider_Info_satelliteTargetId_set(this.swigCPtr, this, bigInteger);
        }

        public void setSatelliteTargetName(@NonNull String str) {
            mppokerJNI.TournamentProvider_Info_satelliteTargetName_set(this.swigCPtr, this, str);
        }

        public void setSmallBlind(long j10) {
            mppokerJNI.TournamentProvider_Info_smallBlind_set(this.swigCPtr, this, j10);
        }

        public void setSmallBlindNext(long j10) {
            mppokerJNI.TournamentProvider_Info_smallBlindNext_set(this.swigCPtr, this, j10);
        }

        public void setSpeed(NGTournSpeedTypes nGTournSpeedTypes) {
            mppokerJNI.TournamentProvider_Info_speed_set(this.swigCPtr, this, nGTournSpeedTypes.swigValue());
        }

        public void setStartDelayMinutes(int i10) {
            mppokerJNI.TournamentProvider_Info_startDelayMinutes_set(this.swigCPtr, this, i10);
        }

        public void setStartTime(long j10) {
            mppokerJNI.TournamentProvider_Info_startTime_set(this.swigCPtr, this, j10);
        }

        public void setTargetTournEntryNum(long j10) {
            mppokerJNI.TournamentProvider_Info_targetTournEntryNum_set(this.swigCPtr, this, j10);
        }

        public void setTicketNames(VectorString vectorString) {
            mppokerJNI.TournamentProvider_Info_ticketNames_set(this.swigCPtr, this, VectorString.getCPtr(vectorString), vectorString);
        }

        public void setTimeBank(long j10) {
            mppokerJNI.TournamentProvider_Info_timeBank_set(this.swigCPtr, this, j10);
        }

        public void setTimedTournLevelsOrMinutes(int i10) {
            mppokerJNI.TournamentProvider_Info_timedTournLevelsOrMinutes_set(this.swigCPtr, this, i10);
        }

        public void setTimedTournPayoutStructure(@NonNull PKRTimedTournPayoutStructure pKRTimedTournPayoutStructure) {
            mppokerJNI.TournamentProvider_Info_timedTournPayoutStructure_set(this.swigCPtr, this, pKRTimedTournPayoutStructure.swigValue());
        }

        public void setTimedTournPlayersPercent(short s10) {
            mppokerJNI.TournamentProvider_Info_timedTournPlayersPercent_set(this.swigCPtr, this, s10);
        }

        public void setTimedTournPlayersThreshold(long j10) {
            mppokerJNI.TournamentProvider_Info_timedTournPlayersThreshold_set(this.swigCPtr, this, j10);
        }

        public void setTimedTournType(@NonNull PKRTimedTournType pKRTimedTournType) {
            mppokerJNI.TournamentProvider_Info_timedTournType_set(this.swigCPtr, this, pKRTimedTournType.swigValue());
        }

        public void setTotalAddons(long j10) {
            mppokerJNI.TournamentProvider_Info_totalAddons_set(this.swigCPtr, this, j10);
        }

        public void setTotalDays(long j10) {
            mppokerJNI.TournamentProvider_Info_totalDays_set(this.swigCPtr, this, j10);
        }

        public void setTotalRebuys(long j10) {
            mppokerJNI.TournamentProvider_Info_totalRebuys_set(this.swigCPtr, this, j10);
        }

        public void setTotalReentries(long j10) {
            mppokerJNI.TournamentProvider_Info_totalReentries_set(this.swigCPtr, this, j10);
        }

        public void setTournGroup(@NonNull PKRTournGroupTypes pKRTournGroupTypes) {
            mppokerJNI.TournamentProvider_Info_tournGroup_set(this.swigCPtr, this, pKRTournGroupTypes.swigValue());
        }

        public void setTournStatus(@NonNull PKRTournStatus pKRTournStatus) {
            mppokerJNI.TournamentProvider_Info_tournStatus_set(this.swigCPtr, this, pKRTournStatus.swigValue());
        }

        public void setTournVariantFlags(long j10) {
            mppokerJNI.TournamentProvider_Info_tournVariantFlags_set(this.swigCPtr, this, j10);
        }

        public void setTournamentId(BigInteger bigInteger) {
            mppokerJNI.TournamentProvider_Info_tournamentId_set(this.swigCPtr, this, bigInteger);
        }

        public void setUserCanSitAtTable(boolean z10) {
            mppokerJNI.TournamentProvider_Info_userCanSitAtTable_set(this.swigCPtr, this, z10);
        }

        public void setUserCanUnregister(boolean z10) {
            mppokerJNI.TournamentProvider_Info_userCanUnregister_set(this.swigCPtr, this, z10);
        }

        public Info() {
            this(mppokerJNI.new_TournamentProvider_Info(), true);
        }
    }

    public static class Level {
        protected transient boolean swigCMemOwn;
        private transient long swigCPtr;

        protected Level(long j10, boolean z10) {
            this.swigCMemOwn = z10;
            this.swigCPtr = j10;
        }

        protected static long getCPtr(Level level) {
            if (level == null) {
                return 0;
            }
            return level.swigCPtr;
        }

        protected static long swigRelease(Level level) {
            if (level == null) {
                return 0;
            }
            if (level.swigCMemOwn) {
                long j10 = level.swigCPtr;
                level.swigCMemOwn = false;
                level.delete();
                return j10;
            }
            throw new RuntimeException("Cannot release ownership as memory is not owned");
        }

        public synchronized void delete() {
            long j10 = this.swigCPtr;
            if (j10 != 0) {
                if (this.swigCMemOwn) {
                    this.swigCMemOwn = false;
                    mppokerJNI.delete_TournamentProvider_Level(j10);
                }
                this.swigCPtr = 0;
            }
        }

        /* access modifiers changed from: protected */
        public void finalize() {
            delete();
        }

        public long getAddTimeBank() {
            return mppokerJNI.TournamentProvider_Level_addTimeBank_get(this.swigCPtr, this);
        }

        public long getAnte() {
            return mppokerJNI.TournamentProvider_Level_ante_get(this.swigCPtr, this);
        }

        public long getBringIn() {
            return mppokerJNI.TournamentProvider_Level_bringIn_get(this.swigCPtr, this);
        }

        @NonNull
        public PKRHandType getHandType() {
            return PKRHandType.swigToEnum(mppokerJNI.TournamentProvider_Level_handType_get(this.swigCPtr, this));
        }

        public long getHighBet() {
            return mppokerJNI.TournamentProvider_Level_highBet_get(this.swigCPtr, this);
        }

        public boolean getIsAllIn() {
            return mppokerJNI.TournamentProvider_Level_isAllIn_get(this.swigCPtr, this);
        }

        public boolean getIsHiLo() {
            return mppokerJNI.TournamentProvider_Level_isHiLo_get(this.swigCPtr, this);
        }

        public boolean getIsMultiGame() {
            return mppokerJNI.TournamentProvider_Level_isMultiGame_get(this.swigCPtr, this);
        }

        public long getLowBet() {
            return mppokerJNI.TournamentProvider_Level_lowBet_get(this.swigCPtr, this);
        }

        @NonNull
        public PKRPotStructure getPotStructure() {
            return PKRPotStructure.swigToEnum(mppokerJNI.TournamentProvider_Level_potStructure_get(this.swigCPtr, this));
        }

        public long getSmallBlind() {
            return mppokerJNI.TournamentProvider_Level_smallBlind_get(this.swigCPtr, this);
        }

        public long getTime() {
            return mppokerJNI.TournamentProvider_Level_time_get(this.swigCPtr, this);
        }

        public void setAddTimeBank(long j10) {
            mppokerJNI.TournamentProvider_Level_addTimeBank_set(this.swigCPtr, this, j10);
        }

        public void setAnte(long j10) {
            mppokerJNI.TournamentProvider_Level_ante_set(this.swigCPtr, this, j10);
        }

        public void setBringIn(long j10) {
            mppokerJNI.TournamentProvider_Level_bringIn_set(this.swigCPtr, this, j10);
        }

        public void setHandType(@NonNull PKRHandType pKRHandType) {
            mppokerJNI.TournamentProvider_Level_handType_set(this.swigCPtr, this, pKRHandType.swigValue());
        }

        public void setHighBet(long j10) {
            mppokerJNI.TournamentProvider_Level_highBet_set(this.swigCPtr, this, j10);
        }

        public void setIsAllIn(boolean z10) {
            mppokerJNI.TournamentProvider_Level_isAllIn_set(this.swigCPtr, this, z10);
        }

        public void setIsHiLo(boolean z10) {
            mppokerJNI.TournamentProvider_Level_isHiLo_set(this.swigCPtr, this, z10);
        }

        public void setIsMultiGame(boolean z10) {
            mppokerJNI.TournamentProvider_Level_isMultiGame_set(this.swigCPtr, this, z10);
        }

        public void setLowBet(long j10) {
            mppokerJNI.TournamentProvider_Level_lowBet_set(this.swigCPtr, this, j10);
        }

        public void setPotStructure(@NonNull PKRPotStructure pKRPotStructure) {
            mppokerJNI.TournamentProvider_Level_potStructure_set(this.swigCPtr, this, pKRPotStructure.swigValue());
        }

        public void setSmallBlind(long j10) {
            mppokerJNI.TournamentProvider_Level_smallBlind_set(this.swigCPtr, this, j10);
        }

        public void setTime(long j10) {
            mppokerJNI.TournamentProvider_Level_time_set(this.swigCPtr, this, j10);
        }

        public Level() {
            this(mppokerJNI.new_TournamentProvider_Level(), true);
        }
    }

    public static class MultidayTourn {
        protected transient boolean swigCMemOwn;
        private transient long swigCPtr;

        protected MultidayTourn(long j10, boolean z10) {
            this.swigCMemOwn = z10;
            this.swigCPtr = j10;
        }

        protected static long getCPtr(MultidayTourn multidayTourn) {
            if (multidayTourn == null) {
                return 0;
            }
            return multidayTourn.swigCPtr;
        }

        protected static long swigRelease(MultidayTourn multidayTourn) {
            if (multidayTourn == null) {
                return 0;
            }
            if (multidayTourn.swigCMemOwn) {
                long j10 = multidayTourn.swigCPtr;
                multidayTourn.swigCMemOwn = false;
                multidayTourn.delete();
                return j10;
            }
            throw new RuntimeException("Cannot release ownership as memory is not owned");
        }

        public synchronized void delete() {
            long j10 = this.swigCPtr;
            if (j10 != 0) {
                if (this.swigCMemOwn) {
                    this.swigCMemOwn = false;
                    mppokerJNI.delete_TournamentProvider_MultidayTourn(j10);
                }
                this.swigCPtr = 0;
            }
        }

        /* access modifiers changed from: protected */
        public void finalize() {
            delete();
        }

        public long getDayOneStopValue() {
            return mppokerJNI.TournamentProvider_MultidayTourn_dayOneStopValue_get(this.swigCPtr, this);
        }

        public long getDayTwoStart() {
            return mppokerJNI.TournamentProvider_MultidayTourn_dayTwoStart_get(this.swigCPtr, this);
        }

        public PKRMultidayTournProps getProps() {
            return PKRMultidayTournProps.swigToEnum(mppokerJNI.TournamentProvider_MultidayTourn_props_get(this.swigCPtr, this));
        }

        public void setDayOneStopValue(long j10) {
            mppokerJNI.TournamentProvider_MultidayTourn_dayOneStopValue_set(this.swigCPtr, this, j10);
        }

        public void setDayTwoStart(long j10) {
            mppokerJNI.TournamentProvider_MultidayTourn_dayTwoStart_set(this.swigCPtr, this, j10);
        }

        public void setProps(PKRMultidayTournProps pKRMultidayTournProps) {
            mppokerJNI.TournamentProvider_MultidayTourn_props_set(this.swigCPtr, this, pKRMultidayTournProps.swigValue());
        }

        public MultidayTourn() {
            this(mppokerJNI.new_TournamentProvider_MultidayTourn(), true);
        }
    }

    public static class Player {
        protected transient boolean swigCMemOwn;
        private transient long swigCPtr;

        protected Player(long j10, boolean z10) {
            this.swigCMemOwn = z10;
            this.swigCPtr = j10;
        }

        protected static long getCPtr(Player player) {
            if (player == null) {
                return 0;
            }
            return player.swigCPtr;
        }

        protected static long swigRelease(Player player) {
            if (player == null) {
                return 0;
            }
            if (player.swigCMemOwn) {
                long j10 = player.swigCPtr;
                player.swigCMemOwn = false;
                player.delete();
                return j10;
            }
            throw new RuntimeException("Cannot release ownership as memory is not owned");
        }

        public synchronized void delete() {
            long j10 = this.swigCPtr;
            if (j10 != 0) {
                if (this.swigCMemOwn) {
                    this.swigCMemOwn = false;
                    mppokerJNI.delete_TournamentProvider_Player(j10);
                }
                this.swigCPtr = 0;
            }
        }

        /* access modifiers changed from: protected */
        public void finalize() {
            delete();
        }

        @NonNull
        public String getBounty() {
            return mppokerJNI.TournamentProvider_Player_bounty_get(this.swigCPtr, this);
        }

        @NonNull
        public String getChipsOrPrize() {
            return mppokerJNI.TournamentProvider_Player_chipsOrPrize_get(this.swigCPtr, this);
        }

        @NonNull
        public String getCountryCode() {
            return mppokerJNI.TournamentProvider_Player_countryCode_get(this.swigCPtr, this);
        }

        public long getKnockouts() {
            return mppokerJNI.TournamentProvider_Player_knockouts_get(this.swigCPtr, this);
        }

        @NonNull
        public String getName() {
            return mppokerJNI.TournamentProvider_Player_name_get(this.swigCPtr, this);
        }

        @NonNull
        public String getRank() {
            return mppokerJNI.TournamentProvider_Player_rank_get(this.swigCPtr, this);
        }

        public void setBounty(@NonNull String str) {
            mppokerJNI.TournamentProvider_Player_bounty_set(this.swigCPtr, this, str);
        }

        public void setChipsOrPrize(@NonNull String str) {
            mppokerJNI.TournamentProvider_Player_chipsOrPrize_set(this.swigCPtr, this, str);
        }

        public void setCountryCode(@NonNull String str) {
            mppokerJNI.TournamentProvider_Player_countryCode_set(this.swigCPtr, this, str);
        }

        public void setKnockouts(long j10) {
            mppokerJNI.TournamentProvider_Player_knockouts_set(this.swigCPtr, this, j10);
        }

        public void setName(@NonNull String str) {
            mppokerJNI.TournamentProvider_Player_name_set(this.swigCPtr, this, str);
        }

        public void setRank(@NonNull String str) {
            mppokerJNI.TournamentProvider_Player_rank_set(this.swigCPtr, this, str);
        }

        public Player() {
            this(mppokerJNI.new_TournamentProvider_Player(), true);
        }
    }

    public static class PlayerInfo {
        protected transient boolean swigCMemOwn;
        private transient long swigCPtr;

        protected PlayerInfo(long j10, boolean z10) {
            this.swigCMemOwn = z10;
            this.swigCPtr = j10;
        }

        protected static long getCPtr(PlayerInfo playerInfo) {
            if (playerInfo == null) {
                return 0;
            }
            return playerInfo.swigCPtr;
        }

        protected static long swigRelease(PlayerInfo playerInfo) {
            if (playerInfo == null) {
                return 0;
            }
            if (playerInfo.swigCMemOwn) {
                long j10 = playerInfo.swigCPtr;
                playerInfo.swigCMemOwn = false;
                playerInfo.delete();
                return j10;
            }
            throw new RuntimeException("Cannot release ownership as memory is not owned");
        }

        public synchronized void delete() {
            long j10 = this.swigCPtr;
            if (j10 != 0) {
                if (this.swigCMemOwn) {
                    this.swigCMemOwn = false;
                    mppokerJNI.delete_TournamentProvider_PlayerInfo(j10);
                }
                this.swigCPtr = 0;
            }
        }

        /* access modifiers changed from: protected */
        public void finalize() {
            delete();
        }

        public long getBountyCollected() {
            return mppokerJNI.TournamentProvider_PlayerInfo_bountyCollected_get(this.swigCPtr, this);
        }

        public long getBountyOnHead() {
            return mppokerJNI.TournamentProvider_PlayerInfo_bountyOnHead_get(this.swigCPtr, this);
        }

        public long getChips() {
            return mppokerJNI.TournamentProvider_PlayerInfo_chips_get(this.swigCPtr, this);
        }

        public long getPlace() {
            return mppokerJNI.TournamentProvider_PlayerInfo_place_get(this.swigCPtr, this);
        }

        public void setBountyCollected(long j10) {
            mppokerJNI.TournamentProvider_PlayerInfo_bountyCollected_set(this.swigCPtr, this, j10);
        }

        public void setBountyOnHead(long j10) {
            mppokerJNI.TournamentProvider_PlayerInfo_bountyOnHead_set(this.swigCPtr, this, j10);
        }

        public void setChips(long j10) {
            mppokerJNI.TournamentProvider_PlayerInfo_chips_set(this.swigCPtr, this, j10);
        }

        public void setPlace(long j10) {
            mppokerJNI.TournamentProvider_PlayerInfo_place_set(this.swigCPtr, this, j10);
        }

        public PlayerInfo() {
            this(mppokerJNI.new_TournamentProvider_PlayerInfo(), true);
        }
    }

    public static class StructureInfo {
        protected transient boolean swigCMemOwn;
        private transient long swigCPtr;

        protected StructureInfo(long j10, boolean z10) {
            this.swigCMemOwn = z10;
            this.swigCPtr = j10;
        }

        protected static long getCPtr(StructureInfo structureInfo) {
            if (structureInfo == null) {
                return 0;
            }
            return structureInfo.swigCPtr;
        }

        protected static long swigRelease(StructureInfo structureInfo) {
            if (structureInfo == null) {
                return 0;
            }
            if (structureInfo.swigCMemOwn) {
                long j10 = structureInfo.swigCPtr;
                structureInfo.swigCMemOwn = false;
                structureInfo.delete();
                return j10;
            }
            throw new RuntimeException("Cannot release ownership as memory is not owned");
        }

        public synchronized void delete() {
            long j10 = this.swigCPtr;
            if (j10 != 0) {
                if (this.swigCMemOwn) {
                    this.swigCMemOwn = false;
                    mppokerJNI.delete_TournamentProvider_StructureInfo(j10);
                }
                this.swigCPtr = 0;
            }
        }

        /* access modifiers changed from: protected */
        public void finalize() {
            delete();
        }

        public long getAddonChips() {
            return mppokerJNI.TournamentProvider_StructureInfo_addonChips_get(this.swigCPtr, this);
        }

        public long getAddonFppPrice() {
            return mppokerJNI.TournamentProvider_StructureInfo_addonFppPrice_get(this.swigCPtr, this);
        }

        public long getAddonMaxChips() {
            return mppokerJNI.TournamentProvider_StructureInfo_addonMaxChips_get(this.swigCPtr, this);
        }

        public long getAddonPrice() {
            return mppokerJNI.TournamentProvider_StructureInfo_addonPrice_get(this.swigCPtr, this);
        }

        public long getAddonRake() {
            return mppokerJNI.TournamentProvider_StructureInfo_addonRake_get(this.swigCPtr, this);
        }

        public VectorTournamentProviderBubbleRule getBubbleRules() {
            long TournamentProvider_StructureInfo_bubbleRules_get = mppokerJNI.TournamentProvider_StructureInfo_bubbleRules_get(this.swigCPtr, this);
            if (TournamentProvider_StructureInfo_bubbleRules_get == 0) {
                return null;
            }
            return new VectorTournamentProviderBubbleRule(TournamentProvider_StructureInfo_bubbleRules_get, false);
        }

        public int getCurrentBubbleRuleIdx() {
            return mppokerJNI.TournamentProvider_StructureInfo_currentBubbleRuleIdx_get(this.swigCPtr, this);
        }

        public VectorTournamentProviderLevel getLevels() {
            long TournamentProvider_StructureInfo_levels_get = mppokerJNI.TournamentProvider_StructureInfo_levels_get(this.swigCPtr, this);
            if (TournamentProvider_StructureInfo_levels_get == 0) {
                return null;
            }
            return new VectorTournamentProviderLevel(TournamentProvider_StructureInfo_levels_get, false);
        }

        public long getRebuyChips() {
            return mppokerJNI.TournamentProvider_StructureInfo_rebuyChips_get(this.swigCPtr, this);
        }

        public long getRebuyEnd() {
            return mppokerJNI.TournamentProvider_StructureInfo_rebuyEnd_get(this.swigCPtr, this);
        }

        public long getRebuyFppPrice() {
            return mppokerJNI.TournamentProvider_StructureInfo_rebuyFppPrice_get(this.swigCPtr, this);
        }

        public long getRebuyMaxChips() {
            return mppokerJNI.TournamentProvider_StructureInfo_rebuyMaxChips_get(this.swigCPtr, this);
        }

        public long getRebuyPrice() {
            return mppokerJNI.TournamentProvider_StructureInfo_rebuyPrice_get(this.swigCPtr, this);
        }

        public long getRebuyRake() {
            return mppokerJNI.TournamentProvider_StructureInfo_rebuyRake_get(this.swigCPtr, this);
        }

        public void setAddonChips(long j10) {
            mppokerJNI.TournamentProvider_StructureInfo_addonChips_set(this.swigCPtr, this, j10);
        }

        public void setAddonFppPrice(long j10) {
            mppokerJNI.TournamentProvider_StructureInfo_addonFppPrice_set(this.swigCPtr, this, j10);
        }

        public void setAddonMaxChips(long j10) {
            mppokerJNI.TournamentProvider_StructureInfo_addonMaxChips_set(this.swigCPtr, this, j10);
        }

        public void setAddonPrice(long j10) {
            mppokerJNI.TournamentProvider_StructureInfo_addonPrice_set(this.swigCPtr, this, j10);
        }

        public void setAddonRake(long j10) {
            mppokerJNI.TournamentProvider_StructureInfo_addonRake_set(this.swigCPtr, this, j10);
        }

        public void setBubbleRules(VectorTournamentProviderBubbleRule vectorTournamentProviderBubbleRule) {
            mppokerJNI.TournamentProvider_StructureInfo_bubbleRules_set(this.swigCPtr, this, VectorTournamentProviderBubbleRule.getCPtr(vectorTournamentProviderBubbleRule), vectorTournamentProviderBubbleRule);
        }

        public void setCurrentBubbleRuleIdx(int i10) {
            mppokerJNI.TournamentProvider_StructureInfo_currentBubbleRuleIdx_set(this.swigCPtr, this, i10);
        }

        public void setLevels(VectorTournamentProviderLevel vectorTournamentProviderLevel) {
            mppokerJNI.TournamentProvider_StructureInfo_levels_set(this.swigCPtr, this, VectorTournamentProviderLevel.getCPtr(vectorTournamentProviderLevel), vectorTournamentProviderLevel);
        }

        public void setRebuyChips(long j10) {
            mppokerJNI.TournamentProvider_StructureInfo_rebuyChips_set(this.swigCPtr, this, j10);
        }

        public void setRebuyEnd(long j10) {
            mppokerJNI.TournamentProvider_StructureInfo_rebuyEnd_set(this.swigCPtr, this, j10);
        }

        public void setRebuyFppPrice(long j10) {
            mppokerJNI.TournamentProvider_StructureInfo_rebuyFppPrice_set(this.swigCPtr, this, j10);
        }

        public void setRebuyMaxChips(long j10) {
            mppokerJNI.TournamentProvider_StructureInfo_rebuyMaxChips_set(this.swigCPtr, this, j10);
        }

        public void setRebuyPrice(long j10) {
            mppokerJNI.TournamentProvider_StructureInfo_rebuyPrice_set(this.swigCPtr, this, j10);
        }

        public void setRebuyRake(long j10) {
            mppokerJNI.TournamentProvider_StructureInfo_rebuyRake_set(this.swigCPtr, this, j10);
        }

        public StructureInfo() {
            this(mppokerJNI.new_TournamentProvider_StructureInfo(), true);
        }
    }

    public static class Table {
        protected transient boolean swigCMemOwn;
        private transient long swigCPtr;

        protected Table(long j10, boolean z10) {
            this.swigCMemOwn = z10;
            this.swigCPtr = j10;
        }

        protected static long getCPtr(Table table) {
            if (table == null) {
                return 0;
            }
            return table.swigCPtr;
        }

        protected static long swigRelease(Table table) {
            if (table == null) {
                return 0;
            }
            if (table.swigCMemOwn) {
                long j10 = table.swigCPtr;
                table.swigCMemOwn = false;
                table.delete();
                return j10;
            }
            throw new RuntimeException("Cannot release ownership as memory is not owned");
        }

        public synchronized void delete() {
            long j10 = this.swigCPtr;
            if (j10 != 0) {
                if (this.swigCMemOwn) {
                    this.swigCMemOwn = false;
                    mppokerJNI.delete_TournamentProvider_Table(j10);
                }
                this.swigCPtr = 0;
            }
        }

        /* access modifiers changed from: protected */
        public void finalize() {
            delete();
        }

        public long getMaxStack() {
            return mppokerJNI.TournamentProvider_Table_maxStack_get(this.swigCPtr, this);
        }

        public long getMinStack() {
            return mppokerJNI.TournamentProvider_Table_minStack_get(this.swigCPtr, this);
        }

        @NonNull
        public String getName() {
            return mppokerJNI.TournamentProvider_Table_name_get(this.swigCPtr, this);
        }

        public long getPlayers() {
            return mppokerJNI.TournamentProvider_Table_players_get(this.swigCPtr, this);
        }

        public void setMaxStack(long j10) {
            mppokerJNI.TournamentProvider_Table_maxStack_set(this.swigCPtr, this, j10);
        }

        public void setMinStack(long j10) {
            mppokerJNI.TournamentProvider_Table_minStack_set(this.swigCPtr, this, j10);
        }

        public void setName(@NonNull String str) {
            mppokerJNI.TournamentProvider_Table_name_set(this.swigCPtr, this, str);
        }

        public void setPlayers(long j10) {
            mppokerJNI.TournamentProvider_Table_players_set(this.swigCPtr, this, j10);
        }

        public Table() {
            this(mppokerJNI.new_TournamentProvider_Table(), true);
        }
    }

    public static class TablePlayer {
        protected transient boolean swigCMemOwn;
        private transient long swigCPtr;

        protected TablePlayer(long j10, boolean z10) {
            this.swigCMemOwn = z10;
            this.swigCPtr = j10;
        }

        protected static long getCPtr(TablePlayer tablePlayer) {
            if (tablePlayer == null) {
                return 0;
            }
            return tablePlayer.swigCPtr;
        }

        protected static long swigRelease(TablePlayer tablePlayer) {
            if (tablePlayer == null) {
                return 0;
            }
            if (tablePlayer.swigCMemOwn) {
                long j10 = tablePlayer.swigCPtr;
                tablePlayer.swigCMemOwn = false;
                tablePlayer.delete();
                return j10;
            }
            throw new RuntimeException("Cannot release ownership as memory is not owned");
        }

        public synchronized void delete() {
            long j10 = this.swigCPtr;
            if (j10 != 0) {
                if (this.swigCMemOwn) {
                    this.swigCMemOwn = false;
                    mppokerJNI.delete_TournamentProvider_TablePlayer(j10);
                }
                this.swigCPtr = 0;
            }
        }

        /* access modifiers changed from: protected */
        public void finalize() {
            delete();
        }

        public long getChips() {
            return mppokerJNI.TournamentProvider_TablePlayer_chips_get(this.swigCPtr, this);
        }

        @NonNull
        public String getNickName() {
            return mppokerJNI.TournamentProvider_TablePlayer_nickName_get(this.swigCPtr, this);
        }

        public short getPosition() {
            return mppokerJNI.TournamentProvider_TablePlayer_position_get(this.swigCPtr, this);
        }

        public void setChips(long j10) {
            mppokerJNI.TournamentProvider_TablePlayer_chips_set(this.swigCPtr, this, j10);
        }

        public void setNickName(@NonNull String str) {
            mppokerJNI.TournamentProvider_TablePlayer_nickName_set(this.swigCPtr, this, str);
        }

        public void setPosition(short s10) {
            mppokerJNI.TournamentProvider_TablePlayer_position_set(this.swigCPtr, this, s10);
        }

        public TablePlayer() {
            this(mppokerJNI.new_TournamentProvider_TablePlayer(), true);
        }
    }

    public TournamentProvider(@NonNull String str) {
        this(mppokerJNI.new_TournamentProvider(str), true);
        mppokerJNI.TournamentProvider_director_connect(this, this.swigCPtr, true, true);
    }
}
