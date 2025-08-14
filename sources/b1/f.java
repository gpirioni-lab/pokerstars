package b1;

import android.location.Location;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import b1.p;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import java.io.File;

final class f extends p.b {

    /* renamed from: a  reason: collision with root package name */
    private final long f7798a;

    /* renamed from: b  reason: collision with root package name */
    private final Location f7799b;

    /* renamed from: c  reason: collision with root package name */
    private final File f7800c;

    static final class b extends p.b.a {

        /* renamed from: a  reason: collision with root package name */
        private Long f7801a;

        /* renamed from: b  reason: collision with root package name */
        private Location f7802b;

        /* renamed from: c  reason: collision with root package name */
        private File f7803c;

        b() {
        }

        /* access modifiers changed from: package-private */
        public p.b b() {
            String str = "";
            if (this.f7801a == null) {
                str = str + " fileSizeLimit";
            }
            if (this.f7803c == null) {
                str = str + " file";
            }
            if (str.isEmpty()) {
                return new f(this.f7801a.longValue(), this.f7802b, this.f7803c);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        /* access modifiers changed from: package-private */
        public p.b.a c(File file) {
            if (file != null) {
                this.f7803c = file;
                return this;
            }
            throw new NullPointerException("Null file");
        }

        /* access modifiers changed from: package-private */
        /* renamed from: d */
        public p.b.a a(long j10) {
            this.f7801a = Long.valueOf(j10);
            return this;
        }
    }

    /* access modifiers changed from: package-private */
    public long a() {
        return this.f7798a;
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public Location b() {
        return this.f7799b;
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public File c() {
        return this.f7800c;
    }

    public boolean equals(Object obj) {
        Location location;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof p.b)) {
            return false;
        }
        p.b bVar = (p.b) obj;
        if (this.f7798a != bVar.a() || ((location = this.f7799b) != null ? !location.equals(bVar.b()) : bVar.b() != null) || !this.f7800c.equals(bVar.c())) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        int i10;
        long j10 = this.f7798a;
        int i11 = (((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003;
        Location location = this.f7799b;
        if (location == null) {
            i10 = 0;
        } else {
            i10 = location.hashCode();
        }
        return this.f7800c.hashCode() ^ ((i11 ^ i10) * 1000003);
    }

    public String toString() {
        return "FileOutputOptionsInternal{fileSizeLimit=" + this.f7798a + ", location=" + this.f7799b + ", file=" + this.f7800c + StyleConstants.SpecialSymbols.PLACEHOLDER_END;
    }

    private f(long j10, @Nullable Location location, File file) {
        this.f7798a = j10;
        this.f7799b = location;
        this.f7800c = file;
    }
}
