package b6;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import java.io.IOException;
import java.nio.ByteBuffer;
import n6.a;
import r5.h;
import r5.j;
import u5.v;

public class g implements j<ByteBuffer, Bitmap> {

    /* renamed from: a  reason: collision with root package name */
    private final m f8144a;

    public g(m mVar) {
        this.f8144a = mVar;
    }

    /* renamed from: c */
    public v<Bitmap> a(@NonNull ByteBuffer byteBuffer, int i10, int i11, @NonNull h hVar) throws IOException {
        return this.f8144a.d(a.f(byteBuffer), i10, i11, hVar);
    }

    /* renamed from: d */
    public boolean b(@NonNull ByteBuffer byteBuffer, @NonNull h hVar) {
        return this.f8144a.n(byteBuffer);
    }
}
