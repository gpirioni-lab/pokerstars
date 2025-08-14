package androidx.camera.core.impl.utils;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.utils.k;
import androidx.core.util.i;
import com.pokerstars.mpbba.impl.components.BaseWebViewContainer;
import java.io.BufferedOutputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Map;

@RequiresApi
public final class l extends FilterOutputStream {

    /* renamed from: g  reason: collision with root package name */
    private static final byte[] f2448g = "Exif\u0000\u0000".getBytes(j.f2417e);

    /* renamed from: a  reason: collision with root package name */
    private final k f2449a;

    /* renamed from: b  reason: collision with root package name */
    private final byte[] f2450b = new byte[1];

    /* renamed from: c  reason: collision with root package name */
    private final ByteBuffer f2451c = ByteBuffer.allocate(4);

    /* renamed from: d  reason: collision with root package name */
    private int f2452d = 0;

    /* renamed from: e  reason: collision with root package name */
    private int f2453e;

    /* renamed from: f  reason: collision with root package name */
    private int f2454f;

    static final class a {
        public static boolean a(short s10) {
            return (s10 < -64 || s10 > -49 || s10 == -60 || s10 == -56 || s10 == -52) ? false : true;
        }
    }

    public l(@NonNull OutputStream outputStream, @NonNull k kVar) {
        super(new BufferedOutputStream(outputStream, 65536));
        this.f2449a = kVar;
    }

    private int a(int i10, byte[] bArr, int i11, int i12) {
        int min = Math.min(i12, i10 - this.f2451c.position());
        this.f2451c.put(bArr, i11, min);
        return min;
    }

    private void b(@NonNull b bVar) throws IOException {
        short s10;
        m[][] mVarArr = k.f2431i;
        int[] iArr = new int[mVarArr.length];
        int[] iArr2 = new int[mVarArr.length];
        for (m mVar : k.f2429g) {
            for (int i10 = 0; i10 < k.f2431i.length; i10++) {
                this.f2449a.c(i10).remove(mVar.f2456b);
            }
        }
        if (!this.f2449a.c(1).isEmpty()) {
            this.f2449a.c(0).put(k.f2429g[1].f2456b, j.f(0, this.f2449a.d()));
        }
        if (!this.f2449a.c(2).isEmpty()) {
            this.f2449a.c(0).put(k.f2429g[2].f2456b, j.f(0, this.f2449a.d()));
        }
        if (!this.f2449a.c(3).isEmpty()) {
            this.f2449a.c(1).put(k.f2429g[3].f2456b, j.f(0, this.f2449a.d()));
        }
        for (int i11 = 0; i11 < k.f2431i.length; i11++) {
            int i12 = 0;
            for (Map.Entry<String, j> value : this.f2449a.c(i11).entrySet()) {
                int j10 = ((j) value.getValue()).j();
                if (j10 > 4) {
                    i12 += j10;
                }
            }
            iArr2[i11] = iArr2[i11] + i12;
        }
        int i13 = 8;
        for (int i14 = 0; i14 < k.f2431i.length; i14++) {
            if (!this.f2449a.c(i14).isEmpty()) {
                iArr[i14] = i13;
                i13 += (this.f2449a.c(i14).size() * 12) + 2 + 4 + iArr2[i14];
            }
        }
        int i15 = i13 + 8;
        if (!this.f2449a.c(1).isEmpty()) {
            this.f2449a.c(0).put(k.f2429g[1].f2456b, j.f((long) iArr[1], this.f2449a.d()));
        }
        if (!this.f2449a.c(2).isEmpty()) {
            this.f2449a.c(0).put(k.f2429g[2].f2456b, j.f((long) iArr[2], this.f2449a.d()));
        }
        if (!this.f2449a.c(3).isEmpty()) {
            this.f2449a.c(1).put(k.f2429g[3].f2456b, j.f((long) iArr[3], this.f2449a.d()));
        }
        bVar.p(i15);
        bVar.write(f2448g);
        if (this.f2449a.d() == ByteOrder.BIG_ENDIAN) {
            s10 = 19789;
        } else {
            s10 = 18761;
        }
        bVar.g(s10);
        bVar.a(this.f2449a.d());
        bVar.p(42);
        bVar.m(8);
        for (int i16 = 0; i16 < k.f2431i.length; i16++) {
            if (!this.f2449a.c(i16).isEmpty()) {
                bVar.p(this.f2449a.c(i16).size());
                int size = iArr[i16] + 2 + (this.f2449a.c(i16).size() * 12) + 4;
                for (Map.Entry next : this.f2449a.c(i16).entrySet()) {
                    int i17 = ((m) i.h((m) k.b.f2440f.get(i16).get(next.getKey()), "Tag not supported: " + ((String) next.getKey()) + ". Tag needs to be ported from ExifInterface to ExifData.")).f2455a;
                    j jVar = (j) next.getValue();
                    int j11 = jVar.j();
                    bVar.p(i17);
                    bVar.p(jVar.f2421a);
                    bVar.d(jVar.f2422b);
                    if (j11 > 4) {
                        bVar.m((long) size);
                        size += j11;
                    } else {
                        bVar.write(jVar.f2424d);
                        if (j11 < 4) {
                            while (j11 < 4) {
                                bVar.b(0);
                                j11++;
                            }
                        }
                    }
                }
                bVar.m(0);
                for (Map.Entry<String, j> value2 : this.f2449a.c(i16).entrySet()) {
                    byte[] bArr = ((j) value2.getValue()).f2424d;
                    if (bArr.length > 4) {
                        bVar.write(bArr, 0, bArr.length);
                    }
                }
            }
        }
        bVar.a(ByteOrder.BIG_ENDIAN);
    }

