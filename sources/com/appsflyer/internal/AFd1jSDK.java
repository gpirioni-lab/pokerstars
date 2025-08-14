package com.appsflyer.internal;

import androidx.annotation.NonNull;
import com.appsflyer.deeplink.DeepLinkResult;

public final class AFd1jSDK extends AFd1uSDK<DeepLinkResult> {
    private DeepLinkResult AFLogger;
    private final AFb1oSDK afErrorLog;

    /* renamed from: com.appsflyer.internal.AFd1jSDK$5  reason: invalid class name */
    static /* synthetic */ class AnonymousClass5 {
        static final /* synthetic */ int[] AFKeystoreWrapper;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|(3:5|6|8)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        static {
            /*
                com.appsflyer.deeplink.DeepLinkResult$Status[] r0 = com.appsflyer.deeplink.DeepLinkResult.Status.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                AFKeystoreWrapper = r0
                com.appsflyer.deeplink.DeepLinkResult$Status r1 = com.appsflyer.deeplink.DeepLinkResult.Status.FOUND     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = AFKeystoreWrapper     // Catch:{ NoSuchFieldError -> 0x001d }
                com.appsflyer.deeplink.DeepLinkResult$Status r1 = com.appsflyer.deeplink.DeepLinkResult.Status.NOT_FOUND     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = AFKeystoreWrapper     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.appsflyer.deeplink.DeepLinkResult$Status r1 = com.appsflyer.deeplink.DeepLinkResult.Status.ERROR     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFd1jSDK.AnonymousClass5.<clinit>():void");
        }
    }

    public AFd1jSDK(@NonNull AFb1oSDK aFb1oSDK) {
        super(AFd1tSDK.DLSDK, new AFd1tSDK[]{AFd1tSDK.RC_CDN}, "DdlSdk");
        this.afErrorLog = aFb1oSDK;
    }

    public final long AFInAppEventType() {
        return 90000;
    }

    @NonNull
    public final AFc1bSDK AFKeystoreWrapper() throws Exception {
        DeepLinkResult afDebugLog = this.afErrorLog.afDebugLog();
        this.AFLogger = afDebugLog;
        if (AnonymousClass5.AFKeystoreWrapper[afDebugLog.getStatus().ordinal()] == 1) {
            return AFc1bSDK.SUCCESS;
        }
        if (this.AFLogger.getError() == DeepLinkResult.Error.TIMEOUT) {
            return AFc1bSDK.TIMEOUT;
        }
        return AFc1bSDK.FAILURE;
    }

    public final boolean valueOf() {
        return false;
    }
}
