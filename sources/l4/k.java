package l4;

import android.graphics.Rect;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import q4.c;
import q4.d;
import q4.h;
import t4.e;
import x4.f;

public class k {

    /* renamed from: a  reason: collision with root package name */
    private final t0 f12000a = new t0();

    /* renamed from: b  reason: collision with root package name */
    private final HashSet<String> f12001b = new HashSet<>();

    /* renamed from: c  reason: collision with root package name */
    private Map<String, List<e>> f12002c;

    /* renamed from: d  reason: collision with root package name */
    private Map<String, k0> f12003d;

    /* renamed from: e  reason: collision with root package name */
    private Map<String, c> f12004e;

    /* renamed from: f  reason: collision with root package name */
    private List<h> f12005f;

    /* renamed from: g  reason: collision with root package name */
    private androidx.collection.h<d> f12006g;

    /* renamed from: h  reason: collision with root package name */
    private androidx.collection.d<e> f12007h;

    /* renamed from: i  reason: collision with root package name */
    private List<e> f12008i;

    /* renamed from: j  reason: collision with root package name */
    private Rect f12009j;

    /* renamed from: k  reason: collision with root package name */
    private float f12010k;

    /* renamed from: l  reason: collision with root package name */
    private float f12011l;

    /* renamed from: m  reason: collision with root package name */
    private float f12012m;

    /* renamed from: n  reason: collision with root package name */
    private boolean f12013n;

    /* renamed from: o  reason: collision with root package name */
    private int f12014o = 0;

    public void a(String str) {
        f.c(str);
        this.f12001b.add(str);
    }

    public Rect b() {
        return this.f12009j;
    }

    public androidx.collection.h<d> c() {
        return this.f12006g;
    }

    public float d() {
        return (float) ((long) ((e() / this.f12012m) * 1000.0f));
    }

    public float e() {
        return this.f12011l - this.f12010k;
    }

    public float f() {
        return this.f12011l;
    }

    public Map<String, c> g() {
        return this.f12004e;
    }

    public float h(float f10) {
        return x4.k.i(this.f12010k, this.f12011l, f10);
    }

    public float i() {
        return this.f12012m;
    }

    public Map<String, k0> j() {
        return this.f12003d;
    }

    public List<e> k() {
        return this.f12008i;
    }

    @Nullable
    public h l(String str) {
        int size = this.f12005f.size();
        for (int i10 = 0; i10 < size; i10++) {
            h hVar = this.f12005f.get(i10);
            if (hVar.a(str)) {
                return hVar;
            }
        }
        return null;
    }

    public int m() {
        return this.f12014o;
    }

    public t0 n() {
        return this.f12000a;
    }

    @Nullable
    public List<e> o(String str) {
        return this.f12002c.get(str);
    }

    public float p() {
        return this.f12010k;
    }

    public boolean q() {
        return this.f12013n;
    }

    public void r(int i10) {
        this.f12014o += i10;
    }

    public void s(Rect rect, float f10, float f11, float f12, List<e> list, androidx.collection.d<e> dVar, Map<String, List<e>> map, Map<String, k0> map2, androidx.collection.h<d> hVar, Map<String, c> map3, List<h> list2) {
        this.f12009j = rect;
        this.f12010k = f10;
        this.f12011l = f11;
        this.f12012m = f12;
        this.f12008i = list;
        this.f12007h = dVar;
        this.f12002c = map;
        this.f12003d = map2;
        this.f12006g = hVar;
        this.f12004e = map3;
        this.f12005f = list2;
    }

    public e t(long j10) {
        return this.f12007h.h(j10);
    }

    @NonNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("LottieComposition:\n");
        for (e y10 : this.f12008i) {
            sb2.append(y10.y("\t"));
        }
        return sb2.toString();
    }

    public void u(boolean z10) {
        this.f12013n = z10;
    }

    public void v(boolean z10) {
        this.f12000a.b(z10);
    }
}
