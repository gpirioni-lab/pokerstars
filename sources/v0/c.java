package v0;

import android.graphics.Matrix;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.utils.k;
import androidx.camera.core.impl.v2;
import androidx.camera.core.impl.w;
import androidx.camera.core.s1;

@RequiresApi
public final class c implements s1 {

    /* renamed from: a  reason: collision with root package name */
    private final w f15693a;

    public c(@NonNull w wVar) {
        this.f15693a = wVar;
    }

    public void a(@NonNull k.b bVar) {
        this.f15693a.a(bVar);
    }

    @NonNull
    public v2 b() {
        return this.f15693a.b();
    }

    public int c() {
        return 0;
    }

    @NonNull
    public Matrix d() {
        return new Matrix();
    }

    @NonNull
    public w e() {
        return this.f15693a;
    }

    public long getTimestamp() {
        return this.f15693a.getTimestamp();
    }
}
