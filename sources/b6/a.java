package b6;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import androidx.annotation.NonNull;
import java.io.IOException;
import r5.h;
import r5.j;
import u5.v;

public class a<DataType> implements j<DataType, BitmapDrawable> {

    /* renamed from: a  reason: collision with root package name */
    private final j<DataType, Bitmap> f8126a;

    /* renamed from: b  reason: collision with root package name */
    private final Resources f8127b;

    public a(@NonNull Resources resources, @NonNull j<DataType, Bitmap> jVar) {
        this.f8127b = (Resources) n6.j.d(resources);
        this.f8126a = (j) n6.j.d(jVar);
    }

    public v<BitmapDrawable> a(@NonNull DataType datatype, int i10, int i11, @NonNull h hVar) throws IOException {
        return t.d(this.f8127b, this.f8126a.a(datatype, i10, i11, hVar));
    }

    public boolean b(@NonNull DataType datatype, @NonNull h hVar) throws IOException {
        return this.f8126a.b(datatype, hVar);
    }
}
