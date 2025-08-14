package androidx.camera.core;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.media.Image;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.v2;
import androidx.camera.core.v1;
import java.nio.ByteBuffer;

@RequiresApi
final class a implements v1 {

    /* renamed from: a  reason: collision with root package name */
    private final Image f2115a;

    /* renamed from: b  reason: collision with root package name */
    private final C0023a[] f2116b;

    /* renamed from: c  reason: collision with root package name */
    private final s1 f2117c;

    /* renamed from: androidx.camera.core.a$a  reason: collision with other inner class name */
    private static final class C0023a implements v1.a {

        /* renamed from: a  reason: collision with root package name */
        private final Image.Plane f2118a;

        C0023a(Image.Plane plane) {
            this.f2118a = plane;
        }

        @NonNull
        public ByteBuffer c() {
            return this.f2118a.getBuffer();
        }

        public int d() {
            return this.f2118a.getRowStride();
        }

        public int e() {
            return this.f2118a.getPixelStride();
        }
    }

    a(@NonNull Image image) {
        this.f2115a = image;
        Image.Plane[] planes = image.getPlanes();
        if (planes != null) {
            this.f2116b = new C0023a[planes.length];
            for (int i10 = 0; i10 < planes.length; i10++) {
                this.f2116b[i10] = new C0023a(planes[i10]);
            }
        } else {
            this.f2116b = new C0023a[0];
        }
        this.f2117c = c2.e(v2.a(), image.getTimestamp(), 0, new Matrix());
    }

    @NonNull
    public s1 G0() {
        return this.f2117c;
    }

    public Image L0() {
        return this.f2115a;
    }

    public void U(@Nullable Rect rect) {
        this.f2115a.setCropRect(rect);
    }

    public void close() {
        this.f2115a.close();
    }

    public int getFormat() {
        return this.f2115a.getFormat();
    }

    public int getHeight() {
        return this.f2115a.getHeight();
    }

    public int getWidth() {
        return this.f2115a.getWidth();
    }

    @NonNull
    public v1.a[] m0() {
        return this.f2116b;
    }

    @NonNull
    public Rect t0() {
        return this.f2115a.getCropRect();
    }
}
