package com.pokerstars.mpsrv;

import androidx.annotation.NonNull;
import java.math.BigInteger;

public class Cashier {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    protected Cashier(long j10, boolean z10) {
        this.swigCMemOwn = z10;
        this.swigCPtr = j10;
    }

    public static long acceptFreeSpins(int i10, boolean z10) {
        return mpsrvJNI.Cashier_acceptFreeSpins(i10, z10);
    }

    public static long acceptInstantBonus(int i10, boolean z10) {
        return mpsrvJNI.Cashier_acceptInstantBonus(i10, z10);
    }

    public static long acceptMiniGameTicket(BigInteger bigInteger, boolean z10) {
        return mpsrvJNI.Cashier_acceptMiniGameTicket(bigInteger, z10);
    }

    public static long convertMoney(long j10, PYRCurrency pYRCurrency, PYRCurrency pYRCurrency2) {
        return mpsrvJNI.Cashier_convertMoney(j10, pYRCurrency.swigValue(), pYRCurrency2.swigValue());
    }

    protected static long getCPtr(Cashier cashier) {
        if (cashier == null) {
            return 0;
        }
        return cashier.swigCPtr;
    }

    public static PYRCurrency getDefaultCurrency() {
        return PYRCurrency.swigToEnum(mpsrvJNI.Cashier_getDefaultCurrency());
    }

    public static long requestBalance() {
        return mpsrvJNI.Cashier_requestBalance();
    }

    public static long requestBalanceEx() {
        return mpsrvJNI.Cashier_requestBalanceEx();
    }

    public static long requestDepositLimits() {
        return mpsrvJNI.Cashier_requestDepositLimits();
    }

    public static long requestRefillPlayMoney() {
        return mpsrvJNI.Cashier_requestRefillPlayMoney();
    }

    public static long requestRefillPlayMoneyInfo() {
        return mpsrvJNI.Cashier_requestRefillPlayMoneyInfo();
    }

    public static long saveNetDepositLimitChoice(PYRNetDepositLimitUserChoice pYRNetDepositLimitUserChoice) {
        return mpsrvJNI.Cashier_saveNetDepositLimitChoice(pYRNetDepositLimitUserChoice.swigValue());
    }

    public static long setDepositLimits(VectorLimitInfo vectorLimitInfo) {
        return mpsrvJNI.Cashier_setDepositLimits(VectorLimitInfo.getCPtr(vectorLimitInfo), vectorLimitInfo);
    }

    public static long setMultiCurrencyConvertOptions(boolean z10, boolean z11) {
        return mpsrvJNI.Cashier_setMultiCurrencyConvertOptions(z10, z11);
    }

    protected static long swigRelease(Cashier cashier) {
        if (cashier == null) {
            return 0;
        }
        if (cashier.swigCMemOwn) {
            long j10 = cashier.swigCPtr;
            cashier.swigCMemOwn = false;
            cashier.delete();
            return j10;
        }
        throw new RuntimeException("Cannot release ownership as memory is not owned");
    }

