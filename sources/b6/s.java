package b6;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.io.IOException;
import java.io.InputStream;
import n6.a;
import r5.h;
import r5.j;
import u5.v;

@RequiresApi
public final class s implements j<InputStream, Bitmap> {

    /* renamed from: a  reason: collision with root package name */
    private final d f8187a = new d();

    @Nullable
    /* renamed from: c */
    public v<Bitmap> a(@NonNull InputStream inputStream, int i10, int i11, @NonNull h hVar) throws IOException {
        return this.f8187a.a(ImageDecoder.createSource(a.b(inputStream)), i10, i11, hVar);
    }

    /* renamed from: d */
    public boolean b(@NonNull InputStream inputStream, @NonNull h hVar) throws IOException {
        return true;
    }
}
