package q4;

import android.graphics.PointF;
import androidx.annotation.Nullable;

public class b {

    /* renamed from: a  reason: collision with root package name */
    public String f13885a;

    /* renamed from: b  reason: collision with root package name */
    public String f13886b;

    /* renamed from: c  reason: collision with root package name */
    public float f13887c;

    /* renamed from: d  reason: collision with root package name */
    public a f13888d;

    /* renamed from: e  reason: collision with root package name */
    public int f13889e;

    /* renamed from: f  reason: collision with root package name */
    public float f13890f;

    /* renamed from: g  reason: collision with root package name */
    public float f13891g;

    /* renamed from: h  reason: collision with root package name */
    public int f13892h;

    /* renamed from: i  reason: collision with root package name */
    public int f13893i;

    /* renamed from: j  reason: collision with root package name */
    public float f13894j;

    /* renamed from: k  reason: collision with root package name */
    public boolean f13895k;
    @Nullable

    /* renamed from: l  reason: collision with root package name */
    public PointF f13896l;
    @Nullable

    /* renamed from: m  reason: collision with root package name */
    public PointF f13897m;

    public enum a {
        LEFT_ALIGN,
        RIGHT_ALIGN,
        CENTER
    }

    public b(String str, String str2, float f10, a aVar, int i10, float f11, float f12, int i11, int i12, float f13, boolean z10, PointF pointF, PointF pointF2) {
        a(str, str2, f10, aVar, i10, f11, f12, i11, i12, f13, z10, pointF, pointF2);
    }

    public void a(String str, String str2, float f10, a aVar, int i10, float f11, float f12, int i11, int i12, float f13, boolean z10, PointF pointF, PointF pointF2) {
        this.f13885a = str;
        this.f13886b = str2;
        this.f13887c = f10;
        this.f13888d = aVar;
        this.f13889e = i10;
        this.f13890f = f11;
        this.f13891g = f12;
        this.f13892h = i11;
        this.f13893i = i12;
        this.f13894j = f13;
        this.f13895k = z10;
        this.f13896l = pointF;
        this.f13897m = pointF2;
    }

    public int hashCode() {
        int hashCode = (((((int) (((float) (((this.f13885a.hashCode() * 31) + this.f13886b.hashCode()) * 31)) + this.f13887c)) * 31) + this.f13888d.ordinal()) * 31) + this.f13889e;
        long floatToRawIntBits = (long) Float.floatToRawIntBits(this.f13890f);
        return (((hashCode * 31) + ((int) (floatToRawIntBits ^ (floatToRawIntBits >>> 32)))) * 31) + this.f13892h;
    }

    public b() {
    }
}
