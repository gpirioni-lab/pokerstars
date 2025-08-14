package com.pokerstars.mpsrv;

import androidx.annotation.NonNull;

public class Subscription {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    protected Subscription(long j10, boolean z10) {
        this.swigCMemOwn = z10;
        this.swigCPtr = j10;
    }

    protected static long getCPtr(Subscription subscription) {
        if (subscription == null) {
            return 0;
        }
        return subscription.swigCPtr;
    }

    public static String getMilestoneCounter() {
        return mpsrvJNI.Subscription_getMilestoneCounter();
    }

    public static MiniGameInfo getMiniGameResolverTag(long j10) {
        return new MiniGameInfo(mpsrvJNI.Subscription_getMiniGameResolverTag__SWIG_0(j10), true);
    }

    public static MiniGameInfo getTheDealMiniGameDefaultInfo() {
        return new MiniGameInfo(mpsrvJNI.Subscription_getTheDealMiniGameDefaultInfo(), true);
    }

    public static boolean isTheDealMiniGameVisible() {
        return mpsrvJNI.Subscription_isTheDealMiniGameVisible();
    }

    public static void requestTheDealJackpotData() {
        mpsrvJNI.Subscription_requestTheDealJackpotData();
    }

    protected static long swigRelease(Subscription subscription) {
        if (subscription == null) {
            return 0;
        }
        if (subscription.swigCMemOwn) {
            long j10 = subscription.swigCPtr;
            subscription.swigCMemOwn = false;
            subscription.delete();
            return j10;
        }
        throw new RuntimeException("Cannot release ownership as memory is not owned");
    }

    public synchronized void delete() {
        long j10 = this.swigCPtr;
        if (j10 != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                mpsrvJNI.delete_Subscription(j10);
            }
            this.swigCPtr = 0;
        }
    }

    /* access modifiers changed from: protected */
    public void finalize() {
        delete();
    }

    public static MiniGameInfo getMiniGameResolverTag(@NonNull String str, @NonNull String str2, @NonNull String str3) {
        return new MiniGameInfo(mpsrvJNI.Subscription_getMiniGameResolverTag__SWIG_1(str, str2, str3), true);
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
                    mpsrvJNI.delete_Subscription_Listener(j10);
                }
                this.swigCPtr = 0;
            }
        }

        /* access modifiers changed from: protected */
        public void finalize() {
            delete();
        }

        public void onMilestoneCounterUpdated(String str) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Subscription_Listener_onMilestoneCounterUpdated(this.swigCPtr, this, str);
            } else {
                mpsrvJNI.Subscription_Listener_onMilestoneCounterUpdatedSwigExplicitListener(this.swigCPtr, this, str);
            }
        }

        public void onMilestoneStatusUpdated(long j10, @NonNull String str, @NonNull String str2, @NonNull String str3) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Subscription_Listener_onMilestoneStatusUpdated(this.swigCPtr, this, j10, str, str2, str3);
            } else {
                mpsrvJNI.Subscription_Listener_onMilestoneStatusUpdatedSwigExplicitListener(this.swigCPtr, this, j10, str, str2, str3);
            }
        }

        public void onTheDealJackpotChange(long j10, int i10, int i11) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Subscription_Listener_onTheDealJackpotChange(this.swigCPtr, this, j10, i10, i11);
            } else {
                mpsrvJNI.Subscription_Listener_onTheDealJackpotChangeSwigExplicitListener(this.swigCPtr, this, j10, i10, i11);
            }
        }

        public void onTheDealMiniGameVisiblilityChanged(boolean z10) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Subscription_Listener_onTheDealMiniGameVisiblilityChanged(this.swigCPtr, this, z10);
            } else {
                mpsrvJNI.Subscription_Listener_onTheDealMiniGameVisiblilityChangedSwigExplicitListener(this.swigCPtr, this, z10);
            }
        }

        /* access modifiers changed from: protected */
        public void swigDirectorDisconnect() {
            this.swigCMemOwn = false;
            delete();
        }

        public void swigReleaseOwnership() {
            this.swigCMemOwn = false;
            mpsrvJNI.Subscription_Listener_change_ownership(this, this.swigCPtr, false);
        }

        public void swigTakeOwnership() {
            this.swigCMemOwn = true;
            mpsrvJNI.Subscription_Listener_change_ownership(this, this.swigCPtr, true);
        }

        public Listener() {
            this(mpsrvJNI.new_Subscription_Listener(), true);
            mpsrvJNI.Subscription_Listener_director_connect(this, this.swigCPtr, true, true);
        }
    }

    public Subscription() {
        this(mpsrvJNI.new_Subscription(), true);
    }
}
