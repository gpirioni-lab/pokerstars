package ko;

public abstract class a extends s {
    /* access modifiers changed from: protected */
    public void j(s sVar) {
        if (sVar instanceof a) {
            super.j(sVar);
            return;
        }
        throw new IllegalArgumentException("Parent of block must also be block (can not be inline)");
    }

    /* renamed from: m */
    public a f() {
        return (a) super.f();
    }
}
