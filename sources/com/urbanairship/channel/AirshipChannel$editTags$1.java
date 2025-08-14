package com.urbanairship.channel;

import com.urbanairship.UALog;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J,\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0014¨\u0006\n"}, d2 = {"com/urbanairship/channel/AirshipChannel$editTags$1", "Lcom/urbanairship/channel/TagEditor;", "", "clear", "", "", "tagsToAdd", "tagsToRemove", "", "a", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1})
public final class AirshipChannel$editTags$1 extends TagEditor {

    /* renamed from: d  reason: collision with root package name */
    final /* synthetic */ AirshipChannel f36788d;

    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
    static final class a extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        public static final a f36789l = new a();

        a() {
            super(0);
        }

        @NotNull
        public final String invoke() {
            return "AirshipChannel - Unable to apply tag group edits when opted out of tags and attributes.";
        }
    }

    AirshipChannel$editTags$1(AirshipChannel airshipChannel) {
        this.f36788d = airshipChannel;
    }

    /* access modifiers changed from: protected */
    public void a(boolean z10, @NotNull Set<String> set, @NotNull Set<String> set2) {
        Set set3;
        ReentrantLock access$getTagLock$p = this.f36788d.f36737o;
        AirshipChannel airshipChannel = this.f36788d;
        access$getTagLock$p.lock();
        try {
            if (!airshipChannel.f36728f.isEnabled(32)) {
                UALog.w$default((Throwable) null, a.f36789l, 1, (Object) null);
                return;
            }
            if (z10) {
                set3 = new LinkedHashSet();
            } else {
                set3 = z.W0(airshipChannel.getTags());
            }
            set3.addAll(set);
            set3.removeAll(set2);
            airshipChannel.setTags(set3);
            Unit unit = Unit.f39065a;
            access$getTagLock$p.unlock();
        } finally {
            access$getTagLock$p.unlock();
        }
    }
}
