package androidx.camera.core;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.p0;
import androidx.camera.core.impl.s0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

@RequiresApi
public final class d0 {

    static final class a implements p0 {

        /* renamed from: a  reason: collision with root package name */
        final List<s0> f2183a;

        a(List<s0> list) {
            if (list == null || list.isEmpty()) {
                throw new IllegalArgumentException("Cannot set an empty CaptureStage list.");
            }
            this.f2183a = Collections.unmodifiableList(new ArrayList(list));
        }

        public List<s0> a() {
            return this.f2183a;
        }
    }

    @NonNull
    static p0 a(@NonNull List<s0> list) {
        return new a(list);
    }

    @NonNull
    static p0 b(@NonNull s0... s0VarArr) {
        return new a(Arrays.asList(s0VarArr));
    }

    @NonNull
    public static p0 c() {
        return b(new s0.a());
    }
}
