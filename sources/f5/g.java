package f5;

import java.io.Closeable;
import java.io.IOException;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00060\u0001j\u0002`\u0002J\b\u0010\u0003\u001a\u00020\u0000H&J\b\u0010\u0004\u001a\u00020\u0000H&J\b\u0010\u0005\u001a\u00020\u0000H&J\b\u0010\u0006\u001a\u00020\u0000H&J\u0010\u0010\t\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0007H&J\u0010\u0010\u000b\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u0007H&J\b\u0010\f\u001a\u00020\u0000H&J\u0010\u0010\u000e\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\rH&J\u0010\u0010\u0010\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u000fH&J\u0010\u0010\u0012\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u0011H&J\u0010\u0010\u0014\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u0013H&J\u0010\u0010\u0016\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u0015H&¨\u0006\u0017"}, d2 = {"Lf5/g;", "Ljava/io/Closeable;", "Lokio/Closeable;", "i", "h", "f", "j", "", "name", "i0", "value", "s0", "R0", "", "M", "", "w", "", "s", "", "r", "Lf5/e;", "I0", "apollo-api"}, k = 1, mv = {1, 5, 1})
public interface g extends Closeable {
    @NotNull
    g I0(@NotNull e eVar) throws IOException;

    @NotNull
    g M(boolean z10) throws IOException;

    @NotNull
    g R0() throws IOException;

    @NotNull
    g f() throws IOException;

    @NotNull
    g h() throws IOException;

    @NotNull
    g i() throws IOException;

    @NotNull
    g i0(@NotNull String str) throws IOException;

    @NotNull
    g j() throws IOException;

    @NotNull
    g r(long j10) throws IOException;

    @NotNull
    g s(int i10) throws IOException;

    @NotNull
    g s0(@NotNull String str) throws IOException;

    @NotNull
    g w(double d10) throws IOException;
}
