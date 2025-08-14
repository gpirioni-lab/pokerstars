package com.urbanairship.channel;

import com.urbanairship.actions.FetchDeviceInfoAction;
import com.urbanairship.json.JsonExtensionsKt;
import com.urbanairship.json.JsonSerializable;
import com.urbanairship.json.JsonValue;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import sk.y;

@Metadata(bv = {}, d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\b\u0018\u0000  2\u00020\u0001:\u0001\u000eBO\u0012\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f\u0012\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\f\u0012\u0010\b\u0002\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\f\u0012\u0010\b\u0002\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\f¢\u0006\u0004\b\u001b\u0010\u001cB\u0011\b\u0016\u0012\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001b\u0010\u001fJ\b\u0010\u0003\u001a\u00020\u0002H\u0016J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\t\u0010\u0007\u001a\u00020\u0006HÖ\u0001J\u0013\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003R\u001f\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001f\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u000f\u001a\u0004\b\u000e\u0010\u0011R\u001f\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u000f\u001a\u0004\b\u0017\u0010\u0011R\u001f\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u000f\u001a\u0004\b\u0014\u0010\u0011¨\u0006!"}, d2 = {"Lcom/urbanairship/channel/a;", "Lcom/urbanairship/json/JsonSerializable;", "Lcom/urbanairship/json/JsonValue;", "toJsonValue", "", "toString", "", "hashCode", "", "other", "", "equals", "", "Lcom/urbanairship/channel/TagGroupsMutation;", "a", "Ljava/util/List;", "d", "()Ljava/util/List;", "tags", "Lcom/urbanairship/channel/AttributeMutation;", "b", "attributes", "Lcom/urbanairship/channel/SubscriptionListMutation;", "c", "subscriptions", "Lcom/urbanairship/channel/LiveUpdateMutation;", "liveUpdates", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "Lcom/urbanairship/json/JsonMap;", "json", "(Lcom/urbanairship/json/JsonMap;)V", "e", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1})
final class a implements JsonSerializable {
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private static final C0650a f36945e = new C0650a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private final List<TagGroupsMutation> f36946a;

    /* renamed from: b  reason: collision with root package name */
    private final List<AttributeMutation> f36947b;

    /* renamed from: c  reason: collision with root package name */
    private final List<SubscriptionListMutation> f36948c;

    /* renamed from: d  reason: collision with root package name */
    private final List<LiveUpdateMutation> f36949d;

    @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004¨\u0006\n"}, d2 = {"Lcom/urbanairship/channel/a$a;", "", "", "ATTRIBUTES", "Ljava/lang/String;", "LIVE_UPDATES", "SUBSCRIPTION_LISTS", "TAGS", "<init>", "()V", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1})
    /* renamed from: com.urbanairship.channel.a$a  reason: collision with other inner class name */
    private static final class C0650a {
        private C0650a() {
        }

        public /* synthetic */ C0650a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public a() {
        this((List) null, (List) null, (List) null, (List) null, 15, (DefaultConstructorMarker) null);
    }

    public a(List<? extends TagGroupsMutation> list, List<? extends AttributeMutation> list2, List<? extends SubscriptionListMutation> list3, List<? extends LiveUpdateMutation> list4) {
        this.f36946a = list;
        this.f36947b = list2;
        this.f36948c = list3;
        this.f36949d = list4;
    }

    public final List<AttributeMutation> a() {
        return this.f36947b;
    }

    public final List<LiveUpdateMutation> b() {
        return this.f36949d;
    }

    public final List<SubscriptionListMutation> c() {
        return this.f36948c;
    }

    public final List<TagGroupsMutation> d() {
        return this.f36946a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.a(this.f36946a, aVar.f36946a) && Intrinsics.a(this.f36947b, aVar.f36947b) && Intrinsics.a(this.f36948c, aVar.f36948c) && Intrinsics.a(this.f36949d, aVar.f36949d);
    }

    public int hashCode() {
        List<TagGroupsMutation> list = this.f36946a;
        int i10 = 0;
        int hashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<AttributeMutation> list2 = this.f36947b;
        int hashCode2 = (hashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<SubscriptionListMutation> list3 = this.f36948c;
        int hashCode3 = (hashCode2 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<LiveUpdateMutation> list4 = this.f36949d;
        if (list4 != null) {
            i10 = list4.hashCode();
        }
        return hashCode3 + i10;
    }

    @NotNull
    public JsonValue toJsonValue() {
        return JsonExtensionsKt.jsonMapOf(y.a(FetchDeviceInfoAction.TAGS_KEY, this.f36946a), y.a("attributes", this.f36947b), y.a("subscription_lists", this.f36948c), y.a("live_updates", this.f36949d)).toJsonValue();
    }

    @NotNull
    public String toString() {
        return "AudienceUpdate(tags=" + this.f36946a + ", attributes=" + this.f36947b + ", subscriptions=" + this.f36948c + ", liveUpdates=" + this.f36949d + ')';
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(List list, List list2, List list3, List list4, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : list, (i10 & 2) != 0 ? null : list2, (i10 & 4) != 0 ? null : list3, (i10 & 8) != 0 ? null : list4);
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public a(@org.jetbrains.annotations.NotNull com.urbanairship.json.JsonMap r8) {
        /*
            r7 = this;
            java.lang.String r0 = "tags"
            com.urbanairship.json.JsonValue r0 = r8.get(r0)
            r1 = 10
            r2 = 0
            if (r0 == 0) goto L_0x0032
            com.urbanairship.json.JsonList r0 = r0.optList()
            if (r0 == 0) goto L_0x0032
            java.util.ArrayList r3 = new java.util.ArrayList
            int r4 = kotlin.collections.s.u(r0, r1)
            r3.<init>(r4)
            java.util.Iterator r0 = r0.iterator()
        L_0x001e:
            boolean r4 = r0.hasNext()
            if (r4 == 0) goto L_0x0033
            java.lang.Object r4 = r0.next()
            com.urbanairship.json.JsonValue r4 = (com.urbanairship.json.JsonValue) r4
            com.urbanairship.channel.TagGroupsMutation r4 = com.urbanairship.channel.TagGroupsMutation.fromJsonValue(r4)
            r3.add(r4)
            goto L_0x001e
        L_0x0032:
            r3 = r2
        L_0x0033:
            java.lang.String r0 = "attributes"
            com.urbanairship.json.JsonValue r0 = r8.get(r0)
            if (r0 == 0) goto L_0x0062
            com.urbanairship.json.JsonList r0 = r0.optList()
            if (r0 == 0) goto L_0x0062
            java.util.ArrayList r4 = new java.util.ArrayList
            int r5 = kotlin.collections.s.u(r0, r1)
            r4.<init>(r5)
            java.util.Iterator r0 = r0.iterator()
        L_0x004e:
            boolean r5 = r0.hasNext()
            if (r5 == 0) goto L_0x0063
            java.lang.Object r5 = r0.next()
            com.urbanairship.json.JsonValue r5 = (com.urbanairship.json.JsonValue) r5
            com.urbanairship.channel.AttributeMutation r5 = com.urbanairship.channel.AttributeMutation.a(r5)
            r4.add(r5)
            goto L_0x004e
        L_0x0062:
            r4 = r2
        L_0x0063:
            java.lang.String r0 = "subscription_lists"
            com.urbanairship.json.JsonValue r0 = r8.get(r0)
            if (r0 == 0) goto L_0x0092
            com.urbanairship.json.JsonList r0 = r0.optList()
            if (r0 == 0) goto L_0x0092
            java.util.ArrayList r5 = new java.util.ArrayList
            int r6 = kotlin.collections.s.u(r0, r1)
            r5.<init>(r6)
            java.util.Iterator r0 = r0.iterator()
        L_0x007e:
            boolean r6 = r0.hasNext()
            if (r6 == 0) goto L_0x0093
            java.lang.Object r6 = r0.next()
            com.urbanairship.json.JsonValue r6 = (com.urbanairship.json.JsonValue) r6
            com.urbanairship.channel.SubscriptionListMutation r6 = com.urbanairship.channel.SubscriptionListMutation.fromJsonValue(r6)
            r5.add(r6)
            goto L_0x007e
        L_0x0092:
            r5 = r2
        L_0x0093:
            java.lang.String r0 = "live_updates"
            com.urbanairship.json.JsonValue r8 = r8.get(r0)
            if (r8 == 0) goto L_0x00c8
            com.urbanairship.json.JsonList r8 = r8.optList()
            if (r8 == 0) goto L_0x00c8
            java.util.ArrayList r2 = new java.util.ArrayList
            int r0 = kotlin.collections.s.u(r8, r1)
            r2.<init>(r0)
            java.util.Iterator r8 = r8.iterator()
        L_0x00ae:
            boolean r0 = r8.hasNext()
            if (r0 == 0) goto L_0x00c8
            java.lang.Object r0 = r8.next()
            com.urbanairship.json.JsonValue r0 = (com.urbanairship.json.JsonValue) r0
            com.urbanairship.channel.LiveUpdateMutation$Companion r1 = com.urbanairship.channel.LiveUpdateMutation.Companion
            com.urbanairship.json.JsonMap r0 = r0.requireMap()
            com.urbanairship.channel.LiveUpdateMutation r0 = r1.fromJson(r0)
            r2.add(r0)
            goto L_0x00ae
        L_0x00c8:
            r7.<init>(r3, r4, r5, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.urbanairship.channel.a.<init>(com.urbanairship.json.JsonMap):void");
    }
}
