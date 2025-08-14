package com.appsflyer.internal;

import android.graphics.Color;
import android.os.Build;
import android.view.View;
import com.appsflyer.AFLogger;
import com.appsflyer.CreateOneLinkHttpTask;
import com.appsflyer.internal.AFb1dSDK;
import com.appsflyer.internal.AFc1tSDK;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.functions.Function0;
import kotlin.text.b;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;
import sk.m;
import sk.y;

public final class AFc1wSDK implements AFc1vSDK {
    private static char AFVersionDeclaration = '\u0003';
    private static char[] afDebugLog = {13822, 13816, 13812, 13825, 13800, 13819, 13824, 13823, 13826};
    private static int afErrorLogForExcManagerOnly = 0;
    private static int afWarnLog = 1;
    @NotNull
    private final m AFInAppEventParameterName = o.a(new Function0<AFb1gSDK>(this) {
        private /* synthetic */ AFc1wSDK AFKeystoreWrapper;

        {
            this.AFKeystoreWrapper = r1;
        }

        @NotNull
        /* renamed from: AFInAppEventType */
        public final AFb1gSDK invoke() {
            return AFc1wSDK.values(this.AFKeystoreWrapper).AFInAppEventParameterName();
        }
    });
    @NotNull
    private AFc1ySDK AFInAppEventType;
    @NotNull
    private final m AFKeystoreWrapper = o.a(new Function0<AFb1fSDK>(this) {
        private /* synthetic */ AFc1wSDK AFInAppEventParameterName;

        {
            this.AFInAppEventParameterName = r1;
        }

        @NotNull
        /* renamed from: valueOf */
        public final AFb1fSDK invoke() {
            return AFc1wSDK.values(this.AFInAppEventParameterName).AFKeystoreWrapper();
        }
    });
    @NotNull
    private final m AFLogger = o.a(new Function0<CreateOneLinkHttpTask>(this) {
        private /* synthetic */ AFc1wSDK values;

        {
            this.values = r1;
        }

        @NotNull
        /* renamed from: valueOf */
        public final CreateOneLinkHttpTask invoke() {
            return new CreateOneLinkHttpTask(AFc1wSDK.values(this.values).afWarnLog());
        }
    });
    @NotNull
    private final String afErrorLog = "6.12.3";
    @NotNull
    private final m afInfoLog = o.a(new Function0<ExecutorService>(this) {
        private /* synthetic */ AFc1wSDK AFInAppEventType;

        {
            this.AFInAppEventType = r1;
        }

        @NotNull
        /* renamed from: values */
        public final ExecutorService invoke() {
            return AFc1wSDK.values(this.AFInAppEventType).AFInAppEventType();
        }
    });
    @NotNull
    private final m afRDLog = o.a(new Function0<AFc1rSDK>(this) {
        private /* synthetic */ AFc1wSDK AFKeystoreWrapper;

        {
            this.AFKeystoreWrapper = r1;
        }

        @NotNull
        /* renamed from: values */
        public final AFc1rSDK invoke() {
            return new AFc1rSDK(this.AFKeystoreWrapper.valueOf());
        }
    });
    @NotNull
    private final m valueOf = o.a(new Function0<AFe1pSDK>(this) {
        private /* synthetic */ AFc1wSDK AFInAppEventParameterName;

        {
            this.AFInAppEventParameterName = r1;
        }

        @NotNull
        /* renamed from: AFInAppEventParameterName */
        public final AFe1pSDK invoke() {
            return AFc1wSDK.values(this.AFInAppEventParameterName).getLevel();
        }
    });
    @NotNull
    private final m values = o.a(new Function0<AFb1wSDK>(this) {
        private /* synthetic */ AFc1wSDK AFKeystoreWrapper;

        {
            this.AFKeystoreWrapper = r1;
        }

        @NotNull
        /* renamed from: values */
        public final AFb1wSDK invoke() {
            return AFc1wSDK.values(this.AFKeystoreWrapper).afInfoLog();
        }
    });

    public AFc1wSDK(@NotNull AFc1ySDK aFc1ySDK) {
        this.AFInAppEventType = aFc1ySDK;
    }

    /* access modifiers changed from: private */
    public static final void AFKeystoreWrapper(AFc1wSDK aFc1wSDK) {
        int i10 = afErrorLogForExcManagerOnly + 101;
        afWarnLog = i10 % 128;
        char c10 = i10 % 2 == 0 ? 6 : '9';
        aFc1wSDK.getLevel();
        if (c10 == '9') {
            int i11 = afErrorLogForExcManagerOnly + 25;
            afWarnLog = i11 % 128;
            if (i11 % 2 == 0) {
                throw null;
            }
            return;
        }
        throw null;
    }

