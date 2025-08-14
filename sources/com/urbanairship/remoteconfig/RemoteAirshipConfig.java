package com.urbanairship.remoteconfig;

import com.urbanairship.json.JsonExtensionsKt;
import com.urbanairship.json.JsonSerializable;
import com.urbanairship.json.JsonValue;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import sk.y;

@Metadata(bv = {}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\b\b\u0018\u0000 #2\u00020\u0001:\u0001#B9\b\u0001\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u001f\u0010 B\u0011\b\u0016\u0012\u0006\u0010!\u001a\u00020\u0002¢\u0006\u0004\b\u001f\u0010\"J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\u000b\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\u0006\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0004HÆ\u0003J9\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0004HÆ\u0001J\t\u0010\u000e\u001a\u00020\u0004HÖ\u0001J\t\u0010\u0010\u001a\u00020\u000fHÖ\u0001J\u0013\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0016\u001a\u0004\b\u001a\u0010\u0018R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u001c\u0010\u0018R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0016\u001a\u0004\b\u001e\u0010\u0018¨\u0006$"}, d2 = {"Lcom/urbanairship/remoteconfig/RemoteAirshipConfig;", "Lcom/urbanairship/json/JsonSerializable;", "Lcom/urbanairship/json/JsonValue;", "toJsonValue", "", "component1", "component2", "component3", "component4", "remoteDataUrl", "deviceApiUrl", "walletUrl", "analyticsUrl", "copy", "toString", "", "hashCode", "", "other", "", "equals", "a", "Ljava/lang/String;", "getRemoteDataUrl", "()Ljava/lang/String;", "b", "getDeviceApiUrl", "c", "getWalletUrl", "d", "getAnalyticsUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "jsonValue", "(Lcom/urbanairship/json/JsonValue;)V", "Companion", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1})
public final class RemoteAirshipConfig implements JsonSerializable {
    @NotNull
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private final String f37817a;

    /* renamed from: b  reason: collision with root package name */
    private final String f37818b;

    /* renamed from: c  reason: collision with root package name */
    private final String f37819c;

    /* renamed from: d  reason: collision with root package name */
    private final String f37820d;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/urbanairship/remoteconfig/RemoteAirshipConfig$Companion;", "", "()V", "ANALYTICS_URL_KEY", "", "DEVICE_API_URL_KEY", "REMOTE_DATA_URL_KEY", "WALLET_URL_KEY", "fromJson", "Lcom/urbanairship/remoteconfig/RemoteAirshipConfig;", "jsonValue", "Lcom/urbanairship/json/JsonValue;", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final RemoteAirshipConfig fromJson(@NotNull JsonValue jsonValue) {
            return new RemoteAirshipConfig(jsonValue);
        }
    }

    public RemoteAirshipConfig() {
        this((String) null, (String) null, (String) null, (String) null, 15, (DefaultConstructorMarker) null);
    }

    public RemoteAirshipConfig(String str) {
        this(str, (String) null, (String) null, (String) null, 14, (DefaultConstructorMarker) null);
    }

    public RemoteAirshipConfig(String str, String str2) {
        this(str, str2, (String) null, (String) null, 12, (DefaultConstructorMarker) null);
    }

    public RemoteAirshipConfig(String str, String str2, String str3) {
        this(str, str2, str3, (String) null, 8, (DefaultConstructorMarker) null);
    }

    public RemoteAirshipConfig(String str, String str2, String str3, String str4) {
        this.f37817a = str;
        this.f37818b = str2;
        this.f37819c = str3;
        this.f37820d = str4;
    }

    public static /* synthetic */ RemoteAirshipConfig copy$default(RemoteAirshipConfig remoteAirshipConfig, String str, String str2, String str3, String str4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = remoteAirshipConfig.f37817a;
        }
        if ((i10 & 2) != 0) {
            str2 = remoteAirshipConfig.f37818b;
        }
        if ((i10 & 4) != 0) {
            str3 = remoteAirshipConfig.f37819c;
        }
        if ((i10 & 8) != 0) {
            str4 = remoteAirshipConfig.f37820d;
        }
        return remoteAirshipConfig.copy(str, str2, str3, str4);
    }

    @NotNull
    public static final RemoteAirshipConfig fromJson(@NotNull JsonValue jsonValue) {
        return Companion.fromJson(jsonValue);
    }

    public final String component1() {
        return this.f37817a;
    }

    public final String component2() {
        return this.f37818b;
    }

    public final String component3() {
        return this.f37819c;
    }

    public final String component4() {
        return this.f37820d;
    }

    @NotNull
    public final RemoteAirshipConfig copy(String str, String str2, String str3, String str4) {
        return new RemoteAirshipConfig(str, str2, str3, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RemoteAirshipConfig)) {
            return false;
        }
        RemoteAirshipConfig remoteAirshipConfig = (RemoteAirshipConfig) obj;
        return Intrinsics.a(this.f37817a, remoteAirshipConfig.f37817a) && Intrinsics.a(this.f37818b, remoteAirshipConfig.f37818b) && Intrinsics.a(this.f37819c, remoteAirshipConfig.f37819c) && Intrinsics.a(this.f37820d, remoteAirshipConfig.f37820d);
    }

    public final String getAnalyticsUrl() {
        return this.f37820d;
    }

    public final String getDeviceApiUrl() {
        return this.f37818b;
    }

    public final String getRemoteDataUrl() {
        return this.f37817a;
    }

    public final String getWalletUrl() {
        return this.f37819c;
    }

    public int hashCode() {
        String str = this.f37817a;
        int i10 = 0;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f37818b;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f37819c;
        int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f37820d;
        if (str4 != null) {
            i10 = str4.hashCode();
        }
        return hashCode3 + i10;
    }

    @NotNull
    public JsonValue toJsonValue() {
        return JsonExtensionsKt.jsonMapOf(y.a("remote_data_url", this.f37817a), y.a("device_api_url", this.f37818b), y.a("analytics_url", this.f37820d), y.a("wallet_url", this.f37819c)).toJsonValue();
    }

    @NotNull
    public String toString() {
        return "RemoteAirshipConfig(remoteDataUrl=" + this.f37817a + ", deviceApiUrl=" + this.f37818b + ", walletUrl=" + this.f37819c + ", analyticsUrl=" + this.f37820d + ')';
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ RemoteAirshipConfig(String str, String str2, String str3, String str4, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4);
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public RemoteAirshipConfig(@org.jetbrains.annotations.NotNull com.urbanairship.json.JsonValue r17) {
        /*
            r16 = this;
            java.lang.Class<java.lang.Integer> r0 = java.lang.Integer.class
            java.lang.Class<java.lang.String> r1 = java.lang.String.class
            com.urbanairship.json.JsonMap r2 = r17.optMap()
            java.lang.String r3 = "remote_data_url"
            com.urbanairship.json.JsonValue r2 = r2.get(r3)
            java.lang.String r5 = "' for field '"
            java.lang.String r6 = "Invalid type '"
            r7 = 0
            r9 = 0
            r12 = 0
            if (r2 != 0) goto L_0x001c
            r2 = 0
            goto L_0x00c3
        L_0x001c:
            kotlin.reflect.d r13 = kotlin.jvm.internal.n0.b(r1)
            kotlin.reflect.d r14 = kotlin.jvm.internal.n0.b(r1)
            boolean r14 = kotlin.jvm.internal.Intrinsics.a(r13, r14)
            if (r14 == 0) goto L_0x0030
            java.lang.String r2 = r2.optString()
            goto L_0x00c3
        L_0x0030:
            java.lang.Class r14 = java.lang.Boolean.TYPE
            kotlin.reflect.d r14 = kotlin.jvm.internal.n0.b(r14)
            boolean r14 = kotlin.jvm.internal.Intrinsics.a(r13, r14)
            if (r14 == 0) goto L_0x0048
            boolean r2 = r2.getBoolean(r12)
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            java.lang.String r2 = (java.lang.String) r2
            goto L_0x00c3
        L_0x0048:
            java.lang.Class r14 = java.lang.Long.TYPE
            kotlin.reflect.d r14 = kotlin.jvm.internal.n0.b(r14)
            boolean r14 = kotlin.jvm.internal.Intrinsics.a(r13, r14)
            if (r14 == 0) goto L_0x005f
            long r2 = r2.getLong(r9)
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
            java.lang.String r2 = (java.lang.String) r2
            goto L_0x00c3
        L_0x005f:
            java.lang.Class r14 = java.lang.Double.TYPE
            kotlin.reflect.d r14 = kotlin.jvm.internal.n0.b(r14)
            boolean r14 = kotlin.jvm.internal.Intrinsics.a(r13, r14)
            if (r14 == 0) goto L_0x0076
            double r2 = r2.getDouble(r7)
            java.lang.Double r2 = java.lang.Double.valueOf(r2)
            java.lang.String r2 = (java.lang.String) r2
            goto L_0x00c3
        L_0x0076:
            kotlin.reflect.d r14 = kotlin.jvm.internal.n0.b(r0)
            boolean r14 = kotlin.jvm.internal.Intrinsics.a(r13, r14)
            if (r14 == 0) goto L_0x008b
            int r2 = r2.getInt(r12)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.String r2 = (java.lang.String) r2
            goto L_0x00c3
        L_0x008b:
            java.lang.Class<com.urbanairship.json.JsonList> r14 = com.urbanairship.json.JsonList.class
            kotlin.reflect.d r14 = kotlin.jvm.internal.n0.b(r14)
            boolean r14 = kotlin.jvm.internal.Intrinsics.a(r13, r14)
            if (r14 == 0) goto L_0x009e
            com.urbanairship.json.JsonList r2 = r2.optList()
            java.lang.String r2 = (java.lang.String) r2
            goto L_0x00c3
        L_0x009e:
            java.lang.Class<com.urbanairship.json.JsonMap> r14 = com.urbanairship.json.JsonMap.class
            kotlin.reflect.d r14 = kotlin.jvm.internal.n0.b(r14)
            boolean r14 = kotlin.jvm.internal.Intrinsics.a(r13, r14)
            if (r14 == 0) goto L_0x00b1
            com.urbanairship.json.JsonMap r2 = r2.optMap()
            java.lang.String r2 = (java.lang.String) r2
            goto L_0x00c3
        L_0x00b1:
            java.lang.Class<com.urbanairship.json.JsonValue> r14 = com.urbanairship.json.JsonValue.class
            kotlin.reflect.d r14 = kotlin.jvm.internal.n0.b(r14)
            boolean r13 = kotlin.jvm.internal.Intrinsics.a(r13, r14)
            if (r13 == 0) goto L_0x035f
            com.urbanairship.json.JsonValue r2 = r2.toJsonValue()
            java.lang.String r2 = (java.lang.String) r2
        L_0x00c3:
            com.urbanairship.json.JsonMap r3 = r17.optMap()
            java.lang.String r13 = "device_api_url"
            com.urbanairship.json.JsonValue r3 = r3.get(r13)
            if (r3 != 0) goto L_0x00d2
            r3 = 0
            goto L_0x0179
        L_0x00d2:
            kotlin.reflect.d r14 = kotlin.jvm.internal.n0.b(r1)
            kotlin.reflect.d r15 = kotlin.jvm.internal.n0.b(r1)
            boolean r15 = kotlin.jvm.internal.Intrinsics.a(r14, r15)
            if (r15 == 0) goto L_0x00e6
            java.lang.String r3 = r3.optString()
            goto L_0x0179
        L_0x00e6:
            java.lang.Class r15 = java.lang.Boolean.TYPE
            kotlin.reflect.d r15 = kotlin.jvm.internal.n0.b(r15)
            boolean r15 = kotlin.jvm.internal.Intrinsics.a(r14, r15)
            if (r15 == 0) goto L_0x00fe
            boolean r3 = r3.getBoolean(r12)
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            java.lang.String r3 = (java.lang.String) r3
            goto L_0x0179
        L_0x00fe:
            java.lang.Class r15 = java.lang.Long.TYPE
            kotlin.reflect.d r15 = kotlin.jvm.internal.n0.b(r15)
            boolean r15 = kotlin.jvm.internal.Intrinsics.a(r14, r15)
            if (r15 == 0) goto L_0x0115
            long r13 = r3.getLong(r9)
            java.lang.Long r3 = java.lang.Long.valueOf(r13)
            java.lang.String r3 = (java.lang.String) r3
            goto L_0x0179
        L_0x0115:
            java.lang.Class r15 = java.lang.Double.TYPE
            kotlin.reflect.d r15 = kotlin.jvm.internal.n0.b(r15)
            boolean r15 = kotlin.jvm.internal.Intrinsics.a(r14, r15)
            if (r15 == 0) goto L_0x012c
            double r13 = r3.getDouble(r7)
            java.lang.Double r3 = java.lang.Double.valueOf(r13)
            java.lang.String r3 = (java.lang.String) r3
            goto L_0x0179
        L_0x012c:
            kotlin.reflect.d r15 = kotlin.jvm.internal.n0.b(r0)
            boolean r15 = kotlin.jvm.internal.Intrinsics.a(r14, r15)
            if (r15 == 0) goto L_0x0141
            int r3 = r3.getInt(r12)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.String r3 = (java.lang.String) r3
            goto L_0x0179
        L_0x0141:
            java.lang.Class<com.urbanairship.json.JsonList> r15 = com.urbanairship.json.JsonList.class
            kotlin.reflect.d r15 = kotlin.jvm.internal.n0.b(r15)
            boolean r15 = kotlin.jvm.internal.Intrinsics.a(r14, r15)
            if (r15 == 0) goto L_0x0154
            com.urbanairship.json.JsonList r3 = r3.optList()
            java.lang.String r3 = (java.lang.String) r3
            goto L_0x0179
        L_0x0154:
            java.lang.Class<com.urbanairship.json.JsonMap> r15 = com.urbanairship.json.JsonMap.class
            kotlin.reflect.d r15 = kotlin.jvm.internal.n0.b(r15)
            boolean r15 = kotlin.jvm.internal.Intrinsics.a(r14, r15)
            if (r15 == 0) goto L_0x0167
            com.urbanairship.json.JsonMap r3 = r3.optMap()
            java.lang.String r3 = (java.lang.String) r3
            goto L_0x0179
        L_0x0167:
            java.lang.Class<com.urbanairship.json.JsonValue> r15 = com.urbanairship.json.JsonValue.class
            kotlin.reflect.d r15 = kotlin.jvm.internal.n0.b(r15)
            boolean r14 = kotlin.jvm.internal.Intrinsics.a(r14, r15)
            if (r14 == 0) goto L_0x0339
            com.urbanairship.json.JsonValue r3 = r3.toJsonValue()
            java.lang.String r3 = (java.lang.String) r3
        L_0x0179:
            com.urbanairship.json.JsonMap r13 = r17.optMap()
            java.lang.String r14 = "wallet_url"
            com.urbanairship.json.JsonValue r13 = r13.get(r14)
            if (r13 != 0) goto L_0x0188
            r11 = 0
            goto L_0x022f
        L_0x0188:
            kotlin.reflect.d r15 = kotlin.jvm.internal.n0.b(r1)
            kotlin.reflect.d r11 = kotlin.jvm.internal.n0.b(r1)
            boolean r11 = kotlin.jvm.internal.Intrinsics.a(r15, r11)
            if (r11 == 0) goto L_0x019c
            java.lang.String r11 = r13.optString()
            goto L_0x022f
        L_0x019c:
            java.lang.Class r11 = java.lang.Boolean.TYPE
            kotlin.reflect.d r11 = kotlin.jvm.internal.n0.b(r11)
            boolean r11 = kotlin.jvm.internal.Intrinsics.a(r15, r11)
            if (r11 == 0) goto L_0x01b4
            boolean r11 = r13.getBoolean(r12)
            java.lang.Boolean r11 = java.lang.Boolean.valueOf(r11)
            java.lang.String r11 = (java.lang.String) r11
            goto L_0x022f
        L_0x01b4:
            java.lang.Class r11 = java.lang.Long.TYPE
            kotlin.reflect.d r11 = kotlin.jvm.internal.n0.b(r11)
            boolean r11 = kotlin.jvm.internal.Intrinsics.a(r15, r11)
            if (r11 == 0) goto L_0x01cb
            long r13 = r13.getLong(r9)
            java.lang.Long r11 = java.lang.Long.valueOf(r13)
            java.lang.String r11 = (java.lang.String) r11
            goto L_0x022f
        L_0x01cb:
            java.lang.Class r11 = java.lang.Double.TYPE
            kotlin.reflect.d r11 = kotlin.jvm.internal.n0.b(r11)
            boolean r11 = kotlin.jvm.internal.Intrinsics.a(r15, r11)
            if (r11 == 0) goto L_0x01e2
            double r13 = r13.getDouble(r7)
            java.lang.Double r11 = java.lang.Double.valueOf(r13)
            java.lang.String r11 = (java.lang.String) r11
            goto L_0x022f
        L_0x01e2:
            kotlin.reflect.d r11 = kotlin.jvm.internal.n0.b(r0)
            boolean r11 = kotlin.jvm.internal.Intrinsics.a(r15, r11)
            if (r11 == 0) goto L_0x01f7
            int r11 = r13.getInt(r12)
            java.lang.Integer r11 = java.lang.Integer.valueOf(r11)
            java.lang.String r11 = (java.lang.String) r11
            goto L_0x022f
        L_0x01f7:
            java.lang.Class<com.urbanairship.json.JsonList> r11 = com.urbanairship.json.JsonList.class
            kotlin.reflect.d r11 = kotlin.jvm.internal.n0.b(r11)
            boolean r11 = kotlin.jvm.internal.Intrinsics.a(r15, r11)
            if (r11 == 0) goto L_0x020a
            com.urbanairship.json.JsonList r11 = r13.optList()
            java.lang.String r11 = (java.lang.String) r11
            goto L_0x022f
        L_0x020a:
            java.lang.Class<com.urbanairship.json.JsonMap> r11 = com.urbanairship.json.JsonMap.class
            kotlin.reflect.d r11 = kotlin.jvm.internal.n0.b(r11)
            boolean r11 = kotlin.jvm.internal.Intrinsics.a(r15, r11)
            if (r11 == 0) goto L_0x021d
            com.urbanairship.json.JsonMap r11 = r13.optMap()
            java.lang.String r11 = (java.lang.String) r11
            goto L_0x022f
        L_0x021d:
            java.lang.Class<com.urbanairship.json.JsonValue> r11 = com.urbanairship.json.JsonValue.class
            kotlin.reflect.d r11 = kotlin.jvm.internal.n0.b(r11)
            boolean r11 = kotlin.jvm.internal.Intrinsics.a(r15, r11)
            if (r11 == 0) goto L_0x0313
            com.urbanairship.json.JsonValue r11 = r13.toJsonValue()
            java.lang.String r11 = (java.lang.String) r11
        L_0x022f:
            com.urbanairship.json.JsonMap r13 = r17.optMap()
            java.lang.String r14 = "analytics_url"
            com.urbanairship.json.JsonValue r13 = r13.get(r14)
            if (r13 != 0) goto L_0x0240
            r0 = 0
        L_0x023c:
            r4 = r16
            goto L_0x02e9
        L_0x0240:
            kotlin.reflect.d r15 = kotlin.jvm.internal.n0.b(r1)
            kotlin.reflect.d r4 = kotlin.jvm.internal.n0.b(r1)
            boolean r4 = kotlin.jvm.internal.Intrinsics.a(r15, r4)
            if (r4 == 0) goto L_0x0253
            java.lang.String r0 = r13.optString()
            goto L_0x023c
        L_0x0253:
            java.lang.Class r4 = java.lang.Boolean.TYPE
            kotlin.reflect.d r4 = kotlin.jvm.internal.n0.b(r4)
            boolean r4 = kotlin.jvm.internal.Intrinsics.a(r15, r4)
            if (r4 == 0) goto L_0x026a
            boolean r0 = r13.getBoolean(r12)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            java.lang.String r0 = (java.lang.String) r0
            goto L_0x023c
        L_0x026a:
            java.lang.Class r4 = java.lang.Long.TYPE
            kotlin.reflect.d r4 = kotlin.jvm.internal.n0.b(r4)
            boolean r4 = kotlin.jvm.internal.Intrinsics.a(r15, r4)
            if (r4 == 0) goto L_0x0281
            long r0 = r13.getLong(r9)
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            java.lang.String r0 = (java.lang.String) r0
            goto L_0x023c
        L_0x0281:
            java.lang.Class r4 = java.lang.Double.TYPE
            kotlin.reflect.d r4 = kotlin.jvm.internal.n0.b(r4)
            boolean r4 = kotlin.jvm.internal.Intrinsics.a(r15, r4)
            if (r4 == 0) goto L_0x0298
            double r0 = r13.getDouble(r7)
            java.lang.Double r0 = java.lang.Double.valueOf(r0)
            java.lang.String r0 = (java.lang.String) r0
            goto L_0x023c
        L_0x0298:
            kotlin.reflect.d r0 = kotlin.jvm.internal.n0.b(r0)
            boolean r0 = kotlin.jvm.internal.Intrinsics.a(r15, r0)
            if (r0 == 0) goto L_0x02ad
            int r0 = r13.getInt(r12)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.String r0 = (java.lang.String) r0
            goto L_0x023c
        L_0x02ad:
            java.lang.Class<com.urbanairship.json.JsonList> r0 = com.urbanairship.json.JsonList.class
            kotlin.reflect.d r0 = kotlin.jvm.internal.n0.b(r0)
            boolean r0 = kotlin.jvm.internal.Intrinsics.a(r15, r0)
            if (r0 == 0) goto L_0x02c1
            com.urbanairship.json.JsonList r0 = r13.optList()
            java.lang.String r0 = (java.lang.String) r0
            goto L_0x023c
        L_0x02c1:
            java.lang.Class<com.urbanairship.json.JsonMap> r0 = com.urbanairship.json.JsonMap.class
            kotlin.reflect.d r0 = kotlin.jvm.internal.n0.b(r0)
            boolean r0 = kotlin.jvm.internal.Intrinsics.a(r15, r0)
            if (r0 == 0) goto L_0x02d5
            com.urbanairship.json.JsonMap r0 = r13.optMap()
            java.lang.String r0 = (java.lang.String) r0
            goto L_0x023c
        L_0x02d5:
            java.lang.Class<com.urbanairship.json.JsonValue> r0 = com.urbanairship.json.JsonValue.class
            kotlin.reflect.d r0 = kotlin.jvm.internal.n0.b(r0)
            boolean r0 = kotlin.jvm.internal.Intrinsics.a(r15, r0)
            if (r0 == 0) goto L_0x02ed
            com.urbanairship.json.JsonValue r0 = r13.toJsonValue()
            java.lang.String r0 = (java.lang.String) r0
            goto L_0x023c
        L_0x02e9:
            r4.<init>(r2, r3, r11, r0)
            return
        L_0x02ed:
            r4 = r16
            com.urbanairship.json.JsonException r0 = new com.urbanairship.json.JsonException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r6)
            java.lang.String r1 = r1.getSimpleName()
            r2.append(r1)
            r2.append(r5)
            r2.append(r14)
            r1 = 39
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            r0.<init>(r1)
            throw r0
        L_0x0313:
            r4 = r16
            com.urbanairship.json.JsonException r0 = new com.urbanairship.json.JsonException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r6)
            java.lang.String r1 = r1.getSimpleName()
            r2.append(r1)
            r2.append(r5)
            r2.append(r14)
            r1 = 39
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            r0.<init>(r1)
            throw r0
        L_0x0339:
            r4 = r16
            com.urbanairship.json.JsonException r0 = new com.urbanairship.json.JsonException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r6)
            java.lang.String r1 = r1.getSimpleName()
            r2.append(r1)
            r2.append(r5)
            r2.append(r13)
            r1 = 39
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            r0.<init>(r1)
            throw r0
        L_0x035f:
            r4 = r16
            com.urbanairship.json.JsonException r0 = new com.urbanairship.json.JsonException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r6)
            java.lang.String r1 = r1.getSimpleName()
            r2.append(r1)
            r2.append(r5)
            r2.append(r3)
            r1 = 39
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.urbanairship.remoteconfig.RemoteAirshipConfig.<init>(com.urbanairship.json.JsonValue):void");
    }
}
