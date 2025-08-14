package c6;

import androidx.annotation.NonNull;
import java.nio.ByteBuffer;
import s5.e;

public class a implements e<ByteBuffer> {

    /* renamed from: a  reason: collision with root package name */
    private final ByteBuffer f8549a;

    /* renamed from: c6.a$a  reason: collision with other inner class name */
    public static class C0128a implements e.a<ByteBuffer> {
        @NonNull
        public Class<ByteBuffer> a() {
            return ByteBuffer.class;
        }

        @NonNull
        /* renamed from: c */
        public e<ByteBuffer> b(ByteBuffer byteBuffer) {
            return new a(byteBuffer);
        }
    }

    public a(ByteBuffer byteBuffer) {
        this.f8549a = byteBuffer;
    }

    public void b() {
    }

    @NonNull
    /* renamed from: c */
    public ByteBuffer a() {
        this.f8549a.position(0);
        return this.f8549a;
    }
}
