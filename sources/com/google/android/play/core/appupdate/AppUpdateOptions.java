package com.google.android.play.core.appupdate;

import androidx.annotation.NonNull;
import com.google.android.play.core.install.model.AppUpdateType;

public abstract class AppUpdateOptions {

    public static abstract class Builder {
        @NonNull
        public abstract AppUpdateOptions build();

        @NonNull
        public abstract Builder setAllowAssetPackDeletion(boolean z10);

        @NonNull
        public abstract Builder setAppUpdateType(@AppUpdateType int i10);
    }

    @NonNull
    public static AppUpdateOptions defaultOptions(@AppUpdateType int i10) {
        return newBuilder(i10).build();
    }

    @NonNull
    public static Builder newBuilder(@AppUpdateType int i10) {
        zzu zzu = new zzu();
        zzu.setAppUpdateType(i10);
        zzu.setAllowAssetPackDeletion(false);
        return zzu;
    }

    public abstract boolean allowAssetPackDeletion();

    @AppUpdateType
    public abstract int appUpdateType();
}
