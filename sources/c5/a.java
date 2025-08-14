package c5;

import kotlin.Metadata;
import okio.a0;
import okio.d0;
import okio.e;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\r\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u000e\u001a\u00020\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\t\u0010\u0003\u001a\u00020\u0002H\u0001J\t\u0010\u0004\u001a\u00020\u0002H\u0001J\t\u0010\u0006\u001a\u00020\u0005H\u0001J\u0018\u0010\u000b\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016R\u0014\u0010\u000e\u001a\u00020\u00018\u0002X\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR$\u0010\u0013\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\t8\u0006@BX\u000e¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\f\u0010\u0012¨\u0006\u0016"}, d2 = {"Lc5/a;", "Lokio/a0;", "", "close", "flush", "Lokio/d0;", "timeout", "Lokio/e;", "source", "", "byteCount", "write", "a", "Lokio/a0;", "delegate", "<set-?>", "b", "J", "()J", "bytesWritten", "<init>", "(Lokio/a0;)V", "apollo-api"}, k = 1, mv = {1, 5, 1})
final class a implements a0 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final a0 f8517a;

    /* renamed from: b  reason: collision with root package name */
    private long f8518b;

    public a(@NotNull a0 a0Var) {
        this.f8517a = a0Var;
    }

    public final long a() {
        return this.f8518b;
    }

    public void close() {
        this.f8517a.close();
    }

    public void flush() {
        this.f8517a.flush();
    }

    @NotNull
    public d0 timeout() {
        return this.f8517a.timeout();
    }

    public void write(@NotNull e eVar, long j10) {
        this.f8517a.write(eVar, j10);
        this.f8518b += j10;
    }
}
