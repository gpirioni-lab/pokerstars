package b6;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import n6.k;
import r5.h;
import r5.j;
import u5.v;

public final class y implements j<Bitmap, Bitmap> {

    private static final class a implements v<Bitmap> {

        /* renamed from: a  reason: collision with root package name */
        private final Bitmap f8207a;

        a(@NonNull Bitmap bitmap) {
            this.f8207a = bitmap;
        }

        public void a() {
        }

        @NonNull
        public Class<Bitmap> b() {
            return Bitmap.class;
        }

        @NonNull
        /* renamed from: c */
        public Bitmap get() {
            return this.f8207a;
        }

        public int getSize() {
            return k.g(this.f8207a);
        }
    }

    /* renamed from: c */
    public v<Bitmap> a(@NonNull Bitmap bitmap, int i10, int i11, @NonNull h hVar) {
        return new a(bitmap);
    }

    /* renamed from: d */
    public boolean b(@NonNull Bitmap bitmap, @NonNull h hVar) {
        return true;
    }
}
