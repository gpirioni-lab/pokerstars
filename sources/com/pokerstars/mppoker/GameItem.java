package com.pokerstars.mppoker;

import androidx.annotation.NonNull;
import java.math.BigInteger;

public class GameItem {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    protected GameItem(long j10, boolean z10) {
        this.swigCMemOwn = z10;
        this.swigCPtr = j10;
    }

    protected static long getCPtr(GameItem gameItem) {
        if (gameItem == null) {
            return 0;
        }
        return gameItem.swigCPtr;
    }

    protected static long swigRelease(GameItem gameItem) {
        if (gameItem == null) {
            return 0;
        }
        if (gameItem.swigCMemOwn) {
            long j10 = gameItem.swigCPtr;
            gameItem.swigCMemOwn = false;
            gameItem.delete();
            return j10;
        }
        throw new RuntimeException("Cannot release ownership as memory is not owned");
    }

    public boolean areContentsTheSame(GameItem gameItem) {
        return mppokerJNI.GameItem_areContentsTheSame(this.swigCPtr, this, getCPtr(gameItem), gameItem);
    }

    public boolean areItemsTheSame(GameItem gameItem) {
        return mppokerJNI.GameItem_areItemsTheSame(this.swigCPtr, this, getCPtr(gameItem), gameItem);
    }

