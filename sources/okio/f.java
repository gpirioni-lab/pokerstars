package okio;

import java.io.IOException;
import java.nio.channels.WritableByteChannel;
import org.jetbrains.annotations.NotNull;

public interface f extends a0, WritableByteChannel {
    @NotNull
    f C() throws IOException;

    @NotNull
    f E0(long j10) throws IOException;

    @NotNull
    f O(@NotNull String str) throws IOException;

    @NotNull
    f O0(@NotNull h hVar) throws IOException;

    @NotNull
    f S(@NotNull String str, int i10, int i11) throws IOException;

    long T(@NotNull c0 c0Var) throws IOException;

    @NotNull
    e c();

    void flush() throws IOException;

    @NotNull
    f k0(long j10) throws IOException;

    @NotNull
    f t() throws IOException;

    @NotNull
    f write(@NotNull byte[] bArr) throws IOException;

    @NotNull
    f write(@NotNull byte[] bArr, int i10, int i11) throws IOException;

    @NotNull
    f writeByte(int i10) throws IOException;

    @NotNull
    f writeInt(int i10) throws IOException;

    @NotNull
    f writeShort(int i10) throws IOException;
}
