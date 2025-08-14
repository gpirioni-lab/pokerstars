package com.urbanairship.remotedata;

import com.google.android.gms.common.internal.ImagesContract;
import com.urbanairship.json.JsonExtensionsKt;
import com.urbanairship.json.JsonSerializable;
import com.urbanairship.json.JsonValue;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import sk.y;

@Metadata(bv = {}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\b\b\u0018\u00002\u00020\u0001B/\b\u0007\u0012\u0006\u0010\n\u001a\u00020\u0004\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\f\u001a\u00020\u0007\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\"\u0010#B\u0011\b\u0016\u0012\u0006\u0010$\u001a\u00020\u0002¢\u0006\u0004\b\"\u0010%J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\t\u0010\u0005\u001a\u00020\u0004HÆ\u0003J\u000b\u0010\u0006\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\t\u0010\b\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\t\u001a\u0004\u0018\u00010\u0004HÆ\u0003J5\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\n\u001a\u00020\u00042\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\f\u001a\u00020\u00072\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0004HÆ\u0001J\t\u0010\u000f\u001a\u00020\u0004HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0010HÖ\u0001J\u0013\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003R\u0017\u0010\n\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0017\u001a\u0004\b\u001b\u0010\u0019R\u0017\u0010\f\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\r\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b \u0010\u0017\u001a\u0004\b!\u0010\u0019¨\u0006&"}, d2 = {"Lcom/urbanairship/remotedata/RemoteDataInfo;", "Lcom/urbanairship/json/JsonSerializable;", "Lcom/urbanairship/json/JsonValue;", "toJsonValue", "", "component1", "component2", "Lcom/urbanairship/remotedata/RemoteDataSource;", "component3", "component4", "url", "lastModified", "source", "contactId", "copy", "toString", "", "hashCode", "", "other", "", "equals", "a", "Ljava/lang/String;", "getUrl", "()Ljava/lang/String;", "b", "getLastModified", "c", "Lcom/urbanairship/remotedata/RemoteDataSource;", "getSource", "()Lcom/urbanairship/remotedata/RemoteDataSource;", "d", "getContactId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/urbanairship/remotedata/RemoteDataSource;Ljava/lang/String;)V", "json", "(Lcom/urbanairship/json/JsonValue;)V", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1})
public final class RemoteDataInfo implements JsonSerializable {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String f37936a;

    /* renamed from: b  reason: collision with root package name */
    private final String f37937b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final RemoteDataSource f37938c;

    /* renamed from: d  reason: collision with root package name */
    private final String f37939d;

    public RemoteDataInfo(@NotNull String str, String str2, @NotNull RemoteDataSource remoteDataSource) {
        this(str, str2, remoteDataSource, (String) null, 8, (DefaultConstructorMarker) null);
    }

    public RemoteDataInfo(@NotNull String str, String str2, @NotNull RemoteDataSource remoteDataSource, String str3) {
        this.f37936a = str;
        this.f37937b = str2;
        this.f37938c = remoteDataSource;
        this.f37939d = str3;
    }

