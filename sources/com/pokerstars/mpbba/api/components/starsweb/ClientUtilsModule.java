package com.pokerstars.mpbba.api.components.starsweb;

import android.app.Application;
import android.content.Intent;
import androidx.fragment.app.Fragment;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.pokerstars.mpbba.api.PlatformApplication;
import com.pokerstars.mpbba.api.components.starsweb.StarsWebProperties;
import com.pokerstars.mpbba.impl.PlatformApplicationImpl;
import com.pokerstars.mpsrv.Configuration;
import com.pokerstars.mpsrv.PYRAppFeatures;
import java.util.Map;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;
import sk.y;

public final class ClientUtilsModule extends BaseStarsWebModule {
    @NotNull
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */
    @NotNull
    public static final String shareFunction = FirebaseAnalytics.Event.SHARE;

    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final String getShareFunction() {
            return ClientUtilsModule.shareFunction;
        }
    }

    private final String safeJsonString(JSONObject jSONObject, String str) {
        try {
            String string = jSONObject.getString(str);
            return string == null ? "" : string;
        } catch (Throwable unused) {
            return "";
        }
    }

    private final void shareExternal(String str, String str2, String str3) {
        boolean z10;
        boolean z11;
        String str4;
        boolean z12;
        boolean z13;
        Fragment fragment;
        boolean z14;
        boolean z15;
        boolean z16;
        PlatformApplication instance = PlatformApplication.getInstance();
        boolean z17 = true;
        if (str.length() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            if (str2.length() == 0) {
                z15 = true;
            } else {
                z15 = false;
            }
            if (z15) {
                if (str3.length() == 0) {
                    z16 = true;
                } else {
                    z16 = false;
                }
                if (z16) {
                    instance.reportNonFatalError("shareExternal() failed - no input");
                    return;
                }
            }
        }
        if (str3.length() == 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        String str5 = "";
        if (z11) {
            str4 = str5;
        } else {
            String str6 = str3;
            str4 = str2;
            str2 = str6;
        }
        Intent intent = new Intent();
        intent.setAction("android.intent.action.SEND");
        intent.putExtra("android.intent.extra.TEXT", str2);
        if (str.length() > 0) {
            z12 = true;
        } else {
            z12 = false;
        }
        if (z12) {
            if (str4.length() > 0) {
                z14 = true;
            } else {
                z14 = false;
            }
            if (z14) {
                str5 = "\n";
            }
        }
        String str7 = str + str5 + str4;
        if (str7.length() > 0) {
            z13 = true;
        } else {
            z13 = false;
        }
        if (z13) {
            intent.putExtra("android.intent.extra.TITLE", str7);
        }
        intent.setType("text/plain");
        try {
            if (str.length() != 0) {
                z17 = false;
            }
            if (z17) {
                str = instance.getAppName();
            }
            Intent createChooser = Intent.createChooser(intent, str);
            Application applicationInstance = instance.getApplicationInstance();
            if (applicationInstance != null && intent.resolveActivity(applicationInstance.getPackageManager()) != null && (fragment = getFragment()) != null) {
                fragment.startActivity(createChooser);
            }
        } catch (Throwable th2) {
            instance.onReportError("shareExternal() failed", th2);
        }
    }

    public void buildFunctions(@NotNull Map<String, Function2<String, String[], Boolean>> map) {
        super.buildFunctions(map);
        map.putAll(n0.k(y.a(shareFunction, new ClientUtilsModule$buildFunctions$1(this))));
    }

    public void buildProperties(@NotNull Map<String, StarsWebProperties.Property> map) {
        super.buildProperties(map);
        map.putAll(n0.k(y.a("debugMode", new StarsWebProperties.BooleanProperty(PlatformApplicationImpl.isInternalBuild()))));
    }

    public final void enableForceClose() {
        executeJsFunction("enableForceClose", new StarsWebProperties.Property[]{new StarsWebProperties.BooleanProperty(Configuration.isAppFeatureEnabled(PYRAppFeatures.PYRAF_EnableWebForceClose))});
    }

    @NotNull
    public StringBuilder getInitStarsWebCommands() {
        StringBuilder initStarsWebCommands = super.getInitStarsWebCommands();
        String objectName = objectName();
        String str = shareFunction;
        initStarsWebCommands.append("navigator.share=" + objectName + "." + str + ";");
        return initStarsWebCommands;
    }

    @NotNull
    public String objectName() {
        return ModelNames.clientUtils;
    }

    public final void sendBeforeClose() {
        executeJsFunction("beforeClose", (StarsWebProperties.Property[]) null);
    }

    public final void sendEventToStars(@NotNull String str, String str2) {
        executeJsFunction("dispatchEventToStarsWithJson", new StarsWebProperties.Property[]{new StarsWebProperties.StringProperty(str), new StarsWebProperties.JsProperty(str2)});
    }

    /* access modifiers changed from: protected */
    public final boolean share(@NotNull String str, @NotNull String[] strArr) {
        if (strArr.length <= 1) {
            return false;
        }
        try {
            JSONObject jSONObject = new JSONObject(strArr[1]);
            shareExternal(safeJsonString(jSONObject, "title"), safeJsonString(jSONObject, "text"), safeJsonString(jSONObject, ImagesContract.URL));
        } catch (Throwable th2) {
            PlatformApplication.getInstance().onReportError("share() failed", th2);
        }
        return true;
    }
}
