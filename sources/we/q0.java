package we;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import com.pokerstars.mf.f4;
import com.pokerstars.mpbba.api.utils.UrlUtils;
import kotlin.jvm.internal.Intrinsics;
import ld.f0;
import ld.r1;
import org.jetbrains.annotations.NotNull;

public final class q0 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final q0 f28764a = new q0();

    private q0() {
    }

    public static final boolean a() {
        ApplicationInfo applicationInfo;
        try {
            PackageInfo packageInfo = f0.y0().getPackageManager().getPackageInfo("com.android.vending", 0);
            if (packageInfo == null || (applicationInfo = packageInfo.applicationInfo) == null) {
                return false;
            }
            return applicationInfo.enabled;
        } catch (PackageManager.NameNotFoundException unused) {
            return false;
        }
    }

    private final Intent b(Context context, String str) {
        Intent intent = new Intent("android.intent.action.VIEW", UrlUtils.safeParseUri("InstallUtils.createMarketIntent", "market://details?id=" + str));
        if (Intrinsics.a(context.getPackageName(), str)) {
            intent.addFlags(268435456);
        }
        return intent;
    }

    public static final boolean c() {
        return f4.f31157e.a().n("mfprefs_app_login_counter") == 0;
    }

    public static final boolean d() {
        return r.B("playStore", "playStore", true);
    }

    public static final boolean e() {
        return r.B("selfHosted", "playStore", true);
    }

    private final boolean f(Context context, String str) {
        Intent b10 = b(context, str);
        if (!a()) {
            return false;
        }
        context.startActivity(b10);
        return true;
    }

    public static final void g(@NotNull Context context) {
        String packageName = context.getPackageName();
        q0 q0Var = f28764a;
        if (!q0Var.f(context, packageName) && !q0Var.h(context, packageName)) {
            q0Var.i();
        }
    }

    private final boolean h(Context context, String str) {
        Intent intent = new Intent("android.intent.action.VIEW", UrlUtils.safeParseUri("InstallUtils.openPlayStoreWebPage", "https://play.google.com/store/apps/details?id=" + str));
        intent.addFlags(268435456);
        if (intent.resolveActivityInfo(context.getPackageManager(), 0) == null) {
            return false;
        }
        context.startActivity(intent);
        return true;
    }

    public final void i() {
        f0.N1(f0.y0().getString(r1.sorry_you_don_t_have_google_play_store_and_web_browser_installed), 1);
    }
}
