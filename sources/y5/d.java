package y5;

import android.util.Log;
import androidx.annotation.NonNull;
import com.bumptech.glide.f;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import r5.h;
import s5.d;
import y5.n;

public class d implements n<File, ByteBuffer> {

    private static final class a implements s5.d<ByteBuffer> {

        /* renamed from: a  reason: collision with root package name */
        private final File f16257a;

        a(File file) {
            this.f16257a = file;
        }

        @NonNull
        public Class<ByteBuffer> a() {
            return ByteBuffer.class;
        }

        public void b() {
        }

        public void cancel() {
        }

        public void d(@NonNull f fVar, @NonNull d.a<? super ByteBuffer> aVar) {
            try {
                aVar.f(n6.a.a(this.f16257a));
            } catch (IOException e10) {
                if (Log.isLoggable("ByteBufferFileLoader", 3)) {
                    Log.d("ByteBufferFileLoader", "Failed to obtain ByteBuffer for file", e10);
                }
                aVar.c(e10);
            }
        }

        @NonNull
        public r5.a e() {
            return r5.a.LOCAL;
        }
    }

    public static class b implements o<File, ByteBuffer> {
        @NonNull
        public n<File, ByteBuffer> b(@NonNull r rVar) {
            return new d();
        }
    }

    /* renamed from: c */
    public n.a<ByteBuffer> b(@NonNull File file, int i10, int i11, @NonNull h hVar) {
        return new n.a<>(new m6.b(file), new a(file));
    }

    /* renamed from: d */
    public boolean a(@NonNull File file) {
        return true;
    }
}
