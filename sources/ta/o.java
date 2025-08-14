package ta;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import com.liveperson.infra.i;
import fb.a;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import m7.b;
import s9.r;
import sa.n0;
import ua.d;
import wa.c;
import x7.e;
import za.g0;

public class o extends d {

    /* renamed from: i  reason: collision with root package name */
    protected String f28380i = null;

    /* renamed from: j  reason: collision with root package name */
    protected c f28381j;

    /* renamed from: k  reason: collision with root package name */
    private byte[] f28382k = null;

    public o(c cVar, Integer num) throws a {
        super(num);
        int i10;
        if (cVar != null) {
            this.f28381j = cVar;
            u7.c.f17176a.a("UploadImageTask" + Thread.currentThread(), "imageTypeExtension = " + this.f28381j.p() + ", imageContentType = " + this.f28381j.n());
            try {
                i10 = new androidx.exifinterface.media.a(this.f28381j.o()).i("Orientation", 1);
            } catch (FileNotFoundException e10) {
                try {
                    u7.c.f17176a.q("UploadImageTask", "UploadImageTask: cannot get orientation from exif. Using default (0)", e10);
                    i10 = 0;
                } catch (IOException e11) {
                    u7.c.f17176a.e("UploadImageTask" + Thread.currentThread(), r7.a.ERR_000000B0, "error resizing or saving image", e11);
                    x(e11);
                    throw new a("error resizing or saving image");
                }
            }
            Bitmap I = I(i10, this.f28381j.F(), this.f28381j.G());
            Bitmap H = H(i10, this.f28381j.F());
            String L = L(I);
            String J = J(H);
            u7.c.f17176a.a("UploadImageTask", "UploadImageTask: Image and thumbnail created. Continue to send image to server");
            G(L, J);
            return;
        }
        throw new a("Params is null");
    }

    private String E(Bitmap bitmap, String str, boolean z10, String str2) {
        F(bitmap, str2);
        if (this.f28382k == null) {
            return null;
        }
        u7.c cVar = u7.c.f17176a;
        cVar.a("UploadImageTask", "convertAndSaveFullImage: size of full image file (after compression): " + this.f28382k.length);
        int g10 = b.g(e.max_image_size_kb);
        byte[] bArr = this.f28382k;
        if (bArr.length > g10 * 1000) {
            return null;
        }
        if (z10) {
            return r.s(bArr, new File(str));
        }
        return r.r(i.instance.getApplicationContext(), this.f28382k, this.f28381j.e(), r.b.FULL, str2);
    }

    private String K(Bitmap bitmap, String str) {
        if (!str.equals("jpg") && !str.equals("png")) {
            str = "jpg";
        }
        byte[] n10 = r.n(bitmap, 100, str);
        if (n10 == null) {
            return null;
        }
        this.f28380i = r.c(n10);
        u7.c.f17176a.a("UploadImageTask" + Thread.currentThread(), "run: Thumbnail Base64: " + this.f28380i);
        return r.r(i.instance.getApplicationContext(), n10, this.f28381j.e(), r.b.PREVIEW, str);
    }

    /* access modifiers changed from: protected */
    public void F(Bitmap bitmap, String str) {
        int g10 = b.g(e.full_image_compression_rate);
        u7.c cVar = u7.c.f17176a;
        cVar.a("UploadImageTask", "convertAndSaveFullImage: compression rate for full image: " + g10);
        this.f28382k = r.n(bitmap, g10, str);
    }

    /* access modifiers changed from: protected */
    public void G(String str, String str2) {
        this.f28482a = new g0(n0.b().a(), this.f28381j.f(), this.f28381j.e(), this.f28381j.n(), str, str2, this.f28381j.p(), this.f28381j.r());
        A();
    }

    /* access modifiers changed from: protected */
    @NonNull
    public Bitmap H(int i10, boolean z10) throws IOException {
        Bitmap i11 = r.i(i.instance.getApplicationContext(), this.f28381j.q(), b.g(e.full_image_longer_dimension_resize), i10, z10);
        u7.c.f17176a.a("UploadImageTask" + Thread.currentThread(), "originalBitmap size (w, h): " + i11.getWidth() + ", " + i11.getHeight());
        return i11;
    }

    /* access modifiers changed from: protected */
    @NonNull
    public Bitmap I(int i10, boolean z10, boolean z11) throws IOException {
        int g10 = b.g(e.thumbnail_longer_dimension_resize);
        int g11 = b.g(e.lp_image_thumbnail_blur_radius);
        Bitmap i11 = r.i(i.instance.getApplicationContext(), this.f28381j.q(), g10, i10, z10);
        if (z11) {
            try {
                i11 = r.f(g11, i11);
            } catch (Exception e10) {
                u7.c.f17176a.p("UploadImageTask", "Failed to add blur effect to an image. Radius: " + g11 + " Error: " + e10);
            }
        }
        u7.c.f17176a.a("UploadImageTask" + Thread.currentThread(), "thumbnailBitmap size: " + i11.getWidth() + ", " + i11.getHeight());
        return i11;
    }

    /* access modifiers changed from: protected */
    @NonNull
    public String J(Bitmap bitmap) throws a {
        String E = E(bitmap, this.f28381j.o(), this.f28381j.F(), this.f28381j.p());
        if (E != null) {
            return E;
        }
        u7.c.f17176a.a("UploadImageTask", "UploadImageTask: file is too large after compression");
        throw new a("File is too large after compression");
    }

    /* access modifiers changed from: protected */
    @NonNull
    public String L(Bitmap bitmap) throws a {
        String K = K(bitmap, this.f28381j.p());
        if (K != null) {
            return K;
        }
        u7.c cVar = u7.c.f17176a;
        cVar.d("UploadImageTask" + Thread.currentThread(), r7.a.ERR_000000B1, "run: Could not save image thumbnail to disk");
        throw new a("Could not save thumbnailBitmap image to disk");
    }

    /* access modifiers changed from: protected */
    public byte[] l() {
        return this.f28382k;
    }

    public int n() {
        return this.f28381j.u();
    }

    public String o() {
        return this.f28380i;
    }

    /* access modifiers changed from: protected */
    public ua.i p() {
        return this.f28381j;
    }
}
