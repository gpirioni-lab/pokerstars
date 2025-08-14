package com.plaid.internal.core.crashreporting.internal.models;

import com.google.firebase.messaging.Constants;
import com.google.gson.annotations.SerializedName;
import com.plaid.internal.b0;
import com.plaid.internal.da;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import java.util.Date;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\b\u0018\u00002\u00020\u0001:\u0002&'BO\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\f¢\u0006\u0002\u0010\rJ\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001c\u001a\u00020\tHÆ\u0003J\t\u0010\u001d\u001a\u00020\tHÆ\u0003J\u0015\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\fHÆ\u0003JS\u0010\u001f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\fHÆ\u0001J\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020$HÖ\u0001J\t\u0010%\u001a\u00020\tHÖ\u0001R\u0016\u0010\n\u001a\u00020\t8\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\"\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\f8\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0016\u0010\b\u001a\u00020\t8\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006("}, d2 = {"Lcom/plaid/internal/core/crashreporting/internal/models/Breadcrumb;", "", "type", "Lcom/plaid/internal/core/crashreporting/internal/models/Breadcrumb$Type;", "timestamp", "Ljava/util/Date;", "level", "Lcom/plaid/internal/core/crashreporting/internal/models/CrashLogLevel;", "message", "", "category", "data", "", "(Lcom/plaid/internal/core/crashreporting/internal/models/Breadcrumb$Type;Ljava/util/Date;Lcom/plaid/internal/core/crashreporting/internal/models/CrashLogLevel;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "getCategory", "()Ljava/lang/String;", "getData", "()Ljava/util/Map;", "getLevel", "()Lcom/plaid/internal/core/crashreporting/internal/models/CrashLogLevel;", "getMessage", "getTimestamp", "()Ljava/util/Date;", "getType", "()Lcom/plaid/internal/core/crashreporting/internal/models/Breadcrumb$Type;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "Level", "Type", "crash-reporting_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class Breadcrumb {
    @SerializedName("category")
    @NotNull
    private final String category;
    @SerializedName("data")
    @NotNull
    private final Map<String, String> data;
    @SerializedName("level")
    @NotNull
    private final CrashLogLevel level;
    @SerializedName("message")
    @NotNull
    private final String message;
    @SerializedName("timestamp")
    @NotNull
    private final Date timestamp;
    @SerializedName("type")
    private final Type type;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/plaid/internal/core/crashreporting/internal/models/Breadcrumb$Level;", "", "value", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "DEBUG", "INFO", "WARNING", "ERROR", "CRITICAL", "crash-reporting_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public enum Level {
        DEBUG("debug"),
        INFO("info"),
        WARNING("warning"),
        ERROR(Constants.IPC_BUNDLE_KEY_SEND_ERROR),
        CRITICAL("critical");
        
        @SerializedName("value")
        @NotNull
        private final String value;

        private Level(String str) {
            this.value = str;
        }

        @NotNull
        public final String getValue() {
            return this.value;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/plaid/internal/core/crashreporting/internal/models/Breadcrumb$Type;", "", "value", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "DEFAULT", "HTTP", "NAVIGATION", "USER", "USER_ACTION", "crash-reporting_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public enum Type {
        DEFAULT(StyleConstants.SystemFontNames.DEFAULT),
        HTTP("http"),
        NAVIGATION("navigation"),
        USER("user"),
        USER_ACTION("user_action");
        
        @SerializedName("value")
        @NotNull
        private final String value;

        private Type(String str) {
            this.value = str;
        }

        @NotNull
        public final String getValue() {
            return this.value;
        }
    }

    public Breadcrumb() {
        this((Type) null, (Date) null, (CrashLogLevel) null, (String) null, (String) null, (Map) null, 63, (DefaultConstructorMarker) null);
    }

    public Breadcrumb(Type type2, @NotNull Date date, @NotNull CrashLogLevel crashLogLevel, @NotNull String str, @NotNull String str2, @NotNull Map<String, String> map) {
        this.type = type2;
        this.timestamp = date;
        this.level = crashLogLevel;
        this.message = str;
        this.category = str2;
        this.data = map;
    }

    public static /* synthetic */ Breadcrumb copy$default(Breadcrumb breadcrumb, Type type2, Date date, CrashLogLevel crashLogLevel, String str, String str2, Map<String, String> map, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            type2 = breadcrumb.type;
        }
        if ((i10 & 2) != 0) {
            date = breadcrumb.timestamp;
        }
        Date date2 = date;
        if ((i10 & 4) != 0) {
            crashLogLevel = breadcrumb.level;
        }
        CrashLogLevel crashLogLevel2 = crashLogLevel;
        if ((i10 & 8) != 0) {
            str = breadcrumb.message;
        }
        String str3 = str;
        if ((i10 & 16) != 0) {
            str2 = breadcrumb.category;
        }
        String str4 = str2;
        if ((i10 & 32) != 0) {
            map = breadcrumb.data;
        }
        return breadcrumb.copy(type2, date2, crashLogLevel2, str3, str4, map);
    }

    public final Type component1() {
        return this.type;
    }

    @NotNull
    public final Date component2() {
        return this.timestamp;
    }

    @NotNull
    public final CrashLogLevel component3() {
        return this.level;
    }

    @NotNull
    public final String component4() {
        return this.message;
    }

    @NotNull
    public final String component5() {
        return this.category;
    }

    @NotNull
    public final Map<String, String> component6() {
        return this.data;
    }

    @NotNull
    public final Breadcrumb copy(Type type2, @NotNull Date date, @NotNull CrashLogLevel crashLogLevel, @NotNull String str, @NotNull String str2, @NotNull Map<String, String> map) {
        return new Breadcrumb(type2, date, crashLogLevel, str, str2, map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Breadcrumb)) {
            return false;
        }
        Breadcrumb breadcrumb = (Breadcrumb) obj;
        return this.type == breadcrumb.type && Intrinsics.a(this.timestamp, breadcrumb.timestamp) && this.level == breadcrumb.level && Intrinsics.a(this.message, breadcrumb.message) && Intrinsics.a(this.category, breadcrumb.category) && Intrinsics.a(this.data, breadcrumb.data);
    }

    @NotNull
    public final String getCategory() {
        return this.category;
    }

    @NotNull
    public final Map<String, String> getData() {
        return this.data;
    }

    @NotNull
    public final CrashLogLevel getLevel() {
        return this.level;
    }

    @NotNull
    public final String getMessage() {
        return this.message;
    }

    @NotNull
    public final Date getTimestamp() {
        return this.timestamp;
    }

    public final Type getType() {
        return this.type;
    }

    public int hashCode() {
        Type type2 = this.type;
        int hashCode = type2 == null ? 0 : type2.hashCode();
        int hashCode2 = this.timestamp.hashCode();
        return this.data.hashCode() + b0.a(this.category, b0.a(this.message, (this.level.hashCode() + ((hashCode2 + (hashCode * 31)) * 31)) * 31, 31), 31);
    }

    @NotNull
    public String toString() {
        StringBuilder a10 = da.a("Breadcrumb(type=");
        a10.append(this.type);
        a10.append(", timestamp=");
        a10.append(this.timestamp);
        a10.append(", level=");
        a10.append(this.level);
        a10.append(", message=");
        a10.append(this.message);
        a10.append(", category=");
        a10.append(this.category);
        a10.append(", data=");
        a10.append(this.data);
        a10.append(')');
        return a10.toString();
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ Breadcrumb(com.plaid.internal.core.crashreporting.internal.models.Breadcrumb.Type r5, java.util.Date r6, com.plaid.internal.core.crashreporting.internal.models.CrashLogLevel r7, java.lang.String r8, java.lang.String r9, java.util.Map r10, int r11, kotlin.jvm.internal.DefaultConstructorMarker r12) {
        /*
            r4 = this;
            r12 = r11 & 1
            if (r12 == 0) goto L_0x0005
            r5 = 0
        L_0x0005:
            r12 = r11 & 2
            if (r12 == 0) goto L_0x000e
            java.util.Date r6 = new java.util.Date
            r6.<init>()
        L_0x000e:
            r12 = r6
            r6 = r11 & 4
            if (r6 == 0) goto L_0x0015
            com.plaid.internal.core.crashreporting.internal.models.CrashLogLevel r7 = com.plaid.internal.core.crashreporting.internal.models.CrashLogLevel.INFO
        L_0x0015:
            r0 = r7
            r6 = r11 & 8
            java.lang.String r7 = ""
            if (r6 == 0) goto L_0x001e
            r1 = r7
            goto L_0x001f
        L_0x001e:
            r1 = r8
        L_0x001f:
            r6 = r11 & 16
            if (r6 == 0) goto L_0x0025
            r2 = r7
            goto L_0x0026
        L_0x0025:
            r2 = r9
        L_0x0026:
            r6 = r11 & 32
            if (r6 == 0) goto L_0x002e
            java.util.Map r10 = kotlin.collections.n0.i()
        L_0x002e:
            r3 = r10
            r6 = r4
            r7 = r5
            r8 = r12
            r9 = r0
            r10 = r1
            r11 = r2
            r12 = r3
            r6.<init>(r7, r8, r9, r10, r11, r12)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.plaid.internal.core.crashreporting.internal.models.Breadcrumb.<init>(com.plaid.internal.core.crashreporting.internal.models.Breadcrumb$Type, java.util.Date, com.plaid.internal.core.crashreporting.internal.models.CrashLogLevel, java.lang.String, java.lang.String, java.util.Map, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
