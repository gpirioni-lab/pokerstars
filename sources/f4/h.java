package f4;

import a4.g;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import android.widget.ImageView;
import androidx.lifecycle.m;
import coil.target.ImageViewTarget;
import d4.l;
import f4.i;
import f4.l;
import g4.d;
import g4.i;
import h4.c;
import java.util.List;
import k4.e;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ln.j0;
import okhttp3.Headers;
import org.jetbrains.annotations.NotNull;
import z3.f;

@Metadata(bv = {}, d1 = {"\u0000Ö\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001:\u0002\r\u0011BÍ\u0002\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0015\u001a\u00020\u0001\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0016\u0012\b\u0010!\u001a\u0004\u0018\u00010\u001c\u0012\b\u0010'\u001a\u0004\u0018\u00010\"\u0012\b\u0010*\u001a\u0004\u0018\u00010\"\u0012\b\u00100\u001a\u0004\u0018\u00010+\u0012\u001c\u00108\u001a\u0018\u0012\b\u0012\u0006\u0012\u0002\b\u000302\u0012\b\u0012\u0006\u0012\u0002\b\u000303\u0018\u000101\u0012\b\u0010>\u001a\u0004\u0018\u000109\u0012\f\u0010D\u001a\b\u0012\u0004\u0012\u00020@0?\u0012\u0006\u0010I\u001a\u00020E\u0012\u0006\u0010N\u001a\u00020J\u0012\u0006\u0010S\u001a\u00020O\u0012\u0006\u0010Y\u001a\u00020T\u0012\u0006\u0010_\u001a\u00020Z\u0012\u0006\u0010e\u001a\u00020`\u0012\u0006\u0010j\u001a\u00020f\u0012\u0006\u0010p\u001a\u00020k\u0012\u0006\u0010u\u001a\u00020q\u0012\u0006\u0010x\u001a\u00020\u0007\u0012\u0006\u0010y\u001a\u00020\u0007\u0012\u0006\u0010~\u001a\u00020z\u0012\u0006\u0010\u001a\u00020z\u0012\u0007\u0010\u0001\u001a\u00020z\u0012\t\u0010\u0001\u001a\u0004\u0018\u00010\t\u0012\n\u0010\u0001\u001a\u0005\u0018\u00010\u0001\u0012\t\u0010\u0001\u001a\u0004\u0018\u00010\t\u0012\n\u0010\u0001\u001a\u0005\u0018\u00010\u0001\u0012\t\u0010\u0001\u001a\u0004\u0018\u00010\t\u0012\n\u0010\u0001\u001a\u0005\u0018\u00010\u0001\u0012\b\u0010\u0001\u001a\u00030\u0001\u0012\b\u0010\u0001\u001a\u00030\u0001¢\u0006\u0006\b\u0001\u0010\u0001J\u0012\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0007J\u0013\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001H\u0002J\b\u0010\n\u001a\u00020\tH\u0016J\b\u0010\f\u001a\u00020\u000bH\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0015\u001a\u00020\u00018\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u00168\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010!\u001a\u0004\u0018\u00010\u001c8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0019\u0010'\u001a\u0004\u0018\u00010\"8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0019\u0010*\u001a\u0004\u0018\u00010\"8\u0006¢\u0006\f\n\u0004\b(\u0010$\u001a\u0004\b)\u0010&R\u0019\u00100\u001a\u0004\u0018\u00010+8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R-\u00108\u001a\u0018\u0012\b\u0012\u0006\u0012\u0002\b\u000302\u0012\b\u0012\u0006\u0012\u0002\b\u000303\u0018\u0001018\u0006¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107R\u0019\u0010>\u001a\u0004\u0018\u0001098\u0006¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=R\u001d\u0010D\u001a\b\u0012\u0004\u0012\u00020@0?8\u0006¢\u0006\f\n\u0004\b.\u0010A\u001a\u0004\bB\u0010CR\u0017\u0010I\u001a\u00020E8\u0006¢\u0006\f\n\u0004\b\u000f\u0010F\u001a\u0004\bG\u0010HR\u0017\u0010N\u001a\u00020J8\u0006¢\u0006\f\n\u0004\b\u0013\u0010K\u001a\u0004\bL\u0010MR\u0017\u0010S\u001a\u00020O8\u0006¢\u0006\f\n\u0004\b<\u0010P\u001a\u0004\bQ\u0010RR\u0017\u0010Y\u001a\u00020T8\u0006¢\u0006\f\n\u0004\bU\u0010V\u001a\u0004\bW\u0010XR\u0017\u0010_\u001a\u00020Z8\u0006¢\u0006\f\n\u0004\b[\u0010\\\u001a\u0004\b]\u0010^R\u0017\u0010e\u001a\u00020`8\u0006¢\u0006\f\n\u0004\ba\u0010b\u001a\u0004\bc\u0010dR\u0017\u0010j\u001a\u00020f8\u0006¢\u0006\f\n\u0004\bc\u0010g\u001a\u0004\bh\u0010iR\u0017\u0010p\u001a\u00020k8\u0006¢\u0006\f\n\u0004\bl\u0010m\u001a\u0004\bn\u0010oR\u0017\u0010u\u001a\u00020q8\u0006¢\u0006\f\n\u0004\br\u0010s\u001a\u0004\b:\u0010tR\u0017\u0010x\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b6\u0010v\u001a\u0004\b,\u0010wR\u0017\u0010y\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\bG\u0010v\u001a\u0004\b4\u0010wR\u0017\u0010~\u001a\u00020z8\u0006¢\u0006\f\n\u0004\bQ\u0010{\u001a\u0004\b|\u0010}R\u0017\u0010\u001a\u00020z8\u0006¢\u0006\f\n\u0004\b\u001f\u0010{\u001a\u0004\ba\u0010}R\u0019\u0010\u0001\u001a\u00020z8\u0006¢\u0006\r\n\u0004\b%\u0010{\u001a\u0005\b\u0001\u0010}R\u0018\u0010\u0001\u001a\u0004\u0018\u00010\t8\u0002X\u0004¢\u0006\u0007\n\u0005\b|\u0010\u0001R\u001a\u0010\u0001\u001a\u0005\u0018\u00010\u00018\u0002X\u0004¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u0018\u0010\u0001\u001a\u0004\u0018\u00010\t8\u0002X\u0004¢\u0006\u0007\n\u0005\bL\u0010\u0001R\u001a\u0010\u0001\u001a\u0005\u0018\u00010\u00018\u0002X\u0004¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u0018\u0010\u0001\u001a\u0004\u0018\u00010\t8\u0002X\u0004¢\u0006\u0007\n\u0005\b)\u0010\u0001R\u0019\u0010\u0001\u001a\u0005\u0018\u00010\u00018\u0002X\u0004¢\u0006\u0007\n\u0005\bn\u0010\u0001R\u001b\u0010\u0001\u001a\u00030\u00018\u0006¢\u0006\u000e\n\u0005\b]\u0010\u0001\u001a\u0005\b[\u0010\u0001R\u001b\u0010\u0001\u001a\u00030\u00018\u0006¢\u0006\u000e\n\u0005\bW\u0010\u0001\u001a\u0005\bU\u0010\u0001R\u0017\u0010\u0001\u001a\u0005\u0018\u00010\u00018F¢\u0006\b\u001a\u0006\b\u0001\u0010\u0001R\u0016\u0010\u0001\u001a\u0005\u0018\u00010\u00018F¢\u0006\u0007\u001a\u0005\bl\u0010\u0001R\u0016\u0010\u0001\u001a\u0005\u0018\u00010\u00018F¢\u0006\u0007\u001a\u0005\br\u0010\u0001¨\u0006\u0001"}, d2 = {"Lf4/h;", "", "Landroid/content/Context;", "context", "Lf4/h$a;", "J", "other", "", "equals", "", "hashCode", "", "toString", "a", "Landroid/content/Context;", "k", "()Landroid/content/Context;", "b", "Ljava/lang/Object;", "l", "()Ljava/lang/Object;", "data", "Lh4/b;", "c", "Lh4/b;", "G", "()Lh4/b;", "target", "Lf4/h$b;", "d", "Lf4/h$b;", "w", "()Lf4/h$b;", "listener", "Ld4/l;", "e", "Ld4/l;", "x", "()Ld4/l;", "memoryCacheKey", "f", "C", "placeholderMemoryCacheKey", "Landroid/graphics/ColorSpace;", "g", "Landroid/graphics/ColorSpace;", "j", "()Landroid/graphics/ColorSpace;", "colorSpace", "Lkotlin/Pair;", "La4/g;", "Ljava/lang/Class;", "h", "Lkotlin/Pair;", "t", "()Lkotlin/Pair;", "fetcher", "Lz3/f;", "i", "Lz3/f;", "m", "()Lz3/f;", "decoder", "", "Li4/a;", "Ljava/util/List;", "H", "()Ljava/util/List;", "transformations", "Lokhttp3/Headers;", "Lokhttp3/Headers;", "u", "()Lokhttp3/Headers;", "headers", "Lf4/l;", "Lf4/l;", "A", "()Lf4/l;", "parameters", "Landroidx/lifecycle/m;", "Landroidx/lifecycle/m;", "v", "()Landroidx/lifecycle/m;", "lifecycle", "Lg4/h;", "n", "Lg4/h;", "F", "()Lg4/h;", "sizeResolver", "Lg4/f;", "o", "Lg4/f;", "E", "()Lg4/f;", "scale", "Lln/j0;", "p", "Lln/j0;", "q", "()Lln/j0;", "dispatcher", "Lj4/b;", "Lj4/b;", "I", "()Lj4/b;", "transition", "Lg4/d;", "r", "Lg4/d;", "D", "()Lg4/d;", "precision", "Landroid/graphics/Bitmap$Config;", "s", "Landroid/graphics/Bitmap$Config;", "()Landroid/graphics/Bitmap$Config;", "bitmapConfig", "Z", "()Z", "allowHardware", "allowRgb565", "Lf4/b;", "Lf4/b;", "y", "()Lf4/b;", "memoryCachePolicy", "diskCachePolicy", "z", "networkCachePolicy", "Ljava/lang/Integer;", "placeholderResId", "Landroid/graphics/drawable/Drawable;", "Landroid/graphics/drawable/Drawable;", "placeholderDrawable", "errorResId", "B", "errorDrawable", "fallbackResId", "fallbackDrawable", "Lf4/d;", "Lf4/d;", "()Lf4/d;", "defined", "Lf4/c;", "Lf4/c;", "()Lf4/c;", "defaults", "()Landroid/graphics/drawable/Drawable;", "placeholder", "error", "fallback", "<init>", "(Landroid/content/Context;Ljava/lang/Object;Lh4/b;Lf4/h$b;Ld4/l;Ld4/l;Landroid/graphics/ColorSpace;Lkotlin/Pair;Lz3/f;Ljava/util/List;Lokhttp3/Headers;Lf4/l;Landroidx/lifecycle/m;Lg4/h;Lg4/f;Lln/j0;Lj4/b;Lg4/d;Landroid/graphics/Bitmap$Config;ZZLf4/b;Lf4/b;Lf4/b;Ljava/lang/Integer;Landroid/graphics/drawable/Drawable;Ljava/lang/Integer;Landroid/graphics/drawable/Drawable;Ljava/lang/Integer;Landroid/graphics/drawable/Drawable;Lf4/d;Lf4/c;)V", "coil-base_release"}, k = 1, mv = {1, 4, 0})
public final class h {
    /* access modifiers changed from: private */
    public final Integer A;
    /* access modifiers changed from: private */
    public final Drawable B;
    /* access modifiers changed from: private */
    public final Integer C;
    /* access modifiers changed from: private */
    public final Drawable D;
    @NotNull
    private final d E;
    @NotNull
    private final c F;
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final Context f11191a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final Object f11192b;

