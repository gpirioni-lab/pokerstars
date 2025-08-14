package androidx.camera.video.internal.encoder;

import android.media.MediaCodec;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.concurrent.futures.c;
import androidx.core.util.i;
import com.google.common.util.concurrent.ListenableFuture;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicReference;

@RequiresApi
public class f implements h {

    /* renamed from: a  reason: collision with root package name */
    private final ByteBuffer f2939a;

    /* renamed from: b  reason: collision with root package name */
    private final MediaCodec.BufferInfo f2940b;

    /* renamed from: c  reason: collision with root package name */
    private final ListenableFuture<Void> f2941c;

    /* renamed from: d  reason: collision with root package name */
    private final c.a<Void> f2942d;

    public f(@NonNull h hVar) {
        this.f2940b = d(hVar);
        this.f2939a = b(hVar);
        AtomicReference atomicReference = new AtomicReference();
        this.f2941c = c.a(new e(atomicReference));
        this.f2942d = (c.a) i.g((c.a) atomicReference.get());
    }

    @NonNull
    private ByteBuffer b(@NonNull h hVar) {
        ByteBuffer e10 = hVar.e();
        MediaCodec.BufferInfo F = hVar.F();
        e10.position(F.offset);
        e10.limit(F.offset + F.size);
        ByteBuffer allocate = ByteBuffer.allocate(F.size);
        allocate.order(e10.order());
        allocate.put(e10);
        allocate.flip();
        return allocate;
    }

    @NonNull
    private MediaCodec.BufferInfo d(@NonNull h hVar) {
        MediaCodec.BufferInfo F = hVar.F();
        MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
        bufferInfo.set(0, F.size, F.presentationTimeUs, F.flags);
        return bufferInfo;
    }

    @NonNull
    public MediaCodec.BufferInfo F() {
        return this.f2940b;
    }

    public boolean K() {
        return (this.f2940b.flags & 1) != 0;
    }

    public void close() {
        this.f2942d.c(null);
    }

    @NonNull
    public ByteBuffer e() {
        return this.f2939a;
    }

    public long e0() {
        return this.f2940b.presentationTimeUs;
    }

    public long size() {
        return (long) this.f2940b.size;
    }
}
