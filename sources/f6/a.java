package f6;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.load.ImageHeaderParser;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Queue;
import n6.f;
import n6.k;
import q5.a;
import q5.c;
import q5.d;
import q5.e;
import r5.h;
import r5.j;

public class a implements j<ByteBuffer, c> {

    /* renamed from: f  reason: collision with root package name */
    private static final C0144a f11303f = new C0144a();

    /* renamed from: g  reason: collision with root package name */
    private static final b f11304g = new b();

    /* renamed from: a  reason: collision with root package name */
    private final Context f11305a;

    /* renamed from: b  reason: collision with root package name */
    private final List<ImageHeaderParser> f11306b;

    /* renamed from: c  reason: collision with root package name */
    private final b f11307c;

    /* renamed from: d  reason: collision with root package name */
    private final C0144a f11308d;

    /* renamed from: e  reason: collision with root package name */
    private final b f11309e;

    @VisibleForTesting
    /* renamed from: f6.a$a  reason: collision with other inner class name */
    static class C0144a {
        C0144a() {
        }

        /* access modifiers changed from: package-private */
        public q5.a a(a.C0192a aVar, c cVar, ByteBuffer byteBuffer, int i10) {
            return new e(aVar, cVar, byteBuffer, i10);
        }
    }

    @VisibleForTesting
    static class b {

        /* renamed from: a  reason: collision with root package name */
        private final Queue<d> f11310a = k.e(0);

        b() {
        }

        /* access modifiers changed from: package-private */
        public synchronized d a(ByteBuffer byteBuffer) {
            d poll;
            poll = this.f11310a.poll();
            if (poll == null) {
                poll = new d();
            }
            return poll.p(byteBuffer);
        }

        /* access modifiers changed from: package-private */
        public synchronized void b(d dVar) {
            dVar.a();
            this.f11310a.offer(dVar);
        }
    }

    public a(Context context, List<ImageHeaderParser> list, v5.d dVar, v5.b bVar) {
        this(context, list, dVar, bVar, f11304g, f11303f);
    }

    @Nullable
    private e c(ByteBuffer byteBuffer, int i10, int i11, d dVar, h hVar) {
        Bitmap.Config config;
        long b10 = f.b();
        try {
            c c10 = dVar.c();
            if (c10.b() > 0) {
                if (c10.c() == 0) {
                    if (hVar.c(i.f11351a) == r5.b.PREFER_RGB_565) {
                        config = Bitmap.Config.RGB_565;
                    } else {
                        config = Bitmap.Config.ARGB_8888;
                    }
                    q5.a a10 = this.f11308d.a(this.f11309e, c10, byteBuffer, e(c10, i10, i11));
                    a10.e(config);
                    a10.c();
                    Bitmap b11 = a10.b();
                    if (b11 == null) {
                        if (Log.isLoggable("BufferGifDecoder", 2)) {
                            Log.v("BufferGifDecoder", "Decoded GIF from stream in " + f.a(b10));
                        }
                        return null;
                    }
                    e eVar = new e(new c(this.f11305a, a10, a6.c.c(), i10, i11, b11));
                    if (Log.isLoggable("BufferGifDecoder", 2)) {
                        Log.v("BufferGifDecoder", "Decoded GIF from stream in " + f.a(b10));
                    }
                    return eVar;
                }
            }
            return null;
        } finally {
            if (Log.isLoggable("BufferGifDecoder", 2)) {
                Log.v("BufferGifDecoder", "Decoded GIF from stream in " + f.a(b10));
            }
        }
    }

    private static int e(c cVar, int i10, int i11) {
        int i12;
        int min = Math.min(cVar.a() / i11, cVar.d() / i10);
        if (min == 0) {
            i12 = 0;
        } else {
            i12 = Integer.highestOneBit(min);
        }
        int max = Math.max(1, i12);
        if (Log.isLoggable("BufferGifDecoder", 2) && max > 1) {
            Log.v("BufferGifDecoder", "Downsampling GIF, sampleSize: " + max + ", target dimens: [" + i10 + "x" + i11 + "], actual dimens: [" + cVar.d() + "x" + cVar.a() + "]");
        }
        return max;
    }

    /* renamed from: d */
    public e a(@NonNull ByteBuffer byteBuffer, int i10, int i11, @NonNull h hVar) {
        d a10 = this.f11307c.a(byteBuffer);
        try {
            return c(byteBuffer, i10, i11, a10, hVar);
        } finally {
            this.f11307c.b(a10);
        }
    }

    /* renamed from: f */
    public boolean b(@NonNull ByteBuffer byteBuffer, @NonNull h hVar) throws IOException {
        if (((Boolean) hVar.c(i.f11352b)).booleanValue() || com.bumptech.glide.load.a.c(this.f11306b, byteBuffer) != ImageHeaderParser.ImageType.GIF) {
            return false;
        }
        return true;
    }

    @VisibleForTesting
    a(Context context, List<ImageHeaderParser> list, v5.d dVar, v5.b bVar, b bVar2, C0144a aVar) {
        this.f11305a = context.getApplicationContext();
        this.f11306b = list;
        this.f11308d = aVar;
        this.f11309e = new b(dVar, bVar);
        this.f11307c = bVar2;
    }
}
