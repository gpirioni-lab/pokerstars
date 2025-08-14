package b6;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.io.IOException;
import java.nio.ByteBuffer;
import r5.j;
import u5.v;

@RequiresApi
public final class h implements j<ByteBuffer, Bitmap> {

    /* renamed from: a  reason: collision with root package name */
    private final d f8145a = new d();

    @Nullable
    /* renamed from: c */
    public v<Bitmap> a(@NonNull ByteBuffer byteBuffer, int i10, int i11, @NonNull r5.h hVar) throws IOException {
        return this.f8145a.a(ImageDecoder.createSource(byteBuffer), i10, i11, hVar);
    }

    /* renamed from: d */
    public boolean b(@NonNull ByteBuffer byteBuffer, @NonNull r5.h hVar) throws IOException {
        return true;
    }
}
