package com.urbanairship.contacts;

import androidx.core.util.c;
import com.urbanairship.json.JsonExtensionsKt;
import com.urbanairship.json.JsonSerializable;
import com.urbanairship.json.JsonValue;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import sk.y;

@Metadata(bv = {}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u0017\u0012\u0006\u0010\u0010\u001a\u00020\n\u0012\u0006\u0010\u0016\u001a\u00020\u0011¢\u0006\u0004\b\u0017\u0010\u0018B\u0011\b\u0010\u0012\u0006\u0010\u0019\u001a\u00020\u0002¢\u0006\u0004\b\u0017\u0010\u001aJ\b\u0010\u0003\u001a\u00020\u0002H\u0016J\u0013\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002J\b\u0010\t\u001a\u00020\bH\u0016J\b\u0010\u000b\u001a\u00020\nH\u0016R\u0017\u0010\u0010\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0016\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u001c"}, d2 = {"Lcom/urbanairship/contacts/AssociatedChannel;", "Lcom/urbanairship/json/JsonSerializable;", "Lcom/urbanairship/json/JsonValue;", "toJsonValue", "", "other", "", "equals", "", "hashCode", "", "toString", "a", "Ljava/lang/String;", "getChannelId", "()Ljava/lang/String;", "channelId", "Lcom/urbanairship/contacts/ChannelType;", "b", "Lcom/urbanairship/contacts/ChannelType;", "getChannelType", "()Lcom/urbanairship/contacts/ChannelType;", "channelType", "<init>", "(Ljava/lang/String;Lcom/urbanairship/contacts/ChannelType;)V", "json", "(Lcom/urbanairship/json/JsonValue;)V", "Companion", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1})
public final class AssociatedChannel implements JsonSerializable {
    @NotNull
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String f36974a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final ChannelType f36975b;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/urbanairship/contacts/AssociatedChannel$Companion;", "", "()V", "CHANNEL_ID_KEY", "", "CHANNEL_TYPE_KEY", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public AssociatedChannel(@NotNull String str, @NotNull ChannelType channelType) {
        this.f36974a = str;
        this.f36975b = channelType;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AssociatedChannel) {
            AssociatedChannel associatedChannel = (AssociatedChannel) obj;
            if (!Intrinsics.a(this.f36974a, associatedChannel.f36974a) || this.f36975b != associatedChannel.f36975b) {
                return false;
            }
            return true;
        }
        return false;
    }

    @NotNull
    public final String getChannelId() {
        return this.f36974a;
    }

    @NotNull
    public final ChannelType getChannelType() {
        return this.f36975b;
    }

    public int hashCode() {
        return c.b(this.f36974a, this.f36975b);
    }

    @NotNull
    public JsonValue toJsonValue() {
        return JsonExtensionsKt.jsonMapOf(y.a("channel_type", this.f36975b.toString()), y.a("channel_id", this.f36974a)).toJsonValue();
    }

    @NotNull
    public String toString() {
        return "AssociatedChannel(channelId='" + this.f36974a + "', channelType=" + this.f36975b + ')';
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public AssociatedChannel(@org.jetbrains.annotations.NotNull com.urbanairship.json.JsonValue r17) throws com.urbanairship.json.JsonException {
        /*
            r16 = this;
            java.lang.Class<java.lang.Integer> r0 = java.lang.Integer.class
            java.lang.Class<java.lang.String> r1 = java.lang.String.class
            com.urbanairship.json.JsonMap r2 = r17.requireMap()
            java.lang.String r3 = "channel_id"
            com.urbanairship.json.JsonValue r2 = r2.get(r3)
            java.lang.String r4 = "Missing required field: '"
            r5 = 39
            if (r2 == 0) goto L_0x022b
            kotlin.reflect.d r6 = kotlin.jvm.internal.n0.b(r1)
            kotlin.reflect.d r7 = kotlin.jvm.internal.n0.b(r1)
            boolean r7 = kotlin.jvm.internal.Intrinsics.a(r6, r7)
            java.lang.String r8 = "' for field '"
            java.lang.String r9 = "Invalid type '"
            r10 = 0
            r12 = 0
            r14 = 0
            java.lang.String r15 = "null cannot be cast to non-null type kotlin.String"
            if (r7 == 0) goto L_0x003b
            java.lang.String r2 = r2.optString()
            if (r2 == 0) goto L_0x0035
            goto L_0x00e1
        L_0x0035:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            r0.<init>(r15)
            throw r0
        L_0x003b:
            java.lang.Class r7 = java.lang.Boolean.TYPE
            kotlin.reflect.d r7 = kotlin.jvm.internal.n0.b(r7)
            boolean r7 = kotlin.jvm.internal.Intrinsics.a(r6, r7)
            if (r7 == 0) goto L_0x0053
            boolean r2 = r2.getBoolean(r14)
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            java.lang.String r2 = (java.lang.String) r2
            goto L_0x00e1
        L_0x0053:
            java.lang.Class r7 = java.lang.Long.TYPE
            kotlin.reflect.d r7 = kotlin.jvm.internal.n0.b(r7)
            boolean r7 = kotlin.jvm.internal.Intrinsics.a(r6, r7)
            if (r7 == 0) goto L_0x006b
            long r2 = r2.getLong(r12)
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
            java.lang.String r2 = (java.lang.String) r2
            goto L_0x00e1
        L_0x006b:
            java.lang.Class r7 = java.lang.Double.TYPE
            kotlin.reflect.d r7 = kotlin.jvm.internal.n0.b(r7)
            boolean r7 = kotlin.jvm.internal.Intrinsics.a(r6, r7)
            if (r7 == 0) goto L_0x0082
            double r2 = r2.getDouble(r10)
            java.lang.Double r2 = java.lang.Double.valueOf(r2)
            java.lang.String r2 = (java.lang.String) r2
            goto L_0x00e1
        L_0x0082:
            kotlin.reflect.d r7 = kotlin.jvm.internal.n0.b(r0)
            boolean r7 = kotlin.jvm.internal.Intrinsics.a(r6, r7)
            if (r7 == 0) goto L_0x0097
            int r2 = r2.getInt(r14)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.String r2 = (java.lang.String) r2
            goto L_0x00e1
        L_0x0097:
            java.lang.Class<com.urbanairship.json.JsonList> r7 = com.urbanairship.json.JsonList.class
            kotlin.reflect.d r7 = kotlin.jvm.internal.n0.b(r7)
            boolean r7 = kotlin.jvm.internal.Intrinsics.a(r6, r7)
            if (r7 == 0) goto L_0x00b2
            com.urbanairship.json.JsonList r2 = r2.optList()
            if (r2 == 0) goto L_0x00ac
            java.lang.String r2 = (java.lang.String) r2
            goto L_0x00e1
        L_0x00ac:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            r0.<init>(r15)
            throw r0
        L_0x00b2:
            java.lang.Class<com.urbanairship.json.JsonMap> r7 = com.urbanairship.json.JsonMap.class
            kotlin.reflect.d r7 = kotlin.jvm.internal.n0.b(r7)
            boolean r7 = kotlin.jvm.internal.Intrinsics.a(r6, r7)
            if (r7 == 0) goto L_0x00cd
            com.urbanairship.json.JsonMap r2 = r2.optMap()
            if (r2 == 0) goto L_0x00c7
            java.lang.String r2 = (java.lang.String) r2
            goto L_0x00e1
        L_0x00c7:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            r0.<init>(r15)
            throw r0
        L_0x00cd:
            java.lang.Class<com.urbanairship.json.JsonValue> r7 = com.urbanairship.json.JsonValue.class
            kotlin.reflect.d r7 = kotlin.jvm.internal.n0.b(r7)
            boolean r6 = kotlin.jvm.internal.Intrinsics.a(r6, r7)
            if (r6 == 0) goto L_0x0207
            com.urbanairship.json.JsonValue r2 = r2.toJsonValue()
            if (r2 == 0) goto L_0x01ff
            java.lang.String r2 = (java.lang.String) r2
        L_0x00e1:
            com.urbanairship.json.JsonMap r3 = r17.requireMap()
            java.lang.String r6 = "channel_type"
            com.urbanairship.json.JsonValue r3 = r3.get(r6)
            if (r3 == 0) goto L_0x01e5
            kotlin.reflect.d r4 = kotlin.jvm.internal.n0.b(r1)
            kotlin.reflect.d r7 = kotlin.jvm.internal.n0.b(r1)
            boolean r7 = kotlin.jvm.internal.Intrinsics.a(r4, r7)
            if (r7 == 0) goto L_0x0109
            java.lang.String r0 = r3.optString()
            if (r0 == 0) goto L_0x0103
            goto L_0x01af
        L_0x0103:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            r0.<init>(r15)
            throw r0
        L_0x0109:
            java.lang.Class r7 = java.lang.Boolean.TYPE
            kotlin.reflect.d r7 = kotlin.jvm.internal.n0.b(r7)
            boolean r7 = kotlin.jvm.internal.Intrinsics.a(r4, r7)
            if (r7 == 0) goto L_0x0121
            boolean r0 = r3.getBoolean(r14)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            java.lang.String r0 = (java.lang.String) r0
            goto L_0x01af
        L_0x0121:
            java.lang.Class r7 = java.lang.Long.TYPE
            kotlin.reflect.d r7 = kotlin.jvm.internal.n0.b(r7)
            boolean r7 = kotlin.jvm.internal.Intrinsics.a(r4, r7)
            if (r7 == 0) goto L_0x0139
            long r0 = r3.getLong(r12)
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            java.lang.String r0 = (java.lang.String) r0
            goto L_0x01af
        L_0x0139:
            java.lang.Class r7 = java.lang.Double.TYPE
            kotlin.reflect.d r7 = kotlin.jvm.internal.n0.b(r7)
            boolean r7 = kotlin.jvm.internal.Intrinsics.a(r4, r7)
            if (r7 == 0) goto L_0x0150
            double r0 = r3.getDouble(r10)
            java.lang.Double r0 = java.lang.Double.valueOf(r0)
            java.lang.String r0 = (java.lang.String) r0
            goto L_0x01af
        L_0x0150:
            kotlin.reflect.d r0 = kotlin.jvm.internal.n0.b(r0)
            boolean r0 = kotlin.jvm.internal.Intrinsics.a(r4, r0)
            if (r0 == 0) goto L_0x0165
            int r0 = r3.getInt(r14)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.String r0 = (java.lang.String) r0
            goto L_0x01af
        L_0x0165:
            java.lang.Class<com.urbanairship.json.JsonList> r0 = com.urbanairship.json.JsonList.class
            kotlin.reflect.d r0 = kotlin.jvm.internal.n0.b(r0)
            boolean r0 = kotlin.jvm.internal.Intrinsics.a(r4, r0)
            if (r0 == 0) goto L_0x0180
            com.urbanairship.json.JsonList r0 = r3.optList()
            if (r0 == 0) goto L_0x017a
            java.lang.String r0 = (java.lang.String) r0
            goto L_0x01af
        L_0x017a:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            r0.<init>(r15)
            throw r0
        L_0x0180:
            java.lang.Class<com.urbanairship.json.JsonMap> r0 = com.urbanairship.json.JsonMap.class
            kotlin.reflect.d r0 = kotlin.jvm.internal.n0.b(r0)
            boolean r0 = kotlin.jvm.internal.Intrinsics.a(r4, r0)
            if (r0 == 0) goto L_0x019b
            com.urbanairship.json.JsonMap r0 = r3.optMap()
            if (r0 == 0) goto L_0x0195
            java.lang.String r0 = (java.lang.String) r0
            goto L_0x01af
        L_0x0195:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            r0.<init>(r15)
            throw r0
        L_0x019b:
            java.lang.Class<com.urbanairship.json.JsonValue> r0 = com.urbanairship.json.JsonValue.class
            kotlin.reflect.d r0 = kotlin.jvm.internal.n0.b(r0)
            boolean r0 = kotlin.jvm.internal.Intrinsics.a(r4, r0)
            if (r0 == 0) goto L_0x01c1
            com.urbanairship.json.JsonValue r0 = r3.toJsonValue()
            if (r0 == 0) goto L_0x01b9
            java.lang.String r0 = (java.lang.String) r0
        L_0x01af:
            com.urbanairship.contacts.ChannelType r0 = com.urbanairship.contacts.ChannelType.valueOf(r0)
            r7 = r16
            r7.<init>(r2, r0)
            return
        L_0x01b9:
            r7 = r16
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            r0.<init>(r15)
            throw r0
        L_0x01c1:
            r7 = r16
            com.urbanairship.json.JsonException r0 = new com.urbanairship.json.JsonException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r9)
            java.lang.String r1 = r1.getSimpleName()
            r2.append(r1)
            r2.append(r8)
            r2.append(r6)
            r2.append(r5)
            java.lang.String r1 = r2.toString()
            r0.<init>(r1)
            throw r0
        L_0x01e5:
            r7 = r16
            com.urbanairship.json.JsonException r0 = new com.urbanairship.json.JsonException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r4)
            r1.append(r6)
            r1.append(r5)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L_0x01ff:
            r7 = r16
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            r0.<init>(r15)
            throw r0
        L_0x0207:
            r7 = r16
            com.urbanairship.json.JsonException r0 = new com.urbanairship.json.JsonException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r9)
            java.lang.String r1 = r1.getSimpleName()
            r2.append(r1)
            r2.append(r8)
            r2.append(r3)
            r2.append(r5)
            java.lang.String r1 = r2.toString()
            r0.<init>(r1)
            throw r0
        L_0x022b:
            r7 = r16
            com.urbanairship.json.JsonException r0 = new com.urbanairship.json.JsonException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r4)
            r1.append(r3)
            r1.append(r5)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.urbanairship.contacts.AssociatedChannel.<init>(com.urbanairship.json.JsonValue):void");
    }
}