    public synchronized void delete() {
        long j10 = this.swigCPtr;
        if (j10 != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                mpsrvJNI.delete_Cashier(j10);
            }
            this.swigCPtr = 0;
        }
    }

    /* access modifiers changed from: protected */
    public void finalize() {
        delete();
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
                    mpsrvJNI.delete_Cashier_Listener(j10);
                }
                this.swigCPtr = 0;
            }
        }

        /* access modifiers changed from: protected */
        public void finalize() {
            delete();
        }

        public void onBalanceExUpdated(long j10, @NonNull BalanceInfoEx balanceInfoEx) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Cashier_Listener_onBalanceExUpdated(this.swigCPtr, this, j10, BalanceInfoEx.getCPtr(balanceInfoEx), balanceInfoEx);
                return;
            }
            mpsrvJNI.Cashier_Listener_onBalanceExUpdatedSwigExplicitListener(this.swigCPtr, this, j10, BalanceInfoEx.getCPtr(balanceInfoEx), balanceInfoEx);
        }

        public void onBalanceExUpdatedError(@NonNull Error error) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Cashier_Listener_onBalanceExUpdatedError(this.swigCPtr, this, Error.getCPtr(error), error);
                return;
            }
            mpsrvJNI.Cashier_Listener_onBalanceExUpdatedErrorSwigExplicitListener(this.swigCPtr, this, Error.getCPtr(error), error);
        }

        public void onBalanceUpdated(long j10, @NonNull BalanceInfo balanceInfo) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Cashier_Listener_onBalanceUpdated(this.swigCPtr, this, j10, BalanceInfo.getCPtr(balanceInfo), balanceInfo);
                return;
            }
            mpsrvJNI.Cashier_Listener_onBalanceUpdatedSwigExplicitListener(this.swigCPtr, this, j10, BalanceInfo.getCPtr(balanceInfo), balanceInfo);
        }

        public void onBalanceUpdatedError(@NonNull Error error) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Cashier_Listener_onBalanceUpdatedError(this.swigCPtr, this, Error.getCPtr(error), error);
                return;
            }
            mpsrvJNI.Cashier_Listener_onBalanceUpdatedErrorSwigExplicitListener(this.swigCPtr, this, Error.getCPtr(error), error);
        }

        public void onFreeSpinsAcceptError(@NonNull Error error) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Cashier_Listener_onFreeSpinsAcceptError(this.swigCPtr, this, Error.getCPtr(error), error);
                return;
            }
            mpsrvJNI.Cashier_Listener_onFreeSpinsAcceptErrorSwigExplicitListener(this.swigCPtr, this, Error.getCPtr(error), error);
        }

        public void onFreeSpinsAccepted(long j10, boolean z10) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Cashier_Listener_onFreeSpinsAccepted(this.swigCPtr, this, j10, z10);
            } else {
                mpsrvJNI.Cashier_Listener_onFreeSpinsAcceptedSwigExplicitListener(this.swigCPtr, this, j10, z10);
            }
        }

        public void onFreeSpinsAwarded(int i10, @NonNull String str, @NonNull String str2) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Cashier_Listener_onFreeSpinsAwarded(this.swigCPtr, this, i10, str, str2);
            } else {
                mpsrvJNI.Cashier_Listener_onFreeSpinsAwardedSwigExplicitListener(this.swigCPtr, this, i10, str, str2);
            }
        }

        public void onFreeSpinsExpiring(int i10, @NonNull String str, @NonNull String str2) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Cashier_Listener_onFreeSpinsExpiring(this.swigCPtr, this, i10, str, str2);
            } else {
                mpsrvJNI.Cashier_Listener_onFreeSpinsExpiringSwigExplicitListener(this.swigCPtr, this, i10, str, str2);
            }
        }

        public void onInstantBonuseAcceptError(@NonNull Error error) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Cashier_Listener_onInstantBonuseAcceptError(this.swigCPtr, this, Error.getCPtr(error), error);
                return;
            }
            mpsrvJNI.Cashier_Listener_onInstantBonuseAcceptErrorSwigExplicitListener(this.swigCPtr, this, Error.getCPtr(error), error);
        }

        public void onInstantBonuseAccepted(long j10, boolean z10) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Cashier_Listener_onInstantBonuseAccepted(this.swigCPtr, this, j10, z10);
            } else {
                mpsrvJNI.Cashier_Listener_onInstantBonuseAcceptedSwigExplicitListener(this.swigCPtr, this, j10, z10);
            }
        }

        public void onInstantBonuseAwarded(int i10, @NonNull String str, @NonNull String str2) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Cashier_Listener_onInstantBonuseAwarded(this.swigCPtr, this, i10, str, str2);
            } else {
                mpsrvJNI.Cashier_Listener_onInstantBonuseAwardedSwigExplicitListener(this.swigCPtr, this, i10, str, str2);
            }
        }

        public void onInstantBonuseCleared(@NonNull String str, @NonNull String str2) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Cashier_Listener_onInstantBonuseCleared(this.swigCPtr, this, str, str2);
            } else {
                mpsrvJNI.Cashier_Listener_onInstantBonuseClearedSwigExplicitListener(this.swigCPtr, this, str, str2);
            }
        }

        public void onInstantBonuseExpiring(int i10, @NonNull String str, @NonNull String str2) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Cashier_Listener_onInstantBonuseExpiring(this.swigCPtr, this, i10, str, str2);
            } else {
                mpsrvJNI.Cashier_Listener_onInstantBonuseExpiringSwigExplicitListener(this.swigCPtr, this, i10, str, str2);
            }
        }

        public void onMiniGameTicketAcceptError(@NonNull Error error) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Cashier_Listener_onMiniGameTicketAcceptError(this.swigCPtr, this, Error.getCPtr(error), error);
                return;
            }
            mpsrvJNI.Cashier_Listener_onMiniGameTicketAcceptErrorSwigExplicitListener(this.swigCPtr, this, Error.getCPtr(error), error);
        }

        public void onMiniGameTicketAccepted(long j10, boolean z10) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Cashier_Listener_onMiniGameTicketAccepted(this.swigCPtr, this, j10, z10);
            } else {
                mpsrvJNI.Cashier_Listener_onMiniGameTicketAcceptedSwigExplicitListener(this.swigCPtr, this, j10, z10);
            }
        }

        public void onMiniGameTicketAwarded(BigInteger bigInteger, long j10, long j11, boolean z10, @NonNull String str, @NonNull String str2, @NonNull String str3) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Cashier_Listener_onMiniGameTicketAwarded(this.swigCPtr, this, bigInteger, j10, j11, z10, str, str2, str3);
            } else {
                mpsrvJNI.Cashier_Listener_onMiniGameTicketAwardedSwigExplicitListener(this.swigCPtr, this, bigInteger, j10, j11, z10, str, str2, str3);
            }
        }

        public void onMiniGameTicketExpiring(BigInteger bigInteger, @NonNull String str, @NonNull String str2) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Cashier_Listener_onMiniGameTicketExpiring(this.swigCPtr, this, bigInteger, str, str2);
            } else {
                mpsrvJNI.Cashier_Listener_onMiniGameTicketExpiringSwigExplicitListener(this.swigCPtr, this, bigInteger, str, str2);
            }
        }

        public void onRefillPlayMoneyError(@NonNull Error error) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Cashier_Listener_onRefillPlayMoneyError(this.swigCPtr, this, Error.getCPtr(error), error);
                return;
            }
            mpsrvJNI.Cashier_Listener_onRefillPlayMoneyErrorSwigExplicitListener(this.swigCPtr, this, Error.getCPtr(error), error);
        }

        public void onRefillPlayMoneyInfoError(@NonNull Error error) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Cashier_Listener_onRefillPlayMoneyInfoError(this.swigCPtr, this, Error.getCPtr(error), error);
                return;
            }
            mpsrvJNI.Cashier_Listener_onRefillPlayMoneyInfoErrorSwigExplicitListener(this.swigCPtr, this, Error.getCPtr(error), error);
        }

        public void onRefillPlayMoneyInfoUpdated(long j10, @NonNull RefillPlayMoneyInfo refillPlayMoneyInfo) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Cashier_Listener_onRefillPlayMoneyInfoUpdated(this.swigCPtr, this, j10, RefillPlayMoneyInfo.getCPtr(refillPlayMoneyInfo), refillPlayMoneyInfo);
                return;
            }
            mpsrvJNI.Cashier_Listener_onRefillPlayMoneyInfoUpdatedSwigExplicitListener(this.swigCPtr, this, j10, RefillPlayMoneyInfo.getCPtr(refillPlayMoneyInfo), refillPlayMoneyInfo);
        }

        public void onRefillPlayMoneyUpdated(long j10, @NonNull RefillPlayMoneyResult refillPlayMoneyResult) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Cashier_Listener_onRefillPlayMoneyUpdated(this.swigCPtr, this, j10, RefillPlayMoneyResult.getCPtr(refillPlayMoneyResult), refillPlayMoneyResult);
                return;
            }
            mpsrvJNI.Cashier_Listener_onRefillPlayMoneyUpdatedSwigExplicitListener(this.swigCPtr, this, j10, RefillPlayMoneyResult.getCPtr(refillPlayMoneyResult), refillPlayMoneyResult);
        }

        public void onRequestDepositLimits(long j10, VectorLimitInfo vectorLimitInfo) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Cashier_Listener_onRequestDepositLimits(this.swigCPtr, this, j10, VectorLimitInfo.getCPtr(vectorLimitInfo), vectorLimitInfo);
                return;
            }
            mpsrvJNI.Cashier_Listener_onRequestDepositLimitsSwigExplicitListener(this.swigCPtr, this, j10, VectorLimitInfo.getCPtr(vectorLimitInfo), vectorLimitInfo);
        }

        public void onRequestDepositLimitsError(@NonNull Error error) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Cashier_Listener_onRequestDepositLimitsError(this.swigCPtr, this, Error.getCPtr(error), error);
                return;
            }
            mpsrvJNI.Cashier_Listener_onRequestDepositLimitsErrorSwigExplicitListener(this.swigCPtr, this, Error.getCPtr(error), error);
        }

        public void onSaveNetDepositLimitChoice(long j10) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Cashier_Listener_onSaveNetDepositLimitChoice(this.swigCPtr, this, j10);
            } else {
                mpsrvJNI.Cashier_Listener_onSaveNetDepositLimitChoiceSwigExplicitListener(this.swigCPtr, this, j10);
            }
        }

        public void onSaveNetDepositLimitChoiceError(@NonNull Error error) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Cashier_Listener_onSaveNetDepositLimitChoiceError(this.swigCPtr, this, Error.getCPtr(error), error);
                return;
            }
            mpsrvJNI.Cashier_Listener_onSaveNetDepositLimitChoiceErrorSwigExplicitListener(this.swigCPtr, this, Error.getCPtr(error), error);
        }

        public void onSetDepositLimits(long j10, VectorLimitInfoUpdateReply vectorLimitInfoUpdateReply) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Cashier_Listener_onSetDepositLimits(this.swigCPtr, this, j10, VectorLimitInfoUpdateReply.getCPtr(vectorLimitInfoUpdateReply), vectorLimitInfoUpdateReply);
                return;
            }
            mpsrvJNI.Cashier_Listener_onSetDepositLimitsSwigExplicitListener(this.swigCPtr, this, j10, VectorLimitInfoUpdateReply.getCPtr(vectorLimitInfoUpdateReply), vectorLimitInfoUpdateReply);
        }

        public void onSetDepositLimitsError(@NonNull Error error) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Cashier_Listener_onSetDepositLimitsError(this.swigCPtr, this, Error.getCPtr(error), error);
                return;
            }
            mpsrvJNI.Cashier_Listener_onSetDepositLimitsErrorSwigExplicitListener(this.swigCPtr, this, Error.getCPtr(error), error);
        }

        public void onSetMultiCurrencyConvertOptions(long j10) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Cashier_Listener_onSetMultiCurrencyConvertOptions(this.swigCPtr, this, j10);
            } else {
                mpsrvJNI.Cashier_Listener_onSetMultiCurrencyConvertOptionsSwigExplicitListener(this.swigCPtr, this, j10);
            }
        }

        public void onSetMultiCurrencyConvertOptionsError(@NonNull Error error) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Cashier_Listener_onSetMultiCurrencyConvertOptionsError(this.swigCPtr, this, Error.getCPtr(error), error);
                return;
            }
            mpsrvJNI.Cashier_Listener_onSetMultiCurrencyConvertOptionsErrorSwigExplicitListener(this.swigCPtr, this, Error.getCPtr(error), error);
        }

        /* access modifiers changed from: protected */
        public void swigDirectorDisconnect() {
            this.swigCMemOwn = false;
            delete();
        }

        public void swigReleaseOwnership() {
            this.swigCMemOwn = false;
            mpsrvJNI.Cashier_Listener_change_ownership(this, this.swigCPtr, false);
        }

        public void swigTakeOwnership() {
            this.swigCMemOwn = true;
            mpsrvJNI.Cashier_Listener_change_ownership(this, this.swigCPtr, true);
        }

        public Listener() {
            this(mpsrvJNI.new_Cashier_Listener(), true);
            mpsrvJNI.Cashier_Listener_director_connect(this, this.swigCPtr, true, true);
        }
    }

    public Cashier() {
        this(mpsrvJNI.new_Cashier(), true);
    }
}
