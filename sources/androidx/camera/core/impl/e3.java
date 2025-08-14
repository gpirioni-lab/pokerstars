package androidx.camera.core.impl;

import android.util.Range;
import android.util.Size;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.n2;
import androidx.camera.core.impl.q0;
import androidx.camera.core.impl.u0;
import androidx.camera.core.p3;
import androidx.camera.core.v;
import androidx.camera.core.v3;
import java.util.List;
import java.util.Set;
import v0.i;
import v0.l;
import v0.m;

@RequiresApi
public final class e3 implements c3<v3>, n1, l {
    public static final u0.a<Integer> B;
    public static final u0.a<Integer> C;
    public static final u0.a<Integer> D;
    public static final u0.a<Integer> E;
    public static final u0.a<Integer> F;
    public static final u0.a<Integer> G;
    public static final u0.a<Integer> H;
    private final f2 A;

    static {
        Class cls = Integer.TYPE;
        B = u0.a.a("camerax.core.videoCapture.recordingFrameRate", cls);
        C = u0.a.a("camerax.core.videoCapture.bitRate", cls);
        D = u0.a.a("camerax.core.videoCapture.intraFrameInterval", cls);
        E = u0.a.a("camerax.core.videoCapture.audioBitRate", cls);
        F = u0.a.a("camerax.core.videoCapture.audioSampleRate", cls);
        G = u0.a.a("camerax.core.videoCapture.audioChannelCount", cls);
        H = u0.a.a("camerax.core.videoCapture.audioMinBufferSize", cls);
    }

    public e3(@NonNull f2 f2Var) {
        this.A = f2Var;
    }

    public /* synthetic */ Size A(Size size) {
        return m1.f(this, size);
    }

    public /* synthetic */ Range B(Range range) {
        return b3.g(this, range);
    }

    public /* synthetic */ v D(v vVar) {
        return b3.a(this, vVar);
    }

    public /* synthetic */ p3.b E(p3.b bVar) {
        return m.a(this, bVar);
    }

    public /* synthetic */ n2.d F(n2.d dVar) {
        return b3.e(this, dVar);
    }

    public int H() {
        return ((Integer) a(E)).intValue();
    }

    public int I() {
        return ((Integer) a(G)).intValue();
    }

    public int J() {
        return ((Integer) a(H)).intValue();
    }

    public int K() {
        return ((Integer) a(F)).intValue();
    }

    public int L() {
        return ((Integer) a(C)).intValue();
    }

    public int M() {
        return ((Integer) a(D)).intValue();
    }

    public int N() {
        return ((Integer) a(B)).intValue();
    }

    public /* synthetic */ Object a(u0.a aVar) {
        return k2.f(this, aVar);
    }

    public /* synthetic */ boolean b(u0.a aVar) {
        return k2.a(this, aVar);
    }

    public /* synthetic */ Set c() {
        return k2.e(this);
    }

    public /* synthetic */ Object d(u0.a aVar, Object obj) {
        return k2.g(this, aVar, obj);
    }

    public /* synthetic */ u0.c e(u0.a aVar) {
        return k2.c(this, aVar);
    }

    public /* synthetic */ Size f(Size size) {
        return m1.c(this, size);
    }

    @NonNull
    public u0 getConfig() {
        return this.A;
    }

    public /* synthetic */ List h(List list) {
        return m1.d(this, list);
    }

    public int i() {
        return 34;
    }

    public /* synthetic */ n2 j(n2 n2Var) {
        return b3.d(this, n2Var);
    }

    public /* synthetic */ void l(String str, u0.b bVar) {
        k2.b(this, str, bVar);
    }

    public /* synthetic */ Object m(u0.a aVar, u0.c cVar) {
        return k2.h(this, aVar, cVar);
    }

    public /* synthetic */ q0.b n(q0.b bVar) {
        return b3.b(this, bVar);
    }

    public /* synthetic */ q0 p(q0 q0Var) {
        return b3.c(this, q0Var);
    }

    public /* synthetic */ int q(int i10) {
        return m1.a(this, i10);
    }

    public /* synthetic */ String r(String str) {
        return i.a(this, str);
    }

    public /* synthetic */ Set t(u0.a aVar) {
        return k2.d(this, aVar);
    }

    public /* synthetic */ boolean u() {
        return m1.h(this);
    }

    public /* synthetic */ int v(int i10) {
        return b3.f(this, i10);
    }

    public /* synthetic */ int w() {
        return m1.e(this);
    }

    public /* synthetic */ int x(int i10) {
        return m1.g(this, i10);
    }

    public /* synthetic */ Size y(Size size) {
        return m1.b(this, size);
    }

    public /* synthetic */ boolean z(boolean z10) {
        return b3.h(this, z10);
    }
}
