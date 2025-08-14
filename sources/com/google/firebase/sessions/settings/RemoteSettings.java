package com.google.firebase.sessions.settings;

import a2.f;
import androidx.annotation.VisibleForTesting;
import com.google.firebase.installations.FirebaseInstallationsApi;
import com.google.firebase.sessions.ApplicationInfo;
import d2.d;
import kn.a;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.Regex;
import ln.n0;
import ln.o0;
import ln.y1;
import org.jetbrains.annotations.NotNull;
import un.a;
import un.c;

@Metadata(bv = {}, d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 /2\u00020\u0001:\u0001/B5\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\f\u0010,\u001a\b\u0012\u0004\u0012\u00020+0*¢\u0006\u0004\b-\u0010.J\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0013\u0010\u0006\u001a\u00020\u0005H@ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\t\u001a\u00020\bH\u0016J\u000f\u0010\f\u001a\u00020\u0005H\u0001¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001a\u001a\u00020\u00198\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001d\u001a\u00020\u001c8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010!\u001a\u0004\u0018\u00010\b8VX\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 R\u001f\u0010%\u001a\u0004\u0018\u00010\"8VX\u0004ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0006\u001a\u0004\b#\u0010$R\u0016\u0010)\u001a\u0004\u0018\u00010&8VX\u0004¢\u0006\u0006\u001a\u0004\b'\u0010(\u0002\u000f\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u00060"}, d2 = {"Lcom/google/firebase/sessions/settings/RemoteSettings;", "Lcom/google/firebase/sessions/settings/SettingsProvider;", "", "s", "removeForwardSlashesIn", "", "updateSettings", "(Lkotlin/coroutines/d;)Ljava/lang/Object;", "", "isSettingsStale", "clearCachedSettings$com_google_firebase_firebase_sessions", "()V", "clearCachedSettings", "Lkotlin/coroutines/CoroutineContext;", "backgroundDispatcher", "Lkotlin/coroutines/CoroutineContext;", "Lcom/google/firebase/installations/FirebaseInstallationsApi;", "firebaseInstallationsApi", "Lcom/google/firebase/installations/FirebaseInstallationsApi;", "Lcom/google/firebase/sessions/ApplicationInfo;", "appInfo", "Lcom/google/firebase/sessions/ApplicationInfo;", "Lcom/google/firebase/sessions/settings/CrashlyticsSettingsFetcher;", "configsFetcher", "Lcom/google/firebase/sessions/settings/CrashlyticsSettingsFetcher;", "Lcom/google/firebase/sessions/settings/SettingsCache;", "settingsCache", "Lcom/google/firebase/sessions/settings/SettingsCache;", "Lun/a;", "fetchInProgress", "Lun/a;", "getSessionEnabled", "()Ljava/lang/Boolean;", "sessionEnabled", "Lkn/a;", "getSessionRestartTimeout-FghU774", "()Lkn/a;", "sessionRestartTimeout", "", "getSamplingRate", "()Ljava/lang/Double;", "samplingRate", "La2/f;", "Ld2/d;", "dataStore", "<init>", "(Lkotlin/coroutines/CoroutineContext;Lcom/google/firebase/installations/FirebaseInstallationsApi;Lcom/google/firebase/sessions/ApplicationInfo;Lcom/google/firebase/sessions/settings/CrashlyticsSettingsFetcher;La2/f;)V", "Companion", "com.google.firebase-firebase-sessions"}, k = 1, mv = {1, 7, 1})
public final class RemoteSettings implements SettingsProvider {
    @NotNull
    private static final Companion Companion = new Companion((DefaultConstructorMarker) null);
    @NotNull
    @Deprecated
    public static final String FORWARD_SLASH_STRING = "/";
    @NotNull
    @Deprecated
    public static final String TAG = "SessionConfigFetcher";
    @NotNull
    private final ApplicationInfo appInfo;
    @NotNull
    private final CoroutineContext backgroundDispatcher;
    @NotNull
    private final CrashlyticsSettingsFetcher configsFetcher;
    @NotNull
    private final a fetchInProgress = c.b(false, 1, (Object) null);
    @NotNull
    private final FirebaseInstallationsApi firebaseInstallationsApi;
    /* access modifiers changed from: private */
    @NotNull
    public final SettingsCache settingsCache;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/google/firebase/sessions/settings/RemoteSettings$Companion;", "", "()V", "FORWARD_SLASH_STRING", "", "TAG", "com.google.firebase-firebase-sessions"}, k = 1, mv = {1, 7, 1}, xi = 48)
    private static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public RemoteSettings(@NotNull CoroutineContext coroutineContext, @NotNull FirebaseInstallationsApi firebaseInstallationsApi2, @NotNull ApplicationInfo applicationInfo, @NotNull CrashlyticsSettingsFetcher crashlyticsSettingsFetcher, @NotNull f<d> fVar) {
        this.backgroundDispatcher = coroutineContext;
        this.firebaseInstallationsApi = firebaseInstallationsApi2;
        this.appInfo = applicationInfo;
        this.configsFetcher = crashlyticsSettingsFetcher;
        this.settingsCache = new SettingsCache(fVar);
    }

