package g1;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.camera.core.impl.m;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import g1.h;

final class g extends h {

    /* renamed from: a  reason: collision with root package name */
    private final String f11406a;

    /* renamed from: b  reason: collision with root package name */
    private final int f11407b;

    /* renamed from: c  reason: collision with root package name */
    private final m f11408c;

    static final class b extends h.a {

        /* renamed from: a  reason: collision with root package name */
        private String f11409a;

        /* renamed from: b  reason: collision with root package name */
        private Integer f11410b;

        /* renamed from: c  reason: collision with root package name */
        private m f11411c;

        b() {
        }

        public h a() {
            String str = "";
            if (this.f11409a == null) {
                str = str + " mimeType";
            }
            if (this.f11410b == null) {
                str = str + " profile";
            }
            if (str.isEmpty()) {
                return new g(this.f11409a, this.f11410b.intValue(), this.f11411c);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        public h.a b(@Nullable m mVar) {
            this.f11411c = mVar;
            return this;
        }

        public h.a c(int i10) {
            this.f11410b = Integer.valueOf(i10);
            return this;
        }

        /* access modifiers changed from: package-private */
        public h.a d(String str) {
            if (str != null) {
                this.f11409a = str;
                return this;
            }
            throw new NullPointerException("Null mimeType");
        }
    }

    @Nullable
    public m b() {
        return this.f11408c;
    }

    @NonNull
    public String c() {
        return this.f11406a;
    }

    public int d() {
        return this.f11407b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        if (this.f11406a.equals(hVar.c()) && this.f11407b == hVar.d()) {
            m mVar = this.f11408c;
            if (mVar == null) {
                if (hVar.b() == null) {
                    return true;
                }
            } else if (mVar.equals(hVar.b())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i10;
        int hashCode = (((this.f11406a.hashCode() ^ 1000003) * 1000003) ^ this.f11407b) * 1000003;
        m mVar = this.f11408c;
        if (mVar == null) {
            i10 = 0;
        } else {
            i10 = mVar.hashCode();
        }
        return hashCode ^ i10;
    }

    public String toString() {
        return "MimeInfo{mimeType=" + this.f11406a + ", profile=" + this.f11407b + ", compatibleCamcorderProfile=" + this.f11408c + StyleConstants.SpecialSymbols.PLACEHOLDER_END;
    }

    private g(String str, int i10, @Nullable m mVar) {
        this.f11406a = str;
        this.f11407b = i10;
        this.f11408c = mVar;
    }
}
