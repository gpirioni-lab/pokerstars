package y5;

import android.util.Base64;
import androidx.annotation.NonNull;
import com.bumptech.glide.f;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import r5.h;
import s5.d;
import y5.n;

public final class e<Model, Data> implements n<Model, Data> {

    /* renamed from: a  reason: collision with root package name */
    private final a<Data> f16258a;

    public interface a<Data> {
        Class<Data> a();

        void b(Data data) throws IOException;

        Data c(String str) throws IllegalArgumentException;
    }

    private static final class b<Data> implements d<Data> {

        /* renamed from: a  reason: collision with root package name */
        private final String f16259a;

        /* renamed from: b  reason: collision with root package name */
        private final a<Data> f16260b;

        /* renamed from: c  reason: collision with root package name */
        private Data f16261c;

        b(String str, a<Data> aVar) {
            this.f16259a = str;
            this.f16260b = aVar;
        }

        @NonNull
        public Class<Data> a() {
            return this.f16260b.a();
        }

        public void b() {
            try {
                this.f16260b.b(this.f16261c);
            } catch (IOException unused) {
            }
        }

        public void cancel() {
        }

        public void d(@NonNull f fVar, @NonNull d.a<? super Data> aVar) {
            try {
                Data c10 = this.f16260b.c(this.f16259a);
                this.f16261c = c10;
                aVar.f(c10);
            } catch (IllegalArgumentException e10) {
                aVar.c(e10);
            }
        }

        @NonNull
        public r5.a e() {
            return r5.a.LOCAL;
        }
    }

    public static final class c<Model> implements o<Model, InputStream> {

        /* renamed from: a  reason: collision with root package name */
        private final a<InputStream> f16262a = new a();

        class a implements a<InputStream> {
            a() {
            }

            public Class<InputStream> a() {
                return InputStream.class;
            }

            /* renamed from: d */
            public void b(InputStream inputStream) throws IOException {
                inputStream.close();
            }

            /* renamed from: e */
            public InputStream c(String str) {
                if (str.startsWith("data:image")) {
                    int indexOf = str.indexOf(44);
                    if (indexOf == -1) {
                        throw new IllegalArgumentException("Missing comma in data URL.");
                    } else if (str.substring(0, indexOf).endsWith(";base64")) {
                        return new ByteArrayInputStream(Base64.decode(str.substring(indexOf + 1), 0));
                    } else {
                        throw new IllegalArgumentException("Not a base64 image data URL.");
                    }
                } else {
                    throw new IllegalArgumentException("Not a valid image data URL.");
                }
            }
        }

        @NonNull
        public n<Model, InputStream> b(@NonNull r rVar) {
            return new e(this.f16262a);
        }
    }

    public e(a<Data> aVar) {
        this.f16258a = aVar;
    }

    public boolean a(@NonNull Model model) {
        return model.toString().startsWith("data:image");
    }

    public n.a<Data> b(@NonNull Model model, int i10, int i11, @NonNull h hVar) {
        return new n.a<>(new m6.b(model), new b(model.toString(), this.f16258a));
    }
}
