package androidx.camera.core.impl;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

@RequiresApi
public class j2 {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final List<i2> f2310a;

    public j2(@NonNull List<i2> list) {
        this.f2310a = new ArrayList(list);
    }

    public boolean a(@NonNull Class<? extends i2> cls) {
        for (i2 i2Var : this.f2310a) {
            if (cls.isAssignableFrom(i2Var.getClass())) {
                return true;
            }
        }
        return false;
    }

    @Nullable
    public <T extends i2> T b(@NonNull Class<T> cls) {
        Iterator<i2> it = this.f2310a.iterator();
        while (it.hasNext()) {
            T t10 = (i2) it.next();
            if (t10.getClass() == cls) {
                return t10;
            }
        }
        return null;
    }
}
