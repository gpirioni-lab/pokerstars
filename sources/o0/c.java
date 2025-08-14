package o0;

import android.hardware.camera2.params.OutputConfiguration;
import android.view.Surface;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.core.util.i;
import java.util.Objects;

@RequiresApi
class c extends j {

    private static final class a {
        @NonNull

        /* renamed from: a  reason: collision with root package name */
        final OutputConfiguration f13118a;
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        String f13119b;

        /* renamed from: c  reason: collision with root package name */
        boolean f13120c;

        a(@NonNull OutputConfiguration outputConfiguration) {
            this.f13118a = outputConfiguration;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (!Objects.equals(this.f13118a, aVar.f13118a) || this.f13120c != aVar.f13120c || !Objects.equals(this.f13119b, aVar.f13119b)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            int i10;
            int hashCode = this.f13118a.hashCode() ^ 31;
            boolean z10 = this.f13120c ^ ((hashCode << 5) - hashCode);
            int i11 = ((z10 ? 1 : 0) << true) - z10;
            String str = this.f13119b;
            if (str == null) {
                i10 = 0;
            } else {
                i10 = str.hashCode();
            }
            return i10 ^ i11;
        }
    }

    c(int i10, @NonNull Surface surface) {
        this(new a(new OutputConfiguration(i10, surface)));
    }

    @RequiresApi
    static c h(@NonNull OutputConfiguration outputConfiguration) {
        return new c(new a(outputConfiguration));
    }

    public void c(@Nullable String str) {
        ((a) this.f13123a).f13119b = str;
    }

    @Nullable
    public String d() {
        return ((a) this.f13123a).f13119b;
    }

    public void e() {
        ((a) this.f13123a).f13120c = true;
    }

    @NonNull
    public Object f() {
        i.a(this.f13123a instanceof a);
        return ((a) this.f13123a).f13118a;
    }

    /* access modifiers changed from: package-private */
    public boolean g() {
        return ((a) this.f13123a).f13120c;
    }

    @Nullable
    public Surface getSurface() {
        return ((OutputConfiguration) f()).getSurface();
    }

    c(@NonNull Object obj) {
        super(obj);
    }
}
