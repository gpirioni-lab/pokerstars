package okio;

import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.ReadableByteChannel;
import java.nio.charset.Charset;
import org.jetbrains.annotations.NotNull;

public interface g extends c0, ReadableByteChannel {
    long B(@NotNull h hVar) throws IOException;

    @NotNull
    String D0(@NotNull Charset charset) throws IOException;

    @NotNull
    h F0() throws IOException;

    @NotNull
    String G(long j10) throws IOException;

    boolean P(long j10, @NotNull h hVar) throws IOException;

    long Q0(@NotNull a0 a0Var) throws IOException;

    long U0() throws IOException;

    @NotNull
    InputStream V0();

    int W0(@NotNull s sVar) throws IOException;

    @NotNull
    String Z() throws IOException;

    @NotNull
    e c();

    @NotNull
    byte[] d0(long j10) throws IOException;

    void j0(long j10) throws IOException;

    @NotNull
    h n0(long j10) throws IOException;

    @NotNull
    e o();

    @NotNull
    g peek();

    @NotNull
    byte[] r0() throws IOException;

    byte readByte() throws IOException;

    void readFully(@NotNull byte[] bArr) throws IOException;

    int readInt() throws IOException;

    long readLong() throws IOException;

    short readShort() throws IOException;

    boolean request(long j10) throws IOException;

    void skip(long j10) throws IOException;

    boolean u0() throws IOException;

    long v0() throws IOException;

    long y(@NotNull h hVar) throws IOException;

    void z(@NotNull e eVar, long j10) throws IOException;
}
