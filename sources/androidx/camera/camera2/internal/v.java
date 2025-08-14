package androidx.camera.camera2.internal;

import android.content.Context;
import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.d2;
import androidx.camera.core.e2;
import androidx.camera.core.impl.g0;
import androidx.camera.core.impl.j0;
import androidx.camera.core.impl.m0;
import androidx.camera.core.impl.n0;
import androidx.camera.core.x;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import n0.j;
import n0.x0;

@RequiresApi
public final class v implements g0 {

    /* renamed from: a  reason: collision with root package name */
    private final n0 f2054a;

    /* renamed from: b  reason: collision with root package name */
    private final m0 f2055b;

    /* renamed from: c  reason: collision with root package name */
    private final x0 f2056c;

    /* renamed from: d  reason: collision with root package name */
    private final List<String> f2057d;

    /* renamed from: e  reason: collision with root package name */
    private final y1 f2058e;

    /* renamed from: f  reason: collision with root package name */
    private final Map<String, j0> f2059f = new HashMap();

    public v(@NonNull Context context, @NonNull n0 n0Var, @Nullable androidx.camera.core.v vVar) throws d2 {
        this.f2054a = n0Var;
        this.f2055b = new m0(1);
        this.f2056c = x0.b(context, n0Var.c());
        this.f2058e = y1.b(context);
        this.f2057d = d(k1.b(this, vVar));
    }

    private List<String> d(@NonNull List<String> list) throws d2 {
        ArrayList arrayList = new ArrayList();
        for (String next : list) {
            if (next.equals(SessionDescription.SUPPORTED_SDP_VERSION) || next.equals(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE)) {
                arrayList.add(next);
            } else if (g(next)) {
                arrayList.add(next);
            } else {
                e2.a("Camera2CameraFactory", "Camera " + next + " is filtered out because its capabilities do not contain REQUEST_AVAILABLE_CAPABILITIES_BACKWARD_COMPATIBLE.");
            }
        }
        return arrayList;
    }

    private boolean g(@NonNull String str) throws d2 {
        if ("robolectric".equals(Build.FINGERPRINT)) {
            return true;
        }
        try {
            int[] iArr = (int[]) this.f2056c.c(str).a(CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES);
            if (iArr != null) {
                for (int i10 : iArr) {
                    if (i10 == 0) {
                        return true;
                    }
                }
            }
            return false;
        } catch (j e10) {
            throw new d2(m1.a(e10));
        }
    }

    @NonNull
    public j0 a(@NonNull String str) throws x {
        if (this.f2057d.contains(str)) {
            return new g0(this.f2056c, str, e(str), this.f2055b, this.f2054a.b(), this.f2054a.c(), this.f2058e);
        }
        throw new IllegalArgumentException("The given camera id is not on the available camera id list.");
    }

    @NonNull
    public Set<String> b() {
        return new LinkedHashSet(this.f2057d);
    }

    /* access modifiers changed from: package-private */
    public j0 e(@NonNull String str) throws x {
        try {
            j0 j0Var = this.f2059f.get(str);
            if (j0Var != null) {
                return j0Var;
            }
            j0 j0Var2 = new j0(str, this.f2056c);
            this.f2059f.put(str, j0Var2);
            return j0Var2;
        } catch (j e10) {
            throw m1.a(e10);
        }
    }

    @NonNull
    /* renamed from: f */
    public x0 c() {
        return this.f2056c;
    }
}
