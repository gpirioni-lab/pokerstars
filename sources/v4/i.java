package v4;

import android.graphics.PointF;
import com.google.android.exoplayer2.upstream.CmcdHeadersFactory;
import java.io.IOException;
import q4.b;
import w4.c;

public class i implements n0<b> {

    /* renamed from: a  reason: collision with root package name */
    public static final i f15841a = new i();

    /* renamed from: b  reason: collision with root package name */
    private static final c.a f15842b = c.a.a("t", "f", CmcdHeadersFactory.STREAMING_FORMAT_SS, "j", "tr", "lh", "ls", "fc", "sc", "sw", "of", "ps", "sz");

    private i() {
    }

    /* renamed from: b */
    public b a(c cVar, float f10) throws IOException {
        b.a aVar = b.a.CENTER;
        cVar.d();
        b.a aVar2 = aVar;
        String str = null;
        String str2 = null;
        PointF pointF = null;
        PointF pointF2 = null;
        float f11 = 0.0f;
        int i10 = 0;
        float f12 = 0.0f;
        float f13 = 0.0f;
        int i11 = 0;
        int i12 = 0;
        float f14 = 0.0f;
        boolean z10 = true;
        while (cVar.hasNext()) {
            switch (cVar.D(f15842b)) {
                case 0:
                    str = cVar.nextString();
                    break;
                case 1:
                    str2 = cVar.nextString();
                    break;
                case 2:
                    f11 = (float) cVar.nextDouble();
                    break;
                case 3:
                    int nextInt = cVar.nextInt();
                    aVar2 = b.a.CENTER;
                    if (nextInt <= aVar2.ordinal() && nextInt >= 0) {
                        aVar2 = b.a.values()[nextInt];
                        break;
                    }
                case 4:
                    i10 = cVar.nextInt();
                    break;
                case 5:
                    f12 = (float) cVar.nextDouble();
                    break;
                case 6:
                    f13 = (float) cVar.nextDouble();
                    break;
                case 7:
                    i11 = s.d(cVar);
                    break;
                case 8:
                    i12 = s.d(cVar);
                    break;
                case 9:
                    f14 = (float) cVar.nextDouble();
                    break;
                case 10:
                    z10 = cVar.nextBoolean();
                    break;
                case 11:
                    cVar.b();
                    PointF pointF3 = new PointF(((float) cVar.nextDouble()) * f10, ((float) cVar.nextDouble()) * f10);
                    cVar.g();
                    pointF = pointF3;
                    break;
                case 12:
                    cVar.b();
                    PointF pointF4 = new PointF(((float) cVar.nextDouble()) * f10, ((float) cVar.nextDouble()) * f10);
                    cVar.g();
                    pointF2 = pointF4;
                    break;
                default:
                    cVar.E();
                    cVar.skipValue();
                    break;
            }
        }
        c cVar2 = cVar;
        cVar.m();
        return new b(str, str2, f11, aVar2, i10, f12, f13, i11, i12, f14, z10, pointF, pointF2);
    }
}
