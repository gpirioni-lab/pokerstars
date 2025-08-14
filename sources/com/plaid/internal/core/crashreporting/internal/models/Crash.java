package com.plaid.internal.core.crashreporting.internal.models;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001b\b\u0000\u0018\u00002\u00020\u0001B\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\r\u0012\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f\u0012\u0014\b\u0002\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00120\r\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0018\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001b\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001d¢\u0006\u0002\u0010\u001eR\u001c\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8\u0000X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00038\u0000X\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\"\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00120\r8\u0000X\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0018\u0010\n\u001a\u0004\u0018\u00010\u00038\u0000X\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\"R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u001d8\u0000X\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00038\u0000X\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\"R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00038\u0000X\u0004¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\"R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u001b8\u0000X\u0004¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u001e\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00188\u0000X\u0004¢\u0006\b\n\u0000\u001a\u0004\b,\u0010 R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\"R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0000X\u0004¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00038\u0000X\u0004¢\u0006\b\n\u0000\u001a\u0004\b0\u0010\"R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0000X\u0004¢\u0006\b\n\u0000\u001a\u0004\b1\u0010\"R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0000X\u0004¢\u0006\b\n\u0000\u001a\u0004\b2\u0010\"R\u0016\u0010\t\u001a\u00020\u00038\u0000X\u0004¢\u0006\b\n\u0000\u001a\u0004\b3\u0010\"R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00038\u0000X\u0004¢\u0006\b\n\u0000\u001a\u0004\b4\u0010\"R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00038\u0000X\u0004¢\u0006\b\n\u0000\u001a\u0004\b5\u0010\"R\"\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\r8\u0000X\u0004¢\u0006\b\n\u0000\u001a\u0004\b6\u0010$R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0000X\u0004¢\u0006\b\n\u0000\u001a\u0004\b7\u0010\"¨\u00068"}, d2 = {"Lcom/plaid/internal/core/crashreporting/internal/models/Crash;", "", "id", "", "message", "timestamp", "level", "Lcom/plaid/internal/core/crashreporting/internal/models/CrashLogLevel;", "logger", "platform", "culprit", "method", "tags", "", "breadcrumbs", "", "Lcom/plaid/internal/core/crashreporting/internal/models/Breadcrumb;", "contexts", "Lcom/plaid/internal/core/crashreporting/internal/models/CrashContext;", "release", "dist", "environment", "serverName", "fingerprint", "", "checksum", "exceptionInterface", "Lcom/plaid/internal/core/crashreporting/internal/models/ExceptionInterface;", "debugMetaInterface", "Lcom/plaid/internal/core/crashreporting/internal/models/DebugMetaInterface;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/plaid/internal/core/crashreporting/internal/models/CrashLogLevel;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Lcom/plaid/internal/core/crashreporting/internal/models/ExceptionInterface;Lcom/plaid/internal/core/crashreporting/internal/models/DebugMetaInterface;)V", "getBreadcrumbs$crash_reporting_release", "()Ljava/util/List;", "getChecksum$crash_reporting_release", "()Ljava/lang/String;", "getContexts$crash_reporting_release", "()Ljava/util/Map;", "getCulprit$crash_reporting_release", "getDebugMetaInterface$crash_reporting_release", "()Lcom/plaid/internal/core/crashreporting/internal/models/DebugMetaInterface;", "getDist$crash_reporting_release", "getEnvironment$crash_reporting_release", "getExceptionInterface$crash_reporting_release", "()Lcom/plaid/internal/core/crashreporting/internal/models/ExceptionInterface;", "getFingerprint$crash_reporting_release", "getId", "getLevel$crash_reporting_release", "()Lcom/plaid/internal/core/crashreporting/internal/models/CrashLogLevel;", "getLogger$crash_reporting_release", "getMessage$crash_reporting_release", "getMethod$crash_reporting_release", "getPlatform$crash_reporting_release", "getRelease$crash_reporting_release", "getServerName$crash_reporting_release", "getTags$crash_reporting_release", "getTimestamp$crash_reporting_release", "crash-reporting_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class Crash {
    @SerializedName("breadcrumbs")
    @NotNull
    private final List<Breadcrumb> breadcrumbs;
    @SerializedName("checksum")
    private final String checksum;
    @SerializedName("contexts")
    @NotNull
    private final Map<String, CrashContext> contexts;
    @SerializedName("culprit")
    private final String culprit;
    @SerializedName("debug_meta")
    private final DebugMetaInterface debugMetaInterface;
    @SerializedName("dist")
    private final String dist;
    @SerializedName("environment")
    private final String environment;
    @SerializedName("sentry.interfaces.Exception")
    private final ExceptionInterface exceptionInterface;
    @SerializedName("fingerprint")
    private final List<String> fingerprint;
    @SerializedName("event_id")
    @NotNull

    /* renamed from: id  reason: collision with root package name */
    private final String f21644id;
    @SerializedName("level")
    private final CrashLogLevel level;
    @SerializedName("logger")
    private final String logger;
    @SerializedName("message")
    private final String message;
    @SerializedName("method")
    private final String method;
    @SerializedName("platform")
    @NotNull
    private final String platform;
    @SerializedName("release")
    private final String release;
    @SerializedName("serverName")
    private final String serverName;
    @SerializedName("tags")
    @NotNull
    private final Map<String, String> tags;
    @SerializedName("timestamp")
    private final String timestamp;

    public Crash(@NotNull String str, String str2, String str3, CrashLogLevel crashLogLevel, String str4, @NotNull String str5, String str6, String str7, @NotNull Map<String, String> map, @NotNull List<Breadcrumb> list, @NotNull Map<String, CrashContext> map2, String str8, String str9, String str10, String str11, List<String> list2, String str12, ExceptionInterface exceptionInterface2, DebugMetaInterface debugMetaInterface2) {
        this.f21644id = str;
        this.message = str2;
        this.timestamp = str3;
        this.level = crashLogLevel;
        this.logger = str4;
        this.platform = str5;
        this.culprit = str6;
        this.method = str7;
        this.tags = map;
        this.breadcrumbs = list;
        this.contexts = map2;
        this.release = str8;
        this.dist = str9;
        this.environment = str10;
        this.serverName = str11;
        this.fingerprint = list2;
        this.checksum = str12;
        this.exceptionInterface = exceptionInterface2;
        this.debugMetaInterface = debugMetaInterface2;
    }

    @NotNull
    public final List<Breadcrumb> getBreadcrumbs$crash_reporting_release() {
        return this.breadcrumbs;
    }

    public final String getChecksum$crash_reporting_release() {
        return this.checksum;
    }

    @NotNull
    public final Map<String, CrashContext> getContexts$crash_reporting_release() {
        return this.contexts;
    }

    public final String getCulprit$crash_reporting_release() {
        return this.culprit;
    }

    public final DebugMetaInterface getDebugMetaInterface$crash_reporting_release() {
        return this.debugMetaInterface;
    }

    public final String getDist$crash_reporting_release() {
        return this.dist;
    }

    public final String getEnvironment$crash_reporting_release() {
        return this.environment;
    }

    public final ExceptionInterface getExceptionInterface$crash_reporting_release() {
        return this.exceptionInterface;
    }

    public final List<String> getFingerprint$crash_reporting_release() {
        return this.fingerprint;
    }

    @NotNull
    public final String getId() {
        return this.f21644id;
    }

    public final CrashLogLevel getLevel$crash_reporting_release() {
        return this.level;
    }

    public final String getLogger$crash_reporting_release() {
        return this.logger;
    }

    public final String getMessage$crash_reporting_release() {
        return this.message;
    }

    public final String getMethod$crash_reporting_release() {
        return this.method;
    }

    @NotNull
    public final String getPlatform$crash_reporting_release() {
        return this.platform;
    }

    public final String getRelease$crash_reporting_release() {
        return this.release;
    }

    public final String getServerName$crash_reporting_release() {
        return this.serverName;
    }

    @NotNull
    public final Map<String, String> getTags$crash_reporting_release() {
        return this.tags;
    }

    public final String getTimestamp$crash_reporting_release() {
        return this.timestamp;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ Crash(java.lang.String r21, java.lang.String r22, java.lang.String r23, com.plaid.internal.core.crashreporting.internal.models.CrashLogLevel r24, java.lang.String r25, java.lang.String r26, java.lang.String r27, java.lang.String r28, java.util.Map r29, java.util.List r30, java.util.Map r31, java.lang.String r32, java.lang.String r33, java.lang.String r34, java.lang.String r35, java.util.List r36, java.lang.String r37, com.plaid.internal.core.crashreporting.internal.models.ExceptionInterface r38, com.plaid.internal.core.crashreporting.internal.models.DebugMetaInterface r39, int r40, kotlin.jvm.internal.DefaultConstructorMarker r41) {
        /*
            r20 = this;
            r0 = r40
            r1 = r0 & 2
            r2 = 0
            if (r1 == 0) goto L_0x0009
            r1 = r2
            goto L_0x000b
        L_0x0009:
            r1 = r22
        L_0x000b:
            r3 = r0 & 4
            if (r3 == 0) goto L_0x0011
            r3 = r2
            goto L_0x0013
        L_0x0011:
            r3 = r23
        L_0x0013:
            r4 = r0 & 8
            if (r4 == 0) goto L_0x0019
            r4 = r2
            goto L_0x001b
        L_0x0019:
            r4 = r24
        L_0x001b:
            r5 = r0 & 16
            if (r5 == 0) goto L_0x0021
            r5 = r2
            goto L_0x0023
        L_0x0021:
            r5 = r25
        L_0x0023:
            r6 = r0 & 32
            if (r6 == 0) goto L_0x002a
            java.lang.String r6 = "java"
            goto L_0x002c
        L_0x002a:
            r6 = r26
        L_0x002c:
            r7 = r0 & 64
            if (r7 == 0) goto L_0x0032
            r7 = r2
            goto L_0x0034
        L_0x0032:
            r7 = r27
        L_0x0034:
            r8 = r0 & 128(0x80, float:1.794E-43)
            if (r8 == 0) goto L_0x003a
            r8 = r2
            goto L_0x003c
        L_0x003a:
            r8 = r28
        L_0x003c:
            r9 = r0 & 256(0x100, float:3.59E-43)
            if (r9 == 0) goto L_0x0046
            java.util.HashMap r9 = new java.util.HashMap
            r9.<init>()
            goto L_0x0048
        L_0x0046:
            r9 = r29
        L_0x0048:
            r10 = r0 & 512(0x200, float:7.175E-43)
            if (r10 == 0) goto L_0x0052
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
            goto L_0x0054
        L_0x0052:
            r10 = r30
        L_0x0054:
            r11 = r0 & 1024(0x400, float:1.435E-42)
            if (r11 == 0) goto L_0x005e
            java.util.HashMap r11 = new java.util.HashMap
            r11.<init>()
            goto L_0x0060
        L_0x005e:
            r11 = r31
        L_0x0060:
            r12 = r0 & 2048(0x800, float:2.87E-42)
            if (r12 == 0) goto L_0x0066
            r12 = r2
            goto L_0x0068
        L_0x0066:
            r12 = r32
        L_0x0068:
            r13 = r0 & 4096(0x1000, float:5.74E-42)
            if (r13 == 0) goto L_0x006e
            r13 = r2
            goto L_0x0070
        L_0x006e:
            r13 = r33
        L_0x0070:
            r14 = r0 & 8192(0x2000, float:1.14794E-41)
            if (r14 == 0) goto L_0x0076
            r14 = r2
            goto L_0x0078
        L_0x0076:
            r14 = r34
        L_0x0078:
            r15 = r0 & 16384(0x4000, float:2.2959E-41)
            if (r15 == 0) goto L_0x007e
            r15 = r2
            goto L_0x0080
        L_0x007e:
            r15 = r35
        L_0x0080:
            r16 = 32768(0x8000, float:4.5918E-41)
            r16 = r0 & r16
            if (r16 == 0) goto L_0x008a
            r16 = r2
            goto L_0x008c
        L_0x008a:
            r16 = r36
        L_0x008c:
            r17 = 65536(0x10000, float:9.18355E-41)
            r17 = r0 & r17
            if (r17 == 0) goto L_0x0095
            r17 = r2
            goto L_0x0097
        L_0x0095:
            r17 = r37
        L_0x0097:
            r18 = 131072(0x20000, float:1.83671E-40)
            r18 = r0 & r18
            if (r18 == 0) goto L_0x00a0
            r18 = r2
            goto L_0x00a2
        L_0x00a0:
            r18 = r38
        L_0x00a2:
            r19 = 262144(0x40000, float:3.67342E-40)
            r0 = r0 & r19
            if (r0 == 0) goto L_0x00a9
            goto L_0x00ab
        L_0x00a9:
            r2 = r39
        L_0x00ab:
            r22 = r20
            r23 = r21
            r24 = r1
            r25 = r3
            r26 = r4
            r27 = r5
            r28 = r6
            r29 = r7
            r30 = r8
            r31 = r9
            r32 = r10
            r33 = r11
            r34 = r12
            r35 = r13
            r36 = r14
            r37 = r15
            r38 = r16
            r39 = r17
            r40 = r18
            r41 = r2
            r22.<init>(r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.plaid.internal.core.crashreporting.internal.models.Crash.<init>(java.lang.String, java.lang.String, java.lang.String, com.plaid.internal.core.crashreporting.internal.models.CrashLogLevel, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.util.Map, java.util.List, java.util.Map, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.util.List, java.lang.String, com.plaid.internal.core.crashreporting.internal.models.ExceptionInterface, com.plaid.internal.core.crashreporting.internal.models.DebugMetaInterface, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
