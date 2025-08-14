package b6;

import android.util.Log;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.ImageHeaderParser;
import com.pokerstars.mpbba.impl.components.WebComponentsConstants;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import n6.j;

public final class k implements ImageHeaderParser {

    /* renamed from: a  reason: collision with root package name */
    static final byte[] f8148a = "Exif\u0000\u0000".getBytes(Charset.forName(WebComponentsConstants.UTF_8));

    /* renamed from: b  reason: collision with root package name */
    private static final int[] f8149b = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8};

    private static final class a implements c {

        /* renamed from: a  reason: collision with root package name */
        private final ByteBuffer f8150a;

        a(ByteBuffer byteBuffer) {
            this.f8150a = byteBuffer;
            byteBuffer.order(ByteOrder.BIG_ENDIAN);
        }

        public int a() {
            return ((b() << 8) & 65280) | (b() & 255);
        }

        public int b() {
            if (this.f8150a.remaining() < 1) {
                return -1;
            }
            return this.f8150a.get();
        }

        public int c(byte[] bArr, int i10) {
            int min = Math.min(i10, this.f8150a.remaining());
            if (min == 0) {
                return -1;
            }
            this.f8150a.get(bArr, 0, min);
            return min;
        }

        public short d() {
            return (short) (b() & 255);
        }

        public long skip(long j10) {
            int min = (int) Math.min((long) this.f8150a.remaining(), j10);
            ByteBuffer byteBuffer = this.f8150a;
            byteBuffer.position(byteBuffer.position() + min);
            return (long) min;
        }
    }

    private static final class b {

        /* renamed from: a  reason: collision with root package name */
        private final ByteBuffer f8151a;

        b(byte[] bArr, int i10) {
            this.f8151a = (ByteBuffer) ByteBuffer.wrap(bArr).order(ByteOrder.BIG_ENDIAN).limit(i10);
        }

        private boolean c(int i10, int i11) {
            return this.f8151a.remaining() - i10 >= i11;
        }

        /* access modifiers changed from: package-private */
        public short a(int i10) {
            if (c(i10, 2)) {
                return this.f8151a.getShort(i10);
            }
            return -1;
        }

        /* access modifiers changed from: package-private */
        public int b(int i10) {
            if (c(i10, 4)) {
                return this.f8151a.getInt(i10);
            }
            return -1;
        }

        /* access modifiers changed from: package-private */
        public int d() {
            return this.f8151a.remaining();
        }

        /* access modifiers changed from: package-private */
        public void e(ByteOrder byteOrder) {
            this.f8151a.order(byteOrder);
        }
    }

    private interface c {
        int a() throws IOException;

        int b() throws IOException;

        int c(byte[] bArr, int i10) throws IOException;

        short d() throws IOException;

        long skip(long j10) throws IOException;
    }

    private static final class d implements c {

        /* renamed from: a  reason: collision with root package name */
        private final InputStream f8152a;

        d(InputStream inputStream) {
            this.f8152a = inputStream;
        }

        public int a() throws IOException {
            return ((this.f8152a.read() << 8) & 65280) | (this.f8152a.read() & 255);
        }

        public int b() throws IOException {
            return this.f8152a.read();
        }

        public int c(byte[] bArr, int i10) throws IOException {
            int i11 = i10;
            while (i11 > 0) {
                int read = this.f8152a.read(bArr, i10 - i11, i11);
                if (read == -1) {
                    break;
                }
                i11 -= read;
            }
            return i10 - i11;
        }

        public short d() throws IOException {
            return (short) (this.f8152a.read() & 255);
        }

        public long skip(long j10) throws IOException {
            if (j10 < 0) {
                return 0;
            }
            long j11 = j10;
            while (j11 > 0) {
                long skip = this.f8152a.skip(j11);
                if (skip <= 0) {
                    if (this.f8152a.read() == -1) {
                        break;
                    }
                    skip = 1;
                }
                j11 -= skip;
            }
            return j10 - j11;
        }
    }

    private static int d(int i10, int i11) {
        return i10 + 2 + (i11 * 12);
    }

    private int e(c cVar, v5.b bVar) throws IOException {
        int a10 = cVar.a();
        if (!g(a10)) {
            if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                Log.d("DfltImageHeaderParser", "Parser doesn't handle magic number: " + a10);
            }
            return -1;
        }
        int i10 = i(cVar);
        if (i10 == -1) {
            if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                Log.d("DfltImageHeaderParser", "Failed to parse exif segment length, or exif segment not found");
            }
            return -1;
        }
        byte[] bArr = (byte[]) bVar.e(i10, byte[].class);
        try {
            return k(cVar, bArr, i10);
        } finally {
            bVar.put(bArr);
        }
    }

    @NonNull
    private ImageHeaderParser.ImageType f(c cVar) throws IOException {
        int a10 = cVar.a();
        if (a10 == 65496) {
            return ImageHeaderParser.ImageType.JPEG;
        }
        int a11 = ((a10 << 16) & -65536) | (cVar.a() & 65535);
        if (a11 == -1991225785) {
            cVar.skip(21);
            if (cVar.b() >= 3) {
                return ImageHeaderParser.ImageType.PNG_A;
            }
            return ImageHeaderParser.ImageType.PNG;
        } else if ((a11 >> 8) == 4671814) {
            return ImageHeaderParser.ImageType.GIF;
        } else {
            if (a11 != 1380533830) {
                return ImageHeaderParser.ImageType.UNKNOWN;
            }
            cVar.skip(4);
            if ((((cVar.a() << 16) & -65536) | (cVar.a() & 65535)) != 1464156752) {
                return ImageHeaderParser.ImageType.UNKNOWN;
            }
            int a12 = ((cVar.a() << 16) & -65536) | (cVar.a() & 65535);
            if ((a12 & -256) != 1448097792) {
                return ImageHeaderParser.ImageType.UNKNOWN;
            }
            int i10 = a12 & 255;
            if (i10 == 88) {
                cVar.skip(4);
                if ((cVar.b() & 16) != 0) {
                    return ImageHeaderParser.ImageType.WEBP_A;
                }
                return ImageHeaderParser.ImageType.WEBP;
            } else if (i10 != 76) {
                return ImageHeaderParser.ImageType.WEBP;
            } else {
                cVar.skip(4);
                if ((cVar.b() & 8) != 0) {
                    return ImageHeaderParser.ImageType.WEBP_A;
                }
                return ImageHeaderParser.ImageType.WEBP;
            }
        }
    }

    private static boolean g(int i10) {
        return (i10 & 65496) == 65496 || i10 == 19789 || i10 == 18761;
    }

    private boolean h(byte[] bArr, int i10) {
        boolean z10;
        if (bArr == null || i10 <= f8148a.length) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10) {
            int i11 = 0;
            while (true) {
                byte[] bArr2 = f8148a;
                if (i11 >= bArr2.length) {
                    break;
                } else if (bArr[i11] != bArr2[i11]) {
                    return false;
                } else {
                    i11++;
                }
            }
        }
        return z10;
    }

    private int i(c cVar) throws IOException {
        short d10;
        int a10;
        long j10;
        long skip;
        do {
            short d11 = cVar.d();
            if (d11 != 255) {
                if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                    Log.d("DfltImageHeaderParser", "Unknown segmentId=" + d11);
                }
                return -1;
            }
            d10 = cVar.d();
            if (d10 == 218) {
                return -1;
            }
            if (d10 == 217) {
                if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                    Log.d("DfltImageHeaderParser", "Found MARKER_EOI in exif segment");
                }
                return -1;
            }
            a10 = cVar.a() - 2;
            if (d10 == 225) {
                return a10;
            }
            j10 = (long) a10;
            skip = cVar.skip(j10);
        } while (skip == j10);
        if (Log.isLoggable("DfltImageHeaderParser", 3)) {
            Log.d("DfltImageHeaderParser", "Unable to skip enough data, type: " + d10 + ", wanted to skip: " + a10 + ", but actually skipped: " + skip);
        }
        return -1;
    }

    private static int j(b bVar) {
        ByteOrder byteOrder;
        short a10 = bVar.a(6);
        if (a10 == 18761) {
            byteOrder = ByteOrder.LITTLE_ENDIAN;
        } else if (a10 != 19789) {
            if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                Log.d("DfltImageHeaderParser", "Unknown endianness = " + a10);
            }
            byteOrder = ByteOrder.BIG_ENDIAN;
        } else {
            byteOrder = ByteOrder.BIG_ENDIAN;
        }
        bVar.e(byteOrder);
        int b10 = bVar.b(10) + 6;
        short a11 = bVar.a(b10);
        for (int i10 = 0; i10 < a11; i10++) {
            int d10 = d(b10, i10);
            short a12 = bVar.a(d10);
            if (a12 == 274) {
                short a13 = bVar.a(d10 + 2);
                if (a13 >= 1 && a13 <= 12) {
                    int b11 = bVar.b(d10 + 4);
                    if (b11 >= 0) {
                        if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                            Log.d("DfltImageHeaderParser", "Got tagIndex=" + i10 + " tagType=" + a12 + " formatCode=" + a13 + " componentCount=" + b11);
                        }
                        int i11 = b11 + f8149b[a13];
                        if (i11 <= 4) {
                            int i12 = d10 + 8;
                            if (i12 < 0 || i12 > bVar.d()) {
                                if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                                    Log.d("DfltImageHeaderParser", "Illegal tagValueOffset=" + i12 + " tagType=" + a12);
                                }
                            } else if (i11 >= 0 && i11 + i12 <= bVar.d()) {
                                return bVar.a(i12);
                            } else {
                                if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                                    Log.d("DfltImageHeaderParser", "Illegal number of bytes for TI tag data tagType=" + a12);
                                }
                            }
                        } else if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                            Log.d("DfltImageHeaderParser", "Got byte count > 4, not orientation, continuing, formatCode=" + a13);
                        }
                    } else if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                        Log.d("DfltImageHeaderParser", "Negative tiff component count");
                    }
                } else if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                    Log.d("DfltImageHeaderParser", "Got invalid format code = " + a13);
                }
            }
        }
        return -1;
    }

    private int k(c cVar, byte[] bArr, int i10) throws IOException {
        int c10 = cVar.c(bArr, i10);
        if (c10 != i10) {
            if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                Log.d("DfltImageHeaderParser", "Unable to read exif segment data, length: " + i10 + ", actually read: " + c10);
            }
            return -1;
        } else if (h(bArr, i10)) {
            return j(new b(bArr, i10));
        } else {
            if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                Log.d("DfltImageHeaderParser", "Missing jpeg exif preamble");
            }
            return -1;
        }
    }

    public int a(@NonNull InputStream inputStream, @NonNull v5.b bVar) throws IOException {
        return e(new d((InputStream) j.d(inputStream)), (v5.b) j.d(bVar));
    }

    @NonNull
    public ImageHeaderParser.ImageType b(@NonNull ByteBuffer byteBuffer) throws IOException {
        return f(new a((ByteBuffer) j.d(byteBuffer)));
    }

    @NonNull
    public ImageHeaderParser.ImageType c(@NonNull InputStream inputStream) throws IOException {
        return f(new d((InputStream) j.d(inputStream)));
    }
}
