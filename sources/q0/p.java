package q0;

import android.util.Size;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.utils.e;
import java.util.ArrayList;
import java.util.Comparator;
import p0.b0;
import p0.l;

@RequiresApi
public class p {

    /* renamed from: b  reason: collision with root package name */
    private static final Size f13759b = new Size(320, 240);

    /* renamed from: c  reason: collision with root package name */
    private static final Comparator<Size> f13760c = new e();
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private final b0 f13761a = ((b0) l.a(b0.class));

    @NonNull
    public Size[] a(@NonNull Size[] sizeArr) {
        if (this.f13761a == null || !b0.b()) {
            return sizeArr;
        }
        ArrayList arrayList = new ArrayList();
        for (Size size : sizeArr) {
            if (f13760c.compare(size, f13759b) >= 0) {
                arrayList.add(size);
            }
        }
        return (Size[]) arrayList.toArray(new Size[0]);
    }
}
