package x3;

import android.graphics.Bitmap;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import java.util.TreeMap;
import k4.m;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@RequiresApi
@Metadata(bv = {}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u0000 \u00102\u00020\u0001:\u0001\u0011B\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J&\u0010\r\u001a\u0004\u0018\u00010\u00062\b\b\u0001\u0010\t\u001a\u00020\u00022\b\b\u0001\u0010\n\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0016J\n\u0010\u000e\u001a\u0004\u0018\u00010\u0006H\u0016J\u0010\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J$\u0010\u0011\u001a\u00020\u000f2\b\b\u0001\u0010\t\u001a\u00020\u00022\b\b\u0001\u0010\n\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0016J\b\u0010\u0012\u001a\u00020\u000fH\u0016R \u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00060\u00138\u0002X\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0014R \u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00168\u0002X\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0017¨\u0006\u001b"}, d2 = {"Lx3/g;", "Lx3/b;", "", "size", "", "e", "Landroid/graphics/Bitmap;", "bitmap", "b", "width", "height", "Landroid/graphics/Bitmap$Config;", "config", "c", "removeLast", "", "d", "a", "toString", "Ly3/a;", "Ly3/a;", "entries", "Ljava/util/TreeMap;", "Ljava/util/TreeMap;", "sizes", "<init>", "()V", "coil-base_release"}, k = 1, mv = {1, 4, 0})
@VisibleForTesting
public final class g implements b {

    /* renamed from: d  reason: collision with root package name */
    public static final a f16129d = new a((DefaultConstructorMarker) null);

    /* renamed from: b  reason: collision with root package name */
    private final y3.a<Integer, Bitmap> f16130b = new y3.a<>();

    /* renamed from: c  reason: collision with root package name */
    private final TreeMap<Integer, Integer> f16131c = new TreeMap<>();

    @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Lx3/g$a;", "", "", "MAX_SIZE_MULTIPLE", "I", "<init>", "()V", "coil-base_release"}, k = 1, mv = {1, 4, 0})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private final void e(int i10) {
        int intValue = ((Number) n0.j(this.f16131c, Integer.valueOf(i10))).intValue();
        if (intValue == 1) {
            this.f16131c.remove(Integer.valueOf(i10));
        } else {
            this.f16131c.put(Integer.valueOf(i10), Integer.valueOf(intValue - 1));
        }
    }

    @NotNull
    public String a(int i10, int i11, @NotNull Bitmap.Config config) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append('[');
        sb2.append(m.f11864a.a(i10, i11, config));
        sb2.append(']');
        return sb2.toString();
    }

    public void b(@NotNull Bitmap bitmap) {
        int a10 = k4.a.a(bitmap);
        this.f16130b.d(Integer.valueOf(a10), bitmap);
        Integer num = this.f16131c.get(Integer.valueOf(a10));
        TreeMap<Integer, Integer> treeMap = this.f16131c;
        Integer valueOf = Integer.valueOf(a10);
        int i10 = 1;
        if (num != null) {
            i10 = 1 + num.intValue();
        }
        treeMap.put(valueOf, Integer.valueOf(i10));
    }

    public Bitmap c(int i10, int i11, @NotNull Bitmap.Config config) {
        boolean z10;
        int a10 = m.f11864a.a(i10, i11, config);
        Integer ceilingKey = this.f16131c.ceilingKey(Integer.valueOf(a10));
        if (ceilingKey != null) {
            if (ceilingKey.intValue() <= a10 * 4) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10) {
                ceilingKey = null;
            }
            if (ceilingKey != null) {
                a10 = ceilingKey.intValue();
            }
        }
        Bitmap g10 = this.f16130b.g(Integer.valueOf(a10));
        if (g10 != null) {
            e(a10);
            g10.reconfigure(i10, i11, config);
        }
        return g10;
    }

    @NotNull
    public String d(@NotNull Bitmap bitmap) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append('[');
        sb2.append(k4.a.a(bitmap));
        sb2.append(']');
        return sb2.toString();
    }

    public Bitmap removeLast() {
        Bitmap f10 = this.f16130b.f();
        if (f10 != null) {
            e(f10.getAllocationByteCount());
        }
        return f10;
    }

    @NotNull
    public String toString() {
        return "SizeStrategy: entries=" + this.f16130b + ", sizes=" + this.f16131c;
    }
}
