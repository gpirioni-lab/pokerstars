package com.plaid.internal.core.crashreporting.internal.models;

import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dBQ\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u0016\b\u0002\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010\f¢\u0006\u0002\u0010\u000eJ\u0006\u0010\u001b\u001a\u00020\u001cR\u000e\u0010\u0002\u001a\u00020\u0003X\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007X\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R(\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010\fX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006\u001e"}, d2 = {"Lcom/plaid/internal/core/crashreporting/internal/models/CrashContext;", "", "breadcrumbLimit", "", "lastEventId", "Ljava/util/UUID;", "breadcrumbs", "", "Lcom/plaid/internal/core/crashreporting/internal/models/Breadcrumb;", "user", "Lcom/plaid/internal/core/crashreporting/internal/models/User;", "tags", "", "", "(ILjava/util/UUID;Ljava/util/List;Lcom/plaid/internal/core/crashreporting/internal/models/User;Ljava/util/Map;)V", "getLastEventId", "()Ljava/util/UUID;", "setLastEventId", "(Ljava/util/UUID;)V", "getTags$crash_reporting_release", "()Ljava/util/Map;", "setTags$crash_reporting_release", "(Ljava/util/Map;)V", "getUser", "()Lcom/plaid/internal/core/crashreporting/internal/models/User;", "setUser", "(Lcom/plaid/internal/core/crashreporting/internal/models/User;)V", "clear", "", "Companion", "crash-reporting_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class CrashContext {
    @NotNull
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);
    public static final int DEFAULT_BREADCRUMB_LIMIT = 50;
    private final int breadcrumbLimit;
    private volatile List<Breadcrumb> breadcrumbs;
    private volatile UUID lastEventId;
    private volatile Map<String, String> tags;
    private volatile User user;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/plaid/internal/core/crashreporting/internal/models/CrashContext$Companion;", "", "()V", "DEFAULT_BREADCRUMB_LIMIT", "", "crash-reporting_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public CrashContext() {
        this(0, (UUID) null, (List) null, (User) null, (Map) null, 31, (DefaultConstructorMarker) null);
    }

    public CrashContext(int i10, UUID uuid, List<Breadcrumb> list, User user2, Map<String, String> map) {
        this.breadcrumbLimit = i10;
        this.lastEventId = uuid;
        this.breadcrumbs = list;
        this.user = user2;
        this.tags = map;
    }

    public final synchronized void clear() {
        this.lastEventId = null;
        List<Breadcrumb> list = this.breadcrumbs;
        if (list != null) {
            list.clear();
        }
        this.user = null;
        Map<String, String> map = this.tags;
        if (map != null) {
            map.clear();
        }
    }

    public final UUID getLastEventId() {
        return this.lastEventId;
    }

    public final Map<String, String> getTags$crash_reporting_release() {
        return this.tags;
    }

    public final User getUser() {
        return this.user;
    }

    public final void setLastEventId(UUID uuid) {
        this.lastEventId = uuid;
    }

    public final void setTags$crash_reporting_release(Map<String, String> map) {
        this.tags = map;
    }

    public final void setUser(User user2) {
        this.user = user2;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ CrashContext(int r4, java.util.UUID r5, java.util.List r6, com.plaid.internal.core.crashreporting.internal.models.User r7, java.util.Map r8, int r9, kotlin.jvm.internal.DefaultConstructorMarker r10) {
        /*
            r3 = this;
            r10 = r9 & 1
            if (r10 == 0) goto L_0x0006
            r4 = 50
        L_0x0006:
            r10 = r9 & 2
            r0 = 0
            if (r10 == 0) goto L_0x000d
            r10 = r0
            goto L_0x000e
        L_0x000d:
            r10 = r5
        L_0x000e:
            r5 = r9 & 4
            if (r5 == 0) goto L_0x0014
            r1 = r0
            goto L_0x0015
        L_0x0014:
            r1 = r6
        L_0x0015:
            r5 = r9 & 8
            if (r5 == 0) goto L_0x001b
            r2 = r0
            goto L_0x001c
        L_0x001b:
            r2 = r7
        L_0x001c:
            r5 = r9 & 16
            if (r5 == 0) goto L_0x0021
            goto L_0x0022
        L_0x0021:
            r0 = r8
        L_0x0022:
            r5 = r3
            r6 = r4
            r7 = r10
            r8 = r1
            r9 = r2
            r10 = r0
            r5.<init>(r6, r7, r8, r9, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.plaid.internal.core.crashreporting.internal.models.CrashContext.<init>(int, java.util.UUID, java.util.List, com.plaid.internal.core.crashreporting.internal.models.User, java.util.Map, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
