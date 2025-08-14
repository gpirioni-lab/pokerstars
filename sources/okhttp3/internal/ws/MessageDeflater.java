package okhttp3.internal.ws;

import java.io.Closeable;
import java.io.IOException;
import java.util.zip.Deflater;
import okio.a0;
import okio.e;
import okio.h;
import okio.i;
import org.jetbrains.annotations.NotNull;

public final class MessageDeflater implements Closeable {
    @NotNull
    private final e deflatedBytes;
    @NotNull
    private final Deflater deflater;
    @NotNull
    private final i deflaterSink;
    private final boolean noContextTakeover;

    public MessageDeflater(boolean z10) {
        this.noContextTakeover = z10;
        e eVar = new e();
        this.deflatedBytes = eVar;
        Deflater deflater2 = new Deflater(-1, true);
        this.deflater = deflater2;
        this.deflaterSink = new i((a0) eVar, deflater2);
    }

    private final boolean endsWith(e eVar, h hVar) {
        return eVar.P(eVar.size() - ((long) hVar.size()), hVar);
    }

    public void close() throws IOException {
        this.deflaterSink.close();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:17:0x004f, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0050, code lost:
        al.c.a(r2, r8);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0053, code lost:
        throw r0;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void deflate(@org.jetbrains.annotations.NotNull okio.e r8) throws java.io.IOException {
        /*
            r7 = this;
            okio.e r0 = r7.deflatedBytes
            long r0 = r0.size()
            r2 = 1
            r3 = 0
            r4 = 0
            int r6 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r6 != 0) goto L_0x0010
            r0 = 1
            goto L_0x0011
        L_0x0010:
            r0 = 0
        L_0x0011:
            if (r0 == 0) goto L_0x0063
            boolean r0 = r7.noContextTakeover
            if (r0 == 0) goto L_0x001c
            java.util.zip.Deflater r0 = r7.deflater
            r0.reset()
        L_0x001c:
            okio.i r0 = r7.deflaterSink
            long r4 = r8.size()
            r0.write(r8, r4)
            okio.i r0 = r7.deflaterSink
            r0.flush()
            okio.e r0 = r7.deflatedBytes
            okio.h r1 = okhttp3.internal.ws.MessageDeflaterKt.EMPTY_DEFLATE_BLOCK
            boolean r0 = r7.endsWith(r0, r1)
            if (r0 == 0) goto L_0x0054
            okio.e r0 = r7.deflatedBytes
            long r0 = r0.size()
            r3 = 4
            long r3 = (long) r3
            long r0 = r0 - r3
            okio.e r3 = r7.deflatedBytes
            r4 = 0
            okio.e$a r2 = okio.e.b0(r3, r4, r2, r4)
            r2.d(r0)     // Catch:{ all -> 0x004d }
            al.c.a(r2, r4)
            goto L_0x0059
        L_0x004d:
            r8 = move-exception
            throw r8     // Catch:{ all -> 0x004f }
        L_0x004f:
            r0 = move-exception
            al.c.a(r2, r8)
            throw r0
        L_0x0054:
            okio.e r0 = r7.deflatedBytes
            r0.writeByte(r3)
        L_0x0059:
            okio.e r0 = r7.deflatedBytes
            long r1 = r0.size()
            r8.write(r0, r1)
            return
        L_0x0063:
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Failed requirement."
            java.lang.String r0 = r0.toString()
            r8.<init>(r0)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.ws.MessageDeflater.deflate(okio.e):void");
    }
}