    private final String removeForwardSlashesIn(String str) {
        return new Regex("/").replace(str, "");
    }

    @VisibleForTesting
    public final void clearCachedSettings$com_google_firebase_firebase_sessions() {
        y1 unused = k.d(n0.a(this.backgroundDispatcher), (CoroutineContext) null, (o0) null, new RemoteSettings$clearCachedSettings$1(this, (kotlin.coroutines.d<? super RemoteSettings$clearCachedSettings$1>) null), 3, (Object) null);
    }

    public Double getSamplingRate() {
        return this.settingsCache.sessionSamplingRate();
    }

    public Boolean getSessionEnabled() {
        return this.settingsCache.sessionsEnabled();
    }

    /* renamed from: getSessionRestartTimeout-FghU774  reason: not valid java name */
    public kn.a m12getSessionRestartTimeoutFghU774() {
        Integer sessionRestartTimeout = this.settingsCache.sessionRestartTimeout();
        if (sessionRestartTimeout == null) {
            return null;
        }
        a.C0778a aVar = kn.a.f42521b;
        return kn.a.l(kn.c.s(sessionRestartTimeout.intValue(), kn.d.SECONDS));
    }

    public boolean isSettingsStale() {
        return this.settingsCache.hasCacheExpired$com_google_firebase_firebase_sessions();
    }