    private final AFe1pSDK AFLogger() {
        int i10 = afErrorLogForExcManagerOnly + 99;
        afWarnLog = i10 % 128;
        if ((i10 % 2 == 0 ? 11 : '&') != 11) {
            AFe1pSDK aFe1pSDK = (AFe1pSDK) this.valueOf.getValue();
            int i11 = afErrorLogForExcManagerOnly + 89;
            afWarnLog = i11 % 128;
            if (!(i11 % 2 == 0)) {
                return aFe1pSDK;
            }
            throw null;
        }
        AFe1pSDK aFe1pSDK2 = (AFe1pSDK) this.valueOf.getValue();
        throw null;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0054, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final synchronized void AFLogger$LogLevel() {
        /*
            r7 = this;
            monitor-enter(r7)
            com.appsflyer.internal.AFb1dSDK$AFa1wSDK r0 = r7.afErrorLogForExcManagerOnly()     // Catch:{ all -> 0x006c }
            if (r0 == 0) goto L_0x006a
            int r1 = r0.valueOf     // Catch:{ all -> 0x006c }
            r2 = -1
            r3 = 1
            if (r1 != r2) goto L_0x000f
            r1 = 1
            goto L_0x0010
        L_0x000f:
            r1 = 0
        L_0x0010:
            if (r1 == r3) goto L_0x0055
            com.appsflyer.internal.AFb1fSDK r1 = r7.afErrorLog()     // Catch:{ all -> 0x006c }
            java.lang.String r2 = "af_send_exc_to_server_window"
            r3 = -1
            long r1 = r1.AFInAppEventParameterName((java.lang.String) r2, (long) r3)     // Catch:{ all -> 0x006c }
            r5 = 62
            int r6 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r6 != 0) goto L_0x0027
            r1 = 80
            goto L_0x0029
        L_0x0027:
            r1 = 62
        L_0x0029:
            if (r1 == r5) goto L_0x0053
            int r1 = afErrorLogForExcManagerOnly     // Catch:{ all -> 0x006c }
            int r1 = r1 + 67
            int r2 = r1 % 128
            afWarnLog = r2     // Catch:{ all -> 0x006c }
            int r1 = r1 % 2
            int r1 = r0.AFInAppEventParameterName     // Catch:{ all -> 0x006c }
            int r0 = r0.valueOf     // Catch:{ all -> 0x006c }
            long r2 = java.lang.System.currentTimeMillis()     // Catch:{ all -> 0x006c }
            java.util.concurrent.TimeUnit r4 = java.util.concurrent.TimeUnit.DAYS     // Catch:{ all -> 0x006c }
            long r5 = (long) r0     // Catch:{ all -> 0x006c }
            long r4 = r4.toMillis(r5)     // Catch:{ all -> 0x006c }
            long r2 = r2 + r4
            com.appsflyer.internal.AFb1fSDK r0 = r7.afErrorLog()     // Catch:{ all -> 0x006c }
            java.lang.String r4 = "af_send_exc_to_server_window"
            r0.AFInAppEventType(r4, r2)     // Catch:{ all -> 0x006c }
            java.lang.String r2 = "af_send_exc_min"
            r0.AFInAppEventParameterName((java.lang.String) r2, (int) r1)     // Catch:{ all -> 0x006c }
        L_0x0053:
            monitor-exit(r7)
            return
        L_0x0055:
            com.appsflyer.internal.AFb1fSDK r0 = r7.afErrorLog()     // Catch:{ all -> 0x006c }
            java.lang.String r1 = "af_send_exc_to_server_window"
            r0.AFInAppEventParameterName(r1)     // Catch:{ all -> 0x006c }
            int r0 = afErrorLogForExcManagerOnly     // Catch:{ all -> 0x006c }
            int r0 = r0 + 89
            int r1 = r0 % 128
            afWarnLog = r1     // Catch:{ all -> 0x006c }
            int r0 = r0 % 2
            monitor-exit(r7)
            return
        L_0x006a:
            monitor-exit(r7)
            return
        L_0x006c:
            r0 = move-exception
            monitor-exit(r7)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFc1wSDK.AFLogger$LogLevel():void");
    }

    @NotNull
    private AFc1tSDK AFVersionDeclaration() {
        int i10 = afErrorLogForExcManagerOnly + 75;
        afWarnLog = i10 % 128;
        if ((i10 % 2 == 0 ? ';' : 24) != ';') {
            AFc1tSDK aFc1tSDK = (AFc1tSDK) this.afRDLog.getValue();
            int i11 = afWarnLog + 121;
            afErrorLogForExcManagerOnly = i11 % 128;
            if (!(i11 % 2 != 0)) {
                return aFc1tSDK;
            }
            throw null;
        }
        AFc1tSDK aFc1tSDK2 = (AFc1tSDK) this.afRDLog.getValue();
        throw null;
    }

    private final AFb1gSDK afDebugLog() {
        int i10 = afErrorLogForExcManagerOnly + 15;
        afWarnLog = i10 % 128;
        int i11 = i10 % 2;
        AFb1gSDK aFb1gSDK = (AFb1gSDK) this.AFInAppEventParameterName.getValue();
        int i12 = afWarnLog + 35;
        afErrorLogForExcManagerOnly = i12 % 128;
        if (i12 % 2 == 0) {
            return aFb1gSDK;
        }
        int i13 = 0 / 0;
        return aFb1gSDK;
    }

    private final AFb1fSDK afErrorLog() {
        AFb1fSDK aFb1fSDK;
        int i10 = afErrorLogForExcManagerOnly + 57;
        afWarnLog = i10 % 128;
        if (!(i10 % 2 == 0)) {
            aFb1fSDK = (AFb1fSDK) this.AFKeystoreWrapper.getValue();
        } else {
            aFb1fSDK = (AFb1fSDK) this.AFKeystoreWrapper.getValue();
            int i11 = 77 / 0;
        }
        int i12 = afWarnLog + 117;
        afErrorLogForExcManagerOnly = i12 % 128;
        if ((i12 % 2 != 0 ? '-' : 'G') != '-') {
            return aFb1fSDK;
        }
        throw null;
    }

    private final AFb1dSDK.AFa1wSDK afErrorLogForExcManagerOnly() {
        boolean z10;
        char c10;
        int i10 = afWarnLog + 85;
        afErrorLogForExcManagerOnly = i10 % 128;
        int i11 = i10 % 2;
        AFe1mSDK aFe1mSDK = values().valueOf.values;
        boolean z11 = false;
        if (aFe1mSDK != null) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (!z10) {
            AFe1wSDK aFe1wSDK = aFe1mSDK.AFInAppEventParameterName;
            if (aFe1wSDK != null) {
                c10 = 25;
            } else {
                c10 = '*';
            }
            if (c10 == 25) {
                int i12 = afErrorLogForExcManagerOnly + 119;
                afWarnLog = i12 % 128;
                if (i12 % 2 != 0) {
                    z11 = true;
                }
                AFb1dSDK.AFa1wSDK aFa1wSDK = aFe1wSDK.valueOf;
                if (z11) {
                    return aFa1wSDK;
                }
                throw null;
            }
        }
        return null;
    }

    private final ExecutorService afInfoLog() {
        int i10 = afErrorLogForExcManagerOnly + 91;
        afWarnLog = i10 % 128;
        if ((i10 % 2 == 0 ? 'a' : '%') != 'a') {
            return (ExecutorService) this.afInfoLog.getValue();
        }
        int i11 = 41 / 0;
        return (ExecutorService) this.afInfoLog.getValue();
    }

    @NotNull
    private String afRDLog() {
        String str;
        int i10 = afWarnLog + 123;
        int i11 = i10 % 128;
        afErrorLogForExcManagerOnly = i11;
        if ((i10 % 2 != 0 ? (char) 11 : 19) != 11) {
            str = this.afErrorLog;
        } else {
            str = this.afErrorLog;
            int i12 = 61 / 0;
        }
        int i13 = i11 + 31;
        afWarnLog = i13 % 128;
        int i14 = i13 % 2;
        return str;
    }

    private final void afWarnLog() {
        char c10;
        char c11;
        int i10 = afErrorLogForExcManagerOnly + 35;
        afWarnLog = i10 % 128;
        if (i10 % 2 == 0) {
            c10 = 'D';
        } else {
            c10 = ':';
        }
        if (c10 != 'D') {
            AFb1dSDK.AFa1wSDK afErrorLogForExcManagerOnly2 = afErrorLogForExcManagerOnly();
            if (afErrorLogForExcManagerOnly2 != null) {
                c11 = '=';
            } else {
                c11 = 'W';
            }
            if (c11 == '=') {
                if (AFKeystoreWrapper(afErrorLogForExcManagerOnly2)) {
                    int i11 = afWarnLog + 35;
                    afErrorLogForExcManagerOnly = i11 % 128;
                    if (i11 % 2 == 0) {
                        String str = AFLogger().values;
                        if (str != null) {
                            AFInAppEventType(new JSONObject(values((Map<String, ? extends Object>) AFInAppEventParameterName(afErrorLogForExcManagerOnly2), valueOf().values())).toString(), str);
                            return;
                        }
                        return;
                    }
                    String str2 = AFLogger().values;
                    throw null;
                }
                AFLogger.afRDLog("[Exception Manager]: ".concat("skipping"));
                int i12 = afWarnLog + 75;
                afErrorLogForExcManagerOnly = i12 % 128;
                if (i12 % 2 != 0) {
                    int i13 = 2 / 0;
                    return;
                }
                return;
            }
            return;
        }
        afErrorLogForExcManagerOnly();
        throw null;
    }

    private final synchronized void getLevel() {
        long j10;
        String str;
        char c10;
        boolean z10;
        char c11;
        AFb1dSDK.AFa1wSDK afErrorLogForExcManagerOnly2 = afErrorLogForExcManagerOnly();
        if (afErrorLogForExcManagerOnly2 != null) {
            j10 = afErrorLogForExcManagerOnly2.AFInAppEventType;
        } else {
            j10 = -1;
        }
        long currentTimeMillis = System.currentTimeMillis() / 1000;
        boolean z11 = true;
        try {
            AFb1dSDK.AFa1wSDK afErrorLogForExcManagerOnly3 = afErrorLogForExcManagerOnly();
            if (afErrorLogForExcManagerOnly3 != null) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (z10) {
                str = null;
            } else {
                str = afErrorLogForExcManagerOnly3.AFKeystoreWrapper;
                int i10 = afErrorLogForExcManagerOnly + 55;
                afWarnLog = i10 % 128;
                int i11 = i10 % 2;
            }
            if (str == null) {
                c11 = 'N';
            } else {
                c11 = 'K';
            }
            if (c11 == 'N') {
                str = "";
            }
        } catch (NullPointerException unused) {
            str = "NOT_DETECTED";
        }
        if (j10 < currentTimeMillis) {
            AFLogger.afRDLog("[Exception Manager]: ".concat("TTL is already passed"));
            afErrorLog().AFInAppEventParameterName("af_send_exc_to_server_window");
            valueOf().AFInAppEventType();
            int i12 = afWarnLog + 57;
            afErrorLogForExcManagerOnly = i12 % 128;
            if (i12 % 2 != 0) {
                z11 = false;
            }
            if (!z11) {
                int i13 = 20 / 0;
            }
        } else if (AFc1tSDK.AFa1wSDK.values(str) == -1 || AFc1tSDK.AFa1wSDK.values(str) > AFc1tSDK.AFa1wSDK.values(afRDLog())) {
            afErrorLog().AFInAppEventParameterName("af_send_exc_to_server_window");
            valueOf().AFInAppEventType();
        } else {
            int i14 = afWarnLog + 97;
            afErrorLogForExcManagerOnly = i14 % 128;
            if (i14 % 2 != 0) {
                c10 = '3';
            } else {
                c10 = 'b';
            }
            if (c10 != '3') {
                valueOf().values(afRDLog());
                return;
            }
            valueOf().values(afRDLog());
        }
    }

    public static final /* synthetic */ AFc1ySDK values(AFc1wSDK aFc1wSDK) {
        int i10 = afWarnLog + 125;
        int i11 = i10 % 128;
        afErrorLogForExcManagerOnly = i11;
        int i12 = i10 % 2;
        AFc1ySDK aFc1ySDK = aFc1wSDK.AFInAppEventType;
        int i13 = i11 + 103;
        afWarnLog = i13 % 128;
        if (!(i13 % 2 == 0)) {
            return aFc1ySDK;
        }
        int i14 = 2 / 0;
        return aFc1ySDK;
    }

    public final void AFInAppEventParameterName() {
        int i10 = afWarnLog + 107;
        afErrorLogForExcManagerOnly = i10 % 128;
        if ((i10 % 2 != 0 ? (char) 6 : 5) != 6) {
            afInfoLog().execute(new m(this));
            int i11 = afErrorLogForExcManagerOnly + 29;
            afWarnLog = i11 % 128;
            int i12 = i11 % 2;
            return;
        }
        afInfoLog().execute(new m(this));
        throw null;
    }

    public final void AFInAppEventType() {
        int i10 = afWarnLog + 25;
        afErrorLogForExcManagerOnly = i10 % 128;
        int i11 = i10 % 2;
        afInfoLog().execute(new o(this));
        int i12 = afErrorLogForExcManagerOnly + 15;
        afWarnLog = i12 % 128;
        if (i12 % 2 == 0) {
            throw null;
        }
    }

    @NotNull
    public final AFc1uSDK valueOf() {
        int i10 = afWarnLog + 95;
        afErrorLogForExcManagerOnly = i10 % 128;
        int i11 = i10 % 2;
        AFc1uSDK aFc1uSDK = (AFc1uSDK) this.AFLogger.getValue();
        int i12 = afErrorLogForExcManagerOnly + 35;
        afWarnLog = i12 % 128;
        int i13 = i12 % 2;
        return aFc1uSDK;
    }

    private final Map<String, String> AFInAppEventParameterName(AFb1dSDK.AFa1wSDK aFa1wSDK) {
        Object[] objArr = new Object[1];
        AFInAppEventParameterName("\u0004\u0007\b\u0005㘋", View.MeasureSpec.getSize(0) + 5, (byte) (Color.red(0) + 13), objArr);
        AFb1gSDK afDebugLog2 = afDebugLog();
        Map<String, String> l10 = n0.l(y.a(((String) objArr[0]).intern(), Build.BRAND), y.a("model", Build.MODEL), y.a("app_id", afDebugLog().values.values.getPackageName()), y.a("p_ex", new AFb1xSDK().values()), y.a("api", String.valueOf(Build.VERSION.SDK_INT)), y.a("sdk", afRDLog()), y.a("uid", AFa1aSDK.valueOf(afDebugLog2.values, afDebugLog2.valueOf)), y.a("exc_config", aFa1wSDK.AFInAppEventType()));
        int i10 = afErrorLogForExcManagerOnly + 23;
        afWarnLog = i10 % 128;
        int i11 = i10 % 2;
        return l10;
    }

    /* access modifiers changed from: private */
    public static final void AFInAppEventType(AFc1wSDK aFc1wSDK) {
        int i10 = afWarnLog + 115;
        afErrorLogForExcManagerOnly = i10 % 128;
        boolean z10 = false;
        boolean z11 = i10 % 2 != 0;
        aFc1wSDK.afWarnLog();
        if (!z11) {
            int i11 = afErrorLogForExcManagerOnly + 71;
            afWarnLog = i11 % 128;
            if (i11 % 2 != 0) {
                z10 = true;
            }
            if (!z10) {
                throw null;
            }
            return;
        }
        throw null;
    }

    /* access modifiers changed from: private */
    public static final void valueOf(AFc1wSDK aFc1wSDK) {
        int i10 = afErrorLogForExcManagerOnly + 99;
        afWarnLog = i10 % 128;
        int i11 = i10 % 2;
        aFc1wSDK.AFLogger$LogLevel();
        int i12 = afErrorLogForExcManagerOnly + 95;
        afWarnLog = i12 % 128;
        int i13 = i12 % 2;
    }

    private final AFb1wSDK values() {
        int i10 = afWarnLog + 69;
        afErrorLogForExcManagerOnly = i10 % 128;
        if ((i10 % 2 != 0 ? 14 : '3') != 14) {
            AFb1wSDK aFb1wSDK = (AFb1wSDK) this.values.getValue();
            int i11 = afWarnLog + 91;
            afErrorLogForExcManagerOnly = i11 % 128;
            int i12 = i11 % 2;
            return aFb1wSDK;
        }
        AFb1wSDK aFb1wSDK2 = (AFb1wSDK) this.values.getValue();
        throw null;
    }

    public final void AFKeystoreWrapper() {
        int i10 = afWarnLog + 95;
        afErrorLogForExcManagerOnly = i10 % 128;
        int i11 = i10 % 2;
        afInfoLog().execute(new n(this));
        int i12 = afErrorLogForExcManagerOnly + 121;
        afWarnLog = i12 % 128;
        if (!(i12 % 2 != 0)) {
            throw null;
        }
    }

    private final void AFInAppEventType(String str, String str2) {
        int i10 = afWarnLog + 43;
        afErrorLogForExcManagerOnly = i10 % 128;
        int i11 = i10 % 2;
        AFVersionDeclaration().valueOf(str.getBytes(b.f43366b), m0.f(y.a("Authorization", AFc1rSDK.AFInAppEventParameterName(str, str2))), 2000);
        int i12 = afWarnLog + 91;
        afErrorLogForExcManagerOnly = i12 % 128;
        int i13 = i12 % 2;
    }

    private final boolean AFKeystoreWrapper(AFb1dSDK.AFa1wSDK aFa1wSDK) {
        long currentTimeMillis = System.currentTimeMillis();
        long AFInAppEventParameterName2 = afErrorLog().AFInAppEventParameterName("af_send_exc_to_server_window", -1);
        if (aFa1wSDK.AFInAppEventType < currentTimeMillis / 1000) {
            int i10 = afErrorLogForExcManagerOnly + 53;
            afWarnLog = i10 % 128;
            return i10 % 2 == 0;
        }
        if (AFInAppEventParameterName2 != -1) {
            if (AFInAppEventParameterName2 >= currentTimeMillis) {
                int values2 = afErrorLog().values("af_send_exc_min", -1);
                if (values2 != -1) {
                    if (!(valueOf().valueOf() < values2)) {
                        if (!(AFc1tSDK.AFa1wSDK.values(aFa1wSDK.AFKeystoreWrapper) != AFc1tSDK.AFa1wSDK.values(afRDLog()))) {
                            return true;
                        }
                        int i11 = afErrorLogForExcManagerOnly + 81;
                        afWarnLog = i11 % 128;
                        int i12 = i11 % 2;
                        return false;
                    }
                }
                int i13 = afErrorLogForExcManagerOnly + 79;
                afWarnLog = i13 % 128;
                int i14 = i13 % 2;
                return false;
            }
        }
        return false;
    }

    private final boolean valueOf(AFb1dSDK.AFa1wSDK aFa1wSDK) {
        long currentTimeMillis = System.currentTimeMillis();
        long AFInAppEventParameterName2 = afErrorLog().AFInAppEventParameterName("af_send_exc_to_server_window", -1);
        if (aFa1wSDK.AFInAppEventType >= currentTimeMillis / 1000) {
            int i10 = afErrorLogForExcManagerOnly + 83;
            afWarnLog = i10 % 128;
            if (i10 % 2 != 0) {
                if (AFInAppEventParameterName2 != -1) {
                    if (!(AFInAppEventParameterName2 < currentTimeMillis)) {
                        if ((AFc1tSDK.AFa1wSDK.values(aFa1wSDK.AFKeystoreWrapper) == AFc1tSDK.AFa1wSDK.values(afRDLog()) ? '8' : 'a') == '8') {
                            int i11 = afErrorLogForExcManagerOnly + 77;
                            afWarnLog = i11 % 128;
                            int i12 = i11 % 2;
                            return true;
                        }
                    }
                }
                return false;
            }
            throw null;
        }
        int i13 = afErrorLogForExcManagerOnly + 3;
        afWarnLog = i13 % 128;
        int i14 = i13 % 2;
        return false;
    }

    public final void values(@NotNull Throwable th2, @NotNull String str) {
        int i10 = afErrorLogForExcManagerOnly + 83;
        afWarnLog = i10 % 128;
        if (!(i10 % 2 == 0)) {
            afInfoLog().execute(new l(this, th2, str));
        } else {
            afInfoLog().execute(new l(this, th2, str));
            int i11 = 75 / 0;
        }
        int i12 = afWarnLog + 29;
        afErrorLogForExcManagerOnly = i12 % 128;
        int i13 = i12 % 2;
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x002c  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x0030  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0043 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0044  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void values(com.appsflyer.internal.AFc1wSDK r4, java.lang.Throwable r5, java.lang.String r6) {
        /*
            com.appsflyer.internal.AFb1dSDK$AFa1wSDK r0 = r4.afErrorLogForExcManagerOnly()
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L_0x000a
            r3 = 1
            goto L_0x000b
        L_0x000a:
            r3 = 0
        L_0x000b:
            if (r3 == 0) goto L_0x001f
            boolean r0 = r4.valueOf((com.appsflyer.internal.AFb1dSDK.AFa1wSDK) r0)
            r3 = 15
            if (r0 != r1) goto L_0x0018
            r0 = 15
            goto L_0x001a
        L_0x0018:
            r0 = 74
        L_0x001a:
            if (r0 == r3) goto L_0x001d
            goto L_0x0029
        L_0x001d:
            r0 = 1
            goto L_0x002a
        L_0x001f:
            int r0 = afErrorLogForExcManagerOnly
            int r0 = r0 + 99
            int r3 = r0 % 128
            afWarnLog = r3
            int r0 = r0 % 2
        L_0x0029:
            r0 = 0
        L_0x002a:
            if (r0 == 0) goto L_0x002d
            r1 = 0
        L_0x002d:
            if (r1 == 0) goto L_0x0030
            goto L_0x0037
        L_0x0030:
            com.appsflyer.internal.AFc1uSDK r4 = r4.valueOf()
            r4.valueOf(r5, r6)
        L_0x0037:
            int r4 = afWarnLog
            int r4 = r4 + 89
            int r5 = r4 % 128
            afErrorLogForExcManagerOnly = r5
            int r4 = r4 % 2
            if (r4 != 0) goto L_0x0044
            return
        L_0x0044:
            r4 = 0
            throw r4     // Catch:{ all -> 0x0046 }
        L_0x0046:
            r4 = move-exception
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFc1wSDK.values(com.appsflyer.internal.AFc1wSDK, java.lang.Throwable, java.lang.String):void");
    }

    private static Map<String, Object> values(Map<String, ? extends Object> map, List<AFb1bSDK> list) {
        int i10 = afWarnLog + 61;
        afErrorLogForExcManagerOnly = i10 % 128;
        int i11 = i10 % 2;
        Map<String, Object> l10 = n0.l(y.a("deviceInfo", map), y.a("excs", AFc1tSDK.AFa1wSDK.AFInAppEventParameterName(list)));
        int i12 = afWarnLog + 73;
        afErrorLogForExcManagerOnly = i12 % 128;
        if (i12 % 2 == 0) {
            return l10;
        }
        int i13 = 86 / 0;
        return l10;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v8, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v9, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void AFInAppEventParameterName(java.lang.String r10, int r11, byte r12, java.lang.Object[] r13) {
        /*
            if (r10 == 0) goto L_0x0006
            char[] r10 = r10.toCharArray()
        L_0x0006:
            char[] r10 = (char[]) r10
            java.lang.Object r0 = com.appsflyer.internal.AFg1iSDK.afErrorLog
            monitor-enter(r0)
            char[] r1 = afDebugLog     // Catch:{ all -> 0x00f7 }
            char r2 = AFVersionDeclaration     // Catch:{ all -> 0x00f7 }
            char[] r3 = new char[r11]     // Catch:{ all -> 0x00f7 }
            int r4 = r11 % 2
            if (r4 == 0) goto L_0x001e
            int r4 = r11 + -1
            char r5 = r10[r4]     // Catch:{ all -> 0x00f7 }
            int r5 = r5 - r12
            char r5 = (char) r5     // Catch:{ all -> 0x00f7 }
            r3[r4] = r5     // Catch:{ all -> 0x00f7 }
            goto L_0x001f
        L_0x001e:
            r4 = r11
        L_0x001f:
            r5 = 0
            r6 = 1
            if (r4 <= r6) goto L_0x00e1
            com.appsflyer.internal.AFg1iSDK.values = r5     // Catch:{ all -> 0x00f7 }
        L_0x0025:
            int r7 = com.appsflyer.internal.AFg1iSDK.values     // Catch:{ all -> 0x00f7 }
            if (r7 >= r4) goto L_0x00e1
            char r7 = r10[r7]     // Catch:{ all -> 0x00f7 }
            com.appsflyer.internal.AFg1iSDK.valueOf = r7     // Catch:{ all -> 0x00f7 }
            int r7 = com.appsflyer.internal.AFg1iSDK.values     // Catch:{ all -> 0x00f7 }
            int r7 = r7 + r6
            char r7 = r10[r7]     // Catch:{ all -> 0x00f7 }
            com.appsflyer.internal.AFg1iSDK.AFKeystoreWrapper = r7     // Catch:{ all -> 0x00f7 }
            char r7 = com.appsflyer.internal.AFg1iSDK.valueOf     // Catch:{ all -> 0x00f7 }
            char r8 = com.appsflyer.internal.AFg1iSDK.AFKeystoreWrapper     // Catch:{ all -> 0x00f7 }
            if (r7 != r8) goto L_0x004d
            int r7 = com.appsflyer.internal.AFg1iSDK.values     // Catch:{ all -> 0x00f7 }
            char r8 = com.appsflyer.internal.AFg1iSDK.valueOf     // Catch:{ all -> 0x00f7 }
            int r8 = r8 - r12
            char r8 = (char) r8     // Catch:{ all -> 0x00f7 }
            r3[r7] = r8     // Catch:{ all -> 0x00f7 }
            int r7 = com.appsflyer.internal.AFg1iSDK.values     // Catch:{ all -> 0x00f7 }
            int r7 = r7 + r6
            char r8 = com.appsflyer.internal.AFg1iSDK.AFKeystoreWrapper     // Catch:{ all -> 0x00f7 }
            int r8 = r8 - r12
            char r8 = (char) r8     // Catch:{ all -> 0x00f7 }
            r3[r7] = r8     // Catch:{ all -> 0x00f7 }
            goto L_0x00d9
        L_0x004d:
            char r7 = com.appsflyer.internal.AFg1iSDK.valueOf     // Catch:{ all -> 0x00f7 }
            int r7 = r7 / r2
            com.appsflyer.internal.AFg1iSDK.AFInAppEventType = r7     // Catch:{ all -> 0x00f7 }
            char r7 = com.appsflyer.internal.AFg1iSDK.valueOf     // Catch:{ all -> 0x00f7 }
            int r7 = r7 % r2
            com.appsflyer.internal.AFg1iSDK.afInfoLog = r7     // Catch:{ all -> 0x00f7 }
            char r7 = com.appsflyer.internal.AFg1iSDK.AFKeystoreWrapper     // Catch:{ all -> 0x00f7 }
            int r7 = r7 / r2
            com.appsflyer.internal.AFg1iSDK.AFInAppEventParameterName = r7     // Catch:{ all -> 0x00f7 }
            char r7 = com.appsflyer.internal.AFg1iSDK.AFKeystoreWrapper     // Catch:{ all -> 0x00f7 }
            int r7 = r7 % r2
            com.appsflyer.internal.AFg1iSDK.afRDLog = r7     // Catch:{ all -> 0x00f7 }
            int r7 = com.appsflyer.internal.AFg1iSDK.afInfoLog     // Catch:{ all -> 0x00f7 }
            int r8 = com.appsflyer.internal.AFg1iSDK.afRDLog     // Catch:{ all -> 0x00f7 }
            if (r7 != r8) goto L_0x0090
            int r7 = com.appsflyer.internal.AFg1iSDK.AFInAppEventType     // Catch:{ all -> 0x00f7 }
            int r7 = r7 + r2
            int r7 = r7 - r6
            int r7 = r7 % r2
            com.appsflyer.internal.AFg1iSDK.AFInAppEventType = r7     // Catch:{ all -> 0x00f7 }
            int r7 = com.appsflyer.internal.AFg1iSDK.AFInAppEventParameterName     // Catch:{ all -> 0x00f7 }
            int r7 = r7 + r2
            int r7 = r7 - r6
            int r7 = r7 % r2
            com.appsflyer.internal.AFg1iSDK.AFInAppEventParameterName = r7     // Catch:{ all -> 0x00f7 }
            int r7 = com.appsflyer.internal.AFg1iSDK.AFInAppEventType     // Catch:{ all -> 0x00f7 }
            int r7 = r7 * r2
            int r8 = com.appsflyer.internal.AFg1iSDK.afInfoLog     // Catch:{ all -> 0x00f7 }
            int r7 = r7 + r8
            int r8 = com.appsflyer.internal.AFg1iSDK.AFInAppEventParameterName     // Catch:{ all -> 0x00f7 }
            int r8 = r8 * r2
            int r9 = com.appsflyer.internal.AFg1iSDK.afRDLog     // Catch:{ all -> 0x00f7 }
            int r8 = r8 + r9
            int r9 = com.appsflyer.internal.AFg1iSDK.values     // Catch:{ all -> 0x00f7 }
            char r7 = r1[r7]     // Catch:{ all -> 0x00f7 }
            r3[r9] = r7     // Catch:{ all -> 0x00f7 }
            int r9 = r9 + 1
            char r7 = r1[r8]     // Catch:{ all -> 0x00f7 }
            r3[r9] = r7     // Catch:{ all -> 0x00f7 }
            goto L_0x00d9
        L_0x0090:
            int r7 = com.appsflyer.internal.AFg1iSDK.AFInAppEventType     // Catch:{ all -> 0x00f7 }
            int r8 = com.appsflyer.internal.AFg1iSDK.AFInAppEventParameterName     // Catch:{ all -> 0x00f7 }
            if (r7 != r8) goto L_0x00bf
            int r7 = com.appsflyer.internal.AFg1iSDK.afInfoLog     // Catch:{ all -> 0x00f7 }
            int r7 = r7 + r2
            int r7 = r7 - r6
            int r7 = r7 % r2
            com.appsflyer.internal.AFg1iSDK.afInfoLog = r7     // Catch:{ all -> 0x00f7 }
            int r7 = com.appsflyer.internal.AFg1iSDK.afRDLog     // Catch:{ all -> 0x00f7 }
            int r7 = r7 + r2
            int r7 = r7 - r6
            int r7 = r7 % r2
            com.appsflyer.internal.AFg1iSDK.afRDLog = r7     // Catch:{ all -> 0x00f7 }
            int r7 = com.appsflyer.internal.AFg1iSDK.AFInAppEventType     // Catch:{ all -> 0x00f7 }
            int r7 = r7 * r2
            int r8 = com.appsflyer.internal.AFg1iSDK.afInfoLog     // Catch:{ all -> 0x00f7 }
            int r7 = r7 + r8
            int r8 = com.appsflyer.internal.AFg1iSDK.AFInAppEventParameterName     // Catch:{ all -> 0x00f7 }
            int r8 = r8 * r2
            int r9 = com.appsflyer.internal.AFg1iSDK.afRDLog     // Catch:{ all -> 0x00f7 }
            int r8 = r8 + r9
            int r9 = com.appsflyer.internal.AFg1iSDK.values     // Catch:{ all -> 0x00f7 }
            char r7 = r1[r7]     // Catch:{ all -> 0x00f7 }
            r3[r9] = r7     // Catch:{ all -> 0x00f7 }
            int r9 = r9 + 1
            char r7 = r1[r8]     // Catch:{ all -> 0x00f7 }
            r3[r9] = r7     // Catch:{ all -> 0x00f7 }
            goto L_0x00d9
        L_0x00bf:
            int r7 = com.appsflyer.internal.AFg1iSDK.AFInAppEventType     // Catch:{ all -> 0x00f7 }
            int r7 = r7 * r2
            int r8 = com.appsflyer.internal.AFg1iSDK.afRDLog     // Catch:{ all -> 0x00f7 }
            int r7 = r7 + r8
            int r8 = com.appsflyer.internal.AFg1iSDK.AFInAppEventParameterName     // Catch:{ all -> 0x00f7 }
            int r8 = r8 * r2
            int r9 = com.appsflyer.internal.AFg1iSDK.afInfoLog     // Catch:{ all -> 0x00f7 }
            int r8 = r8 + r9
            int r9 = com.appsflyer.internal.AFg1iSDK.values     // Catch:{ all -> 0x00f7 }
            char r7 = r1[r7]     // Catch:{ all -> 0x00f7 }
            r3[r9] = r7     // Catch:{ all -> 0x00f7 }
            int r9 = r9 + 1
            char r7 = r1[r8]     // Catch:{ all -> 0x00f7 }
            r3[r9] = r7     // Catch:{ all -> 0x00f7 }
        L_0x00d9:
            int r7 = com.appsflyer.internal.AFg1iSDK.values     // Catch:{ all -> 0x00f7 }
            int r7 = r7 + 2
            com.appsflyer.internal.AFg1iSDK.values = r7     // Catch:{ all -> 0x00f7 }
            goto L_0x0025
        L_0x00e1:
            r10 = 0
        L_0x00e2:
            if (r10 >= r11) goto L_0x00ee
            char r12 = r3[r10]     // Catch:{ all -> 0x00f7 }
            r12 = r12 ^ 13722(0x359a, float:1.9229E-41)
            char r12 = (char) r12     // Catch:{ all -> 0x00f7 }
            r3[r10] = r12     // Catch:{ all -> 0x00f7 }
            int r10 = r10 + 1
            goto L_0x00e2
        L_0x00ee:
            java.lang.String r10 = new java.lang.String     // Catch:{ all -> 0x00f7 }
            r10.<init>(r3)     // Catch:{ all -> 0x00f7 }
            monitor-exit(r0)     // Catch:{ all -> 0x00f7 }
            r13[r5] = r10
            return
        L_0x00f7:
            r10 = move-exception
            monitor-exit(r0)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFc1wSDK.AFInAppEventParameterName(java.lang.String, int, byte, java.lang.Object[]):void");
    }
}
