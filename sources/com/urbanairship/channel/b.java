package com.urbanairship.channel;

import androidx.privacysandbox.ads.adservices.topics.d;
import com.urbanairship.json.JsonExtensionsKt;
import com.urbanairship.json.JsonSerializable;
import com.urbanairship.json.JsonValue;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import sk.y;

@Metadata(bv = {}, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\b\b\u0018\u0000 \u001f2\u00020\u0001:\u0001\rB\u001f\u0012\u0006\u0010\u0010\u001a\u00020\f\u0012\u0006\u0010\u0016\u001a\u00020\u0011\u0012\u0006\u0010\u0019\u001a\u00020\u0004¢\u0006\u0004\b\u001a\u0010\u001bB\u0011\b\u0016\u0012\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001a\u0010\u001eJ\b\u0010\u0003\u001a\u00020\u0002H\u0016J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\t\u0010\u0007\u001a\u00020\u0006HÖ\u0001J\u0013\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003R\u0017\u0010\u0010\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000fR\u0017\u0010\u0016\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0019\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0017\u001a\u0004\b\u0012\u0010\u0018¨\u0006 "}, d2 = {"Lcom/urbanairship/channel/b;", "Lcom/urbanairship/json/JsonSerializable;", "Lcom/urbanairship/json/JsonValue;", "toJsonValue", "", "toString", "", "hashCode", "", "other", "", "equals", "", "a", "J", "()J", "dateMillis", "Lcom/urbanairship/channel/ChannelRegistrationPayload;", "b", "Lcom/urbanairship/channel/ChannelRegistrationPayload;", "c", "()Lcom/urbanairship/channel/ChannelRegistrationPayload;", "payload", "Ljava/lang/String;", "()Ljava/lang/String;", "location", "<init>", "(JLcom/urbanairship/channel/ChannelRegistrationPayload;Ljava/lang/String;)V", "Lcom/urbanairship/json/JsonMap;", "json", "(Lcom/urbanairship/json/JsonMap;)V", "d", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1})
final class b implements JsonSerializable {
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private static final a f36950d = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private final long f36951a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final ChannelRegistrationPayload f36952b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final String f36953c;

    @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004¨\u0006\t"}, d2 = {"Lcom/urbanairship/channel/b$a;", "", "", "DATE", "Ljava/lang/String;", "LOCATION", "PAYLOAD", "<init>", "()V", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1})
    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public b(long j10, @NotNull ChannelRegistrationPayload channelRegistrationPayload, @NotNull String str) {
        this.f36951a = j10;
        this.f36952b = channelRegistrationPayload;
        this.f36953c = str;
    }

    public final long a() {
        return this.f36951a;
    }

    @NotNull
    public final String b() {
        return this.f36953c;
    }

    @NotNull
    public final ChannelRegistrationPayload c() {
        return this.f36952b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f36951a == bVar.f36951a && Intrinsics.a(this.f36952b, bVar.f36952b) && Intrinsics.a(this.f36953c, bVar.f36953c);
    }

    public int hashCode() {
        return (((d.a(this.f36951a) * 31) + this.f36952b.hashCode()) * 31) + this.f36953c.hashCode();
    }

    @NotNull
    public JsonValue toJsonValue() {
        return JsonExtensionsKt.jsonMapOf(y.a("date", Long.valueOf(this.f36951a)), y.a("payload", this.f36952b), y.a("location", this.f36953c)).toJsonValue();
    }

    @NotNull
    public String toString() {
        return "RegistrationInfo(dateMillis=" + this.f36951a + ", payload=" + this.f36952b + ", location=" + this.f36953c + ')';
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public b(@org.jetbrains.annotations.NotNull com.urbanairship.json.JsonMap r17) {
        /*
            r16 = this;
            r0 = r17
            java.lang.Class<java.lang.Integer> r1 = java.lang.Integer.class
            java.lang.Class<java.lang.Long> r2 = java.lang.Long.class
            java.lang.Class<java.lang.String> r3 = java.lang.String.class
            java.lang.String r4 = "date"
            com.urbanairship.json.JsonValue r5 = r0.get(r4)
            java.lang.String r6 = "Missing required field: '"
            if (r5 == 0) goto L_0x023c
            kotlin.reflect.d r8 = kotlin.jvm.internal.n0.b(r2)
            kotlin.reflect.d r9 = kotlin.jvm.internal.n0.b(r3)
            boolean r9 = kotlin.jvm.internal.Intrinsics.a(r8, r9)
            java.lang.String r10 = "' for field '"
            java.lang.String r11 = "Invalid type '"
            r14 = 0
            java.lang.String r7 = "null cannot be cast to non-null type kotlin.Long"
            r12 = 0
            if (r9 == 0) goto L_0x0039
            java.lang.String r2 = r5.optString()
            if (r2 == 0) goto L_0x0033
            java.lang.Long r2 = (java.lang.Long) r2
            goto L_0x00df
        L_0x0033:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            r0.<init>(r7)
            throw r0
        L_0x0039:
            java.lang.Class r9 = java.lang.Boolean.TYPE
            kotlin.reflect.d r9 = kotlin.jvm.internal.n0.b(r9)
            boolean r9 = kotlin.jvm.internal.Intrinsics.a(r8, r9)
            if (r9 == 0) goto L_0x0051
            boolean r2 = r5.getBoolean(r12)
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            java.lang.Long r2 = (java.lang.Long) r2
            goto L_0x00df
        L_0x0051:
            java.lang.Class r9 = java.lang.Long.TYPE
            kotlin.reflect.d r9 = kotlin.jvm.internal.n0.b(r9)
            boolean r9 = kotlin.jvm.internal.Intrinsics.a(r8, r9)
            if (r9 == 0) goto L_0x0067
            long r4 = r5.getLong(r14)
            java.lang.Long r2 = java.lang.Long.valueOf(r4)
            goto L_0x00df
        L_0x0067:
            java.lang.Class r9 = java.lang.Double.TYPE
            kotlin.reflect.d r9 = kotlin.jvm.internal.n0.b(r9)
            boolean r9 = kotlin.jvm.internal.Intrinsics.a(r8, r9)
            if (r9 == 0) goto L_0x0080
            r14 = 0
            double r4 = r5.getDouble(r14)
            java.lang.Double r2 = java.lang.Double.valueOf(r4)
            java.lang.Long r2 = (java.lang.Long) r2
            goto L_0x00df
        L_0x0080:
            kotlin.reflect.d r9 = kotlin.jvm.internal.n0.b(r1)
            boolean r9 = kotlin.jvm.internal.Intrinsics.a(r8, r9)
            if (r9 == 0) goto L_0x0095
            int r2 = r5.getInt(r12)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.Long r2 = (java.lang.Long) r2
            goto L_0x00df
        L_0x0095:
            java.lang.Class<com.urbanairship.json.JsonList> r9 = com.urbanairship.json.JsonList.class
            kotlin.reflect.d r9 = kotlin.jvm.internal.n0.b(r9)
            boolean r9 = kotlin.jvm.internal.Intrinsics.a(r8, r9)
            if (r9 == 0) goto L_0x00b0
            com.urbanairship.json.JsonList r2 = r5.optList()
            if (r2 == 0) goto L_0x00aa
            java.lang.Long r2 = (java.lang.Long) r2
            goto L_0x00df
        L_0x00aa:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            r0.<init>(r7)
            throw r0
        L_0x00b0:
            java.lang.Class<com.urbanairship.json.JsonMap> r9 = com.urbanairship.json.JsonMap.class
            kotlin.reflect.d r9 = kotlin.jvm.internal.n0.b(r9)
            boolean r9 = kotlin.jvm.internal.Intrinsics.a(r8, r9)
            if (r9 == 0) goto L_0x00cb
            com.urbanairship.json.JsonMap r2 = r5.optMap()
            if (r2 == 0) goto L_0x00c5
            java.lang.Long r2 = (java.lang.Long) r2
            goto L_0x00df
        L_0x00c5:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            r0.<init>(r7)
            throw r0
        L_0x00cb:
            java.lang.Class<com.urbanairship.json.JsonValue> r9 = com.urbanairship.json.JsonValue.class
            kotlin.reflect.d r9 = kotlin.jvm.internal.n0.b(r9)
            boolean r8 = kotlin.jvm.internal.Intrinsics.a(r8, r9)
            if (r8 == 0) goto L_0x0216
            com.urbanairship.json.JsonValue r2 = r5.toJsonValue()
            if (r2 == 0) goto L_0x020e
            java.lang.Long r2 = (java.lang.Long) r2
        L_0x00df:
            long r4 = r2.longValue()
            java.lang.String r2 = "payload"
            com.urbanairship.json.JsonValue r2 = r0.require(r2)
            com.urbanairship.channel.ChannelRegistrationPayload r2 = com.urbanairship.channel.ChannelRegistrationPayload.a(r2)
            java.lang.String r7 = "location"
            com.urbanairship.json.JsonValue r0 = r0.get(r7)
            if (r0 == 0) goto L_0x01f2
            kotlin.reflect.d r6 = kotlin.jvm.internal.n0.b(r3)
            kotlin.reflect.d r8 = kotlin.jvm.internal.n0.b(r3)
            boolean r8 = kotlin.jvm.internal.Intrinsics.a(r6, r8)
            java.lang.String r9 = "null cannot be cast to non-null type kotlin.String"
            if (r8 == 0) goto L_0x0115
            java.lang.String r0 = r0.optString()
            if (r0 == 0) goto L_0x010f
        L_0x010b:
            r1 = r16
            goto L_0x01c0
        L_0x010f:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            r0.<init>(r9)
            throw r0
        L_0x0115:
            java.lang.Class r8 = java.lang.Boolean.TYPE
            kotlin.reflect.d r8 = kotlin.jvm.internal.n0.b(r8)
            boolean r8 = kotlin.jvm.internal.Intrinsics.a(r6, r8)
            if (r8 == 0) goto L_0x012c
            boolean r0 = r0.getBoolean(r12)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            java.lang.String r0 = (java.lang.String) r0
            goto L_0x010b
        L_0x012c:
            java.lang.Class r8 = java.lang.Long.TYPE
            kotlin.reflect.d r8 = kotlin.jvm.internal.n0.b(r8)
            boolean r8 = kotlin.jvm.internal.Intrinsics.a(r6, r8)
            if (r8 == 0) goto L_0x0145
            r13 = 0
            long r0 = r0.getLong(r13)
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            java.lang.String r0 = (java.lang.String) r0
            goto L_0x010b
        L_0x0145:
            java.lang.Class r8 = java.lang.Double.TYPE
            kotlin.reflect.d r8 = kotlin.jvm.internal.n0.b(r8)
            boolean r8 = kotlin.jvm.internal.Intrinsics.a(r6, r8)
            if (r8 == 0) goto L_0x015e
            r13 = 0
            double r0 = r0.getDouble(r13)
            java.lang.Double r0 = java.lang.Double.valueOf(r0)
            java.lang.String r0 = (java.lang.String) r0
            goto L_0x010b
        L_0x015e:
            kotlin.reflect.d r1 = kotlin.jvm.internal.n0.b(r1)
            boolean r1 = kotlin.jvm.internal.Intrinsics.a(r6, r1)
            if (r1 == 0) goto L_0x0173
            int r0 = r0.getInt(r12)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.String r0 = (java.lang.String) r0
            goto L_0x010b
        L_0x0173:
            java.lang.Class<com.urbanairship.json.JsonList> r1 = com.urbanairship.json.JsonList.class
            kotlin.reflect.d r1 = kotlin.jvm.internal.n0.b(r1)
            boolean r1 = kotlin.jvm.internal.Intrinsics.a(r6, r1)
            if (r1 == 0) goto L_0x018e
            com.urbanairship.json.JsonList r0 = r0.optList()
            if (r0 == 0) goto L_0x0188
            java.lang.String r0 = (java.lang.String) r0
            goto L_0x010b
        L_0x0188:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            r0.<init>(r9)
            throw r0
        L_0x018e:
            java.lang.Class<com.urbanairship.json.JsonMap> r1 = com.urbanairship.json.JsonMap.class
            kotlin.reflect.d r1 = kotlin.jvm.internal.n0.b(r1)
            boolean r1 = kotlin.jvm.internal.Intrinsics.a(r6, r1)
            if (r1 == 0) goto L_0x01aa
            com.urbanairship.json.JsonMap r0 = r0.optMap()
            if (r0 == 0) goto L_0x01a4
            java.lang.String r0 = (java.lang.String) r0
            goto L_0x010b
        L_0x01a4:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            r0.<init>(r9)
            throw r0
        L_0x01aa:
            java.lang.Class<com.urbanairship.json.JsonValue> r1 = com.urbanairship.json.JsonValue.class
            kotlin.reflect.d r1 = kotlin.jvm.internal.n0.b(r1)
            boolean r1 = kotlin.jvm.internal.Intrinsics.a(r6, r1)
            if (r1 == 0) goto L_0x01cc
            com.urbanairship.json.JsonValue r0 = r0.toJsonValue()
            if (r0 == 0) goto L_0x01c4
            java.lang.String r0 = (java.lang.String) r0
            goto L_0x010b
        L_0x01c0:
            r1.<init>(r4, r2, r0)
            return
        L_0x01c4:
            r1 = r16
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            r0.<init>(r9)
            throw r0
        L_0x01cc:
            r1 = r16
            com.urbanairship.json.JsonException r0 = new com.urbanairship.json.JsonException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r11)
            java.lang.String r3 = r3.getSimpleName()
            r2.append(r3)
            r2.append(r10)
            r2.append(r7)
            r3 = 39
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            r0.<init>(r2)
            throw r0
        L_0x01f2:
            r1 = r16
            r3 = 39
            com.urbanairship.json.JsonException r0 = new com.urbanairship.json.JsonException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r6)
            r2.append(r7)
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            r0.<init>(r2)
            throw r0
        L_0x020e:
            r1 = r16
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            r0.<init>(r7)
            throw r0
        L_0x0216:
            r1 = r16
            com.urbanairship.json.JsonException r0 = new com.urbanairship.json.JsonException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r11)
            java.lang.String r2 = r2.getSimpleName()
            r3.append(r2)
            r3.append(r10)
            r3.append(r4)
            r2 = 39
            r3.append(r2)
            java.lang.String r2 = r3.toString()
            r0.<init>(r2)
            throw r0
        L_0x023c:
            r1 = r16
            r2 = 39
            com.urbanairship.json.JsonException r0 = new com.urbanairship.json.JsonException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r6)
            r3.append(r4)
            r3.append(r2)
            java.lang.String r2 = r3.toString()
            r0.<init>(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.urbanairship.channel.b.<init>(com.urbanairship.json.JsonMap):void");
    }
}
