package com.urbanairship.contacts;

import com.urbanairship.UALog;
import com.urbanairship.channel.TagGroupsEditor;
import com.urbanairship.channel.TagGroupsMutation;
import com.urbanairship.contacts.ContactOperation;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0016\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0014¨\u0006\u0007"}, d2 = {"com/urbanairship/contacts/Contact$editTagGroups$1", "Lcom/urbanairship/channel/TagGroupsEditor;", "", "Lcom/urbanairship/channel/TagGroupsMutation;", "collapsedMutations", "", "b", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1})
public final class Contact$editTagGroups$1 extends TagGroupsEditor {

    /* renamed from: b  reason: collision with root package name */
    final /* synthetic */ Contact f37022b;

    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
    static final class a extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        public static final a f37023l = new a();

        a() {
            super(0);
        }

        @NotNull
        public final String invoke() {
            return "Ignoring contact tag edits while contacts and/or tags and attributes are disabled.";
        }
    }

    Contact$editTagGroups$1(Contact contact) {
        this.f37022b = contact;
    }

    /* access modifiers changed from: protected */
    public void b(@NotNull List<? extends TagGroupsMutation> list) {
        super.b(list);
        if (!ContactKt.a(this.f37022b.f36986f)) {
            UALog.w$default((Throwable) null, a.f37023l, 1, (Object) null);
        } else if (!list.isEmpty()) {
            this.f37022b.f36991k.addOperation$urbanairship_core_release(new ContactOperation.Update(list, (List) null, (List) null, 6, (DefaultConstructorMarker) null));
        }
    }
}
