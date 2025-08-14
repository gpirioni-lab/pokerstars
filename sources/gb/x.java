package gb;

import android.content.ContentValues;

public final /* synthetic */ class x implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ b0 f25952a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ContentValues f25953b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ f3 f25954c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ e3 f25955d;

    public /* synthetic */ x(b0 b0Var, ContentValues contentValues, f3 f3Var, e3 e3Var) {
        this.f25952a = b0Var;
        this.f25953b = contentValues;
        this.f25954c = f3Var;
        this.f25955d = e3Var;
    }

    public final void run() {
        this.f25952a.i1(this.f25953b, this.f25954c, this.f25955d);
    }
}
