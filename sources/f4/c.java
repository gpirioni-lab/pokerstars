package f4;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import g4.d;
import j4.b;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ln.j0;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 72\u00020\u0001:\u0001\nB\u0001\u0012\b\b\u0002\u0010\u000e\u001a\u00020\t\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0015\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u001b\u0012\b\b\u0002\u0010\"\u001a\u00020\u0003\u0012\b\b\u0002\u0010$\u001a\u00020\u0003\u0012\n\b\u0002\u0010*\u001a\u0004\u0018\u00010%\u0012\n\b\u0002\u0010,\u001a\u0004\u0018\u00010%\u0012\n\b\u0002\u0010.\u001a\u0004\u0018\u00010%\u0012\b\b\u0002\u00102\u001a\u00020/\u0012\b\b\u0002\u00103\u001a\u00020/\u0012\b\b\u0002\u00104\u001a\u00020/¢\u0006\u0004\b5\u00106J\u0013\u0010\u0004\u001a\u00020\u00032\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0002J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016R\u0017\u0010\u000e\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0014\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u001a\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u001f\u001a\u00020\u001b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u0016\u0010\u001eR\u0017\u0010\"\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\f\u0010 \u001a\u0004\b\n\u0010!R\u0017\u0010$\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b#\u0010 \u001a\u0004\b\u0010\u0010!R\u0019\u0010*\u001a\u0004\u0018\u00010%8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0019\u0010,\u001a\u0004\u0018\u00010%8\u0006¢\u0006\f\n\u0004\b+\u0010'\u001a\u0004\b#\u0010)R\u0019\u0010.\u001a\u0004\u0018\u00010%8\u0006¢\u0006\f\n\u0004\b-\u0010'\u001a\u0004\b&\u0010)R\u0017\u00102\u001a\u00020/8\u0006¢\u0006\f\n\u0004\b(\u00100\u001a\u0004\b+\u00101R\u0017\u00103\u001a\u00020/8\u0006¢\u0006\f\n\u0004\b\u0018\u00100\u001a\u0004\b\u001c\u00101R\u0017\u00104\u001a\u00020/8\u0006¢\u0006\f\n\u0004\b\u0012\u00100\u001a\u0004\b-\u00101¨\u00068"}, d2 = {"Lf4/c;", "", "other", "", "equals", "", "hashCode", "", "toString", "Lln/j0;", "a", "Lln/j0;", "e", "()Lln/j0;", "dispatcher", "Lj4/b;", "b", "Lj4/b;", "l", "()Lj4/b;", "transition", "Lg4/d;", "c", "Lg4/d;", "k", "()Lg4/d;", "precision", "Landroid/graphics/Bitmap$Config;", "d", "Landroid/graphics/Bitmap$Config;", "()Landroid/graphics/Bitmap$Config;", "bitmapConfig", "Z", "()Z", "allowHardware", "f", "allowRgb565", "Landroid/graphics/drawable/Drawable;", "g", "Landroid/graphics/drawable/Drawable;", "j", "()Landroid/graphics/drawable/Drawable;", "placeholder", "h", "error", "i", "fallback", "Lf4/b;", "Lf4/b;", "()Lf4/b;", "memoryCachePolicy", "diskCachePolicy", "networkCachePolicy", "<init>", "(Lln/j0;Lj4/b;Lg4/d;Landroid/graphics/Bitmap$Config;ZZLandroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Lf4/b;Lf4/b;Lf4/b;)V", "n", "coil-base_release"}, k = 1, mv = {1, 4, 0})
public final class c {
    @NotNull

    /* renamed from: m  reason: collision with root package name */
    public static final c f11159m = new c((j0) null, (b) null, (d) null, (Bitmap.Config) null, false, false, (Drawable) null, (Drawable) null, (Drawable) null, (b) null, (b) null, (b) null, 4095, (DefaultConstructorMarker) null);

    /* renamed from: n  reason: collision with root package name */
    public static final a f11160n = new a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final j0 f11161a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final b f11162b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final d f11163c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final Bitmap.Config f11164d;

    /* renamed from: e  reason: collision with root package name */
    private final boolean f11165e;

    /* renamed from: f  reason: collision with root package name */
    private final boolean f11166f;

