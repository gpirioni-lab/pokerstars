package s5;

import androidx.annotation.NonNull;
import b6.u;
import java.io.IOException;
import java.io.InputStream;
import s5.e;
import v5.b;

public final class k implements e<InputStream> {

    /* renamed from: a  reason: collision with root package name */
    private final u f14905a;

    public static final class a implements e.a<InputStream> {

        /* renamed from: a  reason: collision with root package name */
        private final b f14906a;

        public a(b bVar) {
            this.f14906a = bVar;
        }

        @NonNull
        public Class<InputStream> a() {
            return InputStream.class;
        }

        @NonNull
        /* renamed from: c */
        public e<InputStream> b(InputStream inputStream) {
            return new k(inputStream, this.f14906a);
        }
    }

    k(InputStream inputStream, b bVar) {
        u uVar = new u(inputStream, bVar);
        this.f14905a = uVar;
        uVar.mark(5242880);
    }

    public void b() {
        this.f14905a.release();
    }

    @NonNull
    /* renamed from: c */
    public InputStream a() throws IOException {
        this.f14905a.reset();
        return this.f14905a;
    }
}
