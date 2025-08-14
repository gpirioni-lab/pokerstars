package com.sumsub.sentry.android;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;
import com.sumsub.log.a;
import com.sumsub.log.c;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0007\u001a\u00020\u0006J\u0018\u0010\b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tJ\u000e\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002¨\u0006\u000e"}, d2 = {"Lcom/sumsub/sentry/android/b;", "", "Landroid/content/pm/PackageInfo;", "packageInfo", "", "b", "Landroid/content/Context;", "context", "a", "", "flags", "c", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
public final class b {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final b f32745a = new b();

    private b() {
    }

    private final String b(PackageInfo packageInfo) {
        if (Build.VERSION.SDK_INT < 31) {
            return String.valueOf(packageInfo.versionCode);
        }
        return String.valueOf(packageInfo.getLongVersionCode());
    }

    public final PackageInfo a(@NotNull Context context) {
        return a(context, 0);
    }

    public final String c(@NotNull PackageInfo packageInfo) {
        return packageInfo.versionName;
    }

    public final PackageInfo a(@NotNull Context context, int i10) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), i10);
        } catch (Throwable th2) {
            a.f32454a.e(c.a(this), "Error getting package info.", th2);
            return null;
        }
    }

    @NotNull
    public final String a(@NotNull PackageInfo packageInfo) {
        if (Build.VERSION.SDK_INT >= 28) {
            return Long.toString(packageInfo.getLongVersionCode());
        }
        return b(packageInfo);
    }
}
