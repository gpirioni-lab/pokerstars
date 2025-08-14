package androidx.camera.camera2;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.camera2.internal.d1;
import androidx.camera.camera2.internal.g1;
import androidx.camera.core.c0;
import androidx.camera.core.d2;
import androidx.camera.core.impl.d3;
import androidx.camera.core.impl.f0;
import androidx.camera.core.x;
import java.util.Set;
import l0.a;
import l0.b;
import l0.c;

@RequiresApi
public final class Camera2Config {

    public static final class DefaultProvider implements c0.b {
        @NonNull
        public c0 getCameraXConfig() {
            return Camera2Config.c();
        }
    }

    @NonNull
    public static c0 c() {
        a aVar = new a();
        b bVar = new b();
        return new c0.a().c(aVar).d(bVar).g(new c()).a();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ f0 d(Context context, Object obj, Set set) throws d2 {
        try {
            return new d1(context, obj, set);
        } catch (x e10) {
            throw new d2(e10);
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ d3 e(Context context) throws d2 {
        return new g1(context);
    }
}
