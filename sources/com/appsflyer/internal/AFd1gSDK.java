package com.appsflyer.internal;

import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.net.Uri;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.appsflyer.AFLogger;
import com.appsflyer.attribution.AppsFlyerRequestListener;
import com.appsflyer.internal.components.network.http.exceptions.ParsingException;
import com.google.android.exoplayer2.C;
import com.sumsub.sentry.a;
import java.util.Map;
import java.util.UUID;

public final class AFd1gSDK extends AFd1lSDK<Map<String, String>> {
    @Nullable
    public AFa1vSDK AFLogger;
    private String AFLogger$LogLevel;
    private String AFVersionDeclaration;
    private final AFc1oSDK afErrorLogForExcManagerOnly;
    private final boolean afWarnLog;
    private String getLevel;
    private final UUID onInstallConversionDataLoadedNative;

    public interface AFa1vSDK {
        void AFInAppEventType(Map<String, String> map);

        void valueOf(String str);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public AFd1gSDK(@NonNull AFc1ySDK aFc1ySDK, @NonNull UUID uuid, @NonNull Uri uri) {
        super(AFd1tSDK.ONELINK, new AFd1tSDK[]{AFd1tSDK.RC_CDN}, aFc1ySDK, uuid.toString());
        boolean z10 = false;
        this.afErrorLogForExcManagerOnly = aFc1ySDK.valueOf();
        this.onInstallConversionDataLoadedNative = uuid;
        try {
            if (!AFb1tSDK.AFKeystoreWrapper(uri.getHost()) && !AFb1tSDK.AFKeystoreWrapper(uri.getPath())) {
                Object[] objArr = new Object[2];
                objArr[1] = aFc1ySDK.onInstallConversionDataLoadedNative();
                objArr[0] = uri;
                Object invoke = ((Class) AFb1mSDK.values(KeyEvent.getDeadChar(0, 0) + 37, (char) (ViewConfiguration.getKeyRepeatDelay() >> 16), -1 - TextUtils.lastIndexOf("", '0', 0, 0))).getMethod("AFInAppEventType", (Class[]) null).invoke(((Class) AFb1mSDK.values(37 - KeyEvent.getDeadChar(0, 0), (char) (ViewConfiguration.getLongPressTimeout() >> 16), View.resolveSizeAndState(0, 0, 0))).getDeclaredConstructor(new Class[]{Uri.class, AFb1sSDK.class}).newInstance(objArr), (Object[]) null);
                boolean booleanValue = ((Boolean) ((Class) AFb1mSDK.values(53 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), (char) (1 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1))), 37 - Drawable.resolveOpacity(0, 0))).getMethod("valueOf", (Class[]) null).invoke(invoke, (Object[]) null)).booleanValue();
                z10 = ((Boolean) ((Class) AFb1mSDK.values(AndroidCharacter.getMirror('0') + 4, (char) (1 - (SystemClock.elapsedRealtime() > 0 ? 1 : (SystemClock.elapsedRealtime() == 0 ? 0 : -1))), (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 37)).getMethod("AFInAppEventParameterName", (Class[]) null).invoke(invoke, (Object[]) null)).booleanValue();
                String[] split = uri.getPath().split("/");
                if (booleanValue && split.length == 3) {
                    this.AFLogger$LogLevel = split[1];
                    this.AFVersionDeclaration = split[2];
                    this.getLevel = uri.toString();
                }
            }
        } catch (Exception e10) {
            AFLogger.afErrorLogForExcManagerOnly("OneLinkValidator: reflection init failed", e10);
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th2;
        }
        this.afWarnLog = z10;
    }

    public final long AFInAppEventType() {
        return C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS;
    }

    /* access modifiers changed from: protected */
    public final AFc1qSDK<Map<String, String>> AFInAppEventType(@NonNull String str) {
        return this.afErrorLogForExcManagerOnly.AFInAppEventType(this.AFLogger$LogLevel, this.AFVersionDeclaration, this.onInstallConversionDataLoadedNative, str);
    }

    /* access modifiers changed from: protected */
    @Nullable
    public final AppsFlyerRequestListener AFLogger() {
        return null;
    }

    public final boolean AFLogger$LogLevel() {
        return !TextUtils.isEmpty(this.AFLogger$LogLevel) && !TextUtils.isEmpty(this.AFVersionDeclaration) && !this.AFLogger$LogLevel.equals(a.f32726h);
    }

    public final boolean AFVersionDeclaration() {
        return this.afWarnLog;
    }

    /* access modifiers changed from: protected */
    public final boolean afRDLog() {
        return false;
    }

    /* access modifiers changed from: protected */
    public final boolean afWarnLog() {
        return false;
    }

    public final boolean valueOf() {
        return false;
    }

    public final void values() {
        AFc1dSDK<Result> aFc1dSDK;
        super.values();
        AFa1vSDK aFa1vSDK = this.AFLogger;
        if (aFa1vSDK == null) {
            return;
        }
        if (this.AFKeystoreWrapper != AFc1bSDK.SUCCESS || (aFc1dSDK = this.afDebugLog) == null) {
            Throwable afInfoLog = afInfoLog();
            String str = "Can't get OneLink data";
            if (!(afInfoLog instanceof ParsingException)) {
                String str2 = this.getLevel;
                if (str2 != null) {
                    str = str2;
                }
                aFa1vSDK.valueOf(str);
            } else if (((ParsingException) afInfoLog).getRawResponse().isSuccessful()) {
                aFa1vSDK.valueOf("Can't parse one link data");
            } else {
                String str3 = this.getLevel;
                if (str3 != null) {
                    str = str3;
                }
                aFa1vSDK.valueOf(str);
            }
        } else {
            aFa1vSDK.AFInAppEventType((Map) aFc1dSDK.getBody());
        }
    }
}
