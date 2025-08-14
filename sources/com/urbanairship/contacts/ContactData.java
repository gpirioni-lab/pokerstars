package com.urbanairship.contacts;

import com.urbanairship.json.JsonExtensionsKt;
import com.urbanairship.json.JsonSerializable;
import com.urbanairship.json.JsonValue;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import sk.y;

@Metadata(bv = {}, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0016\b\b\u0018\u0000 -2\u00020\u0001:\u0001-Bg\b\u0000\u0012\u001a\b\u0002\u0010\u000e\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00060\u0004\u0012\u0014\b\u0002\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00020\u0004\u0012\u001a\b\u0002\u0010\u0010\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u00060\u0004\u0012\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b)\u0010*B\u0011\b\u0010\u0012\u0006\u0010+\u001a\u00020\u0002¢\u0006\u0004\b)\u0010,J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\u001b\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00060\u0004HÆ\u0003J\u0015\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00020\u0004HÆ\u0003J\u001b\u0010\n\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u00060\u0004HÆ\u0003J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0003Jg\u0010\u0012\u001a\u00020\u00002\u001a\b\u0002\u0010\u000e\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00060\u00042\u0014\b\u0002\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00020\u00042\u001a\b\u0002\u0010\u0010\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u00060\u00042\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0001J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0014HÖ\u0001J\u0013\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003R)\u0010\u000e\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00060\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR#\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001b\u001a\u0004\b\u001f\u0010\u001dR)\u0010\u0010\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u00060\u00048\u0006¢\u0006\f\n\u0004\b \u0010\u001b\u001a\u0004\b!\u0010\u001dR\u001d\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0014\u0010(\u001a\u00020\u00188@X\u0004¢\u0006\u0006\u001a\u0004\b&\u0010'¨\u0006."}, d2 = {"Lcom/urbanairship/contacts/ContactData;", "Lcom/urbanairship/json/JsonSerializable;", "Lcom/urbanairship/json/JsonValue;", "toJsonValue", "", "", "", "component1", "component2", "Lcom/urbanairship/contacts/Scope;", "component3", "", "Lcom/urbanairship/contacts/AssociatedChannel;", "component4", "tagGroups", "attributes", "subscriptionLists", "associatedChannels", "copy", "toString", "", "hashCode", "", "other", "", "equals", "a", "Ljava/util/Map;", "getTagGroups", "()Ljava/util/Map;", "b", "getAttributes", "c", "getSubscriptionLists", "d", "Ljava/util/List;", "getAssociatedChannels", "()Ljava/util/List;", "isEmpty$urbanairship_core_release", "()Z", "isEmpty", "<init>", "(Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/List;)V", "jsonValue", "(Lcom/urbanairship/json/JsonValue;)V", "Companion", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1})
public final class ContactData implements JsonSerializable {
    @NotNull
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final Map<String, Set<String>> f37091a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final Map<String, JsonValue> f37092b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final Map<String, Set<Scope>> f37093c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final List<AssociatedChannel> f37094d;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/urbanairship/contacts/ContactData$Companion;", "", "()V", "ASSOCIATED_CHANNELS_KEY", "", "ATTRIBUTES_KEY", "SUBSCRIPTION_LISTS", "TAG_GROUPS_KEY", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public ContactData() {
        this((Map) null, (Map) null, (Map) null, (List) null, 15, (DefaultConstructorMarker) null);
    }

    public ContactData(@NotNull Map<String, ? extends Set<String>> map, @NotNull Map<String, ? extends JsonValue> map2, @NotNull Map<String, ? extends Set<? extends Scope>> map3, @NotNull List<AssociatedChannel> list) {
        this.f37091a = map;
        this.f37092b = map2;
        this.f37093c = map3;
        this.f37094d = list;
    }

    public static /* synthetic */ ContactData copy$default(ContactData contactData, Map<String, Set<String>> map, Map<String, JsonValue> map2, Map<String, Set<Scope>> map3, List<AssociatedChannel> list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            map = contactData.f37091a;
        }
        if ((i10 & 2) != 0) {
            map2 = contactData.f37092b;
        }
        if ((i10 & 4) != 0) {
            map3 = contactData.f37093c;
        }
        if ((i10 & 8) != 0) {
            list = contactData.f37094d;
        }
        return contactData.copy(map, map2, map3, list);
    }

    @NotNull
    public final Map<String, Set<String>> component1() {
        return this.f37091a;
    }

    @NotNull
    public final Map<String, JsonValue> component2() {
        return this.f37092b;
    }

    @NotNull
    public final Map<String, Set<Scope>> component3() {
        return this.f37093c;
    }

    @NotNull
    public final List<AssociatedChannel> component4() {
        return this.f37094d;
    }

    @NotNull
    public final ContactData copy(@NotNull Map<String, ? extends Set<String>> map, @NotNull Map<String, ? extends JsonValue> map2, @NotNull Map<String, ? extends Set<? extends Scope>> map3, @NotNull List<AssociatedChannel> list) {
        return new ContactData(map, map2, map3, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ContactData)) {
            return false;
        }
        ContactData contactData = (ContactData) obj;
        return Intrinsics.a(this.f37091a, contactData.f37091a) && Intrinsics.a(this.f37092b, contactData.f37092b) && Intrinsics.a(this.f37093c, contactData.f37093c) && Intrinsics.a(this.f37094d, contactData.f37094d);
    }

    @NotNull
    public final List<AssociatedChannel> getAssociatedChannels() {
        return this.f37094d;
    }

    @NotNull
    public final Map<String, JsonValue> getAttributes() {
        return this.f37092b;
    }

    @NotNull
    public final Map<String, Set<Scope>> getSubscriptionLists() {
        return this.f37093c;
    }

    @NotNull
    public final Map<String, Set<String>> getTagGroups() {
        return this.f37091a;
    }

    public int hashCode() {
        return (((((this.f37091a.hashCode() * 31) + this.f37092b.hashCode()) * 31) + this.f37093c.hashCode()) * 31) + this.f37094d.hashCode();
    }

    public final boolean isEmpty$urbanairship_core_release() {
        return this.f37092b.isEmpty() && this.f37091a.isEmpty() && this.f37094d.isEmpty() && this.f37093c.isEmpty();
    }

    @NotNull
    public JsonValue toJsonValue() {
        return JsonExtensionsKt.jsonMapOf(y.a("tag_groups", this.f37091a), y.a("attributes", this.f37092b), y.a("subscription_lists", this.f37093c), y.a("associated_channels", this.f37094d)).toJsonValue();
    }

    @NotNull
    public String toString() {
        return "ContactData(tagGroups=" + this.f37091a + ", attributes=" + this.f37092b + ", subscriptionLists=" + this.f37093c + ", associatedChannels=" + this.f37094d + ')';
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ContactData(Map map, Map map2, Map map3, List list, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? n0.i() : map, (i10 & 2) != 0 ? n0.i() : map2, (i10 & 4) != 0 ? n0.i() : map3, (i10 & 8) != 0 ? r.j() : list);
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public ContactData(@org.jetbrains.annotations.NotNull com.urbanairship.json.JsonValue r9) {
        /*
            r8 = this;
            com.urbanairship.json.JsonMap r0 = r9.optMap()
            java.lang.String r1 = "tag_groups"
            com.urbanairship.json.JsonValue r0 = r0.opt(r1)
            com.urbanairship.json.JsonMap r0 = r0.optMap()
            java.util.Map r0 = r0.getMap()
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            int r2 = r0.size()
            int r2 = kotlin.collections.m0.e(r2)
            r1.<init>(r2)
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r0 = r0.iterator()
        L_0x0027:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L_0x0068
            java.lang.Object r2 = r0.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r3 = r2.getKey()
            java.lang.Object r2 = r2.getValue()
            com.urbanairship.json.JsonValue r2 = (com.urbanairship.json.JsonValue) r2
            com.urbanairship.json.JsonList r2 = r2.optList()
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.Iterator r2 = r2.iterator()
        L_0x004a:
            boolean r5 = r2.hasNext()
            if (r5 == 0) goto L_0x0060
            java.lang.Object r5 = r2.next()
            com.urbanairship.json.JsonValue r5 = (com.urbanairship.json.JsonValue) r5
            java.lang.String r5 = r5.getString()
            if (r5 == 0) goto L_0x004a
            r4.add(r5)
            goto L_0x004a
        L_0x0060:
            java.util.Set r2 = kotlin.collections.z.X0(r4)
            r1.put(r3, r2)
            goto L_0x0027
        L_0x0068:
            com.urbanairship.json.JsonMap r0 = r9.optMap()
            java.lang.String r2 = "attributes"
            com.urbanairship.json.JsonValue r0 = r0.opt(r2)
            com.urbanairship.json.JsonMap r0 = r0.optMap()
            java.util.Map r0 = r0.getMap()
            com.urbanairship.json.JsonMap r2 = r9.optMap()
            java.lang.String r3 = "subscription_lists"
            com.urbanairship.json.JsonValue r2 = r2.opt(r3)
            com.urbanairship.json.JsonMap r2 = r2.optMap()
            java.util.Map r2 = r2.getMap()
            java.util.LinkedHashMap r3 = new java.util.LinkedHashMap
            int r4 = r2.size()
            int r4 = kotlin.collections.m0.e(r4)
            r3.<init>(r4)
            java.util.Set r2 = r2.entrySet()
            java.util.Iterator r2 = r2.iterator()
        L_0x00a1:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L_0x00e2
            java.lang.Object r4 = r2.next()
            java.util.Map$Entry r4 = (java.util.Map.Entry) r4
            java.lang.Object r5 = r4.getKey()
            java.lang.Object r4 = r4.getValue()
            com.urbanairship.json.JsonValue r4 = (com.urbanairship.json.JsonValue) r4
            com.urbanairship.json.JsonList r4 = r4.optList()
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            java.util.Iterator r4 = r4.iterator()
        L_0x00c4:
            boolean r7 = r4.hasNext()
            if (r7 == 0) goto L_0x00da
            java.lang.Object r7 = r4.next()
            com.urbanairship.json.JsonValue r7 = (com.urbanairship.json.JsonValue) r7
            com.urbanairship.contacts.Scope r7 = com.urbanairship.contacts.Scope.fromJson(r7)
            if (r7 == 0) goto L_0x00c4
            r6.add(r7)
            goto L_0x00c4
        L_0x00da:
            java.util.Set r4 = kotlin.collections.z.X0(r6)
            r3.put(r5, r4)
            goto L_0x00a1
        L_0x00e2:
            com.urbanairship.json.JsonMap r9 = r9.optMap()
            java.lang.String r2 = "associated_channels"
            com.urbanairship.json.JsonValue r9 = r9.opt(r2)
            com.urbanairship.json.JsonList r9 = r9.optList()
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Iterator r9 = r9.iterator()
        L_0x00f9:
            boolean r4 = r9.hasNext()
            if (r4 == 0) goto L_0x010e
            java.lang.Object r4 = r9.next()
            com.urbanairship.json.JsonValue r4 = (com.urbanairship.json.JsonValue) r4
            com.urbanairship.contacts.AssociatedChannel r5 = new com.urbanairship.contacts.AssociatedChannel
            r5.<init>(r4)
            r2.add(r5)
            goto L_0x00f9
        L_0x010e:
            r8.<init>(r1, r0, r3, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.urbanairship.contacts.ContactData.<init>(com.urbanairship.json.JsonValue):void");
    }
}
