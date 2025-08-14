package androidx.room;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¨\u0006\u0007"}, d2 = {"Landroidx/room/n0;", "", "", "hash", "a", "<init>", "()V", "room-common"}, k = 1, mv = {1, 7, 1})
public final class n0 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final n0 f6677a = new n0();

    private n0() {
    }

    @NotNull
    public static final String a(@NotNull String str) {
        return "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '" + str + "')";
    }
}
