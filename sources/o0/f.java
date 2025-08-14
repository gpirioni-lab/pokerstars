package o0;

import android.hardware.camera2.params.OutputConfiguration;
import android.view.Surface;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.core.util.i;
import java.util.Objects;

@RequiresApi
class f extends c {

    private static final class a {
        @NonNull

        /* renamed from: a  reason: collision with root package name */
        final OutputConfiguration f13121a;
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        String f13122b;

        a(@NonNull OutputConfiguration outputConfiguration) {
            this.f13121a = outputConfiguration;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (!Objects.equals(this.f13121a, aVar.f13121a) || !Objects.equals(this.f13122b, aVar.f13122b)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            int i10;
            int hashCode = this.f13121a.hashCode() ^ 31;
            int i11 = (hashCode << 5) - hashCode;
            String str = this.f13122b;
            if (str == null) {
                i10 = 0;
            } else {
                i10 = str.hashCode();
            }
            return i10 ^ i11;
        }
    }

    f(int i10, @NonNull Surface surface) {
        this(new a(new OutputConfiguration(i10, surface)));
    }

    @RequiresApi
    static f i(@NonNull OutputConfiguration outputConfiguration) {
        return new f(new a(outputConfiguration));
    }

    public void b(@NonNull Surface surface) {
        ((OutputConfiguration) f()).addSurface(surface);
    }

    public void c(@Nullable String str) {
        ((a) this.f13123a).f13122b = str;
    }

    @Nullable
    public String d() {
        return ((a) this.f13123a).f13122b;
    }

    public void e() {
        ((OutputConfiguration) f()).enableSurfaceSharing();
    }

    @NonNull
    public Object f() {
        i.a(this.f13123a instanceof a);
        return ((a) this.f13123a).f13121a;
    }

    /* access modifiers changed from: package-private */
    public final boolean g() {
        throw new AssertionError("isSurfaceSharingEnabled() should not be called on API >= 26");
    }

    f(@NonNull Object obj) {
        super(obj);
    }
}
