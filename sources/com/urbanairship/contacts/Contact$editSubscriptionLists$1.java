package com.urbanairship.contacts;

import com.urbanairship.UALog;
import com.urbanairship.contacts.ContactOperation;
import com.urbanairship.util.Clock;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0016\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0014¨\u0006\u0007"}, d2 = {"com/urbanairship/contacts/Contact$editSubscriptionLists$1", "Lcom/urbanairship/contacts/ScopedSubscriptionListEditor;", "", "Lcom/urbanairship/contacts/ScopedSubscriptionListMutation;", "mutations", "", "a", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1})
public final class Contact$editSubscriptionLists$1 extends ScopedSubscriptionListEditor {

    /* renamed from: c  reason: collision with root package name */
    final /* synthetic */ Contact f37021c;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    Contact$editSubscriptionLists$1(Contact contact, Clock clock) {
        super(clock);
        this.f37021c = contact;
    }

    /* access modifiers changed from: protected */
    public void a(@NotNull List<? extends ScopedSubscriptionListMutation> list) {
        if (!ContactKt.a(this.f37021c.f36986f)) {
            UALog.w("Contact - Ignoring subscription list edits while contacts and/or tags and attributes are disabled.", new Object[0]);
        } else if (!list.isEmpty()) {
            this.f37021c.f36991k.addOperation$urbanairship_core_release(new ContactOperation.Update((List) null, (List) null, list, 3, (DefaultConstructorMarker) null));
        }
    }
}
