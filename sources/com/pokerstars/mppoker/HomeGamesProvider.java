package com.pokerstars.mppoker;

import androidx.annotation.NonNull;

public class HomeGamesProvider {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    protected HomeGamesProvider(long j10, boolean z10) {
        this.swigCMemOwn = z10;
        this.swigCPtr = j10;
    }

    protected static long getCPtr(HomeGamesProvider homeGamesProvider) {
        if (homeGamesProvider == null) {
            return 0;
        }
        return homeGamesProvider.swigCPtr;
    }

    protected static long swigRelease(HomeGamesProvider homeGamesProvider) {
        if (homeGamesProvider == null) {
            return 0;
        }
        if (homeGamesProvider.swigCMemOwn) {
            long j10 = homeGamesProvider.swigCPtr;
            homeGamesProvider.swigCMemOwn = false;
            homeGamesProvider.delete();
            return j10;
        }
        throw new RuntimeException("Cannot release ownership as memory is not owned");
    }

    public synchronized void delete() {
        long j10 = this.swigCPtr;
        if (j10 != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                mppokerJNI.delete_HomeGamesProvider(j10);
            }
            this.swigCPtr = 0;
        }
    }

    /* access modifiers changed from: protected */
    public void finalize() {
        delete();
    }

    public VectorHomeGameClubInfo getClubInfo() {
        return new VectorHomeGameClubInfo(mppokerJNI.HomeGamesProvider_getClubInfo(this.swigCPtr, this), true);
    }

    public long joinHomeClub(long j10, @NonNull String str, @NonNull String str2) {
        return mppokerJNI.HomeGamesProvider_joinHomeClub(this.swigCPtr, this, j10, str, str2);
    }

    public long leaveHomeClub(long j10) {
        return mppokerJNI.HomeGamesProvider_leaveHomeClub(this.swigCPtr, this, j10);
    }

    public void onJoinHomeClub(long j10) {
        if (getClass() == HomeGamesProvider.class) {
            mppokerJNI.HomeGamesProvider_onJoinHomeClub(this.swigCPtr, this, j10);
        } else {
            mppokerJNI.HomeGamesProvider_onJoinHomeClubSwigExplicitHomeGamesProvider(this.swigCPtr, this, j10);
        }
    }

    public void onJoinHomeClubError(@NonNull Error error) {
        if (getClass() == HomeGamesProvider.class) {
            mppokerJNI.HomeGamesProvider_onJoinHomeClubError(this.swigCPtr, this, Error.getCPtr(error), error);
            return;
        }
        mppokerJNI.HomeGamesProvider_onJoinHomeClubErrorSwigExplicitHomeGamesProvider(this.swigCPtr, this, Error.getCPtr(error), error);
    }

    public void onLeaveHomeClub(long j10) {
        if (getClass() == HomeGamesProvider.class) {
            mppokerJNI.HomeGamesProvider_onLeaveHomeClub(this.swigCPtr, this, j10);
        } else {
            mppokerJNI.HomeGamesProvider_onLeaveHomeClubSwigExplicitHomeGamesProvider(this.swigCPtr, this, j10);
        }
    }

    public void onLeaveHomeClubError(@NonNull Error error) {
        if (getClass() == HomeGamesProvider.class) {
            mppokerJNI.HomeGamesProvider_onLeaveHomeClubError(this.swigCPtr, this, Error.getCPtr(error), error);
            return;
        }
        mppokerJNI.HomeGamesProvider_onLeaveHomeClubErrorSwigExplicitHomeGamesProvider(this.swigCPtr, this, Error.getCPtr(error), error);
    }

    public void onUserClubsError(@NonNull Error error) {
        if (getClass() == HomeGamesProvider.class) {
            mppokerJNI.HomeGamesProvider_onUserClubsError(this.swigCPtr, this, Error.getCPtr(error), error);
            return;
        }
        mppokerJNI.HomeGamesProvider_onUserClubsErrorSwigExplicitHomeGamesProvider(this.swigCPtr, this, Error.getCPtr(error), error);
    }

    public void onUserClubsUpdated(long j10) {
        if (getClass() == HomeGamesProvider.class) {
            mppokerJNI.HomeGamesProvider_onUserClubsUpdated(this.swigCPtr, this, j10);
        } else {
            mppokerJNI.HomeGamesProvider_onUserClubsUpdatedSwigExplicitHomeGamesProvider(this.swigCPtr, this, j10);
        }
    }

    public long requestUserClubs() {
        return mppokerJNI.HomeGamesProvider_requestUserClubs(this.swigCPtr, this);
    }

    /* access modifiers changed from: protected */
    public void swigDirectorDisconnect() {
        this.swigCMemOwn = false;
        delete();
    }

    public void swigReleaseOwnership() {
        this.swigCMemOwn = false;
        mppokerJNI.HomeGamesProvider_change_ownership(this, this.swigCPtr, false);
    }

    public void swigTakeOwnership() {
        this.swigCMemOwn = true;
        mppokerJNI.HomeGamesProvider_change_ownership(this, this.swigCPtr, true);
    }

    public static class HgClubInfo {
        protected transient boolean swigCMemOwn;
        private transient long swigCPtr;

        protected HgClubInfo(long j10, boolean z10) {
            this.swigCMemOwn = z10;
            this.swigCPtr = j10;
        }

        protected static long getCPtr(HgClubInfo hgClubInfo) {
            if (hgClubInfo == null) {
                return 0;
            }
            return hgClubInfo.swigCPtr;
        }

        protected static long swigRelease(HgClubInfo hgClubInfo) {
            if (hgClubInfo == null) {
                return 0;
            }
            if (hgClubInfo.swigCMemOwn) {
                long j10 = hgClubInfo.swigCPtr;
                hgClubInfo.swigCMemOwn = false;
                hgClubInfo.delete();
                return j10;
            }
            throw new RuntimeException("Cannot release ownership as memory is not owned");
        }

        public synchronized void delete() {
            long j10 = this.swigCPtr;
            if (j10 != 0) {
                if (this.swigCMemOwn) {
                    this.swigCMemOwn = false;
                    mppokerJNI.delete_HomeGamesProvider_HgClubInfo(j10);
                }
                this.swigCPtr = 0;
            }
        }

        /* access modifiers changed from: protected */
        public void finalize() {
            delete();
        }

        public boolean getCanLeave() {
            return mppokerJNI.HomeGamesProvider_HgClubInfo_canLeave_get(this.swigCPtr, this);
        }

        @NonNull
        public String getClubColor() {
            return mppokerJNI.HomeGamesProvider_HgClubInfo_clubColor_get(this.swigCPtr, this);
        }

        public long getClubId() {
            return mppokerJNI.HomeGamesProvider_HgClubInfo_clubId_get(this.swigCPtr, this);
        }

        public long getClubImageId() {
            return mppokerJNI.HomeGamesProvider_HgClubInfo_clubImageId_get(this.swigCPtr, this);
        }

        @NonNull
        public String getClubName() {
            return mppokerJNI.HomeGamesProvider_HgClubInfo_clubName_get(this.swigCPtr, this);
        }

        public boolean getFavoriteClub() {
            return mppokerJNI.HomeGamesProvider_HgClubInfo_favoriteClub_get(this.swigCPtr, this);
        }

        public long getNbMembers() {
            return mppokerJNI.HomeGamesProvider_HgClubInfo_nbMembers_get(this.swigCPtr, this);
        }

        public PKRHgMemberRole getRoleForUser() {
            return PKRHgMemberRole.swigToEnum(mppokerJNI.HomeGamesProvider_HgClubInfo_roleForUser_get(this.swigCPtr, this));
        }

        public void setCanLeave(boolean z10) {
            mppokerJNI.HomeGamesProvider_HgClubInfo_canLeave_set(this.swigCPtr, this, z10);
        }

        public void setClubColor(@NonNull String str) {
            mppokerJNI.HomeGamesProvider_HgClubInfo_clubColor_set(this.swigCPtr, this, str);
        }

        public void setClubId(long j10) {
            mppokerJNI.HomeGamesProvider_HgClubInfo_clubId_set(this.swigCPtr, this, j10);
        }

        public void setClubImageId(long j10) {
            mppokerJNI.HomeGamesProvider_HgClubInfo_clubImageId_set(this.swigCPtr, this, j10);
        }

        public void setClubName(@NonNull String str) {
            mppokerJNI.HomeGamesProvider_HgClubInfo_clubName_set(this.swigCPtr, this, str);
        }

        public void setFavoriteClub(boolean z10) {
            mppokerJNI.HomeGamesProvider_HgClubInfo_favoriteClub_set(this.swigCPtr, this, z10);
        }

        public void setNbMembers(long j10) {
            mppokerJNI.HomeGamesProvider_HgClubInfo_nbMembers_set(this.swigCPtr, this, j10);
        }

        public void setRoleForUser(PKRHgMemberRole pKRHgMemberRole) {
            mppokerJNI.HomeGamesProvider_HgClubInfo_roleForUser_set(this.swigCPtr, this, pKRHgMemberRole.swigValue());
        }

        public HgClubInfo() {
            this(mppokerJNI.new_HomeGamesProvider_HgClubInfo(), true);
        }
    }

    public HomeGamesProvider() {
        this(mppokerJNI.new_HomeGamesProvider(), true);
        mppokerJNI.HomeGamesProvider_director_connect(this, this.swigCPtr, true, true);
    }
}