    /* JADX WARNING: Removed duplicated region for block: B:23:0x0062  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x0091 A[Catch:{ all -> 0x0052 }] */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x009c A[SYNTHETIC, Splitter:B:39:0x009c] */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x00b3 A[Catch:{ all -> 0x0052 }] */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x00be  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x002c  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Object updateSettings(@org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super kotlin.Unit> r17) {
        /*
            r16 = this;
            r1 = r16
            r0 = r17
            boolean r2 = r0 instanceof com.google.firebase.sessions.settings.RemoteSettings$updateSettings$1
            if (r2 == 0) goto L_0x0017
            r2 = r0
            com.google.firebase.sessions.settings.RemoteSettings$updateSettings$1 r2 = (com.google.firebase.sessions.settings.RemoteSettings$updateSettings$1) r2
            int r3 = r2.label
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L_0x0017
            int r3 = r3 - r4
            r2.label = r3
            goto L_0x001c
        L_0x0017:
            com.google.firebase.sessions.settings.RemoteSettings$updateSettings$1 r2 = new com.google.firebase.sessions.settings.RemoteSettings$updateSettings$1
            r2.<init>(r1, r0)
        L_0x001c:
            java.lang.Object r0 = r2.result
            java.lang.Object r3 = vk.d.f()
            int r4 = r2.label
            java.lang.String r5 = "SessionConfigFetcher"
            r6 = 3
            r7 = 2
            r8 = 1
            r9 = 0
            if (r4 == 0) goto L_0x0062
            if (r4 == r8) goto L_0x0056
            if (r4 == r7) goto L_0x0046
            if (r4 != r6) goto L_0x003e
            java.lang.Object r2 = r2.L$0
            un.a r2 = (un.a) r2
            sk.u.b(r0)     // Catch:{ all -> 0x003b }
            goto L_0x013a
        L_0x003b:
            r0 = move-exception
            goto L_0x0142
        L_0x003e:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r2)
            throw r0
        L_0x0046:
            java.lang.Object r4 = r2.L$1
            un.a r4 = (un.a) r4
            java.lang.Object r10 = r2.L$0
            com.google.firebase.sessions.settings.RemoteSettings r10 = (com.google.firebase.sessions.settings.RemoteSettings) r10
            sk.u.b(r0)     // Catch:{ all -> 0x0052 }
            goto L_0x00af
        L_0x0052:
            r0 = move-exception
            r2 = r4
            goto L_0x0142
        L_0x0056:
            java.lang.Object r4 = r2.L$1
            un.a r4 = (un.a) r4
            java.lang.Object r10 = r2.L$0
            com.google.firebase.sessions.settings.RemoteSettings r10 = (com.google.firebase.sessions.settings.RemoteSettings) r10
            sk.u.b(r0)
            goto L_0x0089
        L_0x0062:
            sk.u.b(r0)
            un.a r0 = r1.fetchInProgress
            boolean r0 = r0.a()
            if (r0 != 0) goto L_0x0078
            com.google.firebase.sessions.settings.SettingsCache r0 = r1.settingsCache
            boolean r0 = r0.hasCacheExpired$com_google_firebase_firebase_sessions()
            if (r0 != 0) goto L_0x0078
            kotlin.Unit r0 = kotlin.Unit.f39065a
            return r0
        L_0x0078:
            un.a r0 = r1.fetchInProgress
            r2.L$0 = r1
            r2.L$1 = r0
            r2.label = r8
            java.lang.Object r4 = r0.b(r9, r2)
            if (r4 != r3) goto L_0x0087
            return r3
        L_0x0087:
            r4 = r0
            r10 = r1
        L_0x0089:
            com.google.firebase.sessions.settings.SettingsCache r0 = r10.settingsCache     // Catch:{ all -> 0x0052 }
            boolean r0 = r0.hasCacheExpired$com_google_firebase_firebase_sessions()     // Catch:{ all -> 0x0052 }
            if (r0 != 0) goto L_0x009c
            java.lang.String r0 = "Remote settings cache not expired. Using cached values."
            android.util.Log.d(r5, r0)     // Catch:{ all -> 0x0052 }
            kotlin.Unit r0 = kotlin.Unit.f39065a     // Catch:{ all -> 0x0052 }
            r4.c(r9)
            return r0
        L_0x009c:
            com.google.firebase.installations.FirebaseInstallationsApi r0 = r10.firebaseInstallationsApi     // Catch:{ all -> 0x0052 }
            com.google.android.gms.tasks.Task r0 = r0.getId()     // Catch:{ all -> 0x0052 }
            r2.L$0 = r10     // Catch:{ all -> 0x0052 }
            r2.L$1 = r4     // Catch:{ all -> 0x0052 }
            r2.label = r7     // Catch:{ all -> 0x0052 }
            java.lang.Object r0 = vn.b.a(r0, r2)     // Catch:{ all -> 0x0052 }
            if (r0 != r3) goto L_0x00af
            return r3
        L_0x00af:
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ all -> 0x0052 }
            if (r0 != 0) goto L_0x00be
            java.lang.String r0 = "Error getting Firebase Installation ID. Skipping this Session Event."
            android.util.Log.w(r5, r0)     // Catch:{ all -> 0x0052 }
            kotlin.Unit r0 = kotlin.Unit.f39065a     // Catch:{ all -> 0x0052 }
            r4.c(r9)
            return r0
        L_0x00be:
            r11 = 5
            kotlin.Pair[] r11 = new kotlin.Pair[r11]     // Catch:{ all -> 0x0052 }
            java.lang.String r12 = "X-Crashlytics-Installation-ID"
            kotlin.Pair r0 = sk.y.a(r12, r0)     // Catch:{ all -> 0x0052 }
            r12 = 0
            r11[r12] = r0     // Catch:{ all -> 0x0052 }
            java.lang.String r0 = "X-Crashlytics-Device-Model"
            kotlin.jvm.internal.s0 r13 = kotlin.jvm.internal.s0.f39155a     // Catch:{ all -> 0x0052 }
            java.lang.String r13 = "%s/%s"
            java.lang.Object[] r14 = new java.lang.Object[r7]     // Catch:{ all -> 0x0052 }
            java.lang.String r15 = android.os.Build.MANUFACTURER     // Catch:{ all -> 0x0052 }
            r14[r12] = r15     // Catch:{ all -> 0x0052 }
            java.lang.String r12 = android.os.Build.MODEL     // Catch:{ all -> 0x0052 }
            r14[r8] = r12     // Catch:{ all -> 0x0052 }
            java.lang.Object[] r12 = java.util.Arrays.copyOf(r14, r7)     // Catch:{ all -> 0x0052 }
            java.lang.String r12 = java.lang.String.format(r13, r12)     // Catch:{ all -> 0x0052 }
            java.lang.String r12 = r10.removeForwardSlashesIn(r12)     // Catch:{ all -> 0x0052 }
            kotlin.Pair r0 = sk.y.a(r0, r12)     // Catch:{ all -> 0x0052 }
            r11[r8] = r0     // Catch:{ all -> 0x0052 }
            java.lang.String r0 = "X-Crashlytics-OS-Build-Version"
            java.lang.String r8 = android.os.Build.VERSION.INCREMENTAL     // Catch:{ all -> 0x0052 }
            java.lang.String r8 = r10.removeForwardSlashesIn(r8)     // Catch:{ all -> 0x0052 }
            kotlin.Pair r0 = sk.y.a(r0, r8)     // Catch:{ all -> 0x0052 }
            r11[r7] = r0     // Catch:{ all -> 0x0052 }
            java.lang.String r0 = "X-Crashlytics-OS-Display-Version"
            java.lang.String r7 = android.os.Build.VERSION.RELEASE     // Catch:{ all -> 0x0052 }
            java.lang.String r7 = r10.removeForwardSlashesIn(r7)     // Catch:{ all -> 0x0052 }
            kotlin.Pair r0 = sk.y.a(r0, r7)     // Catch:{ all -> 0x0052 }
            r11[r6] = r0     // Catch:{ all -> 0x0052 }
            r0 = 4
            java.lang.String r7 = "X-Crashlytics-API-Client-Version"
            com.google.firebase.sessions.ApplicationInfo r8 = r10.appInfo     // Catch:{ all -> 0x0052 }
            java.lang.String r8 = r8.getSessionSdkVersion()     // Catch:{ all -> 0x0052 }
            kotlin.Pair r7 = sk.y.a(r7, r8)     // Catch:{ all -> 0x0052 }
            r11[r0] = r7     // Catch:{ all -> 0x0052 }
            java.util.Map r0 = kotlin.collections.n0.l(r11)     // Catch:{ all -> 0x0052 }
            java.lang.String r7 = "Fetching settings from server."
            android.util.Log.d(r5, r7)     // Catch:{ all -> 0x0052 }
            com.google.firebase.sessions.settings.CrashlyticsSettingsFetcher r5 = r10.configsFetcher     // Catch:{ all -> 0x0052 }
            com.google.firebase.sessions.settings.RemoteSettings$updateSettings$2$1 r7 = new com.google.firebase.sessions.settings.RemoteSettings$updateSettings$2$1     // Catch:{ all -> 0x0052 }
            r7.<init>(r10, r9)     // Catch:{ all -> 0x0052 }
            com.google.firebase.sessions.settings.RemoteSettings$updateSettings$2$2 r8 = new com.google.firebase.sessions.settings.RemoteSettings$updateSettings$2$2     // Catch:{ all -> 0x0052 }
            r8.<init>(r9)     // Catch:{ all -> 0x0052 }
            r2.L$0 = r4     // Catch:{ all -> 0x0052 }
            r2.L$1 = r9     // Catch:{ all -> 0x0052 }
            r2.label = r6     // Catch:{ all -> 0x0052 }
            java.lang.Object r0 = r5.doConfigFetch(r0, r7, r8, r2)     // Catch:{ all -> 0x0052 }
            if (r0 != r3) goto L_0x0139
            return r3
        L_0x0139:
            r2 = r4
        L_0x013a:
            kotlin.Unit r0 = kotlin.Unit.f39065a     // Catch:{ all -> 0x003b }
            r2.c(r9)
            kotlin.Unit r0 = kotlin.Unit.f39065a
            return r0
        L_0x0142:
            r2.c(r9)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.sessions.settings.RemoteSettings.updateSettings(kotlin.coroutines.d):java.lang.Object");
    }
}
