package androidx.camera.core.impl;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.core.s1;
import androidx.camera.core.v1;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Collections;
import java.util.List;
import u0.f;

@RequiresApi
public final class q2 implements o1 {

    /* renamed from: a  reason: collision with root package name */
    private final int f2373a;

    /* renamed from: b  reason: collision with root package name */
    private final v1 f2374b;

    public q2(@NonNull v1 v1Var, @NonNull String str) {
        s1 G0 = v1Var.G0();
        if (G0 != null) {
            Integer num = (Integer) G0.b().c(str);
            if (num != null) {
                this.f2373a = num.intValue();
                this.f2374b = v1Var;
                return;
            }
            throw new IllegalArgumentException("ImageProxy has no associated tag");
        }
        throw new IllegalArgumentException("ImageProxy has no associated ImageInfo");
    }

    @NonNull
    public List<Integer> a() {
        return Collections.singletonList(Integer.valueOf(this.f2373a));
    }

    @NonNull
    public ListenableFuture<v1> b(int i10) {
        if (i10 != this.f2373a) {
            return f.f(new IllegalArgumentException("Capture id does not exist in the bundle"));
        }
        return f.h(this.f2374b);
    }

    public void c() {
        this.f2374b.close();
    }
}