    /* renamed from: c  reason: collision with root package name */
    private final h4.b f11193c;

    /* renamed from: d  reason: collision with root package name */
    private final b f11194d;

    /* renamed from: e  reason: collision with root package name */
    private final l f11195e;

    /* renamed from: f  reason: collision with root package name */
    private final l f11196f;

    /* renamed from: g  reason: collision with root package name */
    private final ColorSpace f11197g;

    /* renamed from: h  reason: collision with root package name */
    private final Pair<g<?>, Class<?>> f11198h;

    /* renamed from: i  reason: collision with root package name */
    private final f f11199i;
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    private final List<i4.a> f11200j;
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    private final Headers f11201k;
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    private final l f11202l;
    @NotNull

    /* renamed from: m  reason: collision with root package name */
    private final m f11203m;
    @NotNull

    /* renamed from: n  reason: collision with root package name */
    private final g4.h f11204n;
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    private final g4.f f11205o;
    @NotNull

    /* renamed from: p  reason: collision with root package name */
    private final j0 f11206p;
    @NotNull

    /* renamed from: q  reason: collision with root package name */
    private final j4.b f11207q;
    @NotNull

    /* renamed from: r  reason: collision with root package name */
    private final d f11208r;
    @NotNull

    /* renamed from: s  reason: collision with root package name */
    private final Bitmap.Config f11209s;

