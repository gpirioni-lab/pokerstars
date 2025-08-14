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
public class j implements h {

    /* renamed from: a  reason: collision with root package name */
    private final MediaCodec f3008a;

    /* renamed from: b  reason: collision with root package name */
    private final MediaCodec.BufferInfo f3009b;

    /* renamed from: c  reason: collision with root package name */
    private final int f3010c;

    /* renamed from: d  reason: collision with root package name */
    private final ByteBuffer f3011d;

    /* renamed from: e  reason: collision with root package name */
    private final ListenableFuture<Void> f3012e;

    /* renamed from: f  reason: collision with root package name */
    private final c.a<Void> f3013f;

    /* renamed from: g  reason: collision with root package name */
    private final AtomicBoolean f3014g = new AtomicBoolean(false);

    j(@NonNull MediaCodec mediaCodec, int i10, @NonNull MediaCodec.BufferInfo bufferInfo) throws MediaCodec.CodecException {
        this.f3008a = (MediaCodec) i.g(mediaCodec);
        this.f3010c = i10;
        this.f3011d = mediaCodec.getOutputBuffer(i10);
        this.f3009b = (MediaCodec.BufferInfo) i.g(bufferInfo);
        AtomicReference atomicReference = new AtomicReference();
        this.f3012e = c.a(new i(atomicReference));
        this.f3013f = (c.a) i.g((c.a) atomicReference.get());
    }

    private void g() {
        if (this.f3014g.get()) {
            throw new IllegalStateException("encoded data is closed.");
        }
    }

    @NonNull
    public MediaCodec.BufferInfo F() {
        return this.f3009b;
    }

    public boolean K() {
        return (this.f3009b.flags & 1) != 0;
    }

    @NonNull
    public ListenableFuture<Void> b() {
        return f.j(this.f3012e);
    }

    public void close() {
        if (!this.f3014g.getAndSet(true)) {
            try {
                this.f3008a.releaseOutputBuffer(this.f3010c, false);
                this.f3013f.c(null);
            } catch (IllegalStateException e10) {
                this.f3013f.f(e10);
            }
        }
    }

    @NonNull
    public ByteBuffer e() {
        g();
        this.f3011d.position(this.f3009b.offset);
        ByteBuffer byteBuffer = this.f3011d;
        MediaCodec.BufferInfo bufferInfo = this.f3009b;
        byteBuffer.limit(bufferInfo.offset + bufferInfo.size);
        return this.f3011d;
    }

    public long e0() {
        return this.f3009b.presentationTimeUs;
    }

    public long size() {
        return (long) this.f3009b.size;
    }
}
