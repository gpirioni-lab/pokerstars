package z3;

import g4.b;
import g4.c;
import g4.f;
import g4.g;
import kotlin.Metadata;
import okio.h;
import org.jetbrains.annotations.NotNull;
import sk.r;

@Metadata(bv = {}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u001f\u0010 J8\u0010\t\u001a\u00020\u00022\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u00022\b\b\u0001\u0010\u0006\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0007J8\u0010\u000b\u001a\u00020\n2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u00022\b\b\u0001\u0010\u0006\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0007J8\u0010\f\u001a\u00020\n2\b\b\u0001\u0010\u0003\u001a\u00020\n2\b\b\u0001\u0010\u0004\u001a\u00020\n2\b\b\u0001\u0010\u0005\u001a\u00020\n2\b\b\u0001\u0010\u0006\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u0007H\u0007J(\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u0007H\u0007R\u0014\u0010\u0013\u001a\u00020\u00118\u0002X\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\u00118\u0002X\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00118\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0012R\u0014\u0010\u0018\u001a\u00020\u00118\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0012R\u0014\u0010\u001a\u001a\u00020\u00118\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0012R\u0014\u0010\u001c\u001a\u00020\u00118\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0012R\u0014\u0010\u001e\u001a\u00020\u00118\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0012¨\u0006!"}, d2 = {"Lz3/e;", "", "", "srcWidth", "srcHeight", "dstWidth", "dstHeight", "Lg4/f;", "scale", "a", "", "d", "c", "Lg4/g;", "dstSize", "Lg4/c;", "b", "Lokio/h;", "Lokio/h;", "GIF_HEADER", "WEBP_HEADER_RIFF", "WEBP_HEADER_WEBP", "WEBP_HEADER_VPX8", "e", "HEIF_HEADER_FTYP", "f", "HEIF_HEADER_MSF1", "g", "HEIF_HEADER_HEVC", "h", "HEIF_HEADER_HEVX", "<init>", "()V", "coil-base_release"}, k = 1, mv = {1, 4, 0})
public final class e {

    /* renamed from: a  reason: collision with root package name */
    private static final h f16367a;

    /* renamed from: b  reason: collision with root package name */
    private static final h f16368b;

    /* renamed from: c  reason: collision with root package name */
    private static final h f16369c;

    /* renamed from: d  reason: collision with root package name */
    private static final h f16370d;

    /* renamed from: e  reason: collision with root package name */
    private static final h f16371e;

    /* renamed from: f  reason: collision with root package name */
    private static final h f16372f;

    /* renamed from: g  reason: collision with root package name */
    private static final h f16373g;

    /* renamed from: h  reason: collision with root package name */
    private static final h f16374h;

    /* renamed from: i  reason: collision with root package name */
    public static final e f16375i = new e();

    static {
        h.a aVar = h.f44232d;
        f16367a = aVar.d("GIF");
        f16368b = aVar.d("RIFF");
        f16369c = aVar.d("WEBP");
        f16370d = aVar.d("VP8X");
        f16371e = aVar.d("ftyp");
        f16372f = aVar.d("msf1");
        f16373g = aVar.d("hevc");
        f16374h = aVar.d("hevx");
    }

    private e() {
    }

    public static final int a(int i10, int i11, int i12, int i13, @NotNull f fVar) {
        int d10 = m.d(Integer.highestOneBit(i10 / i12), 1);
        int d11 = m.d(Integer.highestOneBit(i11 / i13), 1);
        int i14 = d.f16363a[fVar.ordinal()];
        if (i14 == 1) {
            return Math.min(d10, d11);
        }
        if (i14 == 2) {
            return Math.max(d10, d11);
        }
        throw new r();
    }

    @NotNull
    public static final c b(int i10, int i11, @NotNull g gVar, @NotNull f fVar) {
        if (gVar instanceof b) {
            return new c(i10, i11);
        }
        if (gVar instanceof c) {
            c cVar = (c) gVar;
            double d10 = d(i10, i11, cVar.getWidth(), cVar.getHeight(), fVar);
            return new c(c.a(((double) i10) * d10), c.a(d10 * ((double) i11)));
        }
        throw new r();
    }

    public static final double c(double d10, double d11, double d12, double d13, @NotNull f fVar) {
        double d14 = d12 / d10;
        double d15 = d13 / d11;
        int i10 = d.f16366d[fVar.ordinal()];
        if (i10 == 1) {
            return Math.max(d14, d15);
        }
        if (i10 == 2) {
            return Math.min(d14, d15);
        }
        throw new r();
    }

    public static final double d(int i10, int i11, int i12, int i13, @NotNull f fVar) {
        double d10 = ((double) i12) / ((double) i10);
        double d11 = ((double) i13) / ((double) i11);
        int i14 = d.f16364b[fVar.ordinal()];
        if (i14 == 1) {
            return Math.max(d10, d11);
        }
        if (i14 == 2) {
            return Math.min(d10, d11);
        }
        throw new r();
    }
}
