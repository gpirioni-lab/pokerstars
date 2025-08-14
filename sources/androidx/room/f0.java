package androidx.room;

import androidx.annotation.RequiresApi;
import androidx.room.m0;
import c3.j;
import c3.k;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u001f\u0012\u0006\u0010\u000b\u001a\u00020\u0001\u0012\u0006\u0010\u000f\u001a\u00020\f\u0012\u0006\u0010\u0013\u001a\u00020\u0010¢\u0006\u0004\b\u001e\u0010\u001fJ\t\u0010\u0004\u001a\u00020\u0003H\u0001J\u0011\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0001R\u001a\u0010\u000b\u001a\u00020\u00018\u0016X\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\nR\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0017\u001a\u0004\u0018\u00010\u00148\u0016X\u0005¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u001b\u001a\u00020\u00188VX\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001d\u001a\u00020\u00188VX\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001a¨\u0006 "}, d2 = {"Landroidx/room/f0;", "Lc3/k;", "Landroidx/room/i;", "", "close", "", "enabled", "setWriteAheadLoggingEnabled", "a", "Lc3/k;", "()Lc3/k;", "delegate", "Ljava/util/concurrent/Executor;", "b", "Ljava/util/concurrent/Executor;", "queryCallbackExecutor", "Landroidx/room/m0$g;", "c", "Landroidx/room/m0$g;", "queryCallback", "", "getDatabaseName", "()Ljava/lang/String;", "databaseName", "Lc3/j;", "getWritableDatabase", "()Lc3/j;", "writableDatabase", "getReadableDatabase", "readableDatabase", "<init>", "(Lc3/k;Ljava/util/concurrent/Executor;Landroidx/room/m0$g;)V", "room-runtime_release"}, k = 1, mv = {1, 7, 1})
public final class f0 implements k, i {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final k f6614a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final Executor f6615b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final m0.g f6616c;

    public f0(@NotNull k kVar, @NotNull Executor executor, @NotNull m0.g gVar) {
        this.f6614a = kVar;
        this.f6615b = executor;
        this.f6616c = gVar;
    }

    @NotNull
    public k a() {
        return this.f6614a;
    }

    public void close() {
        this.f6614a.close();
    }

    public String getDatabaseName() {
        return this.f6614a.getDatabaseName();
    }

    @NotNull
    public j getReadableDatabase() {
        return new e0(a().getReadableDatabase(), this.f6615b, this.f6616c);
    }

    @NotNull
    public j getWritableDatabase() {
        return new e0(a().getWritableDatabase(), this.f6615b, this.f6616c);
    }

    @RequiresApi
    public void setWriteAheadLoggingEnabled(boolean z10) {
        this.f6614a.setWriteAheadLoggingEnabled(z10);
    }
}
