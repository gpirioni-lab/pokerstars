package com.urbanairship.audience;

import com.urbanairship.channel.AttributeMutation;
import com.urbanairship.channel.SubscriptionListMutation;
import com.urbanairship.channel.TagGroupsMutation;
import com.urbanairship.contacts.ScopedSubscriptionListMutation;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0001\u0002\u0005\u0006¨\u0006\u0007"}, d2 = {"Lcom/urbanairship/audience/AudienceOverrides;", "", "()V", "Channel", "Contact", "Lcom/urbanairship/audience/AudienceOverrides$Channel;", "Lcom/urbanairship/audience/AudienceOverrides$Contact;", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public abstract class AudienceOverrides {

    @Metadata(bv = {}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\b\u0018\u00002\u00020\u0001B=\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0011\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002HÆ\u0003J\u0011\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0002HÆ\u0003J\u0011\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0002HÆ\u0003J?\u0010\f\u001a\u00020\u00002\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00022\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0002HÆ\u0001J\t\u0010\u000e\u001a\u00020\rHÖ\u0001J\t\u0010\u0010\u001a\u00020\u000fHÖ\u0001J\u0013\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003R\u001f\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001f\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0016\u001a\u0004\b\u001a\u0010\u0018R\u001f\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u001c\u0010\u0018¨\u0006\u001f"}, d2 = {"Lcom/urbanairship/audience/AudienceOverrides$Channel;", "Lcom/urbanairship/audience/AudienceOverrides;", "", "Lcom/urbanairship/channel/TagGroupsMutation;", "component1", "Lcom/urbanairship/channel/AttributeMutation;", "component2", "Lcom/urbanairship/channel/SubscriptionListMutation;", "component3", "tags", "attributes", "subscriptions", "copy", "", "toString", "", "hashCode", "", "other", "", "equals", "a", "Ljava/util/List;", "getTags", "()Ljava/util/List;", "b", "getAttributes", "c", "getSubscriptions", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class Channel extends AudienceOverrides {

        /* renamed from: a  reason: collision with root package name */
        private final List<TagGroupsMutation> f36587a;

        /* renamed from: b  reason: collision with root package name */
        private final List<AttributeMutation> f36588b;

        /* renamed from: c  reason: collision with root package name */
        private final List<SubscriptionListMutation> f36589c;

        public Channel() {
            this((List) null, (List) null, (List) null, 7, (DefaultConstructorMarker) null);
        }

        /* JADX INFO: this call moved to the top of the method (can break code semantics) */
        public /* synthetic */ Channel(List list, List list2, List list3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? null : list, (i10 & 2) != 0 ? null : list2, (i10 & 4) != 0 ? null : list3);
        }

        public static /* synthetic */ Channel copy$default(Channel channel, List<TagGroupsMutation> list, List<AttributeMutation> list2, List<SubscriptionListMutation> list3, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                list = channel.f36587a;
            }
            if ((i10 & 2) != 0) {
                list2 = channel.f36588b;
            }
            if ((i10 & 4) != 0) {
                list3 = channel.f36589c;
            }
            return channel.copy(list, list2, list3);
        }

        public final List<TagGroupsMutation> component1() {
            return this.f36587a;
        }

        public final List<AttributeMutation> component2() {
            return this.f36588b;
        }

        public final List<SubscriptionListMutation> component3() {
            return this.f36589c;
        }

        @NotNull
        public final Channel copy(List<? extends TagGroupsMutation> list, List<? extends AttributeMutation> list2, List<? extends SubscriptionListMutation> list3) {
            return new Channel(list, list2, list3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Channel)) {
                return false;
            }
            Channel channel = (Channel) obj;
            return Intrinsics.a(this.f36587a, channel.f36587a) && Intrinsics.a(this.f36588b, channel.f36588b) && Intrinsics.a(this.f36589c, channel.f36589c);
        }

        public final List<AttributeMutation> getAttributes() {
            return this.f36588b;
        }

        public final List<SubscriptionListMutation> getSubscriptions() {
            return this.f36589c;
        }

        public final List<TagGroupsMutation> getTags() {
            return this.f36587a;
        }

        public int hashCode() {
            List<TagGroupsMutation> list = this.f36587a;
            int i10 = 0;
            int hashCode = (list == null ? 0 : list.hashCode()) * 31;
            List<AttributeMutation> list2 = this.f36588b;
            int hashCode2 = (hashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
            List<SubscriptionListMutation> list3 = this.f36589c;
            if (list3 != null) {
                i10 = list3.hashCode();
            }
            return hashCode2 + i10;
        }

        @NotNull
        public String toString() {
            return "Channel(tags=" + this.f36587a + ", attributes=" + this.f36588b + ", subscriptions=" + this.f36589c + ')';
        }

        public Channel(List<? extends TagGroupsMutation> list, List<? extends AttributeMutation> list2, List<? extends SubscriptionListMutation> list3) {
            super((DefaultConstructorMarker) null);
            this.f36587a = list;
            this.f36588b = list2;
            this.f36589c = list3;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\b\u0018\u00002\u00020\u0001B=\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0011\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002HÆ\u0003J\u0011\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0002HÆ\u0003J\u0011\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0002HÆ\u0003J?\u0010\f\u001a\u00020\u00002\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00022\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0002HÆ\u0001J\t\u0010\u000e\u001a\u00020\rHÖ\u0001J\t\u0010\u0010\u001a\u00020\u000fHÖ\u0001J\u0013\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003R\u001f\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001f\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0016\u001a\u0004\b\u001a\u0010\u0018R\u001f\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u001c\u0010\u0018¨\u0006\u001f"}, d2 = {"Lcom/urbanairship/audience/AudienceOverrides$Contact;", "Lcom/urbanairship/audience/AudienceOverrides;", "", "Lcom/urbanairship/channel/TagGroupsMutation;", "component1", "Lcom/urbanairship/channel/AttributeMutation;", "component2", "Lcom/urbanairship/contacts/ScopedSubscriptionListMutation;", "component3", "tags", "attributes", "subscriptions", "copy", "", "toString", "", "hashCode", "", "other", "", "equals", "a", "Ljava/util/List;", "getTags", "()Ljava/util/List;", "b", "getAttributes", "c", "getSubscriptions", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class Contact extends AudienceOverrides {

        /* renamed from: a  reason: collision with root package name */
        private final List<TagGroupsMutation> f36590a;

        /* renamed from: b  reason: collision with root package name */
        private final List<AttributeMutation> f36591b;

        /* renamed from: c  reason: collision with root package name */
        private final List<ScopedSubscriptionListMutation> f36592c;

        public Contact() {
            this((List) null, (List) null, (List) null, 7, (DefaultConstructorMarker) null);
        }

        /* JADX INFO: this call moved to the top of the method (can break code semantics) */
        public /* synthetic */ Contact(List list, List list2, List list3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? null : list, (i10 & 2) != 0 ? null : list2, (i10 & 4) != 0 ? null : list3);
        }

        public static /* synthetic */ Contact copy$default(Contact contact, List<TagGroupsMutation> list, List<AttributeMutation> list2, List<ScopedSubscriptionListMutation> list3, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                list = contact.f36590a;
            }
            if ((i10 & 2) != 0) {
                list2 = contact.f36591b;
            }
            if ((i10 & 4) != 0) {
                list3 = contact.f36592c;
            }
            return contact.copy(list, list2, list3);
        }

        public final List<TagGroupsMutation> component1() {
            return this.f36590a;
        }

        public final List<AttributeMutation> component2() {
            return this.f36591b;
        }

        public final List<ScopedSubscriptionListMutation> component3() {
            return this.f36592c;
        }

        @NotNull
        public final Contact copy(List<? extends TagGroupsMutation> list, List<? extends AttributeMutation> list2, List<? extends ScopedSubscriptionListMutation> list3) {
            return new Contact(list, list2, list3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Contact)) {
                return false;
            }
            Contact contact = (Contact) obj;
            return Intrinsics.a(this.f36590a, contact.f36590a) && Intrinsics.a(this.f36591b, contact.f36591b) && Intrinsics.a(this.f36592c, contact.f36592c);
        }

        public final List<AttributeMutation> getAttributes() {
            return this.f36591b;
        }

        public final List<ScopedSubscriptionListMutation> getSubscriptions() {
            return this.f36592c;
        }

        public final List<TagGroupsMutation> getTags() {
            return this.f36590a;
        }

        public int hashCode() {
            List<TagGroupsMutation> list = this.f36590a;
            int i10 = 0;
            int hashCode = (list == null ? 0 : list.hashCode()) * 31;
            List<AttributeMutation> list2 = this.f36591b;
            int hashCode2 = (hashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
            List<ScopedSubscriptionListMutation> list3 = this.f36592c;
            if (list3 != null) {
                i10 = list3.hashCode();
            }
            return hashCode2 + i10;
        }

        @NotNull
        public String toString() {
            return "Contact(tags=" + this.f36590a + ", attributes=" + this.f36591b + ", subscriptions=" + this.f36592c + ')';
        }

        public Contact(List<? extends TagGroupsMutation> list, List<? extends AttributeMutation> list2, List<? extends ScopedSubscriptionListMutation> list3) {
            super((DefaultConstructorMarker) null);
            this.f36590a = list;
            this.f36591b = list2;
            this.f36592c = list3;
        }
    }

    private AudienceOverrides() {
    }

    public /* synthetic */ AudienceOverrides(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
