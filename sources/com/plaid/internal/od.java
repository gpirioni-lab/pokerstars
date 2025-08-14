package com.plaid.internal;

import android.app.Application;
import android.os.Bundle;
import org.jetbrains.annotations.NotNull;

public final class od {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final Application f23004a;

    public od(@NotNull Application application) {
        this.f23004a = application;
    }

    public final String a() {
        Bundle bundle = this.f23004a.getPackageManager().getApplicationInfo(this.f23004a.getPackageName(), 128).metaData;
        if (bundle == null) {
            return null;
        }
        return bundle.getString("com.plaid.link.react_native");
    }
}
