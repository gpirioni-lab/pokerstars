package com.pokerstars.mppoker;

import androidx.annotation.NonNull;
import java.math.BigInteger;

public class ProgressivePlusProvider {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    protected ProgressivePlusProvider(long j10, boolean z10) {
        this.swigCMemOwn = z10;
        this.swigCPtr = j10;
    }

    protected static long getCPtr(ProgressivePlusProvider progressivePlusProvider) {
        if (progressivePlusProvider == null) {
            return 0;
        }
        return progressivePlusProvider.swigCPtr;
    }

    protected static long swigRelease(ProgressivePlusProvider progressivePlusProvider) {
        if (progressivePlusProvider == null) {
            return 0;
        }
        if (progressivePlusProvider.swigCMemOwn) {
            long j10 = progressivePlusProvider.swigCPtr;
            progressivePlusProvider.swigCMemOwn = false;
            progressivePlusProvider.delete();
            return j10;
        }
        throw new RuntimeException("Cannot release ownership as memory is not owned");
    }

    public long continuePlay(BigInteger bigInteger) {
        return mppokerJNI.ProgressivePlusProvider_continuePlay(this.swigCPtr, this, bigInteger);
    }

    public synchronized void delete() {
        long j10 = this.swigCPtr;
        if (j10 != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                mppokerJNI.delete_ProgressivePlusProvider(j10);
            }
            this.swigCPtr = 0;
        }
    }

    /* access modifiers changed from: protected */
    public void finalize() {
        delete();
    }

    public VectorBuyInTierInfo getBuyInTierInfo() {
        return new VectorBuyInTierInfo(mppokerJNI.ProgressivePlusProvider_getBuyInTierInfo(this.swigCPtr, this), true);
    }

    public String getDescription() {
        return mppokerJNI.ProgressivePlusProvider_getDescription(this.swigCPtr, this);
    }

    public VectorProgressivePlusEntry getEntries() {
        return new VectorProgressivePlusEntry(mppokerJNI.ProgressivePlusProvider_getEntries(this.swigCPtr, this), true);
    }

    public Featured getFeatured() {
        return new Featured(mppokerJNI.ProgressivePlusProvider_getFeatured(this.swigCPtr, this), true);
    }

    public ProgressivePlusInfo getInfo() {
        return new ProgressivePlusInfo(mppokerJNI.ProgressivePlusProvider_getInfo(this.swigCPtr, this), true);
    }

    public VectorString getPersonalBests() {
        return new VectorString(mppokerJNI.ProgressivePlusProvider_getPersonalBests(this.swigCPtr, this), true);
    }

    public String getTableDesc(BigInteger bigInteger) {
        return mppokerJNI.ProgressivePlusProvider_getTableDesc(this.swigCPtr, this, bigInteger);
    }

    public void onContinuePlay(long j10) {
        if (getClass() == ProgressivePlusProvider.class) {
            mppokerJNI.ProgressivePlusProvider_onContinuePlay(this.swigCPtr, this, j10);
        } else {
            mppokerJNI.ProgressivePlusProvider_onContinuePlaySwigExplicitProgressivePlusProvider(this.swigCPtr, this, j10);
        }
    }

    public void onContinuePlayError(@NonNull Error error) {
        if (getClass() == ProgressivePlusProvider.class) {
            mppokerJNI.ProgressivePlusProvider_onContinuePlayError(this.swigCPtr, this, Error.getCPtr(error), error);
            return;
        }
        mppokerJNI.ProgressivePlusProvider_onContinuePlayErrorSwigExplicitProgressivePlusProvider(this.swigCPtr, this, Error.getCPtr(error), error);
    }

    public void onEntriesError(@NonNull Error error) {
        if (getClass() == ProgressivePlusProvider.class) {
            mppokerJNI.ProgressivePlusProvider_onEntriesError(this.swigCPtr, this, Error.getCPtr(error), error);
            return;
        }
        mppokerJNI.ProgressivePlusProvider_onEntriesErrorSwigExplicitProgressivePlusProvider(this.swigCPtr, this, Error.getCPtr(error), error);
    }

    public void onEntriesUpdated(long j10) {
        if (getClass() == ProgressivePlusProvider.class) {
            mppokerJNI.ProgressivePlusProvider_onEntriesUpdated(this.swigCPtr, this, j10);
        } else {
            mppokerJNI.ProgressivePlusProvider_onEntriesUpdatedSwigExplicitProgressivePlusProvider(this.swigCPtr, this, j10);
        }
    }

    public void onFeaturedUpdated() {
        if (getClass() == ProgressivePlusProvider.class) {
            mppokerJNI.ProgressivePlusProvider_onFeaturedUpdated(this.swigCPtr, this);
        } else {
            mppokerJNI.ProgressivePlusProvider_onFeaturedUpdatedSwigExplicitProgressivePlusProvider(this.swigCPtr, this);
        }
    }

    public void onInfoUpdated() {
        if (getClass() == ProgressivePlusProvider.class) {
            mppokerJNI.ProgressivePlusProvider_onInfoUpdated(this.swigCPtr, this);
        } else {
            mppokerJNI.ProgressivePlusProvider_onInfoUpdatedSwigExplicitProgressivePlusProvider(this.swigCPtr, this);
        }
    }

    public void onPausePlay(long j10) {
        if (getClass() == ProgressivePlusProvider.class) {
            mppokerJNI.ProgressivePlusProvider_onPausePlay(this.swigCPtr, this, j10);
        } else {
            mppokerJNI.ProgressivePlusProvider_onPausePlaySwigExplicitProgressivePlusProvider(this.swigCPtr, this, j10);
        }
    }

    public void onPausePlayError(@NonNull Error error) {
        if (getClass() == ProgressivePlusProvider.class) {
            mppokerJNI.ProgressivePlusProvider_onPausePlayError(this.swigCPtr, this, Error.getCPtr(error), error);
            return;
        }
        mppokerJNI.ProgressivePlusProvider_onPausePlayErrorSwigExplicitProgressivePlusProvider(this.swigCPtr, this, Error.getCPtr(error), error);
    }

    public void onUnregisterError(@NonNull Error error) {
        if (getClass() == ProgressivePlusProvider.class) {
            mppokerJNI.ProgressivePlusProvider_onUnregisterError(this.swigCPtr, this, Error.getCPtr(error), error);
            return;
        }
        mppokerJNI.ProgressivePlusProvider_onUnregisterErrorSwigExplicitProgressivePlusProvider(this.swigCPtr, this, Error.getCPtr(error), error);
    }

    public void onUnregistered(long j10) {
        if (getClass() == ProgressivePlusProvider.class) {
            mppokerJNI.ProgressivePlusProvider_onUnregistered(this.swigCPtr, this, j10);
        } else {
            mppokerJNI.ProgressivePlusProvider_onUnregisteredSwigExplicitProgressivePlusProvider(this.swigCPtr, this, j10);
        }
    }

    public long pausePlay(BigInteger bigInteger) {
        return mppokerJNI.ProgressivePlusProvider_pausePlay(this.swigCPtr, this, bigInteger);
    }

    public long requestEntries() {
        return mppokerJNI.ProgressivePlusProvider_requestEntries(this.swigCPtr, this);
    }

    public long startBuyin(long j10) {
        return mppokerJNI.ProgressivePlusProvider_startBuyin(this.swigCPtr, this, j10);
    }

    /* access modifiers changed from: protected */
    public void swigDirectorDisconnect() {
        this.swigCMemOwn = false;
        delete();
    }

    public void swigReleaseOwnership() {
        this.swigCMemOwn = false;
        mppokerJNI.ProgressivePlusProvider_change_ownership(this, this.swigCPtr, false);
    }

    public void swigTakeOwnership() {
        this.swigCMemOwn = true;
        mppokerJNI.ProgressivePlusProvider_change_ownership(this, this.swigCPtr, true);
    }

    public long unregister(BigInteger bigInteger) {
        return mppokerJNI.ProgressivePlusProvider_unregister(this.swigCPtr, this, bigInteger);
    }

    public static class BuyInTierInfo {
        protected transient boolean swigCMemOwn;
        private transient long swigCPtr;

        protected BuyInTierInfo(long j10, boolean z10) {
            this.swigCMemOwn = z10;
            this.swigCPtr = j10;
        }

        protected static long getCPtr(BuyInTierInfo buyInTierInfo) {
            if (buyInTierInfo == null) {
                return 0;
            }
            return buyInTierInfo.swigCPtr;
        }

        protected static long swigRelease(BuyInTierInfo buyInTierInfo) {
            if (buyInTierInfo == null) {
                return 0;
            }
            if (buyInTierInfo.swigCMemOwn) {
                long j10 = buyInTierInfo.swigCPtr;
                buyInTierInfo.swigCMemOwn = false;
                buyInTierInfo.delete();
                return j10;
            }
            throw new RuntimeException("Cannot release ownership as memory is not owned");
        }

        public synchronized void delete() {
            long j10 = this.swigCPtr;
            if (j10 != 0) {
                if (this.swigCMemOwn) {
                    this.swigCMemOwn = false;
                    mppokerJNI.delete_ProgressivePlusProvider_BuyInTierInfo(j10);
                }
                this.swigCPtr = 0;
            }
        }

        /* access modifiers changed from: protected */
        public void finalize() {
            delete();
        }

        public long getBuyIn() {
            return mppokerJNI.ProgressivePlusProvider_BuyInTierInfo_buyIn_get(this.swigCPtr, this);
        }

        public long getBuyInTierId() {
            return mppokerJNI.ProgressivePlusProvider_BuyInTierInfo_buyInTierId_get(this.swigCPtr, this);
        }

        public boolean getIsDefault() {
            return mppokerJNI.ProgressivePlusProvider_BuyInTierInfo_isDefault_get(this.swigCPtr, this);
        }

        public long getRake() {
            return mppokerJNI.ProgressivePlusProvider_BuyInTierInfo_rake_get(this.swigCPtr, this);
        }

        public boolean getUserHasTicket() {
            return mppokerJNI.ProgressivePlusProvider_BuyInTierInfo_userHasTicket_get(this.swigCPtr, this);
        }

        public void setBuyIn(long j10) {
            mppokerJNI.ProgressivePlusProvider_BuyInTierInfo_buyIn_set(this.swigCPtr, this, j10);
        }

        public void setBuyInTierId(long j10) {
            mppokerJNI.ProgressivePlusProvider_BuyInTierInfo_buyInTierId_set(this.swigCPtr, this, j10);
        }

        public void setIsDefault(boolean z10) {
            mppokerJNI.ProgressivePlusProvider_BuyInTierInfo_isDefault_set(this.swigCPtr, this, z10);
        }

        public void setRake(long j10) {
            mppokerJNI.ProgressivePlusProvider_BuyInTierInfo_rake_set(this.swigCPtr, this, j10);
        }

        public void setUserHasTicket(boolean z10) {
            mppokerJNI.ProgressivePlusProvider_BuyInTierInfo_userHasTicket_set(this.swigCPtr, this, z10);
        }

        public BuyInTierInfo() {
            this(mppokerJNI.new_ProgressivePlusProvider_BuyInTierInfo(), true);
        }
    }

    public static class Featured {
        protected transient boolean swigCMemOwn;
        private transient long swigCPtr;

        protected Featured(long j10, boolean z10) {
            this.swigCMemOwn = z10;
            this.swigCPtr = j10;
        }

        protected static long getCPtr(Featured featured) {
            if (featured == null) {
                return 0;
            }
            return featured.swigCPtr;
        }

        protected static long swigRelease(Featured featured) {
            if (featured == null) {
                return 0;
            }
            if (featured.swigCMemOwn) {
                long j10 = featured.swigCPtr;
                featured.swigCMemOwn = false;
                featured.delete();
                return j10;
            }
            throw new RuntimeException("Cannot release ownership as memory is not owned");
        }

        public synchronized void delete() {
            long j10 = this.swigCPtr;
            if (j10 != 0) {
                if (this.swigCMemOwn) {
                    this.swigCMemOwn = false;
                    mppokerJNI.delete_ProgressivePlusProvider_Featured(j10);
                }
                this.swigCPtr = 0;
            }
        }

        /* access modifiers changed from: protected */
        public void finalize() {
            delete();
        }

        public VectorProgressivePlusFeaturedFinisher getFeaturedFinishers() {
            long ProgressivePlusProvider_Featured_featuredFinishers_get = mppokerJNI.ProgressivePlusProvider_Featured_featuredFinishers_get(this.swigCPtr, this);
            if (ProgressivePlusProvider_Featured_featuredFinishers_get == 0) {
                return null;
            }
            return new VectorProgressivePlusFeaturedFinisher(ProgressivePlusProvider_Featured_featuredFinishers_get, false);
        }

        public VectorProgressivePlusFeaturedKO getFeaturedKOs() {
            long ProgressivePlusProvider_Featured_featuredKOs_get = mppokerJNI.ProgressivePlusProvider_Featured_featuredKOs_get(this.swigCPtr, this);
            if (ProgressivePlusProvider_Featured_featuredKOs_get == 0) {
                return null;
            }
            return new VectorProgressivePlusFeaturedKO(ProgressivePlusProvider_Featured_featuredKOs_get, false);
        }

        public VectorProgressivePlusFeaturedKO getKoHallOfFame() {
            long ProgressivePlusProvider_Featured_koHallOfFame_get = mppokerJNI.ProgressivePlusProvider_Featured_koHallOfFame_get(this.swigCPtr, this);
            if (ProgressivePlusProvider_Featured_koHallOfFame_get == 0) {
                return null;
            }
            return new VectorProgressivePlusFeaturedKO(ProgressivePlusProvider_Featured_koHallOfFame_get, false);
        }

        public void setFeaturedFinishers(VectorProgressivePlusFeaturedFinisher vectorProgressivePlusFeaturedFinisher) {
            mppokerJNI.ProgressivePlusProvider_Featured_featuredFinishers_set(this.swigCPtr, this, VectorProgressivePlusFeaturedFinisher.getCPtr(vectorProgressivePlusFeaturedFinisher), vectorProgressivePlusFeaturedFinisher);
        }

        public void setFeaturedKOs(VectorProgressivePlusFeaturedKO vectorProgressivePlusFeaturedKO) {
            mppokerJNI.ProgressivePlusProvider_Featured_featuredKOs_set(this.swigCPtr, this, VectorProgressivePlusFeaturedKO.getCPtr(vectorProgressivePlusFeaturedKO), vectorProgressivePlusFeaturedKO);
        }

        public void setKoHallOfFame(VectorProgressivePlusFeaturedKO vectorProgressivePlusFeaturedKO) {
            mppokerJNI.ProgressivePlusProvider_Featured_koHallOfFame_set(this.swigCPtr, this, VectorProgressivePlusFeaturedKO.getCPtr(vectorProgressivePlusFeaturedKO), vectorProgressivePlusFeaturedKO);
        }

        public Featured() {
            this(mppokerJNI.new_ProgressivePlusProvider_Featured(), true);
        }
    }

    public static class FeaturedFinisher {
        protected transient boolean swigCMemOwn;
        private transient long swigCPtr;

        protected FeaturedFinisher(long j10, boolean z10) {
            this.swigCMemOwn = z10;
            this.swigCPtr = j10;
        }

        protected static long getCPtr(FeaturedFinisher featuredFinisher) {
            if (featuredFinisher == null) {
                return 0;
            }
            return featuredFinisher.swigCPtr;
        }

        protected static long swigRelease(FeaturedFinisher featuredFinisher) {
            if (featuredFinisher == null) {
                return 0;
            }
            if (featuredFinisher.swigCMemOwn) {
                long j10 = featuredFinisher.swigCPtr;
                featuredFinisher.swigCMemOwn = false;
                featuredFinisher.delete();
                return j10;
            }
            throw new RuntimeException("Cannot release ownership as memory is not owned");
        }

        public synchronized void delete() {
            long j10 = this.swigCPtr;
            if (j10 != 0) {
                if (this.swigCMemOwn) {
                    this.swigCMemOwn = false;
                    mppokerJNI.delete_ProgressivePlusProvider_FeaturedFinisher(j10);
                }
                this.swigCPtr = 0;
            }
        }

        /* access modifiers changed from: protected */
        public void finalize() {
            delete();
        }

        public BigInteger getCashoutAmount() {
            return mppokerJNI.ProgressivePlusProvider_FeaturedFinisher_cashoutAmount_get(this.swigCPtr, this);
        }

        public BigInteger getTotalKOAmount() {
            return mppokerJNI.ProgressivePlusProvider_FeaturedFinisher_totalKOAmount_get(this.swigCPtr, this);
        }

        @NonNull
        public String getUserId() {
            return mppokerJNI.ProgressivePlusProvider_FeaturedFinisher_userId_get(this.swigCPtr, this);
        }

        public void setCashoutAmount(BigInteger bigInteger) {
            mppokerJNI.ProgressivePlusProvider_FeaturedFinisher_cashoutAmount_set(this.swigCPtr, this, bigInteger);
        }

        public void setTotalKOAmount(BigInteger bigInteger) {
            mppokerJNI.ProgressivePlusProvider_FeaturedFinisher_totalKOAmount_set(this.swigCPtr, this, bigInteger);
        }

        public void setUserId(@NonNull String str) {
            mppokerJNI.ProgressivePlusProvider_FeaturedFinisher_userId_set(this.swigCPtr, this, str);
        }

        public FeaturedFinisher() {
            this(mppokerJNI.new_ProgressivePlusProvider_FeaturedFinisher(), true);
        }
    }

    public static class FeaturedKO {
        protected transient boolean swigCMemOwn;
        private transient long swigCPtr;

        protected FeaturedKO(long j10, boolean z10) {
            this.swigCMemOwn = z10;
            this.swigCPtr = j10;
        }

        protected static long getCPtr(FeaturedKO featuredKO) {
            if (featuredKO == null) {
                return 0;
            }
            return featuredKO.swigCPtr;
        }

        protected static long swigRelease(FeaturedKO featuredKO) {
            if (featuredKO == null) {
                return 0;
            }
            if (featuredKO.swigCMemOwn) {
                long j10 = featuredKO.swigCPtr;
                featuredKO.swigCMemOwn = false;
                featuredKO.delete();
                return j10;
            }
            throw new RuntimeException("Cannot release ownership as memory is not owned");
        }

        public synchronized void delete() {
            long j10 = this.swigCPtr;
            if (j10 != 0) {
                if (this.swigCMemOwn) {
                    this.swigCMemOwn = false;
                    mppokerJNI.delete_ProgressivePlusProvider_FeaturedKO(j10);
                }
                this.swigCPtr = 0;
            }
        }

        /* access modifiers changed from: protected */
        public void finalize() {
            delete();
        }

        public BigInteger getKnockedOutPlayerValue() {
            return mppokerJNI.ProgressivePlusProvider_FeaturedKO_knockedOutPlayerValue_get(this.swigCPtr, this);
        }

        public BigInteger getKoTime_t() {
            return mppokerJNI.ProgressivePlusProvider_FeaturedKO_koTime_t_get(this.swigCPtr, this);
        }

        @NonNull
        public String getUserId() {
            return mppokerJNI.ProgressivePlusProvider_FeaturedKO_userId_get(this.swigCPtr, this);
        }

        public BigInteger getWinAmount() {
            return mppokerJNI.ProgressivePlusProvider_FeaturedKO_winAmount_get(this.swigCPtr, this);
        }

        public void setKnockedOutPlayerValue(BigInteger bigInteger) {
            mppokerJNI.ProgressivePlusProvider_FeaturedKO_knockedOutPlayerValue_set(this.swigCPtr, this, bigInteger);
        }

        public void setKoTime_t(BigInteger bigInteger) {
            mppokerJNI.ProgressivePlusProvider_FeaturedKO_koTime_t_set(this.swigCPtr, this, bigInteger);
        }

        public void setUserId(@NonNull String str) {
            mppokerJNI.ProgressivePlusProvider_FeaturedKO_userId_set(this.swigCPtr, this, str);
        }

        public void setWinAmount(BigInteger bigInteger) {
            mppokerJNI.ProgressivePlusProvider_FeaturedKO_winAmount_set(this.swigCPtr, this, bigInteger);
        }

        public FeaturedKO() {
            this(mppokerJNI.new_ProgressivePlusProvider_FeaturedKO(), true);
        }
    }

    public static class ProgressivePlusEntry {
        protected transient boolean swigCMemOwn;
        private transient long swigCPtr;

        protected ProgressivePlusEntry(long j10, boolean z10) {
            this.swigCMemOwn = z10;
            this.swigCPtr = j10;
        }

        protected static long getCPtr(ProgressivePlusEntry progressivePlusEntry) {
            if (progressivePlusEntry == null) {
                return 0;
            }
            return progressivePlusEntry.swigCPtr;
        }

        protected static long swigRelease(ProgressivePlusEntry progressivePlusEntry) {
            if (progressivePlusEntry == null) {
                return 0;
            }
            if (progressivePlusEntry.swigCMemOwn) {
                long j10 = progressivePlusEntry.swigCPtr;
                progressivePlusEntry.swigCMemOwn = false;
                progressivePlusEntry.delete();
                return j10;
            }
            throw new RuntimeException("Cannot release ownership as memory is not owned");
        }

        public synchronized void delete() {
            long j10 = this.swigCPtr;
            if (j10 != 0) {
                if (this.swigCMemOwn) {
                    this.swigCMemOwn = false;
                    mppokerJNI.delete_ProgressivePlusProvider_ProgressivePlusEntry(j10);
                }
                this.swigCPtr = 0;
            }
        }

        /* access modifiers changed from: protected */
        public void finalize() {
            delete();
        }

        public long getAmountEarned() {
            return mppokerJNI.ProgressivePlusProvider_ProgressivePlusEntry_amountEarned_get(this.swigCPtr, this);
        }

        public long getAmountOnHead() {
            return mppokerJNI.ProgressivePlusProvider_ProgressivePlusEntry_amountOnHead_get(this.swigCPtr, this);
        }

        public long getBuyInTierId() {
            return mppokerJNI.ProgressivePlusProvider_ProgressivePlusEntry_buyInTierId_get(this.swigCPtr, this);
        }

        public boolean getCanUnregister() {
            return mppokerJNI.ProgressivePlusProvider_ProgressivePlusEntry_canUnregister_get(this.swigCPtr, this);
        }

        public BigInteger getPppEntryId() {
            return mppokerJNI.ProgressivePlusProvider_ProgressivePlusEntry_pppEntryId_get(this.swigCPtr, this);
        }

        public PKRPPPEntryStatus getStatus() {
            return PKRPPPEntryStatus.swigToEnum(mppokerJNI.ProgressivePlusProvider_ProgressivePlusEntry_status_get(this.swigCPtr, this));
        }

        public BigInteger getTournId() {
            return mppokerJNI.ProgressivePlusProvider_ProgressivePlusEntry_tournId_get(this.swigCPtr, this);
        }

        public void setAmountEarned(long j10) {
            mppokerJNI.ProgressivePlusProvider_ProgressivePlusEntry_amountEarned_set(this.swigCPtr, this, j10);
        }

        public void setAmountOnHead(long j10) {
            mppokerJNI.ProgressivePlusProvider_ProgressivePlusEntry_amountOnHead_set(this.swigCPtr, this, j10);
        }

        public void setBuyInTierId(long j10) {
            mppokerJNI.ProgressivePlusProvider_ProgressivePlusEntry_buyInTierId_set(this.swigCPtr, this, j10);
        }

        public void setCanUnregister(boolean z10) {
            mppokerJNI.ProgressivePlusProvider_ProgressivePlusEntry_canUnregister_set(this.swigCPtr, this, z10);
        }

        public void setPppEntryId(BigInteger bigInteger) {
            mppokerJNI.ProgressivePlusProvider_ProgressivePlusEntry_pppEntryId_set(this.swigCPtr, this, bigInteger);
        }

        public void setStatus(PKRPPPEntryStatus pKRPPPEntryStatus) {
            mppokerJNI.ProgressivePlusProvider_ProgressivePlusEntry_status_set(this.swigCPtr, this, pKRPPPEntryStatus.swigValue());
        }

        public void setTournId(BigInteger bigInteger) {
            mppokerJNI.ProgressivePlusProvider_ProgressivePlusEntry_tournId_set(this.swigCPtr, this, bigInteger);
        }

        public ProgressivePlusEntry() {
            this(mppokerJNI.new_ProgressivePlusProvider_ProgressivePlusEntry(), true);
        }
    }

    public ProgressivePlusProvider(long j10) {
        this(mppokerJNI.new_ProgressivePlusProvider(j10), true);
        mppokerJNI.ProgressivePlusProvider_director_connect(this, this.swigCPtr, true, true);
    }
}
