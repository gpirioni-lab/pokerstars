package y5;

import android.os.ParcelFileDescriptor;
import android.util.Log;
import androidx.annotation.NonNull;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import r5.h;
import s5.d;
import y5.n;

public class f<Data> implements n<File, Data> {

    /* renamed from: a  reason: collision with root package name */
    private final d<Data> f16264a;

    public static class a<Data> implements o<File, Data> {

        /* renamed from: a  reason: collision with root package name */
        private final d<Data> f16265a;

        public a(d<Data> dVar) {
            this.f16265a = dVar;
        }

        @NonNull
        public final n<File, Data> b(@NonNull r rVar) {
            return new f(this.f16265a);
        }
    }

    public static class b extends a<ParcelFileDescriptor> {

        class a implements d<ParcelFileDescriptor> {
            a() {
            }

            public Class<ParcelFileDescriptor> a() {
                return ParcelFileDescriptor.class;
            }

            /* renamed from: d */
            public void b(ParcelFileDescriptor parcelFileDescriptor) throws IOException {
                parcelFileDescriptor.close();
            }

            /* renamed from: e */
            public ParcelFileDescriptor c(File file) throws FileNotFoundException {
                return ParcelFileDescriptor.open(file, 268435456);
            }
        }

        public b() {
            super(new a());
        }
    }

    private static final class c<Data> implements s5.d<Data> {

        /* renamed from: a  reason: collision with root package name */
        private final File f16266a;

        /* renamed from: b  reason: collision with root package name */
        private final d<Data> f16267b;

        /* renamed from: c  reason: collision with root package name */
        private Data f16268c;

        c(File file, d<Data> dVar) {
            this.f16266a = file;
            this.f16267b = dVar;
        }

        @NonNull
        public Class<Data> a() {
            return this.f16267b.a();
        }

        public void b() {
            Data data = this.f16268c;
            if (data != null) {
                try {
                    this.f16267b.b(data);
                } catch (IOException unused) {
                }
            }
        }

        public void cancel() {
        }

        public void d(@NonNull com.bumptech.glide.f fVar, @NonNull d.a<? super Data> aVar) {
            try {
                Data c10 = this.f16267b.c(this.f16266a);
                this.f16268c = c10;
                aVar.f(c10);
            } catch (FileNotFoundException e10) {
                if (Log.isLoggable("FileLoader", 3)) {
                    Log.d("FileLoader", "Failed to open file", e10);
                }
                aVar.c(e10);
            }
        }

        @NonNull
        public r5.a e() {
            return r5.a.LOCAL;
        }
    }

    public interface d<Data> {
        Class<Data> a();

        void b(Data data) throws IOException;

        Data c(File file) throws FileNotFoundException;
    }

    public static class e extends a<InputStream> {

        class a implements d<InputStream> {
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
            public InputStream c(File file) throws FileNotFoundException {
                return new FileInputStream(file);
            }
        }

        public e() {
            super(new a());
        }
    }

    public f(d<Data> dVar) {
        this.f16264a = dVar;
    }

    /* renamed from: c */
    public n.a<Data> b(@NonNull File file, int i10, int i11, @NonNull h hVar) {
        return new n.a<>(new m6.b(file), new c(file, this.f16264a));
    }

    /* renamed from: d */
    public boolean a(@NonNull File file) {
        return true;
    }
}
