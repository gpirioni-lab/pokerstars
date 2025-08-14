package androidx.camera.camera2.internal;

import android.content.Context;
import android.media.CamcorderProfile;
import android.util.Size;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.c3;
import androidx.camera.core.impl.f0;
import androidx.camera.core.impl.t2;
import androidx.camera.core.x;
import androidx.core.util.i;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import n0.x0;

@RequiresApi
public final class d1 implements f0 {

    /* renamed from: a  reason: collision with root package name */
    private final Map<String, q2> f1693a;

    /* renamed from: b  reason: collision with root package name */
    private final c f1694b;

    class a implements c {
        a() {
        }

        public CamcorderProfile a(int i10, int i11) {
            return CamcorderProfile.get(i10, i11);
        }

        public boolean b(int i10, int i11) {
            return CamcorderProfile.hasProfile(i10, i11);
        }
    }

    public d1(@NonNull Context context, @Nullable Object obj, @NonNull Set<String> set) throws x {
        this(context, new a(), obj, set);
    }

    private void c(@NonNull Context context, @NonNull x0 x0Var, @NonNull Set<String> set) throws x {
        i.g(context);
        for (String next : set) {
            this.f1693a.put(next, new q2(context, next, x0Var, this.f1694b));
        }
    }

    @Nullable
    public t2 a(@NonNull String str, int i10, @NonNull Size size) {
        q2 q2Var = this.f1693a.get(str);
        if (q2Var != null) {
            return q2Var.A(i10, size);
        }
        return null;
    }

    @NonNull
    public Map<c3<?>, Size> b(@NonNull String str, @NonNull List<androidx.camera.core.impl.a> list, @NonNull List<c3<?>> list2) {
        i.b(!list2.isEmpty(), "No new use cases to be bound.");
        q2 q2Var = this.f1693a.get(str);
        if (q2Var != null) {
            return q2Var.q(list, list2);
        }
        throw new IllegalArgumentException("No such camera id in supported combination list: " + str);
    }

    d1(@NonNull Context context, @NonNull c cVar, @Nullable Object obj, @NonNull Set<String> set) throws x {
        x0 x0Var;
        this.f1693a = new HashMap();
        i.g(cVar);
        this.f1694b = cVar;
        if (obj instanceof x0) {
            x0Var = (x0) obj;
        } else {
            x0Var = x0.a(context);
        }
        c(context, x0Var, set);
    }
}
