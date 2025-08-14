package o0;

import android.annotation.SuppressLint;
import android.os.Build;
import android.util.Size;
import android.view.Surface;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.e2;
import androidx.core.util.i;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import o0.b;

@RequiresApi
class j implements b.a {

    /* renamed from: a  reason: collision with root package name */
    final Object f13123a;

    @RequiresApi
    private static final class a {

        /* renamed from: a  reason: collision with root package name */
        final List<Surface> f13124a;

        /* renamed from: b  reason: collision with root package name */
        final Size f13125b;

        /* renamed from: c  reason: collision with root package name */
        final int f13126c;

        /* renamed from: d  reason: collision with root package name */
        final int f13127d;
        @Nullable

        /* renamed from: e  reason: collision with root package name */
        String f13128e;

        /* renamed from: f  reason: collision with root package name */
        boolean f13129f = false;

        a(@NonNull Surface surface) {
            i.h(surface, "Surface must not be null");
            this.f13124a = Collections.singletonList(surface);
            this.f13125b = c(surface);
            this.f13126c = a(surface);
            this.f13127d = b(surface);
        }

        @SuppressLint({"BlockedPrivateApi", "BanUncheckedReflection"})
        private static int a(@NonNull Surface surface) {
            try {
                Method declaredMethod = Class.forName("android.hardware.camera2.legacy.LegacyCameraDevice").getDeclaredMethod("detectSurfaceType", new Class[]{Surface.class});
                if (Build.VERSION.SDK_INT < 22) {
                    declaredMethod.setAccessible(true);
                }
                return ((Integer) declaredMethod.invoke((Object) null, new Object[]{surface})).intValue();
            } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException e10) {
                e2.d("OutputConfigCompat", "Unable to retrieve surface format.", e10);
                return 0;
            }
        }

        @SuppressLint({"SoonBlockedPrivateApi", "BlockedPrivateApi", "BanUncheckedReflection"})
        private static int b(@NonNull Surface surface) {
            try {
                return ((Integer) Surface.class.getDeclaredMethod("getGenerationId", new Class[0]).invoke(surface, new Object[0])).intValue();
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e10) {
                e2.d("OutputConfigCompat", "Unable to retrieve surface generation id.", e10);
                return -1;
            }
        }

        @SuppressLint({"BlockedPrivateApi", "BanUncheckedReflection"})
        private static Size c(@NonNull Surface surface) {
            try {
                Method declaredMethod = Class.forName("android.hardware.camera2.legacy.LegacyCameraDevice").getDeclaredMethod("getSurfaceSize", new Class[]{Surface.class});
                declaredMethod.setAccessible(true);
                return (Size) declaredMethod.invoke((Object) null, new Object[]{surface});
            } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException e10) {
                e2.d("OutputConfigCompat", "Unable to retrieve surface size.", e10);
                return null;
            }
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (!this.f13125b.equals(aVar.f13125b) || this.f13126c != aVar.f13126c || this.f13127d != aVar.f13127d || this.f13129f != aVar.f13129f || !Objects.equals(this.f13128e, aVar.f13128e)) {
                return false;
            }
            int min = Math.min(this.f13124a.size(), aVar.f13124a.size());
            for (int i10 = 0; i10 < min; i10++) {
                if (this.f13124a.get(i10) != aVar.f13124a.get(i10)) {
                    return false;
                }
            }
            return true;
        }

        public int hashCode() {
            int i10;
            int hashCode = this.f13124a.hashCode() ^ 31;
            int i11 = this.f13127d ^ ((hashCode << 5) - hashCode);
            int hashCode2 = this.f13125b.hashCode() ^ ((i11 << 5) - i11);
            int i12 = this.f13126c ^ ((hashCode2 << 5) - hashCode2);
            boolean z10 = this.f13129f ^ ((i12 << 5) - i12);
            int i13 = ((z10 ? 1 : 0) << true) - z10;
            String str = this.f13128e;
            if (str == null) {
                i10 = 0;
            } else {
                i10 = str.hashCode();
            }
            return i10 ^ i13;
        }
    }

    j(@NonNull Surface surface) {
        this.f13123a = new a(surface);
    }

    public void a(long j10) {
    }

    public void b(@NonNull Surface surface) {
        i.h(surface, "Surface must not be null");
        if (getSurface() == surface) {
            throw new IllegalStateException("Surface is already added!");
        } else if (!g()) {
            throw new IllegalStateException("Cannot have 2 surfaces for a non-sharing configuration");
        } else {
            throw new IllegalArgumentException("Exceeds maximum number of surfaces");
        }
    }

    public void c(@Nullable String str) {
        ((a) this.f13123a).f13128e = str;
    }

    @Nullable
    public String d() {
        return ((a) this.f13123a).f13128e;
    }

    public void e() {
        ((a) this.f13123a).f13129f = true;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof j)) {
            return false;
        }
        return Objects.equals(this.f13123a, ((j) obj).f13123a);
    }

    @Nullable
    public Object f() {
        return null;
    }

    /* access modifiers changed from: package-private */
    public boolean g() {
        return ((a) this.f13123a).f13129f;
    }

    @Nullable
    public Surface getSurface() {
        List<Surface> list = ((a) this.f13123a).f13124a;
        if (list.size() == 0) {
            return null;
        }
        return list.get(0);
    }

    public int hashCode() {
        return this.f13123a.hashCode();
    }

    j(@NonNull Object obj) {
        this.f13123a = obj;
    }
}
