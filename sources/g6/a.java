package g6;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import c6.b;
import java.io.ByteArrayOutputStream;
import r5.h;
import u5.v;

public class a implements e<Bitmap, byte[]> {

    /* renamed from: a  reason: collision with root package name */
    private final Bitmap.CompressFormat f11523a;

    /* renamed from: b  reason: collision with root package name */
    private final int f11524b;

    public a() {
        this(Bitmap.CompressFormat.JPEG, 100);
    }

    @Nullable
    public v<byte[]> a(@NonNull v<Bitmap> vVar, @NonNull h hVar) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        vVar.get().compress(this.f11523a, this.f11524b, byteArrayOutputStream);
        vVar.a();
        return new b(byteArrayOutputStream.toByteArray());
    }

    public a(@NonNull Bitmap.CompressFormat compressFormat, int i10) {
        this.f11523a = compressFormat;
        this.f11524b = i10;
    }
}
