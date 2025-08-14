package com.pokerstars.mppoker;

import androidx.annotation.NonNull;

public class BuyInProvider {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    protected BuyInProvider(long j10, boolean z10) {
        this.swigCMemOwn = z10;
        this.swigCPtr = j10;
    }

    protected static long getCPtr(BuyInProvider buyInProvider) {
        if (buyInProvider == null) {
            return 0;
        }
        return buyInProvider.swigCPtr;
    }

    protected static long swigRelease(BuyInProvider buyInProvider) {
        if (buyInProvider == null) {
            return 0;
        }
        if (buyInProvider.swigCMemOwn) {
            long j10 = buyInProvider.swigCPtr;
            buyInProvider.swigCMemOwn = false;
            buyInProvider.delete();
            return j10;
        }
        throw new RuntimeException("Cannot release ownership as memory is not owned");
    }

    public long buyIn(long j10, @NonNull String str) {
        return mppokerJNI.BuyInProvider_buyIn(this.swigCPtr, this, j10, str);
    }

    public synchronized void delete() {
        long j10 = this.swigCPtr;
        if (j10 != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                mppokerJNI.delete_BuyInProvider(j10);
            }
            this.swigCPtr = 0;
        }
    }

    /* access modifiers changed from: protected */
    public void finalize() {
        delete();
    }

    public String getExternalMiniGameUrlTag() {
        return mppokerJNI.BuyInProvider_getExternalMiniGameUrlTag(this.swigCPtr, this);
    }

    @NonNull
    public GameItem getGameItem() {
        return new GameItem(mppokerJNI.BuyInProvider_getGameItem(this.swigCPtr, this), true);
    }

    @NonNull
    public Info getInfo() {
        return new Info(mppokerJNI.BuyInProvider_getInfo(this.swigCPtr, this), true);
    }

    public boolean isInfoReady() {
        return mppokerJNI.BuyInProvider_isInfoReady(this.swigCPtr, this);
    }

    public long leave() {
        return mppokerJNI.BuyInProvider_leave(this.swigCPtr, this);
    }

    public void onBuyIn(long j10, @NonNull String str) {
        if (getClass() == BuyInProvider.class) {
            mppokerJNI.BuyInProvider_onBuyIn(this.swigCPtr, this, j10, str);
        } else {
            mppokerJNI.BuyInProvider_onBuyInSwigExplicitBuyInProvider(this.swigCPtr, this, j10, str);
        }
    }

    public void onBuyInError(@NonNull Error error) {
        if (getClass() == BuyInProvider.class) {
            mppokerJNI.BuyInProvider_onBuyInError(this.swigCPtr, this, Error.getCPtr(error), error);
            return;
        }
        mppokerJNI.BuyInProvider_onBuyInErrorSwigExplicitBuyInProvider(this.swigCPtr, this, Error.getCPtr(error), error);
    }

    public void onExternalMiniGameUrlTagUpdated() {
        if (getClass() == BuyInProvider.class) {
            mppokerJNI.BuyInProvider_onExternalMiniGameUrlTagUpdated(this.swigCPtr, this);
        } else {
            mppokerJNI.BuyInProvider_onExternalMiniGameUrlTagUpdatedSwigExplicitBuyInProvider(this.swigCPtr, this);
        }
    }

    public void onInfoUpdated() {
        if (getClass() == BuyInProvider.class) {
            mppokerJNI.BuyInProvider_onInfoUpdated(this.swigCPtr, this);
        } else {
            mppokerJNI.BuyInProvider_onInfoUpdatedSwigExplicitBuyInProvider(this.swigCPtr, this);
        }
    }

    public void onLeave(long j10) {
        if (getClass() == BuyInProvider.class) {
            mppokerJNI.BuyInProvider_onLeave(this.swigCPtr, this, j10);
        } else {
            mppokerJNI.BuyInProvider_onLeaveSwigExplicitBuyInProvider(this.swigCPtr, this, j10);
        }
    }

    public void onLeaveError(@NonNull Error error) {
        if (getClass() == BuyInProvider.class) {
            mppokerJNI.BuyInProvider_onLeaveError(this.swigCPtr, this, Error.getCPtr(error), error);
            return;
        }
        mppokerJNI.BuyInProvider_onLeaveErrorSwigExplicitBuyInProvider(this.swigCPtr, this, Error.getCPtr(error), error);
    }

    public void onStartError(@NonNull Error error) {
        if (getClass() == BuyInProvider.class) {
            mppokerJNI.BuyInProvider_onStartError(this.swigCPtr, this, Error.getCPtr(error), error);
            return;
        }
        mppokerJNI.BuyInProvider_onStartErrorSwigExplicitBuyInProvider(this.swigCPtr, this, Error.getCPtr(error), error);
    }

    public void onTableSeated() {
        if (getClass() == BuyInProvider.class) {
            mppokerJNI.BuyInProvider_onTableSeated(this.swigCPtr, this);
        } else {
            mppokerJNI.BuyInProvider_onTableSeatedSwigExplicitBuyInProvider(this.swigCPtr, this);
        }
    }

    public void restartBuyin() {
        mppokerJNI.BuyInProvider_restartBuyin(this.swigCPtr, this);
    }

    /* access modifiers changed from: protected */
    public void swigDirectorDisconnect() {
        this.swigCMemOwn = false;
        delete();
    }

    public void swigReleaseOwnership() {
        this.swigCMemOwn = false;
        mppokerJNI.BuyInProvider_change_ownership(this, this.swigCPtr, false);
    }

    public void swigTakeOwnership() {
        this.swigCMemOwn = true;
        mppokerJNI.BuyInProvider_change_ownership(this, this.swigCPtr, true);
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
                    mppokerJNI.delete_BuyInProvider_Info(j10);
                }
                this.swigCPtr = 0;
            }
        }

        /* access modifiers changed from: protected */
        public void finalize() {
            delete();
        }

        public long getAvailChips() {
            return mppokerJNI.BuyInProvider_Info_availChips_get(this.swigCPtr, this);
        }

        public VectorCurrencyBalance getBalances() {
            long BuyInProvider_Info_balances_get = mppokerJNI.BuyInProvider_Info_balances_get(this.swigCPtr, this);
            if (BuyInProvider_Info_balances_get == 0) {
                return null;
            }
            return new VectorCurrencyBalance(BuyInProvider_Info_balances_get, false);
        }

        public PKRBuyInMoneyInfo getBuyInMoneyInfo() {
            return PKRBuyInMoneyInfo.swigToEnum(mppokerJNI.BuyInProvider_Info_buyInMoneyInfo_get(this.swigCPtr, this));
        }

        public boolean getCanBuyIn() {
            return mppokerJNI.BuyInProvider_Info_canBuyIn_get(this.swigCPtr, this);
        }

        public boolean getCanLeave() {
            return mppokerJNI.BuyInProvider_Info_canLeave_get(this.swigCPtr, this);
        }

        public int getChipsQuantum() {
            return mppokerJNI.BuyInProvider_Info_chipsQuantum_get(this.swigCPtr, this);
        }

        public long getDefaultBuyIn() {
            return mppokerJNI.BuyInProvider_Info_defaultBuyIn_get(this.swigCPtr, this);
        }

        public boolean getHasTicket() {
            return mppokerJNI.BuyInProvider_Info_hasTicket_get(this.swigCPtr, this);
        }

        public boolean getIsFPP() {
            return mppokerJNI.BuyInProvider_Info_isFPP_get(this.swigCPtr, this);
        }

        public long getMaxBuyIn() {
            return mppokerJNI.BuyInProvider_Info_maxBuyIn_get(this.swigCPtr, this);
        }

        public long getMinBuyIn() {
            return mppokerJNI.BuyInProvider_Info_minBuyIn_get(this.swigCPtr, this);
        }

        public boolean getNeedTicket() {
            return mppokerJNI.BuyInProvider_Info_needTicket_get(this.swigCPtr, this);
        }

        public long getPlaceInList() {
            return mppokerJNI.BuyInProvider_Info_placeInList_get(this.swigCPtr, this);
        }

        @NonNull
        public String getPreBuyInMessage() {
            return mppokerJNI.BuyInProvider_Info_preBuyInMessage_get(this.swigCPtr, this);
        }

        public long getRatHoleInSec() {
            return mppokerJNI.BuyInProvider_Info_ratHoleInSec_get(this.swigCPtr, this);
        }

        public int getTMoneyBalance() {
            return mppokerJNI.BuyInProvider_Info_tMoneyBalance_get(this.swigCPtr, this);
        }

        public void setAvailChips(long j10) {
            mppokerJNI.BuyInProvider_Info_availChips_set(this.swigCPtr, this, j10);
        }

        public void setBalances(VectorCurrencyBalance vectorCurrencyBalance) {
            mppokerJNI.BuyInProvider_Info_balances_set(this.swigCPtr, this, VectorCurrencyBalance.getCPtr(vectorCurrencyBalance), vectorCurrencyBalance);
        }

        public void setBuyInMoneyInfo(PKRBuyInMoneyInfo pKRBuyInMoneyInfo) {
            mppokerJNI.BuyInProvider_Info_buyInMoneyInfo_set(this.swigCPtr, this, pKRBuyInMoneyInfo.swigValue());
        }

        public void setCanBuyIn(boolean z10) {
            mppokerJNI.BuyInProvider_Info_canBuyIn_set(this.swigCPtr, this, z10);
        }

        public void setCanLeave(boolean z10) {
            mppokerJNI.BuyInProvider_Info_canLeave_set(this.swigCPtr, this, z10);
        }

        public void setChipsQuantum(int i10) {
            mppokerJNI.BuyInProvider_Info_chipsQuantum_set(this.swigCPtr, this, i10);
        }

        public void setDefaultBuyIn(long j10) {
            mppokerJNI.BuyInProvider_Info_defaultBuyIn_set(this.swigCPtr, this, j10);
        }

        public void setHasTicket(boolean z10) {
            mppokerJNI.BuyInProvider_Info_hasTicket_set(this.swigCPtr, this, z10);
        }

        public void setIsFPP(boolean z10) {
            mppokerJNI.BuyInProvider_Info_isFPP_set(this.swigCPtr, this, z10);
        }

        public void setMaxBuyIn(long j10) {
            mppokerJNI.BuyInProvider_Info_maxBuyIn_set(this.swigCPtr, this, j10);
        }

        public void setMinBuyIn(long j10) {
            mppokerJNI.BuyInProvider_Info_minBuyIn_set(this.swigCPtr, this, j10);
        }

        public void setNeedTicket(boolean z10) {
            mppokerJNI.BuyInProvider_Info_needTicket_set(this.swigCPtr, this, z10);
        }

        public void setPlaceInList(long j10) {
            mppokerJNI.BuyInProvider_Info_placeInList_set(this.swigCPtr, this, j10);
        }

        public void setPreBuyInMessage(@NonNull String str) {
            mppokerJNI.BuyInProvider_Info_preBuyInMessage_set(this.swigCPtr, this, str);
        }

        public void setRatHoleInSec(long j10) {
            mppokerJNI.BuyInProvider_Info_ratHoleInSec_set(this.swigCPtr, this, j10);
        }

        public void setTMoneyBalance(int i10) {
            mppokerJNI.BuyInProvider_Info_tMoneyBalance_set(this.swigCPtr, this, i10);
        }

        public Info() {
            this(mppokerJNI.new_BuyInProvider_Info(), true);
        }
    }

    public BuyInProvider(@NonNull String str) {
        this(mppokerJNI.new_BuyInProvider(str), true);
        mppokerJNI.BuyInProvider_director_connect(this, this.swigCPtr, true, true);
    }
}
