package androidx.camera.video.internal.encoder;

import android.media.MediaCodec;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.concurrent.futures.c;
import androidx.core.util.i;
import com.google.common.util.concurrent.ListenableFuture;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import u0.f;

@RequiresApi
class i1 implements g1 {

    /* renamed from: a  reason: collision with root package name */
    private final MediaCodec f3000a;

    /* renamed from: b  reason: collision with root package name */
    private final int f3001b;

    /* renamed from: c  reason: collision with root package name */
    private final ByteBuffer f3002c;

    /* renamed from: d  reason: collision with root package name */
    private final ListenableFuture<Void> f3003d;

    /* renamed from: e  reason: collision with root package name */
    private final c.a<Void> f3004e;

    /* renamed from: f  reason: collision with root package name */
    private final AtomicBoolean f3005f = new AtomicBoolean(false);

    /* renamed from: g  reason: collision with root package name */
    private long f3006g = 0;

    /* renamed from: h  reason: collision with root package name */
    private boolean f3007h = false;

    i1(@NonNull MediaCodec mediaCodec, int i10) throws MediaCodec.CodecException {
        this.f3000a = (MediaCodec) i.g(mediaCodec);
        this.f3001b = i.d(i10);
        this.f3002c = mediaCodec.getInputBuffer(i10);
        AtomicReference atomicReference = new AtomicReference();
        this.f3003d = c.a(new h1(atomicReference));
        this.f3004e = (c.a) i.g((c.a) atomicReference.get());
    }

    private void h() {
        if (this.f3005f.get()) {
            throw new IllegalStateException("The buffer is submitted or canceled.");
        }
    }

    public void a(boolean z10) {
        h();
        this.f3007h = z10;
    }

    public boolean b() {
        int i10;
        if (this.f3005f.getAndSet(true)) {
            return false;
        }
        try {
            MediaCodec mediaCodec = this.f3000a;
            int i11 = this.f3001b;
            int position = this.f3002c.position();
            int limit = this.f3002c.limit();
            long j10 = this.f3006g;
            if (this.f3007h) {
                i10 = 4;
            } else {
                i10 = 0;
            }
            mediaCodec.queueInputBuffer(i11, position, limit, j10, i10);
            this.f3004e.c(null);
            return true;
        } catch (IllegalStateException e10) {
            this.f3004e.f(e10);
            return false;
        }
    }

    public void c(long j10) {
        boolean z10;
        h();
        if (j10 >= 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        i.a(z10);
        this.f3006g = j10;
    }

    public boolean cancel() {
        if (this.f3005f.getAndSet(true)) {
            return false;
        }
        try {
            this.f3000a.queueInputBuffer(this.f3001b, 0, 0, 0, 0);
            this.f3004e.c(null);
        } catch (IllegalStateException e10) {
            this.f3004e.f(e10);
        }
        return true;
    }

    @NonNull
    public ListenableFuture<Void> d() {
        return f.j(this.f3003d);
    }

    @NonNull
    public ByteBuffer e() {
        h();
        return this.f3002c;
    }
}
