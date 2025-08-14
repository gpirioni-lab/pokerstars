package androidx.camera.core.impl;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.camera.core.impl.n2;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import java.util.List;

final class h extends n2.e {

    /* renamed from: a  reason: collision with root package name */
    private final z0 f2299a;

    /* renamed from: b  reason: collision with root package name */
    private final List<z0> f2300b;

    /* renamed from: c  reason: collision with root package name */
    private final String f2301c;

    /* renamed from: d  reason: collision with root package name */
    private final int f2302d;

    static final class b extends n2.e.a {

        /* renamed from: a  reason: collision with root package name */
        private z0 f2303a;

        /* renamed from: b  reason: collision with root package name */
        private List<z0> f2304b;

        /* renamed from: c  reason: collision with root package name */
        private String f2305c;

        /* renamed from: d  reason: collision with root package name */
        private Integer f2306d;

        b() {
        }

        public n2.e a() {
            String str = "";
            if (this.f2303a == null) {
                str = str + " surface";
            }
            if (this.f2304b == null) {
                str = str + " sharedSurfaces";
            }
            if (this.f2306d == null) {
                str = str + " surfaceGroupId";
            }
            if (str.isEmpty()) {
                return new h(this.f2303a, this.f2304b, this.f2305c, this.f2306d.intValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        public n2.e.a b(@Nullable String str) {
            this.f2305c = str;
            return this;
        }

        public n2.e.a c(List<z0> list) {
            if (list != null) {
                this.f2304b = list;
                return this;
            }
            throw new NullPointerException("Null sharedSurfaces");
        }

        public n2.e.a d(int i10) {
            this.f2306d = Integer.valueOf(i10);
            return this;
        }

        public n2.e.a e(z0 z0Var) {
            if (z0Var != null) {
                this.f2303a = z0Var;
                return this;
            }
            throw new NullPointerException("Null surface");
        }
    }

    @Nullable
    public String b() {
        return this.f2301c;
    }

    @NonNull
    public List<z0> c() {
        return this.f2300b;
    }

    @NonNull
    public z0 d() {
        return this.f2299a;
    }

    public int e() {
        return this.f2302d;
    }

    public boolean equals(Object obj) {
        String str;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof n2.e)) {
            return false;
        }
        n2.e eVar = (n2.e) obj;
        if (!this.f2299a.equals(eVar.d()) || !this.f2300b.equals(eVar.c()) || ((str = this.f2301c) != null ? !str.equals(eVar.b()) : eVar.b() != null) || this.f2302d != eVar.e()) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        int i10;
        int hashCode = (((this.f2299a.hashCode() ^ 1000003) * 1000003) ^ this.f2300b.hashCode()) * 1000003;
        String str = this.f2301c;
        if (str == null) {
            i10 = 0;
        } else {
            i10 = str.hashCode();
        }
        return ((hashCode ^ i10) * 1000003) ^ this.f2302d;
    }

    public String toString() {
        return "OutputConfig{surface=" + this.f2299a + ", sharedSurfaces=" + this.f2300b + ", physicalCameraId=" + this.f2301c + ", surfaceGroupId=" + this.f2302d + StyleConstants.SpecialSymbols.PLACEHOLDER_END;
    }

    private h(z0 z0Var, List<z0> list, @Nullable String str, int i10) {
        this.f2299a = z0Var;
        this.f2300b = list;
        this.f2301c = str;
        this.f2302d = i10;
    }
}
