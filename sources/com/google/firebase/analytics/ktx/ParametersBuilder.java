package com.google.firebase.analytics.ktx;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import org.jetbrains.annotations.NotNull;

public final class ParametersBuilder {
    @NotNull
    private final Bundle zza = new Bundle();

    @NotNull
    public final Bundle getBundle() {
        return this.zza;
    }

    public final void param(@NonNull String str, double d10) {
        this.zza.putDouble(str, d10);
    }

    public final void param(@NonNull String str, long j10) {
        this.zza.putLong(str, j10);
    }

    public final void param(@NonNull String str, @NonNull Bundle bundle) {
        this.zza.putBundle(str, bundle);
    }

    public final void param(@NonNull String str, @NonNull String str2) {
        this.zza.putString(str, str2);
    }

    public final void param(@NonNull String str, @NonNull Bundle[] bundleArr) {
        this.zza.putParcelableArray(str, (Parcelable[]) bundleArr);
    }
}
