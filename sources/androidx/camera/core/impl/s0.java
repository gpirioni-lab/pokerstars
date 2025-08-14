package androidx.camera.core.impl;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.q0;

@RequiresApi
public interface s0 {

    public static final class a implements s0 {

        /* renamed from: a  reason: collision with root package name */
        private final q0 f2390a = new q0.a().h();

        @NonNull
        public q0 a() {
            return this.f2390a;
        }

        public int getId() {
            return 0;
        }
    }

    @NonNull
    q0 a();

    int getId();
}
