package androidx.camera.camera2.internal;

import android.media.CamcorderProfile;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.e2;
import androidx.camera.core.impl.l;
import androidx.camera.core.impl.m;
import n0.f0;
import p0.e;
import p0.g;
import q0.c;

@RequiresApi
public class d implements l {

    /* renamed from: a  reason: collision with root package name */
    private final boolean f1688a;

    /* renamed from: b  reason: collision with root package name */
    private final int f1689b;

    /* renamed from: c  reason: collision with root package name */
    private final c f1690c;

    public d(@NonNull String str, @NonNull f0 f0Var) {
        boolean z10;
        int i10;
        try {
            i10 = Integer.parseInt(str);
            z10 = true;
        } catch (NumberFormatException unused) {
            e2.l("Camera2CamcorderProfileProvider", "Camera id is not an integer: " + str + ", unable to create CamcorderProfileProvider");
            z10 = false;
            i10 = -1;
        }
        this.f1688a = z10;
        this.f1689b = i10;
        this.f1690c = new c((e) g.a(str, f0Var).b(e.class));
    }

    @Nullable
    private m b(int i10) {
        CamcorderProfile camcorderProfile;
        try {
            camcorderProfile = CamcorderProfile.get(this.f1689b, i10);
        } catch (RuntimeException e10) {
            e2.m("Camera2CamcorderProfileProvider", "Unable to get CamcorderProfile by quality: " + i10, e10);
            camcorderProfile = null;
        }
        if (camcorderProfile != null) {
            return m.a(camcorderProfile);
        }
        return null;
    }

    public boolean a(int i10) {
        if (!this.f1688a || !CamcorderProfile.hasProfile(this.f1689b, i10)) {
            return false;
        }
        if (!this.f1690c.a()) {
            return true;
        }
        return this.f1690c.b(b(i10));
    }

    @Nullable
    public m get(int i10) {
        if (!this.f1688a || !CamcorderProfile.hasProfile(this.f1689b, i10)) {
            return null;
        }
        m b10 = b(i10);
        if (!this.f1690c.b(b10)) {
            return null;
        }
        return b10;
    }
}
