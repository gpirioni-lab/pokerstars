package androidx.core.view.accessibility;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

public interface o {

    public static abstract class a {

        /* renamed from: a  reason: collision with root package name */
        Bundle f4725a;

        public void a(@Nullable Bundle bundle) {
            this.f4725a = bundle;
        }
    }

    public static final class b extends a {
    }

    public static final class c extends a {
    }

    public static final class d extends a {
    }

    public static final class e extends a {
    }

    public static final class f extends a {
    }

    public static final class g extends a {
    }

    public static final class h extends a {
    }

    boolean perform(@NonNull View view, @Nullable a aVar);
}