    /* renamed from: g  reason: collision with root package name */
    private final Drawable f11167g;

    /* renamed from: h  reason: collision with root package name */
    private final Drawable f11168h;

    /* renamed from: i  reason: collision with root package name */
    private final Drawable f11169i;
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    private final b f11170j;
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    private final b f11171k;
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    private final b f11172l;

    @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Lf4/c$a;", "", "Lf4/c;", "INSTANCE", "Lf4/c;", "<init>", "()V", "coil-base_release"}, k = 1, mv = {1, 4, 0})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public c() {
        this((j0) null, (b) null, (d) null, (Bitmap.Config) null, false, false, (Drawable) null, (Drawable) null, (Drawable) null, (b) null, (b) null, (b) null, 4095, (DefaultConstructorMarker) null);
    }

    public c(@NotNull j0 j0Var, @NotNull b bVar, @NotNull d dVar, @NotNull Bitmap.Config config, boolean z10, boolean z11, Drawable drawable, Drawable drawable2, Drawable drawable3, @NotNull b bVar2, @NotNull b bVar3, @NotNull b bVar4) {
        this.f11161a = j0Var;
        this.f11162b = bVar;
        this.f11163c = dVar;
        this.f11164d = config;
        this.f11165e = z10;
        this.f11166f = z11;
        this.f11167g = drawable;
        this.f11168h = drawable2;
        this.f11169i = drawable3;
        this.f11170j = bVar2;
        this.f11171k = bVar3;
        this.f11172l = bVar4;
    }

    public final boolean a() {
        return this.f11165e;
    }

    public final boolean b() {
        return this.f11166f;
    }

    @NotNull
    public final Bitmap.Config c() {
        return this.f11164d;
    }

    @NotNull
    public final b d() {
        return this.f11171k;
    }

    @NotNull
    public final j0 e() {
        return this.f11161a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof c) {
            c cVar = (c) obj;
            return Intrinsics.a(this.f11161a, cVar.f11161a) && Intrinsics.a(this.f11162b, cVar.f11162b) && this.f11163c == cVar.f11163c && this.f11164d == cVar.f11164d && this.f11165e == cVar.f11165e && this.f11166f == cVar.f11166f && Intrinsics.a(this.f11167g, cVar.f11167g) && Intrinsics.a(this.f11168h, cVar.f11168h) && Intrinsics.a(this.f11169i, cVar.f11169i) && this.f11170j == cVar.f11170j && this.f11171k == cVar.f11171k && this.f11172l == cVar.f11172l;
        }
    }

    public final Drawable f() {
        return this.f11168h;
    }

    public final Drawable g() {
        return this.f11169i;
    }

    @NotNull
    public final b h() {
        return this.f11170j;
    }

    public int hashCode() {
        int i10;
        int i11;
        int hashCode = ((((((((((this.f11161a.hashCode() * 31) + this.f11162b.hashCode()) * 31) + this.f11163c.hashCode()) * 31) + this.f11164d.hashCode()) * 31) + androidx.privacysandbox.ads.adservices.topics.a.a(this.f11165e)) * 31) + androidx.privacysandbox.ads.adservices.topics.a.a(this.f11166f)) * 31;
        Drawable drawable = this.f11167g;
        int i12 = 0;
        if (drawable != null) {
            i10 = drawable.hashCode();
        } else {
            i10 = 0;
        }
        int i13 = (hashCode + i10) * 31;
        Drawable drawable2 = this.f11168h;
        if (drawable2 != null) {
            i11 = drawable2.hashCode();
        } else {
            i11 = 0;
        }
        int i14 = (i13 + i11) * 31;
        Drawable drawable3 = this.f11169i;
        if (drawable3 != null) {
            i12 = drawable3.hashCode();
        }
        return ((((((i14 + i12) * 31) + this.f11170j.hashCode()) * 31) + this.f11171k.hashCode()) * 31) + this.f11172l.hashCode();
    }

    @NotNull
    public final b i() {
        return this.f11172l;
    }

    public final Drawable j() {
        return this.f11167g;
    }

    @NotNull
    public final d k() {
        return this.f11163c;
    }

    @NotNull
    public final b l() {
        return this.f11162b;
    }

    @NotNull
    public String toString() {
        return "DefaultRequestOptions(dispatcher=" + this.f11161a + ", transition=" + this.f11162b + ", precision=" + this.f11163c + ", " + "bitmapConfig=" + this.f11164d + ", allowHardware=" + this.f11165e + ", allowRgb565=" + this.f11166f + ", " + "placeholder=" + this.f11167g + ", error=" + this.f11168h + ", fallback=" + this.f11169i + ", memoryCachePolicy=" + this.f11170j + ", " + "diskCachePolicy=" + this.f11171k + ", networkCachePolicy=" + this.f11172l + ')';
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ c(ln.j0 r13, j4.b r14, g4.d r15, android.graphics.Bitmap.Config r16, boolean r17, boolean r18, android.graphics.drawable.Drawable r19, android.graphics.drawable.Drawable r20, android.graphics.drawable.Drawable r21, f4.b r22, f4.b r23, f4.b r24, int r25, kotlin.jvm.internal.DefaultConstructorMarker r26) {
        /*
            r12 = this;
            r0 = r25
            r1 = r0 & 1
            if (r1 == 0) goto L_0x000b
            ln.j0 r1 = ln.c1.b()
            goto L_0x000c
        L_0x000b:
            r1 = r13
        L_0x000c:
            r2 = r0 & 2
            if (r2 == 0) goto L_0x0013
            j4.b r2 = j4.b.f11754a
            goto L_0x0014
        L_0x0013:
            r2 = r14
        L_0x0014:
            r3 = r0 & 4
            if (r3 == 0) goto L_0x001b
            g4.d r3 = g4.d.AUTOMATIC
            goto L_0x001c
        L_0x001b:
            r3 = r15
        L_0x001c:
            r4 = r0 & 8
            if (r4 == 0) goto L_0x0027
            k4.m r4 = k4.m.f11864a
            android.graphics.Bitmap$Config r4 = r4.d()
            goto L_0x0029
        L_0x0027:
            r4 = r16
        L_0x0029:
            r5 = r0 & 16
            if (r5 == 0) goto L_0x002f
            r5 = 1
            goto L_0x0031
        L_0x002f:
            r5 = r17
        L_0x0031:
            r6 = r0 & 32
            if (r6 == 0) goto L_0x0037
            r6 = 0
            goto L_0x0039
        L_0x0037:
            r6 = r18
        L_0x0039:
            r7 = r0 & 64
            r8 = 0
            if (r7 == 0) goto L_0x0040
            r7 = r8
            goto L_0x0042
        L_0x0040:
            r7 = r19
        L_0x0042:
            r9 = r0 & 128(0x80, float:1.794E-43)
            if (r9 == 0) goto L_0x0048
            r9 = r8
            goto L_0x004a
        L_0x0048:
            r9 = r20
        L_0x004a:
            r10 = r0 & 256(0x100, float:3.59E-43)
            if (r10 == 0) goto L_0x004f
            goto L_0x0051
        L_0x004f:
            r8 = r21
        L_0x0051:
            r10 = r0 & 512(0x200, float:7.175E-43)
            if (r10 == 0) goto L_0x0058
            f4.b r10 = f4.b.ENABLED
            goto L_0x005a
        L_0x0058:
            r10 = r22
        L_0x005a:
            r11 = r0 & 1024(0x400, float:1.435E-42)
            if (r11 == 0) goto L_0x0061
            f4.b r11 = f4.b.ENABLED
            goto L_0x0063
        L_0x0061:
            r11 = r23
        L_0x0063:
            r0 = r0 & 2048(0x800, float:2.87E-42)
            if (r0 == 0) goto L_0x006a
            f4.b r0 = f4.b.ENABLED
            goto L_0x006c
        L_0x006a:
            r0 = r24
        L_0x006c:
            r13 = r12
            r14 = r1
            r15 = r2
            r16 = r3
            r17 = r4
            r18 = r5
            r19 = r6
            r20 = r7
            r21 = r9
            r22 = r8
            r23 = r10
            r24 = r11
            r25 = r0
            r13.<init>(r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: f4.c.<init>(ln.j0, j4.b, g4.d, android.graphics.Bitmap$Config, boolean, boolean, android.graphics.drawable.Drawable, android.graphics.drawable.Drawable, android.graphics.drawable.Drawable, f4.b, f4.b, f4.b, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
