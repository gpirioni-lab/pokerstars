package ta;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import fb.a;
import s9.r;
import sa.n0;
import u7.c;
import wa.b;
import za.o;

public class m extends o {
    public m(b bVar, Integer num) throws a {
        super(bVar, num);
        this.f28483b = bVar.O();
        c.f17176a.a("ReUploadImageTask" + Thread.currentThread(), "imageTypeExtension = " + this.f28381j.p() + ", imageContentType = " + this.f28381j.n());
    }

    /* access modifiers changed from: protected */
    public void G(String str, String str2) {
        this.f28482a = new o(n0.b().a(), this.f28381j.f(), this.f28381j.e(), this.f28381j.n(), str, str2, this.f28381j.p(), ((b) this.f28381j).N(), this.f28381j.r(), ((b) this.f28381j).O());
        A();
    }

    /* access modifiers changed from: protected */
    @NonNull
    public Bitmap H(int i10, boolean z10) {
        Bitmap k10 = r.k(this.f28381j.o());
        c.f17176a.a("ReUploadImageTask" + Thread.currentThread(), "originalBitmap size (w, h): " + k10.getWidth() + ", " + k10.getHeight());
        return k10;
    }

    /* access modifiers changed from: protected */
    @NonNull
    public Bitmap I(int i10, boolean z10, boolean z11) {
        return r.k(((b) this.f28381j).P());
    }

    /* access modifiers changed from: protected */
    @NonNull
    public String J(Bitmap bitmap) {
        F(bitmap, this.f28381j.p());
        return this.f28381j.o();
    }

    /* access modifiers changed from: protected */
    @NonNull
    public String L(Bitmap bitmap) {
        byte[] n10 = r.n(bitmap, 100, this.f28381j.p());
        if (n10 == null) {
            return null;
        }
        this.f28380i = r.c(n10);
        c.f17176a.a("ReUploadImageTask" + Thread.currentThread(), "processThumbnailImage: Thumbnail Base64: " + this.f28380i);
        return ((b) this.f28381j).P();
    }
}
