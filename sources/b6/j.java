package b6;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import java.security.MessageDigest;
import r5.f;
import v5.d;

public class j extends f {

    /* renamed from: b  reason: collision with root package name */
    private static final byte[] f8147b = "com.bumptech.glide.load.resource.bitmap.CenterInside".getBytes(f.f14270a);

    public void b(@NonNull MessageDigest messageDigest) {
        messageDigest.update(f8147b);
    }

    /* access modifiers changed from: protected */
    public Bitmap c(@NonNull d dVar, @NonNull Bitmap bitmap, int i10, int i11) {
        return x.c(dVar, bitmap, i10, i11);
    }

    public boolean equals(Object obj) {
        return obj instanceof j;
    }

    public int hashCode() {
        return -670243078;
    }
}
