package com.urbanairship.contacts;

import androidx.core.util.c;
import com.urbanairship.json.JsonValue;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\"\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u00020\u0001Bq\u0012\u001a\b\u0002\u0010\u000f\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\n0\t\u0012\u0014\b\u0002\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00100\t\u0012\u001a\b\u0002\u0010\u0017\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\n0\t\u0012\u000e\b\u0002\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018\u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b$\u0010%J\u0013\u0010\u0004\u001a\u00020\u00032\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0002J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016R)\u0010\u000f\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\n0\t8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR#\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00100\t8\u0006¢\u0006\f\n\u0004\b\u0011\u0010\f\u001a\u0004\b\u0012\u0010\u000eR)\u0010\u0017\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\n0\t8\u0006¢\u0006\f\n\u0004\b\u0015\u0010\f\u001a\u0004\b\u0016\u0010\u000eR\u001d\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00190\u00188\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010#\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"¨\u0006&"}, d2 = {"Lcom/urbanairship/contacts/ConflictEvent;", "", "other", "", "equals", "", "hashCode", "", "toString", "", "", "a", "Ljava/util/Map;", "getTagGroups", "()Ljava/util/Map;", "tagGroups", "Lcom/urbanairship/json/JsonValue;", "b", "getAttributes", "attributes", "Lcom/urbanairship/contacts/Scope;", "c", "getSubscriptionLists", "subscriptionLists", "", "Lcom/urbanairship/contacts/AssociatedChannel;", "d", "Ljava/util/List;", "getAssociatedChannels", "()Ljava/util/List;", "associatedChannels", "e", "Ljava/lang/String;", "getConflictingNameUserId", "()Ljava/lang/String;", "conflictingNameUserId", "<init>", "(Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/List;Ljava/lang/String;)V", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1})
public final class ConflictEvent {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final Map<String, Set<String>> f36976a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final Map<String, JsonValue> f36977b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final Map<String, Set<Scope>> f36978c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final List<AssociatedChannel> f36979d;

    /* renamed from: e  reason: collision with root package name */
    private final String f36980e;

    public ConflictEvent() {
        this((Map) null, (Map) null, (Map) null, (List) null, (String) null, 31, (DefaultConstructorMarker) null);
    }

    public ConflictEvent(@NotNull Map<String, ? extends Set<String>> map, @NotNull Map<String, ? extends JsonValue> map2, @NotNull Map<String, ? extends Set<? extends Scope>> map3, @NotNull List<AssociatedChannel> list, String str) {
        this.f36976a = map;
        this.f36977b = map2;
        this.f36978c = map3;
        this.f36979d = list;
        this.f36980e = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ConflictEvent)) {
            return false;
        }
        ConflictEvent conflictEvent = (ConflictEvent) obj;
        if (Intrinsics.a(this.f36976a, conflictEvent.f36976a) && Intrinsics.a(this.f36977b, conflictEvent.f36977b) && Intrinsics.a(this.f36978c, conflictEvent.f36978c) && Intrinsics.a(this.f36979d, conflictEvent.f36979d) && Intrinsics.a(this.f36980e, conflictEvent.f36980e)) {
            return true;
        }
        return false;
    }

    @NotNull
    public final List<AssociatedChannel> getAssociatedChannels() {
        return this.f36979d;
    }

    @NotNull
    public final Map<String, JsonValue> getAttributes() {
        return this.f36977b;
    }

    public final String getConflictingNameUserId() {
        return this.f36980e;
    }

    @NotNull
    public final Map<String, Set<Scope>> getSubscriptionLists() {
        return this.f36978c;
    }

    @NotNull
    public final Map<String, Set<String>> getTagGroups() {
        return this.f36976a;
    }

    public int hashCode() {
        return c.b(this.f36976a, this.f36977b, this.f36978c, this.f36979d, this.f36980e);
    }

    @NotNull
    public String toString() {
        return "ConflictEvent(tagGroups=" + this.f36976a + ", attributes=" + this.f36977b + ", subscriptionLists=" + this.f36978c + ", associatedChannels=" + this.f36979d + ", conflictingNameUserId=" + this.f36980e + ')';
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ ConflictEvent(java.util.Map r4, java.util.Map r5, java.util.Map r6, java.util.List r7, java.lang.String r8, int r9, kotlin.jvm.internal.DefaultConstructorMarker r10) {
        /*
            r3 = this;
            r10 = r9 & 1
            if (r10 == 0) goto L_0x0008
            java.util.Map r4 = kotlin.collections.n0.i()
        L_0x0008:
            r10 = r9 & 2
            if (r10 == 0) goto L_0x0010
            java.util.Map r5 = kotlin.collections.n0.i()
        L_0x0010:
            r10 = r5
            r5 = r9 & 4
            if (r5 == 0) goto L_0x0019
            java.util.Map r6 = kotlin.collections.n0.i()
        L_0x0019:
            r0 = r6
            r5 = r9 & 8
            if (r5 == 0) goto L_0x0022
            java.util.List r7 = kotlin.collections.r.j()
        L_0x0022:
            r1 = r7
            r5 = r9 & 16
            if (r5 == 0) goto L_0x0028
            r8 = 0
        L_0x0028:
            r2 = r8
            r5 = r3
            r6 = r4
            r7 = r10
            r8 = r0
            r9 = r1
            r10 = r2
            r5.<init>(r6, r7, r8, r9, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.urbanairship.contacts.ConflictEvent.<init>(java.util.Map, java.util.Map, java.util.Map, java.util.List, java.lang.String, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
