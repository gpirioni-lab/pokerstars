package com.urbanairship.channel;

import com.sumsub.sentry.Device;
import com.urbanairship.UALog;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0014J\u0016\u0010\n\u001a\u00020\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0014¨\u0006\u000b"}, d2 = {"com/urbanairship/channel/AirshipChannel$editTagGroups$1", "Lcom/urbanairship/channel/TagGroupsEditor;", "", "tagGroup", "", "a", "", "Lcom/urbanairship/channel/TagGroupsMutation;", "collapsedMutations", "", "b", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1})
public final class AirshipChannel$editTagGroups$1 extends TagGroupsEditor {

    /* renamed from: b  reason: collision with root package name */
    final /* synthetic */ AirshipChannel f36785b;

    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
    static final class a extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ String f36786l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(String str) {
            super(0);
            this.f36786l = str;
        }

        @NotNull
        public final String invoke() {
            return "Unable to add tags to " + this.f36786l + " tag group when `channelTagRegistrationEnabled` is true.";
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
    static final class b extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        public static final b f36787l = new b();

        b() {
            super(0);
        }

        @NotNull
        public final String invoke() {
            return "Unable to apply channel tag edits when opted out of tags and attributes.";
        }
    }

    AirshipChannel$editTagGroups$1(AirshipChannel airshipChannel) {
        this.f36785b = airshipChannel;
    }

    /* access modifiers changed from: protected */
    public boolean a(@NotNull String str) {
        if (!this.f36785b.getChannelTagRegistrationEnabled() || !Intrinsics.a(Device.F, str)) {
            return true;
        }
        UALog.e$default((Throwable) null, new a(str), 1, (Object) null);
        return false;
    }

    /* access modifiers changed from: protected */
    public void b(@NotNull List<? extends TagGroupsMutation> list) {
        if (!this.f36785b.f36728f.isEnabled(32)) {
            UALog.w$default((Throwable) null, b.f36787l, 1, (Object) null);
        } else if (!list.isEmpty()) {
            ChannelBatchUpdateManager.addUpdate$urbanairship_core_release$default(this.f36785b.f36731i, list, (List) null, (List) null, (List) null, 14, (Object) null);
            this.f36785b.updateRegistration();
        }
    }
}