    public synchronized void delete() {
        long j10 = this.swigCPtr;
        if (j10 != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                mppokerJNI.delete_GameItem(j10);
            }
            this.swigCPtr = 0;
        }
    }

    /* access modifiers changed from: protected */
    public void finalize() {
        delete();
    }

    public long getAmountOnHead() {
        return mppokerJNI.GameItem_amountOnHead_get(this.swigCPtr, this);
    }

    public long getAnte() {
        return mppokerJNI.GameItem_ante_get(this.swigCPtr, this);
    }

    public VectorTournAward getAwards() {
        long GameItem_awards_get = mppokerJNI.GameItem_awards_get(this.swigCPtr, this);
        if (GameItem_awards_get == 0) {
            return null;
        }
        return new VectorTournAward(GameItem_awards_get, false);
    }

    public VectorInt64 getBlinds() {
        long GameItem_blinds_get = mppokerJNI.GameItem_blinds_get(this.swigCPtr, this);
        if (GameItem_blinds_get == 0) {
            return null;
        }
        return new VectorInt64(GameItem_blinds_get, false);
    }

    public long getBounty() {
        return mppokerJNI.GameItem_bounty_get(this.swigCPtr, this);
    }

    @NonNull
    public PKRTableBuyInType getBuyInType() {
        return PKRTableBuyInType.swigToEnum(mppokerJNI.GameItem_buyInType_get(this.swigCPtr, this));
    }

    public long getCap() {
        return mppokerJNI.GameItem_cap_get(this.swigCPtr, this);
    }

    public long getClubId() {
        return mppokerJNI.GameItem_clubId_get(this.swigCPtr, this);
    }

    @NonNull
    public String getCurrency() {
        return mppokerJNI.GameItem_currency_get(this.swigCPtr, this);
    }

    @NonNull
    public String getCustomSpeedName() {
        return mppokerJNI.GameItem_customSpeedName_get(this.swigCPtr, this);
    }

    public boolean getEnabled() {
        return mppokerJNI.GameItem_enabled_get(this.swigCPtr, this);
    }

    public long getEntrants() {
        return mppokerJNI.GameItem_entrants_get(this.swigCPtr, this);
    }

    public long getFppBuyIn() {
        return mppokerJNI.GameItem_fppBuyIn_get(this.swigCPtr, this);
    }

    public PKRGameType getGameType() {
        return PKRGameType.swigToEnum(mppokerJNI.GameItem_gameType_get(this.swigCPtr, this));
    }

    @NonNull
    public String getGameTypeName() {
        return mppokerJNI.GameItem_gameTypeName_get(this.swigCPtr, this);
    }

    @NonNull
    public PKRHandType getHandType() {
        return PKRHandType.swigToEnum(mppokerJNI.GameItem_handType_get(this.swigCPtr, this));
    }

    public boolean getHasVideoChat() {
        return mppokerJNI.GameItem_hasVideoChat_get(this.swigCPtr, this);
    }

    public long getHiBet() {
        return mppokerJNI.GameItem_hiBet_get(this.swigCPtr, this);
    }

    public boolean getIsButtonBlind() {
        return mppokerJNI.GameItem_isButtonBlind_get(this.swigCPtr, this);
    }

    public boolean getIsEarlyBird() {
        return mppokerJNI.GameItem_isEarlyBird_get(this.swigCPtr, this);
    }

    public boolean getIsHiLo() {
        return mppokerJNI.GameItem_isHiLo_get(this.swigCPtr, this);
    }

    public boolean getIsPlayMoney() {
        return mppokerJNI.GameItem_isPlayMoney_get(this.swigCPtr, this);
    }

    public boolean getIsPoolBlocked() {
        return mppokerJNI.GameItem_isPoolBlocked_get(this.swigCPtr, this);
    }

    public boolean getIsPwdProtected() {
        return mppokerJNI.GameItem_isPwdProtected_get(this.swigCPtr, this);
    }

    public boolean getIsRegistrationOpen() {
        return mppokerJNI.GameItem_isRegistrationOpen_get(this.swigCPtr, this);
    }

    public boolean getIsRestricted() {
        return mppokerJNI.GameItem_isRestricted_get(this.swigCPtr, this);
    }

    public boolean getIsStealth() {
        return mppokerJNI.GameItem_isStealth_get(this.swigCPtr, this);
    }

    public boolean getIsUserRegistered() {
        return mppokerJNI.GameItem_isUserRegistered_get(this.swigCPtr, this);
    }

    public boolean getIsZoom() {
        return mppokerJNI.GameItem_isZoom_get(this.swigCPtr, this);
    }

    public long getLastEntryTime() {
        return mppokerJNI.GameItem_lastEntryTime_get(this.swigCPtr, this);
    }

    public long getLateRegEnds() {
        return mppokerJNI.GameItem_lateRegEnds_get(this.swigCPtr, this);
    }

    public long getLoBet() {
        return mppokerJNI.GameItem_loBet_get(this.swigCPtr, this);
    }

    public long getMaxBuyIn() {
        return mppokerJNI.GameItem_maxBuyIn_get(this.swigCPtr, this);
    }

    public long getMaxPayout() {
        return mppokerJNI.GameItem_maxPayout_get(this.swigCPtr, this);
    }

    public short getMaxPerTable() {
        return mppokerJNI.GameItem_maxPerTable_get(this.swigCPtr, this);
    }

    public long getMaxPlayers() {
        return mppokerJNI.GameItem_maxPlayers_get(this.swigCPtr, this);
    }

    public long getMaxWinToDisplay() {
        return mppokerJNI.GameItem_maxWinToDisplay_get(this.swigCPtr, this);
    }

    public long getMinBuyIn() {
        return mppokerJNI.GameItem_minBuyIn_get(this.swigCPtr, this);
    }

    public short getMinPerTable() {
        return mppokerJNI.GameItem_minPerTable_get(this.swigCPtr, this);
    }

    public long getMinPlayers() {
        return mppokerJNI.GameItem_minPlayers_get(this.swigCPtr, this);
    }

    @NonNull
    public String getMobileName() {
        return mppokerJNI.GameItem_mobileName_get(this.swigCPtr, this);
    }

    @NonNull
    public String getName() {
        return mppokerJNI.GameItem_name_get(this.swigCPtr, this);
    }

    public int getNumReentries() {
        return mppokerJNI.GameItem_numReentries_get(this.swigCPtr, this);
    }

    @NonNull
    public PKRPotStructure getPotStructure() {
        return PKRPotStructure.swigToEnum(mppokerJNI.GameItem_potStructure_get(this.swigCPtr, this));
    }

    public BigInteger getPrimaryId() {
        return mppokerJNI.GameItem_primaryId_get(this.swigCPtr, this);
    }

    public long getPrizePool() {
        return mppokerJNI.GameItem_prizePool_get(this.swigCPtr, this);
    }

    @NonNull
    public PKRPrizeUnit getPrizeUnit() {
        return PKRPrizeUnit.swigToEnum(mppokerJNI.GameItem_prizeUnit_get(this.swigCPtr, this));
    }

    public boolean getProgressiveKnockout() {
        return mppokerJNI.GameItem_progressiveKnockout_get(this.swigCPtr, this);
    }

    public long getRake() {
        return mppokerJNI.GameItem_rake_get(this.swigCPtr, this);
    }

    @NonNull
    public String getSagPromoBuyInAmount() {
        return mppokerJNI.GameItem_sagPromoBuyInAmount_get(this.swigCPtr, this);
    }

    @NonNull
    public String getSagPromoDescr() {
        return mppokerJNI.GameItem_sagPromoDescr_get(this.swigCPtr, this);
    }

    @NonNull
    public String getSagPromoPayoutAmount() {
        return mppokerJNI.GameItem_sagPromoPayoutAmount_get(this.swigCPtr, this);
    }

    @NonNull
    public String getSagPromoPayoutText() {
        return mppokerJNI.GameItem_sagPromoPayoutText_get(this.swigCPtr, this);
    }

    @NonNull
    public String getSagPromoPrizePoolDescr() {
        return mppokerJNI.GameItem_sagPromoPrizePoolDescr_get(this.swigCPtr, this);
    }

    @NonNull
    public String getSagPromoSpeed() {
        return mppokerJNI.GameItem_sagPromoSpeed_get(this.swigCPtr, this);
    }

    public BigInteger getSatelliteTargetId() {
        return mppokerJNI.GameItem_satelliteTargetId_get(this.swigCPtr, this);
    }

    @NonNull
    public String getSatelliteTargetName() {
        return mppokerJNI.GameItem_satelliteTargetName_get(this.swigCPtr, this);
    }

    public long getSecondaryId() {
        return mppokerJNI.GameItem_secondaryId_get(this.swigCPtr, this);
    }

    public NGTournSpeedTypes getSpeed() {
        return NGTournSpeedTypes.swigToEnum(mppokerJNI.GameItem_speed_get(this.swigCPtr, this));
    }

    public int getStartDelayMinutes() {
        return mppokerJNI.GameItem_startDelayMinutes_get(this.swigCPtr, this);
    }

    public long getStartTime() {
        return mppokerJNI.GameItem_startTime_get(this.swigCPtr, this);
    }

    public long getTargetTournEntryNum() {
        return mppokerJNI.GameItem_targetTournEntryNum_get(this.swigCPtr, this);
    }

    public VectorString getTicketNames() {
        long GameItem_ticketNames_get = mppokerJNI.GameItem_ticketNames_get(this.swigCPtr, this);
        if (GameItem_ticketNames_get == 0) {
            return null;
        }
        return new VectorString(GameItem_ticketNames_get, false);
    }

    @NonNull
    public PKRTournGroupTypes getTournGroup() {
        return PKRTournGroupTypes.swigToEnum(mppokerJNI.GameItem_tournGroup_get(this.swigCPtr, this));
    }

    @NonNull
    public String getTournGroupNameStr() {
        return mppokerJNI.GameItem_tournGroupNameStr_get(this.swigCPtr, this);
    }

    @NonNull
    public PKRTournStatus getTournStatus() {
        return PKRTournStatus.swigToEnum(mppokerJNI.GameItem_tournStatus_get(this.swigCPtr, this));
    }

    public long getTournVariantFlags() {
        return mppokerJNI.GameItem_tournVariantFlags_get(this.swigCPtr, this);
    }

    public BigInteger getTournamentId() {
        return mppokerJNI.GameItem_tournamentId_get(this.swigCPtr, this);
    }

    public PKRGameItemType getType() {
        return PKRGameItemType.swigToEnum(mppokerJNI.GameItem_type_get(this.swigCPtr, this));
    }

    public boolean getUserHasTicket() {
        return mppokerJNI.GameItem_userHasTicket_get(this.swigCPtr, this);
    }

    public VectorInt64 getVariableAntes() {
        long GameItem_variableAntes_get = mppokerJNI.GameItem_variableAntes_get(this.swigCPtr, this);
        if (GameItem_variableAntes_get == 0) {
            return null;
        }
        return new VectorInt64(GameItem_variableAntes_get, false);
    }

    public void setAmountOnHead(long j10) {
        mppokerJNI.GameItem_amountOnHead_set(this.swigCPtr, this, j10);
    }

    public void setAnte(long j10) {
        mppokerJNI.GameItem_ante_set(this.swigCPtr, this, j10);
    }

    public void setAwards(VectorTournAward vectorTournAward) {
        mppokerJNI.GameItem_awards_set(this.swigCPtr, this, VectorTournAward.getCPtr(vectorTournAward), vectorTournAward);
    }

    public void setBlinds(VectorInt64 vectorInt64) {
        mppokerJNI.GameItem_blinds_set(this.swigCPtr, this, VectorInt64.getCPtr(vectorInt64), vectorInt64);
    }

    public void setBounty(long j10) {
        mppokerJNI.GameItem_bounty_set(this.swigCPtr, this, j10);
    }

    public void setBuyInType(@NonNull PKRTableBuyInType pKRTableBuyInType) {
        mppokerJNI.GameItem_buyInType_set(this.swigCPtr, this, pKRTableBuyInType.swigValue());
    }

    public void setCap(long j10) {
        mppokerJNI.GameItem_cap_set(this.swigCPtr, this, j10);
    }

    public void setClubId(long j10) {
        mppokerJNI.GameItem_clubId_set(this.swigCPtr, this, j10);
    }

    public void setCurrency(@NonNull String str) {
        mppokerJNI.GameItem_currency_set(this.swigCPtr, this, str);
    }

    public void setCustomSpeedName(@NonNull String str) {
        mppokerJNI.GameItem_customSpeedName_set(this.swigCPtr, this, str);
    }

    public void setEnabled(boolean z10) {
        mppokerJNI.GameItem_enabled_set(this.swigCPtr, this, z10);
    }

    public void setEntrants(long j10) {
        mppokerJNI.GameItem_entrants_set(this.swigCPtr, this, j10);
    }

    public void setFppBuyIn(long j10) {
        mppokerJNI.GameItem_fppBuyIn_set(this.swigCPtr, this, j10);
    }

    public void setGameType(PKRGameType pKRGameType) {
        mppokerJNI.GameItem_gameType_set(this.swigCPtr, this, pKRGameType.swigValue());
    }

    public void setGameTypeName(@NonNull String str) {
        mppokerJNI.GameItem_gameTypeName_set(this.swigCPtr, this, str);
    }

    public void setHandType(@NonNull PKRHandType pKRHandType) {
        mppokerJNI.GameItem_handType_set(this.swigCPtr, this, pKRHandType.swigValue());
    }

    public void setHasVideoChat(boolean z10) {
        mppokerJNI.GameItem_hasVideoChat_set(this.swigCPtr, this, z10);
    }

    public void setHiBet(long j10) {
        mppokerJNI.GameItem_hiBet_set(this.swigCPtr, this, j10);
    }

    public void setIsButtonBlind(boolean z10) {
        mppokerJNI.GameItem_isButtonBlind_set(this.swigCPtr, this, z10);
    }

    public void setIsEarlyBird(boolean z10) {
        mppokerJNI.GameItem_isEarlyBird_set(this.swigCPtr, this, z10);
    }

    public void setIsHiLo(boolean z10) {
        mppokerJNI.GameItem_isHiLo_set(this.swigCPtr, this, z10);
    }

    public void setIsPlayMoney(boolean z10) {
        mppokerJNI.GameItem_isPlayMoney_set(this.swigCPtr, this, z10);
    }

    public void setIsPoolBlocked(boolean z10) {
        mppokerJNI.GameItem_isPoolBlocked_set(this.swigCPtr, this, z10);
    }

    public void setIsPwdProtected(boolean z10) {
        mppokerJNI.GameItem_isPwdProtected_set(this.swigCPtr, this, z10);
    }

    public void setIsRegistrationOpen(boolean z10) {
        mppokerJNI.GameItem_isRegistrationOpen_set(this.swigCPtr, this, z10);
    }

    public void setIsRestricted(boolean z10) {
        mppokerJNI.GameItem_isRestricted_set(this.swigCPtr, this, z10);
    }

    public void setIsStealth(boolean z10) {
        mppokerJNI.GameItem_isStealth_set(this.swigCPtr, this, z10);
    }

    public void setIsUserRegistered(boolean z10) {
        mppokerJNI.GameItem_isUserRegistered_set(this.swigCPtr, this, z10);
    }

    public void setIsZoom(boolean z10) {
        mppokerJNI.GameItem_isZoom_set(this.swigCPtr, this, z10);
    }

    public void setLastEntryTime(long j10) {
        mppokerJNI.GameItem_lastEntryTime_set(this.swigCPtr, this, j10);
    }

    public void setLateRegEnds(long j10) {
        mppokerJNI.GameItem_lateRegEnds_set(this.swigCPtr, this, j10);
    }

    public void setLoBet(long j10) {
        mppokerJNI.GameItem_loBet_set(this.swigCPtr, this, j10);
    }

    public void setMaxBuyIn(long j10) {
        mppokerJNI.GameItem_maxBuyIn_set(this.swigCPtr, this, j10);
    }

    public void setMaxPayout(long j10) {
        mppokerJNI.GameItem_maxPayout_set(this.swigCPtr, this, j10);
    }

    public void setMaxPerTable(short s10) {
        mppokerJNI.GameItem_maxPerTable_set(this.swigCPtr, this, s10);
    }

    public void setMaxPlayers(long j10) {
        mppokerJNI.GameItem_maxPlayers_set(this.swigCPtr, this, j10);
    }

    public void setMaxWinToDisplay(long j10) {
        mppokerJNI.GameItem_maxWinToDisplay_set(this.swigCPtr, this, j10);
    }

    public void setMinBuyIn(long j10) {
        mppokerJNI.GameItem_minBuyIn_set(this.swigCPtr, this, j10);
    }

    public void setMinPerTable(short s10) {
        mppokerJNI.GameItem_minPerTable_set(this.swigCPtr, this, s10);
    }

    public void setMinPlayers(long j10) {
        mppokerJNI.GameItem_minPlayers_set(this.swigCPtr, this, j10);
    }

    public void setMobileName(@NonNull String str) {
        mppokerJNI.GameItem_mobileName_set(this.swigCPtr, this, str);
    }

    public void setName(@NonNull String str) {
        mppokerJNI.GameItem_name_set(this.swigCPtr, this, str);
    }

    public void setNumReentries(int i10) {
        mppokerJNI.GameItem_numReentries_set(this.swigCPtr, this, i10);
    }

    public void setPotStructure(@NonNull PKRPotStructure pKRPotStructure) {
        mppokerJNI.GameItem_potStructure_set(this.swigCPtr, this, pKRPotStructure.swigValue());
    }

    public void setPrimaryId(BigInteger bigInteger) {
        mppokerJNI.GameItem_primaryId_set(this.swigCPtr, this, bigInteger);
    }

    public void setPrizePool(long j10) {
        mppokerJNI.GameItem_prizePool_set(this.swigCPtr, this, j10);
    }

    public void setPrizeUnit(@NonNull PKRPrizeUnit pKRPrizeUnit) {
        mppokerJNI.GameItem_prizeUnit_set(this.swigCPtr, this, pKRPrizeUnit.swigValue());
    }

    public void setProgressiveKnockout(boolean z10) {
        mppokerJNI.GameItem_progressiveKnockout_set(this.swigCPtr, this, z10);
    }

    public void setRake(long j10) {
        mppokerJNI.GameItem_rake_set(this.swigCPtr, this, j10);
    }

    public void setSagPromoBuyInAmount(@NonNull String str) {
        mppokerJNI.GameItem_sagPromoBuyInAmount_set(this.swigCPtr, this, str);
    }

    public void setSagPromoDescr(@NonNull String str) {
        mppokerJNI.GameItem_sagPromoDescr_set(this.swigCPtr, this, str);
    }

    public void setSagPromoPayoutAmount(@NonNull String str) {
        mppokerJNI.GameItem_sagPromoPayoutAmount_set(this.swigCPtr, this, str);
    }

    public void setSagPromoPayoutText(@NonNull String str) {
        mppokerJNI.GameItem_sagPromoPayoutText_set(this.swigCPtr, this, str);
    }

    public void setSagPromoPrizePoolDescr(@NonNull String str) {
        mppokerJNI.GameItem_sagPromoPrizePoolDescr_set(this.swigCPtr, this, str);
    }

    public void setSagPromoSpeed(@NonNull String str) {
        mppokerJNI.GameItem_sagPromoSpeed_set(this.swigCPtr, this, str);
    }

    public void setSatelliteTargetId(BigInteger bigInteger) {
        mppokerJNI.GameItem_satelliteTargetId_set(this.swigCPtr, this, bigInteger);
    }

    public void setSatelliteTargetName(@NonNull String str) {
        mppokerJNI.GameItem_satelliteTargetName_set(this.swigCPtr, this, str);
    }

    public void setSecondaryId(long j10) {
        mppokerJNI.GameItem_secondaryId_set(this.swigCPtr, this, j10);
    }

    public void setSpeed(NGTournSpeedTypes nGTournSpeedTypes) {
        mppokerJNI.GameItem_speed_set(this.swigCPtr, this, nGTournSpeedTypes.swigValue());
    }

    public void setStartDelayMinutes(int i10) {
        mppokerJNI.GameItem_startDelayMinutes_set(this.swigCPtr, this, i10);
    }

    public void setStartTime(long j10) {
        mppokerJNI.GameItem_startTime_set(this.swigCPtr, this, j10);
    }

    public void setTargetTournEntryNum(long j10) {
        mppokerJNI.GameItem_targetTournEntryNum_set(this.swigCPtr, this, j10);
    }

    public void setTicketNames(VectorString vectorString) {
        mppokerJNI.GameItem_ticketNames_set(this.swigCPtr, this, VectorString.getCPtr(vectorString), vectorString);
    }

    public void setTournGroup(@NonNull PKRTournGroupTypes pKRTournGroupTypes) {
        mppokerJNI.GameItem_tournGroup_set(this.swigCPtr, this, pKRTournGroupTypes.swigValue());
    }

    public void setTournGroupNameStr(@NonNull String str) {
        mppokerJNI.GameItem_tournGroupNameStr_set(this.swigCPtr, this, str);
    }

    public void setTournStatus(@NonNull PKRTournStatus pKRTournStatus) {
        mppokerJNI.GameItem_tournStatus_set(this.swigCPtr, this, pKRTournStatus.swigValue());
    }

    public void setTournVariantFlags(long j10) {
        mppokerJNI.GameItem_tournVariantFlags_set(this.swigCPtr, this, j10);
    }

    public void setTournamentId(BigInteger bigInteger) {
        mppokerJNI.GameItem_tournamentId_set(this.swigCPtr, this, bigInteger);
    }

    public void setType(PKRGameItemType pKRGameItemType) {
        mppokerJNI.GameItem_type_set(this.swigCPtr, this, pKRGameItemType.swigValue());
    }

    public void setUserHasTicket(boolean z10) {
        mppokerJNI.GameItem_userHasTicket_set(this.swigCPtr, this, z10);
    }

    public void setVariableAntes(VectorInt64 vectorInt64) {
        mppokerJNI.GameItem_variableAntes_set(this.swigCPtr, this, VectorInt64.getCPtr(vectorInt64), vectorInt64);
    }

    public String toString() {
        return mppokerJNI.GameItem_toString(this.swigCPtr, this);
    }

    public GameItem() {
        this(mppokerJNI.new_GameItem(), true);
    }
}
