package w5;

import androidx.annotation.NonNull;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import n6.g;
import n6.k;
import o6.a;
import o6.c;
import r5.f;

public class j {

    /* renamed from: a  reason: collision with root package name */
    private final g<f, String> f16000a = new g<>(1000);

    /* renamed from: b  reason: collision with root package name */
    private final androidx.core.util.f<b> f16001b = o6.a.d(10, new a());

    class a implements a.d<b> {
        a() {
        }

        /* renamed from: b */
        public b a() {
            try {
                return new b(MessageDigest.getInstance("SHA-256"));
            } catch (NoSuchAlgorithmException e10) {
                throw new RuntimeException(e10);
            }
        }
    }

    private static final class b implements a.f {

        /* renamed from: a  reason: collision with root package name */
        final MessageDigest f16003a;

        /* renamed from: b  reason: collision with root package name */
        private final c f16004b = c.a();

        b(MessageDigest messageDigest) {
            this.f16003a = messageDigest;
        }

        @NonNull
        public c c() {
            return this.f16004b;
        }
    }

    private String a(f fVar) {
        b bVar = (b) n6.j.d(this.f16001b.acquire());
        try {
            fVar.b(bVar.f16003a);
            return k.s(bVar.f16003a.digest());
        } finally {
            this.f16001b.a(bVar);
        }
    }

    public String b(f fVar) {
        String g10;
        synchronized (this.f16000a) {
            g10 = this.f16000a.g(fVar);
        }
        if (g10 == null) {
            g10 = a(fVar);
        }
        synchronized (this.f16000a) {
            this.f16000a.k(fVar, g10);
        }
        return g10;
    }
}
