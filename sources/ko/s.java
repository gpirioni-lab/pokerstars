package ko;

import com.pokerstars.mpbba.impl.styler.StyleConstants;

public abstract class s {

    /* renamed from: a  reason: collision with root package name */
    private s f42548a = null;

    /* renamed from: b  reason: collision with root package name */
    private s f42549b = null;

    /* renamed from: c  reason: collision with root package name */
    private s f42550c = null;

    /* renamed from: d  reason: collision with root package name */
    private s f42551d = null;

    /* renamed from: e  reason: collision with root package name */
    private s f42552e = null;

    public abstract void a(z zVar);

    public void b(s sVar) {
        sVar.l();
        sVar.j(this);
        s sVar2 = this.f42550c;
        if (sVar2 != null) {
            sVar2.f42552e = sVar;
            sVar.f42551d = sVar2;
            this.f42550c = sVar;
            return;
        }
        this.f42549b = sVar;
        this.f42550c = sVar;
    }

    public s c() {
        return this.f42549b;
    }

    public s d() {
        return this.f42550c;
    }

    public s e() {
        return this.f42552e;
    }

    public s f() {
        return this.f42548a;
    }

    public s g() {
        return this.f42551d;
    }

    public void h(s sVar) {
        sVar.l();
        s sVar2 = this.f42552e;
        sVar.f42552e = sVar2;
        if (sVar2 != null) {
            sVar2.f42551d = sVar;
        }
        sVar.f42551d = this;
        this.f42552e = sVar;
        s sVar3 = this.f42548a;
        sVar.f42548a = sVar3;
        if (sVar.f42552e == null) {
            sVar3.f42550c = sVar;
        }
    }

    public void i(s sVar) {
        sVar.l();
        s sVar2 = this.f42551d;
        sVar.f42551d = sVar2;
        if (sVar2 != null) {
            sVar2.f42552e = sVar;
        }
        sVar.f42552e = this;
        this.f42551d = sVar;
        s sVar3 = this.f42548a;
        sVar.f42548a = sVar3;
        if (sVar.f42551d == null) {
            sVar3.f42549b = sVar;
        }
    }

    /* access modifiers changed from: protected */
    public void j(s sVar) {
        this.f42548a = sVar;
    }

    /* access modifiers changed from: protected */
    public String k() {
        return "";
    }

    public void l() {
        s sVar = this.f42551d;
        if (sVar != null) {
            sVar.f42552e = this.f42552e;
        } else {
            s sVar2 = this.f42548a;
            if (sVar2 != null) {
                sVar2.f42549b = this.f42552e;
            }
        }
        s sVar3 = this.f42552e;
        if (sVar3 != null) {
            sVar3.f42551d = sVar;
        } else {
            s sVar4 = this.f42548a;
            if (sVar4 != null) {
                sVar4.f42550c = sVar;
            }
        }
        this.f42548a = null;
        this.f42552e = null;
        this.f42551d = null;
    }

    public String toString() {
        return getClass().getSimpleName() + StyleConstants.SpecialSymbols.PLACEHOLDER_START + k() + StyleConstants.SpecialSymbols.PLACEHOLDER_END;
    }
}
