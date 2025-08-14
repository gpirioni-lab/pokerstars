package g1;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.core.e2;
import androidx.camera.core.impl.m;
import androidx.camera.core.impl.w2;
import androidx.camera.video.internal.encoder.a;
import androidx.core.util.k;
import d1.h;

@RequiresApi
public final class c implements k<a> {

    /* renamed from: a  reason: collision with root package name */
    private final String f11392a;

    /* renamed from: b  reason: collision with root package name */
    private final w2 f11393b;

    /* renamed from: c  reason: collision with root package name */
    private final int f11394c;

    /* renamed from: d  reason: collision with root package name */
    private final b1.a f11395d;

    /* renamed from: e  reason: collision with root package name */
    private final h.g f11396e;

    /* renamed from: f  reason: collision with root package name */
    private final m f11397f;

    public c(@NonNull String str, int i10, @NonNull w2 w2Var, @NonNull b1.a aVar, @NonNull h.g gVar, @NonNull m mVar) {
        this.f11392a = str;
        this.f11394c = i10;
        this.f11393b = w2Var;
        this.f11395d = aVar;
        this.f11396e = gVar;
        this.f11397f = mVar;
    }

    @NonNull
    /* renamed from: a */
    public a get() {
        e2.a("AudioEncCmcrdrPrflRslvr", "Using resolved AUDIO bitrate from CamcorderProfile");
        return a.c().f(this.f11392a).g(this.f11394c).e(this.f11393b).d(this.f11396e.d()).h(this.f11396e.e()).c(b.h(this.f11397f.b(), this.f11396e.d(), this.f11397f.c(), this.f11396e.e(), this.f11397f.f(), this.f11395d.b())).b();
    }
}