    /* renamed from: t  reason: collision with root package name */
    private final boolean f11210t;

    /* renamed from: u  reason: collision with root package name */
    private final boolean f11211u;
    @NotNull

    /* renamed from: v  reason: collision with root package name */
    private final b f11212v;
    @NotNull

    /* renamed from: w  reason: collision with root package name */
    private final b f11213w;
    @NotNull

    /* renamed from: x  reason: collision with root package name */
    private final b f11214x;
    /* access modifiers changed from: private */

    /* renamed from: y  reason: collision with root package name */
    public final Integer f11215y;
    /* access modifiers changed from: private */

    /* renamed from: z  reason: collision with root package name */
    public final Drawable f11216z;

    @Metadata(bv = {}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0017J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0017J\u0018\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0017J\u0018\u0010\f\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0017¨\u0006\r"}, d2 = {"Lf4/h$b;", "", "Lf4/h;", "request", "", "c", "a", "", "throwable", "d", "Lf4/i$a;", "metadata", "b", "coil-base_release"}, k = 1, mv = {1, 4, 0})
    public interface b {
        void a(@NotNull h hVar);

        void b(@NotNull h hVar, @NotNull i.a aVar);

        void c(@NotNull h hVar);

        void d(@NotNull h hVar, @NotNull Throwable th2);
    }

    private h(Context context, Object obj, h4.b bVar, b bVar2, l lVar, l lVar2, ColorSpace colorSpace, Pair<? extends g<?>, ? extends Class<?>> pair, f fVar, List<? extends i4.a> list, Headers headers, l lVar3, m mVar, g4.h hVar, g4.f fVar2, j0 j0Var, j4.b bVar3, d dVar, Bitmap.Config config, boolean z10, boolean z11, b bVar4, b bVar5, b bVar6, Integer num, Drawable drawable, Integer num2, Drawable drawable2, Integer num3, Drawable drawable3, d dVar2, c cVar) {
        this.f11191a = context;
        this.f11192b = obj;
        this.f11193c = bVar;
        this.f11194d = bVar2;
        this.f11195e = lVar;
        this.f11196f = lVar2;
        this.f11197g = colorSpace;
        this.f11198h = pair;
        this.f11199i = fVar;
        this.f11200j = list;
        this.f11201k = headers;
        this.f11202l = lVar3;
        this.f11203m = mVar;
        this.f11204n = hVar;
        this.f11205o = fVar2;
        this.f11206p = j0Var;
        this.f11207q = bVar3;
        this.f11208r = dVar;
        this.f11209s = config;
        this.f11210t = z10;
        this.f11211u = z11;
        this.f11212v = bVar4;
        this.f11213w = bVar5;
        this.f11214x = bVar6;
        this.f11215y = num;
        this.f11216z = drawable;
        this.A = num2;
        this.B = drawable2;
        this.C = num3;
        this.D = drawable3;
        this.E = dVar2;
        this.F = cVar;
    }

    public static /* synthetic */ a K(h hVar, Context context, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            context = hVar.f11191a;
        }
        return hVar.J(context);
    }

