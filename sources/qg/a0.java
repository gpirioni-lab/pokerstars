package qg;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import fg.b;
import fg.c;
import ig.f;
import java.util.UUID;
import kg.a;
import ug.d;

public class a0 extends a implements c {

    /* renamed from: b  reason: collision with root package name */
    private static final String f39493b = "a0";

    public a0(@NonNull m mVar) {
        super(mVar);
    }

    @NonNull
    private z E() {
        return this.f39048a.a();
    }

    @NonNull
    private x F() {
        if (!this.f39048a.b().booleanValue()) {
            i().c(f39493b, "Recreating tracker instance after it was removed. This will not be supported in future versions.");
        }
        return this.f39048a.g();
    }

    public boolean A() {
        return F().f39609t;
    }

    @NonNull
    public String C() {
        return F().f39596g;
    }

    public boolean D() {
        return F().f39604o;
    }

    public boolean c() {
        return F().l();
    }

    @Nullable
    public String d() {
        return F().f39612w;
    }

    public boolean f() {
        return F().f39606q;
    }

    public boolean g() {
        return F().j();
    }

    @NonNull
    public ug.c getLogLevel() {
        return F().f39599j;
    }

    @NonNull
    public b getSubject() {
        return this.f39048a.e();
    }

    @NonNull
    public fg.a h() {
        return this.f39048a.d();
    }

    @Nullable
    public d i() {
        return i.c();
    }

    @NonNull
    public ug.a k() {
        return F().f39598i;
    }

    public boolean l() {
        return F().f39610u;
    }

    public boolean o() {
        return F().f39607r;
    }

    public void pause() {
        E().f39648u = true;
        F().u();
    }

    public void resume() {
        E().f39648u = false;
        F().z();
    }

    public boolean s() {
        return F().n();
    }

    @Nullable
    public UUID t(@NonNull f fVar) {
        return F().E(fVar);
    }

    public boolean u() {
        return F().f39605p;
    }

    public boolean w() {
        return F().f39608s;
    }

    public boolean x() {
        return F().f39597h;
    }

    public boolean z() {
        return F().s();
    }
}
