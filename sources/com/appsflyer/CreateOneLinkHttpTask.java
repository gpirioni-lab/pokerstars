package com.appsflyer;

import android.content.Context;
import com.appsflyer.internal.AFb1bSDK;
import com.appsflyer.internal.AFc1rSDK;
import com.appsflyer.internal.AFc1tSDK;
import com.appsflyer.internal.AFc1uSDK;
import com.appsflyer.internal.AFc1zSDK;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import java.io.File;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Deprecated
public final class CreateOneLinkHttpTask implements AFc1uSDK {
    @NotNull
    private final AFc1zSDK AFKeystoreWrapper;

    @Deprecated
    public interface ResponseListener {
        void onResponse(String str);

        void onResponseError(String str);
    }

    public CreateOneLinkHttpTask() {
    }

    public CreateOneLinkHttpTask(AFc1zSDK aFc1zSDK) {
        this.AFKeystoreWrapper = aFc1zSDK;
    }

    private File AFInAppEventParameterName() {
        Context context = this.AFKeystoreWrapper.values;
        if (context == null) {
            return null;
        }
        File file = new File(context.getFilesDir(), "AFExceptionsCache");
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    private File AFKeystoreWrapper() {
        File AFInAppEventParameterName = AFInAppEventParameterName();
        if (AFInAppEventParameterName == null) {
            return null;
        }
        File file = new File(AFInAppEventParameterName, "6.12.3");
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    public final boolean AFInAppEventType() {
        return values(new String[0]);
    }

    public final String valueOf(Throwable th2, String str) {
        String str2;
        AFb1bSDK valueOf;
        synchronized (this) {
            File AFKeystoreWrapper2 = AFKeystoreWrapper();
            str2 = null;
            if (AFKeystoreWrapper2 != null) {
                try {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(th2.getClass().getName());
                    sb2.append(": ");
                    sb2.append(str);
                    String obj = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(th2);
                    sb3.append(10);
                    sb3.append(z.r0(AFc1rSDK.values(th2), "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, AFc1rSDK.AnonymousClass3.AFInAppEventType, 30, (Object) null));
                    AFb1bSDK aFb1bSDK = new AFb1bSDK(obj, AFc1tSDK.AFa1wSDK.AFInAppEventParameterName(sb3.toString()), f.b(th2), 0, 8, (DefaultConstructorMarker) null);
                    String str3 = aFb1bSDK.values;
                    File file = new File(AFKeystoreWrapper2, str3);
                    if (file.exists() && (valueOf = AFb1bSDK.AFa1ySDK.valueOf(i.b(file, (Charset) null, 1, (Object) null))) != null) {
                        valueOf.AFInAppEventType++;
                        aFb1bSDK = valueOf;
                    }
                    StringBuilder sb4 = new StringBuilder("label=");
                    sb4.append(AFc1tSDK.AFa1wSDK.AFKeystoreWrapper(aFb1bSDK.AFKeystoreWrapper));
                    sb4.append("\nhashName=");
                    sb4.append(AFc1tSDK.AFa1wSDK.AFKeystoreWrapper(aFb1bSDK.values));
                    sb4.append("\nstackTrace=");
                    sb4.append(AFc1tSDK.AFa1wSDK.AFKeystoreWrapper(aFb1bSDK.valueOf));
                    sb4.append("\nc=");
                    sb4.append(aFb1bSDK.AFInAppEventType);
                    i.e(file, sb4.toString(), (Charset) null, 2, (Object) null);
                    str2 = str3;
                } catch (Exception e10) {
                    StringBuilder sb5 = new StringBuilder("Could not cache exception\n");
                    StringBuilder sb6 = new StringBuilder(StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX);
                    sb6.append(e10.getMessage());
                    sb5.append("[Exception Manager]: ".concat(String.valueOf(sb6.toString())));
                    AFLogger.afRDLog(sb5.toString());
                }
            }
        }
        return str2;
    }

    @NotNull
    public final List<AFb1bSDK> values() {
        List<AFb1bSDK> list;
        synchronized (this) {
            File AFKeystoreWrapper2 = AFKeystoreWrapper();
            list = null;
            if (AFKeystoreWrapper2 != null) {
                try {
                    File[] listFiles = AFKeystoreWrapper2.listFiles();
                    if (listFiles != null) {
                        ArrayList arrayList = new ArrayList();
                        for (File b10 : listFiles) {
                            AFb1bSDK.AFa1ySDK aFa1ySDK = AFb1bSDK.AFa1ySDK;
                            AFb1bSDK valueOf = AFb1bSDK.AFa1ySDK.valueOf(i.b(b10, (Charset) null, 1, (Object) null));
                            if (valueOf != null) {
                                arrayList.add(valueOf);
                            }
                        }
                        list = arrayList;
                    }
                } catch (Throwable th2) {
                    StringBuilder sb2 = new StringBuilder("Could not get stored exceptions\n ");
                    sb2.append(th2.getMessage());
                    AFLogger.afRDLog("[Exception Manager]: ".concat(String.valueOf(sb2.toString())));
                }
            }
            if (list == null) {
                list = r.j();
            }
        }
        return list;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:28:0x00b4, code lost:
        if (((java.lang.Boolean) kotlin.collections.z.g0(r15)).booleanValue() != false) goto L_0x00b6;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean values(java.lang.String... r15) {
        /*
            r14 = this;
            monitor-enter(r14)
            java.io.File r0 = r14.AFInAppEventParameterName()     // Catch:{ all -> 0x00b9 }
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L_0x00b6
            int r3 = r15.length     // Catch:{ all -> 0x00b9 }
            if (r3 != 0) goto L_0x000e
            r3 = 1
            goto L_0x000f
        L_0x000e:
            r3 = 0
        L_0x000f:
            if (r3 == 0) goto L_0x0022
            java.lang.String r15 = "delete all exceptions"
            java.lang.String r1 = "[Exception Manager]: "
            java.lang.String r15 = r1.concat(r15)     // Catch:{ all -> 0x00b9 }
            com.appsflyer.AFLogger.afRDLog(r15)     // Catch:{ all -> 0x00b9 }
            boolean r1 = al.k.h(r0)     // Catch:{ all -> 0x00b9 }
            goto L_0x00b7
        L_0x0022:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ all -> 0x00b9 }
            java.lang.String r4 = "delete all exceptions except for: "
            r3.<init>(r4)     // Catch:{ all -> 0x00b9 }
            java.lang.String r6 = ", "
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 62
            r13 = 0
            r5 = r15
            java.lang.String r4 = kotlin.collections.m.Z(r5, r6, r7, r8, r9, r10, r11, r12, r13)     // Catch:{ all -> 0x00b9 }
            r3.append(r4)     // Catch:{ all -> 0x00b9 }
            java.lang.String r3 = r3.toString()     // Catch:{ all -> 0x00b9 }
            java.lang.String r4 = "[Exception Manager]: "
            java.lang.String r3 = java.lang.String.valueOf(r3)     // Catch:{ all -> 0x00b9 }
            java.lang.String r3 = r4.concat(r3)     // Catch:{ all -> 0x00b9 }
            com.appsflyer.AFLogger.afRDLog(r3)     // Catch:{ all -> 0x00b9 }
            java.io.File[] r0 = r0.listFiles()     // Catch:{ all -> 0x00b9 }
            if (r0 == 0) goto L_0x00b6
            java.util.ArrayList r3 = new java.util.ArrayList     // Catch:{ all -> 0x00b9 }
            r3.<init>()     // Catch:{ all -> 0x00b9 }
            int r4 = r0.length     // Catch:{ all -> 0x00b9 }
            r5 = 0
        L_0x0059:
            if (r5 >= r4) goto L_0x006d
            r6 = r0[r5]     // Catch:{ all -> 0x00b9 }
            java.lang.String r7 = r6.getName()     // Catch:{ all -> 0x00b9 }
            boolean r7 = kotlin.collections.m.z(r15, r7)     // Catch:{ all -> 0x00b9 }
            if (r7 != 0) goto L_0x006a
            r3.add(r6)     // Catch:{ all -> 0x00b9 }
        L_0x006a:
            int r5 = r5 + 1
            goto L_0x0059
        L_0x006d:
            java.util.ArrayList r15 = new java.util.ArrayList     // Catch:{ all -> 0x00b9 }
            r0 = 10
            int r0 = kotlin.collections.s.u(r3, r0)     // Catch:{ all -> 0x00b9 }
            r15.<init>(r0)     // Catch:{ all -> 0x00b9 }
            java.util.Iterator r0 = r3.iterator()     // Catch:{ all -> 0x00b9 }
        L_0x007c:
            boolean r3 = r0.hasNext()     // Catch:{ all -> 0x00b9 }
            if (r3 == 0) goto L_0x0094
            java.lang.Object r3 = r0.next()     // Catch:{ all -> 0x00b9 }
            java.io.File r3 = (java.io.File) r3     // Catch:{ all -> 0x00b9 }
            boolean r3 = al.k.h(r3)     // Catch:{ all -> 0x00b9 }
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)     // Catch:{ all -> 0x00b9 }
            r15.add(r3)     // Catch:{ all -> 0x00b9 }
            goto L_0x007c
        L_0x0094:
            java.util.Set r15 = kotlin.collections.z.X0(r15)     // Catch:{ all -> 0x00b9 }
            boolean r0 = r15.isEmpty()     // Catch:{ all -> 0x00b9 }
            if (r0 == 0) goto L_0x00a4
            java.lang.Boolean r15 = java.lang.Boolean.TRUE     // Catch:{ all -> 0x00b9 }
            java.util.Set r15 = kotlin.collections.s0.d(r15)     // Catch:{ all -> 0x00b9 }
        L_0x00a4:
            int r0 = r15.size()     // Catch:{ all -> 0x00b9 }
            if (r0 != r2) goto L_0x00b7
            java.lang.Object r15 = kotlin.collections.z.g0(r15)     // Catch:{ all -> 0x00b9 }
            java.lang.Boolean r15 = (java.lang.Boolean) r15     // Catch:{ all -> 0x00b9 }
            boolean r15 = r15.booleanValue()     // Catch:{ all -> 0x00b9 }
            if (r15 == 0) goto L_0x00b7
        L_0x00b6:
            r1 = 1
        L_0x00b7:
            monitor-exit(r14)
            return r1
        L_0x00b9:
            r15 = move-exception
            monitor-exit(r14)
            throw r15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.CreateOneLinkHttpTask.values(java.lang.String[]):boolean");
    }

    public final int valueOf() {
        int i10 = 0;
        for (AFb1bSDK aFb1bSDK : values()) {
            i10 += aFb1bSDK.AFInAppEventType;
        }
        return i10;
    }
}
