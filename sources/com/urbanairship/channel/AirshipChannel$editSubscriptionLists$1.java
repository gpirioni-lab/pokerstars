package com.urbanairship.channel;

import com.urbanairship.UALog;
import com.urbanairship.util.Clock;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0016\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0014¨\u0006\u0007"}, d2 = {"com/urbanairship/channel/AirshipChannel$editSubscriptionLists$1", "Lcom/urbanairship/channel/SubscriptionListEditor;", "", "Lcom/urbanairship/channel/SubscriptionListMutation;", "collapsedMutations", "", "a", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1})
public final class AirshipChannel$editSubscriptionLists$1 extends SubscriptionListEditor {

    /* renamed from: c  reason: collision with root package name */
    final /* synthetic */ AirshipChannel f36783c;

    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
    static final class a extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        public static final a f36784l = new a();

        a() {
            super(0);
        }

        @NotNull
        public final String invoke() {
            return "AirshipChannel - Unable to apply subscription list edits when opted out of tags and attributes.";
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    AirshipChannel$editSubscriptionLists$1(AirshipChannel airshipChannel, Clock clock) {
        super(clock);
        this.f36783c = airshipChannel;
    }

    /* access modifiers changed from: protected */
    public void a(@NotNull List<? extends SubscriptionListMutation> list) {
        if (!this.f36783c.f36728f.isEnabled(32)) {
            UALog.w$default((Throwable) null, a.f36784l, 1, (Object) null);
        } else if (!list.isEmpty()) {
            ChannelBatchUpdateManager.addUpdate$urbanairship_core_release$default(this.f36783c.f36731i, (List) null, (List) null, list, (List) null, 11, (Object) null);
            this.f36783c.updateRegistration();
        }
    }
}