    public static /* synthetic */ RemoteDataInfo copy$default(RemoteDataInfo remoteDataInfo, String str, String str2, RemoteDataSource remoteDataSource, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = remoteDataInfo.f37936a;
        }
        if ((i10 & 2) != 0) {
            str2 = remoteDataInfo.f37937b;
        }
        if ((i10 & 4) != 0) {
            remoteDataSource = remoteDataInfo.f37938c;
        }
        if ((i10 & 8) != 0) {
            str3 = remoteDataInfo.f37939d;
        }
        return remoteDataInfo.copy(str, str2, remoteDataSource, str3);
    }

    @NotNull
    public final String component1() {
        return this.f37936a;
    }

    public final String component2() {
        return this.f37937b;
    }

    @NotNull
    public final RemoteDataSource component3() {
        return this.f37938c;
    }

    public final String component4() {
        return this.f37939d;
    }

    @NotNull
    public final RemoteDataInfo copy(@NotNull String str, String str2, @NotNull RemoteDataSource remoteDataSource, String str3) {
        return new RemoteDataInfo(str, str2, remoteDataSource, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RemoteDataInfo)) {
            return false;
        }
        RemoteDataInfo remoteDataInfo = (RemoteDataInfo) obj;
        return Intrinsics.a(this.f37936a, remoteDataInfo.f37936a) && Intrinsics.a(this.f37937b, remoteDataInfo.f37937b) && this.f37938c == remoteDataInfo.f37938c && Intrinsics.a(this.f37939d, remoteDataInfo.f37939d);
    }

    public final String getContactId() {
        return this.f37939d;
    }

    public final String getLastModified() {
        return this.f37937b;
    }

    @NotNull
    public final RemoteDataSource getSource() {
        return this.f37938c;
    }

    @NotNull
    public final String getUrl() {
        return this.f37936a;
    }

    public int hashCode() {
        int hashCode = this.f37936a.hashCode() * 31;
        String str = this.f37937b;
        int i10 = 0;
        int hashCode2 = (((hashCode + (str == null ? 0 : str.hashCode())) * 31) + this.f37938c.hashCode()) * 31;
        String str2 = this.f37939d;
        if (str2 != null) {
            i10 = str2.hashCode();
        }
        return hashCode2 + i10;
    }

    @NotNull
    public JsonValue toJsonValue() {
        return JsonExtensionsKt.jsonMapOf(y.a(ImagesContract.URL, this.f37936a), y.a("lastModified", this.f37937b), y.a("source", this.f37938c.name()), y.a("contactId", this.f37939d)).toJsonValue();
    }

    @NotNull
    public String toString() {
        return "RemoteDataInfo(url=" + this.f37936a + ", lastModified=" + this.f37937b + ", source=" + this.f37938c + ", contactId=" + this.f37939d + ')';
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ RemoteDataInfo(String str, String str2, RemoteDataSource remoteDataSource, String str3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, remoteDataSource, (i10 & 8) != 0 ? null : str3);
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public RemoteDataInfo(@org.jetbrains.annotations.NotNull com.urbanairship.json.JsonValue r17) throws com.urbanairship.json.JsonException {
        /*
            r16 = this;
            java.lang.Class<java.lang.Integer> r0 = java.lang.Integer.class
            java.lang.Class<java.lang.String> r1 = java.lang.String.class
            com.urbanairship.json.JsonMap r2 = r17.requireMap()
            java.lang.String r3 = "url"
            com.urbanairship.json.JsonValue r2 = r2.get(r3)
            java.lang.String r4 = "Missing required field: '"
            if (r2 == 0) goto L_0x03f5
            kotlin.reflect.d r6 = kotlin.jvm.internal.n0.b(r1)
            kotlin.reflect.d r7 = kotlin.jvm.internal.n0.b(r1)
            boolean r7 = kotlin.jvm.internal.Intrinsics.a(r6, r7)
            java.lang.String r8 = "' for field '"
            java.lang.String r9 = "Invalid type '"
            r10 = 0
            r12 = 0
            java.lang.String r14 = "null cannot be cast to non-null type kotlin.String"
            r15 = 0
            if (r7 == 0) goto L_0x0039
            java.lang.String r2 = r2.optString()
            if (r2 == 0) goto L_0x0033
            goto L_0x00df
        L_0x0033:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            r0.<init>(r14)
            throw r0
        L_0x0039:
            java.lang.Class r7 = java.lang.Boolean.TYPE
            kotlin.reflect.d r7 = kotlin.jvm.internal.n0.b(r7)
            boolean r7 = kotlin.jvm.internal.Intrinsics.a(r6, r7)
            if (r7 == 0) goto L_0x0051
            boolean r2 = r2.getBoolean(r15)
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            java.lang.String r2 = (java.lang.String) r2
            goto L_0x00df
        L_0x0051:
            java.lang.Class r7 = java.lang.Long.TYPE
            kotlin.reflect.d r7 = kotlin.jvm.internal.n0.b(r7)
            boolean r7 = kotlin.jvm.internal.Intrinsics.a(r6, r7)
            if (r7 == 0) goto L_0x0069
            long r2 = r2.getLong(r12)
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
            java.lang.String r2 = (java.lang.String) r2
            goto L_0x00df
        L_0x0069:
            java.lang.Class r7 = java.lang.Double.TYPE
            kotlin.reflect.d r7 = kotlin.jvm.internal.n0.b(r7)
            boolean r7 = kotlin.jvm.internal.Intrinsics.a(r6, r7)
            if (r7 == 0) goto L_0x0080
            double r2 = r2.getDouble(r10)
            java.lang.Double r2 = java.lang.Double.valueOf(r2)
            java.lang.String r2 = (java.lang.String) r2
            goto L_0x00df
        L_0x0080:
            kotlin.reflect.d r7 = kotlin.jvm.internal.n0.b(r0)
            boolean r7 = kotlin.jvm.internal.Intrinsics.a(r6, r7)
            if (r7 == 0) goto L_0x0095
            int r2 = r2.getInt(r15)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.String r2 = (java.lang.String) r2
            goto L_0x00df
        L_0x0095:
            java.lang.Class<com.urbanairship.json.JsonList> r7 = com.urbanairship.json.JsonList.class
            kotlin.reflect.d r7 = kotlin.jvm.internal.n0.b(r7)
            boolean r7 = kotlin.jvm.internal.Intrinsics.a(r6, r7)
            if (r7 == 0) goto L_0x00b0
            com.urbanairship.json.JsonList r2 = r2.optList()
            if (r2 == 0) goto L_0x00aa
            java.lang.String r2 = (java.lang.String) r2
            goto L_0x00df
        L_0x00aa:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            r0.<init>(r14)
            throw r0
        L_0x00b0:
            java.lang.Class<com.urbanairship.json.JsonMap> r7 = com.urbanairship.json.JsonMap.class
            kotlin.reflect.d r7 = kotlin.jvm.internal.n0.b(r7)
            boolean r7 = kotlin.jvm.internal.Intrinsics.a(r6, r7)
            if (r7 == 0) goto L_0x00cb
            com.urbanairship.json.JsonMap r2 = r2.optMap()
            if (r2 == 0) goto L_0x00c5
            java.lang.String r2 = (java.lang.String) r2
            goto L_0x00df
        L_0x00c5:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            r0.<init>(r14)
            throw r0
        L_0x00cb:
            java.lang.Class<com.urbanairship.json.JsonValue> r7 = com.urbanairship.json.JsonValue.class
            kotlin.reflect.d r7 = kotlin.jvm.internal.n0.b(r7)
            boolean r6 = kotlin.jvm.internal.Intrinsics.a(r6, r7)
            if (r6 == 0) goto L_0x03cf
            com.urbanairship.json.JsonValue r2 = r2.toJsonValue()
            if (r2 == 0) goto L_0x03c7
            java.lang.String r2 = (java.lang.String) r2
        L_0x00df:
            com.urbanairship.json.JsonMap r3 = r17.requireMap()
            java.lang.String r6 = "lastModified"
            com.urbanairship.json.JsonValue r3 = r3.get(r6)
            if (r3 != 0) goto L_0x00ee
            r3 = 0
            goto L_0x0195
        L_0x00ee:
            kotlin.reflect.d r7 = kotlin.jvm.internal.n0.b(r1)
            kotlin.reflect.d r5 = kotlin.jvm.internal.n0.b(r1)
            boolean r5 = kotlin.jvm.internal.Intrinsics.a(r7, r5)
            if (r5 == 0) goto L_0x0102
            java.lang.String r3 = r3.optString()
            goto L_0x0195
        L_0x0102:
            java.lang.Class r5 = java.lang.Boolean.TYPE
            kotlin.reflect.d r5 = kotlin.jvm.internal.n0.b(r5)
            boolean r5 = kotlin.jvm.internal.Intrinsics.a(r7, r5)
            if (r5 == 0) goto L_0x011a
            boolean r3 = r3.getBoolean(r15)
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            java.lang.String r3 = (java.lang.String) r3
            goto L_0x0195
        L_0x011a:
            java.lang.Class r5 = java.lang.Long.TYPE
            kotlin.reflect.d r5 = kotlin.jvm.internal.n0.b(r5)
            boolean r5 = kotlin.jvm.internal.Intrinsics.a(r7, r5)
            if (r5 == 0) goto L_0x0131
            long r5 = r3.getLong(r12)
            java.lang.Long r3 = java.lang.Long.valueOf(r5)
            java.lang.String r3 = (java.lang.String) r3
            goto L_0x0195
        L_0x0131:
            java.lang.Class r5 = java.lang.Double.TYPE
            kotlin.reflect.d r5 = kotlin.jvm.internal.n0.b(r5)
            boolean r5 = kotlin.jvm.internal.Intrinsics.a(r7, r5)
            if (r5 == 0) goto L_0x0148
            double r5 = r3.getDouble(r10)
            java.lang.Double r3 = java.lang.Double.valueOf(r5)
            java.lang.String r3 = (java.lang.String) r3
            goto L_0x0195
        L_0x0148:
            kotlin.reflect.d r5 = kotlin.jvm.internal.n0.b(r0)
            boolean r5 = kotlin.jvm.internal.Intrinsics.a(r7, r5)
            if (r5 == 0) goto L_0x015d
            int r3 = r3.getInt(r15)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.String r3 = (java.lang.String) r3
            goto L_0x0195
        L_0x015d:
            java.lang.Class<com.urbanairship.json.JsonList> r5 = com.urbanairship.json.JsonList.class
            kotlin.reflect.d r5 = kotlin.jvm.internal.n0.b(r5)
            boolean r5 = kotlin.jvm.internal.Intrinsics.a(r7, r5)
            if (r5 == 0) goto L_0x0170
            com.urbanairship.json.JsonList r3 = r3.optList()
            java.lang.String r3 = (java.lang.String) r3
            goto L_0x0195
        L_0x0170:
            java.lang.Class<com.urbanairship.json.JsonMap> r5 = com.urbanairship.json.JsonMap.class
            kotlin.reflect.d r5 = kotlin.jvm.internal.n0.b(r5)
            boolean r5 = kotlin.jvm.internal.Intrinsics.a(r7, r5)
            if (r5 == 0) goto L_0x0183
            com.urbanairship.json.JsonMap r3 = r3.optMap()
            java.lang.String r3 = (java.lang.String) r3
            goto L_0x0195
        L_0x0183:
            java.lang.Class<com.urbanairship.json.JsonValue> r5 = com.urbanairship.json.JsonValue.class
            kotlin.reflect.d r5 = kotlin.jvm.internal.n0.b(r5)
            boolean r5 = kotlin.jvm.internal.Intrinsics.a(r7, r5)
            if (r5 == 0) goto L_0x03a1
            com.urbanairship.json.JsonValue r3 = r3.toJsonValue()
            java.lang.String r3 = (java.lang.String) r3
        L_0x0195:
            com.urbanairship.json.JsonMap r5 = r17.requireMap()
            java.lang.String r6 = "source"
            com.urbanairship.json.JsonValue r5 = r5.get(r6)
            if (r5 == 0) goto L_0x0385
            kotlin.reflect.d r4 = kotlin.jvm.internal.n0.b(r1)
            kotlin.reflect.d r7 = kotlin.jvm.internal.n0.b(r1)
            boolean r7 = kotlin.jvm.internal.Intrinsics.a(r4, r7)
            if (r7 == 0) goto L_0x01bd
            java.lang.String r4 = r5.optString()
            if (r4 == 0) goto L_0x01b7
            goto L_0x0263
        L_0x01b7:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            r0.<init>(r14)
            throw r0
        L_0x01bd:
            java.lang.Class r7 = java.lang.Boolean.TYPE
            kotlin.reflect.d r7 = kotlin.jvm.internal.n0.b(r7)
            boolean r7 = kotlin.jvm.internal.Intrinsics.a(r4, r7)
            if (r7 == 0) goto L_0x01d5
            boolean r4 = r5.getBoolean(r15)
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            java.lang.String r4 = (java.lang.String) r4
            goto L_0x0263
        L_0x01d5:
            java.lang.Class r7 = java.lang.Long.TYPE
            kotlin.reflect.d r7 = kotlin.jvm.internal.n0.b(r7)
            boolean r7 = kotlin.jvm.internal.Intrinsics.a(r4, r7)
            if (r7 == 0) goto L_0x01ed
            long r4 = r5.getLong(r12)
            java.lang.Long r4 = java.lang.Long.valueOf(r4)
            java.lang.String r4 = (java.lang.String) r4
            goto L_0x0263
        L_0x01ed:
            java.lang.Class r7 = java.lang.Double.TYPE
            kotlin.reflect.d r7 = kotlin.jvm.internal.n0.b(r7)
            boolean r7 = kotlin.jvm.internal.Intrinsics.a(r4, r7)
            if (r7 == 0) goto L_0x0204
            double r4 = r5.getDouble(r10)
            java.lang.Double r4 = java.lang.Double.valueOf(r4)
            java.lang.String r4 = (java.lang.String) r4
            goto L_0x0263
        L_0x0204:
            kotlin.reflect.d r7 = kotlin.jvm.internal.n0.b(r0)
            boolean r7 = kotlin.jvm.internal.Intrinsics.a(r4, r7)
            if (r7 == 0) goto L_0x0219
            int r4 = r5.getInt(r15)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            java.lang.String r4 = (java.lang.String) r4
            goto L_0x0263
        L_0x0219:
            java.lang.Class<com.urbanairship.json.JsonList> r7 = com.urbanairship.json.JsonList.class
            kotlin.reflect.d r7 = kotlin.jvm.internal.n0.b(r7)
            boolean r7 = kotlin.jvm.internal.Intrinsics.a(r4, r7)
            if (r7 == 0) goto L_0x0234
            com.urbanairship.json.JsonList r4 = r5.optList()
            if (r4 == 0) goto L_0x022e
            java.lang.String r4 = (java.lang.String) r4
            goto L_0x0263
        L_0x022e:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            r0.<init>(r14)
            throw r0
        L_0x0234:
            java.lang.Class<com.urbanairship.json.JsonMap> r7 = com.urbanairship.json.JsonMap.class
            kotlin.reflect.d r7 = kotlin.jvm.internal.n0.b(r7)
            boolean r7 = kotlin.jvm.internal.Intrinsics.a(r4, r7)
            if (r7 == 0) goto L_0x024f
            com.urbanairship.json.JsonMap r4 = r5.optMap()
            if (r4 == 0) goto L_0x0249
            java.lang.String r4 = (java.lang.String) r4
            goto L_0x0263
        L_0x0249:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            r0.<init>(r14)
            throw r0
        L_0x024f:
            java.lang.Class<com.urbanairship.json.JsonValue> r7 = com.urbanairship.json.JsonValue.class
            kotlin.reflect.d r7 = kotlin.jvm.internal.n0.b(r7)
            boolean r4 = kotlin.jvm.internal.Intrinsics.a(r4, r7)
            if (r4 == 0) goto L_0x035f
            com.urbanairship.json.JsonValue r4 = r5.toJsonValue()
            if (r4 == 0) goto L_0x0357
            java.lang.String r4 = (java.lang.String) r4
        L_0x0263:
            com.urbanairship.remotedata.RemoteDataSource r4 = com.urbanairship.remotedata.RemoteDataSource.valueOf(r4)     // Catch:{ Exception -> 0x034b }
            com.urbanairship.json.JsonMap r5 = r17.requireMap()
            java.lang.String r6 = "contactId"
            com.urbanairship.json.JsonValue r5 = r5.get(r6)
            if (r5 != 0) goto L_0x0278
            r7 = 0
        L_0x0274:
            r5 = r16
            goto L_0x0321
        L_0x0278:
            kotlin.reflect.d r7 = kotlin.jvm.internal.n0.b(r1)
            kotlin.reflect.d r14 = kotlin.jvm.internal.n0.b(r1)
            boolean r14 = kotlin.jvm.internal.Intrinsics.a(r7, r14)
            if (r14 == 0) goto L_0x028c
            java.lang.String r0 = r5.optString()
        L_0x028a:
            r7 = r0
            goto L_0x0274
        L_0x028c:
            java.lang.Class r14 = java.lang.Boolean.TYPE
            kotlin.reflect.d r14 = kotlin.jvm.internal.n0.b(r14)
            boolean r14 = kotlin.jvm.internal.Intrinsics.a(r7, r14)
            if (r14 == 0) goto L_0x02a3
            boolean r0 = r5.getBoolean(r15)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            java.lang.String r0 = (java.lang.String) r0
            goto L_0x028a
        L_0x02a3:
            java.lang.Class r14 = java.lang.Long.TYPE
            kotlin.reflect.d r14 = kotlin.jvm.internal.n0.b(r14)
            boolean r14 = kotlin.jvm.internal.Intrinsics.a(r7, r14)
            if (r14 == 0) goto L_0x02ba
            long r0 = r5.getLong(r12)
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            java.lang.String r0 = (java.lang.String) r0
            goto L_0x028a
        L_0x02ba:
            java.lang.Class r12 = java.lang.Double.TYPE
            kotlin.reflect.d r12 = kotlin.jvm.internal.n0.b(r12)
            boolean r12 = kotlin.jvm.internal.Intrinsics.a(r7, r12)
            if (r12 == 0) goto L_0x02d1
            double r0 = r5.getDouble(r10)
            java.lang.Double r0 = java.lang.Double.valueOf(r0)
            java.lang.String r0 = (java.lang.String) r0
            goto L_0x028a
        L_0x02d1:
            kotlin.reflect.d r0 = kotlin.jvm.internal.n0.b(r0)
            boolean r0 = kotlin.jvm.internal.Intrinsics.a(r7, r0)
            if (r0 == 0) goto L_0x02e6
            int r0 = r5.getInt(r15)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.String r0 = (java.lang.String) r0
            goto L_0x028a
        L_0x02e6:
            java.lang.Class<com.urbanairship.json.JsonList> r0 = com.urbanairship.json.JsonList.class
            kotlin.reflect.d r0 = kotlin.jvm.internal.n0.b(r0)
            boolean r0 = kotlin.jvm.internal.Intrinsics.a(r7, r0)
            if (r0 == 0) goto L_0x02f9
            com.urbanairship.json.JsonList r0 = r5.optList()
            java.lang.String r0 = (java.lang.String) r0
            goto L_0x028a
        L_0x02f9:
            java.lang.Class<com.urbanairship.json.JsonMap> r0 = com.urbanairship.json.JsonMap.class
            kotlin.reflect.d r0 = kotlin.jvm.internal.n0.b(r0)
            boolean r0 = kotlin.jvm.internal.Intrinsics.a(r7, r0)
            if (r0 == 0) goto L_0x030d
            com.urbanairship.json.JsonMap r0 = r5.optMap()
            java.lang.String r0 = (java.lang.String) r0
            goto L_0x028a
        L_0x030d:
            java.lang.Class<com.urbanairship.json.JsonValue> r0 = com.urbanairship.json.JsonValue.class
            kotlin.reflect.d r0 = kotlin.jvm.internal.n0.b(r0)
            boolean r0 = kotlin.jvm.internal.Intrinsics.a(r7, r0)
            if (r0 == 0) goto L_0x0325
            com.urbanairship.json.JsonValue r0 = r5.toJsonValue()
            java.lang.String r0 = (java.lang.String) r0
            goto L_0x028a
        L_0x0321:
            r5.<init>(r2, r3, r4, r7)
            return
        L_0x0325:
            r5 = r16
            com.urbanairship.json.JsonException r0 = new com.urbanairship.json.JsonException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r9)
            java.lang.String r1 = r1.getSimpleName()
            r2.append(r1)
            r2.append(r8)
            r2.append(r6)
            r1 = 39
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            r0.<init>(r1)
            throw r0
        L_0x034b:
            r0 = move-exception
            r5 = r16
            r1 = r0
            com.urbanairship.json.JsonException r0 = new com.urbanairship.json.JsonException
            java.lang.String r2 = "Invalid source"
            r0.<init>(r2, r1)
            throw r0
        L_0x0357:
            r5 = r16
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            r0.<init>(r14)
            throw r0
        L_0x035f:
            r5 = r16
            com.urbanairship.json.JsonException r0 = new com.urbanairship.json.JsonException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r9)
            java.lang.String r1 = r1.getSimpleName()
            r2.append(r1)
            r2.append(r8)
            r2.append(r6)
            r1 = 39
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            r0.<init>(r1)
            throw r0
        L_0x0385:
            r5 = r16
            r1 = 39
            com.urbanairship.json.JsonException r0 = new com.urbanairship.json.JsonException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r4)
            r2.append(r6)
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            r0.<init>(r1)
            throw r0
        L_0x03a1:
            r5 = r16
            com.urbanairship.json.JsonException r0 = new com.urbanairship.json.JsonException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r9)
            java.lang.String r1 = r1.getSimpleName()
            r2.append(r1)
            r2.append(r8)
            r2.append(r6)
            r1 = 39
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            r0.<init>(r1)
            throw r0
        L_0x03c7:
            r5 = r16
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            r0.<init>(r14)
            throw r0
        L_0x03cf:
            r5 = r16
            com.urbanairship.json.JsonException r0 = new com.urbanairship.json.JsonException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r9)
            java.lang.String r1 = r1.getSimpleName()
            r2.append(r1)
            r2.append(r8)
            r2.append(r3)
            r1 = 39
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            r0.<init>(r1)
            throw r0
        L_0x03f5:
            r5 = r16
            r1 = 39
            com.urbanairship.json.JsonException r0 = new com.urbanairship.json.JsonException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r4)
            r2.append(r3)
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.urbanairship.remotedata.RemoteDataInfo.<init>(com.urbanairship.json.JsonValue):void");
    }
}