    public void write(@NonNull byte[] bArr, int i10, int i11) throws IOException {
        while (true) {
            int i12 = this.f2453e;
            if ((i12 > 0 || this.f2454f > 0 || this.f2452d != 2) && i11 > 0) {
                if (i12 > 0) {
                    int min = Math.min(i11, i12);
                    i11 -= min;
                    this.f2453e -= min;
                    i10 += min;
                }
                int i13 = this.f2454f;
                if (i13 > 0) {
                    int min2 = Math.min(i11, i13);
                    this.out.write(bArr, i10, min2);
                    i11 -= min2;
                    this.f2454f -= min2;
                    i10 += min2;
                }
                if (i11 != 0) {
                    int i14 = this.f2452d;
                    if (i14 == 0) {
                        int a10 = a(2, bArr, i10, i11);
                        i10 += a10;
                        i11 -= a10;
                        if (this.f2451c.position() >= 2) {
                            this.f2451c.rewind();
                            if (this.f2451c.getShort() == -40) {
                                this.out.write(this.f2451c.array(), 0, 2);
                                this.f2452d = 1;
                                this.f2451c.rewind();
                                b bVar = new b(this.out, ByteOrder.BIG_ENDIAN);
                                bVar.g(-31);
                                b(bVar);
                            } else {
                                throw new IOException("Not a valid jpeg image, cannot write exif");
                            }
                        } else {
                            return;
                        }
                    } else if (i14 != 1) {
                        continue;
                    } else {
                        int a11 = a(4, bArr, i10, i11);
                        i10 += a11;
                        i11 -= a11;
                        if (this.f2451c.position() == 2 && this.f2451c.getShort() == -39) {
                            this.out.write(this.f2451c.array(), 0, 2);
                            this.f2451c.rewind();
                        }
                        if (this.f2451c.position() >= 4) {
                            this.f2451c.rewind();
                            short s10 = this.f2451c.getShort();
                            if (s10 == -31) {
                                this.f2453e = (this.f2451c.getShort() & BaseWebViewContainer.GENERAL_ERROR_CODE) - 2;
                                this.f2452d = 2;
                            } else if (!a.a(s10)) {
                                this.out.write(this.f2451c.array(), 0, 4);
                                this.f2454f = (this.f2451c.getShort() & BaseWebViewContainer.GENERAL_ERROR_CODE) - 2;
                            } else {
                                this.out.write(this.f2451c.array(), 0, 4);
                                this.f2452d = 2;
                            }
                            this.f2451c.rewind();
                        } else {
                            return;
                        }
                    }
                } else {
                    return;
                }
            }
        }
        if (i11 > 0) {
            this.out.write(bArr, i10, i11);
        }
    }

    public void write(int i10) throws IOException {
        byte[] bArr = this.f2450b;
        bArr[0] = (byte) (i10 & 255);
        write(bArr);
    }

    public void write(@NonNull byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }
}
