package hf;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import androidx.fragment.app.Fragment;
import com.google.gson.JsonObject;
import com.pokerstars.mf.w1;
import com.pokerstars.mpbba.api.utils.UrlUtils;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import kotlin.jvm.internal.DefaultConstructorMarker;
import ld.f0;
import org.jetbrains.annotations.NotNull;
import tf.q;
import we.p1;
import we.q0;

public final class m extends b {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final a f38625a = new a((DefaultConstructorMarker) null);

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final String a(JsonObject jsonObject) {
            String str;
            if (w1.D(jsonObject)) {
                str = w1.z(jsonObject, q.f39879u0.o());
                if (!p1.u(str)) {
                    str = w1.z(jsonObject, StyleConstants.SpecialSymbols.WILD_CARD);
                }
            } else {
                str = null;
            }
            return p1.C(str);
        }
    }

    public m(@NotNull JsonObject jsonObject) {
        ActivityInfo activityInfo;
        JsonObject u10 = w1.u(jsonObject, "d");
        a aVar = f38625a;
        String a10 = aVar.a(w1.u(u10, "schema"));
        String a11 = aVar.a(w1.u(u10, "source"));
        Context y02 = f0.y0();
        PackageManager packageManager = y02.getPackageManager();
        Intent launchIntentForPackage = packageManager.getLaunchIntentForPackage(a10);
        if (launchIntentForPackage != null) {
            activityInfo = launchIntentForPackage.resolveActivityInfo(packageManager, 0);
        } else {
            activityInfo = null;
        }
        if (activityInfo != null) {
            launchIntentForPackage.addFlags(268435456);
            y02.startActivity(launchIntentForPackage);
            return;
        }
        Intent intent = new Intent("android.intent.action.VIEW", UrlUtils.safeParseUri("MfActionLaunchApp - 1", "market://details?id=" + a10));
        if (!(!r.E(a11)) || intent.resolveActivityInfo(packageManager, 0) == null) {
            if (!p1.u(a11)) {
                a11 = "https://play.google.com/store/apps/details?id=" + a10;
            }
            Intent intent2 = new Intent("android.intent.action.VIEW", UrlUtils.safeParseUri("MfActionLaunchApp - 2", a11));
            if (intent2.resolveActivityInfo(packageManager, 0) != null) {
                intent2.addFlags(268435456);
                y02.startActivity(intent2);
                return;
            }
            q0.f28764a.i();
            return;
        }
        intent.addFlags(268435456);
        y02.startActivity(intent);
    }

    /* access modifiers changed from: protected */
    public void a(Fragment fragment) {
    }
}
