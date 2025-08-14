package b6;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import java.security.MessageDigest;
import r5.f;
import v5.d;

public class i extends f {

    /* renamed from: b  reason: collision with root package name */
    private static final byte[] f8146b = "com.bumptech.glide.load.resource.bitmap.CenterCrop".getBytes(f.f14270a);

    public void b(@NonNull MessageDigest messageDigest) {
        messageDigest.update(f8146b);
    }

    /* access modifiers changed from: protected */
    public Bitmap c(@NonNull d dVar, @NonNull Bitmap bitmap, int i10, int i11) {
        return x.b(dVar, bitmap, i10, i11);
    }

    public boolean equals(Object obj) {
        return obj instanceof i;
    }

    public int hashCode() {
        return -599754482;
    }
}
