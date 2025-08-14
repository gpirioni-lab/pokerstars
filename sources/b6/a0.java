package b6;

import android.annotation.TargetApi;
import android.content.res.AssetFileDescriptor;
import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import r5.g;
import r5.h;
import r5.j;
import u5.v;

public class a0<T> implements j<T, Bitmap> {

    /* renamed from: d  reason: collision with root package name */
    public static final g<Long> f8128d = g.a("com.bumptech.glide.load.resource.bitmap.VideoBitmapDecode.TargetFrame", -1L, new a());

    /* renamed from: e  reason: collision with root package name */
    public static final g<Integer> f8129e = g.a("com.bumptech.glide.load.resource.bitmap.VideoBitmapDecode.FrameOption", 2, new b());

    /* renamed from: f  reason: collision with root package name */
    private static final d f8130f = new d();

    /* renamed from: a  reason: collision with root package name */
    private final e<T> f8131a;

    /* renamed from: b  reason: collision with root package name */
    private final v5.d f8132b;

    /* renamed from: c  reason: collision with root package name */
    private final d f8133c;

    class a implements g.b<Long> {

        /* renamed from: a  reason: collision with root package name */
        private final ByteBuffer f8134a = ByteBuffer.allocate(8);

        a() {
        }

        /* renamed from: b */
        public void a(@NonNull byte[] bArr, @NonNull Long l10, @NonNull MessageDigest messageDigest) {
            messageDigest.update(bArr);
            synchronized (this.f8134a) {
                this.f8134a.position(0);
                messageDigest.update(this.f8134a.putLong(l10.longValue()).array());
            }
        }
    }

    class b implements g.b<Integer> {

        /* renamed from: a  reason: collision with root package name */
        private final ByteBuffer f8135a = ByteBuffer.allocate(4);

        b() {
        }

        /* renamed from: b */
        public void a(@NonNull byte[] bArr, @NonNull Integer num, @NonNull MessageDigest messageDigest) {
            if (num != null) {
                messageDigest.update(bArr);
                synchronized (this.f8135a) {
                    this.f8135a.position(0);
                    messageDigest.update(this.f8135a.putInt(num.intValue()).array());
                }
            }
        }
    }

    private static final class c implements e<AssetFileDescriptor> {
        private c() {
        }

        /* synthetic */ c(a aVar) {
            this();
        }

        /* renamed from: b */
        public void a(MediaMetadataRetriever mediaMetadataRetriever, AssetFileDescriptor assetFileDescriptor) {
            mediaMetadataRetriever.setDataSource(assetFileDescriptor.getFileDescriptor(), assetFileDescriptor.getStartOffset(), assetFileDescriptor.getLength());
        }
    }

    @VisibleForTesting
    static class d {
        d() {
        }

        public MediaMetadataRetriever a() {
            return new MediaMetadataRetriever();
        }
    }

    @VisibleForTesting
    interface e<T> {
        void a(MediaMetadataRetriever mediaMetadataRetriever, T t10);
    }

    static final class f implements e<ParcelFileDescriptor> {
        f() {
        }

        /* renamed from: b */
        public void a(MediaMetadataRetriever mediaMetadataRetriever, ParcelFileDescriptor parcelFileDescriptor) {
            mediaMetadataRetriever.setDataSource(parcelFileDescriptor.getFileDescriptor());
        }
    }

    a0(v5.d dVar, e<T> eVar) {
        this(dVar, eVar, f8130f);
    }

    public static j<AssetFileDescriptor, Bitmap> c(v5.d dVar) {
        return new a0(dVar, new c((a) null));
    }

    @Nullable
    private static Bitmap d(MediaMetadataRetriever mediaMetadataRetriever, long j10, int i10, int i11, int i12, l lVar) {
        Bitmap bitmap;
        if (Build.VERSION.SDK_INT < 27 || i11 == Integer.MIN_VALUE || i12 == Integer.MIN_VALUE || lVar == l.f8158f) {
            bitmap = null;
        } else {
            bitmap = f(mediaMetadataRetriever, j10, i10, i11, i12, lVar);
        }
        if (bitmap == null) {
            return e(mediaMetadataRetriever, j10, i10);
        }
        return bitmap;
    }

    private static Bitmap e(MediaMetadataRetriever mediaMetadataRetriever, long j10, int i10) {
        return mediaMetadataRetriever.getFrameAtTime(j10, i10);
    }

    @TargetApi(27)
    private static Bitmap f(MediaMetadataRetriever mediaMetadataRetriever, long j10, int i10, int i11, int i12, l lVar) {
        try {
            int parseInt = Integer.parseInt(mediaMetadataRetriever.extractMetadata(18));
            int parseInt2 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(19));
            int parseInt3 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(24));
            if (parseInt3 == 90 || parseInt3 == 270) {
                int i13 = parseInt2;
                parseInt2 = parseInt;
                parseInt = i13;
            }
            float b10 = lVar.b(parseInt, parseInt2, i11, i12);
            return mediaMetadataRetriever.getScaledFrameAtTime(j10, i10, Math.round(((float) parseInt) * b10), Math.round(b10 * ((float) parseInt2)));
        } catch (Throwable th2) {
            if (!Log.isLoggable("VideoDecoder", 3)) {
                return null;
            }
            Log.d("VideoDecoder", "Exception trying to decode frame on oreo+", th2);
            return null;
        }
    }

    public static j<ParcelFileDescriptor, Bitmap> g(v5.d dVar) {
        return new a0(dVar, new f());
    }

    public v<Bitmap> a(@NonNull T t10, int i10, int i11, @NonNull h hVar) throws IOException {
        long longValue = ((Long) hVar.c(f8128d)).longValue();
        if (longValue >= 0 || longValue == -1) {
            Integer num = (Integer) hVar.c(f8129e);
            if (num == null) {
                num = 2;
            }
            l lVar = (l) hVar.c(l.f8160h);
            if (lVar == null) {
                lVar = l.f8159g;
            }
            l lVar2 = lVar;
            MediaMetadataRetriever a10 = this.f8133c.a();
            try {
                this.f8131a.a(a10, t10);
                Bitmap d10 = d(a10, longValue, num.intValue(), i10, i11, lVar2);
                a10.release();
                return e.d(d10, this.f8132b);
            } catch (RuntimeException e10) {
                throw new IOException(e10);
            } catch (Throwable th2) {
                a10.release();
                throw th2;
            }
        } else {
            throw new IllegalArgumentException("Requested frame must be non-negative, or DEFAULT_FRAME, given: " + longValue);
        }
    }

    public boolean b(@NonNull T t10, @NonNull h hVar) {
        return true;
    }

    @VisibleForTesting
    a0(v5.d dVar, e<T> eVar, d dVar2) {
        this.f8132b = dVar;
        this.f8131a = eVar;
        this.f8133c = dVar2;
    }
}
