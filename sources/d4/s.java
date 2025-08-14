package d4;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import androidx.core.view.n0;
import f4.f;
import f4.h;
import g4.g;
import h4.b;
import h4.c;
import k4.k;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import z3.j;

@Metadata(bv = {}, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 \b2\u00020\u0001:\u0001\fB\u0011\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0003J\u0010\u0010\b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0016\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tJ \u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0006H\u0007J\u0016\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0010R\u0014\u0010\u0015\u001a\u00020\u00138\u0002X\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0014R\u0016\u0010\u0018\u001a\u0004\u0018\u00010\u00168\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0017¨\u0006\u001b"}, d2 = {"Ld4/s;", "", "Lf4/h;", "request", "Lg4/g;", "size", "", "c", "d", "", "throwable", "Lf4/f;", "a", "isOnline", "Lz3/j;", "e", "Landroid/graphics/Bitmap$Config;", "requestedConfig", "b", "Ld4/g;", "Ld4/g;", "hardwareBitmapService", "Lk4/k;", "Lk4/k;", "logger", "<init>", "(Lk4/k;)V", "coil-base_release"}, k = 1, mv = {1, 4, 0})
public final class s {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public static final Bitmap.Config[] f10958c = (Build.VERSION.SDK_INT >= 26 ? new Bitmap.Config[]{Bitmap.Config.ARGB_8888, Bitmap.Config.RGBA_F16} : new Bitmap.Config[]{Bitmap.Config.ARGB_8888});

    /* renamed from: d  reason: collision with root package name */
    public static final a f10959d = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private final g f10960a = g.f10873a.a();

    /* renamed from: b  reason: collision with root package name */
    private final k f10961b;

    @Metadata(bv = {}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\b"}, d2 = {"Ld4/s$a;", "", "", "Landroid/graphics/Bitmap$Config;", "VALID_TRANSFORMATION_CONFIGS", "[Landroid/graphics/Bitmap$Config;", "<init>", "()V", "coil-base_release"}, k = 1, mv = {1, 4, 0})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public s(k kVar) {
        this.f10961b = kVar;
    }

    private final boolean c(h hVar, g gVar) {
        if (!b(hVar, hVar.i()) || !this.f10960a.a(gVar, this.f10961b)) {
            return false;
        }
        return true;
    }

    private final boolean d(h hVar) {
        return hVar.H().isEmpty() || m.z(f10958c, hVar.i());
    }

    @NotNull
    public final f a(@NotNull h hVar, @NotNull Throwable th2) {
        Drawable drawable;
        if (th2 instanceof f4.k) {
            drawable = hVar.s();
        } else {
            drawable = hVar.r();
        }
        return new f(drawable, hVar, th2);
    }

    public final boolean b(@NotNull h hVar, @NotNull Bitmap.Config config) {
        boolean z10;
        if (!k4.a.d(config)) {
            return true;
        }
        if (!hVar.g()) {
            return false;
        }
        b G = hVar.G();
        if (G instanceof c) {
            View view = ((c) G).getView();
            if (!n0.Y(view) || view.isHardwareAccelerated()) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (z10) {
                return false;
            }
        }
        return true;
    }

    @NotNull
    public final j e(@NotNull h hVar, @NotNull g gVar, boolean z10) {
        boolean z11;
        Bitmap.Config config;
        f4.b bVar;
        boolean z12;
        if (!d(hVar) || !c(hVar, gVar)) {
            z11 = false;
        } else {
            z11 = true;
        }
        if (z11) {
            config = hVar.i();
        } else {
            config = Bitmap.Config.ARGB_8888;
        }
        Bitmap.Config config2 = config;
        if (z10) {
            bVar = hVar.z();
        } else {
            bVar = f4.b.DISABLED;
        }
        f4.b bVar2 = bVar;
        if (!hVar.h() || !hVar.H().isEmpty() || config2 == Bitmap.Config.ALPHA_8) {
            z12 = false;
        } else {
            z12 = true;
        }
        return new j(hVar.k(), config2, hVar.j(), hVar.E(), k4.h.b(hVar), z12, hVar.u(), hVar.A(), hVar.y(), hVar.p(), bVar2);
    }
}
