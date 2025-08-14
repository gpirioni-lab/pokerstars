package okhttp3.internal.cache2;

import java.io.IOException;
import java.nio.channels.FileChannel;
import okio.e;
import org.jetbrains.annotations.NotNull;

public final class FileOperator {
    @NotNull
    private final FileChannel fileChannel;

    public FileOperator(@NotNull FileChannel fileChannel2) {
        this.fileChannel = fileChannel2;
    }

    public final void read(long j10, @NotNull e eVar, long j11) {
        if (j11 >= 0) {
            while (j11 > 0) {
                long transferTo = this.fileChannel.transferTo(j10, j11, eVar);
                j10 += transferTo;
                j11 -= transferTo;
            }
            return;
        }
        throw new IndexOutOfBoundsException();
    }

    public final void write(long j10, @NotNull e eVar, long j11) throws IOException {
        if (j11 < 0 || j11 > eVar.size()) {
            throw new IndexOutOfBoundsException();
        }
        long j12 = j10;
        long j13 = j11;
        while (j13 > 0) {
            long transferFrom = this.fileChannel.transferFrom(eVar, j12, j13);
            j12 += transferFrom;
            j13 -= transferFrom;
        }
    }
}
