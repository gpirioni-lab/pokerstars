package com.google.firebase.sessions.settings;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

@Metadata(bv = {}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H@"}, d2 = {"Lorg/json/JSONObject;", "it", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@f(c = "com.google.firebase.sessions.settings.RemoteSettings$updateSettings$2$1", f = "RemoteSettings.kt", l = {125, 128, 131, 133, 134, 136}, m = "invokeSuspend")
final class RemoteSettings$updateSettings$2$1 extends l implements Function2<JSONObject, d<? super Unit>, Object> {
    /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ RemoteSettings this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    RemoteSettings$updateSettings$2$1(RemoteSettings remoteSettings, d<? super RemoteSettings$updateSettings$2$1> dVar) {
        super(2, dVar);
        this.this$0 = remoteSettings;
    }

    @NotNull
    public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
        RemoteSettings$updateSettings$2$1 remoteSettings$updateSettings$2$1 = new RemoteSettings$updateSettings$2$1(this.this$0, dVar);
        remoteSettings$updateSettings$2$1.L$0 = obj;
        return remoteSettings$updateSettings$2$1;
    }

    public final Object invoke(@NotNull JSONObject jSONObject, d<? super Unit> dVar) {
        return ((RemoteSettings$updateSettings$2$1) create(jSONObject, dVar)).invokeSuspend(Unit.f39065a);
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x00f1, code lost:
        r13 = (java.lang.Integer) r8.f39149a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x00f5, code lost:
        if (r13 == null) goto L_0x0114;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x00f7, code lost:
        r2 = r12.this$0;
        r13.intValue();
        r12.L$0 = r1;
        r12.L$1 = r0;
        r12.L$2 = null;
        r12.label = 2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x0111, code lost:
        if (r2.settingsCache.updateSessionRestartTimeout((java.lang.Integer) r8.f39149a, r12) != r4) goto L_0x0114;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x0113, code lost:
        return r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x0114, code lost:
        r13 = (java.lang.Double) r1.f39149a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x0118, code lost:
        if (r13 == null) goto L_0x0137;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x011a, code lost:
        r2 = r12.this$0;
        r13.doubleValue();
        r12.L$0 = r0;
        r12.L$1 = null;
        r12.L$2 = null;
        r12.label = 3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x0134, code lost:
        if (r2.settingsCache.updateSamplingRate((java.lang.Double) r1.f39149a, r12) != r4) goto L_0x0137;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x0136, code lost:
        return r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x0137, code lost:
        r13 = (java.lang.Integer) r0.f39149a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x013b, code lost:
        if (r13 == null) goto L_0x015d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:0x013d, code lost:
        r1 = r12.this$0;
        r13.intValue();
        r12.L$0 = null;
        r12.L$1 = null;
        r12.L$2 = null;
        r12.label = 4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x0157, code lost:
        if (r1.settingsCache.updateSessionCacheDuration((java.lang.Integer) r0.f39149a, r12) != r4) goto L_0x015a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:0x0159, code lost:
        return r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x015a, code lost:
        r13 = kotlin.Unit.f39065a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:0x015d, code lost:
        r13 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:0x015e, code lost:
        if (r13 != null) goto L_0x017d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:58:0x0160, code lost:
        r13 = r12.this$0.settingsCache;
        r0 = kotlin.coroutines.jvm.internal.b.c(86400);
        r12.L$0 = null;
        r12.L$1 = null;
        r12.L$2 = null;
        r12.label = 5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:59:0x017a, code lost:
        if (r13.updateSessionCacheDuration(r0, r12) != r4) goto L_0x017d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:60:0x017c, code lost:
        return r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:61:0x017d, code lost:
        r13 = r12.this$0.settingsCache;
        r0 = kotlin.coroutines.jvm.internal.b.d(java.lang.System.currentTimeMillis());
        r12.L$0 = null;
        r12.L$1 = null;
        r12.L$2 = null;
        r12.label = 6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:62:0x0198, code lost:
        if (r13.updateSessionCacheUpdatedTime(r0, r12) != r4) goto L_0x019b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:63:0x019a, code lost:
        return r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:65:0x019d, code lost:
        return kotlin.Unit.f39065a;
     */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x00d0  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x00ef  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r13) {
        /*
            r12 = this;
            java.lang.String r0 = "cache_duration"
            java.lang.String r1 = "session_timeout_seconds"
            java.lang.String r2 = "sampling_rate"
            java.lang.String r3 = "sessions_enabled"
            java.lang.Object r4 = vk.d.f()
            int r5 = r12.label
            r6 = 0
            switch(r5) {
                case 0: goto L_0x0050;
                case 1: goto L_0x003f;
                case 2: goto L_0x0032;
                case 3: goto L_0x0029;
                case 4: goto L_0x0024;
                case 5: goto L_0x001f;
                case 6: goto L_0x001a;
                default: goto L_0x0012;
            }
        L_0x0012:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r0)
            throw r13
        L_0x001a:
            sk.u.b(r13)
            goto L_0x019b
        L_0x001f:
            sk.u.b(r13)
            goto L_0x017d
        L_0x0024:
            sk.u.b(r13)
            goto L_0x015a
        L_0x0029:
            java.lang.Object r0 = r12.L$0
            kotlin.jvm.internal.m0 r0 = (kotlin.jvm.internal.m0) r0
            sk.u.b(r13)
            goto L_0x0137
        L_0x0032:
            java.lang.Object r0 = r12.L$1
            kotlin.jvm.internal.m0 r0 = (kotlin.jvm.internal.m0) r0
            java.lang.Object r1 = r12.L$0
            kotlin.jvm.internal.m0 r1 = (kotlin.jvm.internal.m0) r1
            sk.u.b(r13)
            goto L_0x0114
        L_0x003f:
            java.lang.Object r0 = r12.L$2
            kotlin.jvm.internal.m0 r0 = (kotlin.jvm.internal.m0) r0
            java.lang.Object r1 = r12.L$1
            kotlin.jvm.internal.m0 r1 = (kotlin.jvm.internal.m0) r1
            java.lang.Object r2 = r12.L$0
            kotlin.jvm.internal.m0 r2 = (kotlin.jvm.internal.m0) r2
            sk.u.b(r13)
            goto L_0x00ec
        L_0x0050:
            sk.u.b(r13)
            java.lang.Object r13 = r12.L$0
            org.json.JSONObject r13 = (org.json.JSONObject) r13
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r7 = "Fetched settings: "
            r5.append(r7)
            r5.append(r13)
            java.lang.String r5 = r5.toString()
            java.lang.String r7 = "SessionConfigFetcher"
            android.util.Log.d(r7, r5)
            kotlin.jvm.internal.m0 r5 = new kotlin.jvm.internal.m0
            r5.<init>()
            kotlin.jvm.internal.m0 r8 = new kotlin.jvm.internal.m0
            r8.<init>()
            kotlin.jvm.internal.m0 r9 = new kotlin.jvm.internal.m0
            r9.<init>()
            java.lang.String r10 = "app_quality"
            boolean r11 = r13.has(r10)
            if (r11 == 0) goto L_0x00cd
            java.lang.Object r13 = r13.get(r10)
            org.json.JSONObject r13 = (org.json.JSONObject) r13
            boolean r10 = r13.has(r3)     // Catch:{ JSONException -> 0x00c5 }
            if (r10 == 0) goto L_0x0097
            java.lang.Object r3 = r13.get(r3)     // Catch:{ JSONException -> 0x00c5 }
            java.lang.Boolean r3 = (java.lang.Boolean) r3     // Catch:{ JSONException -> 0x00c5 }
            goto L_0x0098
        L_0x0097:
            r3 = r6
        L_0x0098:
            boolean r10 = r13.has(r2)     // Catch:{ JSONException -> 0x00c3 }
            if (r10 == 0) goto L_0x00a6
            java.lang.Object r2 = r13.get(r2)     // Catch:{ JSONException -> 0x00c3 }
            java.lang.Double r2 = (java.lang.Double) r2     // Catch:{ JSONException -> 0x00c3 }
            r5.f39149a = r2     // Catch:{ JSONException -> 0x00c3 }
        L_0x00a6:
            boolean r2 = r13.has(r1)     // Catch:{ JSONException -> 0x00c3 }
            if (r2 == 0) goto L_0x00b4
            java.lang.Object r1 = r13.get(r1)     // Catch:{ JSONException -> 0x00c3 }
            java.lang.Integer r1 = (java.lang.Integer) r1     // Catch:{ JSONException -> 0x00c3 }
            r8.f39149a = r1     // Catch:{ JSONException -> 0x00c3 }
        L_0x00b4:
            boolean r1 = r13.has(r0)     // Catch:{ JSONException -> 0x00c3 }
            if (r1 == 0) goto L_0x00ce
            java.lang.Object r13 = r13.get(r0)     // Catch:{ JSONException -> 0x00c3 }
            java.lang.Integer r13 = (java.lang.Integer) r13     // Catch:{ JSONException -> 0x00c3 }
            r9.f39149a = r13     // Catch:{ JSONException -> 0x00c3 }
            goto L_0x00ce
        L_0x00c3:
            r13 = move-exception
            goto L_0x00c7
        L_0x00c5:
            r13 = move-exception
            r3 = r6
        L_0x00c7:
            java.lang.String r0 = "Error parsing the configs remotely fetched: "
            android.util.Log.e(r7, r0, r13)
            goto L_0x00ce
        L_0x00cd:
            r3 = r6
        L_0x00ce:
            if (r3 == 0) goto L_0x00ef
            com.google.firebase.sessions.settings.RemoteSettings r13 = r12.this$0
            r3.booleanValue()
            com.google.firebase.sessions.settings.SettingsCache r13 = r13.settingsCache
            r12.L$0 = r5
            r12.L$1 = r8
            r12.L$2 = r9
            r0 = 1
            r12.label = r0
            java.lang.Object r13 = r13.updateSettingsEnabled(r3, r12)
            if (r13 != r4) goto L_0x00e9
            return r4
        L_0x00e9:
            r2 = r5
            r1 = r8
            r0 = r9
        L_0x00ec:
            r8 = r1
            r1 = r2
            goto L_0x00f1
        L_0x00ef:
            r1 = r5
            r0 = r9
        L_0x00f1:
            T r13 = r8.f39149a
            java.lang.Integer r13 = (java.lang.Integer) r13
            if (r13 == 0) goto L_0x0114
            com.google.firebase.sessions.settings.RemoteSettings r2 = r12.this$0
            r13.intValue()
            com.google.firebase.sessions.settings.SettingsCache r13 = r2.settingsCache
            T r2 = r8.f39149a
            java.lang.Integer r2 = (java.lang.Integer) r2
            r12.L$0 = r1
            r12.L$1 = r0
            r12.L$2 = r6
            r3 = 2
            r12.label = r3
            java.lang.Object r13 = r13.updateSessionRestartTimeout(r2, r12)
            if (r13 != r4) goto L_0x0114
            return r4
        L_0x0114:
            T r13 = r1.f39149a
            java.lang.Double r13 = (java.lang.Double) r13
            if (r13 == 0) goto L_0x0137
            com.google.firebase.sessions.settings.RemoteSettings r2 = r12.this$0
            r13.doubleValue()
            com.google.firebase.sessions.settings.SettingsCache r13 = r2.settingsCache
            T r1 = r1.f39149a
            java.lang.Double r1 = (java.lang.Double) r1
            r12.L$0 = r0
            r12.L$1 = r6
            r12.L$2 = r6
            r2 = 3
            r12.label = r2
            java.lang.Object r13 = r13.updateSamplingRate(r1, r12)
            if (r13 != r4) goto L_0x0137
            return r4
        L_0x0137:
            T r13 = r0.f39149a
            java.lang.Integer r13 = (java.lang.Integer) r13
            if (r13 == 0) goto L_0x015d
            com.google.firebase.sessions.settings.RemoteSettings r1 = r12.this$0
            r13.intValue()
            com.google.firebase.sessions.settings.SettingsCache r13 = r1.settingsCache
            T r0 = r0.f39149a
            java.lang.Integer r0 = (java.lang.Integer) r0
            r12.L$0 = r6
            r12.L$1 = r6
            r12.L$2 = r6
            r1 = 4
            r12.label = r1
            java.lang.Object r13 = r13.updateSessionCacheDuration(r0, r12)
            if (r13 != r4) goto L_0x015a
            return r4
        L_0x015a:
            kotlin.Unit r13 = kotlin.Unit.f39065a
            goto L_0x015e
        L_0x015d:
            r13 = r6
        L_0x015e:
            if (r13 != 0) goto L_0x017d
            com.google.firebase.sessions.settings.RemoteSettings r13 = r12.this$0
            com.google.firebase.sessions.settings.SettingsCache r13 = r13.settingsCache
            r0 = 86400(0x15180, float:1.21072E-40)
            java.lang.Integer r0 = kotlin.coroutines.jvm.internal.b.c(r0)
            r12.L$0 = r6
            r12.L$1 = r6
            r12.L$2 = r6
            r1 = 5
            r12.label = r1
            java.lang.Object r13 = r13.updateSessionCacheDuration(r0, r12)
            if (r13 != r4) goto L_0x017d
            return r4
        L_0x017d:
            com.google.firebase.sessions.settings.RemoteSettings r13 = r12.this$0
            com.google.firebase.sessions.settings.SettingsCache r13 = r13.settingsCache
            long r0 = java.lang.System.currentTimeMillis()
            java.lang.Long r0 = kotlin.coroutines.jvm.internal.b.d(r0)
            r12.L$0 = r6
            r12.L$1 = r6
            r12.L$2 = r6
            r1 = 6
            r12.label = r1
            java.lang.Object r13 = r13.updateSessionCacheUpdatedTime(r0, r12)
            if (r13 != r4) goto L_0x019b
            return r4
        L_0x019b:
            kotlin.Unit r13 = kotlin.Unit.f39065a
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.sessions.settings.RemoteSettings$updateSettings$2$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
