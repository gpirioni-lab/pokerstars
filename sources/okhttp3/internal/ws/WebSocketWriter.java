package okhttp3.internal.ws;

import java.io.Closeable;
import java.io.IOException;
import java.util.Random;
import okio.e;
import okio.f;
import okio.h;
import org.jetbrains.annotations.NotNull;

public final class WebSocketWriter implements Closeable {
    private final boolean isClient;
    private final e.a maskCursor;
    private final byte[] maskKey;
    @NotNull
    private final e messageBuffer = new e();
    private MessageDeflater messageDeflater;
    private final long minimumDeflateSize;
    private final boolean noContextTakeover;
    private final boolean perMessageDeflate;
    @NotNull
    private final Random random;
    @NotNull
    private final f sink;
    @NotNull
    private final e sinkBuffer;
    private boolean writerClosed;

    public WebSocketWriter(boolean z10, @NotNull f fVar, @NotNull Random random2, boolean z11, boolean z12, long j10) {
        byte[] bArr;
        this.isClient = z10;
        this.sink = fVar;
        this.random = random2;
        this.perMessageDeflate = z11;
        this.noContextTakeover = z12;
        this.minimumDeflateSize = j10;
        this.sinkBuffer = fVar.c();
        e.a aVar = null;
        if (z10) {
            bArr = new byte[4];
        } else {
            bArr = null;
        }
        this.maskKey = bArr;
        this.maskCursor = z10 ? new e.a() : aVar;
    }

    private final void writeControlFrame(int i10, h hVar) throws IOException {
        boolean z10;
        if (!this.writerClosed) {
            int size = hVar.size();
            if (((long) size) <= 125) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                this.sinkBuffer.writeByte(i10 | 128);
                if (this.isClient) {
                    this.sinkBuffer.writeByte(size | 128);
                    this.random.nextBytes(this.maskKey);
                    this.sinkBuffer.write(this.maskKey);
                    if (size > 0) {
                        long size2 = this.sinkBuffer.size();
                        this.sinkBuffer.O0(hVar);
                        this.sinkBuffer.a0(this.maskCursor);
                        this.maskCursor.g(size2);
                        WebSocketProtocol.INSTANCE.toggleMask(this.maskCursor, this.maskKey);
                        this.maskCursor.close();
                    }
                } else {
                    this.sinkBuffer.writeByte(size);
                    this.sinkBuffer.O0(hVar);
                }
                this.sink.flush();
                return;
            }
            throw new IllegalArgumentException("Payload size must be less than or equal to 125".toString());
        }
        throw new IOException("closed");
    }

    public void close() {
        MessageDeflater messageDeflater2 = this.messageDeflater;
        if (messageDeflater2 != null) {
            messageDeflater2.close();
        }
    }

    @NotNull
    public final Random getRandom() {
        return this.random;
    }

    @NotNull
    public final f getSink() {
        return this.sink;
    }

    public final void writeClose(int i10, h hVar) throws IOException {
        h hVar2 = h.f44233e;
        if (!(i10 == 0 && hVar == null)) {
            if (i10 != 0) {
                WebSocketProtocol.INSTANCE.validateCloseCode(i10);
            }
            e eVar = new e();
            eVar.writeShort(i10);
            if (hVar != null) {
                eVar.O0(hVar);
            }
            hVar2 = eVar.F0();
        }
        try {
            writeControlFrame(8, hVar2);
        } finally {
            this.writerClosed = true;
        }
    }

    public final void writeMessageFrame(int i10, @NotNull h hVar) throws IOException {
        if (!this.writerClosed) {
            this.messageBuffer.O0(hVar);
            int i11 = 128;
            int i12 = i10 | 128;
            if (this.perMessageDeflate && ((long) hVar.size()) >= this.minimumDeflateSize) {
                MessageDeflater messageDeflater2 = this.messageDeflater;
                if (messageDeflater2 == null) {
                    messageDeflater2 = new MessageDeflater(this.noContextTakeover);
                    this.messageDeflater = messageDeflater2;
                }
                messageDeflater2.deflate(this.messageBuffer);
                i12 |= 64;
            }
            long size = this.messageBuffer.size();
            this.sinkBuffer.writeByte(i12);
            if (!this.isClient) {
                i11 = 0;
            }
            if (size <= 125) {
                this.sinkBuffer.writeByte(((int) size) | i11);
            } else if (size <= WebSocketProtocol.PAYLOAD_SHORT_MAX) {
                this.sinkBuffer.writeByte(i11 | 126);
                this.sinkBuffer.writeShort((int) size);
            } else {
                this.sinkBuffer.writeByte(i11 | 127);
                this.sinkBuffer.h1(size);
            }
            if (this.isClient) {
                this.random.nextBytes(this.maskKey);
                this.sinkBuffer.write(this.maskKey);
                if (size > 0) {
                    this.messageBuffer.a0(this.maskCursor);
                    this.maskCursor.g(0);
                    WebSocketProtocol.INSTANCE.toggleMask(this.maskCursor, this.maskKey);
                    this.maskCursor.close();
                }
            }
            this.sinkBuffer.write(this.messageBuffer, size);
            this.sink.t();
            return;
        }
        throw new IOException("closed");
    }

    public final void writePing(@NotNull h hVar) throws IOException {
        writeControlFrame(9, hVar);
    }

    public final void writePong(@NotNull h hVar) throws IOException {
        writeControlFrame(10, hVar);
    }
}
