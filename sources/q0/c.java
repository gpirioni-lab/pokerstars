package q0;

import android.util.Size;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.m;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import p0.e;

@RequiresApi
public class c {

    /* renamed from: a  reason: collision with root package name */
    private final e f13745a;

    /* renamed from: b  reason: collision with root package name */
    private final Set<Size> f13746b;

    public c(@Nullable e eVar) {
        Set<Size> set;
        this.f13745a = eVar;
        if (eVar != null) {
            set = new HashSet<>(eVar.b());
        } else {
            set = Collections.emptySet();
        }
        this.f13746b = set;
    }

    public boolean a() {
        return this.f13745a != null;
    }

    public boolean b(@Nullable m mVar) {
        if (mVar == null) {
            return false;
        }
        if (this.f13745a == null) {
            return true;
        }
        return this.f13746b.contains(new Size(mVar.p(), mVar.n()));
    }
}
