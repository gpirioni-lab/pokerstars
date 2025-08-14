package gb;

import gb.r2;

public final /* synthetic */ class m2 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ r2 f25743a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ r2.g f25744b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f25745c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f25746d;

    public /* synthetic */ m2(r2 r2Var, r2.g gVar, String str, int i10) {
        this.f25743a = r2Var;
        this.f25744b = gVar;
        this.f25745c = str;
        this.f25746d = i10;
    }

    public final void run() {
        this.f25743a.W1(this.f25744b, this.f25745c, this.f25746d);
    }
}
