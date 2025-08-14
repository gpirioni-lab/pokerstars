package okhttp3.internal.ws;

import java.io.Closeable;
import java.io.IOException;
import java.util.zip.Inflater;
import okio.c0;
import okio.e;
import okio.n;
import org.jetbrains.annotations.NotNull;

public final class MessageInflater implements Closeable {
    @NotNull
    private final e deflatedBytes;
    @NotNull
    private final Inflater inflater;
    @NotNull
    private final n inflaterSource;
    private final boolean noContextTakeover;

    public MessageInflater(boolean z10) {
        this.noContextTakeover = z10;
        e eVar = new e();
        this.deflatedBytes = eVar;
        Inflater inflater2 = new Inflater(true);
        this.inflater = inflater2;
        this.inflaterSource = new n((c0) eVar, inflater2);
    }

    public void close() throws IOException {
        this.inflaterSource.close();
    }

    public final void inflate(@NotNull e eVar) throws IOException {
        boolean z10;
        if (this.deflatedBytes.size() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            if (this.noContextTakeover) {
                this.inflater.reset();
            }
            this.deflatedBytes.T(eVar);
            this.deflatedBytes.writeInt(65535);
            long bytesRead = this.inflater.getBytesRead() + this.deflatedBytes.size();
            do {
                this.inflaterSource.a(eVar, Long.MAX_VALUE);
            } while (this.inflater.getBytesRead() < bytesRead);
            return;
        }
        throw new IllegalArgumentException("Failed requirement.".toString());
    }
}
