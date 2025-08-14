package b6;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import b6.m;
import java.io.IOException;
import java.io.InputStream;
import n6.d;
import r5.h;
import r5.j;
import u5.v;
import v5.b;

public class w implements j<InputStream, Bitmap> {

    /* renamed from: a  reason: collision with root package name */
    private final m f8198a;

    /* renamed from: b  reason: collision with root package name */
    private final b f8199b;

    static class a implements m.b {

        /* renamed from: a  reason: collision with root package name */
        private final u f8200a;

        /* renamed from: b  reason: collision with root package name */
        private final d f8201b;

        a(u uVar, d dVar) {
            this.f8200a = uVar;
            this.f8201b = dVar;
        }

        public void a(v5.d dVar, Bitmap bitmap) throws IOException {
            IOException a10 = this.f8201b.a();
            if (a10 != null) {
                if (bitmap != null) {
                    dVar.b(bitmap);
                }
                throw a10;
            }
        }

        public void b() {
            this.f8200a.b();
        }
    }

    public w(m mVar, b bVar) {
        this.f8198a = mVar;
        this.f8199b = bVar;
    }

    /* renamed from: c */
    public v<Bitmap> a(@NonNull InputStream inputStream, int i10, int i11, @NonNull h hVar) throws IOException {
        u uVar;
        boolean z10;
        if (inputStream instanceof u) {
            uVar = (u) inputStream;
            z10 = false;
        } else {
            uVar = new u(inputStream, this.f8199b);
            z10 = true;
        }
        d b10 = d.b(uVar);
        try {
            return this.f8198a.e(new n6.h(b10), i10, i11, hVar, new a(uVar, b10));
        } finally {
            b10.release();
            if (z10) {
                uVar.release();
            }
        }
    }

    /* renamed from: d */
    public boolean b(@NonNull InputStream inputStream, @NonNull h hVar) {
        return this.f8198a.m(inputStream);
    }
}
