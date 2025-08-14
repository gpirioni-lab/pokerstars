package n6;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.IOException;
import java.io.InputStream;
import java.util.Queue;

public class d extends InputStream {

    /* renamed from: c  reason: collision with root package name */
    private static final Queue<d> f12937c = k.e(0);

    /* renamed from: a  reason: collision with root package name */
    private InputStream f12938a;

    /* renamed from: b  reason: collision with root package name */
    private IOException f12939b;

    d() {
    }

    @NonNull
    public static d b(@NonNull InputStream inputStream) {
        d poll;
        Queue<d> queue = f12937c;
        synchronized (queue) {
            poll = queue.poll();
        }
        if (poll == null) {
            poll = new d();
        }
        poll.d(inputStream);
        return poll;
    }

    @Nullable
    public IOException a() {
        return this.f12939b;
    }

    public int available() throws IOException {
        return this.f12938a.available();
    }

    public void close() throws IOException {
        this.f12938a.close();
    }

    /* access modifiers changed from: package-private */
    public void d(@NonNull InputStream inputStream) {
        this.f12938a = inputStream;
    }

    public void mark(int i10) {
        this.f12938a.mark(i10);
    }

    public boolean markSupported() {
        return this.f12938a.markSupported();
    }

    public int read(byte[] bArr) {
        try {
            return this.f12938a.read(bArr);
        } catch (IOException e10) {
            this.f12939b = e10;
            return -1;
        }
    }

    public void release() {
        this.f12939b = null;
        this.f12938a = null;
        Queue<d> queue = f12937c;
        synchronized (queue) {
            queue.offer(this);
        }
    }

    public synchronized void reset() throws IOException {
        this.f12938a.reset();
    }

    public long skip(long j10) {
        try {
            return this.f12938a.skip(j10);
        } catch (IOException e10) {
            this.f12939b = e10;
            return 0;
        }
    }

    public int read(byte[] bArr, int i10, int i11) {
        try {
            return this.f12938a.read(bArr, i10, i11);
        } catch (IOException e10) {
            this.f12939b = e10;
            return -1;
        }
    }

    public int read() {
        try {
            return this.f12938a.read();
        } catch (IOException e10) {
            this.f12939b = e10;
            return -1;
        }
    }
}
