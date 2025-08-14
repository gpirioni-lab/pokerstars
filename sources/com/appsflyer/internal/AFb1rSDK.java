package com.appsflyer.internal;

import com.appsflyer.AppsFlyerProperties;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\bÆ\u0002\u0018\u00002\u00020\rB\t\b\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0011\u0010\t\u001a\u0004\u0018\u00010\bH\u0007¢\u0006\u0004\b\t\u0010\nJ\u0011\u0010\u0006\u001a\u0004\u0018\u00010\bH\u0007¢\u0006\u0004\b\u0006\u0010\n"}, d2 = {"Lcom/appsflyer/internal/AFb1rSDK;", "Lcom/appsflyer/internal/AFc1zSDK;", "p0", "Lcom/appsflyer/internal/AFb1fSDK;", "p1", "", "AFKeystoreWrapper", "(Lcom/appsflyer/internal/AFc1zSDK;Lcom/appsflyer/internal/AFb1fSDK;)V", "", "values", "()Ljava/lang/String;", "<init>", "()V", ""}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class AFb1rSDK {
    @NotNull
    public static final AFb1rSDK INSTANCE = new AFb1rSDK();

    private AFb1rSDK() {
    }

    /*  JADX ERROR: IndexOutOfBoundsException in pass: RegionMakerVisitor
        java.lang.IndexOutOfBoundsException: Index: 0, Size: 0
        	at java.util.ArrayList.rangeCheck(ArrayList.java:659)
        	at java.util.ArrayList.get(ArrayList.java:435)
        	at jadx.core.dex.nodes.InsnNode.getArg(InsnNode.java:101)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:611)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.processMonitorEnter(RegionMaker.java:561)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:133)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMaker.processMonitorEnter(RegionMaker.java:598)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:133)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:698)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:123)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:698)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:123)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:49)
        */
    public static final void AFKeystoreWrapper(@org.jetbrains.annotations.NotNull com.appsflyer.internal.AFc1zSDK r5, @org.jetbrains.annotations.NotNull com.appsflyer.internal.AFb1fSDK r6) {
        /*
            com.appsflyer.AppsFlyerProperties r0 = com.appsflyer.AppsFlyerProperties.getInstance()
            boolean r1 = com.appsflyer.internal.AFa1fSDK.valueOf()
            if (r1 == 0) goto L_0x0012
            r1 = 23
            java.lang.String r2 = "OPPO device found"
            com.appsflyer.AFLogger.afRDLog(r2)
            goto L_0x0014
        L_0x0012:
            r1 = 18
        L_0x0014:
            int r2 = android.os.Build.VERSION.SDK_INT
            if (r2 < r1) goto L_0x00b8
            java.lang.String r1 = "keyPropDisableAFKeystore"
            r3 = 1
            boolean r1 = r0.getBoolean(r1, r3)
            if (r1 != 0) goto L_0x00b8
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r4 = "OS SDK is="
            r1.<init>(r4)
            r1.append(r2)
            java.lang.String r2 = "; use KeyStore"
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            com.appsflyer.AFLogger.afRDLog(r1)
            com.appsflyer.AFKeystoreWrapper r1 = new com.appsflyer.AFKeystoreWrapper
            android.content.Context r2 = r5.values
            r1.<init>(r2)
            boolean r2 = r1.valueOf()
            if (r2 != 0) goto L_0x0055
            java.lang.String r5 = com.appsflyer.internal.AFa1aSDK.valueOf(r5, r6)
            r1.AFInAppEventParameterName = r5
            r5 = 0
            r1.AFKeystoreWrapper = r5
            java.lang.String r5 = r1.AFInAppEventType()
            r1.valueOf(r5)
            goto L_0x009e
        L_0x0055:
            java.lang.String r5 = r1.AFInAppEventType()
            java.lang.Object r6 = r1.AFInAppEventType
            monitor-enter(r6)
            int r2 = r1.AFKeystoreWrapper     // Catch:{ all -> 0x00b5 }
            int r2 = r2 + r3
            r1.AFKeystoreWrapper = r2     // Catch:{ all -> 0x00b5 }
            java.lang.String r2 = "Deleting key with alias: "
            java.lang.String r3 = java.lang.String.valueOf(r5)     // Catch:{ all -> 0x00b5 }
            java.lang.String r2 = r2.concat(r3)     // Catch:{ all -> 0x00b5 }
            com.appsflyer.AFLogger.afInfoLog(r2)     // Catch:{ all -> 0x00b5 }
            java.lang.Object r2 = r1.AFInAppEventType     // Catch:{ KeyStoreException -> 0x007b }
            monitor-enter(r2)     // Catch:{ KeyStoreException -> 0x007b }
            java.security.KeyStore r3 = r1.values     // Catch:{ all -> 0x0078 }
            r3.deleteEntry(r5)     // Catch:{ all -> 0x0078 }
            monitor-exit(r2)     // Catch:{ all -> 0x0078 }
            goto L_0x0096
        L_0x0078:
            r5 = move-exception
            monitor-exit(r2)     // Catch:{ KeyStoreException -> 0x007b }
            throw r5     // Catch:{ KeyStoreException -> 0x007b }
        L_0x007b:
            r5 = move-exception
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ all -> 0x00b5 }
            java.lang.String r3 = "Exception "
            r2.<init>(r3)     // Catch:{ all -> 0x00b5 }
            java.lang.String r3 = r5.getMessage()     // Catch:{ all -> 0x00b5 }
            r2.append(r3)     // Catch:{ all -> 0x00b5 }
            java.lang.String r3 = " occurred"
            r2.append(r3)     // Catch:{ all -> 0x00b5 }
            java.lang.String r2 = r2.toString()     // Catch:{ all -> 0x00b5 }
            com.appsflyer.AFLogger.afErrorLog(r2, r5)     // Catch:{ all -> 0x00b5 }
        L_0x0096:
            monitor-exit(r6)     // Catch:{ all -> 0x00b5 }
            java.lang.String r5 = r1.AFInAppEventType()
            r1.valueOf(r5)
        L_0x009e:
            java.lang.String r5 = "KSAppsFlyerId"
            java.lang.String r6 = r1.AFKeystoreWrapper()
            r0.set((java.lang.String) r5, (java.lang.String) r6)
            java.lang.String r5 = "KSAppsFlyerRICounter"
            int r6 = r1.AFInAppEventParameterName()
            java.lang.String r6 = java.lang.String.valueOf(r6)
            r0.set((java.lang.String) r5, (java.lang.String) r6)
            return
        L_0x00b5:
            r5 = move-exception
            monitor-exit(r6)
            throw r5
        L_0x00b8:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "OS SDK is="
            r5.<init>(r6)
            r5.append(r2)
            java.lang.String r6 = "; no KeyStore usage"
            r5.append(r6)
            java.lang.String r5 = r5.toString()
            com.appsflyer.AFLogger.afRDLog(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFb1rSDK.AFKeystoreWrapper(com.appsflyer.internal.AFc1zSDK, com.appsflyer.internal.AFb1fSDK):void");
    }

    public static String values() {
        return AppsFlyerProperties.getInstance().getString("KSAppsFlyerId");
    }

    public static String AFKeystoreWrapper() {
        return AppsFlyerProperties.getInstance().getString("KSAppsFlyerRICounter");
    }
}
