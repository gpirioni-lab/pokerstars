package y5;

import androidx.annotation.NonNull;
import com.bumptech.glide.f;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.ByteBuffer;
import r5.h;
import s5.d;
import y5.n;

public class b<Data> implements n<byte[], Data> {

    /* renamed from: a  reason: collision with root package name */
    private final C0226b<Data> f16252a;

    public static class a implements o<byte[], ByteBuffer> {

        /* renamed from: y5.b$a$a  reason: collision with other inner class name */
        class C0225a implements C0226b<ByteBuffer> {
            C0225a() {
            }

            public Class<ByteBuffer> a() {
                return ByteBuffer.class;
            }

            /* renamed from: c */
            public ByteBuffer b(byte[] bArr) {
                return ByteBuffer.wrap(bArr);
            }
        }

        @NonNull
        public n<byte[], ByteBuffer> b(@NonNull r rVar) {
            return new b(new C0225a());
        }
    }

    /* renamed from: y5.b$b  reason: collision with other inner class name */
    public interface C0226b<Data> {
        Class<Data> a();

        Data b(byte[] bArr);
    }

    private static class c<Data> implements s5.d<Data> {

        /* renamed from: a  reason: collision with root package name */
        private final byte[] f16254a;

        /* renamed from: b  reason: collision with root package name */
        private final C0226b<Data> f16255b;

        c(byte[] bArr, C0226b<Data> bVar) {
            this.f16254a = bArr;
            this.f16255b = bVar;
        }

        @NonNull
        public Class<Data> a() {
            return this.f16255b.a();
        }

        public void b() {
        }

        public void cancel() {
        }

        public void d(@NonNull f fVar, @NonNull d.a<? super Data> aVar) {
            aVar.f(this.f16255b.b(this.f16254a));
        }

        @NonNull
        public r5.a e() {
            return r5.a.LOCAL;
        }
    }

    public static class d implements o<byte[], InputStream> {

        class a implements C0226b<InputStream> {
            a() {
            }

            public Class<InputStream> a() {
                return InputStream.class;
            }

            /* renamed from: c */
            public InputStream b(byte[] bArr) {
                return new ByteArrayInputStream(bArr);
            }
        }

        @NonNull
        public n<byte[], InputStream> b(@NonNull r rVar) {
            return new b(new a());
        }
    }

    public b(C0226b<Data> bVar) {
        this.f16252a = bVar;
    }

    /* renamed from: c */
    public n.a<Data> b(@NonNull byte[] bArr, int i10, int i11, @NonNull h hVar) {
        return new n.a<>(new m6.b(bArr), new c(bArr, this.f16252a));
    }

    /* renamed from: d */
    public boolean a(@NonNull byte[] bArr) {
        return true;
    }
}