    @NotNull
    public final l A() {
        return this.f11202l;
    }

    public final Drawable B() {
        return k4.h.c(this, this.f11216z, this.f11215y, this.F.j());
    }

    public final l C() {
        return this.f11196f;
    }

    @NotNull
    public final d D() {
        return this.f11208r;
    }

    @NotNull
    public final g4.f E() {
        return this.f11205o;
    }

    @NotNull
    public final g4.h F() {
        return this.f11204n;
    }

    public final h4.b G() {
        return this.f11193c;
    }

    @NotNull
    public final List<i4.a> H() {
        return this.f11200j;
    }

    @NotNull
    public final j4.b I() {
        return this.f11207q;
    }

    @NotNull
    public final a J(@NotNull Context context) {
        return new a(this, context);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof h) {
            h hVar = (h) obj;
            return Intrinsics.a(this.f11191a, hVar.f11191a) && Intrinsics.a(this.f11192b, hVar.f11192b) && Intrinsics.a(this.f11193c, hVar.f11193c) && Intrinsics.a(this.f11194d, hVar.f11194d) && Intrinsics.a(this.f11195e, hVar.f11195e) && Intrinsics.a(this.f11196f, hVar.f11196f) && Intrinsics.a(this.f11197g, hVar.f11197g) && Intrinsics.a(this.f11198h, hVar.f11198h) && Intrinsics.a(this.f11199i, hVar.f11199i) && Intrinsics.a(this.f11200j, hVar.f11200j) && Intrinsics.a(this.f11201k, hVar.f11201k) && Intrinsics.a(this.f11202l, hVar.f11202l) && Intrinsics.a(this.f11203m, hVar.f11203m) && Intrinsics.a(this.f11204n, hVar.f11204n) && this.f11205o == hVar.f11205o && Intrinsics.a(this.f11206p, hVar.f11206p) && Intrinsics.a(this.f11207q, hVar.f11207q) && this.f11208r == hVar.f11208r && this.f11209s == hVar.f11209s && this.f11210t == hVar.f11210t && this.f11211u == hVar.f11211u && this.f11212v == hVar.f11212v && this.f11213w == hVar.f11213w && this.f11214x == hVar.f11214x && Intrinsics.a(this.f11215y, hVar.f11215y) && Intrinsics.a(this.f11216z, hVar.f11216z) && Intrinsics.a(this.A, hVar.A) && Intrinsics.a(this.B, hVar.B) && Intrinsics.a(this.C, hVar.C) && Intrinsics.a(this.D, hVar.D) && Intrinsics.a(this.E, hVar.E) && Intrinsics.a(this.F, hVar.F);
        }
    }

    public final boolean g() {
        return this.f11210t;
    }

    public final boolean h() {
        return this.f11211u;
    }

    public int hashCode() {
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int hashCode = ((this.f11191a.hashCode() * 31) + this.f11192b.hashCode()) * 31;
        h4.b bVar = this.f11193c;
        int i22 = 0;
        if (bVar != null) {
            i10 = bVar.hashCode();
        } else {
            i10 = 0;
        }
        int i23 = (hashCode + i10) * 31;
        b bVar2 = this.f11194d;
        if (bVar2 != null) {
            i11 = bVar2.hashCode();
        } else {
            i11 = 0;
        }
        int i24 = (i23 + i11) * 31;
        l lVar = this.f11195e;
        if (lVar != null) {
            i12 = lVar.hashCode();
        } else {
            i12 = 0;
        }
        int i25 = (i24 + i12) * 31;
        l lVar2 = this.f11196f;
        if (lVar2 != null) {
            i13 = lVar2.hashCode();
        } else {
            i13 = 0;
        }
        int i26 = (i25 + i13) * 31;
        ColorSpace colorSpace = this.f11197g;
        if (colorSpace != null) {
            i14 = colorSpace.hashCode();
        } else {
            i14 = 0;
        }
        int i27 = (i26 + i14) * 31;
        Pair<g<?>, Class<?>> pair = this.f11198h;
        if (pair != null) {
            i15 = pair.hashCode();
        } else {
            i15 = 0;
        }
        int i28 = (i27 + i15) * 31;
        f fVar = this.f11199i;
        if (fVar != null) {
            i16 = fVar.hashCode();
        } else {
            i16 = 0;
        }
        int hashCode2 = (((((((((((((((((((((((((((((((i28 + i16) * 31) + this.f11200j.hashCode()) * 31) + this.f11201k.hashCode()) * 31) + this.f11202l.hashCode()) * 31) + this.f11203m.hashCode()) * 31) + this.f11204n.hashCode()) * 31) + this.f11205o.hashCode()) * 31) + this.f11206p.hashCode()) * 31) + this.f11207q.hashCode()) * 31) + this.f11208r.hashCode()) * 31) + this.f11209s.hashCode()) * 31) + androidx.privacysandbox.ads.adservices.topics.a.a(this.f11210t)) * 31) + androidx.privacysandbox.ads.adservices.topics.a.a(this.f11211u)) * 31) + this.f11212v.hashCode()) * 31) + this.f11213w.hashCode()) * 31) + this.f11214x.hashCode()) * 31;
        Integer num = this.f11215y;
        if (num != null) {
            i17 = num.intValue();
        } else {
            i17 = 0;
        }
        int i29 = (hashCode2 + i17) * 31;
        Drawable drawable = this.f11216z;
        if (drawable != null) {
            i18 = drawable.hashCode();
        } else {
            i18 = 0;
        }
        int i30 = (i29 + i18) * 31;
        Integer num2 = this.A;
        if (num2 != null) {
            i19 = num2.intValue();
        } else {
            i19 = 0;
        }
        int i31 = (i30 + i19) * 31;
        Drawable drawable2 = this.B;
        if (drawable2 != null) {
            i20 = drawable2.hashCode();
        } else {
            i20 = 0;
        }
        int i32 = (i31 + i20) * 31;
        Integer num3 = this.C;
        if (num3 != null) {
            i21 = num3.intValue();
        } else {
            i21 = 0;
        }
        int i33 = (i32 + i21) * 31;
        Drawable drawable3 = this.D;
        if (drawable3 != null) {
            i22 = drawable3.hashCode();
        }
        return ((((i33 + i22) * 31) + this.E.hashCode()) * 31) + this.F.hashCode();
    }

    @NotNull
    public final Bitmap.Config i() {
        return this.f11209s;
    }

    public final ColorSpace j() {
        return this.f11197g;
    }

    @NotNull
    public final Context k() {
        return this.f11191a;
    }

    @NotNull
    public final Object l() {
        return this.f11192b;
    }

    public final f m() {
        return this.f11199i;
    }

    @NotNull
    public final c n() {
        return this.F;
    }

    @NotNull
    public final d o() {
        return this.E;
    }

    @NotNull
    public final b p() {
        return this.f11213w;
    }

    @NotNull
    public final j0 q() {
        return this.f11206p;
    }

    public final Drawable r() {
        return k4.h.c(this, this.B, this.A, this.F.f());
    }

    public final Drawable s() {
        return k4.h.c(this, this.D, this.C, this.F.g());
    }

    public final Pair<g<?>, Class<?>> t() {
        return this.f11198h;
    }

    @NotNull
    public String toString() {
        return "ImageRequest(context=" + this.f11191a + ", data=" + this.f11192b + ", target=" + this.f11193c + ", listener=" + this.f11194d + ", " + "memoryCacheKey=" + this.f11195e + ", placeholderMemoryCacheKey=" + this.f11196f + ", " + "colorSpace=" + this.f11197g + ", fetcher=" + this.f11198h + ", decoder=" + this.f11199i + ", transformations=" + this.f11200j + ", " + "headers=" + this.f11201k + ", parameters=" + this.f11202l + ", lifecycle=" + this.f11203m + ", sizeResolver=" + this.f11204n + ", " + "scale=" + this.f11205o + ", dispatcher=" + this.f11206p + ", transition=" + this.f11207q + ", precision=" + this.f11208r + ", " + "bitmapConfig=" + this.f11209s + ", allowHardware=" + this.f11210t + ", allowRgb565=" + this.f11211u + ", " + "memoryCachePolicy=" + this.f11212v + ", diskCachePolicy=" + this.f11213w + ", " + "networkCachePolicy=" + this.f11214x + ", placeholderResId=" + this.f11215y + ", " + "placeholderDrawable=" + this.f11216z + ", errorResId=" + this.A + ", errorDrawable=" + this.B + ", " + "fallbackResId=" + this.C + ", fallbackDrawable=" + this.D + ", defined=" + this.E + ", defaults=" + this.F + ')';
    }

    @NotNull
    public final Headers u() {
        return this.f11201k;
    }

    @NotNull
    public final m v() {
        return this.f11203m;
    }

    public final b w() {
        return this.f11194d;
    }

    public final l x() {
        return this.f11195e;
    }

    @NotNull
    public final b y() {
        return this.f11212v;
    }

    @NotNull
    public final b z() {
        return this.f11214x;
    }

    public /* synthetic */ h(Context context, Object obj, h4.b bVar, b bVar2, l lVar, l lVar2, ColorSpace colorSpace, Pair pair, f fVar, List list, Headers headers, l lVar3, m mVar, g4.h hVar, g4.f fVar2, j0 j0Var, j4.b bVar3, d dVar, Bitmap.Config config, boolean z10, boolean z11, b bVar4, b bVar5, b bVar6, Integer num, Drawable drawable, Integer num2, Drawable drawable2, Integer num3, Drawable drawable3, d dVar2, c cVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, obj, bVar, bVar2, lVar, lVar2, colorSpace, pair, fVar, list, headers, lVar3, mVar, hVar, fVar2, j0Var, bVar3, dVar, config, z10, z11, bVar4, bVar5, bVar6, num, drawable, num2, drawable2, num3, drawable3, dVar2, cVar);
    }

    @Metadata(bv = {}, d1 = {"\u0000Ö\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0016\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u001a\u001a\u00020\u0018¢\u0006\u0004\bz\u0010{B\u001b\b\u0017\u0012\u0006\u0010|\u001a\u00020\u0016\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0018¢\u0006\u0004\bz\u0010}J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J\b\u0010\u0006\u001a\u00020\u0005H\u0002J\b\u0010\b\u001a\u00020\u0007H\u0002J\b\u0010\n\u001a\u00020\tH\u0002J\u0010\u0010\f\u001a\u00020\u00002\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001J\u000e\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\rJ\u0010\u0010\u0012\u001a\u00020\u00002\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010J\u000e\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u0013J\u0006\u0010\u0017\u001a\u00020\u0016R\u0014\u0010\u001a\u001a\u00020\u00188\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0019R\u0016\u0010\u0014\u001a\u00020\u00138\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u001bR\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00018\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u001cR\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0004\u0010\u001dR\u0018\u0010 \u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010\u001fR\u0018\u0010#\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\"R\u0018\u0010$\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\n\u0010\"R\u0018\u0010'\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\b\u0010&R,\u0010,\u001a\u0018\u0012\b\u0012\u0006\u0012\u0002\b\u00030)\u0012\b\u0012\u0006\u0012\u0002\b\u00030*\u0018\u00010(8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010+R\u0018\u0010/\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010.R\u001c\u00104\u001a\b\u0012\u0004\u0012\u000201008\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0018\u00108\u001a\u0004\u0018\u0001058\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0018\u0010<\u001a\u0004\u0018\u0001098\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0018\u0010?\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0018\u0010B\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u0018\u0010E\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u0018\u0010I\u001a\u0004\u0018\u00010F8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u0018\u0010M\u001a\u0004\u0018\u00010J8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bK\u0010LR\u0018\u0010Q\u001a\u0004\u0018\u00010N8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bO\u0010PR\u0018\u0010U\u001a\u0004\u0018\u00010R8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bS\u0010TR\u0018\u0010Y\u001a\u0004\u0018\u00010V8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bW\u0010XR\u0018\u0010[\u001a\u0004\u0018\u00010V8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bZ\u0010XR\u0018\u0010_\u001a\u0004\u0018\u00010\\8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b]\u0010^R\u0018\u0010a\u001a\u0004\u0018\u00010\\8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b`\u0010^R\u0018\u0010c\u001a\u0004\u0018\u00010\\8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bb\u0010^R\u0018\u0010g\u001a\u0004\u0018\u00010d8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\be\u0010fR\u0018\u0010k\u001a\u0004\u0018\u00010h8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bi\u0010jR\u0018\u0010m\u001a\u0004\u0018\u00010d8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bl\u0010fR\u0018\u0010o\u001a\u0004\u0018\u00010h8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bn\u0010jR\u0018\u0010q\u001a\u0004\u0018\u00010d8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bp\u0010fR\u0018\u0010s\u001a\u0004\u0018\u00010h8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\br\u0010jR\u0018\u0010u\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bt\u0010>R\u0018\u0010w\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bv\u0010AR\u0018\u0010y\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bx\u0010D¨\u0006~"}, d2 = {"Lf4/h$a;", "", "", "e", "d", "Landroidx/lifecycle/m;", "f", "Lg4/h;", "h", "Lg4/f;", "g", "data", "b", "Landroid/widget/ImageView;", "imageView", "i", "Lh4/b;", "target", "j", "Lf4/c;", "defaults", "c", "Lf4/h;", "a", "Landroid/content/Context;", "Landroid/content/Context;", "context", "Lf4/c;", "Ljava/lang/Object;", "Lh4/b;", "Lf4/h$b;", "Lf4/h$b;", "listener", "Ld4/l;", "Ld4/l;", "memoryCacheKey", "placeholderMemoryCacheKey", "Landroid/graphics/ColorSpace;", "Landroid/graphics/ColorSpace;", "colorSpace", "Lkotlin/Pair;", "La4/g;", "Ljava/lang/Class;", "Lkotlin/Pair;", "fetcher", "Lz3/f;", "Lz3/f;", "decoder", "", "Li4/a;", "k", "Ljava/util/List;", "transformations", "Lokhttp3/Headers$Builder;", "l", "Lokhttp3/Headers$Builder;", "headers", "Lf4/l$a;", "m", "Lf4/l$a;", "parameters", "n", "Landroidx/lifecycle/m;", "lifecycle", "o", "Lg4/h;", "sizeResolver", "p", "Lg4/f;", "scale", "Lln/j0;", "q", "Lln/j0;", "dispatcher", "Lj4/b;", "r", "Lj4/b;", "transition", "Lg4/d;", "s", "Lg4/d;", "precision", "Landroid/graphics/Bitmap$Config;", "t", "Landroid/graphics/Bitmap$Config;", "bitmapConfig", "", "u", "Ljava/lang/Boolean;", "allowHardware", "v", "allowRgb565", "Lf4/b;", "w", "Lf4/b;", "memoryCachePolicy", "x", "diskCachePolicy", "y", "networkCachePolicy", "", "z", "Ljava/lang/Integer;", "placeholderResId", "Landroid/graphics/drawable/Drawable;", "A", "Landroid/graphics/drawable/Drawable;", "placeholderDrawable", "B", "errorResId", "C", "errorDrawable", "D", "fallbackResId", "E", "fallbackDrawable", "F", "resolvedLifecycle", "G", "resolvedSizeResolver", "H", "resolvedScale", "<init>", "(Landroid/content/Context;)V", "request", "(Lf4/h;Landroid/content/Context;)V", "coil-base_release"}, k = 1, mv = {1, 4, 0})
    public static final class a {
        private Drawable A;
        private Integer B;
        private Drawable C;
        private Integer D;
        private Drawable E;
        private m F;
        private g4.h G;
        private g4.f H;

        /* renamed from: a  reason: collision with root package name */
        private final Context f11217a;

        /* renamed from: b  reason: collision with root package name */
        private c f11218b;

        /* renamed from: c  reason: collision with root package name */
        private Object f11219c;

        /* renamed from: d  reason: collision with root package name */
        private h4.b f11220d;

        /* renamed from: e  reason: collision with root package name */
        private b f11221e;

        /* renamed from: f  reason: collision with root package name */
        private l f11222f;

        /* renamed from: g  reason: collision with root package name */
        private l f11223g;

        /* renamed from: h  reason: collision with root package name */
        private ColorSpace f11224h;

        /* renamed from: i  reason: collision with root package name */
        private Pair<? extends g<?>, ? extends Class<?>> f11225i;

        /* renamed from: j  reason: collision with root package name */
        private f f11226j;

        /* renamed from: k  reason: collision with root package name */
        private List<? extends i4.a> f11227k;

        /* renamed from: l  reason: collision with root package name */
        private Headers.Builder f11228l;

        /* renamed from: m  reason: collision with root package name */
        private l.a f11229m;

        /* renamed from: n  reason: collision with root package name */
        private m f11230n;

        /* renamed from: o  reason: collision with root package name */
        private g4.h f11231o;

        /* renamed from: p  reason: collision with root package name */
        private g4.f f11232p;

        /* renamed from: q  reason: collision with root package name */
        private j0 f11233q;

        /* renamed from: r  reason: collision with root package name */
        private j4.b f11234r;

        /* renamed from: s  reason: collision with root package name */
        private d f11235s;

        /* renamed from: t  reason: collision with root package name */
        private Bitmap.Config f11236t;

        /* renamed from: u  reason: collision with root package name */
        private Boolean f11237u;

        /* renamed from: v  reason: collision with root package name */
        private Boolean f11238v;

        /* renamed from: w  reason: collision with root package name */
        private b f11239w;

        /* renamed from: x  reason: collision with root package name */
        private b f11240x;

        /* renamed from: y  reason: collision with root package name */
        private b f11241y;

        /* renamed from: z  reason: collision with root package name */
        private Integer f11242z;

        public a(@NotNull Context context) {
            this.f11217a = context;
            this.f11218b = c.f11159m;
            this.f11219c = null;
            this.f11220d = null;
            this.f11221e = null;
            this.f11222f = null;
            this.f11223g = null;
            if (Build.VERSION.SDK_INT >= 26) {
                this.f11224h = null;
            }
            this.f11225i = null;
            this.f11226j = null;
            this.f11227k = r.j();
            this.f11228l = null;
            this.f11229m = null;
            this.f11230n = null;
            this.f11231o = null;
            this.f11232p = null;
            this.f11233q = null;
            this.f11234r = null;
            this.f11235s = null;
            this.f11236t = null;
            this.f11237u = null;
            this.f11238v = null;
            this.f11239w = null;
            this.f11240x = null;
            this.f11241y = null;
            this.f11242z = null;
            this.A = null;
            this.B = null;
            this.C = null;
            this.D = null;
            this.E = null;
            this.F = null;
            this.G = null;
            this.H = null;
        }

        private final void d() {
            this.H = null;
        }

        private final void e() {
            this.F = null;
            this.G = null;
            this.H = null;
        }

        private final m f() {
            Context context;
            h4.b bVar = this.f11220d;
            if (bVar instanceof c) {
                context = ((c) bVar).getView().getContext();
            } else {
                context = this.f11217a;
            }
            m c10 = k4.c.c(context);
            if (c10 != null) {
                return c10;
            }
            return g.f11189c;
        }

        private final g4.f g() {
            g4.h hVar = this.f11231o;
            if (hVar instanceof g4.i) {
                View view = ((g4.i) hVar).getView();
                if (view instanceof ImageView) {
                    return e.h((ImageView) view);
                }
            }
            h4.b bVar = this.f11220d;
            if (bVar instanceof c) {
                View view2 = ((c) bVar).getView();
                if (view2 instanceof ImageView) {
                    return e.h((ImageView) view2);
                }
            }
            return g4.f.FILL;
        }

        private final g4.h h() {
            h4.b bVar = this.f11220d;
            if (bVar instanceof c) {
                return i.a.b(g4.i.f11512a, ((c) bVar).getView(), false, 2, (Object) null);
            }
            return new g4.a(this.f11217a);
        }

        @NotNull
        public final h a() {
            Headers headers;
            boolean z10;
            boolean z11;
            Context context = this.f11217a;
            Object obj = this.f11219c;
            if (obj == null) {
                obj = j.f11247a;
            }
            Object obj2 = obj;
            h4.b bVar = this.f11220d;
            b bVar2 = this.f11221e;
            d4.l lVar = this.f11222f;
            d4.l lVar2 = this.f11223g;
            ColorSpace colorSpace = this.f11224h;
            Pair<? extends g<?>, ? extends Class<?>> pair = this.f11225i;
            f fVar = this.f11226j;
            List<? extends i4.a> list = this.f11227k;
            Headers.Builder builder = this.f11228l;
            l lVar3 = null;
            if (builder != null) {
                headers = builder.build();
            } else {
                headers = null;
            }
            Headers n10 = e.n(headers);
            l.a aVar = this.f11229m;
            if (aVar != null) {
                lVar3 = aVar.a();
            }
            l m10 = e.m(lVar3);
            m mVar = this.f11230n;
            if (mVar == null) {
                mVar = this.F;
            }
            if (mVar == null) {
                mVar = f();
            }
            m mVar2 = mVar;
            g4.h hVar = this.f11231o;
            if (hVar == null) {
                hVar = this.G;
            }
            if (hVar == null) {
                hVar = h();
            }
            g4.h hVar2 = hVar;
            g4.f fVar2 = this.f11232p;
            if (fVar2 == null) {
                fVar2 = this.H;
            }
            if (fVar2 == null) {
                fVar2 = g();
            }
            g4.f fVar3 = fVar2;
            j0 j0Var = this.f11233q;
            if (j0Var == null) {
                j0Var = this.f11218b.e();
            }
            j0 j0Var2 = j0Var;
            j4.b bVar3 = this.f11234r;
            if (bVar3 == null) {
                bVar3 = this.f11218b.l();
            }
            j4.b bVar4 = bVar3;
            d dVar = this.f11235s;
            if (dVar == null) {
                dVar = this.f11218b.k();
            }
            d dVar2 = dVar;
            Bitmap.Config config = this.f11236t;
            if (config == null) {
                config = this.f11218b.c();
            }
            Bitmap.Config config2 = config;
            Boolean bool = this.f11237u;
            if (bool != null) {
                z10 = bool.booleanValue();
            } else {
                z10 = this.f11218b.a();
            }
            boolean z12 = z10;
            Boolean bool2 = this.f11238v;
            if (bool2 != null) {
                z11 = bool2.booleanValue();
            } else {
                z11 = this.f11218b.b();
            }
            boolean z13 = z11;
            b bVar5 = this.f11239w;
            if (bVar5 == null) {
                bVar5 = this.f11218b.h();
            }
            b bVar6 = bVar5;
            b bVar7 = this.f11240x;
            if (bVar7 == null) {
                bVar7 = this.f11218b.d();
            }
            b bVar8 = bVar7;
            b bVar9 = this.f11241y;
            if (bVar9 == null) {
                bVar9 = this.f11218b.i();
            }
            b bVar10 = bVar9;
            d dVar3 = r37;
            m mVar3 = mVar2;
            l lVar4 = m10;
            Headers headers2 = n10;
            List<? extends i4.a> list2 = list;
            f fVar4 = fVar;
            Pair<? extends g<?>, ? extends Class<?>> pair2 = pair;
            ColorSpace colorSpace2 = colorSpace;
            d4.l lVar5 = lVar2;
            d4.l lVar6 = lVar;
            d dVar4 = new d(this.f11230n, this.f11231o, this.f11232p, this.f11233q, this.f11234r, this.f11235s, this.f11236t, this.f11237u, this.f11238v, this.f11239w, this.f11240x, this.f11241y);
            return new h(context, obj2, bVar, bVar2, lVar6, lVar5, colorSpace2, pair2, fVar4, list2, headers2, lVar4, mVar3, hVar2, fVar3, j0Var2, bVar4, dVar2, config2, z12, z13, bVar6, bVar8, bVar10, this.f11242z, this.A, this.B, this.C, this.D, this.E, dVar3, this.f11218b, (DefaultConstructorMarker) null);
        }

        @NotNull
        public final a b(Object obj) {
            this.f11219c = obj;
            return this;
        }

        @NotNull
        public final a c(@NotNull c cVar) {
            this.f11218b = cVar;
            d();
            return this;
        }

        @NotNull
        public final a i(@NotNull ImageView imageView) {
            return j(new ImageViewTarget(imageView));
        }

        @NotNull
        public final a j(h4.b bVar) {
            this.f11220d = bVar;
            e();
            return this;
        }

        public a(@NotNull h hVar, @NotNull Context context) {
            this.f11217a = context;
            this.f11218b = hVar.n();
            this.f11219c = hVar.l();
            this.f11220d = hVar.G();
            this.f11221e = hVar.w();
            this.f11222f = hVar.x();
            this.f11223g = hVar.C();
            if (Build.VERSION.SDK_INT >= 26) {
                this.f11224h = hVar.j();
            }
            this.f11225i = hVar.t();
            this.f11226j = hVar.m();
            this.f11227k = hVar.H();
            this.f11228l = hVar.u().newBuilder();
            this.f11229m = hVar.A().d();
            this.f11230n = hVar.o().f();
            this.f11231o = hVar.o().k();
            this.f11232p = hVar.o().j();
            this.f11233q = hVar.o().e();
            this.f11234r = hVar.o().l();
            this.f11235s = hVar.o().i();
            this.f11236t = hVar.o().c();
            this.f11237u = hVar.o().a();
            this.f11238v = hVar.o().b();
            this.f11239w = hVar.o().g();
            this.f11240x = hVar.o().d();
            this.f11241y = hVar.o().h();
            this.f11242z = hVar.f11215y;
            this.A = hVar.f11216z;
            this.B = hVar.A;
            this.C = hVar.B;
            this.D = hVar.C;
            this.E = hVar.D;
            if (hVar.k() == context) {
                this.F = hVar.v();
                this.G = hVar.F();
                this.H = hVar.E();
                return;
            }
            this.F = null;
            this.G = null;
            this.H = null;
        }
    }
}
